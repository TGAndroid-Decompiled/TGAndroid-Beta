package defpackage;
public final class idc implements s56, r56 {
    public final String a;
    public final String b;
    public final smc c;

    public idc(smc smcVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = smcVar;
    }

    @Override
    public final void a(String str) {
        zdc.y0(this.a, str, this.b, this.c);
    }

    @Override
    public final void k(Exception exc) {
        zdc.y0(this.a, "en", this.b, this.c);
    }
}
