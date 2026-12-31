package defpackage;
public enum uue {
    DEFAULT(ave.jg, ave.kg, ave.lg, ave.yg, ave.zg, ave.Ag),
    PRIMARY(ave.mg, ave.ng, ave.og, ave.Bg, ave.Cg, ave.Dg),
    DANGER(ave.pg, ave.qg, ave.rg, ave.Eg, ave.Fg, ave.Gg),
    SUCCESS(ave.sg, ave.tg, ave.ug, ave.Hg, ave.Ig, ave.Jg),
    DEFAULT_IN_TEXT(ave.vg, ave.wg, ave.xg, ave.Kg, ave.Lg, ave.Mg);
    
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    uue(int i, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
    }
}
