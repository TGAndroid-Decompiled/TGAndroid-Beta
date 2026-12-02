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
public final class md8 implements od8, OnFailureListener, md, oj, wx4, ll3, cza, oic, CameraView.CameraViewDelegate, Continuation, bc9, xv3, ko9, vm7, j01, NativeLifecycleLock.NativePointerRunnable, lx9 {
    public final byte a;
    public final Object b;
    public final Object c;

    public md8(um8 um8Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, ArrayList arrayList) {
        this.a = (byte) 7;
        this.b = um8Var;
        this.c = tL_messageMediaPoll;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void a(Canvas canvas) {
        View view = (View) this.c;
        qq9 qq9Var = ((kq9) this.b).Z;
        AtomicReference atomicReference = qq9Var.E;
        StaticLayout staticLayout = qq9Var.b;
        ArrayList arrayList = qq9Var.x;
        fva.h(view, false, -1, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        om.drawAnimatedEmojis(canvas, qq9Var.b, qq9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override
    public final Object apply(Object obj) {
        wr8[] values;
        nx9 nx9Var = (nx9) this.b;
        qb0 qb0Var = (qb0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        pa0 pa0Var = nx9Var.d;
        ArrayList d = nx9Var.d(sQLiteDatabase, qb0Var, pa0Var.b);
        for (wr8 wr8Var : wr8.values()) {
            if (wr8Var != qb0Var.c) {
                int size = pa0Var.b - d.size();
                if (size <= 0) {
                    break;
                }
                d.addAll(nx9Var.d(sQLiteDatabase, qb0Var.b(wr8Var), size));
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
                set.add(new mx9(query.getString(1), query.getString(2)));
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
                for (mx9 mx9Var : (Set) hashMap.get(Long.valueOf(j2))) {
                    c.a(mx9Var.a, mx9Var.b);
                }
                listIterator.set(new db0(j2, db0Var.b, c.b()));
            }
        }
        return d;
    }

    @Override
    public final void b(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        kz8 kz8Var = (kz8) this.b;
        kz8Var.e.l.remove((TL_stars.SavedStarGift) this.c);
        kz8Var.f(true);
        int i = kz8Var.b;
        int i2 = (j > ygc.h(i).e() ? 1 : (j == ygc.h(i).e() ? 0 : -1));
        rla rlaVar = kz8Var.a;
        if (i2 == 0) {
            b41 b0 = b41.b0(rlaVar.a);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = pf6.M0(2131752860, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            t31 O = b0.O(document, M0, pf6.a0(null, null, 2131752861, ny6.m(tL_starGiftUnique.num, ',', sb)));
            O.s = false;
            O.j();
        } else {
            t31 O2 = b41.b0(rlaVar.a).O(tL_starGiftUnique.getDocument(), pf6.M0(2131752858, null), pf6.a0(null, null, 2131752859, uh3.r(i, j)));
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
                qe4.H(photoViewer.U);
                return qe4.L((TLObject) obj, null, true, true);
            default:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                qe4.H(photoViewer.U);
                return qe4.O((TLRPC.Message) obj, false, true);
        }
    }

    @Override
    public final void cancel() {
        ((bx9) this.b).b.removeCallbacks((uw9) this.c);
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        boolean z;
        boolean z2;
        nz8 nz8Var = (nz8) this.b;
        a61 a61Var = (a61) this.c;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        long j = ((TL_stars.SavedStarGift) ((cec) obj).H).gift.id;
        if (nz8Var.h1 == j) {
            nz8Var.h1 = 0L;
            j = 0;
        } else {
            nz8Var.h1 = j;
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
                if (childAt instanceof n88) {
                    n88 n88Var = (n88) childAt;
                    if (nz8Var.h1 == n88Var.getGiftId()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    n88Var.b(z2, true);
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
        xi9 xi9Var = (xi9) this.b;
        wi9 wi9Var = (wi9) this.c;
        cec G = xi9Var.Z1.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof TL_stars.StarGift) {
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                boolean z = G.s;
                if (!TextUtils.isEmpty(starGift.gift_address) && xi9Var.Y1 && !zg7.s1(xi9Var.a).l4.y.f) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, xi9Var.H0, xi9Var.getContext());
                    alertDialog$Builder.a.S = pf6.M0(2131749730, null);
                    alertDialog$Builder.a.U = pf6.M0(2131749731, null);
                    z00.u(null, 2131747545, alertDialog$Builder, null);
                    return;
                }
                if (z) {
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) G.H;
                        pd pdVar = new pd(3, null, xi9Var.getContext());
                        pdVar.q(400L);
                        long e = ygc.h(xi9Var.a).e();
                        if (tL_starGiftUnique.resale_ton_only) {
                            wjVar = wj.b;
                        } else {
                            wjVar = wj.a;
                        }
                        wj wjVar2 = wjVar;
                        c3b.u(xi9Var.a, wjVar2).E(tL_starGiftUnique, e, null, true, new g88(xi9Var, pdVar, wjVar2, tL_starGiftUnique, e));
                        return;
                    }
                } else {
                    ArrayList arrayList = wi9Var.b.l;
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
                    if (savedStarGift != null && savedStarGift.can_craft_at > 0 && savedStarGift.can_craft_at > ConnectionsManager.getInstance(xi9Var.a).getCurrentTime()) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(xi9Var.getContext());
                        alertDialog$Builder2.a.S = pf6.M0(2131749693, null);
                        alertDialog$Builder2.a.U = ol.T2(pf6.a0(null, null, 2131749694, pf6.x(savedStarGift.can_craft_at, true)));
                        z00.u(null, 2131747545, alertDialog$Builder2, null);
                        return;
                    }
                }
                xi9Var.W1.a(starGift);
                xi9Var.dismiss();
            }
        }
    }

    @Override
    public final Object j(Object obj) {
        wq8 wq8Var = (wq8) this.c;
        Void r8 = (Void) obj;
        PremiumPreviewFragment premiumPreviewFragment = ((xq8) this.b).d.n;
        premiumPreviewFragment.o0.d(0, 0.0f, 0, wq8Var.getMeasuredWidth(), -wq8Var.getTier().h, premiumPreviewFragment.P);
        return premiumPreviewFragment.o0.f;
    }

    @Override
    public final void k(int i, int i2) {
        nd8 nd8Var = (nd8) this.b;
        z87 z87Var = nd8Var.e;
        ((od8) this.c).k(i, i2);
        TextView textView = nd8Var.b;
        if (i2 > 0) {
            textView.setText("+" + i2);
        } else {
            textView.setText(String.valueOf(i2));
        }
        if (textView.getTag() == null) {
            AnimatorSet animatorSet = nd8Var.d;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            textView.setTag(1);
            AnimatorSet animatorSet2 = new AnimatorSet();
            nd8Var.d = animatorSet2;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(textView, property, 1.0f), ObjectAnimator.ofFloat(nd8Var.a, property, 0.0f));
            nd8Var.d.setDuration(250L);
            nd8Var.d.setInterpolator(new DecelerateInterpolator());
            nd8Var.d.addListener(new kb8(nd8Var, (byte) 3));
            nd8Var.d.start();
            return;
        }
        ol.r(z87Var);
        ol.e3(z87Var, 1000L);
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
                PhotoViewer photoViewer = ((ig8) obj2).b;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.j2((ArrayList) obj);
                return;
            case 5:
                boolean[] zArr = (boolean[]) obj;
                PhotoViewer photoViewer2 = ((ig8) obj2).b;
                hi8 hi8Var = photoViewer2.d;
                ArrayList arrayList2 = photoViewer2.Z6;
                ArrayList arrayList3 = photoViewer2.c7;
                ArrayList arrayList4 = photoViewer2.X6;
                ArrayList arrayList5 = photoViewer2.d7;
                ArrayList arrayList6 = photoViewer2.e7;
                if (!hi8Var.N()) {
                    photoViewer2.z(false, false);
                    return;
                } else if (!arrayList4.isEmpty()) {
                    int i4 = photoViewer2.O4;
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        t87 t87Var = (t87) arrayList4.get(photoViewer2.O4);
                        if (t87Var.p4()) {
                            photoViewer2.z(false, false);
                            ArrayList arrayList7 = new ArrayList();
                            int i5 = photoViewer2.w;
                            if (i5 != 0) {
                                arrayList7.add(Integer.valueOf(i5));
                            } else {
                                arrayList7.add(Integer.valueOf(t87Var.e1()));
                            }
                            if (uh3.B(t87.B0(t87Var.k)) && t87Var.k.random_id != 0) {
                                ArrayList arrayList8 = new ArrayList();
                                arrayList8.add(Long.valueOf(t87Var.k.random_id));
                                arrayList = arrayList8;
                                encryptedChat = zg7.s1(photoViewer2.U).a1(Integer.valueOf((int) (t87.B0(t87Var.k) & 4294967295L)));
                            } else {
                                arrayList = null;
                                encryptedChat = null;
                            }
                            zg7 s1 = zg7.s1(photoViewer2.U);
                            long B0 = t87.B0(t87Var.k);
                            int I1 = t87.I1(t87Var.k);
                            boolean z = zArr[0];
                            if (t87Var.r1) {
                                i2 = 1;
                            } else {
                                if (t87.c5(t87Var.k)) {
                                    i3 = 9;
                                } else if (t87.a4(t87Var.k)) {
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
                            zg7.s1(photoViewer2.U).X(arrayList9, null, null, t87.B0(message), message.quick_reply_shortcut_id, true, 0);
                            es7.f(photoViewer2.U).k(40, new Object[0]);
                        }
                        if (photoViewer2.L0()) {
                            int i7 = (photoViewer2.y5 > 0L ? 1 : (photoViewer2.y5 == 0L ? 0 : -1));
                            int i8 = photoViewer2.U;
                            if (i7 > 0) {
                                zg7.s1(i8).j0(null);
                            } else {
                                zg7.s1(i8).z(-photoViewer2.y5, null, null, null, null, 0.0d, null, null, null, null);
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
                                zg7.s1(photoViewer2.U).j0(tL_inputPhoto);
                            }
                            pj7 a0 = pj7.a0(photoViewer2.U);
                            a0.a.c(new gi7(a0, photoViewer2.y5, photo.id, (byte) 0));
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
                                es7.f(photoViewer2.U).k(40, new Object[0]);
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
                zy8 zy8Var = (zy8) obj2;
                qic qicVar = (qic) obj;
                String obj3 = zy8Var.getText().toString();
                if (obj3.length() > 0 && obj3.length() <= 12) {
                    qicVar.a(obj3);
                    pdVar.dismiss();
                    return;
                }
                ol.A3(zy8Var);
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
                privacySettingsActivity.getConnectionsManager().sendRequest(tL_payments_clearSavedInfo, new rp7(privacySettingsActivity, (uqb) obj, (byte) 11));
                return;
            case 12:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj2).x2((ii2[]) obj);
                return;
            case 13:
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList10 = new ArrayList();
                arrayList10.add(user);
                ProfileActivity profileActivity = ((mw8) obj2).b;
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
                ((tk9) obj2).i();
                ((sk9) obj).f2();
                return;
            default:
                hr9 hr9Var = (hr9) obj2;
                kr9 kr9Var = (kr9) obj;
                TL_iv.pageTableCell pagetablecell = kr9Var.b;
                if (pagetablecell != null) {
                    xob.d(pagetablecell, kr9Var.a.getText());
                }
                gn9 gn9Var = hr9Var.F;
                if (gn9Var != null && hr9Var.a != null) {
                    gn9Var.a.d4();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onCameraInit() {
        u49 u49Var = (u49) this.b;
        ((CameraView) this.c).animate().alpha(1.0f).setDuration(180L).start();
        if (!u49Var.W && !u49Var.i0 && !u49Var.m0) {
            u49Var.i0 = true;
            u49Var.h0.postDelayed(u49Var.z0, 150L);
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        we8 we8Var = (we8) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        we8Var.D0 = false;
        ve4.g(exc, true);
        if (Build.VERSION.SDK_INT >= 24 && (exc instanceof qk7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && we8Var.isAttachedToWindow()) {
            ol.e3(new d78(we8Var, bitmap, (byte) 7), 2000L);
        } else {
            we8Var.E0 = true;
        }
    }

    @Override
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r5c r5cVar) {
        dr8 dr8Var = (dr8) this.b;
        String str = (String) this.c;
        dr8Var.getClass();
        long j = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            j = ((oj7) arrayList.get(i3)).a;
            dr8Var.n1.getSendMessagesHelper().q0(bda.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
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
                ((vn9) obj2).a((String) obj, tL_inlineButtonTypeUserProfile);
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
        em4 em4Var = (em4) this.b;
        String str = (String) this.c;
        synchronized (em4Var) {
            ((bt) em4Var.c).remove(str);
        }
        return task;
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        um8 um8Var = (um8) this.b;
        switch (b) {
            case 6:
                cn8 cn8Var = um8Var.a;
                cn8Var.f0.a((TLRPC.TL_messageMediaToDo) obj);
                cn8Var.finishFragment();
                return;
            default:
                cn8 cn8Var2 = um8Var.a;
                cn8Var2.f0.a((TLRPC.TL_messageMediaPoll) obj);
                cn8Var2.finishFragment();
                return;
        }
    }

    public md8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void J(View view, float f, float f2) {
    }
}
