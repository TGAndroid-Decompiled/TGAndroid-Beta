package defpackage;
public final class qf implements Runnable {
    public final byte a;
    public final glc b;
    public final long c;

    public qf(glc glcVar, long j, byte b) {
        this.a = b;
        this.b = glcVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        glc glcVar = this.b;
        switch (b) {
            case 0:
                glcVar.a(Long.valueOf(j));
                return;
            default:
                glcVar.a(Long.valueOf(j));
                return;
        }
    }
}
