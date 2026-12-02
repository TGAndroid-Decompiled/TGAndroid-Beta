package defpackage;
public final class sw7 implements sb1 {
    public final us4 a;
    public final tw7 b;

    public sw7(tw7 tw7Var, us4 us4Var) {
        this.b = tw7Var;
        this.a = us4Var;
    }

    @Override
    public final void cancel() {
        tw7 tw7Var = this.b;
        ws wsVar = tw7Var.b;
        us4 us4Var = this.a;
        wsVar.remove(us4Var);
        if (pv5.a(tw7Var.c, us4Var)) {
            us4Var.a();
            tw7Var.c = null;
        }
        us4Var.b.remove(this);
        ku4 ku4Var = us4Var.c;
        if (ku4Var != null) {
            ku4Var.invoke();
        }
        us4Var.c = null;
    }
}
