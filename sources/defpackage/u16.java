package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class u16 implements Runnable {
    public final byte a;
    public final j26 b;
    public final p54 c;

    public u16(j26 j26Var, p54 p54Var, byte b) {
        this.a = b;
        this.b = j26Var;
        this.c = p54Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final p54 p54Var = this.c;
        final j26 j26Var = this.b;
        switch (b) {
            case 0:
                j26Var.m0(p54Var);
                return;
            case 1:
                p54Var.m();
                j26Var.n0(p54Var, true);
                return;
            default:
                LinearLayout linearLayout = new LinearLayout(j26Var.getContext());
                linearLayout.setOrientation(0);
                TextView textView = new TextView(j26Var.getContext());
                int i = ave.y8;
                k16 k16Var = j26Var.v1;
                bwe.X(textView, i, k16Var);
                textView.setBackground(ave.L0(false));
                textView.setGravity(16);
                textView.setPadding(pm.M(16.0f), 0, pm.M(14.0f), 0);
                textView.setTextSize(1, 14.0f);
                textView.setTag(0);
                textView.setText(rf6.M0(2131747204, null));
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b2 = r3;
                        p54 p54Var2 = p54Var;
                        j26 j26Var2 = j26Var;
                        switch (b2) {
                            case 0:
                                j26Var2.m0(p54Var2);
                                o8 o8Var = j26Var2.w1;
                                if (o8Var != null && o8Var.isShowing()) {
                                    j26Var2.w1.d(true);
                                    return;
                                }
                                return;
                            default:
                                ((p6b) p54Var2).r(true);
                                o8 o8Var2 = j26Var2.w1;
                                if (o8Var2 != null && o8Var2.isShowing()) {
                                    j26Var2.w1.d(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.addView(textView, g2i.o(-2, 48));
                if (p54Var instanceof rse) {
                    TextView textView2 = new TextView(j26Var.getContext());
                    bwe.X(textView2, i, k16Var);
                    textView2.setBackground(ave.L0(false));
                    textView2.setGravity(16);
                    textView2.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setEllipsize(truncateAt);
                    textView2.setTag(1);
                    textView2.setText(rf6.M0(2131747202, null));
                    textView2.setOnClickListener(new j16(j26Var, (byte) 2));
                    linearLayout.addView(textView2, g2i.o(-2, 48));
                }
                if (p54Var instanceof p6b) {
                    TextView textView3 = new TextView(j26Var.getContext());
                    bwe.X(textView3, i, k16Var);
                    textView3.setBackgroundDrawable(ave.L0(false));
                    textView3.setGravity(16);
                    textView3.setEllipsize(truncateAt);
                    textView3.setPadding(pm.M(14.0f), 0, pm.M(16.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(rf6.M0(2131750608, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r3;
                            p54 p54Var2 = p54Var;
                            j26 j26Var2 = j26Var;
                            switch (b2) {
                                case 0:
                                    j26Var2.m0(p54Var2);
                                    o8 o8Var = j26Var2.w1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        j26Var2.w1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    ((p6b) p54Var2).r(true);
                                    o8 o8Var2 = j26Var2.w1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        j26Var2.w1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, g2i.o(-2, 48));
                }
                if (!(p54Var instanceof bf8) && !(p54Var instanceof md1)) {
                    TextView textView4 = new TextView(j26Var.getContext());
                    bwe.X(textView4, i, k16Var);
                    textView4.setBackgroundDrawable(ave.L0(false));
                    textView4.setGravity(16);
                    textView4.setEllipsize(truncateAt);
                    textView4.setPadding(pm.M(14.0f), 0, pm.M(16.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(rf6.M0(2131747203, null));
                    textView4.setOnClickListener(new j16(j26Var, (byte) 3));
                    linearLayout.addView(textView4, g2i.o(-2, 48));
                }
                j26Var.x1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
