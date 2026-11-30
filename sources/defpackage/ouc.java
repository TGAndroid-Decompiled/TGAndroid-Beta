package defpackage;
public final class ouc implements at3 {
    public final byte a;
    public final uuc b;

    public ouc(uuc uucVar, byte b) {
        this.a = b;
        this.b = uucVar;
    }

    @Override
    public final void a(hsa hsaVar, float f, float f2) {
        byte b = this.a;
        uuc uucVar = this.b;
        switch (b) {
            case 0:
                uucVar.c.setScaleX(f);
                uucVar.c.setScaleY(f);
                return;
            default:
                uucVar.Q = f2;
                return;
        }
    }
}
