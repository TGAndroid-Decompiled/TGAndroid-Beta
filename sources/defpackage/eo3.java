package defpackage;
public final class eo3 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final shc c;

    public eo3(shc shcVar, String str) {
        this.c = shcVar;
        this.b = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        shc shcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                shcVar.a(str);
                return;
            default:
                gl.d3(new f49(shcVar, j39.c(str, gl.M(240.0f), z54.M, 0.75f, null), (byte) 5));
                return;
        }
    }

    public eo3(String str, shc shcVar) {
        this.b = str;
        this.c = shcVar;
    }
}
