package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.util.SparseArray;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer;
import j$.util.DesugarCollections;
import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeoutException;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;
public final class kb5 implements ff7, ag7, uga, wn0, h3b, ja1, jyb, bud, kl1, bf7, pt2, a73, t83, m60, pt3, ev8 {
    public static volatile kb5 b;
    public static volatile kb5 d;
    public final Object a;
    public static final Object c = new Object();
    public static final gff e = new gff((byte) 3);

    public kb5(byte b2) {
        switch (b2) {
            case 1:
                this.a = new ConcurrentHashMap();
                return;
            case 2:
                dmg dmgVar = dmg.c;
                g9a g9aVar = new g9a(new fkg[]{sr5.e, e}, (byte) 26);
                Charset charset = dfg.a;
                this.a = g9aVar;
                return;
            case 25:
                this.a = new Object();
                return;
            default:
                this.a = new HashSet();
                return;
        }
    }

    public static kb5 Q0() {
        if (d == null) {
            synchronized (c) {
                if (d == null) {
                    d = new kb5((byte) 1);
                }
            }
        }
        kb5 kb5Var = d;
        g4h.h(kb5Var);
        return kb5Var;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void B(long j) {
        ((us2) this.a).presentFragment(rx1.ra(j));
    }

    @Override
    public final View B0() {
        return (oue) this.a;
    }

    @Override
    public final List C(long j) {
        if (j >= 0) {
            return (List) this.a;
        }
        return Collections.EMPTY_LIST;
    }

    @Override
    public final boolean C0(hf7 hf7Var) {
        Window.Callback callback;
        ar arVar = (ar) this.a;
        if (hf7Var == hf7Var.k() && arVar.S && (callback = arVar.f.getCallback()) != null && !arVar.d0) {
            callback.onMenuOpened(108, hf7Var);
            return true;
        }
        return true;
    }

    @Override
    public final void D() {
        ((FfmpegAudioRenderer) this.a).k0 = true;
    }

    @Override
    public final void D0(int i, int i2, CharSequence charSequence, boolean z) {
        t42 t42Var = (t42) this.a;
        if (t42Var.j0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(t42Var.j0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                p24.l(spannableStringBuilder, t42Var.j0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            t42Var.j0().setText(spannableStringBuilder);
            t42Var.j0().setSelection(i + charSequence.length());
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
    }

    @Override
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final boolean E0() {
        return true;
    }

    @Override
    public final int E1() {
        ge0 ge0Var = (ge0) this.a;
        jo0 jo0Var = ge0Var.e0;
        return ord.q1(ge0Var.f0, jo0Var.a(jo0Var.b));
    }

    @Override
    public final View F(LaunchActivity launchActivity) {
        return null;
    }

    @Override
    public final boolean F0() {
        return false;
    }

    @Override
    public final int G0() {
        ge0 ge0Var = (ge0) this.a;
        jo0 jo0Var = ge0Var.e0;
        return gr2.f(ge0Var.f0, 352321535, jo0Var.a(jo0Var.d));
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final View J() {
        return ((i24) this.a).M1;
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final float K0() {
        return -1.0f;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final void M0(long j, int i, long j2) {
        sa7 sa7Var = ((FfmpegAudioRenderer) this.a).N;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new c60(sa7Var, i, j, j2, (byte) 0));
        }
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final void N0(boolean z) {
        uk1 uk1Var = (uk1) this.a;
        if (uk1.x0(uk1Var) instanceof tk1) {
            uk1 uk1Var2 = ((tk1) uk1.y0(uk1Var)).a;
            uk1Var2.N = !uk1Var2.N;
            uk1Var2.s1();
            uk1Var2.o1(false);
        }
        uk1Var.j1(a(), false);
        uk1Var.o1(false);
    }

    @Override
    public final void O() {
        ((j83) this.a).e.invalidate();
    }

    public final float O0(kq4 kq4Var, kq4 kq4Var2) {
        int i = (int) kq4Var.b;
        int i2 = (int) kq4Var2.b;
        float V0 = V0((int) kq4Var.a, i, (int) kq4Var2.a, i2);
        float V02 = V0((int) kq4Var2.a, i2, (int) kq4Var.a, i);
        if (Float.isNaN(V0)) {
            return V02 / 7.0f;
        }
        if (Float.isNaN(V02)) {
            return V0 / 7.0f;
        }
        return (V0 + V02) / 14.0f;
    }

    public final defpackage.fl P0(float r27, float r28, int r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kb5.P0(float, float, int, int):fl");
    }

    @Override
    public final int Q() {
        return 1;
    }

    @Override
    public final int R() {
        return ((i24) this.a).N1;
    }

    public final Set R0() {
        Set unmodifiableSet;
        synchronized (((HashSet) this.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) this.a);
        }
        return unmodifiableSet;
    }

    public final void S0(long j) {
        boolean z;
        og3 og3Var = (og3) this.a;
        re4 re4Var = og3Var.o;
        if (j < 0 && j != -9223372036854775807L) {
            z = false;
        } else {
            z = true;
        }
        i4h.f(z);
        re4Var.b = j;
        g7e g7eVar = og3Var.q;
        g7eVar.getClass();
        g7eVar.e();
        g7eVar.i.d(null, 4, 0, 0).b();
    }

    @Override
    public final void T() {
        boolean z;
        us2 us2Var = (us2) this.a;
        bp0 bp0Var = us2Var.a;
        qt2 qt2Var = us2Var.w;
        if (qt2Var.n && qt2Var.l == 0) {
            z = true;
        } else {
            z = false;
        }
        bp0Var.a(z, true);
        us2Var.d.j3.O(true);
    }

    public final void T0(ff1 ff1Var, Thread thread, Throwable th) {
        n33 n33Var = (n33) this.a;
        synchronized (n33Var) {
            String str = "Handling uncaught exception \"" + th + "\" from thread " + thread.getName();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            png.a();
            try {
                try {
                    vhe.a(((y43) n33Var.e.b).b(new l33(n33Var, System.currentTimeMillis(), th, thread, ff1Var)));
                } catch (TimeoutException unused) {
                    Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
                }
            } catch (Exception e2) {
                Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e2);
            }
        }
    }

    @Override
    public final boolean U() {
        return false;
    }

    public final float U0(int i, int i2, int i3, int i4) {
        boolean z;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z2;
        kb5 kb5Var;
        int i13;
        boolean z3 = true;
        if (Math.abs(i4 - i2) > Math.abs(i3 - i)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i6 = i;
            i5 = i2;
            i8 = i3;
            i7 = i4;
        } else {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
        int abs = Math.abs(i7 - i5);
        int abs2 = Math.abs(i8 - i6);
        int i14 = 2;
        int i15 = (-abs) / 2;
        int i16 = -1;
        if (i5 < i7) {
            i9 = 1;
        } else {
            i9 = -1;
        }
        if (i6 < i8) {
            i16 = 1;
        }
        int i17 = i7 + i9;
        int i18 = i5;
        int i19 = i6;
        int i20 = 0;
        while (true) {
            if (i18 != i17) {
                if (z) {
                    i12 = i18;
                    i11 = i19;
                } else {
                    i11 = i18;
                    i12 = i19;
                }
                boolean z4 = z;
                if (i20 == z3) {
                    z2 = z3;
                    i13 = abs;
                    kb5Var = this;
                } else {
                    z2 = false;
                    kb5Var = this;
                    i13 = abs;
                }
                if (z2 == ((jm0) kb5Var.a).b(i11, i12)) {
                    if (i20 == 2) {
                        return w0h.b(i18, i19, i5, i6);
                    }
                    i20++;
                }
                i15 += abs2;
                if (i15 > 0) {
                    if (i19 == i8) {
                        i10 = 2;
                        break;
                    }
                    i19 += i16;
                    i15 -= i13;
                }
                i18 += i9;
                abs = i13;
                z = z4;
                z3 = true;
                i14 = 2;
            } else {
                i10 = i14;
                break;
            }
        }
        if (i20 == i10) {
            return w0h.b(i17, i8, i5, i6);
        }
        return Float.NaN;
    }

    @Override
    public final boolean V() {
        return false;
    }

    public final float V0(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        jm0 jm0Var = (jm0) this.a;
        float U0 = U0(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else {
            int i7 = jm0Var.a;
            if (i5 >= i7) {
                int i8 = i7 - 1;
                f = ((i7 - 1) - i) / (i5 - i);
                i5 = i8;
            } else {
                f = 1.0f;
            }
        }
        float f3 = i2;
        int i9 = (int) (f3 - ((i4 - i2) * f));
        if (i9 < 0) {
            f2 = f3 / (i2 - i9);
        } else {
            int i10 = jm0Var.b;
            if (i9 >= i10) {
                f2 = ((i10 - 1) - i2) / (i9 - i2);
                i6 = i10 - 1;
            } else {
                i6 = i9;
                f2 = 1.0f;
            }
        }
        return (U0(i, i2, (int) (((i5 - i) * f2) + i), i6) + U0) - 1.0f;
    }

    @Override
    public final Paint.FontMetricsInt W() {
        return ((t42) this.a).Q1.getEditText().getPaint().getFontMetricsInt();
    }

    public final void W0(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        if (!(serviceConnection instanceof bhh) && concurrentHashMap.containsKey(serviceConnection)) {
            try {
                try {
                    context.unbindService((ServiceConnection) concurrentHashMap.get(serviceConnection));
                } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
                }
                return;
            } finally {
                concurrentHashMap.remove(serviceConnection);
            }
        }
        try {
            context.unbindService(serviceConnection);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused2) {
        }
    }

    @Override
    public final zw8 X() {
        return null;
    }

    public final boolean X0(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((qaf.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (!(serviceConnection instanceof bhh)) {
            ServiceConnection serviceConnection2 = (ServiceConnection) concurrentHashMap.putIfAbsent(serviceConnection, serviceConnection);
            if (serviceConnection2 != null && serviceConnection != serviceConnection2) {
                Log.w("ConnectionTracker", String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction()));
            }
            try {
                boolean bindService = context.bindService(intent, serviceConnection, i);
                if (!bindService) {
                    return false;
                }
                return bindService;
            } finally {
                concurrentHashMap.remove(serviceConnection, serviceConnection);
            }
        }
        return context.bindService(intent, serviceConnection, i);
    }

    @Override
    public final void Z(yhg yhgVar) {
        sa7 sa7Var = ((FfmpegAudioRenderer) this.a).N;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new d60(sa7Var, yhgVar, (byte) 1));
        }
    }

    @Override
    public final boolean a() {
        uk1 uk1Var = (uk1) this.a;
        if (uk1.v0(uk1Var) != null) {
            return uk1.w0(uk1Var).a();
        }
        return ord.I.o();
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final void b() {
        p5f p5fVar = ((i24) this.a).l1;
        if (p5fVar != null && p5fVar.x) {
            p5fVar.a.f0();
            p5fVar.n();
            p5fVar.j0.d(true, true);
        }
    }

    @Override
    public final float b0() {
        return w50.d(9.66f, wi0.h(rv0.h0((rv0) this.a).b), 0);
    }

    @Override
    public final boolean c0() {
        return false;
    }

    @Override
    public final void clear() {
        ((x91) this.a).q0();
    }

    @Override
    public final void close() {
        ((us2) this.a).finishFragment();
    }

    @Override
    public final int d(long j) {
        if (j < 0) {
            return 0;
        }
        return -1;
    }

    @Override
    public final void d0(boolean z) {
        ((oue) this.a).setLanguagePillHidden(z);
    }

    @Override
    public final void e(hf7 hf7Var, boolean z) {
        boolean z2;
        int i;
        zq zqVar;
        ar arVar = (ar) this.a;
        hf7 k = hf7Var.k();
        int i2 = 0;
        if (k != hf7Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            hf7Var = k;
        }
        zq[] zqVarArr = arVar.Y;
        if (zqVarArr != null) {
            i = zqVarArr.length;
        } else {
            i = 0;
        }
        while (true) {
            if (i2 < i) {
                zqVar = zqVarArr[i2];
                if (zqVar != null && zqVar.h == hf7Var) {
                    break;
                }
                i2++;
            } else {
                zqVar = null;
                break;
            }
        }
        if (zqVar != null) {
            if (z2) {
                arVar.f(zqVar.a, zqVar, k);
                arVar.h(zqVar, true);
                return;
            }
            arVar.h(zqVar, z);
        }
    }

    @Override
    public final void e0() {
        i24 i24Var = (i24) this.a;
        i24Var.L1 = null;
        i24Var.A0();
    }

    @Override
    public final void f(q91 q91Var, aa1 aa1Var, boolean z) {
        HashSet hashSet;
        int i;
        x91 x91Var = (x91) this.a;
        if (q91Var != null) {
            if (x91Var.h0.j.size() <= 0 && !z) {
                if (x91Var.K > 0 && x91Var.getParentActivity() != null) {
                    q91Var.getClass();
                    ba1 ba1Var = new ba1(true);
                    SparseArray sparseArray = q91Var.d;
                    Object obj = sparseArray.get(0);
                    ArrayList arrayList = ba1Var.d;
                    if (obj != null) {
                        arrayList.addAll(((r91) sparseArray.get(0)).b);
                    }
                    if (sparseArray.get(1) != null) {
                        arrayList.addAll(((r91) sparseArray.get(1)).b);
                    }
                    Object obj2 = sparseArray.get(2);
                    ArrayList arrayList2 = ba1Var.e;
                    if (obj2 != null) {
                        arrayList2.addAll(((r91) sparseArray.get(2)).b);
                    }
                    Object obj3 = sparseArray.get(3);
                    ArrayList arrayList3 = ba1Var.f;
                    if (obj3 != null) {
                        arrayList3.addAll(((r91) sparseArray.get(3)).b);
                    }
                    Object obj4 = sparseArray.get(4);
                    ArrayList arrayList4 = ba1Var.g;
                    if (obj4 != null) {
                        arrayList4.addAll(((r91) sparseArray.get(4)).b);
                    }
                    int i2 = 0;
                    while (true) {
                        int size = arrayList.size();
                        hashSet = ba1Var.j;
                        if (i2 >= size) {
                            break;
                        }
                        hashSet.add((aa1) arrayList.get(i2));
                        if (((aa1) arrayList.get(i2)).d == 0) {
                            ba1Var.r += ((aa1) arrayList.get(i2)).c;
                            i = i2;
                        } else {
                            i = i2;
                            ba1Var.s += ((aa1) arrayList.get(i)).c;
                        }
                        i2 = i + 1;
                    }
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        hashSet.add((aa1) arrayList2.get(i3));
                        ba1Var.t += ((aa1) arrayList2.get(i3)).c;
                    }
                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                        hashSet.add((aa1) arrayList3.get(i4));
                        ba1Var.u += ((aa1) arrayList3.get(i4)).c;
                    }
                    for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                        hashSet.add((aa1) arrayList4.get(i5));
                        ba1Var.v += ((aa1) arrayList4.get(i5)).c;
                    }
                    ba1Var.m = true;
                    ba1Var.n = true;
                    ba1Var.o = true;
                    ba1Var.p = true;
                    ba1Var.q = true;
                    Collections.sort(arrayList, new wa((byte) 14));
                    Collections.sort(arrayList2, new wa((byte) 14));
                    Collections.sort(arrayList3, new wa((byte) 14));
                    Collections.sort(arrayList4, new wa((byte) 14));
                    Collections.sort(ba1Var.h, new wa((byte) 14));
                    kl3 kl3Var = new kl3(x91Var, q91Var, ba1Var, new sa7(x91Var, q91Var, false, (byte) 11));
                    x91Var.d0 = kl3Var;
                    x91Var.showDialog(kl3Var);
                    return;
                }
                return;
            }
            ba1 ba1Var2 = x91Var.h0;
            HashSet hashSet2 = ba1Var2.j;
            HashSet hashSet3 = ba1Var2.l;
            long j = q91Var.a;
            SparseArray sparseArray2 = q91Var.d;
            if (!hashSet3.contains(Long.valueOf(j))) {
                for (int i6 = 0; i6 < sparseArray2.size(); i6++) {
                    ArrayList arrayList5 = ((r91) sparseArray2.valueAt(i6)).b;
                    int size2 = arrayList5.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj5 = arrayList5.get(i7);
                        i7++;
                        aa1 aa1Var2 = (aa1) obj5;
                        if (hashSet2.add(aa1Var2)) {
                            ba1Var2.k += aa1Var2.c;
                        }
                    }
                }
            } else {
                for (int i8 = 0; i8 < sparseArray2.size(); i8++) {
                    ArrayList arrayList6 = ((r91) sparseArray2.valueAt(i8)).b;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj6 = arrayList6.get(i9);
                        i9++;
                        aa1 aa1Var3 = (aa1) obj6;
                        if (hashSet2.remove(aa1Var3)) {
                            ba1Var2.k -= aa1Var3.c;
                        }
                    }
                }
            }
            ba1Var2.c();
            x91Var.Q.e();
            x91Var.F0();
        } else if (aa1Var != null) {
            x91Var.h0.i(aa1Var);
            x91Var.Q.e();
            x91Var.F0();
        }
    }

    @Override
    public final int f0() {
        return rv0.i0((rv0) this.a).d;
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final void g0(RectF rectF) {
        rectF.set(((oue) this.a).W);
    }

    @Override
    public final CharSequence getContentDescription() {
        zy zyVar = (zy) this.a;
        byte b2 = zyVar.b;
        return String.valueOf(Math.round((zyVar.a.getProgress() * (zyVar.c - b2)) + b2));
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final void h(int i) {
        sa7 sa7Var = ((FfmpegAudioRenderer) this.a).N;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new bf(sa7Var, i, (byte) 5));
        }
    }

    @Override
    public final int h0() {
        zy zyVar = (zy) this.a;
        return zyVar.c - zyVar.b;
    }

    @Override
    public final long j() {
        return 0L;
    }

    @Override
    public final void k(boolean z) {
        sa7 sa7Var = ((FfmpegAudioRenderer) this.a).N;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new lfe((byte) 3, sa7Var, z));
        }
    }

    @Override
    public final void k0() {
        ((FfmpegAudioRenderer) this.a).u();
    }

    @Override
    public final int l() {
        ge0 ge0Var = (ge0) this.a;
        jo0 jo0Var = ge0Var.e0;
        return ord.q1(ge0Var.f0, jo0Var.a(jo0Var.e));
    }

    @Override
    public final void l0() {
        x91 x91Var = (x91) this.a;
        ba1 ba1Var = x91Var.h0;
        if (ba1Var != null && ba1Var.j.size() > 0) {
            x91Var.h0.d();
            i91 i91Var = x91Var.Q;
            if (i91Var != null) {
                i91Var.f(false);
                x91Var.Q.e();
            }
        }
    }

    @Override
    public final int m0() {
        ge0 ge0Var = (ge0) this.a;
        jo0 jo0Var = ge0Var.e0;
        return gr2.f(ge0Var.f0, 553648127, jo0Var.a(jo0Var.c));
    }

    @Override
    public final void n(long j) {
        FfmpegAudioRenderer ffmpegAudioRenderer = (FfmpegAudioRenderer) this.a;
        ffmpegAudioRenderer.l0 = true;
        sa7 sa7Var = ffmpegAudioRenderer.N;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new hv(sa7Var, j, (byte) 2));
        }
    }

    @Override
    public final void n0(Exception exc) {
        rmf.e("DecoderAudioRenderer", "Audio sink error", exc);
        sa7 sa7Var = ((FfmpegAudioRenderer) this.a).N;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new a60(sa7Var, exc, (byte) 1));
        }
    }

    @Override
    public final void o(boolean z, float f) {
        byte b2;
        zy zyVar = (zy) this.a;
        int round = Math.round(((zyVar.c - b2) * f) + zyVar.b);
        if (round != pxa.V0) {
            pxa.V0 = round;
            SharedPreferences.Editor edit = kq7.g1().edit();
            edit.putInt("iv_font_size", pxa.V0);
            edit.commit();
            zyVar.f.y0[0].getAdapter().H.clear();
            o oVar = zyVar.f;
            for (int i = 0; i < 2; i++) {
                oVar.y0[i].c.f();
                bz bzVar = oVar.y0[i].c;
                ArrayList arrayList = bzVar.d;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i2);
                    if (pageBlock != null) {
                        pageBlock.cachedWidth = 0;
                        pageBlock.cachedHeight = 0;
                    }
                }
                Utilities.e.a(bzVar.P);
                Utilities.e.c(bzVar.P, 100L);
            }
            zyVar.invalidate();
        }
    }

    @Override
    public final void o0() {
        ((FfmpegAudioRenderer) this.a).e0 = true;
    }

    @Override
    public final float o1() {
        return 0.0f;
    }

    @Override
    public final void onResult(Object obj) {
        v53 v53Var = (v53) obj;
        v53Var.getClass();
        td1 td1Var = (td1) this.a;
        if (td1Var.r() instanceof l28) {
            td1Var.resumeWith(v53Var);
        }
    }

    @Override
    public final int p() {
        return 0;
    }

    @Override
    public final void p0() {
        ((i24) this.a).B0();
    }

    @Override
    public final int p1() {
        return 0;
    }

    @Override
    public final int q0() {
        return ((i24) this.a).O1;
    }

    @Override
    public final void r(boolean z) {
        bp0 bp0Var = ((rv0) this.a).s;
        if (bp0Var != null) {
            bp0Var.a(z, true);
        }
    }

    @Override
    public final void r0(yhg yhgVar) {
        sa7 sa7Var = ((FfmpegAudioRenderer) this.a).N;
        Handler handler = (Handler) sa7Var.b;
        if (handler != null) {
            handler.post(new d60(sa7Var, yhgVar, (byte) 0));
        }
    }

    @Override
    public final boolean s(hf7 hf7Var, MenuItem menuItem) {
        h9 h9Var = ((ActionMenuView) this.a).T;
        if (h9Var != null) {
            Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((c89) h9Var).b).d0.c).iterator();
            while (it.hasNext()) {
                if (((uy4) it.next()).a.p()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override
    public final g6a s0() {
        return null;
    }

    @Override
    public final boolean t() {
        return false;
    }

    @Override
    public final float t0() {
        return 0.0f;
    }

    @Override
    public final long u(int i) {
        boolean z;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        i4h.f(z);
        return 0L;
    }

    @Override
    public final void u0(hf7 hf7Var) {
        g9a g9aVar = ((ActionMenuView) this.a).O;
        if (g9aVar != null) {
            g9aVar.u0(hf7Var);
        }
    }

    @Override
    public final void v(Object obj) {
        n53 n53Var = (n53) obj;
        n53Var.getClass();
        td1 td1Var = (td1) this.a;
        if (td1Var.r() instanceof l28) {
            td1Var.resumeWith(new ov9(n53Var));
        }
    }

    @Override
    public final boolean y() {
        i24 i24Var = (i24) this.a;
        if (i24Var.M1 == i24Var.k1 && i24Var.w1 && "inapp".equals(kq7.w1(i24Var.a).r4.Z0.f)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean y0() {
        return false;
    }

    @Override
    public final boolean z(boolean z, float f, dha dhaVar) {
        return false;
    }

    @Override
    public final int z0() {
        return 0;
    }

    @Override
    public final void A0() {
    }

    @Override
    public final void I0() {
    }

    @Override
    public final void K() {
    }

    @Override
    public final void P() {
    }

    @Override
    public final void dismiss() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void G(View view) {
    }

    @Override
    public final void H0(int i) {
    }

    @Override
    public final void I(View view) {
    }

    @Override
    public final void L0(String str) {
    }

    @Override
    public final void M(iv8 iv8Var) {
    }

    @Override
    public final void S(float f) {
    }

    @Override
    public final void Y(boolean z) {
    }

    @Override
    public final void c(long j) {
    }

    @Override
    public final void i0(View view) {
    }

    @Override
    public final void m(View view) {
    }

    @Override
    public final void v0(boolean z) {
    }

    @Override
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
    }

    @Override
    public final void w0(int i, ArrayList arrayList) {
    }

    public kb5(Object obj) {
        this.a = obj;
    }

    @Override
    public final void j0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override
    public final void w(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    @Override
    public final void x0(Canvas canvas, int i, int i2) {
    }
}
