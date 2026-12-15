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
public final class me8 implements zib, vd, ah8, OnFailureListener, bk, bz4, hm3, z2b, omc, CameraView.CameraViewDelegate, Continuation, pf9, tw3, sr9, cp7, u01, NativeLifecycleLock.NativePointerRunnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public me8(fq8 fq8Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, ArrayList arrayList) {
        this.a = (byte) 9;
        this.b = fq8Var;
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
        fq8 fq8Var = (fq8) this.b;
        switch (b) {
            case 8:
                nq8 nq8Var = fq8Var.a;
                nq8Var.f0.a((TLRPC.TL_messageMediaToDo) obj);
                nq8Var.finishFragment();
                return;
            default:
                nq8 nq8Var2 = fq8Var.a;
                nq8Var2.f0.a((TLRPC.TL_messageMediaPoll) obj);
                nq8Var2.finishFragment();
                return;
        }
    }

    @Override
    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        c39 c39Var = (c39) this.b;
        c39Var.e.l.remove((TL_stars.SavedStarGift) this.c);
        c39Var.g(true);
        int i = c39Var.b;
        int i2 = (j > wkc.h(i).e() ? 1 : (j == wkc.h(i).e() ? 0 : -1));
        ipa ipaVar = c39Var.a;
        if (i2 == 0) {
            m41 b0 = m41.b0(ipaVar.a);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = fi6.M0(2131752862, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            e41 O = b0.O(document, M0, fi6.a0(null, null, 2131752863, a37.m(tL_starGiftUnique.num, ',', sb)));
            O.s = false;
            O.j();
        } else {
            e41 O2 = m41.b0(ipaVar.a).O(tL_starGiftUnique.getDocument(), fi6.M0(2131752860, null), fi6.a0(null, null, 2131752861, ri3.r(i, j)));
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
        yt9 yt9Var = ((st9) this.b).Z;
        AtomicReference atomicReference = yt9Var.E;
        StaticLayout staticLayout = yt9Var.b;
        ArrayList arrayList = yt9Var.x;
        zya.g(view, false, -1, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        bn.drawAnimatedEmojis(canvas, yt9Var.b, yt9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override
    public final void c(pjb pjbVar, boolean z, boolean z2, boolean z3, boolean z4, TLRPC.InputPeer inputPeer, int i, efb efbVar, u8b u8bVar) {
        boolean z5;
        we8 we8Var = (we8) this.b;
        rjb rjbVar = (rjb) this.c;
        bf8 bf8Var = we8Var.x;
        af8 af8Var = bf8Var.p1;
        TL_stories.StoryItem storyItem = af8Var.a;
        if (storyItem != null && storyItem.pinned) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5 != z3) {
            ij7.s1(bf8Var.d2).O1().r0(bf8Var.c1, bf8Var.W0, z3, null);
        }
        TL_stories.StoryItem storyItem2 = af8Var.a;
        if (storyItem2 != null) {
            TLRPC.MessageMedia messageMedia = storyItem2.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
                togglegroupcallsettings.call = inputGroupCall;
                togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
                togglegroupcallsettings.send_paid_messages_stars = Long.valueOf(i);
                ConnectionsManager.getInstance(bf8Var.d2).sendRequest(togglegroupcallsettings, new zr7(we8Var, rjbVar, (byte) 7));
            }
        }
    }

    @Override
    public final void cancel() {
        ((l0a) this.b).b.removeCallbacks((e0a) this.c);
    }

    public final File d() {
        byte b = this.a;
        Object obj = this.c;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        switch (b) {
            case 4:
                Drawable[] drawableArr = PhotoViewer.f9;
                uf4.H(photoViewer.U);
                return uf4.L((TLObject) obj, null, true, true);
            default:
                Drawable[] drawableArr2 = PhotoViewer.f9;
                uf4.H(photoViewer.U);
                return uf4.O((TLRPC.Message) obj, false, true);
        }
    }

    @Override
    public final void e() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 23:
                ((ao9) obj2).i();
                ((zn9) obj).n2();
                return;
            default:
                pu9 pu9Var = (pu9) obj2;
                su9 su9Var = (su9) obj;
                TL_iv.pageTableCell pagetablecell = su9Var.b;
                if (pagetablecell != null) {
                    wsb.d(pagetablecell, su9Var.a.getText());
                }
                oq9 oq9Var = pu9Var.F;
                if (oq9Var != null && pu9Var.a != null) {
                    oq9Var.a.d4();
                    return;
                }
                return;
        }
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        TL_stars.SavedStarGift savedStarGift;
        jk jkVar;
        dm9 dm9Var = (dm9) this.b;
        cm9 cm9Var = (cm9) this.c;
        zhc G = dm9Var.d2.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof TL_stars.StarGift) {
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                boolean z = G.s;
                if (!TextUtils.isEmpty(starGift.gift_address) && dm9Var.c2 && !ij7.s1(dm9Var.a).n4.y.f) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, dm9Var.H0, dm9Var.getContext());
                    alertDialog$Builder.a.S = fi6.M0(2131749729, null);
                    alertDialog$Builder.a.U = fi6.M0(2131749730, null);
                    o40.v(null, 2131747473, alertDialog$Builder, null);
                    return;
                }
                if (z) {
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) G.H;
                        if (s18.p(tL_starGiftUnique)) {
                            if (!dm9Var.W1) {
                                if (!ij7.s1(dm9Var.a).n4.w0.f) {
                                    dm9Var.dismiss();
                                    x0b x0bVar = dm9Var.Y1;
                                    if (x0bVar != null) {
                                        x0bVar.run();
                                        return;
                                    }
                                    return;
                                }
                                de deVar = new de(3, null, dm9Var.getContext());
                                qmc[] qmcVarArr = new qmc[1];
                                Context context = dm9Var.getContext();
                                int i2 = dm9Var.a;
                                rxb rxbVar = dm9Var.H0;
                                s18.d(context, i2, tL_starGiftUnique, 0L, null, true, rxbVar, new j85(dm9Var, deVar, (byte) 28), new m41(dm9Var.c, rxbVar), new am9(dm9Var, qmcVarArr, tL_starGiftUnique), new am9(dm9Var, tL_starGiftUnique, qmcVarArr), new f49(qmcVarArr, (byte) 19), dm9Var.X1);
                                return;
                            }
                            return;
                        }
                        de deVar2 = new de(3, null, dm9Var.getContext());
                        deVar2.r(400L);
                        long e = wkc.h(dm9Var.a).e();
                        if (tL_starGiftUnique.resale_ton_only) {
                            jkVar = jk.b;
                        } else {
                            jkVar = jk.a;
                        }
                        jk jkVar2 = jkVar;
                        a7b.u(dm9Var.a, jkVar2).E(tL_starGiftUnique, e, null, true, new tb8(dm9Var, deVar2, jkVar2, tL_starGiftUnique, e));
                        return;
                    }
                } else {
                    ArrayList arrayList = cm9Var.b.l;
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
                    if (savedStarGift != null && savedStarGift.can_craft_at > 0 && savedStarGift.can_craft_at > ConnectionsManager.getInstance(dm9Var.a).getCurrentTime()) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dm9Var.getContext());
                        alertDialog$Builder2.a.S = fi6.M0(2131749689, null);
                        alertDialog$Builder2.a.U = bm.V2(fi6.a0(null, null, 2131749690, fi6.x(savedStarGift.can_craft_at, true)));
                        o40.v(null, 2131747473, alertDialog$Builder2, null);
                        return;
                    }
                }
                dm9Var.Z1.a(starGift);
                dm9Var.dismiss();
            }
        }
    }

    @Override
    public final void i(int i, int i2) {
        zg8 zg8Var = (zg8) this.b;
        dd7 dd7Var = zg8Var.e;
        ((ah8) this.c).i(i, i2);
        TextView textView = zg8Var.b;
        if (i2 > 0) {
            textView.setText("+" + i2);
        } else {
            textView.setText(String.valueOf(i2));
        }
        if (textView.getTag() == null) {
            AnimatorSet animatorSet = zg8Var.d;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            textView.setTag(1);
            AnimatorSet animatorSet2 = new AnimatorSet();
            zg8Var.d = animatorSet2;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(textView, property, 1.0f), ObjectAnimator.ofFloat(zg8Var.a, property, 0.0f));
            zg8Var.d.setDuration(250L);
            zg8Var.d.setInterpolator(new DecelerateInterpolator());
            zg8Var.d.addListener(new x38(zg8Var, (byte) 10));
            zg8Var.d.start();
            return;
        }
        bm.r(dd7Var);
        bm.g3(dd7Var, 1000L);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        boolean z;
        boolean z2;
        f39 f39Var = (f39) this.b;
        o61 o61Var = (o61) this.c;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        long j = ((TL_stars.SavedStarGift) ((zhc) obj).H).gift.id;
        if (f39Var.h1 == j) {
            f39Var.h1 = 0L;
            j = 0;
        } else {
            f39Var.h1 = j;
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
                if (childAt instanceof ac8) {
                    ac8 ac8Var = (ac8) childAt;
                    if (f39Var.h1 == ac8Var.getGiftId()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ac8Var.b(z2, true);
                }
            }
        }
    }

    @Override
    public final Object n(Object obj) {
        hu8 hu8Var = (hu8) this.c;
        Void r8 = (Void) obj;
        PremiumPreviewFragment premiumPreviewFragment = ((iu8) this.b).d.n;
        premiumPreviewFragment.o0.d(0, 0.0f, 0, hu8Var.getMeasuredWidth(), -hu8Var.getTier().h, premiumPreviewFragment.P);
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
                we8 we8Var = (we8) obj2;
                ng6 ng6Var = ((gmb) obj).B0;
                if (ng6Var != null) {
                    if (!ng6Var.w) {
                        TL_phone.discardGroupCall discardgroupcall = new TL_phone.discardGroupCall();
                        discardgroupcall.call = ng6Var.f;
                        ConnectionsManager.getInstance(ng6Var.e).sendRequest(discardgroupcall, new kg6(ng6Var, (byte) 2));
                        ng6Var.h();
                        return;
                    }
                    return;
                }
                we8Var.x.o0();
                return;
            case 6:
                PhotoViewer photoViewer = ((tj8) obj2).b;
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.j2((ArrayList) obj);
                return;
            case 7:
                boolean[] zArr = (boolean[]) obj;
                PhotoViewer photoViewer2 = ((tj8) obj2).b;
                ul8 ul8Var = photoViewer2.d;
                ArrayList arrayList2 = photoViewer2.Z6;
                ArrayList arrayList3 = photoViewer2.c7;
                ArrayList arrayList4 = photoViewer2.X6;
                ArrayList arrayList5 = photoViewer2.d7;
                ArrayList arrayList6 = photoViewer2.e7;
                if (!ul8Var.N()) {
                    photoViewer2.A(false, false);
                    return;
                } else if (!arrayList4.isEmpty()) {
                    int i4 = photoViewer2.O4;
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        xa7 xa7Var = (xa7) arrayList4.get(photoViewer2.O4);
                        if (xa7Var.r4()) {
                            photoViewer2.A(false, false);
                            ArrayList arrayList7 = new ArrayList();
                            int i5 = photoViewer2.w;
                            if (i5 != 0) {
                                arrayList7.add(Integer.valueOf(i5));
                            } else {
                                arrayList7.add(Integer.valueOf(xa7Var.f1()));
                            }
                            if (ri3.B(xa7.B0(xa7Var.k)) && xa7Var.k.random_id != 0) {
                                ArrayList arrayList8 = new ArrayList();
                                arrayList8.add(Long.valueOf(xa7Var.k.random_id));
                                arrayList = arrayList8;
                                encryptedChat = ij7.s1(photoViewer2.U).a1(Integer.valueOf((int) (xa7.B0(xa7Var.k) & 4294967295L)));
                            } else {
                                arrayList = null;
                                encryptedChat = null;
                            }
                            ij7 s1 = ij7.s1(photoViewer2.U);
                            long B0 = xa7.B0(xa7Var.k);
                            int J1 = xa7.J1(xa7Var.k);
                            boolean z = zArr[0];
                            if (xa7Var.r1) {
                                i2 = 1;
                            } else {
                                if (xa7.f5(xa7Var.k)) {
                                    i3 = 9;
                                } else if (xa7.c4(xa7Var.k)) {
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
                            ij7.s1(photoViewer2.U).X(arrayList9, null, null, xa7.B0(message), message.quick_reply_shortcut_id, true, 0);
                            ov7.f(photoViewer2.U).k(42, new Object[0]);
                        }
                        if (photoViewer2.L0()) {
                            int i7 = (photoViewer2.y5 > 0L ? 1 : (photoViewer2.y5 == 0L ? 0 : -1));
                            int i8 = photoViewer2.U;
                            if (i7 > 0) {
                                ij7.s1(i8).j0(null);
                            } else {
                                ij7.s1(i8).z(-photoViewer2.y5, null, null, null, null, 0.0d, null, null, null, null);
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
                                ij7.s1(photoViewer2.U).j0(tL_inputPhoto);
                            }
                            wl7 a0 = wl7.a0(photoViewer2.U);
                            a0.a.b(new ok7(a0, photoViewer2.y5, photo.id, (byte) 0));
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
                                ov7.f(photoViewer2.U).k(42, new Object[0]);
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
                privacySettingsActivity.getConnectionsManager().sendRequest(tL_payments_clearSavedInfo, new zr7(privacySettingsActivity, (tub) obj, (byte) 11));
                return;
            case 14:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj2).I2((dj2[]) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList10 = new ArrayList();
                arrayList10.add(user);
                ProfileActivity profileActivity = ((a09) obj2).b;
                RectF rectF2 = ProfileActivity.s7;
                profileActivity.getContactsController().i(arrayList10, true);
                user.contact = false;
                profileActivity.k4(false, false);
                return;
        }
    }

    @Override
    public final void onCameraInit() {
        j89 j89Var = (j89) this.b;
        ((CameraView) this.c).animate().alpha(1.0f).setDuration(180L).start();
        if (!j89Var.W && !j89Var.i0 && !j89Var.m0) {
            j89Var.i0 = true;
            j89Var.h0.postDelayed(j89Var.z0, 150L);
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        ii8 ii8Var = (ii8) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        ii8Var.D0 = false;
        zf4.g(exc, true);
        if (Build.VERSION.SDK_INT >= 24 && (exc instanceof xm7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && ii8Var.isAttachedToWindow()) {
            bm.g3(new p48(ii8Var, bitmap, (byte) 20), 2000L);
        } else {
            ii8Var.E0 = true;
        }
    }

    @Override
    public final boolean r(nm3 nm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, s9c s9cVar) {
        pu8 pu8Var = (pu8) this.b;
        String str = (String) this.c;
        pu8Var.getClass();
        long j = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            j = ((vl7) arrayList.get(i3)).a;
            pu8Var.n1.getSendMessagesHelper().q0(lga.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
        }
        nm3Var.finishFragment();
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
                ((dr9) obj2).a((String) obj, tL_inlineButtonTypeUserProfile);
                return;
            default:
                ((RtpReceiver) obj2).lambda$SetObserver$4((RtpReceiver.Observer) obj, j);
                return;
        }
    }

    @Override
    public final Object then(Task task) {
        vt4 vt4Var = (vt4) this.b;
        String str = (String) this.c;
        synchronized (vt4Var) {
            ((pt) vt4Var.c).remove(str);
        }
        return task;
    }

    @Override
    public final boolean u(nm3 nm3Var) {
        return false;
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    public me8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void l(View view, float f, float f2) {
    }
}
