package defpackage;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.View;
import android.view.Window;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class g4a implements bl, ag7, gy0, uga, w68, h3b, rs7, kf7, xca, aw1, mo8, kl1, wh5, ag4, nda, t83, sn6 {
    public static g4a c;
    public static final h4a d = new h4a(0, 0, 0, false, false);
    public static final Object e = new Object();
    public static volatile g4a f;
    public final byte a;
    public Object b;

    public g4a(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.b = new CopyOnWriteArrayList();
                return;
            case 12:
                this.b = new LongSparseArray();
                return;
            case 28:
                this.b = new zl8(e45.l, (byte) 12);
                return;
            default:
                this.b = new sa7[il.values().length];
                return;
        }
    }

    public static synchronized g4a C() {
        g4a g4aVar;
        synchronized (g4a.class) {
            g4aVar = c;
            if (g4aVar == null) {
                g4aVar = new g4a((byte) 0, false);
                c = g4aVar;
            }
        }
        return g4aVar;
    }

    public static g4a M(Context context) {
        g4a g4aVar;
        synchronized (e) {
            if (f == null) {
                Context applicationContext = context.getApplicationContext();
                g4a g4aVar2 = new g4a((byte) 1, false);
                us4 us4Var = new us4((byte) 11);
                us4Var.b = applicationContext;
                us4Var.c = applicationContext.getContentResolver();
                g4aVar2.b = us4Var;
                f = g4aVar2;
            }
            g4aVar = f;
        }
        return g4aVar;
    }

    @Override
    public final void A() {
        ((ChatAttachAlertPhotoLayout) this.b).T.P0(true);
    }

    public final LongSparseArray B(long j, long j2) {
        LongSparseArray longSparseArray = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray == null) {
            return null;
        }
        return (LongSparseArray) longSparseArray.get(j2);
    }

    @Override
    public final View B0() {
        return (oue) this.b;
    }

    @Override
    public final boolean C0(hf7 hf7Var) {
        switch (this.a) {
            case 3:
                e9 e9Var = (e9) this.b;
                if (hf7Var != e9Var.c) {
                    lf7 lf7Var = ((byb) hf7Var).A;
                    ag7 ag7Var = e9Var.e;
                    if (ag7Var != null) {
                        return ag7Var.C0(hf7Var);
                    }
                }
                return false;
            default:
                Window.Callback callback = ((ar) this.b).f.getCallback();
                if (callback != null) {
                    callback.onMenuOpened(108, hf7Var);
                    return true;
                }
                return true;
        }
    }

    @Override
    public final void D(int i, int i2, boolean z) {
        switch (this.a) {
            case 2:
                a1 a1Var = (a1) this.b;
                a1Var.i1(i, i2, z);
                a1Var.dismiss();
                return;
            default:
                an.i3(new bf(this, i, (byte) 7), 50L);
                return;
        }
    }

    @Override
    public final int E(Object obj) {
        if (obj instanceof o25) {
            l25 l25Var = ((ChatAttachAlertPhotoLayout) this.b).o1;
            if (l25Var != null) {
                o25 o25Var = (o25) obj;
                o25[] o25VarArr = l25Var.e;
                for (int i = 0; i < o25VarArr.length; i++) {
                    o25 o25Var2 = o25VarArr[i];
                    if (o25Var2 == o25Var || o25Var2.d(o25Var)) {
                        return ChatAttachAlertPhotoLayout.U1.size() + i;
                    }
                }
                return Integer.MIN_VALUE;
            }
            return Integer.MIN_VALUE;
        }
        int indexOf = ChatAttachAlertPhotoLayout.U1.indexOf(obj);
        if (indexOf >= 0) {
            return indexOf;
        }
        return Integer.MIN_VALUE;
    }

    @Override
    public final fv6 F() {
        return null;
    }

    @Override
    public final void G(zh5 zh5Var) {
        int i;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        p42 p42Var = chatAttachAlertPhotoLayout.f1;
        g92 g92Var = chatAttachAlertPhotoLayout.V;
        g92Var.b();
        boolean z = g92Var.e;
        boolean z2 = false;
        if (z && chatAttachAlertPhotoLayout.j1) {
            i = an.M(56.0f);
        } else {
            i = 0;
        }
        boolean z3 = chatAttachAlertPhotoLayout.E1;
        int max = Math.max(0, g92Var.s - g92Var.r);
        if (z && !chatAttachAlertPhotoLayout.j1) {
            z2 = true;
        }
        int paddingBottom = chatAttachAlertPhotoLayout.T.getPaddingBottom();
        zh5Var.j = z2;
        zh5Var.k = z3;
        zh5Var.l = max;
        zh5Var.m = i;
        zh5Var.n = paddingBottom;
        int i2 = zh5Var.a;
        while (i2 <= zh5Var.b) {
            p42Var.b(chatAttachAlertPhotoLayout.g1, an.M(2.0f), i2, chatAttachAlertPhotoLayout.t0(i2));
            int i3 = p42Var.c;
            int i4 = p42Var.b;
            int i5 = p42Var.d;
            int i6 = p42Var.a;
            int i7 = i2;
            zh5Var.p(i7, i3, i3, i4, i5, xr1.i(i6, 1, i4, i3 * i6), chatAttachAlertPhotoLayout.y0(i2, i3, chatAttachAlertPhotoLayout.h1));
            i2 = i7 + 1;
        }
    }

    @Override
    public final fv6 H() {
        return null;
    }

    @Override
    public final float I() {
        int topScrollOffset;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
        return topScrollOffset + chatAttachAlertPhotoLayout.d1.c.m;
    }

    @Override
    public final boolean J(int i) {
        return true;
    }

    @Override
    public final int K() {
        return ((ChatAttachAlertPhotoLayout) this.b).a1;
    }

    @Override
    public final void N(int i, boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        t42 t42Var = chatAttachAlertPhotoLayout.d;
        g92 g92Var = chatAttachAlertPhotoLayout.V;
        q82 q82Var = chatAttachAlertPhotoLayout.T;
        if (z) {
            int i2 = i - chatAttachAlertPhotoLayout.c1;
            SharedPreferences.Editor edit = kq7.g1().edit();
            if (i2 == 0) {
                edit.remove("attachGridColumnsChange");
            } else {
                edit.putInt("attachGridColumnsChange", i2);
            }
            edit.apply();
        }
        int childCount = q82Var.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = q82Var.getChildAt(i3);
            if ((childAt instanceof uo8) && (childAt.getTag() instanceof Integer)) {
                g92Var.L((uo8) childAt, ((Integer) childAt.getTag()).intValue());
            }
        }
        if (g92Var.b() > 30 && t42Var.V0) {
            chatAttachAlertPhotoLayout.g0(1.0f);
        }
        chatAttachAlertPhotoLayout.W0();
        chatAttachAlertPhotoLayout.m0();
        t42Var.q1(chatAttachAlertPhotoLayout, 0);
        chatAttachAlertPhotoLayout.i0();
        q82Var.invalidate();
        chatAttachAlertPhotoLayout.o();
        chatAttachAlertPhotoLayout.T0();
    }

    @Override
    public final void O() {
        ((e83) this.b).d.invalidate();
    }

    @Override
    public final void P(int i, float f2, float f3, bg4 bg4Var) {
        ((nc2) this.b).r0(f2);
    }

    public final boolean Q(tb7 tb7Var) {
        us4 us4Var = (us4) this.b;
        wb7 wb7Var = tb7Var.a;
        us4Var.getClass();
        int i = wb7Var.c;
        String str = wb7Var.a;
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 != 23 || !str.equals("android.media.session.MediaController")) {
                ApplicationInfo applicationInfo = ((Context) us4Var.b).getPackageManager().getApplicationInfo(str, 0);
                if (applicationInfo != null) {
                    if (i2 < 28) {
                        i = applicationInfo.uid;
                    }
                    if (i != 1000 && i != Process.myUid() && !us4Var.W(wb7Var, "android.permission.STATUS_BAR_SERVICE") && !us4Var.W(wb7Var, "android.permission.MEDIA_CONTENT_CONTROL")) {
                        String string = Settings.Secure.getString((ContentResolver) us4Var.c, "enabled_notification_listeners");
                        if (string != null) {
                            for (String str2 : string.split(":")) {
                                ComponentName unflattenFromString = ComponentName.unflattenFromString(str2);
                                if (unflattenFromString != null && unflattenFromString.getPackageName().equals(str)) {
                                    return true;
                                }
                            }
                        }
                    } else {
                        return true;
                    }
                }
                return false;
            }
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            rmf.b("MediaSessionManager", "Package " + str + " doesn't exist");
            return false;
        }
    }

    public final void R(long j, long j2, long j3, Object obj) {
        LongSparseArray longSparseArray = (LongSparseArray) this.b;
        LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray.get(j);
        if (longSparseArray2 == null) {
            longSparseArray2 = new LongSparseArray();
            longSparseArray.put(j, longSparseArray2);
        }
        LongSparseArray longSparseArray3 = (LongSparseArray) longSparseArray2.get(j2);
        if (longSparseArray3 == null) {
            longSparseArray3 = new LongSparseArray();
            longSparseArray2.put(j2, longSparseArray3);
        }
        longSparseArray3.get(j3);
        longSparseArray3.put(j3, obj);
    }

    public final Object S(long j, long j2, long j3) {
        LongSparseArray longSparseArray;
        LongSparseArray longSparseArray2 = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray2 == null || (longSparseArray = (LongSparseArray) longSparseArray2.get(j2)) == null) {
            return null;
        }
        Object obj = longSparseArray.get(j3);
        longSparseArray.remove(j3);
        return obj;
    }

    public final void T(int i, Object obj, bca bcaVar) {
        gp2 gp2Var = (gp2) this.b;
        gp2Var.A(i, 3);
        bcaVar.g((p3) obj, gp2Var.a);
        gp2Var.A(i, 4);
    }

    @Override
    public final void V0(Object obj) {
        tl0 tl0Var = (tl0) this.b;
        if (((Boolean) obj).booleanValue()) {
            if (tl0Var.S()) {
                tl0Var.X(tl0Var.q(2131689614));
            }
            em0 em0Var = tl0Var.p0;
            if (!em0Var.l) {
                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
            } else {
                Executor executor = em0Var.b;
                if (executor == null) {
                    executor = new rl0((byte) 1);
                }
                executor.execute(new kl0(tl0Var, (byte) 0));
            }
            em0 em0Var2 = tl0Var.p0;
            lx7 lx7Var = em0Var2.s;
            if (lx7Var == null) {
                lx7Var = new lx7();
                em0Var2.s = lx7Var;
            }
            em0.f(lx7Var, Boolean.FALSE);
        }
    }

    @Override
    public final void b() {
        fb3 fb3Var = (fb3) this.b;
        fb3Var.F.b();
        IOException iOException = fb3Var.H;
        if (iOException == null) {
            return;
        }
        throw iOException;
    }

    @Override
    public final float b0() {
        return w50.d(9.66f, wi0.h(((x91) this.b).T), 0);
    }

    @Override
    public final int c(View view) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        return ((ChatAttachAlertPhotoLayout) this.b).b1(view);
    }

    @Override
    public final void d(int i, boolean z) {
        rj1 rj1Var = ((pj1) this.b).f;
        rj1Var.H = i;
        rj1Var.d(true);
    }

    @Override
    public final void d0(boolean z) {
        ((oue) this.b).setEditPillHidden(z);
    }

    @Override
    public final void e(hf7 hf7Var, boolean z) {
        switch (this.a) {
            case 3:
                if (hf7Var instanceof byb) {
                    ((byb) hf7Var).z.k().c(false);
                }
                ag7 ag7Var = ((e9) this.b).e;
                if (ag7Var != null) {
                    ag7Var.e(hf7Var, z);
                    return;
                }
                return;
            default:
                ((ar) this.b).g(hf7Var);
                return;
        }
    }

    @Override
    public final void e0(float f2, int i) {
        nc2 nc2Var = (nc2) this.b;
        nc2Var.c.setLayerType(0, null);
        if (f2 == 0.0f && !nc2Var.S) {
            nc2Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                nc2Var.I.setFocusableInTouchMode(false);
            }
        }
        e38.e().k(e38.m1, 512);
    }

    @Override
    public final int f0() {
        return ((x91) this.b).U;
    }

    @Override
    public final boolean g() {
        int topScrollOffset;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        pp9 N = chatAttachAlertPhotoLayout.T.N(0);
        if (N != null) {
            int top = N.a.getTop();
            topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
            if (top > topScrollOffset) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void g0(RectF rectF) {
        ((oue) this.b).l(rectF);
    }

    @Override
    public final CharSequence getContentDescription() {
        y40 y40Var = (y40) this.b;
        return qo6.a0("AccDescrPlayerDuration", null, 2131754801, qo6.G(y40Var.v2 / 60, "Minutes", new Object[0]) + ' ' + qo6.G(y40Var.v2 % 60, "Seconds", new Object[0]), qo6.G(y40Var.w2 / 60, "Minutes", new Object[0]) + ' ' + qo6.G(y40Var.w2 % 60, "Seconds", new Object[0]));
    }

    @Override
    public final int h0() {
        return 0;
    }

    @Override
    public final Object i(int i) {
        if (i >= 0) {
            ArrayList arrayList = ChatAttachAlertPhotoLayout.U1;
            int size = arrayList.size();
            if (i < size) {
                return arrayList.get(i);
            }
            int i2 = i - size;
            l25 l25Var = ((ChatAttachAlertPhotoLayout) this.b).o1;
            if (l25Var != null) {
                o25[] o25VarArr = l25Var.e;
                if (i2 < o25VarArr.length) {
                    return o25VarArr[i2];
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void j(hf7 hf7Var, lf7 lf7Var) {
        ((eg1) this.b).f.removeCallbacksAndMessages(hf7Var);
    }

    @Override
    public final void k(int i) {
        an.h3(new xc2(this, (byte) 7));
    }

    @Override
    public final void m(String str) {
        ((rx1) ((wp0) this.b).c).Da(str, false);
    }

    @Override
    public final void o(boolean z, float f2) {
        if (z) {
            MediaController.x().f0(MediaController.x().y0, f2);
        }
        vh7 vh7Var = MediaController.x().y0;
        if (vh7Var != null && vh7Var.U3()) {
            ((y40) this.b).S0(vh7Var, false);
        }
    }

    @Override
    public final void p(boolean z) {
        ib1 ib1Var = (ib1) this.b;
        ib1Var.finishFragment();
        if (ib1.p0(ib1Var) != null && ib1.q0(ib1Var).getFragmentStack().size() >= 2) {
            e eVar = (e) ib1.s0(ib1Var).getFragmentStack().get(ib1.r0(ib1Var).getFragmentStack().size() - 2);
            if (eVar instanceof rx1) {
                ((rx1) eVar).q6(ib1Var.T, ib1Var.U + 86400, z);
                return;
            }
            return;
        }
        rx1 rx1Var = ib1Var.R;
        if (rx1Var != null) {
            rx1Var.q6(ib1Var.T, ib1Var.U + 86400, z);
        }
    }

    @Override
    public final boolean p1(int i, View view) {
        return false;
    }

    @Override
    public final void q() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ((ChatAttachAlertPhotoLayout) this.b).T0();
    }

    @Override
    public final void r(boolean z) {
        bp0 bp0Var = ((x91) this.b).X;
        if (bp0Var != null && bp0Var.f != z) {
            bp0Var.a(z, true);
        }
    }

    @Override
    public final void s() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        chatAttachAlertPhotoLayout.W0();
        chatAttachAlertPhotoLayout.o();
    }

    @Override
    public final void t(hf7 hf7Var, lf7 lf7Var) {
        eg1 eg1Var = (eg1) this.b;
        Handler handler = eg1Var.f;
        dg1 dg1Var = null;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = eg1Var.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                if (hf7Var == ((dg1) arrayList.get(i)).b) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        if (i2 < arrayList.size()) {
            dg1Var = (dg1) arrayList.get(i2);
        }
        handler.postAtTime(new cg1(this, dg1Var, lf7Var, hf7Var), hf7Var, SystemClock.uptimeMillis() + 200);
    }

    public final void u(am0 am0Var, zl0 zl0Var) {
        cz4 cz4Var = (cz4) this.b;
        if (cz4Var == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
        } else if (cz4Var.P()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
        } else {
            cz4 cz4Var2 = (cz4) this.b;
            tl0 tl0Var = (tl0) cz4Var2.D("androidx.biometric.BiometricFragment");
            if (tl0Var == null) {
                tl0Var = new tl0();
                cg0 cg0Var = new cg0(cz4Var2);
                cg0Var.f(0, tl0Var, "androidx.biometric.BiometricFragment");
                cg0Var.e(true, true);
                cz4Var2.A(true);
                cz4Var2.E();
            }
            by4 k = tl0Var.k();
            if (k == null) {
                Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
                return;
            }
            tl0Var.p0.d = am0Var;
            int a = b0g.a(am0Var, zl0Var);
            if (Build.VERSION.SDK_INT < 30 && a == 15 && zl0Var == null) {
                tl0Var.p0.e = cpg.a();
            } else {
                tl0Var.p0.e = zl0Var;
            }
            boolean R = tl0Var.R();
            em0 em0Var = tl0Var.p0;
            if (R) {
                em0Var.i = tl0Var.q(2131689577);
            } else {
                em0Var.i = null;
            }
            if (tl0Var.R() && new xl0(new wl0(k, (byte) 0)).a(255) != 0) {
                tl0Var.p0.l = true;
                tl0Var.T();
            } else if (tl0Var.p0.n) {
                tl0Var.o0.postDelayed(new sl0(tl0Var), 600L);
            } else {
                tl0Var.Y();
            }
        }
    }

    @Override
    public final void v(float f2, float f3, int i, int i2) {
        int i3;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        g92 g92Var = chatAttachAlertPhotoLayout.V;
        g92Var.b();
        int i4 = chatAttachAlertPhotoLayout.a1;
        boolean z = g92Var.f;
        chatAttachAlertPhotoLayout.a1 = i;
        g92Var.b();
        boolean z2 = g92Var.f;
        p42 p42Var = chatAttachAlertPhotoLayout.b1;
        p42Var.b(chatAttachAlertPhotoLayout.g1, an.M(2.0f), i, chatAttachAlertPhotoLayout.t0(i));
        chatAttachAlertPhotoLayout.Z0 = p42Var.c;
        p52 p52Var = chatAttachAlertPhotoLayout.U;
        p52Var.x1(i);
        int i5 = p42Var.d;
        int i6 = p42Var.e;
        q82 q82Var = chatAttachAlertPhotoLayout.T;
        if (q82Var.getPaddingLeft() != i5 || q82Var.getPaddingRight() != i6) {
            q82Var.setPadding(i5, q82Var.getPaddingTop(), i6, q82Var.getPaddingBottom());
        }
        if (i4 != i) {
            if (z) {
                if (z2) {
                    g92Var.j(i4, i);
                } else {
                    g92Var.s(i4);
                }
            } else if (z2) {
                g92Var.i(i);
            }
        }
        int y0 = chatAttachAlertPhotoLayout.y0(i, chatAttachAlertPhotoLayout.Z0, chatAttachAlertPhotoLayout.h1);
        if (y0 != chatAttachAlertPhotoLayout.b0) {
            chatAttachAlertPhotoLayout.b0 = y0;
            g92Var.g(g92Var.b() - 1);
        }
        boolean z3 = g92Var.e;
        if (i2 >= 0) {
            i3 = (z3 ? 1 : 0) + (chatAttachAlertPhotoLayout.E1 ? 1 : 0) + i2;
        } else if (i2 <= -3) {
            i3 = (z3 ? 1 : 0) + ((-3) - i2);
        } else {
            f3 = f2 - chatAttachAlertPhotoLayout.d1.c.m;
            i3 = 0;
        }
        if (i3 > 0 && z2 && i3 >= i) {
            i3++;
        }
        p52Var.g1(i3, Math.round(f3) - q82Var.getPaddingTop());
    }

    @Override
    public final boolean w(float f2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        q82 q82Var = chatAttachAlertPhotoLayout.T;
        if (chatAttachAlertPhotoLayout.K0 && !chatAttachAlertPhotoLayout.k1 && chatAttachAlertPhotoLayout.o1 != null && chatAttachAlertPhotoLayout.g1 > 0 && !chatAttachAlertPhotoLayout.q0 && !chatAttachAlertPhotoLayout.s0 && !chatAttachAlertPhotoLayout.f0) {
            t42 t42Var = chatAttachAlertPhotoLayout.d;
            if (!t42Var.Q && t42Var.K1 == chatAttachAlertPhotoLayout && t42Var.L1 == null && q82Var.getTranslationY() == 0.0f && !q82Var.getFastScroll().n && !q82Var.getFastScroll().p0 && !PhotoViewer.s0().W0()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void x0() {
        try {
            Intent intent = new Intent();
            intent.setType("video/*");
            intent.setAction("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.sizeLimit", 2097152000L);
            Intent intent2 = new Intent("android.intent.action.PICK");
            intent2.setType("image/*");
            Intent createChooser = Intent.createChooser(intent2, null);
            createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent});
            ((rx1) this.b).startActivityForResult(createChooser, 1);
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
    }

    public final defpackage.we3 y(defpackage.mq4 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g4a.y(mq4):we3");
    }

    @Override
    public final void z() {
        int i;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        q82 q82Var = chatAttachAlertPhotoLayout.T;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        t42 t42Var = chatAttachAlertPhotoLayout.d;
        if (!t42Var.m() && !t42Var.o()) {
            i = 3;
        } else {
            i = 4;
        }
        chatAttachAlertPhotoLayout.c1 = i;
        vn9 fastScroll = q82Var.getFastScroll();
        if (fastScroll.getAlpha() > 0.0f) {
            chatAttachAlertPhotoLayout.g0(0.0f);
            chatAttachAlertPhotoLayout.J1.addListener(new v5(this, fastScroll, (byte) 16));
        } else {
            fastScroll.setIsVisible(false);
        }
        chatAttachAlertPhotoLayout.h0();
        int childCount = q82Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = q82Var.getChildAt(i2);
            if (childAt instanceof uo8) {
                childAt.setClipToOutline(false);
            }
        }
        q82Var.invalidate();
        chatAttachAlertPhotoLayout.o();
    }

    @Override
    public final void A0() {
    }

    @Override
    public final void f() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void L(ArrayList arrayList) {
    }

    @Override
    public final void Y(boolean z) {
    }

    @Override
    public final void a(float f2) {
    }

    @Override
    public final void h(ArrayList arrayList) {
    }

    @Override
    public final void n(int i) {
    }

    @Override
    public final void v0(boolean z) {
    }

    @Override
    public final void l(boolean z, boolean z2) {
    }

    public g4a(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public g4a(gp2 gp2Var) {
        this.a = (byte) 25;
        Charset charset = d46.a;
        this.b = gp2Var;
        gp2Var.a = this;
    }

    public g4a(byte b, boolean z) {
        this.a = b;
    }

    public g4a(LaunchActivity launchActivity, Executor executor, v0g v0gVar) {
        this.a = (byte) 11;
        if (launchActivity == null) {
            po6.j("FragmentActivity must not be null.");
            throw null;
        } else if (executor != null) {
            cz4 t = launchActivity.t();
            em0 em0Var = (em0) new qs8(launchActivity).V0(em0.class);
            this.b = t;
            em0Var.b = executor;
            em0Var.c = v0gVar;
        } else {
            po6.j("Executor must not be null.");
            throw null;
        }
    }
}
