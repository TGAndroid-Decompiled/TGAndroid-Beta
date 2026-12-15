package defpackage;
public final class uma extends yp {
    public final byte c;
    public final tna d;

    public uma(tna tnaVar, byte b) {
        this.c = b;
        this.d = tnaVar;
    }

    @Override
    public final int i(int i) {
        byte b = this.c;
        tna tnaVar = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    return 1;
                }
                return tnaVar.y1.J;
            case 1:
                qna qnaVar = tnaVar.D1;
                if (i != qnaVar.x && i != qnaVar.y && i != qnaVar.E && i != qnaVar.G && qnaVar.d(i) != 0) {
                    return 1;
                }
                return 4;
            default:
                if (i != 0) {
                    return 1;
                }
                return tnaVar.z1.J;
        }
    }
}
