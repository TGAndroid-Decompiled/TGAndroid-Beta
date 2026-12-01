package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;
public final class nw8 extends dha {
    public final ow8 h;

    public nw8(ow8 ow8Var, Context context, ysb ysbVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.h = ow8Var;
        this.f = bgc.t0;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        et2.s(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (ve6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        aub.X(textView, ctb.L6, ysbVar);
        if (ve6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(textView, uxe.t(-1, -2, i2 | 48, 21, 15, 21, 0));
        t96 t96Var = new t96(context, ysbVar);
        this.b = t96Var;
        aub.X(t96Var, ctb.G6, ysbVar);
        t96Var.setTextSize(1, 14.0f);
        aub.G(t96Var, ctb.J6, ysbVar);
        aub.C(t96Var, ctb.K6, ysbVar);
        t96Var.setMovementMethod(new cl((byte) 0));
        if (ve6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        t96Var.setGravity(i3);
        if (ve6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        addView(t96Var, uxe.t(-2, -2, i4, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, uxe.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        for (int i7 = 0; i7 < 2; i7++) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(usb.f(ctb.Fi, 8.0f));
            f4f.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            of4.x(textView2, ctb.Ji, ysbVar, 1, 14.0f);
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
            linearLayout.addView(textView2, uxe.m(0.5f, 0, 44, i5, i6, 0));
            if (i7 == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final nw8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        nw8 nw8Var = this.b;
                        switch (b) {
                            case 0:
                                gl.d3(new zh7(nw8Var, nw8Var.e, (byte) 9));
                                return;
                            default:
                                int i8 = nw8Var.e;
                                ProfileActivity profileActivity = nw8Var.h.e;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new u8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new scc(8, null));
                                    return;
                                }
                        }
                    }
                });
            } else {
                this.d = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final nw8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        nw8 nw8Var = this.b;
                        switch (b) {
                            case 0:
                                gl.d3(new zh7(nw8Var, nw8Var.e, (byte) 9));
                                return;
                            default:
                                int i8 = nw8Var.e;
                                ProfileActivity profileActivity = nw8Var.h.e;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new u8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new scc(8, null));
                                    return;
                                }
                        }
                    }
                });
            }
        }
    }
}
