package defpackage;
public final class ofb implements Runnable {
    public final byte a;
    public final ugb b;

    public ofb(ugb ugbVar, byte b) {
        this.a = b;
        this.b = ugbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ugb ugbVar = this.b;
        switch (b) {
            case 0:
                ugbVar.j0(false);
                ugbVar.f2 = null;
                return;
            default:
                ugbVar.T();
                return;
        }
    }
}
