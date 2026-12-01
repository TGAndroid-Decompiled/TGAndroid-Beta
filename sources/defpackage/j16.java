package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class j16 implements Runnable {
    public final byte a;
    public final y16 b;
    public final o54 c;

    public j16(y16 y16Var, o54 o54Var, byte b) {
        this.a = b;
        this.b = y16Var;
        this.c = o54Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final o54 o54Var = this.c;
        final y16 y16Var = this.b;
        switch (b) {
            case 0:
                y16Var.s0(o54Var);
                return;
            case 1:
                o54Var.m();
                y16Var.t0(o54Var, true);
                return;
            default:
                LinearLayout linearLayout = new LinearLayout(y16Var.getContext());
                linearLayout.setOrientation(0);
                TextView textView = new TextView(y16Var.getContext());
                int i = zsb.E8;
                z06 z06Var = y16Var.G1;
                xtb.X(textView, i, z06Var);
                textView.setBackground(zsb.L0(false));
                textView.setGravity(16);
                textView.setPadding(gl.M(16.0f), 0, gl.M(14.0f), 0);
                textView.setTextSize(1, 14.0f);
                textView.setTag(0);
                textView.setText(ue6.M0(2131747391, null));
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b2 = r3;
                        o54 o54Var2 = o54Var;
                        y16 y16Var2 = y16Var;
                        switch (b2) {
                            case 0:
                                y16Var2.s0(o54Var2);
                                m8 m8Var = y16Var2.H1;
                                if (m8Var != null && m8Var.isShowing()) {
                                    y16Var2.H1.d(true);
                                    return;
                                }
                                return;
                            default:
                                ((t8b) o54Var2).r(true);
                                m8 m8Var2 = y16Var2.H1;
                                if (m8Var2 != null && m8Var2.isShowing()) {
                                    y16Var2.H1.d(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.addView(textView, rxe.o(-2, 48));
                if (o54Var instanceof sqb) {
                    TextView textView2 = new TextView(y16Var.getContext());
                    xtb.X(textView2, i, z06Var);
                    textView2.setBackground(zsb.L0(false));
                    textView2.setGravity(16);
                    textView2.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setEllipsize(truncateAt);
                    textView2.setTag(1);
                    textView2.setText(ue6.M0(2131747389, null));
                    textView2.setOnClickListener(new y06(y16Var, (byte) 2));
                    linearLayout.addView(textView2, rxe.o(-2, 48));
                }
                if (o54Var instanceof t8b) {
                    TextView textView3 = new TextView(y16Var.getContext());
                    xtb.X(textView3, i, z06Var);
                    textView3.setBackgroundDrawable(zsb.L0(false));
                    textView3.setGravity(16);
                    textView3.setEllipsize(truncateAt);
                    textView3.setPadding(gl.M(14.0f), 0, gl.M(16.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(ue6.M0(2131750642, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r3;
                            o54 o54Var2 = o54Var;
                            y16 y16Var2 = y16Var;
                            switch (b2) {
                                case 0:
                                    y16Var2.s0(o54Var2);
                                    m8 m8Var = y16Var2.H1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        y16Var2.H1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    ((t8b) o54Var2).r(true);
                                    m8 m8Var2 = y16Var2.H1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        y16Var2.H1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, rxe.o(-2, 48));
                }
                if (!(o54Var instanceof ce8) && !(o54Var instanceof yc1)) {
                    TextView textView4 = new TextView(y16Var.getContext());
                    xtb.X(textView4, i, z06Var);
                    textView4.setBackgroundDrawable(zsb.L0(false));
                    textView4.setGravity(16);
                    textView4.setEllipsize(truncateAt);
                    textView4.setPadding(gl.M(14.0f), 0, gl.M(16.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(ue6.M0(2131747390, null));
                    textView4.setOnClickListener(new y06(y16Var, (byte) 3));
                    linearLayout.addView(textView4, rxe.o(-2, 48));
                }
                y16Var.I1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
