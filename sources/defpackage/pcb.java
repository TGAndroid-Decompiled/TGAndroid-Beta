package defpackage;
public final class pcb implements Runnable {
    public final byte a;
    public final mdb b;

    public pcb(mdb mdbVar, byte b) {
        this.a = b;
        this.b = mdbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mdb mdbVar = this.b;
        switch (b) {
            case 0:
                mdbVar.s = true;
                mdbVar.l.edit().putBoolean("read_loaded", true).apply();
                return;
            case 1:
            default:
                mdbVar.R = false;
                mdbVar.S = null;
                return;
        }
    }
}
