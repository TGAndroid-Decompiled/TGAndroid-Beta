package defpackage;
public final class rw7 implements c76, sb1 {
    public final x66 a;
    public final us4 b;
    public sw7 c;
    public final tw7 d;

    public rw7(tw7 tw7Var, x66 x66Var, us4 us4Var) {
        us4Var.getClass();
        this.d = tw7Var;
        this.a = x66Var;
        this.b = us4Var;
        x66Var.a(this);
    }

    @Override
    public final void b(f76 f76Var, v66 v66Var) {
        if (v66Var == v66.ON_START) {
            tw7 tw7Var = this.d;
            ws wsVar = tw7Var.b;
            us4 us4Var = this.b;
            wsVar.addLast(us4Var);
            sw7 sw7Var = new sw7(tw7Var, us4Var);
            us4Var.b.add(sw7Var);
            tw7Var.c();
            us4Var.c = new f23(0, tw7Var, tw7.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 4);
            this.c = sw7Var;
        } else if (v66Var == v66.ON_STOP) {
            sw7 sw7Var2 = this.c;
            if (sw7Var2 != null) {
                sw7Var2.cancel();
            }
        } else if (v66Var == v66.ON_DESTROY) {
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
