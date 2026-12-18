package defpackage;
public final class amc implements za6, ya6 {
    public final String a;
    public final String b;
    public final rvc c;

    public amc(rvc rvcVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = rvcVar;
    }

    @Override
    public final void a(String str) {
        rmc.x0(this.a, str, this.b, this.c);
    }

    @Override
    public final void j(Exception exc) {
        rmc.x0(this.a, "en", this.b, this.c);
    }
}
