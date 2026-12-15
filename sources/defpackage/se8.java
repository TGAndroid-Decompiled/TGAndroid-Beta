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
public final class se8 implements ljb, vd, gh8, OnFailureListener, bk, gz4, im3, f3b, anc, CameraView.CameraViewDelegate, Continuation, vf9, ww3, yr9, ip7, u01, NativeLifecycleLock.NativePointerRunnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public se8(lq8 lq8Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, ArrayList arrayList) {
        this.a = (byte) 9;
        this.b = lq8Var;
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
        lq8 lq8Var = (lq8) this.b;
        switch (b) {
            case 8:
                tq8 tq8Var = lq8Var.a;
                tq8Var.f0.a((TLRPC.TL_messageMediaToDo) obj);
                tq8Var.finishFragment();
                return;
            default:
                tq8 tq8Var2 = lq8Var.a;
                tq8Var2.f0.a((TLRPC.TL_messageMediaPoll) obj);
                tq8Var2.finishFragment();
                return;
        }
    }

    @Override
    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        i39 i39Var = (i39) this.b;
        i39Var.e.l.remove((TL_stars.SavedStarGift) this.c);
        i39Var.g(true);
        int i = i39Var.b;
        int i2 = (j > ilc.h(i).e() ? 1 : (j == ilc.h(i).e() ? 0 : -1));
        opa opaVar = i39Var.a;
        if (i2 == 0) {
            m41 b0 = m41.b0(opaVar.a);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = ki6.M0(2131752862, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            e41 O = b0.O(document, M0, ki6.a0(null, null, 2131752863, g37.m(tL_starGiftUnique.num, ',', sb)));
            O.s = false;
            O.j();
        } else {
            e41 O2 = m41.b0(opaVar.a).O(tL_starGiftUnique.getDocument(), ki6.M0(2131752860, null), ki6.a0(null, null, 2131752861, si3.r(i, j)));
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
        fu9 fu9Var = ((yt9) this.b).Z;
        AtomicReference atomicReference = fu9Var.E;
        StaticLayout staticLayout = fu9Var.b;
        ArrayList arrayList = fu9Var.x;
        fza.g(view, false, -1, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        bn.drawAnimatedEmojis(canvas, fu9Var.b, fu9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override
    public final void c(bkb bkbVar, boolean z, boolean z2, boolean z3, boolean z4, TLRPC.InputPeer inputPeer, int i, veb vebVar, g8b g8bVar) {
        boolean z5;
        cf8 cf8Var = (cf8) this.b;
        dkb dkbVar = (dkb) this.c;
        hf8 hf8Var = cf8Var.x;
        gf8 gf8Var = hf8Var.p1;
        TL_stories.StoryItem storyItem = gf8Var.a;
        if (storyItem != null && storyItem.pinned) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5 != z3) {
            oj7.s1(hf8Var.d2).O1().r0(hf8Var.c1, hf8Var.W0, z3, null);
        }
        TL_stories.StoryItem storyItem2 = gf8Var.a;
        if (storyItem2 != null) {
            TLRPC.MessageMedia messageMedia = storyItem2.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
                togglegroupcallsettings.call = inputGroupCall;
                togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
                togglegroupcallsettings.send_paid_messages_stars = Long.valueOf(i);
                ConnectionsManager.getInstance(hf8Var.d2).sendRequest(togglegroupcallsettings, new fs7(cf8Var, dkbVar, (byte) 7));
            }
        }
    }

    @Override
    public final void cancel() {
        ((r0a) this.b).b.removeCallbacks((k0a) this.c);
    }

    public final File d() {
        byte b = this.a;
        Object obj = this.c;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        switch (b) {
            case 4:
                Drawable[] drawableArr = PhotoViewer.f9;
                xf4.H(photoViewer.U);
                return xf4.L((TLObject) obj, null, true, true);
            default:
                Drawable[] drawableArr2 = PhotoViewer.f9;
                xf4.H(photoViewer.U);
                return xf4.O((TLRPC.Message) obj, false, true);
        }
    }

    @Override
    public final void e() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 23:
                ((go9) obj2).i();
                ((fo9) obj).n2();
                return;
            default:
                wu9 wu9Var = (wu9) obj2;
                zu9 zu9Var = (zu9) obj;
                TL_iv.pageTableCell pagetablecell = zu9Var.b;
                if (pagetablecell != null) {
                    jtb.d(pagetablecell, zu9Var.a.getText());
                }
                uq9 uq9Var = wu9Var.F;
                if (uq9Var != null && wu9Var.a != null) {
                    uq9Var.a.d4();
                    return;
                }
                return;
        }
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        TL_stars.SavedStarGift savedStarGift;
        jk jkVar;
        jm9 jm9Var = (jm9) this.b;
        im9 im9Var = (im9) this.c;
        kic G = jm9Var.d2.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof TL_stars.StarGift) {
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                boolean z = G.s;
                if (!TextUtils.isEmpty(starGift.gift_address) && jm9Var.c2 && !oj7.s1(jm9Var.a).n4.y.f) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, jm9Var.H0, jm9Var.getContext());
                    alertDialog$Builder.a.S = ki6.M0(2131749729, null);
                    alertDialog$Builder.a.U = ki6.M0(2131749730, null);
                    o40.v(null, 2131747473, alertDialog$Builder, null);
                    return;
                }
                if (z) {
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) G.H;
                        if (y18.p(tL_starGiftUnique)) {
                            if (!jm9Var.W1) {
                                if (!oj7.s1(jm9Var.a).n4.w0.f) {
                                    jm9Var.dismiss();
                                    d1b d1bVar = jm9Var.Y1;
                                    if (d1bVar != null) {
                                        d1bVar.run();
                                        return;
                                    }
                                    return;
                                }
                                de deVar = new de(3, null, jm9Var.getContext());
                                cnc[] cncVarArr = new cnc[1];
                                Context context = jm9Var.getContext();
                                int i2 = jm9Var.a;
                                cyb cybVar = jm9Var.H0;
                                y18.d(context, i2, tL_starGiftUnique, 0L, null, true, cybVar, new o85(jm9Var, deVar, (byte) 28), new m41(jm9Var.c, cybVar), new gm9(jm9Var, cncVarArr, tL_starGiftUnique), new gm9(jm9Var, tL_starGiftUnique, cncVarArr), new j49(cncVarArr, (byte) 20), jm9Var.X1);
                                return;
                            }
                            return;
                        }
                        de deVar2 = new de(3, null, jm9Var.getContext());
                        deVar2.r(400L);
                        long e = ilc.h(jm9Var.a).e();
                        if (tL_starGiftUnique.resale_ton_only) {
                            jkVar = jk.b;
                        } else {
                            jkVar = jk.a;
                        }
                        jk jkVar2 = jkVar;
                        g7b.u(jm9Var.a, jkVar2).E(tL_starGiftUnique, e, null, true, new zb8(jm9Var, deVar2, jkVar2, tL_starGiftUnique, e));
                        return;
                    }
                } else {
                    ArrayList arrayList = im9Var.b.l;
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
                    if (savedStarGift != null && savedStarGift.can_craft_at > 0 && savedStarGift.can_craft_at > ConnectionsManager.getInstance(jm9Var.a).getCurrentTime()) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(jm9Var.getContext());
                        alertDialog$Builder2.a.S = ki6.M0(2131749689, null);
                        alertDialog$Builder2.a.U = bm.V2(ki6.a0(null, null, 2131749690, ki6.x(savedStarGift.can_craft_at, true)));
                        o40.v(null, 2131747473, alertDialog$Builder2, null);
                        return;
                    }
                }
                jm9Var.Z1.a(starGift);
                jm9Var.dismiss();
            }
        }
    }

    @Override
    public final void i(int i, int i2) {
        fh8 fh8Var = (fh8) this.b;
        jd7 jd7Var = fh8Var.e;
        ((gh8) this.c).i(i, i2);
        TextView textView = fh8Var.b;
        if (i2 > 0) {
            textView.setText("+" + i2);
        } else {
            textView.setText(String.valueOf(i2));
        }
        if (textView.getTag() == null) {
            AnimatorSet animatorSet = fh8Var.d;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            textView.setTag(1);
            AnimatorSet animatorSet2 = new AnimatorSet();
            fh8Var.d = animatorSet2;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(textView, property, 1.0f), ObjectAnimator.ofFloat(fh8Var.a, property, 0.0f));
            fh8Var.d.setDuration(250L);
            fh8Var.d.setInterpolator(new DecelerateInterpolator());
            fh8Var.d.addListener(new e48(fh8Var, (byte) 10));
            fh8Var.d.start();
            return;
        }
        bm.r(jd7Var);
        bm.g3(jd7Var, 1000L);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        boolean z;
        boolean z2;
        l39 l39Var = (l39) this.b;
        o61 o61Var = (o61) this.c;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        long j = ((TL_stars.SavedStarGift) ((kic) obj).H).gift.id;
        if (l39Var.h1 == j) {
            l39Var.h1 = 0L;
            j = 0;
        } else {
            l39Var.h1 = j;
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
                if (childAt instanceof gc8) {
                    gc8 gc8Var = (gc8) childAt;
                    if (l39Var.h1 == gc8Var.getGiftId()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    gc8Var.b(z2, true);
                }
            }
        }
    }

    @Override
    public final Object n(Object obj) {
        nu8 nu8Var = (nu8) this.c;
        Void r8 = (Void) obj;
        PremiumPreviewFragment premiumPreviewFragment = ((ou8) this.b).d.n;
        premiumPreviewFragment.o0.d(0, 0.0f, 0, nu8Var.getMeasuredWidth(), -nu8Var.getTier().h, premiumPreviewFragment.P);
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
                cf8 cf8Var = (cf8) obj2;
                sg6 sg6Var = ((smb) obj).B0;
                if (sg6Var != null) {
                    if (!sg6Var.w) {
                        TL_phone.discardGroupCall discardgroupcall = new TL_phone.discardGroupCall();
                        discardgroupcall.call = sg6Var.f;
                        ConnectionsManager.getInstance(sg6Var.e).sendRequest(discardgroupcall, new pg6(sg6Var, (byte) 2));
                        sg6Var.h();
                        return;
                    }
                    return;
                }
                cf8Var.x.o0();
                return;
            case 6:
                PhotoViewer photoViewer = ((zj8) obj2).b;
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.j2((ArrayList) obj);
                return;
            case 7:
                boolean[] zArr = (boolean[]) obj;
                PhotoViewer photoViewer2 = ((zj8) obj2).b;
                am8 am8Var = photoViewer2.d;
                ArrayList arrayList2 = photoViewer2.Z6;
                ArrayList arrayList3 = photoViewer2.c7;
                ArrayList arrayList4 = photoViewer2.X6;
                ArrayList arrayList5 = photoViewer2.d7;
                ArrayList arrayList6 = photoViewer2.e7;
                if (!am8Var.N()) {
                    photoViewer2.A(false, false);
                    return;
                } else if (!arrayList4.isEmpty()) {
                    int i4 = photoViewer2.O4;
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        db7 db7Var = (db7) arrayList4.get(photoViewer2.O4);
                        if (db7Var.r4()) {
                            photoViewer2.A(false, false);
                            ArrayList arrayList7 = new ArrayList();
                            int i5 = photoViewer2.w;
                            if (i5 != 0) {
                                arrayList7.add(Integer.valueOf(i5));
                            } else {
                                arrayList7.add(Integer.valueOf(db7Var.f1()));
                            }
                            if (si3.B(db7.B0(db7Var.k)) && db7Var.k.random_id != 0) {
                                ArrayList arrayList8 = new ArrayList();
                                arrayList8.add(Long.valueOf(db7Var.k.random_id));
                                arrayList = arrayList8;
                                encryptedChat = oj7.s1(photoViewer2.U).a1(Integer.valueOf((int) (db7.B0(db7Var.k) & 4294967295L)));
                            } else {
                                arrayList = null;
                                encryptedChat = null;
                            }
                            oj7 s1 = oj7.s1(photoViewer2.U);
                            long B0 = db7.B0(db7Var.k);
                            int J1 = db7.J1(db7Var.k);
                            boolean z = zArr[0];
                            if (db7Var.r1) {
                                i2 = 1;
                            } else {
                                if (db7.f5(db7Var.k)) {
                                    i3 = 9;
                                } else if (db7.c4(db7Var.k)) {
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
                            oj7.s1(photoViewer2.U).X(arrayList9, null, null, db7.B0(message), message.quick_reply_shortcut_id, true, 0);
                            uv7.f(photoViewer2.U).k(42, new Object[0]);
                        }
                        if (photoViewer2.L0()) {
                            int i7 = (photoViewer2.y5 > 0L ? 1 : (photoViewer2.y5 == 0L ? 0 : -1));
                            int i8 = photoViewer2.U;
                            if (i7 > 0) {
                                oj7.s1(i8).j0(null);
                            } else {
                                oj7.s1(i8).z(-photoViewer2.y5, null, null, null, null, 0.0d, null, null, null, null);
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
                                oj7.s1(photoViewer2.U).j0(tL_inputPhoto);
                            }
                            cm7 a0 = cm7.a0(photoViewer2.U);
                            a0.a.b(new hk7(a0, photoViewer2.y5, photo.id, (byte) 0));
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
                                uv7.f(photoViewer2.U).k(42, new Object[0]);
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
                privacySettingsActivity.getConnectionsManager().sendRequest(tL_payments_clearSavedInfo, new fs7(privacySettingsActivity, (evb) obj, (byte) 11));
                return;
            case 14:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj2).I2((dj2[]) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList10 = new ArrayList();
                arrayList10.add(user);
                ProfileActivity profileActivity = ((i09) obj2).b;
                RectF rectF2 = ProfileActivity.s7;
                profileActivity.getContactsController().i(arrayList10, true);
                user.contact = false;
                profileActivity.k4(false, false);
                return;
        }
    }

    @Override
    public final void onCameraInit() {
        p89 p89Var = (p89) this.b;
        ((CameraView) this.c).animate().alpha(1.0f).setDuration(180L).start();
        if (!p89Var.W && !p89Var.i0 && !p89Var.m0) {
            p89Var.i0 = true;
            p89Var.h0.postDelayed(p89Var.z0, 150L);
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        oi8 oi8Var = (oi8) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        oi8Var.D0 = false;
        cg4.g(exc, true);
        if (Build.VERSION.SDK_INT >= 24 && (exc instanceof dn7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && oi8Var.isAttachedToWindow()) {
            bm.g3(new k28(oi8Var, bitmap, (byte) 21), 2000L);
        } else {
            oi8Var.E0 = true;
        }
    }

    @Override
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, dac dacVar) {
        vu8 vu8Var = (vu8) this.b;
        String str = (String) this.c;
        vu8Var.getClass();
        long j = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            j = ((bm7) arrayList.get(i3)).a;
            vu8Var.n1.getSendMessagesHelper().q0(rga.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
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
                ((jr9) obj2).a((String) obj, tL_inlineButtonTypeUserProfile);
                return;
            default:
                ((RtpReceiver) obj2).lambda$SetObserver$4((RtpReceiver.Observer) obj, j);
                return;
        }
    }

    @Override
    public final Object then(Task task) {
        yt4 yt4Var = (yt4) this.b;
        String str = (String) this.c;
        synchronized (yt4Var) {
            ((pt) yt4Var.c).remove(str);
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

    public se8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void l(View view, float f, float f2) {
    }
}
