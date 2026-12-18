package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class e53 extends k01 {
    public final t76 R1;
    public final ArrayList S1;
    public final boolean T1;
    public final boolean U1;
    public final boolean V1;
    public boolean W1;
    public TLRPC.Peer X1;
    public TLRPC.InputPeer Y1;
    public final e Z1;
    public final long a2;

    public e53(e eVar, ArrayList arrayList, long j, t76 t76Var) {
        super(eVar, false);
        boolean z;
        String a0;
        boolean z2;
        String a02;
        TLRPC.Chat M0 = ep7.s1(this.a).M0(Long.valueOf(-j));
        this.Z1 = eVar;
        this.a2 = j;
        this.t1 = 0.26f;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.S1 = arrayList2;
        this.R1 = t76Var;
        boolean W = dg2.W(M0);
        this.V1 = W;
        this.X1 = (TLRPC.Peer) arrayList2.get(0);
        if (arrayList2.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        this.T1 = z;
        this.U1 = dg2.w(14, M0);
        Context context = this.b.getContext();
        this.b.addView(new wb((byte) 10, context, this), zdf.d(-1, 120.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cm.o());
        if (W) {
            a0 = on6.a0(null, null, 2131742973, new Object[0]);
        } else {
            a0 = on6.a0(null, null, 2131742842, new Object[0]);
        }
        textView.setText(a0);
        m7c.X(textView, j6c.Bi, null);
        int M = cm.M(8.0f);
        int i = j6c.xi;
        int v0 = j6c.v0(null, i, false);
        int i2 = j6c.X5;
        int o = lq2.o(j6c.v0(null, i2, false), 120);
        w2a g0 = j6c.g0(M, M, M, M, v0, o, o);
        i7c M2 = m7c.M(i);
        i7c g = m7c.g(i2, 120);
        textView.setBackground(g0);
        m7c.j(textView, g0, M2, g, null);
        this.b.addView(textView, zdf.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 60.0f));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cm.o());
        if (W) {
            z2 = false;
            a02 = on6.a0(null, null, 2131742980, new Object[0]);
        } else {
            z2 = false;
            a02 = on6.a0(null, null, 2131742859, new Object[0]);
        }
        textView2.setText(a02);
        textView2.setLetterSpacing(0.025f);
        m7c.X(textView2, i, null);
        int M3 = cm.M(8.0f);
        int o2 = lq2.o(j6c.v0(null, i, z2), 120);
        w2a g02 = j6c.g0(M3, M3, M3, M3, 0, o2, o2);
        i7c g2 = m7c.g(i, 120);
        textView2.setBackground(g02);
        m7c.j(textView2, g02, null, g2, null);
        this.b.addView(textView2, zdf.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final e53 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                e53 e53Var = this.b;
                switch (b) {
                    case 0:
                        e53Var.Y1 = ep7.s1(e53Var.a).j1(ug7.C1(e53Var.X1));
                        e53Var.dismiss();
                        return;
                    default:
                        e53Var.Y1 = ep7.s1(e53Var.a).j1(ug7.C1(e53Var.X1));
                        e53Var.W1 = true;
                        e53Var.dismiss();
                        return;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final e53 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                e53 e53Var = this.b;
                switch (b) {
                    case 0:
                        e53Var.Y1 = ep7.s1(e53Var.a).j1(ug7.C1(e53Var.X1));
                        e53Var.dismiss();
                        return;
                    default:
                        e53Var.Y1 = ep7.s1(e53Var.a).j1(ug7.C1(e53Var.X1));
                        e53Var.W1 = true;
                        e53Var.dismiss();
                        return;
                }
            }
        });
        bn9 bn9Var = this.m1;
        int i3 = this.v0;
        bn9Var.setPadding(i3, 0, i3, cm.M(120.0f));
        this.m1.setOnItemClickListener(new t(this, (byte) 18));
        D();
        R0();
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        return new d53(this);
    }

    @Override
    public final void C() {
        super.C();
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
    public final CharSequence E0() {
        if (this.V1) {
            return on6.M0(2131744427, null);
        }
        return on6.M0(2131744424, null);
    }
}
