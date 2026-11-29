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
public final class va8 implements xa8, OnFailureListener, fe, hk, fw4, vk3, dwa, pfc, CameraView.CameraViewDelegate, Continuation, j99, ev3, tl9, yk7, l01, NativeLifecycleLock.NativePointerRunnable, uu9 {
    public final byte a;
    public final Object b;
    public final Object c;

    public va8(ak8 ak8Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, ArrayList arrayList) {
        this.a = (byte) 7;
        this.b = ak8Var;
        this.c = tL_messageMediaPoll;
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        qw8 qw8Var = (qw8) this.b;
        qw8Var.e.l.remove((TL_stars.SavedStarGift) this.c);
        qw8Var.f(true);
        int i = qw8Var.b;
        int i2 = (j > aec.h(i).e() ? 1 : (j == aec.h(i).e() ? 0 : -1));
        xia xiaVar = qw8Var.a;
        if (i2 == 0) {
            d41 b0 = d41.b0(xiaVar.a);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = nd6.M0(2131752836, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            v31 O = b0.O(document, M0, nd6.a0(null, null, 2131752837, ow6.m(tL_starGiftUnique.num, ',', sb)));
            O.s = false;
            O.j();
        } else {
            v31 O2 = d41.b0(xiaVar.a).O(tL_starGiftUnique.getDocument(), nd6.M0(2131752834, null), nd6.a0(null, null, 2131752835, fh3.r(i, j)));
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
        dp8[] values;
        wu9 wu9Var = (wu9) this.b;
        tb0 tb0Var = (tb0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        sa0 sa0Var = wu9Var.d;
        ArrayList d = wu9Var.d(sQLiteDatabase, tb0Var, sa0Var.b);
        for (dp8 dp8Var : dp8.values()) {
            if (dp8Var != tb0Var.c) {
                int size = sa0Var.b - d.size();
                if (size <= 0) {
                    break;
                }
                d.addAll(wu9Var.d(sQLiteDatabase, tb0Var.b(dp8Var), size));
            }
        }
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < d.size(); i++) {
            sb.append(((gb0) d.get(i)).a);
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
                set.add(new vu9(query.getString(1), query.getString(2)));
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        query.close();
        ListIterator listIterator = d.listIterator();
        while (listIterator.hasNext()) {
            gb0 gb0Var = (gb0) listIterator.next();
            long j2 = gb0Var.a;
            if (hashMap.containsKey(Long.valueOf(j2))) {
                qa0 c = gb0Var.c.c();
                for (vu9 vu9Var : (Set) hashMap.get(Long.valueOf(j2))) {
                    c.a(vu9Var.a, vu9Var.b);
                }
                listIterator.set(new gb0(j2, gb0Var.b, c.b()));
            }
        }
        return d;
    }

    @Override
    public final void b(Canvas canvas) {
        View view = (View) this.c;
        yn9 yn9Var = ((sn9) this.b).X;
        AtomicReference atomicReference = yn9Var.E;
        StaticLayout staticLayout = yn9Var.b;
        ArrayList arrayList = yn9Var.x;
        isa.g(view, false, -1, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        hn.drawAnimatedEmojis(canvas, yn9Var.b, yn9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override
    public final void c() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 22:
                ((ai9) obj2).i();
                ((zh9) obj).f2();
                return;
            default:
                po9 po9Var = (po9) obj2;
                so9 so9Var = (so9) obj;
                TL_iv.pageTableCell pagetablecell = so9Var.b;
                if (pagetablecell != null) {
                    amb.d(pagetablecell, so9Var.a.getText());
                }
                pk9 pk9Var = po9Var.F;
                if (pk9Var != null && po9Var.a != null) {
                    pk9Var.a.Y3();
                    return;
                }
                return;
        }
    }

    @Override
    public final void cancel() {
        ((ku9) this.b).b.removeCallbacks((du9) this.c);
    }

    public final File d() {
        byte b = this.a;
        Object obj = this.c;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        switch (b) {
            case 2:
                Drawable[] drawableArr = PhotoViewer.e9;
                ad4.G(photoViewer.U);
                return ad4.J((TLObject) obj, null, true, true);
            default:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                ad4.G(photoViewer.U);
                return ad4.M((TLRPC.Message) obj, false, true);
        }
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        TL_stars.SavedStarGift savedStarGift;
        pk pkVar;
        gg9 gg9Var = (gg9) this.b;
        fg9 fg9Var = (fg9) this.c;
        ebc G = gg9Var.d2.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof TL_stars.StarGift) {
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                boolean z = G.s;
                if (!TextUtils.isEmpty(starGift.gift_address) && gg9Var.c2 && !ye7.t1(gg9Var.a).m4.y.f) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gg9Var.J0, gg9Var.getContext());
                    alertDialog$Builder.a.S = nd6.M0(2131749706, null);
                    alertDialog$Builder.a.U = nd6.M0(2131749707, null);
                    b10.u(null, 2131747526, alertDialog$Builder, null);
                    return;
                }
                if (z) {
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) G.H;
                        ie ieVar = new ie(3, null, gg9Var.getContext());
                        ieVar.q(400L);
                        long e = aec.h(gg9Var.a).e();
                        if (tL_starGiftUnique.resale_ton_only) {
                            pkVar = pk.b;
                        } else {
                            pkVar = pk.a;
                        }
                        pk pkVar2 = pkVar;
                        e0b.u(gg9Var.a, pkVar2).E(tL_starGiftUnique, e, null, true, new o58(gg9Var, ieVar, pkVar2, tL_starGiftUnique, e));
                        return;
                    }
                } else {
                    ArrayList arrayList = fg9Var.b.l;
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
                    if (savedStarGift != null && savedStarGift.can_craft_at > 0 && savedStarGift.can_craft_at > ConnectionsManager.getInstance(gg9Var.a).getCurrentTime()) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(gg9Var.getContext());
                        alertDialog$Builder2.a.S = nd6.M0(2131749669, null);
                        alertDialog$Builder2.a.U = hm.S2(nd6.a0(null, null, 2131749670, nd6.x(savedStarGift.can_craft_at, true)));
                        b10.u(null, 2131747526, alertDialog$Builder2, null);
                        return;
                    }
                }
                gg9Var.a2.a(starGift);
                gg9Var.dismiss();
            }
        }
    }

    @Override
    public final Object j(Object obj) {
        co8 co8Var = (co8) this.c;
        Void r8 = (Void) obj;
        PremiumPreviewFragment premiumPreviewFragment = ((do8) this.b).d.n;
        premiumPreviewFragment.o0.d(0, 0.0f, 0, co8Var.getMeasuredWidth(), -co8Var.getTier().h, premiumPreviewFragment.P);
        return premiumPreviewFragment.o0.f;
    }

    @Override
    public final void k(int i, int i2) {
        wa8 wa8Var = (wa8) this.b;
        pk7 pk7Var = wa8Var.e;
        ((xa8) this.c).k(i, i2);
        TextView textView = wa8Var.b;
        if (i2 > 0) {
            textView.setText("+" + i2);
        } else {
            textView.setText(String.valueOf(i2));
        }
        if (textView.getTag() == null) {
            AnimatorSet animatorSet = wa8Var.d;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            textView.setTag(1);
            AnimatorSet animatorSet2 = new AnimatorSet();
            wa8Var.d = animatorSet2;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(textView, property, 1.0f), ObjectAnimator.ofFloat(wa8Var.a, property, 0.0f));
            wa8Var.d.setDuration(250L);
            wa8Var.d.setInterpolator(new DecelerateInterpolator());
            wa8Var.d.addListener(new t88(wa8Var, (byte) 3));
            wa8Var.d.start();
            return;
        }
        hm.r(pk7Var);
        hm.d3(pk7Var, 1000L);
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        boolean z;
        boolean z2;
        tw8 tw8Var = (tw8) this.b;
        c61 c61Var = (c61) this.c;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        long j = ((TL_stars.SavedStarGift) ((ebc) obj).H).gift.id;
        if (tw8Var.l1 == j) {
            tw8Var.l1 = 0L;
            j = 0;
        } else {
            tw8Var.l1 = j;
        }
        if (j != 0) {
            z = true;
        } else {
            z = false;
        }
        c61Var.setEnabled(z);
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof v58) {
                    v58 v58Var = (v58) childAt;
                    if (tw8Var.l1 == v58Var.getGiftId()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    v58Var.b(z2, true);
                }
            }
        }
    }

    @Override
    public final void onCameraInit() {
        y19 y19Var = (y19) this.b;
        ((CameraView) this.c).animate().alpha(1.0f).setDuration(180L).start();
        if (!y19Var.W && !y19Var.i0 && !y19Var.m0) {
            y19Var.i0 = true;
            y19Var.h0.postDelayed(y19Var.z0, 150L);
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        ec8 ec8Var = (ec8) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        ec8Var.D0 = false;
        fd4.g(exc, true);
        if (Build.VERSION.SDK_INT >= 24 && (exc instanceof oi7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && ec8Var.isAttachedToWindow()) {
            hm.d3(new h78(ec8Var, bitmap, (byte) 3), 2000L);
        } else {
            ec8Var.E0 = true;
        }
    }

    @Override
    public final boolean q(bl3 bl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u2c u2cVar) {
        jo8 jo8Var = (jo8) this.b;
        String str = (String) this.c;
        jo8Var.getClass();
        long j = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            j = ((mh7) arrayList.get(i3)).a;
            jo8Var.r1.getSendMessagesHelper().q0(haa.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
        }
        bl3Var.finishFragment();
        yn0.h(j);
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
                ((el9) obj2).a((String) obj, tL_inlineButtonTypeUserProfile);
                return;
            default:
                ((RtpReceiver) obj2).lambda$SetObserver$4((RtpReceiver.Observer) obj, j);
                return;
        }
    }

    @Override
    public final boolean s(bl3 bl3Var) {
        return false;
    }

    @Override
    public final Object then(Task task) {
        pk4 pk4Var = (pk4) this.b;
        String str = (String) this.c;
        synchronized (pk4Var) {
            ((qt) pk4Var.c).remove(str);
        }
        return task;
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void v(ie ieVar, int i) {
        ArrayList arrayList;
        TLRPC.EncryptedChat encryptedChat;
        int i2;
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                PhotoViewer photoViewer = ((pd8) obj2).b;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.j2((ArrayList) obj);
                return;
            case 5:
                boolean[] zArr = (boolean[]) obj;
                PhotoViewer photoViewer2 = ((pd8) obj2).b;
                of8 of8Var = photoViewer2.d;
                ArrayList arrayList2 = photoViewer2.Z6;
                ArrayList arrayList3 = photoViewer2.c7;
                ArrayList arrayList4 = photoViewer2.X6;
                ArrayList arrayList5 = photoViewer2.d7;
                ArrayList arrayList6 = photoViewer2.e7;
                if (!of8Var.N()) {
                    photoViewer2.z(false, false);
                    return;
                } else if (!arrayList4.isEmpty()) {
                    int i4 = photoViewer2.O4;
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        s67 s67Var = (s67) arrayList4.get(photoViewer2.O4);
                        if (s67Var.p4()) {
                            photoViewer2.z(false, false);
                            ArrayList arrayList7 = new ArrayList();
                            int i5 = photoViewer2.w;
                            if (i5 != 0) {
                                arrayList7.add(Integer.valueOf(i5));
                            } else {
                                arrayList7.add(Integer.valueOf(s67Var.e1()));
                            }
                            if (fh3.B(s67.B0(s67Var.k)) && s67Var.k.random_id != 0) {
                                ArrayList arrayList8 = new ArrayList();
                                arrayList8.add(Long.valueOf(s67Var.k.random_id));
                                arrayList = arrayList8;
                                encryptedChat = ye7.t1(photoViewer2.U).b1(Integer.valueOf((int) (s67.B0(s67Var.k) & 4294967295L)));
                            } else {
                                arrayList = null;
                                encryptedChat = null;
                            }
                            ye7 t1 = ye7.t1(photoViewer2.U);
                            long B0 = s67.B0(s67Var.k);
                            int I1 = s67.I1(s67Var.k);
                            boolean z = zArr[0];
                            if (s67Var.r1) {
                                i2 = 1;
                            } else {
                                if (s67.c5(s67Var.k)) {
                                    i3 = 9;
                                } else if (s67.a4(s67Var.k)) {
                                    i3 = 5;
                                }
                                i2 = i3;
                            }
                            t1.X(arrayList7, arrayList, encryptedChat, B0, I1, z, i2);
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
                            ye7.t1(photoViewer2.U).X(arrayList9, null, null, s67.B0(message), message.quick_reply_shortcut_id, true, 0);
                            op7.f(photoViewer2.U).k(40, new Object[0]);
                        }
                        if (photoViewer2.L0()) {
                            int i7 = (photoViewer2.y5 > 0L ? 1 : (photoViewer2.y5 == 0L ? 0 : -1));
                            int i8 = photoViewer2.U;
                            if (i7 > 0) {
                                ye7.t1(i8).j0(null);
                            } else {
                                ye7.t1(i8).z(-photoViewer2.y5, null, null, null, null, 0.0d, null, null, null, null);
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
                                ye7.t1(photoViewer2.U).j0(tL_inputPhoto);
                            }
                            nh7 a0 = nh7.a0(photoViewer2.U);
                            a0.a.c(new cg7(a0, photoViewer2.y5, photo.id, (byte) 0));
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
                                op7.f(photoViewer2.U).k(40, new Object[0]);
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
                ew8 ew8Var = (ew8) obj2;
                rfc rfcVar = (rfc) obj;
                String obj3 = ew8Var.getText().toString();
                if (obj3.length() > 0 && obj3.length() <= 12) {
                    rfcVar.a(obj3);
                    ieVar.dismiss();
                    return;
                }
                hm.z3(ew8Var);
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
                privacySettingsActivity.getConnectionsManager().sendRequest(tL_payments_clearSavedInfo, new un7(privacySettingsActivity, (xnb) obj, (byte) 11));
                return;
            case 12:
                RectF rectF = ProfileActivity.e7;
                ((ProfileActivity) obj2).z2((ai2[]) obj);
                return;
            case 13:
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList10 = new ArrayList();
                arrayList10.add(user);
                ProfileActivity profileActivity = ((rt8) obj2).b;
                RectF rectF2 = ProfileActivity.e7;
                profileActivity.getContactsController().i(arrayList10, true);
                user.contact = false;
                profileActivity.c4(false, false);
                return;
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        ak8 ak8Var = (ak8) this.b;
        switch (b) {
            case 6:
                ik8 ik8Var = ak8Var.a;
                ik8Var.f0.a((TLRPC.TL_messageMediaToDo) obj);
                ik8Var.finishFragment();
                return;
            default:
                ik8 ik8Var2 = ak8Var.a;
                ik8Var2.f0.a((TLRPC.TL_messageMediaPoll) obj);
                ik8Var2.finishFragment();
                return;
        }
    }

    public va8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
