package defpackage;
public final class r8a implements Runnable {
    public final byte a;
    public final zz b;

    public r8a(zz zzVar, byte b) {
        this.a = b;
        this.b = zzVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zz zzVar = this.b;
        switch (b) {
            case 0:
                am.H3(((v7a) zzVar.g2).h);
                return;
            default:
                zzVar.requestFocus();
                return;
        }
    }
}
