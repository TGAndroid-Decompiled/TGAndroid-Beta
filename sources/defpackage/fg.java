package defpackage;
public final class fg implements uw7 {
    public final byte a;
    public final ww7 b;
    public final ww7 c;
    public final ww7 d;

    public fg(ww7 ww7Var, ww7 ww7Var2, ww7 ww7Var3, byte b) {
        this.a = b;
        this.b = ww7Var;
        this.c = ww7Var2;
        this.d = ww7Var3;
    }

    @Override
    public final void h(ww7 ww7Var, int i) {
        byte b = this.a;
        ww7 ww7Var2 = this.d;
        ww7 ww7Var3 = this.c;
        ww7 ww7Var4 = this.b;
        switch (b) {
            case 0:
                xj.v0(ww7Var4, ww7Var3, ww7Var2);
                return;
            case 1:
                xj.v0(ww7Var4, ww7Var3, ww7Var2);
                return;
            default:
                xj.b(ww7Var4, ww7Var3, ww7Var2);
                return;
        }
    }
}
