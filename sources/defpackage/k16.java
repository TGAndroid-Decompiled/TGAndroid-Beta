package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class k16 implements Runnable {
    public final byte a;
    public final z16 b;
    public final p54 c;

    public k16(z16 z16Var, p54 p54Var, byte b) {
        this.a = b;
        this.b = z16Var;
        this.c = p54Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final p54 p54Var = this.c;
        final z16 z16Var = this.b;
        switch (b) {
            case 0:
                z16Var.t0(p54Var);
                return;
            case 1:
                p54Var.m();
                z16Var.u0(p54Var, true);
                return;
            default:
                LinearLayout linearLayout = new LinearLayout(z16Var.getContext());
                linearLayout.setOrientation(0);
                TextView textView = new TextView(z16Var.getContext());
                int i = ctb.E8;
                a16 a16Var = z16Var.G1;
                aub.X(textView, i, a16Var);
                textView.setBackground(ctb.L0(false));
                textView.setGravity(16);
                textView.setPadding(gl.M(16.0f), 0, gl.M(14.0f), 0);
                textView.setTextSize(1, 14.0f);
                textView.setTag(0);
                textView.setText(ve6.M0(2131747391, null));
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b2 = r3;
                        p54 p54Var2 = p54Var;
                        z16 z16Var2 = z16Var;
                        switch (b2) {
                            case 0:
                                z16Var2.t0(p54Var2);
                                m8 m8Var = z16Var2.H1;
                                if (m8Var != null && m8Var.isShowing()) {
                                    z16Var2.H1.d(true);
                                    return;
                                }
                                return;
                            default:
                                ((w8b) p54Var2).r(true);
                                m8 m8Var2 = z16Var2.H1;
                                if (m8Var2 != null && m8Var2.isShowing()) {
                                    z16Var2.H1.d(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.addView(textView, uxe.o(-2, 48));
                if (p54Var instanceof vqb) {
                    TextView textView2 = new TextView(z16Var.getContext());
                    aub.X(textView2, i, a16Var);
                    textView2.setBackground(ctb.L0(false));
                    textView2.setGravity(16);
                    textView2.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setEllipsize(truncateAt);
                    textView2.setTag(1);
                    textView2.setText(ve6.M0(2131747389, null));
                    textView2.setOnClickListener(new z06(z16Var, (byte) 2));
                    linearLayout.addView(textView2, uxe.o(-2, 48));
                }
                if (p54Var instanceof w8b) {
                    TextView textView3 = new TextView(z16Var.getContext());
                    aub.X(textView3, i, a16Var);
                    textView3.setBackgroundDrawable(ctb.L0(false));
                    textView3.setGravity(16);
                    textView3.setEllipsize(truncateAt);
                    textView3.setPadding(gl.M(14.0f), 0, gl.M(16.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(ve6.M0(2131750642, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r3;
                            p54 p54Var2 = p54Var;
                            z16 z16Var2 = z16Var;
                            switch (b2) {
                                case 0:
                                    z16Var2.t0(p54Var2);
                                    m8 m8Var = z16Var2.H1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        z16Var2.H1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    ((w8b) p54Var2).r(true);
                                    m8 m8Var2 = z16Var2.H1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        z16Var2.H1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, uxe.o(-2, 48));
                }
                if (!(p54Var instanceof fe8) && !(p54Var instanceof yc1)) {
                    TextView textView4 = new TextView(z16Var.getContext());
                    aub.X(textView4, i, a16Var);
                    textView4.setBackgroundDrawable(ctb.L0(false));
                    textView4.setGravity(16);
                    textView4.setEllipsize(truncateAt);
                    textView4.setPadding(gl.M(14.0f), 0, gl.M(16.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(ve6.M0(2131747390, null));
                    textView4.setOnClickListener(new z06(z16Var, (byte) 3));
                    linearLayout.addView(textView4, uxe.o(-2, 48));
                }
                z16Var.I1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
