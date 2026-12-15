package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class nk9 extends FrameLayout implements vxb {
    public int a;
    public TLRPC.TL_channels_sponsoredMessageReportResultChooseOption b;
    public TLRPC.TL_reportResultChooseOption c;
    public TLRPC.TL_reportResultAddComment d;
    public final FrameLayout e;
    public final wjc f;
    public final sp0 h;
    public mk9 n;
    public FrameLayout r;
    public o61 s;
    public final ok9 w;

    public nk9(ok9 ok9Var, Context context) {
        super(context);
        this.w = ok9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, bm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, h3f.e(-1, -1, 119));
        int i = ok9.r1;
        sp0 sp0Var = new sp0(context, ok9Var.H0);
        TextView textView = (TextView) sp0Var.b;
        this.h = sp0Var;
        sp0Var.e = new lk9(this, (byte) 0);
        if (ok9Var.k1) {
            textView.setText(hi6.M0(2131745874, null));
        } else if (ok9Var.l1) {
            textView.setText(hi6.M0(2131745835, null));
        } else {
            textView.setText(hi6.M0(2131745883, null));
        }
        ((pe0) sp0Var.d).a(cyb.u0(cyb.A6, ok9Var.H0));
        ezb.h(cyb.b5, ok9Var.H0, sp0Var);
        addView(sp0Var, h3f.e(-1, -2, 55));
        wjc wjcVar = new wjc(context, ok9Var.a, 0, true, new fr8(this, (byte) 9), new x78(this, (byte) 29), null, ok9Var.H0);
        this.f = wjcVar;
        wjcVar.setClipToPadding(false);
        wjcVar.g3.j1(true);
        wjcVar.setOnScrollListener(new zo7(this, (byte) 13));
        frameLayout.addView(wjcVar, h3f.c(-1.0f, -1));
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
        wjc wjcVar = this.f;
        if (wjcVar != null) {
            wjcVar.h3.O(true);
        }
    }

    public final void b(TLRPC.TL_reportResultAddComment tL_reportResultAddComment) {
        this.b = null;
        this.c = null;
        this.d = tL_reportResultAddComment;
        this.f.h3.O(false);
        if (this.n != null) {
            bm.g3(new lk9(this, (byte) 1), 120L);
        }
    }

    @Override
    public final void updateColors() {
        pe0 pe0Var;
        try {
            sp0 sp0Var = this.h;
            if (sp0Var != null && (pe0Var = (pe0) sp0Var.d) != null) {
                int i = cyb.A6;
                ok9 ok9Var = this.w;
                int i2 = ok9.r1;
                pe0Var.a(cyb.u0(i, ok9Var.H0));
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
