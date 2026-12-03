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
public final class ld8 implements nd8, OnFailureListener, md, oj, vx4, ll3, bza, nic, CameraView.CameraViewDelegate, Continuation, ac9, xv3, jo9, um7, j01, NativeLifecycleLock.NativePointerRunnable, kx9 {
    public final byte a;
    public final Object b;
    public final Object c;

    public ld8(tm8 tm8Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, ArrayList arrayList) {
        this.a = (byte) 7;
        this.b = tm8Var;
        this.c = tL_messageMediaPoll;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void a(Canvas canvas) {
        View view = (View) this.c;
        pq9 pq9Var = ((jq9) this.b).Z;
        AtomicReference atomicReference = pq9Var.E;
        StaticLayout staticLayout = pq9Var.b;
        ArrayList arrayList = pq9Var.x;
        eva.h(view, false, -1, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        om.drawAnimatedEmojis(canvas, pq9Var.b, pq9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override
    public final Object apply(Object obj) {
        vr8[] values;
        mx9 mx9Var = (mx9) this.b;
        qb0 qb0Var = (qb0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        pa0 pa0Var = mx9Var.d;
        ArrayList d = mx9Var.d(sQLiteDatabase, qb0Var, pa0Var.b);
        for (vr8 vr8Var : vr8.values()) {
            if (vr8Var != qb0Var.c) {
                int size = pa0Var.b - d.size();
                if (size <= 0) {
                    break;
                }
                d.addAll(mx9Var.d(sQLiteDatabase, qb0Var.b(vr8Var), size));
            }
        }
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < d.size(); i++) {
            sb.append(((db0) d.get(i)).a);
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
                set.add(new lx9(query.getString(1), query.getString(2)));
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        query.close();
        ListIterator listIterator = d.listIterator();
        while (listIterator.hasNext()) {
            db0 db0Var = (db0) listIterator.next();
            long j2 = db0Var.a;
            if (hashMap.containsKey(Long.valueOf(j2))) {
                na0 c = db0Var.c.c();
                for (lx9 lx9Var : (Set) hashMap.get(Long.valueOf(j2))) {
                    c.a(lx9Var.a, lx9Var.b);
                }
                listIterator.set(new db0(j2, db0Var.b, c.b()));
            }
        }
        return d;
    }

    @Override
    public final void b(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        jz8 jz8Var = (jz8) this.b;
        jz8Var.e.l.remove((TL_stars.SavedStarGift) this.c);
        jz8Var.f(true);
        int i = jz8Var.b;
        int i2 = (j > xgc.h(i).e() ? 1 : (j == xgc.h(i).e() ? 0 : -1));
        qla qlaVar = jz8Var.a;
        if (i2 == 0) {
            b41 b0 = b41.b0(qlaVar.a);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = of6.M0(2131752860, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            t31 O = b0.O(document, M0, of6.a0(null, null, 2131752861, my6.m(tL_starGiftUnique.num, ',', sb)));
            O.s = false;
            O.j();
        } else {
            t31 O2 = b41.b0(qlaVar.a).O(tL_starGiftUnique.getDocument(), of6.M0(2131752858, null), of6.a0(null, null, 2131752859, uh3.r(i, j)));
            O2.s = false;
            O2.j();
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.w0.c(true);
        }
    }

    public final File c() {
        byte b = this.a;
        Object obj = this.c;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        switch (b) {
            case 2:
                Drawable[] drawableArr = PhotoViewer.e9;
                pe4.H(photoViewer.U);
                return pe4.L((TLObject) obj, null, true, true);
            default:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                pe4.H(photoViewer.U);
                return pe4.O((TLRPC.Message) obj, false, true);
        }
    }

    @Override
    public final void cancel() {
        ((ax9) this.b).b.removeCallbacks((tw9) this.c);
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        boolean z;
        boolean z2;
        mz8 mz8Var = (mz8) this.b;
        a61 a61Var = (a61) this.c;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        long j = ((TL_stars.SavedStarGift) ((bec) obj).H).gift.id;
        if (mz8Var.h1 == j) {
            mz8Var.h1 = 0L;
            j = 0;
        } else {
            mz8Var.h1 = j;
        }
        if (j != 0) {
            z = true;
        } else {
            z = false;
        }
        a61Var.setEnabled(z);
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof m88) {
                    m88 m88Var = (m88) childAt;
                    if (mz8Var.h1 == m88Var.getGiftId()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    m88Var.b(z2, true);
                }
            }
        }
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        TL_stars.SavedStarGift savedStarGift;
        wj wjVar;
        wi9 wi9Var = (wi9) this.b;
        vi9 vi9Var = (vi9) this.c;
        bec G = wi9Var.Z1.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof TL_stars.StarGift) {
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                boolean z = G.s;
                if (!TextUtils.isEmpty(starGift.gift_address) && wi9Var.Y1 && !yg7.s1(wi9Var.a).l4.y.f) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wi9Var.H0, wi9Var.getContext());
                    alertDialog$Builder.a.S = of6.M0(2131749730, null);
                    alertDialog$Builder.a.U = of6.M0(2131749731, null);
                    z00.u(null, 2131747545, alertDialog$Builder, null);
                    return;
                }
                if (z) {
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) G.H;
                        pd pdVar = new pd(3, null, wi9Var.getContext());
                        pdVar.q(400L);
                        long e = xgc.h(wi9Var.a).e();
                        if (tL_starGiftUnique.resale_ton_only) {
                            wjVar = wj.b;
                        } else {
                            wjVar = wj.a;
                        }
                        wj wjVar2 = wjVar;
                        b3b.u(wi9Var.a, wjVar2).E(tL_starGiftUnique, e, null, true, new f88(wi9Var, pdVar, wjVar2, tL_starGiftUnique, e));
                        return;
                    }
                } else {
                    ArrayList arrayList = vi9Var.b.l;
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
                    if (savedStarGift != null && savedStarGift.can_craft_at > 0 && savedStarGift.can_craft_at > ConnectionsManager.getInstance(wi9Var.a).getCurrentTime()) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(wi9Var.getContext());
                        alertDialog$Builder2.a.S = of6.M0(2131749693, null);
                        alertDialog$Builder2.a.U = ol.T2(of6.a0(null, null, 2131749694, of6.x(savedStarGift.can_craft_at, true)));
                        z00.u(null, 2131747545, alertDialog$Builder2, null);
                        return;
                    }
                }
                wi9Var.W1.a(starGift);
                wi9Var.dismiss();
            }
        }
    }

    @Override
    public final Object j(Object obj) {
        vq8 vq8Var = (vq8) this.c;
        Void r8 = (Void) obj;
        PremiumPreviewFragment premiumPreviewFragment = ((wq8) this.b).d.n;
        premiumPreviewFragment.o0.d(0, 0.0f, 0, vq8Var.getMeasuredWidth(), -vq8Var.getTier().h, premiumPreviewFragment.P);
        return premiumPreviewFragment.o0.f;
    }

    @Override
    public final void k(int i, int i2) {
        md8 md8Var = (md8) this.b;
        y87 y87Var = md8Var.e;
        ((nd8) this.c).k(i, i2);
        TextView textView = md8Var.b;
        if (i2 > 0) {
            textView.setText("+" + i2);
        } else {
            textView.setText(String.valueOf(i2));
        }
        if (textView.getTag() == null) {
            AnimatorSet animatorSet = md8Var.d;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            textView.setTag(1);
            AnimatorSet animatorSet2 = new AnimatorSet();
            md8Var.d = animatorSet2;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(textView, property, 1.0f), ObjectAnimator.ofFloat(md8Var.a, property, 0.0f));
            md8Var.d.setDuration(250L);
            md8Var.d.setInterpolator(new DecelerateInterpolator());
            md8Var.d.addListener(new jb8(md8Var, (byte) 3));
            md8Var.d.start();
            return;
        }
        ol.r(y87Var);
        ol.e3(y87Var, 1000L);
    }

    @Override
    public final void n(pd pdVar, int i) {
        ArrayList arrayList;
        TLRPC.EncryptedChat encryptedChat;
        int i2;
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                PhotoViewer photoViewer = ((hg8) obj2).b;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.j2((ArrayList) obj);
                return;
            case 5:
                boolean[] zArr = (boolean[]) obj;
                PhotoViewer photoViewer2 = ((hg8) obj2).b;
                gi8 gi8Var = photoViewer2.d;
                ArrayList arrayList2 = photoViewer2.Z6;
                ArrayList arrayList3 = photoViewer2.c7;
                ArrayList arrayList4 = photoViewer2.X6;
                ArrayList arrayList5 = photoViewer2.d7;
                ArrayList arrayList6 = photoViewer2.e7;
                if (!gi8Var.N()) {
                    photoViewer2.z(false, false);
                    return;
                } else if (!arrayList4.isEmpty()) {
                    int i4 = photoViewer2.O4;
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        s87 s87Var = (s87) arrayList4.get(photoViewer2.O4);
                        if (s87Var.p4()) {
                            photoViewer2.z(false, false);
                            ArrayList arrayList7 = new ArrayList();
                            int i5 = photoViewer2.w;
                            if (i5 != 0) {
                                arrayList7.add(Integer.valueOf(i5));
                            } else {
                                arrayList7.add(Integer.valueOf(s87Var.e1()));
                            }
                            if (uh3.B(s87.B0(s87Var.k)) && s87Var.k.random_id != 0) {
                                ArrayList arrayList8 = new ArrayList();
                                arrayList8.add(Long.valueOf(s87Var.k.random_id));
                                arrayList = arrayList8;
                                encryptedChat = yg7.s1(photoViewer2.U).a1(Integer.valueOf((int) (s87.B0(s87Var.k) & 4294967295L)));
                            } else {
                                arrayList = null;
                                encryptedChat = null;
                            }
                            yg7 s1 = yg7.s1(photoViewer2.U);
                            long B0 = s87.B0(s87Var.k);
                            int I1 = s87.I1(s87Var.k);
                            boolean z = zArr[0];
                            if (s87Var.r1) {
                                i2 = 1;
                            } else {
                                if (s87.c5(s87Var.k)) {
                                    i3 = 9;
                                } else if (s87.a4(s87Var.k)) {
                                    i3 = 5;
                                }
                                i2 = i3;
                            }
                            s1.X(arrayList7, arrayList, encryptedChat, B0, I1, z, i2);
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
                            yg7.s1(photoViewer2.U).X(arrayList9, null, null, s87.B0(message), message.quick_reply_shortcut_id, true, 0);
                            ds7.f(photoViewer2.U).k(40, new Object[0]);
                        }
                        if (photoViewer2.L0()) {
                            int i7 = (photoViewer2.y5 > 0L ? 1 : (photoViewer2.y5 == 0L ? 0 : -1));
                            int i8 = photoViewer2.U;
                            if (i7 > 0) {
                                yg7.s1(i8).j0(null);
                            } else {
                                yg7.s1(i8).z(-photoViewer2.y5, null, null, null, null, 0.0d, null, null, null, null);
                            }
                            photoViewer2.z(false, false);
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
                                yg7.s1(photoViewer2.U).j0(tL_inputPhoto);
                            }
                            oj7 a0 = oj7.a0(photoViewer2.U);
                            a0.a.c(new fi7(a0, photoViewer2.y5, photo.id, (byte) 0));
                            arrayList2.remove(photoViewer2.O4);
                            photoViewer2.b7.remove(photoViewer2.O4);
                            photoViewer2.a7.remove(photoViewer2.O4);
                            arrayList3.remove(photoViewer2.O4);
                            arrayList6.remove(photoViewer2.O4);
                            if (arrayList2.isEmpty()) {
                                photoViewer2.z(false, false);
                            } else {
                                int i9 = photoViewer2.O4;
                                if (i9 >= arrayList6.size()) {
                                    i9 = arrayList6.size() - 1;
                                }
                                photoViewer2.O4 = -1;
                                photoViewer2.K1(i9);
                            }
                            if (message == null) {
                                ds7.f(photoViewer2.U).k(40, new Object[0]);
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
                        photoViewer2.z(false, false);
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
                yy8 yy8Var = (yy8) obj2;
                pic picVar = (pic) obj;
                String obj3 = yy8Var.getText().toString();
                if (obj3.length() > 0 && obj3.length() <= 12) {
                    picVar.a(obj3);
                    pdVar.dismiss();
                    return;
                }
                ol.A3(yy8Var);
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
                privacySettingsActivity.getConnectionsManager().sendRequest(tL_payments_clearSavedInfo, new qp7(privacySettingsActivity, (tqb) obj, (byte) 11));
                return;
            case 12:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj2).x2((ii2[]) obj);
                return;
            case 13:
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList10 = new ArrayList();
                arrayList10.add(user);
                ProfileActivity profileActivity = ((lw8) obj2).b;
                RectF rectF2 = ProfileActivity.Z6;
                profileActivity.getContactsController().i(arrayList10, true);
                user.contact = false;
                profileActivity.Z3(false, false);
                return;
        }
    }

    @Override
    public final void o() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 22:
                ((sk9) obj2).i();
                ((rk9) obj).f2();
                return;
            default:
                gr9 gr9Var = (gr9) obj2;
                jr9 jr9Var = (jr9) obj;
                TL_iv.pageTableCell pagetablecell = jr9Var.b;
                if (pagetablecell != null) {
                    wob.d(pagetablecell, jr9Var.a.getText());
                }
                fn9 fn9Var = gr9Var.F;
                if (fn9Var != null && gr9Var.a != null) {
                    fn9Var.a.d4();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onCameraInit() {
        t49 t49Var = (t49) this.b;
        ((CameraView) this.c).animate().alpha(1.0f).setDuration(180L).start();
        if (!t49Var.W && !t49Var.i0 && !t49Var.m0) {
            t49Var.i0 = true;
            t49Var.h0.postDelayed(t49Var.z0, 150L);
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        ve8 ve8Var = (ve8) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        ve8Var.D0 = false;
        ue4.g(exc, true);
        if (Build.VERSION.SDK_INT >= 24 && (exc instanceof pk7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && ve8Var.isAttachedToWindow()) {
            ol.e3(new c78(ve8Var, bitmap, (byte) 7), 2000L);
        } else {
            ve8Var.E0 = true;
        }
    }

    @Override
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, q5c q5cVar) {
        cr8 cr8Var = (cr8) this.b;
        String str = (String) this.c;
        cr8Var.getClass();
        long j = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            j = ((nj7) arrayList.get(i3)).a;
            cr8Var.n1.getSendMessagesHelper().q0(ada.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
        }
        rl3Var.finishFragment();
        vn0.h(j);
        return true;
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 23:
                TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = new TL_keyboard.TL_inlineButtonTypeUserProfile();
                tL_inlineButtonTypeUserProfile.user_id = j;
                ((un9) obj2).a((String) obj, tL_inlineButtonTypeUserProfile);
                return;
            default:
                ((RtpReceiver) obj2).lambda$SetObserver$4((RtpReceiver.Observer) obj, j);
                return;
        }
    }

    @Override
    public final boolean t(rl3 rl3Var) {
        return false;
    }

    @Override
    public final Object then(Task task) {
        dm4 dm4Var = (dm4) this.b;
        String str = (String) this.c;
        synchronized (dm4Var) {
            ((bt) dm4Var.c).remove(str);
        }
        return task;
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        tm8 tm8Var = (tm8) this.b;
        switch (b) {
            case 6:
                bn8 bn8Var = tm8Var.a;
                bn8Var.f0.a((TLRPC.TL_messageMediaToDo) obj);
                bn8Var.finishFragment();
                return;
            default:
                bn8 bn8Var2 = tm8Var.a;
                bn8Var2.f0.a((TLRPC.TL_messageMediaPoll) obj);
                bn8Var2.finishFragment();
                return;
        }
    }

    public ld8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void J(View view, float f, float f2) {
    }
}
