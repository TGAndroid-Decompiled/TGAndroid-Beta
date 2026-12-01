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
public final class mi4 implements kb9, ujc, vnc, sm5, zm5, j70, z94, l19, n18, e40, bi4, d22, bd9, ml0, jhb {
    public final byte a;
    public Object b;

    public mi4(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.b = pr5.p();
                return;
            case 13:
                this.b = new LinkedHashMap(0, 0.75f, true);
                return;
            default:
                this.b = new qt4(5, 1.0f, false, (byte) 0);
                return;
        }
    }

    @Override
    public final void A() {
        d84 d84Var = ((qp6) this.b).Y;
        if (d84Var != null) {
            d84Var.a.j0 = true;
        }
    }

    @Override
    public final void A0(long j, int i, long j2) {
        ni2 ni2Var = ((qp6) this.b).b1;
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
    public final void C(long j, int i, fa8 fa8Var) {
        int i2 = ProfileStoriesView.t0;
        ((dv8) this.b).f(true, false);
        fa8Var.run();
    }

    @Override
    public final void D(float f, int i) {
        ((fa6) this.b).h(f);
    }

    @Override
    public final void E(int i, int i2) {
        yf5 yf5Var = (yf5) this.b;
        yf5Var.X = i;
        gl.W3(yf5Var.b);
    }

    @Override
    public final void F(float f) {
        switch (this.a) {
            case 14:
                sg8 sg8Var = (sg8) this.b;
                jb8.e(sg8Var.a).k("-1", f);
                sg8Var.e.setBrushSize(f);
                return;
            default:
                yfb yfbVar = (yfb) this.b;
                jb8.e(yfbVar.v1).k(String.valueOf(h11.a.indexOf(yfbVar.E0.getCurrentBrush())), f);
                klb klbVar = yfbVar.q1;
                klbVar.c = f;
                yfbVar.D0(klbVar, null, false);
                return;
        }
    }

    public final android.view.ViewGroup H(android.app.Activity r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mi4.H(android.app.Activity, int):android.view.ViewGroup");
    }

    public final void I() {
        ((ir4) this.b).d.R();
    }

    @Override
    public final void J(qi5 qi5Var) {
        ni2 ni2Var = ((qp6) this.b).b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new w30(ni2Var, qi5Var, (byte) 1));
        }
    }

    @Override
    public final int K1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        zl0 zl0Var = profileActivity.M5;
        return ctb.p1(profileActivity.e2(), zl0Var.a(zl0Var.e));
    }

    public final void N(yc9 yc9Var, c59 c59Var, c59 c59Var2) {
        int i;
        int i2;
        boolean z;
        yc9 U;
        int i3;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.b.l(yc9Var);
        recyclerView.h(yc9Var);
        yc9Var.q(false);
        bra braVar = (bra) recyclerView.d0;
        braVar.getClass();
        int i4 = c59Var.b;
        int i5 = c59Var.c;
        View view = yc9Var.a;
        if (c59Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = c59Var2.b;
            i = c59Var2.c;
            i2 = i6;
        }
        if (!yc9Var.j() && (i4 != i2 || i5 != i)) {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            z = braVar.r(yc9Var, c59Var, i4, i5, i2, i);
        } else {
            int i7 = yc9Var.h;
            int i8 = -1;
            if (i7 != -1) {
                for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                    View childAt = recyclerView.getChildAt(i9);
                    if (childAt != null && (U = recyclerView.U(childAt)) != null && !U.j() && (i3 = U.h) >= 0 && i3 < i7 && i3 > i8) {
                        i8 = i3;
                    }
                }
            }
            yc9Var.i = (yc9Var.h - i8) + (i8 * 1000);
            braVar.s(yc9Var, c59Var);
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

    public final void T(yc9 yc9Var) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        jc9 jc9Var = recyclerView.y;
        View view = yc9Var.a;
        qi2 qi2Var = recyclerView.b;
        v07 v07Var = jc9Var.a;
        ac9 ac9Var = (ac9) v07Var.b;
        int indexOfChild = ((RecyclerView) ac9Var.b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((bi2) v07Var.c).y(indexOfChild)) {
                v07Var.C0(view);
            }
            ac9Var.G(indexOfChild);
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
        ((qp6) this.b).u();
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
                return !((gq7) this.b).M;
        }
    }

    @Override
    public final void b0() {
        gl.u1(((j58) this.b).fragmentView.findFocus());
    }

    @Override
    public final void c(int i, boolean z) {
        n05 n05Var = (n05) this.b;
        if (n05Var.h2 == i) {
            return;
        }
        n05Var.h2 = i;
        n05Var.Z1.g();
        n05Var.P1.O(true);
    }

    @Override
    public final void dismiss() {
        ((yf5) this.b).x.d(true);
    }

    @Override
    public final void e() {
        ((gq7) this.b).u();
    }

    @Override
    public final void e0(Exception exc) {
        ald.d("MediaCodecAudioRenderer", "Audio sink error", exc);
        ni2 ni2Var = ((qp6) this.b).b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new t30(ni2Var, exc, (byte) 1));
        }
    }

    @Override
    public final void f(int i) {
        ml6 ml6Var;
        qp6 qp6Var = (qp6) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (ml6Var = qp6Var.d1) != null) {
            ml6Var.d(i);
        }
        ni2 ni2Var = qp6Var.b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new yd(ni2Var, i, (byte) 4));
        }
    }

    @Override
    public final void g() {
        ((aj4) this.b).j0.finish();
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
                sg8 sg8Var = (sg8) this.b;
                h11 currentBrush = sg8Var.e.getCurrentBrush();
                int i = sg8Var.a;
                if (currentBrush == null) {
                    return jb8.e(i).i;
                }
                return jb8.e(i).f("-1", currentBrush.c());
            default:
                yfb yfbVar = (yfb) this.b;
                h11 currentBrush2 = yfbVar.E0.getCurrentBrush();
                int i2 = yfbVar.v1;
                if (currentBrush2 == null) {
                    return jb8.e(i2).i;
                }
                return jb8.e(i2).f(String.valueOf(h11.a.indexOf(currentBrush2)), currentBrush2.c());
        }
    }

    @Override
    public final boolean mo23h(float f, float f2, int i, View view) {
        aj4 aj4Var = (aj4) this.b;
        if (view instanceof xja) {
            aj4Var.f(((xja) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof aka) {
            aj4Var.f(((aka) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof tja) {
            aj4Var.f(((tja) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof zx2) {
            aj4Var.f(((zx2) view).getMessageObject(), view, 0);
            return true;
        } else {
            if (view instanceof tg3) {
                if (!aj4Var.p0.j0()) {
                    tg3 tg3Var = (tg3) view;
                    if (tg3Var.Z(f)) {
                        aj4Var.j0.C(tg3Var);
                        return true;
                    }
                }
                aj4Var.f(((tg3) view).getMessage(), view, 0);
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
        ni2 ni2Var = ((qp6) this.b).b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new agc((byte) 3, ni2Var, z));
        }
    }

    @Override
    public final void i0() {
        ((qp6) this.b).l1 = true;
    }

    @Override
    public final void invalidate() {
        ((xn4) this.b).o.invalidate();
    }

    @Override
    public final boolean k(ei4 ei4Var) {
        return false;
    }

    @Override
    public final void k0(View view, boolean z) {
        if (z == ((td8) this.b).Y && (view instanceof mc8)) {
            mc8 mc8Var = (mc8) view;
            mc8Var.y.d(mc8Var);
        }
    }

    @Override
    public final void l(float f) {
        ((aj4) this.b).j0.k(f);
    }

    @Override
    public final void m(long j) {
        qp6 qp6Var = (qp6) this.b;
        qp6Var.o1 = true;
        ni2 ni2Var = qp6Var.b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new ht(ni2Var, j, (byte) 2));
        }
    }

    @Override
    public final boolean n(long j, int i, int i2, int i3, khb khbVar) {
        ImageReceiver imageReceiver;
        a09 a09Var;
        a09 a09Var2;
        a09 a09Var3;
        a09 a09Var4;
        khbVar.b = null;
        khbVar.c = null;
        dv8 dv8Var = (dv8) this.b;
        av8 av8Var = dv8Var.h;
        ArrayList arrayList = dv8Var.x;
        if (dv8Var.O < 0.2f) {
            khbVar.b = av8Var.getImageReceiver();
            khbVar.c = null;
            khbVar.a = av8Var;
            khbVar.h = 0.0f;
            khbVar.i = gl.q.y;
            khbVar.g = (View) dv8Var.getParent();
            khbVar.d = dv8Var.E;
            khbVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 < arrayList.size()) {
                a09 a09Var5 = (a09) arrayList.get(i4);
                if (a09Var5.e >= 1.0f && a09Var5.a == i2) {
                    int i5 = i4 - 1;
                    if (i5 >= 0) {
                        a09Var3 = (a09) arrayList.get(i5);
                    } else {
                        a09Var3 = null;
                    }
                    int i6 = i4 - 2;
                    if (i6 >= 0) {
                        a09Var4 = (a09) arrayList.get(i6);
                    } else {
                        a09Var4 = null;
                    }
                    a09 d = ProfileStoriesView.d(a09Var3, a09Var4, a09Var5);
                    imageReceiver = a09Var5.b;
                    a09Var2 = d;
                    a09Var = a09Var5;
                } else {
                    i4++;
                }
            } else {
                imageReceiver = null;
                a09Var = null;
                a09Var2 = null;
                break;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        khbVar.c = imageReceiver;
        khbVar.b = null;
        khbVar.a = dv8Var;
        khbVar.h = 0.0f;
        khbVar.i = gl.q.y;
        khbVar.g = (View) dv8Var.getParent();
        if (a09Var != null && a09Var2 != null) {
            khbVar.f = new wg(this, new RectF(a09Var.m), a09Var, new RectF(a09Var2.m), a09Var2);
            return true;
        }
        khbVar.f = null;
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
        td8 td8Var = (td8) this.b;
        td8Var.X = z ? (byte) 1 : (byte) 0;
        if (z) {
            td8.Z(td8Var).getView().requestDisallowInterceptTouchEvent(true);
        }
        td8Var.L.i1(true);
    }

    @Override
    public final int r1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        zl0 zl0Var = profileActivity.M5;
        return ctb.p1(profileActivity.e2(), zl0Var.a(zl0Var.b));
    }

    @Override
    public final boolean s0(int i) {
        Object obj;
        td8 td8Var = (td8) this.b;
        ir6 ir6Var = td8Var.K;
        if (ir6Var != null) {
            obj = Integer.valueOf(((sr6) ir6Var.e.get(i)).C);
        } else {
            obj = ((wr6) td8Var.f.get(i)).B;
        }
        return td8Var.b.containsKey(obj);
    }

    @Override
    public final void t(qi5 qi5Var) {
        ni2 ni2Var = ((qp6) this.b).b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new w30(ni2Var, qi5Var, (byte) 0));
        }
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                bib bibVar = bib.e;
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
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        ((fa6) this.b).h(f);
    }

    @Override
    public final void v0() {
        d84 d84Var = ((qp6) this.b).Y;
        if (d84Var != null) {
            d84Var.a();
        }
    }

    @Override
    public final boolean w(int i) {
        if (((td8) this.b).M.d(i) == 0) {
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
        ((qp6) this.b).n1 = true;
    }

    @Override
    public final float y0() {
        return -1.0f;
    }

    @Override
    public final void z(ci4 ci4Var, boolean z) {
        vr1 vr1Var = ((gq7) this.b).w;
        if (vr1Var != null) {
            vr1Var.E(ci4Var.a);
        }
    }

    @Override
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        j22 j22Var;
        j58 j58Var = (j58) this.b;
        if (j58Var.getParentActivity() != null && (j22Var = j58Var.S0) != null) {
            if (i != 8) {
                if (i == 7) {
                    j22Var.W(true);
                } else {
                    j22Var.Y(i);
                    j58Var.H1(i);
                    return;
                }
            }
            HashMap<Object, Object> selectedPhotos = j58Var.S0.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = j58Var.S0.p1.getSelectedPhotosOrder();
            if (!selectedPhotos.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                    sr6 sr6Var = (sr6) selectedPhotos.get(selectedPhotosOrder.get(i4));
                    ?? obj = new Object();
                    String str = sr6Var.h;
                    if (str != null) {
                        obj.c = str;
                    } else {
                        obj.c = sr6Var.I;
                    }
                    arrayList.add(obj);
                    sr6Var.e();
                }
                j58Var.I1(arrayList);
            }
        }
    }

    private final void K(float f) {
    }

    private final void M(float f) {
    }

    @Override
    public final void G() {
    }

    @Override
    public final void L() {
    }

    @Override
    public final void O(ArrayList arrayList) {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void d0() {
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

    public mi4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public mi4(byte b, boolean z) {
        this.a = b;
    }

    @Override
    public final void s(int i, int i2) {
    }

    @Override
    public final Object mo15get() {
        return new ge6((Context) ((fo3) this.b).b);
    }

    @Override
    public final void n0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
