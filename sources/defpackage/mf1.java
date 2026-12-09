package defpackage;
public final class mf1 extends bnb implements Comparable {
    public long s;

    @Override
    public final int compareTo(Object obj) {
        mf1 mf1Var = (mf1) obj;
        if (isEndOfStream() != mf1Var.isEndOfStream()) {
            if (isEndOfStream()) {
                return 1;
            }
            return -1;
        }
        long j = this.e - mf1Var.e;
        if (j == 0) {
            j = this.s - mf1Var.s;
            if (j == 0) {
                return 0;
            }
        }
        if (j > 0) {
            return 1;
        }
        return -1;
    }
}
