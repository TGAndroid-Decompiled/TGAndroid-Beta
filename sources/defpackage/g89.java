package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;
public final class g89 extends eua {
    public final h89 h;

    public g89(h89 h89Var, Context context, z6c z6cVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.h = h89Var;
        this.f = yuc.w0;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        yw2.t(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (uo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        f8c.X(textView, d7c.F6, z6cVar);
        if (uo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(textView, eff.t(-1, -2, i2 | 48, 21, 15, 21, 0));
        tj6 tj6Var = new tj6(context, z6cVar);
        this.b = tj6Var;
        f8c.X(tj6Var, d7c.A6, z6cVar);
        tj6Var.setTextSize(1, 14.0f);
        f8c.G(tj6Var, d7c.D6, z6cVar);
        f8c.C(tj6Var, d7c.E6, z6cVar);
        tj6Var.setMovementMethod(new ym((byte) 0));
        if (uo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        tj6Var.setGravity(i3);
        if (uo6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        addView(tj6Var, eff.t(-2, -2, i4, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, eff.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        for (int i7 = 0; i7 < 2; i7++) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(v6c.f(d7c.xi, 8.0f));
            slf.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            pl4.w(textView2, d7c.Bi, z6cVar, 1, 14.0f);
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
            linearLayout.addView(textView2, eff.m(0.5f, 0, 44, i5, i6, 0));
            if (i7 == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final g89 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        g89 g89Var = this.b;
                        switch (b) {
                            case 0:
                                cn.g3(new pr7(g89Var, g89Var.e, (byte) 12));
                                return;
                            default:
                                int i8 = g89Var.e;
                                ProfileActivity profileActivity = g89Var.h.e;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new x8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new lrc(8, null));
                                    return;
                                }
                        }
                    }
                });
            } else {
                this.d = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final g89 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        g89 g89Var = this.b;
                        switch (b) {
                            case 0:
                                cn.g3(new pr7(g89Var, g89Var.e, (byte) 12));
                                return;
                            default:
                                int i8 = g89Var.e;
                                ProfileActivity profileActivity = g89Var.h.e;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new x8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new lrc(8, null));
                                    return;
                                }
                        }
                    }
                });
            }
        }
    }
}
