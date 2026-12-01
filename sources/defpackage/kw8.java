package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;
public final class kw8 extends aha {
    public final lw8 h;

    public kw8(lw8 lw8Var, Context context, vsb vsbVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.h = lw8Var;
        this.f = yfc.t0;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        et2.s(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        xtb.X(textView, zsb.L6, vsbVar);
        if (ue6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(textView, rxe.t(-1, -2, i2 | 48, 21, 15, 21, 0));
        t96 t96Var = new t96(context, vsbVar);
        this.b = t96Var;
        xtb.X(t96Var, zsb.G6, vsbVar);
        t96Var.setTextSize(1, 14.0f);
        xtb.G(t96Var, zsb.J6, vsbVar);
        xtb.C(t96Var, zsb.K6, vsbVar);
        t96Var.setMovementMethod(new cl((byte) 0));
        if (ue6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        t96Var.setGravity(i3);
        if (ue6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        addView(t96Var, rxe.t(-2, -2, i4, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, rxe.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        for (int i7 = 0; i7 < 2; i7++) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(rsb.f(zsb.Fi, 8.0f));
            c4f.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            nf4.x(textView2, zsb.Ji, vsbVar, 1, 14.0f);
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
            linearLayout.addView(textView2, rxe.m(0.5f, 0, 44, i5, i6, 0));
            if (i7 == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final kw8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        kw8 kw8Var = this.b;
                        switch (b) {
                            case 0:
                                gl.d3(new yh7(kw8Var, kw8Var.e, (byte) 9));
                                return;
                            default:
                                int i8 = kw8Var.e;
                                ProfileActivity profileActivity = kw8Var.h.e;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new u8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new pcc(8, null));
                                    return;
                                }
                        }
                    }
                });
            } else {
                this.d = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final kw8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        kw8 kw8Var = this.b;
                        switch (b) {
                            case 0:
                                gl.d3(new yh7(kw8Var, kw8Var.e, (byte) 9));
                                return;
                            default:
                                int i8 = kw8Var.e;
                                ProfileActivity profileActivity = kw8Var.h.e;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new u8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new pcc(8, null));
                                    return;
                                }
                        }
                    }
                });
            }
        }
    }
}
