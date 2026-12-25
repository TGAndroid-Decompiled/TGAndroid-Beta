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
public final class mo4 implements n68, cga, nw4, u9, m4d, fw5, t90, zc8, wv5, er9, a78, md1, rb9, za4, zt8, a93, fp8, gzc, x41 {
    public final byte a;
    public Object b;

    public mo4(byte b) {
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

    public static el6 m(Looper looper, Object obj, String str) {
        rjf.i(obj, "Listener must not be null");
        rjf.i(looper, "Looper must not be null");
        return new el6(looper, obj, str);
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
        Integer num = (Integer) m67.c.get(str);
        if (num != null && num.intValue() != 1) {
            to6.k(jz6.n("The ", str, " key cannot be used to put a String"));
        } else {
            ((Bundle) this.b).putCharSequence(str, str2);
        }
    }

    @Override
    public final void B() {
        es8 es8Var = (es8) this.b;
        es8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new qg6(es8Var, (byte) 7)).setInterpolator(k93.h);
    }

    @Override
    public final void C(String str) {
        String c = k31.c(str);
        if (!TextUtils.isEmpty(c)) {
            cq7.w1(((hz7) this.b).a).e2().a(c, null, new zo0((byte) 18));
        } else {
            cn.g3(new sy6((byte) 5));
        }
    }

    @Override
    public final void E0(boolean z) {
        ((fo8) this.b).c.setAspectLock(z);
    }

    public final void F(CharSequence charSequence, String str) {
        Integer num = (Integer) m67.c.get(str);
        if (num != null && num.intValue() != 1) {
            to6.k(jz6.n("The ", str, " key cannot be used to put a CharSequence"));
        } else {
            ((Bundle) this.b).putCharSequence(str, charSequence);
        }
    }

    @Override
    public final void G() {
        ytb ytbVar = (ytb) this.b;
        ytbVar.x0(null, true);
        if (ytbVar.q0) {
            uub uubVar = ytbVar.k2;
            uubVar.g1.f.l();
            uubVar.l0(-1, false, true);
            ytbVar.q0 = false;
        }
        ytbVar.I0(false);
    }

    public final byte H() {
        int read = ((j81) this.b).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override
    public final TextureView J() {
        return null;
    }

    @Override
    public final void J1(float f) {
        fs8 fs8Var = (fs8) this.b;
        vm8.e(fs8Var.u1).k(String.valueOf(t31.a.indexOf(fs8Var.A0.getCurrentBrush())), f);
        lzb lzbVar = fs8Var.p1;
        lzbVar.c = f;
        fs8Var.p0(lzbVar, null);
    }

    public final int K() {
        return ((H() & 255) << 24) | ((H() & 255) << 16) | ((H() & 255) << 8) | (H() & 255);
    }

    @Override
    public final boolean L(String str, fd1 fd1Var) {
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
            long skip = ((j81) this.b).skip(j - j2);
            if (skip > 0) {
                j2 += skip;
            } else {
                throw new EOFException();
            }
        }
    }

    @Override
    public final void T0(boolean z) {
        eo8 eo8Var = ((fo8) this.b).a;
        if (eo8Var != null) {
            ((rq8) eo8Var).b(z);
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
    public final void Y(qh7 qh7Var) {
        ((evb) ((jm8) this.b).u1).f(false);
    }

    @Override
    public final void Z0() {
        eo8 eo8Var = ((fo8) this.b).a;
        if (eo8Var != null) {
            PhotoViewer photoViewer = ((rq8) eo8Var).a;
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
        op8 op8Var = (op8) this.b;
        op8Var.a.j0();
        op8Var.b.j0();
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
        b95 b95Var = (b95) this.b;
        if (b95Var.k2 == i) {
            return;
        }
        b95Var.n2 = true;
        b95Var.k2 = i;
        b95Var.c2.g();
        b95Var.S1.O(true);
    }

    @Override
    public final void dismiss() {
        ((fp5) this.b).closeOpenMenuOverlay(true);
    }

    @Override
    public final int e0() {
        return 0;
    }

    @Override
    public final void f(int i, int i2) {
        fp5 fp5Var = (fp5) this.b;
        fp5Var.Y = i;
        cn.Z3(fp5Var.b);
    }

    @Override
    public final void g(y41 y41Var, i41 i41Var, pu0 pu0Var, m82 m82Var) {
        ((vt8) this.b).g(true, i41Var, pu0Var, m82Var);
    }

    @Override
    public final float get() {
        fs8 fs8Var = (fs8) this.b;
        t31 currentBrush = fs8Var.A0.getCurrentBrush();
        int i = fs8Var.u1;
        if (currentBrush == null) {
            return vm8.e(i).i;
        }
        return vm8.e(i).f(String.valueOf(t31.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override
    public final CharSequence getContentDescription() {
        eu4 eu4Var = (eu4) this.b;
        float f = eu4Var.b;
        return String.valueOf(Math.round((eu4Var.a.getProgress() * (eu4Var.c - f)) + f));
    }

    @Override
    public final void i() {
        ((y48) this.b).b();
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
        es8 es8Var = (es8) this.b;
        es8Var.b.a.a();
        es8Var.x.setViewHidden(false);
        PhotoViewer photoViewer = es8Var.O;
        Drawable[] drawableArr = PhotoViewer.i9;
        photoViewer.h2(true, true);
    }

    @Override
    public final void j1(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        wq4 wq4Var = (wq4) this.b;
        Handler handler = wq4Var.E0;
        x04 x04Var = wq4Var.F0;
        handler.removeCallbacks(x04Var);
        TextView textView = wq4Var.K0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(x04Var, 2000L);
    }

    @Override
    public final void k(String str) {
        ((op8) this.b).t0(str);
    }

    @Override
    public final void n(boolean z, float f) {
        eu4 eu4Var = (eu4) this.b;
        float f2 = eu4Var.b;
        float z2 = pl4.z(eu4Var.c, f2, f, f2);
        eu4Var.d = z2;
        if (z) {
            tp tpVar = eu4Var.e;
            tpVar.getClass();
            tpVar.c(null, z2);
        }
        eu4Var.invalidate();
    }

    public final ClipDescription o() {
        return ((s26) this.b).getDescription();
    }

    @Override
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((pq6) this.b).m(location);
    }

    @Override
    public final void p(y41 y41Var, i41 i41Var, j41 j41Var, gy gyVar) {
        ((vt8) this.b).g(false, i41Var, j41Var, gyVar);
    }

    @Override
    public final void p0() {
        eo8 eo8Var = ((fo8) this.b).a;
        if (eo8Var != null) {
            ((rq8) eo8Var).a.i0.invalidate();
        }
    }

    @Override
    public final void q(Object obj) {
        t9 t9Var = (t9) obj;
        fz4 fz4Var = (fz4) this.b;
        bz4 bz4Var = (bz4) fz4Var.F.pollFirst();
        if (bz4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = bz4Var.a;
        int i = bz4Var.b;
        cy4 u = fz4Var.c.u(str);
        if (u == null) {
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
            return;
        }
        u.x(i, t9Var.a, t9Var.b);
    }

    public final void s() {
        rw7 rw7Var = (rw7) this.b;
        rw7Var.q = true;
        if (rw7Var.i.isEmpty()) {
            yj3 yj3Var = rw7Var.n;
            yj3Var.getClass();
            yj3Var.k();
            return;
        }
        rw7Var.b();
    }

    @Override
    public final void t(qh7 qh7Var) {
        ((evb) ((jm8) this.b).u1).f(true);
    }

    @Override
    public final void t0() {
        ((es8) this.b).x.setViewHidden(true);
    }

    public final boolean u(android.view.MotionEvent r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mo4.u(android.view.MotionEvent):boolean");
    }

    public final void v(String str, Bitmap bitmap) {
        Integer num = (Integer) m67.c.get(str);
        if (num != null && num.intValue() != 2) {
            to6.k(jz6.n("The ", str, " key cannot be used to put a Bitmap"));
        } else {
            ((Bundle) this.b).putParcelable(str, bitmap);
        }
    }

    @Override
    public final String v0() {
        return null;
    }

    @Override
    public final hb4 w0() {
        return ((ytb) this.b).n0;
    }

    public final void y(long j, String str) {
        Integer num = (Integer) m67.c.get(str);
        if (num != null && num.intValue() != 0) {
            to6.k(jz6.n("The ", str, " key cannot be used to put a long"));
        } else {
            ((Bundle) this.b).putLong(str, j);
        }
    }

    public final void z(String str, pj9 pj9Var) {
        Rating rating;
        float f = pj9Var.b;
        Integer num = (Integer) m67.c.get(str);
        if (num != null && num.intValue() != 3) {
            to6.k(jz6.n("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        Bundle bundle = (Bundle) this.b;
        Rating rating2 = pj9Var.c;
        if (rating2 == null) {
            boolean b = pj9Var.b();
            int i = pj9Var.a;
            if (b) {
                boolean z = true;
                switch (i) {
                    case 1:
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        rating2 = Rating.newHeartRating(z);
                        pj9Var.c = rating2;
                        break;
                    case 2:
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        rating2 = Rating.newThumbRating(z);
                        pj9Var.c = rating2;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        rating2 = Rating.newStarRating(i, pj9Var.a());
                        pj9Var.c = rating2;
                        break;
                    case 6:
                        rating2 = Rating.newPercentageRating((i == 6 && pj9Var.b()) ? -1.0f : -1.0f);
                        pj9Var.c = rating2;
                        break;
                    default:
                        rating = null;
                        break;
                }
                bundle.putParcelable(str, rating);
            }
            rating2 = Rating.newUnratedRating(i);
            pj9Var.c = rating2;
        }
        rating = rating2;
        bundle.putParcelable(str, rating);
    }

    @Override
    public final ipd z1(View view, ipd ipdVar) {
        switch (this.a) {
            case 19:
                qj7 qj7Var = (qj7) this.b;
                x26 J0 = cn.J0(ipdVar, false);
                qj7Var.d = J0;
                qj7Var.J.setPadding(J0.a, J0.b, J0.c, J0.d);
                qj7Var.I.requestLayout();
                return ipd.b;
            default:
                ky8 ky8Var = (ky8) this.b;
                x26 g = ipdVar.a.g(519);
                ky8Var.r = g;
                ky8Var.d.setPadding(g.a, g.b, g.c, g.d);
                ky8Var.c.requestLayout();
                return ipd.b;
        }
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
    public final void J0(nv7 nv7Var) {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void h(h58 h58Var) {
    }

    @Override
    public final void x(ArrayList arrayList) {
    }

    public mo4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public mo4(byte b, boolean z) {
        this.a = b;
    }

    public mo4(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = (byte) 10;
        if (Build.VERSION.SDK_INT >= 25) {
            this.b = new r26(uri, clipDescription, uri2);
        } else {
            this.b = new z63(uri, clipDescription, uri2, (byte) 17);
        }
    }

    public mo4(Context context, Uri uri) {
        this.a = (byte) 3;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public mo4(Context context, p45 p45Var) {
        this.a = (byte) 5;
        this.b = new o45(context, p45Var);
    }
}
