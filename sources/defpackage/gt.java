package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class gt extends t99 {
    public final Context c;
    public final ht d;

    public gt(ht htVar, Context context) {
        this.d = htVar;
        this.c = context;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        if (xa9Var.f == 0) {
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
        ht htVar = this.d;
        if (i < htVar.y || i >= htVar.E) {
            if (i == htVar.F) {
                return 1;
            }
            if (i != htVar.G && i != htVar.x) {
                return 0;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        int i2;
        boolean z;
        int i3;
        View view = xa9Var.a;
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
            jy8 jy8Var = etVar.f;
            i3 = ((e) htVar).currentAccount;
            boolean D0 = iu6.d0(i3).D0(stickerSetCovered.set.id, true);
            etVar.a(D0, false, false);
            zj6 zj6Var = htVar.a;
            if (D0) {
                zj6Var.l(stickerSetCovered.set.id);
                if (jy8Var != null) {
                    jy8Var.a(false, false);
                }
            } else {
                if (zj6Var.h(stickerSetCovered.set.id) < 0) {
                    z2 = false;
                }
                if (jy8Var != null) {
                    jy8Var.a(z2, false);
                }
            }
            etVar.setOnCheckedChangeListener(new o(this, stickerSetCovered, (byte) 13));
        } else if (d(i) == 2) {
            job jobVar = (job) view;
            if (i == htVar.x) {
                jobVar.setTopPadding(17);
                jobVar.setBottomPadding(10);
                if (htVar.I == 5) {
                    i2 = 2131754096;
                } else {
                    i2 = 2131754085;
                }
                jobVar.setText(nd6.M0(i2, null));
                return;
            }
            jobVar.setTopPadding(10);
            jobVar.setBottomPadding(17);
            jobVar.setText(null);
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    view = new job(context);
                }
            } else {
                view = new tc6(context);
            }
        } else {
            et etVar = new et(context, true);
            asb.h(brb.d6, null, etVar);
            view = etVar;
        }
        view.setLayoutParams(new ja9(-1, -2));
        return new xa9(view);
    }
}
