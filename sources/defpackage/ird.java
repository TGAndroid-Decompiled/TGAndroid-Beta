package defpackage;
public enum ird {
    DEFAULT(ord.jg, ord.kg, ord.lg, ord.yg, ord.zg, ord.Ag),
    PRIMARY(ord.mg, ord.ng, ord.og, ord.Bg, ord.Cg, ord.Dg),
    DANGER(ord.pg, ord.qg, ord.rg, ord.Eg, ord.Fg, ord.Gg),
    SUCCESS(ord.sg, ord.tg, ord.ug, ord.Hg, ord.Ig, ord.Jg),
    DEFAULT_IN_TEXT(ord.vg, ord.wg, ord.xg, ord.Kg, ord.Lg, ord.Mg);
    
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    ird(int i, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
    }
}
