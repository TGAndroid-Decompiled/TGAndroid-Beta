package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class f56 implements Runnable {
    public final byte a;
    public final u56 b;
    public final o74 c;

    public f56(u56 u56Var, o74 o74Var, byte b) {
        this.a = b;
        this.b = u56Var;
        this.c = o74Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final o74 o74Var = this.c;
        final u56 u56Var = this.b;
        switch (b) {
            case 0:
                u56Var.m0(o74Var);
                return;
            case 1:
                o74Var.m();
                u56Var.n0(o74Var, true);
                return;
            default:
                LinearLayout linearLayout = new LinearLayout(u56Var.getContext());
                linearLayout.setOrientation(0);
                TextView textView = new TextView(u56Var.getContext());
                int i = yle.y8;
                v46 v46Var = u56Var.v1;
                ane.X(textView, i, v46Var);
                textView.setBackground(yle.L0(false));
                textView.setGravity(16);
                textView.setPadding(nm.M(16.0f), 0, nm.M(14.0f), 0);
                textView.setTextSize(1, 14.0f);
                textView.setTag(0);
                textView.setText(fj6.M0(2131747204, null));
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b2 = r3;
                        o74 o74Var2 = o74Var;
                        u56 u56Var2 = u56Var;
                        switch (b2) {
                            case 0:
                                u56Var2.m0(o74Var2);
                                m8 m8Var = u56Var2.w1;
                                if (m8Var != null && m8Var.isShowing()) {
                                    u56Var2.w1.d(true);
                                    return;
                                }
                                return;
                            default:
                                ((qdb) o74Var2).r(true);
                                m8 m8Var2 = u56Var2.w1;
                                if (m8Var2 != null && m8Var2.isShowing()) {
                                    u56Var2.w1.d(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.addView(textView, euh.o(-2, 48));
                if (o74Var instanceof pje) {
                    TextView textView2 = new TextView(u56Var.getContext());
                    ane.X(textView2, i, v46Var);
                    textView2.setBackground(yle.L0(false));
                    textView2.setGravity(16);
                    textView2.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setEllipsize(truncateAt);
                    textView2.setTag(1);
                    textView2.setText(fj6.M0(2131747202, null));
                    textView2.setOnClickListener(new u46(u56Var, (byte) 2));
                    linearLayout.addView(textView2, euh.o(-2, 48));
                }
                if (o74Var instanceof qdb) {
                    TextView textView3 = new TextView(u56Var.getContext());
                    ane.X(textView3, i, v46Var);
                    textView3.setBackgroundDrawable(yle.L0(false));
                    textView3.setGravity(16);
                    textView3.setEllipsize(truncateAt);
                    textView3.setPadding(nm.M(14.0f), 0, nm.M(16.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(fj6.M0(2131750608, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r3;
                            o74 o74Var2 = o74Var;
                            u56 u56Var2 = u56Var;
                            switch (b2) {
                                case 0:
                                    u56Var2.m0(o74Var2);
                                    m8 m8Var = u56Var2.w1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        u56Var2.w1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    ((qdb) o74Var2).r(true);
                                    m8 m8Var2 = u56Var2.w1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        u56Var2.w1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, euh.o(-2, 48));
                }
                if (!(o74Var instanceof wj8) && !(o74Var instanceof be1)) {
                    TextView textView4 = new TextView(u56Var.getContext());
                    ane.X(textView4, i, v46Var);
                    textView4.setBackgroundDrawable(yle.L0(false));
                    textView4.setGravity(16);
                    textView4.setEllipsize(truncateAt);
                    textView4.setPadding(nm.M(14.0f), 0, nm.M(16.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(fj6.M0(2131747203, null));
                    textView4.setOnClickListener(new u46(u56Var, (byte) 3));
                    linearLayout.addView(textView4, euh.o(-2, 48));
                }
                u56Var.x1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
