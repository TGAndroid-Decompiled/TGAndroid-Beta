package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.text.Editable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class li4 implements hb9, rjc, snc, rm5, ym5, j70, y94, i19, k18, e40, ai4, d22, yc9, ml0, ghb {
    public final byte a;
    public Object b;

    public li4(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.b = or5.p();
                return;
            case 13:
                this.b = new LinkedHashMap(0, 0.75f, true);
                return;
            default:
                this.b = new pt4(5, 1.0f, false, (byte) 0);
                return;
        }
    }

    @Override
    public final void A() {
        c84 c84Var = ((pp6) this.b).Y;
        if (c84Var != null) {
            c84Var.a.j0 = true;
        }
    }

    @Override
    public final void A0(long j, int i, long j2) {
        ni2 ni2Var = ((pp6) this.b).b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new v30(ni2Var, i, j, j2, (byte) 0));
        }
    }

    @Override
    public final boolean B(int i) {
        return false;
    }

    @Override
    public final boolean B0() {
        return false;
    }

    @Override
    public final void C(long j, int i, ca8 ca8Var) {
        int i2 = ProfileStoriesView.t0;
        ((av8) this.b).f(true, false);
        ca8Var.run();
    }

    @Override
    public final void D(float f, int i) {
        ((fa6) this.b).h(f);
    }

    @Override
    public final void E(int i, int i2) {
        xf5 xf5Var = (xf5) this.b;
        xf5Var.X = i;
        gl.W3(xf5Var.b);
    }

    @Override
    public final void F(float f) {
        switch (this.a) {
            case 14:
                pg8 pg8Var = (pg8) this.b;
                gb8.e(pg8Var.a).k("-1", f);
                pg8Var.e.setBrushSize(f);
                return;
            default:
                vfb vfbVar = (vfb) this.b;
                gb8.e(vfbVar.v1).k(String.valueOf(h11.a.indexOf(vfbVar.E0.getCurrentBrush())), f);
                hlb hlbVar = vfbVar.q1;
                hlbVar.c = f;
                vfbVar.D0(hlbVar, null, false);
                return;
        }
    }

    public final android.view.ViewGroup H(android.app.Activity r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.li4.H(android.app.Activity, int):android.view.ViewGroup");
    }

    public final void I() {
        ((hr4) this.b).d.R();
    }

    @Override
    public final void J(pi5 pi5Var) {
        ni2 ni2Var = ((pp6) this.b).b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new w30(ni2Var, pi5Var, (byte) 1));
        }
    }

    @Override
    public final int K1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        zl0 zl0Var = profileActivity.M5;
        return zsb.p1(profileActivity.e2(), zl0Var.a(zl0Var.e));
    }

    public final void N(vc9 vc9Var, z49 z49Var, z49 z49Var2) {
        int i;
        int i2;
        boolean z;
        vc9 U;
        int i3;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.b.l(vc9Var);
        recyclerView.h(vc9Var);
        vc9Var.q(false);
        yqa yqaVar = (yqa) recyclerView.d0;
        yqaVar.getClass();
        int i4 = z49Var.b;
        int i5 = z49Var.c;
        View view = vc9Var.a;
        if (z49Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = z49Var2.b;
            i = z49Var2.c;
            i2 = i6;
        }
        if (!vc9Var.j() && (i4 != i2 || i5 != i)) {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            z = yqaVar.r(vc9Var, z49Var, i4, i5, i2, i);
        } else {
            int i7 = vc9Var.h;
            int i8 = -1;
            if (i7 != -1) {
                for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                    View childAt = recyclerView.getChildAt(i9);
                    if (childAt != null && (U = recyclerView.U(childAt)) != null && !U.j() && (i3 = U.h) >= 0 && i3 < i7 && i3 > i8) {
                        i8 = i3;
                    }
                }
            }
            vc9Var.i = (vc9Var.h - i8) + (i8 * 1000);
            yqaVar.s(vc9Var, z49Var);
            z = true;
        }
        if (z) {
            recyclerView.p0();
        }
    }

    public final byte P() {
        int read = ((u51) this.b).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    public final int Q() {
        return ((P() & 255) << 24) | ((P() & 255) << 16) | ((P() & 255) << 8) | (P() & 255);
    }

    public final int R() {
        return ((P() & Byte.MAX_VALUE) << 21) | ((P() & Byte.MAX_VALUE) << 14) | ((P() & Byte.MAX_VALUE) << 7) | (P() & Byte.MAX_VALUE);
    }

    public final void S(long j) {
        long j2 = 0;
        while (j2 < j) {
            long skip = ((u51) this.b).skip(j - j2);
            if (skip > 0) {
                j2 += skip;
            } else {
                throw new EOFException();
            }
        }
    }

    public final void T(vc9 vc9Var) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        gc9 gc9Var = recyclerView.y;
        View view = vc9Var.a;
        qi2 qi2Var = recyclerView.b;
        u07 u07Var = gc9Var.a;
        xb9 xb9Var = (xb9) u07Var.b;
        int indexOfChild = ((RecyclerView) xb9Var.b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((bi2) u07Var.c).y(indexOfChild)) {
                u07Var.C0(view);
            }
            xb9Var.G(indexOfChild);
        }
        qi2Var.h(view);
    }

    @Override
    public final int V() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        zl0 zl0Var = profileActivity.M5;
        return yn2.f(profileActivity.e2(), 553648127, zl0Var.a(zl0Var.c));
    }

    @Override
    public final void W() {
        ((pp6) this.b).u();
    }

    @Override
    public final void a(float f) {
        byte b = this.a;
    }

    @Override
    public final boolean b() {
        switch (this.a) {
            case 4:
                return true;
            default:
                return !((dq7) this.b).M;
        }
    }

    @Override
    public final void b0() {
        gl.u1(((h58) this.b).fragmentView.findFocus());
    }

    @Override
    public final void c(int i, boolean z) {
        m05 m05Var = (m05) this.b;
        if (m05Var.h2 == i) {
            return;
        }
        m05Var.h2 = i;
        m05Var.Z1.g();
        m05Var.P1.O(true);
    }

    @Override
    public final void dismiss() {
        ((xf5) this.b).x.d(true);
    }

    @Override
    public final void e() {
        ((dq7) this.b).u();
    }

    @Override
    public final void e0(Exception exc) {
        xkd.d("MediaCodecAudioRenderer", "Audio sink error", exc);
        ni2 ni2Var = ((pp6) this.b).b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new t30(ni2Var, exc, (byte) 1));
        }
    }

    @Override
    public final void f(int i) {
        ll6 ll6Var;
        pp6 pp6Var = (pp6) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (ll6Var = pp6Var.d1) != null) {
            ll6Var.d(i);
        }
        ni2 ni2Var = pp6Var.b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new yd(ni2Var, i, (byte) 4));
        }
    }

    @Override
    public final void g() {
        ((zi4) this.b).j0.finish();
    }

    @Override
    public final int g0() {
        return 0;
    }

    @Override
    public final float g1() {
        return 0.0f;
    }

    @Override
    public final float get() {
        switch (this.a) {
            case 14:
                pg8 pg8Var = (pg8) this.b;
                h11 currentBrush = pg8Var.e.getCurrentBrush();
                int i = pg8Var.a;
                if (currentBrush == null) {
                    return gb8.e(i).i;
                }
                return gb8.e(i).f("-1", currentBrush.c());
            default:
                vfb vfbVar = (vfb) this.b;
                h11 currentBrush2 = vfbVar.E0.getCurrentBrush();
                int i2 = vfbVar.v1;
                if (currentBrush2 == null) {
                    return gb8.e(i2).i;
                }
                return gb8.e(i2).f(String.valueOf(h11.a.indexOf(currentBrush2)), currentBrush2.c());
        }
    }

    @Override
    public final boolean mo21h(float f, float f2, int i, View view) {
        zi4 zi4Var = (zi4) this.b;
        if (view instanceof uja) {
            zi4Var.f(((uja) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof xja) {
            zi4Var.f(((xja) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof qja) {
            zi4Var.f(((qja) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof zx2) {
            zi4Var.f(((zx2) view).getMessageObject(), view, 0);
            return true;
        } else {
            if (view instanceof tg3) {
                if (!zi4Var.p0.j0()) {
                    tg3 tg3Var = (tg3) view;
                    if (tg3Var.Z(f)) {
                        zi4Var.j0.C(tg3Var);
                        return true;
                    }
                }
                zi4Var.f(((tg3) view).getMessage(), view, 0);
            }
            return true;
        }
    }

    @Override
    public final int h1() {
        return 0;
    }

    @Override
    public final void i(boolean z) {
        ni2 ni2Var = ((pp6) this.b).b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new xfc((byte) 3, ni2Var, z));
        }
    }

    @Override
    public final void i0() {
        ((pp6) this.b).l1 = true;
    }

    @Override
    public final void invalidate() {
        ((wn4) this.b).o.invalidate();
    }

    @Override
    public final boolean k(di4 di4Var) {
        return false;
    }

    @Override
    public final void k0(View view, boolean z) {
        if (z == ((qd8) this.b).Y && (view instanceof jc8)) {
            jc8 jc8Var = (jc8) view;
            jc8Var.y.d(jc8Var);
        }
    }

    @Override
    public final void l(float f) {
        ((zi4) this.b).j0.k(f);
    }

    @Override
    public final void m(long j) {
        pp6 pp6Var = (pp6) this.b;
        pp6Var.o1 = true;
        ni2 ni2Var = pp6Var.b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new ht(ni2Var, j, (byte) 2));
        }
    }

    @Override
    public final boolean n(long j, int i, int i2, int i3, hhb hhbVar) {
        ImageReceiver imageReceiver;
        xz8 xz8Var;
        xz8 xz8Var2;
        xz8 xz8Var3;
        xz8 xz8Var4;
        hhbVar.b = null;
        hhbVar.c = null;
        av8 av8Var = (av8) this.b;
        xu8 xu8Var = av8Var.h;
        ArrayList arrayList = av8Var.x;
        if (av8Var.O < 0.2f) {
            hhbVar.b = xu8Var.getImageReceiver();
            hhbVar.c = null;
            hhbVar.a = xu8Var;
            hhbVar.h = 0.0f;
            hhbVar.i = gl.q.y;
            hhbVar.g = (View) av8Var.getParent();
            hhbVar.d = av8Var.E;
            hhbVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 < arrayList.size()) {
                xz8 xz8Var5 = (xz8) arrayList.get(i4);
                if (xz8Var5.e >= 1.0f && xz8Var5.a == i2) {
                    int i5 = i4 - 1;
                    if (i5 >= 0) {
                        xz8Var3 = (xz8) arrayList.get(i5);
                    } else {
                        xz8Var3 = null;
                    }
                    int i6 = i4 - 2;
                    if (i6 >= 0) {
                        xz8Var4 = (xz8) arrayList.get(i6);
                    } else {
                        xz8Var4 = null;
                    }
                    xz8 d = ProfileStoriesView.d(xz8Var3, xz8Var4, xz8Var5);
                    imageReceiver = xz8Var5.b;
                    xz8Var2 = d;
                    xz8Var = xz8Var5;
                } else {
                    i4++;
                }
            } else {
                imageReceiver = null;
                xz8Var = null;
                xz8Var2 = null;
                break;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        hhbVar.c = imageReceiver;
        hhbVar.b = null;
        hhbVar.a = av8Var;
        hhbVar.h = 0.0f;
        hhbVar.i = gl.q.y;
        hhbVar.g = (View) av8Var.getParent();
        if (xz8Var != null && xz8Var2 != null) {
            hhbVar.f = new wg(this, new RectF(xz8Var.m), xz8Var, new RectF(xz8Var2.m), xz8Var2);
            return true;
        }
        hhbVar.f = null;
        return true;
    }

    @Override
    public final boolean o() {
        return false;
    }

    @Override
    public final void p(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final void q(boolean z) {
        qd8 qd8Var = (qd8) this.b;
        qd8Var.X = z ? (byte) 1 : (byte) 0;
        if (z) {
            qd8.Z(qd8Var).getView().requestDisallowInterceptTouchEvent(true);
        }
        qd8Var.L.i1(true);
    }

    @Override
    public final int r1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        zl0 zl0Var = profileActivity.M5;
        return zsb.p1(profileActivity.e2(), zl0Var.a(zl0Var.b));
    }

    @Override
    public final boolean s0(int i) {
        Object obj;
        qd8 qd8Var = (qd8) this.b;
        hr6 hr6Var = qd8Var.K;
        if (hr6Var != null) {
            obj = Integer.valueOf(((rr6) hr6Var.e.get(i)).C);
        } else {
            obj = ((vr6) qd8Var.f.get(i)).B;
        }
        return qd8Var.b.containsKey(obj);
    }

    @Override
    public final void t(pi5 pi5Var) {
        ni2 ni2Var = ((pp6) this.b).b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new w30(ni2Var, pi5Var, (byte) 0));
        }
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                yhb yhbVar = yhb.e;
                StringBuffer stringBuffer = new StringBuffer("execution(");
                stringBuffer.append(((ha) this.b).m());
                stringBuffer.append(")");
                return stringBuffer.toString();
            case 17:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.b).flattenToShortString() + " }";
            default:
                return super.toString();
        }
    }

    @Override
    public final int u(int i) {
        return 0;
    }

    @Override
    public final int u0() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        zl0 zl0Var = profileActivity.M5;
        return yn2.f(profileActivity.e2(), 352321535, zl0Var.a(zl0Var.d));
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        ((fa6) this.b).h(f);
    }

    @Override
    public final void v0() {
        c84 c84Var = ((pp6) this.b).Y;
        if (c84Var != null) {
            c84Var.a();
        }
    }

    @Override
    public final boolean w(int i) {
        if (((qd8) this.b).M.d(i) == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final float w0() {
        return -1.0f;
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void y() {
        ((pp6) this.b).n1 = true;
    }

    @Override
    public final float y0() {
        return -1.0f;
    }

    @Override
    public final void z(bi4 bi4Var, boolean z) {
        vr1 vr1Var = ((dq7) this.b).w;
        if (vr1Var != null) {
            vr1Var.E(bi4Var.a);
        }
    }

    @Override
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        j22 j22Var;
        h58 h58Var = (h58) this.b;
        if (h58Var.getParentActivity() != null && (j22Var = h58Var.S0) != null) {
            if (i != 8) {
                if (i == 7) {
                    j22Var.W(true);
                } else {
                    j22Var.Y(i);
                    h58Var.H1(i);
                    return;
                }
            }
            HashMap<Object, Object> selectedPhotos = h58Var.S0.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = h58Var.S0.p1.getSelectedPhotosOrder();
            if (!selectedPhotos.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                    rr6 rr6Var = (rr6) selectedPhotos.get(selectedPhotosOrder.get(i4));
                    ?? obj = new Object();
                    String str = rr6Var.h;
                    if (str != null) {
                        obj.c = str;
                    } else {
                        obj.c = rr6Var.I;
                    }
                    arrayList.add(obj);
                    rr6Var.e();
                }
                h58Var.I1(arrayList);
            }
        }
    }

    @Override
    public final void G() {
    }

    @Override
    public final void L() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void d0() {
    }

    private final void K(float f) {
    }

    private final void M(float f) {
    }

    @Override
    public final void O(ArrayList arrayList) {
    }

    @Override
    public final void f0(Object obj) {
    }

    @Override
    public final void j(boolean z) {
    }

    @Override
    public final void q0(TLRPC.User user) {
    }

    @Override
    public final void r(int i) {
    }

    public li4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public li4(byte b, boolean z) {
        this.a = b;
    }

    @Override
    public final void s(int i, int i2) {
    }

    @Override
    public final Object mo14get() {
        return new fe6((Context) ((eo3) this.b).b);
    }

    @Override
    public final void n0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
