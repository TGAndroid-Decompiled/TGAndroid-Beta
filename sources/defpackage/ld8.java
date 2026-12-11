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
import org.telegram.tgnet.tl.TL_phone;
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
public final class ld8 implements ud, zf8, OnFailureListener, ak, ny4, ul3, o1b, vkc, CameraView.CameraViewDelegate, Continuation, ne9, fw3, oq9, go7, u01, NativeLifecycleLock.NativePointerRunnable, pz9 {
    public final byte a;
    public final Object b;
    public final Object c;

    public ld8(fp8 fp8Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, ArrayList arrayList) {
        this.a = (byte) 8;
        this.b = fp8Var;
        this.c = tL_messageMediaPoll;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        z19 z19Var = (z19) this.b;
        z19Var.e.l.remove((TL_stars.SavedStarGift) this.c);
        z19Var.g(true);
        int i = z19Var.b;
        int i2 = (j > djc.h(i).e() ? 1 : (j == djc.h(i).e() ? 0 : -1));
        aoa aoaVar = z19Var.a;
        if (i2 == 0) {
            m41 b0 = m41.b0(aoaVar.a);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = jh6.M0(2131752862, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            e41 O = b0.O(document, M0, jh6.a0(null, null, 2131752863, xz6.m(tL_starGiftUnique.num, ',', sb)));
            O.s = false;
            O.j();
        } else {
            e41 O2 = m41.b0(aoaVar.a).O(tL_starGiftUnique.getDocument(), jh6.M0(2131752860, null), jh6.a0(null, null, 2131752861, fi3.r(i, j)));
            O2.s = false;
            O2.j();
        }
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity != null) {
            launchActivity.w0.c(true);
        }
    }

    @Override
    public final Object apply(Object obj) {
        ju8[] values;
        rz9 rz9Var = (rz9) this.b;
        bc0 bc0Var = (bc0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ab0 ab0Var = rz9Var.d;
        ArrayList d = rz9Var.d(sQLiteDatabase, bc0Var, ab0Var.b);
        for (ju8 ju8Var : ju8.values()) {
            if (ju8Var != bc0Var.c) {
                int size = ab0Var.b - d.size();
                if (size <= 0) {
                    break;
                }
                d.addAll(rz9Var.d(sQLiteDatabase, bc0Var.b(ju8Var), size));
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
                set.add(new qz9(query.getString(1), query.getString(2)));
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
                for (qz9 qz9Var : (Set) hashMap.get(Long.valueOf(j2))) {
                    c.a(qz9Var.a, qz9Var.b);
                }
                listIterator.set(new ob0(j2, ob0Var.b, c.b()));
            }
        }
        return d;
    }

    @Override
    public final void b(Canvas canvas) {
        View view = (View) this.c;
        ts9 ts9Var = ((ns9) this.b).Z;
        AtomicReference atomicReference = ts9Var.E;
        StaticLayout staticLayout = ts9Var.b;
        ArrayList arrayList = ts9Var.x;
        qxa.g(view, false, -1, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        an.drawAnimatedEmojis(canvas, ts9Var.b, ts9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        TL_stars.SavedStarGift savedStarGift;
        ik ikVar;
        al9 al9Var = (al9) this.b;
        zk9 zk9Var = (zk9) this.c;
        ggc G = al9Var.Z1.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof TL_stars.StarGift) {
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                boolean z = G.s;
                if (!TextUtils.isEmpty(starGift.gift_address) && al9Var.Y1 && !li7.s1(al9Var.a).n4.y.f) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, al9Var.H0, al9Var.getContext());
                    alertDialog$Builder.a.S = jh6.M0(2131749733, null);
                    alertDialog$Builder.a.U = jh6.M0(2131749734, null);
                    j10.u(null, 2131747489, alertDialog$Builder, null);
                    return;
                }
                if (z) {
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) G.H;
                        ce ceVar = new ce(3, null, al9Var.getContext());
                        ceVar.r(400L);
                        long e = djc.h(al9Var.a).e();
                        if (tL_starGiftUnique.resale_ton_only) {
                            ikVar = ik.b;
                        } else {
                            ikVar = ik.a;
                        }
                        ik ikVar2 = ikVar;
                        o5b.u(al9Var.a, ikVar2).E(tL_starGiftUnique, e, null, true, new ra8(al9Var, ceVar, ikVar2, tL_starGiftUnique, e));
                        return;
                    }
                } else {
                    ArrayList arrayList = zk9Var.b.l;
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
                    if (savedStarGift != null && savedStarGift.can_craft_at > 0 && savedStarGift.can_craft_at > ConnectionsManager.getInstance(al9Var.a).getCurrentTime()) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(al9Var.getContext());
                        alertDialog$Builder2.a.S = jh6.M0(2131749696, null);
                        alertDialog$Builder2.a.U = am.V2(jh6.a0(null, null, 2131749697, jh6.x(savedStarGift.can_craft_at, true)));
                        j10.u(null, 2131747489, alertDialog$Builder2, null);
                        return;
                    }
                }
                al9Var.W1.a(starGift);
                al9Var.dismiss();
            }
        }
    }

    @Override
    public final void cancel() {
        ((gz9) this.b).b.removeCallbacks((zy9) this.c);
    }

    public final File d() {
        byte b = this.a;
        Object obj = this.c;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        switch (b) {
            case 3:
                Drawable[] drawableArr = PhotoViewer.f9;
                gf4.H(photoViewer.U);
                return gf4.L((TLObject) obj, null, true, true);
            default:
                Drawable[] drawableArr2 = PhotoViewer.f9;
                gf4.H(photoViewer.U);
                return gf4.O((TLRPC.Message) obj, false, true);
        }
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        boolean z;
        boolean z2;
        c29 c29Var = (c29) this.b;
        l61 l61Var = (l61) this.c;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        long j = ((TL_stars.SavedStarGift) ((ggc) obj).H).gift.id;
        if (c29Var.h1 == j) {
            c29Var.h1 = 0L;
            j = 0;
        } else {
            c29Var.h1 = j;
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
                if (childAt instanceof ya8) {
                    ya8 ya8Var = (ya8) childAt;
                    if (c29Var.h1 == ya8Var.getGiftId()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ya8Var.b(z2, true);
                }
            }
        }
    }

    @Override
    public final Object j(Object obj) {
        ht8 ht8Var = (ht8) this.c;
        Void r8 = (Void) obj;
        PremiumPreviewFragment premiumPreviewFragment = ((it8) this.b).d.n;
        premiumPreviewFragment.o0.d(0, 0.0f, 0, ht8Var.getMeasuredWidth(), -ht8Var.getTier().h, premiumPreviewFragment.P);
        return premiumPreviewFragment.o0.f;
    }

    @Override
    public final void k(int i, int i2) {
        yf8 yf8Var = (yf8) this.b;
        ic7 ic7Var = yf8Var.e;
        ((zf8) this.c).k(i, i2);
        TextView textView = yf8Var.b;
        if (i2 > 0) {
            textView.setText("+" + i2);
        } else {
            textView.setText(String.valueOf(i2));
        }
        if (textView.getTag() == null) {
            AnimatorSet animatorSet = yf8Var.d;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            textView.setTag(1);
            AnimatorSet animatorSet2 = new AnimatorSet();
            yf8Var.d = animatorSet2;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(textView, property, 1.0f), ObjectAnimator.ofFloat(yf8Var.a, property, 0.0f));
            yf8Var.d.setDuration(250L);
            yf8Var.d.setInterpolator(new DecelerateInterpolator());
            yf8Var.d.addListener(new j48(yf8Var, (byte) 9));
            yf8Var.d.start();
            return;
        }
        am.r(ic7Var);
        am.g3(ic7Var, 1000L);
    }

    @Override
    public final void l() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 22:
                ((vm9) obj2).i();
                ((um9) obj).f2();
                return;
            default:
                kt9 kt9Var = (kt9) obj2;
                nt9 nt9Var = (nt9) obj;
                TL_iv.pageTableCell pagetablecell = nt9Var.b;
                if (pagetablecell != null) {
                    krb.d(pagetablecell, nt9Var.a.getText());
                }
                jp9 jp9Var = kt9Var.F;
                if (jp9Var != null && kt9Var.a != null) {
                    jp9Var.a.d4();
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
        i79 i79Var = (i79) this.b;
        ((CameraView) this.c).animate().alpha(1.0f).setDuration(180L).start();
        if (!i79Var.W && !i79Var.i0 && !i79Var.m0) {
            i79Var.i0 = true;
            i79Var.h0.postDelayed(i79Var.z0, 150L);
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        hh8 hh8Var = (hh8) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        hh8Var.D0 = false;
        lf4.g(exc, true);
        if (Build.VERSION.SDK_INT >= 24 && (exc instanceof am7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && hh8Var.isAttachedToWindow()) {
            am.g3(new m38(hh8Var, bitmap, (byte) 20), 2000L);
        } else {
            hh8Var.E0 = true;
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        ArrayList arrayList;
        TLRPC.EncryptedChat encryptedChat;
        int i2;
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ud8 ud8Var = (ud8) obj2;
                rf6 rf6Var = ((ukb) obj).B0;
                if (rf6Var != null) {
                    if (!rf6Var.w) {
                        TL_phone.discardGroupCall discardgroupcall = new TL_phone.discardGroupCall();
                        discardgroupcall.call = rf6Var.f;
                        ConnectionsManager.getInstance(rf6Var.e).sendRequest(discardgroupcall, new of6(rf6Var, (byte) 2));
                        rf6Var.h();
                        return;
                    }
                    return;
                }
                ud8Var.x.o0();
                return;
            case 5:
                PhotoViewer photoViewer = ((si8) obj2).b;
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.j2((ArrayList) obj);
                return;
            case 6:
                boolean[] zArr = (boolean[]) obj;
                PhotoViewer photoViewer2 = ((si8) obj2).b;
                uk8 uk8Var = photoViewer2.d;
                ArrayList arrayList2 = photoViewer2.Z6;
                ArrayList arrayList3 = photoViewer2.c7;
                ArrayList arrayList4 = photoViewer2.X6;
                ArrayList arrayList5 = photoViewer2.d7;
                ArrayList arrayList6 = photoViewer2.e7;
                if (!uk8Var.N()) {
                    photoViewer2.A(false, false);
                    return;
                } else if (!arrayList4.isEmpty()) {
                    int i4 = photoViewer2.O4;
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        ca7 ca7Var = (ca7) arrayList4.get(photoViewer2.O4);
                        if (ca7Var.q4()) {
                            photoViewer2.A(false, false);
                            ArrayList arrayList7 = new ArrayList();
                            int i5 = photoViewer2.w;
                            if (i5 != 0) {
                                arrayList7.add(Integer.valueOf(i5));
                            } else {
                                arrayList7.add(Integer.valueOf(ca7Var.f1()));
                            }
                            if (fi3.B(ca7.B0(ca7Var.k)) && ca7Var.k.random_id != 0) {
                                ArrayList arrayList8 = new ArrayList();
                                arrayList8.add(Long.valueOf(ca7Var.k.random_id));
                                arrayList = arrayList8;
                                encryptedChat = li7.s1(photoViewer2.U).a1(Integer.valueOf((int) (ca7.B0(ca7Var.k) & 4294967295L)));
                            } else {
                                arrayList = null;
                                encryptedChat = null;
                            }
                            li7 s1 = li7.s1(photoViewer2.U);
                            long B0 = ca7.B0(ca7Var.k);
                            int J1 = ca7.J1(ca7Var.k);
                            boolean z = zArr[0];
                            if (ca7Var.r1) {
                                i2 = 1;
                            } else {
                                if (ca7.d5(ca7Var.k)) {
                                    i3 = 9;
                                } else if (ca7.b4(ca7Var.k)) {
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
                            li7.s1(photoViewer2.U).X(arrayList9, null, null, ca7.B0(message), message.quick_reply_shortcut_id, true, 0);
                            ru7.f(photoViewer2.U).k(42, new Object[0]);
                        }
                        if (photoViewer2.L0()) {
                            int i7 = (photoViewer2.y5 > 0L ? 1 : (photoViewer2.y5 == 0L ? 0 : -1));
                            int i8 = photoViewer2.U;
                            if (i7 > 0) {
                                li7.s1(i8).j0(null);
                            } else {
                                li7.s1(i8).z(-photoViewer2.y5, null, null, null, null, 0.0d, null, null, null, null);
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
                                li7.s1(photoViewer2.U).j0(tL_inputPhoto);
                            }
                            zk7 a0 = zk7.a0(photoViewer2.U);
                            a0.a.b(new rj7(a0, photoViewer2.y5, photo.id, (byte) 0));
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
                                ru7.f(photoViewer2.U).k(42, new Object[0]);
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
            case 11:
                ((PrivacyControlActivity) obj2).y0();
                ((SharedPreferences) obj).edit().putBoolean("privacyAlertShowed", true).commit();
                return;
            case 12:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                TLRPC.TL_payments_clearSavedInfo tL_payments_clearSavedInfo = new TLRPC.TL_payments_clearSavedInfo();
                boolean[] zArr2 = privacySettingsActivity.a0;
                tL_payments_clearSavedInfo.credentials = zArr2[1];
                tL_payments_clearSavedInfo.info = zArr2[0];
                privacySettingsActivity.getUserConfig().y = null;
                privacySettingsActivity.getUserConfig().u(false);
                privacySettingsActivity.getConnectionsManager().sendRequest(tL_payments_clearSavedInfo, new dr7(privacySettingsActivity, (ftb) obj, (byte) 11));
                return;
            case 13:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj2).I2((ri2[]) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList10 = new ArrayList();
                arrayList10.add(user);
                ProfileActivity profileActivity = ((zy8) obj2).b;
                RectF rectF2 = ProfileActivity.s7;
                profileActivity.getContactsController().i(arrayList10, true);
                user.contact = false;
                profileActivity.k4(false, false);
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
                ((zp9) obj2).a((String) obj, tL_inlineButtonTypeUserProfile);
                return;
            default:
                ((RtpReceiver) obj2).lambda$SetObserver$4((RtpReceiver.Observer) obj, j);
                return;
        }
    }

    @Override
    public final void s(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        fp8 fp8Var = (fp8) this.b;
        switch (b) {
            case 7:
                np8 np8Var = fp8Var.a;
                np8Var.f0.a((TLRPC.TL_messageMediaToDo) obj);
                np8Var.finishFragment();
                return;
            default:
                np8 np8Var2 = fp8Var.a;
                np8Var2.f0.a((TLRPC.TL_messageMediaPoll) obj);
                np8Var2.finishFragment();
                return;
        }
    }

    @Override
    public final boolean t(am3 am3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, z7c z7cVar) {
        pt8 pt8Var = (pt8) this.b;
        String str = (String) this.c;
        pt8Var.getClass();
        long j = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            j = ((yk7) arrayList.get(i3)).a;
            pt8Var.n1.getSendMessagesHelper().q0(gfa.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
        }
        am3Var.finishFragment();
        ho0.h(j);
        return true;
    }

    @Override
    public final Object then(Task task) {
        it4 it4Var = (it4) this.b;
        String str = (String) this.c;
        synchronized (it4Var) {
            ((ot) it4Var.c).remove(str);
        }
        return task;
    }

    @Override
    public final boolean u(am3 am3Var) {
        return false;
    }

    public ld8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void O(View view, float f, float f2) {
    }
}
