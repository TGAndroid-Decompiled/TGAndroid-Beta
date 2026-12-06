package defpackage;
public final class hf1 extends fmb implements Comparable {
    public long s;

    @Override
    public final int compareTo(Object obj) {
        hf1 hf1Var = (hf1) obj;
        if (isEndOfStream() != hf1Var.isEndOfStream()) {
            if (isEndOfStream()) {
                return 1;
            }
            return -1;
        }
        long j = this.e - hf1Var.e;
        if (j == 0) {
            j = this.s - hf1Var.s;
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
