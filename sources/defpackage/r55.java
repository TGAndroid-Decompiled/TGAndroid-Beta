package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class r55 extends tn9 {
    public final z6c c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public yz0 n;

    public r55(z6c z6cVar) {
        this.c = z6cVar;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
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
    public final void t(defpackage.vo9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r55.t(vo9, int):void");
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View pi6Var;
        Context context = viewGroup.getContext();
        z6c z6cVar = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            pi6Var = new sr5(context, z6cVar);
                        } else {
                            pi6Var = new View(context);
                        }
                    } else {
                        pi6Var = new p8(context, z6cVar);
                        pi6Var.setPadding(0, 0, 0, cn.M(14.0f));
                    }
                } else {
                    pi6Var = new l4c(context, z6cVar);
                }
            } else {
                pi6Var = new m1c(context, z6cVar);
            }
        } else {
            pi6Var = new pi6(context, z6cVar);
        }
        return jz6.h(pi6Var, pi6Var, -1, -2);
    }
}
