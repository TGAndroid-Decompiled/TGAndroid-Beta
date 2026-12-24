package defpackage;
public final class es7 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final Object f;

    public es7(Object obj, int i, int i2, int i3, int i4, byte b) {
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
                ((et7) obj).F1(i4, i3, i2, i);
                return;
            default:
                n7c n7cVar = (n7c) obj;
                n7cVar.M = null;
                n7cVar.h = i4;
                n7cVar.n = i3;
                n7cVar.e = i2;
                n7cVar.f = i;
                n7cVar.g();
                n7cVar.requestLayout();
                return;
        }
    }
}
