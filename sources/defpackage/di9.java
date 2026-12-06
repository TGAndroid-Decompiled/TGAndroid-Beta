package defpackage;
public final class di9 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final mkc c;

    public di9(x4b x4bVar, boolean[] zArr, mkc mkcVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = mkcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mkc mkcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && mkcVar != null) {
                    zArr[0] = true;
                    mkcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0] && mkcVar != null) {
                    zArr[0] = true;
                    mkcVar.a(Boolean.TRUE);
                }
                ul.f3(new hl6((byte) 19), 220L);
                return;
            default:
                if (!zArr[0] && mkcVar != null) {
                    mkcVar.a("cancelled");
                    zArr[0] = true;
                    return;
                }
                return;
        }
    }

    public di9(byte b, mkc mkcVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = mkcVar;
    }
}
