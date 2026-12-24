package defpackage;
public final class jvc extends bf8 {
    public final b16 c;

    public jvc(String str, zq9 zq9Var) {
        super(str, null, false, 1);
        this.c = b16.q(zq9Var);
    }

    @Override
    public final String getMessage() {
        String message = super.getMessage();
        b16 b16Var = this.c;
        if (b16Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + b16Var;
    }
}
