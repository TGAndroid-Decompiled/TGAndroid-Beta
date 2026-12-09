package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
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
import java.util.HashMap;
import java.util.HashSet;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpReceiver;
public final class gg8 implements ig8, OnFailureListener, vd, bk, py4, vl3, t1b, elc, CameraView.CameraViewDelegate, Continuation, we9, hw3, vq9, to7, u01, NativeLifecycleLock.NativePointerRunnable, yz9 {
    public final byte a;
    public final Object b;
    public final Object c;

    public gg8(pp8 pp8Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, ArrayList arrayList) {
        this.a = (byte) 7;
        this.b = pp8Var;
        this.c = tL_messageMediaPoll;
    }

    @Override
    public final void A(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        pp8 pp8Var = (pp8) this.b;
        switch (b) {
            case 6:
                xp8 xp8Var = pp8Var.a;
                xp8Var.f0.a((TLRPC.TL_messageMediaToDo) obj);
                xp8Var.finishFragment();
                return;
            default:
                xp8 xp8Var2 = pp8Var.a;
                xp8Var2.f0.a((TLRPC.TL_messageMediaPoll) obj);
                xp8Var2.finishFragment();
                return;
        }
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        k29 k29Var = (k29) this.b;
        k29Var.e.l.remove((TL_stars.SavedStarGift) this.c);
        k29Var.g(true);
        int i = k29Var.b;
        int i2 = (j > njc.h(i).e() ? 1 : (j == njc.h(i).e() ? 0 : -1));
        goa goaVar = k29Var.a;
        if (i2 == 0) {
            m41 b0 = m41.b0(goaVar.a);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = kh6.M0(2131752861, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            e41 O = b0.O(document, M0, kh6.a0(null, null, 2131752862, j07.m(tL_starGiftUnique.num, ',', sb)));
            O.s = false;
            O.j();
        } else {
            e41 O2 = m41.b0(goaVar.a).O(tL_starGiftUnique.getDocument(), kh6.M0(2131752859, null), kh6.a0(null, null, 2131752860, gi3.r(i, j)));
            O2.s = false;
            O2.j();
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.w0.c(true);
        }
    }

    @Override
    public final Object apply(Object obj) {
        su8[] values;
        a0a a0aVar = (a0a) this.b;
        bc0 bc0Var = (bc0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ab0 ab0Var = a0aVar.d;
        ArrayList d = a0aVar.d(sQLiteDatabase, bc0Var, ab0Var.b);
        for (su8 su8Var : su8.values()) {
            if (su8Var != bc0Var.c) {
                int size = ab0Var.b - d.size();
                if (size <= 0) {
                    break;
                }
                d.addAll(a0aVar.d(sQLiteDatabase, bc0Var.b(su8Var), size));
            }
        }
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < d.size(); i++) {
            sb.append(((ob0) d.get(i)).a);
            if (i < d.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        Cursor query = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
        while (query.moveToNext()) {
            try {
                long j = query.getLong(0);
                Set set = (Set) hashMap.get(Long.valueOf(j));
                if (set == null) {
                    set = new HashSet();
                    hashMap.put(Long.valueOf(j), set);
                }
                set.add(new zz9(query.getString(1), query.getString(2)));
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        query.close();
        ListIterator listIterator = d.listIterator();
        while (listIterator.hasNext()) {
            ob0 ob0Var = (ob0) listIterator.next();
            long j2 = ob0Var.a;
            if (hashMap.containsKey(Long.valueOf(j2))) {
                ya0 c = ob0Var.c.c();
                for (zz9 zz9Var : (Set) hashMap.get(Long.valueOf(j2))) {
                    c.a(zz9Var.a, zz9Var.b);
                }
                listIterator.set(new ob0(j2, ob0Var.b, c.b()));
            }
        }
        return d;
    }

    @Override
    public final void b(Canvas canvas) {
        View view = (View) this.c;
        at9 at9Var = ((us9) this.b).Z;
        AtomicReference atomicReference = at9Var.E;
        StaticLayout staticLayout = at9Var.b;
        ArrayList arrayList = at9Var.x;
        wxa.g(view, false, -1, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        bn.drawAnimatedEmojis(canvas, at9Var.b, at9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        TL_stars.SavedStarGift savedStarGift;
        jk jkVar;
        il9 il9Var = (il9) this.b;
        hl9 hl9Var = (hl9) this.c;
        sgc G = il9Var.Z1.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof TL_stars.StarGift) {
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                boolean z = G.s;
                if (!TextUtils.isEmpty(starGift.gift_address) && il9Var.Y1 && !xi7.s1(il9Var.a).n4.y.f) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, il9Var.H0, il9Var.getContext());
                    alertDialog$Builder.a.S = kh6.M0(2131749732, null);
                    alertDialog$Builder.a.U = kh6.M0(2131749733, null);
                    k10.u(null, 2131747497, alertDialog$Builder, null);
                    return;
                }
                if (z) {
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) G.H;
                        de deVar = new de(3, null, il9Var.getContext());
                        deVar.r(400L);
                        long e = njc.h(il9Var.a).e();
                        if (tL_starGiftUnique.resale_ton_only) {
                            jkVar = jk.b;
                        } else {
                            jkVar = jk.a;
                        }
                        jk jkVar2 = jkVar;
                        s5b.u(il9Var.a, jkVar2).E(tL_starGiftUnique, e, null, true, new ab8(il9Var, deVar, jkVar2, tL_starGiftUnique, e));
                        return;
                    }
                } else {
                    ArrayList arrayList = hl9Var.b.l;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 < size) {
                            Object obj2 = arrayList.get(i2);
                            i2++;
                            savedStarGift = (TL_stars.SavedStarGift) obj2;
                            if (savedStarGift.gift == starGift) {
                                break;
                            }
                        } else {
                            savedStarGift = null;
                            break;
                        }
                    }
                    if (savedStarGift != null && savedStarGift.can_craft_at > 0 && savedStarGift.can_craft_at > ConnectionsManager.getInstance(il9Var.a).getCurrentTime()) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(il9Var.getContext());
                        alertDialog$Builder2.a.S = kh6.M0(2131749695, null);
                        alertDialog$Builder2.a.U = bm.V2(kh6.a0(null, null, 2131749696, kh6.x(savedStarGift.can_craft_at, true)));
                        k10.u(null, 2131747497, alertDialog$Builder2, null);
                        return;
                    }
                }
                il9Var.W1.a(starGift);
                il9Var.dismiss();
            }
        }
    }

    @Override
    public final void cancel() {
        ((pz9) this.b).b.removeCallbacks((iz9) this.c);
    }

    public final File d() {
        byte b = this.a;
        Object obj = this.c;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        switch (b) {
            case 2:
                Drawable[] drawableArr = PhotoViewer.f9;
                hf4.H(photoViewer.U);
                return hf4.L((TLObject) obj, null, true, true);
            default:
                Drawable[] drawableArr2 = PhotoViewer.f9;
                hf4.H(photoViewer.U);
                return hf4.O((TLRPC.Message) obj, false, true);
        }
    }

    @Override
    public final Object h(Object obj) {
        rt8 rt8Var = (rt8) this.c;
        Void r8 = (Void) obj;
        PremiumPreviewFragment premiumPreviewFragment = ((st8) this.b).d.n;
        premiumPreviewFragment.o0.d(0, 0.0f, 0, rt8Var.getMeasuredWidth(), -rt8Var.getTier().h, premiumPreviewFragment.P);
        return premiumPreviewFragment.o0.f;
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        boolean z;
        boolean z2;
        n29 n29Var = (n29) this.b;
        l61 l61Var = (l61) this.c;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        long j = ((TL_stars.SavedStarGift) ((sgc) obj).H).gift.id;
        if (n29Var.h1 == j) {
            n29Var.h1 = 0L;
            j = 0;
        } else {
            n29Var.h1 = j;
        }
        if (j != 0) {
            z = true;
        } else {
            z = false;
        }
        l61Var.setEnabled(z);
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof hb8) {
                    hb8 hb8Var = (hb8) childAt;
                    if (n29Var.h1 == hb8Var.getGiftId()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    hb8Var.b(z2, true);
                }
            }
        }
    }

    @Override
    public final void k(int i, int i2) {
        hg8 hg8Var = (hg8) this.b;
        va7 va7Var = hg8Var.e;
        ((ig8) this.c).k(i, i2);
        TextView textView = hg8Var.b;
        if (i2 > 0) {
            textView.setText("+" + i2);
        } else {
            textView.setText(String.valueOf(i2));
        }
        if (textView.getTag() == null) {
            AnimatorSet animatorSet = hg8Var.d;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            textView.setTag(1);
            AnimatorSet animatorSet2 = new AnimatorSet();
            hg8Var.d = animatorSet2;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(textView, property, 1.0f), ObjectAnimator.ofFloat(hg8Var.a, property, 0.0f));
            hg8Var.d.setDuration(250L);
            hg8Var.d.setInterpolator(new DecelerateInterpolator());
            hg8Var.d.addListener(new v48(hg8Var, (byte) 9));
            hg8Var.d.start();
            return;
        }
        bm.r(va7Var);
        bm.g3(va7Var, 1000L);
    }

    @Override
    public final void m(de deVar, int i) {
        ArrayList arrayList;
        TLRPC.EncryptedChat encryptedChat;
        int i2;
        byte b = this.a;
        int i3 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                PhotoViewer photoViewer = ((bj8) obj2).b;
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.j2((ArrayList) obj);
                return;
            case 5:
                boolean[] zArr = (boolean[]) obj;
                PhotoViewer photoViewer2 = ((bj8) obj2).b;
                dl8 dl8Var = photoViewer2.d;
                ArrayList arrayList2 = photoViewer2.Z6;
                ArrayList arrayList3 = photoViewer2.c7;
                ArrayList arrayList4 = photoViewer2.X6;
                ArrayList arrayList5 = photoViewer2.d7;
                ArrayList arrayList6 = photoViewer2.e7;
                if (!dl8Var.N()) {
                    photoViewer2.B(false, false);
                    return;
                } else if (!arrayList4.isEmpty()) {
                    int i4 = photoViewer2.O4;
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        pa7 pa7Var = (pa7) arrayList4.get(photoViewer2.O4);
                        if (pa7Var.q4()) {
                            photoViewer2.B(false, false);
                            ArrayList arrayList7 = new ArrayList();
                            int i5 = photoViewer2.w;
                            if (i5 != 0) {
                                arrayList7.add(Integer.valueOf(i5));
                            } else {
                                arrayList7.add(Integer.valueOf(pa7Var.f1()));
                            }
                            if (gi3.B(pa7.B0(pa7Var.k)) && pa7Var.k.random_id != 0) {
                                ArrayList arrayList8 = new ArrayList();
                                arrayList8.add(Long.valueOf(pa7Var.k.random_id));
                                arrayList = arrayList8;
                                encryptedChat = xi7.s1(photoViewer2.U).a1(Integer.valueOf((int) (pa7.B0(pa7Var.k) & 4294967295L)));
                            } else {
                                arrayList = null;
                                encryptedChat = null;
                            }
                            xi7 s1 = xi7.s1(photoViewer2.U);
                            long B0 = pa7.B0(pa7Var.k);
                            int J1 = pa7.J1(pa7Var.k);
                            boolean z = zArr[0];
                            if (!pa7Var.r1) {
                                if (pa7.d5(pa7Var.k)) {
                                    i3 = 9;
                                } else if (pa7.b4(pa7Var.k)) {
                                    i3 = 5;
                                } else {
                                    i2 = 0;
                                    s1.X(arrayList7, arrayList, encryptedChat, B0, J1, z, i2);
                                    return;
                                }
                            }
                            i2 = i3;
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
                            xi7.s1(photoViewer2.U).X(arrayList9, null, null, pa7.B0(message), message.quick_reply_shortcut_id, true, 0);
                            dv7.f(photoViewer2.U).k(42, new Object[0]);
                        }
                        if (photoViewer2.L0()) {
                            int i7 = (photoViewer2.y5 > 0L ? 1 : (photoViewer2.y5 == 0L ? 0 : -1));
                            int i8 = photoViewer2.U;
                            if (i7 > 0) {
                                xi7.s1(i8).j0(null);
                            } else {
                                xi7.s1(i8).z(-photoViewer2.y5, null, null, null, null, 0.0d, null, null, null, null);
                            }
                            photoViewer2.B(false, false);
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
                                xi7.s1(photoViewer2.U).j0(tL_inputPhoto);
                            }
                            ml7 a0 = ml7.a0(photoViewer2.U);
                            a0.a.b(new ek7(a0, photoViewer2.y5, photo.id, (byte) 0));
                            arrayList2.remove(photoViewer2.O4);
                            photoViewer2.b7.remove(photoViewer2.O4);
                            photoViewer2.a7.remove(photoViewer2.O4);
                            arrayList3.remove(photoViewer2.O4);
                            arrayList6.remove(photoViewer2.O4);
                            if (arrayList2.isEmpty()) {
                                photoViewer2.B(false, false);
                            } else {
                                int i9 = photoViewer2.O4;
                                if (i9 >= arrayList6.size()) {
                                    i9 = arrayList6.size() - 1;
                                }
                                photoViewer2.O4 = -1;
                                photoViewer2.K1(i9);
                            }
                            if (message == null) {
                                dv7.f(photoViewer2.U).k(42, new Object[0]);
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
                        photoViewer2.B(false, false);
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
            case 6:
            case 7:
            case 8:
            case 9:
            default:
                il3 il3Var = (il3) obj2;
                il3Var.getClass();
                deVar.dismiss();
                il3Var.M0.getDownloadController().j((ArrayList) obj);
                il3Var.R(false);
                return;
            case 10:
                ((PrivacyControlActivity) obj2).x0();
                ((SharedPreferences) obj).edit().putBoolean("privacyAlertShowed", true).commit();
                return;
            case 11:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                TLRPC.TL_payments_clearSavedInfo tL_payments_clearSavedInfo = new TLRPC.TL_payments_clearSavedInfo();
                boolean[] zArr2 = privacySettingsActivity.a0;
                tL_payments_clearSavedInfo.credentials = zArr2[1];
                tL_payments_clearSavedInfo.info = zArr2[0];
                privacySettingsActivity.getUserConfig().y = null;
                privacySettingsActivity.getUserConfig().u(false);
                privacySettingsActivity.getConnectionsManager().sendRequest(tL_payments_clearSavedInfo, new qr7(privacySettingsActivity, (ktb) obj, (byte) 11));
                return;
            case 12:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj2).H2((ri2[]) obj);
                return;
            case 13:
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList10 = new ArrayList();
                arrayList10.add(user);
                ProfileActivity profileActivity = ((iz8) obj2).b;
                RectF rectF2 = ProfileActivity.s7;
                profileActivity.getContactsController().i(arrayList10, true);
                user.contact = false;
                profileActivity.j4(false, false);
                return;
        }
    }

    @Override
    public final void o() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 21:
                ((en9) obj2).i();
                ((dn9) obj).g2();
                return;
            default:
                rt9 rt9Var = (rt9) obj2;
                ut9 ut9Var = (ut9) obj;
                TL_iv.pageTableCell pagetablecell = ut9Var.b;
                if (pagetablecell != null) {
                    orb.d(pagetablecell, ut9Var.a.getText());
                }
                rp9 rp9Var = rt9Var.F;
                if (rp9Var != null && rt9Var.a != null) {
                    rp9Var.a.d4();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onCameraInit() {
        s79 s79Var = (s79) this.b;
        ((CameraView) this.c).animate().alpha(1.0f).setDuration(180L).start();
        if (!s79Var.W && !s79Var.i0 && !s79Var.m0) {
            s79Var.i0 = true;
            s79Var.h0.postDelayed(s79Var.z0, 150L);
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        qh8 qh8Var = (qh8) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        qh8Var.D0 = false;
        mf4.g(exc, true);
        if (Build.VERSION.SDK_INT >= 24 && (exc instanceof nm7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && qh8Var.isAttachedToWindow()) {
            bm.g3(new y38(qh8Var, bitmap, (byte) 20), 2000L);
        } else {
            qh8Var.E0 = true;
        }
    }

    @Override
    public final boolean p0(View view) {
        return false;
    }

    @Override
    public final boolean r(bm3 bm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f8c f8cVar) {
        yt8 yt8Var = (yt8) this.b;
        String str = (String) this.c;
        yt8Var.getClass();
        long j = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            j = ((ll7) arrayList.get(i3)).a;
            yt8Var.n1.getSendMessagesHelper().q0(ofa.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
        }
        bm3Var.finishFragment();
        go0.h(j);
        return true;
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 22:
                TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = new TL_keyboard.TL_inlineButtonTypeUserProfile();
                tL_inlineButtonTypeUserProfile.user_id = j;
                ((gq9) obj2).a((String) obj, tL_inlineButtonTypeUserProfile);
                return;
            default:
                ((RtpReceiver) obj2).lambda$SetObserver$4((RtpReceiver.Observer) obj, j);
                return;
        }
    }

    @Override
    public final Object then(Task task) {
        kt4 kt4Var = (kt4) this.b;
        String str = (String) this.c;
        synchronized (kt4Var) {
            ((ot) kt4Var.c).remove(str);
        }
        return task;
    }

    @Override
    public final boolean u(bm3 bm3Var) {
        return false;
    }

    public gg8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }
}
