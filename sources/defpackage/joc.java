package defpackage;
public final class joc implements Runnable {
    public final byte a;
    public final dyc b;
    public final String c;

    public joc(dyc dycVar, String str, byte b) {
        this.a = b;
        this.b = dycVar;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        dyc dycVar = this.b;
        switch (b) {
            case 0:
                dycVar.a(str, Boolean.FALSE);
                return;
            case 1:
                dycVar.a(null, str);
                return;
            case 2:
                dycVar.a(null, str);
                return;
            default:
                dycVar.a(null, str);
                return;
        }
    }
}
