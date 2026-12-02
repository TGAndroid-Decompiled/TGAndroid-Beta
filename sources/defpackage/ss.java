package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ss extends lc9 {
    public final Context c;
    public final ts d;

    public ss(ts tsVar, Context context) {
        this.d = tsVar;
        this.c = context;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f == 0) {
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
    public final void t(pd9 pd9Var, int i) {
        int i2;
        boolean z;
        int i3;
        View view = pd9Var.a;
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
            e19 e19Var = qsVar.f;
            i3 = ((e) tsVar).currentAccount;
            boolean D0 = hw6.d0(i3).D0(stickerSetCovered.set.id, true);
            qsVar.a(D0, false, false);
            am6 am6Var = tsVar.a;
            if (D0) {
                am6Var.l(stickerSetCovered.set.id);
                if (e19Var != null) {
                    e19Var.a(false, false);
                }
            } else {
                if (am6Var.h(stickerSetCovered.set.id) < 0) {
                    z2 = false;
                }
                if (e19Var != null) {
                    e19Var.a(z2, false);
                }
            }
            qsVar.setOnCheckedChangeListener(new o(this, stickerSetCovered, (byte) 13));
        } else if (d(i) == 2) {
            grb grbVar = (grb) view;
            if (i == tsVar.x) {
                grbVar.setTopPadding(17);
                grbVar.setBottomPadding(10);
                if (tsVar.I == 5) {
                    i2 = 2131754120;
                } else {
                    i2 = 2131754109;
                }
                grbVar.setText(pf6.M0(i2, null));
                return;
            }
            grbVar.setTopPadding(10);
            grbVar.setBottomPadding(17);
            grbVar.setText(null);
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    view = new grb(context);
                }
            } else {
                view = new ue6(context);
            }
        } else {
            qs qsVar = new qs(context, true);
            vub.h(xtb.d6, null, qsVar);
            view = qsVar;
        }
        view.setLayoutParams(new bd9(-1, -2));
        return new pd9(view);
    }
}
