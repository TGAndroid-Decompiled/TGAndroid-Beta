package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.SurfaceTexture;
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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
public final class br4 implements tc9, u9, zu5, jva, en8, k35, hx6, mfa, hca, ywb, rn4, kc8, x32, fo9, chd, zzc, lza {
    public final byte a;
    public Object b;

    public br4(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.b = uz5.p();
                return;
            case 19:
                this.b = new jd8();
                return;
            case 27:
                this.b = new Paint(2);
                return;
            default:
                this.b = new SparseArray();
                return;
        }
    }

    public final p07 A(q15 q15Var) {
        SparseArray sparseArray = (SparseArray) this.b;
        i25 i25Var = (i25) sparseArray.get(q15Var.a);
        if (i25Var == null) {
            int i = q15Var.b;
            int i2 = q15Var.a;
            long j = q15Var.d;
            String str = q15Var.e;
            i25Var = new i25(q15Var, new p07(i, i2, q15Var.f, q15Var.g, q15Var.h, q15Var.i, j, q15Var.j, str, q15Var.c));
            sparseArray.put(i2, i25Var);
        }
        return i25Var.b;
    }

    @Override
    public final cu6 A0() {
        return null;
    }

    public final br4 B(ev5 ev5Var) {
        kb6 kb6Var = (kb6) this.b;
        LatLng latLng = new LatLng(ev5Var.a, ev5Var.b);
        kb6Var.getClass();
        double d = kb6Var.b;
        double d2 = latLng.a;
        kb6Var.b = Math.min(d, d2);
        kb6Var.c = Math.max(kb6Var.c, d2);
        boolean isNaN = Double.isNaN(kb6Var.d);
        double d3 = latLng.b;
        if (isNaN) {
            kb6Var.d = d3;
            kb6Var.e = d3;
            return this;
        }
        double d4 = kb6Var.d;
        double d5 = kb6Var.e;
        if (d4 > d5 ? !(d4 <= d3 || d3 <= d5) : !(d4 <= d3 && d3 <= d5)) {
            if (((d4 - d3) + 360.0d) % 360.0d < ((d3 - d5) + 360.0d) % 360.0d) {
                kb6Var.d = d3;
                return this;
            }
            kb6Var.e = d3;
        }
        return this;
    }

    @Override
    public final boolean B1(int i) {
        return true;
    }

    public final q15 C(p07 p07Var) {
        i25 i25Var = (i25) ((SparseArray) this.b).get(p07Var.C);
        if (i25Var != null && i25Var.b == p07Var) {
            return i25Var.a;
        }
        return null;
    }

    public final void D(p25 p25Var, h25 h25Var) {
        boolean z;
        q15 q15Var;
        for (int size = ((SparseArray) this.b).size() - 1; size >= 0; size--) {
            i25 i25Var = (i25) ((SparseArray) this.b).valueAt(size);
            q15 q15Var2 = i25Var.a;
            q15 c = p25Var.c(q15Var2.a, q15Var2.c);
            if (c == null) {
                c = p25Var.c(i25Var.a.a, !q15Var.c);
            }
            if (c == null) {
                if (!h25Var.d(i25Var.b)) {
                    ((SparseArray) this.b).removeAt(size);
                }
            } else if (c != i25Var.a) {
                p07 p07Var = i25Var.b;
                if (TextUtils.equals(p07Var.I, c.e) && p07Var.H == c.j && p07Var.D == c.d) {
                    z = false;
                } else {
                    z = true;
                }
                p07Var.B = c.b;
                p07Var.D = c.d;
                p07Var.I = c.e;
                p07Var.J = c.f;
                p07Var.E = c.g;
                p07Var.F = c.h;
                p07Var.G = c.i;
                p07Var.H = c.j;
                if (z) {
                    synchronized (p07Var) {
                        p07Var.V = false;
                        p07Var.W = false;
                        p07Var.m = 0L;
                        p07Var.P = 0L;
                        p07Var.b = c.c;
                    }
                }
                i25Var.a = c;
            } else {
                continue;
            }
        }
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void G0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        d42 d42Var;
        lg8 lg8Var = (lg8) this.b;
        if (lg8Var.getParentActivity() != null && (d42Var = lg8Var.V0) != null) {
            if (i != 8) {
                if (i == 7) {
                    d42Var.V(true);
                } else {
                    d42Var.X(i);
                    lg8Var.Q1(i);
                    return;
                }
            }
            HashMap<Object, Object> selectedPhotos = lg8Var.V0.s1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = lg8Var.V0.s1.getSelectedPhotosOrder();
            if (!selectedPhotos.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                    p07 p07Var = (p07) selectedPhotos.get(selectedPhotosOrder.get(i4));
                    ?? obj = new Object();
                    String str = p07Var.h;
                    if (str != null) {
                        obj.c = str;
                    } else {
                        obj.c = p07Var.I;
                    }
                    arrayList.add(obj);
                    p07Var.e();
                }
                lg8Var.R1(arrayList);
            }
        }
    }

    @Override
    public final boolean J0() {
        return false;
    }

    @Override
    public final void O() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((fz5) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void P(View view, boolean z) {
        if (z == ((so8) this.b).b0 && (view instanceof mn8)) {
            mn8 mn8Var = (mn8) view;
            mn8Var.y.c(mn8Var);
        }
    }

    @Override
    public final boolean U(int i) {
        Object obj;
        so8 so8Var = (so8) this.b;
        f07 f07Var = so8Var.N;
        if (f07Var != null) {
            obj = Integer.valueOf(((p07) f07Var.e.get(i)).C);
        } else {
            obj = ((t07) so8Var.f.get(i)).B;
        }
        return so8Var.b.containsKey(obj);
    }

    @Override
    public final void V1(ArrayList arrayList) {
        pd7 pd7Var = (pd7) this.b;
        String str = pd7Var.d0;
        if (str != null) {
            pd7Var.U(str, pd7Var.g0, pd7Var.h0, pd7Var.f0, pd7Var.e0);
        }
    }

    @Override
    public final boolean b() {
        return !((pz7) this.b).Q;
    }

    @Override
    public final Object c(Object obj, Object obj2) {
        return ((h05) this.b).apply(obj2);
    }

    @Override
    public final cu6 c1() {
        return null;
    }

    public final hb5 d() {
        kb6 kb6Var = (kb6) this.b;
        mif.j("no included points", !Double.isNaN(kb6Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(kb6Var.b, kb6Var.d), new LatLng(kb6Var.c, kb6Var.e));
        ?? obj = new Object();
        obj.a = latLngBounds;
        return obj;
    }

    @Override
    public final void d1(float f) {
        vsb vsbVar = (vsb) this.b;
        jm8.e(vsbVar.j1).k(String.valueOf(v21.a.indexOf(vsbVar.s0.getCurrentBrush())), f);
        qyb qybVar = vsbVar.e1;
        qybVar.c = f;
        vsbVar.y0(qybVar, null, false);
    }

    @Override
    public final void e() {
        ((pz7) this.b).x();
    }

    @Override
    public final boolean f(un4 un4Var) {
        return false;
    }

    @Override
    public final void g(boolean z) {
        so8 so8Var = (so8) this.b;
        so8Var.a0 = z ? (byte) 1 : (byte) 0;
        if (z) {
            so8.h0(so8Var).getView().requestDisallowInterceptTouchEvent(true);
        }
        so8Var.O.i1(true);
    }

    @Override
    public final int g0() {
        return 0;
    }

    @Override
    public final float get() {
        vsb vsbVar = (vsb) this.b;
        v21 currentBrush = vsbVar.s0.getCurrentBrush();
        int i = vsbVar.j1;
        if (currentBrush == null) {
            return jm8.e(i).i;
        }
        return jm8.e(i).f(String.valueOf(v21.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override
    public final CharSequence getContentDescription() {
        StringBuilder sb = new StringBuilder();
        oa3 oa3Var = (oa3) this.b;
        sb.append((Object) oa3Var.a.getText());
        sb.append(" ");
        sb.append((Object) oa3Var.b.getText());
        return sb.toString();
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final void i(ArrayList arrayList) {
        ((fz5) this.b).e(arrayList, false);
    }

    @Override
    public final owb k(int i, int i2, byte[] bArr) {
        return le9.a(this, bArr, i2);
    }

    @Override
    public final int m(int i) {
        return 0;
    }

    @Override
    public final void n(boolean r9, float r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.br4.n(boolean, float):void");
    }

    @Override
    public final void o(int i) {
        ((pd7) this.b).f();
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        rs1 rs1Var = (rs1) this.b;
        View view = rs1Var.a;
        if (view != null) {
            view.setPressed(true);
            rs1Var.a.setSelected(true);
            rs1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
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
        rs1 rs1Var = (rs1) this.b;
        zw1 zw1Var = rs1Var.x;
        if (rs1Var.a != null) {
            zw1Var.m9 = ze0.b(zw1Var, rs1Var.w, zw1Var.o6, zw1Var.c(), zw1Var.Ka);
            o8 o8Var = zw1Var.m9;
            if (o8Var != null) {
                rs1Var.b = o8Var;
                o8Var.setOnDismissListener(new z6(rs1Var, (byte) 3));
                zw1Var.D0.I0();
                zw1Var.F0.R = false;
                ImageView imageView = rs1Var.w;
                zw1Var.Tb(imageView);
                if (imageView != zw1Var.B1) {
                    z = true;
                } else {
                    z = false;
                }
                zw1Var.E6(false, z, 0.3f);
                zw1Var.K7(false);
                ku1 ku1Var = zw1Var.R3;
                if (ku1Var != null) {
                    ku1Var.d(1, true);
                }
                UndoView undoView = zw1Var.Q3;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                ot1 ot1Var = zw1Var.d0;
                if (ot1Var != null && ot1Var.getEditField() != null) {
                    zw1Var.d0.getEditField().setAllowDrawCursor(false);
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
        rs1 rs1Var = (rs1) this.b;
        if (!rs1Var.e && (view = rs1Var.a) != null) {
            view.callOnClick();
            rs1Var.e = true;
            return true;
        }
        return false;
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        f29 f29Var = (f29) this.b;
        d29 d29Var = f29Var.P;
        cm.r(d29Var);
        b0d b0dVar = f29Var.H;
        if (b0dVar != null && b0dVar.c0()) {
            cm.f3(d29Var);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((f29) this.b).h();
    }

    @Override
    public final void p(sn4 sn4Var, boolean z) {
        jt1 jt1Var = ((pz7) this.b).x;
        if (jt1Var != null) {
            jt1Var.E(sn4Var.a);
        }
    }

    @Override
    public final void q(byte[] bArr, int i, int i2, xwb xwbVar, kx2 kx2Var) {
        boolean z;
        k83 a;
        boolean z2;
        jd8 jd8Var = (jd8) this.b;
        jd8Var.L(i2 + i, bArr);
        jd8Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (jd8Var.a() > 0) {
            if (jd8Var.a() >= 8) {
                z = true;
            } else {
                z = false;
            }
            nif.e("Incomplete Mp4Webvtt Top Level box header found.", z);
            int m = jd8Var.m() - 8;
            if (jd8Var.m() == 1987343459) {
                CharSequence charSequence = null;
                j83 j83Var = null;
                while (m > 0) {
                    if (m >= 8) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    nif.e("Incomplete vtt cue box header found.", z2);
                    int m2 = jd8Var.m();
                    int m3 = jd8Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = jd8Var.a;
                    int i4 = jd8Var.b;
                    String str = ovc.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    jd8Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        dld dldVar = new dld();
                        eld.e(str2, dldVar);
                        j83Var = dldVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = eld.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (j83Var != null) {
                    j83Var.a = charSequence;
                    j83Var.b = null;
                    a = j83Var.a();
                } else {
                    Pattern pattern = eld.a;
                    dld dldVar2 = new dld();
                    dldVar2.c = charSequence;
                    a = dldVar2.a().a();
                }
                arrayList.add(a);
            } else {
                jd8Var.O(m);
            }
        }
        kx2Var.accept(new n83(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override
    public final int r() {
        return 2;
    }

    @Override
    public final boolean r0() {
        if (cm.F3()) {
            ((rk5) this.b).X0().k(0L, 33, null, null, null, null);
            return true;
        }
        return true;
    }

    @Override
    public final void s(Object obj) {
        int i;
        Map map = (Map) obj;
        dy4 dy4Var = (dy4) this.b;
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
        zx4 zx4Var = (zx4) dy4Var.F.pollFirst();
        if (zx4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
            return;
        }
        String str = zx4Var.a;
        if (dy4Var.c.u(str) == null) {
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    @Override
    public final void s0() {
        cm.w1(((lg8) this.b).fragmentView.findFocus());
    }

    @Override
    public final boolean t(int i) {
        if (((so8) this.b).P.d(i) == 0) {
            return true;
        }
        return false;
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                xub xubVar = xub.e;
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
    public final void v(Canvas canvas, qgd qgdVar) {
        Paint paint = (Paint) this.b;
        paint.setAlpha(qgdVar.a);
        canvas.save();
        canvas.concat(qgdVar.c);
        canvas.drawBitmap(qgdVar.h, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    @Override
    public final void x() {
        rs1 rs1Var = (rs1) this.b;
        View view = rs1Var.a;
        if (view != null) {
            view.setPressed(false);
            rs1Var.a.setSelected(false);
        }
        View view2 = rs1Var.n;
        if (view2 != null && !rs1Var.d) {
            view2.callOnClick();
            rs1Var.d = true;
        }
    }

    public final d67 y() {
        d67 d67Var = (d67) this.b;
        if (d67Var.a != null) {
            if (!Double.isNaN(d67Var.d) && d67Var.d < 0.0d) {
                nn6.k("startTime cannot be negative or NaN.");
                return null;
            } else if (!Double.isNaN(d67Var.e)) {
                if (!Double.isNaN(d67Var.f) && d67Var.f >= 0.0d) {
                    return d67Var;
                }
                nn6.k("preloadTime cannot be negative or Nan.");
                return null;
            } else {
                nn6.k("playbackDuration cannot be NaN.");
                return null;
            }
        }
        nn6.k("media cannot be null.");
        return null;
    }

    public final android.view.ViewGroup z(android.app.Activity r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.br4.z(android.app.Activity, int):android.view.ViewGroup");
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void L() {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void reset() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void C0(TLRPC.User user) {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void j(int i) {
    }

    @Override
    public final void onRenderedFirstFrame(pk pkVar) {
    }

    @Override
    public final void onSeekFinished(pk pkVar) {
    }

    @Override
    public final void onSeekStarted(pk pkVar) {
    }

    @Override
    public final void w0(Object obj) {
    }

    @Override
    public final void l(int i, int i2) {
    }

    @Override
    public final void onError(b0d b0dVar, Exception exc) {
    }

    @Override
    public final Object mo4get() {
        aq4 aq4Var = (aq4) ((x16) this.b).a;
        aq4Var.getClass();
        ara araVar = ara.a;
        return ara.a(aq4Var);
    }

    public br4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public br4(MediaInfo mediaInfo) {
        this.a = (byte) 17;
        d67 d67Var = new d67(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = d67Var;
        } else {
            nn6.k("media cannot be null.");
            throw null;
        }
    }

    public br4(JSONObject jSONObject) {
        this.a = (byte) 17;
        this.b = new d67(jSONObject);
    }

    public br4(byte b, boolean z) {
        this.a = b;
    }

    public br4(Context context, o97 o97Var) {
        this.a = (byte) 16;
        n97 n97Var = ((e97) o97Var.a).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new z07(context, n97Var);
        } else {
            this.b = new z07(context, n97Var);
        }
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override
    public final void x0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
