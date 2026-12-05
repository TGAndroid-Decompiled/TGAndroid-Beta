package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class o26 implements Runnable {
    public final byte a;
    public final d36 b;
    public final j64 c;

    public o26(d36 d36Var, j64 j64Var, byte b) {
        this.a = b;
        this.b = d36Var;
        this.c = j64Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final j64 j64Var = this.c;
        final d36 d36Var = this.b;
        switch (b) {
            case 0:
                d36Var.u0(j64Var);
                return;
            case 1:
                j64Var.m();
                d36Var.v0(j64Var, true);
                return;
            default:
                LinearLayout linearLayout = new LinearLayout(d36Var.getContext());
                linearLayout.setOrientation(0);
                TextView textView = new TextView(d36Var.getContext());
                int i = lvb.E8;
                e26 e26Var = d36Var.K1;
                jwb.X(textView, i, e26Var);
                textView.setBackground(lvb.L0(false));
                textView.setGravity(16);
                textView.setPadding(pl.M(16.0f), 0, pl.M(14.0f), 0);
                textView.setTextSize(1, 14.0f);
                textView.setTag(0);
                textView.setText(ag6.M0(2131747346, null));
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b2 = r3;
                        j64 j64Var2 = j64Var;
                        d36 d36Var2 = d36Var;
                        switch (b2) {
                            case 0:
                                d36Var2.u0(j64Var2);
                                n8 n8Var = d36Var2.L1;
                                if (n8Var != null && n8Var.isShowing()) {
                                    d36Var2.L1.d(true);
                                    return;
                                }
                                return;
                            default:
                                ((dbb) j64Var2).r(true);
                                n8 n8Var2 = d36Var2.L1;
                                if (n8Var2 != null && n8Var2.isShowing()) {
                                    d36Var2.L1.d(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.addView(textView, j0f.o(-2, 48));
                if (j64Var instanceof dtb) {
                    TextView textView2 = new TextView(d36Var.getContext());
                    jwb.X(textView2, i, e26Var);
                    textView2.setBackground(lvb.L0(false));
                    textView2.setGravity(16);
                    textView2.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setEllipsize(truncateAt);
                    textView2.setTag(1);
                    textView2.setText(ag6.M0(2131747344, null));
                    textView2.setOnClickListener(new d26(d36Var, (byte) 2));
                    linearLayout.addView(textView2, j0f.o(-2, 48));
                }
                if (j64Var instanceof dbb) {
                    TextView textView3 = new TextView(d36Var.getContext());
                    jwb.X(textView3, i, e26Var);
                    textView3.setBackgroundDrawable(lvb.L0(false));
                    textView3.setGravity(16);
                    textView3.setEllipsize(truncateAt);
                    textView3.setPadding(pl.M(14.0f), 0, pl.M(16.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(ag6.M0(2131750642, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r3;
                            j64 j64Var2 = j64Var;
                            d36 d36Var2 = d36Var;
                            switch (b2) {
                                case 0:
                                    d36Var2.u0(j64Var2);
                                    n8 n8Var = d36Var2.L1;
                                    if (n8Var != null && n8Var.isShowing()) {
                                        d36Var2.L1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    ((dbb) j64Var2).r(true);
                                    n8 n8Var2 = d36Var2.L1;
                                    if (n8Var2 != null && n8Var2.isShowing()) {
                                        d36Var2.L1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, j0f.o(-2, 48));
                }
                if (!(j64Var instanceof eg8) && !(j64Var instanceof ld1)) {
                    TextView textView4 = new TextView(d36Var.getContext());
                    jwb.X(textView4, i, e26Var);
                    textView4.setBackgroundDrawable(lvb.L0(false));
                    textView4.setGravity(16);
                    textView4.setEllipsize(truncateAt);
                    textView4.setPadding(pl.M(14.0f), 0, pl.M(16.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(ag6.M0(2131747345, null));
                    textView4.setOnClickListener(new d26(d36Var, (byte) 3));
                    linearLayout.addView(textView4, j0f.o(-2, 48));
                }
                d36Var.M1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
