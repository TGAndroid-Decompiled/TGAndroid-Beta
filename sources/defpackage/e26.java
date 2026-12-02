package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class e26 implements Runnable {
    public final byte a;
    public final t26 b;
    public final j64 c;

    public e26(t26 t26Var, j64 j64Var, byte b) {
        this.a = b;
        this.b = t26Var;
        this.c = j64Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final j64 j64Var = this.c;
        final t26 t26Var = this.b;
        switch (b) {
            case 0:
                t26Var.u0(j64Var);
                return;
            case 1:
                j64Var.m();
                t26Var.v0(j64Var, true);
                return;
            default:
                LinearLayout linearLayout = new LinearLayout(t26Var.getContext());
                linearLayout.setOrientation(0);
                TextView textView = new TextView(t26Var.getContext());
                int i = xtb.E8;
                u16 u16Var = t26Var.K1;
                vub.X(textView, i, u16Var);
                textView.setBackground(xtb.L0(false));
                textView.setGravity(16);
                textView.setPadding(ol.M(16.0f), 0, ol.M(14.0f), 0);
                textView.setTextSize(1, 14.0f);
                textView.setTag(0);
                textView.setText(pf6.M0(2131747386, null));
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b2 = r3;
                        j64 j64Var2 = j64Var;
                        t26 t26Var2 = t26Var;
                        switch (b2) {
                            case 0:
                                t26Var2.u0(j64Var2);
                                m8 m8Var = t26Var2.L1;
                                if (m8Var != null && m8Var.isShowing()) {
                                    t26Var2.L1.d(true);
                                    return;
                                }
                                return;
                            default:
                                ((q9b) j64Var2).r(true);
                                m8 m8Var2 = t26Var2.L1;
                                if (m8Var2 != null && m8Var2.isShowing()) {
                                    t26Var2.L1.d(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.addView(textView, tye.o(-2, 48));
                if (j64Var instanceof qrb) {
                    TextView textView2 = new TextView(t26Var.getContext());
                    vub.X(textView2, i, u16Var);
                    textView2.setBackground(xtb.L0(false));
                    textView2.setGravity(16);
                    textView2.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setEllipsize(truncateAt);
                    textView2.setTag(1);
                    textView2.setText(pf6.M0(2131747384, null));
                    textView2.setOnClickListener(new t16(t26Var, (byte) 2));
                    linearLayout.addView(textView2, tye.o(-2, 48));
                }
                if (j64Var instanceof q9b) {
                    TextView textView3 = new TextView(t26Var.getContext());
                    vub.X(textView3, i, u16Var);
                    textView3.setBackgroundDrawable(xtb.L0(false));
                    textView3.setGravity(16);
                    textView3.setEllipsize(truncateAt);
                    textView3.setPadding(ol.M(14.0f), 0, ol.M(16.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(pf6.M0(2131750642, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r3;
                            j64 j64Var2 = j64Var;
                            t26 t26Var2 = t26Var;
                            switch (b2) {
                                case 0:
                                    t26Var2.u0(j64Var2);
                                    m8 m8Var = t26Var2.L1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        t26Var2.L1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    ((q9b) j64Var2).r(true);
                                    m8 m8Var2 = t26Var2.L1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        t26Var2.L1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, tye.o(-2, 48));
                }
                if (!(j64Var instanceof we8) && !(j64Var instanceof kd1)) {
                    TextView textView4 = new TextView(t26Var.getContext());
                    vub.X(textView4, i, u16Var);
                    textView4.setBackgroundDrawable(xtb.L0(false));
                    textView4.setGravity(16);
                    textView4.setEllipsize(truncateAt);
                    textView4.setPadding(ol.M(14.0f), 0, ol.M(16.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(pf6.M0(2131747385, null));
                    textView4.setOnClickListener(new t16(t26Var, (byte) 3));
                    linearLayout.addView(textView4, tye.o(-2, 48));
                }
                t26Var.M1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
