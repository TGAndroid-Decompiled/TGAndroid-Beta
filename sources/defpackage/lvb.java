package defpackage;
public enum lvb {
    DEFAULT(svb.pg, svb.qg, svb.rg, svb.Eg, svb.Fg, svb.Gg),
    PRIMARY(svb.sg, svb.tg, svb.ug, svb.Hg, svb.Ig, svb.Jg),
    DANGER(svb.vg, svb.wg, svb.xg, svb.Kg, svb.Lg, svb.Mg),
    SUCCESS(svb.yg, svb.zg, svb.Ag, svb.Ng, svb.Og, svb.Pg),
    DEFAULT_IN_TEXT(svb.Bg, svb.Cg, svb.Dg, svb.Qg, svb.Rg, svb.Sg);
    
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    lvb(int i, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
    }
}
