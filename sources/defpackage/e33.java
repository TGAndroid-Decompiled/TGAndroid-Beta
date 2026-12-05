package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class e33 extends mz0 {
    public final g06 O1;
    public final ArrayList P1;
    public final boolean Q1;
    public final boolean R1;
    public final boolean S1;
    public boolean T1;
    public TLRPC.Peer U1;
    public TLRPC.InputPeer V1;
    public final e W1;
    public final long X1;

    public e33(e eVar, ArrayList arrayList, long j, g06 g06Var) {
        super(eVar, false);
        boolean z;
        String a0;
        boolean z2;
        String a02;
        TLRPC.Chat M0 = kh7.s1(this.a).M0(Long.valueOf(-j));
        this.W1 = eVar;
        this.X1 = j;
        this.q1 = 0.26f;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.P1 = arrayList2;
        this.O1 = g06Var;
        boolean W = ne2.W(M0);
        this.S1 = W;
        this.U1 = (TLRPC.Peer) arrayList2.get(0);
        if (arrayList2.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        this.Q1 = z;
        this.R1 = ne2.w(14, M0);
        Context context = this.b.getContext();
        this.b.addView(new tb((byte) 10, context, this), j0f.d(-1, 120.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pl.o());
        if (W) {
            a0 = ag6.a0(null, null, 2131743048, new Object[0]);
        } else {
            a0 = ag6.a0(null, null, 2131742917, new Object[0]);
        }
        textView.setText(a0);
        jwb.X(textView, lvb.Ji, null);
        int M = pl.M(8.0f);
        int i = lvb.Fi;
        int w0 = lvb.w0(null, i, false);
        int i2 = lvb.d6;
        int o = mo2.o(lvb.w0(null, i2, false), 120);
        fg0 i0 = lvb.i0(M, M, M, M, w0, o, o);
        fwb M2 = jwb.M(i);
        fwb g = jwb.g(i2, 120);
        textView.setBackground(i0);
        jwb.j(textView, i0, M2, g, null);
        this.b.addView(textView, j0f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 60.0f));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pl.o());
        if (W) {
            z2 = false;
            a02 = ag6.a0(null, null, 2131743055, new Object[0]);
        } else {
            z2 = false;
            a02 = ag6.a0(null, null, 2131742934, new Object[0]);
        }
        textView2.setText(a02);
        textView2.setLetterSpacing(0.025f);
        jwb.X(textView2, i, null);
        int M3 = pl.M(8.0f);
        int o2 = mo2.o(lvb.w0(null, i, z2), 120);
        fg0 i02 = lvb.i0(M3, M3, M3, M3, 0, o2, o2);
        fwb g2 = jwb.g(i, 120);
        textView2.setBackground(i02);
        jwb.j(textView2, i02, null, g2, null);
        this.b.addView(textView2, j0f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final e33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                e33 e33Var = this.b;
                switch (b) {
                    case 0:
                        e33Var.V1 = kh7.s1(e33Var.a).j1(e97.C1(e33Var.U1));
                        e33Var.dismiss();
                        return;
                    default:
                        e33Var.V1 = kh7.s1(e33Var.a).j1(e97.C1(e33Var.U1));
                        e33Var.T1 = true;
                        e33Var.dismiss();
                        return;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final e33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                e33 e33Var = this.b;
                switch (b) {
                    case 0:
                        e33Var.V1 = kh7.s1(e33Var.a).j1(e97.C1(e33Var.U1));
                        e33Var.dismiss();
                        return;
                    default:
                        e33Var.V1 = kh7.s1(e33Var.a).j1(e97.C1(e33Var.U1));
                        e33Var.T1 = true;
                        e33Var.dismiss();
                        return;
                }
            }
        });
        td9 td9Var = this.j1;
        int i3 = this.s0;
        td9Var.setPadding(i3, 0, i3, pl.M(120.0f));
        this.j1.setOnItemClickListener(new u(this, (byte) 18));
        F();
        R0();
    }

    @Override
    public final sd9 B0(td9 td9Var) {
        return new d33(this);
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
            return ag6.M0(2131744501, null);
        }
        return ag6.M0(2131744498, null);
    }
}
