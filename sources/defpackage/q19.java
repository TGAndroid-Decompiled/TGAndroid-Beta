package defpackage;

import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.List;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_iv;
public final class q19 implements du5, l63, in9, kq9, co9, qz9, u3a, eaa, l59, an0, gh6, jne, z6a, c08, l5a, uk2, WebMessageListenerBoundaryInterface, xh9 {
    public final byte a;
    public final Object b;

    public q19() {
        this.a = (byte) 5;
        this.b = new ArrayList();
    }

    @Override
    public final bhe A0() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                return (zm9) obj;
            default:
                return (jr9) obj;
        }
    }

    @Override
    public final void B(xi3 xi3Var) {
        uue uueVar = ((que) this.b).z0;
        HashSet hashSet = uue.v1;
        uueVar.Y0(xi3Var);
    }

    public final void B0(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int P = recyclerView.e.P();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < P; i6++) {
            View O = recyclerView.e.O(i6);
            kg9 X = RecyclerView.X(O);
            if (X != null && !X.r() && (i4 = X.c) >= i && i4 < i5) {
                X.a(2);
                if (obj == null) {
                    X.a(1024);
                } else if ((X.l & 1024) == 0) {
                    if (X.m == null) {
                        ArrayList arrayList = new ArrayList();
                        X.m = arrayList;
                        X.n = DesugarCollections.unmodifiableList(arrayList);
                    }
                    X.m.add(obj);
                }
                ((wf9) O.getLayoutParams()).c = true;
            }
        }
        ij2 ij2Var = recyclerView.b;
        ArrayList arrayList2 = (ArrayList) ij2Var.e;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            kg9 kg9Var = (kg9) arrayList2.get(size);
            if (kg9Var != null && (i3 = kg9Var.c) >= i && i3 < i5) {
                kg9Var.a(2);
                ij2Var.g(size);
            }
        }
        recyclerView.C0 = true;
    }

    @Override
    public final dv5 C(long j) {
        int y0 = y0(j);
        if (y0 == 0) {
            xr4 xr4Var = dv5.b;
            return oh9.e;
        }
        m63 m63Var = (m63) ((ArrayList) this.b).get(y0 - 1);
        long j2 = m63Var.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            xr4 xr4Var2 = dv5.b;
            return oh9.e;
        }
        return m63Var.a;
    }

    public final void C0(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int P = recyclerView.e.P();
        for (int i3 = 0; i3 < P; i3++) {
            kg9 X = RecyclerView.X(recyclerView.e.O(i3));
            if (X != null && !X.r() && X.c >= i) {
                X.n(i2, false);
                recyclerView.y0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            kg9 kg9Var = (kg9) arrayList.get(i4);
            if (kg9Var != null && kg9Var.c >= i) {
                kg9Var.n(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.B0 = true;
    }

    @Override
    public final boolean C1(boolean z) {
        return false;
    }

    @Override
    public final void D(do9 do9Var, int i, int i2) {
        up9 up9Var;
        che textSelectionHelper;
        ut9 ut9Var = (ut9) this.b;
        if (!ut9Var.K && i != i2 && (up9Var = ut9Var.I) != null && (textSelectionHelper = up9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != ut9Var) {
                ut9Var.post(new y01(this, do9Var, i2, textSelectionHelper, i, (byte) 5));
            }
        }
    }

    @Override
    public final int D0() {
        int i;
        an0 t0 = t0();
        an0 v0 = v0();
        if (t0 != null) {
            i = t0.D0();
        } else {
            i = 0;
        }
        if (v0 != null) {
            return ro2.f(((vta) this.b).a, v0.D0(), i);
        }
        return i;
    }

    @Override
    public final void E(jh6 jh6Var, long j, long j2) {
        boolean z;
        switch (this.a) {
            case 15:
                f83 f83Var = (f83) this.b;
                synchronized (qfg.b) {
                    z = qfg.c;
                }
                if (!z) {
                    f83Var.a.y(new IOException(new ConcurrentModificationException()));
                    return;
                }
                f83Var.a();
                return;
            default:
                e78 e78Var = (e78) jh6Var;
                if (((cx5) this.b).a) {
                    jab jabVar = (jab) e78Var.f;
                    jabVar.getClass();
                    cx5 cx5Var = (cx5) this.b;
                    cx5Var.h = jabVar;
                    ((cpb) cx5Var.d).f(new r0b(this, jabVar, (byte) 15));
                    cx5 cx5Var2 = (cx5) this.b;
                    Uri uri = (Uri) cx5Var2.e;
                    uri.getClass();
                    Uri uri2 = jabVar.c;
                    if (uri2 != null) {
                        String uri3 = uri2.toString();
                        if (uri3 != null && m1i.a(uri3)[0] != -1) {
                            uri = uri2;
                        } else {
                            uri = m1i.d(uri.toString(), uri2.toString());
                        }
                    }
                    cx5Var2.e = uri;
                    long j3 = jabVar.b;
                    if (j3 == -9223372036854775807L) {
                        j3 = 300000;
                    }
                    cpb cpbVar = (cpb) ((cx5) this.b).i;
                    cpbVar.getClass();
                    cpbVar.g(new kab((cx5) this.b, (byte) 0), j3);
                    eh6 a = cx5.a(e78Var, j, j2);
                    wq wqVar = (wq) ((cx5) this.b).g;
                    wqVar.getClass();
                    wqVar.q(a, 8);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean E0(float f, float f2) {
        int M = nm.M(9.0f);
        RectF rectF = ((l5f) this.b).g;
        float f3 = -M;
        rectF.inset(f3, f3);
        boolean contains = rectF.contains(f, f2);
        float f4 = M;
        rectF.inset(f4, f4);
        return contains;
    }

    @Override
    public final void F0(CharSequence charSequence) {
        up9 up9Var = ((ut9) this.b).I;
        if (up9Var != null && charSequence != null && charSequence.length() > 0) {
            up9Var.a.D4(charSequence.toString());
        }
    }

    @Override
    public final void G() {
        xo9 xo9Var = (xo9) this.b;
        xo9Var.M0 = xo9Var.O0;
        xo9Var.H0(false, false);
        xo9Var.K0(2, true);
    }

    public final void G0(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int P = recyclerView.e.P();
        int i10 = -1;
        if (i < i2) {
            i4 = i;
            i3 = i2;
            i5 = -1;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        for (int i11 = 0; i11 < P; i11++) {
            kg9 X = RecyclerView.X(recyclerView.e.O(i11));
            if (X != null && (i9 = X.c) >= i4 && i9 <= i3) {
                if (i9 == i) {
                    X.n(i2 - i, false);
                } else {
                    X.n(i5, false);
                }
                recyclerView.y0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        if (i < i2) {
            i7 = i;
            i6 = i2;
        } else {
            i6 = i;
            i7 = i2;
            i10 = 1;
        }
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            kg9 kg9Var = (kg9) arrayList.get(i12);
            if (kg9Var != null && (i8 = kg9Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    kg9Var.n(i2 - i, false);
                } else {
                    kg9Var.n(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.B0 = true;
    }

    public final void H0(int i) {
        boolean z;
        e0c c;
        m89 m89Var = ((i89) this.b).e;
        if (m89Var != null && m89Var.d != i) {
            boolean z2 = true;
            byte b = i;
            b = i;
            if (m89Var.c.d && i == 2) {
                b = 1;
            }
            m89Var.d = b;
            SharedPreferences.Editor edit = m89Var.f().edit();
            if (m89Var.d == 2) {
                z = true;
            } else {
                z = false;
            }
            edit.putBoolean("qrNoPaidPermanent", z).apply();
            byte b2 = m89Var.d;
            if (b2 == 0) {
                if (m89Var.n != 0) {
                    ConnectionsManager.getInstance(m89Var.a).cancelRequest(m89Var.n, true);
                    m89Var.n = 0;
                    return;
                }
                return;
            }
            if (b2 == 2 && (c = m89Var.c()) != null) {
                m89Var.f = c;
                m89Var.b.setFreeLink(m89Var.d(c));
            }
            if (m89Var.d != 1) {
                z2 = false;
            }
            m89Var.n(false, z2);
        }
    }

    @Override
    public final boolean H1() {
        return false;
    }

    @Override
    public final void I(float f, float f2) {
        Runnable runnable = ((l5f) this.b).j;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final boolean I0(View view, float f, float f2) {
        return false;
    }

    @Override
    public final nm0 J0() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                return ((zm9) obj).a;
            default:
                return ((jr9) obj).a;
        }
    }

    @Override
    public final xo6 L0() {
        return null;
    }

    @Override
    public final boolean M(do9 do9Var) {
        return false;
    }

    @Override
    public final int M1() {
        int i;
        an0 t0 = t0();
        an0 v0 = v0();
        if (t0 != null) {
            i = t0.M1();
        } else {
            i = 0;
        }
        if (v0 != null) {
            return ro2.f(((vta) this.b).a, v0.M1(), i);
        }
        return i;
    }

    @Override
    public final int O0() {
        int i;
        vta vtaVar = (vta) this.b;
        an0 t0 = t0();
        if (t0 != null && vtaVar.d.h()) {
            i = t0.O0();
        } else {
            i = 0;
        }
        an0 v0 = v0();
        if (v0 != null) {
            return ro2.f(vtaVar.a, v0.O0(), i);
        }
        return i;
    }

    @Override
    public final void P(nm0 nm0Var) {
        xo9 xo9Var = (xo9) this.b;
        if (nm0Var != null && (nm0Var.b instanceof TL_iv.pageBlockMap) && nm.L1(xo9Var)) {
            v22 v22Var = new v22(xo9Var.getParentActivity(), xo9Var, false, false, false, xo9Var.getResourceProvider());
            v22Var.g3 = new dm5((byte) 26);
            v22Var.T0 = true;
            v22Var.E2.setVisibility(8);
            v22Var.y4 = new bd8(xo9Var, nm0Var, v22Var, (byte) 6);
            v22Var.v0();
            v22Var.show();
        }
    }

    @Override
    public final float Q0() {
        float f;
        float f2;
        vta vtaVar = (vta) this.b;
        an0 t0 = t0();
        an0 v0 = v0();
        if (t0 != null) {
            f = t0.Q0();
        } else {
            f = -1.0f;
        }
        if (v0 != null) {
            f2 = v0.Q0();
        } else {
            f2 = f;
        }
        if (f2 >= 0.0f && f >= 0.0f) {
            return nm.V1(f2, f, vtaVar.a);
        }
        if (vtaVar.a < 0.5f) {
            return f2;
        }
        return f;
    }

    @Override
    public final void R(jh6 jh6Var, long j, long j2, int i) {
        switch (this.a) {
            case 15:
                return;
            default:
                e78 e78Var = (e78) jh6Var;
                cx5 cx5Var = (cx5) this.b;
                if (cx5Var.a) {
                    eh6 a = cx5.a(e78Var, j, j2);
                    wq wqVar = (wq) cx5Var.g;
                    wqVar.getClass();
                    wqVar.v(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
                    return;
                }
                return;
        }
    }

    @Override
    public final float R0() {
        float f;
        float f2;
        vta vtaVar = (vta) this.b;
        an0 t0 = t0();
        an0 v0 = v0();
        if (t0 != null) {
            f = t0.R0();
        } else {
            f = -1.0f;
        }
        if (v0 != null) {
            f2 = v0.R0();
        } else {
            f2 = f;
        }
        if (f2 >= 0.0f && f >= 0.0f) {
            return nm.V1(f2, f, vtaVar.a);
        }
        if (vtaVar.a < 0.5f) {
            return f2;
        }
        return f;
    }

    @Override
    public final boolean S(do9 do9Var) {
        return false;
    }

    @Override
    public final void T1() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                gq9 gq9Var = ((zm9) obj).S;
                if (gq9Var != null) {
                    gq9Var.a.f4();
                    return;
                }
                return;
            default:
                fq9 fq9Var = ((jr9) obj).R;
                if (fq9Var != null) {
                    fq9Var.a.f4();
                    return;
                }
                return;
        }
    }

    @Override
    public final void U(lq9 lq9Var, View view) {
        xo9 xo9Var = (xo9) this.b;
        g16 K = g16.K(xo9Var, view);
        K.h0 = true;
        xo9Var.getParentActivity();
        xo9Var.getResourceProvider();
        xo9Var.B0 = zq9.b(K, xo9Var, lq9Var, false);
    }

    @Override
    public final boolean V() {
        return true;
    }

    @Override
    public final long W(long j) {
        ArrayList arrayList = (ArrayList) this.b;
        if (arrayList.isEmpty() || j < ((m63) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((m63) arrayList.get(i)).b;
            int i2 = (j > j2 ? 1 : (j == j2 ? 0 : -1));
            if (i2 == 0) {
                return j2;
            }
            if (i2 < 0) {
                m63 m63Var = (m63) arrayList.get(i - 1);
                long j3 = m63Var.d;
                if (j3 != -9223372036854775807L && j3 <= j) {
                    return j3;
                }
                return m63Var.b;
            }
        }
        m63 m63Var2 = (m63) pph.c(arrayList);
        long j4 = m63Var2.d;
        if (j4 != -9223372036854775807L && j >= j4) {
            return j4;
        }
        return m63Var2.b;
    }

    @Override
    public final boolean X0() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                gq9 gq9Var = ((zm9) obj).S;
                if (gq9Var == null || !gq9Var.a.e5()) {
                    return false;
                }
                return true;
            default:
                fq9 fq9Var = ((jr9) obj).R;
                if (fq9Var == null || !fq9Var.a.e5()) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void Z0(int i, int i2) {
        bp9 bp9Var;
        bp9 bp9Var2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                gq9 gq9Var = ((zm9) obj).S;
                if (gq9Var != null && (bp9Var = gq9Var.a.U3) != null) {
                    bp9Var.f(i, i2);
                    return;
                }
                return;
            default:
                fq9 fq9Var = ((jr9) obj).R;
                if (fq9Var != null && (bp9Var2 = fq9Var.a.U3) != null) {
                    bp9Var2.f(i, i2);
                    return;
                }
                return;
        }
    }

    @Override
    public final void a(do9 do9Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                gq9 gq9Var = ((zm9) obj).S;
                if (gq9Var != null) {
                    mq9 mq9Var = gq9Var.a;
                    mq9Var.r4(do9Var);
                    mq9Var.s3.L(do9Var, true);
                    return;
                }
                return;
            case 7:
            default:
                up9 up9Var = ((ut9) obj).I;
                if (up9Var != null) {
                    mq9 mq9Var2 = up9Var.a;
                    mq9Var2.r4(do9Var);
                    mq9Var2.s3.L(do9Var, true);
                    return;
                }
                return;
            case 8:
                fq9 fq9Var = ((jr9) obj).R;
                if (fq9Var != null) {
                    mq9 mq9Var3 = fq9Var.a;
                    mq9Var3.r4(do9Var);
                    mq9Var3.s3.L(do9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void a0() {
        xo9 xo9Var = (xo9) this.b;
        int i = 0;
        xo9Var.H0(false, true);
        int i2 = xo9Var.M0;
        if (i2 != 2) {
            i = i2;
        }
        xo9Var.K0(i, true);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 26:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                k5g k5gVar = (k5g) ((t5g) obj).k();
                Parcel c = k5gVar.c();
                o4g.b(c, (hfe) obj3);
                try {
                    k5gVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 27:
                b6g b6gVar = new b6g((TaskCompletionSource) obj2);
                x6g x6gVar = (x6g) ((d6g) obj).k();
                String str = ((c6g) obj3).l;
                Parcel e = x6gVar.e();
                int i = i6g.a;
                e.writeStrongBinder(b6gVar);
                e.writeString(str);
                x6gVar.f(e, 2);
                return;
            case 28:
                o06 o06Var = (o06) obj3;
                g8g g8gVar = (g8g) obj;
                g8gVar.getClass();
                w7g w7gVar = new w7g((TaskCompletionSource) obj2, (byte) 1);
                try {
                    wei weiVar = (wei) g8gVar.k();
                    Bundle B = g8gVar.B();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i2 = gjg.a;
                    obtain.writeInt(1);
                    o06Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(w7gVar);
                    weiVar.a.transact(14, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e2) {
                    Log.e("WalletClientImpl", "RemoteException during isReadyToPay", e2);
                    Bundle bundle = Bundle.EMPTY;
                    wzh.a(Status.h, Boolean.FALSE, w7gVar.c);
                    return;
                }
            default:
                lji ljiVar = (lji) obj;
                g9g g9gVar = (g9g) ljiVar.k();
                ygg yggVar = ((ghg) obj3).l;
                Parcel R = g9gVar.R();
                pig.d(R, yggVar);
                g9gVar.W(R, 18);
                g9g g9gVar2 = (g9g) ljiVar.k();
                g9gVar2.W(g9gVar2.R(), 17);
                ((TaskCompletionSource) obj2).setResult(null);
                return;
        }
    }

    @Override
    public final boolean b(float f) {
        int[] iArr;
        xo9 xo9Var = (xo9) this.b;
        FrameLayout frameLayout = xo9Var.z0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= iArr[1]) {
                z = true;
            }
        }
        xo9Var.H0(z, true);
        return z;
    }

    @Override
    public final g16 b0(View view) {
        return g16.K((xo9) this.b, view);
    }

    @Override
    public final void c(hu9 hu9Var, String str) {
        xo9 xo9Var = (xo9) this.b;
        rse rseVar = xo9Var.D0;
        if (rseVar == null) {
            rseVar = new rse(new tb9(this, (byte) 6), xo9Var.getResourceProvider());
            xo9Var.D0 = rseVar;
        }
        rseVar.k(hu9Var, str);
    }

    @Override
    public final void clear() {
        ((ArrayList) this.b).clear();
    }

    @Override
    public final void e(float f) {
        Point point = nm.q;
        if (point.x > point.y) {
            ((que) this.b).z0.movePreviewFragment(f);
        }
    }

    @Override
    public final void e0() {
        xo9 xo9Var = (xo9) this.b;
        xo9Var.M0();
        ll3 ll3Var = xo9Var.C0;
        if (ll3Var == null) {
            return;
        }
        ll3Var.setLocked(xo9Var.r0());
    }

    @Override
    public final long f(long j) {
        ArrayList arrayList = (ArrayList) this.b;
        if (!arrayList.isEmpty()) {
            if (j < ((m63) arrayList.get(0)).b) {
                return ((m63) arrayList.get(0)).b;
            }
            for (int i = 1; i < arrayList.size(); i++) {
                long j2 = ((m63) arrayList.get(i)).b;
                if (j < j2) {
                    long j3 = ((m63) arrayList.get(i - 1)).d;
                    if (j3 != -9223372036854775807L && j3 > j && j3 < j2) {
                        return j3;
                    }
                    return j2;
                }
            }
            long j4 = ((m63) pph.c(arrayList)).d;
            if (j4 != -9223372036854775807L && j < j4) {
                return j4;
            }
            return Long.MIN_VALUE;
        }
        return Long.MIN_VALUE;
    }

    @Override
    public final void finish() {
        Point point = nm.q;
        if (point.x > point.y) {
            ((que) this.b).z0.finishPreviewFragment();
        }
    }

    @Override
    public final int g0() {
        return ((lje) this.b).b;
    }

    @Override
    public final Object mo6get() {
        return new vha((fia) ((l59) this.b).mo6get());
    }

    @Override
    public final CharSequence getContentDescription() {
        lje ljeVar = (lje) this.b;
        return String.valueOf(Math.round((ljeVar.a.getProgress() * ljeVar.b) + 0.0f));
    }

    @Override
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override
    public final String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override
    public final boolean h() {
        ut9 ut9Var = (ut9) this.b;
        up9 up9Var = ut9Var.I;
        if (up9Var != null && ut9Var.a != null) {
            return up9Var.a.e5();
        }
        return false;
    }

    @Override
    public final void h1(Editable editable) {
        ut9 ut9Var = (ut9) this.b;
        nm0 nm0Var = ut9Var.a;
        if (nm0Var != null) {
            nm0Var.s = true;
            nm0Var.r = ut9Var.r.u2;
        }
        ut9Var.w();
        up9 up9Var = ut9Var.I;
        if (up9Var != null && ut9Var.a != null) {
            up9Var.a();
        }
    }

    @Override
    public final void i(jh6 jh6Var, long j, long j2, boolean z) {
        switch (this.a) {
            case 15:
                return;
            default:
                e78 e78Var = (e78) jh6Var;
                cx5 cx5Var = (cx5) this.b;
                if (cx5Var.a) {
                    eh6 a = cx5.a(e78Var, j, j2);
                    wq wqVar = (wq) cx5Var.g;
                    wqVar.getClass();
                    wqVar.o(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void i0(jq9 jq9Var, View view) {
        xo9 xo9Var = (xo9) this.b;
        g16 K = g16.K(xo9Var, view);
        K.h0 = true;
        xo9Var.B0 = zq9.c(K, xo9Var, xo9Var.getParentActivity(), xo9Var.getResourceProvider(), jq9Var, false);
    }

    @Override
    public final void i1() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                gq9 gq9Var = ((zm9) obj).S;
                if (gq9Var != null) {
                    mq9 mq9Var = gq9Var.a;
                    bp9 bp9Var = mq9Var.U3;
                    if (bp9Var != null) {
                        bp9Var.g();
                    }
                    mq9Var.s3.onContentChanged();
                    return;
                }
                return;
            default:
                fq9 fq9Var = ((jr9) obj).R;
                if (fq9Var != null) {
                    mq9 mq9Var2 = fq9Var.a;
                    bp9 bp9Var2 = mq9Var2.U3;
                    if (bp9Var2 != null) {
                        bp9Var2.g();
                    }
                    mq9Var2.s3.onContentChanged();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean j(defpackage.m63 r10, long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q19.j(m63, long):boolean");
    }

    @Override
    public final void j0() {
        ((l5f) this.b).h.c(true);
    }

    @Override
    public final int l() {
        int i;
        s87 s87Var;
        vta vtaVar = (vta) this.b;
        an0 t0 = t0();
        if (t0 != null) {
            i = t0.l();
        } else {
            i = 0;
        }
        if (vtaVar.a < 1.0f && (s87Var = vtaVar.d) != null) {
            return ro2.f(vtaVar.a, s87Var.getButtonsGlassBackgroundColor(), i);
        }
        return i;
    }

    @Override
    public final int l0() {
        int i;
        vta vtaVar = (vta) this.b;
        an0 t0 = t0();
        if (t0 != null && vtaVar.d.h()) {
            i = t0.l0();
        } else {
            i = 0;
        }
        an0 v0 = v0();
        if (v0 != null) {
            return ro2.f(vtaVar.a, v0.l0(), i);
        }
        return i;
    }

    @Override
    public final boolean l1(int i) {
        return true;
    }

    @Override
    public final void n0(long j) {
        ArrayList arrayList = (ArrayList) this.b;
        int y0 = y0(j);
        if (y0 == 0) {
            return;
        }
        long j2 = ((m63) arrayList.get(y0 - 1)).d;
        if (j2 == -9223372036854775807L || j2 >= j) {
            y0--;
        }
        arrayList.subList(0, y0).clear();
    }

    @Override
    public final void o(boolean z, float f) {
        lje ljeVar = (lje) this.b;
        ljeVar.e.L0(Math.round((ljeVar.b * f) + 0.0f), false);
    }

    @Override
    public final void o0() {
        ((l5f) this.b).h.c(false);
    }

    @Override
    public final void onContentChanged() {
        xo9 xo9Var = (xo9) this.b;
        if (xo9Var.C0 != null) {
            boolean r3 = xo9Var.T.r3();
            xo9Var.P0 = r3;
            xo9Var.C0.h(r3);
            xo9Var.C0.invalidate();
        }
        ll3 ll3Var = xo9Var.C0;
        if (ll3Var != null) {
            ll3Var.setLocked(xo9Var.r0());
        }
        Runnable runnable = xo9Var.Q0;
        nm.r(runnable);
        nm.i3(runnable, 1000L);
    }

    @Override
    public final void onPostMessage(android.webkit.WebView r8, java.lang.reflect.InvocationHandler r9, android.net.Uri r10, boolean r11, java.lang.reflect.InvocationHandler r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q19.onPostMessage(android.webkit.WebView, java.lang.reflect.InvocationHandler, android.net.Uri, boolean, java.lang.reflect.InvocationHandler):void");
    }

    @Override
    public final void onRejoinRequested() {
        nm.h3(new vm9(this, (byte) 16));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        nm.h3(new or9(this, arrayList, (byte) 16));
    }

    @Override
    public final void p(ImageReceiver imageReceiver) {
        n19 n19Var = ((r19) this.b).h.K0;
        if (n19Var != null) {
            n19Var.d();
        }
    }

    @Override
    public final hh6 p0(jh6 jh6Var, long j, long j2, IOException iOException, int i) {
        int i2;
        long j3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                ((f83) obj).a.y(iOException);
                return w37.y;
            default:
                e78 e78Var = (e78) jh6Var;
                hh6 hh6Var = w37.y;
                cx5 cx5Var = (cx5) obj;
                if (cx5Var.a) {
                    if (iOException instanceof ap5) {
                        i2 = ((ap5) iOException).c;
                    } else {
                        i2 = Integer.MAX_VALUE;
                    }
                    boolean z = false;
                    if (i2 == 410) {
                        w37 w37Var = (w37) cx5Var.j;
                        w37Var.getClass();
                        w37Var.Y(null);
                        cpb cpbVar = (cpb) cx5Var.i;
                        cpbVar.getClass();
                        cpbVar.h();
                        j3 = -9223372036854775807L;
                    } else {
                        j3 = 300000;
                        if (i2 == 429) {
                            List list = (List) e78Var.d.d.get("Retry-After");
                            if (list != null) {
                                try {
                                    j3 = 1000 * Long.parseLong((String) list.get(0));
                                } catch (NumberFormatException unused) {
                                    cdg.g("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                                }
                            }
                        } else {
                            jab jabVar = (jab) cx5Var.h;
                            if (jabVar != null) {
                                long j4 = jabVar.b;
                                if (j4 != -9223372036854775807L) {
                                    j3 = j4;
                                }
                            }
                        }
                    }
                    if (j3 != -9223372036854775807L) {
                        cpb cpbVar2 = (cpb) cx5Var.i;
                        cpbVar2.getClass();
                        cpbVar2.g(new kab(cx5Var, (byte) 1), j3);
                    } else {
                        z = true;
                    }
                    ((cpb) cx5Var.d).f(new dc8(this, iOException, z));
                    eh6 a = cx5.a(e78Var, j, j2);
                    wq wqVar = (wq) cx5Var.g;
                    wqVar.getClass();
                    wqVar.t(a, 8, iOException, z);
                }
                return hh6Var;
        }
    }

    @Override
    public final void q(int i) {
        gw2 gw2Var = (gw2) this.b;
        gw2Var.f();
        if (i != 0) {
            gw2Var.F();
        }
    }

    @Override
    public final g0g q1(View view, g0g g0gVar) {
        ooe ooeVar = (ooe) this.b;
        dx5 g = g0gVar.a.g(519);
        ooeVar.n = g;
        ooeVar.c.setPadding(g.a, g.b, g.c, g.d);
        ooeVar.b.requestLayout();
        return g0g.b;
    }

    @Override
    public final xo6 r0() {
        return null;
    }

    @Override
    public final void s() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                zm9 zm9Var = (zm9) obj;
                gq9 gq9Var = zm9Var.S;
                if (gq9Var != null) {
                    gq9Var.a.c4(zm9Var.a);
                    return;
                }
                return;
            default:
                jr9 jr9Var = (jr9) obj;
                fq9 fq9Var = jr9Var.R;
                if (fq9Var != null) {
                    fq9Var.a.c4(jr9Var.a);
                    return;
                }
                return;
        }
    }

    @Override
    public final void t(int i) {
        ((xo9) this.b).y0(74, i);
    }

    public final an0 t0() {
        s87 s87Var = ((vta) this.b).d;
        if (s87Var != null) {
            return s87Var.getMenuGlassColorProvider();
        }
        return null;
    }

    @Override
    public final che u0() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                gq9 gq9Var = ((zm9) obj).S;
                if (gq9Var == null) {
                    return null;
                }
                return gq9Var.a.getTextSelectionHelper();
            default:
                fq9 fq9Var = ((jr9) obj).R;
                if (fq9Var == null) {
                    return null;
                }
                return fq9Var.a.getTextSelectionHelper();
        }
    }

    @Override
    public final float u1() {
        float f;
        an0 t0 = t0();
        an0 v0 = v0();
        if (t0 != null) {
            f = t0.u1();
        } else {
            f = 0.0f;
        }
        if (v0 != null) {
            return nm.V1(v0.u1(), f, ((vta) this.b).a);
        }
        return f;
    }

    public final an0 v0() {
        s87 s87Var;
        vta vtaVar = (vta) this.b;
        if (vtaVar.a < 1.0f && (s87Var = vtaVar.d) != null) {
            return s87Var.getButtonsGlassColorProvider();
        }
        return null;
    }

    @Override
    public final int v1() {
        int i;
        an0 t0 = t0();
        an0 v0 = v0();
        if (t0 != null) {
            i = t0.v1();
        } else {
            i = 0;
        }
        if (v0 != null) {
            return ro2.f(((vta) this.b).a, v0.v1(), i);
        }
        return i;
    }

    @Override
    public final void w() {
        int i;
        xo9 xo9Var = (xo9) this.b;
        aq9 aq9Var = xo9Var.T.y3;
        if (aq9Var != null && aq9Var.w() && xo9Var.T.N4()) {
            i = 1;
        } else {
            i = 0;
        }
        xo9Var.K0(i, true);
        xo9Var.L0();
        xo9Var.J0();
    }

    public final int w0(int[] iArr, int i) {
        int[] iArr2;
        int b;
        e05 e05Var;
        int b2;
        short s;
        int[] iArr3;
        int i2;
        int length = iArr.length;
        d05 d05Var = (d05) this.b;
        short s2 = d05Var.e;
        e05 e05Var2 = d05Var.c;
        boolean z = d05Var.g;
        short s3 = d05Var.e;
        if (length < s2) {
            if (i >= 0 && i <= iArr.length) {
                int i3 = 0;
                for (int i4 : iArr) {
                    if (i4 < 0 || i4 >= s3) {
                        throw new Exception("Invalid codeword value");
                    }
                }
                int i5 = s3 - 1;
                int i6 = (z ? 1 : 0) % i5;
                if (i6 < 0) {
                    i6 += i5;
                }
                int[] iArr4 = null;
                for (int i7 = 0; i7 < i; i7++) {
                    int b3 = d05Var.b(iArr, i6);
                    if (b3 != 0) {
                        if (iArr4 == null) {
                            iArr4 = new int[i];
                        }
                        iArr4[(i - 1) - i7] = b3;
                    }
                    i6++;
                    if (i6 == i5) {
                        i6 = 0;
                    }
                }
                if (iArr4 == null) {
                    return 0;
                }
                e05 e05Var3 = new e05(d05Var, iArr4);
                int i8 = 1;
                e05 a = d05Var.a(i, 1);
                if (a.c() >= e05Var3.c()) {
                    e05 e05Var4 = d05Var.d;
                    e05 e05Var5 = e05Var2;
                    while (!e05Var3.d() && (e05Var3.c() << i8) >= i) {
                        if (!e05Var3.d()) {
                            int c = d05Var.c(e05Var3.b(e05Var3.c()));
                            e05 e05Var6 = e05Var2;
                            while (a.c() >= e05Var3.c() && !a.d()) {
                                int c2 = a.c() - e05Var3.c();
                                int e = d05Var.e(a.b(a.c()), c);
                                e05Var6 = e05Var6.a(d05Var.a(c2, e));
                                a = a.a(e05Var3.g(c2, e));
                                i8 = i8;
                            }
                            int i9 = i8;
                            e05 a2 = e05Var6.f(e05Var4).a(e05Var5);
                            if (!a.d() && a.c() >= e05Var3.c()) {
                                throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + a + ", rLast: " + e05Var3);
                            }
                            e05 e05Var7 = a;
                            a = e05Var3;
                            e05Var3 = e05Var7;
                            e05Var5 = e05Var4;
                            e05Var4 = a2;
                            i8 = i9;
                        } else {
                            throw new Exception("r_{i-1} was zero");
                        }
                    }
                    int i10 = i8;
                    int b4 = e05Var4.b(0);
                    if (b4 != 0) {
                        int c3 = d05Var.c(b4);
                        e05 e2 = e05Var4.e(c3);
                        e05 e3 = e05Var3.e(c3);
                        if (!e3.d() && e3.c() < e2.c()) {
                            e05[] e05VarArr = new e05[2];
                            e05VarArr[0] = e2;
                            e05VarArr[i10] = e3;
                            e05 e05Var8 = e05VarArr[0];
                            e05 e05Var9 = e05VarArr[i10];
                            int c4 = e05Var8.c();
                            if (c4 == i10) {
                                iArr2 = new int[]{e05Var8.b(i10)};
                            } else {
                                int[] iArr5 = new int[c4];
                                int i11 = 0;
                                for (int i12 = 1; i12 < s3 && i11 < c4; i12++) {
                                    if (i12 == 0) {
                                        b = e05Var8.b(0);
                                    } else {
                                        d05 d05Var2 = e05Var8.a;
                                        b = d05Var2.b(e05Var8.b, d05Var2.d(i12));
                                    }
                                    if (b == 0) {
                                        iArr5[i11] = d05Var.c(i12);
                                        i11++;
                                    }
                                }
                                if (i11 == c4) {
                                    iArr2 = iArr5;
                                } else {
                                    throw new Exception("Error locator degree does not match number of roots");
                                }
                            }
                            int length2 = iArr2.length;
                            int[] iArr6 = new int[length2];
                            for (int i13 = 0; i13 < iArr2.length; i13++) {
                                int length3 = (iArr.length - 1) - d05Var.d(iArr2[i13]);
                                if (length3 >= 0) {
                                    iArr6[i13] = length3;
                                } else {
                                    throw new Exception("Bad error location");
                                }
                            }
                            int length4 = iArr2.length;
                            int[] iArr7 = new int[length4];
                            int i14 = s3 - 1;
                            int i15 = (z ? 1 : 0) % i14;
                            if (i15 < 0) {
                                i15 += i14;
                            }
                            int i16 = 0;
                            while (i16 < length4) {
                                int c5 = d05Var.c(iArr2[i16]);
                                int d = d05Var.d(c5);
                                int i17 = 1;
                                while (i3 < length4) {
                                    if (i16 != i3) {
                                        i17 = d05Var.e(i17, d05Var.f(iArr2[i3], d) ^ 1);
                                    }
                                    i3++;
                                }
                                if (c5 == 0) {
                                    b2 = e05Var9.b(0);
                                    e05Var = e05Var9;
                                } else {
                                    d05 d05Var3 = e05Var9.a;
                                    e05Var = e05Var9;
                                    b2 = d05Var3.b(e05Var9.b, d05Var3.d(c5));
                                }
                                int e4 = d05Var.e(b2, d05Var.c(i17));
                                iArr7[i16] = e4;
                                if (i15 != 0) {
                                    if (i15 == 1) {
                                        s = s3;
                                        iArr3 = iArr6;
                                    } else {
                                        s = s3;
                                        iArr3 = iArr6;
                                        int i18 = (int) ((d * i15) % i14);
                                        int[] iArr8 = d05Var.a;
                                        if (i18 >= 0 && i18 < iArr8.length) {
                                            i2 = iArr8[i18];
                                        } else {
                                            int i19 = s - 1;
                                            int i20 = i18 % i19;
                                            if (i20 < 0) {
                                                i20 += i19;
                                            }
                                            i2 = iArr8[i20];
                                        }
                                        c5 = i2;
                                    }
                                    iArr7[i16] = d05Var.e(e4, c5);
                                } else {
                                    s = s3;
                                    iArr3 = iArr6;
                                }
                                i16++;
                                s3 = s;
                                iArr6 = iArr3;
                                i3 = 0;
                                e05Var9 = e05Var;
                            }
                            int[] iArr9 = iArr6;
                            for (int i21 = 0; i21 < length2; i21++) {
                                int i22 = iArr9[i21];
                                iArr[i22] = iArr[i22] ^ iArr7[i21];
                            }
                            return iArr2.length;
                        }
                        throw new Exception("Error evaluator degree is not less than error locator degree");
                    }
                    throw new Exception("sigmaTilde(0) was zero");
                }
                q78.d();
                return 0;
            }
            throw new Exception("Invalid number of error correction codewords");
        }
        throw new Exception("Received data length exceeds field maximum");
    }

    @Override
    public final void x(int i, int i2) {
        bp9 bp9Var;
        ut9 ut9Var = (ut9) this.b;
        up9 up9Var = ut9Var.I;
        if (up9Var != null && ut9Var.a != null && (bp9Var = up9Var.a.U3) != null) {
            bp9Var.f(i, i2);
        }
    }

    public final void x0(ia iaVar) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        byte b = iaVar.a;
        if (b != 1) {
            if (b != 2) {
                if (b != 4) {
                    if (b != 8) {
                        return;
                    }
                    recyclerView.y.W(recyclerView, iaVar.b, iaVar.d);
                    return;
                }
                recyclerView.y.Z(recyclerView, iaVar.b, iaVar.d, iaVar.c);
                return;
            }
            recyclerView.y.X(recyclerView, iaVar.b, iaVar.d);
            return;
        }
        recyclerView.y.U(recyclerView, iaVar.b, iaVar.d);
    }

    public final int y0(long j) {
        ArrayList arrayList = (ArrayList) this.b;
        for (int i = 0; i < arrayList.size(); i++) {
            if (j < ((m63) arrayList.get(i)).b) {
                return i;
            }
        }
        return arrayList.size();
    }

    @Override
    public final void z(boolean z, float f) {
        ((o7b) this.b).a(Boolean.FALSE, Float.valueOf(f));
    }

    @Override
    public final void z0(CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                gq9 gq9Var = ((zm9) obj).S;
                if (gq9Var != null && charSequence != null && charSequence.length() > 0) {
                    gq9Var.a.D4(charSequence.toString());
                    return;
                }
                return;
            default:
                fq9 fq9Var = ((jr9) obj).R;
                if (fq9Var != null && charSequence != null && charSequence.length() > 0) {
                    fq9Var.a.D4(charSequence.toString());
                    return;
                }
                return;
        }
    }

    public q19(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public q19(f98 f98Var) {
        this.a = (byte) 2;
        this.b = (khg) f98Var.b;
    }

    @Override
    public final void N() {
    }

    @Override
    public final void h0() {
    }

    @Override
    public final void q0() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void y() {
    }

    @Override
    public final void F(float f) {
    }

    @Override
    public final void F1(ArrayList arrayList) {
    }

    @Override
    public final void H(boolean z) {
    }

    @Override
    public final void O(float f) {
    }

    @Override
    public final void Q(int i) {
    }

    @Override
    public final void T(long j) {
    }

    @Override
    public final void X(boolean z) {
    }

    @Override
    public final void Z(float f) {
    }

    @Override
    public final void c0(float f) {
    }

    @Override
    public final void d(int i) {
    }

    @Override
    public final void f0(float f) {
    }

    @Override
    public final void g(float f) {
    }

    @Override
    public final void k0(float f) {
    }

    @Override
    public final void n(float f) {
    }

    @Override
    public final void s0(long j) {
    }

    @Override
    public final void w1(do9 do9Var) {
    }

    @Override
    public final void J(int i, Drawable drawable) {
    }

    @Override
    public final void K(float f, int i) {
    }

    @Override
    public final void L(do9 do9Var, boolean z) {
    }

    @Override
    public final void Y(float f, int i) {
    }

    @Override
    public final void d0(float f, int i) {
    }

    @Override
    public final void m(float f, float f2) {
    }

    @Override
    public final void m0(int i, long j) {
    }

    @Override
    public final void r(long j, boolean z) {
    }

    @Override
    public final void k(View view, float f, float f2) {
    }

    @Override
    public final void r1(View view, float f, float f2) {
    }

    @Override
    public final void v(View view, float f, float f2) {
    }

    private final void K0(jh6 jh6Var, long j, long j2, boolean z) {
    }

    private final void M0(jh6 jh6Var, long j, long j2, int i) {
    }

    @Override
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
