package defpackage;
public enum gwb {
    DEFAULT(nwb.pg, nwb.qg, nwb.rg, nwb.Eg, nwb.Fg, nwb.Gg),
    PRIMARY(nwb.sg, nwb.tg, nwb.ug, nwb.Hg, nwb.Ig, nwb.Jg),
    DANGER(nwb.vg, nwb.wg, nwb.xg, nwb.Kg, nwb.Lg, nwb.Mg),
    SUCCESS(nwb.yg, nwb.zg, nwb.Ag, nwb.Ng, nwb.Og, nwb.Pg),
    DEFAULT_IN_TEXT(nwb.Bg, nwb.Cg, nwb.Dg, nwb.Qg, nwb.Rg, nwb.Sg);
    
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    gwb(int i, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
    }
}
