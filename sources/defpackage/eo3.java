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
public final class eo3 implements jo3, eoa, i19, r9, tm5, sc1, pm5, ef9, rv7, od8, rz9, jkc, j70 {
    public final byte a;
    public Object b;

    public eo3(byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new HashMap();
                return;
            case 6:
                this.b = new SparseArray();
                return;
            case 11:
                this.b = new j28(10);
                return;
            case 15:
                this.b = Collections.newSetFromMap(new WeakHashMap());
                return;
            case 28:
                this.b = new l25((byte) 23);
                return;
            default:
                this.b = new fl6();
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

    public static eo3 x(Object obj) {
        if (obj != null) {
            return new eo3(obj, (byte) 12);
        }
        p5d.j("instance cannot be null");
        return null;
    }

    public static eb6 z(Looper looper, Object obj, String str) {
        t1f.i(obj, "Listener must not be null");
        t1f.i(looper, "Looper must not be null");
        return new eb6(looper, obj, str);
    }

    public final defpackage.un3 A(defpackage.ni2 r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eo3.A(ni2):un3");
    }

    public final rr6 B(kv4 kv4Var) {
        SparseArray sparseArray = (SparseArray) this.b;
        cw4 cw4Var = (cw4) sparseArray.get(kv4Var.a);
        if (cw4Var == null) {
            int i = kv4Var.b;
            int i2 = kv4Var.a;
            long j = kv4Var.d;
            String str = kv4Var.e;
            cw4Var = new cw4(kv4Var, new rr6(i, i2, kv4Var.f, kv4Var.g, kv4Var.h, kv4Var.i, j, kv4Var.j, str, kv4Var.c));
            sparseArray.put(i2, cw4Var);
        }
        return cw4Var.b;
    }

    public final SparseIntArray C(long j) {
        return (SparseIntArray) ((fl6) this.b).f(j);
    }

    @Override
    public final long D() {
        return ((qg8) this.b).getCaptionsTrimStart();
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
        ((qg8) this.b).a0(yc1Var);
    }

    @Override
    public final void G() {
        ((ProfileActivity) this.b).presentFragment(new g70());
        dismiss();
    }

    @Override
    public final void H(long j) {
        y74 y74Var;
        PhotoViewer photoViewer = ((qg8) this.b).j2;
        lkc lkcVar = photoViewer.G2;
        if (lkcVar != null && (y74Var = lkcVar.d) != null && y74Var.c0()) {
            photoViewer.G2.o0(j);
        }
    }

    public final kv4 J(rr6 rr6Var) {
        cw4 cw4Var = (cw4) ((SparseArray) this.b).get(rr6Var.C);
        if (cw4Var != null && cw4Var.b == rr6Var) {
            return cw4Var.a;
        }
        return null;
    }

    @Override
    public final void K(o54 o54Var) {
        ((qg8) this.b).s0(o54Var);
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
            ij.t0(ue6.M0(2131747123, null), pVar);
        }
    }

    public final void N(cz6 cz6Var, hy6 hy6Var, ArrayList arrayList) {
        p25 p25Var = (p25) this.b;
        if (cz6Var == p25Var.y && hy6Var != null) {
            lz6 lz6Var = p25Var.x.a;
            String d = hy6Var.d();
            mz6 mz6Var = new mz6(lz6Var, d, p25Var.b(lz6Var, d), false);
            mz6Var.i(hy6Var);
            if (p25Var.d != mz6Var) {
                p25Var.h(p25Var, mz6Var, p25Var.y, 3, p25Var.x, arrayList);
                p25Var.x = null;
                p25Var.y = null;
            }
        } else if (cz6Var == p25Var.e) {
            if (hy6Var != null) {
                p25Var.n(p25Var.d, hy6Var);
            }
            p25Var.d.n(arrayList);
        }
    }

    public final defpackage.fj7 P(defpackage.ic3 r17, defpackage.to5 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eo3.P(ic3, to5, int):fj7");
    }

    public final void R() {
        xb9 xb9Var = (xb9) this.b;
        xb9Var.getClass();
        try {
            nqd nqdVar = (nqd) xb9Var.b;
            Parcel R = nqdVar.R();
            int i = yqd.a;
            R.writeInt(0);
            nqdVar.V(R, 2);
        } catch (RemoteException e) {
            p5d.k(e);
        }
    }

    public final void S() {
        xb9 xb9Var = (xb9) this.b;
        xb9Var.getClass();
        try {
            nqd nqdVar = (nqd) xb9Var.b;
            Parcel R = nqdVar.R();
            int i = yqd.a;
            R.writeInt(0);
            nqdVar.V(R, 3);
        } catch (RemoteException e) {
            p5d.k(e);
        }
    }

    public final void T() {
        xb9 xb9Var = (xb9) this.b;
        xb9Var.getClass();
        try {
            nqd nqdVar = (nqd) xb9Var.b;
            Parcel R = nqdVar.R();
            int i = yqd.a;
            R.writeInt(0);
            nqdVar.V(R, 1);
        } catch (RemoteException e) {
            p5d.k(e);
        }
    }

    public final void U(jw4 jw4Var, bw4 bw4Var) {
        boolean z;
        kv4 kv4Var;
        for (int size = ((SparseArray) this.b).size() - 1; size >= 0; size--) {
            cw4 cw4Var = (cw4) ((SparseArray) this.b).valueAt(size);
            kv4 kv4Var2 = cw4Var.a;
            kv4 c = jw4Var.c(kv4Var2.a, kv4Var2.c);
            if (c == null) {
                c = jw4Var.c(cw4Var.a.a, !kv4Var.c);
            }
            if (c == null) {
                if (!bw4Var.c(cw4Var.b)) {
                    ((SparseArray) this.b).removeAt(size);
                }
            } else if (c != cw4Var.a) {
                rr6 rr6Var = cw4Var.b;
                if (TextUtils.equals(rr6Var.I, c.e) && rr6Var.H == c.j && rr6Var.D == c.d) {
                    z = false;
                } else {
                    z = true;
                }
                rr6Var.B = c.b;
                rr6Var.D = c.d;
                rr6Var.I = c.e;
                rr6Var.J = c.f;
                rr6Var.E = c.g;
                rr6Var.F = c.h;
                rr6Var.G = c.i;
                rr6Var.H = c.j;
                if (z) {
                    synchronized (rr6Var) {
                        rr6Var.V = false;
                        rr6Var.W = false;
                        rr6Var.m = 0L;
                        rr6Var.P = 0L;
                        rr6Var.b = c.c;
                    }
                }
                cw4Var.a = c;
            } else {
                continue;
            }
        }
    }

    public final void V(pl5 pl5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list != null && (str = (String) list.get(0)) != null && str.length() != 0) {
            synchronized (((f4d) this.b).c) {
            }
            throw new xx7(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), pl5Var);
        }
    }

    @Override
    public final void a(float f) {
        yd8 yd8Var = (yd8) this.b;
        xd8[] xd8VarArr = yd8Var.n;
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i != 0 || xd8VarArr[1].getVisibility() == 0) {
            if (yd8Var.w) {
                xd8 xd8Var = xd8VarArr[0];
                xd8Var.setTranslationX((-f) * xd8Var.getMeasuredWidth());
                xd8VarArr[1].setTranslationX(xd8VarArr[0].getMeasuredWidth() - (f * xd8VarArr[0].getMeasuredWidth()));
            } else {
                xd8 xd8Var2 = xd8VarArr[0];
                xd8Var2.setTranslationX(xd8Var2.getMeasuredWidth() * f);
                xd8VarArr[1].setTranslationX((f * xd8VarArr[0].getMeasuredWidth()) - xd8VarArr[0].getMeasuredWidth());
            }
            if (i == 0) {
                xd8 xd8Var3 = xd8VarArr[0];
                xd8VarArr[0] = xd8VarArr[1];
                xd8VarArr[1] = xd8Var3;
                xd8Var3.setVisibility(8);
            }
        }
    }

    @Override
    public final void b() {
        cc8 cc8Var = (cc8) this.b;
        int size = cc8Var.b.size();
        sb sbVar = cc8Var.T;
        if (size == 0) {
            sbVar.setPivotX(0.0f);
            cc8Var.T.setPivotY(0.0f);
            cc8Var.a0(false);
            return;
        }
        sbVar.invalidate();
        cc8Var.a0(true);
    }

    @Override
    public final void c(int i, boolean z) {
        boolean z2;
        yd8 yd8Var = (yd8) this.b;
        xd8[] xd8VarArr = yd8Var.n;
        if (xd8VarArr[0].e == i) {
            return;
        }
        if (i == yd8Var.h.getFirstTabId()) {
            z2 = true;
        } else {
            z2 = false;
        }
        yd8Var.e = z2;
        xd8 xd8Var = xd8VarArr[1];
        xd8Var.e = i;
        xd8Var.setVisibility(0);
        yd8Var.n0(true);
        yd8Var.w = z;
        r7 r7Var = yd8Var.c;
        if (i == 0) {
            r7Var.setSearchFieldHint(ue6.M0(2131745481, null));
        } else {
            r7Var.setSearchFieldHint(ue6.M0(2131745484, null));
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
        qg8 qg8Var = (qg8) this.b;
        PhotoViewer photoViewer = qg8Var.j2;
        lkc lkcVar = photoViewer.G2;
        if (lkcVar != null) {
            if (z) {
                if (lkcVar.c0()) {
                    qg8Var.i2 = true;
                    photoViewer.m();
                    photoViewer.G2.f0();
                }
            } else if (qg8Var.i2) {
                qg8Var.i2 = false;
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
                pg8 pg8Var = (pg8) this.b;
                pg8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new ch4(pg8Var, (byte) 28)).setInterpolator(q53.h);
                return;
            default:
                return;
        }
    }

    @Override
    public final Object mo14get() {
        switch (this.a) {
            case 4:
                ik4 ik4Var = (ik4) ((eo3) this.b).b;
                ik4Var.getClass();
                pea peaVar = pea.a;
                return pea.a(ik4Var);
            default:
                return this.b;
        }
    }

    @Override
    public final void h(Editable editable) {
        cc8 cc8Var = (cc8) this.b;
        tv3 tv3Var = cc8Var.P;
        cc8Var.a = editable;
        tv3Var.setText(editable);
    }

    @Override
    public final void i() {
        switch (this.a) {
            case 18:
                return;
            default:
                sb sbVar = ((vfb) this.b).F0;
                if (sbVar != null) {
                    sbVar.invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final FrameLayout j() {
        return ((qg8) this.b).j2.f0;
    }

    @Override
    public final void k(Object obj) {
        int i;
        Map map = (Map) obj;
        is4 is4Var = (is4) this.b;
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
        es4 es4Var = (es4) is4Var.F.pollFirst();
        if (es4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
            return;
        }
        String str = es4Var.a;
        if (is4Var.c.n(str) == null) {
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    @Override
    public final vsb l() {
        return ((qg8) this.b).G1;
    }

    @Override
    public final yc1 m() {
        return ((qg8) this.b).c0();
    }

    @Override
    public final void n() {
        switch (this.a) {
            case 18:
                return;
            default:
                vfb vfbVar = (vfb) this.b;
                if (vfbVar.S0) {
                    vfbVar.S0 = false;
                    return;
                }
                vfbVar.a1.b(1);
                vfbVar.s((h11) h11.a.get(0));
                return;
        }
    }

    @Override
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((og6) this.b).m(location);
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        ar8 ar8Var = (ar8) this.b;
        zq8 zq8Var = ar8Var.M;
        gl.r(zq8Var);
        lkc lkcVar = ar8Var.E;
        if (lkcVar != null && lkcVar.c0()) {
            gl.d3(zq8Var);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((ar8) this.b).h();
    }

    @Override
    public final yc1 p() {
        s16 s16Var = ((qg8) this.b).P0;
        for (int i = 0; i < s16Var.getChildCount(); i++) {
            if (s16Var.getChildAt(i) instanceof yc1) {
                return (yc1) s16Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override
    public final long q() {
        return ((qg8) this.b).getCaptionsVideoPosition();
    }

    @Override
    public final b8d q0(View view, b8d b8dVar) {
        z97 z97Var = (z97) this.b;
        kt5 I0 = gl.I0(b8dVar, false);
        z97Var.d = I0;
        z97Var.G.setPadding(I0.a, I0.b, I0.c, I0.d);
        z97Var.F.requestLayout();
        return b8d.b;
    }

    @Override
    public final boolean r() {
        boolean z;
        switch (this.a) {
            case 18:
                return true;
            default:
                vfb vfbVar = (vfb) this.b;
                if (vfbVar.z0 == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    vfbVar.C0(null, true);
                }
                return z;
        }
    }

    @Override
    public final void s(int i, boolean z, boolean z2) {
        cc8 cc8Var = (cc8) this.b;
        cc8Var.removeSelfFromStack();
        if (!z) {
            cc8Var.Z(cc8Var.b, cc8Var.c, z2, i);
        }
    }

    @Override
    public final FrameLayout t() {
        return (qg8) this.b;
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
                pg8 pg8Var = (pg8) this.b;
                pg8Var.b.a.i();
                pg8Var.x.setViewHidden(false);
                PhotoViewer photoViewer = pg8Var.L;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.g2(true, true);
                return;
            default:
                vfb vfbVar = (vfb) this.b;
                vfbVar.t0.a.i();
                vfbVar.T0.setViewHidden(false);
                return;
        }
    }

    @Override
    public final void w() {
        switch (this.a) {
            case 18:
                ((pg8) this.b).x.setViewHidden(true);
                return;
            default:
                vfb vfbVar = (vfb) this.b;
                if (vfbVar.z0 != null) {
                    vfbVar.C0(null, true);
                }
                vfbVar.T0.setViewHidden(true);
                return;
        }
    }

    @Override
    public final boolean w0(int i, View view) {
        return false;
    }

    @Override
    public final long y() {
        return ((qg8) this.b).getCaptionsTrimEnd();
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
    public final void onError(lkc lkcVar, Exception exc) {
    }

    public eo3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public eo3(byte b, boolean z) {
        this.a = b;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
