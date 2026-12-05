package defpackage;
public final class oub implements Runnable {
    public final byte a;
    public final rub b;
    public final qub c;

    public oub(rub rubVar, qub qubVar, byte b) {
        this.a = b;
        this.b = rubVar;
        this.c = qubVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qub qubVar = this.c;
        rub rubVar = this.b;
        switch (b) {
            case 0:
                rubVar.a(qubVar);
                return;
            case 1:
                rubVar.a(qubVar);
                return;
            default:
                rubVar.a(qubVar);
                return;
        }
    }
}
