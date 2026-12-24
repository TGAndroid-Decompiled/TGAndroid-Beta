package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class s05 extends ai9 {
    public final k0c c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public iy0 n;

    public s05(k0c k0cVar) {
        this.c = k0cVar;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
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
    public final void t(defpackage.cj9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s05.t(cj9, int):void");
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        View qc6Var;
        Context context = viewGroup.getContext();
        k0c k0cVar = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            qc6Var = new im5(context, k0cVar);
                        } else {
                            qc6Var = new View(context);
                        }
                    } else {
                        qc6Var = new p8(context, k0cVar);
                        qc6Var.setPadding(0, 0, 0, bm.M(14.0f));
                    }
                } else {
                    qc6Var = new vxb(context, k0cVar);
                }
            } else {
                qc6Var = new wub(context, k0cVar);
            }
        } else {
            qc6Var = new qc6(context, k0cVar);
        }
        return j47.h(qc6Var, qc6Var, -1, -2);
    }
}
