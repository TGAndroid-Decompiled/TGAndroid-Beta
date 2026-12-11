package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class jj9 extends FrameLayout implements bwb {
    public int a;
    public TLRPC.TL_channels_sponsoredMessageReportResultChooseOption b;
    public TLRPC.TL_reportResultChooseOption c;
    public TLRPC.TL_reportResultAddComment d;
    public final FrameLayout e;
    public final whc f;
    public final sp0 h;
    public ij9 n;
    public FrameLayout r;
    public l61 s;
    public final kj9 w;

    public jj9(kj9 kj9Var, Context context) {
        super(context);
        this.w = kj9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, am.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, b1f.e(-1, -1, 119));
        int i = kj9.r1;
        sp0 sp0Var = new sp0(context, kj9Var.H0);
        TextView textView = (TextView) sp0Var.b;
        this.h = sp0Var;
        sp0Var.e = new gj9(this, (byte) 0);
        if (kj9Var.k1) {
            textView.setText(jh6.M0(2131745890, null));
        } else if (kj9Var.l1) {
            textView.setText(jh6.M0(2131745851, null));
        } else {
            textView.setText(jh6.M0(2131745899, null));
        }
        ((oe0) sp0Var.d).a(jwb.w0(jwb.G6, kj9Var.H0));
        hxb.h(jwb.h5, kj9Var.H0, sp0Var);
        addView(sp0Var, b1f.e(-1, -2, 55));
        whc whcVar = new whc(context, kj9Var.a, 0, true, new cq8(this, (byte) 9), new hj9(this, (byte) 0), null, kj9Var.H0);
        this.f = whcVar;
        whcVar.setClipToPadding(false);
        whcVar.g3.j1(true);
        whcVar.setOnScrollListener(new ao7(this, (byte) 13));
        frameLayout.addView(whcVar, b1f.c(-1.0f, -1));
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
        whc whcVar = this.f;
        if (whcVar != null) {
            whcVar.h3.O(true);
        }
    }

    public final void b(TLRPC.TL_reportResultAddComment tL_reportResultAddComment) {
        this.b = null;
        this.c = null;
        this.d = tL_reportResultAddComment;
        this.f.h3.O(false);
        if (this.n != null) {
            am.g3(new gj9(this, (byte) 1), 120L);
        }
    }

    @Override
    public final void updateColors() {
        oe0 oe0Var;
        try {
            sp0 sp0Var = this.h;
            if (sp0Var != null && (oe0Var = (oe0) sp0Var.d) != null) {
                int i = jwb.G6;
                kj9 kj9Var = this.w;
                int i2 = kj9.r1;
                oe0Var.a(jwb.w0(i, kj9Var.H0));
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
