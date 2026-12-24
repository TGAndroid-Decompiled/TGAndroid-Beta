package defpackage;
public final class vf5 implements Runnable {
    public final byte a;
    public final wf5 b;

    public vf5(wf5 wf5Var, byte b) {
        this.a = b;
        this.b = wf5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wf5 wf5Var = this.b;
        switch (b) {
            case 0:
                wb wbVar = wf5Var.b;
                if (wbVar != null) {
                    wbVar.setVisibility(0);
                }
                bm.h3(new vf5(wf5Var, (byte) 2), 16L);
                return;
            case 1:
                wb wbVar2 = wf5Var.b;
                if (wbVar2 != null) {
                    wbVar2.setVisibility(4);
                    return;
                }
                return;
            default:
                wf5Var.b();
                return;
        }
    }
}
