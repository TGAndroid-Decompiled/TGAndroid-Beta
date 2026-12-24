package defpackage;

import android.content.ClipDescription;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.media.Rating;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import android.widget.TextView;
import java.io.EOFException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import org.telegram.ui.PhotoViewer;
public final class oo4 implements b78, cha, pw4, u9, x5d, jw5, t90, zd8, aw5, es9, x78, od1, qc9, bb4, zu8, c93, fq8, s0d, z41 {
    public final byte a;
    public Object b;

    public oo4(byte b) {
        this.a = b;
        switch (b) {
            case 18:
                this.b = new Bundle();
                return;
            default:
                this.b = Collections.newSetFromMap(new WeakHashMap());
                return;
        }
    }

    public static gl6 m(Looper looper, Object obj, String str) {
        zkf.i(obj, "Listener must not be null");
        zkf.i(looper, "Looper must not be null");
        return new gl6(looper, obj, str);
    }

    public static float[] r(ArrayList arrayList) {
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
            arrayList2.add((PointF) y50.g(1, arrayList));
        }
        int i20 = i;
        float f14 = ((PointF) arrayList2.get(i20)).x;
        if (f14 > f3) {
            for (int i21 = (int) f14; i21 >= 0; i21--) {
                arrayList2.add(i20, new PointF(i21, f3));
            }
        }
        float f15 = ((PointF) y50.g(1, arrayList2)).x;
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

    public final void A(String str, String str2) {
        Integer num = (Integer) b77.c.get(str);
        if (num != null && num.intValue() != 1) {
            wo6.j(yz6.m("The ", str, " key cannot be used to put a String"));
        } else {
            ((Bundle) this.b).putCharSequence(str, str2);
        }
    }

    @Override
    public final rqd A1(View view, rqd rqdVar) {
        switch (this.a) {
            case 19:
                fk7 fk7Var = (fk7) this.b;
                b36 J0 = cn.J0(rqdVar, false);
                fk7Var.d = J0;
                fk7Var.J.setPadding(J0.a, J0.b, J0.c, J0.d);
                fk7Var.I.requestLayout();
                return rqd.b;
            default:
                kz8 kz8Var = (kz8) this.b;
                b36 g = rqdVar.a.g(519);
                kz8Var.r = g;
                kz8Var.d.setPadding(g.a, g.b, g.c, g.d);
                kz8Var.c.requestLayout();
                return rqd.b;
        }
    }

    @Override
    public final void B() {
        et8 et8Var = (et8) this.b;
        et8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new bm6(et8Var, (byte) 6)).setInterpolator(m93.h);
    }

    @Override
    public final void C(String str) {
        String c = m31.c(str);
        if (!TextUtils.isEmpty(c)) {
            pq7.v1(((vz7) this.b).a).d2().a(c, null, new ap0((byte) 18));
        } else {
            cn.g3(new hz6((byte) 5));
        }
    }

    public final void F(CharSequence charSequence, String str) {
        Integer num = (Integer) b77.c.get(str);
        if (num != null && num.intValue() != 1) {
            wo6.j(yz6.m("The ", str, " key cannot be used to put a CharSequence"));
        } else {
            ((Bundle) this.b).putCharSequence(str, charSequence);
        }
    }

    @Override
    public final void F0(boolean z) {
        ((fp8) this.b).c.setAspectLock(z);
    }

    @Override
    public final void G() {
        xub xubVar = (xub) this.b;
        xubVar.x0(null, true);
        if (xubVar.q0) {
            svb svbVar = xubVar.k2;
            svbVar.g1.f.l();
            svbVar.l0(-1, false, true);
            xubVar.q0 = false;
        }
        xubVar.I0(false);
    }

    public final byte H() {
        int read = ((l81) this.b).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override
    public final TextureView J() {
        return null;
    }

    public final int K() {
        return ((H() & 255) << 24) | ((H() & 255) << 16) | ((H() & 255) << 8) | (H() & 255);
    }

    @Override
    public final void K1(float f) {
        ft8 ft8Var = (ft8) this.b;
        vn8.e(ft8Var.u1).k(String.valueOf(v31.a.indexOf(ft8Var.A0.getCurrentBrush())), f);
        s0c s0cVar = ft8Var.p1;
        s0cVar.c = f;
        ft8Var.o0(s0cVar, null);
    }

    @Override
    public final boolean L(String str, hd1 hd1Var) {
        return false;
    }

    public final int M() {
        return ((H() & Byte.MAX_VALUE) << 21) | ((H() & Byte.MAX_VALUE) << 14) | ((H() & Byte.MAX_VALUE) << 7) | (H() & Byte.MAX_VALUE);
    }

    @Override
    public final boolean N() {
        return true;
    }

    public final void O(long j) {
        long j2 = 0;
        while (j2 < j) {
            long skip = ((l81) this.b).skip(j - j2);
            if (skip > 0) {
                j2 += skip;
            } else {
                throw new EOFException();
            }
        }
    }

    @Override
    public final Cursor U(Uri uri, String[] strArr, String[] strArr2) {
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
    public final void U0(boolean z) {
        ep8 ep8Var = ((fp8) this.b).a;
        if (ep8Var != null) {
            ((rr8) ep8Var).b(z);
        }
    }

    @Override
    public final void Z(fi7 fi7Var) {
        ((cwb) ((jn8) this.b).u1).f(false);
    }

    @Override
    public final void a1() {
        ep8 ep8Var = ((fp8) this.b).a;
        if (ep8Var != null) {
            PhotoViewer photoViewer = ((rr8) ep8Var).a;
            if (photoViewer.g2 == 1) {
                photoViewer.K2 = true;
                photoViewer.C2();
            }
        }
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final void c() {
        oq8 oq8Var = (oq8) this.b;
        oq8Var.a.j0();
        oq8Var.b.j0();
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
    public final void d(int i, boolean z) {
        c95 c95Var = (c95) this.b;
        if (c95Var.k2 == i) {
            return;
        }
        c95Var.n2 = true;
        c95Var.k2 = i;
        c95Var.c2.g();
        c95Var.S1.O(true);
    }

    @Override
    public final void dismiss() {
        ((jp5) this.b).closeOpenMenuOverlay(true);
    }

    @Override
    public final void f(int i, int i2) {
        jp5 jp5Var = (jp5) this.b;
        jp5Var.Y = i;
        cn.Z3(jp5Var.b);
    }

    @Override
    public final int f0() {
        return 0;
    }

    @Override
    public final void g(a51 a51Var, k41 k41Var, qu0 qu0Var, o82 o82Var) {
        ((vu8) this.b).g(true, k41Var, qu0Var, o82Var);
    }

    @Override
    public final float get() {
        ft8 ft8Var = (ft8) this.b;
        v31 currentBrush = ft8Var.A0.getCurrentBrush();
        int i = ft8Var.u1;
        if (currentBrush == null) {
            return vn8.e(i).i;
        }
        return vn8.e(i).f(String.valueOf(v31.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override
    public final CharSequence getContentDescription() {
        gu4 gu4Var = (gu4) this.b;
        float f = gu4Var.b;
        return String.valueOf(Math.round((gu4Var.a.getProgress() * (gu4Var.c - f)) + f));
    }

    @Override
    public final void i() {
        ((m58) this.b).b();
    }

    @Override
    public final void invalidate() {
        ((PhotoViewer) this.b).i0.invalidate();
    }

    @Override
    public final boolean j(int i) {
        return false;
    }

    @Override
    public final void j0() {
        et8 et8Var = (et8) this.b;
        et8Var.b.a.g();
        et8Var.x.setViewHidden(false);
        PhotoViewer photoViewer = et8Var.O;
        Drawable[] drawableArr = PhotoViewer.i9;
        photoViewer.h2(true, true);
    }

    @Override
    public final void k(String str) {
        ((oq8) this.b).t0(str);
    }

    @Override
    public final void k1(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        yq4 yq4Var = (yq4) this.b;
        Handler handler = yq4Var.E0;
        z04 z04Var = yq4Var.F0;
        handler.removeCallbacks(z04Var);
        TextView textView = yq4Var.K0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(z04Var, 2000L);
    }

    @Override
    public final void n(boolean z, float f) {
        gu4 gu4Var = (gu4) this.b;
        float f2 = gu4Var.b;
        float z2 = rl4.z(gu4Var.c, f2, f, f2);
        gu4Var.d = z2;
        if (z) {
            tp tpVar = gu4Var.e;
            tpVar.getClass();
            tpVar.c(null, z2);
        }
        gu4Var.invalidate();
    }

    public final ClipDescription o() {
        return ((w26) this.b).getDescription();
    }

    @Override
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((sq6) this.b).m(location);
    }

    @Override
    public final void p(a51 a51Var, k41 k41Var, l41 l41Var, gy gyVar) {
        ((vu8) this.b).g(false, k41Var, l41Var, gyVar);
    }

    @Override
    public final void q(Object obj) {
        t9 t9Var = (t9) obj;
        hz4 hz4Var = (hz4) this.b;
        dz4 dz4Var = (dz4) hz4Var.F.pollFirst();
        if (dz4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = dz4Var.a;
        int i = dz4Var.b;
        ey4 u = hz4Var.c.u(str);
        if (u == null) {
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
            return;
        }
        u.x(i, t9Var.a, t9Var.b);
    }

    @Override
    public final void q0() {
        ep8 ep8Var = ((fp8) this.b).a;
        if (ep8Var != null) {
            ((rr8) ep8Var).a.i0.invalidate();
        }
    }

    public final void s() {
        fx7 fx7Var = (fx7) this.b;
        fx7Var.q = true;
        if (fx7Var.i.isEmpty()) {
            ak3 ak3Var = fx7Var.n;
            ak3Var.getClass();
            ak3Var.k();
            return;
        }
        fx7Var.b();
    }

    @Override
    public final void t(fi7 fi7Var) {
        ((cwb) ((jn8) this.b).u1).f(true);
    }

    public final boolean u(android.view.MotionEvent r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oo4.u(android.view.MotionEvent):boolean");
    }

    @Override
    public final void u0() {
        ((et8) this.b).x.setViewHidden(true);
    }

    public final void v(String str, Bitmap bitmap) {
        Integer num = (Integer) b77.c.get(str);
        if (num != null && num.intValue() != 2) {
            wo6.j(yz6.m("The ", str, " key cannot be used to put a Bitmap"));
        } else {
            ((Bundle) this.b).putParcelable(str, bitmap);
        }
    }

    @Override
    public final jb4 v0() {
        return ((xub) this.b).n0;
    }

    @Override
    public final String w0() {
        return null;
    }

    public final void y(long j, String str) {
        Integer num = (Integer) b77.c.get(str);
        if (num != null && num.intValue() != 0) {
            wo6.j(yz6.m("The ", str, " key cannot be used to put a long"));
        } else {
            ((Bundle) this.b).putLong(str, j);
        }
    }

    public final void z(String str, qk9 qk9Var) {
        Rating rating;
        float f = qk9Var.b;
        Integer num = (Integer) b77.c.get(str);
        if (num != null && num.intValue() != 3) {
            wo6.j(yz6.m("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        Bundle bundle = (Bundle) this.b;
        Rating rating2 = qk9Var.c;
        if (rating2 == null) {
            boolean b = qk9Var.b();
            int i = qk9Var.a;
            if (b) {
                boolean z = true;
                switch (i) {
                    case 1:
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        rating2 = Rating.newHeartRating(z);
                        qk9Var.c = rating2;
                        break;
                    case 2:
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        rating2 = Rating.newThumbRating(z);
                        qk9Var.c = rating2;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        rating2 = Rating.newStarRating(i, qk9Var.a());
                        qk9Var.c = rating2;
                        break;
                    case 6:
                        rating2 = Rating.newPercentageRating((i == 6 && qk9Var.b()) ? -1.0f : -1.0f);
                        qk9Var.c = rating2;
                        break;
                    default:
                        rating = null;
                        break;
                }
                bundle.putParcelable(str, rating);
            }
            rating2 = Rating.newUnratedRating(i);
            qk9Var.c = rating2;
        }
        rating = rating2;
        bundle.putParcelable(str, rating);
    }

    @Override
    public final void D() {
    }

    @Override
    public final void E() {
    }

    @Override
    public final void I() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void K0(bw7 bw7Var) {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void h(v58 v58Var) {
    }

    @Override
    public final void x(ArrayList arrayList) {
    }

    public oo4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public oo4(byte b, boolean z) {
        this.a = b;
    }

    public oo4(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = (byte) 10;
        if (Build.VERSION.SDK_INT >= 25) {
            this.b = new v26(uri, clipDescription, uri2);
        } else {
            this.b = new b73(uri, clipDescription, uri2, (byte) 17);
        }
    }

    public oo4(Context context, Uri uri) {
        this.a = (byte) 3;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public oo4(Context context, r45 r45Var) {
        this.a = (byte) 5;
        this.b = new q45(context, r45Var);
    }
}
