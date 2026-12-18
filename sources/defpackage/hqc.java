package defpackage;
public final class hqc implements Runnable {
    public final byte a;
    public final mqc b;
    public final byte[] c;

    public hqc(mqc mqcVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = mqcVar;
        this.c = bArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        mqc mqcVar = this.b;
        switch (b) {
            case 0:
                mqcVar.t0(bArr);
                return;
            default:
                mqcVar.E0();
                mqcVar.Y = bArr;
                mqcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                mqc mqcVar2 = new mqc(9, mqcVar.X);
                mqcVar2.N = mqcVar.N;
                mqcVar2.M = mqcVar.M;
                mqcVar.presentFragment(mqcVar2, true);
                return;
        }
    }
}
