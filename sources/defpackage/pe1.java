package defpackage;
public final class pe1 extends rjb implements Comparable {
    public long s;

    @Override
    public final int compareTo(Object obj) {
        pe1 pe1Var = (pe1) obj;
        if (isEndOfStream() != pe1Var.isEndOfStream()) {
            if (isEndOfStream()) {
                return 1;
            }
            return -1;
        }
        long j = this.e - pe1Var.e;
        if (j == 0) {
            j = this.s - pe1Var.s;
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
