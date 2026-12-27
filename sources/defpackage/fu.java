package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class fu extends no9 {
    public final Context c;
    public final gu d;

    public fu(gu guVar, Context context) {
        this.d = guVar;
        this.c = context;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        if (pp9Var.f == 0) {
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
        gu guVar = this.d;
        if (i < guVar.y || i >= guVar.H) {
            if (i == guVar.I) {
                return 1;
            }
            if (i != guVar.J && i != guVar.x) {
                return 0;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        int i2;
        boolean z;
        int i3;
        View view = pp9Var.a;
        gu guVar = this.d;
        ArrayList arrayList = guVar.h;
        if (d(i) == 0) {
            int i4 = i - guVar.y;
            du duVar = (du) view;
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i4);
            boolean z2 = true;
            if (i4 != arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            duVar.b(stickerSetCovered, z);
            id9 id9Var = duVar.f;
            i3 = ((e) guVar).currentAccount;
            boolean E0 = q57.e0(i3).E0(stickerSetCovered.set.id, true);
            duVar.a(E0, false, false);
            fv6 fv6Var = guVar.a;
            if (E0) {
                fv6Var.l(stickerSetCovered.set.id);
                if (id9Var != null) {
                    id9Var.a(false, false);
                }
            } else {
                if (fv6Var.h(stickerSetCovered.set.id) < 0) {
                    z2 = false;
                }
                if (id9Var != null) {
                    id9Var.a(z2, false);
                }
            }
            duVar.setOnCheckedChangeListener(new n(this, stickerSetCovered, (byte) 13));
        } else if (d(i) == 2) {
            xod xodVar = (xod) view;
            if (i == guVar.x) {
                xodVar.setTopPadding(17);
                xodVar.setBottomPadding(10);
                if (guVar.L == 5) {
                    i2 = 2131754088;
                } else {
                    i2 = 2131754077;
                }
                xodVar.setText(qo6.M0(i2, null));
                return;
            }
            xodVar.setTopPadding(10);
            xodVar.setBottomPadding(17);
            xodVar.setText(null);
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    view = new xod(context);
                }
            } else {
                view = new vn6(context);
            }
        } else {
            du duVar = new du(context, true);
            qsd.h(ord.X5, null, duVar);
            view = duVar;
        }
        view.setLayoutParams(new bp9(-1, -2));
        return new pp9(view);
    }
}
