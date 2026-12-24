package defpackage;
public final class h4c {
    public final int a;
    public final int b;
    public final int c;
    public final float d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public float i;
    public irc j;
    public final j4c k;

    public h4c(j4c j4cVar, int i, int i2, int i3) {
        this.k = j4cVar;
        this.i = j4cVar.d;
        this.a = i;
        this.b = i2;
        this.c = i3;
        int i4 = i - 1;
        this.d = i4;
        int max = Math.max(0, Math.min(i4, j4cVar.b.b));
        this.e = max;
        int i5 = i - max;
        this.h = i5;
        this.f = i2 >> i5;
        this.g = i3 >> i5;
    }

    public final float a() {
        return (-(this.b - (this.f << this.h))) * this.k.d;
    }

    public final float b() {
        return (-(this.c - (this.g << this.h))) * this.k.d;
    }

    public final float c(int i) {
        return (this.k.d * (1 << this.h)) / i;
    }
}
