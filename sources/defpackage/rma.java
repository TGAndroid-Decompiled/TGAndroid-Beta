package defpackage;
public final class rma extends yp {
    public final byte c;
    public final qna d;

    public rma(qna qnaVar, byte b) {
        this.c = b;
        this.d = qnaVar;
    }

    @Override
    public final int i(int i) {
        byte b = this.c;
        qna qnaVar = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    return 1;
                }
                return qnaVar.y1.J;
            case 1:
                nna nnaVar = qnaVar.D1;
                if (i != nnaVar.x && i != nnaVar.y && i != nnaVar.E && i != nnaVar.G && nnaVar.d(i) != 0) {
                    return 1;
                }
                return 4;
            default:
                if (i != 0) {
                    return 1;
                }
                return qnaVar.z1.J;
        }
    }
}
