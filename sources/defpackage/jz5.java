package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class jz5 implements Runnable {
    public final byte a;
    public final yz5 b;
    public final q44 c;

    public jz5(yz5 yz5Var, q44 q44Var, byte b) {
        this.a = b;
        this.b = yz5Var;
        this.c = q44Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final q44 q44Var = this.c;
        final yz5 yz5Var = this.b;
        switch (b) {
            case 0:
                yz5Var.s0(q44Var);
                return;
            case 1:
                q44Var.m();
                yz5Var.t0(q44Var, true);
                return;
            default:
                LinearLayout linearLayout = new LinearLayout(yz5Var.getContext());
                linearLayout.setOrientation(0);
                TextView textView = new TextView(yz5Var.getContext());
                int i = pqb.E8;
                zy5 zy5Var = yz5Var.A1;
                nrb.X(textView, i, zy5Var);
                textView.setBackground(pqb.L0(false));
                textView.setGravity(16);
                textView.setPadding(gl.M(16.0f), 0, gl.M(14.0f), 0);
                textView.setTextSize(1, 14.0f);
                textView.setTag(0);
                textView.setText(sc6.M0(2131747391, null));
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b2 = r3;
                        q44 q44Var2 = q44Var;
                        yz5 yz5Var2 = yz5Var;
                        switch (b2) {
                            case 0:
                                yz5Var2.s0(q44Var2);
                                m8 m8Var = yz5Var2.B1;
                                if (m8Var != null && m8Var.isShowing()) {
                                    yz5Var2.B1.d(true);
                                    return;
                                }
                                return;
                            default:
                                ((l6b) q44Var2).r(true);
                                m8 m8Var2 = yz5Var2.B1;
                                if (m8Var2 != null && m8Var2.isShowing()) {
                                    yz5Var2.B1.d(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.addView(textView, que.o(-2, 48));
                if (q44Var instanceof hob) {
                    TextView textView2 = new TextView(yz5Var.getContext());
                    nrb.X(textView2, i, zy5Var);
                    textView2.setBackground(pqb.L0(false));
                    textView2.setGravity(16);
                    textView2.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setEllipsize(truncateAt);
                    textView2.setTag(1);
                    textView2.setText(sc6.M0(2131747389, null));
                    textView2.setOnClickListener(new yy5(yz5Var, (byte) 2));
                    linearLayout.addView(textView2, que.o(-2, 48));
                }
                if (q44Var instanceof l6b) {
                    TextView textView3 = new TextView(yz5Var.getContext());
                    nrb.X(textView3, i, zy5Var);
                    textView3.setBackgroundDrawable(pqb.L0(false));
                    textView3.setGravity(16);
                    textView3.setEllipsize(truncateAt);
                    textView3.setPadding(gl.M(14.0f), 0, gl.M(16.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(sc6.M0(2131750642, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r3;
                            q44 q44Var2 = q44Var;
                            yz5 yz5Var2 = yz5Var;
                            switch (b2) {
                                case 0:
                                    yz5Var2.s0(q44Var2);
                                    m8 m8Var = yz5Var2.B1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        yz5Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    ((l6b) q44Var2).r(true);
                                    m8 m8Var2 = yz5Var2.B1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        yz5Var2.B1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, que.o(-2, 48));
                }
                if (!(q44Var instanceof vb8) && !(q44Var instanceof mc1)) {
                    TextView textView4 = new TextView(yz5Var.getContext());
                    nrb.X(textView4, i, zy5Var);
                    textView4.setBackgroundDrawable(pqb.L0(false));
                    textView4.setGravity(16);
                    textView4.setEllipsize(truncateAt);
                    textView4.setPadding(gl.M(14.0f), 0, gl.M(16.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(sc6.M0(2131747390, null));
                    textView4.setOnClickListener(new yy5(yz5Var, (byte) 3));
                    linearLayout.addView(textView4, que.o(-2, 48));
                }
                yz5Var.C1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
