package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class r33 implements RequestDelegate {
    public final byte a;
    public final t33 b;
    public final v61 c;

    public r33(t33 t33Var, v61 v61Var, byte b) {
        this.a = b;
        this.b = t33Var;
        this.c = v61Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final v61 v61Var = this.c;
        final t33 t33Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        v61 v61Var2 = v61Var;
                        t33 t33Var2 = t33Var;
                        switch (b2) {
                            case 0:
                                v61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof rgd)) {
                                    rgd rgdVar = (rgd) tLObject2;
                                    t33Var2.V1 = rgdVar.url;
                                    t33Var2.W1 = rgdVar.key;
                                    t33Var2.X1 = new SpannableStringBuilder(t33Var2.W1);
                                    t33Var2.Y1.O(true);
                                    return;
                                }
                                return;
                            default:
                                v61Var2.setLoading(false);
                                if (tLObject2 instanceof rgd) {
                                    rgd rgdVar2 = (rgd) tLObject2;
                                    t33Var2.V1 = rgdVar2.url;
                                    t33Var2.W1 = rgdVar2.key;
                                    t33Var2.X1 = new SpannableStringBuilder(t33Var2.W1);
                                    t33Var2.Y1.O(true);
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
                        v61 v61Var2 = v61Var;
                        t33 t33Var2 = t33Var;
                        switch (b2) {
                            case 0:
                                v61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof rgd)) {
                                    rgd rgdVar = (rgd) tLObject2;
                                    t33Var2.V1 = rgdVar.url;
                                    t33Var2.W1 = rgdVar.key;
                                    t33Var2.X1 = new SpannableStringBuilder(t33Var2.W1);
                                    t33Var2.Y1.O(true);
                                    return;
                                }
                                return;
                            default:
                                v61Var2.setLoading(false);
                                if (tLObject2 instanceof rgd) {
                                    rgd rgdVar2 = (rgd) tLObject2;
                                    t33Var2.V1 = rgdVar2.url;
                                    t33Var2.W1 = rgdVar2.key;
                                    t33Var2.X1 = new SpannableStringBuilder(t33Var2.W1);
                                    t33Var2.Y1.O(true);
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
