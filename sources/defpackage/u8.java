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
    public u96 E;
    public final int[] F;
    public int G;
    public boolean H;
    public o79 a;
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
            vub.h(xtb.d6, null, aVar);
            this.actionBar.setBackButtonImage(2131231246);
            vub.l(this.actionBar, 1, xtb.v8, null);
            vub.l(this.actionBar, 3, xtb.t8, null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setAddToContainer(false);
            this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 0));
        }
        s8 s8Var = new s8(this, context, (byte) 0);
        this.fragmentView = s8Var;
        vub.h(xtb.d6, null, s8Var);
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
        int i5 = xtb.G6;
        vub.X(textView, i5, null);
        this.e.setGravity(1);
        this.e.setPadding(ol.M(32.0f), 0, ol.M(32.0f), 0);
        this.e.setTextSize(1, 24.0f);
        viewGroup.addView(this.e);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        byte b = this.w;
        if (b == 3) {
            i5 = xtb.Fi;
        }
        vub.X(textView2, i5, null);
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
        vub.X(textView3, xtb.D6, null);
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
            if (pf6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            linearLayout2.setGravity(i);
            viewGroup.addView(this.h);
            int i8 = 0;
            while (i8 < i4) {
                LinearLayout j = dn9.j(context, 0);
                LinearLayout linearLayout3 = this.h;
                if (i8 != i6) {
                    f4 = 7.0f;
                } else {
                    f4 = 0.0f;
                }
                linearLayout3.addView(j, tye.k(0.0f, 0.0f, 0.0f, f4, -2, -2));
                int i9 = i8 << 1;
                TextView textView4 = new TextView(context);
                TextView[] textViewArr = this.n;
                textViewArr[i9] = textView4;
                int i10 = xtb.G6;
                vub.X(textView4, i10, null);
                TextView textView5 = textViewArr[i9];
                if (pf6.a0) {
                    i2 = i7;
                } else {
                    i2 = 3;
                }
                textView5.setGravity(i2);
                textViewArr[i9].setTextSize(1, f5);
                TextView textView6 = textViewArr[i9];
                if (pf6.a0) {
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
                vub.X(textView7, i10, null);
                TextView textView8 = textViewArr[i12];
                if (pf6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                textView8.setGravity(i3);
                textViewArr[i12].setTextSize(1, f5);
                if (i8 == 0) {
                    vub.G(textViewArr[i12], xtb.J6, null);
                    vub.C(textViewArr[i12], xtb.K6, null);
                    String M0 = pf6.M0(2131753877, null);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                    int indexOf = M0.indexOf(42);
                    int lastIndexOf = M0.lastIndexOf(42);
                    if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                        textViewArr[i12].setMovementMethod(new kl((byte) 0));
                        spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                        spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                        spannableStringBuilder.setSpan(new gec(pf6.M0(2131753878, null), (psb) null), indexOf, lastIndexOf - 1, 33);
                    }
                    textViewArr[i12].setText(spannableStringBuilder);
                } else if (i8 == 1) {
                    textViewArr[i12].setText(pf6.M0(2131753876, null));
                } else {
                    textViewArr[i12].setText(pf6.M0(2131753875, null));
                }
                if (pf6.a0) {
                    j.setGravity(5);
                    j.addView(textViewArr[i12], tye.l(1.0f, 0, -2));
                    j.addView(textViewArr[i9], tye.k(4.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                } else {
                    j.addView(textViewArr[i9], tye.k(0.0f, 0.0f, 4.0f, 0.0f, -2, -2));
                    j.addView(textViewArr[i12], tye.o(-2, -2));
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
        vub.X(textView9, xtb.D6, null);
        this.r.setGravity(1);
        this.r.setLineSpacing(ol.M(f3), 1.0f);
        this.r.setTextSize(1, 13.0f);
        this.r.setVisibility(8);
        this.r.setPadding(ol.M(f), 0, ol.M(f), 0);
        viewGroup.addView(this.r);
        this.b = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        t8 t8Var = new t8(this, context);
        this.c = t8Var;
        e5f.b(t8Var, 0.02f, 1.2f);
        this.c.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
        this.c.setGravity(17);
        vub.X(this.c, xtb.Ji, null);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(ol.o());
        t8 t8Var2 = this.c;
        int M = ol.M(f2);
        int i13 = xtb.Hi;
        int w0 = xtb.w0(null, i13, false);
        vub.R(t8Var2, xtb.i0(M, M, M, M, 0, w0, w0), null, vub.M(i13), null);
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
                                            u96 u96Var = u8Var.E;
                                            if (u96Var != null) {
                                                ol.d3(u96Var);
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
                                        lb1.j0(u8Var.getParentActivity(), 1, new sfd(u8Var));
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u8Var.getParentActivity());
                                alertDialog$Builder.a.S = pf6.M0(2131747001, null);
                                alertDialog$Builder.a.U = pf6.M0(2131747003, null);
                                alertDialog$Builder.j(pf6.M0(2131752525, null), new o8(u8Var, (byte) 1));
                                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                                u8Var.showDialog(alertDialog$Builder.a);
                                return;
                            }
                            u8Var.presentFragment(new hj1(ny6.j(0, "step")), true);
                            return;
                        }
                        return;
                    case 1:
                        if (!u8Var.a.getAnimatedDrawable().l0) {
                            u8Var.a.getAnimatedDrawable().I(0, false, false);
                            u8Var.a.d();
                            return;
                        }
                        return;
                    case 2:
                        if (!u8Var.a.getAnimatedDrawable().l0) {
                            u8Var.a.getAnimatedDrawable().I(0, false, false);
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
                                                            u96 u96Var = u8Var.E;
                                                            if (u96Var != null) {
                                                                ol.d3(u96Var);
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
                                                        lb1.j0(u8Var.getParentActivity(), 1, new sfd(u8Var));
                                                        return;
                                                    } else {
                                                        return;
                                                    }
                                                }
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u8Var.getParentActivity());
                                                alertDialog$Builder.a.S = pf6.M0(2131747001, null);
                                                alertDialog$Builder.a.U = pf6.M0(2131747003, null);
                                                alertDialog$Builder.j(pf6.M0(2131752525, null), new o8(u8Var, (byte) 1));
                                                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                                                u8Var.showDialog(alertDialog$Builder.a);
                                                return;
                                            }
                                            u8Var.presentFragment(new hj1(ny6.j(0, "step")), true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (!u8Var.a.getAnimatedDrawable().l0) {
                                            u8Var.a.getAnimatedDrawable().I(0, false, false);
                                            u8Var.a.d();
                                            return;
                                        }
                                        return;
                                    case 2:
                                        if (!u8Var.a.getAnimatedDrawable().l0) {
                                            u8Var.a.getAnimatedDrawable().I(0, false, false);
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
                        this.e.setText(pf6.M0(2131747371, null));
                        this.f.setText(pf6.M0(2131752515, null));
                        this.c.setText(pf6.M0(2131751112, null));
                        this.a.d();
                        this.x = true;
                    }
                } else {
                    int[] iArr = new int[8];
                    this.s = iArr;
                    this.a.f(2131624171, 334, 334, iArr);
                    this.a.setScaleType(ImageView.ScaleType.CENTER);
                    this.e.setText(pf6.M0(2131753879, null));
                    this.c.setText(pf6.M0(2131753870, null));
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
                                                    u96 u96Var = u8Var.E;
                                                    if (u96Var != null) {
                                                        ol.d3(u96Var);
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
                                                lb1.j0(u8Var.getParentActivity(), 1, new sfd(u8Var));
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u8Var.getParentActivity());
                                        alertDialog$Builder.a.S = pf6.M0(2131747001, null);
                                        alertDialog$Builder.a.U = pf6.M0(2131747003, null);
                                        alertDialog$Builder.j(pf6.M0(2131752525, null), new o8(u8Var, (byte) 1));
                                        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                                        u8Var.showDialog(alertDialog$Builder.a);
                                        return;
                                    }
                                    u8Var.presentFragment(new hj1(ny6.j(0, "step")), true);
                                    return;
                                }
                                return;
                            case 1:
                                if (!u8Var.a.getAnimatedDrawable().l0) {
                                    u8Var.a.getAnimatedDrawable().I(0, false, false);
                                    u8Var.a.d();
                                    return;
                                }
                                return;
                            case 2:
                                if (!u8Var.a.getAnimatedDrawable().l0) {
                                    u8Var.a.getAnimatedDrawable().I(0, false, false);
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
                ygc userConfig = getUserConfig();
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(userConfig.n));
                if (X1 == null) {
                    X1 = userConfig.f();
                }
                if (X1 != null) {
                    this.d.setText(pf6.a0("PhoneNumberKeepButton", null, 2131746998, utb.k(new StringBuilder("+"), X1.phone, fc8.f())));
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
                                                    u96 u96Var = u8Var.E;
                                                    if (u96Var != null) {
                                                        ol.d3(u96Var);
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
                                                lb1.j0(u8Var.getParentActivity(), 1, new sfd(u8Var));
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u8Var.getParentActivity());
                                        alertDialog$Builder.a.S = pf6.M0(2131747001, null);
                                        alertDialog$Builder.a.U = pf6.M0(2131747003, null);
                                        alertDialog$Builder.j(pf6.M0(2131752525, null), new o8(u8Var, (byte) 1));
                                        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                                        u8Var.showDialog(alertDialog$Builder.a);
                                        return;
                                    }
                                    u8Var.presentFragment(new hj1(ny6.j(0, "step")), true);
                                    return;
                                }
                                return;
                            case 1:
                                if (!u8Var.a.getAnimatedDrawable().l0) {
                                    u8Var.a.getAnimatedDrawable().I(0, false, false);
                                    u8Var.a.d();
                                    return;
                                }
                                return;
                            case 2:
                                if (!u8Var.a.getAnimatedDrawable().l0) {
                                    u8Var.a.getAnimatedDrawable().I(0, false, false);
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
                this.e.setText(pf6.M0(2131747002, null));
                this.f.setText(ol.T2(pf6.M0(2131746999, null)));
                this.c.setText(pf6.M0(2131747002, null));
                this.a.d();
                this.x = true;
            }
        } else {
            this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.a.f(2131623973, 200, 200, null);
            this.e.setText(pf6.M0(2131752435, null));
            this.f.setText(pf6.M0(2131752436, null));
            this.c.setText(pf6.M0(2131752437, null));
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
        int i = xtb.Fi;
        int themedColor = getThemedColor(i);
        int themedColor2 = getThemedColor(xtb.Gi);
        boolean z = this.H;
        int[] iArr = this.F;
        if (!z || iArr[0] != themedColor || iArr[1] != themedColor2) {
            iArr[0] = themedColor;
            iArr[1] = themedColor2;
            this.H = true;
            this.b.setColors(iArr);
        }
        this.c.setTextColor(xtb.w0(null, xtb.Ji, false));
        int w0 = xtb.w0(null, xtb.Hi, false);
        if (this.c.getBackground() == null) {
            t8 t8Var = this.c;
            int M = ol.M(24.0f);
            t8Var.setBackground(xtb.i0(M, M, M, M, 0, w0, w0));
        } else if (w0 != this.G) {
            xtb.F1(this.c.getBackground(), w0, true);
        }
        this.G = w0;
        int[] iArr2 = this.s;
        if (iArr2 != null && this.a != null) {
            iArr2[0] = 3355443;
            iArr2[1] = xtb.w0(null, xtb.G6, false);
            int[] iArr3 = this.s;
            iArr3[2] = 16777215;
            int i2 = xtb.d6;
            iArr3[3] = xtb.w0(null, i2, false);
            int[] iArr4 = this.s;
            iArr4[4] = 5285866;
            iArr4[5] = xtb.w0(null, i, false);
            int[] iArr5 = this.s;
            iArr5[6] = 2170912;
            iArr5[7] = xtb.w0(null, i2, false);
            o79 o79Var = this.a;
            int[] iArr6 = this.s;
            l79 l79Var = o79Var.b;
            if (l79Var != null) {
                l79Var.n = iArr6;
                l79Var.B();
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        TextView[] textViewArr = this.n;
        TextView textView = textViewArr[0];
        int i = xtb.G6;
        arrayList.add(new xub(textView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(textViewArr[1], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(textViewArr[1], 2, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.J6));
        arrayList.add(new xub(textViewArr[2], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(textViewArr[3], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(textViewArr[4], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(textViewArr[5], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (lo2.h(xtb.w0(null, xtb.d6, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() != null && i == 34) {
            if (iArr.length > 0 && iArr[0] == 0) {
                lb1.j0(getParentActivity(), 1, new sfd(this));
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.U = ol.T2(pf6.M0(2131746217, null));
            alertDialog$Builder.j(pf6.M0(2131747014, null), new o8(this, (byte) 0));
            alertDialog$Builder.g(pf6.M0(2131751729, null), null);
            int i2 = xtb.L5;
            alertDialog$Builder.l(2131624119, 72, xtb.w0(null, i2, false), null);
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
