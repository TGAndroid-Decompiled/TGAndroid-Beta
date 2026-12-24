package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class qx9 implements Runnable {
    public final byte a;
    public final ly9 b;
    public final nn0 c;

    public qx9(ly9 ly9Var, nn0 nn0Var, byte b) {
        this.a = b;
        this.b = ly9Var;
        this.c = nn0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nn0 nn0Var = this.c;
        ly9 ly9Var = this.b;
        switch (b) {
            case 0:
                View K1 = ly9Var.T.K1(nn0Var);
                boolean z = K1 instanceof s0a;
                b0a b0aVar = ly9Var.T;
                if (z) {
                    ((s0a) K1).h(nn0Var, b0aVar.getMapDelegate());
                    return;
                } else {
                    b0aVar.j3.O(false);
                    return;
                }
            case 1:
                b0a b0aVar2 = ly9Var.T;
                ArrayList arrayList = b0a.D4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                b0aVar2.f5(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 2:
                ly9Var.T.g5(nn0Var, new TL_iv.pageBlockPreformatted());
                return;
            case 3:
                ly9Var.T.g5(nn0Var, new TL_iv.pageBlockFooter());
                return;
            case 4:
                ly9Var.T.g5(nn0Var, new TL_iv.pageBlockParagraph());
                return;
            case 5:
                b0a b0aVar3 = ly9Var.T;
                ArrayList arrayList2 = b0a.D4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                b0aVar3.f5(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 6:
                ly9Var.T.h5(nn0Var, 0);
                return;
            case 7:
                ly9Var.T.h5(nn0Var, 1);
                return;
            case 8:
                ly9Var.T.h5(nn0Var, 2);
                return;
            default:
                ly9Var.T.h5(nn0Var, 3);
                return;
        }
    }
}
