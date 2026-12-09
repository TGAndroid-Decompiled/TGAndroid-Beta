package defpackage;
public final class pic extends c68 {
    public final cu5 c;

    public pic(String str, mh9 mh9Var) {
        super(str, null, false, 1);
        this.c = cu5.q(mh9Var);
    }

    @Override
    public final String getMessage() {
        String message = super.getMessage();
        cu5 cu5Var = this.c;
        if (cu5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + cu5Var;
    }
}
