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
        zt2.s(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (qf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        uub.X(textView, wtb.L6, stbVar);
        if (qf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(textView, sye.t(-1, -2, i2 | 48, 21, 15, 21, 0));
        oa6 oa6Var = new oa6(context, stbVar);
        this.b = oa6Var;
        uub.X(oa6Var, wtb.G6, stbVar);
        oa6Var.setTextSize(1, 14.0f);
        uub.G(oa6Var, wtb.J6, stbVar);
        uub.C(oa6Var, wtb.K6, stbVar);
        oa6Var.setMovementMethod(new ll((byte) 0));
        if (qf6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        oa6Var.setGravity(i3);
        if (qf6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        addView(oa6Var, sye.t(-2, -2, i4, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, sye.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        for (int i7 = 0; i7 < 2; i7++) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(otb.f(wtb.Fi, 8.0f));
            d5f.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            zt2.t(textView2, wtb.Ji, stbVar, 1, 14.0f);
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
                                pl.e3(new oi7(fx8Var, fx8Var.e, (byte) 10));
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
                                pl.e3(new oi7(fx8Var, fx8Var.e, (byte) 10));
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
