package defpackage;
public enum qtb {
    DEFAULT(xtb.rg, xtb.sg, xtb.tg, xtb.Gg, xtb.Hg, xtb.Ig),
    PRIMARY(xtb.ug, xtb.vg, xtb.wg, xtb.Jg, xtb.Kg, xtb.Lg),
    DANGER(xtb.xg, xtb.yg, xtb.zg, xtb.Mg, xtb.Ng, xtb.Og),
    SUCCESS(xtb.Ag, xtb.Bg, xtb.Cg, xtb.Pg, xtb.Qg, xtb.Rg),
    DEFAULT_IN_TEXT(xtb.Dg, xtb.Eg, xtb.Fg, xtb.Sg, xtb.Tg, xtb.Ug);
    
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    qtb(int i, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
    }
}
