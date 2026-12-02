package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.util.SparseArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.o;
public final class uu2 implements b67, w67, e4a, va6, kqa, j81, fwb, mj1, w57, ta4, b1a, z53, re6, l0a, v2a, rk2, aw7 {
    public static volatile uu2 c;
    public Object a;
    public static final Object b = new Object();
    public static final xmd d = new xmd((byte) 2);

    public uu2(byte b2) {
        switch (b2) {
            case 1:
                rle rleVar = rle.c;
                hxd hxdVar = new hxd(new tje[]{kqf.h, d});
                Charset charset = qee.a;
                this.a = hxdVar;
                return;
            case 21:
                this.a = new v59(ux4.l, (byte) 2);
                return;
            default:
                this.a = new ConcurrentHashMap();
                return;
        }
    }

    public static uu2 H() {
        if (c == null) {
            synchronized (b) {
                if (c == null) {
                    c = new uu2((byte) 0);
                }
            }
        }
        uu2 uu2Var = c;
        v2f.h(uu2Var);
        return uu2Var;
    }

    public static float[] J(ArrayList arrayList) {
        float f;
        int i;
        int i2;
        float f2;
        double d2;
        double d3;
        double[] dArr;
        ArrayList arrayList2;
        float f3;
        float f4;
        int i3;
        float f5;
        int size = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            f = 255.0f;
            if (i5 >= size) {
                break;
            }
            PointF pointF = (PointF) arrayList.get(i5);
            pointF.x *= 255.0f;
            pointF.y *= 255.0f;
            i5++;
        }
        int size2 = arrayList.size();
        int i6 = 1;
        double d4 = 1.0d;
        if (size2 > 0 && size2 != 1) {
            char c2 = 2;
            double[][] dArr2 = (double[][]) Array.newInstance(Double.TYPE, size2, 3);
            double[] dArr3 = new double[size2];
            double[] dArr4 = dArr2[0];
            dArr4[1] = 1.0d;
            double d5 = 0.0d;
            dArr4[0] = 0.0d;
            dArr4[2] = 0.0d;
            int i7 = 1;
            while (true) {
                i3 = size2 - 1;
                if (i7 >= i3) {
                    break;
                }
                PointF pointF2 = (PointF) arrayList.get(i7 - 1);
                PointF pointF3 = (PointF) arrayList.get(i7);
                int i8 = i7 + 1;
                double d6 = d4;
                PointF pointF4 = (PointF) arrayList.get(i8);
                double[] dArr5 = dArr2[i7];
                char c3 = c2;
                float f6 = pointF3.x;
                double d7 = d5;
                int i9 = i4;
                int i10 = i6;
                double d8 = f6 - pointF2.x;
                dArr5[i9] = d8 / 6.0d;
                float f7 = pointF4.x;
                float f8 = f;
                dArr5[i10] = (f7 - f5) / 3.0d;
                double d9 = f7 - f6;
                dArr5[c3] = d9 / 6.0d;
                float f9 = pointF4.y;
                float f10 = pointF3.y;
                dArr3[i7] = ((f9 - f10) / d9) - ((f10 - pointF2.y) / d8);
                i7 = i8;
                c2 = c3;
                d4 = d6;
                d5 = d7;
                i4 = i9;
                i6 = i10;
                f = f8;
            }
            i = i4;
            i2 = i6;
            f2 = f;
            d2 = d4;
            char c4 = c2;
            double d10 = d5;
            d3 = 6.0d;
            dArr3[i] = d10;
            dArr3[i3] = d10;
            double[] dArr6 = dArr2[i3];
            dArr6[i2] = d2;
            dArr6[i] = d10;
            dArr6[c4] = d10;
            for (int i11 = i2; i11 < size2; i11++) {
                double[] dArr7 = dArr2[i11];
                double d11 = dArr7[i];
                int i12 = i11 - 1;
                double[] dArr8 = dArr2[i12];
                double d12 = d11 / dArr8[i2];
                dArr7[i2] = dArr7[i2] - (dArr8[c4] * d12);
                dArr7[i] = d10;
                dArr3[i11] = dArr3[i11] - (d12 * dArr3[i12]);
            }
            for (int i13 = size2 - 2; i13 >= 0; i13--) {
                double[] dArr9 = dArr2[i13];
                double d13 = dArr9[c4];
                int i14 = i13 + 1;
                double[] dArr10 = dArr2[i14];
                double d14 = d13 / dArr10[i2];
                dArr9[i2] = dArr9[i2] - (dArr10[i] * d14);
                dArr9[c4] = d10;
                dArr3[i13] = dArr3[i13] - (d14 * dArr3[i14]);
            }
            dArr = new double[size2];
            for (int i15 = i; i15 < size2; i15++) {
                dArr[i15] = dArr3[i15] / dArr2[i15][i2];
            }
        } else {
            i = 0;
            i2 = 1;
            f2 = 255.0f;
            d2 = 1.0d;
            d3 = 6.0d;
            dArr = null;
        }
        int length = dArr.length;
        if (length < i2) {
            arrayList2 = null;
            f3 = 0.0f;
        } else {
            arrayList2 = new ArrayList(length + 1);
            int i16 = i;
            while (i16 < length - 1) {
                PointF pointF5 = (PointF) arrayList.get(i16);
                int i17 = i16 + 1;
                PointF pointF6 = (PointF) arrayList.get(i17);
                int i18 = (int) pointF5.x;
                while (true) {
                    float f11 = pointF6.x;
                    if (i18 < ((int) f11)) {
                        float f12 = i18;
                        PointF pointF7 = pointF5;
                        double d15 = f11 - pointF5.x;
                        double d16 = (f12 - f4) / d15;
                        double d17 = d2 - d16;
                        int i19 = length;
                        double[] dArr11 = dArr;
                        float f13 = (float) (((((((d16 * d16) * d16) - d16) * dArr11[i17]) + ((((d17 * d17) * d17) - d17) * dArr11[i16])) * ((d15 * d15) / d3)) + (pointF6.y * d16) + (pointF7.y * d17));
                        if (f13 > f2) {
                            f13 = f2;
                        } else if (f13 < 0.0f) {
                            f13 = 0.0f;
                        }
                        arrayList2.add(new PointF(f12, f13));
                        i18++;
                        dArr = dArr11;
                        pointF5 = pointF7;
                        length = i19;
                    }
                }
                i16 = i17;
            }
            f3 = 0.0f;
            arrayList2.add((PointF) z00.g(1, arrayList));
        }
        int i20 = i;
        float f14 = ((PointF) arrayList2.get(i20)).x;
        if (f14 > f3) {
            for (int i21 = (int) f14; i21 >= 0; i21--) {
                arrayList2.add(i20, new PointF(i21, f3));
            }
        }
        float f15 = ((PointF) z00.g(1, arrayList2)).x;
        if (f15 < f2) {
            for (int i22 = ((int) f15) + 1; i22 <= 255; i22++) {
                arrayList2.add(new PointF(i22, f2));
            }
        }
        float[] fArr = new float[arrayList2.size()];
        int size3 = arrayList2.size();
        while (i20 < size3) {
            PointF pointF8 = (PointF) arrayList2.get(i20);
            float sqrt = (float) Math.sqrt(Math.pow(pointF8.x - pointF8.y, 2.0d));
            if (pointF8.x > pointF8.y) {
                sqrt = -sqrt;
            }
            fArr[i20] = sqrt;
            i20++;
        }
        return fArr;
    }

    @Override
    public final View A() {
        return (ztc) this.a;
    }

    @Override
    public final boolean B(d67 d67Var, MenuItem menuItem) {
        e9 e9Var = ((ActionMenuView) this.a).Q;
        if (e9Var != null) {
            Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((gw8) e9Var).b).a0.c).iterator();
            while (it.hasNext()) {
                if (((vs4) it.next()).a.p()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean B0(int i, View view) {
        return false;
    }

    @Override
    public final boolean C(d67 d67Var) {
        Window.Callback callback;
        np npVar = (np) this.a;
        if (d67Var == d67Var.k() && npVar.P && (callback = npVar.f.getCallback()) != null && !npVar.a0) {
            callback.onMenuOpened(108, d67Var);
            return true;
        }
        return true;
    }

    @Override
    public final boolean C1(int i) {
        return true;
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        ((ha2) this.a).j0(f);
    }

    @Override
    public final am6 D0() {
        return null;
    }

    @Override
    public final void E(boolean z) {
        xi1 xi1Var = (xi1) this.a;
        if (xi1.p0(xi1Var) instanceof wi1) {
            xi1 xi1Var2 = ((wi1) xi1.q0(xi1Var)).a;
            xi1Var2.K = !xi1Var2.K;
            xi1Var2.k1();
            xi1Var2.g1(false);
        }
        xi1Var.b1(b(), false);
        xi1Var.g1(false);
    }

    @Override
    public final void E0(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        uk4 uk4Var = (uk4) this.a;
        Handler handler = uk4Var.B0;
        fw3 fw3Var = uk4Var.C0;
        handler.removeCallbacks(fw3Var);
        TextView textView = uk4Var.H0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(fw3Var, 2000L);
    }

    public final defpackage.ub3 F(defpackage.qk4 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uu2.F(qk4):ub3");
    }

    @Override
    public final void G(float f, int i) {
        ha2 ha2Var = (ha2) this.a;
        ha2Var.c.setLayerType(0, null);
        if (f == 0.0f && !ha2Var.P) {
            ha2Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                ha2Var.F.setFocusableInTouchMode(false);
            }
        }
        es7.e().k(es7.k1, 512);
    }

    @Override
    public final void I(float f, float f2) {
        ((ActionBarLayout) rl3.k1(((kl3) this.a).y0)).p();
    }

    @Override
    public final void K() {
        ((id0) this.a).a.invalidate();
    }

    public final void L(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        if (!(serviceConnection instanceof qgf) && concurrentHashMap.containsKey(serviceConnection)) {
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

    public final void M(int i, Object obj, pz9 pz9Var) {
        om2 om2Var = (om2) this.a;
        om2Var.A(i, 3);
        pz9Var.i((p3) obj, om2Var.a);
        om2Var.A(i, 4);
    }

    public final boolean N(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((aad.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (!(serviceConnection instanceof qgf)) {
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
    public final void Q() {
        ((k53) this.a).d.invalidate();
    }

    @Override
    public final void Q1(d67 d67Var) {
        v59 v59Var = ((ActionMenuView) this.a).L;
        if (v59Var != null) {
            v59Var.Q1(d67Var);
        }
    }

    @Override
    public final boolean V0(float f, float f2) {
        return ((kl3) this.a).y0.isInPreviewMode();
    }

    @Override
    public final boolean W0(View view, float f, float f2) {
        return false;
    }

    @Override
    public final boolean Y1() {
        return false;
    }

    @Override
    public final Paint.FontMetricsInt Z() {
        return ((w22) this.a).N1.getEditText().getPaint().getFontMetricsInt();
    }

    @Override
    public final void a(float f) {
        zh3 zh3Var = (zh3) this.a;
        yh3[] yh3VarArr = zh3Var.f;
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i != 0 || yh3VarArr[1].getVisibility() == 0) {
            if (zh3Var.r) {
                yh3 yh3Var = yh3VarArr[0];
                yh3Var.setTranslationX((-f) * yh3Var.getMeasuredWidth());
                yh3VarArr[1].setTranslationX(yh3VarArr[0].getMeasuredWidth() - (f * yh3VarArr[0].getMeasuredWidth()));
            } else {
                yh3 yh3Var2 = yh3VarArr[0];
                yh3Var2.setTranslationX(yh3Var2.getMeasuredWidth() * f);
                yh3VarArr[1].setTranslationX((f * yh3VarArr[0].getMeasuredWidth()) - yh3VarArr[0].getMeasuredWidth());
            }
            if (i == 0) {
                yh3 yh3Var3 = yh3VarArr[0];
                yh3VarArr[0] = yh3VarArr[1];
                yh3VarArr[1] = yh3Var3;
                yh3Var3.setVisibility(8);
            }
        }
    }

    @Override
    public final am6 a1() {
        return null;
    }

    @Override
    public final boolean b() {
        xi1 xi1Var = (xi1) this.a;
        if (xi1.n0(xi1Var) != null) {
            return xi1.o0(xi1Var).b();
        }
        return xtb.I.o();
    }

    @Override
    public final void c(int i, boolean z) {
        boolean z2;
        zh3 zh3Var = (zh3) this.a;
        yh3[] yh3VarArr = zh3Var.f;
        if (yh3VarArr[0].f == i) {
            return;
        }
        if (i == zh3Var.e.getFirstTabId()) {
            z2 = true;
        } else {
            z2 = false;
        }
        zh3Var.x = z2;
        yh3 yh3Var = yh3VarArr[1];
        yh3Var.f = i;
        yh3Var.setVisibility(0);
        zh3Var.r0(true);
        zh3Var.r = z;
    }

    @Override
    public final void clear() {
        ((x71) this.a).i0();
    }

    @Override
    public final float d0() {
        return z00.d(9.66f, ch0.h(yt0.Z((yt0) this.a).b), 0);
    }

    @Override
    public final boolean e0() {
        return true;
    }

    @Override
    public final void f(d67 d67Var, boolean z) {
        boolean z2;
        int i;
        mp mpVar;
        np npVar = (np) this.a;
        d67 k = d67Var.k();
        int i2 = 0;
        if (k != d67Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            d67Var = k;
        }
        mp[] mpVarArr = npVar.V;
        if (mpVarArr != null) {
            i = mpVarArr.length;
        } else {
            i = 0;
        }
        while (true) {
            if (i2 < i) {
                mpVar = mpVarArr[i2];
                if (mpVar != null && mpVar.h == d67Var) {
                    break;
                }
                i2++;
            } else {
                mpVar = null;
                break;
            }
        }
        if (mpVar != null) {
            if (z2) {
                npVar.f(mpVar.a, mpVar, k);
                npVar.h(mpVar, true);
                return;
            }
            npVar.h(mpVar, z);
        }
    }

    @Override
    public final void finish() {
        Point point = ol.q;
        if (point.x > point.y) {
            ((rl3) this.a).finishPreviewFragment();
        }
    }

    @Override
    public final void g() {
        h83 h83Var = (h83) this.a;
        h83Var.F.g();
        IOException iOException = h83Var.H;
        if (iOException == null) {
            return;
        }
        throw iOException;
    }

    @Override
    public final CharSequence getContentDescription() {
        nx nxVar = (nx) this.a;
        byte b2 = nxVar.b;
        return String.valueOf(Math.round((nxVar.a.getProgress() * (nxVar.c - b2)) + b2));
    }

    @Override
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override
    public final void h(r71 r71Var, a81 a81Var, boolean z) {
        HashSet hashSet;
        int i;
        x71 x71Var = (x71) this.a;
        if (r71Var != null) {
            if (x71Var.e0.j.size() <= 0 && !z) {
                if (x71Var.H > 0 && x71Var.getParentActivity() != null) {
                    r71Var.getClass();
                    b81 b81Var = new b81(true);
                    SparseArray sparseArray = r71Var.d;
                    Object obj = sparseArray.get(0);
                    ArrayList arrayList = b81Var.d;
                    if (obj != null) {
                        arrayList.addAll(((s71) sparseArray.get(0)).b);
                    }
                    if (sparseArray.get(1) != null) {
                        arrayList.addAll(((s71) sparseArray.get(1)).b);
                    }
                    Object obj2 = sparseArray.get(2);
                    ArrayList arrayList2 = b81Var.e;
                    if (obj2 != null) {
                        arrayList2.addAll(((s71) sparseArray.get(2)).b);
                    }
                    Object obj3 = sparseArray.get(3);
                    ArrayList arrayList3 = b81Var.f;
                    if (obj3 != null) {
                        arrayList3.addAll(((s71) sparseArray.get(3)).b);
                    }
                    Object obj4 = sparseArray.get(4);
                    ArrayList arrayList4 = b81Var.g;
                    if (obj4 != null) {
                        arrayList4.addAll(((s71) sparseArray.get(4)).b);
                    }
                    int i2 = 0;
                    while (true) {
                        int size = arrayList.size();
                        hashSet = b81Var.j;
                        if (i2 >= size) {
                            break;
                        }
                        hashSet.add((a81) arrayList.get(i2));
                        if (((a81) arrayList.get(i2)).d == 0) {
                            b81Var.r += ((a81) arrayList.get(i2)).c;
                            i = i2;
                        } else {
                            i = i2;
                            b81Var.s += ((a81) arrayList.get(i)).c;
                        }
                        i2 = i + 1;
                    }
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        hashSet.add((a81) arrayList2.get(i3));
                        b81Var.t += ((a81) arrayList2.get(i3)).c;
                    }
                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                        hashSet.add((a81) arrayList3.get(i4));
                        b81Var.u += ((a81) arrayList3.get(i4)).c;
                    }
                    for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                        hashSet.add((a81) arrayList4.get(i5));
                        b81Var.v += ((a81) arrayList4.get(i5)).c;
                    }
                    b81Var.m = true;
                    b81Var.n = true;
                    b81Var.o = true;
                    b81Var.p = true;
                    b81Var.q = true;
                    Collections.sort(arrayList, new ta((byte) 14));
                    Collections.sort(arrayList2, new ta((byte) 14));
                    Collections.sort(arrayList3, new ta((byte) 14));
                    Collections.sort(arrayList4, new ta((byte) 14));
                    Collections.sort(b81Var.h, new ta((byte) 14));
                    bh3 bh3Var = new bh3(x71Var, r71Var, b81Var, new n17(x71Var, r71Var, (byte) 11));
                    x71Var.a0 = bh3Var;
                    x71Var.showDialog(bh3Var);
                    return;
                }
                return;
            }
            b81 b81Var2 = x71Var.e0;
            HashSet hashSet2 = b81Var2.j;
            HashSet hashSet3 = b81Var2.l;
            long j = r71Var.a;
            SparseArray sparseArray2 = r71Var.d;
            if (!hashSet3.contains(Long.valueOf(j))) {
                for (int i6 = 0; i6 < sparseArray2.size(); i6++) {
                    ArrayList arrayList5 = ((s71) sparseArray2.valueAt(i6)).b;
                    int size2 = arrayList5.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj5 = arrayList5.get(i7);
                        i7++;
                        a81 a81Var2 = (a81) obj5;
                        if (hashSet2.add(a81Var2)) {
                            b81Var2.k += a81Var2.c;
                        }
                    }
                }
            } else {
                for (int i8 = 0; i8 < sparseArray2.size(); i8++) {
                    ArrayList arrayList6 = ((s71) sparseArray2.valueAt(i8)).b;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj6 = arrayList6.get(i9);
                        i9++;
                        a81 a81Var3 = (a81) obj6;
                        if (hashSet2.remove(a81Var3)) {
                            b81Var2.k -= a81Var3.c;
                        }
                    }
                }
            }
            b81Var2.c();
            x71Var.N.e();
            x71Var.x0();
        } else if (a81Var != null) {
            x71Var.e0.i(a81Var);
            x71Var.N.e();
            x71Var.x0();
        }
    }

    @Override
    public final int h0() {
        return yt0.a0((yt0) this.a).d;
    }

    @Override
    public final int i0() {
        nx nxVar = (nx) this.a;
        return nxVar.c - nxVar.b;
    }

    @Override
    public final void j(float f) {
        Point point = ol.q;
        if (point.x > point.y) {
            ((rl3) this.a).movePreviewFragment(f);
        }
    }

    @Override
    public final void k(mh3 mh3Var) {
        ((rl3) this.a).c5(mh3Var);
    }

    @Override
    public final void n(boolean z, float f) {
        byte b2;
        nx nxVar = (nx) this.a;
        int round = Math.round(((nxVar.c - b2) * f) + nxVar.b);
        if (round != mka.U0) {
            mka.U0 = round;
            SharedPreferences.Editor edit = zg7.e1().edit();
            edit.putInt("iv_font_size", mka.U0);
            edit.commit();
            nxVar.f.v0[0].getAdapter().E.clear();
            o oVar = nxVar.f;
            for (int i = 0; i < 2; i++) {
                oVar.v0[i].c.f();
                px pxVar = oVar.v0[i].c;
                ArrayList arrayList = pxVar.d;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i2);
                    if (pageBlock != null) {
                        pageBlock.cachedWidth = 0;
                        pageBlock.cachedHeight = 0;
                    }
                }
                Utilities.e.a(pxVar.M);
                Utilities.e.d(pxVar.M, 100L);
            }
            nxVar.invalidate();
        }
    }

    @Override
    public final void o(int i) {
        ol.d3(new be2(this, (byte) 5));
    }

    @Override
    public final boolean p() {
        return false;
    }

    @Override
    public final boolean q() {
        return false;
    }

    @Override
    public final boolean r(float f) {
        return false;
    }

    @Override
    public final void t(boolean z) {
        cn0 cn0Var = ((yt0) this.a).s;
        if (cn0Var != null) {
            cn0Var.a(z, true);
        }
    }

    @Override
    public final void v(boolean z) {
        ((ztc) this.a).setLanguagePillHidden(z);
    }

    @Override
    public final void w() {
        x71 x71Var = (x71) this.a;
        b81 b81Var = x71Var.e0;
        if (b81Var != null && b81Var.j.size() > 0) {
            x71Var.e0.d();
            j71 j71Var = x71Var.N;
            if (j71Var != null) {
                j71Var.f(false);
                x71Var.N.e();
            }
        }
    }

    @Override
    public final void z(RectF rectF) {
        rectF.set(((ztc) this.a).T);
    }

    @Override
    public final void z0(int i, int i2, CharSequence charSequence, boolean z) {
        w22 w22Var = (w22) this.a;
        if (w22Var.j0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(w22Var.j0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                sx3.l(spannableStringBuilder, w22Var.j0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            w22Var.j0().setText(spannableStringBuilder);
            w22Var.j0().setSelection(i + charSequence.length());
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void d() {
    }

    @Override
    public final void dismiss() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void x0() {
    }

    @Override
    public final void y0() {
    }

    @Override
    public final void F0(String str) {
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }

    @Override
    public final void b0(boolean z) {
    }

    @Override
    public final void l(boolean z) {
    }

    @Override
    public final void r0(boolean z) {
    }

    @Override
    public final void m(float f, float f2) {
    }

    public uu2(Object obj) {
        this.a = obj;
    }

    public uu2(vo5 vo5Var) {
        v2f.h(vo5Var);
        this.a = vo5Var;
    }

    @Override
    public final void D1(View view, float f, float f2) {
    }

    @Override
    public final void i(View view, float f, float f2) {
    }

    @Override
    public final void m0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override
    public final void s(View view, float f, float f2) {
    }

    @Override
    public final void y(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }
}
