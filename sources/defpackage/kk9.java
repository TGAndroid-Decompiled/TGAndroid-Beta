package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class kk9 extends FrameLayout implements oxb {
    public int a;
    public TLRPC.TL_channels_sponsoredMessageReportResultChooseOption b;
    public TLRPC.TL_reportResultChooseOption c;
    public TLRPC.TL_reportResultAddComment d;
    public final FrameLayout e;
    public final pjc f;
    public final sp0 h;
    public jk9 n;
    public FrameLayout r;
    public o61 s;
    public final lk9 w;

    public kk9(lk9 lk9Var, Context context) {
        super(context);
        this.w = lk9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, bm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, x2f.e(-1, -1, 119));
        int i = lk9.r1;
        sp0 sp0Var = new sp0(context, lk9Var.H0);
        TextView textView = (TextView) sp0Var.b;
        this.h = sp0Var;
        sp0Var.e = new ik9(this, (byte) 0);
        if (lk9Var.k1) {
            textView.setText(fi6.M0(2131745874, null));
        } else if (lk9Var.l1) {
            textView.setText(fi6.M0(2131745835, null));
        } else {
            textView.setText(fi6.M0(2131745883, null));
        }
        ((pe0) sp0Var.d).a(vxb.u0(vxb.A6, lk9Var.H0));
        xyb.h(vxb.b5, lk9Var.H0, sp0Var);
        addView(sp0Var, x2f.e(-1, -2, 55));
        pjc pjcVar = new pjc(context, lk9Var.a, 0, true, new cr8(this, (byte) 9), new u78(this, (byte) 29), null, lk9Var.H0);
        this.f = pjcVar;
        pjcVar.setClipToPadding(false);
        pjcVar.g3.j1(true);
        pjcVar.setOnScrollListener(new wo7(this, (byte) 13));
        frameLayout.addView(pjcVar, x2f.c(-1.0f, -1));
    }

    public final void a(int i) {
        boolean z;
        this.a = i;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        this.h.a(z);
        pjc pjcVar = this.f;
        if (pjcVar != null) {
            pjcVar.h3.O(true);
        }
    }

    public final void b(TLRPC.TL_reportResultAddComment tL_reportResultAddComment) {
        this.b = null;
        this.c = null;
        this.d = tL_reportResultAddComment;
        this.f.h3.O(false);
        if (this.n != null) {
            bm.g3(new ik9(this, (byte) 1), 120L);
        }
    }

    @Override
    public final void updateColors() {
        pe0 pe0Var;
        try {
            sp0 sp0Var = this.h;
            if (sp0Var != null && (pe0Var = (pe0) sp0Var.d) != null) {
                int i = vxb.A6;
                lk9 lk9Var = this.w;
                int i2 = lk9.r1;
                pe0Var.a(vxb.u0(i, lk9Var.H0));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
