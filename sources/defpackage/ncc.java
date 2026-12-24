package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ncc extends ai9 {
    public final occ c;

    public ncc(occ occVar) {
        this.c = occVar;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        occ occVar = this.c;
        if (occVar.o0) {
            return 0;
        }
        return occVar.n0;
    }

    @Override
    public final int d(int i) {
        occ occVar = this.c;
        if (i != occVar.k0 && i != occVar.h0) {
            if (i >= occVar.i0 && i < occVar.j0) {
                return 2;
            }
            if (i >= occVar.l0 && i < occVar.m0) {
                return 3;
            }
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        boolean z;
        int i2;
        boolean z2;
        View view = cj9Var.a;
        occ occVar = this.c;
        scc sccVar = occVar.w0;
        if (d(i) == 1) {
            ec5 ec5Var = (ec5) view;
            if (i == occVar.h0) {
                ec5Var.setText(wi6.M0(2131743473, null));
            }
            if (i == occVar.k0) {
                ec5Var.setText(wi6.M0(2131745346, null));
            }
        }
        if (d(i) == 2) {
            bbc bbcVar = (bbc) view;
            bbcVar.setTopic((TLRPC.TL_forumTopic) occVar.f0.get(i - occVar.i0));
            if (i != occVar.j0 - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            bbcVar.d = z2;
        }
        if (d(i) == 3) {
            fc7 fc7Var = (fc7) occVar.g0.get(i - occVar.l0);
            pcc pccVar = (pcc) view;
            if (i != occVar.m0 - 1) {
                z = true;
            } else {
                z = false;
            }
            pccVar.a5 = z;
            i2 = ((e) sccVar).currentAccount;
            long f2 = fc7.f2(i2, fc7Var.k, true, false);
            if (f2 == 0) {
                f2 = 1;
            }
            TLRPC.TL_forumTopic g = sccVar.s.g(sccVar.a, f2);
            if (g == null) {
                zf4.b("cant find topic " + f2);
                return;
            }
            pccVar.e0(g, fc7.E0(fc7Var.k), fc7Var, false, false);
            pccVar.setTopicIcon(g);
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        scc sccVar = this.c.w0;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ?? pccVar = new pcc(sccVar, viewGroup.getContext(), true);
                    z = ((e) sccVar).inPreviewMode;
                    pccVar.k0 = z;
                    frameLayout = pccVar;
                } else {
                    nm4.j("unsupported view type");
                    return null;
                }
            } else {
                frameLayout = new bbc(viewGroup.getContext());
            }
        } else {
            frameLayout = new ec5(viewGroup.getContext(), null);
        }
        frameLayout.setLayoutParams(new oi9(-1, -2));
        return new cj9(frameLayout);
    }
}
