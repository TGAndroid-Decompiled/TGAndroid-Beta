package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class n45 extends an9 {
    public final f6c c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public az0 n;

    public n45(f6c f6cVar) {
        this.c = f6cVar;
    }

    @Override
    public final boolean D(co9 co9Var) {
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
    public final void t(defpackage.co9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n45.t(co9, int):void");
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View ih6Var;
        Context context = viewGroup.getContext();
        f6c f6cVar = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            ih6Var = new pq5(context, f6cVar);
                        } else {
                            ih6Var = new View(context);
                        }
                    } else {
                        ih6Var = new p8(context, f6cVar);
                        ih6Var.setPadding(0, 0, 0, cm.M(14.0f));
                    }
                } else {
                    ih6Var = new q3c(context, f6cVar);
                }
            } else {
                ih6Var = new r0c(context, f6cVar);
            }
        } else {
            ih6Var = new ih6(context, f6cVar);
        }
        return ny6.g(ih6Var, ih6Var, -1, -2);
    }
}
