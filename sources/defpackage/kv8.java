package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;
public final class kv8 extends zfa {
    public final lv8 h;

    public kv8(lv8 lv8Var, Context context, trb trbVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.h = lv8Var;
        this.f = wec.t0;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        ls2.s(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (xd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        vsb.X(textView, xrb.L6, trbVar);
        if (xd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(textView, rwe.t(-1, -2, i2 | 48, 21, 15, 21, 0));
        v86 v86Var = new v86(context, trbVar);
        this.b = v86Var;
        vsb.X(v86Var, xrb.G6, trbVar);
        v86Var.setTextSize(1, 14.0f);
        vsb.G(v86Var, xrb.J6, trbVar);
        vsb.C(v86Var, xrb.K6, trbVar);
        v86Var.setMovementMethod(new dl((byte) 0));
        if (xd6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        v86Var.setGravity(i3);
        if (xd6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        addView(v86Var, rwe.t(-2, -2, i4, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, rwe.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        for (int i7 = 0; i7 < 2; i7++) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(prb.f(xrb.Fi, 8.0f));
            c3f.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            se4.x(textView2, xrb.Ji, trbVar, 1, 14.0f);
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
            linearLayout.addView(textView2, rwe.m(0.5f, 0, 44, i5, i6, 0));
            if (i7 == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final kv8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        kv8 kv8Var = this.b;
                        switch (b) {
                            case 0:
                                hl.d3(new yg7(kv8Var, kv8Var.e, (byte) 9));
                                return;
                            default:
                                int i8 = kv8Var.e;
                                ProfileActivity profileActivity = kv8Var.h.e;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new u8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new nbc(8, null));
                                    return;
                                }
                        }
                    }
                });
            } else {
                this.d = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final kv8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        kv8 kv8Var = this.b;
                        switch (b) {
                            case 0:
                                hl.d3(new yg7(kv8Var, kv8Var.e, (byte) 9));
                                return;
                            default:
                                int i8 = kv8Var.e;
                                ProfileActivity profileActivity = kv8Var.h.e;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new u8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new nbc(8, null));
                                    return;
                                }
                        }
                    }
                });
            }
        }
    }
}
