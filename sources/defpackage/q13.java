package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class q13 extends oy0 {
    public final ax5 S1;
    public final ArrayList T1;
    public final boolean U1;
    public final boolean V1;
    public final boolean W1;
    public boolean X1;
    public TLRPC.Peer Y1;
    public TLRPC.InputPeer Z1;
    public final e a2;
    public final long b2;

    public q13(e eVar, ArrayList arrayList, long j, ax5 ax5Var) {
        super(eVar, false);
        boolean z;
        String a0;
        boolean z2;
        String a02;
        TLRPC.Chat M0 = ce7.s1(this.a).M0(Long.valueOf(-j));
        this.a2 = eVar;
        this.b2 = j;
        this.u1 = 0.26f;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.T1 = arrayList2;
        this.S1 = ax5Var;
        boolean W = fd2.W(M0);
        this.W1 = W;
        this.Y1 = (TLRPC.Peer) arrayList2.get(0);
        if (arrayList2.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        this.U1 = z;
        this.V1 = fd2.w(14, M0);
        Context context = this.b.getContext();
        this.b.addView(new sb((byte) 10, context, this), que.d(-1, 120.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o());
        if (W) {
            a0 = sc6.a0(null, null, 2131743099, new Object[0]);
        } else {
            a0 = sc6.a0(null, null, 2131742968, new Object[0]);
        }
        textView.setText(a0);
        nrb.X(textView, pqb.Ji, null);
        int M = gl.M(8.0f);
        int i = pqb.Fi;
        int w0 = pqb.w0(null, i, false);
        int i2 = pqb.d6;
        int o = en2.o(pqb.w0(null, i2, false), 120);
        hf0 i0 = pqb.i0(M, M, M, M, w0, o, o);
        jrb M2 = nrb.M(i);
        jrb g = nrb.g(i2, 120);
        textView.setBackground(i0);
        nrb.j(textView, i0, M2, g, null);
        this.b.addView(textView, que.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 60.0f));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o());
        if (W) {
            z2 = false;
            a02 = sc6.a0(null, null, 2131743106, new Object[0]);
        } else {
            z2 = false;
            a02 = sc6.a0(null, null, 2131742985, new Object[0]);
        }
        textView2.setText(a02);
        textView2.setLetterSpacing(0.025f);
        nrb.X(textView2, i, null);
        int M3 = gl.M(8.0f);
        int o2 = en2.o(pqb.w0(null, i, z2), 120);
        hf0 i02 = pqb.i0(M3, M3, M3, M3, 0, o2, o2);
        jrb g2 = nrb.g(i, 120);
        textView2.setBackground(i02);
        nrb.j(textView2, i02, null, g2, null);
        this.b.addView(textView2, que.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final q13 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                q13 q13Var = this.b;
                switch (b) {
                    case 0:
                        q13Var.Z1 = ce7.s1(q13Var.a).j1(y57.B1(q13Var.Y1));
                        q13Var.dismiss();
                        return;
                    default:
                        q13Var.Z1 = ce7.s1(q13Var.a).j1(y57.B1(q13Var.Y1));
                        q13Var.X1 = true;
                        q13Var.dismiss();
                        return;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final q13 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                q13 q13Var = this.b;
                switch (b) {
                    case 0:
                        q13Var.Z1 = ce7.s1(q13Var.a).j1(y57.B1(q13Var.Y1));
                        q13Var.dismiss();
                        return;
                    default:
                        q13Var.Z1 = ce7.s1(q13Var.a).j1(y57.B1(q13Var.Y1));
                        q13Var.X1 = true;
                        q13Var.dismiss();
                        return;
                }
            }
        });
        l99 l99Var = this.n1;
        int i3 = this.u0;
        l99Var.setPadding(i3, 0, i3, gl.M(120.0f));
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
    public final k99 H0(l99 l99Var) {
        return new p13(this);
    }

    @Override
    public final CharSequence K0() {
        if (this.W1) {
            return sc6.M0(2131744552, null);
        }
        return sc6.M0(2131744549, null);
    }
}
