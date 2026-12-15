package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;
public final class a19 extends pla {
    public final b19 h;

    public a19(b19 b19Var, Context context, n09 n09Var) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.h = b19Var;
        this.f = ilc.t0;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        zu2.r(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        izb.X(textView, gyb.F6, n09Var);
        if (ki6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(textView, l3f.t(-1, -2, i2 | 48, 21, 15, 21, 0));
        id6 id6Var = new id6(context, n09Var);
        this.b = id6Var;
        izb.X(id6Var, gyb.A6, n09Var);
        id6Var.setTextSize(1, 14.0f);
        izb.G(id6Var, gyb.D6, n09Var);
        izb.C(id6Var, gyb.E6, n09Var);
        id6Var.setMovementMethod(new xl((byte) 0));
        if (ki6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        id6Var.setGravity(i3);
        if (ki6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        addView(id6Var, l3f.t(-2, -2, i4, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, l3f.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        for (int i7 = 0; i7 < 2; i7++) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(yxb.f(gyb.xi, 8.0f));
            v9f.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            izb.X(textView2, gyb.Bi, n09Var);
            textView2.setTextSize(1, 14.0f);
            textView2.setTypeface(bm.o());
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
            linearLayout.addView(textView2, l3f.m(0.5f, 0, 44, i5, i6, 0));
            if (i7 == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final a19 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        a19 a19Var = this.b;
                        switch (b) {
                            case 0:
                                bm.f3(new mi7(a19Var, a19Var.e, (byte) 13));
                                return;
                            default:
                                int i8 = a19Var.e;
                                ProfileActivity profileActivity = a19Var.h.f;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new x8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new xhc(8, null));
                                    return;
                                }
                        }
                    }
                });
            } else {
                this.d = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final a19 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        a19 a19Var = this.b;
                        switch (b) {
                            case 0:
                                bm.f3(new mi7(a19Var, a19Var.e, (byte) 13));
                                return;
                            default:
                                int i8 = a19Var.e;
                                ProfileActivity profileActivity = a19Var.h.f;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new x8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new xhc(8, null));
                                    return;
                                }
                        }
                    }
                });
            }
        }
    }
}
