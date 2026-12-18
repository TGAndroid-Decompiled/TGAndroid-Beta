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
public final class kn4 implements m58, mfa, lv4, u9, n3d, vu5, cv5, t80, kc8, tu5, mq9, i68, pc1, ya9, u94, nt8, y73, ro8, hyc {
    public Object a;

    public kn4(byte b) {
        switch (b) {
            case 19:
                this.a = new Bundle();
                return;
            default:
                this.a = Collections.newSetFromMap(new WeakHashMap());
                return;
        }
    }

    public static xj6 o(Looper looper, Object obj, String str) {
        mif.i(obj, "Listener must not be null");
        mif.i(looper, "Looper must not be null");
        return new xj6(looper, obj, str);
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
            arrayList2.add((PointF) y40.g(1, arrayList));
        }
        int i20 = i;
        float f14 = ((PointF) arrayList2.get(i20)).x;
        if (f14 > f3) {
            for (int i21 = (int) f14; i21 >= 0; i21--) {
                arrayList2.add(i20, new PointF(i21, f3));
            }
        }
        float f15 = ((PointF) y40.g(1, arrayList2)).x;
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

    public final void A(CharSequence charSequence, String str) {
        Integer num = (Integer) p57.c.get(str);
        if (num != null && num.intValue() != 1) {
            nn6.k(ny6.m("The ", str, " key cannot be used to put a CharSequence"));
        } else {
            ((Bundle) this.a).putCharSequence(str, charSequence);
        }
    }

    @Override
    public final void A0() {
        ((rr8) this.a).x.setViewHidden(true);
    }

    public final byte B() {
        int read = ((l71) this.a).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override
    public final void C(String str) {
        String c = l21.c(str);
        if (!TextUtils.isEmpty(c)) {
            ep7.s1(((jy7) this.a).a).a2().a(c, null, new ao0((byte) 18));
        } else {
            cm.f3(new us6((byte) 6));
        }
    }

    @Override
    public final void D() {
        rr8 rr8Var = (rr8) this.a;
        rr8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new yk6(rr8Var, (byte) 5)).setInterpolator(i83.h);
    }

    public final int F() {
        return ((B() & 255) << 24) | ((B() & 255) << 16) | ((B() & 255) << 8) | (B() & 255);
    }

    @Override
    public final void F0(boolean z) {
        ((tn8) this.a).c.setAspectLock(z);
    }

    @Override
    public final void H() {
        vsb vsbVar = (vsb) this.a;
        vsbVar.x0(null, true);
        if (vsbVar.q0) {
            qtb qtbVar = vsbVar.i2;
            qtbVar.g1.f.l();
            qtbVar.l0(-1, false, true);
            vsbVar.q0 = false;
        }
        vsbVar.I0(false);
    }

    public final int I() {
        return ((B() & Byte.MAX_VALUE) << 21) | ((B() & Byte.MAX_VALUE) << 14) | ((B() & Byte.MAX_VALUE) << 7) | (B() & Byte.MAX_VALUE);
    }

    @Override
    public final cod J0(View view, cod codVar) {
        ui7 ui7Var = (ui7) this.a;
        u16 I0 = cm.I0(codVar, false);
        ui7Var.d = I0;
        ui7Var.J.setPadding(I0.a, I0.b, I0.c, I0.d);
        ui7Var.I.requestLayout();
        return cod.b;
    }

    public final void K(long j) {
        long j2 = 0;
        while (j2 < j) {
            long skip = ((l71) this.a).skip(j - j2);
            if (skip > 0) {
                j2 += skip;
            } else {
                throw new EOFException();
            }
        }
    }

    @Override
    public final boolean M(String str, ic1 ic1Var) {
        return false;
    }

    @Override
    public final TextureView N() {
        return null;
    }

    @Override
    public final void N0(boolean z) {
        sn8 sn8Var = ((tn8) this.a).a;
        if (sn8Var != null) {
            ((dq8) sn8Var).b(z);
        }
    }

    @Override
    public final String O0() {
        return null;
    }

    @Override
    public final boolean P() {
        return true;
    }

    @Override
    public final void X0() {
        sn8 sn8Var = ((tn8) this.a).a;
        if (sn8Var != null) {
            PhotoViewer photoViewer = ((dq8) sn8Var).a;
            if (photoViewer.g2 == 1) {
                photoViewer.K2 = true;
                photoViewer.B2();
            }
        }
    }

    @Override
    public final Cursor Y(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.a;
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
    public final boolean b() {
        return true;
    }

    @Override
    public final void b1(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        sp4 sp4Var = (sp4) this.a;
        Handler handler = sp4Var.E0;
        rz3 rz3Var = sp4Var.F0;
        handler.removeCallbacks(rz3Var);
        TextView textView = sp4Var.K0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(rz3Var, 2000L);
    }

    @Override
    public final void c() {
        ap8 ap8Var = (ap8) this.a;
        ap8Var.a.j0();
        ap8Var.b.j0();
    }

    @Override
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.a;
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
        u75 u75Var = (u75) this.a;
        if (u75Var.k2 == i) {
            return;
        }
        u75Var.n2 = true;
        u75Var.k2 = i;
        u75Var.c2.g();
        u75Var.S1.O(true);
    }

    @Override
    public final void d1(float f) {
        sr8 sr8Var = (sr8) this.a;
        jm8.e(sr8Var.t1).k(String.valueOf(v21.a.indexOf(sr8Var.A0.getCurrentBrush())), f);
        qyb qybVar = sr8Var.o1;
        qybVar.c = f;
        sr8Var.o0(qybVar, null);
    }

    @Override
    public final void dismiss() {
        ((co5) this.a).closeOpenMenuOverlay(true);
    }

    @Override
    public final void e(int i, int i2) {
        co5 co5Var = (co5) this.a;
        co5Var.Y = i;
        cm.Y3(co5Var.b);
    }

    @Override
    public final int g0() {
        return 0;
    }

    @Override
    public final float get() {
        sr8 sr8Var = (sr8) this.a;
        v21 currentBrush = sr8Var.A0.getCurrentBrush();
        int i = sr8Var.t1;
        if (currentBrush == null) {
            return jm8.e(i).i;
        }
        return jm8.e(i).f(String.valueOf(v21.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override
    public final CharSequence getContentDescription() {
        at4 at4Var = (at4) this.a;
        float f = at4Var.b;
        return String.valueOf(Math.round((at4Var.a.getProgress() * (at4Var.c - f)) + f));
    }

    @Override
    public final void h() {
        ((y38) this.a).b();
    }

    @Override
    public final void i(String str) {
        ((ap8) this.a).t0(str);
    }

    @Override
    public final void i0(ug7 ug7Var) {
        ((bub) ((xl8) this.a).u1).f(false);
    }

    @Override
    public final void invalidate() {
        ((PhotoViewer) this.a).i0.invalidate();
    }

    public final void k(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                String str = (String) obj;
                if (str != null) {
                    ArrayList arrayList2 = (ArrayList) this.a;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        this.a = arrayList2;
                    }
                    if (!arrayList2.contains(str)) {
                        ((ArrayList) this.a).add(str);
                    }
                } else {
                    nn6.k("category must not be null");
                    return;
                }
            }
        }
    }

    @Override
    public final void l(ug7 ug7Var) {
        ((bub) ((xl8) this.a).u1).f(true);
    }

    public final b87 m() {
        if (((ArrayList) this.a) == null) {
            return b87.c;
        }
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("controlCategories", (ArrayList) this.a);
        return new b87(bundle, (ArrayList) this.a);
    }

    @Override
    public final void n(boolean z, float f) {
        at4 at4Var = (at4) this.a;
        float f2 = at4Var.b;
        float z2 = nk4.z(at4Var.c, f2, f, f2);
        at4Var.d = z2;
        if (z) {
            to toVar = at4Var.e;
            toVar.getClass();
            toVar.b(null, z2);
        }
        at4Var.invalidate();
    }

    @Override
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((jp6) this.a).m(location);
    }

    public final ClipDescription p() {
        return ((p16) this.a).getDescription();
    }

    @Override
    public final void p0() {
        rr8 rr8Var = (rr8) this.a;
        rr8Var.b.a.a();
        rr8Var.x.setViewHidden(false);
        PhotoViewer photoViewer = rr8Var.O;
        Drawable[] drawableArr = PhotoViewer.i9;
        photoViewer.g2(true, true);
    }

    @Override
    public final boolean q(int i) {
        return false;
    }

    @Override
    public final void r0() {
        sn8 sn8Var = ((tn8) this.a).a;
        if (sn8Var != null) {
            ((dq8) sn8Var).a.i0.invalidate();
        }
    }

    @Override
    public final void s(Object obj) {
        t9 t9Var = (t9) obj;
        dy4 dy4Var = (dy4) this.a;
        zx4 zx4Var = (zx4) dy4Var.F.pollFirst();
        if (zx4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = zx4Var.a;
        int i = zx4Var.b;
        ax4 u = dy4Var.c.u(str);
        if (u == null) {
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
            return;
        }
        u.x(i, t9Var.a, t9Var.b);
    }

    @Override
    public final ca4 s0() {
        return ((vsb) this.a).n0;
    }

    public final void t() {
        uv7 uv7Var = (uv7) this.a;
        uv7Var.q = true;
        if (uv7Var.i.isEmpty()) {
            wi3 wi3Var = uv7Var.n;
            wi3Var.getClass();
            wi3Var.k();
            return;
        }
        uv7Var.b();
    }

    public final boolean u(android.view.MotionEvent r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kn4.u(android.view.MotionEvent):boolean");
    }

    public final void v(String str, Bitmap bitmap) {
        Integer num = (Integer) p57.c.get(str);
        if (num != null && num.intValue() != 2) {
            nn6.k(ny6.m("The ", str, " key cannot be used to put a Bitmap"));
        } else {
            ((Bundle) this.a).putParcelable(str, bitmap);
        }
    }

    public final void x(long j, String str) {
        Integer num = (Integer) p57.c.get(str);
        if (num != null && num.intValue() != 0) {
            nn6.k(ny6.m("The ", str, " key cannot be used to put a long"));
        } else {
            ((Bundle) this.a).putLong(str, j);
        }
    }

    public final void y(String str, vi9 vi9Var) {
        Rating rating;
        float f = vi9Var.b;
        Integer num = (Integer) p57.c.get(str);
        if (num != null && num.intValue() != 3) {
            nn6.k(ny6.m("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        Bundle bundle = (Bundle) this.a;
        Rating rating2 = vi9Var.c;
        if (rating2 == null) {
            boolean b = vi9Var.b();
            int i = vi9Var.a;
            if (b) {
                boolean z = true;
                switch (i) {
                    case 1:
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        rating2 = Rating.newHeartRating(z);
                        vi9Var.c = rating2;
                        break;
                    case 2:
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        rating2 = Rating.newThumbRating(z);
                        vi9Var.c = rating2;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        rating2 = Rating.newStarRating(i, vi9Var.a());
                        vi9Var.c = rating2;
                        break;
                    case 6:
                        rating2 = Rating.newPercentageRating((i == 6 && vi9Var.b()) ? -1.0f : -1.0f);
                        vi9Var.c = rating2;
                        break;
                    default:
                        rating = null;
                        break;
                }
                bundle.putParcelable(str, rating);
            }
            rating2 = Rating.newUnratedRating(i);
            vi9Var.c = rating2;
        }
        rating = rating2;
        bundle.putParcelable(str, rating);
    }

    public final void z(String str, String str2) {
        Integer num = (Integer) p57.c.get(str);
        if (num != null && num.intValue() != 1) {
            nn6.k(ny6.m("The ", str, " key cannot be used to put a String"));
        } else {
            ((Bundle) this.a).putCharSequence(str, str2);
        }
    }

    @Override
    public final void E() {
    }

    @Override
    public final void G() {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void f() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void J(ArrayList arrayList) {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void g(g48 g48Var) {
    }

    @Override
    public final void x1(pu7 pu7Var) {
    }

    public kn4(Object obj) {
        this.a = obj;
    }

    public kn4(Context context, n35 n35Var) {
        this.a = new m35(context, n35Var);
    }
}
