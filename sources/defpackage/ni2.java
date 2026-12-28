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
import org.telegram.ui.Components.CheckBoxSquare;
public final class ni2 extends FrameLayout {
    public final byte H;
    public final byte I;
    public boolean J;
    public boolean K;
    public final boolean L;
    public View M;
    public View N;
    public int a;
    public final wie b;
    public final kg1 c;
    public final li2 d;
    public final View e;
    public final TextView f;
    public final View h;
    public final CheckBoxSquare n;
    public final ji2 r;
    public View s;
    public final mi2 w;
    public final cg0 x;
    public final sd0 y;

    public ni2(int i, int i2, wie wieVar, Context context, boolean z) {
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
        this.b = wieVar;
        this.H = i;
        this.L = z;
        boolean z2 = true;
        if (z) {
            li2 li2Var = new li2(this, context, (byte) 0);
            this.d = li2Var;
            yv7.i(li2Var);
            li2Var.setEllipsizeByGradient(true);
            li2Var.setRightPadding(nm.M(8.0f));
            li2Var.getDrawable().r(true, false);
            if (i != 1 && i != 5) {
                i22 = aje.A6;
            } else {
                i22 = aje.d5;
            }
            li2Var.setTag(Integer.valueOf(aje.u0(i22, wieVar)));
            li2Var.setTextSize(nm.M(16.0f));
            if (i == 7) {
                li2Var.setTypeface(nm.o());
            }
            if (i == 3) {
                li2Var.setGravity(19);
                addView(li2Var, nqh.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                li2Var.setPadding(0, 0, 0, nm.M(3.0f));
            } else {
                li2Var.setRightPadding(nm.M(i2));
                if (ki6.a0) {
                    i23 = 5;
                } else {
                    i23 = 3;
                }
                li2Var.setGravity(i23 | 16);
                if (i == 2) {
                    boolean z3 = ki6.a0;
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
                    addView(li2Var, nqh.d(-1, -2.0f, i31, f, 0.0f, i30, 0.0f));
                } else {
                    if (a()) {
                        i24 = 56;
                    } else {
                        i24 = 46;
                    }
                    i24 = i == 7 ? i24 + 39 : i24;
                    boolean z4 = ki6.a0;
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
                    addView(li2Var, nqh.d(-1, -2.0f, i32, f2, 0.0f, i27, 0.0f));
                }
            }
            this.e = li2Var;
        } else {
            kg1 kg1Var = new kg1((byte) 2, context, this);
            this.c = kg1Var;
            yv7.i(kg1Var);
            if (i != 1 && i != 5) {
                i3 = aje.A6;
            } else {
                i3 = aje.d5;
            }
            kg1Var.setTag(Integer.valueOf(aje.u0(i3, wieVar)));
            kg1Var.setTextSize(1, 16.0f);
            kg1Var.setLines(1);
            kg1Var.setMaxLines(1);
            kg1Var.setSingleLine(true);
            kg1Var.setEllipsize(TextUtils.TruncateAt.END);
            if (i == 7) {
                kg1Var.setTypeface(nm.o());
            }
            if (i == 3) {
                kg1Var.setGravity(19);
                addView(kg1Var, nqh.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                kg1Var.setPadding(0, 0, 0, nm.M(3.0f));
            } else {
                if (ki6.a0) {
                    i4 = 5;
                } else {
                    i4 = 3;
                }
                kg1Var.setGravity(i4 | 16);
                if (i == 2) {
                    boolean z5 = ki6.a0;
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
                    addView(kg1Var, nqh.d(-1, -2.0f, i33, f3, 0.0f, i12, 0.0f));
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
                    boolean z6 = ki6.a0;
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
                    addView(kg1Var, nqh.d(i34, -2.0f, i35, f4, 0.0f, i9, 0.0f));
                }
            }
            this.e = kg1Var;
        }
        TextView textView = new TextView(context);
        this.f = textView;
        if (i != 1 && i != 5) {
            i13 = aje.C6;
        } else {
            i13 = aje.g5;
        }
        textView.setTag(Integer.valueOf(i13));
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (ki6.a0) {
            i14 = 3;
        } else {
            i14 = 5;
        }
        textView.setGravity(i14 | 16);
        if (ki6.a0) {
            i15 = 3;
        } else {
            i15 = 5;
        }
        int i36 = i15 | 48;
        float f5 = i2;
        addView(textView, nqh.d(-2, -1.0f, i36, f5, 0.0f, f5, 0.0f));
        if (a()) {
            ji2 ji2Var = new ji2(21, wieVar, context);
            this.r = ji2Var;
            this.h = ji2Var;
            ji2Var.setDrawUnchecked(true);
            ji2Var.a(true, false);
            ji2Var.setDrawBackgroundAsArc(10);
            this.I = (byte) 21;
            boolean z7 = ki6.a0;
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
            addView(ji2Var, nqh.d(21, 21.0f, i37, f6, 16.0f, i21, 0.0f));
        } else {
            if (i != 1 && i != 5) {
                z2 = false;
            }
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(wieVar, context, z2);
            this.n = checkBoxSquare;
            this.h = checkBoxSquare;
            this.I = (byte) 18;
            if (i == 5) {
                boolean z8 = ki6.a0;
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
                addView(checkBoxSquare, nqh.d(18, 18.0f, i38, f7, 0.0f, i19, 0.0f));
            } else if (i == 3) {
                addView(checkBoxSquare, nqh.d(18, 18.0f, 51, 0.0f, 15.0f, 0.0f, 0.0f));
            } else {
                boolean z9 = ki6.a0;
                if (i == 2) {
                    addView(checkBoxSquare, nqh.d(18, 18.0f, (z9 ? 5 : 3) | 48, 0.0f, 15.0f, 0.0f, 0.0f));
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
                    addView(checkBoxSquare, nqh.d(18, 18.0f, i39, f8, 16.0f, i17, 0.0f));
                }
            }
        }
        if (i == 6) {
            mi2 mi2Var = new mi2(this, context, 2131232175);
            this.w = mi2Var;
            addView(mi2Var, nqh.i(-2.0f, -2.0f, 8388629, f5, 0.0f, i2 - 11, 0.0f));
        } else if (i == 8) {
            mi2 mi2Var2 = new mi2(this, context, 0);
            this.w = mi2Var2;
            addView(mi2Var2, nqh.i(-2.0f, -2.0f, 8388629, f5, 0.0f, i2 - 11, 0.0f));
        } else if (i == 7) {
            this.y = new sd0((wie) null);
            cg0 cg0Var = new cg0(context);
            this.x = cg0Var;
            cg0Var.setRoundRadius(nm.M(17.0f));
            addView(cg0Var, nqh.i(34.0f, 34.0f, 8388627, 56.0f, 0.0f, 0.0f, 0.0f));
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
        ji2 ji2Var = this.r;
        if (ji2Var != null) {
            return ji2Var.a.q;
        }
        return this.n.h;
    }

    public final void c(boolean z, boolean z2) {
        ji2 ji2Var = this.r;
        if (ji2Var != null) {
            ji2Var.a(z, z2);
        } else {
            this.n.a(z, z2);
        }
    }

    public final void d(o81 o81Var, s sVar) {
        int i;
        View view = this.M;
        if (o81Var == null) {
            if (view != null) {
                removeView(view);
                this.M = null;
            }
        } else {
            if (view == null) {
                View view2 = new View(getContext());
                this.M = view2;
                int i2 = aje.c6;
                wie wieVar = this.b;
                wu9 d0 = aje.d0(aje.u0(i2, wieVar), 2, -1);
                yje M = cke.M(i2);
                view2.setBackground(d0);
                cke.j(view2, d0, null, M, wieVar);
                addView(this.M, nqh.e(-1, -1, 119));
            }
            this.M.setOnClickListener(o81Var);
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
            if (ki6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            addView(view4, nqh.e(56, -1, i));
        }
        this.N.setOnClickListener(sVar);
    }

    public final void e(CharSequence charSequence, String str, boolean z, boolean z2, boolean z3) {
        if (this.L) {
            li2 li2Var = this.d;
            li2Var.c(nz3.m(charSequence, li2Var.getPaint().getFontMetricsInt(), false, null, 0), z3, true);
        } else {
            this.c.setText(charSequence);
        }
        ji2 ji2Var = this.r;
        if (ji2Var != null) {
            ji2Var.a(z, z3);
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
        if (ki6.a0) {
            left = (view.getRight() - f) - nm.M(20.0f);
        } else {
            left = view.getLeft() + f + nm.M(4.0f);
        }
        this.s.setTranslationX(left);
    }

    public final void g() {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z = this.L;
        wie wieVar = this.b;
        byte b = this.H;
        if (z) {
            if (b != 1 && b != 5) {
                i4 = aje.A6;
            } else {
                i4 = aje.d5;
            }
            cke.U(this.d, i4, wieVar);
        } else {
            if (b != 1 && b != 5) {
                i = aje.A6;
            } else {
                i = aje.d5;
            }
            kg1 kg1Var = this.c;
            cke.X(kg1Var, i, wieVar);
            if (b != 1 && b != 5) {
                i2 = aje.D6;
            } else {
                i2 = aje.e5;
            }
            cke.G(kg1Var, i2, wieVar);
        }
        if (b != 1 && b != 5) {
            i3 = aje.C6;
        } else {
            i3 = aje.g5;
        }
        cke.X(this.f, i3, wieVar);
    }

    public vo getAnimatedTextView() {
        return this.d;
    }

    public ji2 getCheckBoxRound() {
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
            int M = nm.M(f) + ((int) Math.abs(this.e.getTranslationX()));
            if (this.H == 7) {
                M += nm.M(39.0f);
            }
            wie wieVar = this.b;
            if (wieVar != null) {
                paint = wieVar.c("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = aje.h0;
            }
            Paint paint2 = paint;
            if (ki6.a0) {
                f2 = 0.0f;
            } else {
                f2 = M;
            }
            float f3 = f2;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!ki6.a0) {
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
        li2 li2Var = this.d;
        if (li2Var != null) {
            accessibilityNodeInfo.setText(li2Var.getText());
        } else {
            kg1 kg1Var = this.c;
            if (kg1Var != null) {
                accessibilityNodeInfo.setText(kg1Var.getText());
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
            textView.measure(View.MeasureSpec.makeMeasureSpec(nm.M(10.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), 1073741824));
            view2.measure(View.MeasureSpec.makeMeasureSpec(size - nm.M(34.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), Integer.MIN_VALUE));
            float f2 = b;
            view.measure(View.MeasureSpec.makeMeasureSpec(nm.M(f2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(f2), 1073741824));
            setMeasuredDimension(nm.M(29.0f) + view2.getMeasuredWidth(), nm.M(50.0f));
        } else if (this.K) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), 0);
        } else {
            setMeasuredDimension(View.MeasureSpec.getSize(i), nm.M(50.0f) + (this.J ? 1 : 0));
            int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            if (a()) {
                f = 60.0f;
            } else {
                f = 34.0f;
            }
            int M = measuredWidth - nm.M(f);
            if (this.L) {
                M += (int) this.d.getRightPadding();
            }
            if (b2 == 7) {
                M -= nm.M(34.0f);
            }
            if (textView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                M -= ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin;
            }
            int i3 = M / 2;
            textView.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            int measuredWidth2 = textView.getMeasuredWidth();
            mi2 mi2Var = this.w;
            if (mi2Var != null) {
                mi2Var.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                measuredWidth2 = mq1.h(11.0f, mi2Var.getMeasuredWidth(), measuredWidth2);
            }
            if (view2.getLayoutParams().width == -1) {
                view2.measure(vs8.g(8.0f, (M - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), Integer.MIN_VALUE));
            } else {
                view2.measure(vs8.g(8.0f, (M - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), Integer.MIN_VALUE));
            }
            cg0 cg0Var = this.x;
            if (cg0Var != null) {
                cg0Var.measure(View.MeasureSpec.makeMeasureSpec(nm.M(34.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(34.0f), 1073741824));
            }
            float f3 = b;
            view.measure(View.MeasureSpec.makeMeasureSpec(nm.M(f3), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(f3), 1073741824));
        }
        View view3 = this.M;
        if (view3 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
            this.M.measure(View.MeasureSpec.makeMeasureSpec((size - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), 1073741824));
        }
        View view4 = this.N;
        if (view4 != null) {
            view4.measure(View.MeasureSpec.makeMeasureSpec(nm.M(56.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), 1073741824));
        }
        View view5 = this.s;
        if (view5 != null) {
            view5.measure(View.MeasureSpec.makeMeasureSpec(nm.M(16.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(16.0f), 1073741824));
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
            cke.x(this, mutate, aje.A6, this.b, PorterDuff.Mode.MULTIPLY);
            this.s.setBackground(mutate);
            addView(this.s, nqh.e(16, 16, 16));
        }
        f();
        this.s.animate().cancel();
        ViewPropertyAnimator animate = this.s.animate();
        if (bool.booleanValue()) {
            f = 0.0f;
        } else {
            f = 180.0f;
        }
        animate.rotation(f).setDuration(340L).setInterpolator(h63.h).start();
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
        kg1 kg1Var = this.c;
        if (z2) {
            kg1Var.setLines(0);
            kg1Var.setMaxLines(0);
            kg1Var.setSingleLine(false);
            kg1Var.setEllipsize(null);
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 16;
            layoutParams2.topMargin = 0;
        } else {
            kg1Var.setLines(1);
            kg1Var.setMaxLines(1);
            kg1Var.setSingleLine(true);
            kg1Var.setEllipsize(TextUtils.TruncateAt.END);
            view.setPadding(0, 0, 0, 0);
            layoutParams.height = -1;
            layoutParams.topMargin = 0;
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 48;
            layoutParams2.topMargin = nm.M(15.0f);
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
        if (ki6.a0) {
            i2 = -1;
        } else {
            i2 = 1;
        }
        int M = nm.M(i3 * i2);
        View view = this.h;
        if (view != null) {
            view.setTranslationX(M);
        }
        float f = M;
        this.e.setTranslationX(f);
        cg0 cg0Var = this.x;
        if (cg0Var != null) {
            cg0Var.setTranslationX(f);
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
            li2 li2Var = this.d;
            cke.q(li2Var);
            li2Var.setTextColor(i);
            return;
        }
        kg1 kg1Var = this.c;
        cke.q(kg1Var);
        kg1Var.setTextColor(i);
        byte b = this.H;
        if (b != 1 && b != 5) {
            i2 = aje.D6;
        } else {
            i2 = aje.e5;
        }
        if (kg1Var.getLinkTextColors() != null) {
            int defaultColor = kg1Var.getLinkTextColors().getDefaultColor();
            wie wieVar = this.b;
            if (defaultColor == aje.u0(i2, wieVar)) {
                cke.G(kg1Var, i2, wieVar);
            }
        }
    }

    public void setUserOrChat(TLObject tLObject) {
        String p;
        sd0 sd0Var = this.y;
        sd0Var.n(tLObject);
        this.x.g(tLObject, sd0Var);
        boolean z = tLObject instanceof qzc;
        if (z) {
            p = n6f.r((qzc) tLObject);
        } else {
            p = hx2.p(tLObject);
        }
        if (z && ((qzc) tLObject).id == gj7.w1(b6f.w0).R3) {
            p = ki6.M0(2131752397, null);
        }
        if (this.L) {
            li2 li2Var = this.d;
            li2Var.setText(nz3.m(p, li2Var.getPaint().getFontMetricsInt(), false, null, 0));
            return;
        }
        this.c.setText(p);
    }

    public ni2(Context context, int i) {
        this(i, 17, null, context, false);
    }

    public ni2(int i, wie wieVar, Context context) {
        this(i, 17, wieVar, context, false);
    }
}
