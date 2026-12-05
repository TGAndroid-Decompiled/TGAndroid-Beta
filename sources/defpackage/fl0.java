package defpackage;
public abstract class fl0 extends jn6 {
    @Override
    public final void e(jn6 jn6Var) {
        if (jn6Var instanceof fl0) {
            this.b = jn6Var;
        } else {
            zf6.i("Parent of block must also be block (can not be inline)");
        }
    }
}
