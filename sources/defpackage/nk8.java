package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_payments_clearSavedInfo;
import org.telegram.tlgen.TLMethod_phone_discardGroupCall;
import org.telegram.tlgen.TLMethod_stories_editStory;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.VideoSource;
import org.webrtc.VideoTrack;
public final class nk8 implements NativeLifecycleLock.NativePointerCallable, gsb, we, io8, OnFailureListener, cl, j45, yp3, ybb, axc, CameraView.CameraViewDelegate, Continuation, jn9, p04, mz9, aw7 {
    public final byte a;
    public final Object b;
    public final Object c;

    public nk8(px8 px8Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, ArrayList arrayList) {
        this.a = (byte) 11;
        this.b = px8Var;
        this.c = tL_messageMediaPoll;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        px8 px8Var = (px8) this.b;
        switch (b) {
            case 10:
                xx8 xx8Var = px8Var.a;
                xx8Var.i0.a((TLRPC.TL_messageMediaToDo) obj);
                xx8Var.finishFragment();
                return;
            default:
                xx8 xx8Var2 = px8Var.a;
                xx8Var2.i0.a((TLRPC.TL_messageMediaPoll) obj);
                xx8Var2.finishFragment();
                return;
        }
    }

    @Override
    public final boolean G(View view) {
        return false;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        pa9 pa9Var = (pa9) this.b;
        pa9Var.e.l.remove((TL_stars.SavedStarGift) this.c);
        pa9Var.g(true);
        int i = pa9Var.b;
        int i2 = (j > yuc.h(i).e() ? 1 : (j == yuc.h(i).e() ? 0 : -1));
        dya dyaVar = pa9Var.a;
        if (i2 == 0) {
            b61 b0 = b61.b0(dyaVar.a);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = uo6.M0(2131752830, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            u51 O = b0.O(document, M0, uo6.a0(null, null, 2131752831, jz6.l(tL_starGiftUnique.num, ',', sb)));
            O.s = false;
            O.j();
        } else {
            u51 O2 = b61.b0(dyaVar.a).O(tL_starGiftUnique.getDocument(), uo6.M0(2131752828, null), uo6.a0(null, null, 2131752829, im3.r(i, j)));
            O2.s = false;
            O2.j();
        }
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.z0.c(true);
        }
    }

    @Override
    public final void b(Canvas canvas) {
        View view = (View) this.c;
        r1a r1aVar = ((l1a) this.b).c0;
        AtomicReference atomicReference = r1aVar.H;
        StaticLayout staticLayout = r1aVar.b;
        ArrayList arrayList = r1aVar.x;
        z7b.g(view, false, -1, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        co.drawAnimatedEmojis(canvas, r1aVar.b, r1aVar.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override
    public final void c(wsb wsbVar, boolean z, boolean z2, boolean z3, boolean z4, TLRPC.InputPeer inputPeer, int i, epb epbVar, gab gabVar) {
        boolean z5;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                jm8 jm8Var = (jm8) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                TLMethod_stories_editStory tLMethod_stories_editStory = new TLMethod_stories_editStory();
                tLMethod_stories_editStory.peer = cq7.w1(jm8Var.g2).n1(storyItem.dialogId);
                tLMethod_stories_editStory.id = storyItem.id;
                tLMethod_stories_editStory.flags |= 4;
                tLMethod_stories_editStory.privacy_rules = wsbVar.b;
                ConnectionsManager.getInstance(jm8Var.g2).sendRequest(tLMethod_stories_editStory, new vw0(jm8Var, epbVar, storyItem, wsbVar, (byte) 15));
                return;
            default:
                em8 em8Var = (em8) obj2;
                ysb ysbVar = (ysb) obj;
                jm8 jm8Var2 = em8Var.x;
                im8 im8Var = jm8Var2.s1;
                TL_stories.StoryItem storyItem2 = im8Var.a;
                if (storyItem2 != null && storyItem2.pinned) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5 != z3) {
                    cq7.w1(jm8Var2.g2).S1().r0(jm8Var2.f1, jm8Var2.Z0, z3, null);
                }
                TL_stories.StoryItem storyItem3 = im8Var.a;
                if (storyItem3 != null) {
                    TLRPC.MessageMedia messageMedia = storyItem3.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
                        togglegroupcallsettings.call = inputGroupCall;
                        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
                        togglegroupcallsettings.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(jm8Var2.g2).sendRequest(togglegroupcallsettings, new ao7(em8Var, ysbVar, (byte) 9));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final Object call(long j) {
        VideoTrack lambda$createVideoTrack$4;
        lambda$createVideoTrack$4 = PeerConnectionFactory.lambda$createVideoTrack$4((VideoSource) this.b, (String) this.c, j);
        return lambda$createVideoTrack$4;
    }

    public final File d() {
        byte b = this.a;
        Object obj = this.c;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        switch (b) {
            case 6:
                Drawable[] drawableArr = PhotoViewer.i9;
                mk4.I(photoViewer.X);
                return mk4.M((TLObject) obj, null, true, true);
            default:
                Drawable[] drawableArr2 = PhotoViewer.i9;
                mk4.I(photoViewer.X);
                return mk4.P((TLRPC.Message) obj, false, true);
        }
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        TL_stars.SavedStarGift savedStarGift;
        kl klVar;
        yt9 yt9Var = (yt9) this.b;
        xt9 xt9Var = (xt9) this.c;
        yrc G = yt9Var.g2.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof TL_stars.StarGift) {
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                boolean z = G.s;
                if (!TextUtils.isEmpty(starGift.gift_address) && yt9Var.f2 && !cq7.w1(yt9Var.a).r4.z.f) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yt9Var.K0, yt9Var.getContext());
                    alertDialog$Builder.a.V = uo6.M0(2131749658, null);
                    alertDialog$Builder.a.X = uo6.M0(2131749659, null);
                    y50.v(null, 2131747396, alertDialog$Builder, null);
                    return;
                }
                if (z) {
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) G.H;
                        if (b98.p(tL_starGiftUnique)) {
                            if (!yt9Var.Z1) {
                                if (!cq7.w1(yt9Var.a).r4.B0.f) {
                                    yt9Var.dismiss();
                                    u9b u9bVar = yt9Var.b2;
                                    if (u9bVar != null) {
                                        u9bVar.run();
                                        return;
                                    }
                                    return;
                                }
                                ef efVar = new ef(3, null, yt9Var.getContext());
                                cxc[] cxcVarArr = new cxc[1];
                                Context context = yt9Var.getContext();
                                int i2 = yt9Var.a;
                                z6c z6cVar = yt9Var.K0;
                                b98.d(context, i2, tL_starGiftUnique, 0L, null, true, z6cVar, new ut9(yt9Var, efVar, (byte) 0), new b61(yt9Var.c, z6cVar), new vt9(yt9Var, cxcVarArr, tL_starGiftUnique), new vt9(yt9Var, tL_starGiftUnique, cxcVarArr), new s69(cxcVarArr, (byte) 28), yt9Var.a2);
                                return;
                            }
                            return;
                        }
                        ef efVar2 = new ef(3, null, yt9Var.getContext());
                        efVar2.r(400L);
                        long e = yuc.h(yt9Var.a).e();
                        if (tL_starGiftUnique.resale_ton_only) {
                            klVar = kl.b;
                        } else {
                            klVar = kl.a;
                        }
                        kl klVar2 = klVar;
                        zfb.u(yt9Var.a, klVar2).E(tL_starGiftUnique, e, null, true, new bj8(yt9Var, efVar2, klVar2, tL_starGiftUnique, e));
                        return;
                    }
                } else {
                    ArrayList arrayList = xt9Var.c.l;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size) {
                            Object obj2 = arrayList.get(i3);
                            i3++;
                            savedStarGift = (TL_stars.SavedStarGift) obj2;
                            if (savedStarGift.gift == starGift) {
                                break;
                            }
                        } else {
                            savedStarGift = null;
                            break;
                        }
                    }
                    if (savedStarGift != null && savedStarGift.can_craft_at > 0 && savedStarGift.can_craft_at > ConnectionsManager.getInstance(yt9Var.a).getCurrentTime()) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(yt9Var.getContext());
                        alertDialog$Builder2.a.V = uo6.M0(2131749618, null);
                        alertDialog$Builder2.a.X = cn.W2(uo6.a0(null, null, 2131749619, uo6.x(savedStarGift.can_craft_at, true)));
                        y50.v(null, 2131747396, alertDialog$Builder2, null);
                        return;
                    }
                }
                yt9Var.c2.a(starGift);
                yt9Var.dismiss();
            }
        }
    }

    @Override
    public final void g(int i, int i2) {
        ho8 ho8Var = (ho8) this.b;
        vj7 vj7Var = ho8Var.e;
        ((io8) this.c).g(i, i2);
        TextView textView = ho8Var.b;
        if (i2 > 0) {
            textView.setText("+" + i2);
        } else {
            textView.setText(String.valueOf(i2));
        }
        if (textView.getTag() == null) {
            AnimatorSet animatorSet = ho8Var.d;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            textView.setTag(1);
            AnimatorSet animatorSet2 = new AnimatorSet();
            ho8Var.d = animatorSet2;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(textView, property, 1.0f), ObjectAnimator.ofFloat(ho8Var.a, property, 0.0f));
            ho8Var.d.setDuration(250L);
            ho8Var.d.setInterpolator(new DecelerateInterpolator());
            ho8Var.d.addListener(new a58(ho8Var, (byte) 12));
            ho8Var.d.start();
            return;
        }
        cn.r(vj7Var);
        cn.h3(vj7Var, 1000L);
    }

    @Override
    public final Object l(Object obj) {
        t19 t19Var = (t19) this.c;
        Void r8 = (Void) obj;
        PremiumPreviewFragment premiumPreviewFragment = ((u19) this.b).d.n;
        premiumPreviewFragment.r0.d(0, 0.0f, 0, t19Var.getMeasuredWidth(), -t19Var.getTier().h, premiumPreviewFragment.S);
        return premiumPreviewFragment.r0.f;
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        boolean z;
        boolean z2;
        sa9 sa9Var = (sa9) this.b;
        d81 d81Var = (d81) this.c;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        long j = ((TL_stars.SavedStarGift) ((yrc) obj).H).gift.id;
        if (sa9Var.k1 == j) {
            sa9Var.k1 = 0L;
            j = 0;
        } else {
            sa9Var.k1 = j;
        }
        if (j != 0) {
            z = true;
        } else {
            z = false;
        }
        d81Var.setEnabled(z);
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof ij8) {
                    ij8 ij8Var = (ij8) childAt;
                    if (sa9Var.k1 == ij8Var.getGiftId()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ij8Var.b(z2, true);
                }
            }
        }
    }

    @Override
    public final void onCameraInit() {
        dg9 dg9Var = (dg9) this.b;
        ((CameraView) this.c).animate().alpha(1.0f).setDuration(180L).start();
        if (!dg9Var.c0 && !dg9Var.l0 && !dg9Var.p0) {
            dg9Var.l0 = true;
            dg9Var.k0.postDelayed(dg9Var.C0, 150L);
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        sp8 sp8Var = (sp8) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        sp8Var.G0 = false;
        rk4.g(exc, true);
        if (Build.VERSION.SDK_INT >= 24 && (exc instanceof st7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && sp8Var.isAttachedToWindow()) {
            cn.h3(new vk8(sp8Var, bitmap, (byte) 3), 2000L);
        } else {
            sp8Var.H0 = true;
        }
    }

    @Override
    public final void run(long j) {
        TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = new TL_keyboard.TL_inlineButtonTypeUserProfile();
        tL_inlineButtonTypeUserProfile.user_id = j;
        ((xy9) this.b).a((String) this.c, tL_inlineButtonTypeUserProfile);
    }

    @Override
    public final boolean t(eq3 eq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, gjc gjcVar) {
        a29 a29Var = (a29) this.b;
        String str = (String) this.c;
        a29Var.getClass();
        long j = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            j = ((ps7) arrayList.get(i3)).a;
            a29Var.q1.getSendMessagesHelper().q0(cpa.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
        }
        eq3Var.finishFragment();
        wp0.h(j);
        return true;
    }

    @Override
    public final Object then(Task task) {
        yi4 yi4Var = (yi4) this.b;
        String str = (String) this.c;
        synchronized (yi4Var) {
            ((ru) yi4Var.c).remove(str);
        }
        return task;
    }

    @Override
    public final void u() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 25:
                ((vv9) obj2).i();
                ((uv9) obj).c2();
                return;
            default:
                i2a i2aVar = (i2a) obj2;
                l2a l2aVar = (l2a) obj;
                TL_iv.pageTableCell pagetablecell = l2aVar.b;
                if (pagetablecell != null) {
                    f2c.d(pagetablecell, l2aVar.a.getText());
                }
                hy9 hy9Var = i2aVar.I;
                if (hy9Var != null && i2aVar.a != null) {
                    hy9Var.a.f4();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean v(eq3 eq3Var) {
        return false;
    }

    @Override
    public final void y(ef efVar, int i) {
        ArrayList arrayList;
        TLRPC.EncryptedChat encryptedChat;
        int i2;
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 3:
                em8 em8Var = (em8) obj2;
                cn6 cn6Var = ((nvb) obj).E0;
                if (cn6Var != null) {
                    if (!cn6Var.w) {
                        TLMethod_phone_discardGroupCall tLMethod_phone_discardGroupCall = new TLMethod_phone_discardGroupCall();
                        tLMethod_phone_discardGroupCall.call = cn6Var.f;
                        ConnectionsManager.getInstance(cn6Var.e).sendRequest(tLMethod_phone_discardGroupCall, new zm6(cn6Var, (byte) 2));
                        cn6Var.h();
                        return;
                    }
                    return;
                }
                em8Var.x.o0();
                return;
            case 8:
                PhotoViewer photoViewer = ((dr8) obj2).b;
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.k2((ArrayList) obj);
                return;
            case 9:
                boolean[] zArr = (boolean[]) obj;
                PhotoViewer photoViewer2 = ((dr8) obj2).b;
                ct8 ct8Var = photoViewer2.d;
                ArrayList arrayList2 = photoViewer2.c7;
                ArrayList arrayList3 = photoViewer2.f7;
                ArrayList arrayList4 = photoViewer2.a7;
                ArrayList arrayList5 = photoViewer2.g7;
                ArrayList arrayList6 = photoViewer2.h7;
                if (!ct8Var.N()) {
                    photoViewer2.C(false, false);
                    return;
                } else if (!arrayList4.isEmpty()) {
                    int i4 = photoViewer2.R4;
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        qh7 qh7Var = (qh7) arrayList4.get(photoViewer2.R4);
                        if (qh7Var.B4()) {
                            photoViewer2.C(false, false);
                            ArrayList arrayList7 = new ArrayList();
                            int i5 = photoViewer2.w;
                            if (i5 != 0) {
                                arrayList7.add(Integer.valueOf(i5));
                            } else {
                                arrayList7.add(Integer.valueOf(qh7Var.i1()));
                            }
                            if (im3.B(qh7.E0(qh7Var.k)) && qh7Var.k.random_id != 0) {
                                ArrayList arrayList8 = new ArrayList();
                                arrayList8.add(Long.valueOf(qh7Var.k.random_id));
                                arrayList = arrayList8;
                                encryptedChat = cq7.w1(photoViewer2.X).c1(Integer.valueOf((int) (qh7.E0(qh7Var.k) & 4294967295L)));
                            } else {
                                arrayList = null;
                                encryptedChat = null;
                            }
                            cq7 w1 = cq7.w1(photoViewer2.X);
                            long E0 = qh7.E0(qh7Var.k);
                            int M1 = qh7.M1(qh7Var.k);
                            boolean z = zArr[0];
                            if (qh7Var.r1) {
                                i2 = 1;
                            } else {
                                if (qh7.p5(qh7Var.k)) {
                                    i3 = 9;
                                } else if (qh7.m4(qh7Var.k)) {
                                    i3 = 5;
                                }
                                i2 = i3;
                            }
                            w1.X(arrayList7, arrayList, encryptedChat, E0, M1, z, i2);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (!arrayList6.isEmpty()) {
                    int i6 = photoViewer2.R4;
                    if (i6 >= 0 && i6 < arrayList6.size()) {
                        TLRPC.Message message = (TLRPC.Message) arrayList3.get(photoViewer2.R4);
                        if (message != null) {
                            ArrayList arrayList9 = new ArrayList();
                            arrayList9.add(Integer.valueOf(message.id));
                            cq7.w1(photoViewer2.X).X(arrayList9, null, null, qh7.E0(message), message.quick_reply_shortcut_id, true, 0);
                            v28.f(photoViewer2.X).k(42, new Object[0]);
                        }
                        if (photoViewer2.M0()) {
                            int i7 = (photoViewer2.B5 > 0L ? 1 : (photoViewer2.B5 == 0L ? 0 : -1));
                            int i8 = photoViewer2.X;
                            if (i7 > 0) {
                                cq7.w1(i8).k0(null);
                            } else {
                                cq7.w1(i8).z(-photoViewer2.B5, null, null, null, null, 0.0d, null, null, null, null);
                            }
                            photoViewer2.C(false, false);
                            return;
                        }
                        TLRPC.Photo photo = (TLRPC.Photo) arrayList6.get(photoViewer2.R4);
                        if (photo != null) {
                            TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                            tL_inputPhoto.id = photo.id;
                            tL_inputPhoto.access_hash = photo.access_hash;
                            byte[] bArr = photo.file_reference;
                            tL_inputPhoto.file_reference = bArr;
                            if (bArr == null) {
                                tL_inputPhoto.file_reference = new byte[0];
                            }
                            if (photoViewer2.B5 > 0) {
                                cq7.w1(photoViewer2.X).k0(tL_inputPhoto);
                            }
                            qs7 a0 = qs7.a0(photoViewer2.X);
                            a0.a.b(new vq7(a0, photoViewer2.B5, photo.id, (byte) 0));
                            arrayList2.remove(photoViewer2.R4);
                            photoViewer2.e7.remove(photoViewer2.R4);
                            photoViewer2.d7.remove(photoViewer2.R4);
                            arrayList3.remove(photoViewer2.R4);
                            arrayList6.remove(photoViewer2.R4);
                            if (arrayList2.isEmpty()) {
                                photoViewer2.C(false, false);
                            } else {
                                int i9 = photoViewer2.R4;
                                if (i9 >= arrayList6.size()) {
                                    i9 = arrayList6.size() - 1;
                                }
                                photoViewer2.R4 = -1;
                                photoViewer2.L1(i9);
                            }
                            if (message == null) {
                                v28.f(photoViewer2.X).k(42, new Object[0]);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                } else if (!arrayList5.isEmpty() && photoViewer2.d != null) {
                    arrayList5.remove(photoViewer2.R4);
                    photoViewer2.d.A(photoViewer2.R4);
                    if (arrayList5.isEmpty()) {
                        photoViewer2.C(false, false);
                        return;
                    }
                    int i10 = photoViewer2.R4;
                    if (i10 >= arrayList5.size()) {
                        i10 = arrayList5.size() - 1;
                    }
                    photoViewer2.R4 = -1;
                    photoViewer2.L1(i10);
                    return;
                } else {
                    return;
                }
            case 14:
                ((PrivacyControlActivity) obj2).F0();
                ((SharedPreferences) obj).edit().putBoolean("privacyAlertShowed", true).commit();
                return;
            case 15:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                TLMethod_payments_clearSavedInfo tLMethod_payments_clearSavedInfo = new TLMethod_payments_clearSavedInfo();
                boolean[] zArr2 = privacySettingsActivity.d0;
                tLMethod_payments_clearSavedInfo.credentials = zArr2[1];
                tLMethod_payments_clearSavedInfo.info = zArr2[0];
                privacySettingsActivity.getUserConfig().y = null;
                privacySettingsActivity.getUserConfig().u(false);
                privacySettingsActivity.getConnectionsManager().sendRequest(tLMethod_payments_clearSavedInfo, new ao7(privacySettingsActivity, (a4c) obj, (byte) 13));
                return;
            case 16:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj2).T2((hl2[]) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList10 = new ArrayList();
                arrayList10.add(user);
                ProfileActivity profileActivity = ((n79) obj2).b;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity.getContactsController().i(arrayList10, true);
                user.contact = false;
                profileActivity.w4(false, false);
                return;
        }
    }

    public nk8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void x(View view, float f, float f2) {
    }
}
