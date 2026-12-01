package defpackage;
public final class f8c implements Runnable {
    public final byte a;
    public final ihc b;
    public final String c;

    public f8c(ihc ihcVar, String str, byte b) {
        this.a = b;
        this.b = ihcVar;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ihc ihcVar = this.b;
        switch (b) {
            case 0:
                ihcVar.a(str, Boolean.FALSE);
                return;
            case 1:
                ihcVar.a(null, str);
                return;
            case 2:
                ihcVar.a(null, str);
                return;
            default:
                ihcVar.a(null, str);
                return;
        }
    }
}
