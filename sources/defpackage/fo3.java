package defpackage;

import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;
public final class fo3 implements ko3, goa, l19, r9, um5, sc1, qm5, hf9, uv7, rd8, uz9, mkc, j70 {
    public final byte a;
    public Object b;

    public fo3(byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new HashMap();
                return;
            case 6:
                this.b = new SparseArray();
                return;
            case 11:
                this.b = new m28(10);
                return;
            case 15:
                this.b = Collections.newSetFromMap(new WeakHashMap());
                return;
            case 28:
                this.b = new m25((byte) 23);
                return;
            default:
                this.b = new gl6();
                return;
        }
    }

    public static void O(String str, TreeMap treeMap) {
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

    public static fo3 x(Object obj) {
        if (obj != null) {
            return new fo3(obj, (byte) 12);
        }
        s5d.j("instance cannot be null");
        return null;
    }

    public static eb6 z(Looper looper, Object obj, String str) {
        w1f.i(obj, "Listener must not be null");
        w1f.i(looper, "Looper must not be null");
        return new eb6(looper, obj, str);
    }

    public final defpackage.vn3 A(defpackage.ni2 r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fo3.A(ni2):vn3");
    }

    public final sr6 B(lv4 lv4Var) {
        SparseArray sparseArray = (SparseArray) this.b;
        dw4 dw4Var = (dw4) sparseArray.get(lv4Var.a);
        if (dw4Var == null) {
            int i = lv4Var.b;
            int i2 = lv4Var.a;
            long j = lv4Var.d;
            String str = lv4Var.e;
            dw4Var = new dw4(lv4Var, new sr6(i, i2, lv4Var.f, lv4Var.g, lv4Var.h, lv4Var.i, j, lv4Var.j, str, lv4Var.c));
            sparseArray.put(i2, dw4Var);
        }
        return dw4Var.b;
    }

    public final SparseIntArray C(long j) {
        return (SparseIntArray) ((gl6) this.b).f(j);
    }

    @Override
    public final long D() {
        return ((tg8) this.b).getCaptionsTrimStart();
    }

    @Override
    public final void E(int i, int i2) {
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
    public final void F(yc1 yc1Var) {
        ((tg8) this.b).a0(yc1Var);
    }

    @Override
    public final void G() {
        ((ProfileActivity) this.b).presentFragment(new g70());
        dismiss();
    }

    @Override
    public final void H(long j) {
        z74 z74Var;
        PhotoViewer photoViewer = ((tg8) this.b).j2;
        okc okcVar = photoViewer.G2;
        if (okcVar != null && (z74Var = okcVar.d) != null && z74Var.c0()) {
            photoViewer.G2.o0(j);
        }
    }

    public final lv4 J(sr6 sr6Var) {
        dw4 dw4Var = (dw4) ((SparseArray) this.b).get(sr6Var.C);
        if (dw4Var != null && dw4Var.b == sr6Var) {
            return dw4Var.a;
        }
        return null;
    }

    @Override
    public final void K(p54 p54Var) {
        ((tg8) this.b).t0(p54Var);
    }

    public final void L(Exception exc) {
        p pVar = (p) this.b;
        if (pVar.R0) {
            return;
        }
        pVar.M0(true, false);
        pVar.I0(false);
        if (!(exc instanceof f1) && !(exc instanceof g1)) {
            ij.t0(exc.getMessage(), pVar);
        } else {
            ij.t0(ve6.M0(2131747123, null), pVar);
        }
    }

    public final void N(dz6 dz6Var, iy6 iy6Var, ArrayList arrayList) {
        q25 q25Var = (q25) this.b;
        if (dz6Var == q25Var.y && iy6Var != null) {
            mz6 mz6Var = q25Var.x.a;
            String d = iy6Var.d();
            nz6 nz6Var = new nz6(mz6Var, d, q25Var.b(mz6Var, d), false);
            nz6Var.i(iy6Var);
            if (q25Var.d != nz6Var) {
                q25Var.h(q25Var, nz6Var, q25Var.y, 3, q25Var.x, arrayList);
                q25Var.x = null;
                q25Var.y = null;
            }
        } else if (dz6Var == q25Var.e) {
            if (iy6Var != null) {
                q25Var.n(q25Var.d, iy6Var);
            }
            q25Var.d.n(arrayList);
        }
    }

    public final defpackage.gj7 P(defpackage.ic3 r17, defpackage.uo5 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fo3.P(ic3, uo5, int):gj7");
    }

    public final void R() {
        ac9 ac9Var = (ac9) this.b;
        ac9Var.getClass();
        try {
            qqd qqdVar = (qqd) ac9Var.b;
            Parcel R = qqdVar.R();
            int i = brd.a;
            R.writeInt(0);
            qqdVar.V(R, 2);
        } catch (RemoteException e) {
            s5d.k(e);
        }
    }

    public final void S() {
        ac9 ac9Var = (ac9) this.b;
        ac9Var.getClass();
        try {
            qqd qqdVar = (qqd) ac9Var.b;
            Parcel R = qqdVar.R();
            int i = brd.a;
            R.writeInt(0);
            qqdVar.V(R, 3);
        } catch (RemoteException e) {
            s5d.k(e);
        }
    }

    public final void T() {
        ac9 ac9Var = (ac9) this.b;
        ac9Var.getClass();
        try {
            qqd qqdVar = (qqd) ac9Var.b;
            Parcel R = qqdVar.R();
            int i = brd.a;
            R.writeInt(0);
            qqdVar.V(R, 1);
        } catch (RemoteException e) {
            s5d.k(e);
        }
    }

    public final void U(kw4 kw4Var, cw4 cw4Var) {
        boolean z;
        lv4 lv4Var;
        for (int size = ((SparseArray) this.b).size() - 1; size >= 0; size--) {
            dw4 dw4Var = (dw4) ((SparseArray) this.b).valueAt(size);
            lv4 lv4Var2 = dw4Var.a;
            lv4 c = kw4Var.c(lv4Var2.a, lv4Var2.c);
            if (c == null) {
                c = kw4Var.c(dw4Var.a.a, !lv4Var.c);
            }
            if (c == null) {
                if (!cw4Var.c(dw4Var.b)) {
                    ((SparseArray) this.b).removeAt(size);
                }
            } else if (c != dw4Var.a) {
                sr6 sr6Var = dw4Var.b;
                if (TextUtils.equals(sr6Var.I, c.e) && sr6Var.H == c.j && sr6Var.D == c.d) {
                    z = false;
                } else {
                    z = true;
                }
                sr6Var.B = c.b;
                sr6Var.D = c.d;
                sr6Var.I = c.e;
                sr6Var.J = c.f;
                sr6Var.E = c.g;
                sr6Var.F = c.h;
                sr6Var.G = c.i;
                sr6Var.H = c.j;
                if (z) {
                    synchronized (sr6Var) {
                        sr6Var.V = false;
                        sr6Var.W = false;
                        sr6Var.m = 0L;
                        sr6Var.P = 0L;
                        sr6Var.b = c.c;
                    }
                }
                dw4Var.a = c;
            } else {
                continue;
            }
        }
    }

    public final void V(ql5 ql5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list != null && (str = (String) list.get(0)) != null && str.length() != 0) {
            synchronized (((i4d) this.b).c) {
            }
            throw new ay7(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), ql5Var);
        }
    }

    @Override
    public final void a(float f) {
        be8 be8Var = (be8) this.b;
        ae8[] ae8VarArr = be8Var.n;
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i != 0 || ae8VarArr[1].getVisibility() == 0) {
            if (be8Var.w) {
                ae8 ae8Var = ae8VarArr[0];
                ae8Var.setTranslationX((-f) * ae8Var.getMeasuredWidth());
                ae8VarArr[1].setTranslationX(ae8VarArr[0].getMeasuredWidth() - (f * ae8VarArr[0].getMeasuredWidth()));
            } else {
                ae8 ae8Var2 = ae8VarArr[0];
                ae8Var2.setTranslationX(ae8Var2.getMeasuredWidth() * f);
                ae8VarArr[1].setTranslationX((f * ae8VarArr[0].getMeasuredWidth()) - ae8VarArr[0].getMeasuredWidth());
            }
            if (i == 0) {
                ae8 ae8Var3 = ae8VarArr[0];
                ae8VarArr[0] = ae8VarArr[1];
                ae8VarArr[1] = ae8Var3;
                ae8Var3.setVisibility(8);
            }
        }
    }

    @Override
    public final void b() {
        fc8 fc8Var = (fc8) this.b;
        int size = fc8Var.b.size();
        sb sbVar = fc8Var.T;
        if (size == 0) {
            sbVar.setPivotX(0.0f);
            fc8Var.T.setPivotY(0.0f);
            fc8Var.a0(false);
            return;
        }
        sbVar.invalidate();
        fc8Var.a0(true);
    }

    @Override
    public final void c(int i, boolean z) {
        boolean z2;
        be8 be8Var = (be8) this.b;
        ae8[] ae8VarArr = be8Var.n;
        if (ae8VarArr[0].e == i) {
            return;
        }
        if (i == be8Var.h.getFirstTabId()) {
            z2 = true;
        } else {
            z2 = false;
        }
        be8Var.e = z2;
        ae8 ae8Var = ae8VarArr[1];
        ae8Var.e = i;
        ae8Var.setVisibility(0);
        be8Var.n0(true);
        be8Var.w = z;
        r7 r7Var = be8Var.c;
        if (i == 0) {
            r7Var.setSearchFieldHint(ve6.M0(2131745481, null));
        } else {
            r7Var.setSearchFieldHint(ve6.M0(2131745484, null));
        }
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final void dismiss() {
        ((ProfileActivity) this.b).T0.U(null, null);
    }

    @Override
    public final void f(boolean z) {
        tg8 tg8Var = (tg8) this.b;
        PhotoViewer photoViewer = tg8Var.j2;
        okc okcVar = photoViewer.G2;
        if (okcVar != null) {
            if (z) {
                if (okcVar.c0()) {
                    tg8Var.i2 = true;
                    photoViewer.m();
                    photoViewer.G2.f0();
                }
            } else if (tg8Var.i2) {
                tg8Var.i2 = false;
                if (!photoViewer.H2 && !photoViewer.T0()) {
                    photoViewer.G2.g0();
                }
            }
        }
    }

    @Override
    public final void g() {
        switch (this.a) {
            case 18:
                sg8 sg8Var = (sg8) this.b;
                sg8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new dh4(sg8Var, (byte) 28)).setInterpolator(q53.h);
                return;
            default:
                return;
        }
    }

    @Override
    public final Object mo15get() {
        switch (this.a) {
            case 4:
                ik4 ik4Var = (ik4) ((fo3) this.b).b;
                ik4Var.getClass();
                sea seaVar = sea.a;
                return sea.a(ik4Var);
            default:
                return this.b;
        }
    }

    @Override
    public final void h(Editable editable) {
        fc8 fc8Var = (fc8) this.b;
        uv3 uv3Var = fc8Var.P;
        fc8Var.a = editable;
        uv3Var.setText(editable);
    }

    @Override
    public final void i() {
        switch (this.a) {
            case 18:
                return;
            default:
                sb sbVar = ((yfb) this.b).F0;
                if (sbVar != null) {
                    sbVar.invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final FrameLayout j() {
        return ((tg8) this.b).j2.f0;
    }

    @Override
    public final void k(Object obj) {
        int i;
        Map map = (Map) obj;
        js4 js4Var = (js4) this.b;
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
        fs4 fs4Var = (fs4) js4Var.F.pollFirst();
        if (fs4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
            return;
        }
        String str = fs4Var.a;
        if (js4Var.c.n(str) == null) {
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    @Override
    public final ysb l() {
        return ((tg8) this.b).G1;
    }

    @Override
    public final yc1 m() {
        return ((tg8) this.b).c0();
    }

    @Override
    public final void n() {
        switch (this.a) {
            case 18:
                return;
            default:
                yfb yfbVar = (yfb) this.b;
                if (yfbVar.S0) {
                    yfbVar.S0 = false;
                    return;
                }
                yfbVar.a1.b(1);
                yfbVar.s((h11) h11.a.get(0));
                return;
        }
    }

    @Override
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((pg6) this.b).m(location);
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        dr8 dr8Var = (dr8) this.b;
        cr8 cr8Var = dr8Var.M;
        gl.r(cr8Var);
        okc okcVar = dr8Var.E;
        if (okcVar != null && okcVar.c0()) {
            gl.d3(cr8Var);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((dr8) this.b).h();
    }

    @Override
    public final yc1 p() {
        t16 t16Var = ((tg8) this.b).P0;
        for (int i = 0; i < t16Var.getChildCount(); i++) {
            if (t16Var.getChildAt(i) instanceof yc1) {
                return (yc1) t16Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override
    public final long q() {
        return ((tg8) this.b).getCaptionsVideoPosition();
    }

    @Override
    public final e8d q0(View view, e8d e8dVar) {
        aa7 aa7Var = (aa7) this.b;
        lt5 I0 = gl.I0(e8dVar, false);
        aa7Var.d = I0;
        aa7Var.G.setPadding(I0.a, I0.b, I0.c, I0.d);
        aa7Var.F.requestLayout();
        return e8d.b;
    }

    @Override
    public final boolean r() {
        boolean z;
        switch (this.a) {
            case 18:
                return true;
            default:
                yfb yfbVar = (yfb) this.b;
                if (yfbVar.z0 == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    yfbVar.C0(null, true);
                }
                return z;
        }
    }

    @Override
    public final void s(int i, boolean z, boolean z2) {
        fc8 fc8Var = (fc8) this.b;
        fc8Var.removeSelfFromStack();
        if (!z) {
            fc8Var.Z(fc8Var.b, fc8Var.c, z2, i);
        }
    }

    @Override
    public final FrameLayout t() {
        return (tg8) this.b;
    }

    public final void u(StringBuilder sb, Iterator it) {
        yd3 yd3Var = (yd3) this.b;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(yd3.f(entry.getKey()));
            sb.append("=");
            sb.append(yd3.f(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) yd3Var.b);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(yd3.f(entry2.getKey()));
                sb.append("=");
                sb.append(yd3.f(entry2.getValue()));
            }
        }
    }

    @Override
    public final void v() {
        switch (this.a) {
            case 18:
                sg8 sg8Var = (sg8) this.b;
                sg8Var.b.a.i();
                sg8Var.x.setViewHidden(false);
                PhotoViewer photoViewer = sg8Var.L;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.g2(true, true);
                return;
            default:
                yfb yfbVar = (yfb) this.b;
                yfbVar.t0.a.i();
                yfbVar.T0.setViewHidden(false);
                return;
        }
    }

    @Override
    public final void w() {
        switch (this.a) {
            case 18:
                ((sg8) this.b).x.setViewHidden(true);
                return;
            default:
                yfb yfbVar = (yfb) this.b;
                if (yfbVar.z0 != null) {
                    yfbVar.C0(null, true);
                }
                yfbVar.T0.setViewHidden(true);
                return;
        }
    }

    @Override
    public final boolean w0(int i, View view) {
        return false;
    }

    @Override
    public final long y() {
        return ((tg8) this.b).getCaptionsTrimEnd();
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    private final void I() {
    }

    private final void M() {
    }

    private final void Q() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void o() {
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
    public final void onError(okc okcVar, Exception exc) {
    }

    public fo3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public fo3(byte b, boolean z) {
        this.a = b;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
