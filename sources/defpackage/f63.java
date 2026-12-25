package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class f63 extends j11 {
    public final y86 R1;
    public final ArrayList S1;
    public final boolean T1;
    public final boolean U1;
    public final boolean V1;
    public boolean W1;
    public TLRPC.Peer X1;
    public TLRPC.InputPeer Y1;
    public final e Z1;
    public final long a2;

    public f63(e eVar, ArrayList arrayList, long j, y86 y86Var) {
        super(eVar, false);
        boolean z;
        String a0;
        boolean z2;
        String a02;
        TLRPC.Chat O0 = cq7.w1(this.a).O0(Long.valueOf(-j));
        this.Z1 = eVar;
        this.a2 = j;
        this.t1 = 0.26f;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.S1 = arrayList2;
        this.R1 = y86Var;
        boolean W = fh2.W(O0);
        this.V1 = W;
        this.X1 = (TLRPC.Peer) arrayList2.get(0);
        if (arrayList2.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        this.T1 = z;
        this.U1 = fh2.w(14, O0);
        Context context = this.b.getContext();
        this.b.addView(new wb((byte) 10, context, this), eff.d(-1, 120.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cn.o());
        if (W) {
            a0 = uo6.a0(null, null, 2131742900, new Object[0]);
        } else {
            a0 = uo6.a0(null, null, 2131742769, new Object[0]);
        }
        textView.setText(a0);
        f8c.X(textView, d7c.Bi, null);
        int M = cn.M(8.0f);
        int i = d7c.xi;
        int v0 = d7c.v0(null, i, false);
        int i2 = d7c.X5;
        int p = mr2.p(d7c.v0(null, i2, false), 120);
        k3a h0 = d7c.h0(M, M, M, M, v0, p, p);
        b8c M2 = f8c.M(i);
        b8c g = f8c.g(i2, 120);
        textView.setBackground(h0);
        f8c.j(textView, h0, M2, g, null);
        this.b.addView(textView, eff.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 60.0f));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cn.o());
        if (W) {
            z2 = false;
            a02 = uo6.a0(null, null, 2131742907, new Object[0]);
        } else {
            z2 = false;
            a02 = uo6.a0(null, null, 2131742786, new Object[0]);
        }
        textView2.setText(a02);
        textView2.setLetterSpacing(0.025f);
        f8c.X(textView2, i, null);
        int M3 = cn.M(8.0f);
        int p2 = mr2.p(d7c.v0(null, i, z2), 120);
        k3a h02 = d7c.h0(M3, M3, M3, M3, 0, p2, p2);
        b8c g2 = f8c.g(i, 120);
        textView2.setBackground(h02);
        f8c.j(textView2, h02, null, g2, null);
        this.b.addView(textView2, eff.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final f63 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                f63 f63Var = this.b;
                switch (b) {
                    case 0:
                        f63Var.Y1 = cq7.w1(f63Var.a).n1(qh7.F1(f63Var.X1));
                        f63Var.dismiss();
                        return;
                    default:
                        f63Var.Y1 = cq7.w1(f63Var.a).n1(qh7.F1(f63Var.X1));
                        f63Var.W1 = true;
                        f63Var.dismiss();
                        return;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final f63 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                f63 f63Var = this.b;
                switch (b) {
                    case 0:
                        f63Var.Y1 = cq7.w1(f63Var.a).n1(qh7.F1(f63Var.X1));
                        f63Var.dismiss();
                        return;
                    default:
                        f63Var.Y1 = cq7.w1(f63Var.a).n1(qh7.F1(f63Var.X1));
                        f63Var.W1 = true;
                        f63Var.dismiss();
                        return;
                }
            }
        });
        un9 un9Var = this.m1;
        int i3 = this.v0;
        un9Var.setPadding(i3, 0, i3, cn.M(120.0f));
        this.m1.setOnItemClickListener(new t(this, (byte) 19));
        E();
        S0();
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        return new e63(this);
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
            return uo6.M0(2131744356, null);
        }
        return uo6.M0(2131744353, null);
    }
}
