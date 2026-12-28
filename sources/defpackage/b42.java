package defpackage;
public final class b42 implements g42 {
    public final byte a;
    public final qzc b;

    public b42(qzc qzcVar, byte b) {
        this.a = b;
        this.b = qzcVar;
    }

    @Override
    public final String run() {
        sf8 g;
        StringBuilder sb;
        String str;
        byte b = this.a;
        qzc qzcVar = this.b;
        switch (b) {
            case 0:
                g = sf8.g();
                sb = new StringBuilder("+");
                str = qzcVar.phone;
                break;
            default:
                g = sf8.g();
                sb = new StringBuilder("+");
                str = qzcVar.phone;
                break;
        }
        return emb.l(sb, str, g);
    }
}
