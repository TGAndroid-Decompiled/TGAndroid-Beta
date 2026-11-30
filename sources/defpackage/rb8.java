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
public final class rb8 implements ub8, OnFailureListener, fd, hj, fw4, ak3, exa, lgc, CameraView.CameraViewDelegate, Continuation, ga9, ju3, qm9, fl7, mz0, NativeLifecycleLock.NativePointerRunnable, sv9 {
    public final byte a;
    public final Object b;
    public final Object c;

    public rb8(zk8 zk8Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, ArrayList arrayList) {
        this.a = (byte) 7;
        this.b = zk8Var;
        this.c = tL_messageMediaPoll;
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final void a(Canvas canvas) {
        View view = (View) this.c;
        vo9 vo9Var = ((po9) this.b).Z;
        AtomicReference atomicReference = vo9Var.E;
        StaticLayout staticLayout = vo9Var.b;
        ArrayList arrayList = vo9Var.x;
        hta.h(view, false, -1, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        hm.drawAnimatedEmojis(canvas, vo9Var.b, vo9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override
    public final Object apply(Object obj) {
        cq8[] values;
        uv9 uv9Var = (uv9) this.b;
        ta0 ta0Var = (ta0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        s90 s90Var = uv9Var.d;
        ArrayList d = uv9Var.d(sQLiteDatabase, ta0Var, s90Var.b);
        for (cq8 cq8Var : cq8.values()) {
            if (cq8Var != ta0Var.c) {
                int size = s90Var.b - d.size();
                if (size <= 0) {
                    break;
                }
                d.addAll(uv9Var.d(sQLiteDatabase, ta0Var.b(cq8Var), size));
            }
        }
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < d.size(); i++) {
            sb.append(((ga0) d.get(i)).a);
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
                set.add(new tv9(query.getString(1), query.getString(2)));
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        query.close();
        ListIterator listIterator = d.listIterator();
        while (listIterator.hasNext()) {
            ga0 ga0Var = (ga0) listIterator.next();
            long j2 = ga0Var.a;
            if (hashMap.containsKey(Long.valueOf(j2))) {
                q90 c = ga0Var.c.c();
                for (tv9 tv9Var : (Set) hashMap.get(Long.valueOf(j2))) {
                    c.a(tv9Var.a, tv9Var.b);
                }
                listIterator.set(new ga0(j2, ga0Var.b, c.b()));
            }
        }
        return d;
    }

    @Override
    public final void b(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        px8 px8Var = (px8) this.b;
        px8Var.e.l.remove((TL_stars.SavedStarGift) this.c);
        px8Var.f(true);
        int i = px8Var.b;
        int i2 = (j > wec.h(i).e() ? 1 : (j == wec.h(i).e() ? 0 : -1));
        wja wjaVar = px8Var.a;
        if (i2 == 0) {
            e31 b0 = e31.b0(wjaVar.a);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = xd6.M0(2131752860, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            w21 O = b0.O(document, M0, xd6.a0(null, null, 2131752861, uv6.m(tL_starGiftUnique.num, ',', sb)));
            O.s = false;
            O.j();
        } else {
            w21 O2 = e31.b0(wjaVar.a).O(tL_starGiftUnique.getDocument(), xd6.M0(2131752858, null), xd6.a0(null, null, 2131752859, ig3.r(i, j)));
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
                zc4.H(photoViewer.U);
                return zc4.K((TLObject) obj, null, true, true);
            default:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                zc4.H(photoViewer.U);
                return zc4.N((TLRPC.Message) obj, false, true);
        }
    }

    @Override
    public final void cancel() {
        ((jv9) this.b).b.removeCallbacks((cv9) this.c);
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        boolean z;
        boolean z2;
        sx8 sx8Var = (sx8) this.b;
        d51 d51Var = (d51) this.c;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        long j = ((TL_stars.SavedStarGift) ((acc) obj).H).gift.id;
        if (sx8Var.l1 == j) {
            sx8Var.l1 = 0L;
            j = 0;
        } else {
            sx8Var.l1 = j;
        }
        if (j != 0) {
            z = true;
        } else {
            z = false;
        }
        d51Var.setEnabled(z);
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof t68) {
                    t68 t68Var = (t68) childAt;
                    if (sx8Var.l1 == t68Var.getGiftId()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    t68Var.b(z2, true);
                }
            }
        }
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        TL_stars.SavedStarGift savedStarGift;
        pj pjVar;
        dh9 dh9Var = (dh9) this.b;
        ch9 ch9Var = (ch9) this.c;
        acc G = dh9Var.d2.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof TL_stars.StarGift) {
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                boolean z = G.s;
                if (!TextUtils.isEmpty(starGift.gift_address) && dh9Var.c2 && !ef7.s1(dh9Var.a).l4.y.f) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, dh9Var.J0, dh9Var.getContext());
                    alertDialog$Builder.a.S = xd6.M0(2131749730, null);
                    alertDialog$Builder.a.U = xd6.M0(2131749731, null);
                    b00.u(null, 2131747550, alertDialog$Builder, null);
                    return;
                }
                if (z) {
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) G.H;
                        id idVar = new id(3, null, dh9Var.getContext());
                        idVar.q(400L);
                        long e = wec.h(dh9Var.a).e();
                        if (tL_starGiftUnique.resale_ton_only) {
                            pjVar = pj.b;
                        } else {
                            pjVar = pj.a;
                        }
                        pj pjVar2 = pjVar;
                        e1b.u(dh9Var.a, pjVar2).E(tL_starGiftUnique, e, null, true, new m68(dh9Var, idVar, pjVar2, tL_starGiftUnique, e));
                        return;
                    }
                } else {
                    ArrayList arrayList = ch9Var.b.l;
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
                    if (savedStarGift != null && savedStarGift.can_craft_at > 0 && savedStarGift.can_craft_at > ConnectionsManager.getInstance(dh9Var.a).getCurrentTime()) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dh9Var.getContext());
                        alertDialog$Builder2.a.S = xd6.M0(2131749693, null);
                        alertDialog$Builder2.a.U = hl.T2(xd6.a0(null, null, 2131749694, xd6.x(savedStarGift.can_craft_at, true)));
                        b00.u(null, 2131747550, alertDialog$Builder2, null);
                        return;
                    }
                }
                dh9Var.a2.a(starGift);
                dh9Var.dismiss();
            }
        }
    }

    @Override
    public final void j(int i, int i2) {
        tb8 tb8Var = (tb8) this.b;
        wk7 wk7Var = tb8Var.e;
        ((ub8) this.c).j(i, i2);
        TextView textView = tb8Var.b;
        if (i2 > 0) {
            textView.setText("+" + i2);
        } else {
            textView.setText(String.valueOf(i2));
        }
        if (textView.getTag() == null) {
            AnimatorSet animatorSet = tb8Var.d;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            textView.setTag(1);
            AnimatorSet animatorSet2 = new AnimatorSet();
            tb8Var.d = animatorSet2;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(textView, property, 1.0f), ObjectAnimator.ofFloat(tb8Var.a, property, 0.0f));
            tb8Var.d.setDuration(250L);
            tb8Var.d.setInterpolator(new DecelerateInterpolator());
            tb8Var.d.addListener(new sb8(tb8Var, (byte) 1));
            tb8Var.d.start();
            return;
        }
        hl.r(wk7Var);
        hl.e3(wk7Var, 1000L);
    }

    @Override
    public final Object k(Object obj) {
        cp8 cp8Var = (cp8) this.c;
        Void r8 = (Void) obj;
        PremiumPreviewFragment premiumPreviewFragment = ((dp8) this.b).d.n;
        premiumPreviewFragment.o0.d(0, 0.0f, 0, cp8Var.getMeasuredWidth(), -cp8Var.getTier().h, premiumPreviewFragment.P);
        return premiumPreviewFragment.o0.f;
    }

    @Override
    public final void n() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 22:
                ((zi9) obj2).i();
                ((yi9) obj).f2();
                return;
            default:
                np9 np9Var = (np9) obj2;
                qp9 qp9Var = (qp9) obj;
                TL_iv.pageTableCell pagetablecell = qp9Var.b;
                if (pagetablecell != null) {
                    xmb.d(pagetablecell, qp9Var.a.getText());
                }
                ml9 ml9Var = np9Var.F;
                if (ml9Var != null && np9Var.a != null) {
                    ml9Var.a.Z3();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onCameraInit() {
        x29 x29Var = (x29) this.b;
        ((CameraView) this.c).animate().alpha(1.0f).setDuration(180L).start();
        if (!x29Var.W && !x29Var.i0 && !x29Var.m0) {
            x29Var.i0 = true;
            x29Var.h0.postDelayed(x29Var.z0, 150L);
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        cd8 cd8Var = (cd8) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        cd8Var.D0 = false;
        ed4.g(exc, true);
        if (Build.VERSION.SDK_INT >= 24 && (exc instanceof vi7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && cd8Var.isAttachedToWindow()) {
            hl.e3(new i58(cd8Var, bitmap, (byte) 7), 2000L);
        } else {
            cd8Var.E0 = true;
        }
    }

    @Override
    public final boolean q(gk3 gk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r3c r3cVar) {
        jp8 jp8Var = (jp8) this.b;
        String str = (String) this.c;
        jp8Var.getClass();
        long j = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            j = ((th7) arrayList.get(i3)).a;
            jp8Var.r1.getSendMessagesHelper().q0(iba.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
        }
        gk3Var.finishFragment();
        ym0.h(j);
        return true;
    }

    @Override
    public final boolean r(View view) {
        return false;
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
                ((bm9) obj2).a((String) obj, tL_inlineButtonTypeUserProfile);
                return;
            default:
                ((RtpReceiver) obj2).lambda$SetObserver$4((RtpReceiver.Observer) obj, j);
                return;
        }
    }

    @Override
    public final boolean s(gk3 gk3Var) {
        return false;
    }

    @Override
    public final Object then(Task task) {
        ao4 ao4Var = (ao4) this.b;
        String str = (String) this.c;
        synchronized (ao4Var) {
            ((ps) ao4Var.c).remove(str);
        }
        return task;
    }

    @Override
    public final void u(id idVar, int i) {
        ArrayList arrayList;
        TLRPC.EncryptedChat encryptedChat;
        int i2;
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                PhotoViewer photoViewer = ((ne8) obj2).b;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.j2((ArrayList) obj);
                return;
            case 5:
                boolean[] zArr = (boolean[]) obj;
                PhotoViewer photoViewer2 = ((ne8) obj2).b;
                mg8 mg8Var = photoViewer2.d;
                ArrayList arrayList2 = photoViewer2.Z6;
                ArrayList arrayList3 = photoViewer2.c7;
                ArrayList arrayList4 = photoViewer2.X6;
                ArrayList arrayList5 = photoViewer2.d7;
                ArrayList arrayList6 = photoViewer2.e7;
                if (!mg8Var.N()) {
                    photoViewer2.z(false, false);
                    return;
                } else if (!arrayList4.isEmpty()) {
                    int i4 = photoViewer2.O4;
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        a77 a77Var = (a77) arrayList4.get(photoViewer2.O4);
                        if (a77Var.p4()) {
                            photoViewer2.z(false, false);
                            ArrayList arrayList7 = new ArrayList();
                            int i5 = photoViewer2.w;
                            if (i5 != 0) {
                                arrayList7.add(Integer.valueOf(i5));
                            } else {
                                arrayList7.add(Integer.valueOf(a77Var.e1()));
                            }
                            if (ig3.B(a77.B0(a77Var.k)) && a77Var.k.random_id != 0) {
                                ArrayList arrayList8 = new ArrayList();
                                arrayList8.add(Long.valueOf(a77Var.k.random_id));
                                arrayList = arrayList8;
                                encryptedChat = ef7.s1(photoViewer2.U).a1(Integer.valueOf((int) (a77.B0(a77Var.k) & 4294967295L)));
                            } else {
                                arrayList = null;
                                encryptedChat = null;
                            }
                            ef7 s1 = ef7.s1(photoViewer2.U);
                            long B0 = a77.B0(a77Var.k);
                            int I1 = a77.I1(a77Var.k);
                            boolean z = zArr[0];
                            if (a77Var.r1) {
                                i2 = 1;
                            } else {
                                if (a77.c5(a77Var.k)) {
                                    i3 = 9;
                                } else if (a77.a4(a77Var.k)) {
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
                            ef7.s1(photoViewer2.U).X(arrayList9, null, null, a77.B0(message), message.quick_reply_shortcut_id, true, 0);
                            lq7.f(photoViewer2.U).k(40, new Object[0]);
                        }
                        if (photoViewer2.L0()) {
                            int i7 = (photoViewer2.y5 > 0L ? 1 : (photoViewer2.y5 == 0L ? 0 : -1));
                            int i8 = photoViewer2.U;
                            if (i7 > 0) {
                                ef7.s1(i8).j0(null);
                            } else {
                                ef7.s1(i8).z(-photoViewer2.y5, null, null, null, null, 0.0d, null, null, null, null);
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
                                ef7.s1(photoViewer2.U).j0(tL_inputPhoto);
                            }
                            uh7 a0 = uh7.a0(photoViewer2.U);
                            a0.a.c(new ig7(a0, photoViewer2.y5, photo.id, (byte) 0));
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
                                lq7.f(photoViewer2.U).k(40, new Object[0]);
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
                ex8 ex8Var = (ex8) obj2;
                ngc ngcVar = (ngc) obj;
                String obj3 = ex8Var.getText().toString();
                if (obj3.length() > 0 && obj3.length() <= 12) {
                    ngcVar.a(obj3);
                    idVar.dismiss();
                    return;
                }
                hl.A3(ex8Var);
                return;
            case 10:
                ((PrivacyControlActivity) obj2).w0();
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
                privacySettingsActivity.getConnectionsManager().sendRequest(tL_payments_clearSavedInfo, new bo7(privacySettingsActivity, (tob) obj, (byte) 11));
                return;
            case 12:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj2).w2((ch2[]) obj);
                return;
            case 13:
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList10 = new ArrayList();
                arrayList10.add(user);
                ProfileActivity profileActivity = ((ru8) obj2).b;
                RectF rectF2 = ProfileActivity.Z6;
                profileActivity.getContactsController().i(arrayList10, true);
                user.contact = false;
                profileActivity.Y3(false, false);
                return;
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        zk8 zk8Var = (zk8) this.b;
        switch (b) {
            case 6:
                hl8 hl8Var = zk8Var.a;
                hl8Var.f0.a((TLRPC.TL_messageMediaToDo) obj);
                hl8Var.finishFragment();
                return;
            default:
                hl8 hl8Var2 = zk8Var.a;
                hl8Var2.f0.a((TLRPC.TL_messageMediaPoll) obj);
                hl8Var2.finishFragment();
                return;
        }
    }

    public rb8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void m(View view, float f, float f2) {
    }
}
