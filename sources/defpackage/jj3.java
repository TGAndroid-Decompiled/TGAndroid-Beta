package defpackage;

import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;
public final class jj3 implements vz9, kj2, xs7, e1a, po4, r9, klc, qk5, zy8, hc1, ok5, wc9, it7, hb8, lx9, zhc, z60 {
    public final byte a;
    public Object b;

    public jj3(byte b) {
        this.a = b;
        switch (b) {
            case 16:
                this.b = Collections.newSetFromMap(new WeakHashMap());
                return;
            case 29:
                this.b = new wbd((byte) 26);
                return;
            default:
                this.b = new b08(10);
                return;
        }
    }

    public static jj3 Q(Object obj) {
        if (obj != null) {
            return new jj3(obj, (byte) 13);
        }
        m6d.h("instance cannot be null");
        return null;
    }

    public static d96 T(Looper looper, Object obj, String str) {
        vye.i(obj, "Listener must not be null");
        vye.i(looper, "Looper must not be null");
        return new d96(looper, obj, str);
    }

    public static float[] V(ArrayList arrayList) {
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
            arrayList2.add((PointF) b00.g(1, arrayList));
        }
        int i20 = i;
        float f14 = ((PointF) arrayList2.get(i20)).x;
        if (f14 > f3) {
            for (int i21 = (int) f14; i21 >= 0; i21--) {
                arrayList2.add(i20, new PointF(i21, f3));
            }
        }
        float f15 = ((PointF) b00.g(1, arrayList2)).x;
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

    public static void b0(String str, TreeMap treeMap) {
        String[] split = str.split(":", 2);
        if (split.length < 2) {
            return;
        }
        String trim = split[0].trim();
        String trim2 = split[1].trim();
        List list = (List) treeMap.get(trim);
        if (list == null) {
            list = new ArrayList();
            treeMap.put(trim, list);
        }
        list.add(trim2);
    }

    @Override
    public final boolean A(int i) {
        return false;
    }

    @Override
    public final void B(xf3 xf3Var) {
        ((dk3) this.b).b5(xf3Var);
    }

    @Override
    public final boolean B0(int i, View view) {
        return false;
    }

    @Override
    public final void C(int i, boolean z, boolean z2) {
        u98 u98Var = (u98) this.b;
        u98Var.removeSelfFromStack();
        if (!z) {
            u98Var.Y(u98Var.b, u98Var.c, z2, i);
        }
    }

    @Override
    public final FrameLayout D() {
        return (he8) this.b;
    }

    @Override
    public final boolean E() {
        boolean z;
        switch (this.a) {
            case 19:
                return true;
            default:
                ndb ndbVar = (ndb) this.b;
                if (ndbVar.t0 == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    ndbVar.C0(null, true);
                }
                return z;
        }
    }

    @Override
    public final Cursor F(Uri uri, String[] strArr, String[] strArr2) {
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
    public final long G() {
        return ((he8) this.b).getCaptionsTrimEnd();
    }

    @Override
    public final void H(int i, int i2) {
        int i3;
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        RectF rectF = ProfileActivity.Z6;
        long a = profileActivity.a();
        profileActivity.getMessagesController().V4(i, a);
        if (profileActivity.w2 == null && profileActivity.v2 == null) {
            return;
        }
        UndoView undoView = profileActivity.M;
        TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(a));
        TLRPC.UserFull userFull = profileActivity.w2;
        if (userFull != null) {
            i3 = userFull.ttl_period;
        } else {
            i3 = profileActivity.v2.ttl_period;
        }
        undoView.k(a, i2, X1, Integer.valueOf(i3), null, null);
    }

    @Override
    public final void I(float f, float f2) {
        vl5 vl5Var;
        vl5Var = ((e) ((wj3) this.b).o0).parentLayout;
        ((ActionBarLayout) vl5Var).p();
    }

    @Override
    public final long J() {
        return ((he8) this.b).getCaptionsTrimStart();
    }

    @Override
    public final void K(mc1 mc1Var) {
        ((he8) this.b).a0(mc1Var);
    }

    @Override
    public final void M(long j) {
        b74 b74Var;
        PhotoViewer photoViewer = ((he8) this.b).d2;
        bic bicVar = photoViewer.G2;
        if (bicVar != null && (b74Var = bicVar.d) != null && b74Var.c0()) {
            photoViewer.G2.o0(j);
        }
    }

    @Override
    public final void N() {
        ((ProfileActivity) this.b).presentFragment(new w60());
        dismiss();
    }

    @Override
    public final void O() {
        switch (this.a) {
            case 19:
                ge8 ge8Var = (ge8) this.b;
                ge8Var.b.a.f();
                ge8Var.x.setViewHidden(false);
                PhotoViewer photoViewer = ge8Var.L;
                Drawable[] drawableArr = PhotoViewer.d9;
                photoViewer.g2(true, true);
                return;
            default:
                ndb ndbVar = (ndb) this.b;
                ndbVar.n0.a.f();
                ndbVar.N0.setViewHidden(false);
                return;
        }
    }

    @Override
    public final void P(q44 q44Var) {
        ((he8) this.b).s0(q44Var);
    }

    @Override
    public final void R() {
        switch (this.a) {
            case 19:
                ((ge8) this.b).x.setViewHidden(true);
                return;
            default:
                ndb ndbVar = (ndb) this.b;
                if (ndbVar.t0 != null) {
                    ndbVar.C0(null, true);
                }
                ndbVar.N0.setViewHidden(true);
                return;
        }
    }

    @Override
    public final i5d S(View view, i5d i5dVar) {
        x77 x77Var = (x77) this.b;
        lr5 I0 = gl.I0(i5dVar, false);
        x77Var.d = I0;
        x77Var.G.setPadding(I0.a, I0.b, I0.c, I0.d);
        x77Var.F.requestLayout();
        return i5d.b;
    }

    @Override
    public final void S0(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        xi4 xi4Var = (xi4) this.b;
        Handler handler = xi4Var.B0;
        i04 i04Var = xi4Var.C0;
        handler.removeCallbacks(i04Var);
        TextView textView = xi4Var.H0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(i04Var, 2000L);
    }

    @Override
    public final boolean T0(float f, float f2) {
        return ((wj3) this.b).o0.isInPreviewMode();
    }

    public final defpackage.zm3 U(defpackage.th2 r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jj3.U(th2):zm3");
    }

    @Override
    public final boolean W0(View view, float f, float f2) {
        return false;
    }

    public final void Y(Exception exc) {
        p pVar = (p) this.b;
        if (pVar.R0) {
            return;
        }
        pVar.M0(true, false);
        pVar.I0(false);
        if (!(exc instanceof f1) && !(exc instanceof g1)) {
            ij.t0(exc.getMessage(), pVar);
        } else {
            ij.t0(sc6.M0(2131747123, null), pVar);
        }
    }

    @Override
    public final boolean Y1() {
        return false;
    }

    @Override
    public final void a(float f) {
        switch (this.a) {
            case 8:
                return;
            default:
                rb8 rb8Var = (rb8) this.b;
                qb8[] qb8VarArr = rb8Var.n;
                int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i != 0 || qb8VarArr[1].getVisibility() == 0) {
                    if (rb8Var.w) {
                        qb8 qb8Var = qb8VarArr[0];
                        qb8Var.setTranslationX((-f) * qb8Var.getMeasuredWidth());
                        qb8VarArr[1].setTranslationX(qb8VarArr[0].getMeasuredWidth() - (f * qb8VarArr[0].getMeasuredWidth()));
                    } else {
                        qb8 qb8Var2 = qb8VarArr[0];
                        qb8Var2.setTranslationX(qb8Var2.getMeasuredWidth() * f);
                        qb8VarArr[1].setTranslationX((f * qb8VarArr[0].getMeasuredWidth()) - qb8VarArr[0].getMeasuredWidth());
                    }
                    if (i == 0) {
                        qb8 qb8Var3 = qb8VarArr[0];
                        qb8VarArr[0] = qb8VarArr[1];
                        qb8VarArr[1] = qb8Var3;
                        qb8Var3.setVisibility(8);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final void c(int i, boolean z) {
        boolean z2;
        switch (this.a) {
            case 8:
                vy4 vy4Var = (vy4) this.b;
                if (vy4Var.l2 != i) {
                    vy4Var.l2 = i;
                    vy4Var.d2.g();
                    vy4Var.T1.O(true);
                    return;
                }
                return;
            default:
                rb8 rb8Var = (rb8) this.b;
                qb8[] qb8VarArr = rb8Var.n;
                if (qb8VarArr[0].b != i) {
                    if (i == rb8Var.h.getFirstTabId()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    rb8Var.e = z2;
                    qb8 qb8Var = qb8VarArr[1];
                    qb8Var.b = i;
                    qb8Var.setVisibility(0);
                    rb8Var.m0(true);
                    rb8Var.w = z;
                    r7 r7Var = rb8Var.c;
                    if (i == 0) {
                        r7Var.setSearchFieldHint(sc6.M0(2131745481, null));
                        return;
                    } else {
                        r7Var.setSearchFieldHint(sc6.M0(2131745484, null));
                        return;
                    }
                }
                return;
        }
    }

    public final defpackage.ch7 c0(defpackage.lb3 r17, defpackage.sm5 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jj3.c0(lb3, sm5, int):ch7");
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
    public final void dismiss() {
        ((ProfileActivity) this.b).T0.U(null, null);
    }

    @Override
    public final boolean e0() {
        return true;
    }

    @Override
    public final boolean f() {
        return true;
    }

    public final void f0() {
        r29 r29Var = (r29) this.b;
        r29Var.getClass();
        try {
            vnd vndVar = (vnd) r29Var.b;
            Parcel R = vndVar.R();
            int i = god.a;
            R.writeInt(0);
            vndVar.V(R, 2);
        } catch (RemoteException e) {
            m6d.i(e);
        }
    }

    @Override
    public final void finish() {
        Point point = gl.q;
        if (point.x > point.y) {
            ((dk3) this.b).finishPreviewFragment();
        }
    }

    public final void g(StringBuilder sb, Iterator it) {
        px5 px5Var = (px5) this.b;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(px5.c(entry.getKey()));
            sb.append("=");
            sb.append(px5.c(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) px5Var.b);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(px5.c(entry2.getKey()));
                sb.append("=");
                sb.append(px5.c(entry2.getValue()));
            }
        }
    }

    public final void g0() {
        r29 r29Var = (r29) this.b;
        r29Var.getClass();
        try {
            vnd vndVar = (vnd) r29Var.b;
            Parcel R = vndVar.R();
            int i = god.a;
            R.writeInt(0);
            vndVar.V(R, 3);
        } catch (RemoteException e) {
            m6d.i(e);
        }
    }

    @Override
    public final Object mo24get() {
        return this.b;
    }

    @Override
    public final CharSequence getContentDescription() {
        gm4 gm4Var = (gm4) this.b;
        float f = gm4Var.b;
        return String.valueOf(Math.round((gm4Var.a.getProgress() * (gm4Var.c - f)) + f));
    }

    @Override
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override
    public final void h() {
        u98 u98Var = (u98) this.b;
        int size = u98Var.b.size();
        sb sbVar = u98Var.R;
        if (size == 0) {
            sbVar.setPivotX(0.0f);
            u98Var.R.setPivotY(0.0f);
            u98Var.Z(false);
            return;
        }
        sbVar.invalidate();
        u98Var.Z(true);
    }

    public final void h0() {
        r29 r29Var = (r29) this.b;
        r29Var.getClass();
        try {
            vnd vndVar = (vnd) r29Var.b;
            Parcel R = vndVar.R();
            int i = god.a;
            R.writeInt(0);
            vndVar.V(R, 1);
        } catch (RemoteException e) {
            m6d.i(e);
        }
    }

    @Override
    public final void i(boolean z) {
        he8 he8Var = (he8) this.b;
        PhotoViewer photoViewer = he8Var.d2;
        bic bicVar = photoViewer.G2;
        if (bicVar != null) {
            if (z) {
                if (bicVar.c0()) {
                    he8Var.c2 = true;
                    photoViewer.m();
                    photoViewer.G2.f0();
                }
            } else if (he8Var.c2) {
                he8Var.c2 = false;
                if (!photoViewer.H2 && !photoViewer.T0()) {
                    photoViewer.G2.g0();
                }
            }
        }
    }

    @Override
    public final int i0() {
        return 0;
    }

    public final void j0(oj5 oj5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list != null && (str = (String) list.get(0)) != null && str.length() != 0) {
            synchronized (((o1d) this.b).c) {
            }
            throw new pv7(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), oj5Var);
        }
    }

    @Override
    public final void k(Object obj) {
        q9 q9Var = (q9) obj;
        hr4 hr4Var = (hr4) this.b;
        dr4 dr4Var = (dr4) hr4Var.F.pollFirst();
        if (dr4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = dr4Var.a;
        int i = dr4Var.b;
        eq4 p = hr4Var.c.p(str);
        if (p == null) {
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
            return;
        }
        p.x(i, q9Var.a, q9Var.b);
    }

    @Override
    public final void l(Editable editable) {
        u98 u98Var = (u98) this.b;
        su3 su3Var = u98Var.N;
        u98Var.a = editable;
        su3Var.setText(editable);
    }

    @Override
    public final FrameLayout m() {
        return ((he8) this.b).d2.f0;
    }

    @Override
    public final void o(boolean z, float f) {
        gm4 gm4Var = (gm4) this.b;
        float f2 = gm4Var.b;
        float A = me4.A(gm4Var.c, f2, f, f2);
        gm4Var.d = A;
        if (z) {
            qn qnVar = gm4Var.e;
            qnVar.getClass();
            qnVar.c(null, A);
        }
        gm4Var.invalidate();
    }

    @Override
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((me6) this.b).m(location);
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        ro8 ro8Var = (ro8) this.b;
        qo8 qo8Var = ro8Var.M;
        gl.r(qo8Var);
        bic bicVar = ro8Var.E;
        if (bicVar != null && bicVar.c0()) {
            gl.d3(qo8Var);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((ro8) this.b).h();
    }

    @Override
    public final void p(float f) {
        Point point = gl.q;
        if (point.x > point.y) {
            ((dk3) this.b).movePreviewFragment(f);
        }
    }

    @Override
    public final void q() {
        switch (this.a) {
            case 19:
                ge8 ge8Var = (ge8) this.b;
                ge8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new zh4(ge8Var, (byte) 25)).setInterpolator(t43.h);
                return;
            default:
                return;
        }
    }

    @Override
    public final kqb r() {
        return ((he8) this.b).A1;
    }

    @Override
    public final mc1 t() {
        return ((he8) this.b).c0();
    }

    @Override
    public final void u() {
        switch (this.a) {
            case 19:
                return;
            default:
                sb sbVar = ((ndb) this.b).z0;
                if (sbVar != null) {
                    sbVar.invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final void v() {
        switch (this.a) {
            case 19:
                return;
            default:
                ndb ndbVar = (ndb) this.b;
                if (ndbVar.M0) {
                    ndbVar.M0 = false;
                    return;
                }
                ndbVar.U0.b(1);
                ndbVar.s((w01) w01.a.get(0));
                return;
        }
    }

    @Override
    public final mc1 w() {
        sz5 sz5Var = ((he8) this.b).J0;
        for (int i = 0; i < sz5Var.getChildCount(); i++) {
            if (sz5Var.getChildAt(i) instanceof mc1) {
                return (mc1) sz5Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override
    public final long z() {
        return ((he8) this.b).getCaptionsVideoPosition();
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    private final void W() {
    }

    private final void Z() {
    }

    private final void d0() {
    }

    @Override
    public final void X() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void e() {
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
    public final void y() {
    }

    private final void a0(float f) {
    }

    @Override
    public final void L(ArrayList arrayList) {
    }

    @Override
    public final void onRenderedFirstFrame(tj tjVar) {
    }

    @Override
    public final void onSeekFinished(tj tjVar) {
    }

    @Override
    public final void onSeekStarted(tj tjVar) {
    }

    @Override
    public final void n(float f, float f2) {
    }

    @Override
    public final void onError(bic bicVar, Exception exc) {
    }

    public jj3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public jj3(byte b, boolean z) {
        this.a = b;
    }

    public jj3(TextView textView) {
        this.a = (byte) 2;
        this.b = new iz3(textView);
    }

    public jj3(Context context, Uri uri) {
        this.a = (byte) 6;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    @Override
    public final void D1(View view, float f, float f2) {
    }

    @Override
    public final void j(View view, float f, float f2) {
    }

    @Override
    public final void s(View view, float f, float f2) {
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
