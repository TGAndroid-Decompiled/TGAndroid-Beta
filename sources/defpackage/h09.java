package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;
public final class h09 extends mka {
    public final i09 h;

    public h09(i09 i09Var, Context context, wie wieVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.h = i09Var;
        this.f = b6f.w0;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        du2.t(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        cke.X(textView, aje.F6, wieVar);
        if (ki6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(textView, nqh.t(-1, -2, i2 | 48, 21, 15, 21, 0));
        kd6 kd6Var = new kd6(context, wieVar);
        this.b = kd6Var;
        cke.X(kd6Var, aje.A6, wieVar);
        kd6Var.setTextSize(1, 14.0f);
        cke.G(kd6Var, aje.D6, wieVar);
        cke.C(kd6Var, aje.E6, wieVar);
        kd6Var.setMovementMethod(new jm((byte) 0));
        if (ki6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        kd6Var.setGravity(i3);
        if (ki6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        addView(kd6Var, nqh.t(-2, -2, i4, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, nqh.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        for (int i7 = 0; i7 < 2; i7++) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(sie.f(aje.xi, 8.0f));
            cxh.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            rh4.w(textView2, aje.Bi, wieVar, 1, 14.0f);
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
            linearLayout.addView(textView2, nqh.m(0.5f, 0, 44, i5, i6, 0));
            if (i7 == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final h09 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        h09 h09Var = this.b;
                        switch (b) {
                            case 0:
                                nm.h3(new sk7(h09Var, h09Var.e, (byte) 12));
                                return;
                            default:
                                int i8 = h09Var.e;
                                ProfileActivity profileActivity = h09Var.h.e;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new v8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new q2f(8, null));
                                    return;
                                }
                        }
                    }
                });
            } else {
                this.d = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final h09 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        h09 h09Var = this.b;
                        switch (b) {
                            case 0:
                                nm.h3(new sk7(h09Var, h09Var.e, (byte) 12));
                                return;
                            default:
                                int i8 = h09Var.e;
                                ProfileActivity profileActivity = h09Var.h.e;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new v8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new q2f(8, null));
                                    return;
                                }
                        }
                    }
                });
            }
        }
    }
}
