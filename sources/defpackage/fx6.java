package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class fx6 extends f6f {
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
    public final nx6 l;

    public fx6(nx6 nx6Var) {
        this.l = nx6Var;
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
        nx6 nx6Var = this.l;
        if (((i >= i5 && i < this.c) || (i >= this.d && i < this.e)) && ((i2 >= (i4 = nx6Var.H) && i2 < nx6Var.I) || (i2 >= nx6Var.L && i2 < nx6Var.M))) {
            if (i2 >= i4 && i2 < nx6Var.I) {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) nx6Var.m0.get(i2 - i4);
            } else {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) nx6Var.n0.get(i2 - nx6Var.L);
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
        if (i >= i7 && i < this.g && i2 >= (i3 = nx6Var.Y) && i2 < nx6Var.Z) {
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
        nx6 nx6Var = this.l;
        f(1, nx6Var.r, sparseIntArray);
        f(2, nx6Var.s, sparseIntArray);
        f(3, nx6Var.w, sparseIntArray);
        f(4, nx6Var.x, sparseIntArray);
        f(5, nx6Var.y, sparseIntArray);
        f(6, nx6Var.P, sparseIntArray);
        f(7, nx6Var.R, sparseIntArray);
        f(8, nx6Var.S, sparseIntArray);
        f(9, nx6Var.U, sparseIntArray);
        f(10, nx6Var.V, sparseIntArray);
        f(11, nx6Var.W, sparseIntArray);
        f(12, nx6Var.T, sparseIntArray);
        f(13, nx6Var.J, sparseIntArray);
    }
}
