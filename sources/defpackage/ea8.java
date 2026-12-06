package defpackage;
public final class ea8 implements Runnable {
    public final byte a;
    public final pa8 b;

    public ea8(pa8 pa8Var, byte b) {
        this.a = b;
        this.b = pa8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pa8 pa8Var = this.b;
        switch (b) {
            case 0:
                if (pa8Var.H) {
                    pa8Var.b.invalidate();
                    return;
                }
                return;
            case 1:
                pa8Var.h();
                return;
            default:
                int i = pa8.r0;
                pa8Var.h();
                return;
        }
    }
}
