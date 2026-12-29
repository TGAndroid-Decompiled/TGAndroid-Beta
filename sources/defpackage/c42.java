package defpackage;
public final class c42 implements h42 {
    public final byte a;
    public final k2d b;

    public c42(k2d k2dVar, byte b) {
        this.a = b;
        this.b = k2dVar;
    }

    @Override
    public final String run() {
        kh8 g;
        StringBuilder sb;
        String str;
        byte b = this.a;
        k2d k2dVar = this.b;
        switch (b) {
            case 0:
                g = kh8.g();
                sb = new StringBuilder("+");
                str = k2dVar.phone;
                break;
            default:
                g = kh8.g();
                sb = new StringBuilder("+");
                str = k2dVar.phone;
                break;
        }
        return mob.l(sb, str, g);
    }
}
