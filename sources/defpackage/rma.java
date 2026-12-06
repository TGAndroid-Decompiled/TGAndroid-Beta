package defpackage;
public final class rma implements Runnable {
    public final byte a;
    public final jpa b;
    public final int c;

    public rma(jpa jpaVar, int i, byte b) {
        this.a = b;
        this.b = jpaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        jpa jpaVar = this.b;
        switch (b) {
            case 0:
                jpaVar.h.scrollBy(0, i);
                return;
            case 1:
                jpaVar.h.scrollBy(0, i);
                return;
            default:
                jpaVar.h.scrollBy(0, i);
                return;
        }
    }
}
