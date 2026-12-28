package defpackage;
public final class qf1 extends tmb implements Comparable {
    public long s;

    @Override
    public final int compareTo(Object obj) {
        qf1 qf1Var = (qf1) obj;
        if (isEndOfStream() != qf1Var.isEndOfStream()) {
            if (isEndOfStream()) {
                return 1;
            }
            return -1;
        }
        long j = this.e - qf1Var.e;
        if (j == 0) {
            j = this.s - qf1Var.s;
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
