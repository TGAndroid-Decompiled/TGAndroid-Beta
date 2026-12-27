package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class p3e extends no9 {
    public final q3e c;

    public p3e(q3e q3eVar) {
        this.c = q3eVar;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        q3e q3eVar = this.c;
        if (q3eVar.r0) {
            return 0;
        }
        return q3eVar.q0;
    }

    @Override
    public final int d(int i) {
        q3e q3eVar = this.c;
        if (i != q3eVar.n0 && i != q3eVar.k0) {
            if (i >= q3eVar.l0 && i < q3eVar.m0) {
                return 2;
            }
            if (i >= q3eVar.o0 && i < q3eVar.p0) {
                return 3;
            }
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        boolean z;
        int i2;
        boolean z2;
        View view = pp9Var.a;
        q3e q3eVar = this.c;
        u3e u3eVar = q3eVar.z0;
        if (d(i) == 1) {
            mh5 mh5Var = (mh5) view;
            if (i == q3eVar.k0) {
                mh5Var.setText(qo6.M0(2131743445, null));
            }
            if (i == q3eVar.n0) {
                mh5Var.setText(qo6.M0(2131745318, null));
            }
        }
        if (d(i) == 2) {
            d2e d2eVar = (d2e) view;
            d2eVar.setTopic((TLRPC.TL_forumTopic) q3eVar.i0.get(i - q3eVar.l0));
            if (i != q3eVar.m0 - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            d2eVar.d = z2;
        }
        if (d(i) == 3) {
            vh7 vh7Var = (vh7) q3eVar.j0.get(i - q3eVar.o0);
            r3e r3eVar = (r3e) view;
            if (i != q3eVar.p0 - 1) {
                z = true;
            } else {
                z = false;
            }
            r3eVar.e5 = z;
            i2 = ((e) u3eVar).currentAccount;
            long i22 = vh7.i2(i2, vh7Var.k, true, false);
            if (i22 == 0) {
                i22 = 1;
            }
            TLRPC.TL_forumTopic g = u3eVar.s.g(u3eVar.a, i22);
            if (g == null) {
                mk4.b("cant find topic " + i22);
                return;
            }
            r3eVar.d0(g, vh7.E0(vh7Var.k), vh7Var, false, false);
            r3eVar.setTopicIcon(g);
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        u3e u3eVar = this.c.z0;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ?? r3eVar = new r3e(u3eVar, viewGroup.getContext(), true);
                    z = ((e) u3eVar).inPreviewMode;
                    r3eVar.n0 = z;
                    frameLayout = r3eVar;
                } else {
                    ar4.i("unsupported view type");
                    return null;
                }
            } else {
                frameLayout = new d2e(viewGroup.getContext());
            }
        } else {
            frameLayout = new mh5(viewGroup.getContext(), null);
        }
        frameLayout.setLayoutParams(new bp9(-1, -2));
        return new pp9(frameLayout);
    }
}
