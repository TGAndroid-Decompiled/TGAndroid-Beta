package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class bb2 implements Runnable {
    public final byte a;
    public final qb2 b;
    public final nn0 c;

    public bb2(qb2 qb2Var, nn0 nn0Var, byte b) {
        this.a = b;
        this.b = qb2Var;
        this.c = nn0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nn0 nn0Var = this.c;
        qb2 qb2Var = this.b;
        switch (b) {
            case 0:
                b0a b0aVar = qb2Var.N;
                View K1 = b0aVar.K1(nn0Var);
                if (K1 instanceof s0a) {
                    ((s0a) K1).h(nn0Var, b0aVar.getMapDelegate());
                    return;
                } else {
                    b0aVar.j3.O(false);
                    return;
                }
            case 1:
                qb2Var.N.h5(nn0Var, 0);
                return;
            case 2:
                qb2Var.N.h5(nn0Var, 1);
                return;
            case 3:
                qb2Var.N.h5(nn0Var, 2);
                return;
            case 4:
                qb2Var.N.h5(nn0Var, 3);
                return;
            case 5:
                qb2Var.N.g5(nn0Var, new TL_iv.pageBlockParagraph());
                return;
            case 6:
                b0a b0aVar2 = qb2Var.N;
                ArrayList arrayList = b0a.D4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                b0aVar2.f5(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 7:
                b0a b0aVar3 = qb2Var.N;
                ArrayList arrayList2 = b0a.D4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                b0aVar3.f5(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 8:
                qb2Var.N.g5(nn0Var, new TL_iv.pageBlockPreformatted());
                return;
            default:
                qb2Var.N.g5(nn0Var, new TL_iv.pageBlockFooter());
                return;
        }
    }
}
