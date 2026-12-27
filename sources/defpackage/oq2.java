package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.CrashlyticsRegistrar;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.q;
import org.telegram.ui.ContactsWidgetConfigActivity;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.ProfileActivity;
public final class oq2 implements o7, ohe, f14, wj3, ev2, Continuation, do9, OnSuccessListener, m8, d6b, bl6, fy2, dke, ls4, eo9, ve, wp7, e6, b09, cu3 {
    public final byte a;
    public final Object b;

    public oq2(nl nlVar, kn6 kn6Var, p67 p67Var, IOException iOException, boolean z) {
        this.a = (byte) 19;
        this.b = p67Var;
    }

    @Override
    public final void a(long j, long j2) {
        long[] jArr = (long[]) this.b;
        ExecutorService executorService = DictationLid.a;
        long[] jArr2 = (long[]) DictationAsr.i.get("tinylid.bin");
        if (jArr2 != null) {
            jArr2[0] = j;
            if (j2 > 0) {
                jArr2[1] = j2;
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - jArr[0] > 100) {
            jArr[0] = elapsedRealtime;
            DictationAsr.v();
        }
    }

    @Override
    public final void accept(Object obj) {
        ((cy3) obj).a((vqh) this.b);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        ((e60) this.b).run();
        return true;
    }

    @Override
    public final void c(ake akeVar) {
        bx7 bx7Var = (bx7) ((hk3) this.b).b;
        bx7Var.e.execute(new vq7(bx7Var, akeVar, (byte) 15));
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        lce G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                b63 b63Var = (b63) obj2;
                HashSet hashSet = b63Var.V1;
                if (!b63Var.W1 && (G = b63Var.X1.G(i - 1)) != null && (obj = G.H) != null) {
                    if (obj instanceof TLRPC.User) {
                        j = ((TLRPC.User) obj).id;
                    } else if (obj instanceof TLRPC.Chat) {
                        j = ((TLRPC.Chat) obj).id;
                    } else {
                        return;
                    }
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                    }
                    if (view instanceof jla) {
                        ((jla) view).c(hashSet.contains(Long.valueOf(j)), true);
                        return;
                    }
                    return;
                }
                return;
            default:
                ((DataAutoDownloadActivity) obj2).y0(f, i, view);
                return;
        }
    }

    @Override
    public final boolean e(int i, final View view) {
        TLRPC.Chat chat;
        String str;
        kr2 kr2Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        y66 y66Var;
        boolean z9;
        byte b;
        Drawable drawable;
        final oo3 oo3Var = (oo3) this.b;
        if (oo3Var.R == 0.0f && oo3Var.r0 == 0.0f) {
            final long j = ((wm3) view).I;
            zp3 zp3Var = oo3Var.S0;
            q57.e0(zp3.p2(zp3Var)).Q0(true);
            y66 K = y66.K(zp3Var, view);
            K.G.set(0, an.M(8.0f), 0, 0);
            K.Z(ord.a0(an.M(12.0f), an.M(12.0f), zp3Var.getThemedColor(ord.X5)));
            K.d0(0.0f, an.M(8.0f));
            zp3Var.P0 = K;
            if (zfe.C(j)) {
                oz0.APP_ERROR.a();
            } else {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                if (j == mfe.h(zp3.q2(zp3Var)).e()) {
                    if (!zp3Var.U3) {
                        oo3 oo3Var2 = zp3Var.I0;
                        if (oo3Var2 != null) {
                            oo3Var2.n();
                        }
                    } else {
                        y66 y66Var2 = zp3Var.P0;
                        String M0 = qo6.M0(2131754377, null);
                        int i3 = ord.z8;
                        int i4 = ord.y8;
                        y66Var2.a(2131232398, null, M0, null, i3, i4, new nm3(oo3Var, (byte) 1));
                        zp3Var.P0.a(2131232399, null, qo6.M0(2131754076, null), null, i3, i4, new nm3(oo3Var, (byte) 2));
                        zp3Var.P0.a(2131232406, null, qo6.M0(2131745447, null), null, i3, i4, new nm3(oo3Var, (byte) 3));
                        b = 3;
                    }
                } else {
                    final TLRPC.User b2 = zp3Var.getMessagesController().b2(Long.valueOf(j));
                    TLRPC.Chat O0 = zp3Var.getMessagesController().O0(Long.valueOf(-j));
                    String p = c58.p(j, 0L, false);
                    boolean l0 = NotificationsCustomSettingsActivity.l0(zp3.r2(zp3Var), j);
                    boolean T3 = kq7.w1(zp3.s2(zp3Var)).T3();
                    boolean p2 = mfe.h(zp3.t2(zp3Var)).p();
                    boolean K2 = kq7.w1(zp3.u2(zp3Var)).S1().K(j);
                    boolean G = kq7.w1(zp3.v2(zp3Var)).S1().G(j);
                    if (!T3 && j > 0 && !p2 && (drawable = oo3Var.getContext().getDrawable(2131232184)) != null) {
                        Drawable drawable2 = oo3Var.getContext().getDrawable(2131232396);
                        if (drawable2 != null) {
                            chat = O0;
                            qsd.x(oo3Var, drawable2, ord.z8, zp3Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                        } else {
                            chat = O0;
                        }
                        str = p;
                        drawable.setColorFilter(new PorterDuffColorFilter(gr2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        kr2Var = new kr2(drawable2, drawable);
                    } else {
                        chat = O0;
                        str = p;
                        kr2Var = null;
                    }
                    int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    if (i5 < 0 && zp3Var.C3().i(j)) {
                        zp3Var.P0.a(2131232398, null, qo6.M0(2131754377, null), null, ord.z8, ord.y8, new Runnable() {
                            @Override
                            public final void run() {
                                int i6;
                                byte b3 = r4;
                                long j2 = j;
                                oo3 oo3Var3 = oo3Var;
                                switch (b3) {
                                    case 0:
                                        oo3Var3.S0.presentFragment(rx1.ra(j2));
                                        return;
                                    case 1:
                                        zp3 zp3Var2 = oo3Var3.S0;
                                        an.i3(new pn3(zp3Var2, j, !zp3Var2.N3(), (byte) 0), 200L);
                                        return;
                                    case 2:
                                        zp3 zp3Var3 = oo3Var3.S0;
                                        an.i3(new pn3(zp3Var3, j, !zp3Var3.N3(), (byte) 0), 200L);
                                        return;
                                    case 3:
                                        zp3 zp3Var4 = oo3Var3.S0;
                                        i6 = ((e) zp3Var4).currentAccount;
                                        q57.e0(i6).S1(j2);
                                        zp3Var4.getMessagesController().S1().l0(j2, true, false);
                                        return;
                                    case 4:
                                        oo3Var3.S0.I0.j(j2);
                                        return;
                                    case 5:
                                        oo3Var3.S0.presentFragment(rx1.ra(j2));
                                        return;
                                    default:
                                        oo3Var3.S0.presentFragment(ProfileActivity.m3(j2));
                                        return;
                                }
                            }
                        });
                    }
                    if (b2 != null && !b2.contact && q57.e0(zp3.w2(zp3Var)).J(j)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    y66 y66Var3 = zp3Var.P0;
                    if (i5 > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    y66Var3.l(2131232128, qo6.M0(2131745157, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b3 = r4;
                            long j2 = j;
                            oo3 oo3Var3 = oo3Var;
                            switch (b3) {
                                case 0:
                                    oo3Var3.S0.presentFragment(rx1.ra(j2));
                                    return;
                                case 1:
                                    zp3 zp3Var2 = oo3Var3.S0;
                                    an.i3(new pn3(zp3Var2, j, !zp3Var2.N3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    zp3 zp3Var3 = oo3Var3.S0;
                                    an.i3(new pn3(zp3Var3, j, !zp3Var3.N3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    zp3 zp3Var4 = oo3Var3.S0;
                                    i6 = ((e) zp3Var4).currentAccount;
                                    q57.e0(i6).S1(j2);
                                    zp3Var4.getMessagesController().S1().l0(j2, true, false);
                                    return;
                                case 4:
                                    oo3Var3.S0.I0.j(j2);
                                    return;
                                case 5:
                                    oo3Var3.S0.presentFragment(rx1.ra(j2));
                                    return;
                                default:
                                    oo3Var3.S0.presentFragment(ProfileActivity.m3(j2));
                                    return;
                            }
                        }
                    }, z2);
                    if (i5 > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    y66Var3.l(2131232281, qo6.M0(2131747351, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b3 = r4;
                            long j2 = j;
                            oo3 oo3Var3 = oo3Var;
                            switch (b3) {
                                case 0:
                                    oo3Var3.S0.presentFragment(rx1.ra(j2));
                                    return;
                                case 1:
                                    zp3 zp3Var2 = oo3Var3.S0;
                                    an.i3(new pn3(zp3Var2, j, !zp3Var2.N3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    zp3 zp3Var3 = oo3Var3.S0;
                                    an.i3(new pn3(zp3Var3, j, !zp3Var3.N3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    zp3 zp3Var4 = oo3Var3.S0;
                                    i6 = ((e) zp3Var4).currentAccount;
                                    q57.e0(i6).S1(j2);
                                    zp3Var4.getMessagesController().S1().l0(j2, true, false);
                                    return;
                                case 4:
                                    oo3Var3.S0.I0.j(j2);
                                    return;
                                case 5:
                                    oo3Var3.S0.presentFragment(rx1.ra(j2));
                                    return;
                                default:
                                    oo3Var3.S0.presentFragment(ProfileActivity.m3(j2));
                                    return;
                            }
                        }
                    }, z3);
                    if (i5 < 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (yg2.V(chat)) {
                        i2 = 2131747376;
                    } else {
                        i2 = 2131747364;
                    }
                    y66Var3.l(2131232103, qo6.M0(i2, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b3 = r4;
                            long j2 = j;
                            oo3 oo3Var3 = oo3Var;
                            switch (b3) {
                                case 0:
                                    oo3Var3.S0.presentFragment(rx1.ra(j2));
                                    return;
                                case 1:
                                    zp3 zp3Var2 = oo3Var3.S0;
                                    an.i3(new pn3(zp3Var2, j, !zp3Var2.N3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    zp3 zp3Var3 = oo3Var3.S0;
                                    an.i3(new pn3(zp3Var3, j, !zp3Var3.N3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    zp3 zp3Var4 = oo3Var3.S0;
                                    i6 = ((e) zp3Var4).currentAccount;
                                    q57.e0(i6).S1(j2);
                                    zp3Var4.getMessagesController().S1().l0(j2, true, false);
                                    return;
                                case 4:
                                    oo3Var3.S0.I0.j(j2);
                                    return;
                                case 5:
                                    oo3Var3.S0.presentFragment(rx1.ra(j2));
                                    return;
                                default:
                                    oo3Var3.S0.presentFragment(ProfileActivity.m3(j2));
                                    return;
                            }
                        }
                    }, z4);
                    if (l0 && i5 > 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    final String str2 = str;
                    y66Var3.l(2131232271, qo6.M0(2131747428, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            int i7;
                            byte b3 = r6;
                            String str3 = "";
                            TLRPC.User user = b2;
                            String str4 = str2;
                            oo3 oo3Var3 = oo3Var;
                            switch (b3) {
                                case 0:
                                    zp3 zp3Var2 = oo3Var3.S0;
                                    i6 = ((e) zp3Var2).currentAccount;
                                    SharedPreferences.Editor edit = kq7.w1(i6).c4.edit();
                                    edit.putBoolean("stories_" + str4, false).apply();
                                    zp3Var2.getNotificationsController().c0(j, 0L, true);
                                    if (user != null) {
                                        str3 = user.first_name.trim();
                                    }
                                    int indexOf = str3.indexOf(" ");
                                    if (indexOf > 0) {
                                        str3 = str3.substring(0, indexOf);
                                    }
                                    x51.b0(zp3Var2).V(Arrays.asList(user), an.X2(qo6.a0("NotificationsStoryMutedHint", null, 2131747427, str3)), null, null).j();
                                    return;
                                default:
                                    zp3 zp3Var3 = oo3Var3.S0;
                                    i7 = ((e) zp3Var3).currentAccount;
                                    SharedPreferences.Editor edit2 = kq7.w1(i7).c4.edit();
                                    edit2.putBoolean("stories_" + str4, true).apply();
                                    zp3Var3.getNotificationsController().c0(j, 0L, true);
                                    if (user != null) {
                                        str3 = user.first_name.trim();
                                    }
                                    int indexOf2 = str3.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        str3 = str3.substring(0, indexOf2);
                                    }
                                    x51.b0(zp3Var3).V(Arrays.asList(user), an.X2(qo6.a0("NotificationsStoryUnmutedHint", null, 2131747424, str3)), null, null).j();
                                    return;
                            }
                        }
                    }, z5);
                    y66Var3.H();
                    if (!l0 && i5 > 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    y66Var3.l(2131232427, qo6.M0(2131747425, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            int i7;
                            byte b3 = r6;
                            String str3 = "";
                            TLRPC.User user = b2;
                            String str4 = str2;
                            oo3 oo3Var3 = oo3Var;
                            switch (b3) {
                                case 0:
                                    zp3 zp3Var2 = oo3Var3.S0;
                                    i6 = ((e) zp3Var2).currentAccount;
                                    SharedPreferences.Editor edit = kq7.w1(i6).c4.edit();
                                    edit.putBoolean("stories_" + str4, false).apply();
                                    zp3Var2.getNotificationsController().c0(j, 0L, true);
                                    if (user != null) {
                                        str3 = user.first_name.trim();
                                    }
                                    int indexOf = str3.indexOf(" ");
                                    if (indexOf > 0) {
                                        str3 = str3.substring(0, indexOf);
                                    }
                                    x51.b0(zp3Var2).V(Arrays.asList(user), an.X2(qo6.a0("NotificationsStoryMutedHint", null, 2131747427, str3)), null, null).j();
                                    return;
                                default:
                                    zp3 zp3Var3 = oo3Var3.S0;
                                    i7 = ((e) zp3Var3).currentAccount;
                                    SharedPreferences.Editor edit2 = kq7.w1(i7).c4.edit();
                                    edit2.putBoolean("stories_" + str4, true).apply();
                                    zp3Var3.getNotificationsController().c0(j, 0L, true);
                                    if (user != null) {
                                        str3 = user.first_name.trim();
                                    }
                                    int indexOf2 = str3.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        str3 = str3.substring(0, indexOf2);
                                    }
                                    x51.b0(zp3Var3).V(Arrays.asList(user), an.X2(qo6.a0("NotificationsStoryUnmutedHint", null, 2131747424, str3)), null, null).j();
                                    return;
                            }
                        }
                    }, z6);
                    y66Var3.H();
                    if (!T3 && i5 > 0 && p2 && K2 && !G) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    y66Var3.l(2131232408, qo6.M0(2131743008, null), new Runnable() {
                        @Override
                        public final void run() {
                            krd krdVar;
                            int i6;
                            krd krdVar2;
                            byte b3 = r3;
                            View view2 = view;
                            oo3 oo3Var3 = oo3Var;
                            switch (b3) {
                                case 0:
                                    zp3 zp3Var2 = oo3Var3.S0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = kq7.w1(mfe.w0).S1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i6 = ((e) zp3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i6).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof wm3) {
                                                zp3Var2.I0.i((wm3) view2, false);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    Context context = oo3Var3.getContext();
                                    krdVar = ((e) zp3Var2).resourceProvider;
                                    olb olbVar = new olb(context, 0.0f, 1, krdVar);
                                    olbVar.n1 = new no3(oo3Var3, view2, (byte) 1);
                                    zp3Var2.showDialog(olbVar);
                                    return;
                                default:
                                    Context context2 = oo3Var3.getContext();
                                    zp3 zp3Var3 = oo3Var3.S0;
                                    krdVar2 = ((e) zp3Var3).resourceProvider;
                                    olb olbVar2 = new olb(context2, 0.0f, 1, krdVar2);
                                    olbVar2.n1 = new no3(oo3Var3, view2, (byte) 0);
                                    zp3Var3.showDialog(olbVar2);
                                    return;
                            }
                        }
                    }, z7);
                    y66Var3.H();
                    if (!T3 && i5 > 0 && !p2 && K2 && !G) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    String M02 = qo6.M0(2131743008, null);
                    Runnable runnable = new Runnable() {
                        @Override
                        public final void run() {
                            krd krdVar;
                            int i6;
                            krd krdVar2;
                            byte b3 = r3;
                            View view2 = view;
                            oo3 oo3Var3 = oo3Var;
                            switch (b3) {
                                case 0:
                                    zp3 zp3Var2 = oo3Var3.S0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = kq7.w1(mfe.w0).S1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i6 = ((e) zp3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i6).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof wm3) {
                                                zp3Var2.I0.i((wm3) view2, false);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    Context context = oo3Var3.getContext();
                                    krdVar = ((e) zp3Var2).resourceProvider;
                                    olb olbVar = new olb(context, 0.0f, 1, krdVar);
                                    olbVar.n1 = new no3(oo3Var3, view2, (byte) 1);
                                    zp3Var2.showDialog(olbVar);
                                    return;
                                default:
                                    Context context2 = oo3Var3.getContext();
                                    zp3 zp3Var3 = oo3Var3.S0;
                                    krdVar2 = ((e) zp3Var3).resourceProvider;
                                    olb olbVar2 = new olb(context2, 0.0f, 1, krdVar2);
                                    olbVar2.n1 = new no3(oo3Var3, view2, (byte) 0);
                                    zp3Var3.showDialog(olbVar2);
                                    return;
                            }
                        }
                    };
                    if (!z8) {
                        y66Var = y66Var3;
                    } else {
                        y66Var3.a(2131232408, kr2Var, M02, null, ord.z8, ord.y8, runnable);
                        y66Var = y66Var3;
                    }
                    y66Var.H();
                    if (!z && !zp3Var.N3()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z10 = true;
                    y66Var.l(2131232066, qo6.M0(2131754106, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b3 = r4;
                            long j2 = j;
                            oo3 oo3Var3 = oo3Var;
                            switch (b3) {
                                case 0:
                                    oo3Var3.S0.presentFragment(rx1.ra(j2));
                                    return;
                                case 1:
                                    zp3 zp3Var2 = oo3Var3.S0;
                                    an.i3(new pn3(zp3Var2, j, !zp3Var2.N3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    zp3 zp3Var3 = oo3Var3.S0;
                                    an.i3(new pn3(zp3Var3, j, !zp3Var3.N3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    zp3 zp3Var4 = oo3Var3.S0;
                                    i6 = ((e) zp3Var4).currentAccount;
                                    q57.e0(i6).S1(j2);
                                    zp3Var4.getMessagesController().S1().l0(j2, true, false);
                                    return;
                                case 4:
                                    oo3Var3.S0.I0.j(j2);
                                    return;
                                case 5:
                                    oo3Var3.S0.presentFragment(rx1.ra(j2));
                                    return;
                                default:
                                    oo3Var3.S0.presentFragment(ProfileActivity.m3(j2));
                                    return;
                            }
                        }
                    }, z9);
                    y66Var.H();
                    y66Var.l(2131232424, qo6.M0(2131743363, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b3 = r4;
                            long j2 = j;
                            oo3 oo3Var3 = oo3Var;
                            switch (b3) {
                                case 0:
                                    oo3Var3.S0.presentFragment(rx1.ra(j2));
                                    return;
                                case 1:
                                    zp3 zp3Var2 = oo3Var3.S0;
                                    an.i3(new pn3(zp3Var2, j, !zp3Var2.N3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    zp3 zp3Var3 = oo3Var3.S0;
                                    an.i3(new pn3(zp3Var3, j, !zp3Var3.N3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    zp3 zp3Var4 = oo3Var3.S0;
                                    i6 = ((e) zp3Var4).currentAccount;
                                    q57.e0(i6).S1(j2);
                                    zp3Var4.getMessagesController().S1().l0(j2, true, false);
                                    return;
                                case 4:
                                    oo3Var3.S0.I0.j(j2);
                                    return;
                                case 5:
                                    oo3Var3.S0.presentFragment(rx1.ra(j2));
                                    return;
                                default:
                                    oo3Var3.S0.presentFragment(ProfileActivity.m3(j2));
                                    return;
                            }
                        }
                    }, (z || !zp3Var.N3()) ? false : false);
                    y66Var.H();
                    b = 3;
                    y66Var.l(2131232123, qo6.M0(2131744201, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b3 = r4;
                            long j2 = j;
                            oo3 oo3Var3 = oo3Var;
                            switch (b3) {
                                case 0:
                                    oo3Var3.S0.presentFragment(rx1.ra(j2));
                                    return;
                                case 1:
                                    zp3 zp3Var2 = oo3Var3.S0;
                                    an.i3(new pn3(zp3Var2, j, !zp3Var2.N3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    zp3 zp3Var3 = oo3Var3.S0;
                                    an.i3(new pn3(zp3Var3, j, !zp3Var3.N3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    zp3 zp3Var4 = oo3Var3.S0;
                                    i6 = ((e) zp3Var4).currentAccount;
                                    q57.e0(i6).S1(j2);
                                    zp3Var4.getMessagesController().S1().l0(j2, true, false);
                                    return;
                                case 4:
                                    oo3Var3.S0.I0.j(j2);
                                    return;
                                case 5:
                                    oo3Var3.S0.presentFragment(rx1.ra(j2));
                                    return;
                                default:
                                    oo3Var3.S0.presentFragment(ProfileActivity.m3(j2));
                                    return;
                            }
                        }
                    }, z);
                }
                y66 y66Var4 = zp3Var.P0;
                y66Var4.i = b;
                y66Var4.d0(an.M(-8.0f), an.M(-10.0f));
                y66Var4.c0();
                return false;
            }
        }
        return false;
    }

    @Override
    public final void f() {
        ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) this.b;
        int i = ContactsWidgetConfigActivity.J;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", contactsWidgetConfigActivity.I);
        contactsWidgetConfigActivity.setResult(-1, intent);
        contactsWidgetConfigActivity.finish();
    }

    @Override
    public final void g(ke9 ke9Var) {
        q33 q33Var = (q33) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        q33Var.b.set((q33) ke9Var.get());
    }

    @Override
    public final void h(float f) {
        pke pkeVar = ((kke) this.b).b;
        if (pkeVar.f == f) {
            return;
        }
        pkeVar.f = f;
        pkeVar.c(false);
    }

    @Override
    public final void i(Canvas canvas, float f, Rect rect, Paint paint) {
        ((sp3) this.b).S(canvas, f, rect, paint);
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 16:
                ((ol) obj).o((cd4) obj2);
                return;
            case 17:
                ((ol) obj).onSeekStarted((nl) obj2);
                return;
            case 18:
                ((ol) obj).i((qe3) obj2);
                return;
            default:
                ((ol) obj).a((p67) obj2);
                return;
        }
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ty2 ty2Var = (ty2) this.b;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = ((lce) obj).d;
        if (i == 1) {
            TLRPC.User b2 = ty2Var.getMessagesController().b2(Long.valueOf(ty2Var.L));
            if (b2 != null && ty2Var.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ty2Var.r, ty2Var.getParentActivity());
                String M0 = qo6.M0(2131751475, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = qo6.M0(2131754056, null);
                alertDialog$Builder.j(qo6.M0(2131751521, null), new eb2(ty2Var, b2, (byte) 10));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            }
        } else if (i == 2) {
            boolean z = !ty2Var.b0;
            ty2Var.b0 = z;
            ((lod) view).setChecked(z);
        }
    }

    @Override
    public final void l(int i) {
        sq2 sq2Var = ((q) this.b).a;
        boolean z = true;
        if (i != 1 && i != 2) {
            if (i == 3) {
                sq2Var.b();
                return;
            }
            return;
        }
        if (i != 2) {
            z = false;
        }
        sq2Var.a(z);
    }

    @Override
    public final void m(int i) {
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((ma2) this.b).e;
        bx3 bx3Var = (bx3) dataAutoDownloadActivity.c.get(i);
        if (bx3Var == dataAutoDownloadActivity.H) {
            dataAutoDownloadActivity.e = 0;
        } else if (bx3Var == dataAutoDownloadActivity.I) {
            dataAutoDownloadActivity.e = 1;
        } else if (bx3Var == dataAutoDownloadActivity.J) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i2 = dataAutoDownloadActivity.f;
        if (i2 == 0) {
            cx3.q(DataAutoDownloadActivity.q0(dataAutoDownloadActivity)).T = dataAutoDownloadActivity.e;
        } else if (i2 == 1) {
            cx3.q(DataAutoDownloadActivity.r0(dataAutoDownloadActivity)).U = dataAutoDownloadActivity.e;
        } else {
            cx3.q(DataAutoDownloadActivity.s0(dataAutoDownloadActivity)).V = dataAutoDownloadActivity.e;
        }
        SharedPreferences.Editor edit = kq7.w1(DataAutoDownloadActivity.t0(dataAutoDownloadActivity)).d4.edit();
        edit.putInt(dataAutoDownloadActivity.O, dataAutoDownloadActivity.e);
        edit.commit();
        cx3.q(DataAutoDownloadActivity.u0(dataAutoDownloadActivity)).g();
        for (int i3 = 0; i3 < 4; i3++) {
            pp9 N = dataAutoDownloadActivity.b.N(DataAutoDownloadActivity.j0(dataAutoDownloadActivity) + i3);
            if (N != null) {
                dataAutoDownloadActivity.a.t(N, DataAutoDownloadActivity.j0(dataAutoDownloadActivity) + i3);
            }
        }
        dataAutoDownloadActivity.M = true;
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        o8 o8Var = (o8) ((i9) this.b).b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && o8Var != null && o8Var.isShowing()) {
            o8Var.d(true);
        }
    }

    @Override
    public final void o(df dfVar, int i) {
        ((zi2) this.b).run();
    }

    @Override
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                ((e63) obj2).invoke(obj);
                return;
            case 9:
                ((f73) obj2).invoke(obj);
                return;
            case 10:
                ((f73) obj2).invoke(obj);
                return;
            case 11:
                ((f73) obj2).invoke(obj);
                return;
            default:
                ((v73) obj2).invoke(obj);
                return;
        }
    }

    @Override
    public final void q(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final Object then(Task task) {
        return (Task) ((l33) this.b).call();
    }

    @Override
    public final boolean u(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final Object x(jq2 jq2Var) {
        String str;
        String str2;
        String str3;
        ta7 ta7Var;
        String str4;
        int i;
        int i2;
        int i3;
        Throwable th;
        br4 br4Var;
        String str5;
        String str6;
        int i4;
        Task task;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        xta b;
        String replaceAll;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i5 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        yq4 yq4Var = (yq4) jq2Var.a(yq4.class);
        hr4 hr4Var = (hr4) jq2Var.a(hr4.class);
        ma8 k = jq2Var.k(q33.class);
        ma8 k2 = jq2Var.k(kl.class);
        ma8 k3 = jq2Var.k(tr4.class);
        ExecutorService executorService = (ExecutorService) jq2Var.g(crashlyticsRegistrar.c);
        yq4Var.a();
        Context context = yq4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        ta7 ta7Var2 = new ta7((ExecutorService) jq2Var.g(crashlyticsRegistrar.a), (ExecutorService) jq2Var.g(crashlyticsRegistrar.b));
        ?? obj = new Object();
        String str7 = ((vb0) n59.a.b(context)).a;
        obj.a = str7;
        File filesDir = context.getFilesDir();
        obj.b = filesDir;
        if (str7.isEmpty()) {
            str = "FirebaseCrashlytics";
            str2 = ".com.google.firebase.crashlytics.files.v1";
        } else {
            StringBuilder sb = new StringBuilder(".crashlytics.v3");
            sb.append(File.separator);
            str = "FirebaseCrashlytics";
            if (str7.length() > 40) {
                replaceAll = tr2.k(str7);
            } else {
                replaceAll = str7.replaceAll("[^a-zA-Z0-9.]", "_");
            }
            sb.append(replaceAll);
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        tl4.c(file);
        obj.c = file;
        File file2 = new File(file, "open-sessions");
        tl4.c(file2);
        obj.d = file2;
        File file3 = new File(file, "reports");
        tl4.c(file3);
        obj.e = file3;
        File file4 = new File(file, "priority-reports");
        tl4.c(file4);
        obj.f = file4;
        File file5 = new File(file, "native-reports");
        tl4.c(file5);
        obj.h = file5;
        mb3 mb3Var = new mb3(yq4Var);
        by5 by5Var = new by5(context, packageName, hr4Var, mb3Var);
        q33 q33Var = new q33(k);
        ml mlVar = new ml(k2);
        j33 j33Var = new j33(mb3Var, obj);
        cs4 cs4Var = cs4.a;
        wsa wsaVar = wsa.a;
        cs4 cs4Var2 = cs4.a;
        as4 a = cs4.a(wsaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + wsaVar + " already registered.");
        } else {
            a.b = j33Var;
            Log.d("FirebaseSessions", "Subscriber " + wsaVar + " registered.");
            a.a.countDown();
        }
        String str8 = str;
        yf1 yf1Var = new yf1(yq4Var, by5Var, q33Var, mb3Var, new ll(mlVar), new ll(mlVar), obj, j33Var, new qs8(k3, (byte) 8), ta7Var2);
        ta7 ta7Var3 = (ta7) yf1Var.n;
        yq4Var.a();
        String str9 = yq4Var.c.b;
        int e = tr2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = tr2.e(context, "com.crashlytics.android.build_id", "string");
        }
        if (e != 0) {
            str3 = context.getResources().getString(e);
        } else {
            str3 = null;
        }
        ArrayList arrayList = new ArrayList();
        int e2 = tr2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = tr2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = tr2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (e2 != 0 && e3 != 0 && e4 != 0) {
            i = 0;
            String[] stringArray = context.getResources().getStringArray(e2);
            String[] stringArray2 = context.getResources().getStringArray(e3);
            String[] stringArray3 = context.getResources().getStringArray(e4);
            i2 = 1;
            if (stringArray.length == stringArray3.length && stringArray2.length == stringArray3.length) {
                int i6 = 0;
                while (i6 < stringArray3.length) {
                    int i7 = i6;
                    arrayList.add(new y31(stringArray[i7], stringArray2[i7], stringArray3[i7]));
                    i6 = i7 + 1;
                    str9 = str9;
                    ta7Var3 = ta7Var3;
                }
                ta7Var = ta7Var3;
                str4 = str9;
            } else {
                ta7Var = ta7Var3;
                str4 = str9;
                String format = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str8, 3)) {
                    Log.d(str8, format, null);
                }
            }
            i3 = 3;
            th = null;
        } else {
            ta7Var = ta7Var3;
            str4 = str9;
            i = 0;
            i2 = 1;
            i3 = 3;
            String format2 = String.format("Could not find resources: %d %d %d", Integer.valueOf(e2), Integer.valueOf(e3), Integer.valueOf(e4));
            th = null;
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, format2, null);
            }
        }
        String i8 = w50.i("Mapping file ID is: ", str3);
        if (Log.isLoggable(str8, i3)) {
            Log.d(str8, i8, th);
        }
        int size = arrayList.size();
        int i9 = i;
        while (i9 < size) {
            Object obj2 = arrayList.get(i9);
            i9++;
            y31 y31Var = (y31) obj2;
            String str10 = y31Var.a;
            String str11 = y31Var.b;
            String str12 = y31Var.c;
            int i10 = size;
            StringBuilder m = ayb.m("Build id for ", str10, " on ", str11, ": ");
            m.append(str12);
            String sb2 = m.toString();
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, sb2, null);
            }
            size = i10;
        }
        String str13 = str4;
        try {
            ct a2 = ct.a(context, by5Var, str13, str3, arrayList, new sa7(context, (byte) 24));
            String str14 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str8, 2)) {
                Log.v(str8, str14, null);
            }
            ihh ihhVar = new ihh((byte) 21);
            String str15 = a2.f;
            String str16 = a2.g;
            String d = by5Var.d();
            ?? obj3 = new Object();
            c89 c89Var = new c89(obj3, (byte) 14);
            ?? obj4 = new Object();
            obj4.a = new File((File) obj.c, "com.crashlytics.settings.json");
            Locale locale = Locale.US;
            fi3 fi3Var = new fi3(qz6.n("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str13, "/settings"), ihhVar);
            String str17 = Build.MANUFACTURER;
            String str18 = by5.h;
            String r = kl4.r(str17.replaceAll(str18, ""), "/", Build.MODEL.replaceAll(str18, ""));
            String replaceAll2 = Build.VERSION.INCREMENTAL.replaceAll(str18, "");
            String replaceAll3 = Build.VERSION.RELEASE.replaceAll(str18, "");
            int e5 = tr2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = tr2.e(context, "com.crashlytics.android.build_id", "string");
            }
            if (e5 != 0) {
                str5 = context.getResources().getString(e5);
            } else {
                str5 = null;
            }
            String[] strArr = {str5, str13, str16, str15};
            ArrayList arrayList2 = new ArrayList();
            int i11 = 0;
            while (i11 < 4) {
                String str19 = strArr[i11];
                String[] strArr2 = strArr;
                if (str19 != null) {
                    arrayList2.add(str19.replace("-", "").toLowerCase(Locale.US));
                }
                i11++;
                strArr = strArr2;
            }
            Collections.sort(arrayList2);
            StringBuilder sb3 = new StringBuilder();
            int size2 = arrayList2.size();
            int i12 = 0;
            while (i12 < size2) {
                Object obj5 = arrayList2.get(i12);
                i12++;
                sb3.append((String) obj5);
                arrayList2 = arrayList2;
            }
            String sb4 = sb3.toString();
            if (sb4.length() > 0) {
                str6 = tr2.k(sb4);
            } else {
                str6 = null;
            }
            if (d != null) {
                i4 = 4;
            } else {
                i4 = i2;
            }
            ff1 ff1Var = new ff1(context, new rua(str13, r, replaceAll2, replaceAll3, by5Var, str6, str16, str15, sw2.h(i4)), obj3, c89Var, obj4, fi3Var, mb3Var);
            AtomicReference atomicReference = (AtomicReference) ff1Var.h;
            AtomicReference atomicReference2 = (AtomicReference) ff1Var.g;
            if (((Context) ff1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((rua) ff1Var.c).f) && (b = ff1Var.b(i2)) != null) {
                atomicReference2.set(b);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b);
                onSuccessTask = Tasks.forResult(null);
            } else {
                xta b2 = ff1Var.b(3);
                if (b2 != null) {
                    atomicReference2.set(b2);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                }
                mb3 mb3Var2 = (mb3) ff1Var.f;
                Task task2 = mb3Var2.h.getTask();
                synchronized (mb3Var2.c) {
                    task = mb3Var2.d.getTask();
                }
                onSuccessTask = nx6.c(task2, task).onSuccessTask((y43) ta7Var2.b, new ti4(ff1Var, ta7Var2, false, (byte) 29));
            }
            onSuccessTask.addOnFailureListener(executorService, new ar4((byte) 4));
            tl4 tl4Var = (tl4) yf1Var.h;
            Context context2 = (Context) yf1Var.a;
            boolean c = tr2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", tr2.c(context2, "com.crashlytics.RequireBuildId", true));
            String str20 = a2.b;
            if (!c) {
                if (Log.isLoggable(str8, 2)) {
                    Log.v(str8, "Configured not to require a build ID.", null);
                }
            } else if (TextUtils.isEmpty(str20)) {
                Log.e(str8, ".");
                Log.e(str8, ".     |  | ");
                Log.e(str8, ".     |  |");
                Log.e(str8, ".     |  |");
                Log.e(str8, ".   \\ |  | /");
                Log.e(str8, ".    \\    /");
                Log.e(str8, ".     \\  /");
                Log.e(str8, ".      \\/");
                Log.e(str8, ".");
                Log.e(str8, "The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                Log.e(str8, ".");
                Log.e(str8, ".      /\\");
                Log.e(str8, ".     /  \\");
                Log.e(str8, ".    /    \\");
                Log.e(str8, ".   / |  | \\");
                Log.e(str8, ".     |  |");
                Log.e(str8, ".     |  |");
                Log.e(str8, ".     |  |");
                Log.e(str8, ".");
                dld.b("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                return null;
            }
            String str21 = new o81().a;
            try {
                yf1Var.e = new sa7("crash_marker", tl4Var, (byte) 17);
                yf1Var.d = new sa7("initialization_marker", tl4Var, (byte) 17);
                ta7 ta7Var4 = ta7Var;
                tl4 tl4Var2 = new tl4(str21, tl4Var, ta7Var4);
                sl2 sl2Var = new sl2(tl4Var);
                us4 us4Var = new us4(new q9b[]{new ihh((byte) 25)});
                ((ma8) ((qs8) yf1Var.m).b).a(new lf8((byte) 26));
                yf1Var.f = new n33((Context) yf1Var.a, (by5) yf1Var.g, (mb3) yf1Var.b, (tl4) yf1Var.h, (sa7) yf1Var.e, a2, tl4Var2, sl2Var, tsa.d((Context) yf1Var.a, (by5) yf1Var.g, (tl4) yf1Var.h, a2, sl2Var, tl4Var2, us4Var, ff1Var, (ti4) yf1Var.c, (j33) yf1Var.k, (ta7) yf1Var.n), (q33) yf1Var.l, (ll) yf1Var.j, (j33) yf1Var.k, (ta7) yf1Var.n);
                sa7 sa7Var = (sa7) yf1Var.d;
                boolean exists = new File((File) ((tl4) sa7Var.c).c, (String) sa7Var.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((y43) ta7Var4.b).a.submit(new fm(yf1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                n33 n33Var = (n33) yf1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((y43) n33Var.e.b).a(new sz2(n33Var, str21, (byte) 5));
                x43 x43Var = new x43(new kb5(n33Var), ff1Var, defaultUncaughtExceptionHandler, n33Var.j);
                n33Var.n = x43Var;
                Thread.setDefaultUncaughtExceptionHandler(x43Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((n33) yf1Var.f).c(str21);
                }
                if (exists && (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0 || ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) != null && activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str8, 3)) {
                        Log.d(str8, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    yf1Var.b(ff1Var);
                } else {
                    if (Log.isLoggable(str8, 3)) {
                        Log.d(str8, "Successfully configured exception handler.", null);
                    }
                    ((y43) ta7Var4.b).a(new o33(yf1Var, ff1Var, (byte) 0));
                }
            } catch (Exception e6) {
                Log.e(str8, "Crashlytics was not started due to an exception during initialization", e6);
                yf1Var.f = null;
            }
            br4Var = new br4(yf1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str8, "Error retrieving app package info.", e7);
            br4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = g19.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, n, null);
            }
        }
        return br4Var;
    }

    public oq2(nl nlVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public oq2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void p() {
    }

    private final void k(View view, float f, float f2) {
    }

    private final void r(View view, float f, float f2) {
    }
}
