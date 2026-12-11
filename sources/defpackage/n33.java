package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class n33 extends wz0 {
    public final n16 O1;
    public final ArrayList P1;
    public final boolean Q1;
    public final boolean R1;
    public final boolean S1;
    public boolean T1;
    public TLRPC.Peer U1;
    public TLRPC.InputPeer V1;
    public final e W1;
    public final long X1;

    public n33(e eVar, ArrayList arrayList, long j, n16 n16Var) {
        super(eVar, false);
        boolean z;
        String a0;
        boolean z2;
        String a02;
        TLRPC.Chat M0 = li7.s1(this.a).M0(Long.valueOf(-j));
        this.W1 = eVar;
        this.X1 = j;
        this.q1 = 0.26f;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.P1 = arrayList2;
        this.O1 = n16Var;
        boolean W = ve2.W(M0);
        this.S1 = W;
        this.U1 = (TLRPC.Peer) arrayList2.get(0);
        if (arrayList2.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        this.Q1 = z;
        this.R1 = ve2.w(14, M0);
        Context context = this.b.getContext();
        this.b.addView(new vb((byte) 10, context, this), b1f.d(-1, 120.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(am.o());
        if (W) {
            a0 = jh6.a0(null, null, 2131743026, new Object[0]);
        } else {
            a0 = jh6.a0(null, null, 2131742895, new Object[0]);
        }
        textView.setText(a0);
        hxb.X(textView, jwb.Hi, null);
        int M = am.M(8.0f);
        int i = jwb.Di;
        int x0 = jwb.x0(null, i, false);
        int i2 = jwb.d6;
        int o = vo2.o(jwb.x0(null, i2, false), 120);
        pg0 i0 = jwb.i0(M, M, M, M, x0, o, o);
        dxb M2 = hxb.M(i);
        dxb g = hxb.g(i2, 120);
        textView.setBackground(i0);
        hxb.j(textView, i0, M2, g, null);
        this.b.addView(textView, b1f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 60.0f));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(am.o());
        if (W) {
            z2 = false;
            a02 = jh6.a0(null, null, 2131743033, new Object[0]);
        } else {
            z2 = false;
            a02 = jh6.a0(null, null, 2131742912, new Object[0]);
        }
        textView2.setText(a02);
        textView2.setLetterSpacing(0.025f);
        hxb.X(textView2, i, null);
        int M3 = am.M(8.0f);
        int o2 = vo2.o(jwb.x0(null, i, z2), 120);
        pg0 i02 = jwb.i0(M3, M3, M3, M3, 0, o2, o2);
        dxb g2 = hxb.g(i, 120);
        textView2.setBackground(i02);
        hxb.j(textView2, i02, null, g2, null);
        this.b.addView(textView2, b1f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final n33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n33 n33Var = this.b;
                switch (b) {
                    case 0:
                        n33Var.V1 = li7.s1(n33Var.a).j1(ca7.C1(n33Var.U1));
                        n33Var.dismiss();
                        return;
                    default:
                        n33Var.V1 = li7.s1(n33Var.a).j1(ca7.C1(n33Var.U1));
                        n33Var.T1 = true;
                        n33Var.dismiss();
                        return;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final n33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n33 n33Var = this.b;
                switch (b) {
                    case 0:
                        n33Var.V1 = li7.s1(n33Var.a).j1(ca7.C1(n33Var.U1));
                        n33Var.dismiss();
                        return;
                    default:
                        n33Var.V1 = li7.s1(n33Var.a).j1(ca7.C1(n33Var.U1));
                        n33Var.T1 = true;
                        n33Var.dismiss();
                        return;
                }
            }
        });
        ye9 ye9Var = this.j1;
        int i3 = this.s0;
        ye9Var.setPadding(i3, 0, i3, am.M(120.0f));
        this.j1.setOnItemClickListener(new u(this, (byte) 18));
        F();
        R0();
    }

    @Override
    public final xe9 B0(ye9 ye9Var) {
        return new m33(this);
    }

    @Override
    public final void E() {
        super.E();
        TLRPC.InputPeer inputPeer = this.V1;
        if (inputPeer != null) {
            boolean z = true;
            if (this.P1.size() <= 1) {
                z = false;
            }
            this.O1.a(inputPeer, z, this.T1, false);
        }
    }

    @Override
    public final CharSequence E0() {
        if (this.S1) {
            return jh6.M0(2131744479, null);
        }
        return jh6.M0(2131744476, null);
    }
}
