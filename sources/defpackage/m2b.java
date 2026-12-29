package defpackage;
public final class m2b implements Runnable {
    public final byte a;
    public final v4b b;
    public final aid c;

    public m2b(v4b v4bVar, aid aidVar, byte b) {
        this.a = b;
        this.b = v4bVar;
        this.c = aidVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        aid aidVar = this.c;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                mk7.w1(v4bVar.a).d4(aidVar.updates, false);
                return;
            default:
                mk7.w1(v4bVar.a).d4(aidVar.updates, false);
                return;
        }
    }
}
