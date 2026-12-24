package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class s12 implements cu8 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final a27 d;
    public final u12 e;

    public s12(u12 u12Var, Object obj, Object obj2, a27 a27Var) {
        this.e = u12Var;
        this.b = obj;
        this.c = obj2;
        this.d = a27Var;
    }

    @Override
    public final CharSequence B(int i) {
        return null;
    }

    @Override
    public final int D(int i, n0d n0dVar) {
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
    public final void L(int i, n0d n0dVar, boolean z, int i2, int i3, boolean z2) {
        this.e.B(null, this.b, null, this.c, z, i2, i3, this.d, this.a);
    }

    @Override
    public final du8 M(fi7 fi7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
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
    public final fi7 V() {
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
        ne1 ne1Var;
        xe1 d0 = PhotoViewer.r0().d0();
        if (d0 != null && (ne1Var = d0.f) != null) {
            a14 a14Var = ne1Var.a;
            a14Var.requestFocus();
            f14 f14Var = ne1Var.T;
            if (f14Var != null) {
                ((a52) ((fxd) f14Var).b).v(a14Var);
            } else {
                cn.I3(a14Var);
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
    public final zz5 k(int i) {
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
    public final void Y(yx1 yx1Var) {
    }

    @Override
    public final void Z(int i) {
    }

    @Override
    public final void b0(int i) {
    }

    @Override
    public final void c(n0d n0dVar) {
    }

    @Override
    public final void f(CharSequence charSequence) {
    }

    @Override
    public final void g(String str, String str2, boolean z) {
    }
}
