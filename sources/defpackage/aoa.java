package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class aoa extends ue9 {
    public final qna a;
    public final rna b;
    public final oqa c;

    public aoa(oqa oqaVar, qna qnaVar, rna rnaVar) {
        this.c = oqaVar;
        this.a = qnaVar;
        this.b = rnaVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c.e1 = z;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        oqa oqaVar = this.c;
        dqa[] dqaVarArr = oqaVar.w1;
        rna rnaVar = this.b;
        qna qnaVar = this.a;
        oqaVar.A(qnaVar, (ce9) recyclerView, rnaVar);
        if (i2 != 0 && ((i4 = oqaVar.n0[0].F) == 0 || i4 == 5)) {
            dqaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = qnaVar.F) == 0 || oqa.m0(i3))) {
            oqa.q1(qnaVar, dqaVarArr, true);
        }
        qnaVar.h.Q0(true);
        if (qnaVar.G != null) {
            qnaVar.invalidate();
        }
    }
}
