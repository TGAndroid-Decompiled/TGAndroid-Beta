package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class u46 implements Runnable {
    public final byte a;
    public final j56 b;
    public final g74 c;

    public u46(j56 j56Var, g74 g74Var, byte b) {
        this.a = b;
        this.b = j56Var;
        this.c = g74Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final g74 g74Var = this.c;
        final j56 j56Var = this.b;
        switch (b) {
            case 0:
                j56Var.m0(g74Var);
                return;
            case 1:
                g74Var.m();
                j56Var.n0(g74Var, true);
                return;
            default:
                LinearLayout linearLayout = new LinearLayout(j56Var.getContext());
                linearLayout.setOrientation(0);
                TextView textView = new TextView(j56Var.getContext());
                int i = cyb.y8;
                k46 k46Var = j56Var.r1;
                ezb.X(textView, i, k46Var);
                textView.setBackground(cyb.K0(false));
                textView.setGravity(16);
                textView.setPadding(bm.M(16.0f), 0, bm.M(14.0f), 0);
                textView.setTextSize(1, 14.0f);
                textView.setTag(0);
                textView.setText(hi6.M0(2131747314, null));
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b2 = r3;
                        g74 g74Var2 = g74Var;
                        j56 j56Var2 = j56Var;
                        switch (b2) {
                            case 0:
                                j56Var2.m0(g74Var2);
                                o8 o8Var = j56Var2.s1;
                                if (o8Var != null && o8Var.isShowing()) {
                                    j56Var2.s1.d(true);
                                    return;
                                }
                                return;
                            default:
                                ((tdb) g74Var2).r(true);
                                o8 o8Var2 = j56Var2.s1;
                                if (o8Var2 != null && o8Var2.isShowing()) {
                                    j56Var2.s1.d(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.addView(textView, h3f.o(-2, 48));
                if (g74Var instanceof wvb) {
                    TextView textView2 = new TextView(j56Var.getContext());
                    ezb.X(textView2, i, k46Var);
                    textView2.setBackground(cyb.K0(false));
                    textView2.setGravity(16);
                    textView2.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setEllipsize(truncateAt);
                    textView2.setTag(1);
                    textView2.setText(hi6.M0(2131747312, null));
                    textView2.setOnClickListener(new j46(j56Var, (byte) 2));
                    linearLayout.addView(textView2, h3f.o(-2, 48));
                }
                if (g74Var instanceof tdb) {
                    TextView textView3 = new TextView(j56Var.getContext());
                    ezb.X(textView3, i, k46Var);
                    textView3.setBackgroundDrawable(cyb.K0(false));
                    textView3.setGravity(16);
                    textView3.setEllipsize(truncateAt);
                    textView3.setPadding(bm.M(14.0f), 0, bm.M(16.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(hi6.M0(2131750644, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r3;
                            g74 g74Var2 = g74Var;
                            j56 j56Var2 = j56Var;
                            switch (b2) {
                                case 0:
                                    j56Var2.m0(g74Var2);
                                    o8 o8Var = j56Var2.s1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        j56Var2.s1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    ((tdb) g74Var2).r(true);
                                    o8 o8Var2 = j56Var2.s1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        j56Var2.s1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, h3f.o(-2, 48));
                }
                if (!(g74Var instanceof li8) && !(g74Var instanceof yd1)) {
                    TextView textView4 = new TextView(j56Var.getContext());
                    ezb.X(textView4, i, k46Var);
                    textView4.setBackgroundDrawable(cyb.K0(false));
                    textView4.setGravity(16);
                    textView4.setEllipsize(truncateAt);
                    textView4.setPadding(bm.M(14.0f), 0, bm.M(16.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(hi6.M0(2131747313, null));
                    textView4.setOnClickListener(new j46(j56Var, (byte) 3));
                    linearLayout.addView(textView4, h3f.o(-2, 48));
                }
                j56Var.t1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
