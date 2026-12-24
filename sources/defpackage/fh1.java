package defpackage;
public final class fh1 extends vyb implements Comparable {
    public long s;

    @Override
    public final int compareTo(Object obj) {
        fh1 fh1Var = (fh1) obj;
        if (isEndOfStream() != fh1Var.isEndOfStream()) {
            if (isEndOfStream()) {
                return 1;
            }
            return -1;
        }
        long j = this.e - fh1Var.e;
        if (j == 0) {
            j = this.s - fh1Var.s;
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
