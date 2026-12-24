package defpackage;
public final class bnc extends p88 {
    public final lv5 c;

    public bnc(String str, gk9 gk9Var) {
        super(str, null, false, 1);
        this.c = lv5.q(gk9Var);
    }

    @Override
    public final String getMessage() {
        String message = super.getMessage();
        lv5 lv5Var = this.c;
        if (lv5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + lv5Var;
    }
}
