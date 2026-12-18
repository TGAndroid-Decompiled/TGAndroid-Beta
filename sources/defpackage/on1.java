package defpackage;
public final class on1 implements qvc {
    public final byte a;
    public final zw1 b;

    public on1(zw1 zw1Var, byte b) {
        this.a = b;
        this.b = zw1Var;
    }

    @Override
    public final Object run() {
        byte b = this.a;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                return zw1Var.getSimpleMenuOverlay();
            default:
                if (fk6.e(65536) && r5c.c()) {
                    r5c r5cVar = zw1Var.B0;
                    if (r5cVar == null || r5cVar.e) {
                        if (zw1Var.getParentActivity() != null && r5c.c() && zw1Var.D0 != null && zw1Var.p1 != null) {
                            r5c r5cVar2 = zw1Var.B0;
                            if (r5cVar2 != null) {
                                cm.E2(r5cVar2);
                            }
                            r5c r5cVar3 = new r5c(zw1Var.getParentActivity(), new bl1(zw1Var, r1, (byte) 4));
                            zw1Var.B0 = r5cVar3;
                            r5c[] r5cVarArr = {r5cVar3};
                            nv1 nv1Var = zw1Var.p1;
                            nv1Var.addView(r5cVar3, nv1Var.indexOfChild(zw1Var.D0) + 1, zdf.c(-1.0f, -1));
                        }
                    }
                    return zw1Var.B0;
                }
                return null;
        }
    }
}
