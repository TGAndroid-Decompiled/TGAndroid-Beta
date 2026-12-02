package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class hg9 extends FrameLayout implements xsb {
    public int a;
    public TLRPC.TL_channels_sponsoredMessageReportResultChooseOption b;
    public TLRPC.TL_reportResultChooseOption c;
    public TLRPC.TL_reportResultAddComment d;
    public final FrameLayout e;
    public final vec f;
    public final uo0 h;
    public gg9 n;
    public FrameLayout r;
    public o51 s;
    public final ig9 w;

    public hg9(ig9 ig9Var, Context context) {
        super(context);
        this.w = ig9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, gl.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, vxe.e(-1, -1, 119));
        int i = ig9.r1;
        uo0 uo0Var = new uo0(context, ig9Var.H0);
        TextView textView = (TextView) uo0Var.b;
        this.h = uo0Var;
        uo0Var.e = new fg9(this, (byte) 0);
        if (ig9Var.k1) {
            textView.setText(ue6.M0(2131745948, null));
        } else if (ig9Var.l1) {
            textView.setText(ue6.M0(2131745909, null));
        } else {
            textView.setText(ue6.M0(2131745957, null));
        }
        ((qd0) uo0Var.d).a(etb.v0(etb.G6, ig9Var.H0));
        cub.h(etb.h5, ig9Var.H0, uo0Var);
        addView(uo0Var, vxe.e(-1, -2, 55));
        vec vecVar = new vec(context, ig9Var.a, 0, true, new cn8(this, (byte) 8), new s38(this, (byte) 29), null, ig9Var.H0);
        this.f = vecVar;
        vecVar.setClipToPadding(false);
        vecVar.f3.j1(true);
        vecVar.setOnScrollListener(new wt7(this, (byte) 11));
        frameLayout.addView(vecVar, vxe.c(-1.0f, -1));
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
        vec vecVar = this.f;
        if (vecVar != null) {
            vecVar.g3.O(true);
        }
    }

    public final void b(TLRPC.TL_reportResultAddComment tL_reportResultAddComment) {
        this.b = null;
        this.c = null;
        this.d = tL_reportResultAddComment;
        this.f.g3.O(false);
        if (this.n != null) {
            gl.e3(new fg9(this, (byte) 1), 120L);
        }
    }

    @Override
    public final void updateColors() {
        qd0 qd0Var;
        try {
            uo0 uo0Var = this.h;
            if (uo0Var != null && (qd0Var = (qd0) uo0Var.d) != null) {
                int i = etb.G6;
                ig9 ig9Var = this.w;
                int i2 = ig9.r1;
                qd0Var.a(etb.v0(i, ig9Var.H0));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
