package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;
public final class ex8 extends sha {
    public final fx8 h;

    public ex8(fx8 fx8Var, Context context, rtb rtbVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.h = fx8Var;
        this.f = xgc.t0;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        wt2.t(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (of6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        uub.X(textView, wtb.L6, rtbVar);
        if (of6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(textView, sye.t(-1, -2, i2 | 48, 21, 15, 21, 0));
        ma6 ma6Var = new ma6(context, rtbVar);
        this.b = ma6Var;
        uub.X(ma6Var, wtb.G6, rtbVar);
        ma6Var.setTextSize(1, 14.0f);
        uub.G(ma6Var, wtb.J6, rtbVar);
        uub.C(ma6Var, wtb.K6, rtbVar);
        ma6Var.setMovementMethod(new kl((byte) 0));
        if (of6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        ma6Var.setGravity(i3);
        if (of6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        addView(ma6Var, sye.t(-2, -2, i4, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, sye.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        for (int i7 = 0; i7 < 2; i7++) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(ntb.f(wtb.Fi, 8.0f));
            d5f.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            ig4.w(textView2, wtb.Ji, rtbVar, 1, 14.0f);
            if (i7 == 0) {
                i5 = 0;
            } else {
                i5 = 4;
            }
            if (i7 == 0) {
                i6 = 4;
            } else {
                i6 = 0;
            }
            linearLayout.addView(textView2, sye.m(0.5f, 0, 44, i5, i6, 0));
            if (i7 == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final ex8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        ex8 ex8Var = this.b;
                        switch (b) {
                            case 0:
                                ol.d3(new mi7(ex8Var, ex8Var.e, (byte) 10));
                                return;
                            default:
                                int i8 = ex8Var.e;
                                ProfileActivity profileActivity = ex8Var.h.e;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new u8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new odc(8, null));
                                    return;
                                }
                        }
                    }
                });
            } else {
                this.d = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final ex8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        ex8 ex8Var = this.b;
                        switch (b) {
                            case 0:
                                ol.d3(new mi7(ex8Var, ex8Var.e, (byte) 10));
                                return;
                            default:
                                int i8 = ex8Var.e;
                                ProfileActivity profileActivity = ex8Var.h.e;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new u8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new odc(8, null));
                                    return;
                                }
                        }
                    }
                });
            }
        }
    }
}
