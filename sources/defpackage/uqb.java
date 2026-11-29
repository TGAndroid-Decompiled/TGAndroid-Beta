package defpackage;
public enum uqb {
    DEFAULT(brb.rg, brb.sg, brb.tg, brb.Gg, brb.Hg, brb.Ig),
    PRIMARY(brb.ug, brb.vg, brb.wg, brb.Jg, brb.Kg, brb.Lg),
    DANGER(brb.xg, brb.yg, brb.zg, brb.Mg, brb.Ng, brb.Og),
    SUCCESS(brb.Ag, brb.Bg, brb.Cg, brb.Pg, brb.Qg, brb.Rg),
    DEFAULT_IN_TEXT(brb.Dg, brb.Eg, brb.Fg, brb.Sg, brb.Tg, brb.Ug);
    
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    uqb(int i, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
    }
}
