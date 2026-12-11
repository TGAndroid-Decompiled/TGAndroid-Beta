package defpackage;

import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.io.EOFException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;
public final class fj4 implements iy7, k6a, zq4, t9, arc, dp5, kp5, h80, za4, t49, o48, c50, pd1, vb1, vla, q7, ug8, aoc, n4d {
    public final byte a;
    public Object b;

    public fj4(byte b) {
        this.a = b;
        switch (b) {
            case 15:
                this.b = new LinkedHashMap(0, 0.75f, true);
                return;
            case 29:
                this.b = new Paint();
                return;
            default:
                this.b = bu5.p();
                return;
        }
    }

    public static float[] T(ArrayList arrayList) {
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
            arrayList2.add((PointF) j10.g(1, arrayList));
        }
        int i20 = i;
        float f14 = ((PointF) arrayList2.get(i20)).x;
        if (f14 > f3) {
            for (int i21 = (int) f14; i21 >= 0; i21--) {
                arrayList2.add(i20, new PointF(i21, f3));
            }
        }
        float f15 = ((PointF) j10.g(1, arrayList2)).x;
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
    public final void B() {
        ((fs6) this.b).n1 = true;
    }

    @Override
    public final boolean C() {
        ((zd8) this.b).C0();
        return true;
    }

    @Override
    public final void C0() {
        e94 e94Var = ((fs6) this.b).Y;
        if (e94Var != null) {
            e94Var.a();
        }
    }

    @Override
    public final long D() {
        qjb qjbVar = ((fjb) this.b).G1;
        if (qjbVar != null) {
            return qjbVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override
    public final void E(Canvas canvas, b4d b4dVar) {
        Paint paint = (Paint) this.b;
        paint.setColor(b4dVar.j);
        paint.setAlpha(b4dVar.a);
        canvas.drawRect(b4dVar.b, paint);
    }

    @Override
    public final void F() {
        e94 e94Var = ((fs6) this.b).Y;
        if (e94Var != null) {
            e94Var.a.j0 = true;
        }
    }

    @Override
    public final FrameLayout G() {
        return (fjb) this.b;
    }

    @Override
    public final Cursor H(Uri uri, String[] strArr, String[] strArr2) {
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
    public final void I(float f, int i) {
        ((tc6) this.b).h(f);
    }

    @Override
    public final long J() {
        kgb kgbVar = ((fjb) this.b).L1;
        if (kgbVar == null) {
            return 0L;
        }
        return kgbVar.a0 * ((float) kgbVar.h0);
    }

    @Override
    public final void J0(long j, int i, long j2) {
        jj2 jj2Var = ((fs6) this.b).b1;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new t40(jj2Var, i, j, j2, (byte) 0));
        }
    }

    @Override
    public final boolean K(String str, ob1 ob1Var) {
        return false;
    }

    @Override
    public final long M() {
        kgb kgbVar = ((fjb) this.b).L1;
        if (kgbVar == null) {
            return 0L;
        }
        return kgbVar.Z * ((float) kgbVar.h0);
    }

    @Override
    public final void N(vd1 vd1Var) {
        ((fjb) this.b).U(vd1Var);
    }

    @Override
    public final void O(float f) {
        uj8 uj8Var = (uj8) this.b;
        le8.e(uj8Var.a).k("-1", f);
        uj8Var.e.setBrushSize(f);
    }

    @Override
    public final void P(cl5 cl5Var) {
        jj2 jj2Var = ((fs6) this.b).b1;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new u40(jj2Var, cl5Var, (byte) 1));
        }
    }

    @Override
    public final void Q(long j) {
        a94 a94Var;
        qjb qjbVar = ((fjb) this.b).G1;
        if (qjbVar != null) {
            tnc tncVar = qjbVar.e;
            if (tncVar != null && ((a94Var = tncVar.d) == null || !a94Var.c0())) {
                return;
            }
            qjbVar.m(j);
        }
    }

    @Override
    public final void S(p64 p64Var) {
        ((fjb) this.b).v0(p64Var);
    }

    public final boolean U(android.view.MotionEvent r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fj4.U(android.view.MotionEvent):boolean");
    }

    @Override
    public final void V() {
        int i;
        int i2;
        vg8 vg8Var = (vg8) this.b;
        c8 c8Var = vg8Var.R;
        if (vg8Var.Z) {
            i = 2131744996;
        } else {
            i = 2131744995;
        }
        c8Var.setText(jh6.M0(i, null));
        c8 c8Var2 = vg8Var.R;
        if (vg8Var.Z) {
            i2 = 2131232229;
        } else {
            i2 = 2131232218;
        }
        c8Var2.setIcon(i2);
    }

    @Override
    public final void W(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        kl4 kl4Var = (kl4) this.b;
        Handler handler = kl4Var.B0;
        ow3 ow3Var = kl4Var.C0;
        handler.removeCallbacks(ow3Var);
        TextView textView = kl4Var.H0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(ow3Var, 2000L);
    }

    public final byte X() {
        int read = ((r61) this.b).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    public final int Y() {
        return ((X() & 255) << 24) | ((X() & 255) << 16) | ((X() & 255) << 8) | (X() & 255);
    }

    public final int Z() {
        return ((X() & Byte.MAX_VALUE) << 21) | ((X() & Byte.MAX_VALUE) << 14) | ((X() & Byte.MAX_VALUE) << 7) | (X() & Byte.MAX_VALUE);
    }

    public final void a0(long j) {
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
    public final boolean b() {
        return true;
    }

    @Override
    public final void c(int i, boolean z) {
        a35 a35Var = (a35) this.b;
        if (a35Var.h2 == i) {
            return;
        }
        a35Var.k2 = true;
        a35Var.h2 = i;
        a35Var.Z1.g();
        a35Var.P1.O(true);
    }

    @Override
    public final void c0() {
        ((fs6) this.b).u();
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
    public final void d(int i) {
        bo6 bo6Var;
        fs6 fs6Var = (fs6) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (bo6Var = fs6Var.d1) != null) {
            bo6Var.d(i);
        }
        jj2 jj2Var = fs6Var.b1;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new ae(jj2Var, i, (byte) 5));
        }
    }

    @Override
    public final String d0() {
        return null;
    }

    @Override
    public final void dismiss() {
        ((ji5) this.b).closeOpenMenuOverlay(true);
    }

    @Override
    public final void e() {
        dh8 dh8Var = (dh8) this.b;
        dh8Var.a.d0();
        dh8Var.b.d0();
    }

    @Override
    public final void f(float f) {
        ck8 ck8Var;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        if (photoViewer.G2 == null && ((ck8Var = photoViewer.g0) == null || !ck8Var.y)) {
            return;
        }
        if (!photoViewer.I8 && photoViewer.Y7.getVisibility() == 0) {
            f = ((photoViewer.Z7.getRightProgress() - photoViewer.Z7.getLeftProgress()) * f) + photoViewer.Z7.getLeftProgress();
        }
        long z0 = photoViewer.z0();
        if (z0 == -9223372036854775807L) {
            photoViewer.a3 = f;
        } else {
            photoViewer.C1((int) (f * ((float) z0)));
        }
        photoViewer.l2(false);
        photoViewer.u3 = false;
    }

    @Override
    public final void g(float f) {
        nj8 nj8Var;
        nj8 nj8Var2;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        ck8 ck8Var = photoViewer.g0;
        if (ck8Var != null && ck8Var.y && (nj8Var2 = photoViewer.s3) != null) {
            int i = photoViewer.q3.h - boc.S;
            nj8Var2.O = ck8Var;
            if (nj8Var2.a0 != 0) {
                nj8Var2.a0 = 0L;
                nj8Var2.g0 = null;
                nj8Var2.f0 = null;
                nj8Var2.e0 = null;
                nj8Var2.b(-1);
            }
            if (i != 0) {
                nj8Var2.r = i;
                int i2 = ((int) (i * f)) / 5;
                if (nj8Var2.n != i2) {
                    nj8Var2.n = i2;
                }
            }
            String h0 = am.h0((int) ((ck8Var.getVideoDuration() * f) / 1000), false, false);
            nj8Var2.E = h0;
            nj8Var2.F = (int) Math.ceil(nj8Var2.G.measureText(h0));
            nj8Var2.invalidate();
            if (nj8Var2.f != null) {
                Utilities.e.a(nj8Var2.f);
            }
            double videoDuration = (f * ck8Var.getVideoDuration()) / 1000.0d;
            nj8Var2.P = videoDuration;
            String b = ck8Var.b((int) videoDuration);
            if (b != null) {
                nj8Var2.R.e0(b, null, null, null, 0L);
            }
        } else if (photoViewer.G2 != null && (nj8Var = photoViewer.s3) != null) {
            nj8Var.e(photoViewer.S4, f, photoViewer.q3.h - boc.S);
        }
        ((PhotoViewer) this.b).l2(true);
        ((PhotoViewer) this.b).R2();
    }

    @Override
    public final float get() {
        uj8 uj8Var = (uj8) this.b;
        e21 currentBrush = uj8Var.e.getCurrentBrush();
        int i = uj8Var.a;
        if (currentBrush == null) {
            return le8.e(i).i;
        }
        return le8.e(i).f("-1", currentBrush.c());
    }

    @Override
    public final CharSequence getContentDescription() {
        ro4 ro4Var = (ro4) this.b;
        float f = ro4Var.b;
        return String.valueOf(Math.round((ro4Var.a.getProgress() * (ro4Var.c - f)) + f));
    }

    @Override
    public final void h(boolean z) {
        jj2 jj2Var = ((fs6) this.b).b1;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new cjc((byte) 3, jj2Var, z));
        }
    }

    @Override
    public final int h0() {
        return 0;
    }

    @Override
    public final void j(long j) {
        fs6 fs6Var = (fs6) this.b;
        fs6Var.o1 = true;
        jj2 jj2Var = fs6Var.b1;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new gu(jj2Var, j, (byte) 2));
        }
    }

    @Override
    public final void k(boolean z) {
        qjb qjbVar = ((fjb) this.b).G1;
        if (qjbVar != null) {
            qjbVar.x(-8713, z);
        }
    }

    @Override
    public final FrameLayout l() {
        return ((fjb) this.b).m1;
    }

    @Override
    public final void m(boolean z, float f) {
        ro4 ro4Var = (ro4) this.b;
        float f2 = ro4Var.b;
        float A = ah4.A(ro4Var.c, f2, f, f2);
        ro4Var.d = A;
        if (z) {
            ro roVar = ro4Var.e;
            roVar.getClass();
            roVar.c(null, A);
        }
        ro4Var.invalidate();
    }

    @Override
    public final void m0(Exception exc) {
        hod.d("MediaCodecAudioRenderer", "Audio sink error", exc);
        jj2 jj2Var = ((fs6) this.b).b1;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new r40(jj2Var, exc, (byte) 1));
        }
    }

    @Override
    public final void n(Object obj) {
        s9 s9Var = (s9) obj;
        st4 st4Var = (st4) this.b;
        ot4 ot4Var = (ot4) st4Var.F.pollFirst();
        if (ot4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = ot4Var.a;
        int i = ot4Var.b;
        os4 w = st4Var.c.w(str);
        if (w == null) {
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
            return;
        }
        w.x(i, s9Var.a, s9Var.b);
    }

    @Override
    public final ewb o() {
        return ((fjb) this.b).g1;
    }

    @Override
    public final void p(int i, int i2) {
        ji5 ji5Var = (ji5) this.b;
        ji5Var.V = i;
        am.Y3(ji5Var.b);
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        ((tc6) this.b).h(f);
    }

    @Override
    public final void q0() {
        ((fs6) this.b).l1 = true;
    }

    @Override
    public final vd1 r() {
        fjb fjbVar = (fjb) this.b;
        fjbVar.P1 = true;
        return fjbVar.Y();
    }

    @Override
    public final void s(String str) {
        ((dh8) this.b).n0(str);
    }

    @Override
    public final boolean t(int i) {
        return false;
    }

    public final String toString() {
        switch (this.a) {
            case 11:
                hlb hlbVar = hlb.e;
                StringBuffer stringBuffer = new StringBuffer("execution(");
                stringBuffer.append(((ka) this.b).m());
                stringBuffer.append(")");
                return stringBuffer.toString();
            case 19:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.b).flattenToShortString() + " }";
            default:
                return super.toString();
        }
    }

    @Override
    public final void w0(rn7 rn7Var) {
        m88 m88Var = (m88) this.b;
        if (!TextUtils.isEmpty(rn7Var.b)) {
            m88Var.Z[0].setText(rn7Var.b);
        }
        if (!TextUtils.isEmpty(rn7Var.d)) {
            m88Var.Z[1].setText(rn7Var.d);
        }
        if (!TextUtils.isEmpty(rn7Var.c)) {
            m88Var.Z[2].setText(rn7Var.c);
        }
        int i = rn7Var.n;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    m88Var.x = "female";
                    m88Var.Z[4].setText(jh6.M0(2131747227, null));
                }
            } else {
                m88Var.x = "male";
                m88Var.Z[4].setText(jh6.M0(2131747166, null));
            }
        }
        if (!TextUtils.isEmpty(rn7Var.m)) {
            String str = rn7Var.m;
            m88Var.s = str;
            String str2 = (String) m88Var.Z0.get(str);
            if (str2 != null) {
                m88Var.Z[5].setText(str2);
            }
        }
        if (!TextUtils.isEmpty(rn7Var.l)) {
            String str3 = rn7Var.l;
            m88Var.w = str3;
            String str4 = (String) m88Var.Z0.get(str3);
            if (str4 != null) {
                m88Var.Z[6].setText(str4);
            }
        }
        int i2 = rn7Var.k;
        if (i2 > 0 && rn7Var.j > 0 && rn7Var.i > 0) {
            m88Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(rn7Var.j), Integer.valueOf(rn7Var.i)));
        }
    }

    @Override
    public final void x(cl5 cl5Var) {
        jj2 jj2Var = ((fs6) this.b).b1;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new u40(jj2Var, cl5Var, (byte) 0));
        }
    }

    @Override
    public final vd1 z() {
        g48 g48Var = ((fjb) this.b).r0;
        for (int i = 0; i < g48Var.getChildCount(); i++) {
            if (g48Var.getChildAt(i) instanceof vd1) {
                return (vd1) g48Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override
    public final void A(String str) {
    }

    @Override
    public final void L(ArrayList arrayList) {
    }

    @Override
    public final void R() {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void y() {
    }

    @Override
    public final Object mo8get() {
        return new ug6((Context) ((u9) this.b).a);
    }

    public fj4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public fj4(byte b, boolean z) {
        this.a = b;
    }

    public fj4(Context context, Uri uri) {
        this.a = (byte) 3;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public fj4(Context context, ty4 ty4Var) {
        this.a = (byte) 5;
        this.b = new sy4(context, ty4Var);
    }
}
