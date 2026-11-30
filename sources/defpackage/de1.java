package defpackage;
public final class de1 extends lib implements Comparable {
    public long s;

    @Override
    public final int compareTo(Object obj) {
        de1 de1Var = (de1) obj;
        if (isEndOfStream() != de1Var.isEndOfStream()) {
            if (isEndOfStream()) {
                return 1;
            }
            return -1;
        }
        long j = this.e - de1Var.e;
        if (j == 0) {
            j = this.s - de1Var.s;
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
