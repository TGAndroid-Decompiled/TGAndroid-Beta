package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ge9 extends FrameLayout implements tqb {
    public int a;
    public TLRPC.TL_channels_sponsoredMessageReportResultChooseOption b;
    public TLRPC.TL_reportResultChooseOption c;
    public TLRPC.TL_reportResultAddComment d;
    public final FrameLayout e;
    public final scc f;
    public final jp0 h;
    public fe9 n;
    public FrameLayout r;
    public c61 s;
    public final he9 w;

    public ge9(he9 he9Var, Context context) {
        super(context);
        this.w = he9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, hm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, dve.e(-1, -1, 119));
        int i = he9.v1;
        jp0 jp0Var = new jp0(context, he9Var.J0);
        TextView textView = (TextView) jp0Var.b;
        this.h = jp0Var;
        jp0Var.e = new ee9(this, (byte) 0);
        if (he9Var.o1) {
            textView.setText(nd6.M0(2131745929, null));
        } else if (he9Var.p1) {
            textView.setText(nd6.M0(2131745890, null));
        } else {
            textView.setText(nd6.M0(2131745938, null));
        }
        ((ge0) jp0Var.d).a(brb.v0(brb.G6, he9Var.J0));
        asb.h(brb.h5, he9Var.J0, jp0Var);
        addView(jp0Var, dve.e(-1, -2, 55));
        scc sccVar = new scc(context, he9Var.a, 0, true, new tl8(this, (byte) 7), new y89(this, (byte) 2), null, he9Var.J0);
        this.f = sccVar;
        sccVar.setClipToPadding(false);
        sccVar.f3.j1(true);
        sccVar.setOnScrollListener(new ur7(this, (byte) 11));
        frameLayout.addView(sccVar, dve.c(-1.0f, -1));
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
        scc sccVar = this.f;
        if (sccVar != null) {
            sccVar.g3.O(true);
        }
    }

    public final void b(TLRPC.TL_reportResultAddComment tL_reportResultAddComment) {
        this.b = null;
        this.c = null;
        this.d = tL_reportResultAddComment;
        this.f.g3.O(false);
        if (this.n != null) {
            hm.d3(new ee9(this, (byte) 1), 120L);
        }
    }

    @Override
    public final void updateColors() {
        ge0 ge0Var;
        try {
            jp0 jp0Var = this.h;
            if (jp0Var != null && (ge0Var = (ge0) jp0Var.d) != null) {
                int i = brb.G6;
                he9 he9Var = this.w;
                int i2 = he9.v1;
                ge0Var.a(brb.v0(i, he9Var.J0));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
