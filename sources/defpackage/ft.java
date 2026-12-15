package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ft extends fg9 {
    public final Context c;
    public final gt d;

    public ft(gt gtVar, Context context) {
        this.d = gtVar;
        this.c = context;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        if (hh9Var.f == 0) {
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
    public final void t(hh9 hh9Var, int i) {
        int i2;
        boolean z;
        int i3;
        View view = hh9Var.a;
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
            c59 c59Var = dtVar.f;
            i3 = ((e) gtVar).currentAccount;
            boolean D0 = sy6.d0(i3).D0(stickerSetCovered.set.id, true);
            dtVar.a(D0, false, false);
            wo6 wo6Var = gtVar.a;
            if (D0) {
                wo6Var.l(stickerSetCovered.set.id);
                if (c59Var != null) {
                    c59Var.a(false, false);
                }
            } else {
                if (wo6Var.h(stickerSetCovered.set.id) < 0) {
                    z2 = false;
                }
                if (c59Var != null) {
                    c59Var.a(z2, false);
                }
            }
            dtVar.setOnCheckedChangeListener(new o(this, stickerSetCovered, (byte) 13));
        } else if (d(i) == 2) {
            qvb qvbVar = (qvb) view;
            if (i == gtVar.x) {
                qvbVar.setTopPadding(17);
                qvbVar.setBottomPadding(10);
                if (gtVar.I == 5) {
                    i2 = 2131754120;
                } else {
                    i2 = 2131754109;
                }
                qvbVar.setText(ki6.M0(i2, null));
                return;
            }
            qvbVar.setTopPadding(10);
            qvbVar.setBottomPadding(17);
            qvbVar.setText(null);
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    view = new qvb(context);
                }
            } else {
                view = new ph6(context);
            }
        } else {
            dt dtVar = new dt(context, true);
            izb.h(gyb.X5, null, dtVar);
            view = dtVar;
        }
        view.setLayoutParams(new tg9(-1, -2));
        return new hh9(view);
    }
}
