package defpackage;
public final class nee extends we8 {
    public final t06 c;

    public nee(String str, tq9 tq9Var) {
        super(str, null, false, 1);
        this.c = t06.q(tq9Var);
    }

    @Override
    public final String getMessage() {
        String message = super.getMessage();
        t06 t06Var = this.c;
        if (t06Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + t06Var;
    }
}
