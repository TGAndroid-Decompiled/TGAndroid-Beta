package defpackage;
public final class cf1 extends xlb implements Comparable {
    public long s;

    @Override
    public final int compareTo(Object obj) {
        cf1 cf1Var = (cf1) obj;
        if (isEndOfStream() != cf1Var.isEndOfStream()) {
            if (isEndOfStream()) {
                return 1;
            }
            return -1;
        }
        long j = this.e - cf1Var.e;
        if (j == 0) {
            j = this.s - cf1Var.s;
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
