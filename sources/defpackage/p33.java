package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class p33 extends wz0 {
    public final p16 O1;
    public final ArrayList P1;
    public final boolean Q1;
    public final boolean R1;
    public final boolean S1;
    public boolean T1;
    public TLRPC.Peer U1;
    public TLRPC.InputPeer V1;
    public final e W1;
    public final long X1;

    public p33(e eVar, ArrayList arrayList, long j, p16 p16Var) {
        super(eVar, false);
        boolean z;
        String a0;
        boolean z2;
        String a02;
        TLRPC.Chat M0 = xi7.s1(this.a).M0(Long.valueOf(-j));
        this.W1 = eVar;
        this.X1 = j;
        this.q1 = 0.26f;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.P1 = arrayList2;
        this.O1 = p16Var;
        boolean W = we2.W(M0);
        this.S1 = W;
        this.U1 = (TLRPC.Peer) arrayList2.get(0);
        if (arrayList2.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        this.Q1 = z;
        this.R1 = we2.w(14, M0);
        Context context = this.b.getContext();
        this.b.addView(new wb((byte) 10, context, this), k1f.d(-1, 120.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        if (W) {
            a0 = kh6.a0(null, null, 2131743040, new Object[0]);
        } else {
            a0 = kh6.a0(null, null, 2131742909, new Object[0]);
        }
        textView.setText(a0);
        lxb.X(textView, nwb.Hi, null);
        int M = bm.M(8.0f);
        int i = nwb.Di;
        int x0 = nwb.x0(null, i, false);
        int i2 = nwb.d6;
        int o = vo2.o(nwb.x0(null, i2, false), 120);
        pg0 i0 = nwb.i0(M, M, M, M, x0, o, o);
        hxb M2 = lxb.M(i);
        hxb g = lxb.g(i2, 120);
        textView.setBackground(i0);
        lxb.j(textView, i0, M2, g, null);
        this.b.addView(textView, k1f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 60.0f));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        if (W) {
            z2 = false;
            a02 = kh6.a0(null, null, 2131743047, new Object[0]);
        } else {
            z2 = false;
            a02 = kh6.a0(null, null, 2131742926, new Object[0]);
        }
        textView2.setText(a02);
        textView2.setLetterSpacing(0.025f);
        lxb.X(textView2, i, null);
        int M3 = bm.M(8.0f);
        int o2 = vo2.o(nwb.x0(null, i, z2), 120);
        pg0 i02 = nwb.i0(M3, M3, M3, M3, 0, o2, o2);
        hxb g2 = lxb.g(i, 120);
        textView2.setBackground(i02);
        lxb.j(textView2, i02, null, g2, null);
        this.b.addView(textView2, k1f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final p33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                p33 p33Var = this.b;
                switch (b) {
                    case 0:
                        p33Var.V1 = xi7.s1(p33Var.a).j1(pa7.C1(p33Var.U1));
                        p33Var.dismiss();
                        return;
                    default:
                        p33Var.V1 = xi7.s1(p33Var.a).j1(pa7.C1(p33Var.U1));
                        p33Var.T1 = true;
                        p33Var.dismiss();
                        return;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final p33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                p33 p33Var = this.b;
                switch (b) {
                    case 0:
                        p33Var.V1 = xi7.s1(p33Var.a).j1(pa7.C1(p33Var.U1));
                        p33Var.dismiss();
                        return;
                    default:
                        p33Var.V1 = xi7.s1(p33Var.a).j1(pa7.C1(p33Var.U1));
                        p33Var.T1 = true;
                        p33Var.dismiss();
                        return;
                }
            }
        });
        hf9 hf9Var = this.j1;
        int i3 = this.s0;
        hf9Var.setPadding(i3, 0, i3, bm.M(120.0f));
        this.j1.setOnItemClickListener(new u(this, (byte) 18));
        G();
        R0();
    }

    @Override
    public final gf9 B0(hf9 hf9Var) {
        return new o33(this);
    }

    @Override
    public final CharSequence E0() {
        if (this.S1) {
            return kh6.M0(2131744493, null);
        }
        return kh6.M0(2131744490, null);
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
