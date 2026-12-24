package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ft9 extends FrameLayout implements e8c {
    public int a;
    public TLRPC.TL_channels_sponsoredMessageReportResultChooseOption b;
    public TLRPC.TL_reportResultChooseOption c;
    public TLRPC.TL_reportResultAddComment d;
    public final FrameLayout e;
    public final yuc f;
    public final ir0 h;
    public et9 n;
    public FrameLayout r;
    public f81 s;
    public final gt9 w;

    public ft9(gt9 gt9Var, Context context) {
        super(context);
        this.w = gt9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, cn.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, mgf.e(-1, -1, 119));
        int i = gt9.u1;
        ir0 ir0Var = new ir0(context, gt9Var.K0);
        TextView textView = (TextView) ir0Var.b;
        this.h = ir0Var;
        ir0Var.e = new dt9(this, (byte) 0);
        if (gt9Var.n1) {
            textView.setText(xo6.M0(2131745793, null));
        } else if (gt9Var.o1) {
            textView.setText(xo6.M0(2131745754, null));
        } else {
            textView.setText(xo6.M0(2131745802, null));
        }
        ((ag0) ir0Var.d).a(l8c.u0(l8c.A6, gt9Var.K0));
        n9c.h(l8c.b5, gt9Var.K0, ir0Var);
        addView(ir0Var, mgf.e(-1, -2, 55));
        yuc yucVar = new yuc(context, gt9Var.a, 0, true, new mz8(this, (byte) 9), new jk9(this, (byte) 4), null, gt9Var.K0);
        this.f = yucVar;
        yucVar.setClipToPadding(false);
        yucVar.i3.j1(true);
        yucVar.setOnScrollListener(new lk7(this, (byte) 14));
        frameLayout.addView(yucVar, mgf.c(-1.0f, -1));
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
        yuc yucVar = this.f;
        if (yucVar != null) {
            yucVar.j3.O(true);
        }
    }

    public final void b(TLRPC.TL_reportResultAddComment tL_reportResultAddComment) {
        this.b = null;
        this.c = null;
        this.d = tL_reportResultAddComment;
        this.f.j3.O(false);
        if (this.n != null) {
            cn.h3(new dt9(this, (byte) 1), 120L);
        }
    }

    @Override
    public final void updateColors() {
        ag0 ag0Var;
        try {
            ir0 ir0Var = this.h;
            if (ir0Var != null && (ag0Var = (ag0) ir0Var.d) != null) {
                int i = l8c.A6;
                gt9 gt9Var = this.w;
                int i2 = gt9.u1;
                ag0Var.a(l8c.u0(i, gt9Var.K0));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
