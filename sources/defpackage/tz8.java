package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;
public final class tz8 extends zja {
    public final uz8 h;

    public tz8(uz8 uz8Var, Context context, ez8 ez8Var) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.h = uz8Var;
        this.f = djc.t0;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        ku2.s(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (jh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        hxb.X(textView, jwb.L6, ez8Var);
        if (jh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(textView, b1f.t(-1, -2, i2 | 48, 21, 15, 21, 0));
        hc6 hc6Var = new hc6(context, ez8Var);
        this.b = hc6Var;
        hxb.X(hc6Var, jwb.G6, ez8Var);
        hc6Var.setTextSize(1, 14.0f);
        hxb.G(hc6Var, jwb.J6, ez8Var);
        hxb.C(hc6Var, jwb.K6, ez8Var);
        hc6Var.setMovementMethod(new wl((byte) 0));
        if (jh6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        hc6Var.setGravity(i3);
        if (jh6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        addView(hc6Var, b1f.t(-2, -2, i4, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, b1f.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        for (int i7 = 0; i7 < 2; i7++) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(awb.f(jwb.Di, 8.0f));
            n7f.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            hxb.X(textView2, jwb.Hi, ez8Var);
            textView2.setTextSize(1, 14.0f);
            textView2.setTypeface(am.o());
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
            linearLayout.addView(textView2, b1f.m(0.5f, 0, 44, i5, i6, 0));
            if (i7 == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final tz8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        tz8 tz8Var = this.b;
                        switch (b) {
                            case 0:
                                am.f3(new jh7(tz8Var, tz8Var.e, (byte) 13));
                                return;
                            default:
                                int i8 = tz8Var.e;
                                ProfileActivity profileActivity = tz8Var.h.f;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new w8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new tfc(8, null));
                                    return;
                                }
                        }
                    }
                });
            } else {
                this.d = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final tz8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        tz8 tz8Var = this.b;
                        switch (b) {
                            case 0:
                                am.f3(new jh7(tz8Var, tz8Var.e, (byte) 13));
                                return;
                            default:
                                int i8 = tz8Var.e;
                                ProfileActivity profileActivity = tz8Var.h.f;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new w8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new tfc(8, null));
                                    return;
                                }
                        }
                    }
                });
            }
        }
    }
}
