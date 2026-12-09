package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class sj9 extends FrameLayout implements fwb {
    public int a;
    public TLRPC.TL_channels_sponsoredMessageReportResultChooseOption b;
    public TLRPC.TL_reportResultChooseOption c;
    public TLRPC.TL_reportResultAddComment d;
    public final FrameLayout e;
    public final gic f;
    public final rp0 h;
    public rj9 n;
    public FrameLayout r;
    public l61 s;
    public final tj9 w;

    public sj9(tj9 tj9Var, Context context) {
        super(context);
        this.w = tj9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, bm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, k1f.e(-1, -1, 119));
        int i = tj9.r1;
        rp0 rp0Var = new rp0(context, tj9Var.H0);
        TextView textView = (TextView) rp0Var.b;
        this.h = rp0Var;
        rp0Var.e = new pj9(this, (byte) 0);
        if (tj9Var.k1) {
            textView.setText(kh6.M0(2131745898, null));
        } else if (tj9Var.l1) {
            textView.setText(kh6.M0(2131745859, null));
        } else {
            textView.setText(kh6.M0(2131745907, null));
        }
        ((oe0) rp0Var.d).a(nwb.w0(nwb.G6, tj9Var.H0));
        lxb.h(nwb.h5, tj9Var.H0, rp0Var);
        addView(rp0Var, k1f.e(-1, -2, 55));
        gic gicVar = new gic(context, tj9Var.a, 0, true, new mq8(this, (byte) 9), new qj9(this, (byte) 0), null, tj9Var.H0);
        this.f = gicVar;
        gicVar.setClipToPadding(false);
        gicVar.g3.j1(true);
        gicVar.setOnScrollListener(new no7(this, (byte) 13));
        frameLayout.addView(gicVar, k1f.c(-1.0f, -1));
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
        gic gicVar = this.f;
        if (gicVar != null) {
            gicVar.h3.O(true);
        }
    }

    public final void b(TLRPC.TL_reportResultAddComment tL_reportResultAddComment) {
        this.b = null;
        this.c = null;
        this.d = tL_reportResultAddComment;
        this.f.h3.O(false);
        if (this.n != null) {
            bm.g3(new pj9(this, (byte) 1), 120L);
        }
    }

    @Override
    public final void updateColors() {
        oe0 oe0Var;
        try {
            rp0 rp0Var = this.h;
            if (rp0Var != null && (oe0Var = (oe0) rp0Var.d) != null) {
                int i = nwb.G6;
                tj9 tj9Var = this.w;
                int i2 = tj9.r1;
                oe0Var.a(nwb.w0(i, tj9Var.H0));
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
