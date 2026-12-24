package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ft extends ai9 {
    public final Context c;
    public final gt d;

    public ft(gt gtVar, Context context) {
        this.d = gtVar;
        this.c = context;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        if (cj9Var.f == 0) {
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
        gt gtVar = this.d;
        if (i < gtVar.y || i >= gtVar.E) {
            if (i == gtVar.F) {
                return 1;
            }
            if (i != gtVar.G && i != gtVar.x) {
                return 0;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        int i2;
        boolean z;
        int i3;
        View view = cj9Var.a;
        gt gtVar = this.d;
        ArrayList arrayList = gtVar.h;
        if (d(i) == 0) {
            int i4 = i - gtVar.y;
            dt dtVar = (dt) view;
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i4);
            boolean z2 = true;
            if (i4 != arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            dtVar.b(stickerSetCovered, z);
            w69 w69Var = dtVar.f;
            i3 = ((e) gtVar).currentAccount;
            boolean E0 = uz6.e0(i3).E0(stickerSetCovered.set.id, true);
            dtVar.a(E0, false, false);
            kp6 kp6Var = gtVar.a;
            if (E0) {
                kp6Var.l(stickerSetCovered.set.id);
                if (w69Var != null) {
                    w69Var.a(false, false);
                }
            } else {
                if (kp6Var.h(stickerSetCovered.set.id) < 0) {
                    z2 = false;
                }
                if (w69Var != null) {
                    w69Var.a(z2, false);
                }
            }
            dtVar.setOnCheckedChangeListener(new o(this, stickerSetCovered, (byte) 13));
        } else if (d(i) == 2) {
            wxb wxbVar = (wxb) view;
            if (i == gtVar.x) {
                wxbVar.setTopPadding(17);
                wxbVar.setBottomPadding(10);
                if (gtVar.I == 5) {
                    i2 = 2131754120;
                } else {
                    i2 = 2131754109;
                }
                wxbVar.setText(wi6.M0(i2, null));
                return;
            }
            wxbVar.setTopPadding(10);
            wxbVar.setBottomPadding(17);
            wxbVar.setText(null);
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    view = new wxb(context);
                }
            } else {
                view = new bi6(context);
            }
        } else {
            dt dtVar = new dt(context, true);
            r1c.h(p0c.X5, null, dtVar);
            view = dtVar;
        }
        view.setLayoutParams(new oi9(-1, -2));
        return new cj9(view);
    }
}
