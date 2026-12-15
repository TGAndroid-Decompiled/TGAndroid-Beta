package defpackage;
public final class lma implements Runnable {
    public final byte a;
    public final qna b;

    public lma(qna qnaVar, byte b) {
        this.a = b;
        this.b = qnaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qna qnaVar = this.b;
        switch (b) {
            case 0:
                qnaVar.r2 = true;
                mu4 mu4Var = qnaVar.p2;
                mu4Var.r.setText("");
                bm.H3(mu4Var.r);
                return;
            default:
                in6 in6Var = new in6((byte) 24);
                if (qnaVar.d) {
                    mu4 mu4Var2 = qnaVar.p2;
                    if (mu4Var2 != null) {
                        bm.w1(mu4Var2.r);
                    }
                    bm.g3(in6Var, 300L);
                    return;
                }
                in6Var.run();
                return;
        }
    }
}
