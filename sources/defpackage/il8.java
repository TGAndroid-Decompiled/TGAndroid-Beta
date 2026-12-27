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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.webrtc.AudioSource;
import org.webrtc.AudioTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.VideoSource;
import org.webrtc.VideoTrack;
public final class il8 implements NativeLifecycleLock.NativePointerCallable, ysb, ve, ep8, OnFailureListener, bl, g45, tp3, pcb, ohe, CameraView.CameraViewDelegate, Continuation, do9, m04, g0a, kw7 {
    public final byte a;
    public final Object b;
    public final Object c;

    public il8(ky8 ky8Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, ArrayList arrayList) {
        this.a = (byte) 12;
        this.c = ky8Var;
        this.b = tL_messageMediaPoll;
    }

    @Override
    public final void D(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.b;
        ky8 ky8Var = (ky8) this.c;
        switch (b) {
            case 11:
                sy8 sy8Var = ky8Var.a;
                sy8Var.i0.a((TLRPC.TL_messageMediaToDo) obj);
                sy8Var.finishFragment();
                return;
            default:
                sy8 sy8Var2 = ky8Var.a;
                sy8Var2.i0.a((TLRPC.TL_messageMediaPoll) obj);
                sy8Var2.finishFragment();
                return;
        }
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        kb9 kb9Var = (kb9) this.c;
        kb9Var.e.l.remove((TL_stars.SavedStarGift) this.b);
        kb9Var.g(true);
        int i = kb9Var.b;
        int i2 = (j > mfe.h(i).e() ? 1 : (j == mfe.h(i).e() ? 0 : -1));
        uya uyaVar = kb9Var.a;
        if (i2 == 0) {
            x51 b0 = x51.b0(uyaVar.a);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = qo6.M0(2131752830, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            q51 O = b0.O(document, M0, qo6.a0(null, null, 2131752831, qz6.l(tL_starGiftUnique.num, ',', sb)));
            O.s = false;
            O.j();
        } else {
            q51 O2 = x51.b0(uyaVar.a).O(tL_starGiftUnique.getDocument(), qo6.M0(2131752828, null), qo6.a0(null, null, 2131752829, dm3.r(i, j)));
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
        View view = (View) this.b;
        l2a l2aVar = ((f2a) this.c).c0;
        AtomicReference atomicReference = l2aVar.H;
        StaticLayout staticLayout = l2aVar.b;
        ArrayList arrayList = l2aVar.x;
        r8b.g(view, false, -1, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        ao.drawAnimatedEmojis(canvas, l2aVar.b, l2aVar.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override
    public final void c(ntb ntbVar, boolean z, boolean z2, boolean z3, boolean z4, TLRPC.InputPeer inputPeer, int i, lpb lpbVar, tcb tcbVar) {
        boolean z5;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 2:
                fn8 fn8Var = (fn8) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                gid gidVar = new gid();
                gidVar.peer = kq7.w1(fn8Var.g2).n1(storyItem.dialogId);
                gidVar.id = storyItem.id;
                gidVar.flags |= 4;
                gidVar.privacy_rules = ntbVar.b;
                ConnectionsManager.getInstance(fn8Var.g2).sendRequest(gidVar, new rw0(fn8Var, lpbVar, storyItem, ntbVar, (byte) 15));
                return;
            default:
                an8 an8Var = (an8) obj2;
                ptb ptbVar = (ptb) obj;
                fn8 fn8Var2 = an8Var.x;
                en8 en8Var = fn8Var2.s1;
                TL_stories.StoryItem storyItem2 = en8Var.a;
                if (storyItem2 != null && storyItem2.pinned) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5 != z3) {
                    kq7.w1(fn8Var2.g2).S1().r0(fn8Var2.f1, fn8Var2.Z0, z3, null);
                }
                TL_stories.StoryItem storyItem3 = en8Var.a;
                if (storyItem3 != null) {
                    TLRPC.MessageMedia messageMedia = storyItem3.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        ?? tLMethod = new TLMethod();
                        tLMethod.call = inputGroupCall;
                        tLMethod.messages_enabled = Boolean.valueOf(z);
                        tLMethod.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(fn8Var2.g2).sendRequest(tLMethod, new pk7(an8Var, ptbVar, (byte) 10));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final Object call(long j) {
        AudioTrack lambda$createAudioTrack$7;
        VideoTrack lambda$createVideoTrack$4;
        switch (this.a) {
            case 0:
                lambda$createAudioTrack$7 = PeerConnectionFactory.lambda$createAudioTrack$7((AudioSource) this.c, (String) this.b, j);
                return lambda$createAudioTrack$7;
            default:
                lambda$createVideoTrack$4 = PeerConnectionFactory.lambda$createVideoTrack$4((VideoSource) this.c, (String) this.b, j);
                return lambda$createVideoTrack$4;
        }
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        TL_stars.SavedStarGift savedStarGift;
        il ilVar;
        tu9 tu9Var = (tu9) this.c;
        su9 su9Var = (su9) this.b;
        lce G = tu9Var.g2.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof TL_stars.StarGift) {
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                boolean z = G.s;
                if (!TextUtils.isEmpty(starGift.gift_address) && tu9Var.f2 && !kq7.w1(tu9Var.a).r4.z.f) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tu9Var.K0, tu9Var.getContext());
                    alertDialog$Builder.a.V = qo6.M0(2131749658, null);
                    alertDialog$Builder.a.X = qo6.M0(2131749659, null);
                    w50.v(null, 2131747396, alertDialog$Builder, null);
                    return;
                }
                if (z) {
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) G.H;
                        if (u98.p(tL_starGiftUnique)) {
                            if (!tu9Var.Z1) {
                                if (!kq7.w1(tu9Var.a).r4.D0.f) {
                                    tu9Var.dismiss();
                                    mab mabVar = tu9Var.b2;
                                    if (mabVar != null) {
                                        mabVar.run();
                                        return;
                                    }
                                    return;
                                }
                                df dfVar = new df(3, null, tu9Var.getContext());
                                qhe[] qheVarArr = new qhe[1];
                                Context context = tu9Var.getContext();
                                int i2 = tu9Var.a;
                                krd krdVar = tu9Var.K0;
                                u98.d(context, i2, tL_starGiftUnique, 0L, null, true, krdVar, new pu9(tu9Var, dfVar, (byte) 0), new x51(tu9Var.c, krdVar), new qu9(tu9Var, qheVarArr, tL_starGiftUnique), new qu9(tu9Var, tL_starGiftUnique, qheVarArr), new d99(qheVarArr, (byte) 26), tu9Var.a2);
                                return;
                            }
                            return;
                        }
                        df dfVar2 = new df(3, null, tu9Var.getContext());
                        dfVar2.r(400L);
                        long e = mfe.h(tu9Var.a).e();
                        if (tL_starGiftUnique.resale_ton_only) {
                            ilVar = il.b;
                        } else {
                            ilVar = il.a;
                        }
                        il ilVar2 = ilVar;
                        sgb.u(tu9Var.a, ilVar2).E(tL_starGiftUnique, e, null, true, new yj8(tu9Var, dfVar2, ilVar2, tL_starGiftUnique, e));
                        return;
                    }
                } else {
                    ArrayList arrayList = su9Var.c.l;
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
                    if (savedStarGift != null && savedStarGift.can_craft_at > 0 && savedStarGift.can_craft_at > ConnectionsManager.getInstance(tu9Var.a).getCurrentTime()) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(tu9Var.getContext());
                        alertDialog$Builder2.a.V = qo6.M0(2131749618, null);
                        alertDialog$Builder2.a.X = an.X2(qo6.a0(null, null, 2131749619, qo6.x(savedStarGift.can_craft_at, true)));
                        w50.v(null, 2131747396, alertDialog$Builder2, null);
                        return;
                    }
                }
                tu9Var.c2.a(starGift);
                tu9Var.dismiss();
            }
        }
    }

    public final File e() {
        byte b = this.a;
        Object obj = this.b;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        switch (b) {
            case 7:
                Drawable[] drawableArr = PhotoViewer.i9;
                hk4.I(photoViewer.X);
                return hk4.M((TLObject) obj, null, true, true);
            default:
                Drawable[] drawableArr2 = PhotoViewer.i9;
                hk4.I(photoViewer.X);
                return hk4.P((TLRPC.Message) obj, false, true);
        }
    }

    @Override
    public final void h() {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 26:
                ((ow9) obj2).i();
                ((nw9) obj).f2();
                return;
            default:
                c3a c3aVar = (c3a) obj2;
                f3a f3aVar = (f3a) obj;
                TL_iv.pageTableCell pagetablecell = f3aVar.b;
                if (pagetablecell != null) {
                    qmd.d(pagetablecell, f3aVar.a.getText());
                }
                cz9 cz9Var = c3aVar.I;
                if (cz9Var != null && c3aVar.a != null) {
                    cz9Var.a.f4();
                    return;
                }
                return;
        }
    }

    @Override
    public final void i(int i, int i2) {
        dp8 dp8Var = (dp8) this.c;
        ak7 ak7Var = dp8Var.e;
        ((ep8) this.b).i(i, i2);
        TextView textView = dp8Var.b;
        if (i2 > 0) {
            textView.setText("+" + i2);
        } else {
            textView.setText(String.valueOf(i2));
        }
        if (textView.getTag() == null) {
            AnimatorSet animatorSet = dp8Var.d;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            textView.setTag(1);
            AnimatorSet animatorSet2 = new AnimatorSet();
            dp8Var.d = animatorSet2;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(textView, property, 1.0f), ObjectAnimator.ofFloat(dp8Var.a, property, 0.0f));
            dp8Var.d.setDuration(250L);
            dp8Var.d.setInterpolator(new DecelerateInterpolator());
            dp8Var.d.addListener(new j58(dp8Var, (byte) 12));
            dp8Var.d.start();
            return;
        }
        an.r(ak7Var);
        an.i3(ak7Var, 1000L);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        boolean z;
        boolean z2;
        nb9 nb9Var = (nb9) this.c;
        z71 z71Var = (z71) this.b;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        long j = ((TL_stars.SavedStarGift) ((lce) obj).H).gift.id;
        if (nb9Var.k1 == j) {
            nb9Var.k1 = 0L;
            j = 0;
        } else {
            nb9Var.k1 = j;
        }
        if (j != 0) {
            z = true;
        } else {
            z = false;
        }
        z71Var.setEnabled(z);
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof fk8) {
                    fk8 fk8Var = (fk8) childAt;
                    if (nb9Var.k1 == fk8Var.getGiftId()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    fk8Var.b(z2, true);
                }
            }
        }
    }

    @Override
    public final Object k(Object obj) {
        p29 p29Var = (p29) this.b;
        Void r8 = (Void) obj;
        PremiumPreviewFragment premiumPreviewFragment = ((q29) this.c).d.n;
        premiumPreviewFragment.r0.d(0, 0.0f, 0, p29Var.getMeasuredWidth(), -p29Var.getTier().h, premiumPreviewFragment.S);
        return premiumPreviewFragment.r0.f;
    }

    @Override
    public final void o(df dfVar, int i) {
        ArrayList arrayList;
        TLRPC.EncryptedChat encryptedChat;
        int i2;
        byte b = this.a;
        int i3 = 0;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 4:
                an8 an8Var = (an8) obj2;
                ym6 ym6Var = ((ewb) obj).E0;
                if (ym6Var != null) {
                    if (!ym6Var.w) {
                        ?? tLMethod = new TLMethod();
                        tLMethod.call = ym6Var.f;
                        ConnectionsManager.getInstance(ym6Var.e).sendRequest(tLMethod, new vm6(ym6Var, (byte) 2));
                        ym6Var.h();
                        return;
                    }
                    return;
                }
                an8Var.x.o0();
                return;
            case 9:
                PhotoViewer photoViewer = ((yr8) obj2).b;
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.k2((ArrayList) obj);
                return;
            case 10:
                boolean[] zArr = (boolean[]) obj;
                PhotoViewer photoViewer2 = ((yr8) obj2).b;
                yt8 yt8Var = photoViewer2.d;
                ArrayList arrayList2 = photoViewer2.c7;
                ArrayList arrayList3 = photoViewer2.f7;
                ArrayList arrayList4 = photoViewer2.a7;
                ArrayList arrayList5 = photoViewer2.g7;
                ArrayList arrayList6 = photoViewer2.h7;
                if (!yt8Var.N()) {
                    photoViewer2.B(false, false);
                    return;
                } else if (!arrayList4.isEmpty()) {
                    int i4 = photoViewer2.R4;
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        vh7 vh7Var = (vh7) arrayList4.get(photoViewer2.R4);
                        if (vh7Var.B4()) {
                            photoViewer2.B(false, false);
                            ArrayList arrayList7 = new ArrayList();
                            int i5 = photoViewer2.w;
                            if (i5 != 0) {
                                arrayList7.add(Integer.valueOf(i5));
                            } else {
                                arrayList7.add(Integer.valueOf(vh7Var.i1()));
                            }
                            if (dm3.B(vh7.E0(vh7Var.k)) && vh7Var.k.random_id != 0) {
                                ArrayList arrayList8 = new ArrayList();
                                arrayList8.add(Long.valueOf(vh7Var.k.random_id));
                                arrayList = arrayList8;
                                encryptedChat = kq7.w1(photoViewer2.X).c1(Integer.valueOf((int) (vh7.E0(vh7Var.k) & 4294967295L)));
                            } else {
                                arrayList = null;
                                encryptedChat = null;
                            }
                            kq7 w1 = kq7.w1(photoViewer2.X);
                            long E0 = vh7.E0(vh7Var.k);
                            int M1 = vh7.M1(vh7Var.k);
                            boolean z = zArr[0];
                            if (vh7Var.r1) {
                                i2 = 1;
                            } else {
                                if (vh7.p5(vh7Var.k)) {
                                    i3 = 9;
                                } else if (vh7.m4(vh7Var.k)) {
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
                            kq7.w1(photoViewer2.X).X(arrayList9, null, null, vh7.E0(message), message.quick_reply_shortcut_id, true, 0);
                            e38.f(photoViewer2.X).k(42, new Object[0]);
                        }
                        if (photoViewer2.M0()) {
                            int i7 = (photoViewer2.B5 > 0L ? 1 : (photoViewer2.B5 == 0L ? 0 : -1));
                            int i8 = photoViewer2.X;
                            if (i7 > 0) {
                                kq7.w1(i8).k0(null);
                            } else {
                                kq7.w1(i8).z(-photoViewer2.B5, null, null, null, null, 0.0d, null, null, null, null);
                            }
                            photoViewer2.B(false, false);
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
                                kq7.w1(photoViewer2.X).k0(tL_inputPhoto);
                            }
                            at7 b0 = at7.b0(photoViewer2.X);
                            b0.a.b(new er7(b0, photoViewer2.B5, photo.id, (byte) 0));
                            arrayList2.remove(photoViewer2.R4);
                            photoViewer2.e7.remove(photoViewer2.R4);
                            photoViewer2.d7.remove(photoViewer2.R4);
                            arrayList3.remove(photoViewer2.R4);
                            arrayList6.remove(photoViewer2.R4);
                            if (arrayList2.isEmpty()) {
                                photoViewer2.B(false, false);
                            } else {
                                int i9 = photoViewer2.R4;
                                if (i9 >= arrayList6.size()) {
                                    i9 = arrayList6.size() - 1;
                                }
                                photoViewer2.R4 = -1;
                                photoViewer2.L1(i9);
                            }
                            if (message == null) {
                                e38.f(photoViewer2.X).k(42, new Object[0]);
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
                        photoViewer2.B(false, false);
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
            case 15:
                ((PrivacyControlActivity) obj2).F0();
                ((SharedPreferences) obj).edit().putBoolean("privacyAlertShowed", true).commit();
                return;
            case 16:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                ?? tLMethod2 = new TLMethod();
                boolean[] zArr2 = privacySettingsActivity.d0;
                tLMethod2.credentials = zArr2[1];
                tLMethod2.info = zArr2[0];
                privacySettingsActivity.getUserConfig().y = null;
                privacySettingsActivity.getUserConfig().u(false);
                privacySettingsActivity.getConnectionsManager().sendRequest(tLMethod2, new pk7(privacySettingsActivity, (lod) obj, (byte) 14));
                return;
            case 17:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj2).T2((al2[]) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList10 = new ArrayList();
                arrayList10.add(user);
                ProfileActivity profileActivity = ((i89) obj2).b;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity.getContactsController().i(arrayList10, true);
                user.contact = false;
                profileActivity.w4(false, false);
                return;
        }
    }

    @Override
    public final void onCameraInit() {
        zg9 zg9Var = (zg9) this.c;
        ((CameraView) this.b).animate().alpha(1.0f).setDuration(180L).start();
        if (!zg9Var.c0 && !zg9Var.l0 && !zg9Var.p0) {
            zg9Var.l0 = true;
            zg9Var.k0.postDelayed(zg9Var.C0, 150L);
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        nq8 nq8Var = (nq8) this.c;
        Bitmap bitmap = (Bitmap) this.b;
        nq8Var.G0 = false;
        mk4.g(exc, true);
        if (Build.VERSION.SDK_INT >= 24 && (exc instanceof cu7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && nq8Var.isAttachedToWindow()) {
            an.i3(new wi8(nq8Var, bitmap, (byte) 6), 2000L);
        } else {
            nq8Var.H0 = true;
        }
    }

    @Override
    public final void run(long j) {
        TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = new TL_keyboard.TL_inlineButtonTypeUserProfile();
        tL_inlineButtonTypeUserProfile.user_id = j;
        ((rz9) this.c).a((String) this.b, tL_inlineButtonTypeUserProfile);
    }

    @Override
    public final boolean s(zp3 zp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u3e u3eVar) {
        w29 w29Var = (w29) this.c;
        String str = (String) this.b;
        w29Var.getClass();
        long j = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            j = ((zs7) arrayList.get(i3)).a;
            w29Var.q1.getSendMessagesHelper().q0(upa.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
        }
        zp3Var.finishFragment();
        tp0.h(j);
        return true;
    }

    @Override
    public final Object then(Task task) {
        ti4 ti4Var = (ti4) this.c;
        String str = (String) this.b;
        synchronized (ti4Var) {
            ((pu) ti4Var.c).remove(str);
        }
        return task;
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final boolean w(zp3 zp3Var) {
        return false;
    }

    public il8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void q(View view, float f, float f2) {
    }
}
