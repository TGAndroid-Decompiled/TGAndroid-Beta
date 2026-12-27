package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class bb6 implements Runnable {
    public final byte a;
    public final rb6 b;
    public final db4 c;

    public bb6(rb6 rb6Var, db4 db4Var, byte b) {
        this.a = b;
        this.b = rb6Var;
        this.c = db4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final db4 db4Var = this.c;
        final rb6 rb6Var = this.b;
        switch (b) {
            case 0:
                rb6Var.n0(db4Var);
                return;
            case 1:
                db4Var.m();
                rb6Var.o0(db4Var, true);
                return;
            default:
                LinearLayout linearLayout = new LinearLayout(rb6Var.getContext());
                linearLayout.setOrientation(0);
                TextView textView = new TextView(rb6Var.getContext());
                int i = ord.y8;
                ra6 ra6Var = rb6Var.v1;
                qsd.X(textView, i, ra6Var);
                textView.setBackground(ord.L0(false));
                textView.setGravity(16);
                textView.setPadding(an.M(16.0f), 0, an.M(14.0f), 0);
                textView.setTextSize(1, 14.0f);
                textView.setTag(0);
                textView.setText(qo6.M0(2131747237, null));
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b2 = r3;
                        db4 db4Var2 = db4Var;
                        rb6 rb6Var2 = rb6Var;
                        switch (b2) {
                            case 0:
                                rb6Var2.n0(db4Var2);
                                o8 o8Var = rb6Var2.w1;
                                if (o8Var != null && o8Var.isShowing()) {
                                    rb6Var2.w1.d(true);
                                    return;
                                }
                                return;
                            default:
                                ((fnb) db4Var2).r(true);
                                o8 o8Var2 = rb6Var2.w1;
                                if (o8Var2 != null && o8Var2.isShowing()) {
                                    rb6Var2.w1.d(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.addView(textView, tzg.o(-2, 48));
                if (db4Var instanceof hpd) {
                    TextView textView2 = new TextView(rb6Var.getContext());
                    qsd.X(textView2, i, ra6Var);
                    textView2.setBackground(ord.L0(false));
                    textView2.setGravity(16);
                    textView2.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setEllipsize(truncateAt);
                    textView2.setTag(1);
                    textView2.setText(qo6.M0(2131747235, null));
                    textView2.setOnClickListener(new qa6(rb6Var, (byte) 2));
                    linearLayout.addView(textView2, tzg.o(-2, 48));
                }
                if (db4Var instanceof fnb) {
                    TextView textView3 = new TextView(rb6Var.getContext());
                    qsd.X(textView3, i, ra6Var);
                    textView3.setBackgroundDrawable(ord.L0(false));
                    textView3.setGravity(16);
                    textView3.setEllipsize(truncateAt);
                    textView3.setPadding(an.M(14.0f), 0, an.M(16.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(qo6.M0(2131750608, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r3;
                            db4 db4Var2 = db4Var;
                            rb6 rb6Var2 = rb6Var;
                            switch (b2) {
                                case 0:
                                    rb6Var2.n0(db4Var2);
                                    o8 o8Var = rb6Var2.w1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        rb6Var2.w1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    ((fnb) db4Var2).r(true);
                                    o8 o8Var2 = rb6Var2.w1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        rb6Var2.w1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, tzg.o(-2, 48));
                }
                if (!(db4Var instanceof nq8) && !(db4Var instanceof jf1)) {
                    TextView textView4 = new TextView(rb6Var.getContext());
                    qsd.X(textView4, i, ra6Var);
                    textView4.setBackgroundDrawable(ord.L0(false));
                    textView4.setGravity(16);
                    textView4.setEllipsize(truncateAt);
                    textView4.setPadding(an.M(14.0f), 0, an.M(16.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(qo6.M0(2131747236, null));
                    textView4.setOnClickListener(new qa6(rb6Var, (byte) 3));
                    linearLayout.addView(textView4, tzg.o(-2, 48));
                }
                rb6Var.x1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
