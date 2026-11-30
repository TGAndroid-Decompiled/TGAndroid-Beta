package defpackage;
public enum iqb {
    DEFAULT(pqb.rg, pqb.sg, pqb.tg, pqb.Gg, pqb.Hg, pqb.Ig),
    PRIMARY(pqb.ug, pqb.vg, pqb.wg, pqb.Jg, pqb.Kg, pqb.Lg),
    DANGER(pqb.xg, pqb.yg, pqb.zg, pqb.Mg, pqb.Ng, pqb.Og),
    SUCCESS(pqb.Ag, pqb.Bg, pqb.Cg, pqb.Pg, pqb.Qg, pqb.Rg),
    DEFAULT_IN_TEXT(pqb.Dg, pqb.Eg, pqb.Fg, pqb.Sg, pqb.Tg, pqb.Ug);
    
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    iqb(int i, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
    }
}
