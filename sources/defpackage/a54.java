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
public final class a54 implements l99, shc, vlc, ll5, iz8, hd1, jl5, gd9, st7, qb8, tx9, kic, z70 {
    public final byte a;
    public Object b;

    public a54(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.b = new n08(10);
                return;
            case 14:
                this.b = Collections.newSetFromMap(new WeakHashMap());
                return;
            case 27:
                this.b = new jcd((byte) 25);
                return;
            default:
                this.b = new ts4(5, 1.0f, false, (byte) 0);
                return;
        }
    }

    public static a54 H(Object obj) {
        if (obj != null) {
            return new a54(obj, (byte) 11);
        }
        w3d.j("instance cannot be null");
        return null;
    }

    public static y96 I(Looper looper, Object obj, String str) {
        hze.i(obj, "Listener must not be null");
        hze.i(looper, "Looper must not be null");
        return new y96(looper, obj, str);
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
    public final long A() {
        return ((re8) this.b).getCaptionsTrimEnd();
    }

    @Override
    public final void B() {
        switch (this.a) {
            case 17:
                ((qe8) this.b).x.setViewHidden(true);
                return;
            default:
                wdb wdbVar = (wdb) this.b;
                if (wdbVar.z0 != null) {
                    wdbVar.C0(null, true);
                }
                wdbVar.T0.setViewHidden(true);
                return;
        }
    }

    public final void C(StringBuilder sb, Iterator it) {
        ky5 ky5Var = (ky5) this.b;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(ky5.c(entry.getKey()));
            sb.append("=");
            sb.append(ky5.c(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) ky5Var.b);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(ky5.c(entry2.getKey()));
                sb.append("=");
                sb.append(ky5.c(entry2.getValue()));
            }
        }
    }

    @Override
    public final void D(int i, int i2) {
        int i3;
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        RectF rectF = ProfileActivity.e7;
        long a = profileActivity.a();
        profileActivity.getMessagesController().W4(i, a);
        if (profileActivity.w2 == null && profileActivity.v2 == null) {
            return;
        }
        UndoView undoView = profileActivity.M;
        TLRPC.User Y1 = profileActivity.getMessagesController().Y1(Long.valueOf(a));
        TLRPC.UserFull userFull = profileActivity.w2;
        if (userFull != null) {
            i3 = userFull.ttl_period;
        } else {
            i3 = profileActivity.v2.ttl_period;
        }
        undoView.k(a, i2, Y1, Integer.valueOf(i3), null, null);
    }

    @Override
    public final long E() {
        return ((re8) this.b).getCaptionsTrimStart();
    }

    @Override
    public final void F(md1 md1Var) {
        ((re8) this.b).a0(md1Var);
    }

    @Override
    public final void G() {
        ((ProfileActivity) this.b).presentFragment(new w70());
        dismiss();
    }

    @Override
    public final void K(long j) {
        v74 v74Var;
        PhotoViewer photoViewer = ((re8) this.b).j2;
        mic micVar = photoViewer.G2;
        if (micVar != null && (v74Var = micVar.d) != null && v74Var.c0()) {
            photoViewer.G2.o0(j);
        }
    }

    public final defpackage.wn3 L(defpackage.nz6 r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a54.L(nz6):wn3");
    }

    @Override
    public final void M(m54 m54Var) {
        ((re8) this.b).s0(m54Var);
    }

    public final void O() {
        ((lq4) this.b).d.R();
    }

    public final void P(Exception exc) {
        p pVar = (p) this.b;
        if (pVar.R0) {
            return;
        }
        pVar.N0(true, false);
        pVar.J0(false);
        if (!(exc instanceof f1) && !(exc instanceof g1)) {
            jk.t0(exc.getMessage(), pVar);
        } else {
            jk.t0(nd6.M0(2131747099, null), pVar);
        }
    }

    @Override
    public final t5d R(View view, t5d t5dVar) {
        r87 r87Var = (r87) this.b;
        gs5 H0 = hm.H0(t5dVar, false);
        r87Var.d = H0;
        r87Var.G.setPadding(H0.a, H0.b, H0.c, H0.d);
        r87Var.F.requestLayout();
        return t5d.b;
    }

    public final defpackage.yh7 U(defpackage.kc3 r17, defpackage.nn5 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a54.U(kc3, nn5, int):yh7");
    }

    @Override
    public final boolean V0(int i, View view) {
        return false;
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
        ha9 ha9Var = (ha9) this.b;
        ha9Var.getClass();
        try {
            hod hodVar = (hod) ha9Var.b;
            Parcel R = hodVar.R();
            int i = sod.a;
            R.writeInt(0);
            hodVar.V(R, 2);
        } catch (RemoteException e) {
            w3d.k(e);
        }
    }

    public final void Z() {
        ha9 ha9Var = (ha9) this.b;
        ha9Var.getClass();
        try {
            hod hodVar = (hod) ha9Var.b;
            Parcel R = hodVar.R();
            int i = sod.a;
            R.writeInt(0);
            hodVar.V(R, 3);
        } catch (RemoteException e) {
            w3d.k(e);
        }
    }

    @Override
    public final void a(float f) {
        switch (this.a) {
            case 6:
                return;
            default:
                ac8 ac8Var = (ac8) this.b;
                zb8[] zb8VarArr = ac8Var.n;
                int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i != 0 || zb8VarArr[1].getVisibility() == 0) {
                    if (ac8Var.w) {
                        zb8 zb8Var = zb8VarArr[0];
                        zb8Var.setTranslationX((-f) * zb8Var.getMeasuredWidth());
                        zb8VarArr[1].setTranslationX(zb8VarArr[0].getMeasuredWidth() - (f * zb8VarArr[0].getMeasuredWidth()));
                    } else {
                        zb8 zb8Var2 = zb8VarArr[0];
                        zb8Var2.setTranslationX(zb8Var2.getMeasuredWidth() * f);
                        zb8VarArr[1].setTranslationX((f * zb8VarArr[0].getMeasuredWidth()) - zb8VarArr[0].getMeasuredWidth());
                    }
                    if (i == 0) {
                        zb8 zb8Var3 = zb8VarArr[0];
                        zb8VarArr[0] = zb8VarArr[1];
                        zb8VarArr[1] = zb8Var3;
                        zb8Var3.setVisibility(8);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public final void a0() {
        ha9 ha9Var = (ha9) this.b;
        ha9Var.getClass();
        try {
            hod hodVar = (hod) ha9Var.b;
            Parcel R = hodVar.R();
            int i = sod.a;
            R.writeInt(0);
            hodVar.V(R, 1);
        } catch (RemoteException e) {
            w3d.k(e);
        }
    }

    @Override
    public final boolean b() {
        return true;
    }

    public final void b0(jk5 jk5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list != null && (str = (String) list.get(0)) != null && str.length() != 0) {
            synchronized (((y1d) this.b).c) {
            }
            throw new yv7(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), jk5Var);
        }
    }

    @Override
    public final void c(int i, boolean z) {
        boolean z2;
        switch (this.a) {
            case 6:
                rz4 rz4Var = (rz4) this.b;
                if (rz4Var.l2 != i) {
                    rz4Var.l2 = i;
                    rz4Var.d2.g();
                    rz4Var.T1.O(true);
                    return;
                }
                return;
            default:
                ac8 ac8Var = (ac8) this.b;
                zb8[] zb8VarArr = ac8Var.n;
                if (zb8VarArr[0].b != i) {
                    if (i == ac8Var.h.getFirstTabId()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ac8Var.e = z2;
                    zb8 zb8Var = zb8VarArr[1];
                    zb8Var.b = i;
                    zb8Var.setVisibility(0);
                    ac8Var.o0(true);
                    ac8Var.w = z;
                    r7 r7Var = ac8Var.c;
                    if (i == 0) {
                        r7Var.setSearchFieldHint(nd6.M0(2131745457, null));
                        return;
                    } else {
                        r7Var.setSearchFieldHint(nd6.M0(2131745460, null));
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
        ((fi4) this.b).j0.finish();
    }

    @Override
    public final Object mo4get() {
        return this.b;
    }

    @Override
    public final boolean mo22h(float f, float f2, int i, View view) {
        fi4 fi4Var = (fi4) this.b;
        if (view instanceof tha) {
            fi4Var.f(((tha) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof wha) {
            fi4Var.f(((wha) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof pha) {
            fi4Var.f(((pha) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof by2) {
            fi4Var.f(((by2) view).getMessageObject(), view, 0);
            return true;
        } else {
            if (view instanceof xg3) {
                if (!fi4Var.p0.u()) {
                    xg3 xg3Var = (xg3) view;
                    if (xg3Var.b0(f)) {
                        fi4Var.j0.V(xg3Var);
                        return true;
                    }
                }
                fi4Var.f(((xg3) view).getMessage(), view, 0);
            }
            return true;
        }
    }

    @Override
    public final void i(float f) {
        ((fi4) this.b).j0.r(f);
    }

    @Override
    public final void invalidate() {
        ((an4) this.b).o.invalidate();
    }

    @Override
    public final void j(boolean z) {
        re8 re8Var = (re8) this.b;
        PhotoViewer photoViewer = re8Var.j2;
        mic micVar = photoViewer.G2;
        if (micVar != null) {
            if (z) {
                if (micVar.c0()) {
                    re8Var.i2 = true;
                    photoViewer.m();
                    photoViewer.G2.f0();
                }
            } else if (re8Var.i2) {
                re8Var.i2 = false;
                if (!photoViewer.H2 && !photoViewer.T0()) {
                    photoViewer.G2.g0();
                }
            }
        }
    }

    @Override
    public final void k() {
        fa8 fa8Var = (fa8) this.b;
        int size = fa8Var.b.size();
        tb tbVar = fa8Var.T;
        if (size == 0) {
            tbVar.setPivotX(0.0f);
            fa8Var.T.setPivotY(0.0f);
            fa8Var.b0(false);
            return;
        }
        tbVar.invalidate();
        fa8Var.b0(true);
    }

    @Override
    public final void l(Editable editable) {
        fa8 fa8Var = (fa8) this.b;
        qv3 qv3Var = fa8Var.P;
        fa8Var.a = editable;
        qv3Var.setText(editable);
    }

    @Override
    public final FrameLayout m() {
        return ((re8) this.b).j2.f0;
    }

    @Override
    public final wqb n() {
        return ((re8) this.b).G1;
    }

    @Override
    public final void o() {
        switch (this.a) {
            case 17:
                qe8 qe8Var = (qe8) this.b;
                qe8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new ah4(qe8Var, (byte) 26)).setInterpolator(r53.h);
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
        ((hf6) this.b).m(location);
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        ap8 ap8Var = (ap8) this.b;
        zo8 zo8Var = ap8Var.M;
        hm.r(zo8Var);
        mic micVar = ap8Var.E;
        if (micVar != null && micVar.c0()) {
            hm.c3(zo8Var);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((ap8) this.b).h();
    }

    @Override
    public final md1 q() {
        return ((re8) this.b).c0();
    }

    @Override
    public final void r() {
        switch (this.a) {
            case 17:
                return;
            default:
                tb tbVar = ((wdb) this.b).F0;
                if (tbVar != null) {
                    tbVar.invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final void s(int i, boolean z, boolean z2) {
        fa8 fa8Var = (fa8) this.b;
        fa8Var.removeSelfFromStack();
        if (!z) {
            fa8Var.a0(fa8Var.b, fa8Var.c, z2, i);
        }
    }

    @Override
    public final void t() {
        switch (this.a) {
            case 17:
                return;
            default:
                wdb wdbVar = (wdb) this.b;
                if (wdbVar.S0) {
                    wdbVar.S0 = false;
                    return;
                }
                wdbVar.a1.b(1);
                wdbVar.s((v11) v11.a.get(0));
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
                wdb wdbVar = (wdb) this.b;
                if (wdbVar.z0 == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    wdbVar.C0(null, true);
                }
                return z;
        }
    }

    @Override
    public final md1 v() {
        n06 n06Var = ((re8) this.b).P0;
        for (int i = 0; i < n06Var.getChildCount(); i++) {
            if (n06Var.getChildAt(i) instanceof md1) {
                return (md1) n06Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override
    public final long w() {
        return ((re8) this.b).getCaptionsVideoPosition();
    }

    @Override
    public final void x() {
        switch (this.a) {
            case 17:
                qe8 qe8Var = (qe8) this.b;
                qe8Var.b.a.a();
                qe8Var.x.setViewHidden(false);
                PhotoViewer photoViewer = qe8Var.L;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.g2(true, true);
                return;
            default:
                wdb wdbVar = (wdb) this.b;
                wdbVar.t0.a.a();
                wdbVar.T0.setViewHidden(false);
                return;
        }
    }

    @Override
    public final FrameLayout y() {
        return (re8) this.b;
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

    private final void Q() {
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
    public final void onRenderedFirstFrame(uk ukVar) {
    }

    @Override
    public final void onSeekFinished(uk ukVar) {
    }

    @Override
    public final void onSeekStarted(uk ukVar) {
    }

    @Override
    public final void onError(mic micVar, Exception exc) {
    }

    public a54(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public a54(byte b, boolean z) {
        this.a = b;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
