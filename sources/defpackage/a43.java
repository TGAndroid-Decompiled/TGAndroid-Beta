package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class a43 extends wz0 {
    public final m26 O1;
    public final ArrayList P1;
    public final boolean Q1;
    public final boolean R1;
    public final boolean S1;
    public boolean T1;
    public TLRPC.Peer U1;
    public TLRPC.InputPeer V1;
    public final e W1;
    public final long X1;

    public a43(e eVar, ArrayList arrayList, long j, m26 m26Var) {
        super(eVar, false);
        boolean z;
        String a0;
        boolean z2;
        String a02;
        TLRPC.Chat M0 = mj7.s1(this.a).M0(Long.valueOf(-j));
        this.W1 = eVar;
        this.X1 = j;
        this.q1 = 0.26f;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.P1 = arrayList2;
        this.O1 = m26Var;
        boolean W = bf2.W(M0);
        this.S1 = W;
        this.U1 = (TLRPC.Peer) arrayList2.get(0);
        if (arrayList2.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        this.Q1 = z;
        this.R1 = bf2.w(14, M0);
        Context context = this.b.getContext();
        this.b.addView(new wb((byte) 10, context, this), j3f.d(-1, 120.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        if (W) {
            a0 = ii6.a0(null, null, 2131743009, new Object[0]);
        } else {
            a0 = ii6.a0(null, null, 2131742878, new Object[0]);
        }
        textView.setText(a0);
        gzb.X(textView, eyb.Bi, null);
        int M = bm.M(8.0f);
        int i = eyb.xi;
        int v0 = eyb.v0(null, i, false);
        int i2 = eyb.X5;
        int o = hp2.o(eyb.v0(null, i2, false), 120);
        xv9 g0 = eyb.g0(M, M, M, M, v0, o, o);
        czb M2 = gzb.M(i);
        czb g = gzb.g(i2, 120);
        textView.setBackground(g0);
        gzb.j(textView, g0, M2, g, null);
        this.b.addView(textView, j3f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 60.0f));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        if (W) {
            z2 = false;
            a02 = ii6.a0(null, null, 2131743016, new Object[0]);
        } else {
            z2 = false;
            a02 = ii6.a0(null, null, 2131742895, new Object[0]);
        }
        textView2.setText(a02);
        textView2.setLetterSpacing(0.025f);
        gzb.X(textView2, i, null);
        int M3 = bm.M(8.0f);
        int o2 = hp2.o(eyb.v0(null, i, z2), 120);
        xv9 g02 = eyb.g0(M3, M3, M3, M3, 0, o2, o2);
        czb g2 = gzb.g(i, 120);
        textView2.setBackground(g02);
        gzb.j(textView2, g02, null, g2, null);
        this.b.addView(textView2, j3f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final a43 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                a43 a43Var = this.b;
                switch (b) {
                    case 0:
                        a43Var.V1 = mj7.s1(a43Var.a).j1(bb7.C1(a43Var.U1));
                        a43Var.dismiss();
                        return;
                    default:
                        a43Var.V1 = mj7.s1(a43Var.a).j1(bb7.C1(a43Var.U1));
                        a43Var.T1 = true;
                        a43Var.dismiss();
                        return;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final a43 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                a43 a43Var = this.b;
                switch (b) {
                    case 0:
                        a43Var.V1 = mj7.s1(a43Var.a).j1(bb7.C1(a43Var.U1));
                        a43Var.dismiss();
                        return;
                    default:
                        a43Var.V1 = mj7.s1(a43Var.a).j1(bb7.C1(a43Var.U1));
                        a43Var.T1 = true;
                        a43Var.dismiss();
                        return;
                }
            }
        });
        eg9 eg9Var = this.j1;
        int i3 = this.s0;
        eg9Var.setPadding(i3, 0, i3, bm.M(120.0f));
        this.j1.setOnItemClickListener(new u(this, (byte) 18));
        G();
        R0();
    }

    @Override
    public final dg9 B0(eg9 eg9Var) {
        return new z33(this);
    }

    @Override
    public final CharSequence E0() {
        if (this.S1) {
            return ii6.M0(2131744463, null);
        }
        return ii6.M0(2131744460, null);
    }

    @Override
    public final void F() {
        super.F();
        TLRPC.InputPeer inputPeer = this.V1;
        if (inputPeer != null) {
            boolean z = true;
            if (this.P1.size() <= 1) {
                z = false;
            }
            this.O1.a(inputPeer, z, this.T1, false);
        }
    }
}
