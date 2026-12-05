package defpackage;
public enum fvb {
    DEFAULT(lvb.rg, lvb.sg, lvb.tg, lvb.Gg, lvb.Hg, lvb.Ig),
    PRIMARY(lvb.ug, lvb.vg, lvb.wg, lvb.Jg, lvb.Kg, lvb.Lg),
    DANGER(lvb.xg, lvb.yg, lvb.zg, lvb.Mg, lvb.Ng, lvb.Og),
    SUCCESS(lvb.Ag, lvb.Bg, lvb.Cg, lvb.Pg, lvb.Qg, lvb.Rg),
    DEFAULT_IN_TEXT(lvb.Dg, lvb.Eg, lvb.Fg, lvb.Sg, lvb.Tg, lvb.Ug);
    
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    fvb(int i, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
    }
}
