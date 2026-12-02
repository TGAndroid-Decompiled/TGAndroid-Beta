package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;
public final class fx8 extends tha {
    public final gx8 h;

    public fx8(gx8 gx8Var, Context context, stb stbVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.h = gx8Var;
        this.f = ygc.t0;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        wt2.t(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (pf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        vub.X(textView, xtb.L6, stbVar);
        if (pf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(textView, tye.t(-1, -2, i2 | 48, 21, 15, 21, 0));
        na6 na6Var = new na6(context, stbVar);
        this.b = na6Var;
        vub.X(na6Var, xtb.G6, stbVar);
        na6Var.setTextSize(1, 14.0f);
        vub.G(na6Var, xtb.J6, stbVar);
        vub.C(na6Var, xtb.K6, stbVar);
        na6Var.setMovementMethod(new kl((byte) 0));
        if (pf6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        na6Var.setGravity(i3);
        if (pf6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        addView(na6Var, tye.t(-2, -2, i4, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, tye.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        for (int i7 = 0; i7 < 2; i7++) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(otb.f(xtb.Fi, 8.0f));
            e5f.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            jg4.w(textView2, xtb.Ji, stbVar, 1, 14.0f);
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
            linearLayout.addView(textView2, tye.m(0.5f, 0, 44, i5, i6, 0));
            if (i7 == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final fx8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        fx8 fx8Var = this.b;
                        switch (b) {
                            case 0:
                                ol.d3(new ni7(fx8Var, fx8Var.e, (byte) 10));
                                return;
                            default:
                                int i8 = fx8Var.e;
                                ProfileActivity profileActivity = fx8Var.h.e;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new u8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new pdc(8, null));
                                    return;
                                }
                        }
                    }
                });
            } else {
                this.d = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final fx8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        fx8 fx8Var = this.b;
                        switch (b) {
                            case 0:
                                ol.d3(new ni7(fx8Var, fx8Var.e, (byte) 10));
                                return;
                            default:
                                int i8 = fx8Var.e;
                                ProfileActivity profileActivity = fx8Var.h.e;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new u8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new pdc(8, null));
                                    return;
                                }
                        }
                    }
                });
            }
        }
    }
}
