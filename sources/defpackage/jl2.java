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
public final class jl2 extends FrameLayout {
    public final byte H;
    public final byte I;
    public boolean J;
    public boolean K;
    public final boolean L;
    public View M;
    public View N;
    public int a;
    public final h8c b;
    public final yh1 c;
    public final hl2 d;
    public final View e;
    public final TextView f;
    public final View h;
    public final CheckBoxSquare n;
    public final fl2 r;
    public View s;
    public final il2 w;
    public final yg0 x;
    public final le0 y;

    public jl2(int i, int i2, h8c h8cVar, Context context, boolean z) {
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
        this.b = h8cVar;
        this.H = i;
        this.L = z;
        boolean z2 = true;
        if (z) {
            hl2 hl2Var = new hl2(this, context, (byte) 0);
            this.d = hl2Var;
            j38.i(hl2Var);
            hl2Var.setEllipsizeByGradient(true);
            hl2Var.setRightPadding(cn.M(8.0f));
            hl2Var.getDrawable().r(true, false);
            if (i != 1 && i != 5) {
                i22 = l8c.A6;
            } else {
                i22 = l8c.d5;
            }
            hl2Var.setTag(Integer.valueOf(l8c.u0(i22, h8cVar)));
            hl2Var.setTextSize(cn.M(16.0f));
            if (i == 7) {
                hl2Var.setTypeface(cn.o());
            }
            if (i == 3) {
                hl2Var.setGravity(19);
                addView(hl2Var, mgf.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                hl2Var.setPadding(0, 0, 0, cn.M(3.0f));
            } else {
                hl2Var.setRightPadding(cn.M(i2));
                if (xo6.a0) {
                    i23 = 5;
                } else {
                    i23 = 3;
                }
                hl2Var.setGravity(i23 | 16);
                if (i == 2) {
                    boolean z3 = xo6.a0;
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
                    addView(hl2Var, mgf.d(-1, -2.0f, i31, f, 0.0f, i30, 0.0f));
                } else {
                    if (a()) {
                        i24 = 56;
                    } else {
                        i24 = 46;
                    }
                    i24 = i == 7 ? i24 + 39 : i24;
                    boolean z4 = xo6.a0;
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
                    addView(hl2Var, mgf.d(-1, -2.0f, i32, f2, 0.0f, i27, 0.0f));
                }
            }
            this.e = hl2Var;
        } else {
            yh1 yh1Var = new yh1((byte) 2, context, this);
            this.c = yh1Var;
            j38.i(yh1Var);
            if (i != 1 && i != 5) {
                i3 = l8c.A6;
            } else {
                i3 = l8c.d5;
            }
            yh1Var.setTag(Integer.valueOf(l8c.u0(i3, h8cVar)));
            yh1Var.setTextSize(1, 16.0f);
            yh1Var.setLines(1);
            yh1Var.setMaxLines(1);
            yh1Var.setSingleLine(true);
            yh1Var.setEllipsize(TextUtils.TruncateAt.END);
            if (i == 7) {
                yh1Var.setTypeface(cn.o());
            }
            if (i == 3) {
                yh1Var.setGravity(19);
                addView(yh1Var, mgf.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                yh1Var.setPadding(0, 0, 0, cn.M(3.0f));
            } else {
                if (xo6.a0) {
                    i4 = 5;
                } else {
                    i4 = 3;
                }
                yh1Var.setGravity(i4 | 16);
                if (i == 2) {
                    boolean z5 = xo6.a0;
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
                    addView(yh1Var, mgf.d(-1, -2.0f, i33, f3, 0.0f, i12, 0.0f));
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
                    boolean z6 = xo6.a0;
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
                    addView(yh1Var, mgf.d(i34, -2.0f, i35, f4, 0.0f, i9, 0.0f));
                }
            }
            this.e = yh1Var;
        }
        TextView textView = new TextView(context);
        this.f = textView;
        if (i != 1 && i != 5) {
            i13 = l8c.C6;
        } else {
            i13 = l8c.g5;
        }
        textView.setTag(Integer.valueOf(i13));
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (xo6.a0) {
            i14 = 3;
        } else {
            i14 = 5;
        }
        textView.setGravity(i14 | 16);
        if (xo6.a0) {
            i15 = 3;
        } else {
            i15 = 5;
        }
        int i36 = i15 | 48;
        float f5 = i2;
        addView(textView, mgf.d(-2, -1.0f, i36, f5, 0.0f, f5, 0.0f));
        if (a()) {
            fl2 fl2Var = new fl2(21, h8cVar, context);
            this.r = fl2Var;
            this.h = fl2Var;
            fl2Var.setDrawUnchecked(true);
            fl2Var.a(true, false);
            fl2Var.setDrawBackgroundAsArc(10);
            this.I = (byte) 21;
            boolean z7 = xo6.a0;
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
            addView(fl2Var, mgf.d(21, 21.0f, i37, f6, 16.0f, i21, 0.0f));
        } else {
            if (i != 1 && i != 5) {
                z2 = false;
            }
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(h8cVar, context, z2);
            this.n = checkBoxSquare;
            this.h = checkBoxSquare;
            this.I = (byte) 18;
            if (i == 5) {
                boolean z8 = xo6.a0;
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
                addView(checkBoxSquare, mgf.d(18, 18.0f, i38, f7, 0.0f, i19, 0.0f));
            } else if (i == 3) {
                addView(checkBoxSquare, mgf.d(18, 18.0f, 51, 0.0f, 15.0f, 0.0f, 0.0f));
            } else {
                boolean z9 = xo6.a0;
                if (i == 2) {
                    addView(checkBoxSquare, mgf.d(18, 18.0f, (z9 ? 5 : 3) | 48, 0.0f, 15.0f, 0.0f, 0.0f));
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
                    addView(checkBoxSquare, mgf.d(18, 18.0f, i39, f8, 16.0f, i17, 0.0f));
                }
            }
        }
        if (i == 6) {
            il2 il2Var = new il2(this, context, 2131232175);
            this.w = il2Var;
            addView(il2Var, mgf.i(-2.0f, -2.0f, 8388629, f5, 0.0f, i2 - 11, 0.0f));
        } else if (i == 8) {
            il2 il2Var2 = new il2(this, context, 0);
            this.w = il2Var2;
            addView(il2Var2, mgf.i(-2.0f, -2.0f, 8388629, f5, 0.0f, i2 - 11, 0.0f));
        } else if (i == 7) {
            this.y = new le0((h8c) null);
            yg0 yg0Var = new yg0(context);
            this.x = yg0Var;
            yg0Var.setRoundRadius(cn.M(17.0f));
            addView(yg0Var, mgf.i(34.0f, 34.0f, 8388627, 56.0f, 0.0f, 0.0f, 0.0f));
        }
        g();
    }

    public final boolean a() {
        byte b = this.H;
        if (b != 4 && b != 8 && b != 6 && b != 7) {
            return false;
        }
        return true;
    }

    public final boolean b() {
        fl2 fl2Var = this.r;
        if (fl2Var != null) {
            return fl2Var.a.q;
        }
        return this.n.h;
    }

    public final void c(boolean z, boolean z2) {
        fl2 fl2Var = this.r;
        if (fl2Var != null) {
            fl2Var.a(z, z2);
        } else {
            this.n.a(z, z2);
        }
    }

    public final void d(z91 z91Var, s sVar) {
        int i;
        View view = this.M;
        if (z91Var == null) {
            if (view != null) {
                removeView(view);
                this.M = null;
            }
        } else {
            if (view == null) {
                View view2 = new View(getContext());
                this.M = view2;
                int i2 = l8c.c6;
                h8c h8cVar = this.b;
                l4a d0 = l8c.d0(l8c.u0(i2, h8cVar), 2, -1);
                j9c M = n9c.M(i2);
                view2.setBackground(d0);
                n9c.j(view2, d0, null, M, h8cVar);
                addView(this.M, mgf.e(-1, -1, 119));
            }
            this.M.setOnClickListener(z91Var);
        }
        View view3 = this.N;
        if (sVar == null) {
            if (view3 != null) {
                removeView(view3);
                this.N = null;
                return;
            }
            return;
        }
        if (view3 == null) {
            View view4 = new View(getContext());
            this.N = view4;
            if (xo6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            addView(view4, mgf.e(56, -1, i));
        }
        this.N.setOnClickListener(sVar);
    }

    public final void e(CharSequence charSequence, String str, boolean z, boolean z2, boolean z3) {
        if (this.L) {
            hl2 hl2Var = this.d;
            hl2Var.c(u24.m(charSequence, hl2Var.getPaint().getFontMetricsInt(), false, null, 0), z3, true);
        } else {
            this.c.setText(charSequence);
        }
        fl2 fl2Var = this.r;
        if (fl2Var != null) {
            fl2Var.a(z, z3);
        } else {
            this.n.a(z, z3);
        }
        this.f.setText(str);
        this.J = z2;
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
        if (xo6.a0) {
            left = (view.getRight() - f) - cn.M(20.0f);
        } else {
            left = view.getLeft() + f + cn.M(4.0f);
        }
        this.s.setTranslationX(left);
    }

    public final void g() {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z = this.L;
        h8c h8cVar = this.b;
        byte b = this.H;
        if (z) {
            if (b != 1 && b != 5) {
                i4 = l8c.A6;
            } else {
                i4 = l8c.d5;
            }
            n9c.U(this.d, i4, h8cVar);
        } else {
            if (b != 1 && b != 5) {
                i = l8c.A6;
            } else {
                i = l8c.d5;
            }
            yh1 yh1Var = this.c;
            n9c.X(yh1Var, i, h8cVar);
            if (b != 1 && b != 5) {
                i2 = l8c.D6;
            } else {
                i2 = l8c.e5;
            }
            n9c.G(yh1Var, i2, h8cVar);
        }
        if (b != 1 && b != 5) {
            i3 = l8c.C6;
        } else {
            i3 = l8c.g5;
        }
        n9c.X(this.f, i3, h8cVar);
    }

    public kp getAnimatedTextView() {
        return this.d;
    }

    public fl2 getCheckBoxRound() {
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
        if (this.J) {
            if (a()) {
                f = 60.0f;
            } else {
                f = 20.0f;
            }
            int M = cn.M(f) + ((int) Math.abs(this.e.getTranslationX()));
            if (this.H == 7) {
                M += cn.M(39.0f);
            }
            h8c h8cVar = this.b;
            if (h8cVar != null) {
                paint = h8cVar.c("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = l8c.h0;
            }
            Paint paint2 = paint;
            if (xo6.a0) {
                f2 = 0.0f;
            } else {
                f2 = M;
            }
            float f3 = f2;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!xo6.a0) {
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
        hl2 hl2Var = this.d;
        if (hl2Var != null) {
            accessibilityNodeInfo.setText(hl2Var.getText());
        } else {
            yh1 yh1Var = this.c;
            if (yh1Var != null) {
                accessibilityNodeInfo.setText(yh1Var.getText());
            }
        }
        accessibilityNodeInfo.setChecked(b());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int size = View.MeasureSpec.getSize(i);
        View view = this.h;
        byte b = this.I;
        View view2 = this.e;
        TextView textView = this.f;
        byte b2 = this.H;
        if (b2 == 3) {
            textView.measure(View.MeasureSpec.makeMeasureSpec(cn.M(10.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), 1073741824));
            view2.measure(View.MeasureSpec.makeMeasureSpec(size - cn.M(34.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), Integer.MIN_VALUE));
            float f2 = b;
            view.measure(View.MeasureSpec.makeMeasureSpec(cn.M(f2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(f2), 1073741824));
            setMeasuredDimension(cn.M(29.0f) + view2.getMeasuredWidth(), cn.M(50.0f));
        } else if (this.K) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), 0);
        } else {
            setMeasuredDimension(View.MeasureSpec.getSize(i), cn.M(50.0f) + (this.J ? 1 : 0));
            int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            if (a()) {
                f = 60.0f;
            } else {
                f = 34.0f;
            }
            int M = measuredWidth - cn.M(f);
            if (this.L) {
                M += (int) this.d.getRightPadding();
            }
            if (b2 == 7) {
                M -= cn.M(34.0f);
            }
            if (textView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                M -= ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin;
            }
            int i3 = M / 2;
            textView.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            int measuredWidth2 = textView.getMeasuredWidth();
            il2 il2Var = this.w;
            if (il2Var != null) {
                il2Var.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                measuredWidth2 = ds1.h(11.0f, il2Var.getMeasuredWidth(), measuredWidth2);
            }
            if (view2.getLayoutParams().width == -1) {
                view2.measure(j19.g(8.0f, (M - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), Integer.MIN_VALUE));
            } else {
                view2.measure(j19.g(8.0f, (M - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), Integer.MIN_VALUE));
            }
            yg0 yg0Var = this.x;
            if (yg0Var != null) {
                yg0Var.measure(View.MeasureSpec.makeMeasureSpec(cn.M(34.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(34.0f), 1073741824));
            }
            float f3 = b;
            view.measure(View.MeasureSpec.makeMeasureSpec(cn.M(f3), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(f3), 1073741824));
        }
        View view3 = this.M;
        if (view3 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
            this.M.measure(View.MeasureSpec.makeMeasureSpec((size - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), 1073741824));
        }
        View view4 = this.N;
        if (view4 != null) {
            view4.measure(View.MeasureSpec.makeMeasureSpec(cn.M(56.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), 1073741824));
        }
        View view5 = this.s;
        if (view5 != null) {
            view5.measure(View.MeasureSpec.makeMeasureSpec(cn.M(16.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(16.0f), 1073741824));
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
            Drawable mutate = getContext().getResources().getDrawable(2131230875).mutate();
            n9c.x(this, mutate, l8c.A6, this.b, PorterDuff.Mode.MULTIPLY);
            this.s.setBackground(mutate);
            addView(this.s, mgf.e(16, 16, 16));
        }
        f();
        this.s.animate().cancel();
        ViewPropertyAnimator animate = this.s.animate();
        if (bool.booleanValue()) {
            f = 0.0f;
        } else {
            f = 180.0f;
        }
        animate.rotation(f).setDuration(340L).setInterpolator(m93.h).start();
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
        if (this.L) {
            return;
        }
        this.K = z;
        View view = this.e;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        View view2 = this.h;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view2.getLayoutParams();
        boolean z2 = this.K;
        yh1 yh1Var = this.c;
        if (z2) {
            yh1Var.setLines(0);
            yh1Var.setMaxLines(0);
            yh1Var.setSingleLine(false);
            yh1Var.setEllipsize(null);
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 16;
            layoutParams2.topMargin = 0;
        } else {
            yh1Var.setLines(1);
            yh1Var.setMaxLines(1);
            yh1Var.setSingleLine(true);
            yh1Var.setEllipsize(TextUtils.TruncateAt.END);
            view.setPadding(0, 0, 0, 0);
            layoutParams.height = -1;
            layoutParams.topMargin = 0;
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 48;
            layoutParams2.topMargin = cn.M(15.0f);
        }
        view.setLayoutParams(layoutParams);
        view2.setLayoutParams(layoutParams2);
    }

    public void setNeedDivider(boolean z) {
        this.J = z;
    }

    public void setPad(int i) {
        int i2;
        int i3 = i * 40;
        if (xo6.a0) {
            i2 = -1;
        } else {
            i2 = 1;
        }
        int M = cn.M(i3 * i2);
        View view = this.h;
        if (view != null) {
            view.setTranslationX(M);
        }
        float f = M;
        this.e.setTranslationX(f);
        yg0 yg0Var = this.x;
        if (yg0Var != null) {
            yg0Var.setTranslationX(f);
        }
        View view2 = this.M;
        if (view2 != null) {
            view2.setTranslationX(f);
        }
        View view3 = this.N;
        if (view3 != null) {
            view3.setTranslationX(f);
        }
    }

    public void setTextColor(int i) {
        int i2;
        if (this.L) {
            hl2 hl2Var = this.d;
            n9c.q(hl2Var);
            hl2Var.setTextColor(i);
            return;
        }
        yh1 yh1Var = this.c;
        n9c.q(yh1Var);
        yh1Var.setTextColor(i);
        byte b = this.H;
        if (b != 1 && b != 5) {
            i2 = l8c.D6;
        } else {
            i2 = l8c.e5;
        }
        if (yh1Var.getLinkTextColors() != null) {
            int defaultColor = yh1Var.getLinkTextColors().getDefaultColor();
            h8c h8cVar = this.b;
            if (defaultColor == l8c.u0(i2, h8cVar)) {
                n9c.G(yh1Var, i2, h8cVar);
            }
        }
    }

    public void setUserOrChat(TLObject tLObject) {
        String o;
        le0 le0Var = this.y;
        le0Var.k(tLObject);
        this.x.g(tLObject, le0Var);
        boolean z = tLObject instanceof TLRPC.User;
        if (z) {
            o = uwc.r((TLRPC.User) tLObject);
        } else {
            o = j03.o(tLObject);
        }
        if (z && ((TLRPC.User) tLObject).id == pq7.v1(hwc.w0).R3) {
            o = xo6.M0(2131752397, null);
        }
        if (this.L) {
            hl2 hl2Var = this.d;
            hl2Var.setText(u24.m(o, hl2Var.getPaint().getFontMetricsInt(), false, null, 0));
            return;
        }
        this.c.setText(o);
    }

    public jl2(Context context, int i) {
        this(i, 17, null, context, false);
    }

    public jl2(int i, h8c h8cVar, Context context) {
        this(i, 17, h8cVar, context, false);
    }
}
