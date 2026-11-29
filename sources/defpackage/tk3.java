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
import android.text.Editable;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.TextView;
import java.io.EOFException;
import java.io.File;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class tk3 implements jk2, ht7, m1a, uo4, r9, sl5, z70, v94, iz8, oz7, u40, fh4, m22, ab9 {
    public final byte a;
    public Object b;

    public tk3(byte b) {
        this.a = b;
        switch (b) {
            case 16:
                this.b = new LinkedHashMap(0, 0.75f, true);
                return;
            case 22:
                File file = new File(System.getProperty("java.io.tmpdir"));
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.b = new ArrayList();
                return;
            case 29:
                this.b = new HashMap();
                return;
            default:
                this.b = kq5.p();
                return;
        }
    }

    public static float[] E(ArrayList arrayList) {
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
            arrayList2.add((PointF) b10.g(1, arrayList));
        }
        int i20 = i;
        float f14 = ((PointF) arrayList2.get(i20)).x;
        if (f14 > f3) {
            for (int i21 = (int) f14; i21 >= 0; i21--) {
                arrayList2.add(i20, new PointF(i21, f3));
            }
        }
        float f15 = ((PointF) b10.g(1, arrayList2)).x;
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
    public final void A(float f) {
        switch (this.a) {
            case 17:
                qe8 qe8Var = (qe8) this.b;
                j98.e(qe8Var.a).k("-1", f);
                qe8Var.e.setBrushSize(f);
                return;
            default:
                wdb wdbVar = (wdb) this.b;
                j98.e(wdbVar.v1).k(String.valueOf(v11.a.indexOf(wdbVar.E0.getCurrentBrush())), f);
                ijb ijbVar = wdbVar.q1;
                ijbVar.c = f;
                wdbVar.D0(ijbVar, null, false);
                return;
        }
    }

    @Override
    public final void A0(long j, int i, long j2) {
        nz6 nz6Var = ((io6) this.b).b1;
        Handler handler = (Handler) nz6Var.b;
        if (handler != null) {
            handler.post(new l40(nz6Var, i, j, j2, (byte) 0));
        }
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        ((z86) this.b).h(f);
    }

    @Override
    public final void C() {
        z74 z74Var = ((io6) this.b).Y;
        if (z74Var != null) {
            z74Var.a.j0 = true;
        }
    }

    @Override
    public final void D(int i, int i2) {
        re5 re5Var = (re5) this.b;
        re5Var.X = i;
        hm.V3(re5Var.b);
    }

    public final boolean F(android.view.MotionEvent r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tk3.F(android.view.MotionEvent):boolean");
    }

    public final byte H() {
        int read = ((i61) this.b).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        o22 o22Var;
        j38 j38Var = (j38) this.b;
        if (j38Var.getParentActivity() != null && (o22Var = j38Var.S0) != null) {
            if (i != 8) {
                if (i == 7) {
                    o22Var.a(true);
                } else {
                    o22Var.I(i);
                    j38Var.I1(i);
                    return;
                }
            }
            HashMap<Object, Object> selectedPhotos = j38Var.S0.d2.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = j38Var.S0.d2.getSelectedPhotosOrder();
            if (!selectedPhotos.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                    lq6 lq6Var = (lq6) selectedPhotos.get(selectedPhotosOrder.get(i4));
                    ?? obj = new Object();
                    String str = lq6Var.h;
                    if (str != null) {
                        obj.c = str;
                    } else {
                        obj.c = lq6Var.I;
                    }
                    arrayList.add(obj);
                    lq6Var.e();
                }
                j38Var.J1(arrayList);
            }
        }
    }

    @Override
    public final void I(float f, float f2) {
        ((ActionBarLayout) bl3.k1(((uk3) this.b).u0)).p();
    }

    @Override
    public final boolean J() {
        return false;
    }

    public final int K() {
        return ((H() & 255) << 24) | ((H() & 255) << 16) | ((H() & 255) << 8) | (H() & 255);
    }

    @Override
    public final void L(jh5 jh5Var) {
        nz6 nz6Var = ((io6) this.b).b1;
        Handler handler = (Handler) nz6Var.b;
        if (handler != null) {
            handler.post(new m40(nz6Var, jh5Var, (byte) 1));
        }
    }

    public final int M() {
        return ((H() & Byte.MAX_VALUE) << 21) | ((H() & Byte.MAX_VALUE) << 14) | ((H() & Byte.MAX_VALUE) << 7) | (H() & Byte.MAX_VALUE);
    }

    public final void N(long j) {
        long j2 = 0;
        while (j2 < j) {
            long skip = ((i61) this.b).skip(j - j2);
            if (skip > 0) {
                j2 += skip;
            } else {
                throw new EOFException();
            }
        }
    }

    @Override
    public final boolean O0() {
        return false;
    }

    @Override
    public final boolean V0(float f, float f2) {
        return ((uk3) this.b).u0.isInPreviewMode();
    }

    @Override
    public final boolean W0(View view, float f, float f2) {
        return false;
    }

    @Override
    public final void X(float f, int i) {
        ((z86) this.b).h(f);
    }

    @Override
    public final void Y() {
        ((io6) this.b).u();
    }

    @Override
    public final boolean Y1() {
        return false;
    }

    @Override
    public final boolean b() {
        return !((qo7) this.b).M;
    }

    @Override
    public final void c(Object obj) {
        q9 q9Var = (q9) obj;
        mr4 mr4Var = (mr4) this.b;
        ir4 ir4Var = (ir4) mr4Var.F.pollFirst();
        if (ir4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = ir4Var.a;
        int i = ir4Var.b;
        jq4 o = mr4Var.c.o(str);
        if (o == null) {
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
            return;
        }
        o.x(i, q9Var.a, q9Var.b);
    }

    @Override
    public final void c1(vr0 vr0Var) {
        vr0Var.run();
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
        fk6 fk6Var;
        io6 io6Var = (io6) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (fk6Var = io6Var.d1) != null) {
            fk6Var.d(i);
        }
        nz6 nz6Var = io6Var.b1;
        Handler handler = (Handler) nz6Var.b;
        if (handler != null) {
            handler.post(new ze(nz6Var, i, (byte) 4));
        }
    }

    @Override
    public final void d1(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        gj4 gj4Var = (gj4) this.b;
        Handler handler = gj4Var.B0;
        e14 e14Var = gj4Var.C0;
        handler.removeCallbacks(e14Var);
        TextView textView = gj4Var.H0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(e14Var, 2000L);
    }

    @Override
    public final void dismiss() {
        ((re5) this.b).x.d(true);
    }

    @Override
    public final void e() {
        ((qo7) this.b).u();
    }

    @Override
    public final boolean e0() {
        return true;
    }

    @Override
    public final boolean f(ih4 ih4Var) {
        return false;
    }

    @Override
    public final void g0(Exception exc) {
        rid.d("MediaCodecAudioRenderer", "Audio sink error", exc);
        nz6 nz6Var = ((io6) this.b).b1;
        Handler handler = (Handler) nz6Var.b;
        if (handler != null) {
            handler.post(new j40(nz6Var, exc, (byte) 1));
        }
    }

    @Override
    public final float get() {
        switch (this.a) {
            case 17:
                qe8 qe8Var = (qe8) this.b;
                v11 currentBrush = qe8Var.e.getCurrentBrush();
                int i = qe8Var.a;
                if (currentBrush == null) {
                    return j98.e(i).i;
                }
                return j98.e(i).f("-1", currentBrush.c());
            default:
                wdb wdbVar = (wdb) this.b;
                v11 currentBrush2 = wdbVar.E0.getCurrentBrush();
                int i2 = wdbVar.v1;
                if (currentBrush2 == null) {
                    return j98.e(i2).i;
                }
                return j98.e(i2).f(String.valueOf(v11.a.indexOf(currentBrush2)), currentBrush2.c());
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        om4 om4Var = (om4) this.b;
        float f = om4Var.b;
        return String.valueOf(Math.round((om4Var.a.getProgress() * (om4Var.c - f)) + f));
    }

    @Override
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override
    public final void h(boolean z) {
        nz6 nz6Var = ((io6) this.b).b1;
        Handler handler = (Handler) nz6Var.b;
        if (handler != null) {
            handler.post(new zdc((byte) 3, nz6Var, z));
        }
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final int i0() {
        return 0;
    }

    @Override
    public final void j0() {
        ((io6) this.b).l1 = true;
    }

    @Override
    public final void k0(View view, boolean z) {
        if (z == ((sb8) this.b).Y && (view instanceof ma8)) {
            ma8 ma8Var = (ma8) view;
            ma8Var.y.e(ma8Var);
        }
    }

    @Override
    public final int m(int i) {
        return 0;
    }

    @Override
    public final void m0() {
        hm.t1(((j38) this.b).fragmentView.findFocus());
    }

    @Override
    public final void n(long j) {
        io6 io6Var = (io6) this.b;
        io6Var.o1 = true;
        nz6 nz6Var = io6Var.b1;
        Handler handler = (Handler) nz6Var.b;
        if (handler != null) {
            handler.post(new ju(nz6Var, j, (byte) 2));
        }
    }

    @Override
    public final void o(boolean z, float f) {
        om4 om4Var = (om4) this.b;
        float f2 = om4Var.b;
        float A = te4.A(om4Var.c, f2, f, f2);
        om4Var.d = A;
        if (z) {
            so soVar = om4Var.e;
            soVar.getClass();
            soVar.c(null, A);
        }
        om4Var.invalidate();
    }

    @Override
    public final void p(gh4 gh4Var, boolean z) {
        is1 is1Var = ((qo7) this.b).w;
        if (is1Var != null) {
            is1Var.F(gh4Var.a);
        }
    }

    public final void q(Runnable runnable) {
        Runnable runnable2 = (Runnable) ((HashMap) this.b).remove(runnable);
        if (runnable2 != null) {
            hm.r(runnable2);
        }
    }

    @Override
    public final boolean q0(int i) {
        Object obj;
        sb8 sb8Var = (sb8) this.b;
        bq6 bq6Var = sb8Var.K;
        if (bq6Var != null) {
            obj = Integer.valueOf(((lq6) bq6Var.e.get(i)).C);
        } else {
            obj = ((pq6) sb8Var.f.get(i)).B;
        }
        return sb8Var.b.containsKey(obj);
    }

    @Override
    public final void s(boolean z) {
        sb8 sb8Var = (sb8) this.b;
        sb8Var.X = z ? (byte) 1 : (byte) 0;
        if (z) {
            sb8.a0(sb8Var).getView().requestDisallowInterceptTouchEvent(true);
        }
        sb8Var.L.g1(true);
    }

    @Override
    public final void s0() {
        z74 z74Var = ((io6) this.b).Y;
        if (z74Var != null) {
            z74Var.a();
        }
    }

    @Override
    public final Cursor t(Uri uri, String[] strArr, String[] strArr2) {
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

    public final String toString() {
        switch (this.a) {
            case 12:
                zfb zfbVar = zfb.e;
                StringBuffer stringBuffer = new StringBuffer("execution(");
                stringBuffer.append(((ia) this.b).m());
                stringBuffer.append(")");
                return stringBuffer.toString();
            case 20:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.b).flattenToShortString() + " }";
            default:
                return super.toString();
        }
    }

    @Override
    public final void u(jh5 jh5Var) {
        nz6 nz6Var = ((io6) this.b).b1;
        Handler handler = (Handler) nz6Var.b;
        if (handler != null) {
            handler.post(new m40(nz6Var, jh5Var, (byte) 0));
        }
    }

    public final void v() {
        switch (this.a) {
            case 22:
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (obj != null) {
                        xjc.d();
                        return;
                    }
                    try {
                        throw null;
                        break;
                    } catch (Exception e) {
                        tm7.d.log(Level.WARNING, "could not delete file ", (Throwable) e);
                    }
                }
                arrayList.clear();
                return;
            default:
                HashMap hashMap = (HashMap) this.b;
                for (Map.Entry entry : hashMap.entrySet()) {
                    hm.r((Runnable) entry.getValue());
                }
                hashMap.clear();
                return;
        }
    }

    @Override
    public final boolean w(int i) {
        if (((sb8) this.b).M.d(i) == 0) {
            return true;
        }
        return false;
    }

    public final android.view.ViewGroup y(android.app.Activity r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tk3.y(android.app.Activity, int):android.view.ViewGroup");
    }

    @Override
    public final void z() {
        ((io6) this.b).n1 = true;
    }

    @Override
    public final void G() {
    }

    @Override
    public final void f0() {
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void x0() {
    }

    @Override
    public final void E0(TLRPC.User user) {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void j(int i) {
    }

    @Override
    public final void v0(Object obj) {
    }

    @Override
    public final void k(int i, int i2) {
    }

    @Override
    public final void l(float f, float f2) {
    }

    public tk3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public tk3(byte b, boolean z) {
        this.a = b;
    }

    public tk3(TextView textView) {
        this.a = (byte) 1;
        this.b = new e04(textView);
    }

    public tk3(Context context, Uri uri) {
        this.a = (byte) 5;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    @Override
    public final void D1(View view, float f, float f2) {
    }

    @Override
    public final void g(View view, float f, float f2) {
    }

    @Override
    public final void r(View view, float f, float f2) {
    }

    public tk3(Context context, lw4 lw4Var) {
        this.a = (byte) 7;
        this.b = new kw4(context, lw4Var);
    }

    @Override
    public final Object mo4get() {
        return new zc6((Context) ((a54) this.b).b);
    }

    @Override
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
