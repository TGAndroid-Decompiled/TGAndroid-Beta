package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class d26 implements Runnable {
    public final byte a;
    public final s26 b;
    public final j64 c;

    public d26(s26 s26Var, j64 j64Var, byte b) {
        this.a = b;
        this.b = s26Var;
        this.c = j64Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final j64 j64Var = this.c;
        final s26 s26Var = this.b;
        switch (b) {
            case 0:
                s26Var.u0(j64Var);
                return;
            case 1:
                j64Var.m();
                s26Var.v0(j64Var, true);
                return;
            default:
                LinearLayout linearLayout = new LinearLayout(s26Var.getContext());
                linearLayout.setOrientation(0);
                TextView textView = new TextView(s26Var.getContext());
                int i = wtb.E8;
                t16 t16Var = s26Var.K1;
                uub.X(textView, i, t16Var);
                textView.setBackground(wtb.L0(false));
                textView.setGravity(16);
                textView.setPadding(ol.M(16.0f), 0, ol.M(14.0f), 0);
                textView.setTextSize(1, 14.0f);
                textView.setTag(0);
                textView.setText(of6.M0(2131747386, null));
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b2 = r3;
                        j64 j64Var2 = j64Var;
                        s26 s26Var2 = s26Var;
                        switch (b2) {
                            case 0:
                                s26Var2.u0(j64Var2);
                                m8 m8Var = s26Var2.L1;
                                if (m8Var != null && m8Var.isShowing()) {
                                    s26Var2.L1.d(true);
                                    return;
                                }
                                return;
                            default:
                                ((p9b) j64Var2).r(true);
                                m8 m8Var2 = s26Var2.L1;
                                if (m8Var2 != null && m8Var2.isShowing()) {
                                    s26Var2.L1.d(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.addView(textView, sye.o(-2, 48));
                if (j64Var instanceof prb) {
                    TextView textView2 = new TextView(s26Var.getContext());
                    uub.X(textView2, i, t16Var);
                    textView2.setBackground(wtb.L0(false));
                    textView2.setGravity(16);
                    textView2.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setEllipsize(truncateAt);
                    textView2.setTag(1);
                    textView2.setText(of6.M0(2131747384, null));
                    textView2.setOnClickListener(new s16(s26Var, (byte) 2));
                    linearLayout.addView(textView2, sye.o(-2, 48));
                }
                if (j64Var instanceof p9b) {
                    TextView textView3 = new TextView(s26Var.getContext());
                    uub.X(textView3, i, t16Var);
                    textView3.setBackgroundDrawable(wtb.L0(false));
                    textView3.setGravity(16);
                    textView3.setEllipsize(truncateAt);
                    textView3.setPadding(ol.M(14.0f), 0, ol.M(16.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(of6.M0(2131750642, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r3;
                            j64 j64Var2 = j64Var;
                            s26 s26Var2 = s26Var;
                            switch (b2) {
                                case 0:
                                    s26Var2.u0(j64Var2);
                                    m8 m8Var = s26Var2.L1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        s26Var2.L1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    ((p9b) j64Var2).r(true);
                                    m8 m8Var2 = s26Var2.L1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        s26Var2.L1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, sye.o(-2, 48));
                }
                if (!(j64Var instanceof ve8) && !(j64Var instanceof kd1)) {
                    TextView textView4 = new TextView(s26Var.getContext());
                    uub.X(textView4, i, t16Var);
                    textView4.setBackgroundDrawable(wtb.L0(false));
                    textView4.setGravity(16);
                    textView4.setEllipsize(truncateAt);
                    textView4.setPadding(ol.M(14.0f), 0, ol.M(16.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(of6.M0(2131747385, null));
                    textView4.setOnClickListener(new s16(s26Var, (byte) 3));
                    linearLayout.addView(textView4, sye.o(-2, 48));
                }
                s26Var.M1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
