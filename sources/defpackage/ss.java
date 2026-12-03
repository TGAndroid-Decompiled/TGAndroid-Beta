package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ss extends kc9 {
    public final Context c;
    public final ts d;

    public ss(ts tsVar, Context context) {
        this.d = tsVar;
        this.c = context;
    }

    @Override
    public final boolean D(od9 od9Var) {
        if (od9Var.f == 0) {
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
        ts tsVar = this.d;
        if (i < tsVar.y || i >= tsVar.E) {
            if (i == tsVar.F) {
                return 1;
            }
            if (i != tsVar.G && i != tsVar.x) {
                return 0;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(od9 od9Var, int i) {
        int i2;
        boolean z;
        int i3;
        View view = od9Var.a;
        ts tsVar = this.d;
        ArrayList arrayList = tsVar.h;
        if (d(i) == 0) {
            int i4 = i - tsVar.y;
            qs qsVar = (qs) view;
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i4);
            boolean z2 = true;
            if (i4 != arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            qsVar.b(stickerSetCovered, z);
            d19 d19Var = qsVar.f;
            i3 = ((e) tsVar).currentAccount;
            boolean D0 = gw6.d0(i3).D0(stickerSetCovered.set.id, true);
            qsVar.a(D0, false, false);
            zl6 zl6Var = tsVar.a;
            if (D0) {
                zl6Var.l(stickerSetCovered.set.id);
                if (d19Var != null) {
                    d19Var.a(false, false);
                }
            } else {
                if (zl6Var.h(stickerSetCovered.set.id) < 0) {
                    z2 = false;
                }
                if (d19Var != null) {
                    d19Var.a(z2, false);
                }
            }
            qsVar.setOnCheckedChangeListener(new o(this, stickerSetCovered, (byte) 13));
        } else if (d(i) == 2) {
            frb frbVar = (frb) view;
            if (i == tsVar.x) {
                frbVar.setTopPadding(17);
                frbVar.setBottomPadding(10);
                if (tsVar.I == 5) {
                    i2 = 2131754120;
                } else {
                    i2 = 2131754109;
                }
                frbVar.setText(of6.M0(i2, null));
                return;
            }
            frbVar.setTopPadding(10);
            frbVar.setBottomPadding(17);
            frbVar.setText(null);
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    view = new frb(context);
                }
            } else {
                view = new te6(context);
            }
        } else {
            qs qsVar = new qs(context, true);
            uub.h(wtb.d6, null, qsVar);
            view = qsVar;
        }
        view.setLayoutParams(new ad9(-1, -2));
        return new od9(view);
    }
}
