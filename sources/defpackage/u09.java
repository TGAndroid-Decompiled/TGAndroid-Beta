package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;
public final class u09 extends jla {
    public final v09 h;

    public u09(v09 v09Var, Context context, f09 f09Var) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.h = v09Var;
        this.f = wkc.t0;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        zu2.r(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (fi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        xyb.X(textView, vxb.F6, f09Var);
        if (fi6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(textView, x2f.t(-1, -2, i2 | 48, 21, 15, 21, 0));
        dd6 dd6Var = new dd6(context, f09Var);
        this.b = dd6Var;
        xyb.X(dd6Var, vxb.A6, f09Var);
        dd6Var.setTextSize(1, 14.0f);
        xyb.G(dd6Var, vxb.D6, f09Var);
        xyb.C(dd6Var, vxb.E6, f09Var);
        dd6Var.setMovementMethod(new xl((byte) 0));
        if (fi6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        dd6Var.setGravity(i3);
        if (fi6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        addView(dd6Var, x2f.t(-2, -2, i4, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, x2f.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        for (int i7 = 0; i7 < 2; i7++) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(nxb.f(vxb.xi, 8.0f));
            h9f.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            xyb.X(textView2, vxb.Bi, f09Var);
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
            linearLayout.addView(textView2, x2f.m(0.5f, 0, 44, i5, i6, 0));
            if (i7 == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final u09 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        u09 u09Var = this.b;
                        switch (b) {
                            case 0:
                                bm.f3(new gi7(u09Var, u09Var.e, (byte) 13));
                                return;
                            default:
                                int i8 = u09Var.e;
                                ProfileActivity profileActivity = u09Var.h.f;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new x8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new mhc(8, null));
                                    return;
                                }
                        }
                    }
                });
            } else {
                this.d = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final u09 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        u09 u09Var = this.b;
                        switch (b) {
                            case 0:
                                bm.f3(new gi7(u09Var, u09Var.e, (byte) 13));
                                return;
                            default:
                                int i8 = u09Var.e;
                                ProfileActivity profileActivity = u09Var.h.f;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new x8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new mhc(8, null));
                                    return;
                                }
                        }
                    }
                });
            }
        }
    }
}
