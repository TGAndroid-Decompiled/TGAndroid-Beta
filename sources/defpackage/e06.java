package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class e06 implements Runnable {
    public final byte a;
    public final t06 b;
    public final m54 c;

    public e06(t06 t06Var, m54 m54Var, byte b) {
        this.a = b;
        this.b = t06Var;
        this.c = m54Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final m54 m54Var = this.c;
        final t06 t06Var = this.b;
        switch (b) {
            case 0:
                t06Var.s0(m54Var);
                return;
            case 1:
                m54Var.m();
                t06Var.t0(m54Var, true);
                return;
            default:
                LinearLayout linearLayout = new LinearLayout(t06Var.getContext());
                linearLayout.setOrientation(0);
                TextView textView = new TextView(t06Var.getContext());
                int i = brb.E8;
                uz5 uz5Var = t06Var.G1;
                asb.X(textView, i, uz5Var);
                textView.setBackground(brb.L0(false));
                textView.setGravity(16);
                textView.setPadding(hm.L(16.0f), 0, hm.L(14.0f), 0);
                textView.setTextSize(1, 14.0f);
                textView.setTag(0);
                textView.setText(nd6.M0(2131747367, null));
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b2 = r3;
                        m54 m54Var2 = m54Var;
                        t06 t06Var2 = t06Var;
                        switch (b2) {
                            case 0:
                                t06Var2.s0(m54Var2);
                                m8 m8Var = t06Var2.H1;
                                if (m8Var != null && m8Var.isShowing()) {
                                    t06Var2.H1.d(true);
                                    return;
                                }
                                return;
                            default:
                                ((s6b) m54Var2).r(true);
                                m8 m8Var2 = t06Var2.H1;
                                if (m8Var2 != null && m8Var2.isShowing()) {
                                    t06Var2.H1.d(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.addView(textView, dve.o(-2, 48));
                if (m54Var instanceof tob) {
                    TextView textView2 = new TextView(t06Var.getContext());
                    asb.X(textView2, i, uz5Var);
                    textView2.setBackground(brb.L0(false));
                    textView2.setGravity(16);
                    textView2.setPadding(hm.L(16.0f), 0, hm.L(16.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setEllipsize(truncateAt);
                    textView2.setTag(1);
                    textView2.setText(nd6.M0(2131747365, null));
                    textView2.setOnClickListener(new tz5(t06Var, (byte) 2));
                    linearLayout.addView(textView2, dve.o(-2, 48));
                }
                if (m54Var instanceof s6b) {
                    TextView textView3 = new TextView(t06Var.getContext());
                    asb.X(textView3, i, uz5Var);
                    textView3.setBackgroundDrawable(brb.L0(false));
                    textView3.setGravity(16);
                    textView3.setEllipsize(truncateAt);
                    textView3.setPadding(hm.L(14.0f), 0, hm.L(16.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(nd6.M0(2131750618, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r3;
                            m54 m54Var2 = m54Var;
                            t06 t06Var2 = t06Var;
                            switch (b2) {
                                case 0:
                                    t06Var2.s0(m54Var2);
                                    m8 m8Var = t06Var2.H1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        t06Var2.H1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    ((s6b) m54Var2).r(true);
                                    m8 m8Var2 = t06Var2.H1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        t06Var2.H1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, dve.o(-2, 48));
                }
                if (!(m54Var instanceof ec8) && !(m54Var instanceof md1)) {
                    TextView textView4 = new TextView(t06Var.getContext());
                    asb.X(textView4, i, uz5Var);
                    textView4.setBackgroundDrawable(brb.L0(false));
                    textView4.setGravity(16);
                    textView4.setEllipsize(truncateAt);
                    textView4.setPadding(hm.L(14.0f), 0, hm.L(16.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(nd6.M0(2131747366, null));
                    textView4.setOnClickListener(new tz5(t06Var, (byte) 3));
                    linearLayout.addView(textView4, dve.o(-2, 48));
                }
                t06Var.I1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
