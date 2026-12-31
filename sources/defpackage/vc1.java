package defpackage;
public final class vc1 implements Runnable {
    public final byte a;
    public final eeb b;

    public vc1(eeb eebVar, byte b) {
        this.a = b;
        this.b = eebVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eeb eebVar = this.b;
        switch (b) {
            case 0:
                eebVar.n();
                return;
            case 1:
                eebVar.N0 = false;
                eebVar.O0 = Integer.MIN_VALUE;
                eebVar.invalidate();
                eebVar.V0.setVisibility(0);
                eebVar.W0.setVisibility(0);
                return;
            default:
                neb nebVar = eebVar.V1;
                deb debVar = nebVar.b1;
                if (debVar != null) {
                    debVar.S = false;
                    debVar.b();
                    deb debVar2 = nebVar.b1;
                    debVar2.m(0L);
                    oze ozeVar = debVar2.J;
                    if (ozeVar != null) {
                        ozeVar.setProgress(0L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
