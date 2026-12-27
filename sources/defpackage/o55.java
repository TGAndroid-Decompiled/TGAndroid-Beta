package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class o55 extends no9 {
    public final krd c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public uz0 n;

    public o55(krd krdVar) {
        this.c = krdVar;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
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
    public final void t(defpackage.pp9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o55.t(pp9, int):void");
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        View li6Var;
        Context context = viewGroup.getContext();
        krd krdVar = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            li6Var = new nr5(context, krdVar);
                        } else {
                            li6Var = new View(context);
                        }
                    } else {
                        li6Var = new p8(context, krdVar);
                        li6Var.setPadding(0, 0, 0, an.M(14.0f));
                    }
                } else {
                    li6Var = new wod(context, krdVar);
                }
            } else {
                li6Var = new xld(context, krdVar);
            }
        } else {
            li6Var = new li6(context, krdVar);
        }
        return qz6.h(li6Var, li6Var, -1, -2);
    }
}
