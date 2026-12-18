package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class gt extends an9 {
    public final Context c;
    public final ht d;

    public gt(ht htVar, Context context) {
        this.d = htVar;
        this.c = context;
    }

    @Override
    public final boolean D(co9 co9Var) {
        if (co9Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.K;
    }

    @Override
    public final int d(int i) {
        ht htVar = this.d;
        if (i < htVar.y || i >= htVar.H) {
            if (i == htVar.I) {
                return 1;
            }
            if (i != htVar.J && i != htVar.x) {
                return 0;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(co9 co9Var, int i) {
        int i2;
        boolean z;
        int i3;
        View view = co9Var.a;
        ht htVar = this.d;
        ArrayList arrayList = htVar.h;
        if (d(i) == 0) {
            int i4 = i - htVar.y;
            et etVar = (et) view;
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i4);
            boolean z2 = true;
            if (i4 != arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            etVar.b(stickerSetCovered, z);
            ub9 ub9Var = etVar.f;
            i3 = ((e) htVar).currentAccount;
            boolean D0 = l47.d0(i3).D0(stickerSetCovered.set.id, true);
            etVar.a(D0, false, false);
            cu6 cu6Var = htVar.a;
            if (D0) {
                cu6Var.l(stickerSetCovered.set.id);
                if (ub9Var != null) {
                    ub9Var.a(false, false);
                }
            } else {
                if (cu6Var.h(stickerSetCovered.set.id) < 0) {
                    z2 = false;
                }
                if (ub9Var != null) {
                    ub9Var.a(z2, false);
                }
            }
            etVar.setOnCheckedChangeListener(new n(this, stickerSetCovered, (byte) 13));
        } else if (d(i) == 2) {
            r3c r3cVar = (r3c) view;
            if (i == htVar.x) {
                r3cVar.setTopPadding(17);
                r3cVar.setBottomPadding(10);
                if (htVar.L == 5) {
                    i2 = 2131754120;
                } else {
                    i2 = 2131754109;
                }
                r3cVar.setText(on6.M0(i2, null));
                return;
            }
            r3cVar.setTopPadding(10);
            r3cVar.setBottomPadding(17);
            r3cVar.setText(null);
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    view = new r3c(context);
                }
            } else {
                view = new tm6(context);
            }
        } else {
            et etVar = new et(context, true);
            m7c.h(j6c.X5, null, etVar);
            view = etVar;
        }
        view.setLayoutParams(new on9(-1, -2));
        return new co9(view);
    }
}
