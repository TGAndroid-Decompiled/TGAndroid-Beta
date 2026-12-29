package defpackage;
public final class cg2 implements noe {
    public final byte a;
    public final j75 b;

    public cg2(j75 j75Var, byte b) {
        this.a = b;
        this.b = j75Var;
    }

    @Override
    public final void a(m4d m4dVar) {
        byte b = this.a;
        j75 j75Var = this.b;
        switch (b) {
            case 0:
                ig2 ig2Var = (ig2) j75Var.b;
                ig2Var.Q1.d();
                ig2Var.dismiss();
                return;
            default:
                ig2 ig2Var2 = (ig2) j75Var.b;
                ig2Var2.Q1.d();
                ig2Var2.dismiss();
                return;
        }
    }
}
