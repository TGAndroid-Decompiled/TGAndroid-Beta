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
public final class v8 extends e {
    public fa6 E;
    public final int[] F;
    public int G;
    public boolean H;
    public x89 a;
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
    public y54 y;

    public v8(int i) {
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
            jwb.h(lvb.d6, null, aVar);
            this.actionBar.setBackButtonImage(2131231246);
            jwb.l(this.actionBar, 1, lvb.v8, null);
            jwb.l(this.actionBar, 3, lvb.t8, null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setAddToContainer(false);
            this.actionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 0));
        }
        t8 t8Var = new t8(this, context, (byte) 0);
        this.fragmentView = t8Var;
        jwb.h(lvb.d6, null, t8Var);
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
        int i5 = lvb.G6;
        jwb.X(textView, i5, null);
        this.e.setGravity(1);
        this.e.setPadding(pl.M(32.0f), 0, pl.M(32.0f), 0);
        this.e.setTextSize(1, 24.0f);
        viewGroup.addView(this.e);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        byte b = this.w;
        if (b == 3) {
            i5 = lvb.Fi;
        }
        jwb.X(textView2, i5, null);
        this.d.setGravity(1);
        float f5 = 15.0f;
        this.d.setTextSize(1, 15.0f);
        this.d.setSingleLine(true);
        this.d.setEllipsize(TextUtils.TruncateAt.END);
        this.d.setPadding(pl.M(32.0f), 0, pl.M(32.0f), 0);
        this.d.setVisibility(8);
        viewGroup.addView(this.d);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        jwb.X(textView3, lvb.D6, null);
        this.f.setGravity(1);
        this.f.setLineSpacing(pl.M(2.0f), 1.0f);
        this.f.setTextSize(1, 15.0f);
        if (b != 6 && b != 3) {
            f = 32.0f;
            f2 = 24.0f;
            this.f.setPadding(pl.M(32.0f), 0, pl.M(32.0f), 0);
        } else {
            f = 32.0f;
            f2 = 24.0f;
            this.f.setPadding(pl.M(48.0f), 0, pl.M(48.0f), 0);
        }
        viewGroup.addView(this.f);
        int i6 = 2;
        int i7 = 5;
        if (b == 5) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.h = linearLayout;
            linearLayout.setOrientation(1);
            f3 = 2.0f;
            this.h.setPadding(pl.M(f2), 0, pl.M(f2), 0);
            LinearLayout linearLayout2 = this.h;
            if (ag6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            linearLayout2.setGravity(i);
            viewGroup.addView(this.h);
            int i8 = 0;
            while (i8 < i4) {
                LinearLayout i9 = io9.i(context, 0);
                LinearLayout linearLayout3 = this.h;
                if (i8 != i6) {
                    f4 = 7.0f;
                } else {
                    f4 = 0.0f;
                }
                linearLayout3.addView(i9, j0f.k(0.0f, 0.0f, 0.0f, f4, -2, -2));
                int i10 = i8 << 1;
                TextView textView4 = new TextView(context);
                TextView[] textViewArr = this.n;
                textViewArr[i10] = textView4;
                int i11 = lvb.G6;
                jwb.X(textView4, i11, null);
                TextView textView5 = textViewArr[i10];
                if (ag6.a0) {
                    i2 = i7;
                } else {
                    i2 = 3;
                }
                textView5.setGravity(i2);
                textViewArr[i10].setTextSize(1, f5);
                TextView textView6 = textViewArr[i10];
                if (ag6.a0) {
                    str = ".%d";
                } else {
                    str = "%d.";
                }
                int i12 = i8 + 1;
                textView6.setText(String.format(str, Integer.valueOf(i12)));
                textViewArr[i10].setTypeface(pl.o());
                int i13 = i10 + 1;
                TextView textView7 = new TextView(context);
                textViewArr[i13] = textView7;
                jwb.X(textView7, i11, null);
                TextView textView8 = textViewArr[i13];
                if (ag6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                textView8.setGravity(i3);
                textViewArr[i13].setTextSize(1, f5);
                if (i8 == 0) {
                    jwb.G(textViewArr[i13], lvb.J6, null);
                    jwb.C(textViewArr[i13], lvb.K6, null);
                    String M0 = ag6.M0(2131753877, null);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                    int indexOf = M0.indexOf(42);
                    int lastIndexOf = M0.lastIndexOf(42);
                    if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                        textViewArr[i13].setMovementMethod(new ll((byte) 0));
                        spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                        spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                        spannableStringBuilder.setSpan(new vfc(ag6.M0(2131753878, null), (cub) null), indexOf, lastIndexOf - 1, 33);
                    }
                    textViewArr[i13].setText(spannableStringBuilder);
                } else if (i8 == 1) {
                    textViewArr[i13].setText(ag6.M0(2131753876, null));
                } else {
                    textViewArr[i13].setText(ag6.M0(2131753875, null));
                }
                if (ag6.a0) {
                    i9.setGravity(5);
                    i9.addView(textViewArr[i13], j0f.l(1.0f, 0, -2));
                    i9.addView(textViewArr[i10], j0f.k(4.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                } else {
                    i9.addView(textViewArr[i10], j0f.k(0.0f, 0.0f, 4.0f, 0.0f, -2, -2));
                    i9.addView(textViewArr[i13], j0f.o(-2, -2));
                }
                i8 = i12;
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
        jwb.X(textView9, lvb.D6, null);
        this.r.setGravity(1);
        this.r.setLineSpacing(pl.M(f3), 1.0f);
        this.r.setTextSize(1, 13.0f);
        this.r.setVisibility(8);
        this.r.setPadding(pl.M(f), 0, pl.M(f), 0);
        viewGroup.addView(this.r);
        this.b = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        u8 u8Var = new u8(this, context);
        this.c = u8Var;
        x6f.b(u8Var, 0.02f, 1.2f);
        this.c.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
        this.c.setGravity(17);
        jwb.X(this.c, lvb.Ji, null);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(pl.o());
        u8 u8Var2 = this.c;
        int M = pl.M(f2);
        int i14 = lvb.Hi;
        int w0 = lvb.w0(null, i14, false);
        jwb.R(u8Var2, lvb.i0(M, M, M, M, 0, w0, w0), null, jwb.M(i14), null);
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
                                            fa6 fa6Var = v8Var.E;
                                            if (fa6Var != null) {
                                                pl.e3(fa6Var);
                                                v8Var.E = null;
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
                                        mb1.j0(v8Var.getParentActivity(), 1, new ghd(v8Var));
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(v8Var.getParentActivity());
                                alertDialog$Builder.a.S = ag6.M0(2131746961, null);
                                alertDialog$Builder.a.U = ag6.M0(2131746963, null);
                                alertDialog$Builder.j(ag6.M0(2131752525, null), new p8(v8Var, (byte) 1));
                                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                v8Var.showDialog(alertDialog$Builder.a);
                                return;
                            }
                            v8Var.presentFragment(new hj1(wx6.j(0, "step")), true);
                            return;
                        }
                        return;
                    case 1:
                        if (!v8Var.a.getAnimatedDrawable().l0) {
                            v8Var.a.getAnimatedDrawable().J(0, false, false);
                            v8Var.a.d();
                            return;
                        }
                        return;
                    case 2:
                        if (!v8Var.a.getAnimatedDrawable().l0) {
                            v8Var.a.getAnimatedDrawable().J(0, false, false);
                            v8Var.a.d();
                            return;
                        }
                        return;
                    default:
                        ((ActionBarLayout) v8Var.getParentLayout()).j(true, false);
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
                                                            fa6 fa6Var = v8Var.E;
                                                            if (fa6Var != null) {
                                                                pl.e3(fa6Var);
                                                                v8Var.E = null;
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
                                                        mb1.j0(v8Var.getParentActivity(), 1, new ghd(v8Var));
                                                        return;
                                                    } else {
                                                        return;
                                                    }
                                                }
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(v8Var.getParentActivity());
                                                alertDialog$Builder.a.S = ag6.M0(2131746961, null);
                                                alertDialog$Builder.a.U = ag6.M0(2131746963, null);
                                                alertDialog$Builder.j(ag6.M0(2131752525, null), new p8(v8Var, (byte) 1));
                                                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                                v8Var.showDialog(alertDialog$Builder.a);
                                                return;
                                            }
                                            v8Var.presentFragment(new hj1(wx6.j(0, "step")), true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (!v8Var.a.getAnimatedDrawable().l0) {
                                            v8Var.a.getAnimatedDrawable().J(0, false, false);
                                            v8Var.a.d();
                                            return;
                                        }
                                        return;
                                    case 2:
                                        if (!v8Var.a.getAnimatedDrawable().l0) {
                                            v8Var.a.getAnimatedDrawable().J(0, false, false);
                                            v8Var.a.d();
                                            return;
                                        }
                                        return;
                                    default:
                                        ((ActionBarLayout) v8Var.getParentLayout()).j(true, false);
                                        return;
                                }
                            }
                        });
                        this.e.setText(ag6.M0(2131747331, null));
                        this.f.setText(ag6.M0(2131752515, null));
                        this.c.setText(ag6.M0(2131751112, null));
                        this.a.d();
                        this.x = true;
                    }
                } else {
                    int[] iArr = new int[8];
                    this.s = iArr;
                    this.a.f(2131624171, 334, 334, iArr);
                    this.a.setScaleType(ImageView.ScaleType.CENTER);
                    this.e.setText(ag6.M0(2131753879, null));
                    this.c.setText(ag6.M0(2131753870, null));
                    this.a.d();
                }
            } else {
                this.d.setVisibility(0);
                this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
                this.a.f(2131624315, 200, 200, null);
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
                                                    fa6 fa6Var = v8Var.E;
                                                    if (fa6Var != null) {
                                                        pl.e3(fa6Var);
                                                        v8Var.E = null;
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
                                                mb1.j0(v8Var.getParentActivity(), 1, new ghd(v8Var));
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(v8Var.getParentActivity());
                                        alertDialog$Builder.a.S = ag6.M0(2131746961, null);
                                        alertDialog$Builder.a.U = ag6.M0(2131746963, null);
                                        alertDialog$Builder.j(ag6.M0(2131752525, null), new p8(v8Var, (byte) 1));
                                        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                        v8Var.showDialog(alertDialog$Builder.a);
                                        return;
                                    }
                                    v8Var.presentFragment(new hj1(wx6.j(0, "step")), true);
                                    return;
                                }
                                return;
                            case 1:
                                if (!v8Var.a.getAnimatedDrawable().l0) {
                                    v8Var.a.getAnimatedDrawable().J(0, false, false);
                                    v8Var.a.d();
                                    return;
                                }
                                return;
                            case 2:
                                if (!v8Var.a.getAnimatedDrawable().l0) {
                                    v8Var.a.getAnimatedDrawable().J(0, false, false);
                                    v8Var.a.d();
                                    return;
                                }
                                return;
                            default:
                                ((ActionBarLayout) v8Var.getParentLayout()).j(true, false);
                                return;
                        }
                    }
                });
                nic userConfig = getUserConfig();
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(userConfig.n));
                if (X1 == null) {
                    X1 = userConfig.f();
                }
                if (X1 != null) {
                    this.d.setText(ag6.a0("PhoneNumberKeepButton", null, 2131746958, wub.l(new StringBuilder("+"), X1.phone, nd8.g())));
                }
                this.d.setOnClickListener(new View.OnClickListener(this) {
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
                                                    fa6 fa6Var = v8Var.E;
                                                    if (fa6Var != null) {
                                                        pl.e3(fa6Var);
                                                        v8Var.E = null;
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
                                                mb1.j0(v8Var.getParentActivity(), 1, new ghd(v8Var));
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(v8Var.getParentActivity());
                                        alertDialog$Builder.a.S = ag6.M0(2131746961, null);
                                        alertDialog$Builder.a.U = ag6.M0(2131746963, null);
                                        alertDialog$Builder.j(ag6.M0(2131752525, null), new p8(v8Var, (byte) 1));
                                        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                        v8Var.showDialog(alertDialog$Builder.a);
                                        return;
                                    }
                                    v8Var.presentFragment(new hj1(wx6.j(0, "step")), true);
                                    return;
                                }
                                return;
                            case 1:
                                if (!v8Var.a.getAnimatedDrawable().l0) {
                                    v8Var.a.getAnimatedDrawable().J(0, false, false);
                                    v8Var.a.d();
                                    return;
                                }
                                return;
                            case 2:
                                if (!v8Var.a.getAnimatedDrawable().l0) {
                                    v8Var.a.getAnimatedDrawable().J(0, false, false);
                                    v8Var.a.d();
                                    return;
                                }
                                return;
                            default:
                                ((ActionBarLayout) v8Var.getParentLayout()).j(true, false);
                                return;
                        }
                    }
                });
                this.e.setText(ag6.M0(2131746962, null));
                this.f.setText(pl.U2(ag6.M0(2131746959, null)));
                this.c.setText(ag6.M0(2131746962, null));
                this.a.d();
                this.x = true;
            }
        } else {
            this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.a.f(2131623973, 200, 200, null);
            this.e.setText(ag6.M0(2131752435, null));
            this.f.setText(ag6.M0(2131752436, null));
            this.c.setText(ag6.M0(2131752437, null));
            this.a.d();
            this.x = true;
        }
        if (this.x) {
            this.c.setPadding(pl.M(34.0f), pl.M(8.0f), pl.M(34.0f), pl.M(8.0f));
            this.c.setTextSize(1, 15.0f);
        }
        e0();
        return this.fragmentView;
    }

    public final void e0() {
        int i = lvb.Fi;
        int themedColor = getThemedColor(i);
        int themedColor2 = getThemedColor(lvb.Gi);
        boolean z = this.H;
        int[] iArr = this.F;
        if (!z || iArr[0] != themedColor || iArr[1] != themedColor2) {
            iArr[0] = themedColor;
            iArr[1] = themedColor2;
            this.H = true;
            this.b.setColors(iArr);
        }
        this.c.setTextColor(lvb.w0(null, lvb.Ji, false));
        int w0 = lvb.w0(null, lvb.Hi, false);
        if (this.c.getBackground() == null) {
            u8 u8Var = this.c;
            int M = pl.M(24.0f);
            u8Var.setBackground(lvb.i0(M, M, M, M, 0, w0, w0));
        } else if (w0 != this.G) {
            lvb.F1(this.c.getBackground(), w0, true);
        }
        this.G = w0;
        int[] iArr2 = this.s;
        if (iArr2 != null && this.a != null) {
            iArr2[0] = 3355443;
            iArr2[1] = lvb.w0(null, lvb.G6, false);
            int[] iArr3 = this.s;
            iArr3[2] = 16777215;
            int i2 = lvb.d6;
            iArr3[3] = lvb.w0(null, i2, false);
            int[] iArr4 = this.s;
            iArr4[4] = 5285866;
            iArr4[5] = lvb.w0(null, i, false);
            int[] iArr5 = this.s;
            iArr5[6] = 2170912;
            iArr5[7] = lvb.w0(null, i2, false);
            x89 x89Var = this.a;
            int[] iArr6 = this.s;
            u89 u89Var = x89Var.b;
            if (u89Var != null) {
                u89Var.n = iArr6;
                u89Var.C();
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        TextView[] textViewArr = this.n;
        TextView textView = textViewArr[0];
        int i = lvb.G6;
        arrayList.add(new lwb(textView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(textViewArr[1], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(textViewArr[1], 2, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.J6));
        arrayList.add(new lwb(textViewArr[2], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(textViewArr[3], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(textViewArr[4], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(textViewArr[5], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (mo2.h(lvb.w0(null, lvb.d6, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() != null && i == 34) {
            if (iArr.length > 0 && iArr[0] == 0) {
                mb1.j0(getParentActivity(), 1, new ghd(this));
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.U = pl.U2(ag6.M0(2131746177, null));
            alertDialog$Builder.j(ag6.M0(2131746974, null), new p8(this, (byte) 0));
            alertDialog$Builder.g(ag6.M0(2131751729, null), null);
            int i2 = lvb.L5;
            alertDialog$Builder.l(2131624119, 72, lvb.w0(null, i2, false), null);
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
