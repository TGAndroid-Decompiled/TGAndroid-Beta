package defpackage;
public final class pa5 implements Runnable {
    public final byte a;
    public final qa5 b;

    public pa5(qa5 qa5Var, byte b) {
        this.a = b;
        this.b = qa5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qa5 qa5Var = this.b;
        switch (b) {
            case 0:
                tb tbVar = qa5Var.b;
                if (tbVar != null) {
                    tbVar.setVisibility(0);
                }
                hm.d3(new pa5(qa5Var, (byte) 2), 16L);
                return;
            case 1:
                tb tbVar2 = qa5Var.b;
                if (tbVar2 != null) {
                    tbVar2.setVisibility(4);
                    return;
                }
                return;
            default:
                qa5Var.b();
                return;
        }
    }
}
