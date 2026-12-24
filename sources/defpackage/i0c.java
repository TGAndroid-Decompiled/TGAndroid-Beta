package defpackage;
public enum i0c {
    DEFAULT(p0c.jg, p0c.kg, p0c.lg, p0c.yg, p0c.zg, p0c.Ag),
    PRIMARY(p0c.mg, p0c.ng, p0c.og, p0c.Bg, p0c.Cg, p0c.Dg),
    DANGER(p0c.pg, p0c.qg, p0c.rg, p0c.Eg, p0c.Fg, p0c.Gg),
    SUCCESS(p0c.sg, p0c.tg, p0c.ug, p0c.Hg, p0c.Ig, p0c.Jg),
    DEFAULT_IN_TEXT(p0c.vg, p0c.wg, p0c.xg, p0c.Kg, p0c.Lg, p0c.Mg);
    
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    i0c(int i, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
    }
}
