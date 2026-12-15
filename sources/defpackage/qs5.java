package defpackage;
public final class qs5 extends up6 {
    public final byte g;
    public final String h;
    public final String i;

    public qs5(String str, String str2, byte b) {
        this.g = b;
        this.h = str;
        this.i = str2;
    }

    @Override
    public final void a(n1e n1eVar) {
        switch (this.g) {
            case 0:
                n1eVar.i(this);
                return;
            default:
                n1eVar.s(this);
                return;
        }
    }

    @Override
    public final String f() {
        byte b = this.g;
        String str = this.i;
        String str2 = this.h;
        switch (b) {
            case 0:
                return "destination=" + str2 + ", title=" + str;
            default:
                return "destination=" + str2 + ", title=" + str;
        }
    }
}
