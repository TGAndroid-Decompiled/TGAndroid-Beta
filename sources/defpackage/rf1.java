package defpackage;
public final class rf1 extends bpb implements Comparable {
    public long s;

    @Override
    public final int compareTo(Object obj) {
        rf1 rf1Var = (rf1) obj;
        if (isEndOfStream() != rf1Var.isEndOfStream()) {
            if (isEndOfStream()) {
                return 1;
            }
            return -1;
        }
        long j = this.e - rf1Var.e;
        if (j == 0) {
            j = this.s - rf1Var.s;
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
