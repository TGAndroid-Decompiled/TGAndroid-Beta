package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class nr9 extends FrameLayout implements c6c {
    public int a;
    public TLRPC.TL_channels_sponsoredMessageReportResultChooseOption b;
    public TLRPC.TL_reportResultChooseOption c;
    public TLRPC.TL_reportResultAddComment d;
    public final FrameLayout e;
    public final qsc f;
    public final iq0 h;
    public mr9 n;
    public FrameLayout r;
    public f71 s;
    public final or9 w;

    public nr9(or9 or9Var, Context context) {
        super(context);
        this.w = or9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, cm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, zdf.e(-1, -1, 119));
        int i = or9.u1;
        iq0 iq0Var = new iq0(context, or9Var.K0);
        TextView textView = (TextView) iq0Var.b;
        this.h = iq0Var;
        iq0Var.e = new lr9(this, (byte) 0);
        if (or9Var.n1) {
            textView.setText(on6.M0(2131745838, null));
        } else if (or9Var.o1) {
            textView.setText(on6.M0(2131745799, null));
        } else {
            textView.setText(on6.M0(2131745847, null));
        }
        ((af0) iq0Var.d).a(j6c.u0(j6c.A6, or9Var.K0));
        m7c.h(j6c.b5, or9Var.K0, iq0Var);
        addView(iq0Var, zdf.e(-1, -2, 55));
        qsc qscVar = new qsc(context, or9Var.a, 0, true, new zx8(this, (byte) 9), new dp9(this, (byte) 1), null, or9Var.K0);
        this.f = qscVar;
        qscVar.setClipToPadding(false);
        qscVar.j3.j1(true);
        qscVar.setOnScrollListener(new xu7(this, (byte) 13));
        frameLayout.addView(qscVar, zdf.c(-1.0f, -1));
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
        qsc qscVar = this.f;
        if (qscVar != null) {
            qscVar.k3.O(true);
        }
    }

    public final void b(TLRPC.TL_reportResultAddComment tL_reportResultAddComment) {
        this.b = null;
        this.c = null;
        this.d = tL_reportResultAddComment;
        this.f.k3.O(false);
        if (this.n != null) {
            cm.g3(new lr9(this, (byte) 1), 120L);
        }
    }

    @Override
    public final void updateColors() {
        af0 af0Var;
        try {
            iq0 iq0Var = this.h;
            if (iq0Var != null && (af0Var = (af0) iq0Var.d) != null) {
                int i = j6c.A6;
                or9 or9Var = this.w;
                int i2 = or9.u1;
                af0Var.a(j6c.u0(i, or9Var.K0));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
