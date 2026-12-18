package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class u02 implements ps8 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final p07 d;
    public final w02 e;

    public u02(w02 w02Var, Object obj, Object obj2, p07 p07Var) {
        this.e = w02Var;
        this.b = obj;
        this.c = obj2;
        this.d = p07Var;
    }

    @Override
    public final CharSequence B(int i) {
        return null;
    }

    @Override
    public final int D(int i, byc bycVar) {
        return 0;
    }

    @Override
    public final void E(boolean z) {
        this.a = z;
    }

    @Override
    public final int G() {
        return 0;
    }

    @Override
    public final boolean H() {
        return true;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final void L(int i, byc bycVar, boolean z, int i2, int i3, boolean z2) {
        this.e.B(null, this.b, null, this.c, z, i2, i3, this.d, this.a);
    }

    @Override
    public final qs8 M(ug7 ug7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return null;
    }

    @Override
    public final boolean N() {
        return true;
    }

    @Override
    public final boolean O() {
        return false;
    }

    @Override
    public final boolean P() {
        return false;
    }

    @Override
    public final boolean Q() {
        return false;
    }

    @Override
    public final int R(Object obj) {
        return 0;
    }

    @Override
    public final int S(int i) {
        return 0;
    }

    @Override
    public final boolean T() {
        return false;
    }

    @Override
    public final boolean U() {
        return true;
    }

    @Override
    public final ug7 V() {
        return null;
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final String c0() {
        return "";
    }

    @Override
    public final ArrayList d() {
        return null;
    }

    @Override
    public final CharSequence d0(int i) {
        return null;
    }

    @Override
    public final void e() {
        od1 od1Var;
        yd1 c0 = PhotoViewer.q0().c0();
        if (c0 != null && (od1Var = c0.f) != null) {
            sz3 sz3Var = od1Var.a;
            sz3Var.requestFocus();
            xz3 xz3Var = od1Var.T;
            if (xz3Var != null) {
                ((d42) ((sud) xz3Var).b).v(sz3Var);
            } else {
                cm.H3(sz3Var);
            }
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final sy5 k(int i) {
        return null;
    }

    @Override
    public final boolean l() {
        return true;
    }

    @Override
    public final boolean o() {
        return false;
    }

    @Override
    public final boolean p() {
        return false;
    }

    @Override
    public final boolean q() {
        return false;
    }

    @Override
    public final boolean s() {
        return true;
    }

    @Override
    public final boolean t() {
        return false;
    }

    @Override
    public final HashMap u() {
        return null;
    }

    @Override
    public final boolean v() {
        return false;
    }

    @Override
    public final boolean w(int i) {
        return false;
    }

    @Override
    public final int x() {
        return 0;
    }

    @Override
    public final boolean y() {
        return true;
    }

    @Override
    public final boolean z() {
        return this.a;
    }

    @Override
    public final void C() {
    }

    @Override
    public final void F() {
    }

    @Override
    public final void I() {
    }

    @Override
    public final void W() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void A(int i) {
    }

    @Override
    public final void X(int i) {
    }

    @Override
    public final void Y(zw1 zw1Var) {
    }

    @Override
    public final void Z(int i) {
    }

    @Override
    public final void b0(int i) {
    }

    @Override
    public final void c(byc bycVar) {
    }

    @Override
    public final void f(CharSequence charSequence) {
    }

    @Override
    public final void g(String str, String str2, boolean z) {
    }
}
