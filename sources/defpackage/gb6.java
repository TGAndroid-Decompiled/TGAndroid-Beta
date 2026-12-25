package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class gb6 implements Runnable {
    public final byte a;
    public final wb6 b;
    public final hb4 c;

    public gb6(wb6 wb6Var, hb4 hb4Var, byte b) {
        this.a = b;
        this.b = wb6Var;
        this.c = hb4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final hb4 hb4Var = this.c;
        final wb6 wb6Var = this.b;
        switch (b) {
            case 0:
                wb6Var.n0(hb4Var);
                return;
            case 1:
                hb4Var.m();
                wb6Var.o0(hb4Var, true);
                return;
            default:
                LinearLayout linearLayout = new LinearLayout(wb6Var.getContext());
                linearLayout.setOrientation(0);
                TextView textView = new TextView(wb6Var.getContext());
                int i = d7c.y8;
                wa6 wa6Var = wb6Var.v1;
                f8c.X(textView, i, wa6Var);
                textView.setBackground(d7c.L0(false));
                textView.setGravity(16);
                textView.setPadding(cn.M(16.0f), 0, cn.M(14.0f), 0);
                textView.setTextSize(1, 14.0f);
                textView.setTag(0);
                textView.setText(uo6.M0(2131747237, null));
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b2 = r3;
                        hb4 hb4Var2 = hb4Var;
                        wb6 wb6Var2 = wb6Var;
                        switch (b2) {
                            case 0:
                                wb6Var2.n0(hb4Var2);
                                o8 o8Var = wb6Var2.w1;
                                if (o8Var != null && o8Var.isShowing()) {
                                    wb6Var2.w1.d(true);
                                    return;
                                }
                                return;
                            default:
                                ((nmb) hb4Var2).r(true);
                                o8 o8Var2 = wb6Var2.w1;
                                if (o8Var2 != null && o8Var2.isShowing()) {
                                    wb6Var2.w1.d(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.addView(textView, eff.o(-2, 48));
                if (hb4Var instanceof w4c) {
                    TextView textView2 = new TextView(wb6Var.getContext());
                    f8c.X(textView2, i, wa6Var);
                    textView2.setBackground(d7c.L0(false));
                    textView2.setGravity(16);
                    textView2.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setEllipsize(truncateAt);
                    textView2.setTag(1);
                    textView2.setText(uo6.M0(2131747235, null));
                    textView2.setOnClickListener(new va6(wb6Var, (byte) 2));
                    linearLayout.addView(textView2, eff.o(-2, 48));
                }
                if (hb4Var instanceof nmb) {
                    TextView textView3 = new TextView(wb6Var.getContext());
                    f8c.X(textView3, i, wa6Var);
                    textView3.setBackgroundDrawable(d7c.L0(false));
                    textView3.setGravity(16);
                    textView3.setEllipsize(truncateAt);
                    textView3.setPadding(cn.M(14.0f), 0, cn.M(16.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(uo6.M0(2131750608, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r3;
                            hb4 hb4Var2 = hb4Var;
                            wb6 wb6Var2 = wb6Var;
                            switch (b2) {
                                case 0:
                                    wb6Var2.n0(hb4Var2);
                                    o8 o8Var = wb6Var2.w1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        wb6Var2.w1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    ((nmb) hb4Var2).r(true);
                                    o8 o8Var2 = wb6Var2.w1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        wb6Var2.w1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, eff.o(-2, 48));
                }
                if (!(hb4Var instanceof sp8) && !(hb4Var instanceof nf1)) {
                    TextView textView4 = new TextView(wb6Var.getContext());
                    f8c.X(textView4, i, wa6Var);
                    textView4.setBackgroundDrawable(d7c.L0(false));
                    textView4.setGravity(16);
                    textView4.setEllipsize(truncateAt);
                    textView4.setPadding(cn.M(14.0f), 0, cn.M(16.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(uo6.M0(2131747236, null));
                    textView4.setOnClickListener(new va6(wb6Var, (byte) 3));
                    linearLayout.addView(textView4, eff.o(-2, 48));
                }
                wb6Var.x1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
