package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class rz4 extends xe9 {
    public final ewb c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public my0 n;

    public rz4(ewb ewbVar) {
        this.c = ewbVar;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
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
    public final void t(defpackage.zf9 r23, int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz4.t(zf9, int):void");
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        View db6Var;
        Context context = viewGroup.getContext();
        ewb ewbVar = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            db6Var = new xk5(context, ewbVar);
                        } else {
                            db6Var = new View(context);
                        }
                    } else {
                        db6Var = new p8(context, ewbVar);
                        db6Var.setPadding(0, 0, 0, am.M(14.0f));
                    }
                } else {
                    db6Var = new qtb(context, ewbVar);
                }
            } else {
                db6Var = new rqb(context, ewbVar);
            }
        } else {
            db6Var = new db6(context, ewbVar);
        }
        return xz6.h(db6Var, db6Var, -1, -2);
    }
}
