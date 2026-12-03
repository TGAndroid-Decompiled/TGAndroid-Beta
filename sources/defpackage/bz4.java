package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class bz4 extends lc9 {
    public final stb c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public cy0 n;

    public bz4(stb stbVar) {
        this.c = stbVar;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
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
    public final void t(defpackage.pd9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bz4.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View j96Var;
        Context context = viewGroup.getContext();
        stb stbVar = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            j96Var = new gj5(context, stbVar);
                        } else {
                            j96Var = new View(context);
                        }
                    } else {
                        j96Var = new n8(context, stbVar);
                        j96Var.setPadding(0, 0, 0, pl.M(14.0f));
                    }
                } else {
                    j96Var = new frb(context, stbVar);
                }
            } else {
                j96Var = new eob(context, stbVar);
            }
        } else {
            j96Var = new j96(context, stbVar);
        }
        return x07.h(j96Var, j96Var, -1, -2);
    }
}
