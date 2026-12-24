package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;
public final class m29 extends ona {
    public final n29 h;

    public m29(n29 n29Var, Context context, k0c k0cVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.h = n29Var;
        this.f = znc.t0;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        xu2.r(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (wi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        r1c.X(textView, p0c.F6, k0cVar);
        if (wi6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(textView, o6f.t(-1, -2, i2 | 48, 21, 15, 21, 0));
        ud6 ud6Var = new ud6(context, k0cVar);
        this.b = ud6Var;
        r1c.X(ud6Var, p0c.A6, k0cVar);
        ud6Var.setTextSize(1, 14.0f);
        r1c.G(ud6Var, p0c.D6, k0cVar);
        r1c.C(ud6Var, p0c.E6, k0cVar);
        ud6Var.setMovementMethod(new xl((byte) 0));
        if (wi6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        ud6Var.setGravity(i3);
        if (wi6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        addView(ud6Var, o6f.t(-2, -2, i4, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, o6f.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        for (int i7 = 0; i7 < 2; i7++) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(g0c.f(p0c.xi, 8.0f));
            cdf.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            xu2.s(textView2, p0c.Bi, k0cVar, 1, 14.0f);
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
            linearLayout.addView(textView2, o6f.m(0.5f, 0, 44, i5, i6, 0));
            if (i7 == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final m29 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        m29 m29Var = this.b;
                        switch (b) {
                            case 0:
                                bm.g3(new cm7(m29Var, m29Var.e, (byte) 12));
                                return;
                            default:
                                int i8 = m29Var.e;
                                ProfileActivity profileActivity = m29Var.h.e;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new x8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new lkc(8, null));
                                    return;
                                }
                        }
                    }
                });
            } else {
                this.d = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final m29 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        m29 m29Var = this.b;
                        switch (b) {
                            case 0:
                                bm.g3(new cm7(m29Var, m29Var.e, (byte) 12));
                                return;
                            default:
                                int i8 = m29Var.e;
                                ProfileActivity profileActivity = m29Var.h.e;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new x8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new lkc(8, null));
                                    return;
                                }
                        }
                    }
                });
            }
        }
    }
}
