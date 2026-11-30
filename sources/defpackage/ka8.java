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
public final class ka8 implements na8, OnFailureListener, ed, gj, kv4, xj3, wva, efc, CameraView.CameraViewDelegate, Continuation, a99, fu3, jl9, dk7, mz0, NativeLifecycleLock.NativePointerRunnable, ku9 {
    public final byte a;
    public final Object b;
    public final Object c;

    public ka8(qj8 qj8Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, ArrayList arrayList) {
        this.a = (byte) 7;
        this.b = qj8Var;
        this.c = tL_messageMediaPoll;
    }

    @Override
    public final boolean C(View view) {
        return false;
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        gw8 gw8Var = (gw8) this.b;
        gw8Var.e.l.remove((TL_stars.SavedStarGift) this.c);
        gw8Var.f(true);
        int i = gw8Var.b;
        int i2 = (j > pdc.h(i).e() ? 1 : (j == pdc.h(i).e() ? 0 : -1));
        pia piaVar = gw8Var.a;
        if (i2 == 0) {
            e31 b0 = e31.b0(piaVar.a);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = sc6.M0(2131752860, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            w21 O = b0.O(document, M0, sc6.a0(null, null, 2131752861, uv6.m(tL_starGiftUnique.num, ',', sb)));
            O.s = false;
            O.j();
        } else {
            w21 O2 = e31.b0(piaVar.a).O(tL_starGiftUnique.getDocument(), sc6.M0(2131752858, null), sc6.a0(null, null, 2131752859, fg3.r(i, j)));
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
        uo8[] values;
        mu9 mu9Var = (mu9) this.b;
        ta0 ta0Var = (ta0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        s90 s90Var = mu9Var.d;
        ArrayList d = mu9Var.d(sQLiteDatabase, ta0Var, s90Var.b);
        for (uo8 uo8Var : uo8.values()) {
            if (uo8Var != ta0Var.c) {
                int size = s90Var.b - d.size();
                if (size <= 0) {
                    break;
                }
                d.addAll(mu9Var.d(sQLiteDatabase, ta0Var.b(uo8Var), size));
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
                set.add(new lu9(query.getString(1), query.getString(2)));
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
                for (lu9 lu9Var : (Set) hashMap.get(Long.valueOf(j2))) {
                    c.a(lu9Var.a, lu9Var.b);
                }
                listIterator.set(new ga0(j2, ga0Var.b, c.b()));
            }
        }
        return d;
    }

    @Override
    public final void b(Canvas canvas) {
        View view = (View) this.c;
        on9 on9Var = ((in9) this.b).X;
        AtomicReference atomicReference = on9Var.E;
        StaticLayout staticLayout = on9Var.b;
        ArrayList arrayList = on9Var.x;
        zra.h(view, false, -1, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        gm.drawAnimatedEmojis(canvas, on9Var.b, on9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override
    public final void c() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 22:
                ((sh9) obj2).i();
                ((rh9) obj).f2();
                return;
            default:
                fo9 fo9Var = (fo9) obj2;
                io9 io9Var = (io9) obj;
                TL_iv.pageTableCell pagetablecell = io9Var.b;
                if (pagetablecell != null) {
                    plb.d(pagetablecell, io9Var.a.getText());
                }
                fk9 fk9Var = fo9Var.F;
                if (fk9Var != null && fo9Var.a != null) {
                    fk9Var.a.Z3();
                    return;
                }
                return;
        }
    }

    @Override
    public final void cancel() {
        ((au9) this.b).b.removeCallbacks((tt9) this.c);
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        TL_stars.SavedStarGift savedStarGift;
        oj ojVar;
        wf9 wf9Var = (wf9) this.b;
        vf9 vf9Var = (vf9) this.c;
        tac G = wf9Var.d2.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof TL_stars.StarGift) {
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                boolean z = G.s;
                if (!TextUtils.isEmpty(starGift.gift_address) && wf9Var.c2 && !ce7.s1(wf9Var.a).l4.y.f) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wf9Var.J0, wf9Var.getContext());
                    alertDialog$Builder.a.S = sc6.M0(2131749730, null);
                    alertDialog$Builder.a.U = sc6.M0(2131749731, null);
                    b00.u(null, 2131747550, alertDialog$Builder, null);
                    return;
                }
                if (z) {
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) G.H;
                        hd hdVar = new hd(3, null, wf9Var.getContext());
                        hdVar.q(400L);
                        long e = pdc.h(wf9Var.a).e();
                        if (tL_starGiftUnique.resale_ton_only) {
                            ojVar = oj.b;
                        } else {
                            ojVar = oj.a;
                        }
                        oj ojVar2 = ojVar;
                        wza.u(wf9Var.a, ojVar2).E(tL_starGiftUnique, e, null, true, new e58(wf9Var, hdVar, ojVar2, tL_starGiftUnique, e));
                        return;
                    }
                } else {
                    ArrayList arrayList = vf9Var.b.l;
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
                    if (savedStarGift != null && savedStarGift.can_craft_at > 0 && savedStarGift.can_craft_at > ConnectionsManager.getInstance(wf9Var.a).getCurrentTime()) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(wf9Var.getContext());
                        alertDialog$Builder2.a.S = sc6.M0(2131749693, null);
                        alertDialog$Builder2.a.U = gl.T2(sc6.a0(null, null, 2131749694, sc6.x(savedStarGift.can_craft_at, true)));
                        b00.u(null, 2131747550, alertDialog$Builder2, null);
                        return;
                    }
                }
                wf9Var.a2.a(starGift);
                wf9Var.dismiss();
            }
        }
    }

    public final File e() {
        byte b = this.a;
        Object obj = this.c;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        switch (b) {
            case 2:
                Drawable[] drawableArr = PhotoViewer.d9;
                tc4.H(photoViewer.U);
                return tc4.K((TLObject) obj, null, true, true);
            default:
                Drawable[] drawableArr2 = PhotoViewer.d9;
                tc4.H(photoViewer.U);
                return tc4.N((TLRPC.Message) obj, false, true);
        }
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        boolean z;
        boolean z2;
        jw8 jw8Var = (jw8) this.b;
        d51 d51Var = (d51) this.c;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        long j = ((TL_stars.SavedStarGift) ((tac) obj).H).gift.id;
        if (jw8Var.l1 == j) {
            jw8Var.l1 = 0L;
            j = 0;
        } else {
            jw8Var.l1 = j;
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
                if (childAt instanceof m58) {
                    m58 m58Var = (m58) childAt;
                    if (jw8Var.l1 == m58Var.getGiftId()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    m58Var.b(z2, true);
                }
            }
        }
    }

    @Override
    public final Object j(Object obj) {
        un8 un8Var = (un8) this.c;
        Void r8 = (Void) obj;
        PremiumPreviewFragment premiumPreviewFragment = ((vn8) this.b).d.n;
        premiumPreviewFragment.o0.d(0, 0.0f, 0, un8Var.getMeasuredWidth(), -un8Var.getTier().h, premiumPreviewFragment.P);
        return premiumPreviewFragment.o0.f;
    }

    @Override
    public final void k(int i, int i2) {
        ma8 ma8Var = (ma8) this.b;
        uj7 uj7Var = ma8Var.e;
        ((na8) this.c).k(i, i2);
        TextView textView = ma8Var.b;
        if (i2 > 0) {
            textView.setText("+" + i2);
        } else {
            textView.setText(String.valueOf(i2));
        }
        if (textView.getTag() == null) {
            AnimatorSet animatorSet = ma8Var.d;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            textView.setTag(1);
            AnimatorSet animatorSet2 = new AnimatorSet();
            ma8Var.d = animatorSet2;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(textView, property, 1.0f), ObjectAnimator.ofFloat(ma8Var.a, property, 0.0f));
            ma8Var.d.setDuration(250L);
            ma8Var.d.setInterpolator(new DecelerateInterpolator());
            ma8Var.d.addListener(new la8(ma8Var, (byte) 1));
            ma8Var.d.start();
            return;
        }
        gl.r(uj7Var);
        gl.e3(uj7Var, 1000L);
    }

    @Override
    public final void onCameraInit() {
        q19 q19Var = (q19) this.b;
        ((CameraView) this.c).animate().alpha(1.0f).setDuration(180L).start();
        if (!q19Var.W && !q19Var.i0 && !q19Var.m0) {
            q19Var.i0 = true;
            q19Var.h0.postDelayed(q19Var.z0, 150L);
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        vb8 vb8Var = (vb8) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        vb8Var.D0 = false;
        yc4.g(exc, true);
        if (Build.VERSION.SDK_INT >= 24 && (exc instanceof sh7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && vb8Var.isAttachedToWindow()) {
            gl.e3(new b48(vb8Var, bitmap, (byte) 6), 2000L);
        } else {
            vb8Var.E0 = true;
        }
    }

    @Override
    public final boolean q(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, k2c k2cVar) {
        bo8 bo8Var = (bo8) this.b;
        String str = (String) this.c;
        bo8Var.getClass();
        long j = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            j = ((qg7) arrayList.get(i3)).a;
            bo8Var.r1.getSendMessagesHelper().q0(caa.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
        }
        dk3Var.finishFragment();
        ym0.h(j);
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
                ((uk9) obj2).a((String) obj, tL_inlineButtonTypeUserProfile);
                return;
            default:
                ((RtpReceiver) obj2).lambda$SetObserver$4((RtpReceiver.Observer) obj, j);
                return;
        }
    }

    @Override
    public final boolean s(dk3 dk3Var) {
        return false;
    }

    @Override
    public final Object then(Task task) {
        vn4 vn4Var = (vn4) this.b;
        String str = (String) this.c;
        synchronized (vn4Var) {
            ((ps) vn4Var.c).remove(str);
        }
        return task;
    }

    @Override
    public final void w(hd hdVar, int i) {
        ArrayList arrayList;
        TLRPC.EncryptedChat encryptedChat;
        int i2;
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                PhotoViewer photoViewer = ((fd8) obj2).b;
                Drawable[] drawableArr = PhotoViewer.d9;
                photoViewer.j2((ArrayList) obj);
                return;
            case 5:
                boolean[] zArr = (boolean[]) obj;
                PhotoViewer photoViewer2 = ((fd8) obj2).b;
                ef8 ef8Var = photoViewer2.d;
                ArrayList arrayList2 = photoViewer2.Z6;
                ArrayList arrayList3 = photoViewer2.c7;
                ArrayList arrayList4 = photoViewer2.X6;
                ArrayList arrayList5 = photoViewer2.d7;
                ArrayList arrayList6 = photoViewer2.e7;
                if (!ef8Var.N()) {
                    photoViewer2.A(false, false);
                    return;
                } else if (!arrayList4.isEmpty()) {
                    int i4 = photoViewer2.O4;
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        y57 y57Var = (y57) arrayList4.get(photoViewer2.O4);
                        if (y57Var.p4()) {
                            photoViewer2.A(false, false);
                            ArrayList arrayList7 = new ArrayList();
                            int i5 = photoViewer2.w;
                            if (i5 != 0) {
                                arrayList7.add(Integer.valueOf(i5));
                            } else {
                                arrayList7.add(Integer.valueOf(y57Var.e1()));
                            }
                            if (fg3.B(y57.B0(y57Var.k)) && y57Var.k.random_id != 0) {
                                ArrayList arrayList8 = new ArrayList();
                                arrayList8.add(Long.valueOf(y57Var.k.random_id));
                                arrayList = arrayList8;
                                encryptedChat = ce7.s1(photoViewer2.U).a1(Integer.valueOf((int) (y57.B0(y57Var.k) & 4294967295L)));
                            } else {
                                arrayList = null;
                                encryptedChat = null;
                            }
                            ce7 s1 = ce7.s1(photoViewer2.U);
                            long B0 = y57.B0(y57Var.k);
                            int I1 = y57.I1(y57Var.k);
                            boolean z = zArr[0];
                            if (y57Var.r1) {
                                i2 = 1;
                            } else {
                                if (y57.c5(y57Var.k)) {
                                    i3 = 9;
                                } else if (y57.a4(y57Var.k)) {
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
                            ce7.s1(photoViewer2.U).X(arrayList9, null, null, y57.B0(message), message.quick_reply_shortcut_id, true, 0);
                            ep7.f(photoViewer2.U).k(40, new Object[0]);
                        }
                        if (photoViewer2.L0()) {
                            int i7 = (photoViewer2.y5 > 0L ? 1 : (photoViewer2.y5 == 0L ? 0 : -1));
                            int i8 = photoViewer2.U;
                            if (i7 > 0) {
                                ce7.s1(i8).j0(null);
                            } else {
                                ce7.s1(i8).z(-photoViewer2.y5, null, null, null, null, 0.0d, null, null, null, null);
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
                                ce7.s1(photoViewer2.U).j0(tL_inputPhoto);
                            }
                            rg7 a0 = rg7.a0(photoViewer2.U);
                            a0.a.c(new gf7(a0, photoViewer2.y5, photo.id, (byte) 0));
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
                                ep7.f(photoViewer2.U).k(40, new Object[0]);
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
                vv8 vv8Var = (vv8) obj2;
                gfc gfcVar = (gfc) obj;
                String obj3 = vv8Var.getText().toString();
                if (obj3.length() > 0 && obj3.length() <= 12) {
                    gfcVar.a(obj3);
                    hdVar.dismiss();
                    return;
                }
                gl.A3(vv8Var);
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
                privacySettingsActivity.getConnectionsManager().sendRequest(tL_payments_clearSavedInfo, new zm7(privacySettingsActivity, (lnb) obj, (byte) 11));
                return;
            case 12:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj2).w2((bh2[]) obj);
                return;
            case 13:
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList10 = new ArrayList();
                arrayList10.add(user);
                ProfileActivity profileActivity = ((it8) obj2).b;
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
        qj8 qj8Var = (qj8) this.b;
        switch (b) {
            case 6:
                yj8 yj8Var = qj8Var.a;
                yj8Var.f0.a((TLRPC.TL_messageMediaToDo) obj);
                yj8Var.finishFragment();
                return;
            default:
                yj8 yj8Var2 = qj8Var.a;
                yj8Var2.f0.a((TLRPC.TL_messageMediaPoll) obj);
                yj8Var2.finishFragment();
                return;
        }
    }

    public ka8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void u(View view, float f, float f2) {
    }
}
