package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class s33 implements RequestDelegate {
    public final byte a;
    public final u33 b;
    public final w61 c;

    public s33(u33 u33Var, w61 w61Var, byte b) {
        this.a = b;
        this.b = u33Var;
        this.c = w61Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final w61 w61Var = this.c;
        final u33 u33Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        w61 w61Var2 = w61Var;
                        u33 u33Var2 = u33Var;
                        switch (b2) {
                            case 0:
                                w61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof ljd)) {
                                    ljd ljdVar = (ljd) tLObject2;
                                    u33Var2.V1 = ljdVar.url;
                                    u33Var2.W1 = ljdVar.key;
                                    u33Var2.X1 = new SpannableStringBuilder(u33Var2.W1);
                                    u33Var2.Y1.O(true);
                                    return;
                                }
                                return;
                            default:
                                w61Var2.setLoading(false);
                                if (tLObject2 instanceof ljd) {
                                    ljd ljdVar2 = (ljd) tLObject2;
                                    u33Var2.V1 = ljdVar2.url;
                                    u33Var2.W1 = ljdVar2.key;
                                    u33Var2.X1 = new SpannableStringBuilder(u33Var2.W1);
                                    u33Var2.Y1.O(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        w61 w61Var2 = w61Var;
                        u33 u33Var2 = u33Var;
                        switch (b2) {
                            case 0:
                                w61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof ljd)) {
                                    ljd ljdVar = (ljd) tLObject2;
                                    u33Var2.V1 = ljdVar.url;
                                    u33Var2.W1 = ljdVar.key;
                                    u33Var2.X1 = new SpannableStringBuilder(u33Var2.W1);
                                    u33Var2.Y1.O(true);
                                    return;
                                }
                                return;
                            default:
                                w61Var2.setLoading(false);
                                if (tLObject2 instanceof ljd) {
                                    ljd ljdVar2 = (ljd) tLObject2;
                                    u33Var2.V1 = ljdVar2.url;
                                    u33Var2.W1 = ljdVar2.key;
                                    u33Var2.X1 = new SpannableStringBuilder(u33Var2.W1);
                                    u33Var2.Y1.O(true);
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
