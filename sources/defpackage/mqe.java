package defpackage;
public final class mqe implements Runnable {
    public final byte a;
    public final pqe b;

    public mqe(pqe pqeVar, byte b) {
        this.a = b;
        this.b = pqeVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.c();
    }
}
