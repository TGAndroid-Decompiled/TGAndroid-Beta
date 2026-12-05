package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ci9 extends FrameLayout implements evb {
    public int a;
    public TLRPC.TL_channels_sponsoredMessageReportResultChooseOption b;
    public TLRPC.TL_reportResultChooseOption c;
    public TLRPC.TL_reportResultAddComment d;
    public final FrameLayout e;
    public final fhc f;
    public final hp0 h;
    public bi9 n;
    public FrameLayout r;
    public b61 s;
    public final di9 w;

    public ci9(di9 di9Var, Context context) {
        super(context);
        this.w = di9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, pl.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, j0f.e(-1, -1, 119));
        int i = di9.r1;
        hp0 hp0Var = new hp0(context, di9Var.H0);
        TextView textView = (TextView) hp0Var.b;
        this.h = hp0Var;
        hp0Var.e = new ai9(this, (byte) 0);
        if (di9Var.k1) {
            textView.setText(ag6.M0(2131745906, null));
        } else if (di9Var.l1) {
            textView.setText(ag6.M0(2131745867, null));
        } else {
            textView.setText(ag6.M0(2131745915, null));
        }
        ((ee0) hp0Var.d).a(lvb.v0(lvb.G6, di9Var.H0));
        jwb.h(lvb.h5, di9Var.H0, hp0Var);
        addView(hp0Var, j0f.e(-1, -2, 55));
        fhc fhcVar = new fhc(context, di9Var.a, 0, true, new zo8(this, (byte) 9), new r58(this, (byte) 29), null, di9Var.H0);
        this.f = fhcVar;
        fhcVar.setClipToPadding(false);
        fhcVar.f3.j1(true);
        fhcVar.setOnScrollListener(new qr7(this, (byte) 12));
        frameLayout.addView(fhcVar, j0f.c(-1.0f, -1));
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
        fhc fhcVar = this.f;
        if (fhcVar != null) {
            fhcVar.g3.O(true);
        }
    }

    public final void b(TLRPC.TL_reportResultAddComment tL_reportResultAddComment) {
        this.b = null;
        this.c = null;
        this.d = tL_reportResultAddComment;
        this.f.g3.O(false);
        if (this.n != null) {
            pl.f3(new ai9(this, (byte) 1), 120L);
        }
    }

    @Override
    public final void updateColors() {
        ee0 ee0Var;
        try {
            hp0 hp0Var = this.h;
            if (hp0Var != null && (ee0Var = (ee0) hp0Var.d) != null) {
                int i = lvb.G6;
                di9 di9Var = this.w;
                int i2 = di9.r1;
                ee0Var.a(lvb.v0(i, di9Var.H0));
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
