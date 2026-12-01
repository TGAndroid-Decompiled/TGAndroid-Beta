package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class gy4 extends sb9 {
    public final ysb c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public px0 n;

    public gy4(ysb ysbVar) {
        this.c = ysbVar;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        return false;
    }

    public abstract void E();

    public abstract void F(TLObject tLObject);

    @Override
    public final int b() {
        return 5;
    }

    @Override
    public final int d(int i) {
        if (i != 0) {
            if (i == 1) {
                return 1;
            }
            if (i == 2) {
                return 2;
            }
            if (i == 3) {
                return 3;
            }
            if (i == 4) {
                return 4;
            }
            return 5;
        }
        return 0;
    }

    @Override
    public final void t(defpackage.yc9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gy4.t(yc9, int):void");
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        View o86Var;
        Context context = viewGroup.getContext();
        ysb ysbVar = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            o86Var = new li5(context, ysbVar);
                        } else {
                            o86Var = new View(context);
                        }
                    } else {
                        o86Var = new n8(context, ysbVar);
                        o86Var.setPadding(0, 0, 0, gl.M(14.0f));
                    }
                } else {
                    o86Var = new kqb(context, ysbVar);
                }
            } else {
                o86Var = new knb(context, ysbVar);
            }
        } else {
            o86Var = new o86(context, ysbVar);
        }
        return sw6.h(o86Var, o86Var, -1, -2);
    }
}
