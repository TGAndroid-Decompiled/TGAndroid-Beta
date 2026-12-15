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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpReceiver;
public final class pe8 implements gjb, vd, dh8, OnFailureListener, bk, dz4, im3, c3b, vmc, CameraView.CameraViewDelegate, Continuation, sf9, vw3, vr9, fp7, u01, NativeLifecycleLock.NativePointerRunnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public pe8(iq8 iq8Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, ArrayList arrayList) {
        this.a = (byte) 9;
        this.b = iq8Var;
        this.c = tL_messageMediaPoll;
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        iq8 iq8Var = (iq8) this.b;
        switch (b) {
            case 8:
                qq8 qq8Var = iq8Var.a;
                qq8Var.f0.a((TLRPC.TL_messageMediaToDo) obj);
                qq8Var.finishFragment();
                return;
            default:
                qq8 qq8Var2 = iq8Var.a;
                qq8Var2.f0.a((TLRPC.TL_messageMediaPoll) obj);
                qq8Var2.finishFragment();
                return;
        }
    }

    @Override
    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        f39 f39Var = (f39) this.b;
        f39Var.e.l.remove((TL_stars.SavedStarGift) this.c);
        f39Var.g(true);
        int i = f39Var.b;
        int i2 = (j > dlc.h(i).e() ? 1 : (j == dlc.h(i).e() ? 0 : -1));
        lpa lpaVar = f39Var.a;
        if (i2 == 0) {
            m41 b0 = m41.b0(lpaVar.a);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = hi6.M0(2131752862, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            e41 O = b0.O(document, M0, hi6.a0(null, null, 2131752863, d37.m(tL_starGiftUnique.num, ',', sb)));
            O.s = false;
            O.j();
        } else {
            e41 O2 = m41.b0(lpaVar.a).O(tL_starGiftUnique.getDocument(), hi6.M0(2131752860, null), hi6.a0(null, null, 2131752861, si3.r(i, j)));
            O2.s = false;
            O2.j();
        }
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity != null) {
            launchActivity.w0.c(true);
        }
    }

    @Override
    public final void b(Canvas canvas) {
        View view = (View) this.c;
        bu9 bu9Var = ((vt9) this.b).Z;
        AtomicReference atomicReference = bu9Var.E;
        StaticLayout staticLayout = bu9Var.b;
        ArrayList arrayList = bu9Var.x;
        cza.g(view, false, -1, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        bn.drawAnimatedEmojis(canvas, bu9Var.b, bu9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override
    public final void c(wjb wjbVar, boolean z, boolean z2, boolean z3, boolean z4, TLRPC.InputPeer inputPeer, int i, seb sebVar, x8b x8bVar) {
        boolean z5;
        ze8 ze8Var = (ze8) this.b;
        yjb yjbVar = (yjb) this.c;
        ef8 ef8Var = ze8Var.x;
        df8 df8Var = ef8Var.p1;
        TL_stories.StoryItem storyItem = df8Var.a;
        if (storyItem != null && storyItem.pinned) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5 != z3) {
            lj7.s1(ef8Var.d2).O1().r0(ef8Var.c1, ef8Var.W0, z3, null);
        }
        TL_stories.StoryItem storyItem2 = df8Var.a;
        if (storyItem2 != null) {
            TLRPC.MessageMedia messageMedia = storyItem2.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
                togglegroupcallsettings.call = inputGroupCall;
                togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
                togglegroupcallsettings.send_paid_messages_stars = Long.valueOf(i);
                ConnectionsManager.getInstance(ef8Var.d2).sendRequest(togglegroupcallsettings, new cs7(ze8Var, yjbVar, (byte) 7));
            }
        }
    }

    @Override
    public final void cancel() {
        ((o0a) this.b).b.removeCallbacks((h0a) this.c);
    }

    public final File d() {
        byte b = this.a;
        Object obj = this.c;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        switch (b) {
            case 4:
                Drawable[] drawableArr = PhotoViewer.f9;
                wf4.H(photoViewer.U);
                return wf4.L((TLObject) obj, null, true, true);
            default:
                Drawable[] drawableArr2 = PhotoViewer.f9;
                wf4.H(photoViewer.U);
                return wf4.O((TLRPC.Message) obj, false, true);
        }
    }

    @Override
    public final void e() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 23:
                ((do9) obj2).i();
                ((co9) obj).n2();
                return;
            default:
                su9 su9Var = (su9) obj2;
                vu9 vu9Var = (vu9) obj;
                TL_iv.pageTableCell pagetablecell = vu9Var.b;
                if (pagetablecell != null) {
                    dtb.d(pagetablecell, vu9Var.a.getText());
                }
                rq9 rq9Var = su9Var.F;
                if (rq9Var != null && su9Var.a != null) {
                    rq9Var.a.d4();
                    return;
                }
                return;
        }
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        TL_stars.SavedStarGift savedStarGift;
        jk jkVar;
        gm9 gm9Var = (gm9) this.b;
        fm9 fm9Var = (fm9) this.c;
        gic G = gm9Var.d2.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof TL_stars.StarGift) {
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                boolean z = G.s;
                if (!TextUtils.isEmpty(starGift.gift_address) && gm9Var.c2 && !lj7.s1(gm9Var.a).n4.y.f) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gm9Var.H0, gm9Var.getContext());
                    alertDialog$Builder.a.S = hi6.M0(2131749729, null);
                    alertDialog$Builder.a.U = hi6.M0(2131749730, null);
                    o40.v(null, 2131747473, alertDialog$Builder, null);
                    return;
                }
                if (z) {
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) G.H;
                        if (v18.p(tL_starGiftUnique)) {
                            if (!gm9Var.W1) {
                                if (!lj7.s1(gm9Var.a).n4.w0.f) {
                                    gm9Var.dismiss();
                                    a1b a1bVar = gm9Var.Y1;
                                    if (a1bVar != null) {
                                        a1bVar.run();
                                        return;
                                    }
                                    return;
                                }
                                de deVar = new de(3, null, gm9Var.getContext());
                                xmc[] xmcVarArr = new xmc[1];
                                Context context = gm9Var.getContext();
                                int i2 = gm9Var.a;
                                yxb yxbVar = gm9Var.H0;
                                v18.d(context, i2, tL_starGiftUnique, 0L, null, true, yxbVar, new l85(gm9Var, deVar, (byte) 28), new m41(gm9Var.c, yxbVar), new dm9(gm9Var, xmcVarArr, tL_starGiftUnique), new dm9(gm9Var, tL_starGiftUnique, xmcVarArr), new i49(xmcVarArr, (byte) 19), gm9Var.X1);
                                return;
                            }
                            return;
                        }
                        de deVar2 = new de(3, null, gm9Var.getContext());
                        deVar2.r(400L);
                        long e = dlc.h(gm9Var.a).e();
                        if (tL_starGiftUnique.resale_ton_only) {
                            jkVar = jk.b;
                        } else {
                            jkVar = jk.a;
                        }
                        jk jkVar2 = jkVar;
                        d7b.u(gm9Var.a, jkVar2).E(tL_starGiftUnique, e, null, true, new wb8(gm9Var, deVar2, jkVar2, tL_starGiftUnique, e));
                        return;
                    }
                } else {
                    ArrayList arrayList = fm9Var.b.l;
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
                    if (savedStarGift != null && savedStarGift.can_craft_at > 0 && savedStarGift.can_craft_at > ConnectionsManager.getInstance(gm9Var.a).getCurrentTime()) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(gm9Var.getContext());
                        alertDialog$Builder2.a.S = hi6.M0(2131749689, null);
                        alertDialog$Builder2.a.U = bm.V2(hi6.a0(null, null, 2131749690, hi6.x(savedStarGift.can_craft_at, true)));
                        o40.v(null, 2131747473, alertDialog$Builder2, null);
                        return;
                    }
                }
                gm9Var.Z1.a(starGift);
                gm9Var.dismiss();
            }
        }
    }

    @Override
    public final void i(int i, int i2) {
        ch8 ch8Var = (ch8) this.b;
        gd7 gd7Var = ch8Var.e;
        ((dh8) this.c).i(i, i2);
        TextView textView = ch8Var.b;
        if (i2 > 0) {
            textView.setText("+" + i2);
        } else {
            textView.setText(String.valueOf(i2));
        }
        if (textView.getTag() == null) {
            AnimatorSet animatorSet = ch8Var.d;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            textView.setTag(1);
            AnimatorSet animatorSet2 = new AnimatorSet();
            ch8Var.d = animatorSet2;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(textView, property, 1.0f), ObjectAnimator.ofFloat(ch8Var.a, property, 0.0f));
            ch8Var.d.setDuration(250L);
            ch8Var.d.setInterpolator(new DecelerateInterpolator());
            ch8Var.d.addListener(new b48(ch8Var, (byte) 10));
            ch8Var.d.start();
            return;
        }
        bm.r(gd7Var);
        bm.g3(gd7Var, 1000L);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        boolean z;
        boolean z2;
        i39 i39Var = (i39) this.b;
        o61 o61Var = (o61) this.c;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        long j = ((TL_stars.SavedStarGift) ((gic) obj).H).gift.id;
        if (i39Var.h1 == j) {
            i39Var.h1 = 0L;
            j = 0;
        } else {
            i39Var.h1 = j;
        }
        if (j != 0) {
            z = true;
        } else {
            z = false;
        }
        o61Var.setEnabled(z);
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof dc8) {
                    dc8 dc8Var = (dc8) childAt;
                    if (i39Var.h1 == dc8Var.getGiftId()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    dc8Var.b(z2, true);
                }
            }
        }
    }

    @Override
    public final Object n(Object obj) {
        ku8 ku8Var = (ku8) this.c;
        Void r8 = (Void) obj;
        PremiumPreviewFragment premiumPreviewFragment = ((lu8) this.b).d.n;
        premiumPreviewFragment.o0.d(0, 0.0f, 0, ku8Var.getMeasuredWidth(), -ku8Var.getTier().h, premiumPreviewFragment.P);
        return premiumPreviewFragment.o0.f;
    }

    @Override
    public final void o(de deVar, int i) {
        ArrayList arrayList;
        TLRPC.EncryptedChat encryptedChat;
        int i2;
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                ze8 ze8Var = (ze8) obj2;
                pg6 pg6Var = ((nmb) obj).B0;
                if (pg6Var != null) {
                    if (!pg6Var.w) {
                        TL_phone.discardGroupCall discardgroupcall = new TL_phone.discardGroupCall();
                        discardgroupcall.call = pg6Var.f;
                        ConnectionsManager.getInstance(pg6Var.e).sendRequest(discardgroupcall, new mg6(pg6Var, (byte) 2));
                        pg6Var.h();
                        return;
                    }
                    return;
                }
                ze8Var.x.o0();
                return;
            case 6:
                PhotoViewer photoViewer = ((wj8) obj2).b;
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.j2((ArrayList) obj);
                return;
            case 7:
                boolean[] zArr = (boolean[]) obj;
                PhotoViewer photoViewer2 = ((wj8) obj2).b;
                xl8 xl8Var = photoViewer2.d;
                ArrayList arrayList2 = photoViewer2.Z6;
                ArrayList arrayList3 = photoViewer2.c7;
                ArrayList arrayList4 = photoViewer2.X6;
                ArrayList arrayList5 = photoViewer2.d7;
                ArrayList arrayList6 = photoViewer2.e7;
                if (!xl8Var.N()) {
                    photoViewer2.A(false, false);
                    return;
                } else if (!arrayList4.isEmpty()) {
                    int i4 = photoViewer2.O4;
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        ab7 ab7Var = (ab7) arrayList4.get(photoViewer2.O4);
                        if (ab7Var.r4()) {
                            photoViewer2.A(false, false);
                            ArrayList arrayList7 = new ArrayList();
                            int i5 = photoViewer2.w;
                            if (i5 != 0) {
                                arrayList7.add(Integer.valueOf(i5));
                            } else {
                                arrayList7.add(Integer.valueOf(ab7Var.f1()));
                            }
                            if (si3.B(ab7.B0(ab7Var.k)) && ab7Var.k.random_id != 0) {
                                ArrayList arrayList8 = new ArrayList();
                                arrayList8.add(Long.valueOf(ab7Var.k.random_id));
                                arrayList = arrayList8;
                                encryptedChat = lj7.s1(photoViewer2.U).a1(Integer.valueOf((int) (ab7.B0(ab7Var.k) & 4294967295L)));
                            } else {
                                arrayList = null;
                                encryptedChat = null;
                            }
                            lj7 s1 = lj7.s1(photoViewer2.U);
                            long B0 = ab7.B0(ab7Var.k);
                            int J1 = ab7.J1(ab7Var.k);
                            boolean z = zArr[0];
                            if (ab7Var.r1) {
                                i2 = 1;
                            } else {
                                if (ab7.f5(ab7Var.k)) {
                                    i3 = 9;
                                } else if (ab7.c4(ab7Var.k)) {
                                    i3 = 5;
                                }
                                i2 = i3;
                            }
                            s1.X(arrayList7, arrayList, encryptedChat, B0, J1, z, i2);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (!arrayList6.isEmpty()) {
                    int i6 = photoViewer2.O4;
                    if (i6 >= 0 && i6 < arrayList6.size()) {
                        TLRPC.Message message = (TLRPC.Message) arrayList3.get(photoViewer2.O4);
                        if (message != null) {
                            ArrayList arrayList9 = new ArrayList();
                            arrayList9.add(Integer.valueOf(message.id));
                            lj7.s1(photoViewer2.U).X(arrayList9, null, null, ab7.B0(message), message.quick_reply_shortcut_id, true, 0);
                            rv7.f(photoViewer2.U).k(42, new Object[0]);
                        }
                        if (photoViewer2.L0()) {
                            int i7 = (photoViewer2.y5 > 0L ? 1 : (photoViewer2.y5 == 0L ? 0 : -1));
                            int i8 = photoViewer2.U;
                            if (i7 > 0) {
                                lj7.s1(i8).j0(null);
                            } else {
                                lj7.s1(i8).z(-photoViewer2.y5, null, null, null, null, 0.0d, null, null, null, null);
                            }
                            photoViewer2.A(false, false);
                            return;
                        }
                        TLRPC.Photo photo = (TLRPC.Photo) arrayList6.get(photoViewer2.O4);
                        if (photo != null) {
                            TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                            tL_inputPhoto.id = photo.id;
                            tL_inputPhoto.access_hash = photo.access_hash;
                            byte[] bArr = photo.file_reference;
                            tL_inputPhoto.file_reference = bArr;
                            if (bArr == null) {
                                tL_inputPhoto.file_reference = new byte[0];
                            }
                            if (photoViewer2.y5 > 0) {
                                lj7.s1(photoViewer2.U).j0(tL_inputPhoto);
                            }
                            zl7 a0 = zl7.a0(photoViewer2.U);
                            a0.a.b(new ek7(a0, photoViewer2.y5, photo.id, (byte) 0));
                            arrayList2.remove(photoViewer2.O4);
                            photoViewer2.b7.remove(photoViewer2.O4);
                            photoViewer2.a7.remove(photoViewer2.O4);
                            arrayList3.remove(photoViewer2.O4);
                            arrayList6.remove(photoViewer2.O4);
                            if (arrayList2.isEmpty()) {
                                photoViewer2.A(false, false);
                            } else {
                                int i9 = photoViewer2.O4;
                                if (i9 >= arrayList6.size()) {
                                    i9 = arrayList6.size() - 1;
                                }
                                photoViewer2.O4 = -1;
                                photoViewer2.K1(i9);
                            }
                            if (message == null) {
                                rv7.f(photoViewer2.U).k(42, new Object[0]);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                } else if (!arrayList5.isEmpty() && photoViewer2.d != null) {
                    arrayList5.remove(photoViewer2.O4);
                    photoViewer2.d.A(photoViewer2.O4);
                    if (arrayList5.isEmpty()) {
                        photoViewer2.A(false, false);
                        return;
                    }
                    int i10 = photoViewer2.O4;
                    if (i10 >= arrayList5.size()) {
                        i10 = arrayList5.size() - 1;
                    }
                    photoViewer2.O4 = -1;
                    photoViewer2.K1(i10);
                    return;
                } else {
                    return;
                }
            case 12:
                ((PrivacyControlActivity) obj2).y0();
                ((SharedPreferences) obj).edit().putBoolean("privacyAlertShowed", true).commit();
                return;
            case 13:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                TLRPC.TL_payments_clearSavedInfo tL_payments_clearSavedInfo = new TLRPC.TL_payments_clearSavedInfo();
                boolean[] zArr2 = privacySettingsActivity.a0;
                tL_payments_clearSavedInfo.credentials = zArr2[1];
                tL_payments_clearSavedInfo.info = zArr2[0];
                privacySettingsActivity.getUserConfig().y = null;
                privacySettingsActivity.getUserConfig().u(false);
                privacySettingsActivity.getConnectionsManager().sendRequest(tL_payments_clearSavedInfo, new cs7(privacySettingsActivity, (avb) obj, (byte) 11));
                return;
            case 14:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj2).I2((dj2[]) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList10 = new ArrayList();
                arrayList10.add(user);
                ProfileActivity profileActivity = ((f09) obj2).b;
                RectF rectF2 = ProfileActivity.s7;
                profileActivity.getContactsController().i(arrayList10, true);
                user.contact = false;
                profileActivity.k4(false, false);
                return;
        }
    }

    @Override
    public final void onCameraInit() {
        m89 m89Var = (m89) this.b;
        ((CameraView) this.c).animate().alpha(1.0f).setDuration(180L).start();
        if (!m89Var.W && !m89Var.i0 && !m89Var.m0) {
            m89Var.i0 = true;
            m89Var.h0.postDelayed(m89Var.z0, 150L);
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        li8 li8Var = (li8) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        li8Var.D0 = false;
        bg4.g(exc, true);
        if (Build.VERSION.SDK_INT >= 24 && (exc instanceof an7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && li8Var.isAttachedToWindow()) {
            bm.g3(new g28(li8Var, bitmap, (byte) 21), 2000L);
        } else {
            li8Var.E0 = true;
        }
    }

    @Override
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, z9c z9cVar) {
        su8 su8Var = (su8) this.b;
        String str = (String) this.c;
        su8Var.getClass();
        long j = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            j = ((yl7) arrayList.get(i3)).a;
            su8Var.n1.getSendMessagesHelper().q0(oga.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
        }
        om3Var.finishFragment();
        ho0.h(j);
        return true;
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 24:
                TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = new TL_keyboard.TL_inlineButtonTypeUserProfile();
                tL_inlineButtonTypeUserProfile.user_id = j;
                ((gr9) obj2).a((String) obj, tL_inlineButtonTypeUserProfile);
                return;
            default:
                ((RtpReceiver) obj2).lambda$SetObserver$4((RtpReceiver.Observer) obj, j);
                return;
        }
    }

    @Override
    public final Object then(Task task) {
        xt4 xt4Var = (xt4) this.b;
        String str = (String) this.c;
        synchronized (xt4Var) {
            ((pt) xt4Var.c).remove(str);
        }
        return task;
    }

    @Override
    public final boolean v(om3 om3Var) {
        return false;
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    public pe8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void l(View view, float f, float f2) {
    }
}
