package defpackage;
public final class nye implements Runnable {
    public final byte a;
    public final w7f b;
    public final String c;

    public nye(w7f w7fVar, String str, byte b) {
        this.a = b;
        this.b = w7fVar;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        w7f w7fVar = this.b;
        switch (b) {
            case 0:
                w7fVar.a(str, Boolean.FALSE);
                return;
            case 1:
                w7fVar.a(null, str);
                return;
            case 2:
                w7fVar.a(null, str);
                return;
            default:
                w7fVar.a(null, str);
                return;
        }
    }
}
