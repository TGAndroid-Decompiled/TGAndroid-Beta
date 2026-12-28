package defpackage;
public final class iue implements Runnable {
    public final byte a;
    public final jue b;

    public iue(jue jueVar, byte b) {
        this.a = b;
        this.b = jueVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jue jueVar = this.b;
        switch (b) {
            case 0:
                jueVar.F = null;
                if (jueVar.G != -1) {
                    jueVar.H.getNotificationCenter().j(jueVar.G);
                    jueVar.G = -1;
                    return;
                }
                return;
            default:
                jueVar.F = null;
                if (jueVar.G != -1) {
                    jueVar.H.getNotificationCenter().j(jueVar.G);
                    jueVar.G = -1;
                    return;
                }
                return;
        }
    }
}
