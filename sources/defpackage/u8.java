package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
public final class u8 extends e {
    public t96 E;
    public final int[] F;
    public int G;
    public boolean H;
    public n79 a;
    public GradientDrawable b;
    public t8 c;
    public TextView d;
    public TextView e;
    public TextView f;
    public LinearLayout h;
    public final TextView[] n;
    public TextView r;
    public int[] s;
    public final byte w;
    public boolean x;
    public x54 y;

    public u8(int i) {
        super(null);
        this.n = new TextView[6];
        this.F = new int[2];
        this.w = i;
    }

    @Override
    public final View createView(Context context) {
        float f;
        float f2;
        float f3;
        int i;
        float f4;
        int i2;
        String str;
        int i3;
        a aVar = this.actionBar;
        int i4 = 3;
        if (aVar != null) {
            uub.h(wtb.d6, null, aVar);
            this.actionBar.setBackButtonImage(2131231246);
            uub.l(this.actionBar, 1, wtb.v8, null);
            uub.l(this.actionBar, 3, wtb.t8, null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setAddToContainer(false);
            this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 0));
        }
        s8 s8Var = new s8(this, context, (byte) 0);
        this.fragmentView = s8Var;
        uub.h(wtb.d6, null, s8Var);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        viewGroup.setOnTouchListener(new p8((byte) 0));
        a aVar2 = this.actionBar;
        if (aVar2 != null) {
            viewGroup.addView(aVar2);
        }
        ?? imageView = new ImageView(context);
        this.a = imageView;
        viewGroup.addView(imageView);
        TextView textView = new TextView(context);
        this.e = textView;
        int i5 = wtb.G6;
        uub.X(textView, i5, null);
        this.e.setGravity(1);
        this.e.setPadding(ol.M(32.0f), 0, ol.M(32.0f), 0);
        this.e.setTextSize(1, 24.0f);
        viewGroup.addView(this.e);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        byte b = this.w;
        if (b == 3) {
            i5 = wtb.Fi;
        }
        uub.X(textView2, i5, null);
        this.d.setGravity(1);
        float f5 = 15.0f;
        this.d.setTextSize(1, 15.0f);
        this.d.setSingleLine(true);
        this.d.setEllipsize(TextUtils.TruncateAt.END);
        this.d.setPadding(ol.M(32.0f), 0, ol.M(32.0f), 0);
        this.d.setVisibility(8);
        viewGroup.addView(this.d);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        uub.X(textView3, wtb.D6, null);
        this.f.setGravity(1);
        this.f.setLineSpacing(ol.M(2.0f), 1.0f);
        this.f.setTextSize(1, 15.0f);
        if (b != 6 && b != 3) {
            f = 32.0f;
            f2 = 24.0f;
            this.f.setPadding(ol.M(32.0f), 0, ol.M(32.0f), 0);
        } else {
            f = 32.0f;
            f2 = 24.0f;
            this.f.setPadding(ol.M(48.0f), 0, ol.M(48.0f), 0);
        }
        viewGroup.addView(this.f);
        int i6 = 2;
        int i7 = 5;
        if (b == 5) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.h = linearLayout;
            linearLayout.setOrientation(1);
            f3 = 2.0f;
            this.h.setPadding(ol.M(f2), 0, ol.M(f2), 0);
            LinearLayout linearLayout2 = this.h;
            if (of6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            linearLayout2.setGravity(i);
            viewGroup.addView(this.h);
            int i8 = 0;
            while (i8 < i4) {
                LinearLayout j = cn9.j(context, 0);
                LinearLayout linearLayout3 = this.h;
                if (i8 != i6) {
                    f4 = 7.0f;
                } else {
                    f4 = 0.0f;
                }
                linearLayout3.addView(j, sye.k(0.0f, 0.0f, 0.0f, f4, -2, -2));
                int i9 = i8 << 1;
                TextView textView4 = new TextView(context);
                TextView[] textViewArr = this.n;
                textViewArr[i9] = textView4;
                int i10 = wtb.G6;
                uub.X(textView4, i10, null);
                TextView textView5 = textViewArr[i9];
                if (of6.a0) {
                    i2 = i7;
                } else {
                    i2 = 3;
                }
                textView5.setGravity(i2);
                textViewArr[i9].setTextSize(1, f5);
                TextView textView6 = textViewArr[i9];
                if (of6.a0) {
                    str = ".%d";
                } else {
                    str = "%d.";
                }
                int i11 = i8 + 1;
                textView6.setText(String.format(str, Integer.valueOf(i11)));
                textViewArr[i9].setTypeface(ol.o());
                int i12 = i9 + 1;
                TextView textView7 = new TextView(context);
                textViewArr[i12] = textView7;
                uub.X(textView7, i10, null);
                TextView textView8 = textViewArr[i12];
                if (of6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                textView8.setGravity(i3);
                textViewArr[i12].setTextSize(1, f5);
                if (i8 == 0) {
                    uub.G(textViewArr[i12], wtb.J6, null);
                    uub.C(textViewArr[i12], wtb.K6, null);
                    String M0 = of6.M0(2131753877, null);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                    int indexOf = M0.indexOf(42);
                    int lastIndexOf = M0.lastIndexOf(42);
                    if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                        textViewArr[i12].setMovementMethod(new kl((byte) 0));
                        spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                        spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                        spannableStringBuilder.setSpan(new fec(of6.M0(2131753878, null), (osb) null), indexOf, lastIndexOf - 1, 33);
                    }
                    textViewArr[i12].setText(spannableStringBuilder);
                } else if (i8 == 1) {
                    textViewArr[i12].setText(of6.M0(2131753876, null));
                } else {
                    textViewArr[i12].setText(of6.M0(2131753875, null));
                }
                if (of6.a0) {
                    j.setGravity(5);
                    j.addView(textViewArr[i12], sye.l(1.0f, 0, -2));
                    j.addView(textViewArr[i9], sye.k(4.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                } else {
                    j.addView(textViewArr[i9], sye.k(0.0f, 0.0f, 4.0f, 0.0f, -2, -2));
                    j.addView(textViewArr[i12], sye.o(-2, -2));
                }
                i8 = i11;
                i4 = 3;
                f5 = 15.0f;
                i6 = 2;
                i7 = 5;
            }
            this.f.setVisibility(8);
        } else {
            f3 = 2.0f;
        }
        TextView textView9 = new TextView(context);
        this.r = textView9;
        uub.X(textView9, wtb.D6, null);
        this.r.setGravity(1);
        this.r.setLineSpacing(ol.M(f3), 1.0f);
        this.r.setTextSize(1, 13.0f);
        this.r.setVisibility(8);
        this.r.setPadding(ol.M(f), 0, ol.M(f), 0);
        viewGroup.addView(this.r);
        this.b = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        t8 t8Var = new t8(this, context);
        this.c = t8Var;
        d5f.b(t8Var, 0.02f, 1.2f);
        this.c.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
        this.c.setGravity(17);
        uub.X(this.c, wtb.Ji, null);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(ol.o());
        t8 t8Var2 = this.c;
        int M = ol.M(f2);
        int i13 = wtb.Hi;
        int w0 = wtb.w0(null, i13, false);
        uub.R(t8Var2, wtb.i0(M, M, M, M, 0, w0, w0), null, uub.M(i13), null);
        viewGroup.addView(this.c);
        this.c.setOnClickListener(new View.OnClickListener(this) {
            public final u8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                u8 u8Var = this.b;
                switch (b2) {
                    case 0:
                        if (u8Var.getParentActivity() != null) {
                            byte b3 = u8Var.w;
                            if (b3 != 0) {
                                if (b3 != 3) {
                                    if (b3 != 5) {
                                        if (b3 == 6) {
                                            u8Var.presentFragment(new PasscodeActivity(1), true);
                                            t96 t96Var = u8Var.E;
                                            if (t96Var != null) {
                                                ol.d3(t96Var);
                                                u8Var.E = null;
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    } else if (u8Var.getParentActivity() != null) {
                                        if (u8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                                            u8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                            return;
                                        }
                                        lb1.j0(u8Var.getParentActivity(), 1, new rfd(u8Var));
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u8Var.getParentActivity());
                                alertDialog$Builder.a.S = of6.M0(2131747001, null);
                                alertDialog$Builder.a.U = of6.M0(2131747003, null);
                                alertDialog$Builder.j(of6.M0(2131752525, null), new o8(u8Var, (byte) 1));
                                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                                u8Var.showDialog(alertDialog$Builder.a);
                                return;
                            }
                            u8Var.presentFragment(new hj1(my6.j(0, "step")), true);
                            return;
                        }
                        return;
                    case 1:
                        if (!u8Var.a.getAnimatedDrawable().l0) {
                            u8Var.a.getAnimatedDrawable().J(0, false, false);
                            u8Var.a.d();
                            return;
                        }
                        return;
                    case 2:
                        if (!u8Var.a.getAnimatedDrawable().l0) {
                            u8Var.a.getAnimatedDrawable().J(0, false, false);
                            u8Var.a.d();
                            return;
                        }
                        return;
                    default:
                        ((ActionBarLayout) u8Var.getParentLayout()).j(true, false);
                        return;
                }
            }
        });
        if (b != 0) {
            if (b != 3) {
                if (b != 5) {
                    if (b == 6) {
                        this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
                        this.a.f(2131624322, 200, 200, null);
                        this.a.setFocusable(false);
                        this.a.setOnClickListener(new View.OnClickListener(this) {
                            public final u8 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r2;
                                u8 u8Var = this.b;
                                switch (b2) {
                                    case 0:
                                        if (u8Var.getParentActivity() != null) {
                                            byte b3 = u8Var.w;
                                            if (b3 != 0) {
                                                if (b3 != 3) {
                                                    if (b3 != 5) {
                                                        if (b3 == 6) {
                                                            u8Var.presentFragment(new PasscodeActivity(1), true);
                                                            t96 t96Var = u8Var.E;
                                                            if (t96Var != null) {
                                                                ol.d3(t96Var);
                                                                u8Var.E = null;
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        return;
                                                    } else if (u8Var.getParentActivity() != null) {
                                                        if (u8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                                                            u8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                                            return;
                                                        }
                                                        lb1.j0(u8Var.getParentActivity(), 1, new rfd(u8Var));
                                                        return;
                                                    } else {
                                                        return;
                                                    }
                                                }
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u8Var.getParentActivity());
                                                alertDialog$Builder.a.S = of6.M0(2131747001, null);
                                                alertDialog$Builder.a.U = of6.M0(2131747003, null);
                                                alertDialog$Builder.j(of6.M0(2131752525, null), new o8(u8Var, (byte) 1));
                                                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                                                u8Var.showDialog(alertDialog$Builder.a);
                                                return;
                                            }
                                            u8Var.presentFragment(new hj1(my6.j(0, "step")), true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (!u8Var.a.getAnimatedDrawable().l0) {
                                            u8Var.a.getAnimatedDrawable().J(0, false, false);
                                            u8Var.a.d();
                                            return;
                                        }
                                        return;
                                    case 2:
                                        if (!u8Var.a.getAnimatedDrawable().l0) {
                                            u8Var.a.getAnimatedDrawable().J(0, false, false);
                                            u8Var.a.d();
                                            return;
                                        }
                                        return;
                                    default:
                                        ((ActionBarLayout) u8Var.getParentLayout()).j(true, false);
                                        return;
                                }
                            }
                        });
                        this.e.setText(of6.M0(2131747371, null));
                        this.f.setText(of6.M0(2131752515, null));
                        this.c.setText(of6.M0(2131751112, null));
                        this.a.d();
                        this.x = true;
                    }
                } else {
                    int[] iArr = new int[8];
                    this.s = iArr;
                    this.a.f(2131624171, 334, 334, iArr);
                    this.a.setScaleType(ImageView.ScaleType.CENTER);
                    this.e.setText(of6.M0(2131753879, null));
                    this.c.setText(of6.M0(2131753870, null));
                    this.a.d();
                }
            } else {
                this.d.setVisibility(0);
                this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
                this.a.f(2131624315, 200, 200, null);
                this.a.setOnClickListener(new View.OnClickListener(this) {
                    public final u8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        u8 u8Var = this.b;
                        switch (b2) {
                            case 0:
                                if (u8Var.getParentActivity() != null) {
                                    byte b3 = u8Var.w;
                                    if (b3 != 0) {
                                        if (b3 != 3) {
                                            if (b3 != 5) {
                                                if (b3 == 6) {
                                                    u8Var.presentFragment(new PasscodeActivity(1), true);
                                                    t96 t96Var = u8Var.E;
                                                    if (t96Var != null) {
                                                        ol.d3(t96Var);
                                                        u8Var.E = null;
                                                        return;
                                                    }
                                                    return;
                                                }
                                                return;
                                            } else if (u8Var.getParentActivity() != null) {
                                                if (u8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                                                    u8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                                    return;
                                                }
                                                lb1.j0(u8Var.getParentActivity(), 1, new rfd(u8Var));
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u8Var.getParentActivity());
                                        alertDialog$Builder.a.S = of6.M0(2131747001, null);
                                        alertDialog$Builder.a.U = of6.M0(2131747003, null);
                                        alertDialog$Builder.j(of6.M0(2131752525, null), new o8(u8Var, (byte) 1));
                                        alertDialog$Builder.g(of6.M0(2131752562, null), null);
                                        u8Var.showDialog(alertDialog$Builder.a);
                                        return;
                                    }
                                    u8Var.presentFragment(new hj1(my6.j(0, "step")), true);
                                    return;
                                }
                                return;
                            case 1:
                                if (!u8Var.a.getAnimatedDrawable().l0) {
                                    u8Var.a.getAnimatedDrawable().J(0, false, false);
                                    u8Var.a.d();
                                    return;
                                }
                                return;
                            case 2:
                                if (!u8Var.a.getAnimatedDrawable().l0) {
                                    u8Var.a.getAnimatedDrawable().J(0, false, false);
                                    u8Var.a.d();
                                    return;
                                }
                                return;
                            default:
                                ((ActionBarLayout) u8Var.getParentLayout()).j(true, false);
                                return;
                        }
                    }
                });
                xgc userConfig = getUserConfig();
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(userConfig.n));
                if (X1 == null) {
                    X1 = userConfig.f();
                }
                if (X1 != null) {
                    this.d.setText(of6.a0("PhoneNumberKeepButton", null, 2131746998, ttb.k(new StringBuilder("+"), X1.phone, ec8.g())));
                }
                this.d.setOnClickListener(new View.OnClickListener(this) {
                    public final u8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        u8 u8Var = this.b;
                        switch (b2) {
                            case 0:
                                if (u8Var.getParentActivity() != null) {
                                    byte b3 = u8Var.w;
                                    if (b3 != 0) {
                                        if (b3 != 3) {
                                            if (b3 != 5) {
                                                if (b3 == 6) {
                                                    u8Var.presentFragment(new PasscodeActivity(1), true);
                                                    t96 t96Var = u8Var.E;
                                                    if (t96Var != null) {
                                                        ol.d3(t96Var);
                                                        u8Var.E = null;
                                                        return;
                                                    }
                                                    return;
                                                }
                                                return;
                                            } else if (u8Var.getParentActivity() != null) {
                                                if (u8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                                                    u8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                                    return;
                                                }
                                                lb1.j0(u8Var.getParentActivity(), 1, new rfd(u8Var));
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u8Var.getParentActivity());
                                        alertDialog$Builder.a.S = of6.M0(2131747001, null);
                                        alertDialog$Builder.a.U = of6.M0(2131747003, null);
                                        alertDialog$Builder.j(of6.M0(2131752525, null), new o8(u8Var, (byte) 1));
                                        alertDialog$Builder.g(of6.M0(2131752562, null), null);
                                        u8Var.showDialog(alertDialog$Builder.a);
                                        return;
                                    }
                                    u8Var.presentFragment(new hj1(my6.j(0, "step")), true);
                                    return;
                                }
                                return;
                            case 1:
                                if (!u8Var.a.getAnimatedDrawable().l0) {
                                    u8Var.a.getAnimatedDrawable().J(0, false, false);
                                    u8Var.a.d();
                                    return;
                                }
                                return;
                            case 2:
                                if (!u8Var.a.getAnimatedDrawable().l0) {
                                    u8Var.a.getAnimatedDrawable().J(0, false, false);
                                    u8Var.a.d();
                                    return;
                                }
                                return;
                            default:
                                ((ActionBarLayout) u8Var.getParentLayout()).j(true, false);
                                return;
                        }
                    }
                });
                this.e.setText(of6.M0(2131747002, null));
                this.f.setText(ol.T2(of6.M0(2131746999, null)));
                this.c.setText(of6.M0(2131747002, null));
                this.a.d();
                this.x = true;
            }
        } else {
            this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.a.f(2131623973, 200, 200, null);
            this.e.setText(of6.M0(2131752435, null));
            this.f.setText(of6.M0(2131752436, null));
            this.c.setText(of6.M0(2131752437, null));
            this.a.d();
            this.x = true;
        }
        if (this.x) {
            this.c.setPadding(ol.M(34.0f), ol.M(8.0f), ol.M(34.0f), ol.M(8.0f));
            this.c.setTextSize(1, 15.0f);
        }
        e0();
        return this.fragmentView;
    }

    public final void e0() {
        int i = wtb.Fi;
        int themedColor = getThemedColor(i);
        int themedColor2 = getThemedColor(wtb.Gi);
        boolean z = this.H;
        int[] iArr = this.F;
        if (!z || iArr[0] != themedColor || iArr[1] != themedColor2) {
            iArr[0] = themedColor;
            iArr[1] = themedColor2;
            this.H = true;
            this.b.setColors(iArr);
        }
        this.c.setTextColor(wtb.w0(null, wtb.Ji, false));
        int w0 = wtb.w0(null, wtb.Hi, false);
        if (this.c.getBackground() == null) {
            t8 t8Var = this.c;
            int M = ol.M(24.0f);
            t8Var.setBackground(wtb.i0(M, M, M, M, 0, w0, w0));
        } else if (w0 != this.G) {
            wtb.F1(this.c.getBackground(), w0, true);
        }
        this.G = w0;
        int[] iArr2 = this.s;
        if (iArr2 != null && this.a != null) {
            iArr2[0] = 3355443;
            iArr2[1] = wtb.w0(null, wtb.G6, false);
            int[] iArr3 = this.s;
            iArr3[2] = 16777215;
            int i2 = wtb.d6;
            iArr3[3] = wtb.w0(null, i2, false);
            int[] iArr4 = this.s;
            iArr4[4] = 5285866;
            iArr4[5] = wtb.w0(null, i, false);
            int[] iArr5 = this.s;
            iArr5[6] = 2170912;
            iArr5[7] = wtb.w0(null, i2, false);
            n79 n79Var = this.a;
            int[] iArr6 = this.s;
            k79 k79Var = n79Var.b;
            if (k79Var != null) {
                k79Var.n = iArr6;
                k79Var.C();
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        TextView[] textViewArr = this.n;
        TextView textView = textViewArr[0];
        int i = wtb.G6;
        arrayList.add(new wub(textView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(textViewArr[1], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(textViewArr[1], 2, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.J6));
        arrayList.add(new wub(textViewArr[2], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(textViewArr[3], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(textViewArr[4], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(textViewArr[5], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (lo2.h(wtb.w0(null, wtb.d6, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() != null && i == 34) {
            if (iArr.length > 0 && iArr[0] == 0) {
                lb1.j0(getParentActivity(), 1, new rfd(this));
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.U = ol.T2(of6.M0(2131746217, null));
            alertDialog$Builder.j(of6.M0(2131747014, null), new o8(this, (byte) 0));
            alertDialog$Builder.g(of6.M0(2131751729, null), null);
            int i2 = wtb.L5;
            alertDialog$Builder.l(2131624119, 72, wtb.w0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        e0();
    }
}
