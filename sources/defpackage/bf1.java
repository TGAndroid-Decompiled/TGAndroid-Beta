package defpackage;
public final class bf1 extends ohb implements Comparable {
    public long s;

    @Override
    public final int compareTo(Object obj) {
        bf1 bf1Var = (bf1) obj;
        if (isEndOfStream() != bf1Var.isEndOfStream()) {
            if (isEndOfStream()) {
                return 1;
            }
            return -1;
        }
        long j = this.e - bf1Var.e;
        if (j == 0) {
            j = this.s - bf1Var.s;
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
