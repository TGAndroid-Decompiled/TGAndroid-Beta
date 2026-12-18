package defpackage;
public final class gg1 extends uwb implements Comparable {
    public long s;

    @Override
    public final int compareTo(Object obj) {
        gg1 gg1Var = (gg1) obj;
        if (isEndOfStream() != gg1Var.isEndOfStream()) {
            if (isEndOfStream()) {
                return 1;
            }
            return -1;
        }
        long j = this.e - gg1Var.e;
        if (j == 0) {
            j = this.s - gg1Var.s;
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
