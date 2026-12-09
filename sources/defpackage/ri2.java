package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.CheckBoxSquare;
public final class ri2 extends FrameLayout {
    public final byte E;
    public final byte F;
    public boolean G;
    public boolean H;
    public final boolean I;
    public View J;
    public View K;
    public int a;
    public final iwb b;
    public final eg1 c;
    public final pi2 d;
    public final View e;
    public final TextView f;
    public final View h;
    public final CheckBoxSquare n;
    public final mi2 r;
    public View s;
    public final qi2 w;
    public final lf0 x;
    public final zc0 y;

    public ri2(Context context, int i, int i2, boolean z, iwb iwbVar) {
        super(context);
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        this.b = iwbVar;
        this.E = i;
        this.I = z;
        boolean z2 = true;
        if (z) {
            pi2 pi2Var = new pi2(this, context, (byte) 0);
            this.d = pi2Var;
            dv7.i(pi2Var);
            pi2Var.setEllipsizeByGradient(true);
            pi2Var.setRightPadding(bm.M(8.0f));
            pi2Var.getDrawable().r(true, false);
            if (i != 1 && i != 5) {
                i22 = nwb.G6;
            } else {
                i22 = nwb.j5;
            }
            pi2Var.setTag(Integer.valueOf(nwb.w0(i22, iwbVar)));
            pi2Var.setTextSize(bm.M(16.0f));
            if (i == 7) {
                pi2Var.setTypeface(bm.o());
            }
            if (i == 3) {
                pi2Var.setGravity(19);
                addView(pi2Var, k1f.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                pi2Var.setPadding(0, 0, 0, bm.M(3.0f));
            } else {
                pi2Var.setRightPadding(bm.M(i2));
                if (kh6.a0) {
                    i23 = 5;
                } else {
                    i23 = 3;
                }
                pi2Var.setGravity(i23 | 16);
                if (i == 2) {
                    boolean z3 = kh6.a0;
                    if (z3) {
                        i28 = 5;
                    } else {
                        i28 = 3;
                    }
                    int i31 = i28 | 16;
                    if (z3) {
                        i29 = 8;
                    } else {
                        i29 = 29;
                    }
                    float f = i29;
                    if (z3) {
                        i30 = 29;
                    } else {
                        i30 = 8;
                    }
                    addView(pi2Var, k1f.d(-1, -2.0f, i31, f, 0.0f, i30, 0.0f));
                } else {
                    if (a()) {
                        i24 = 56;
                    } else {
                        i24 = 46;
                    }
                    i24 = i == 7 ? i24 + 39 : i24;
                    boolean z4 = kh6.a0;
                    if (z4) {
                        i25 = 5;
                    } else {
                        i25 = 3;
                    }
                    int i32 = i25 | 16;
                    if (z4) {
                        i26 = i2;
                    } else {
                        i26 = (i2 - 17) + i24;
                    }
                    float f2 = i26;
                    if (z4) {
                        i27 = (i2 - 17) + i24;
                    } else {
                        i27 = i2;
                    }
                    addView(pi2Var, k1f.d(-1, -2.0f, i32, f2, 0.0f, i27, 0.0f));
                }
            }
            this.e = pi2Var;
        } else {
            eg1 eg1Var = new eg1((byte) 2, context, this);
            this.c = eg1Var;
            dv7.i(eg1Var);
            if (i != 1 && i != 5) {
                i3 = nwb.G6;
            } else {
                i3 = nwb.j5;
            }
            eg1Var.setTag(Integer.valueOf(nwb.w0(i3, iwbVar)));
            eg1Var.setTextSize(1, 16.0f);
            eg1Var.setLines(1);
            eg1Var.setMaxLines(1);
            eg1Var.setSingleLine(true);
            eg1Var.setEllipsize(TextUtils.TruncateAt.END);
            if (i == 7) {
                eg1Var.setTypeface(bm.o());
            }
            if (i == 3) {
                eg1Var.setGravity(19);
                addView(eg1Var, k1f.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                eg1Var.setPadding(0, 0, 0, bm.M(3.0f));
            } else {
                if (kh6.a0) {
                    i4 = 5;
                } else {
                    i4 = 3;
                }
                eg1Var.setGravity(i4 | 16);
                if (i == 2) {
                    boolean z5 = kh6.a0;
                    if (z5) {
                        i10 = 5;
                    } else {
                        i10 = 3;
                    }
                    int i33 = i10 | 16;
                    if (z5) {
                        i11 = 8;
                    } else {
                        i11 = 29;
                    }
                    float f3 = i11;
                    if (z5) {
                        i12 = 29;
                    } else {
                        i12 = 8;
                    }
                    addView(eg1Var, k1f.d(-1, -2.0f, i33, f3, 0.0f, i12, 0.0f));
                } else {
                    if (a()) {
                        i5 = 56;
                    } else {
                        i5 = 46;
                    }
                    i5 = i == 7 ? i5 + 39 : i5;
                    if (a()) {
                        i6 = -2;
                    } else {
                        i6 = -1;
                    }
                    int i34 = i6;
                    boolean z6 = kh6.a0;
                    if (z6) {
                        i7 = 5;
                    } else {
                        i7 = 3;
                    }
                    int i35 = i7 | 16;
                    if (z6) {
                        i8 = i2;
                    } else {
                        i8 = (i2 - 17) + i5;
                    }
                    float f4 = i8;
                    if (z6) {
                        i9 = (i2 - 17) + i5;
                    } else {
                        i9 = i2;
                    }
                    addView(eg1Var, k1f.d(i34, -2.0f, i35, f4, 0.0f, i9, 0.0f));
                }
            }
            this.e = eg1Var;
        }
        TextView textView = new TextView(context);
        this.f = textView;
        if (i != 1 && i != 5) {
            i13 = nwb.I6;
        } else {
            i13 = nwb.m5;
        }
        textView.setTag(Integer.valueOf(i13));
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (kh6.a0) {
            i14 = 3;
        } else {
            i14 = 5;
        }
        textView.setGravity(i14 | 16);
        if (kh6.a0) {
            i15 = 3;
        } else {
            i15 = 5;
        }
        int i36 = i15 | 48;
        float f5 = i2;
        addView(textView, k1f.d(-2, -1.0f, i36, f5, 0.0f, f5, 0.0f));
        if (a()) {
            mi2 mi2Var = new mi2(21, iwbVar, context);
            this.r = mi2Var;
            this.h = mi2Var;
            mi2Var.setDrawUnchecked(true);
            mi2Var.a(true, false);
            mi2Var.setDrawBackgroundAsArc(10);
            this.F = (byte) 21;
            boolean z7 = kh6.a0;
            int i37 = (z7 ? 5 : 3) | 48;
            if (z7) {
                i20 = 0;
            } else {
                i20 = i2;
            }
            float f6 = i20;
            if (z7) {
                i21 = i2;
            } else {
                i21 = 0;
            }
            addView(mi2Var, k1f.d(21, 21.0f, i37, f6, 16.0f, i21, 0.0f));
        } else {
            if (i != 1 && i != 5) {
                z2 = false;
            }
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(iwbVar, context, z2);
            this.n = checkBoxSquare;
            this.h = checkBoxSquare;
            this.F = (byte) 18;
            if (i == 5) {
                boolean z8 = kh6.a0;
                int i38 = (z8 ? 5 : 3) | 16;
                if (z8) {
                    i18 = 0;
                } else {
                    i18 = i2;
                }
                float f7 = i18;
                if (z8) {
                    i19 = i2;
                } else {
                    i19 = 0;
                }
                addView(checkBoxSquare, k1f.d(18, 18.0f, i38, f7, 0.0f, i19, 0.0f));
            } else if (i == 3) {
                addView(checkBoxSquare, k1f.d(18, 18.0f, 51, 0.0f, 15.0f, 0.0f, 0.0f));
            } else {
                boolean z9 = kh6.a0;
                if (i == 2) {
                    addView(checkBoxSquare, k1f.d(18, 18.0f, (z9 ? 5 : 3) | 48, 0.0f, 15.0f, 0.0f, 0.0f));
                } else {
                    int i39 = (z9 ? 5 : 3) | 48;
                    if (z9) {
                        i16 = 0;
                    } else {
                        i16 = i2;
                    }
                    float f8 = i16;
                    if (z9) {
                        i17 = i2;
                    } else {
                        i17 = 0;
                    }
                    addView(checkBoxSquare, k1f.d(18, 18.0f, i39, f8, 16.0f, i17, 0.0f));
                }
            }
        }
        if (i == 6) {
            qi2 qi2Var = new qi2(this, context, 2131232170);
            this.w = qi2Var;
            addView(qi2Var, k1f.i(-2.0f, -2.0f, 8388629, f5, 0.0f, i2 - 11, 0.0f));
        } else if (i == 8) {
            qi2 qi2Var2 = new qi2(this, context, 0);
            this.w = qi2Var2;
            addView(qi2Var2, k1f.i(-2.0f, -2.0f, 8388629, f5, 0.0f, i2 - 11, 0.0f));
        } else if (i == 7) {
            this.y = new zc0((iwb) null);
            lf0 lf0Var = new lf0(context);
            this.x = lf0Var;
            lf0Var.setRoundRadius(bm.M(17.0f));
            addView(lf0Var, k1f.i(34.0f, 34.0f, 8388627, 56.0f, 0.0f, 0.0f, 0.0f));
        }
        g();
    }

    public final boolean a() {
        byte b = this.E;
        if (b != 4 && b != 8 && b != 6 && b != 7) {
            return false;
        }
        return true;
    }

    public final boolean b() {
        mi2 mi2Var = this.r;
        if (mi2Var != null) {
            return mi2Var.a.q;
        }
        return this.n.h;
    }

    public final void c(boolean z, boolean z2) {
        mi2 mi2Var = this.r;
        if (mi2Var != null) {
            mi2Var.a(z, z2);
        } else {
            this.n.a(z, z2);
        }
    }

    public final void d(k1 k1Var, t tVar) {
        int i;
        View view = this.J;
        if (k1Var == null) {
            if (view != null) {
                removeView(view);
                this.J = null;
            }
        } else {
            if (view == null) {
                View view2 = new View(getContext());
                this.J = view2;
                int i2 = nwb.i6;
                iwb iwbVar = this.b;
                pg0 f0 = nwb.f0(nwb.w0(i2, iwbVar), 2, -1);
                hxb M = lxb.M(i2);
                view2.setBackground(f0);
                lxb.j(view2, f0, null, M, iwbVar);
                addView(this.J, k1f.e(-1, -1, 119));
            }
            this.J.setOnClickListener(k1Var);
        }
        View view3 = this.K;
        if (tVar == null) {
            if (view3 != null) {
                removeView(view3);
                this.K = null;
                return;
            }
            return;
        }
        if (view3 == null) {
            View view4 = new View(getContext());
            this.K = view4;
            if (kh6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            addView(view4, k1f.e(56, -1, i));
        }
        this.K.setOnClickListener(tVar);
    }

    public final void e(CharSequence charSequence, String str, boolean z, boolean z2, boolean z3) {
        if (this.I) {
            pi2 pi2Var = this.d;
            pi2Var.c(dy3.m(charSequence, pi2Var.getPaint().getFontMetricsInt(), false, null, 0), z3, true);
        } else {
            this.c.setText(charSequence);
        }
        mi2 mi2Var = this.r;
        if (mi2Var != null) {
            mi2Var.a(z, z3);
        } else {
            this.n.a(z, z3);
        }
        this.f.setText(str);
        this.G = z2;
        setWillNotDraw(!z2);
    }

    public final void f() {
        float f;
        float left;
        View view = this.e;
        if (this.s == null) {
            return;
        }
        try {
            f = view.getMeasuredWidth();
        } catch (Exception unused) {
            f = 0.0f;
        }
        if (kh6.a0) {
            left = (view.getRight() - f) - bm.M(20.0f);
        } else {
            left = view.getLeft() + f + bm.M(4.0f);
        }
        this.s.setTranslationX(left);
    }

    public final void g() {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z = this.I;
        iwb iwbVar = this.b;
        byte b = this.E;
        if (z) {
            if (b != 1 && b != 5) {
                i4 = nwb.G6;
            } else {
                i4 = nwb.j5;
            }
            lxb.U(this.d, i4, iwbVar);
        } else {
            if (b != 1 && b != 5) {
                i = nwb.G6;
            } else {
                i = nwb.j5;
            }
            eg1 eg1Var = this.c;
            lxb.X(eg1Var, i, iwbVar);
            if (b != 1 && b != 5) {
                i2 = nwb.J6;
            } else {
                i2 = nwb.k5;
            }
            lxb.G(eg1Var, i2, iwbVar);
        }
        if (b != 1 && b != 5) {
            i3 = nwb.I6;
        } else {
            i3 = nwb.m5;
        }
        lxb.X(this.f, i3, iwbVar);
    }

    public io getAnimatedTextView() {
        return this.d;
    }

    public mi2 getCheckBoxRound() {
        return this.r;
    }

    public View getCheckBoxView() {
        return this.h;
    }

    public TextView getTextView() {
        return this.c;
    }

    public TextView getValueTextView() {
        return this.f;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        Paint paint;
        float f2;
        if (this.G) {
            if (a()) {
                f = 60.0f;
            } else {
                f = 20.0f;
            }
            int M = bm.M(f) + ((int) Math.abs(this.e.getTranslationX()));
            if (this.E == 7) {
                M += bm.M(39.0f);
            }
            iwb iwbVar = this.b;
            if (iwbVar != null) {
                paint = iwbVar.e("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = nwb.j0;
            }
            Paint paint2 = paint;
            if (kh6.a0) {
                f2 = 0.0f;
            } else {
                f2 = M;
            }
            float f3 = f2;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!kh6.a0) {
                M = 0;
            }
            canvas.drawLine(f3, measuredHeight, measuredWidth - M, getMeasuredHeight() - 1, paint2);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        accessibilityNodeInfo.setCheckable(true);
        pi2 pi2Var = this.d;
        if (pi2Var != null) {
            accessibilityNodeInfo.setText(pi2Var.getText());
        } else {
            eg1 eg1Var = this.c;
            if (eg1Var != null) {
                accessibilityNodeInfo.setText(eg1Var.getText());
            }
        }
        accessibilityNodeInfo.setChecked(b());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int size = View.MeasureSpec.getSize(i);
        View view = this.h;
        byte b = this.F;
        View view2 = this.e;
        TextView textView = this.f;
        byte b2 = this.E;
        if (b2 == 3) {
            textView.measure(View.MeasureSpec.makeMeasureSpec(bm.M(10.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), 1073741824));
            view2.measure(View.MeasureSpec.makeMeasureSpec(size - bm.M(34.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), Integer.MIN_VALUE));
            float f2 = b;
            view.measure(View.MeasureSpec.makeMeasureSpec(bm.M(f2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(f2), 1073741824));
            setMeasuredDimension(bm.M(29.0f) + view2.getMeasuredWidth(), bm.M(50.0f));
        } else if (this.H) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), 0);
        } else {
            setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(50.0f) + (this.G ? 1 : 0));
            int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            if (a()) {
                f = 60.0f;
            } else {
                f = 34.0f;
            }
            int M = measuredWidth - bm.M(f);
            if (this.I) {
                M += (int) this.d.getRightPadding();
            }
            if (b2 == 7) {
                M -= bm.M(34.0f);
            }
            if (textView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                M -= ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin;
            }
            int i3 = M / 2;
            textView.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            int measuredWidth2 = textView.getMeasuredWidth();
            qi2 qi2Var = this.w;
            if (qi2Var != null) {
                qi2Var.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                measuredWidth2 = k10.A(11.0f, qi2Var.getMeasuredWidth(), measuredWidth2);
            }
            if (view2.getLayoutParams().width == -1) {
                view2.measure(js8.f(8.0f, (M - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), Integer.MIN_VALUE));
            } else {
                view2.measure(js8.f(8.0f, (M - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), Integer.MIN_VALUE));
            }
            lf0 lf0Var = this.x;
            if (lf0Var != null) {
                lf0Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(34.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(34.0f), 1073741824));
            }
            float f3 = b;
            view.measure(View.MeasureSpec.makeMeasureSpec(bm.M(f3), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(f3), 1073741824));
        }
        View view3 = this.J;
        if (view3 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
            this.J.measure(View.MeasureSpec.makeMeasureSpec((size - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), 1073741824));
        }
        View view4 = this.K;
        if (view4 != null) {
            view4.measure(View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), 1073741824));
        }
        View view5 = this.s;
        if (view5 != null) {
            view5.measure(View.MeasureSpec.makeMeasureSpec(bm.M(16.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(16.0f), 1073741824));
        }
    }

    public void setCollapsed(Boolean bool) {
        float f;
        View view = this.s;
        if (bool == null) {
            if (view != null) {
                removeView(view);
                this.s = null;
                return;
            }
            return;
        }
        if (view == null) {
            this.s = new View(getContext());
            Drawable mutate = getContext().getResources().getDrawable(2131230874).mutate();
            lxb.x(this, mutate, nwb.G6, this.b, PorterDuff.Mode.MULTIPLY);
            this.s.setBackground(mutate);
            addView(this.s, k1f.e(16, 16, 16));
        }
        f();
        this.s.animate().cancel();
        ViewPropertyAnimator animate = this.s.animate();
        if (bool.booleanValue()) {
            f = 0.0f;
        } else {
            f = 180.0f;
        }
        animate.rotation(f).setDuration(340L).setInterpolator(t63.h).start();
    }

    @Override
    public void setEnabled(boolean z) {
        float f;
        float f2;
        super.setEnabled(z);
        float f3 = 0.5f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        this.e.setAlpha(f);
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.5f;
        }
        this.f.setAlpha(f2);
        if (z) {
            f3 = 1.0f;
        }
        this.h.setAlpha(f3);
    }

    public void setIcon(int i) {
        this.r.setIcon(i);
    }

    public void setMultiline(boolean z) {
        if (this.I) {
            return;
        }
        this.H = z;
        View view = this.e;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        View view2 = this.h;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view2.getLayoutParams();
        boolean z2 = this.H;
        eg1 eg1Var = this.c;
        if (z2) {
            eg1Var.setLines(0);
            eg1Var.setMaxLines(0);
            eg1Var.setSingleLine(false);
            eg1Var.setEllipsize(null);
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 16;
            layoutParams2.topMargin = 0;
        } else {
            eg1Var.setLines(1);
            eg1Var.setMaxLines(1);
            eg1Var.setSingleLine(true);
            eg1Var.setEllipsize(TextUtils.TruncateAt.END);
            view.setPadding(0, 0, 0, 0);
            layoutParams.height = -1;
            layoutParams.topMargin = 0;
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 48;
            layoutParams2.topMargin = bm.M(15.0f);
        }
        view.setLayoutParams(layoutParams);
        view2.setLayoutParams(layoutParams2);
    }

    public void setNeedDivider(boolean z) {
        this.G = z;
    }

    public void setPad(int i) {
        int i2;
        int i3 = i * 40;
        if (kh6.a0) {
            i2 = -1;
        } else {
            i2 = 1;
        }
        int M = bm.M(i3 * i2);
        View view = this.h;
        if (view != null) {
            view.setTranslationX(M);
        }
        float f = M;
        this.e.setTranslationX(f);
        lf0 lf0Var = this.x;
        if (lf0Var != null) {
            lf0Var.setTranslationX(f);
        }
        View view2 = this.J;
        if (view2 != null) {
            view2.setTranslationX(f);
        }
        View view3 = this.K;
        if (view3 != null) {
            view3.setTranslationX(f);
        }
    }

    public void setTextColor(int i) {
        int i2;
        if (this.I) {
            pi2 pi2Var = this.d;
            lxb.q(pi2Var);
            pi2Var.setTextColor(i);
            return;
        }
        eg1 eg1Var = this.c;
        lxb.q(eg1Var);
        eg1Var.setTextColor(i);
        byte b = this.E;
        if (b != 1 && b != 5) {
            i2 = nwb.J6;
        } else {
            i2 = nwb.k5;
        }
        if (eg1Var.getLinkTextColors() != null) {
            int defaultColor = eg1Var.getLinkTextColors().getDefaultColor();
            iwb iwbVar = this.b;
            if (defaultColor == nwb.w0(i2, iwbVar)) {
                lxb.G(eg1Var, i2, iwbVar);
            }
        }
    }

    public void setUserOrChat(TLObject tLObject) {
        String o;
        zc0 zc0Var = this.y;
        zc0Var.k(tLObject);
        this.x.g(tLObject, zc0Var);
        boolean z = tLObject instanceof TLRPC.User;
        if (z) {
            o = bkc.r((TLRPC.User) tLObject);
        } else {
            o = sx2.o(tLObject);
        }
        if (z && ((TLRPC.User) tLObject).id == xi7.s1(njc.t0).O3) {
            o = kh6.M0(2131752428, null);
        }
        if (this.I) {
            pi2 pi2Var = this.d;
            pi2Var.setText(dy3.m(o, pi2Var.getPaint().getFontMetricsInt(), false, null, 0));
            return;
        }
        this.c.setText(o);
    }

    public ri2(Context context, int i) {
        this(context, i, 17, false, null);
    }

    public ri2(int i, iwb iwbVar, Context context) {
        this(context, i, 17, false, iwbVar);
    }
}
