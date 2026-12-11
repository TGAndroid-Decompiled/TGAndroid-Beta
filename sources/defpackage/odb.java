package defpackage;
public final class odb implements Runnable {
    public final byte a;
    public final meb b;

    public odb(meb mebVar, byte b) {
        this.a = b;
        this.b = mebVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                mebVar.s = true;
                mebVar.l.edit().putBoolean("read_loaded", true).apply();
                return;
            case 1:
            default:
                mebVar.R = false;
                mebVar.S = null;
                return;
        }
    }
}
