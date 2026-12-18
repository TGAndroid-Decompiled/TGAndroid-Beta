package defpackage;
public final class asd implements jf0 {
    public final za5 a;

    public asd(za5 za5Var) {
        this.a = za5Var;
    }

    @Override
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        yo9 yo9Var = this.a.y;
        yo9Var.sendMessage(yo9Var.obtainMessage(1, valueOf));
    }
}
