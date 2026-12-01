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
public final class vc8 implements xc8, OnFailureListener, ed, gj, cx4, sk3, iya, qhc, CameraView.CameraViewDelegate, Continuation, ib9, ev3, tn9, fm7, xz0, NativeLifecycleLock.NativePointerRunnable, uw9 {
    public final byte a;
    public final Object b;
    public final Object c;

    public vc8(dm8 dm8Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, ArrayList arrayList) {
        this.a = (byte) 7;
        this.b = dm8Var;
        this.c = tL_messageMediaPoll;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        sy8 sy8Var = (sy8) this.b;
        sy8Var.e.l.remove((TL_stars.SavedStarGift) this.c);
        sy8Var.f(true);
        int i = sy8Var.b;
        int i2 = (j > bgc.h(i).e() ? 1 : (j == bgc.h(i).e() ? 0 : -1));
        bla blaVar = sy8Var.a;
        if (i2 == 0) {
            p31 b0 = p31.b0(blaVar.a);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = ve6.M0(2131752860, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            h31 O = b0.O(document, M0, ve6.a0(null, null, 2131752861, sw6.m(tL_starGiftUnique.num, ',', sb)));
            O.s = false;
            O.j();
        } else {
            h31 O2 = p31.b0(blaVar.a).O(tL_starGiftUnique.getDocument(), ve6.M0(2131752858, null), ve6.a0(null, null, 2131752859, bh3.r(i, j)));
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
        gr8[] values;
        ww9 ww9Var = (ww9) this.b;
        db0 db0Var = (db0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ca0 ca0Var = ww9Var.d;
        ArrayList d = ww9Var.d(sQLiteDatabase, db0Var, ca0Var.b);
        for (gr8 gr8Var : gr8.values()) {
            if (gr8Var != db0Var.c) {
                int size = ca0Var.b - d.size();
                if (size <= 0) {
                    break;
                }
                d.addAll(ww9Var.d(sQLiteDatabase, db0Var.b(gr8Var), size));
            }
        }
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < d.size(); i++) {
            sb.append(((qa0) d.get(i)).a);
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
                set.add(new vw9(query.getString(1), query.getString(2)));
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        query.close();
        ListIterator listIterator = d.listIterator();
        while (listIterator.hasNext()) {
            qa0 qa0Var = (qa0) listIterator.next();
            long j2 = qa0Var.a;
            if (hashMap.containsKey(Long.valueOf(j2))) {
                aa0 c = qa0Var.c.c();
                for (vw9 vw9Var : (Set) hashMap.get(Long.valueOf(j2))) {
                    c.a(vw9Var.a, vw9Var.b);
                }
                listIterator.set(new qa0(j2, qa0Var.b, c.b()));
            }
        }
        return d;
    }

    @Override
    public final void b(Canvas canvas) {
        View view = (View) this.c;
        yp9 yp9Var = ((sp9) this.b).Z;
        AtomicReference atomicReference = yp9Var.E;
        StaticLayout staticLayout = yp9Var.b;
        ArrayList arrayList = yp9Var.x;
        lua.h(view, false, -1, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        gm.drawAnimatedEmojis(canvas, yp9Var.b, yp9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    public final File c() {
        byte b = this.a;
        Object obj = this.c;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        switch (b) {
            case 2:
                Drawable[] drawableArr = PhotoViewer.e9;
                vd4.H(photoViewer.U);
                return vd4.L((TLObject) obj, null, true, true);
            default:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                vd4.H(photoViewer.U);
                return vd4.O((TLRPC.Message) obj, false, true);
        }
    }

    @Override
    public final void cancel() {
        ((lw9) this.b).b.removeCallbacks((ew9) this.c);
    }

    @Override
    public final void e() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 22:
                ((ck9) obj2).i();
                ((bk9) obj).j2();
                return;
            default:
                qq9 qq9Var = (qq9) obj2;
                tq9 tq9Var = (tq9) obj;
                TL_iv.pageTableCell pagetablecell = tq9Var.b;
                if (pagetablecell != null) {
                    dob.d(pagetablecell, tq9Var.a.getText());
                }
                pm9 pm9Var = qq9Var.F;
                if (pm9Var != null && qq9Var.a != null) {
                    pm9Var.a.c4();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        TL_stars.SavedStarGift savedStarGift;
        oj ojVar;
        hi9 hi9Var = (hi9) this.b;
        gi9 gi9Var = (gi9) this.c;
        fdc G = hi9Var.Z1.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof TL_stars.StarGift) {
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                boolean z = G.s;
                if (!TextUtils.isEmpty(starGift.gift_address) && hi9Var.Y1 && !fg7.s1(hi9Var.a).l4.y.f) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hi9Var.H0, hi9Var.getContext());
                    alertDialog$Builder.a.S = ve6.M0(2131749730, null);
                    alertDialog$Builder.a.U = ve6.M0(2131749731, null);
                    m00.u(null, 2131747550, alertDialog$Builder, null);
                    return;
                }
                if (z) {
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) G.H;
                        hd hdVar = new hd(3, null, hi9Var.getContext());
                        hdVar.q(400L);
                        long e = bgc.h(hi9Var.a).e();
                        if (tL_starGiftUnique.resale_ton_only) {
                            ojVar = oj.b;
                        } else {
                            ojVar = oj.a;
                        }
                        oj ojVar2 = ojVar;
                        i2b.u(hi9Var.a, ojVar2).E(tL_starGiftUnique, e, null, true, new p78(hi9Var, hdVar, ojVar2, tL_starGiftUnique, e));
                        return;
                    }
                } else {
                    ArrayList arrayList = gi9Var.b.l;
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
                    if (savedStarGift != null && savedStarGift.can_craft_at > 0 && savedStarGift.can_craft_at > ConnectionsManager.getInstance(hi9Var.a).getCurrentTime()) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(hi9Var.getContext());
                        alertDialog$Builder2.a.S = ve6.M0(2131749693, null);
                        alertDialog$Builder2.a.U = gl.T2(ve6.a0(null, null, 2131749694, ve6.x(savedStarGift.can_craft_at, true)));
                        m00.u(null, 2131747550, alertDialog$Builder2, null);
                        return;
                    }
                }
                hi9Var.W1.a(starGift);
                hi9Var.dismiss();
            }
        }
    }

    @Override
    public final Object i(Object obj) {
        gq8 gq8Var = (gq8) this.c;
        Void r8 = (Void) obj;
        PremiumPreviewFragment premiumPreviewFragment = ((hq8) this.b).d.n;
        premiumPreviewFragment.o0.d(0, 0.0f, 0, gq8Var.getMeasuredWidth(), -gq8Var.getTier().h, premiumPreviewFragment.P);
        return premiumPreviewFragment.o0.f;
    }

    @Override
    public final void j(int i, int i2) {
        wc8 wc8Var = (wc8) this.b;
        g87 g87Var = wc8Var.e;
        ((xc8) this.c).j(i, i2);
        TextView textView = wc8Var.b;
        if (i2 > 0) {
            textView.setText("+" + i2);
        } else {
            textView.setText(String.valueOf(i2));
        }
        if (textView.getTag() == null) {
            AnimatorSet animatorSet = wc8Var.d;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            textView.setTag(1);
            AnimatorSet animatorSet2 = new AnimatorSet();
            wc8Var.d = animatorSet2;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(textView, property, 1.0f), ObjectAnimator.ofFloat(wc8Var.a, property, 0.0f));
            wc8Var.d.setDuration(250L);
            wc8Var.d.setInterpolator(new DecelerateInterpolator());
            wc8Var.d.addListener(new ta8(wc8Var, (byte) 3));
            wc8Var.d.start();
            return;
        }
        gl.r(g87Var);
        gl.e3(g87Var, 1000L);
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        boolean z;
        boolean z2;
        vy8 vy8Var = (vy8) this.b;
        o51 o51Var = (o51) this.c;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        long j = ((TL_stars.SavedStarGift) ((fdc) obj).H).gift.id;
        if (vy8Var.h1 == j) {
            vy8Var.h1 = 0L;
            j = 0;
        } else {
            vy8Var.h1 = j;
        }
        if (j != 0) {
            z = true;
        } else {
            z = false;
        }
        o51Var.setEnabled(z);
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof w78) {
                    w78 w78Var = (w78) childAt;
                    if (vy8Var.h1 == w78Var.getGiftId()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    w78Var.b(z2, true);
                }
            }
        }
    }

    @Override
    public final void onCameraInit() {
        a49 a49Var = (a49) this.b;
        ((CameraView) this.c).animate().alpha(1.0f).setDuration(180L).start();
        if (!a49Var.W && !a49Var.i0 && !a49Var.m0) {
            a49Var.i0 = true;
            a49Var.h0.postDelayed(a49Var.z0, 150L);
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        fe8 fe8Var = (fe8) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        fe8Var.D0 = false;
        ae4.g(exc, true);
        if (Build.VERSION.SDK_INT >= 24 && (exc instanceof wj7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && fe8Var.isAttachedToWindow()) {
            gl.e3(new l68(fe8Var, bitmap, (byte) 6), 2000L);
        } else {
            fe8Var.E0 = true;
        }
    }

    @Override
    public final boolean q(yk3 yk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, w4c w4cVar) {
        nq8 nq8Var = (nq8) this.b;
        String str = (String) this.c;
        nq8Var.getClass();
        long j = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            j = ((ui7) arrayList.get(i3)).a;
            nq8Var.n1.getSendMessagesHelper().q0(lca.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
        }
        yk3Var.finishFragment();
        jn0.h(j);
        return true;
    }

    @Override
    public final void r(hd hdVar, int i) {
        ArrayList arrayList;
        TLRPC.EncryptedChat encryptedChat;
        int i2;
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                PhotoViewer photoViewer = ((rf8) obj2).b;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.j2((ArrayList) obj);
                return;
            case 5:
                boolean[] zArr = (boolean[]) obj;
                PhotoViewer photoViewer2 = ((rf8) obj2).b;
                qh8 qh8Var = photoViewer2.d;
                ArrayList arrayList2 = photoViewer2.Z6;
                ArrayList arrayList3 = photoViewer2.c7;
                ArrayList arrayList4 = photoViewer2.X6;
                ArrayList arrayList5 = photoViewer2.d7;
                ArrayList arrayList6 = photoViewer2.e7;
                if (!qh8Var.N()) {
                    photoViewer2.A(false, false);
                    return;
                } else if (!arrayList4.isEmpty()) {
                    int i4 = photoViewer2.O4;
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        a87 a87Var = (a87) arrayList4.get(photoViewer2.O4);
                        if (a87Var.p4()) {
                            photoViewer2.A(false, false);
                            ArrayList arrayList7 = new ArrayList();
                            int i5 = photoViewer2.w;
                            if (i5 != 0) {
                                arrayList7.add(Integer.valueOf(i5));
                            } else {
                                arrayList7.add(Integer.valueOf(a87Var.e1()));
                            }
                            if (bh3.B(a87.B0(a87Var.k)) && a87Var.k.random_id != 0) {
                                ArrayList arrayList8 = new ArrayList();
                                arrayList8.add(Long.valueOf(a87Var.k.random_id));
                                arrayList = arrayList8;
                                encryptedChat = fg7.s1(photoViewer2.U).a1(Integer.valueOf((int) (a87.B0(a87Var.k) & 4294967295L)));
                            } else {
                                arrayList = null;
                                encryptedChat = null;
                            }
                            fg7 s1 = fg7.s1(photoViewer2.U);
                            long B0 = a87.B0(a87Var.k);
                            int I1 = a87.I1(a87Var.k);
                            boolean z = zArr[0];
                            if (a87Var.r1) {
                                i2 = 1;
                            } else {
                                if (a87.c5(a87Var.k)) {
                                    i3 = 9;
                                } else if (a87.a4(a87Var.k)) {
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
                            fg7.s1(photoViewer2.U).X(arrayList9, null, null, a87.B0(message), message.quick_reply_shortcut_id, true, 0);
                            nr7.f(photoViewer2.U).k(40, new Object[0]);
                        }
                        if (photoViewer2.L0()) {
                            int i7 = (photoViewer2.y5 > 0L ? 1 : (photoViewer2.y5 == 0L ? 0 : -1));
                            int i8 = photoViewer2.U;
                            if (i7 > 0) {
                                fg7.s1(i8).j0(null);
                            } else {
                                fg7.s1(i8).z(-photoViewer2.y5, null, null, null, null, 0.0d, null, null, null, null);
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
                                fg7.s1(photoViewer2.U).j0(tL_inputPhoto);
                            }
                            vi7 a0 = vi7.a0(photoViewer2.U);
                            a0.a.c(new kh7(a0, photoViewer2.y5, photo.id, (byte) 0));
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
                                nr7.f(photoViewer2.U).k(40, new Object[0]);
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
            case 6:
            case 7:
            case 8:
            case 9:
            default:
                hy8 hy8Var = (hy8) obj2;
                shc shcVar = (shc) obj;
                String obj3 = hy8Var.getText().toString();
                if (obj3.length() > 0 && obj3.length() <= 12) {
                    shcVar.a(obj3);
                    hdVar.dismiss();
                    return;
                }
                gl.A3(hy8Var);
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
                privacySettingsActivity.getConnectionsManager().sendRequest(tL_payments_clearSavedInfo, new bp7(privacySettingsActivity, (zpb) obj, (byte) 11));
                return;
            case 12:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj2).w2((vh2[]) obj);
                return;
            case 13:
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList10 = new ArrayList();
                arrayList10.add(user);
                ProfileActivity profileActivity = ((uv8) obj2).b;
                RectF rectF2 = ProfileActivity.Z6;
                profileActivity.getContactsController().i(arrayList10, true);
                user.contact = false;
                profileActivity.Y3(false, false);
                return;
        }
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
                ((en9) obj2).a((String) obj, tL_inlineButtonTypeUserProfile);
                return;
            default:
                ((RtpReceiver) obj2).lambda$SetObserver$4((RtpReceiver.Observer) obj, j);
                return;
        }
    }

    @Override
    public final boolean s(yk3 yk3Var) {
        return false;
    }

    @Override
    public final Object then(Task task) {
        jl4 jl4Var = (jl4) this.b;
        String str = (String) this.c;
        synchronized (jl4Var) {
            ((os) jl4Var.c).remove(str);
        }
        return task;
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        dm8 dm8Var = (dm8) this.b;
        switch (b) {
            case 6:
                lm8 lm8Var = dm8Var.a;
                lm8Var.f0.a((TLRPC.TL_messageMediaToDo) obj);
                lm8Var.finishFragment();
                return;
            default:
                lm8 lm8Var2 = dm8Var.a;
                lm8Var2.f0.a((TLRPC.TL_messageMediaPoll) obj);
                lm8Var2.finishFragment();
                return;
        }
    }

    public vc8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
