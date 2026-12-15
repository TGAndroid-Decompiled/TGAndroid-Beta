package defpackage;
public final class pf1 extends uob implements Comparable {
    public long s;

    @Override
    public final int compareTo(Object obj) {
        pf1 pf1Var = (pf1) obj;
        if (isEndOfStream() != pf1Var.isEndOfStream()) {
            if (isEndOfStream()) {
                return 1;
            }
            return -1;
        }
        long j = this.e - pf1Var.e;
        if (j == 0) {
            j = this.s - pf1Var.s;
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
