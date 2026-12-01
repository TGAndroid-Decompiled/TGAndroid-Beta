package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;
public final class ow8 extends eha {
    public final pw8 h;

    public ow8(pw8 pw8Var, Context context, atb atbVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.h = pw8Var;
        this.f = dgc.t0;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        et2.s(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        cub.X(textView, etb.L6, atbVar);
        if (ue6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(textView, vxe.t(-1, -2, i2 | 48, 21, 15, 21, 0));
        t96 t96Var = new t96(context, atbVar);
        this.b = t96Var;
        cub.X(t96Var, etb.G6, atbVar);
        t96Var.setTextSize(1, 14.0f);
        cub.G(t96Var, etb.J6, atbVar);
        cub.C(t96Var, etb.K6, atbVar);
        t96Var.setMovementMethod(new cl((byte) 0));
        if (ue6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        t96Var.setGravity(i3);
        if (ue6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        addView(t96Var, vxe.t(-2, -2, i4, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, vxe.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        for (int i7 = 0; i7 < 2; i7++) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(wsb.f(etb.Fi, 8.0f));
            g4f.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            nf4.x(textView2, etb.Ji, atbVar, 1, 14.0f);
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
            linearLayout.addView(textView2, vxe.m(0.5f, 0, 44, i5, i6, 0));
            if (i7 == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final ow8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        ow8 ow8Var = this.b;
                        switch (b) {
                            case 0:
                                gl.d3(new xh7(ow8Var, ow8Var.e, (byte) 9));
                                return;
                            default:
                                int i8 = ow8Var.e;
                                ProfileActivity profileActivity = ow8Var.h.e;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new u8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new ucc(8, null));
                                    return;
                                }
                        }
                    }
                });
            } else {
                this.d = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final ow8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        ow8 ow8Var = this.b;
                        switch (b) {
                            case 0:
                                gl.d3(new xh7(ow8Var, ow8Var.e, (byte) 9));
                                return;
                            default:
                                int i8 = ow8Var.e;
                                ProfileActivity profileActivity = ow8Var.h.e;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new u8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new ucc(8, null));
                                    return;
                                }
                        }
                    }
                });
            }
        }
    }
}
