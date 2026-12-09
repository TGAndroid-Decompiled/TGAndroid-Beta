package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;
public final class c09 extends gka {
    public final d09 h;

    public c09(d09 d09Var, Context context, nz8 nz8Var) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.h = d09Var;
        this.f = njc.t0;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        lu2.s(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (kh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        lxb.X(textView, nwb.L6, nz8Var);
        if (kh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(textView, k1f.t(-1, -2, i2 | 48, 21, 15, 21, 0));
        ic6 ic6Var = new ic6(context, nz8Var);
        this.b = ic6Var;
        lxb.X(ic6Var, nwb.G6, nz8Var);
        ic6Var.setTextSize(1, 14.0f);
        lxb.G(ic6Var, nwb.J6, nz8Var);
        lxb.C(ic6Var, nwb.K6, nz8Var);
        ic6Var.setMovementMethod(new xl((byte) 0));
        if (kh6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        ic6Var.setGravity(i3);
        if (kh6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        addView(ic6Var, k1f.t(-2, -2, i4, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, k1f.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        for (int i7 = 0; i7 < 2; i7++) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(ewb.f(nwb.Di, 8.0f));
            w7f.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            lxb.X(textView2, nwb.Hi, nz8Var);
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
            linearLayout.addView(textView2, k1f.m(0.5f, 0, 44, i5, i6, 0));
            if (i7 == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final c09 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        c09 c09Var = this.b;
                        switch (b) {
                            case 0:
                                bm.f3(new xh7(c09Var, c09Var.e, (byte) 13));
                                return;
                            default:
                                int i8 = c09Var.e;
                                ProfileActivity profileActivity = c09Var.h.f;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new w8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new fgc(8, null));
                                    return;
                                }
                        }
                    }
                });
            } else {
                this.d = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final c09 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        c09 c09Var = this.b;
                        switch (b) {
                            case 0:
                                bm.f3(new xh7(c09Var, c09Var.e, (byte) 13));
                                return;
                            default:
                                int i8 = c09Var.e;
                                ProfileActivity profileActivity = c09Var.h.f;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new w8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new fgc(8, null));
                                    return;
                                }
                        }
                    }
                });
            }
        }
    }
}
