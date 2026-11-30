package defpackage;
public abstract class hk0 extends dk6 {
    @Override
    public final void e(dk6 dk6Var) {
        if (dk6Var instanceof hk0) {
            this.b = dk6Var;
        } else {
            kr5.i("Parent of block must also be block (can not be inline)");
        }
    }
}
