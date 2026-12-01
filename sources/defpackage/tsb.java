package defpackage;
public enum tsb {
    DEFAULT(zsb.rg, zsb.sg, zsb.tg, zsb.Gg, zsb.Hg, zsb.Ig),
    PRIMARY(zsb.ug, zsb.vg, zsb.wg, zsb.Jg, zsb.Kg, zsb.Lg),
    DANGER(zsb.xg, zsb.yg, zsb.zg, zsb.Mg, zsb.Ng, zsb.Og),
    SUCCESS(zsb.Ag, zsb.Bg, zsb.Cg, zsb.Pg, zsb.Qg, zsb.Rg),
    DEFAULT_IN_TEXT(zsb.Dg, zsb.Eg, zsb.Fg, zsb.Sg, zsb.Tg, zsb.Ug);
    
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    tsb(int i, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
    }
}
