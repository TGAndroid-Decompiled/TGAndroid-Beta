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
public final class bf8 implements df8, OnFailureListener, td, vj, ly4, rl3, y0b, kkc, CameraView.CameraViewDelegate, Continuation, rd9, dw3, aq9, mn7, p01, NativeLifecycleLock.NativePointerRunnable, dz9 {
    public final byte a;
    public final Object b;
    public final Object c;

    public bf8(io8 io8Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, ArrayList arrayList) {
        this.a = (byte) 7;
        this.b = io8Var;
        this.c = tL_messageMediaPoll;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        io8 io8Var = (io8) this.b;
        switch (b) {
            case 6:
                qo8 qo8Var = io8Var.a;
                qo8Var.f0.a((TLRPC.TL_messageMediaToDo) obj);
                qo8Var.finishFragment();
                return;
            default:
                qo8 qo8Var2 = io8Var.a;
                qo8Var2.f0.a((TLRPC.TL_messageMediaPoll) obj);
                qo8Var2.finishFragment();
                return;
        }
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void a(Canvas canvas) {
        View view = (View) this.c;
        fs9 fs9Var = ((zr9) this.b).Z;
        AtomicReference atomicReference = fs9Var.E;
        StaticLayout staticLayout = fs9Var.b;
        ArrayList arrayList = fs9Var.x;
        axa.g(view, false, -1, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        um.drawAnimatedEmojis(canvas, fs9Var.b, fs9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override
    public final Object apply(Object obj) {
        mt8[] values;
        fz9 fz9Var = (fz9) this.b;
        wb0 wb0Var = (wb0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        va0 va0Var = fz9Var.d;
        ArrayList d = fz9Var.d(sQLiteDatabase, wb0Var, va0Var.b);
        for (mt8 mt8Var : mt8.values()) {
            if (mt8Var != wb0Var.c) {
                int size = va0Var.b - d.size();
                if (size <= 0) {
                    break;
                }
                d.addAll(fz9Var.d(sQLiteDatabase, wb0Var.b(mt8Var), size));
            }
        }
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < d.size(); i++) {
            sb.append(((jb0) d.get(i)).a);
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
                set.add(new ez9(query.getString(1), query.getString(2)));
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        query.close();
        ListIterator listIterator = d.listIterator();
        while (listIterator.hasNext()) {
            jb0 jb0Var = (jb0) listIterator.next();
            long j2 = jb0Var.a;
            if (hashMap.containsKey(Long.valueOf(j2))) {
                ta0 c = jb0Var.c.c();
                for (ez9 ez9Var : (Set) hashMap.get(Long.valueOf(j2))) {
                    c.a(ez9Var.a, ez9Var.b);
                }
                listIterator.set(new jb0(j2, jb0Var.b, c.b()));
            }
        }
        return d;
    }

    @Override
    public final void b(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        b19 b19Var = (b19) this.b;
        b19Var.e.l.remove((TL_stars.SavedStarGift) this.c);
        b19Var.g(true);
        int i = b19Var.b;
        int i2 = (j > uic.h(i).e() ? 1 : (j == uic.h(i).e() ? 0 : -1));
        mna mnaVar = b19Var.a;
        if (i2 == 0) {
            h41 b0 = h41.b0(mnaVar.a);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = fg6.M0(2131752861, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            z31 O = b0.O(document, M0, fg6.a0(null, null, 2131752862, ez6.m(tL_starGiftUnique.num, ',', sb)));
            O.s = false;
            O.j();
        } else {
            z31 O2 = h41.b0(mnaVar.a).O(tL_starGiftUnique.getDocument(), fg6.M0(2131752859, null), fg6.a0(null, null, 2131752860, ai3.r(i, j)));
            O2.s = false;
            O2.j();
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.w0.c(true);
        }
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        TL_stars.SavedStarGift savedStarGift;
        dk dkVar;
        ok9 ok9Var = (ok9) this.b;
        nk9 nk9Var = (nk9) this.c;
        yfc G = ok9Var.Z1.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof TL_stars.StarGift) {
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                boolean z = G.s;
                if (!TextUtils.isEmpty(starGift.gift_address) && ok9Var.Y1 && !qh7.s1(ok9Var.a).n4.y.f) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ok9Var.H0, ok9Var.getContext());
                    alertDialog$Builder.a.S = fg6.M0(2131749731, null);
                    alertDialog$Builder.a.U = fg6.M0(2131749732, null);
                    f10.u(null, 2131747506, alertDialog$Builder, null);
                    return;
                }
                if (z) {
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) G.H;
                        wd wdVar = new wd(3, null, ok9Var.getContext());
                        wdVar.t(400L);
                        long e = uic.h(ok9Var.a).e();
                        if (tL_starGiftUnique.resale_ton_only) {
                            dkVar = dk.b;
                        } else {
                            dkVar = dk.a;
                        }
                        dk dkVar2 = dkVar;
                        x4b.u(ok9Var.a, dkVar2).E(tL_starGiftUnique, e, null, true, new v98(ok9Var, wdVar, dkVar2, tL_starGiftUnique, e));
                        return;
                    }
                } else {
                    ArrayList arrayList = nk9Var.b.l;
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
                    if (savedStarGift != null && savedStarGift.can_craft_at > 0 && savedStarGift.can_craft_at > ConnectionsManager.getInstance(ok9Var.a).getCurrentTime()) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ok9Var.getContext());
                        alertDialog$Builder2.a.S = fg6.M0(2131749694, null);
                        alertDialog$Builder2.a.U = ul.U2(fg6.a0(null, null, 2131749695, fg6.x(savedStarGift.can_craft_at, true)));
                        f10.u(null, 2131747506, alertDialog$Builder2, null);
                        return;
                    }
                }
                ok9Var.W1.a(starGift);
                ok9Var.dismiss();
            }
        }
    }

    @Override
    public final void cancel() {
        ((uy9) this.b).b.removeCallbacks((ny9) this.c);
    }

    public final File d() {
        byte b = this.a;
        Object obj = this.c;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        switch (b) {
            case 2:
                Drawable[] drawableArr = PhotoViewer.e9;
                df4.H(photoViewer.U);
                return df4.L((TLObject) obj, null, true, true);
            default:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                df4.H(photoViewer.U);
                return df4.O((TLRPC.Message) obj, false, true);
        }
    }

    @Override
    public final void i(int i, int i2) {
        cf8 cf8Var = (cf8) this.b;
        q97 q97Var = cf8Var.e;
        ((df8) this.c).i(i, i2);
        TextView textView = cf8Var.b;
        if (i2 > 0) {
            textView.setText("+" + i2);
        } else {
            textView.setText(String.valueOf(i2));
        }
        if (textView.getTag() == null) {
            AnimatorSet animatorSet = cf8Var.d;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            textView.setTag(1);
            AnimatorSet animatorSet2 = new AnimatorSet();
            cf8Var.d = animatorSet2;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(textView, property, 1.0f), ObjectAnimator.ofFloat(cf8Var.a, property, 0.0f));
            cf8Var.d.setDuration(250L);
            cf8Var.d.setInterpolator(new DecelerateInterpolator());
            cf8Var.d.addListener(new m58(cf8Var, (byte) 7));
            cf8Var.d.start();
            return;
        }
        ul.r(q97Var);
        ul.f3(q97Var, 1000L);
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        boolean z;
        boolean z2;
        e19 e19Var = (e19) this.b;
        g61 g61Var = (g61) this.c;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        long j = ((TL_stars.SavedStarGift) ((yfc) obj).H).gift.id;
        if (e19Var.h1 == j) {
            e19Var.h1 = 0L;
            j = 0;
        } else {
            e19Var.h1 = j;
        }
        if (j != 0) {
            z = true;
        } else {
            z = false;
        }
        g61Var.setEnabled(z);
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof ca8) {
                    ca8 ca8Var = (ca8) childAt;
                    if (e19Var.h1 == ca8Var.getGiftId()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ca8Var.b(z2, true);
                }
            }
        }
    }

    @Override
    public final Object l(Object obj) {
        ms8 ms8Var = (ms8) this.c;
        Void r8 = (Void) obj;
        PremiumPreviewFragment premiumPreviewFragment = ((ns8) this.b).d.n;
        premiumPreviewFragment.o0.d(0, 0.0f, 0, ms8Var.getMeasuredWidth(), -ms8Var.getTier().h, premiumPreviewFragment.P);
        return premiumPreviewFragment.o0.f;
    }

    @Override
    public final void n() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 21:
                ((km9) obj2).i();
                ((jm9) obj).e2();
                return;
            default:
                ws9 ws9Var = (ws9) obj2;
                zs9 zs9Var = (zs9) obj;
                TL_iv.pageTableCell pagetablecell = zs9Var.b;
                if (pagetablecell != null) {
                    sqb.d(pagetablecell, zs9Var.a.getText());
                }
                wo9 wo9Var = ws9Var.F;
                if (wo9Var != null && ws9Var.a != null) {
                    wo9Var.a.d4();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final void onCameraInit() {
        m69 m69Var = (m69) this.b;
        ((CameraView) this.c).animate().alpha(1.0f).setDuration(180L).start();
        if (!m69Var.W && !m69Var.i0 && !m69Var.m0) {
            m69Var.i0 = true;
            m69Var.h0.postDelayed(m69Var.z0, 150L);
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        lg8 lg8Var = (lg8) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        lg8Var.D0 = false;
        if4.g(exc, true);
        if (Build.VERSION.SDK_INT >= 24 && (exc instanceof hl7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && lg8Var.isAttachedToWindow()) {
            ul.f3(new b58(lg8Var, bitmap, (byte) 17), 2000L);
        } else {
            lg8Var.E0 = true;
        }
    }

    @Override
    public final void r(wd wdVar, int i) {
        ArrayList arrayList;
        TLRPC.EncryptedChat encryptedChat;
        int i2;
        byte b = this.a;
        int i3 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                PhotoViewer photoViewer = ((wh8) obj2).b;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.j2((ArrayList) obj);
                return;
            case 5:
                boolean[] zArr = (boolean[]) obj;
                PhotoViewer photoViewer2 = ((wh8) obj2).b;
                wj8 wj8Var = photoViewer2.d;
                ArrayList arrayList2 = photoViewer2.Z6;
                ArrayList arrayList3 = photoViewer2.c7;
                ArrayList arrayList4 = photoViewer2.X6;
                ArrayList arrayList5 = photoViewer2.d7;
                ArrayList arrayList6 = photoViewer2.e7;
                if (!wj8Var.N()) {
                    photoViewer2.B(false, false);
                    return;
                } else if (!arrayList4.isEmpty()) {
                    int i4 = photoViewer2.O4;
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        k97 k97Var = (k97) arrayList4.get(photoViewer2.O4);
                        if (k97Var.q4()) {
                            photoViewer2.B(false, false);
                            ArrayList arrayList7 = new ArrayList();
                            int i5 = photoViewer2.w;
                            if (i5 != 0) {
                                arrayList7.add(Integer.valueOf(i5));
                            } else {
                                arrayList7.add(Integer.valueOf(k97Var.f1()));
                            }
                            if (ai3.B(k97.B0(k97Var.k)) && k97Var.k.random_id != 0) {
                                ArrayList arrayList8 = new ArrayList();
                                arrayList8.add(Long.valueOf(k97Var.k.random_id));
                                arrayList = arrayList8;
                                encryptedChat = qh7.s1(photoViewer2.U).a1(Integer.valueOf((int) (k97.B0(k97Var.k) & 4294967295L)));
                            } else {
                                arrayList = null;
                                encryptedChat = null;
                            }
                            qh7 s1 = qh7.s1(photoViewer2.U);
                            long B0 = k97.B0(k97Var.k);
                            int J1 = k97.J1(k97Var.k);
                            boolean z = zArr[0];
                            if (!k97Var.r1) {
                                if (k97.d5(k97Var.k)) {
                                    i3 = 9;
                                } else if (k97.b4(k97Var.k)) {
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
                            qh7.s1(photoViewer2.U).X(arrayList9, null, null, k97.B0(message), message.quick_reply_shortcut_id, true, 0);
                            yt7.f(photoViewer2.U).k(42, new Object[0]);
                        }
                        if (photoViewer2.L0()) {
                            int i7 = (photoViewer2.y5 > 0L ? 1 : (photoViewer2.y5 == 0L ? 0 : -1));
                            int i8 = photoViewer2.U;
                            if (i7 > 0) {
                                qh7.s1(i8).j0(null);
                            } else {
                                qh7.s1(i8).z(-photoViewer2.y5, null, null, null, null, 0.0d, null, null, null, null);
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
                                qh7.s1(photoViewer2.U).j0(tL_inputPhoto);
                            }
                            gk7 a0 = gk7.a0(photoViewer2.U);
                            a0.a.b(new xi7(a0, photoViewer2.y5, photo.id, (byte) 0));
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
                                yt7.f(photoViewer2.U).k(42, new Object[0]);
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
                el3 el3Var = (el3) obj2;
                el3Var.getClass();
                wdVar.dismiss();
                el3Var.M0.getDownloadController().j((ArrayList) obj);
                el3Var.R(false);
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
                privacySettingsActivity.getConnectionsManager().sendRequest(tL_payments_clearSavedInfo, new iq7(privacySettingsActivity, (osb) obj, (byte) 11));
                return;
            case 12:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj2).H2((ni2[]) obj);
                return;
            case 13:
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList10 = new ArrayList();
                arrayList10.add(user);
                ProfileActivity profileActivity = ((cy8) obj2).b;
                RectF rectF2 = ProfileActivity.s7;
                profileActivity.getContactsController().i(arrayList10, true);
                user.contact = false;
                profileActivity.j4(false, false);
                return;
        }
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
                ((lp9) obj2).a((String) obj, tL_inlineButtonTypeUserProfile);
                return;
            default:
                ((RtpReceiver) obj2).lambda$SetObserver$4((RtpReceiver.Observer) obj, j);
                return;
        }
    }

    @Override
    public final boolean s(xl3 xl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l7c l7cVar) {
        ts8 ts8Var = (ts8) this.b;
        String str = (String) this.c;
        ts8Var.getClass();
        long j = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            j = ((fk7) arrayList.get(i3)).a;
            ts8Var.n1.getSendMessagesHelper().q0(tea.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
        }
        xl3Var.finishFragment();
        bo0.h(j);
        return true;
    }

    @Override
    public final Object then(Task task) {
        et4 et4Var = (et4) this.b;
        String str = (String) this.c;
        synchronized (et4Var) {
            ((ht) et4Var.c).remove(str);
        }
        return task;
    }

    @Override
    public final boolean u(xl3 xl3Var) {
        return false;
    }

    public bf8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }
}
