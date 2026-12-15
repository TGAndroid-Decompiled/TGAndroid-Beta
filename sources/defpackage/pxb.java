package defpackage;
public enum pxb {
    DEFAULT(vxb.jg, vxb.kg, vxb.lg, vxb.yg, vxb.zg, vxb.Ag),
    PRIMARY(vxb.mg, vxb.ng, vxb.og, vxb.Bg, vxb.Cg, vxb.Dg),
    DANGER(vxb.pg, vxb.qg, vxb.rg, vxb.Eg, vxb.Fg, vxb.Gg),
    SUCCESS(vxb.sg, vxb.tg, vxb.ug, vxb.Hg, vxb.Ig, vxb.Jg),
    DEFAULT_IN_TEXT(vxb.vg, vxb.wg, vxb.xg, vxb.Kg, vxb.Lg, vxb.Mg);
    
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    pxb(int i, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
    }
}
