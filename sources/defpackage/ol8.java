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
public final class ol8 implements NativeLifecycleLock.NativePointerCallable, ftb, we, ip8, OnFailureListener, cl, l45, aq3, wcb, iyc, CameraView.CameraViewDelegate, Continuation, jo9, r04, n0a, ow7 {
    public final byte a;
    public final Object b;
    public final Object c;

    public ol8(py8 py8Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, ArrayList arrayList) {
        this.a = (byte) 11;
        this.b = py8Var;
        this.c = tL_messageMediaPoll;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        py8 py8Var = (py8) this.b;
        switch (b) {
            case 10:
                xy8 xy8Var = py8Var.a;
                xy8Var.i0.a((TLRPC.TL_messageMediaToDo) obj);
                xy8Var.finishFragment();
                return;
            default:
                xy8 xy8Var2 = py8Var.a;
                xy8Var2.i0.a((TLRPC.TL_messageMediaPoll) obj);
                xy8Var2.finishFragment();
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
        ob9 ob9Var = (ob9) this.b;
        ob9Var.e.l.remove((TL_stars.SavedStarGift) this.c);
        ob9Var.g(true);
        int i = ob9Var.b;
        int i2 = (j > hwc.h(i).e() ? 1 : (j == hwc.h(i).e() ? 0 : -1));
        dza dzaVar = ob9Var.a;
        if (i2 == 0) {
            d61 b0 = d61.b0(dzaVar.a);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = xo6.M0(2131752830, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            w51 O = b0.O(document, M0, xo6.a0(null, null, 2131752831, yz6.k(tL_starGiftUnique.num, ',', sb)));
            O.s = false;
            O.j();
        } else {
            w51 O2 = d61.b0(dzaVar.a).O(tL_starGiftUnique.getDocument(), xo6.M0(2131752828, null), xo6.a0(null, null, 2131752829, km3.r(i, j)));
            O2.s = false;
            O2.j();
        }
        LaunchActivity launchActivity = LaunchActivity.O1;
        if (launchActivity != null) {
            launchActivity.z0.c(true);
        }
    }

    @Override
    public final void b(Canvas canvas) {
        View view = (View) this.c;
        s2a s2aVar = ((m2a) this.b).c0;
        AtomicReference atomicReference = s2aVar.H;
        StaticLayout staticLayout = s2aVar.b;
        ArrayList arrayList = s2aVar.x;
        y8b.g(view, false, -1, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        co.drawAnimatedEmojis(canvas, s2aVar.b, s2aVar.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override
    public final void c(utb utbVar, boolean z, boolean z2, boolean z3, boolean z4, TLRPC.InputPeer inputPeer, int i, rpb rpbVar, adb adbVar) {
        boolean z5;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                jn8 jn8Var = (jn8) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                TLMethod_stories_editStory tLMethod_stories_editStory = new TLMethod_stories_editStory();
                tLMethod_stories_editStory.peer = pq7.v1(jn8Var.g2).m1(storyItem.dialogId);
                tLMethod_stories_editStory.id = storyItem.id;
                tLMethod_stories_editStory.flags |= 4;
                tLMethod_stories_editStory.privacy_rules = utbVar.b;
                ConnectionsManager.getInstance(jn8Var.g2).sendRequest(tLMethod_stories_editStory, new ww0(jn8Var, rpbVar, storyItem, utbVar, (byte) 15));
                return;
            default:
                en8 en8Var = (en8) obj2;
                wtb wtbVar = (wtb) obj;
                jn8 jn8Var2 = en8Var.x;
                in8 in8Var = jn8Var2.s1;
                TL_stories.StoryItem storyItem2 = in8Var.a;
                if (storyItem2 != null && storyItem2.pinned) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5 != z3) {
                    pq7.v1(jn8Var2.g2).R1().r0(jn8Var2.f1, jn8Var2.Z0, z3, null);
                }
                TL_stories.StoryItem storyItem3 = in8Var.a;
                if (storyItem3 != null) {
                    TLRPC.MessageMedia messageMedia = storyItem3.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
                        togglegroupcallsettings.call = inputGroupCall;
                        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
                        togglegroupcallsettings.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(jn8Var2.g2).sendRequest(togglegroupcallsettings, new al7(en8Var, wtbVar, (byte) 10));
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
                ok4.I(photoViewer.X);
                return ok4.M((TLObject) obj, null, true, true);
            default:
                Drawable[] drawableArr2 = PhotoViewer.i9;
                ok4.I(photoViewer.X);
                return ok4.P((TLRPC.Message) obj, false, true);
        }
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        TL_stars.SavedStarGift savedStarGift;
        kl klVar;
        yu9 yu9Var = (yu9) this.b;
        xu9 xu9Var = (xu9) this.c;
        htc G = yu9Var.g2.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof TL_stars.StarGift) {
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                boolean z = G.s;
                if (!TextUtils.isEmpty(starGift.gift_address) && yu9Var.f2 && !pq7.v1(yu9Var.a).r4.y.f) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yu9Var.K0, yu9Var.getContext());
                    alertDialog$Builder.a.V = xo6.M0(2131749659, null);
                    alertDialog$Builder.a.X = xo6.M0(2131749660, null);
                    y50.v(null, 2131747393, alertDialog$Builder, null);
                    return;
                }
                if (z) {
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) G.H;
                        if (z98.p(tL_starGiftUnique)) {
                            if (!yu9Var.Z1) {
                                if (!pq7.v1(yu9Var.a).r4.B0.f) {
                                    yu9Var.dismiss();
                                    tab tabVar = yu9Var.b2;
                                    if (tabVar != null) {
                                        tabVar.run();
                                        return;
                                    }
                                    return;
                                }
                                ef efVar = new ef(3, null, yu9Var.getContext());
                                kyc[] kycVarArr = new kyc[1];
                                Context context = yu9Var.getContext();
                                int i2 = yu9Var.a;
                                h8c h8cVar = yu9Var.K0;
                                z98.d(context, i2, tL_starGiftUnique, 0L, null, true, h8cVar, new vh9(yu9Var, efVar, (byte) 1), new d61(yu9Var.c, h8cVar), new vu9(yu9Var, kycVarArr, tL_starGiftUnique), new vu9(yu9Var, tL_starGiftUnique, kycVarArr), new h99(kycVarArr, (byte) 26), yu9Var.a2);
                                return;
                            }
                            return;
                        }
                        ef efVar2 = new ef(3, null, yu9Var.getContext());
                        efVar2.r(400L);
                        long e = hwc.h(yu9Var.a).e();
                        if (tL_starGiftUnique.resale_ton_only) {
                            klVar = kl.b;
                        } else {
                            klVar = kl.a;
                        }
                        kl klVar2 = klVar;
                        ygb.u(yu9Var.a, klVar2).E(tL_starGiftUnique, e, null, true, new dk8(yu9Var, efVar2, klVar2, tL_starGiftUnique, e));
                        return;
                    }
                } else {
                    ArrayList arrayList = xu9Var.c.l;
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
                    if (savedStarGift != null && savedStarGift.can_craft_at > 0 && savedStarGift.can_craft_at > ConnectionsManager.getInstance(yu9Var.a).getCurrentTime()) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(yu9Var.getContext());
                        alertDialog$Builder2.a.V = xo6.M0(2131749619, null);
                        alertDialog$Builder2.a.X = cn.W2(xo6.a0(null, null, 2131749620, xo6.x(savedStarGift.can_craft_at, true)));
                        y50.v(null, 2131747393, alertDialog$Builder2, null);
                        return;
                    }
                }
                yu9Var.c2.a(starGift);
                yu9Var.dismiss();
            }
        }
    }

    @Override
    public final void h(int i, int i2) {
        hp8 hp8Var = (hp8) this.b;
        kk7 kk7Var = hp8Var.e;
        ((ip8) this.c).h(i, i2);
        TextView textView = hp8Var.b;
        if (i2 > 0) {
            textView.setText("+" + i2);
        } else {
            textView.setText(String.valueOf(i2));
        }
        if (textView.getTag() == null) {
            AnimatorSet animatorSet = hp8Var.d;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            textView.setTag(1);
            AnimatorSet animatorSet2 = new AnimatorSet();
            hp8Var.d = animatorSet2;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(textView, property, 1.0f), ObjectAnimator.ofFloat(hp8Var.a, property, 0.0f));
            hp8Var.d.setDuration(250L);
            hp8Var.d.setInterpolator(new DecelerateInterpolator());
            hp8Var.d.addListener(new o58(hp8Var, (byte) 12));
            hp8Var.d.start();
            return;
        }
        cn.r(kk7Var);
        cn.h3(kk7Var, 1000L);
    }

    @Override
    public final Object l(Object obj) {
        t29 t29Var = (t29) this.c;
        Void r8 = (Void) obj;
        PremiumPreviewFragment premiumPreviewFragment = ((u29) this.b).d.n;
        premiumPreviewFragment.r0.d(0, 0.0f, 0, t29Var.getMeasuredWidth(), -t29Var.getTier().h, premiumPreviewFragment.S);
        return premiumPreviewFragment.r0.f;
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        boolean z;
        boolean z2;
        rb9 rb9Var = (rb9) this.b;
        f81 f81Var = (f81) this.c;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        long j = ((TL_stars.SavedStarGift) ((htc) obj).H).gift.id;
        if (rb9Var.k1 == j) {
            rb9Var.k1 = 0L;
            j = 0;
        } else {
            rb9Var.k1 = j;
        }
        if (j != 0) {
            z = true;
        } else {
            z = false;
        }
        f81Var.setEnabled(z);
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof kk8) {
                    kk8 kk8Var = (kk8) childAt;
                    if (rb9Var.k1 == kk8Var.getGiftId()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    kk8Var.b(z2, true);
                }
            }
        }
    }

    @Override
    public final void onCameraInit() {
        eh9 eh9Var = (eh9) this.b;
        ((CameraView) this.c).animate().alpha(1.0f).setDuration(180L).start();
        if (!eh9Var.c0 && !eh9Var.l0 && !eh9Var.p0) {
            eh9Var.l0 = true;
            eh9Var.k0.postDelayed(eh9Var.C0, 150L);
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        sq8 sq8Var = (sq8) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        sq8Var.G0 = false;
        tk4.g(exc, true);
        if (Build.VERSION.SDK_INT >= 24 && (exc instanceof gu7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && sq8Var.isAttachedToWindow()) {
            cn.h3(new bj8(sq8Var, bitmap, (byte) 6), 2000L);
        } else {
            sq8Var.H0 = true;
        }
    }

    @Override
    public final void run(long j) {
        TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = new TL_keyboard.TL_inlineButtonTypeUserProfile();
        tL_inlineButtonTypeUserProfile.user_id = j;
        ((yz9) this.b).a((String) this.c, tL_inlineButtonTypeUserProfile);
    }

    @Override
    public final boolean t(gq3 gq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, qkc qkcVar) {
        a39 a39Var = (a39) this.b;
        String str = (String) this.c;
        a39Var.getClass();
        long j = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            j = ((dt7) arrayList.get(i3)).a;
            a39Var.q1.getSendMessagesHelper().q0(cqa.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
        }
        gq3Var.finishFragment();
        xp0.h(j);
        return true;
    }

    @Override
    public final Object then(Task task) {
        aj4 aj4Var = (aj4) this.b;
        String str = (String) this.c;
        synchronized (aj4Var) {
            ((ru) aj4Var.c).remove(str);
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
                ((vw9) obj2).i();
                ((uw9) obj).c2();
                return;
            default:
                j3a j3aVar = (j3a) obj2;
                m3a m3aVar = (m3a) obj;
                TL_iv.pageTableCell pagetablecell = m3aVar.b;
                if (pagetablecell != null) {
                    l3c.d(pagetablecell, m3aVar.a.getText());
                }
                jz9 jz9Var = j3aVar.I;
                if (jz9Var != null && j3aVar.a != null) {
                    jz9Var.a.e4();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean v(gq3 gq3Var) {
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
                en8 en8Var = (en8) obj2;
                fn6 fn6Var = ((lwb) obj).E0;
                if (fn6Var != null) {
                    if (!fn6Var.w) {
                        TLMethod_phone_discardGroupCall tLMethod_phone_discardGroupCall = new TLMethod_phone_discardGroupCall();
                        tLMethod_phone_discardGroupCall.call = fn6Var.f;
                        ConnectionsManager.getInstance(fn6Var.e).sendRequest(tLMethod_phone_discardGroupCall, new cn6(fn6Var, (byte) 2));
                        fn6Var.h();
                        return;
                    }
                    return;
                }
                en8Var.x.o0();
                return;
            case 8:
                PhotoViewer photoViewer = ((ds8) obj2).b;
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.k2((ArrayList) obj);
                return;
            case 9:
                boolean[] zArr = (boolean[]) obj;
                PhotoViewer photoViewer2 = ((ds8) obj2).b;
                cu8 cu8Var = photoViewer2.d;
                ArrayList arrayList2 = photoViewer2.c7;
                ArrayList arrayList3 = photoViewer2.f7;
                ArrayList arrayList4 = photoViewer2.a7;
                ArrayList arrayList5 = photoViewer2.g7;
                ArrayList arrayList6 = photoViewer2.h7;
                if (!cu8Var.N()) {
                    photoViewer2.C(false, false);
                    return;
                } else if (!arrayList4.isEmpty()) {
                    int i4 = photoViewer2.R4;
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        fi7 fi7Var = (fi7) arrayList4.get(photoViewer2.R4);
                        if (fi7Var.B4()) {
                            photoViewer2.C(false, false);
                            ArrayList arrayList7 = new ArrayList();
                            int i5 = photoViewer2.w;
                            if (i5 != 0) {
                                arrayList7.add(Integer.valueOf(i5));
                            } else {
                                arrayList7.add(Integer.valueOf(fi7Var.i1()));
                            }
                            if (km3.B(fi7.E0(fi7Var.k)) && fi7Var.k.random_id != 0) {
                                ArrayList arrayList8 = new ArrayList();
                                arrayList8.add(Long.valueOf(fi7Var.k.random_id));
                                arrayList = arrayList8;
                                encryptedChat = pq7.v1(photoViewer2.X).b1(Integer.valueOf((int) (fi7.E0(fi7Var.k) & 4294967295L)));
                            } else {
                                arrayList = null;
                                encryptedChat = null;
                            }
                            pq7 v1 = pq7.v1(photoViewer2.X);
                            long E0 = fi7.E0(fi7Var.k);
                            int M1 = fi7.M1(fi7Var.k);
                            boolean z = zArr[0];
                            if (fi7Var.r1) {
                                i2 = 1;
                            } else {
                                if (fi7.p5(fi7Var.k)) {
                                    i3 = 9;
                                } else if (fi7.m4(fi7Var.k)) {
                                    i3 = 5;
                                }
                                i2 = i3;
                            }
                            v1.X(arrayList7, arrayList, encryptedChat, E0, M1, z, i2);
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
                            pq7.v1(photoViewer2.X).X(arrayList9, null, null, fi7.E0(message), message.quick_reply_shortcut_id, true, 0);
                            j38.f(photoViewer2.X).k(42, new Object[0]);
                        }
                        if (photoViewer2.M0()) {
                            int i7 = (photoViewer2.B5 > 0L ? 1 : (photoViewer2.B5 == 0L ? 0 : -1));
                            int i8 = photoViewer2.X;
                            if (i7 > 0) {
                                pq7.v1(i8).j0(null);
                            } else {
                                pq7.v1(i8).z(-photoViewer2.B5, null, null, null, null, 0.0d, null, null, null, null);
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
                                pq7.v1(photoViewer2.X).j0(tL_inputPhoto);
                            }
                            et7 a0 = et7.a0(photoViewer2.X);
                            a0.a.b(new jr7(a0, photoViewer2.B5, photo.id, (byte) 0));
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
                                j38.f(photoViewer2.X).k(42, new Object[0]);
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
                privacySettingsActivity.getConnectionsManager().sendRequest(tLMethod_payments_clearSavedInfo, new al7(privacySettingsActivity, (g5c) obj, (byte) 14));
                return;
            case 16:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj2).T2((jl2[]) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList10 = new ArrayList();
                arrayList10.add(user);
                ProfileActivity profileActivity = ((k89) obj2).b;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity.getContactsController().i(arrayList10, true);
                user.contact = false;
                profileActivity.w4(false, false);
                return;
        }
    }

    public ol8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void x(View view, float f, float f2) {
    }
}
