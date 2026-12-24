package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;
public final class d99 extends eva {
    public final e99 h;

    public d99(e99 e99Var, Context context, h8c h8cVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.h = e99Var;
        this.f = hwc.w0;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        ax2.t(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (xo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        n9c.X(textView, l8c.F6, h8cVar);
        if (xo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(textView, mgf.t(-1, -2, i2 | 48, 21, 15, 21, 0));
        vj6 vj6Var = new vj6(context, h8cVar);
        this.b = vj6Var;
        n9c.X(vj6Var, l8c.A6, h8cVar);
        vj6Var.setTextSize(1, 14.0f);
        n9c.G(vj6Var, l8c.D6, h8cVar);
        n9c.C(vj6Var, l8c.E6, h8cVar);
        vj6Var.setMovementMethod(new ym((byte) 0));
        if (xo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        vj6Var.setGravity(i3);
        if (xo6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        addView(vj6Var, mgf.t(-2, -2, i4, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, mgf.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        for (int i7 = 0; i7 < 2; i7++) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(d8c.f(l8c.xi, 8.0f));
            anf.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            rl4.w(textView2, l8c.Bi, h8cVar, 1, 14.0f);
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
            linearLayout.addView(textView2, mgf.m(0.5f, 0, 44, i5, i6, 0));
            if (i7 == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final d99 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        d99 d99Var = this.b;
                        switch (b) {
                            case 0:
                                cn.g3(new ds7(d99Var, d99Var.e, (byte) 12));
                                return;
                            default:
                                int i8 = d99Var.e;
                                ProfileActivity profileActivity = d99Var.h.e;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new x8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new usc(8, null));
                                    return;
                                }
                        }
                    }
                });
            } else {
                this.d = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final d99 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        d99 d99Var = this.b;
                        switch (b) {
                            case 0:
                                cn.g3(new ds7(d99Var, d99Var.e, (byte) 12));
                                return;
                            default:
                                int i8 = d99Var.e;
                                ProfileActivity profileActivity = d99Var.h.e;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new x8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new usc(8, null));
                                    return;
                                }
                        }
                    }
                });
            }
        }
    }
}
