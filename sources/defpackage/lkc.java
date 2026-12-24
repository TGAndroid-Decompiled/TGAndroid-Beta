package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class lkc extends to9 {
    public final mkc c;

    public lkc(mkc mkcVar) {
        this.c = mkcVar;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        mkc mkcVar = this.c;
        if (mkcVar.r0) {
            return 0;
        }
        return mkcVar.q0;
    }

    @Override
    public final int d(int i) {
        mkc mkcVar = this.c;
        if (i != mkcVar.n0 && i != mkcVar.k0) {
            if (i >= mkcVar.l0 && i < mkcVar.m0) {
                return 2;
            }
            if (i >= mkcVar.o0 && i < mkcVar.p0) {
                return 3;
            }
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        int i2;
        boolean z2;
        View view = vp9Var.a;
        mkc mkcVar = this.c;
        qkc qkcVar = mkcVar.z0;
        if (d(i) == 1) {
            vh5 vh5Var = (vh5) view;
            if (i == mkcVar.k0) {
                vh5Var.setText(xo6.M0(2131743442, null));
            }
            if (i == mkcVar.n0) {
                vh5Var.setText(xo6.M0(2131745315, null));
            }
        }
        if (d(i) == 2) {
            zic zicVar = (zic) view;
            zicVar.setTopic((TLRPC.TL_forumTopic) mkcVar.i0.get(i - mkcVar.l0));
            if (i != mkcVar.m0 - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            zicVar.d = z2;
        }
        if (d(i) == 3) {
            fi7 fi7Var = (fi7) mkcVar.j0.get(i - mkcVar.o0);
            nkc nkcVar = (nkc) view;
            if (i != mkcVar.p0 - 1) {
                z = true;
            } else {
                z = false;
            }
            nkcVar.d5 = z;
            i2 = ((e) qkcVar).currentAccount;
            long i22 = fi7.i2(i2, fi7Var.k, true, false);
            if (i22 == 0) {
                i22 = 1;
            }
            TLRPC.TL_forumTopic g = qkcVar.s.g(qkcVar.a, i22);
            if (g == null) {
                tk4.b("cant find topic " + i22);
                return;
            }
            nkcVar.d0(g, fi7.E0(fi7Var.k), fi7Var, false, false);
            nkcVar.setTopicIcon(g);
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        qkc qkcVar = this.c.z0;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ?? nkcVar = new nkc(qkcVar, viewGroup.getContext(), true);
                    z = ((e) qkcVar).inPreviewMode;
                    nkcVar.n0 = z;
                    frameLayout = nkcVar;
                } else {
                    jr4.h("unsupported view type");
                    return null;
                }
            } else {
                frameLayout = new zic(viewGroup.getContext());
            }
        } else {
            frameLayout = new vh5(viewGroup.getContext(), null);
        }
        frameLayout.setLayoutParams(new hp9(-1, -2));
        return new vp9(frameLayout);
    }
}
