package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class jb6 implements Runnable {
    public final byte a;
    public final zb6 b;
    public final jb4 c;

    public jb6(zb6 zb6Var, jb4 jb4Var, byte b) {
        this.a = b;
        this.b = zb6Var;
        this.c = jb4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final jb4 jb4Var = this.c;
        final zb6 zb6Var = this.b;
        switch (b) {
            case 0:
                zb6Var.m0(jb4Var);
                return;
            case 1:
                jb4Var.m();
                zb6Var.n0(jb4Var, true);
                return;
            default:
                LinearLayout linearLayout = new LinearLayout(zb6Var.getContext());
                linearLayout.setOrientation(0);
                TextView textView = new TextView(zb6Var.getContext());
                int i = l8c.y8;
                za6 za6Var = zb6Var.v1;
                n9c.X(textView, i, za6Var);
                textView.setBackground(l8c.L0(false));
                textView.setGravity(16);
                textView.setPadding(cn.M(16.0f), 0, cn.M(14.0f), 0);
                textView.setTextSize(1, 14.0f);
                textView.setTag(0);
                textView.setText(xo6.M0(2131747234, null));
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b2 = r3;
                        jb4 jb4Var2 = jb4Var;
                        zb6 zb6Var2 = zb6Var;
                        switch (b2) {
                            case 0:
                                zb6Var2.m0(jb4Var2);
                                o8 o8Var = zb6Var2.w1;
                                if (o8Var != null && o8Var.isShowing()) {
                                    zb6Var2.w1.d(true);
                                    return;
                                }
                                return;
                            default:
                                ((mnb) jb4Var2).r(true);
                                o8 o8Var2 = zb6Var2.w1;
                                if (o8Var2 != null && o8Var2.isShowing()) {
                                    zb6Var2.w1.d(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.addView(textView, mgf.o(-2, 48));
                if (jb4Var instanceof d6c) {
                    TextView textView2 = new TextView(zb6Var.getContext());
                    n9c.X(textView2, i, za6Var);
                    textView2.setBackground(l8c.L0(false));
                    textView2.setGravity(16);
                    textView2.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setEllipsize(truncateAt);
                    textView2.setTag(1);
                    textView2.setText(xo6.M0(2131747232, null));
                    textView2.setOnClickListener(new ya6(zb6Var, (byte) 2));
                    linearLayout.addView(textView2, mgf.o(-2, 48));
                }
                if (jb4Var instanceof mnb) {
                    TextView textView3 = new TextView(zb6Var.getContext());
                    n9c.X(textView3, i, za6Var);
                    textView3.setBackgroundDrawable(l8c.L0(false));
                    textView3.setGravity(16);
                    textView3.setEllipsize(truncateAt);
                    textView3.setPadding(cn.M(14.0f), 0, cn.M(16.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(xo6.M0(2131750608, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r3;
                            jb4 jb4Var2 = jb4Var;
                            zb6 zb6Var2 = zb6Var;
                            switch (b2) {
                                case 0:
                                    zb6Var2.m0(jb4Var2);
                                    o8 o8Var = zb6Var2.w1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        zb6Var2.w1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    ((mnb) jb4Var2).r(true);
                                    o8 o8Var2 = zb6Var2.w1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        zb6Var2.w1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, mgf.o(-2, 48));
                }
                if (!(jb4Var instanceof sq8) && !(jb4Var instanceof pf1)) {
                    TextView textView4 = new TextView(zb6Var.getContext());
                    n9c.X(textView4, i, za6Var);
                    textView4.setBackgroundDrawable(l8c.L0(false));
                    textView4.setGravity(16);
                    textView4.setEllipsize(truncateAt);
                    textView4.setPadding(cn.M(14.0f), 0, cn.M(16.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(xo6.M0(2131747233, null));
                    textView4.setOnClickListener(new ya6(zb6Var, (byte) 3));
                    linearLayout.addView(textView4, mgf.o(-2, 48));
                }
                zb6Var.x1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
