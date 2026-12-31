package defpackage;
public final class m37 implements zt2 {
    public final byte a;
    public final yq b;
    public final ud6 c;
    public final ax6 d;

    public m37(yq yqVar, ud6 ud6Var, ax6 ax6Var, byte b) {
        this.a = b;
        this.b = yqVar;
        this.c = ud6Var;
        this.d = ax6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        ax6 ax6Var = this.d;
        ud6 ud6Var = this.c;
        yq yqVar = this.b;
        o37 o37Var = (o37) obj;
        switch (b) {
            case 0:
                o37Var.u(yqVar.b, (k37) yqVar.c, ud6Var, ax6Var);
                return;
            default:
                o37Var.s(yqVar.b, (k37) yqVar.c, ud6Var, ax6Var);
                return;
        }
    }
}
