package defpackage;
public final class dh1 extends qxb implements Comparable {
    public long s;

    @Override
    public final int compareTo(Object obj) {
        dh1 dh1Var = (dh1) obj;
        if (isEndOfStream() != dh1Var.isEndOfStream()) {
            if (isEndOfStream()) {
                return 1;
            }
            return -1;
        }
        long j = this.e - dh1Var.e;
        if (j == 0) {
            j = this.s - dh1Var.s;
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
