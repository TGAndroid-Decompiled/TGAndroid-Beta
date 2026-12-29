package defpackage;
public final class kq3 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final ubf c;

    public kq3(ubf ubfVar, String str) {
        this.c = ubfVar;
        this.b = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ubf ubfVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                ubfVar.a(str);
                return;
            default:
                nm.h3(new n99(ubfVar, a99.c(str, nm.M(240.0f), y74.M, 0.75f, null), (byte) 9));
                return;
        }
    }

    public kq3(String str, ubf ubfVar) {
        this.b = str;
        this.c = ubfVar;
    }
}
