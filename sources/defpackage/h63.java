package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class h63 extends k11 {
    public final b96 R1;
    public final ArrayList S1;
    public final boolean T1;
    public final boolean U1;
    public final boolean V1;
    public boolean W1;
    public TLRPC.Peer X1;
    public TLRPC.InputPeer Y1;
    public final e Z1;
    public final long a2;

    public h63(e eVar, ArrayList arrayList, long j, b96 b96Var) {
        super(eVar, false);
        boolean z;
        String a0;
        boolean z2;
        String a02;
        TLRPC.Chat N0 = pq7.v1(this.a).N0(Long.valueOf(-j));
        this.Z1 = eVar;
        this.a2 = j;
        this.t1 = 0.26f;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.S1 = arrayList2;
        this.R1 = b96Var;
        boolean W = hh2.W(N0);
        this.V1 = W;
        this.X1 = (TLRPC.Peer) arrayList2.get(0);
        if (arrayList2.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        this.T1 = z;
        this.U1 = hh2.w(14, N0);
        Context context = this.b.getContext();
        this.b.addView(new wb((byte) 10, context, this), mgf.d(-1, 120.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cn.o());
        if (W) {
            a0 = xo6.a0(null, null, 2131742897, new Object[0]);
        } else {
            a0 = xo6.a0(null, null, 2131742766, new Object[0]);
        }
        textView.setText(a0);
        n9c.X(textView, l8c.Bi, null);
        int M = cn.M(8.0f);
        int i = l8c.xi;
        int v0 = l8c.v0(null, i, false);
        int i2 = l8c.X5;
        int p = or2.p(l8c.v0(null, i2, false), 120);
        l4a h0 = l8c.h0(M, M, M, M, v0, p, p);
        j9c M2 = n9c.M(i);
        j9c g = n9c.g(i2, 120);
        textView.setBackground(h0);
        n9c.j(textView, h0, M2, g, null);
        this.b.addView(textView, mgf.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 60.0f));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cn.o());
        if (W) {
            z2 = false;
            a02 = xo6.a0(null, null, 2131742904, new Object[0]);
        } else {
            z2 = false;
            a02 = xo6.a0(null, null, 2131742783, new Object[0]);
        }
        textView2.setText(a02);
        textView2.setLetterSpacing(0.025f);
        n9c.X(textView2, i, null);
        int M3 = cn.M(8.0f);
        int p2 = or2.p(l8c.v0(null, i, z2), 120);
        l4a h02 = l8c.h0(M3, M3, M3, M3, 0, p2, p2);
        j9c g2 = n9c.g(i, 120);
        textView2.setBackground(h02);
        n9c.j(textView2, h02, null, g2, null);
        this.b.addView(textView2, mgf.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final h63 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                h63 h63Var = this.b;
                switch (b) {
                    case 0:
                        h63Var.Y1 = pq7.v1(h63Var.a).m1(fi7.F1(h63Var.X1));
                        h63Var.dismiss();
                        return;
                    default:
                        h63Var.Y1 = pq7.v1(h63Var.a).m1(fi7.F1(h63Var.X1));
                        h63Var.W1 = true;
                        h63Var.dismiss();
                        return;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final h63 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                h63 h63Var = this.b;
                switch (b) {
                    case 0:
                        h63Var.Y1 = pq7.v1(h63Var.a).m1(fi7.F1(h63Var.X1));
                        h63Var.dismiss();
                        return;
                    default:
                        h63Var.Y1 = pq7.v1(h63Var.a).m1(fi7.F1(h63Var.X1));
                        h63Var.W1 = true;
                        h63Var.dismiss();
                        return;
                }
            }
        });
        uo9 uo9Var = this.m1;
        int i3 = this.v0;
        uo9Var.setPadding(i3, 0, i3, cn.M(120.0f));
        this.m1.setOnItemClickListener(new t(this, (byte) 19));
        E();
        S0();
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        return new g63(this);
    }

    @Override
    public final void D() {
        super.D();
        TLRPC.InputPeer inputPeer = this.Y1;
        if (inputPeer != null) {
            boolean z = true;
            if (this.S1.size() <= 1) {
                z = false;
            }
            this.R1.a(inputPeer, z, this.W1, false);
        }
    }

    @Override
    public final CharSequence F0() {
        if (this.V1) {
            return xo6.M0(2131744353, null);
        }
        return xo6.M0(2131744350, null);
    }
}
