package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;
public final class uy8 extends lja {
    public final vy8 h;

    public uy8(vy8 vy8Var, Context context, hy8 hy8Var) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.h = vy8Var;
        this.f = uic.t0;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        gu2.s(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (fg6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        qwb.X(textView, svb.L6, hy8Var);
        if (fg6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(textView, n0f.t(-1, -2, i2 | 48, 21, 15, 21, 0));
        db6 db6Var = new db6(context, hy8Var);
        this.b = db6Var;
        qwb.X(db6Var, svb.G6, hy8Var);
        db6Var.setTextSize(1, 14.0f);
        qwb.G(db6Var, svb.J6, hy8Var);
        qwb.C(db6Var, svb.K6, hy8Var);
        db6Var.setMovementMethod(new ql((byte) 0));
        if (fg6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        db6Var.setGravity(i3);
        if (fg6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        addView(db6Var, n0f.t(-2, -2, i4, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, n0f.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        for (int i7 = 0; i7 < 2; i7++) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(jvb.f(svb.Di, 8.0f));
            b7f.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            qwb.X(textView2, svb.Hi, hy8Var);
            textView2.setTextSize(1, 14.0f);
            textView2.setTypeface(ul.o());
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
            linearLayout.addView(textView2, n0f.m(0.5f, 0, 44, i5, i6, 0));
            if (i7 == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final uy8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        uy8 uy8Var = this.b;
                        switch (b) {
                            case 0:
                                ul.e3(new ej7(uy8Var, uy8Var.e, (byte) 12));
                                return;
                            default:
                                int i8 = uy8Var.e;
                                ProfileActivity profileActivity = uy8Var.h.f;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new w8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new lfc(8, null));
                                    return;
                                }
                        }
                    }
                });
            } else {
                this.d = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final uy8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        uy8 uy8Var = this.b;
                        switch (b) {
                            case 0:
                                ul.e3(new ej7(uy8Var, uy8Var.e, (byte) 12));
                                return;
                            default:
                                int i8 = uy8Var.e;
                                ProfileActivity profileActivity = uy8Var.h.f;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new w8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new lfc(8, null));
                                    return;
                                }
                        }
                    }
                });
            }
        }
    }
}
