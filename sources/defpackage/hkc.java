package defpackage;
public final class hkc extends w68 {
    public final zu5 c;

    public hkc(String str, ji9 ji9Var) {
        super(str, null, false, 1);
        this.c = zu5.q(ji9Var);
    }

    @Override
    public final String getMessage() {
        String message = super.getMessage();
        zu5 zu5Var = this.c;
        if (zu5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + zu5Var;
    }
}
