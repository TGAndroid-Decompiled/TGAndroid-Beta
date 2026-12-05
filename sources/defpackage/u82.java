package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class u82 implements Runnable {
    public final byte a;
    public final j92 b;
    public final kl0 c;

    public u82(j92 j92Var, kl0 kl0Var, byte b) {
        this.a = b;
        this.b = j92Var;
        this.c = kl0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kl0 kl0Var = this.c;
        j92 j92Var = this.b;
        switch (b) {
            case 0:
                dp9 dp9Var = j92Var.K;
                View I1 = dp9Var.I1(kl0Var);
                if (I1 instanceof up9) {
                    ((up9) I1).g(kl0Var, dp9Var.getMapDelegate());
                    return;
                } else {
                    dp9Var.g3.O(false);
                    return;
                }
            case 1:
                j92Var.K.f5(kl0Var, 0);
                return;
            case 2:
                j92Var.K.f5(kl0Var, 1);
                return;
            case 3:
                j92Var.K.f5(kl0Var, 2);
                return;
            case 4:
                j92Var.K.f5(kl0Var, 3);
                return;
            case 5:
                j92Var.K.e5(kl0Var, new TL_iv.pageBlockParagraph());
                return;
            case 6:
                dp9 dp9Var2 = j92Var.K;
                ArrayList arrayList = dp9.A4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                dp9Var2.d5(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 7:
                dp9 dp9Var3 = j92Var.K;
                ArrayList arrayList2 = dp9.A4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                dp9Var3.d5(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 8:
                j92Var.K.e5(kl0Var, new TL_iv.pageBlockPreformatted());
                return;
            default:
                j92Var.K.e5(kl0Var, new TL_iv.pageBlockFooter());
                return;
        }
    }
}
