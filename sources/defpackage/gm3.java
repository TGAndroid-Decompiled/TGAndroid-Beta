package defpackage;

import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.io.EOFException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class gm3 implements ml2, p08, p9a, or4, u9, mwc, oq5, vq5, i80, nb4, v79, n78, d50, pd1, vb1, jpa, q7, qj8 {
    public final byte a;
    public Object b;

    public gm3(byte b) {
        this.a = b;
        switch (b) {
            case 17:
                this.b = new LinkedHashMap(0, 0.75f, true);
                return;
            default:
                this.b = lv5.p();
                return;
        }
    }

    public static float[] L(ArrayList arrayList) {
        float f;
        int i;
        int i2;
        float f2;
        double d;
        double d2;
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
        double d3 = 1.0d;
        if (size2 > 0 && size2 != 1) {
            char c = 2;
            double[][] dArr2 = (double[][]) Array.newInstance(Double.TYPE, size2, 3);
            double[] dArr3 = new double[size2];
            double[] dArr4 = dArr2[0];
            dArr4[1] = 1.0d;
            double d4 = 0.0d;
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
                double d5 = d3;
                PointF pointF4 = (PointF) arrayList.get(i8);
                double[] dArr5 = dArr2[i7];
                char c2 = c;
                float f6 = pointF3.x;
                double d6 = d4;
                int i9 = i4;
                int i10 = i6;
                double d7 = f6 - pointF2.x;
                dArr5[i9] = d7 / 6.0d;
                float f7 = pointF4.x;
                float f8 = f;
                dArr5[i10] = (f7 - f5) / 3.0d;
                double d8 = f7 - f6;
                dArr5[c2] = d8 / 6.0d;
                float f9 = pointF4.y;
                float f10 = pointF3.y;
                dArr3[i7] = ((f9 - f10) / d8) - ((f10 - pointF2.y) / d7);
                i7 = i8;
                c = c2;
                d3 = d5;
                d4 = d6;
                i4 = i9;
                i6 = i10;
                f = f8;
            }
            i = i4;
            i2 = i6;
            f2 = f;
            d = d3;
            char c3 = c;
            double d9 = d4;
            d2 = 6.0d;
            dArr3[i] = d9;
            dArr3[i3] = d9;
            double[] dArr6 = dArr2[i3];
            dArr6[i2] = d;
            dArr6[i] = d9;
            dArr6[c3] = d9;
            for (int i11 = i2; i11 < size2; i11++) {
                double[] dArr7 = dArr2[i11];
                double d10 = dArr7[i];
                int i12 = i11 - 1;
                double[] dArr8 = dArr2[i12];
                double d11 = d10 / dArr8[i2];
                dArr7[i2] = dArr7[i2] - (dArr8[c3] * d11);
                dArr7[i] = d9;
                dArr3[i11] = dArr3[i11] - (d11 * dArr3[i12]);
            }
            for (int i13 = size2 - 2; i13 >= 0; i13--) {
                double[] dArr9 = dArr2[i13];
                double d12 = dArr9[c3];
                int i14 = i13 + 1;
                double[] dArr10 = dArr2[i14];
                double d13 = d12 / dArr10[i2];
                dArr9[i2] = dArr9[i2] - (dArr10[i] * d13);
                dArr9[c3] = d9;
                dArr3[i13] = dArr3[i13] - (d13 * dArr3[i14]);
            }
            dArr = new double[size2];
            for (int i15 = i; i15 < size2; i15++) {
                dArr[i15] = dArr3[i15] / dArr2[i15][i2];
            }
        } else {
            i = 0;
            i2 = 1;
            f2 = 255.0f;
            d = 1.0d;
            d2 = 6.0d;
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
                        double d14 = f11 - pointF5.x;
                        double d15 = (f12 - f4) / d14;
                        double d16 = d - d15;
                        int i19 = length;
                        double[] dArr11 = dArr;
                        float f13 = (float) (((((((d15 * d15) * d15) - d15) * dArr11[i17]) + ((((d16 * d16) * d16) - d16) * dArr11[i16])) * ((d14 * d14) / d2)) + (pointF6.y * d15) + (pointF7.y * d16));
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
            arrayList2.add((PointF) o40.h(1, arrayList));
        }
        int i20 = i;
        float f14 = ((PointF) arrayList2.get(i20)).x;
        if (f14 > f3) {
            for (int i21 = (int) f14; i21 >= 0; i21--) {
                arrayList2.add(i20, new PointF(i21, f3));
            }
        }
        float f15 = ((PointF) o40.h(1, arrayList2)).x;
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
    public final void B(String str) {
        ((zj8) this.b).m0(str);
    }

    @Override
    public final Cursor C(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient == null) {
            return null;
        }
        try {
            return contentProviderClient.query(uri, strArr, "query = ?", strArr2, null, null);
        } catch (RemoteException e) {
            Log.w("FontsProvider", "Unable to query the content provider", e);
            return null;
        }
    }

    @Override
    public final vd1 D() {
        h78 h78Var = ((bnb) this.b).s0;
        for (int i = 0; i < h78Var.getChildCount(); i++) {
            if (h78Var.getChildAt(i) instanceof vd1) {
                return (vd1) h78Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override
    public final String D0() {
        return null;
    }

    @Override
    public final void E() {
        ((hu6) this.b).u();
    }

    @Override
    public final void F0(wp7 wp7Var) {
        jb8 jb8Var = (jb8) this.b;
        if (!TextUtils.isEmpty(wp7Var.b)) {
            jb8Var.Z[0].setText(wp7Var.b);
        }
        if (!TextUtils.isEmpty(wp7Var.d)) {
            jb8Var.Z[1].setText(wp7Var.d);
        }
        if (!TextUtils.isEmpty(wp7Var.c)) {
            jb8Var.Z[2].setText(wp7Var.c);
        }
        int i = wp7Var.n;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    jb8Var.x = "female";
                    jb8Var.Z[4].setText(wi6.M0(2131747162, null));
                }
            } else {
                jb8Var.x = "male";
                jb8Var.Z[4].setText(wi6.M0(2131747101, null));
            }
        }
        if (!TextUtils.isEmpty(wp7Var.m)) {
            String str = wp7Var.m;
            jb8Var.s = str;
            String str2 = (String) jb8Var.Z0.get(str);
            if (str2 != null) {
                jb8Var.Z[5].setText(str2);
            }
        }
        if (!TextUtils.isEmpty(wp7Var.l)) {
            String str3 = wp7Var.l;
            jb8Var.w = str3;
            String str4 = (String) jb8Var.Z0.get(str3);
            if (str4 != null) {
                jb8Var.Z[6].setText(str4);
            }
        }
        int i2 = wp7Var.k;
        if (i2 > 0 && wp7Var.j > 0 && wp7Var.i > 0) {
            jb8Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(wp7Var.j), Integer.valueOf(wp7Var.i)));
        }
    }

    @Override
    public final long G() {
        nnb nnbVar = ((bnb) this.b).J1;
        if (nnbVar != null) {
            return nnbVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override
    public final void H(Exception exc) {
        rtd.d("MediaCodecAudioRenderer", "Audio sink error", exc);
        vj2 vj2Var = ((hu6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new s40(vj2Var, exc, (byte) 1));
        }
    }

    @Override
    public final boolean J(String str, ob1 ob1Var) {
        return false;
    }

    @Override
    public final void M(float f, float f2) {
        ((ActionBarLayout) om3.j1(((hm3) this.b).f0)).o();
    }

    @Override
    public final void N() {
        int i;
        int i2;
        rj8 rj8Var = (rj8) this.b;
        c8 c8Var = rj8Var.R;
        if (rj8Var.Z) {
            i = 2131744930;
        } else {
            i = 2131744929;
        }
        c8Var.setText(wi6.M0(i, null));
        c8 c8Var2 = rj8Var.R;
        if (rj8Var.Z) {
            i2 = 2131232233;
        } else {
            i2 = 2131232222;
        }
        c8Var2.setIcon(i2);
    }

    @Override
    public final void O() {
        ((hu6) this.b).l1 = true;
    }

    public final boolean P(android.view.MotionEvent r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gm3.P(android.view.MotionEvent):boolean");
    }

    @Override
    public final void P0(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        vl4 vl4Var = (vl4) this.b;
        Handler handler = vl4Var.B0;
        gx3 gx3Var = vl4Var.C0;
        handler.removeCallbacks(gx3Var);
        TextView textView = vl4Var.H0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(gx3Var, 2000L);
    }

    @Override
    public final void R() {
        s94 s94Var = ((hu6) this.b).Y;
        if (s94Var != null) {
            s94Var.a();
        }
    }

    public final byte S() {
        int read = ((r61) this.b).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    public final int T() {
        return ((S() & 255) << 24) | ((S() & 255) << 16) | ((S() & 255) << 8) | (S() & 255);
    }

    @Override
    public final FrameLayout U() {
        return (bnb) this.b;
    }

    public final int V() {
        return ((S() & Byte.MAX_VALUE) << 21) | ((S() & Byte.MAX_VALUE) << 14) | ((S() & Byte.MAX_VALUE) << 7) | (S() & Byte.MAX_VALUE);
    }

    @Override
    public final long W() {
        hkb hkbVar = ((bnb) this.b).O1;
        if (hkbVar == null) {
            return 0L;
        }
        return hkbVar.a0 * ((float) hkbVar.h0);
    }

    @Override
    public final void X(long j, int i, long j2) {
        vj2 vj2Var = ((hu6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new u40(vj2Var, i, j, j2, (byte) 0));
        }
    }

    public final void Y(long j) {
        long j2 = 0;
        while (j2 < j) {
            long skip = ((r61) this.b).skip(j - j2);
            if (skip > 0) {
                j2 += skip;
            } else {
                throw new EOFException();
            }
        }
    }

    @Override
    public final void Y1(float f) {
        rm8 rm8Var = (rm8) this.b;
        hh8.e(rm8Var.a).k("-1", f);
        rm8Var.e.setBrushSize(f);
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final void c(int i, boolean z) {
        a45 a45Var = (a45) this.b;
        if (a45Var.h2 == i) {
            return;
        }
        a45Var.k2 = true;
        a45Var.h2 = i;
        a45Var.Z1.g();
        a45Var.P1.O(true);
    }

    @Override
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            if (contentProviderClient instanceof AutoCloseable) {
                contentProviderClient.close();
            } else if (contentProviderClient instanceof ExecutorService) {
                a3.h((ExecutorService) contentProviderClient);
            } else {
                contentProviderClient.release();
            }
        }
    }

    @Override
    public final void d() {
        zj8 zj8Var = (zj8) this.b;
        zj8Var.a.c0();
        zj8Var.b.c0();
    }

    @Override
    public final void dismiss() {
        ((uj5) this.b).closeOpenMenuOverlay(true);
    }

    @Override
    public final void f(int i) {
        qp6 qp6Var;
        hu6 hu6Var = (hu6) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (qp6Var = hu6Var.d1) != null) {
            qp6Var.d(i);
        }
        vj2 vj2Var = hu6Var.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new be(vj2Var, i, (byte) 5));
        }
    }

    @Override
    public final float get() {
        rm8 rm8Var = (rm8) this.b;
        b21 currentBrush = rm8Var.e.getCurrentBrush();
        int i = rm8Var.a;
        if (currentBrush == null) {
            return hh8.e(i).i;
        }
        return hh8.e(i).f("-1", currentBrush.c());
    }

    @Override
    public final CharSequence getContentDescription() {
        gp4 gp4Var = (gp4) this.b;
        float f = gp4Var.b;
        return String.valueOf(Math.round((gp4Var.a.getProgress() * (gp4Var.c - f)) + f));
    }

    @Override
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override
    public final void h(boolean z) {
        vj2 vj2Var = ((hu6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new ync((byte) 3, vj2Var, z));
        }
    }

    @Override
    public final boolean h1(float f, float f2) {
        return ((hm3) this.b).f0.isInPreviewMode();
    }

    @Override
    public final void i(Object obj) {
        t9 t9Var = (t9) obj;
        hu4 hu4Var = (hu4) this.b;
        du4 du4Var = (du4) hu4Var.F.pollFirst();
        if (du4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = du4Var.a;
        int i = du4Var.b;
        et4 v = hu4Var.c.v(str);
        if (v == null) {
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
            return;
        }
        v.x(i, t9Var.a, t9Var.b);
    }

    @Override
    public final long i0() {
        hkb hkbVar = ((bnb) this.b).O1;
        if (hkbVar == null) {
            return 0L;
        }
        return hkbVar.Z * ((float) hkbVar.h0);
    }

    @Override
    public final void j(int i, int i2) {
        uj5 uj5Var = (uj5) this.b;
        uj5Var.V = i;
        bm.Z3(uj5Var.b);
    }

    @Override
    public final boolean j0() {
        return true;
    }

    @Override
    public final void k(long j) {
        hu6 hu6Var = (hu6) this.b;
        hu6Var.o1 = true;
        vj2 vj2Var = hu6Var.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new hu(vj2Var, j, (byte) 2));
        }
    }

    @Override
    public final boolean k1(View view, float f, float f2) {
        return false;
    }

    @Override
    public final void l(boolean z, float f) {
        gp4 gp4Var = (gp4) this.b;
        float f2 = gp4Var.b;
        float z2 = ho4.z(gp4Var.c, f2, f, f2);
        gp4Var.d = z2;
        if (z) {
            so soVar = gp4Var.e;
            soVar.getClass();
            soVar.c(null, z2);
        }
        gp4Var.invalidate();
    }

    @Override
    public final void l0(vd1 vd1Var) {
        ((bnb) this.b).U(vd1Var);
    }

    @Override
    public final void m(nm5 nm5Var) {
        vj2 vj2Var = ((hu6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new v40(vj2Var, nm5Var, (byte) 0));
        }
    }

    @Override
    public final int m0() {
        return 0;
    }

    @Override
    public final void o(boolean z) {
        nnb nnbVar = ((bnb) this.b).J1;
        if (nnbVar != null) {
            nnbVar.x(-8713, z);
        }
    }

    @Override
    public final void o0(float f, int i) {
        ((ge6) this.b).c(f);
    }

    @Override
    public final boolean o2() {
        return false;
    }

    @Override
    public final void q() {
        ((hu6) this.b).n1 = true;
    }

    @Override
    public final FrameLayout r() {
        return ((bnb) this.b).p1;
    }

    @Override
    public final void r0(long j) {
        o94 o94Var;
        nnb nnbVar = ((bnb) this.b).J1;
        if (nnbVar != null) {
            ctc ctcVar = nnbVar.e;
            if (ctcVar != null && ((o94Var = ctcVar.d) == null || !o94Var.c0())) {
                return;
            }
            nnbVar.m(j);
        }
    }

    @Override
    public final void s() {
        s94 s94Var = ((hu6) this.b).Y;
        if (s94Var != null) {
            s94Var.a.j0 = true;
        }
    }

    @Override
    public final boolean t(int i) {
        return false;
    }

    @Override
    public final void t0(e74 e74Var) {
        ((bnb) this.b).v0(e74Var);
    }

    public final String toString() {
        switch (this.a) {
            case 13:
                epb epbVar = epb.e;
                StringBuffer stringBuffer = new StringBuffer("execution(");
                stringBuffer.append(((la) this.b).m());
                stringBuffer.append(")");
                return stringBuffer.toString();
            case 21:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.b).flattenToShortString() + " }";
            default:
                return super.toString();
        }
    }

    @Override
    public final k0c v() {
        return ((bnb) this.b).j1;
    }

    @Override
    public final vd1 w() {
        bnb bnbVar = (bnb) this.b;
        bnbVar.S1 = true;
        return bnbVar.Y();
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        ((ge6) this.b).c(f);
    }

    @Override
    public final boolean y0() {
        ((vg8) this.b).C0();
        return true;
    }

    @Override
    public final void z(nm5 nm5Var) {
        vj2 vj2Var = ((hu6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new v40(vj2Var, nm5Var, (byte) 1));
        }
    }

    @Override
    public final void A() {
    }

    @Override
    public final void C0() {
    }

    @Override
    public final void I() {
    }

    @Override
    public final void K() {
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void u0() {
    }

    @Override
    public final void F(ArrayList arrayList) {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void x(String str) {
    }

    public gm3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public gm3(byte b, boolean z) {
        this.a = b;
    }

    public gm3(TextView textView) {
        this.a = (byte) 1;
        this.b = new z14(textView);
    }

    public gm3(Context context, Uri uri) {
        this.a = (byte) 5;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public gm3(Context context, qz4 qz4Var) {
        this.a = (byte) 7;
        this.b = new pz4(context, qz4Var);
    }

    @Override
    public final Object mo8get() {
        return new hi6((Context) ((kx5) this.b).a);
    }

    @Override
    public final void p(float f, float f2) {
    }

    @Override
    public final void O1(View view, float f, float f2) {
    }

    @Override
    public final void n(View view, float f, float f2) {
    }

    @Override
    public final void u(View view, float f, float f2) {
    }
}
