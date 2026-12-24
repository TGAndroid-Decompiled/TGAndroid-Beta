package defpackage;

import android.content.Context;
public final class cq7 extends xda {
    public final byte L;
    public boolean M;
    public final sz0 N;

    public cq7(sz0 sz0Var, Context context, k0c k0cVar, byte b) {
        super(context, k0cVar);
        this.L = b;
        this.N = sz0Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.L;
        sz0 sz0Var = this.N;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                gq7 gq7Var = (gq7) sz0Var;
                gq7Var.c2 = bm.M(64.0f) + getMeasuredHeight();
                gq7Var.b2.G();
                boolean z2 = this.M;
                boolean z3 = gq7Var.d;
                if (z2 != z3) {
                    this.M = z3;
                    if (z3) {
                        bi9 bi9Var = gq7Var.j1;
                        ec6 ec6Var = new ec6(gq7Var.getContext(), 2, 0.6f);
                        ec6Var.a = 1;
                        ec6Var.p = bm.M(36.0f);
                        bi9Var.getLayoutManager().v0(ec6Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                toc tocVar = (toc) sz0Var;
                tocVar.g2 = bm.M(64.0f) + getMeasuredHeight();
                tocVar.f2.G();
                boolean z4 = this.M;
                boolean z5 = tocVar.d;
                if (z4 != z5) {
                    this.M = z5;
                    if (z5) {
                        bi9 bi9Var2 = tocVar.j1;
                        ec6 ec6Var2 = new ec6(tocVar.getContext(), 2, 0.6f);
                        ec6Var2.a = 1;
                        ec6Var2.p = bm.M(36.0f);
                        bi9Var2.getLayoutManager().v0(ec6Var2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
