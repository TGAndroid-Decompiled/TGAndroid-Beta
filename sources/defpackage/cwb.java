package defpackage;
public enum cwb {
    DEFAULT(jwb.pg, jwb.qg, jwb.rg, jwb.Eg, jwb.Fg, jwb.Gg),
    PRIMARY(jwb.sg, jwb.tg, jwb.ug, jwb.Hg, jwb.Ig, jwb.Jg),
    DANGER(jwb.vg, jwb.wg, jwb.xg, jwb.Kg, jwb.Lg, jwb.Mg),
    SUCCESS(jwb.yg, jwb.zg, jwb.Ag, jwb.Ng, jwb.Og, jwb.Pg),
    DEFAULT_IN_TEXT(jwb.Bg, jwb.Cg, jwb.Dg, jwb.Qg, jwb.Rg, jwb.Sg);
    
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    cwb(int i, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
    }
}
