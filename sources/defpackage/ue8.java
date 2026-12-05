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
public final class ue8 implements we8, OnFailureListener, nd, pj, fy4, ll3, p0b, dkc, CameraView.CameraViewDelegate, Continuation, id9, zv3, pp9, gn7, k01, NativeLifecycleLock.NativePointerRunnable, sy9 {
    public final byte a;
    public final Object b;
    public final Object c;

    public ue8(bo8 bo8Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, ArrayList arrayList) {
        this.a = (byte) 7;
        this.b = bo8Var;
        this.c = tL_messageMediaPoll;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void a(Canvas canvas) {
        View view = (View) this.c;
        ur9 ur9Var = ((or9) this.b).Z;
        AtomicReference atomicReference = ur9Var.E;
        StaticLayout staticLayout = ur9Var.b;
        ArrayList arrayList = ur9Var.x;
        swa.h(view, false, -1, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        pm.drawAnimatedEmojis(canvas, ur9Var.b, ur9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override
    public final Object apply(Object obj) {
        gt8[] values;
        uy9 uy9Var = (uy9) this.b;
        rb0 rb0Var = (rb0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        qa0 qa0Var = uy9Var.d;
        ArrayList d = uy9Var.d(sQLiteDatabase, rb0Var, qa0Var.b);
        for (gt8 gt8Var : gt8.values()) {
            if (gt8Var != rb0Var.c) {
                int size = qa0Var.b - d.size();
                if (size <= 0) {
                    break;
                }
                d.addAll(uy9Var.d(sQLiteDatabase, rb0Var.b(gt8Var), size));
            }
        }
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < d.size(); i++) {
            sb.append(((eb0) d.get(i)).a);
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
                set.add(new ty9(query.getString(1), query.getString(2)));
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        query.close();
        ListIterator listIterator = d.listIterator();
        while (listIterator.hasNext()) {
            eb0 eb0Var = (eb0) listIterator.next();
            long j2 = eb0Var.a;
            if (hashMap.containsKey(Long.valueOf(j2))) {
                oa0 c = eb0Var.c.c();
                for (ty9 ty9Var : (Set) hashMap.get(Long.valueOf(j2))) {
                    c.a(ty9Var.a, ty9Var.b);
                }
                listIterator.set(new eb0(j2, eb0Var.b, c.b()));
            }
        }
        return d;
    }

    @Override
    public final void b(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        s09 s09Var = (s09) this.b;
        s09Var.e.l.remove((TL_stars.SavedStarGift) this.c);
        s09Var.g(true);
        int i = s09Var.b;
        int i2 = (j > nic.h(i).e() ? 1 : (j == nic.h(i).e() ? 0 : -1));
        ana anaVar = s09Var.a;
        if (i2 == 0) {
            c41 b0 = c41.b0(anaVar.a);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = ag6.M0(2131752860, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            u31 O = b0.O(document, M0, ag6.a0(null, null, 2131752861, wx6.m(tL_starGiftUnique.num, ',', sb)));
            O.s = false;
            O.j();
        } else {
            u31 O2 = c41.b0(anaVar.a).O(tL_starGiftUnique.getDocument(), ag6.M0(2131752858, null), ag6.a0(null, null, 2131752859, uh3.r(i, j)));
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
                ze4.H(photoViewer.U);
                return ze4.L((TLObject) obj, null, true, true);
            default:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                ze4.H(photoViewer.U);
                return ze4.O((TLRPC.Message) obj, false, true);
        }
    }

    @Override
    public final void cancel() {
        ((jy9) this.b).b.removeCallbacks((cy9) this.c);
    }

    @Override
    public final void e() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 22:
                ((zl9) obj2).i();
                ((yl9) obj).h2();
                return;
            default:
                ls9 ls9Var = (ls9) obj2;
                os9 os9Var = (os9) obj;
                TL_iv.pageTableCell pagetablecell = os9Var.b;
                if (pagetablecell != null) {
                    kqb.d(pagetablecell, os9Var.a.getText());
                }
                lo9 lo9Var = ls9Var.F;
                if (lo9Var != null && ls9Var.a != null) {
                    lo9Var.a.c4();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean e0(View view) {
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        TL_stars.SavedStarGift savedStarGift;
        xj xjVar;
        dk9 dk9Var = (dk9) this.b;
        ck9 ck9Var = (ck9) this.c;
        rfc G = dk9Var.Z1.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof TL_stars.StarGift) {
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                boolean z = G.s;
                if (!TextUtils.isEmpty(starGift.gift_address) && dk9Var.Y1 && !kh7.s1(dk9Var.a).n4.y.f) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, dk9Var.H0, dk9Var.getContext());
                    alertDialog$Builder.a.S = ag6.M0(2131749730, null);
                    alertDialog$Builder.a.U = ag6.M0(2131749731, null);
                    a10.u(null, 2131747505, alertDialog$Builder, null);
                    return;
                }
                if (z) {
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) G.H;
                        qd qdVar = new qd(3, null, dk9Var.getContext());
                        qdVar.q(400L);
                        long e = nic.h(dk9Var.a).e();
                        if (tL_starGiftUnique.resale_ton_only) {
                            xjVar = xj.b;
                        } else {
                            xjVar = xj.a;
                        }
                        xj xjVar2 = xjVar;
                        o4b.u(dk9Var.a, xjVar2).E(tL_starGiftUnique, e, null, true, new o98(dk9Var, qdVar, xjVar2, tL_starGiftUnique, e));
                        return;
                    }
                } else {
                    ArrayList arrayList = ck9Var.b.l;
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
                    if (savedStarGift != null && savedStarGift.can_craft_at > 0 && savedStarGift.can_craft_at > ConnectionsManager.getInstance(dk9Var.a).getCurrentTime()) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dk9Var.getContext());
                        alertDialog$Builder2.a.S = ag6.M0(2131749693, null);
                        alertDialog$Builder2.a.U = pl.U2(ag6.a0(null, null, 2131749694, ag6.x(savedStarGift.can_craft_at, true)));
                        a10.u(null, 2131747505, alertDialog$Builder2, null);
                        return;
                    }
                }
                dk9Var.W1.a(starGift);
                dk9Var.dismiss();
            }
        }
    }

    @Override
    public final void i(int i, int i2) {
        ve8 ve8Var = (ve8) this.b;
        k97 k97Var = ve8Var.e;
        ((we8) this.c).i(i, i2);
        TextView textView = ve8Var.b;
        if (i2 > 0) {
            textView.setText("+" + i2);
        } else {
            textView.setText(String.valueOf(i2));
        }
        if (textView.getTag() == null) {
            AnimatorSet animatorSet = ve8Var.d;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            textView.setTag(1);
            AnimatorSet animatorSet2 = new AnimatorSet();
            ve8Var.d = animatorSet2;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(textView, property, 1.0f), ObjectAnimator.ofFloat(ve8Var.a, property, 0.0f));
            ve8Var.d.setDuration(250L);
            ve8Var.d.setInterpolator(new DecelerateInterpolator());
            ve8Var.d.addListener(new e58(ve8Var, (byte) 7));
            ve8Var.d.start();
            return;
        }
        pl.r(k97Var);
        pl.f3(k97Var, 1000L);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        boolean z;
        boolean z2;
        v09 v09Var = (v09) this.b;
        b61 b61Var = (b61) this.c;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        long j = ((TL_stars.SavedStarGift) ((rfc) obj).H).gift.id;
        if (v09Var.h1 == j) {
            v09Var.h1 = 0L;
            j = 0;
        } else {
            v09Var.h1 = j;
        }
        if (j != 0) {
            z = true;
        } else {
            z = false;
        }
        b61Var.setEnabled(z);
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof v98) {
                    v98 v98Var = (v98) childAt;
                    if (v09Var.h1 == v98Var.getGiftId()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    v98Var.b(z2, true);
                }
            }
        }
    }

    @Override
    public final Object m(Object obj) {
        fs8 fs8Var = (fs8) this.c;
        Void r8 = (Void) obj;
        PremiumPreviewFragment premiumPreviewFragment = ((gs8) this.b).d.n;
        premiumPreviewFragment.o0.d(0, 0.0f, 0, fs8Var.getMeasuredWidth(), -fs8Var.getTier().h, premiumPreviewFragment.P);
        return premiumPreviewFragment.o0.f;
    }

    @Override
    public final void n(qd qdVar, int i) {
        ArrayList arrayList;
        TLRPC.EncryptedChat encryptedChat;
        int i2;
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                PhotoViewer photoViewer = ((ph8) obj2).b;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.j2((ArrayList) obj);
                return;
            case 5:
                boolean[] zArr = (boolean[]) obj;
                PhotoViewer photoViewer2 = ((ph8) obj2).b;
                oj8 oj8Var = photoViewer2.d;
                ArrayList arrayList2 = photoViewer2.Z6;
                ArrayList arrayList3 = photoViewer2.c7;
                ArrayList arrayList4 = photoViewer2.X6;
                ArrayList arrayList5 = photoViewer2.d7;
                ArrayList arrayList6 = photoViewer2.e7;
                if (!oj8Var.N()) {
                    photoViewer2.B(false, false);
                    return;
                } else if (!arrayList4.isEmpty()) {
                    int i4 = photoViewer2.O4;
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        e97 e97Var = (e97) arrayList4.get(photoViewer2.O4);
                        if (e97Var.q4()) {
                            photoViewer2.B(false, false);
                            ArrayList arrayList7 = new ArrayList();
                            int i5 = photoViewer2.w;
                            if (i5 != 0) {
                                arrayList7.add(Integer.valueOf(i5));
                            } else {
                                arrayList7.add(Integer.valueOf(e97Var.f1()));
                            }
                            if (uh3.B(e97.B0(e97Var.k)) && e97Var.k.random_id != 0) {
                                ArrayList arrayList8 = new ArrayList();
                                arrayList8.add(Long.valueOf(e97Var.k.random_id));
                                arrayList = arrayList8;
                                encryptedChat = kh7.s1(photoViewer2.U).a1(Integer.valueOf((int) (e97.B0(e97Var.k) & 4294967295L)));
                            } else {
                                arrayList = null;
                                encryptedChat = null;
                            }
                            kh7 s1 = kh7.s1(photoViewer2.U);
                            long B0 = e97.B0(e97Var.k);
                            int J1 = e97.J1(e97Var.k);
                            boolean z = zArr[0];
                            if (e97Var.r1) {
                                i2 = 1;
                            } else {
                                if (e97.d5(e97Var.k)) {
                                    i3 = 9;
                                } else if (e97.b4(e97Var.k)) {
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
                            kh7.s1(photoViewer2.U).X(arrayList9, null, null, e97.B0(message), message.quick_reply_shortcut_id, true, 0);
                            rt7.f(photoViewer2.U).k(42, new Object[0]);
                        }
                        if (photoViewer2.L0()) {
                            int i7 = (photoViewer2.y5 > 0L ? 1 : (photoViewer2.y5 == 0L ? 0 : -1));
                            int i8 = photoViewer2.U;
                            if (i7 > 0) {
                                kh7.s1(i8).j0(null);
                            } else {
                                kh7.s1(i8).z(-photoViewer2.y5, null, null, null, null, 0.0d, null, null, null, null);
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
                                kh7.s1(photoViewer2.U).j0(tL_inputPhoto);
                            }
                            ak7 a0 = ak7.a0(photoViewer2.U);
                            a0.a.b(new ri7(a0, photoViewer2.y5, photo.id, (byte) 0));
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
                                rt7.f(photoViewer2.U).k(42, new Object[0]);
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
                h09 h09Var = (h09) obj2;
                fkc fkcVar = (fkc) obj;
                String obj3 = h09Var.getText().toString();
                if (obj3.length() > 0 && obj3.length() <= 12) {
                    fkcVar.a(obj3);
                    qdVar.dismiss();
                    return;
                }
                pl.B3(h09Var);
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
                privacySettingsActivity.getConnectionsManager().sendRequest(tL_payments_clearSavedInfo, new cq7(privacySettingsActivity, (hsb) obj, (byte) 11));
                return;
            case 12:
                RectF rectF = ProfileActivity.a7;
                ((ProfileActivity) obj2).x2((ii2[]) obj);
                return;
            case 13:
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList10 = new ArrayList();
                arrayList10.add(user);
                ProfileActivity profileActivity = ((sx8) obj2).b;
                RectF rectF2 = ProfileActivity.a7;
                profileActivity.getContactsController().i(arrayList10, true);
                user.contact = false;
                profileActivity.Z3(false, false);
                return;
        }
    }

    @Override
    public final void onCameraInit() {
        d69 d69Var = (d69) this.b;
        ((CameraView) this.c).animate().alpha(1.0f).setDuration(180L).start();
        if (!d69Var.W && !d69Var.i0 && !d69Var.m0) {
            d69Var.i0 = true;
            d69Var.h0.postDelayed(d69Var.z0, 150L);
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        eg8 eg8Var = (eg8) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        eg8Var.D0 = false;
        ef4.g(exc, true);
        if (Build.VERSION.SDK_INT >= 24 && (exc instanceof bl7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && eg8Var.isAttachedToWindow()) {
            pl.f3(new s38(eg8Var, bitmap, (byte) 17), 2000L);
        } else {
            eg8Var.E0 = true;
        }
    }

    @Override
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f7c f7cVar) {
        ms8 ms8Var = (ms8) this.b;
        String str = (String) this.c;
        ms8Var.getClass();
        long j = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            j = ((zj7) arrayList.get(i3)).a;
            ms8Var.n1.getSendMessagesHelper().q0(iea.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
        }
        rl3Var.finishFragment();
        wn0.h(j);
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
                ((ap9) obj2).a((String) obj, tL_inlineButtonTypeUserProfile);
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
        nm4 nm4Var = (nm4) this.b;
        String str = (String) this.c;
        synchronized (nm4Var) {
            ((ct) nm4Var.c).remove(str);
        }
        return task;
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        bo8 bo8Var = (bo8) this.b;
        switch (b) {
            case 6:
                jo8 jo8Var = bo8Var.a;
                jo8Var.f0.a((TLRPC.TL_messageMediaToDo) obj);
                jo8Var.finishFragment();
                return;
            default:
                jo8 jo8Var2 = bo8Var.a;
                jo8Var2.f0.a((TLRPC.TL_messageMediaPoll) obj);
                jo8Var2.finishFragment();
                return;
        }
    }

    public ue8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
