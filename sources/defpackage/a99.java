package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;
public final class a99 extends wua {
    public final b99 h;

    public a99(b99 b99Var, Context context, krd krdVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.h = b99Var;
        this.f = mfe.w0;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        sw2.t(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        qsd.X(textView, ord.F6, krdVar);
        if (qo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(textView, tzg.t(-1, -2, i2 | 48, 21, 15, 21, 0));
        pj6 pj6Var = new pj6(context, krdVar);
        this.b = pj6Var;
        qsd.X(pj6Var, ord.A6, krdVar);
        pj6Var.setTextSize(1, 14.0f);
        qsd.G(pj6Var, ord.D6, krdVar);
        qsd.C(pj6Var, ord.E6, krdVar);
        pj6Var.setMovementMethod(new wm((byte) 0));
        if (qo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        pj6Var.setGravity(i3);
        if (qo6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        addView(pj6Var, tzg.t(-2, -2, i4, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, tzg.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        for (int i7 = 0; i7 < 2; i7++) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(grd.f(ord.xi, 8.0f));
            m6h.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            kl4.w(textView2, ord.Bi, krdVar, 1, 14.0f);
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
            linearLayout.addView(textView2, tzg.m(0.5f, 0, 44, i5, i6, 0));
            if (i7 == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final a99 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        a99 a99Var = this.b;
                        switch (b) {
                            case 0:
                                an.h3(new xr7(a99Var, a99Var.e, (byte) 12));
                                return;
                            default:
                                int i8 = a99Var.e;
                                ProfileActivity profileActivity = a99Var.h.e;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new x8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new ybe(8, null));
                                    return;
                                }
                        }
                    }
                });
            } else {
                this.d = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final a99 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        a99 a99Var = this.b;
                        switch (b) {
                            case 0:
                                an.h3(new xr7(a99Var, a99Var.e, (byte) 12));
                                return;
                            default:
                                int i8 = a99Var.e;
                                ProfileActivity profileActivity = a99Var.h.e;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new x8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new ybe(8, null));
                                    return;
                                }
                        }
                    }
                });
            }
        }
    }
}
