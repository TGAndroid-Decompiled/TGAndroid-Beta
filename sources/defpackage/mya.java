package defpackage;
public final class mya implements Runnable {
    public final byte a;
    public final q0b b;

    public mya(q0b q0bVar, byte b) {
        this.a = b;
        this.b = q0bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q0b q0bVar = this.b;
        switch (b) {
            case 0:
                q0bVar.V1();
                return;
            case 1:
                q0bVar.onBackPressed();
                return;
            default:
                new rh5(q0bVar.getContext()).show();
                return;
        }
    }
}
