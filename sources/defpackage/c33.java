package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class c33 extends d01 {
    public final x26 R1;
    public final ArrayList S1;
    public final boolean T1;
    public final boolean U1;
    public final boolean V1;
    public boolean W1;
    public cic X1;
    public p5c Y1;
    public final e Z1;
    public final long a2;

    public c33(e eVar, ArrayList arrayList, long j, x26 x26Var) {
        super(eVar, false);
        boolean z;
        String a0;
        boolean z2;
        String a02;
        tub O0 = gj7.w1(this.a).O0(Long.valueOf(-j));
        this.Z1 = eVar;
        this.a2 = j;
        this.t1 = 0.26f;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.S1 = arrayList2;
        this.R1 = x26Var;
        boolean W = pe2.W(O0);
        this.V1 = W;
        this.X1 = (cic) arrayList2.get(0);
        if (arrayList2.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        this.T1 = z;
        this.U1 = pe2.w(14, O0);
        Context context = this.b.getContext();
        this.b.addView(new ub((byte) 10, context, this), nqh.d(-1, 120.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(nm.o());
        if (W) {
            a0 = ki6.a0(null, null, 2131742900, new Object[0]);
        } else {
            a0 = ki6.a0(null, null, 2131742769, new Object[0]);
        }
        textView.setText(a0);
        cke.X(textView, aje.Bi, null);
        int M = nm.M(8.0f);
        int i = aje.xi;
        int v0 = aje.v0(null, i, false);
        int i2 = aje.X5;
        int p = ro2.p(aje.v0(null, i2, false), 120);
        wu9 h0 = aje.h0(M, M, M, M, v0, p, p);
        yje M2 = cke.M(i);
        yje g = cke.g(i2, 120);
        textView.setBackground(h0);
        cke.j(textView, h0, M2, g, null);
        this.b.addView(textView, nqh.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 60.0f));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(nm.o());
        if (W) {
            z2 = false;
            a02 = ki6.a0(null, null, 2131742907, new Object[0]);
        } else {
            z2 = false;
            a02 = ki6.a0(null, null, 2131742786, new Object[0]);
        }
        textView2.setText(a02);
        textView2.setLetterSpacing(0.025f);
        cke.X(textView2, i, null);
        int M3 = nm.M(8.0f);
        int p2 = ro2.p(aje.v0(null, i, z2), 120);
        wu9 h02 = aje.h0(M3, M3, M3, M3, 0, p2, p2);
        yje g2 = cke.g(i, 120);
        textView2.setBackground(h02);
        cke.j(textView2, h02, null, g2, null);
        this.b.addView(textView2, nqh.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final c33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                c33 c33Var = this.b;
                switch (b) {
                    case 0:
                        c33Var.Y1 = gj7.w1(c33Var.a).n1(xa7.G1(c33Var.X1));
                        c33Var.dismiss();
                        return;
                    default:
                        c33Var.Y1 = gj7.w1(c33Var.a).n1(xa7.G1(c33Var.X1));
                        c33Var.W1 = true;
                        c33Var.dismiss();
                        return;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final c33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                c33 c33Var = this.b;
                switch (b) {
                    case 0:
                        c33Var.Y1 = gj7.w1(c33Var.a).n1(xa7.G1(c33Var.X1));
                        c33Var.dismiss();
                        return;
                    default:
                        c33Var.Y1 = gj7.w1(c33Var.a).n1(xa7.G1(c33Var.X1));
                        c33Var.W1 = true;
                        c33Var.dismiss();
                        return;
                }
            }
        });
        kf9 kf9Var = this.m1;
        int i3 = this.v0;
        kf9Var.setPadding(i3, 0, i3, nm.M(120.0f));
        this.m1.setOnItemClickListener(new t(this, (byte) 19));
        D();
        S0();
    }

    @Override
    public final void C() {
        super.C();
        p5c p5cVar = this.Y1;
        if (p5cVar != null) {
            boolean z = true;
            if (this.S1.size() <= 1) {
                z = false;
            }
            this.R1.a(p5cVar, z, this.W1, false);
        }
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        return new vc(this, (byte) 4);
    }

    @Override
    public final CharSequence F0() {
        if (this.V1) {
            return ki6.M0(2131744356, null);
        }
        return ki6.M0(2131744353, null);
    }
}
