package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class ow4 extends k99 {
    public final kqb c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public ex0 n;

    public ow4(kqb kqbVar) {
        this.c = kqbVar;
    }

    @Override
    public final boolean D(na9 na9Var) {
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
    public final void t(defpackage.na9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ow4.t(na9, int):void");
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View n66Var;
        Context context = viewGroup.getContext();
        kqb kqbVar = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            n66Var = new jg5(context, kqbVar);
                        } else {
                            n66Var = new View(context);
                        }
                    } else {
                        n66Var = new n8(context, kqbVar);
                        n66Var.setPadding(0, 0, 0, gl.M(14.0f));
                    }
                } else {
                    n66Var = new wnb(context, kqbVar);
                }
            } else {
                n66Var = new wkb(context, kqbVar);
            }
        } else {
            n66Var = new n66(context, kqbVar);
        }
        return uv6.h(n66Var, n66Var, -1, -2);
    }
}
