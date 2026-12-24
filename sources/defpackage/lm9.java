package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class lm9 extends FrameLayout implements h0c {
    public int a;
    public TLRPC.TL_channels_sponsoredMessageReportResultChooseOption b;
    public TLRPC.TL_reportResultChooseOption c;
    public TLRPC.TL_reportResultAddComment d;
    public final FrameLayout e;
    public final pmc f;
    public final qp0 h;
    public km9 n;
    public FrameLayout r;
    public l61 s;
    public final mm9 w;

    public lm9(mm9 mm9Var, Context context) {
        super(context);
        this.w = mm9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, bm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, o6f.e(-1, -1, 119));
        int i = mm9.r1;
        qp0 qp0Var = new qp0(context, mm9Var.H0);
        TextView textView = (TextView) qp0Var.b;
        this.h = qp0Var;
        qp0Var.e = new jm9(this, (byte) 0);
        if (mm9Var.k1) {
            textView.setText(wi6.M0(2131745824, null));
        } else if (mm9Var.l1) {
            textView.setText(wi6.M0(2131745785, null));
        } else {
            textView.setText(wi6.M0(2131745833, null));
        }
        ((pe0) qp0Var.d).a(p0c.u0(p0c.A6, mm9Var.H0));
        r1c.h(p0c.b5, mm9Var.H0, qp0Var);
        addView(qp0Var, o6f.e(-1, -2, 55));
        pmc pmcVar = new pmc(context, mm9Var.a, 0, true, new ys8(this, (byte) 9), new gh9(this, (byte) 2), null, mm9Var.H0);
        this.f = pmcVar;
        pmcVar.setClipToPadding(false);
        pmcVar.f3.j1(true);
        pmcVar.setOnScrollListener(new eq7(this, (byte) 13));
        frameLayout.addView(pmcVar, o6f.c(-1.0f, -1));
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
        pmc pmcVar = this.f;
        if (pmcVar != null) {
            pmcVar.g3.O(true);
        }
    }

    public final void b(TLRPC.TL_reportResultAddComment tL_reportResultAddComment) {
        this.b = null;
        this.c = null;
        this.d = tL_reportResultAddComment;
        this.f.g3.O(false);
        if (this.n != null) {
            bm.h3(new jm9(this, (byte) 1), 120L);
        }
    }

    @Override
    public final void updateColors() {
        pe0 pe0Var;
        try {
            qp0 qp0Var = this.h;
            if (qp0Var != null && (pe0Var = (pe0) qp0Var.d) != null) {
                int i = p0c.A6;
                mm9 mm9Var = this.w;
                int i2 = mm9.r1;
                pe0Var.a(p0c.u0(i, mm9Var.H0));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
