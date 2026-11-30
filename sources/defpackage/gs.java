package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class gs extends qa9 {
    public final Context c;
    public final hs d;

    public gs(hs hsVar, Context context) {
        this.d = hsVar;
        this.c = context;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        if (ub9Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.H;
    }

    @Override
    public final int d(int i) {
        hs hsVar = this.d;
        if (i < hsVar.y || i >= hsVar.E) {
            if (i == hsVar.F) {
                return 1;
            }
            if (i != hsVar.G && i != hsVar.x) {
                return 0;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        int i2;
        boolean z;
        int i3;
        View view = ub9Var.a;
        hs hsVar = this.d;
        ArrayList arrayList = hsVar.h;
        if (d(i) == 0) {
            int i4 = i - hsVar.y;
            es esVar = (es) view;
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i4);
            boolean z2 = true;
            if (i4 != arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            esVar.b(stickerSetCovered, z);
            jz8 jz8Var = esVar.f;
            i3 = ((e) hsVar).currentAccount;
            boolean D0 = qu6.d0(i3).D0(stickerSetCovered.set.id, true);
            esVar.a(D0, false, false);
            ik6 ik6Var = hsVar.a;
            if (D0) {
                ik6Var.l(stickerSetCovered.set.id);
                if (jz8Var != null) {
                    jz8Var.a(false, false);
                }
            } else {
                if (ik6Var.h(stickerSetCovered.set.id) < 0) {
                    z2 = false;
                }
                if (jz8Var != null) {
                    jz8Var.a(z2, false);
                }
            }
            esVar.setOnCheckedChangeListener(new o(this, stickerSetCovered, (byte) 13));
        } else if (d(i) == 2) {
            fpb fpbVar = (fpb) view;
            if (i == hsVar.x) {
                fpbVar.setTopPadding(17);
                fpbVar.setBottomPadding(10);
                if (hsVar.I == 5) {
                    i2 = 2131754120;
                } else {
                    i2 = 2131754109;
                }
                fpbVar.setText(xd6.M0(i2, null));
                return;
            }
            fpbVar.setTopPadding(10);
            fpbVar.setBottomPadding(17);
            fpbVar.setText(null);
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    view = new fpb(context);
                }
            } else {
                view = new cd6(context);
            }
        } else {
            es esVar = new es(context, true);
            vsb.h(xrb.d6, null, esVar);
            view = esVar;
        }
        view.setLayoutParams(new gb9(-1, -2));
        return new ub9(view);
    }
}
