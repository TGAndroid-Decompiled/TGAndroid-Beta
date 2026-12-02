package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class l23 extends zy0 {
    public final bz5 O1;
    public final ArrayList P1;
    public final boolean Q1;
    public final boolean R1;
    public final boolean S1;
    public boolean T1;
    public TLRPC.Peer U1;
    public TLRPC.InputPeer V1;
    public final e W1;
    public final long X1;

    public l23(e eVar, ArrayList arrayList, long j, bz5 bz5Var) {
        super(eVar, false);
        boolean z;
        String a0;
        boolean z2;
        String a02;
        TLRPC.Chat M0 = fg7.s1(this.a).M0(Long.valueOf(-j));
        this.W1 = eVar;
        this.X1 = j;
        this.q1 = 0.26f;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.P1 = arrayList2;
        this.O1 = bz5Var;
        boolean W = ae2.W(M0);
        this.S1 = W;
        this.U1 = (TLRPC.Peer) arrayList2.get(0);
        if (arrayList2.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        this.Q1 = z;
        this.R1 = ae2.w(14, M0);
        Context context = this.b.getContext();
        this.b.addView(new sb((byte) 10, context, this), vxe.d(-1, 120.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o());
        if (W) {
            a0 = ue6.a0(null, null, 2131743094, new Object[0]);
        } else {
            a0 = ue6.a0(null, null, 2131742963, new Object[0]);
        }
        textView.setText(a0);
        cub.X(textView, etb.Ji, null);
        int M = gl.M(8.0f);
        int i = etb.Fi;
        int w0 = etb.w0(null, i, false);
        int i2 = etb.d6;
        int o = yn2.o(etb.w0(null, i2, false), 120);
        rf0 i0 = etb.i0(M, M, M, M, w0, o, o);
        ytb M2 = cub.M(i);
        ytb g = cub.g(i2, 120);
        textView.setBackground(i0);
        cub.j(textView, i0, M2, g, null);
        this.b.addView(textView, vxe.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 60.0f));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o());
        if (W) {
            z2 = false;
            a02 = ue6.a0(null, null, 2131743101, new Object[0]);
        } else {
            z2 = false;
            a02 = ue6.a0(null, null, 2131742980, new Object[0]);
        }
        textView2.setText(a02);
        textView2.setLetterSpacing(0.025f);
        cub.X(textView2, i, null);
        int M3 = gl.M(8.0f);
        int o2 = yn2.o(etb.w0(null, i, z2), 120);
        rf0 i02 = etb.i0(M3, M3, M3, M3, 0, o2, o2);
        ytb g2 = cub.g(i, 120);
        textView2.setBackground(i02);
        cub.j(textView2, i02, null, g2, null);
        this.b.addView(textView2, vxe.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final l23 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                l23 l23Var = this.b;
                switch (b) {
                    case 0:
                        l23Var.V1 = fg7.s1(l23Var.a).j1(z77.B1(l23Var.U1));
                        l23Var.dismiss();
                        return;
                    default:
                        l23Var.V1 = fg7.s1(l23Var.a).j1(z77.B1(l23Var.U1));
                        l23Var.T1 = true;
                        l23Var.dismiss();
                        return;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final l23 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                l23 l23Var = this.b;
                switch (b) {
                    case 0:
                        l23Var.V1 = fg7.s1(l23Var.a).j1(z77.B1(l23Var.U1));
                        l23Var.dismiss();
                        return;
                    default:
                        l23Var.V1 = fg7.s1(l23Var.a).j1(z77.B1(l23Var.U1));
                        l23Var.T1 = true;
                        l23Var.dismiss();
                        return;
                }
            }
        });
        ub9 ub9Var = this.j1;
        int i3 = this.s0;
        ub9Var.setPadding(i3, 0, i3, gl.M(120.0f));
        this.j1.setOnItemClickListener(new u(this, (byte) 18));
        G();
        R0();
    }

    @Override
    public final tb9 B0(ub9 ub9Var) {
        return new k23(this);
    }

    @Override
    public final CharSequence E0() {
        if (this.S1) {
            return ue6.M0(2131744547, null);
        }
        return ue6.M0(2131744544, null);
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
