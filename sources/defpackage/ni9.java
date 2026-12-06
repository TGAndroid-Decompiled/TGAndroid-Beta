package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ni9 extends FrameLayout implements kvb {
    public int a;
    public TLRPC.TL_channels_sponsoredMessageReportResultChooseOption b;
    public TLRPC.TL_reportResultChooseOption c;
    public TLRPC.TL_reportResultAddComment d;
    public final FrameLayout e;
    public final mhc f;
    public final mp0 h;
    public mi9 n;
    public FrameLayout r;
    public g61 s;
    public final oi9 w;

    public ni9(oi9 oi9Var, Context context) {
        super(context);
        this.w = oi9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, ul.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, n0f.e(-1, -1, 119));
        int i = oi9.r1;
        mp0 mp0Var = new mp0(context, oi9Var.H0);
        TextView textView = (TextView) mp0Var.b;
        this.h = mp0Var;
        mp0Var.e = new li9(this, (byte) 0);
        if (oi9Var.k1) {
            textView.setText(fg6.M0(2131745907, null));
        } else if (oi9Var.l1) {
            textView.setText(fg6.M0(2131745868, null));
        } else {
            textView.setText(fg6.M0(2131745916, null));
        }
        ((je0) mp0Var.d).a(svb.w0(svb.G6, oi9Var.H0));
        qwb.h(svb.h5, oi9Var.H0, mp0Var);
        addView(mp0Var, n0f.e(-1, -2, 55));
        mhc mhcVar = new mhc(context, oi9Var.a, 0, true, new hp8(this, (byte) 9), new z58(this, (byte) 29), null, oi9Var.H0);
        this.f = mhcVar;
        mhcVar.setClipToPadding(false);
        mhcVar.g3.j1(true);
        mhcVar.setOnScrollListener(new wr7(this, (byte) 12));
        frameLayout.addView(mhcVar, n0f.c(-1.0f, -1));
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
        mhc mhcVar = this.f;
        if (mhcVar != null) {
            mhcVar.h3.O(true);
        }
    }

    public final void b(TLRPC.TL_reportResultAddComment tL_reportResultAddComment) {
        this.b = null;
        this.c = null;
        this.d = tL_reportResultAddComment;
        this.f.h3.O(false);
        if (this.n != null) {
            ul.f3(new li9(this, (byte) 1), 120L);
        }
    }

    @Override
    public final void updateColors() {
        je0 je0Var;
        try {
            mp0 mp0Var = this.h;
            if (mp0Var != null && (je0Var = (je0) mp0Var.d) != null) {
                int i = svb.G6;
                oi9 oi9Var = this.w;
                int i2 = oi9.r1;
                je0Var.a(svb.w0(i, oi9Var.H0));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
