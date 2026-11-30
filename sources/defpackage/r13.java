package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class r13 extends oy0 {
    public final dy5 S1;
    public final ArrayList T1;
    public final boolean U1;
    public final boolean V1;
    public final boolean W1;
    public boolean X1;
    public TLRPC.Peer Y1;
    public TLRPC.InputPeer Z1;
    public final e a2;
    public final long b2;

    public r13(e eVar, ArrayList arrayList, long j, dy5 dy5Var) {
        super(eVar, false);
        boolean z;
        String a0;
        boolean z2;
        String a02;
        TLRPC.Chat M0 = ef7.s1(this.a).M0(Long.valueOf(-j));
        this.a2 = eVar;
        this.b2 = j;
        this.u1 = 0.26f;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.T1 = arrayList2;
        this.S1 = dy5Var;
        boolean W = gd2.W(M0);
        this.W1 = W;
        this.Y1 = (TLRPC.Peer) arrayList2.get(0);
        if (arrayList2.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        this.U1 = z;
        this.V1 = gd2.w(14, M0);
        Context context = this.b.getContext();
        this.b.addView(new tb((byte) 10, context, this), rwe.d(-1, 120.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(hl.o());
        if (W) {
            a0 = xd6.a0(null, null, 2131743099, new Object[0]);
        } else {
            a0 = xd6.a0(null, null, 2131742968, new Object[0]);
        }
        textView.setText(a0);
        vsb.X(textView, xrb.Ji, null);
        int M = hl.M(8.0f);
        int i = xrb.Fi;
        int w0 = xrb.w0(null, i, false);
        int i2 = xrb.d6;
        int o = fn2.o(xrb.w0(null, i2, false), 120);
        hf0 i0 = xrb.i0(M, M, M, M, w0, o, o);
        rsb M2 = vsb.M(i);
        rsb g = vsb.g(i2, 120);
        textView.setBackground(i0);
        vsb.j(textView, i0, M2, g, null);
        this.b.addView(textView, rwe.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 60.0f));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(hl.o());
        if (W) {
            z2 = false;
            a02 = xd6.a0(null, null, 2131743106, new Object[0]);
        } else {
            z2 = false;
            a02 = xd6.a0(null, null, 2131742985, new Object[0]);
        }
        textView2.setText(a02);
        textView2.setLetterSpacing(0.025f);
        vsb.X(textView2, i, null);
        int M3 = hl.M(8.0f);
        int o2 = fn2.o(xrb.w0(null, i, z2), 120);
        hf0 i02 = xrb.i0(M3, M3, M3, M3, 0, o2, o2);
        rsb g2 = vsb.g(i, 120);
        textView2.setBackground(i02);
        vsb.j(textView2, i02, null, g2, null);
        this.b.addView(textView2, rwe.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final r13 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                r13 r13Var = this.b;
                switch (b) {
                    case 0:
                        r13Var.Z1 = ef7.s1(r13Var.a).j1(a77.B1(r13Var.Y1));
                        r13Var.dismiss();
                        return;
                    default:
                        r13Var.Z1 = ef7.s1(r13Var.a).j1(a77.B1(r13Var.Y1));
                        r13Var.X1 = true;
                        r13Var.dismiss();
                        return;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final r13 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                r13 r13Var = this.b;
                switch (b) {
                    case 0:
                        r13Var.Z1 = ef7.s1(r13Var.a).j1(a77.B1(r13Var.Y1));
                        r13Var.dismiss();
                        return;
                    default:
                        r13Var.Z1 = ef7.s1(r13Var.a).j1(a77.B1(r13Var.Y1));
                        r13Var.X1 = true;
                        r13Var.dismiss();
                        return;
                }
            }
        });
        ra9 ra9Var = this.n1;
        int i3 = this.u0;
        ra9Var.setPadding(i3, 0, i3, hl.M(120.0f));
        this.n1.setOnItemClickListener(new u(this, (byte) 18));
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
    public final qa9 H0(ra9 ra9Var) {
        return new q13(this);
    }

    @Override
    public final CharSequence K0() {
        if (this.W1) {
            return xd6.M0(2131744552, null);
        }
        return xd6.M0(2131744549, null);
    }
}
