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
public final class al2 extends FrameLayout {
    public final byte H;
    public final byte I;
    public boolean J;
    public boolean K;
    public final boolean L;
    public View M;
    public View N;
    public int a;
    public final krd b;
    public final sh1 c;
    public final yk2 d;
    public final View e;
    public final TextView f;
    public final View h;
    public final CheckBoxSquare n;
    public final wk2 r;
    public View s;
    public final zk2 w;
    public final vg0 x;
    public final je0 y;

    public al2(int i, int i2, krd krdVar, Context context, boolean z) {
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
        this.b = krdVar;
        this.H = i;
        this.L = z;
        boolean z2 = true;
        if (z) {
            yk2 yk2Var = new yk2(this, context, (byte) 0);
            this.d = yk2Var;
            e38.i(yk2Var);
            yk2Var.setEllipsizeByGradient(true);
            yk2Var.setRightPadding(an.M(8.0f));
            yk2Var.getDrawable().r(true, false);
            if (i != 1 && i != 5) {
                i22 = ord.A6;
            } else {
                i22 = ord.d5;
            }
            yk2Var.setTag(Integer.valueOf(ord.u0(i22, krdVar)));
            yk2Var.setTextSize(an.M(16.0f));
            if (i == 7) {
                yk2Var.setTypeface(an.o());
            }
            if (i == 3) {
                yk2Var.setGravity(19);
                addView(yk2Var, tzg.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                yk2Var.setPadding(0, 0, 0, an.M(3.0f));
            } else {
                yk2Var.setRightPadding(an.M(i2));
                if (qo6.a0) {
                    i23 = 5;
                } else {
                    i23 = 3;
                }
                yk2Var.setGravity(i23 | 16);
                if (i == 2) {
                    boolean z3 = qo6.a0;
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
                    addView(yk2Var, tzg.d(-1, -2.0f, i31, f, 0.0f, i30, 0.0f));
                } else {
                    if (a()) {
                        i24 = 56;
                    } else {
                        i24 = 46;
                    }
                    i24 = i == 7 ? i24 + 39 : i24;
                    boolean z4 = qo6.a0;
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
                    addView(yk2Var, tzg.d(-1, -2.0f, i32, f2, 0.0f, i27, 0.0f));
                }
            }
            this.e = yk2Var;
        } else {
            sh1 sh1Var = new sh1((byte) 2, context, this);
            this.c = sh1Var;
            e38.i(sh1Var);
            if (i != 1 && i != 5) {
                i3 = ord.A6;
            } else {
                i3 = ord.d5;
            }
            sh1Var.setTag(Integer.valueOf(ord.u0(i3, krdVar)));
            sh1Var.setTextSize(1, 16.0f);
            sh1Var.setLines(1);
            sh1Var.setMaxLines(1);
            sh1Var.setSingleLine(true);
            sh1Var.setEllipsize(TextUtils.TruncateAt.END);
            if (i == 7) {
                sh1Var.setTypeface(an.o());
            }
            if (i == 3) {
                sh1Var.setGravity(19);
                addView(sh1Var, tzg.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                sh1Var.setPadding(0, 0, 0, an.M(3.0f));
            } else {
                if (qo6.a0) {
                    i4 = 5;
                } else {
                    i4 = 3;
                }
                sh1Var.setGravity(i4 | 16);
                if (i == 2) {
                    boolean z5 = qo6.a0;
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
                    addView(sh1Var, tzg.d(-1, -2.0f, i33, f3, 0.0f, i12, 0.0f));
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
                    boolean z6 = qo6.a0;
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
                    addView(sh1Var, tzg.d(i34, -2.0f, i35, f4, 0.0f, i9, 0.0f));
                }
            }
            this.e = sh1Var;
        }
        TextView textView = new TextView(context);
        this.f = textView;
        if (i != 1 && i != 5) {
            i13 = ord.C6;
        } else {
            i13 = ord.g5;
        }
        textView.setTag(Integer.valueOf(i13));
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (qo6.a0) {
            i14 = 3;
        } else {
            i14 = 5;
        }
        textView.setGravity(i14 | 16);
        if (qo6.a0) {
            i15 = 3;
        } else {
            i15 = 5;
        }
        int i36 = i15 | 48;
        float f5 = i2;
        addView(textView, tzg.d(-2, -1.0f, i36, f5, 0.0f, f5, 0.0f));
        if (a()) {
            wk2 wk2Var = new wk2(21, krdVar, context);
            this.r = wk2Var;
            this.h = wk2Var;
            wk2Var.setDrawUnchecked(true);
            wk2Var.a(true, false);
            wk2Var.setDrawBackgroundAsArc(10);
            this.I = (byte) 21;
            boolean z7 = qo6.a0;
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
            addView(wk2Var, tzg.d(21, 21.0f, i37, f6, 16.0f, i21, 0.0f));
        } else {
            if (i != 1 && i != 5) {
                z2 = false;
            }
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(krdVar, context, z2);
            this.n = checkBoxSquare;
            this.h = checkBoxSquare;
            this.I = (byte) 18;
            if (i == 5) {
                boolean z8 = qo6.a0;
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
                addView(checkBoxSquare, tzg.d(18, 18.0f, i38, f7, 0.0f, i19, 0.0f));
            } else if (i == 3) {
                addView(checkBoxSquare, tzg.d(18, 18.0f, 51, 0.0f, 15.0f, 0.0f, 0.0f));
            } else {
                boolean z9 = qo6.a0;
                if (i == 2) {
                    addView(checkBoxSquare, tzg.d(18, 18.0f, (z9 ? 5 : 3) | 48, 0.0f, 15.0f, 0.0f, 0.0f));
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
                    addView(checkBoxSquare, tzg.d(18, 18.0f, i39, f8, 16.0f, i17, 0.0f));
                }
            }
        }
        if (i == 6) {
            zk2 zk2Var = new zk2(this, context, 2131232175);
            this.w = zk2Var;
            addView(zk2Var, tzg.i(-2.0f, -2.0f, 8388629, f5, 0.0f, i2 - 11, 0.0f));
        } else if (i == 8) {
            zk2 zk2Var2 = new zk2(this, context, 0);
            this.w = zk2Var2;
            addView(zk2Var2, tzg.i(-2.0f, -2.0f, 8388629, f5, 0.0f, i2 - 11, 0.0f));
        } else if (i == 7) {
            this.y = new je0((krd) null);
            vg0 vg0Var = new vg0(context);
            this.x = vg0Var;
            vg0Var.setRoundRadius(an.M(17.0f));
            addView(vg0Var, tzg.i(34.0f, 34.0f, 8388627, 56.0f, 0.0f, 0.0f, 0.0f));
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
        wk2 wk2Var = this.r;
        if (wk2Var != null) {
            return wk2Var.a.q;
        }
        return this.n.h;
    }

    public final void c(boolean z, boolean z2) {
        wk2 wk2Var = this.r;
        if (wk2Var != null) {
            wk2Var.a(z, z2);
        } else {
            this.n.a(z, z2);
        }
    }

    public final void d(t91 t91Var, s sVar) {
        int i;
        View view = this.M;
        if (t91Var == null) {
            if (view != null) {
                removeView(view);
                this.M = null;
            }
        } else {
            if (view == null) {
                View view2 = new View(getContext());
                this.M = view2;
                int i2 = ord.c6;
                krd krdVar = this.b;
                e4a d0 = ord.d0(ord.u0(i2, krdVar), 2, -1);
                msd M = qsd.M(i2);
                view2.setBackground(d0);
                qsd.j(view2, d0, null, M, krdVar);
                addView(this.M, tzg.e(-1, -1, 119));
            }
            this.M.setOnClickListener(t91Var);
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
            if (qo6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            addView(view4, tzg.e(56, -1, i));
        }
        this.N.setOnClickListener(sVar);
    }

    public final void e(CharSequence charSequence, String str, boolean z, boolean z2, boolean z3) {
        if (this.L) {
            yk2 yk2Var = this.d;
            yk2Var.c(p24.m(charSequence, yk2Var.getPaint().getFontMetricsInt(), false, null, 0), z3, true);
        } else {
            this.c.setText(charSequence);
        }
        wk2 wk2Var = this.r;
        if (wk2Var != null) {
            wk2Var.a(z, z3);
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
        if (qo6.a0) {
            left = (view.getRight() - f) - an.M(20.0f);
        } else {
            left = view.getLeft() + f + an.M(4.0f);
        }
        this.s.setTranslationX(left);
    }

    public final void g() {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z = this.L;
        krd krdVar = this.b;
        byte b = this.H;
        if (z) {
            if (b != 1 && b != 5) {
                i4 = ord.A6;
            } else {
                i4 = ord.d5;
            }
            qsd.U(this.d, i4, krdVar);
        } else {
            if (b != 1 && b != 5) {
                i = ord.A6;
            } else {
                i = ord.d5;
            }
            sh1 sh1Var = this.c;
            qsd.X(sh1Var, i, krdVar);
            if (b != 1 && b != 5) {
                i2 = ord.D6;
            } else {
                i2 = ord.e5;
            }
            qsd.G(sh1Var, i2, krdVar);
        }
        if (b != 1 && b != 5) {
            i3 = ord.C6;
        } else {
            i3 = ord.g5;
        }
        qsd.X(this.f, i3, krdVar);
    }

    public ip getAnimatedTextView() {
        return this.d;
    }

    public wk2 getCheckBoxRound() {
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
            int M = an.M(f) + ((int) Math.abs(this.e.getTranslationX()));
            if (this.H == 7) {
                M += an.M(39.0f);
            }
            krd krdVar = this.b;
            if (krdVar != null) {
                paint = krdVar.c("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = ord.h0;
            }
            Paint paint2 = paint;
            if (qo6.a0) {
                f2 = 0.0f;
            } else {
                f2 = M;
            }
            float f3 = f2;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!qo6.a0) {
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
        yk2 yk2Var = this.d;
        if (yk2Var != null) {
            accessibilityNodeInfo.setText(yk2Var.getText());
        } else {
            sh1 sh1Var = this.c;
            if (sh1Var != null) {
                accessibilityNodeInfo.setText(sh1Var.getText());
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
            textView.measure(View.MeasureSpec.makeMeasureSpec(an.M(10.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), 1073741824));
            view2.measure(View.MeasureSpec.makeMeasureSpec(size - an.M(34.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), Integer.MIN_VALUE));
            float f2 = b;
            view.measure(View.MeasureSpec.makeMeasureSpec(an.M(f2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(an.M(f2), 1073741824));
            setMeasuredDimension(an.M(29.0f) + view2.getMeasuredWidth(), an.M(50.0f));
        } else if (this.K) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), 0);
        } else {
            setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(50.0f) + (this.J ? 1 : 0));
            int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            if (a()) {
                f = 60.0f;
            } else {
                f = 34.0f;
            }
            int M = measuredWidth - an.M(f);
            if (this.L) {
                M += (int) this.d.getRightPadding();
            }
            if (b2 == 7) {
                M -= an.M(34.0f);
            }
            if (textView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                M -= ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin;
            }
            int i3 = M / 2;
            textView.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            int measuredWidth2 = textView.getMeasuredWidth();
            zk2 zk2Var = this.w;
            if (zk2Var != null) {
                zk2Var.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                measuredWidth2 = xr1.h(11.0f, zk2Var.getMeasuredWidth(), measuredWidth2);
            }
            if (view2.getLayoutParams().width == -1) {
                view2.measure(g19.g(8.0f, (M - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), Integer.MIN_VALUE));
            } else {
                view2.measure(g19.g(8.0f, (M - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), Integer.MIN_VALUE));
            }
            vg0 vg0Var = this.x;
            if (vg0Var != null) {
                vg0Var.measure(View.MeasureSpec.makeMeasureSpec(an.M(34.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(34.0f), 1073741824));
            }
            float f3 = b;
            view.measure(View.MeasureSpec.makeMeasureSpec(an.M(f3), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(an.M(f3), 1073741824));
        }
        View view3 = this.M;
        if (view3 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
            this.M.measure(View.MeasureSpec.makeMeasureSpec((size - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), 1073741824));
        }
        View view4 = this.N;
        if (view4 != null) {
            view4.measure(View.MeasureSpec.makeMeasureSpec(an.M(56.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), 1073741824));
        }
        View view5 = this.s;
        if (view5 != null) {
            view5.measure(View.MeasureSpec.makeMeasureSpec(an.M(16.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(16.0f), 1073741824));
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
            qsd.x(this, mutate, ord.A6, this.b, PorterDuff.Mode.MULTIPLY);
            this.s.setBackground(mutate);
            addView(this.s, tzg.e(16, 16, 16));
        }
        f();
        this.s.animate().cancel();
        ViewPropertyAnimator animate = this.s.animate();
        if (bool.booleanValue()) {
            f = 0.0f;
        } else {
            f = 180.0f;
        }
        animate.rotation(f).setDuration(340L).setInterpolator(d93.h).start();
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
        sh1 sh1Var = this.c;
        if (z2) {
            sh1Var.setLines(0);
            sh1Var.setMaxLines(0);
            sh1Var.setSingleLine(false);
            sh1Var.setEllipsize(null);
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 16;
            layoutParams2.topMargin = 0;
        } else {
            sh1Var.setLines(1);
            sh1Var.setMaxLines(1);
            sh1Var.setSingleLine(true);
            sh1Var.setEllipsize(TextUtils.TruncateAt.END);
            view.setPadding(0, 0, 0, 0);
            layoutParams.height = -1;
            layoutParams.topMargin = 0;
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 48;
            layoutParams2.topMargin = an.M(15.0f);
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
        if (qo6.a0) {
            i2 = -1;
        } else {
            i2 = 1;
        }
        int M = an.M(i3 * i2);
        View view = this.h;
        if (view != null) {
            view.setTranslationX(M);
        }
        float f = M;
        this.e.setTranslationX(f);
        vg0 vg0Var = this.x;
        if (vg0Var != null) {
            vg0Var.setTranslationX(f);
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
            yk2 yk2Var = this.d;
            qsd.q(yk2Var);
            yk2Var.setTextColor(i);
            return;
        }
        sh1 sh1Var = this.c;
        qsd.q(sh1Var);
        sh1Var.setTextColor(i);
        byte b = this.H;
        if (b != 1 && b != 5) {
            i2 = ord.D6;
        } else {
            i2 = ord.e5;
        }
        if (sh1Var.getLinkTextColors() != null) {
            int defaultColor = sh1Var.getLinkTextColors().getDefaultColor();
            krd krdVar = this.b;
            if (defaultColor == ord.u0(i2, krdVar)) {
                qsd.G(sh1Var, i2, krdVar);
            }
        }
    }

    public void setUserOrChat(TLObject tLObject) {
        String o;
        je0 je0Var = this.y;
        je0Var.k(tLObject);
        this.x.g(tLObject, je0Var);
        boolean z = tLObject instanceof TLRPC.User;
        if (z) {
            o = zfe.r((TLRPC.User) tLObject);
        } else {
            o = b03.o(tLObject);
        }
        if (z && ((TLRPC.User) tLObject).id == kq7.w1(mfe.w0).R3) {
            o = qo6.M0(2131752397, null);
        }
        if (this.L) {
            yk2 yk2Var = this.d;
            yk2Var.setText(p24.m(o, yk2Var.getPaint().getFontMetricsInt(), false, null, 0));
            return;
        }
        this.c.setText(o);
    }

    public al2(Context context, int i) {
        this(i, 17, null, context, false);
    }

    public al2(int i, krd krdVar, Context context) {
        this(i, 17, krdVar, context, false);
    }
}
