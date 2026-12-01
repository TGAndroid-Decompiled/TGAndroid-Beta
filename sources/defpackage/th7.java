package defpackage;
public final class th7 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final Object f;

    public th7(Object obj, int i, int i2, int i3, int i4, byte b) {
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
                ((vi7) obj).C1(i4, i3, i2, i);
                return;
            default:
                gsb gsbVar = (gsb) obj;
                gsbVar.J = null;
                gsbVar.h = i4;
                gsbVar.n = i3;
                gsbVar.e = i2;
                gsbVar.f = i;
                gsbVar.g();
                gsbVar.requestLayout();
                return;
        }
    }
}
