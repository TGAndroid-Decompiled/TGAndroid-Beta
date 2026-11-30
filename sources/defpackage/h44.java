package defpackage;

import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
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
public final class h44 implements ia9, pic, smc, ul5, i09, hc1, sl5, de9, qu7, oc8, sy9, hjc, z60 {
    public final byte a;
    public Object b;

    public h44(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.b = new i18(10);
                return;
            case 14:
                this.b = Collections.newSetFromMap(new WeakHashMap());
                return;
            case 27:
                this.b = new pdd((byte) 25);
                return;
            default:
                this.b = new ts4(5, 1.0f, false, (byte) 0);
                return;
        }
    }

    public static h44 H(Object obj) {
        if (obj != null) {
            return new h44(obj, (byte) 11);
        }
        p4d.j("instance cannot be null");
        return null;
    }

    public static ga6 I(Looper looper, Object obj, String str) {
        r0f.i(obj, "Listener must not be null");
        r0f.i(looper, "Looper must not be null");
        return new ga6(looper, obj, str);
    }

    public static void T(String str, TreeMap treeMap) {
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
    public final void A(int i, int i2) {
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
    public final void B() {
        switch (this.a) {
            case 17:
                ((of8) this.b).x.setViewHidden(true);
                return;
            default:
                ueb uebVar = (ueb) this.b;
                if (uebVar.z0 != null) {
                    uebVar.C0(null, true);
                }
                uebVar.T0.setViewHidden(true);
                return;
        }
    }

    public final void C(StringBuilder sb, Iterator it) {
        sy5 sy5Var = (sy5) this.b;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(sy5.c(entry.getKey()));
            sb.append("=");
            sb.append(sy5.c(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) sy5Var.b);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(sy5.c(entry2.getKey()));
                sb.append("=");
                sb.append(sy5.c(entry2.getValue()));
            }
        }
    }

    @Override
    public final long D() {
        return ((pf8) this.b).getCaptionsTrimEnd();
    }

    @Override
    public final long E() {
        return ((pf8) this.b).getCaptionsTrimStart();
    }

    @Override
    public final void F(nc1 nc1Var) {
        ((pf8) this.b).a0(nc1Var);
    }

    @Override
    public final void G() {
        ((ProfileActivity) this.b).presentFragment(new w60());
        dismiss();
    }

    @Override
    public final void K(long j) {
        d74 d74Var;
        PhotoViewer photoViewer = ((pf8) this.b).j2;
        jjc jjcVar = photoViewer.G2;
        if (jjcVar != null && (d74Var = jjcVar.d) != null && d74Var.c0()) {
            photoViewer.G2.o0(j);
        }
    }

    public final defpackage.cn3 L(defpackage.uh2 r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h44.L(uh2):cn3");
    }

    @Override
    public final void M(t44 t44Var) {
        ((pf8) this.b).s0(t44Var);
    }

    @Override
    public final a7d O(View view, a7d a7dVar) {
        z87 z87Var = (z87) this.b;
        os5 I0 = hl.I0(a7dVar, false);
        z87Var.d = I0;
        z87Var.G.setPadding(I0.a, I0.b, I0.c, I0.d);
        z87Var.F.requestLayout();
        return a7d.b;
    }

    public final void P() {
        ((lq4) this.b).d.R();
    }

    public final void Q(Exception exc) {
        p pVar = (p) this.b;
        if (pVar.R0) {
            return;
        }
        pVar.M0(true, false);
        pVar.I0(false);
        if (!(exc instanceof f1) && !(exc instanceof g1)) {
            jj.t0(exc.getMessage(), pVar);
        } else {
            jj.t0(xd6.M0(2131747123, null), pVar);
        }
    }

    @Override
    public final boolean T0(int i, View view) {
        return false;
    }

    public final defpackage.fi7 U(defpackage.ob3 r17, defpackage.wn5 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h44.U(ob3, wn5, int):fi7");
    }

    public final void W(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.s(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    public final void Y() {
        eb9 eb9Var = (eb9) this.b;
        eb9Var.getClass();
        try {
            npd npdVar = (npd) eb9Var.b;
            Parcel R = npdVar.R();
            int i = ypd.a;
            R.writeInt(0);
            npdVar.V(R, 2);
        } catch (RemoteException e) {
            p4d.k(e);
        }
    }

    public final void Z() {
        eb9 eb9Var = (eb9) this.b;
        eb9Var.getClass();
        try {
            npd npdVar = (npd) eb9Var.b;
            Parcel R = npdVar.R();
            int i = ypd.a;
            R.writeInt(0);
            npdVar.V(R, 3);
        } catch (RemoteException e) {
            p4d.k(e);
        }
    }

    @Override
    public final void a(float f) {
        switch (this.a) {
            case 6:
                return;
            default:
                yc8 yc8Var = (yc8) this.b;
                xc8[] xc8VarArr = yc8Var.n;
                int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i != 0 || xc8VarArr[1].getVisibility() == 0) {
                    if (yc8Var.w) {
                        xc8 xc8Var = xc8VarArr[0];
                        xc8Var.setTranslationX((-f) * xc8Var.getMeasuredWidth());
                        xc8VarArr[1].setTranslationX(xc8VarArr[0].getMeasuredWidth() - (f * xc8VarArr[0].getMeasuredWidth()));
                    } else {
                        xc8 xc8Var2 = xc8VarArr[0];
                        xc8Var2.setTranslationX(xc8Var2.getMeasuredWidth() * f);
                        xc8VarArr[1].setTranslationX((f * xc8VarArr[0].getMeasuredWidth()) - xc8VarArr[0].getMeasuredWidth());
                    }
                    if (i == 0) {
                        xc8 xc8Var3 = xc8VarArr[0];
                        xc8VarArr[0] = xc8VarArr[1];
                        xc8VarArr[1] = xc8Var3;
                        xc8Var3.setVisibility(8);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public final void a0() {
        eb9 eb9Var = (eb9) this.b;
        eb9Var.getClass();
        try {
            npd npdVar = (npd) eb9Var.b;
            Parcel R = npdVar.R();
            int i = ypd.a;
            R.writeInt(0);
            npdVar.V(R, 1);
        } catch (RemoteException e) {
            p4d.k(e);
        }
    }

    @Override
    public final boolean b() {
        return true;
    }

    public final void b0(sk5 sk5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list != null && (str = (String) list.get(0)) != null && str.length() != 0) {
            synchronized (((f3d) this.b).c) {
            }
            throw new ww7(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), sk5Var);
        }
    }

    @Override
    public final void c(int i, boolean z) {
        boolean z2;
        switch (this.a) {
            case 6:
                qz4 qz4Var = (qz4) this.b;
                if (qz4Var.l2 != i) {
                    qz4Var.l2 = i;
                    qz4Var.d2.g();
                    qz4Var.T1.O(true);
                    return;
                }
                return;
            default:
                yc8 yc8Var = (yc8) this.b;
                xc8[] xc8VarArr = yc8Var.n;
                if (xc8VarArr[0].b != i) {
                    if (i == yc8Var.h.getFirstTabId()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    yc8Var.e = z2;
                    xc8 xc8Var = xc8VarArr[1];
                    xc8Var.b = i;
                    xc8Var.setVisibility(0);
                    yc8Var.n0(true);
                    yc8Var.w = z;
                    r7 r7Var = yc8Var.c;
                    if (i == 0) {
                        r7Var.setSearchFieldHint(xd6.M0(2131745481, null));
                        return;
                    } else {
                        r7Var.setSearchFieldHint(xd6.M0(2131745484, null));
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void dismiss() {
        ((ProfileActivity) this.b).T0.U(null, null);
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final void g() {
        ((ci4) this.b).j0.finish();
    }

    @Override
    public final Object mo8get() {
        return this.b;
    }

    @Override
    public final boolean mo20h(float f, float f2, int i, View view) {
        ci4 ci4Var = (ci4) this.b;
        if (view instanceof sia) {
            ci4Var.f(((sia) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof via) {
            ci4Var.f(((via) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof oia) {
            ci4Var.f(((oia) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof gx2) {
            ci4Var.f(((gx2) view).getMessageObject(), view, 0);
            return true;
        } else {
            if (view instanceof ag3) {
                if (!ci4Var.p0.u()) {
                    ag3 ag3Var = (ag3) view;
                    if (ag3Var.b0(f)) {
                        ci4Var.j0.V(ag3Var);
                        return true;
                    }
                }
                ci4Var.f(((ag3) view).getMessage(), view, 0);
            }
            return true;
        }
    }

    @Override
    public final void i(float f) {
        ((ci4) this.b).j0.r(f);
    }

    @Override
    public final void invalidate() {
        ((zm4) this.b).o.invalidate();
    }

    @Override
    public final void j(boolean z) {
        pf8 pf8Var = (pf8) this.b;
        PhotoViewer photoViewer = pf8Var.j2;
        jjc jjcVar = photoViewer.G2;
        if (jjcVar != null) {
            if (z) {
                if (jjcVar.c0()) {
                    pf8Var.i2 = true;
                    photoViewer.m();
                    photoViewer.G2.f0();
                }
            } else if (pf8Var.i2) {
                pf8Var.i2 = false;
                if (!photoViewer.H2 && !photoViewer.T0()) {
                    photoViewer.G2.g0();
                }
            }
        }
    }

    @Override
    public final void k() {
        bb8 bb8Var = (bb8) this.b;
        int size = bb8Var.b.size();
        tb tbVar = bb8Var.T;
        if (size == 0) {
            tbVar.setPivotX(0.0f);
            bb8Var.T.setPivotY(0.0f);
            bb8Var.a0(false);
            return;
        }
        tbVar.invalidate();
        bb8Var.a0(true);
    }

    @Override
    public final void l(Editable editable) {
        bb8 bb8Var = (bb8) this.b;
        vu3 vu3Var = bb8Var.P;
        bb8Var.a = editable;
        vu3Var.setText(editable);
    }

    @Override
    public final FrameLayout m() {
        return ((pf8) this.b).j2.f0;
    }

    @Override
    public final trb n() {
        return ((pf8) this.b).G1;
    }

    @Override
    public final void o() {
        switch (this.a) {
            case 17:
                of8 of8Var = (of8) this.b;
                of8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new gi4(of8Var, (byte) 25)).setInterpolator(v43.h);
                return;
            default:
                return;
        }
    }

    @Override
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((rf6) this.b).m(location);
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        zp8 zp8Var = (zp8) this.b;
        yp8 yp8Var = zp8Var.M;
        hl.r(yp8Var);
        jjc jjcVar = zp8Var.E;
        if (jjcVar != null && jjcVar.c0()) {
            hl.d3(yp8Var);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((zp8) this.b).h();
    }

    @Override
    public final nc1 q() {
        return ((pf8) this.b).c0();
    }

    @Override
    public final void r() {
        switch (this.a) {
            case 17:
                return;
            default:
                tb tbVar = ((ueb) this.b).F0;
                if (tbVar != null) {
                    tbVar.invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final void s(int i, boolean z, boolean z2) {
        bb8 bb8Var = (bb8) this.b;
        bb8Var.removeSelfFromStack();
        if (!z) {
            bb8Var.Z(bb8Var.b, bb8Var.c, z2, i);
        }
    }

    @Override
    public final void t() {
        switch (this.a) {
            case 17:
                return;
            default:
                ueb uebVar = (ueb) this.b;
                if (uebVar.S0) {
                    uebVar.S0 = false;
                    return;
                }
                uebVar.a1.b(1);
                uebVar.s((w01) w01.a.get(0));
                return;
        }
    }

    @Override
    public final boolean u() {
        boolean z;
        switch (this.a) {
            case 17:
                return true;
            default:
                ueb uebVar = (ueb) this.b;
                if (uebVar.z0 == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    uebVar.C0(null, true);
                }
                return z;
        }
    }

    @Override
    public final nc1 v() {
        v06 v06Var = ((pf8) this.b).P0;
        for (int i = 0; i < v06Var.getChildCount(); i++) {
            if (v06Var.getChildAt(i) instanceof nc1) {
                return (nc1) v06Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override
    public final long w() {
        return ((pf8) this.b).getCaptionsVideoPosition();
    }

    @Override
    public final void x() {
        switch (this.a) {
            case 17:
                of8 of8Var = (of8) this.b;
                of8Var.b.a.g();
                of8Var.x.setViewHidden(false);
                PhotoViewer photoViewer = of8Var.L;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.g2(true, true);
                return;
            default:
                ueb uebVar = (ueb) this.b;
                uebVar.t0.a.g();
                uebVar.T0.setViewHidden(false);
                return;
        }
    }

    @Override
    public final FrameLayout y() {
        return (pf8) this.b;
    }

    @Override
    public final boolean z(int i) {
        return false;
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    private final void N() {
    }

    private final void R() {
    }

    private final void X() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void p() {
    }

    private final void S(float f) {
    }

    @Override
    public final void J(ArrayList arrayList) {
    }

    @Override
    public final void onRenderedFirstFrame(uj ujVar) {
    }

    @Override
    public final void onSeekFinished(uj ujVar) {
    }

    @Override
    public final void onSeekStarted(uj ujVar) {
    }

    @Override
    public final void onError(jjc jjcVar, Exception exc) {
    }

    public h44(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public h44(byte b, boolean z) {
        this.a = b;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
