package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;
public final class ly8 extends aja {
    public final my8 h;

    public ly8(my8 my8Var, Context context, hvb hvbVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.h = my8Var;
        this.f = nic.t0;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        zt2.s(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (ag6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        jwb.X(textView, lvb.L6, hvbVar);
        if (ag6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(textView, j0f.t(-1, -2, i2 | 48, 21, 15, 21, 0));
        ya6 ya6Var = new ya6(context, hvbVar);
        this.b = ya6Var;
        jwb.X(ya6Var, lvb.G6, hvbVar);
        ya6Var.setTextSize(1, 14.0f);
        jwb.G(ya6Var, lvb.J6, hvbVar);
        jwb.C(ya6Var, lvb.K6, hvbVar);
        ya6Var.setMovementMethod(new ll((byte) 0));
        if (ag6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        ya6Var.setGravity(i3);
        if (ag6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        addView(ya6Var, j0f.t(-2, -2, i4, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, j0f.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        for (int i7 = 0; i7 < 2; i7++) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(dvb.f(lvb.Fi, 8.0f));
            x6f.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            tg4.x(textView2, lvb.Ji, hvbVar, 1, 14.0f);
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
            linearLayout.addView(textView2, j0f.m(0.5f, 0, 44, i5, i6, 0));
            if (i7 == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final ly8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        ly8 ly8Var = this.b;
                        switch (b) {
                            case 0:
                                pl.e3(new yi7(ly8Var, ly8Var.e, (byte) 12));
                                return;
                            default:
                                int i8 = ly8Var.e;
                                ProfileActivity profileActivity = ly8Var.h.e;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new v8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new efc(8, null));
                                    return;
                                }
                        }
                    }
                });
            } else {
                this.d = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final ly8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        ly8 ly8Var = this.b;
                        switch (b) {
                            case 0:
                                pl.e3(new yi7(ly8Var, ly8Var.e, (byte) 12));
                                return;
                            default:
                                int i8 = ly8Var.e;
                                ProfileActivity profileActivity = ly8Var.h.e;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new v8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new efc(8, null));
                                    return;
                                }
                        }
                    }
                });
            }
        }
    }
}
