package defpackage;
public final class fib implements Runnable {
    public final byte a;
    public final vib b;

    public fib(vib vibVar, byte b) {
        this.a = b;
        this.b = vibVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vib vibVar = this.b;
        switch (b) {
            case 0:
                vibVar.M1 = true;
                vibVar.A0(null);
                cn.h3(new fib(vibVar, (byte) 1), 240L);
                return;
            case 1:
                vibVar.dismiss();
                return;
            default:
                kib kibVar = vibVar.r1;
                kibVar.J = false;
                kibVar.invalidate();
                return;
        }
    }
}
