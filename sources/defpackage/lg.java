package defpackage;
public final class lg implements ny7 {
    public final byte a;
    public final py7 b;
    public final py7 c;
    public final py7 d;

    public lg(py7 py7Var, py7 py7Var2, py7 py7Var3, byte b) {
        this.a = b;
        this.b = py7Var;
        this.c = py7Var2;
        this.d = py7Var3;
    }

    @Override
    public final void k(py7 py7Var, int i) {
        byte b = this.a;
        py7 py7Var2 = this.d;
        py7 py7Var3 = this.c;
        py7 py7Var4 = this.b;
        switch (b) {
            case 0:
                dk.v0(py7Var4, py7Var3, py7Var2);
                return;
            case 1:
                dk.v0(py7Var4, py7Var3, py7Var2);
                return;
            default:
                dk.b(py7Var4, py7Var3, py7Var2);
                return;
        }
    }
}
