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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
public final class v8 extends e {
    public xc6 H;
    public final int[] I;
    public int J;
    public boolean K;
    public lc9 a;
    public GradientDrawable b;
    public u8 c;
    public TextView d;
    public TextView e;
    public TextView f;
    public LinearLayout h;
    public final TextView[] n;
    public TextView r;
    public int[] s;
    public final byte w;
    public boolean x;
    public jx3 y;

    public v8(int i) {
        super(null);
        this.n = new TextView[6];
        this.I = new int[2];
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
            ane.h(yle.X5, null, aVar);
            this.actionBar.setBackButtonImage(2131231249);
            ane.l(this.actionBar, 1, yle.p8, null);
            ane.l(this.actionBar, 3, yle.n8, null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setAddToContainer(false);
            this.actionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 0));
        }
        t8 t8Var = new t8(this, context, (byte) 0);
        this.fragmentView = t8Var;
        ane.h(yle.X5, null, t8Var);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        viewGroup.setOnTouchListener(new q8((byte) 0));
        a aVar2 = this.actionBar;
        if (aVar2 != null) {
            viewGroup.addView(aVar2);
        }
        ?? imageView = new ImageView(context);
        this.a = imageView;
        viewGroup.addView(imageView);
        TextView textView = new TextView(context);
        this.e = textView;
        int i5 = yle.A6;
        ane.X(textView, i5, null);
        this.e.setGravity(1);
        this.e.setPadding(nm.M(32.0f), 0, nm.M(32.0f), 0);
        this.e.setTextSize(1, 24.0f);
        viewGroup.addView(this.e);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        byte b = this.w;
        if (b == 3) {
            i5 = yle.xi;
        }
        ane.X(textView2, i5, null);
        this.d.setGravity(1);
        float f5 = 15.0f;
        this.d.setTextSize(1, 15.0f);
        this.d.setSingleLine(true);
        this.d.setEllipsize(TextUtils.TruncateAt.END);
        this.d.setPadding(nm.M(32.0f), 0, nm.M(32.0f), 0);
        this.d.setVisibility(8);
        viewGroup.addView(this.d);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        ane.X(textView3, yle.x6, null);
        this.f.setGravity(1);
        this.f.setLineSpacing(nm.M(2.0f), 1.0f);
        this.f.setTextSize(1, 15.0f);
        if (b != 6 && b != 3) {
            f = 32.0f;
            f2 = 24.0f;
            this.f.setPadding(nm.M(32.0f), 0, nm.M(32.0f), 0);
        } else {
            f = 32.0f;
            f2 = 24.0f;
            this.f.setPadding(nm.M(48.0f), 0, nm.M(48.0f), 0);
        }
        viewGroup.addView(this.f);
        int i6 = 2;
        int i7 = 5;
        if (b == 5) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.h = linearLayout;
            linearLayout.setOrientation(1);
            f3 = 2.0f;
            this.h.setPadding(nm.M(f2), 0, nm.M(f2), 0);
            LinearLayout linearLayout2 = this.h;
            if (fj6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            linearLayout2.setGravity(i);
            viewGroup.addView(this.h);
            int i8 = 0;
            while (i8 < i4) {
                LinearLayout j = y69.j(context, 0);
                LinearLayout linearLayout3 = this.h;
                if (i8 != i6) {
                    f4 = 7.0f;
                } else {
                    f4 = 0.0f;
                }
                linearLayout3.addView(j, euh.k(0.0f, 0.0f, 0.0f, f4, -2, -2));
                int i9 = i8 << 1;
                TextView textView4 = new TextView(context);
                TextView[] textViewArr = this.n;
                textViewArr[i9] = textView4;
                int i10 = yle.A6;
                ane.X(textView4, i10, null);
                TextView textView5 = textViewArr[i9];
                if (fj6.a0) {
                    i2 = i7;
                } else {
                    i2 = 3;
                }
                textView5.setGravity(i2);
                textViewArr[i9].setTextSize(1, f5);
                TextView textView6 = textViewArr[i9];
                if (fj6.a0) {
                    str = ".%d";
                } else {
                    str = "%d.";
                }
                int i11 = i8 + 1;
                textView6.setText(String.format(str, Integer.valueOf(i11)));
                textViewArr[i9].setTypeface(nm.o());
                int i12 = i9 + 1;
                TextView textView7 = new TextView(context);
                textViewArr[i12] = textView7;
                ane.X(textView7, i10, null);
                TextView textView8 = textViewArr[i12];
                if (fj6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                textView8.setGravity(i3);
                textViewArr[i12].setTextSize(1, f5);
                if (i8 == 0) {
                    ane.G(textViewArr[i12], yle.D6, null);
                    ane.C(textViewArr[i12], yle.E6, null);
                    String M0 = fj6.M0(2131753846, null);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                    int indexOf = M0.indexOf(42);
                    int lastIndexOf = M0.lastIndexOf(42);
                    if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                        textViewArr[i12].setMovementMethod(new jm((byte) 0));
                        spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                        spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                        spannableStringBuilder.setSpan(new z6f(fj6.M0(2131753847, null), (oke) null), indexOf, lastIndexOf - 1, 33);
                    }
                    textViewArr[i12].setText(spannableStringBuilder);
                } else if (i8 == 1) {
                    textViewArr[i12].setText(fj6.M0(2131753845, null));
                } else {
                    textViewArr[i12].setText(fj6.M0(2131753844, null));
                }
                if (fj6.a0) {
                    j.setGravity(5);
                    j.addView(textViewArr[i12], euh.l(1.0f, 0, -2));
                    j.addView(textViewArr[i9], euh.k(4.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                } else {
                    j.addView(textViewArr[i9], euh.k(0.0f, 0.0f, 4.0f, 0.0f, -2, -2));
                    j.addView(textViewArr[i12], euh.o(-2, -2));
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
        ane.X(textView9, yle.x6, null);
        this.r.setGravity(1);
        this.r.setLineSpacing(nm.M(f3), 1.0f);
        this.r.setTextSize(1, 13.0f);
        this.r.setVisibility(8);
        this.r.setPadding(nm.M(f), 0, nm.M(f), 0);
        viewGroup.addView(this.r);
        this.b = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        u8 u8Var = new u8(this, context);
        this.c = u8Var;
        u0i.b(u8Var, 0.02f, 1.2f);
        this.c.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
        this.c.setGravity(17);
        ane.X(this.c, yle.Bi, null);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(nm.o());
        u8 u8Var2 = this.c;
        int M = nm.M(f2);
        int i13 = yle.zi;
        int v0 = yle.v0(null, i13, false);
        ane.R(u8Var2, yle.h0(M, M, M, M, 0, v0, v0), null, ane.M(i13), null);
        viewGroup.addView(this.c);
        this.c.setOnClickListener(new View.OnClickListener(this) {
            public final v8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                v8 v8Var = this.b;
                switch (b2) {
                    case 0:
                        if (v8Var.getParentActivity() != null) {
                            byte b3 = v8Var.w;
                            if (b3 != 0) {
                                if (b3 != 3) {
                                    if (b3 != 5) {
                                        if (b3 == 6) {
                                            v8Var.presentFragment(new PasscodeActivity(1), true);
                                            xc6 xc6Var = v8Var.H;
                                            if (xc6Var != null) {
                                                nm.h3(xc6Var);
                                                v8Var.H = null;
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    } else if (v8Var.getParentActivity() != null) {
                                        if (v8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                                            v8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                            return;
                                        }
                                        cc1.r0(v8Var.getParentActivity(), 1, new oag(v8Var));
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(v8Var.getParentActivity());
                                alertDialog$Builder.a.V = fj6.M0(2131746819, null);
                                alertDialog$Builder.a.X = fj6.M0(2131746821, null);
                                alertDialog$Builder.j(fj6.M0(2131752495, null), new p8(v8Var, (byte) 1));
                                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                v8Var.showDialog(alertDialog$Builder.a);
                                return;
                            }
                            v8Var.presentFragment(new vj1(y69.i(0, "step")), true);
                            return;
                        }
                        return;
                    case 1:
                        if (!v8Var.a.getAnimatedDrawable().m0) {
                            v8Var.a.getAnimatedDrawable().J(0, false, false);
                            v8Var.a.d();
                            return;
                        }
                        return;
                    case 2:
                        if (!v8Var.a.getAnimatedDrawable().m0) {
                            v8Var.a.getAnimatedDrawable().J(0, false, false);
                            v8Var.a.d();
                            return;
                        }
                        return;
                    default:
                        ((ActionBarLayout) v8Var.getParentLayout()).k(true, false);
                        return;
                }
            }
        });
        if (b != 0) {
            if (b != 3) {
                if (b != 5) {
                    if (b == 6) {
                        this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
                        this.a.f(2131624337, 200, 200, null);
                        this.a.setFocusable(false);
                        this.a.setOnClickListener(new View.OnClickListener(this) {
                            public final v8 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r2;
                                v8 v8Var = this.b;
                                switch (b2) {
                                    case 0:
                                        if (v8Var.getParentActivity() != null) {
                                            byte b3 = v8Var.w;
                                            if (b3 != 0) {
                                                if (b3 != 3) {
                                                    if (b3 != 5) {
                                                        if (b3 == 6) {
                                                            v8Var.presentFragment(new PasscodeActivity(1), true);
                                                            xc6 xc6Var = v8Var.H;
                                                            if (xc6Var != null) {
                                                                nm.h3(xc6Var);
                                                                v8Var.H = null;
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        return;
                                                    } else if (v8Var.getParentActivity() != null) {
                                                        if (v8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                                                            v8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                                            return;
                                                        }
                                                        cc1.r0(v8Var.getParentActivity(), 1, new oag(v8Var));
                                                        return;
                                                    } else {
                                                        return;
                                                    }
                                                }
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(v8Var.getParentActivity());
                                                alertDialog$Builder.a.V = fj6.M0(2131746819, null);
                                                alertDialog$Builder.a.X = fj6.M0(2131746821, null);
                                                alertDialog$Builder.j(fj6.M0(2131752495, null), new p8(v8Var, (byte) 1));
                                                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                                v8Var.showDialog(alertDialog$Builder.a);
                                                return;
                                            }
                                            v8Var.presentFragment(new vj1(y69.i(0, "step")), true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (!v8Var.a.getAnimatedDrawable().m0) {
                                            v8Var.a.getAnimatedDrawable().J(0, false, false);
                                            v8Var.a.d();
                                            return;
                                        }
                                        return;
                                    case 2:
                                        if (!v8Var.a.getAnimatedDrawable().m0) {
                                            v8Var.a.getAnimatedDrawable().J(0, false, false);
                                            v8Var.a.d();
                                            return;
                                        }
                                        return;
                                    default:
                                        ((ActionBarLayout) v8Var.getParentLayout()).k(true, false);
                                        return;
                                }
                            }
                        });
                        this.e.setText(fj6.M0(2131747189, null));
                        this.f.setText(fj6.M0(2131752485, null));
                        this.c.setText(fj6.M0(2131751078, null));
                        this.a.d();
                        this.x = true;
                    }
                } else {
                    int[] iArr = new int[8];
                    this.s = iArr;
                    this.a.f(2131624189, 334, 334, iArr);
                    this.a.setScaleType(ImageView.ScaleType.CENTER);
                    this.e.setText(fj6.M0(2131753848, null));
                    this.c.setText(fj6.M0(2131753839, null));
                    this.a.d();
                }
            } else {
                this.d.setVisibility(0);
                this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
                this.a.f(2131624330, 200, 200, null);
                this.a.setOnClickListener(new View.OnClickListener(this) {
                    public final v8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        v8 v8Var = this.b;
                        switch (b2) {
                            case 0:
                                if (v8Var.getParentActivity() != null) {
                                    byte b3 = v8Var.w;
                                    if (b3 != 0) {
                                        if (b3 != 3) {
                                            if (b3 != 5) {
                                                if (b3 == 6) {
                                                    v8Var.presentFragment(new PasscodeActivity(1), true);
                                                    xc6 xc6Var = v8Var.H;
                                                    if (xc6Var != null) {
                                                        nm.h3(xc6Var);
                                                        v8Var.H = null;
                                                        return;
                                                    }
                                                    return;
                                                }
                                                return;
                                            } else if (v8Var.getParentActivity() != null) {
                                                if (v8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                                                    v8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                                    return;
                                                }
                                                cc1.r0(v8Var.getParentActivity(), 1, new oag(v8Var));
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(v8Var.getParentActivity());
                                        alertDialog$Builder.a.V = fj6.M0(2131746819, null);
                                        alertDialog$Builder.a.X = fj6.M0(2131746821, null);
                                        alertDialog$Builder.j(fj6.M0(2131752495, null), new p8(v8Var, (byte) 1));
                                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                        v8Var.showDialog(alertDialog$Builder.a);
                                        return;
                                    }
                                    v8Var.presentFragment(new vj1(y69.i(0, "step")), true);
                                    return;
                                }
                                return;
                            case 1:
                                if (!v8Var.a.getAnimatedDrawable().m0) {
                                    v8Var.a.getAnimatedDrawable().J(0, false, false);
                                    v8Var.a.d();
                                    return;
                                }
                                return;
                            case 2:
                                if (!v8Var.a.getAnimatedDrawable().m0) {
                                    v8Var.a.getAnimatedDrawable().J(0, false, false);
                                    v8Var.a.d();
                                    return;
                                }
                                return;
                            default:
                                ((ActionBarLayout) v8Var.getParentLayout()).k(true, false);
                                return;
                        }
                    }
                });
                t9f userConfig = getUserConfig();
                k2d b2 = getMessagesController().b2(Long.valueOf(userConfig.n));
                if (b2 == null) {
                    b2 = userConfig.f();
                }
                if (b2 != null) {
                    this.d.setText(fj6.a0("PhoneNumberKeepButton", null, 2131746816, mob.l(new StringBuilder("+"), b2.phone, kh8.g())));
                }
                this.d.setOnClickListener(new View.OnClickListener(this) {
                    public final v8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b22 = r2;
                        v8 v8Var = this.b;
                        switch (b22) {
                            case 0:
                                if (v8Var.getParentActivity() != null) {
                                    byte b3 = v8Var.w;
                                    if (b3 != 0) {
                                        if (b3 != 3) {
                                            if (b3 != 5) {
                                                if (b3 == 6) {
                                                    v8Var.presentFragment(new PasscodeActivity(1), true);
                                                    xc6 xc6Var = v8Var.H;
                                                    if (xc6Var != null) {
                                                        nm.h3(xc6Var);
                                                        v8Var.H = null;
                                                        return;
                                                    }
                                                    return;
                                                }
                                                return;
                                            } else if (v8Var.getParentActivity() != null) {
                                                if (v8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                                                    v8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                                    return;
                                                }
                                                cc1.r0(v8Var.getParentActivity(), 1, new oag(v8Var));
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(v8Var.getParentActivity());
                                        alertDialog$Builder.a.V = fj6.M0(2131746819, null);
                                        alertDialog$Builder.a.X = fj6.M0(2131746821, null);
                                        alertDialog$Builder.j(fj6.M0(2131752495, null), new p8(v8Var, (byte) 1));
                                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                        v8Var.showDialog(alertDialog$Builder.a);
                                        return;
                                    }
                                    v8Var.presentFragment(new vj1(y69.i(0, "step")), true);
                                    return;
                                }
                                return;
                            case 1:
                                if (!v8Var.a.getAnimatedDrawable().m0) {
                                    v8Var.a.getAnimatedDrawable().J(0, false, false);
                                    v8Var.a.d();
                                    return;
                                }
                                return;
                            case 2:
                                if (!v8Var.a.getAnimatedDrawable().m0) {
                                    v8Var.a.getAnimatedDrawable().J(0, false, false);
                                    v8Var.a.d();
                                    return;
                                }
                                return;
                            default:
                                ((ActionBarLayout) v8Var.getParentLayout()).k(true, false);
                                return;
                        }
                    }
                });
                this.e.setText(fj6.M0(2131746820, null));
                this.f.setText(nm.X2(fj6.M0(2131746817, null)));
                this.c.setText(fj6.M0(2131746820, null));
                this.a.d();
                this.x = true;
            }
        } else {
            this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.a.f(2131623973, 200, 200, null);
            this.e.setText(fj6.M0(2131752405, null));
            this.f.setText(fj6.M0(2131752406, null));
            this.c.setText(fj6.M0(2131752407, null));
            this.a.d();
            this.x = true;
        }
        if (this.x) {
            this.c.setPadding(nm.M(34.0f), nm.M(8.0f), nm.M(34.0f), nm.M(8.0f));
            this.c.setTextSize(1, 15.0f);
        }
        m0();
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        TextView[] textViewArr = this.n;
        TextView textView = textViewArr[0];
        int i = yle.A6;
        arrayList.add(new cne(textView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(textViewArr[1], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(textViewArr[1], 2, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.D6));
        arrayList.add(new cne(textViewArr[2], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(textViewArr[3], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(textViewArr[4], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(textViewArr[5], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (so2.h(yle.v0(null, yle.X5, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    public final void m0() {
        int i = yle.xi;
        int themedColor = getThemedColor(i);
        int themedColor2 = getThemedColor(yle.yi);
        boolean z = this.K;
        int[] iArr = this.I;
        if (!z || iArr[0] != themedColor || iArr[1] != themedColor2) {
            iArr[0] = themedColor;
            iArr[1] = themedColor2;
            this.K = true;
            this.b.setColors(iArr);
        }
        this.c.setTextColor(yle.v0(null, yle.Bi, false));
        int v0 = yle.v0(null, yle.zi, false);
        if (this.c.getBackground() == null) {
            u8 u8Var = this.c;
            int M = nm.M(24.0f);
            u8Var.setBackground(yle.h0(M, M, M, M, 0, v0, v0));
        } else if (v0 != this.J) {
            yle.G1(this.c.getBackground(), v0, true);
        }
        this.J = v0;
        int[] iArr2 = this.s;
        if (iArr2 != null && this.a != null) {
            iArr2[0] = 3355443;
            iArr2[1] = yle.v0(null, yle.A6, false);
            int[] iArr3 = this.s;
            iArr3[2] = 16777215;
            int i2 = yle.X5;
            iArr3[3] = yle.v0(null, i2, false);
            int[] iArr4 = this.s;
            iArr4[4] = 5285866;
            iArr4[5] = yle.v0(null, i, false);
            int[] iArr5 = this.s;
            iArr5[6] = 2170912;
            iArr5[7] = yle.v0(null, i2, false);
            lc9 lc9Var = this.a;
            int[] iArr6 = this.s;
            ic9 ic9Var = lc9Var.b;
            if (ic9Var != null) {
                ic9Var.n = iArr6;
                ic9Var.C();
            }
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() != null && i == 34) {
            if (iArr.length > 0 && iArr[0] == 0) {
                cc1.r0(getParentActivity(), 1, new oag(this));
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.X = nm.X2(fj6.M0(2131746034, null));
            alertDialog$Builder.j(fj6.M0(2131746832, null), new p8(this, (byte) 0));
            alertDialog$Builder.g(fj6.M0(2131751695, null), null);
            int i2 = yle.F5;
            alertDialog$Builder.l(2131624137, 72, yle.v0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        m0();
    }
}
