package defpackage;
public enum rrb {
    DEFAULT(xrb.rg, xrb.sg, xrb.tg, xrb.Gg, xrb.Hg, xrb.Ig),
    PRIMARY(xrb.ug, xrb.vg, xrb.wg, xrb.Jg, xrb.Kg, xrb.Lg),
    DANGER(xrb.xg, xrb.yg, xrb.zg, xrb.Mg, xrb.Ng, xrb.Og),
    SUCCESS(xrb.Ag, xrb.Bg, xrb.Cg, xrb.Pg, xrb.Qg, xrb.Rg),
    DEFAULT_IN_TEXT(xrb.Dg, xrb.Eg, xrb.Fg, xrb.Sg, xrb.Tg, xrb.Ug);
    
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    rrb(int i, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
    }
}
