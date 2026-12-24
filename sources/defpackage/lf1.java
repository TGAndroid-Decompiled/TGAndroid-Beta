package defpackage;
public final class lf1 extends brb implements Comparable {
    public long s;

    @Override
    public final int compareTo(Object obj) {
        lf1 lf1Var = (lf1) obj;
        if (isEndOfStream() != lf1Var.isEndOfStream()) {
            if (isEndOfStream()) {
                return 1;
            }
            return -1;
        }
        long j = this.e - lf1Var.e;
        if (j == 0) {
            j = this.s - lf1Var.s;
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
