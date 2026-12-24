package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class hx6 extends k7f {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public final SparseIntArray h = new SparseIntArray();
    public final SparseIntArray i = new SparseIntArray();
    public final ArrayList j = new ArrayList();
    public final ArrayList k = new ArrayList();
    public final qx6 l;

    public hx6(qx6 qx6Var) {
        this.l = qx6Var;
    }

    public static void f(int i, int i2, SparseIntArray sparseIntArray) {
        if (i2 >= 0) {
            sparseIntArray.put(i2, i);
        }
    }

    @Override
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override
    public final boolean b(int i, int i2) {
        int i3;
        int i4;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        TLRPC.TL_chatInviteExported tL_chatInviteExported2;
        int i5 = this.b;
        qx6 qx6Var = this.l;
        if (((i >= i5 && i < this.c) || (i >= this.d && i < this.e)) && ((i2 >= (i4 = qx6Var.H) && i2 < qx6Var.I) || (i2 >= qx6Var.L && i2 < qx6Var.M))) {
            if (i2 >= i4 && i2 < qx6Var.I) {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) qx6Var.m0.get(i2 - i4);
            } else {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) qx6Var.n0.get(i2 - qx6Var.L);
            }
            int i6 = this.b;
            if (i >= i6 && i < this.c) {
                tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) this.j.get(i - i6);
            } else {
                tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) this.k.get(i - this.d);
            }
            return tL_chatInviteExported2.link.equals(tL_chatInviteExported.link);
        }
        int i7 = this.f;
        if (i >= i7 && i < this.g && i2 >= (i3 = qx6Var.Y) && i2 < qx6Var.Z) {
            if (i - i7 == i2 - i3) {
                return true;
            }
            return false;
        }
        int i8 = this.h.get(i, -1);
        int i9 = this.i.get(i2, -1);
        if (i8 >= 0 && i8 == i9) {
            return true;
        }
        return false;
    }

    @Override
    public final int c() {
        return this.l.b0;
    }

    @Override
    public final int d() {
        return this.a;
    }

    public final void e(SparseIntArray sparseIntArray) {
        sparseIntArray.clear();
        qx6 qx6Var = this.l;
        f(1, qx6Var.r, sparseIntArray);
        f(2, qx6Var.s, sparseIntArray);
        f(3, qx6Var.w, sparseIntArray);
        f(4, qx6Var.x, sparseIntArray);
        f(5, qx6Var.y, sparseIntArray);
        f(6, qx6Var.P, sparseIntArray);
        f(7, qx6Var.R, sparseIntArray);
        f(8, qx6Var.S, sparseIntArray);
        f(9, qx6Var.U, sparseIntArray);
        f(10, qx6Var.V, sparseIntArray);
        f(11, qx6Var.W, sparseIntArray);
        f(12, qx6Var.T, sparseIntArray);
        f(13, qx6Var.J, sparseIntArray);
    }
}
