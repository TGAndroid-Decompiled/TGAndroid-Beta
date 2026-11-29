package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class n23 extends nz0 {
    public final vx5 S1;
    public final ArrayList T1;
    public final boolean U1;
    public final boolean V1;
    public final boolean W1;
    public boolean X1;
    public TLRPC.Peer Y1;
    public TLRPC.InputPeer Z1;
    public final e a2;
    public final long b2;

    public n23(e eVar, ArrayList arrayList, long j, vx5 vx5Var) {
        super(eVar, false);
        boolean z;
        String a0;
        boolean z2;
        String a02;
        TLRPC.Chat N0 = ye7.t1(this.a).N0(Long.valueOf(-j));
        this.a2 = eVar;
        this.b2 = j;
        this.u1 = 0.26f;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.T1 = arrayList2;
        this.S1 = vx5Var;
        boolean W = de2.W(N0);
        this.W1 = W;
        this.Y1 = (TLRPC.Peer) arrayList2.get(0);
        if (arrayList2.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        this.U1 = z;
        this.V1 = de2.w(14, N0);
        Context context = this.b.getContext();
        this.b.addView(new tb((byte) 10, context, this), dve.d(-1, 120.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(hm.o());
        if (W) {
            a0 = nd6.a0(null, null, 2131743075, new Object[0]);
        } else {
            a0 = nd6.a0(null, null, 2131742944, new Object[0]);
        }
        textView.setText(a0);
        asb.X(textView, brb.Ji, null);
        int L = hm.L(8.0f);
        int i = brb.Fi;
        int w0 = brb.w0(null, i, false);
        int i2 = brb.d6;
        int p = co2.p(brb.w0(null, i2, false), 120);
        hg0 i0 = brb.i0(L, L, L, L, w0, p, p);
        wrb M = asb.M(i);
        wrb g = asb.g(i2, 120);
        textView.setBackground(i0);
        asb.j(textView, i0, M, g, null);
        this.b.addView(textView, dve.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 60.0f));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(hm.o());
        if (W) {
            z2 = false;
            a02 = nd6.a0(null, null, 2131743082, new Object[0]);
        } else {
            z2 = false;
            a02 = nd6.a0(null, null, 2131742961, new Object[0]);
        }
        textView2.setText(a02);
        textView2.setLetterSpacing(0.025f);
        asb.X(textView2, i, null);
        int L2 = hm.L(8.0f);
        int p2 = co2.p(brb.w0(null, i, z2), 120);
        hg0 i02 = brb.i0(L2, L2, L2, L2, 0, p2, p2);
        wrb g2 = asb.g(i, 120);
        textView2.setBackground(i02);
        asb.j(textView2, i02, null, g2, null);
        this.b.addView(textView2, dve.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final n23 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n23 n23Var = this.b;
                switch (b) {
                    case 0:
                        n23Var.Z1 = ye7.t1(n23Var.a).k1(s67.B1(n23Var.Y1));
                        n23Var.dismiss();
                        return;
                    default:
                        n23Var.Z1 = ye7.t1(n23Var.a).k1(s67.B1(n23Var.Y1));
                        n23Var.X1 = true;
                        n23Var.dismiss();
                        return;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final n23 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n23 n23Var = this.b;
                switch (b) {
                    case 0:
                        n23Var.Z1 = ye7.t1(n23Var.a).k1(s67.B1(n23Var.Y1));
                        n23Var.dismiss();
                        return;
                    default:
                        n23Var.Z1 = ye7.t1(n23Var.a).k1(s67.B1(n23Var.Y1));
                        n23Var.X1 = true;
                        n23Var.dismiss();
                        return;
                }
            }
        });
        u99 u99Var = this.n1;
        int i3 = this.u0;
        u99Var.setPadding(i3, 0, i3, hm.L(120.0f));
        this.n1.setOnItemClickListener(new u(this, (byte) 19));
        J();
        X0();
    }

    @Override
    public final void H() {
        super.H();
        TLRPC.InputPeer inputPeer = this.Z1;
        if (inputPeer != null) {
            boolean z = true;
            if (this.T1.size() <= 1) {
                z = false;
            }
            this.S1.a(inputPeer, z, this.X1, false);
        }
    }

    @Override
    public final t99 H0(u99 u99Var) {
        return new m23(this);
    }

    @Override
    public final CharSequence K0() {
        if (this.W1) {
            return nd6.M0(2131744528, null);
        }
        return nd6.M0(2131744525, null);
    }
}
