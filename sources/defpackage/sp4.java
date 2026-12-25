package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import j$.util.DesugarCollections;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class sp4 implements c1b, md9, u9, cw5, zva, qn8, m45, cy6, cga, vca, uxb, uo4, zc8, s42, yo9 {
    public static sp4 c;
    public static sp4 d;
    public final byte a;
    public Object b;

    public sp4(byte b) {
        this.a = b;
        switch (b) {
            case 13:
                this.b = x06.p();
                return;
            case 22:
                this.b = new yd8();
                return;
            default:
                this.b = new SparseArray();
                return;
        }
    }

    public static sp4 A(boolean z) {
        if (z) {
            sp4 sp4Var = d;
            if (sp4Var == null) {
                Point point = cn.q;
                sp4 sp4Var2 = new sp4("pip_round_", point.x, point.y);
                d = sp4Var2;
                return sp4Var2;
            }
            return sp4Var;
        }
        sp4 sp4Var3 = c;
        if (sp4Var3 == null) {
            Point point2 = cn.q;
            sp4 sp4Var4 = new sp4("pip_floating_", point2.x, point2.y);
            c = sp4Var4;
            return sp4Var4;
        }
        return sp4Var3;
    }

    public static sp4 y(Object obj) {
        if (obj != null) {
            return new sp4(obj, (byte) 11);
        }
        pod.j("instance cannot be null");
        return null;
    }

    public final l17 B(s25 s25Var) {
        SparseArray sparseArray = (SparseArray) this.b;
        k35 k35Var = (k35) sparseArray.get(s25Var.a);
        if (k35Var == null) {
            int i = s25Var.b;
            int i2 = s25Var.a;
            long j = s25Var.d;
            String str = s25Var.e;
            k35Var = new k35(s25Var, new l17(i, i2, s25Var.f, s25Var.g, s25Var.h, s25Var.i, j, s25Var.j, str, s25Var.c));
            sparseArray.put(i2, k35Var);
        }
        return k35Var.b;
    }

    public final sp4 C(hw5 hw5Var) {
        qc6 qc6Var = (qc6) this.b;
        LatLng latLng = new LatLng(hw5Var.a, hw5Var.b);
        qc6Var.getClass();
        double d2 = qc6Var.b;
        double d3 = latLng.a;
        qc6Var.b = Math.min(d2, d3);
        qc6Var.c = Math.max(qc6Var.c, d3);
        boolean isNaN = Double.isNaN(qc6Var.d);
        double d4 = latLng.b;
        if (isNaN) {
            qc6Var.d = d4;
            qc6Var.e = d4;
            return this;
        }
        double d5 = qc6Var.d;
        double d6 = qc6Var.e;
        if (d5 > d6 ? !(d5 <= d4 || d4 <= d6) : !(d5 <= d4 && d4 <= d6)) {
            if (((d5 - d4) + 360.0d) % 360.0d < ((d4 - d6) + 360.0d) % 360.0d) {
                qc6Var.d = d4;
                return this;
            }
            qc6Var.e = d4;
        }
        return this;
    }

    public final s25 D(l17 l17Var) {
        k35 k35Var = (k35) ((SparseArray) this.b).get(l17Var.C);
        if (k35Var != null && k35Var.b == l17Var) {
            return k35Var.a;
        }
        return null;
    }

    public final void E(r35 r35Var, j35 j35Var) {
        boolean z;
        s25 s25Var;
        for (int size = ((SparseArray) this.b).size() - 1; size >= 0; size--) {
            k35 k35Var = (k35) ((SparseArray) this.b).valueAt(size);
            s25 s25Var2 = k35Var.a;
            s25 c2 = r35Var.c(s25Var2.a, s25Var2.c);
            if (c2 == null) {
                c2 = r35Var.c(k35Var.a.a, !s25Var.c);
            }
            if (c2 == null) {
                if (!j35Var.c(k35Var.b)) {
                    ((SparseArray) this.b).removeAt(size);
                }
            } else if (c2 != k35Var.a) {
                l17 l17Var = k35Var.b;
                if (TextUtils.equals(l17Var.I, c2.e) && l17Var.H == c2.j && l17Var.D == c2.d) {
                    z = false;
                } else {
                    z = true;
                }
                l17Var.B = c2.b;
                l17Var.D = c2.d;
                l17Var.I = c2.e;
                l17Var.J = c2.f;
                l17Var.E = c2.g;
                l17Var.F = c2.h;
                l17Var.G = c2.i;
                l17Var.H = c2.j;
                if (z) {
                    synchronized (l17Var) {
                        l17Var.V = false;
                        l17Var.W = false;
                        l17Var.m = 0L;
                        l17Var.P = 0L;
                        l17Var.b = c2.c;
                    }
                }
                k35Var.a = c2;
            } else {
                continue;
            }
        }
    }

    @Override
    public final jv6 G0() {
        return null;
    }

    @Override
    public final void I0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        y42 y42Var;
        wg8 wg8Var = (wg8) this.b;
        if (wg8Var.getParentActivity() != null && (y42Var = wg8Var.V0) != null) {
            if (i != 8) {
                if (i == 7) {
                    y42Var.V(true);
                } else {
                    y42Var.X(i);
                    wg8Var.Q1(i);
                    return;
                }
            }
            HashMap<Object, Object> selectedPhotos = wg8Var.V0.s1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = wg8Var.V0.s1.getSelectedPhotosOrder();
            if (!selectedPhotos.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                    l17 l17Var = (l17) selectedPhotos.get(selectedPhotosOrder.get(i4));
                    ?? obj = new Object();
                    String str = l17Var.h;
                    if (str != null) {
                        obj.c = str;
                    } else {
                        obj.c = l17Var.I;
                    }
                    arrayList.add(obj);
                    l17Var.e();
                }
                wg8Var.R1(arrayList);
            }
        }
    }

    @Override
    public final void J1(float f) {
        ytb ytbVar = (ytb) this.b;
        vm8.e(ytbVar.l1).k(String.valueOf(t31.a.indexOf(ytbVar.s0.getCurrentBrush())), f);
        lzb lzbVar = ytbVar.g1;
        lzbVar.c = f;
        ytbVar.y0(lzbVar, null, false);
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final void L() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((i06) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final boolean M0() {
        return false;
    }

    @Override
    public final void O(View view, boolean z) {
        if (z == ((gp8) this.b).b0 && (view instanceof yn8)) {
            yn8 yn8Var = (yn8) view;
            yn8Var.y.c(yn8Var);
        }
    }

    @Override
    public final boolean T(int i) {
        Object obj;
        gp8 gp8Var = (gp8) this.b;
        b17 b17Var = gp8Var.N;
        if (b17Var != null) {
            obj = Integer.valueOf(((l17) b17Var.e.get(i)).C);
        } else {
            obj = ((p17) gp8Var.f.get(i)).B;
        }
        return gp8Var.b.containsKey(obj);
    }

    @Override
    public final boolean b() {
        return !((o08) this.b).Q;
    }

    @Override
    public final Object c(Object obj, Object obj2) {
        return ((k15) this.b).apply(obj2);
    }

    @Override
    public final void d() {
        nt1 nt1Var = (nt1) this.b;
        View view = nt1Var.a;
        if (view != null) {
            view.setPressed(false);
            nt1Var.a.setSelected(false);
        }
        View view2 = nt1Var.n;
        if (view2 != null && !nt1Var.d) {
            view2.callOnClick();
            nt1Var.d = true;
        }
    }

    @Override
    public final void e() {
        ((o08) this.b).y();
    }

    @Override
    public final int e0() {
        return 0;
    }

    @Override
    public final boolean f(xo4 xo4Var) {
        return false;
    }

    @Override
    public final void g(boolean z) {
        gp8 gp8Var = (gp8) this.b;
        gp8Var.a0 = z ? (byte) 1 : (byte) 0;
        if (z) {
            gp8.h0(gp8Var).getView().requestDisallowInterceptTouchEvent(true);
        }
        gp8Var.O.j1(true);
    }

    @Override
    public final float get() {
        ytb ytbVar = (ytb) this.b;
        t31 currentBrush = ytbVar.s0.getCurrentBrush();
        int i = ytbVar.l1;
        if (currentBrush == null) {
            return vm8.e(i).i;
        }
        return vm8.e(i).f(String.valueOf(t31.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override
    public final CharSequence getContentDescription() {
        StringBuilder sb = new StringBuilder();
        qb3 qb3Var = (qb3) this.b;
        sb.append((Object) qb3Var.a.getText());
        sb.append(" ");
        sb.append((Object) qb3Var.b.getText());
        return sb.toString();
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final boolean h1(int i) {
        return true;
    }

    @Override
    public final kxb j(int i, int i2, byte[] bArr) {
        return bxb.d(this, bArr, i2);
    }

    @Override
    public final void j0() {
        cn.x1(((wg8) this.b).fragmentView.findFocus());
    }

    @Override
    public final void k(ArrayList arrayList) {
        ((i06) this.b).e(arrayList, false);
    }

    @Override
    public final void k1(ArrayList arrayList) {
        ne7 ne7Var = (ne7) this.b;
        String str = ne7Var.d0;
        if (str != null) {
            ne7Var.U(str, ne7Var.g0, ne7Var.h0, ne7Var.f0, ne7Var.e0);
        }
    }

    @Override
    public final void l(int i) {
        ((ne7) this.b).f();
    }

    @Override
    public final void n(boolean r9, float r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sp4.n(boolean, float):void");
    }

    @Override
    public final int o(int i) {
        return 0;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        nt1 nt1Var = (nt1) this.b;
        View view = nt1Var.a;
        if (view != null) {
            view.setPressed(true);
            nt1Var.a.setSelected(true);
            nt1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
        boolean z;
        nt1 nt1Var = (nt1) this.b;
        wx1 wx1Var = nt1Var.x;
        if (nt1Var.a != null) {
            wx1Var.o9 = zf0.b(wx1Var, nt1Var.w, wx1Var.p6, wx1Var.c(), wx1Var.Ma);
            o8 o8Var = wx1Var.o9;
            if (o8Var != null) {
                nt1Var.b = o8Var;
                o8Var.setOnDismissListener(new z6(nt1Var, (byte) 3));
                wx1Var.E0.I0();
                wx1Var.G0.R = false;
                ImageView imageView = nt1Var.w;
                wx1Var.Xb(imageView);
                if (imageView != wx1Var.C1) {
                    z = true;
                } else {
                    z = false;
                }
                wx1Var.E6(false, z, 0.3f);
                wx1Var.M7(false);
                gv1 gv1Var = wx1Var.S3;
                if (gv1Var != null) {
                    gv1Var.d(1, true);
                }
                UndoView undoView = wx1Var.R3;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                ju1 ju1Var = wx1Var.e0;
                if (ju1Var != null && ju1Var.getEditField() != null) {
                    wx1Var.e0.getEditField().setAllowDrawCursor(false);
                }
            }
        }
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        View view;
        nt1 nt1Var = (nt1) this.b;
        if (!nt1Var.e && (view = nt1Var.a) != null) {
            view.callOnClick();
            nt1Var.e = true;
            return true;
        }
        return false;
    }

    @Override
    public final boolean p(int i) {
        if (((gp8) this.b).P.d(i) == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean p0() {
        if (cn.G3()) {
            ((ul5) this.b).Y0().k(0L, 33, null, null, null, null);
            return true;
        }
        return true;
    }

    @Override
    public final void q(Object obj) {
        int i;
        Map map = (Map) obj;
        fz4 fz4Var = (fz4) this.b;
        String[] strArr = (String[]) map.keySet().toArray(new String[0]);
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (((Boolean) arrayList.get(i2)).booleanValue()) {
                i = 0;
            } else {
                i = -1;
            }
            iArr[i2] = i;
        }
        bz4 bz4Var = (bz4) fz4Var.F.pollFirst();
        if (bz4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
            return;
        }
        String str = bz4Var.a;
        if (fz4Var.c.u(str) == null) {
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    @Override
    public final void r(vo4 vo4Var, boolean z) {
        eu1 eu1Var = ((o08) this.b).x;
        if (eu1Var != null) {
            eu1Var.E(vo4Var.a);
        }
    }

    @Override
    public final void s(byte[] bArr, int i, int i2, txb txbVar, ly2 ly2Var) {
        boolean z;
        m93 a;
        boolean z2;
        yd8 yd8Var = (yd8) this.b;
        yd8Var.L(i2 + i, bArr);
        yd8Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (yd8Var.a() > 0) {
            if (yd8Var.a() >= 8) {
                z = true;
            } else {
                z = false;
            }
            tjf.e("Incomplete Mp4Webvtt Top Level box header found.", z);
            int m = yd8Var.m() - 8;
            if (yd8Var.m() == 1987343459) {
                CharSequence charSequence = null;
                l93 l93Var = null;
                while (m > 0) {
                    if (m >= 8) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    tjf.e("Incomplete vtt cue box header found.", z2);
                    int m2 = yd8Var.m();
                    int m3 = yd8Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = yd8Var.a;
                    int i4 = yd8Var.b;
                    String str = swc.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    yd8Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        kmd kmdVar = new kmd();
                        lmd.e(str2, kmdVar);
                        l93Var = kmdVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = lmd.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (l93Var != null) {
                    l93Var.a = charSequence;
                    l93Var.b = null;
                    a = l93Var.a();
                } else {
                    Pattern pattern = lmd.a;
                    kmd kmdVar2 = new kmd();
                    kmdVar2.c = charSequence;
                    a = kmdVar2.a().a();
                }
                arrayList.add(a);
            } else {
                yd8Var.O(m);
            }
        }
        ly2Var.accept(new p93(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override
    public final int t() {
        return 2;
    }

    @Override
    public final jv6 t0() {
        return null;
    }

    public final String toString() {
        switch (this.a) {
            case 12:
                awb awbVar = awb.e;
                StringBuffer stringBuffer = new StringBuffer("execution(");
                stringBuffer.append(((la) this.b).m());
                stringBuffer.append(")");
                return stringBuffer.toString();
            default:
                return super.toString();
        }
    }

    @Override
    public final void u(o1 o1Var) {
        o1Var.run();
    }

    public final nc5 v() {
        qc6 qc6Var = (qc6) this.b;
        rjf.j("no included points", !Double.isNaN(qc6Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(qc6Var.b, qc6Var.d), new LatLng(qc6Var.c, qc6Var.e));
        ?? obj = new Object();
        obj.a = latLngBounds;
        return obj;
    }

    public final a77 x() {
        a77 a77Var = (a77) this.b;
        if (a77Var.a != null) {
            if (!Double.isNaN(a77Var.d) && a77Var.d < 0.0d) {
                to6.k("startTime cannot be negative or NaN.");
                return null;
            } else if (!Double.isNaN(a77Var.e)) {
                if (!Double.isNaN(a77Var.f) && a77Var.f >= 0.0d) {
                    return a77Var;
                }
                to6.k("preloadTime cannot be negative or Nan.");
                return null;
            } else {
                to6.k("playbackDuration cannot be NaN.");
                return null;
            }
        }
        to6.k("media cannot be null.");
        return null;
    }

    public final android.view.ViewGroup z(android.app.Activity r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sp4.z(android.app.Activity, int):android.view.ViewGroup");
    }

    @Override
    public final void J() {
    }

    @Override
    public final void g0() {
    }

    @Override
    public final void reset() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void A0(TLRPC.User user) {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void i(int i) {
    }

    @Override
    public final void x0(Object obj) {
    }

    public sp4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public sp4(MediaInfo mediaInfo) {
        this.a = (byte) 20;
        a77 a77Var = new a77(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = a77Var;
        } else {
            to6.k("media cannot be null.");
            throw null;
        }
    }

    public sp4(JSONObject jSONObject) {
        this.a = (byte) 20;
        this.b = new a77(jSONObject);
    }

    @Override
    public final Object mo24get() {
        switch (this.a) {
            case 1:
                fr4 fr4Var = (fr4) ((sp4) this.b).b;
                fr4Var.getClass();
                rra rraVar = rra.a;
                return rra.a(fr4Var);
            default:
                return this.b;
        }
    }

    public sp4(byte b, boolean z) {
        this.a = b;
    }

    public sp4(Context context, la7 la7Var) {
        this.a = (byte) 19;
        ka7 ka7Var = ((ba7) la7Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new w17(context, ka7Var);
        } else {
            this.b = new w17(context, ka7Var);
        }
    }

    @Override
    public final void m(int i, int i2) {
    }

    public sp4(String str, int i, int i2) {
        this.a = (byte) 2;
        this.b = a.b.getSharedPreferences(y50.h(i, i2, str, "_"), 0);
    }

    @Override
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
