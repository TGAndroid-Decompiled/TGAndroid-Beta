package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class oz1 implements qn8 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final xv6 d;
    public final qz1 e;

    public oz1(qz1 qz1Var, Object obj, Object obj2, xv6 xv6Var) {
        this.e = qz1Var;
        this.b = obj;
        this.c = obj2;
        this.d = xv6Var;
    }

    @Override
    public final CharSequence B(int i) {
        return null;
    }

    @Override
    public final int D(int i, fsc fscVar) {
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
    public final void L(int i, fsc fscVar, boolean z, int i2, int i3, boolean z2) {
        this.e.B(null, this.b, null, this.c, z, i2, i3, this.d, this.a);
    }

    @Override
    public final rn8 M(fc7 fc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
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
    public final fc7 V() {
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
        uc1 uc1Var;
        ed1 d0 = PhotoViewer.s0().d0();
        if (d0 != null && (uc1Var = d0.f) != null) {
            hx3 hx3Var = uc1Var.a;
            hx3Var.requestFocus();
            mx3 mx3Var = uc1Var.Q;
            if (mx3Var != null) {
                ((u22) ((mnd) mx3Var).b).v(hx3Var);
            } else {
                bm.I3(hx3Var);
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
    public final iu5 k(int i) {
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
    public final void Y(zv1 zv1Var) {
    }

    @Override
    public final void Z(int i) {
    }

    @Override
    public final void b0(int i) {
    }

    @Override
    public final void c(fsc fscVar) {
    }

    @Override
    public final void f(CharSequence charSequence) {
    }

    @Override
    public final void g(String str, String str2, boolean z) {
    }
}
