package defpackage;
public final class il2 implements Runnable {
    public final byte a;
    public final jl2 b;

    public il2(jl2 jl2Var, byte b) {
        this.a = b;
        this.b = jl2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jl2 jl2Var = this.b;
        switch (b) {
            case 0:
                za zaVar = jl2Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                    return;
                }
                return;
            default:
                za zaVar2 = jl2Var.a;
                if (zaVar2 != null) {
                    zaVar2.j3.O(true);
                    return;
                }
                return;
        }
    }
}
