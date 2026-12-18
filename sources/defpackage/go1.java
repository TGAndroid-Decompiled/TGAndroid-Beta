package defpackage;
public final class go1 implements Runnable {
    public final byte a;
    public final cba b;

    public go1(cba cbaVar, byte b) {
        this.a = b;
        this.b = cbaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cba cbaVar = this.b;
        switch (b) {
            case 0:
                if (!cbaVar.Q) {
                    cbaVar.Q = true;
                    cbaVar.a(new go1(cbaVar, (byte) 2), false);
                    cbaVar.s.invalidate();
                    return;
                }
                return;
            case 1:
                cbaVar.dismiss();
                return;
            case 2:
                cbaVar.getClass();
                cm.f3(new go1(cbaVar, (byte) 4));
                return;
            case 3:
                cm.f3(new go1(cbaVar, (byte) 5));
                return;
            case 4:
                cbaVar.c();
                return;
            default:
                cbaVar.b();
                return;
        }
    }
}
