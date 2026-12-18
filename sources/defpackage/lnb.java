package defpackage;
public final class lnb implements Runnable {
    public final byte a;
    public final onb b;

    public lnb(onb onbVar, byte b) {
        this.a = b;
        this.b = onbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        onb onbVar = this.b;
        switch (b) {
            case 0:
                onbVar.u = false;
                onbVar.w = true;
                v18.f(onbVar.c).k(332, onbVar, Boolean.FALSE);
                return;
            case 1:
                onbVar.z = false;
                return;
            case 2:
                onbVar.k.clear();
                onbVar.d(true);
                return;
            default:
                v18.f(onbVar.c).k(332, onbVar);
                return;
        }
    }
}
