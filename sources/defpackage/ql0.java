package defpackage;
public abstract class ql0 extends jq6 {
    @Override
    public final void e(jq6 jq6Var) {
        if (jq6Var instanceof ql0) {
            this.b = jq6Var;
        } else {
            vi6.i("Parent of block must also be block (can not be inline)");
        }
    }
}
