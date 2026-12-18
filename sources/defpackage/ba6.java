package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ba6 implements Runnable {
    public final byte a;
    public final ra6 b;
    public final ca4 c;

    public ba6(ra6 ra6Var, ca4 ca4Var, byte b) {
        this.a = b;
        this.b = ra6Var;
        this.c = ca4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final ca4 ca4Var = this.c;
        final ra6 ra6Var = this.b;
        switch (b) {
            case 0:
                ra6Var.m0(ca4Var);
                return;
            case 1:
                ca4Var.m();
                ra6Var.n0(ca4Var, true);
                return;
            default:
                LinearLayout linearLayout = new LinearLayout(ra6Var.getContext());
                linearLayout.setOrientation(0);
                TextView textView = new TextView(ra6Var.getContext());
                int i = j6c.y8;
                r96 r96Var = ra6Var.u1;
                m7c.X(textView, i, r96Var);
                textView.setBackground(j6c.K0(false));
                textView.setGravity(16);
                textView.setPadding(cm.M(16.0f), 0, cm.M(14.0f), 0);
                textView.setTextSize(1, 14.0f);
                textView.setTag(0);
                textView.setText(on6.M0(2131747278, null));
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b2 = r3;
                        ca4 ca4Var2 = ca4Var;
                        ra6 ra6Var2 = ra6Var;
                        switch (b2) {
                            case 0:
                                ra6Var2.m0(ca4Var2);
                                o8 o8Var = ra6Var2.v1;
                                if (o8Var != null && o8Var.isShowing()) {
                                    ra6Var2.v1.d(true);
                                    return;
                                }
                                return;
                            default:
                                ((olb) ca4Var2).r(true);
                                o8 o8Var2 = ra6Var2.v1;
                                if (o8Var2 != null && o8Var2.isShowing()) {
                                    ra6Var2.v1.d(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.addView(textView, zdf.o(-2, 48));
                if (ca4Var instanceof b4c) {
                    TextView textView2 = new TextView(ra6Var.getContext());
                    m7c.X(textView2, i, r96Var);
                    textView2.setBackground(j6c.K0(false));
                    textView2.setGravity(16);
                    textView2.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setEllipsize(truncateAt);
                    textView2.setTag(1);
                    textView2.setText(on6.M0(2131747276, null));
                    textView2.setOnClickListener(new q96(ra6Var, (byte) 2));
                    linearLayout.addView(textView2, zdf.o(-2, 48));
                }
                if (ca4Var instanceof olb) {
                    TextView textView3 = new TextView(ra6Var.getContext());
                    m7c.X(textView3, i, r96Var);
                    textView3.setBackgroundDrawable(j6c.K0(false));
                    textView3.setGravity(16);
                    textView3.setEllipsize(truncateAt);
                    textView3.setPadding(cm.M(14.0f), 0, cm.M(16.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(on6.M0(2131750644, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r3;
                            ca4 ca4Var2 = ca4Var;
                            ra6 ra6Var2 = ra6Var;
                            switch (b2) {
                                case 0:
                                    ra6Var2.m0(ca4Var2);
                                    o8 o8Var = ra6Var2.v1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        ra6Var2.v1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    ((olb) ca4Var2).r(true);
                                    o8 o8Var2 = ra6Var2.v1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        ra6Var2.v1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, zdf.o(-2, 48));
                }
                if (!(ca4Var instanceof ep8) && !(ca4Var instanceof pe1)) {
                    TextView textView4 = new TextView(ra6Var.getContext());
                    m7c.X(textView4, i, r96Var);
                    textView4.setBackgroundDrawable(j6c.K0(false));
                    textView4.setGravity(16);
                    textView4.setEllipsize(truncateAt);
                    textView4.setPadding(cm.M(14.0f), 0, cm.M(16.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(on6.M0(2131747277, null));
                    textView4.setOnClickListener(new q96(ra6Var, (byte) 3));
                    linearLayout.addView(textView4, zdf.o(-2, 48));
                }
                ra6Var.w1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
