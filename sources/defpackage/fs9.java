package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class fs9 extends FrameLayout implements w6c {
    public int a;
    public TLRPC.TL_channels_sponsoredMessageReportResultChooseOption b;
    public TLRPC.TL_reportResultChooseOption c;
    public TLRPC.TL_reportResultAddComment d;
    public final FrameLayout e;
    public final ptc f;
    public final hr0 h;
    public es9 n;
    public FrameLayout r;
    public d81 s;
    public final gs9 w;

    public fs9(gs9 gs9Var, Context context) {
        super(context);
        this.w = gs9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, cn.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, eff.e(-1, -1, 119));
        int i = gs9.u1;
        hr0 hr0Var = new hr0(context, gs9Var.K0);
        TextView textView = (TextView) hr0Var.b;
        this.h = hr0Var;
        hr0Var.e = new ds9(this, (byte) 0);
        if (gs9Var.n1) {
            textView.setText(uo6.M0(2131745796, null));
        } else if (gs9Var.o1) {
            textView.setText(uo6.M0(2131745757, null));
        } else {
            textView.setText(uo6.M0(2131745805, null));
        }
        ((ag0) hr0Var.d).a(d7c.u0(d7c.A6, gs9Var.K0));
        f8c.h(d7c.b5, gs9Var.K0, hr0Var);
        addView(hr0Var, eff.e(-1, -2, 55));
        ptc ptcVar = new ptc(context, gs9Var.a, 0, true, new my8(this, (byte) 9), new zj9(this, (byte) 3), null, gs9Var.K0);
        this.f = ptcVar;
        ptcVar.setClipToPadding(false);
        ptcVar.i3.j1(true);
        ptcVar.setOnScrollListener(new wj7(this, (byte) 14));
        frameLayout.addView(ptcVar, eff.c(-1.0f, -1));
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
        ptc ptcVar = this.f;
        if (ptcVar != null) {
            ptcVar.j3.O(true);
        }
    }

    public final void b(TLRPC.TL_reportResultAddComment tL_reportResultAddComment) {
        this.b = null;
        this.c = null;
        this.d = tL_reportResultAddComment;
        this.f.j3.O(false);
        if (this.n != null) {
            cn.h3(new ds9(this, (byte) 1), 120L);
        }
    }

    @Override
    public final void updateColors() {
        ag0 ag0Var;
        try {
            hr0 hr0Var = this.h;
            if (hr0Var != null && (ag0Var = (ag0) hr0Var.d) != null) {
                int i = d7c.A6;
                gs9 gs9Var = this.w;
                int i2 = gs9.u1;
                ag0Var.a(d7c.u0(i, gs9Var.K0));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
