package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;
public final class r79 extends nta {
    public final s79 h;

    public r79(s79 s79Var, Context context, e79 e79Var) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.h = s79Var;
        this.f = ztc.w0;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        xv2.t(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (on6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        m7c.X(textView, j6c.F6, e79Var);
        if (on6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(textView, zdf.t(-1, -2, i2 | 48, 21, 15, 21, 0));
        mi6 mi6Var = new mi6(context, e79Var);
        this.b = mi6Var;
        m7c.X(mi6Var, j6c.A6, e79Var);
        mi6Var.setTextSize(1, 14.0f);
        m7c.G(mi6Var, j6c.D6, e79Var);
        m7c.C(mi6Var, j6c.E6, e79Var);
        mi6Var.setMovementMethod(new yl((byte) 0));
        if (on6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        mi6Var.setGravity(i3);
        if (on6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        addView(mi6Var, zdf.t(-2, -2, i4, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, zdf.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        for (int i7 = 0; i7 < 2; i7++) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(b6c.f(j6c.xi, 8.0f));
            nkf.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            m7c.X(textView2, j6c.Bi, e79Var);
            textView2.setTextSize(1, 14.0f);
            textView2.setTypeface(cm.o());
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
            linearLayout.addView(textView2, zdf.m(0.5f, 0, 44, i5, i6, 0));
            if (i7 == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final r79 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        r79 r79Var = this.b;
                        switch (b) {
                            case 0:
                                cm.f3(new do7(r79Var, r79Var.e, (byte) 13));
                                return;
                            default:
                                int i8 = r79Var.e;
                                ProfileActivity profileActivity = r79Var.h.f;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new x8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new mqc(8, null));
                                    return;
                                }
                        }
                    }
                });
            } else {
                this.d = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final r79 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        r79 r79Var = this.b;
                        switch (b) {
                            case 0:
                                cm.f3(new do7(r79Var, r79Var.e, (byte) 13));
                                return;
                            default:
                                int i8 = r79Var.e;
                                ProfileActivity profileActivity = r79Var.h.f;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new x8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new mqc(8, null));
                                    return;
                                }
                        }
                    }
                });
            }
        }
    }
}
