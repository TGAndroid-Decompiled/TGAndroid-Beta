package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class t55 extends to9 {
    public final h8c c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public zz0 n;

    public t55(h8c h8cVar) {
        this.c = h8cVar;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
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
    public final void t(defpackage.vp9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t55.t(vp9, int):void");
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View ri6Var;
        Context context = viewGroup.getContext();
        h8c h8cVar = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            ri6Var = new wr5(context, h8cVar);
                        } else {
                            ri6Var = new View(context);
                        }
                    } else {
                        ri6Var = new p8(context, h8cVar);
                        ri6Var.setPadding(0, 0, 0, cn.M(14.0f));
                    }
                } else {
                    ri6Var = new r5c(context, h8cVar);
                }
            } else {
                ri6Var = new s2c(context, h8cVar);
            }
        } else {
            ri6Var = new ri6(context, h8cVar);
        }
        return yz6.g(ri6Var, ri6Var, -1, -2);
    }
}
