package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class df9 extends FrameLayout implements qrb {
    public int a;
    public TLRPC.TL_channels_sponsoredMessageReportResultChooseOption b;
    public TLRPC.TL_reportResultChooseOption c;
    public TLRPC.TL_reportResultAddComment d;
    public final FrameLayout e;
    public final odc f;
    public final jo0 h;
    public cf9 n;
    public FrameLayout r;
    public d51 s;
    public final ef9 w;

    public df9(ef9 ef9Var, Context context) {
        super(context);
        this.w = ef9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, hl.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, rwe.e(-1, -1, 119));
        int i = ef9.v1;
        jo0 jo0Var = new jo0(context, ef9Var.J0);
        TextView textView = (TextView) jo0Var.b;
        this.h = jo0Var;
        jo0Var.e = new bf9(this, (byte) 0);
        if (ef9Var.o1) {
            textView.setText(xd6.M0(2131745953, null));
        } else if (ef9Var.p1) {
            textView.setText(xd6.M0(2131745914, null));
        } else {
            textView.setText(xd6.M0(2131745962, null));
        }
        ((gd0) jo0Var.d).a(xrb.v0(xrb.G6, ef9Var.J0));
        vsb.h(xrb.h5, ef9Var.J0, jo0Var);
        addView(jo0Var, rwe.e(-1, -2, 55));
        odc odcVar = new odc(context, ef9Var.a, 0, true, new wl8(this, (byte) 8), new o28(this, (byte) 29), null, ef9Var.J0);
        this.f = odcVar;
        odcVar.setClipToPadding(false);
        odcVar.f3.j1(true);
        odcVar.setOnScrollListener(new jc8(this, (byte) 10));
        frameLayout.addView(odcVar, rwe.c(-1.0f, -1));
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
        odc odcVar = this.f;
        if (odcVar != null) {
            odcVar.g3.O(true);
        }
    }

    public final void b(TLRPC.TL_reportResultAddComment tL_reportResultAddComment) {
        this.b = null;
        this.c = null;
        this.d = tL_reportResultAddComment;
        this.f.g3.O(false);
        if (this.n != null) {
            hl.e3(new bf9(this, (byte) 1), 120L);
        }
    }

    @Override
    public final void updateColors() {
        gd0 gd0Var;
        try {
            jo0 jo0Var = this.h;
            if (jo0Var != null && (gd0Var = (gd0) jo0Var.d) != null) {
                int i = xrb.G6;
                ef9 ef9Var = this.w;
                int i2 = ef9.v1;
                gd0Var.a(xrb.v0(i, ef9Var.J0));
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
