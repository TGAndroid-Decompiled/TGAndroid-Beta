package defpackage;
public final class m3b implements Runnable {
    public final byte a;
    public final o6b b;
    public final k25 c;

    public m3b(o6b o6bVar, k25 k25Var, byte b) {
        this.a = b;
        this.b = o6bVar;
        this.c = k25Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k25 k25Var = this.c;
        o6b o6bVar = this.b;
        switch (b) {
            case 0:
                if (k25Var != null) {
                    k25Var.dismiss();
                    o6bVar.M0 = true;
                }
                o6bVar.dismiss();
                return;
            default:
                if (k25Var != null) {
                    k25Var.dismiss();
                    o6bVar.M0 = true;
                }
                o6bVar.dismiss();
                return;
        }
    }
}
