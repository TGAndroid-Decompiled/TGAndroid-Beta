package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class et extends gf9 {
    public final Context c;
    public final ft d;

    public et(ft ftVar, Context context) {
        this.d = ftVar;
        this.c = context;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        if (ig9Var.f == 0) {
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
        ft ftVar = this.d;
        if (i < ftVar.y || i >= ftVar.E) {
            if (i == ftVar.F) {
                return 1;
            }
            if (i != ftVar.G && i != ftVar.x) {
                return 0;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        int i2;
        boolean z;
        int i3;
        View view = ig9Var.a;
        ft ftVar = this.d;
        ArrayList arrayList = ftVar.h;
        if (d(i) == 0) {
            int i4 = i - ftVar.y;
            ct ctVar = (ct) view;
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i4);
            boolean z2 = true;
            if (i4 != arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            ctVar.b(stickerSetCovered, z);
            f49 f49Var = ctVar.f;
            i3 = ((e) ftVar).currentAccount;
            boolean D0 = dy6.d0(i3).D0(stickerSetCovered.set.id, true);
            ctVar.a(D0, false, false);
            wn6 wn6Var = ftVar.a;
            if (D0) {
                wn6Var.l(stickerSetCovered.set.id);
                if (f49Var != null) {
                    f49Var.a(false, false);
                }
            } else {
                if (wn6Var.h(stickerSetCovered.set.id) < 0) {
                    z2 = false;
                }
                if (f49Var != null) {
                    f49Var.a(z2, false);
                }
            }
            ctVar.setOnCheckedChangeListener(new o(this, stickerSetCovered, (byte) 13));
        } else if (d(i) == 2) {
            wtb wtbVar = (wtb) view;
            if (i == ftVar.x) {
                wtbVar.setTopPadding(17);
                wtbVar.setBottomPadding(10);
                if (ftVar.I == 5) {
                    i2 = 2131754120;
                } else {
                    i2 = 2131754109;
                }
                wtbVar.setText(kh6.M0(i2, null));
                return;
            }
            wtbVar.setTopPadding(10);
            wtbVar.setBottomPadding(17);
            wtbVar.setText(null);
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    view = new wtb(context);
                }
            } else {
                view = new pg6(context);
            }
        } else {
            ct ctVar = new ct(context, true);
            lxb.h(nwb.d6, null, ctVar);
            view = ctVar;
        }
        view.setLayoutParams(new uf9(-1, -2));
        return new ig9(view);
    }
}
