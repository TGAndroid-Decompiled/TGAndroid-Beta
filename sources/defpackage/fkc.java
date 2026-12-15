package defpackage;
public final class fkc extends v68 {
    public final yu5 c;

    public fkc(String str, ii9 ii9Var) {
        super(str, null, false, 1);
        this.c = yu5.q(ii9Var);
    }

    @Override
    public final String getMessage() {
        String message = super.getMessage();
        yu5 yu5Var = this.c;
        if (yu5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + yu5Var;
    }
}
