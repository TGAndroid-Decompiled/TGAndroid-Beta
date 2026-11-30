package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;
public final class bu8 extends tea {
    public final cu8 h;

    public bu8(cu8 cu8Var, Context context, kqb kqbVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.h = cu8Var;
        this.f = pdc.t0;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        ks2.t(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (sc6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        nrb.X(textView, pqb.L6, kqbVar);
        if (sc6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(textView, que.t(-1, -2, i2 | 48, 21, 15, 21, 0));
        s76 s76Var = new s76(context, kqbVar);
        this.b = s76Var;
        nrb.X(s76Var, pqb.G6, kqbVar);
        s76Var.setTextSize(1, 14.0f);
        nrb.G(s76Var, pqb.J6, kqbVar);
        nrb.C(s76Var, pqb.K6, kqbVar);
        s76Var.setMovementMethod(new cl((byte) 0));
        if (sc6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        s76Var.setGravity(i3);
        if (sc6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        addView(s76Var, que.t(-2, -2, i4, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, que.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        for (int i7 = 0; i7 < 2; i7++) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(gqb.f(pqb.Fi, 8.0f));
            g1f.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            me4.w(textView2, pqb.Ji, kqbVar, 1, 14.0f);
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
            linearLayout.addView(textView2, que.m(0.5f, 0, 44, i5, i6, 0));
            if (i7 == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final bu8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        bu8 bu8Var = this.b;
                        switch (b) {
                            case 0:
                                gl.d3(new vf7(bu8Var, bu8Var.e, (byte) 10));
                                return;
                            default:
                                int i8 = bu8Var.e;
                                ProfileActivity profileActivity = bu8Var.h.e;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new u8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new gac(8, null));
                                    return;
                                }
                        }
                    }
                });
            } else {
                this.d = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final bu8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        bu8 bu8Var = this.b;
                        switch (b) {
                            case 0:
                                gl.d3(new vf7(bu8Var, bu8Var.e, (byte) 10));
                                return;
                            default:
                                int i8 = bu8Var.e;
                                ProfileActivity profileActivity = bu8Var.h.e;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new u8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new gac(8, null));
                                    return;
                                }
                        }
                    }
                });
            }
        }
    }
}
