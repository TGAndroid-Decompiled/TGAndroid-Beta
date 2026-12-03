package defpackage;
public final class le implements md {
    public final byte a;
    public final pic b;
    public final boolean[] c;

    public le(byte b, pic picVar, boolean[] zArr) {
        this.a = b;
        this.b = picVar;
        this.c = zArr;
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        pic picVar = this.b;
        switch (b) {
            case 0:
                picVar.a(Boolean.valueOf(zArr[0]));
                return;
            default:
                picVar.a(Boolean.TRUE);
                zArr[0] = true;
                pdVar.dismiss();
                return;
        }
    }
}
