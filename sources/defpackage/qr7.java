package defpackage;
public final class qr7 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final Object f;

    public qr7(Object obj, int i, int i2, int i3, int i4, byte b) {
        this.a = b;
        this.f = obj;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.e;
        int i2 = this.d;
        int i3 = this.c;
        int i4 = this.b;
        Object obj = this.f;
        switch (b) {
            case 0:
                ((qs7) obj).F1(i4, i3, i2, i);
                return;
            default:
                g6c g6cVar = (g6c) obj;
                g6cVar.M = null;
                g6cVar.h = i4;
                g6cVar.n = i3;
                g6cVar.e = i2;
                g6cVar.f = i;
                g6cVar.g();
                g6cVar.requestLayout();
                return;
        }
    }
}
