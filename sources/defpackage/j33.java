package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class j33 extends rz0 {
    public final l06 O1;
    public final ArrayList P1;
    public final boolean Q1;
    public final boolean R1;
    public final boolean S1;
    public boolean T1;
    public TLRPC.Peer U1;
    public TLRPC.InputPeer V1;
    public final e W1;
    public final long X1;

    public j33(e eVar, ArrayList arrayList, long j, l06 l06Var) {
        super(eVar, false);
        boolean z;
        String a0;
        boolean z2;
        String a02;
        TLRPC.Chat M0 = qh7.s1(this.a).M0(Long.valueOf(-j));
        this.W1 = eVar;
        this.X1 = j;
        this.q1 = 0.26f;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.P1 = arrayList2;
        this.O1 = l06Var;
        boolean W = se2.W(M0);
        this.S1 = W;
        this.U1 = (TLRPC.Peer) arrayList2.get(0);
        if (arrayList2.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        this.Q1 = z;
        this.R1 = se2.w(14, M0);
        Context context = this.b.getContext();
        this.b.addView(new vb((byte) 10, context, this), n0f.d(-1, 120.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ul.o());
        if (W) {
            a0 = fg6.a0(null, null, 2131743049, new Object[0]);
        } else {
            a0 = fg6.a0(null, null, 2131742918, new Object[0]);
        }
        textView.setText(a0);
        qwb.X(textView, svb.Hi, null);
        int M = ul.M(8.0f);
        int i = svb.Di;
        int x0 = svb.x0(null, i, false);
        int i2 = svb.d6;
        int o = qo2.o(svb.x0(null, i2, false), 120);
        kg0 i0 = svb.i0(M, M, M, M, x0, o, o);
        mwb M2 = qwb.M(i);
        mwb g = qwb.g(i2, 120);
        textView.setBackground(i0);
        qwb.j(textView, i0, M2, g, null);
        this.b.addView(textView, n0f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 60.0f));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ul.o());
        if (W) {
            z2 = false;
            a02 = fg6.a0(null, null, 2131743056, new Object[0]);
        } else {
            z2 = false;
            a02 = fg6.a0(null, null, 2131742935, new Object[0]);
        }
        textView2.setText(a02);
        textView2.setLetterSpacing(0.025f);
        qwb.X(textView2, i, null);
        int M3 = ul.M(8.0f);
        int o2 = qo2.o(svb.x0(null, i, z2), 120);
        kg0 i02 = svb.i0(M3, M3, M3, M3, 0, o2, o2);
        mwb g2 = qwb.g(i, 120);
        textView2.setBackground(i02);
        qwb.j(textView2, i02, null, g2, null);
        this.b.addView(textView2, n0f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final j33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j33 j33Var = this.b;
                switch (b) {
                    case 0:
                        j33Var.V1 = qh7.s1(j33Var.a).j1(k97.C1(j33Var.U1));
                        j33Var.dismiss();
                        return;
                    default:
                        j33Var.V1 = qh7.s1(j33Var.a).j1(k97.C1(j33Var.U1));
                        j33Var.T1 = true;
                        j33Var.dismiss();
                        return;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final j33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j33 j33Var = this.b;
                switch (b) {
                    case 0:
                        j33Var.V1 = qh7.s1(j33Var.a).j1(k97.C1(j33Var.U1));
                        j33Var.dismiss();
                        return;
                    default:
                        j33Var.V1 = qh7.s1(j33Var.a).j1(k97.C1(j33Var.U1));
                        j33Var.T1 = true;
                        j33Var.dismiss();
                        return;
                }
            }
        });
        ce9 ce9Var = this.j1;
        int i3 = this.s0;
        ce9Var.setPadding(i3, 0, i3, ul.M(120.0f));
        this.j1.setOnItemClickListener(new u(this, (byte) 18));
        F();
        R0();
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        return new i33(this);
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
            return fg6.M0(2131744502, null);
        }
        return fg6.M0(2131744499, null);
    }
}
