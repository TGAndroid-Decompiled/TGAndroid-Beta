package defpackage;
public final class jkc extends y68 {
    public final bv5 c;

    public jkc(String str, li9 li9Var) {
        super(str, null, false, 1);
        this.c = bv5.q(li9Var);
    }

    @Override
    public final String getMessage() {
        String message = super.getMessage();
        bv5 bv5Var = this.c;
        if (bv5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + bv5Var;
    }
}
