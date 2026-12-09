package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class d92 implements Runnable {
    public final byte a;
    public final s92 b;
    public final vl0 c;

    public d92(s92 s92Var, vl0 vl0Var, byte b) {
        this.a = b;
        this.b = s92Var;
        this.c = vl0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vl0 vl0Var = this.c;
        s92 s92Var = this.b;
        switch (b) {
            case 0:
                jq9 jq9Var = s92Var.K;
                View J1 = jq9Var.J1(vl0Var);
                if (J1 instanceof ar9) {
                    ((ar9) J1).g(vl0Var, jq9Var.getMapDelegate());
                    return;
                } else {
                    jq9Var.h3.O(false);
                    return;
                }
            case 1:
                s92Var.K.g5(vl0Var, 0);
                return;
            case 2:
                s92Var.K.g5(vl0Var, 1);
                return;
            case 3:
                s92Var.K.g5(vl0Var, 2);
                return;
            case 4:
                s92Var.K.g5(vl0Var, 3);
                return;
            case 5:
                s92Var.K.f5(vl0Var, new TL_iv.pageBlockParagraph());
                return;
            case 6:
                jq9 jq9Var2 = s92Var.K;
                ArrayList arrayList = jq9.B4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                jq9Var2.e5(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 7:
                jq9 jq9Var3 = s92Var.K;
                ArrayList arrayList2 = jq9.B4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                jq9Var3.e5(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 8:
                s92Var.K.f5(vl0Var, new TL_iv.pageBlockPreformatted());
                return;
            default:
                s92Var.K.f5(vl0Var, new TL_iv.pageBlockFooter());
                return;
        }
    }
}
