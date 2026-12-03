package defpackage;
public final class rw7 implements d76, tb1 {
    public final y66 a;
    public final vs4 b;
    public sw7 c;
    public final tw7 d;

    public rw7(tw7 tw7Var, y66 y66Var, vs4 vs4Var) {
        vs4Var.getClass();
        this.d = tw7Var;
        this.a = y66Var;
        this.b = vs4Var;
        y66Var.a(this);
    }

    @Override
    public final void b(g76 g76Var, w66 w66Var) {
        if (w66Var == w66.ON_START) {
            tw7 tw7Var = this.d;
            xs xsVar = tw7Var.b;
            vs4 vs4Var = this.b;
            xsVar.addLast(vs4Var);
            sw7 sw7Var = new sw7(tw7Var, vs4Var);
            vs4Var.b.add(sw7Var);
            tw7Var.c();
            vs4Var.c = new g23(0, tw7Var, tw7.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 4);
            this.c = sw7Var;
        } else if (w66Var == w66.ON_STOP) {
            sw7 sw7Var2 = this.c;
            if (sw7Var2 != null) {
                sw7Var2.cancel();
            }
        } else if (w66Var == w66.ON_DESTROY) {
            cancel();
        }
    }

    @Override
    public final void cancel() {
        this.a.b(this);
        this.b.b.remove(this);
        sw7 sw7Var = this.c;
        if (sw7Var != null) {
            sw7Var.cancel();
        }
        this.c = null;
    }
}
