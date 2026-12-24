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
public final class up4 implements c2b, le9, u9, gw5, zwa, qo8, o45, ry6, cha, vda, azb, wo4, zd8, u42, yp9 {
    public static up4 c;
    public static up4 d;
    public final byte a;
    public Object b;

    public up4(byte b) {
        this.a = b;
        switch (b) {
            case 13:
                this.b = b16.p();
                return;
            case 22:
                this.b = new ye8();
                return;
            default:
                this.b = new SparseArray();
                return;
        }
    }

    public static up4 A(boolean z) {
        if (z) {
            up4 up4Var = d;
            if (up4Var == null) {
                Point point = cn.q;
                up4 up4Var2 = new up4("pip_round_", point.x, point.y);
                d = up4Var2;
                return up4Var2;
            }
            return up4Var;
        }
        up4 up4Var3 = c;
        if (up4Var3 == null) {
            Point point2 = cn.q;
            up4 up4Var4 = new up4("pip_floating_", point2.x, point2.y);
            c = up4Var4;
            return up4Var4;
        }
        return up4Var3;
    }

    public static up4 y(Object obj) {
        if (obj != null) {
            return new up4(obj, (byte) 11);
        }
        uod.j("instance cannot be null");
        return null;
    }

    public final a27 B(u25 u25Var) {
        SparseArray sparseArray = (SparseArray) this.b;
        m35 m35Var = (m35) sparseArray.get(u25Var.a);
        if (m35Var == null) {
            int i = u25Var.b;
            int i2 = u25Var.a;
            long j = u25Var.d;
            String str = u25Var.e;
            m35Var = new m35(u25Var, new a27(i, i2, u25Var.f, u25Var.g, u25Var.h, u25Var.i, j, u25Var.j, str, u25Var.c));
            sparseArray.put(i2, m35Var);
        }
        return m35Var.b;
    }

    public final up4 C(lw5 lw5Var) {
        tc6 tc6Var = (tc6) this.b;
        LatLng latLng = new LatLng(lw5Var.a, lw5Var.b);
        tc6Var.getClass();
        double d2 = tc6Var.b;
        double d3 = latLng.a;
        tc6Var.b = Math.min(d2, d3);
        tc6Var.c = Math.max(tc6Var.c, d3);
        boolean isNaN = Double.isNaN(tc6Var.d);
        double d4 = latLng.b;
        if (isNaN) {
            tc6Var.d = d4;
            tc6Var.e = d4;
            return this;
        }
        double d5 = tc6Var.d;
        double d6 = tc6Var.e;
        if (d5 > d6 ? !(d5 <= d4 || d4 <= d6) : !(d5 <= d4 && d4 <= d6)) {
            if (((d5 - d4) + 360.0d) % 360.0d < ((d4 - d6) + 360.0d) % 360.0d) {
                tc6Var.d = d4;
                return this;
            }
            tc6Var.e = d4;
        }
        return this;
    }

    public final u25 D(a27 a27Var) {
        m35 m35Var = (m35) ((SparseArray) this.b).get(a27Var.C);
        if (m35Var != null && m35Var.b == a27Var) {
            return m35Var.a;
        }
        return null;
    }

    public final void E(t35 t35Var, l35 l35Var) {
        boolean z;
        u25 u25Var;
        for (int size = ((SparseArray) this.b).size() - 1; size >= 0; size--) {
            m35 m35Var = (m35) ((SparseArray) this.b).valueAt(size);
            u25 u25Var2 = m35Var.a;
            u25 c2 = t35Var.c(u25Var2.a, u25Var2.c);
            if (c2 == null) {
                c2 = t35Var.c(m35Var.a.a, !u25Var.c);
            }
            if (c2 == null) {
                if (!l35Var.d(m35Var.b)) {
                    ((SparseArray) this.b).removeAt(size);
                }
            } else if (c2 != m35Var.a) {
                a27 a27Var = m35Var.b;
                if (TextUtils.equals(a27Var.I, c2.e) && a27Var.H == c2.j && a27Var.D == c2.d) {
                    z = false;
                } else {
                    z = true;
                }
                a27Var.B = c2.b;
                a27Var.D = c2.d;
                a27Var.I = c2.e;
                a27Var.J = c2.f;
                a27Var.E = c2.g;
                a27Var.F = c2.h;
                a27Var.G = c2.i;
                a27Var.H = c2.j;
                if (z) {
                    synchronized (a27Var) {
                        a27Var.V = false;
                        a27Var.W = false;
                        a27Var.m = 0L;
                        a27Var.P = 0L;
                        a27Var.b = c2.c;
                    }
                }
                m35Var.a = c2;
            } else {
                continue;
            }
        }
    }

    @Override
    public final mv6 H0() {
        return null;
    }

    @Override
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        a52 a52Var;
        wh8 wh8Var = (wh8) this.b;
        if (wh8Var.getParentActivity() != null && (a52Var = wh8Var.V0) != null) {
            if (i != 8) {
                if (i == 7) {
                    a52Var.V(true);
                } else {
                    a52Var.X(i);
                    wh8Var.Q1(i);
                    return;
                }
            }
            HashMap<Object, Object> selectedPhotos = wh8Var.V0.s1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = wh8Var.V0.s1.getSelectedPhotosOrder();
            if (!selectedPhotos.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                    a27 a27Var = (a27) selectedPhotos.get(selectedPhotosOrder.get(i4));
                    ?? obj = new Object();
                    String str = a27Var.h;
                    if (str != null) {
                        obj.c = str;
                    } else {
                        obj.c = a27Var.I;
                    }
                    arrayList.add(obj);
                    a27Var.e();
                }
                wh8Var.R1(arrayList);
            }
        }
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final void K1(float f) {
        xub xubVar = (xub) this.b;
        vn8.e(xubVar.l1).k(String.valueOf(v31.a.indexOf(xubVar.s0.getCurrentBrush())), f);
        s0c s0cVar = xubVar.g1;
        s0cVar.c = f;
        xubVar.y0(s0cVar, null, false);
    }

    @Override
    public final void L() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((m06) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final boolean N0() {
        return false;
    }

    @Override
    public final void O(View view, boolean z) {
        if (z == ((gq8) this.b).b0 && (view instanceof yo8)) {
            yo8 yo8Var = (yo8) view;
            yo8Var.y.c(yo8Var);
        }
    }

    @Override
    public final boolean T(int i) {
        Object obj;
        gq8 gq8Var = (gq8) this.b;
        q17 q17Var = gq8Var.N;
        if (q17Var != null) {
            obj = Integer.valueOf(((a27) q17Var.e.get(i)).C);
        } else {
            obj = ((e27) gq8Var.f.get(i)).B;
        }
        return gq8Var.b.containsKey(obj);
    }

    @Override
    public final boolean b() {
        return !((c18) this.b).Q;
    }

    @Override
    public final Object c(Object obj, Object obj2) {
        return ((m15) this.b).apply(obj2);
    }

    @Override
    public final void d() {
        pt1 pt1Var = (pt1) this.b;
        View view = pt1Var.a;
        if (view != null) {
            view.setPressed(false);
            pt1Var.a.setSelected(false);
        }
        View view2 = pt1Var.n;
        if (view2 != null && !pt1Var.d) {
            view2.callOnClick();
            pt1Var.d = true;
        }
    }

    @Override
    public final void e() {
        ((c18) this.b).y();
    }

    @Override
    public final boolean f(zo4 zo4Var) {
        return false;
    }

    @Override
    public final int f0() {
        return 0;
    }

    @Override
    public final void g(boolean z) {
        gq8 gq8Var = (gq8) this.b;
        gq8Var.a0 = z ? (byte) 1 : (byte) 0;
        if (z) {
            gq8.h0(gq8Var).getView().requestDisallowInterceptTouchEvent(true);
        }
        gq8Var.O.j1(true);
    }

    @Override
    public final float get() {
        xub xubVar = (xub) this.b;
        v31 currentBrush = xubVar.s0.getCurrentBrush();
        int i = xubVar.l1;
        if (currentBrush == null) {
            return vn8.e(i).i;
        }
        return vn8.e(i).f(String.valueOf(v31.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override
    public final CharSequence getContentDescription() {
        StringBuilder sb = new StringBuilder();
        sb3 sb3Var = (sb3) this.b;
        sb.append((Object) sb3Var.a.getText());
        sb.append(" ");
        sb.append((Object) sb3Var.b.getText());
        return sb.toString();
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final boolean i1(int i) {
        return true;
    }

    @Override
    public final pyb j(int i, int i2, byte[] bArr) {
        return xyb.d(this, bArr, i2);
    }

    @Override
    public final void k(ArrayList arrayList) {
        ((m06) this.b).e(arrayList, false);
    }

    @Override
    public final void k0() {
        cn.x1(((wh8) this.b).fragmentView.findFocus());
    }

    @Override
    public final void l(int i) {
        ((cf7) this.b).f();
    }

    @Override
    public final void l1(ArrayList arrayList) {
        cf7 cf7Var = (cf7) this.b;
        String str = cf7Var.d0;
        if (str != null) {
            cf7Var.U(str, cf7Var.g0, cf7Var.h0, cf7Var.f0, cf7Var.e0);
        }
    }

    @Override
    public final void n(boolean r9, float r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.up4.n(boolean, float):void");
    }

    @Override
    public final int o(int i) {
        return 0;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        pt1 pt1Var = (pt1) this.b;
        View view = pt1Var.a;
        if (view != null) {
            view.setPressed(true);
            pt1Var.a.setSelected(true);
            pt1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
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
        pt1 pt1Var = (pt1) this.b;
        yx1 yx1Var = pt1Var.x;
        if (pt1Var.a != null) {
            yx1Var.o9 = zf0.b(yx1Var, pt1Var.w, yx1Var.p6, yx1Var.c(), yx1Var.Ma);
            o8 o8Var = yx1Var.o9;
            if (o8Var != null) {
                pt1Var.b = o8Var;
                o8Var.setOnDismissListener(new z6(pt1Var, (byte) 3));
                yx1Var.E0.I0();
                yx1Var.G0.R = false;
                ImageView imageView = pt1Var.w;
                yx1Var.Wb(imageView);
                if (imageView != yx1Var.C1) {
                    z = true;
                } else {
                    z = false;
                }
                yx1Var.E6(false, z, 0.3f);
                yx1Var.M7(false);
                iv1 iv1Var = yx1Var.S3;
                if (iv1Var != null) {
                    iv1Var.d(1, true);
                }
                UndoView undoView = yx1Var.R3;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                lu1 lu1Var = yx1Var.e0;
                if (lu1Var != null && lu1Var.getEditField() != null) {
                    yx1Var.e0.getEditField().setAllowDrawCursor(false);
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
        pt1 pt1Var = (pt1) this.b;
        if (!pt1Var.e && (view = pt1Var.a) != null) {
            view.callOnClick();
            pt1Var.e = true;
            return true;
        }
        return false;
    }

    @Override
    public final boolean p(int i) {
        if (((gq8) this.b).P.d(i) == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void q(Object obj) {
        int i;
        Map map = (Map) obj;
        hz4 hz4Var = (hz4) this.b;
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
        dz4 dz4Var = (dz4) hz4Var.F.pollFirst();
        if (dz4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
            return;
        }
        String str = dz4Var.a;
        if (hz4Var.c.u(str) == null) {
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    @Override
    public final boolean q0() {
        if (cn.G3()) {
            ((yl5) this.b).Y0().k(0L, 33, null, null, null, null);
            return true;
        }
        return true;
    }

    @Override
    public final void r(xo4 xo4Var, boolean z) {
        gu1 gu1Var = ((c18) this.b).x;
        if (gu1Var != null) {
            gu1Var.E(xo4Var.a);
        }
    }

    @Override
    public final void s(byte[] bArr, int i, int i2, zyb zybVar, ny2 ny2Var) {
        boolean z;
        o93 a;
        boolean z2;
        ye8 ye8Var = (ye8) this.b;
        ye8Var.L(i2 + i, bArr);
        ye8Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (ye8Var.a() > 0) {
            if (ye8Var.a() >= 8) {
                z = true;
            } else {
                z = false;
            }
            alf.e("Incomplete Mp4Webvtt Top Level box header found.", z);
            int m = ye8Var.m() - 8;
            if (ye8Var.m() == 1987343459) {
                CharSequence charSequence = null;
                n93 n93Var = null;
                while (m > 0) {
                    if (m >= 8) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    alf.e("Incomplete vtt cue box header found.", z2);
                    int m2 = ye8Var.m();
                    int m3 = ye8Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = ye8Var.a;
                    int i4 = ye8Var.b;
                    String str = ayc.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    ye8Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        snd sndVar = new snd();
                        tnd.e(str2, sndVar);
                        n93Var = sndVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = tnd.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (n93Var != null) {
                    n93Var.a = charSequence;
                    n93Var.b = null;
                    a = n93Var.a();
                } else {
                    Pattern pattern = tnd.a;
                    snd sndVar2 = new snd();
                    sndVar2.c = charSequence;
                    a = sndVar2.a().a();
                }
                arrayList.add(a);
            } else {
                ye8Var.O(m);
            }
        }
        ny2Var.accept(new r93(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override
    public final int t() {
        return 2;
    }

    public final String toString() {
        switch (this.a) {
            case 12:
                ywb ywbVar = ywb.e;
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

    @Override
    public final mv6 u0() {
        return null;
    }

    public final qc5 v() {
        tc6 tc6Var = (tc6) this.b;
        zkf.j("no included points", !Double.isNaN(tc6Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(tc6Var.b, tc6Var.d), new LatLng(tc6Var.c, tc6Var.e));
        ?? obj = new Object();
        obj.a = latLngBounds;
        return obj;
    }

    public final p77 x() {
        p77 p77Var = (p77) this.b;
        if (p77Var.a != null) {
            if (!Double.isNaN(p77Var.d) && p77Var.d < 0.0d) {
                wo6.j("startTime cannot be negative or NaN.");
                return null;
            } else if (!Double.isNaN(p77Var.e)) {
                if (!Double.isNaN(p77Var.f) && p77Var.f >= 0.0d) {
                    return p77Var;
                }
                wo6.j("preloadTime cannot be negative or Nan.");
                return null;
            } else {
                wo6.j("playbackDuration cannot be NaN.");
                return null;
            }
        }
        wo6.j("media cannot be null.");
        return null;
    }

    public final android.view.ViewGroup z(android.app.Activity r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.up4.z(android.app.Activity, int):android.view.ViewGroup");
    }

    @Override
    public final void J() {
    }

    @Override
    public final void h0() {
    }

    @Override
    public final void reset() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void B0(TLRPC.User user) {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void i(int i) {
    }

    @Override
    public final void y0(Object obj) {
    }

    public up4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public up4(MediaInfo mediaInfo) {
        this.a = (byte) 20;
        p77 p77Var = new p77(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = p77Var;
        } else {
            wo6.j("media cannot be null.");
            throw null;
        }
    }

    public up4(JSONObject jSONObject) {
        this.a = (byte) 20;
        this.b = new p77(jSONObject);
    }

    @Override
    public final Object mo24get() {
        switch (this.a) {
            case 1:
                hr4 hr4Var = (hr4) ((up4) this.b).b;
                hr4Var.getClass();
                rsa rsaVar = rsa.a;
                return rsa.a(hr4Var);
            default:
                return this.b;
        }
    }

    public up4(byte b, boolean z) {
        this.a = b;
    }

    public up4(Context context, ab7 ab7Var) {
        this.a = (byte) 19;
        za7 za7Var = ((qa7) ab7Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new k27(context, za7Var);
        } else {
            this.b = new k27(context, za7Var);
        }
    }

    @Override
    public final void m(int i, int i2) {
    }

    public up4(String str, int i, int i2) {
        this.a = (byte) 2;
        this.b = a.b.getSharedPreferences(y50.h(i, i2, str, "_"), 0);
    }

    @Override
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
