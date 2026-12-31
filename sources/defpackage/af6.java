package defpackage;
public final class af6 implements Runnable {
    public final byte a;
    public final String b;
    public final long c;

    public af6(byte b, long j, String str) {
        this.a = b;
        this.b = str;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                long[] jArr = (long[]) cf6.j.get(str);
                if (jArr != null) {
                    jArr[1] = j;
                    return;
                }
                return;
            default:
                long[] jArr2 = (long[]) cf6.j.get(str);
                if (jArr2 != null) {
                    jArr2[0] = j;
                }
                cf6.n();
                return;
        }
    }
}
