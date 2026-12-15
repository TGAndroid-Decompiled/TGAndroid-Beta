package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class qk9 extends FrameLayout implements zxb {
    public int a;
    public TLRPC.TL_channels_sponsoredMessageReportResultChooseOption b;
    public TLRPC.TL_reportResultChooseOption c;
    public TLRPC.TL_reportResultAddComment d;
    public final FrameLayout e;
    public final akc f;
    public final sp0 h;
    public pk9 n;
    public FrameLayout r;
    public o61 s;
    public final rk9 w;

    public qk9(rk9 rk9Var, Context context) {
        super(context);
        this.w = rk9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, bm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, l3f.e(-1, -1, 119));
        int i = rk9.r1;
        sp0 sp0Var = new sp0(context, rk9Var.H0);
        TextView textView = (TextView) sp0Var.b;
        this.h = sp0Var;
        sp0Var.e = new ok9(this, (byte) 0);
        if (rk9Var.k1) {
            textView.setText(ki6.M0(2131745874, null));
        } else if (rk9Var.l1) {
            textView.setText(ki6.M0(2131745835, null));
        } else {
            textView.setText(ki6.M0(2131745883, null));
        }
        ((pe0) sp0Var.d).a(gyb.u0(gyb.A6, rk9Var.H0));
        izb.h(gyb.b5, rk9Var.H0, sp0Var);
        addView(sp0Var, l3f.e(-1, -2, 55));
        akc akcVar = new akc(context, rk9Var.a, 0, true, new ir8(this, (byte) 9), new a88(this, (byte) 29), null, rk9Var.H0);
        this.f = akcVar;
        akcVar.setClipToPadding(false);
        akcVar.g3.j1(true);
        akcVar.setOnScrollListener(new cp7(this, (byte) 13));
        frameLayout.addView(akcVar, l3f.c(-1.0f, -1));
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
        akc akcVar = this.f;
        if (akcVar != null) {
            akcVar.h3.O(true);
        }
    }

    public final void b(TLRPC.TL_reportResultAddComment tL_reportResultAddComment) {
        this.b = null;
        this.c = null;
        this.d = tL_reportResultAddComment;
        this.f.h3.O(false);
        if (this.n != null) {
            bm.g3(new ok9(this, (byte) 1), 120L);
        }
    }

    @Override
    public final void updateColors() {
        pe0 pe0Var;
        try {
            sp0 sp0Var = this.h;
            if (sp0Var != null && (pe0Var = (pe0) sp0Var.d) != null) {
                int i = gyb.A6;
                rk9 rk9Var = this.w;
                int i2 = rk9.r1;
                pe0Var.a(gyb.u0(i, rk9Var.H0));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
