package defpackage;
public final class ij7 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final Object f;

    public ij7(Object obj, int i, int i2, int i3, int i4, byte b) {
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
                ((gk7) obj).D1(i4, i3, i2, i);
                return;
            default:
                tub tubVar = (tub) obj;
                tubVar.J = null;
                tubVar.h = i4;
                tubVar.n = i3;
                tubVar.e = i2;
                tubVar.f = i;
                tubVar.g();
                tubVar.requestLayout();
                return;
        }
    }
}
