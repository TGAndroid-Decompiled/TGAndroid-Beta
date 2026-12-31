package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class e23 implements RequestDelegate {
    public final byte a;
    public final g23 b;
    public final k61 c;

    public e23(g23 g23Var, k61 k61Var, byte b) {
        this.a = b;
        this.b = g23Var;
        this.c = k61Var;
    }

    @Override
    public final void run(final TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        final k61 k61Var = this.c;
        final g23 g23Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        k61 k61Var2 = k61Var;
                        g23 g23Var2 = g23Var;
                        switch (b2) {
                            case 0:
                                k61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof fsd)) {
                                    fsd fsdVar = (fsd) tLObject2;
                                    g23Var2.V1 = fsdVar.url;
                                    g23Var2.W1 = fsdVar.key;
                                    g23Var2.X1 = new SpannableStringBuilder(g23Var2.W1);
                                    g23Var2.Y1.O(true);
                                    return;
                                }
                                return;
                            default:
                                k61Var2.setLoading(false);
                                if (tLObject2 instanceof fsd) {
                                    fsd fsdVar2 = (fsd) tLObject2;
                                    g23Var2.V1 = fsdVar2.url;
                                    g23Var2.W1 = fsdVar2.key;
                                    g23Var2.X1 = new SpannableStringBuilder(g23Var2.W1);
                                    g23Var2.Y1.O(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        k61 k61Var2 = k61Var;
                        g23 g23Var2 = g23Var;
                        switch (b2) {
                            case 0:
                                k61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof fsd)) {
                                    fsd fsdVar = (fsd) tLObject2;
                                    g23Var2.V1 = fsdVar.url;
                                    g23Var2.W1 = fsdVar.key;
                                    g23Var2.X1 = new SpannableStringBuilder(g23Var2.W1);
                                    g23Var2.Y1.O(true);
                                    return;
                                }
                                return;
                            default:
                                k61Var2.setLoading(false);
                                if (tLObject2 instanceof fsd) {
                                    fsd fsdVar2 = (fsd) tLObject2;
                                    g23Var2.V1 = fsdVar2.url;
                                    g23Var2.W1 = fsdVar2.key;
                                    g23Var2.X1 = new SpannableStringBuilder(g23Var2.W1);
                                    g23Var2.Y1.O(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
        }
    }
}
