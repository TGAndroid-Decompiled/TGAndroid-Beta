package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class m06 implements Runnable {
    public final byte a;
    public final b16 b;
    public final t44 c;

    public m06(b16 b16Var, t44 t44Var, byte b) {
        this.a = b;
        this.b = b16Var;
        this.c = t44Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final t44 t44Var = this.c;
        final b16 b16Var = this.b;
        switch (b) {
            case 0:
                b16Var.s0(t44Var);
                return;
            case 1:
                t44Var.m();
                b16Var.t0(t44Var, true);
                return;
            default:
                LinearLayout linearLayout = new LinearLayout(b16Var.getContext());
                linearLayout.setOrientation(0);
                TextView textView = new TextView(b16Var.getContext());
                int i = xrb.E8;
                c06 c06Var = b16Var.G1;
                vsb.X(textView, i, c06Var);
                textView.setBackground(xrb.L0(false));
                textView.setGravity(16);
                textView.setPadding(hl.M(16.0f), 0, hl.M(14.0f), 0);
                textView.setTextSize(1, 14.0f);
                textView.setTag(0);
                textView.setText(xd6.M0(2131747391, null));
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b2 = r3;
                        t44 t44Var2 = t44Var;
                        b16 b16Var2 = b16Var;
                        switch (b2) {
                            case 0:
                                b16Var2.s0(t44Var2);
                                m8 m8Var = b16Var2.H1;
                                if (m8Var != null && m8Var.isShowing()) {
                                    b16Var2.H1.d(true);
                                    return;
                                }
                                return;
                            default:
                                ((r7b) t44Var2).r(true);
                                m8 m8Var2 = b16Var2.H1;
                                if (m8Var2 != null && m8Var2.isShowing()) {
                                    b16Var2.H1.d(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.addView(textView, rwe.o(-2, 48));
                if (t44Var instanceof ppb) {
                    TextView textView2 = new TextView(b16Var.getContext());
                    vsb.X(textView2, i, c06Var);
                    textView2.setBackground(xrb.L0(false));
                    textView2.setGravity(16);
                    textView2.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setEllipsize(truncateAt);
                    textView2.setTag(1);
                    textView2.setText(xd6.M0(2131747389, null));
                    textView2.setOnClickListener(new b06(b16Var, (byte) 2));
                    linearLayout.addView(textView2, rwe.o(-2, 48));
                }
                if (t44Var instanceof r7b) {
                    TextView textView3 = new TextView(b16Var.getContext());
                    vsb.X(textView3, i, c06Var);
                    textView3.setBackgroundDrawable(xrb.L0(false));
                    textView3.setGravity(16);
                    textView3.setEllipsize(truncateAt);
                    textView3.setPadding(hl.M(14.0f), 0, hl.M(16.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(xd6.M0(2131750642, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r3;
                            t44 t44Var2 = t44Var;
                            b16 b16Var2 = b16Var;
                            switch (b2) {
                                case 0:
                                    b16Var2.s0(t44Var2);
                                    m8 m8Var = b16Var2.H1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        b16Var2.H1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    ((r7b) t44Var2).r(true);
                                    m8 m8Var2 = b16Var2.H1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        b16Var2.H1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, rwe.o(-2, 48));
                }
                if (!(t44Var instanceof cd8) && !(t44Var instanceof nc1)) {
                    TextView textView4 = new TextView(b16Var.getContext());
                    vsb.X(textView4, i, c06Var);
                    textView4.setBackgroundDrawable(xrb.L0(false));
                    textView4.setGravity(16);
                    textView4.setEllipsize(truncateAt);
                    textView4.setPadding(hl.M(14.0f), 0, hl.M(16.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(xd6.M0(2131747390, null));
                    textView4.setOnClickListener(new b06(b16Var, (byte) 3));
                    linearLayout.addView(textView4, rwe.o(-2, 48));
                }
                b16Var.I1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
