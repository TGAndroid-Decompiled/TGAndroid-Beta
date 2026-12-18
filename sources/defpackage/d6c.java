package defpackage;
public enum d6c {
    DEFAULT(j6c.jg, j6c.kg, j6c.lg, j6c.yg, j6c.zg, j6c.Ag),
    PRIMARY(j6c.mg, j6c.ng, j6c.og, j6c.Bg, j6c.Cg, j6c.Dg),
    DANGER(j6c.pg, j6c.qg, j6c.rg, j6c.Eg, j6c.Fg, j6c.Gg),
    SUCCESS(j6c.sg, j6c.tg, j6c.ug, j6c.Hg, j6c.Ig, j6c.Jg),
    DEFAULT_IN_TEXT(j6c.vg, j6c.wg, j6c.xg, j6c.Kg, j6c.Lg, j6c.Mg);
    
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    d6c(int i, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
    }
}
