package defpackage;
public enum ptb {
    DEFAULT(wtb.rg, wtb.sg, wtb.tg, wtb.Gg, wtb.Hg, wtb.Ig),
    PRIMARY(wtb.ug, wtb.vg, wtb.wg, wtb.Jg, wtb.Kg, wtb.Lg),
    DANGER(wtb.xg, wtb.yg, wtb.zg, wtb.Mg, wtb.Ng, wtb.Og),
    SUCCESS(wtb.Ag, wtb.Bg, wtb.Cg, wtb.Pg, wtb.Qg, wtb.Rg),
    DEFAULT_IN_TEXT(wtb.Dg, wtb.Eg, wtb.Fg, wtb.Sg, wtb.Tg, wtb.Ug);
    
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    ptb(int i, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
    }
}
