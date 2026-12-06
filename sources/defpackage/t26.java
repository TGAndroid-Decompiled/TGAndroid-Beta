package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class t26 implements Runnable {
    public final byte a;
    public final i36 b;
    public final n64 c;

    public t26(i36 i36Var, n64 n64Var, byte b) {
        this.a = b;
        this.b = i36Var;
        this.c = n64Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final n64 n64Var = this.c;
        final i36 i36Var = this.b;
        switch (b) {
            case 0:
                i36Var.m0(n64Var);
                return;
            case 1:
                n64Var.m();
                i36Var.n0(n64Var, true);
                return;
            default:
                LinearLayout linearLayout = new LinearLayout(i36Var.getContext());
                linearLayout.setOrientation(0);
                TextView textView = new TextView(i36Var.getContext());
                int i = svb.E8;
                j26 j26Var = i36Var.q1;
                qwb.X(textView, i, j26Var);
                textView.setBackground(svb.M0(false));
                textView.setGravity(16);
                textView.setPadding(ul.M(16.0f), 0, ul.M(14.0f), 0);
                textView.setTextSize(1, 14.0f);
                textView.setTag(0);
                textView.setText(fg6.M0(2131747347, null));
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b2 = r3;
                        n64 n64Var2 = n64Var;
                        i36 i36Var2 = i36Var;
                        switch (b2) {
                            case 0:
                                i36Var2.m0(n64Var2);
                                o8 o8Var = i36Var2.r1;
                                if (o8Var != null && o8Var.isShowing()) {
                                    i36Var2.r1.d(true);
                                    return;
                                }
                                return;
                            default:
                                ((mbb) n64Var2).r(true);
                                o8 o8Var2 = i36Var2.r1;
                                if (o8Var2 != null && o8Var2.isShowing()) {
                                    i36Var2.r1.d(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.addView(textView, n0f.o(-2, 48));
                if (n64Var instanceof ktb) {
                    TextView textView2 = new TextView(i36Var.getContext());
                    qwb.X(textView2, i, j26Var);
                    textView2.setBackground(svb.M0(false));
                    textView2.setGravity(16);
                    textView2.setPadding(ul.M(16.0f), 0, ul.M(16.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setEllipsize(truncateAt);
                    textView2.setTag(1);
                    textView2.setText(fg6.M0(2131747345, null));
                    textView2.setOnClickListener(new i26(i36Var, (byte) 2));
                    linearLayout.addView(textView2, n0f.o(-2, 48));
                }
                if (n64Var instanceof mbb) {
                    TextView textView3 = new TextView(i36Var.getContext());
                    qwb.X(textView3, i, j26Var);
                    textView3.setBackgroundDrawable(svb.M0(false));
                    textView3.setGravity(16);
                    textView3.setEllipsize(truncateAt);
                    textView3.setPadding(ul.M(14.0f), 0, ul.M(16.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(fg6.M0(2131750643, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r3;
                            n64 n64Var2 = n64Var;
                            i36 i36Var2 = i36Var;
                            switch (b2) {
                                case 0:
                                    i36Var2.m0(n64Var2);
                                    o8 o8Var = i36Var2.r1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        i36Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    ((mbb) n64Var2).r(true);
                                    o8 o8Var2 = i36Var2.r1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        i36Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, n0f.o(-2, 48));
                }
                if (!(n64Var instanceof lg8) && !(n64Var instanceof qd1)) {
                    TextView textView4 = new TextView(i36Var.getContext());
                    qwb.X(textView4, i, j26Var);
                    textView4.setBackgroundDrawable(svb.M0(false));
                    textView4.setGravity(16);
                    textView4.setEllipsize(truncateAt);
                    textView4.setPadding(ul.M(14.0f), 0, ul.M(16.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(fg6.M0(2131747346, null));
                    textView4.setOnClickListener(new i26(i36Var, (byte) 3));
                    linearLayout.addView(textView4, n0f.o(-2, 48));
                }
                i36Var.s1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
