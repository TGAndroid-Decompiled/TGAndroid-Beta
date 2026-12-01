package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class eg9 extends FrameLayout implements ssb {
    public int a;
    public TLRPC.TL_channels_sponsoredMessageReportResultChooseOption b;
    public TLRPC.TL_reportResultChooseOption c;
    public TLRPC.TL_reportResultAddComment d;
    public final FrameLayout e;
    public final qec f;
    public final uo0 h;
    public dg9 n;
    public FrameLayout r;
    public o51 s;
    public final fg9 w;

    public eg9(fg9 fg9Var, Context context) {
        super(context);
        this.w = fg9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, gl.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, rxe.e(-1, -1, 119));
        int i = fg9.r1;
        uo0 uo0Var = new uo0(context, fg9Var.H0);
        TextView textView = (TextView) uo0Var.b;
        this.h = uo0Var;
        uo0Var.e = new bg9(this, (byte) 0);
        if (fg9Var.k1) {
            textView.setText(ue6.M0(2131745953, null));
        } else if (fg9Var.l1) {
            textView.setText(ue6.M0(2131745914, null));
        } else {
            textView.setText(ue6.M0(2131745962, null));
        }
        ((qd0) uo0Var.d).a(zsb.v0(zsb.G6, fg9Var.H0));
        xtb.h(zsb.h5, fg9Var.H0, uo0Var);
        addView(uo0Var, rxe.e(-1, -2, 55));
        qec qecVar = new qec(context, fg9Var.a, 0, true, new ym8(this, (byte) 8), new cg9(this, (byte) 0), null, fg9Var.H0);
        this.f = qecVar;
        qecVar.setClipToPadding(false);
        qecVar.f3.j1(true);
        qecVar.setOnScrollListener(new st7(this, (byte) 11));
        frameLayout.addView(qecVar, rxe.c(-1.0f, -1));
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
        qec qecVar = this.f;
        if (qecVar != null) {
            qecVar.g3.O(true);
        }
    }

    public final void b(TLRPC.TL_reportResultAddComment tL_reportResultAddComment) {
        this.b = null;
        this.c = null;
        this.d = tL_reportResultAddComment;
        this.f.g3.O(false);
        if (this.n != null) {
            gl.e3(new bg9(this, (byte) 1), 120L);
        }
    }

    @Override
    public final void updateColors() {
        qd0 qd0Var;
        try {
            uo0 uo0Var = this.h;
            if (uo0Var != null && (qd0Var = (qd0) uo0Var.d) != null) {
                int i = zsb.G6;
                fg9 fg9Var = this.w;
                int i2 = fg9.r1;
                qd0Var.a(zsb.v0(i, fg9Var.H0));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
