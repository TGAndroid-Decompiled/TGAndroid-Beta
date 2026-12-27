package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class vl5 extends no9 {
    public wg2 c;
    public final int d;
    public ArrayList h;
    public kj5 n;
    public final pl5 r;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public boolean s = false;

    public vl5(wg2 wg2Var, int i, pl5 pl5Var) {
        this.c = wg2Var;
        this.d = i;
        this.r = pl5Var;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        return false;
    }

    public final void E(ArrayList arrayList, kj5 kj5Var) {
        this.h = arrayList;
        this.n = kj5Var;
    }

    public final void F(gj5 gj5Var, boolean z) {
        this.s = z;
        for (int i = 0; i < gj5Var.getChildCount(); i++) {
            View childAt = gj5Var.getChildAt(i);
            if (childAt instanceof ul5) {
                ul5 ul5Var = (ul5) childAt;
                if (ul5Var.getVideoParticipant() != null) {
                    ul5Var.b(z);
                }
            }
        }
    }

    public final void G(oo9 oo9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.f;
        if (z) {
            ArrayList arrayList3 = new ArrayList(arrayList2);
            ArrayList arrayList4 = new ArrayList(arrayList);
            arrayList2.clear();
            wg2 wg2Var = this.c;
            if (!wg2Var.b.rtmp_stream) {
                arrayList2.addAll(wg2Var.g);
            }
            arrayList.clear();
            wg2 wg2Var2 = this.c;
            if (!wg2Var2.b.rtmp_stream) {
                arrayList.addAll(wg2Var2.f);
            }
            re8.a(new sl5(this, arrayList4, arrayList3), true).c(this);
            an.a4(oo9Var);
            return;
        }
        arrayList2.clear();
        wg2 wg2Var3 = this.c;
        if (!wg2Var3.b.rtmp_stream) {
            arrayList2.addAll(wg2Var3.g);
        }
        arrayList.clear();
        wg2 wg2Var4 = this.c;
        if (!wg2Var4.b.rtmp_stream) {
            arrayList.addAll(wg2Var4.f);
        }
        f();
    }

    @Override
    public final int b() {
        return this.f.size() + this.e.size();
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        xg2 xg2Var;
        ul5 ul5Var = (ul5) pp9Var.a;
        xg2 xg2Var2 = ul5Var.f;
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            xg2Var = (xg2) arrayList.get(i);
            groupCallParticipant = ((xg2) arrayList.get(i)).a;
        } else {
            int size = i - arrayList.size();
            ArrayList arrayList2 = this.f;
            if (size < arrayList2.size()) {
                groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList2.get(i - arrayList.size());
                xg2Var = null;
            } else {
                return;
            }
        }
        ul5Var.e(xg2Var, groupCallParticipant);
        if (xg2Var2 != null && !xg2Var2.equals(xg2Var) && ul5Var.O && ul5Var.getRenderer() != null) {
            ul5Var.b(false);
            if (xg2Var != null) {
                ul5Var.b(true);
            }
        } else if (ul5Var.O) {
            if (ul5Var.getRenderer() == null && xg2Var != null && this.s) {
                ul5Var.b(true);
            } else if (ul5Var.getRenderer() != null && xg2Var == null) {
                ul5Var.b(false);
            }
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        return new pp9(new ul5(this, viewGroup.getContext()));
    }
}
