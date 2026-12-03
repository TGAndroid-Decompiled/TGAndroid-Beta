package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class l5c extends lc9 {
    public final n5c c;

    public l5c(n5c n5cVar) {
        this.c = n5cVar;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        n5c n5cVar = this.c;
        if (n5cVar.o0) {
            return 0;
        }
        return n5cVar.n0;
    }

    @Override
    public final int d(int i) {
        n5c n5cVar = this.c;
        if (i != n5cVar.k0 && i != n5cVar.h0) {
            if (i >= n5cVar.i0 && i < n5cVar.j0) {
                return 2;
            }
            if (i >= n5cVar.l0 && i < n5cVar.m0) {
                return 3;
            }
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        int i2;
        boolean z2;
        View view = pd9Var.a;
        n5c n5cVar = this.c;
        r5c r5cVar = n5cVar.w0;
        if (d(i) == 1) {
            i95 i95Var = (i95) view;
            if (i == n5cVar.h0) {
                i95Var.setText(qf6.M0(2131743635, null));
            }
            if (i == n5cVar.k0) {
                i95Var.setText(qf6.M0(2131745469, null));
            }
        }
        if (d(i) == 2) {
            z3c z3cVar = (z3c) view;
            z3cVar.setTopic((TLRPC.TL_forumTopic) n5cVar.f0.get(i - n5cVar.i0));
            if (i != n5cVar.j0 - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3cVar.d = z2;
        }
        if (d(i) == 3) {
            u87 u87Var = (u87) n5cVar.g0.get(i - n5cVar.l0);
            o5c o5cVar = (o5c) view;
            if (i != n5cVar.m0 - 1) {
                z = true;
            } else {
                z = false;
            }
            o5cVar.b5 = z;
            i2 = ((e) r5cVar).currentAccount;
            long c2 = u87.c2(i2, u87Var.k, true, false);
            if (c2 == 0) {
                c2 = 1;
            }
            TLRPC.TL_forumTopic f = r5cVar.s.f(r5cVar.a, c2);
            if (f == null) {
                ve4.b("cant find topic " + c2);
                return;
            }
            o5cVar.h0(f, u87.B0(u87Var.k), u87Var, false, false);
            o5cVar.setTopicIcon(f);
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        r5c r5cVar = this.c.w0;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ?? o5cVar = new o5c(r5cVar, viewGroup.getContext(), true);
                    z = ((e) r5cVar).inPreviewMode;
                    o5cVar.l0 = z;
                    frameLayout = o5cVar;
                } else {
                    el4.i("unsupported view type");
                    return null;
                }
            } else {
                frameLayout = new z3c(viewGroup.getContext());
            }
        } else {
            frameLayout = new i95(viewGroup.getContext(), null);
        }
        frameLayout.setLayoutParams(new bd9(-1, -2));
        return new pd9(frameLayout);
    }
}
