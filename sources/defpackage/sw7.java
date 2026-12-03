package defpackage;
public final class sw7 implements tb1 {
    public final vs4 a;
    public final tw7 b;

    public sw7(tw7 tw7Var, vs4 vs4Var) {
        this.b = tw7Var;
        this.a = vs4Var;
    }

    @Override
    public final void cancel() {
        tw7 tw7Var = this.b;
        xs xsVar = tw7Var.b;
        vs4 vs4Var = this.a;
        xsVar.remove(vs4Var);
        if (qv5.a(tw7Var.c, vs4Var)) {
            vs4Var.a();
            tw7Var.c = null;
        }
        vs4Var.b.remove(this);
        lu4 lu4Var = vs4Var.c;
        if (lu4Var != null) {
            lu4Var.invoke();
        }
        vs4Var.c = null;
    }
}
