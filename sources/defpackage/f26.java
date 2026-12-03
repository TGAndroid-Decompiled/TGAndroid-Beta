package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class f26 implements Runnable {
    public final byte a;
    public final u26 b;
    public final k64 c;

    public f26(u26 u26Var, k64 k64Var, byte b) {
        this.a = b;
        this.b = u26Var;
        this.c = k64Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final k64 k64Var = this.c;
        final u26 u26Var = this.b;
        switch (b) {
            case 0:
                u26Var.u0(k64Var);
                return;
            case 1:
                k64Var.m();
                u26Var.v0(k64Var, true);
                return;
            default:
                LinearLayout linearLayout = new LinearLayout(u26Var.getContext());
                linearLayout.setOrientation(0);
                TextView textView = new TextView(u26Var.getContext());
                int i = wtb.E8;
                v16 v16Var = u26Var.K1;
                uub.X(textView, i, v16Var);
                textView.setBackground(wtb.L0(false));
                textView.setGravity(16);
                textView.setPadding(pl.M(16.0f), 0, pl.M(14.0f), 0);
                textView.setTextSize(1, 14.0f);
                textView.setTag(0);
                textView.setText(qf6.M0(2131747386, null));
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b2 = r3;
                        k64 k64Var2 = k64Var;
                        u26 u26Var2 = u26Var;
                        switch (b2) {
                            case 0:
                                u26Var2.u0(k64Var2);
                                m8 m8Var = u26Var2.L1;
                                if (m8Var != null && m8Var.isShowing()) {
                                    u26Var2.L1.d(true);
                                    return;
                                }
                                return;
                            default:
                                ((q9b) k64Var2).r(true);
                                m8 m8Var2 = u26Var2.L1;
                                if (m8Var2 != null && m8Var2.isShowing()) {
                                    u26Var2.L1.d(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.addView(textView, sye.o(-2, 48));
                if (k64Var instanceof qrb) {
                    TextView textView2 = new TextView(u26Var.getContext());
                    uub.X(textView2, i, v16Var);
                    textView2.setBackground(wtb.L0(false));
                    textView2.setGravity(16);
                    textView2.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setEllipsize(truncateAt);
                    textView2.setTag(1);
                    textView2.setText(qf6.M0(2131747384, null));
                    textView2.setOnClickListener(new u16(u26Var, (byte) 2));
                    linearLayout.addView(textView2, sye.o(-2, 48));
                }
                if (k64Var instanceof q9b) {
                    TextView textView3 = new TextView(u26Var.getContext());
                    uub.X(textView3, i, v16Var);
                    textView3.setBackgroundDrawable(wtb.L0(false));
                    textView3.setGravity(16);
                    textView3.setEllipsize(truncateAt);
                    textView3.setPadding(pl.M(14.0f), 0, pl.M(16.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(qf6.M0(2131750642, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r3;
                            k64 k64Var2 = k64Var;
                            u26 u26Var2 = u26Var;
                            switch (b2) {
                                case 0:
                                    u26Var2.u0(k64Var2);
                                    m8 m8Var = u26Var2.L1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        u26Var2.L1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    ((q9b) k64Var2).r(true);
                                    m8 m8Var2 = u26Var2.L1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        u26Var2.L1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, sye.o(-2, 48));
                }
                if (!(k64Var instanceof we8) && !(k64Var instanceof ld1)) {
                    TextView textView4 = new TextView(u26Var.getContext());
                    uub.X(textView4, i, v16Var);
                    textView4.setBackgroundDrawable(wtb.L0(false));
                    textView4.setGravity(16);
                    textView4.setEllipsize(truncateAt);
                    textView4.setPadding(pl.M(14.0f), 0, pl.M(16.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(qf6.M0(2131747385, null));
                    textView4.setOnClickListener(new u16(u26Var, (byte) 3));
                    linearLayout.addView(textView4, sye.o(-2, 48));
                }
                u26Var.M1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
