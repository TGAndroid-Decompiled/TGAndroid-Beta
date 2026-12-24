package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class i56 implements Runnable {
    public final byte a;
    public final y56 b;
    public final e74 c;

    public i56(y56 y56Var, e74 e74Var, byte b) {
        this.a = b;
        this.b = y56Var;
        this.c = e74Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final e74 e74Var = this.c;
        final y56 y56Var = this.b;
        switch (b) {
            case 0:
                y56Var.n0(e74Var);
                return;
            case 1:
                e74Var.m();
                y56Var.o0(e74Var, true);
                return;
            default:
                LinearLayout linearLayout = new LinearLayout(y56Var.getContext());
                linearLayout.setOrientation(0);
                TextView textView = new TextView(y56Var.getContext());
                int i = p0c.y8;
                y46 y46Var = y56Var.s1;
                r1c.X(textView, i, y46Var);
                textView.setBackground(p0c.L0(false));
                textView.setGravity(16);
                textView.setPadding(bm.M(16.0f), 0, bm.M(14.0f), 0);
                textView.setTextSize(1, 14.0f);
                textView.setTag(0);
                textView.setText(wi6.M0(2131747265, null));
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b2 = r3;
                        e74 e74Var2 = e74Var;
                        y56 y56Var2 = y56Var;
                        switch (b2) {
                            case 0:
                                y56Var2.n0(e74Var2);
                                o8 o8Var = y56Var2.t1;
                                if (o8Var != null && o8Var.isShowing()) {
                                    y56Var2.t1.d(true);
                                    return;
                                }
                                return;
                            default:
                                ((rfb) e74Var2).r(true);
                                o8 o8Var2 = y56Var2.t1;
                                if (o8Var2 != null && o8Var2.isShowing()) {
                                    y56Var2.t1.d(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.addView(textView, o6f.o(-2, 48));
                if (e74Var instanceof hyb) {
                    TextView textView2 = new TextView(y56Var.getContext());
                    r1c.X(textView2, i, y46Var);
                    textView2.setBackground(p0c.L0(false));
                    textView2.setGravity(16);
                    textView2.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setEllipsize(truncateAt);
                    textView2.setTag(1);
                    textView2.setText(wi6.M0(2131747263, null));
                    textView2.setOnClickListener(new x46(y56Var, (byte) 2));
                    linearLayout.addView(textView2, o6f.o(-2, 48));
                }
                if (e74Var instanceof rfb) {
                    TextView textView3 = new TextView(y56Var.getContext());
                    r1c.X(textView3, i, y46Var);
                    textView3.setBackgroundDrawable(p0c.L0(false));
                    textView3.setGravity(16);
                    textView3.setEllipsize(truncateAt);
                    textView3.setPadding(bm.M(14.0f), 0, bm.M(16.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(wi6.M0(2131750641, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r3;
                            e74 e74Var2 = e74Var;
                            y56 y56Var2 = y56Var;
                            switch (b2) {
                                case 0:
                                    y56Var2.n0(e74Var2);
                                    o8 o8Var = y56Var2.t1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        y56Var2.t1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    ((rfb) e74Var2).r(true);
                                    o8 o8Var2 = y56Var2.t1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        y56Var2.t1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, o6f.o(-2, 48));
                }
                if (!(e74Var instanceof dk8) && !(e74Var instanceof vd1)) {
                    TextView textView4 = new TextView(y56Var.getContext());
                    r1c.X(textView4, i, y46Var);
                    textView4.setBackgroundDrawable(p0c.L0(false));
                    textView4.setGravity(16);
                    textView4.setEllipsize(truncateAt);
                    textView4.setPadding(bm.M(14.0f), 0, bm.M(16.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(wi6.M0(2131747264, null));
                    textView4.setOnClickListener(new x46(y56Var, (byte) 3));
                    linearLayout.addView(textView4, o6f.o(-2, 48));
                }
                y56Var.u1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
