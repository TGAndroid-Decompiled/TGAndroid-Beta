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
public final class vu2 implements c67, x67, e4a, wa6, kqa, k81, ewb, nj1, x57, ta4, b1a, a63, se6, l0a, v2a, sk2, aw7 {
    public static volatile vu2 c;
    public Object a;
    public static final Object b = new Object();
    public static final wmd d = new wmd((byte) 2);

    public vu2(byte b2) {
        switch (b2) {
            case 1:
                qle qleVar = qle.c;
                gxd gxdVar = new gxd(new sje[]{jqf.h, d});
                Charset charset = pee.a;
                this.a = gxdVar;
                return;
            case 21:
                this.a = new v59(vx4.l, (byte) 2);
                return;
            default:
                this.a = new ConcurrentHashMap();
                return;
        }
    }

    public static vu2 H() {
        if (c == null) {
            synchronized (b) {
                if (c == null) {
                    c = new vu2((byte) 0);
                }
            }
        }
        vu2 vu2Var = c;
        u2f.h(vu2Var);
        return vu2Var;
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
            arrayList2.add((PointF) a10.g(1, arrayList));
        }
        int i20 = i;
        float f14 = ((PointF) arrayList2.get(i20)).x;
        if (f14 > f3) {
            for (int i21 = (int) f14; i21 >= 0; i21--) {
                arrayList2.add(i20, new PointF(i21, f3));
            }
        }
        float f15 = ((PointF) a10.g(1, arrayList2)).x;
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
    public final boolean B(e67 e67Var, MenuItem menuItem) {
        e9 e9Var = ((ActionMenuView) this.a).Q;
        if (e9Var != null) {
            Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((gw8) e9Var).b).a0.c).iterator();
            while (it.hasNext()) {
                if (((ws4) it.next()).a.p()) {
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
    public final boolean C(e67 e67Var) {
        Window.Callback callback;
        op opVar = (op) this.a;
        if (e67Var == e67Var.k() && opVar.P && (callback = opVar.f.getCallback()) != null && !opVar.a0) {
            callback.onMenuOpened(108, e67Var);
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
        ((ia2) this.a).j0(f);
    }

    @Override
    public final bm6 D0() {
        return null;
    }

    @Override
    public final void E(boolean z) {
        yi1 yi1Var = (yi1) this.a;
        if (yi1.p0(yi1Var) instanceof xi1) {
            yi1 yi1Var2 = ((xi1) yi1.q0(yi1Var)).a;
            yi1Var2.K = !yi1Var2.K;
            yi1Var2.k1();
            yi1Var2.g1(false);
        }
        yi1Var.b1(b(), false);
        yi1Var.g1(false);
    }

    @Override
    public final void E0(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        uk4 uk4Var = (uk4) this.a;
        Handler handler = uk4Var.B0;
        gw3 gw3Var = uk4Var.C0;
        handler.removeCallbacks(gw3Var);
        TextView textView = uk4Var.H0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(gw3Var, 2000L);
    }

    public final defpackage.vb3 F(defpackage.qk4 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vu2.F(qk4):vb3");
    }

    @Override
    public final void G(float f, int i) {
        ia2 ia2Var = (ia2) this.a;
        ia2Var.c.setLayerType(0, null);
        if (f == 0.0f && !ia2Var.P) {
            ia2Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                ia2Var.F.setFocusableInTouchMode(false);
            }
        }
        es7.e().k(es7.k1, 512);
    }

    @Override
    public final void I(float f, float f2) {
        ((ActionBarLayout) sl3.k1(((ll3) this.a).y0)).p();
    }

    @Override
    public final void K() {
        ((jd0) this.a).a.invalidate();
    }

    public final void L(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        if (!(serviceConnection instanceof pgf) && concurrentHashMap.containsKey(serviceConnection)) {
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
        pm2 pm2Var = (pm2) this.a;
        pm2Var.A(i, 3);
        pz9Var.i((p3) obj, pm2Var.a);
        pm2Var.A(i, 4);
    }

    public final boolean N(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((z9d.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (!(serviceConnection instanceof pgf)) {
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
        ((l53) this.a).d.invalidate();
    }

    @Override
    public final void Q1(e67 e67Var) {
        v59 v59Var = ((ActionMenuView) this.a).L;
        if (v59Var != null) {
            v59Var.Q1(e67Var);
        }
    }

    @Override
    public final boolean V0(float f, float f2) {
        return ((ll3) this.a).y0.isInPreviewMode();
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
        return ((x22) this.a).N1.getEditText().getPaint().getFontMetricsInt();
    }

    @Override
    public final void a(float f) {
        ai3 ai3Var = (ai3) this.a;
        zh3[] zh3VarArr = ai3Var.f;
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i != 0 || zh3VarArr[1].getVisibility() == 0) {
            if (ai3Var.r) {
                zh3 zh3Var = zh3VarArr[0];
                zh3Var.setTranslationX((-f) * zh3Var.getMeasuredWidth());
                zh3VarArr[1].setTranslationX(zh3VarArr[0].getMeasuredWidth() - (f * zh3VarArr[0].getMeasuredWidth()));
            } else {
                zh3 zh3Var2 = zh3VarArr[0];
                zh3Var2.setTranslationX(zh3Var2.getMeasuredWidth() * f);
                zh3VarArr[1].setTranslationX((f * zh3VarArr[0].getMeasuredWidth()) - zh3VarArr[0].getMeasuredWidth());
            }
            if (i == 0) {
                zh3 zh3Var3 = zh3VarArr[0];
                zh3VarArr[0] = zh3VarArr[1];
                zh3VarArr[1] = zh3Var3;
                zh3Var3.setVisibility(8);
            }
        }
    }

    @Override
    public final bm6 a1() {
        return null;
    }

    @Override
    public final boolean b() {
        yi1 yi1Var = (yi1) this.a;
        if (yi1.n0(yi1Var) != null) {
            return yi1.o0(yi1Var).b();
        }
        return wtb.I.o();
    }

    @Override
    public final void c(int i, boolean z) {
        boolean z2;
        ai3 ai3Var = (ai3) this.a;
        zh3[] zh3VarArr = ai3Var.f;
        if (zh3VarArr[0].f == i) {
            return;
        }
        if (i == ai3Var.e.getFirstTabId()) {
            z2 = true;
        } else {
            z2 = false;
        }
        ai3Var.x = z2;
        zh3 zh3Var = zh3VarArr[1];
        zh3Var.f = i;
        zh3Var.setVisibility(0);
        ai3Var.r0(true);
        ai3Var.r = z;
    }

    @Override
    public final void clear() {
        ((y71) this.a).i0();
    }

    @Override
    public final float d0() {
        return a10.d(9.66f, dh0.h(zt0.Z((zt0) this.a).b), 0);
    }

    @Override
    public final boolean e0() {
        return true;
    }

    @Override
    public final void f(e67 e67Var, boolean z) {
        boolean z2;
        int i;
        np npVar;
        op opVar = (op) this.a;
        e67 k = e67Var.k();
        int i2 = 0;
        if (k != e67Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            e67Var = k;
        }
        np[] npVarArr = opVar.V;
        if (npVarArr != null) {
            i = npVarArr.length;
        } else {
            i = 0;
        }
        while (true) {
            if (i2 < i) {
                npVar = npVarArr[i2];
                if (npVar != null && npVar.h == e67Var) {
                    break;
                }
                i2++;
            } else {
                npVar = null;
                break;
            }
        }
        if (npVar != null) {
            if (z2) {
                opVar.f(npVar.a, npVar, k);
                opVar.h(npVar, true);
                return;
            }
            opVar.h(npVar, z);
        }
    }

    @Override
    public final void finish() {
        Point point = pl.q;
        if (point.x > point.y) {
            ((sl3) this.a).finishPreviewFragment();
        }
    }

    @Override
    public final void g() {
        i83 i83Var = (i83) this.a;
        i83Var.F.g();
        IOException iOException = i83Var.H;
        if (iOException == null) {
            return;
        }
        throw iOException;
    }

    @Override
    public final CharSequence getContentDescription() {
        ox oxVar = (ox) this.a;
        byte b2 = oxVar.b;
        return String.valueOf(Math.round((oxVar.a.getProgress() * (oxVar.c - b2)) + b2));
    }

    @Override
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override
    public final void h(s71 s71Var, b81 b81Var, boolean z) {
        HashSet hashSet;
        int i;
        y71 y71Var = (y71) this.a;
        if (s71Var != null) {
            if (y71Var.e0.j.size() <= 0 && !z) {
                if (y71Var.H > 0 && y71Var.getParentActivity() != null) {
                    s71Var.getClass();
                    c81 c81Var = new c81(true);
                    SparseArray sparseArray = s71Var.d;
                    Object obj = sparseArray.get(0);
                    ArrayList arrayList = c81Var.d;
                    if (obj != null) {
                        arrayList.addAll(((t71) sparseArray.get(0)).b);
                    }
                    if (sparseArray.get(1) != null) {
                        arrayList.addAll(((t71) sparseArray.get(1)).b);
                    }
                    Object obj2 = sparseArray.get(2);
                    ArrayList arrayList2 = c81Var.e;
                    if (obj2 != null) {
                        arrayList2.addAll(((t71) sparseArray.get(2)).b);
                    }
                    Object obj3 = sparseArray.get(3);
                    ArrayList arrayList3 = c81Var.f;
                    if (obj3 != null) {
                        arrayList3.addAll(((t71) sparseArray.get(3)).b);
                    }
                    Object obj4 = sparseArray.get(4);
                    ArrayList arrayList4 = c81Var.g;
                    if (obj4 != null) {
                        arrayList4.addAll(((t71) sparseArray.get(4)).b);
                    }
                    int i2 = 0;
                    while (true) {
                        int size = arrayList.size();
                        hashSet = c81Var.j;
                        if (i2 >= size) {
                            break;
                        }
                        hashSet.add((b81) arrayList.get(i2));
                        if (((b81) arrayList.get(i2)).d == 0) {
                            c81Var.r += ((b81) arrayList.get(i2)).c;
                            i = i2;
                        } else {
                            i = i2;
                            c81Var.s += ((b81) arrayList.get(i)).c;
                        }
                        i2 = i + 1;
                    }
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        hashSet.add((b81) arrayList2.get(i3));
                        c81Var.t += ((b81) arrayList2.get(i3)).c;
                    }
                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                        hashSet.add((b81) arrayList3.get(i4));
                        c81Var.u += ((b81) arrayList3.get(i4)).c;
                    }
                    for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                        hashSet.add((b81) arrayList4.get(i5));
                        c81Var.v += ((b81) arrayList4.get(i5)).c;
                    }
                    c81Var.m = true;
                    c81Var.n = true;
                    c81Var.o = true;
                    c81Var.p = true;
                    c81Var.q = true;
                    Collections.sort(arrayList, new ta((byte) 14));
                    Collections.sort(arrayList2, new ta((byte) 14));
                    Collections.sort(arrayList3, new ta((byte) 14));
                    Collections.sort(arrayList4, new ta((byte) 14));
                    Collections.sort(c81Var.h, new ta((byte) 14));
                    ch3 ch3Var = new ch3(y71Var, s71Var, c81Var, new o17(y71Var, s71Var, (byte) 11));
                    y71Var.a0 = ch3Var;
                    y71Var.showDialog(ch3Var);
                    return;
                }
                return;
            }
            c81 c81Var2 = y71Var.e0;
            HashSet hashSet2 = c81Var2.j;
            HashSet hashSet3 = c81Var2.l;
            long j = s71Var.a;
            SparseArray sparseArray2 = s71Var.d;
            if (!hashSet3.contains(Long.valueOf(j))) {
                for (int i6 = 0; i6 < sparseArray2.size(); i6++) {
                    ArrayList arrayList5 = ((t71) sparseArray2.valueAt(i6)).b;
                    int size2 = arrayList5.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj5 = arrayList5.get(i7);
                        i7++;
                        b81 b81Var2 = (b81) obj5;
                        if (hashSet2.add(b81Var2)) {
                            c81Var2.k += b81Var2.c;
                        }
                    }
                }
            } else {
                for (int i8 = 0; i8 < sparseArray2.size(); i8++) {
                    ArrayList arrayList6 = ((t71) sparseArray2.valueAt(i8)).b;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj6 = arrayList6.get(i9);
                        i9++;
                        b81 b81Var3 = (b81) obj6;
                        if (hashSet2.remove(b81Var3)) {
                            c81Var2.k -= b81Var3.c;
                        }
                    }
                }
            }
            c81Var2.c();
            y71Var.N.e();
            y71Var.x0();
        } else if (b81Var != null) {
            y71Var.e0.i(b81Var);
            y71Var.N.e();
            y71Var.x0();
        }
    }

    @Override
    public final int h0() {
        return zt0.a0((zt0) this.a).d;
    }

    @Override
    public final int i0() {
        ox oxVar = (ox) this.a;
        return oxVar.c - oxVar.b;
    }

    @Override
    public final void j(float f) {
        Point point = pl.q;
        if (point.x > point.y) {
            ((sl3) this.a).movePreviewFragment(f);
        }
    }

    @Override
    public final void k(nh3 nh3Var) {
        ((sl3) this.a).c5(nh3Var);
    }

    @Override
    public final void n(boolean z, float f) {
        byte b2;
        ox oxVar = (ox) this.a;
        int round = Math.round(((oxVar.c - b2) * f) + oxVar.b);
        if (round != mka.U0) {
            mka.U0 = round;
            SharedPreferences.Editor edit = ah7.e1().edit();
            edit.putInt("iv_font_size", mka.U0);
            edit.commit();
            oxVar.f.v0[0].getAdapter().E.clear();
            o oVar = oxVar.f;
            for (int i = 0; i < 2; i++) {
                oVar.v0[i].c.f();
                qx qxVar = oVar.v0[i].c;
                ArrayList arrayList = qxVar.d;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i2);
                    if (pageBlock != null) {
                        pageBlock.cachedWidth = 0;
                        pageBlock.cachedHeight = 0;
                    }
                }
                Utilities.e.a(qxVar.M);
                Utilities.e.c(qxVar.M, 100L);
            }
            oxVar.invalidate();
        }
    }

    @Override
    public final void o(int i) {
        pl.e3(new ce2(this, (byte) 5));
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
        dn0 dn0Var = ((zt0) this.a).s;
        if (dn0Var != null) {
            dn0Var.a(z, true);
        }
    }

    @Override
    public final void v(boolean z) {
        ((ztc) this.a).setLanguagePillHidden(z);
    }

    @Override
    public final void w() {
        y71 y71Var = (y71) this.a;
        c81 c81Var = y71Var.e0;
        if (c81Var != null && c81Var.j.size() > 0) {
            y71Var.e0.d();
            k71 k71Var = y71Var.N;
            if (k71Var != null) {
                k71Var.f(false);
                y71Var.N.e();
            }
        }
    }

    @Override
    public final void z(RectF rectF) {
        rectF.set(((ztc) this.a).T);
    }

    @Override
    public final void z0(int i, int i2, CharSequence charSequence, boolean z) {
        x22 x22Var = (x22) this.a;
        if (x22Var.j0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(x22Var.j0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                tx3.l(spannableStringBuilder, x22Var.j0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            x22Var.j0().setText(spannableStringBuilder);
            x22Var.j0().setSelection(i + charSequence.length());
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

    public vu2(Object obj) {
        this.a = obj;
    }

    public vu2(wo5 wo5Var) {
        u2f.h(wo5Var);
        this.a = wo5Var;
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
