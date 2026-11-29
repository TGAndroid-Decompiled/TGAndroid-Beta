package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;
public final class ku8 extends zea {
    public final lu8 h;

    public ku8(lu8 lu8Var, Context context, wqb wqbVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.h = lu8Var;
        this.f = aec.t0;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        ht2.t(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (nd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        asb.X(textView, brb.L6, wqbVar);
        if (nd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(textView, dve.t(-1, -2, i2 | 48, 21, 15, 21, 0));
        n86 n86Var = new n86(context, wqbVar);
        this.b = n86Var;
        asb.X(n86Var, brb.G6, wqbVar);
        n86Var.setTextSize(1, 14.0f);
        asb.G(n86Var, brb.J6, wqbVar);
        asb.C(n86Var, brb.K6, wqbVar);
        n86Var.setMovementMethod(new dm((byte) 0));
        if (nd6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        n86Var.setGravity(i3);
        if (nd6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        addView(n86Var, dve.t(-2, -2, i4, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, dve.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        for (int i7 = 0; i7 < 2; i7++) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(sqb.f(brb.Fi, 8.0f));
            s1f.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            te4.w(textView2, brb.Ji, wqbVar, 1, 14.0f);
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
            linearLayout.addView(textView2, dve.m(0.5f, 0, 44, i5, i6, 0));
            if (i7 == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final ku8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        ku8 ku8Var = this.b;
                        switch (b) {
                            case 0:
                                hm.c3(new rg7(ku8Var, ku8Var.e, (byte) 9));
                                return;
                            default:
                                int i8 = ku8Var.e;
                                ProfileActivity profileActivity = ku8Var.h.e;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new u8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new rac(8, null));
                                    return;
                                }
                        }
                    }
                });
            } else {
                this.d = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final ku8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        ku8 ku8Var = this.b;
                        switch (b) {
                            case 0:
                                hm.c3(new rg7(ku8Var, ku8Var.e, (byte) 9));
                                return;
                            default:
                                int i8 = ku8Var.e;
                                ProfileActivity profileActivity = ku8Var.h.e;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new u8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new rac(8, null));
                                    return;
                                }
                        }
                    }
                });
            }
        }
    }
}
