package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.RadioButton;
public final class gc2 extends FrameLayout {
    public final byte a;
    public Object b;
    public boolean c;
    public Object d;
    public Object e;

    public gc2(z26 z26Var, Context context, boolean z) {
        super(context);
        float f;
        int M;
        this.a = (byte) 3;
        this.e = z26Var;
        this.b = new TextView[2];
        this.c = !z;
        setBackground(null);
        View view = new View(context);
        this.d = view;
        if (!z) {
            view.setBackground(qle.f(yle.xi, 4.0f));
        }
        if (z) {
            f = 0.0f;
        } else {
            f = 16.0f;
        }
        addView(view, euh.d(-1, -1.0f, 0, 16.0f, f, 16.0f, 16.0f));
        for (int i = 0; i < 2; i++) {
            ((TextView[]) this.b)[i] = new TextView(context);
            ((TextView[]) this.b)[i].setFocusable(false);
            ((TextView[]) this.b)[i].setLines(1);
            ((TextView[]) this.b)[i].setSingleLine(true);
            ((TextView[]) this.b)[i].setGravity(1);
            ((TextView[]) this.b)[i].setEllipsize(TextUtils.TruncateAt.END);
            ((TextView[]) this.b)[i].setGravity(17);
            boolean z2 = this.c;
            TextView[] textViewArr = (TextView[]) this.b;
            if (z2) {
                ane.X(textViewArr[i], yle.Bi, null);
                ((TextView[]) this.b)[i].setTypeface(nm.o());
            } else {
                ane.X(textViewArr[i], yle.xi, null);
            }
            ((TextView[]) this.b)[i].setImportantForAccessibility(2);
            ((TextView[]) this.b)[i].setTextSize(1, 14.0f);
            TextView textView = ((TextView[]) this.b)[i];
            if (this.c) {
                M = 0;
            } else {
                M = nm.M(13.0f);
            }
            textView.setPadding(0, 0, 0, M);
            addView(((TextView[]) this.b)[i], euh.d(-2, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
            if (i == 1) {
                ((TextView[]) this.b)[i].setAlpha(0.0f);
            }
        }
    }

    public final void a(String str, boolean z) {
        TextView[] textViewArr = (TextView[]) this.b;
        if (!z) {
            textViewArr[0].setText(str);
            return;
        }
        textViewArr[1].setText(str);
        ((z26) this.e).z1 = true;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(180L);
        animatorSet.setInterpolator(i63.g);
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textViewArr[0], property, 1.0f, 0.0f);
        TextView textView = textViewArr[0];
        float[] fArr = {0.0f, -nm.M(10.0f)};
        Property property2 = View.TRANSLATION_Y;
        animatorSet.playTogether(ofFloat, ObjectAnimator.ofFloat(textView, property2, fArr), ObjectAnimator.ofFloat(textViewArr[1], property, 0.0f, 1.0f), ObjectAnimator.ofFloat(textViewArr[1], property2, nm.M(10.0f), 0.0f));
        animatorSet.addListener(new ui4(this, (byte) 18));
        animatorSet.start();
    }

    public final void b() {
        int i;
        boolean z = this.c;
        TextView textView = (TextView) this.b;
        ((TextView) this.e).setVisibility(8);
        if (z) {
            i = -1;
        } else {
            i = -15095832;
        }
        textView.setTextColor(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 6:
                csf csfVar = (csf) this.e;
                yrf yrfVar = csfVar.b;
                if (yrfVar != null) {
                    yrfVar.e(canvas, (float[]) csfVar.h.b);
                }
                if (this.c) {
                    int save = canvas.save();
                    canvas.concat((Matrix) this.d);
                    super.dispatchDraw(canvas);
                    canvas.restoreToCount(save);
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        int i2;
        int i3;
        int i4;
        float f2;
        int i5;
        float f3;
        boolean z;
        boolean z2;
        boolean z3;
        int min;
        boolean z4;
        int i6;
        float f4;
        boolean z5;
        boolean z6;
        boolean z7;
        float f5;
        int i7;
        int i8 = 2;
        int i9 = 0;
        switch (this.a) {
            case 0:
                TextPaint textPaint = (TextPaint) this.e;
                int v0 = yle.v0(null, yle.G6, false);
                int red = Color.red(v0);
                int green = Color.green(v0);
                int blue = Color.blue(v0);
                fc2 fc2Var = (fc2) this.d;
                fc2Var.b(yle.v0(null, yle.a7, false), yle.v0(null, yle.b7, false));
                RectF rectF = (RectF) this.b;
                rectF.set(nm.M(1.0f), nm.M(1.0f), getMeasuredWidth() - nm.M(1.0f), nm.M(73.0f));
                yle.V1.setColor(Color.argb((int) (fc2Var.getProgress() * 43.0f), red, green, blue));
                canvas.drawRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), yle.V1);
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), nm.M(74.0f));
                yle.q0.setColor(Color.argb((int) ((1.0f - fc2Var.getProgress()) * 31.0f), red, green, blue));
                canvas.drawRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), yle.q0);
                boolean z8 = this.c;
                if (z8) {
                    i = 2131752147;
                } else {
                    i = 2131752148;
                }
                String M0 = fj6.M0(i, null);
                textPaint.setColor(yle.v0(null, yle.A6, false));
                canvas.drawText(M0, (getMeasuredWidth() - ((int) Math.ceil(textPaint.measureText(M0)))) / 2, nm.M(96.0f), textPaint);
                int i10 = 0;
                while (i10 < i8) {
                    if (i10 == 0) {
                        f = 21.0f;
                    } else {
                        f = 53.0f;
                    }
                    int M = nm.M(f);
                    Paint paint = yle.q0;
                    if (i10 == 0) {
                        i2 = 204;
                    } else {
                        i2 = 90;
                    }
                    paint.setColor(Color.argb(i2, red, green, blue));
                    canvas.drawCircle(nm.M(22.0f), M, nm.M(11.0f), yle.q0);
                    int i11 = i9;
                    while (true) {
                        if (z8) {
                            i3 = 3;
                        } else {
                            i3 = 2;
                        }
                        if (i11 < i3) {
                            Paint paint2 = yle.q0;
                            if (i11 == 0) {
                                i4 = 204;
                            } else {
                                i4 = 90;
                            }
                            paint2.setColor(Color.argb(i4, red, green, blue));
                            float f6 = 72.0f;
                            if (z8) {
                                float M2 = nm.M(41.0f);
                                float M3 = M - nm.M(8.3f - (i11 * 7));
                                int measuredWidth = getMeasuredWidth();
                                if (i11 != 0) {
                                    f6 = 48.0f;
                                }
                                rectF.set(M2, M3, measuredWidth - nm.M(f6), M - nm.M(5.3f - f2));
                                canvas.drawRoundRect(rectF, nm.O(1.5f), nm.O(1.5f), yle.q0);
                            } else {
                                float M4 = nm.M(41.0f);
                                int i12 = i11 * 10;
                                float M5 = M - nm.M(7 - i12);
                                int measuredWidth2 = getMeasuredWidth();
                                if (i11 != 0) {
                                    f6 = 48.0f;
                                }
                                rectF.set(M4, M5, measuredWidth2 - nm.M(f6), M - nm.M(3 - i12));
                                canvas.drawRoundRect(rectF, nm.M(2.0f), nm.M(2.0f), yle.q0);
                            }
                            i11++;
                        }
                    }
                    i10++;
                    i8 = 2;
                    i9 = 0;
                }
                return;
            case 1:
                RectF rectF2 = (RectF) this.b;
                xl4 xl4Var = (xl4) this.e;
                int M6 = (xl4Var.q1 - xl4Var.u0) - nm.M(8.0f);
                getMeasuredHeight();
                int i13 = xl4Var.u0;
                int i14 = nm.m;
                int i15 = M6 + i14;
                if (this.c) {
                    int i16 = i14 << 1;
                    if (i15 + i13 < i16) {
                        i15 -= Math.min(i14, (i16 - i15) - i13);
                        f3 = 1.0f - Math.min(1.0f, (min << 1) / nm.m);
                    } else {
                        f3 = 1.0f;
                    }
                    int i17 = xl4Var.u0;
                    int i18 = i15 + i17;
                    int i19 = nm.m;
                    if (i18 < i19) {
                        i5 = Math.min(i19, (i19 - i15) - i17);
                    } else {
                        i5 = 0;
                    }
                } else {
                    i5 = 0;
                    f3 = 1.0f;
                }
                xl4Var.t0.setBounds(0, i15, getMeasuredWidth(), getMeasuredHeight());
                xl4Var.t0.draw(canvas);
                if (f3 != 1.0f) {
                    yle.q0.setColor(yle.v0(null, yle.b5, false));
                    rectF2.set(xl4Var.v0, xl4Var.u0 + i15, getMeasuredWidth() - xl4Var.v0, nm.M(24.0f) + xl4Var.u0 + i15);
                    canvas.drawRoundRect(rectF2, nm.M(12.0f) * f3, nm.M(12.0f) * f3, yle.q0);
                }
                if (i5 > 0) {
                    yle.q0.setColor(yle.v0(null, yle.b5, false));
                    canvas.drawRect(xl4Var.v0, nm.m - i5, getMeasuredWidth() - xl4Var.v0, nm.m, yle.q0);
                }
                if (i5 > nm.m / 2) {
                    z = true;
                } else {
                    z = false;
                }
                Boolean bool = (Boolean) this.d;
                if (bool == null || bool.booleanValue() != z) {
                    if (nm.B(yle.u0(yle.b5, xl4Var.K0)) > 0.721f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (nm.B(yle.s(yle.u0(yle.m8, xl4Var.K0), 855638016)) > 0.721f) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    this.d = Boolean.valueOf(z);
                    if (!z) {
                        z2 = z3;
                    }
                    nm.s3(xl4Var.getWindow(), z2);
                    return;
                }
                return;
            case 2:
                RectF rectF3 = (RectF) this.b;
                c06 c06Var = (c06) this.e;
                int M7 = (c06Var.S1 - c06Var.u0) - nm.M(8.0f);
                int M8 = nm.M(36.0f) + getMeasuredHeight();
                int i20 = c06Var.u0;
                int i21 = nm.m;
                int i22 = M7 + i21;
                int i23 = (M8 + i20) - i21;
                if (this.c) {
                    z4 = true;
                    int i24 = i21 << 1;
                    if (i22 + i20 < i24) {
                        int min2 = Math.min(i21, (i24 - i22) - i20);
                        i22 -= min2;
                        i23 += min2;
                        f4 = 1.0f - Math.min(1.0f, (min2 << 1) / nm.m);
                    } else {
                        f4 = 1.0f;
                    }
                    int i25 = c06Var.u0;
                    int i26 = i22 + i25;
                    int i27 = nm.m;
                    if (i26 < i27) {
                        i6 = Math.min(i27, (i27 - i22) - i25);
                    } else {
                        i6 = 0;
                    }
                } else {
                    z4 = true;
                    i6 = 0;
                    f4 = 1.0f;
                }
                c06Var.t0.setBounds(0, i22, getMeasuredWidth(), nm.M(10.0f) + i23 + nm.n);
                c06Var.t0.draw(canvas);
                if (f4 != 1.0f) {
                    yle.q0.setColor(yle.v0(null, yle.b5, false));
                    rectF3.set(c06Var.v0, c06Var.u0 + i22, getMeasuredWidth() - c06Var.v0, nm.M(24.0f) + c06Var.u0 + i22);
                    canvas.drawRoundRect(rectF3, nm.M(12.0f) * f4, nm.M(12.0f) * f4, yle.q0);
                }
                if (i6 > 0) {
                    yle.q0.setColor(yle.v0(null, yle.b5, false));
                    canvas.drawRect(c06Var.v0, nm.m - i6, getMeasuredWidth() - c06Var.v0, nm.m, yle.q0);
                }
                if (i6 > nm.m / 2) {
                    z5 = z4;
                } else {
                    z5 = false;
                }
                Boolean bool2 = (Boolean) this.d;
                if (bool2 == null || bool2.booleanValue() != z5) {
                    if (nm.B(yle.u0(yle.b5, c06Var.K0)) > 0.721f) {
                        z6 = z4;
                    } else {
                        z6 = false;
                    }
                    if (nm.B(yle.s(yle.u0(yle.m8, c06Var.K0), 855638016)) > 0.721f) {
                        z7 = z4;
                    } else {
                        z7 = false;
                    }
                    this.d = Boolean.valueOf(z5);
                    if (!z5) {
                        z6 = z7;
                    }
                    nm.s3(c06Var.getWindow(), z6);
                    return;
                }
                return;
            case 3:
            default:
                super.onDraw(canvas);
                return;
            case 4:
                RectF rectF4 = (RectF) this.b;
                rh8 rh8Var = (rh8) this.e;
                Paint paint3 = rh8Var.t1;
                int i28 = rh8Var.u1 - rh8Var.u0;
                int M9 = nm.M(30.0f) + getMeasuredHeight() + rh8Var.u0;
                float M10 = nm.M(12.0f);
                int i29 = rh8Var.u0;
                if (i28 + i29 < M10) {
                    f5 = 1.0f - Math.min(1.0f, ((M10 - i28) - i29) / M10);
                } else {
                    f5 = 1.0f;
                }
                int i30 = nm.m;
                rh8Var.t0.setBounds(0, i28 + i30, getMeasuredWidth(), M9 - i30);
                rh8Var.t0.draw(canvas);
                if (f5 != 1.0f) {
                    paint3.setColor(yle.u0(yle.b5, rh8Var.K0));
                    rectF4.set(rh8Var.v0, rh8Var.u0 + i7, getMeasuredWidth() - rh8Var.v0, nm.M(24.0f) + rh8Var.u0 + i7);
                    float f7 = M10 * f5;
                    canvas.drawRoundRect(rectF4, f7, f7, paint3);
                }
                int u0 = yle.u0(yle.b5, rh8Var.K0);
                paint3.setColor(Color.argb((int) (rh8Var.n1.getAlpha() * 255.0f), (int) (Color.red(u0) * 0.8f), (int) (Color.green(u0) * 0.8f), (int) (Color.blue(u0) * 0.8f)));
                canvas.drawRect(rh8Var.v0, 0.0f, getMeasuredWidth() - rh8Var.v0, nm.m, paint3);
                return;
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName(RadioButton.class.getName());
                accessibilityNodeInfo.setChecked(((fc2) this.d).f);
                accessibilityNodeInfo.setCheckable(true);
                if (this.c) {
                    i = 2131752147;
                } else {
                    i = 2131752148;
                }
                accessibilityNodeInfo.setContentDescription(fj6.M0(i, null));
                return;
            case 3:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                accessibilityNodeInfo.setClickable(true);
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                xl4 xl4Var = (xl4) this.e;
                if (motionEvent.getAction() == 0 && xl4Var.q1 != 0 && motionEvent.getY() < xl4Var.q1) {
                    xl4Var.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 2:
                c06 c06Var = (c06) this.e;
                if (motionEvent.getAction() == 0 && c06Var.S1 != 0 && motionEvent.getY() < c06Var.S1) {
                    c06Var.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 3:
            default:
                return super.onInterceptTouchEvent(motionEvent);
            case 4:
                rh8 rh8Var = (rh8) this.e;
                if (motionEvent.getAction() == 0 && rh8Var.u1 != 0 && motionEvent.getY() < rh8Var.u1 && rh8Var.n1.getAlpha() == 0.0f) {
                    rh8Var.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                ((xl4) this.e).B0();
                return;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                ((c06) this.e).E0();
                return;
            case 3:
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 4:
                rh8 rh8Var = (rh8) this.e;
                rh8Var.s1 = true;
                super.onLayout(z, i, i2, i3, i4);
                rh8Var.s1 = false;
                rh8Var.A0(false);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        float f = 80.0f;
        boolean z = false;
        switch (this.a) {
            case 1:
                int size = View.MeasureSpec.getSize(i2);
                xl4 xl4Var = (xl4) this.e;
                ov ovVar = xl4Var.l1;
                xl4Var.r1 = true;
                int i5 = xl4Var.v0;
                setPadding(i5, nm.m, i5, 0);
                xl4Var.r1 = false;
                int M = nm.M(48.0f);
                int M2 = nm.M(48.0f);
                int i6 = xl4Var.u0;
                int b = (xl4Var.m1.b() * M2) + M + i6 + nm.m;
                int i7 = size / 5;
                if (b < i7 * 3.2d) {
                    i3 = 0;
                } else {
                    i3 = i7 << 1;
                }
                if (i3 != 0 && b < size) {
                    i3 -= size - b;
                }
                if (i3 != 0) {
                    i6 = i3;
                }
                if (ovVar.getPaddingTop() != i6) {
                    xl4Var.r1 = true;
                    ovVar.setPadding(nm.M(10.0f), i6, nm.M(10.0f), 0);
                    xl4Var.r1 = false;
                }
                if (b >= size) {
                    z = true;
                }
                this.c = z;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(b, size), 1073741824));
                return;
            case 2:
                int size2 = View.MeasureSpec.getSize(i2);
                c06 c06Var = (c06) this.e;
                c06Var.T1 = true;
                int i8 = c06Var.v0;
                setPadding(i8, nm.m, i8, 0);
                c06Var.T1 = false;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                this.c = true;
                return;
            case 3:
                if (!this.c) {
                    f = 50.0f;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(f), 1073741824));
                return;
            case 4:
                int size3 = View.MeasureSpec.getSize(i2);
                this.c = true;
                rh8 rh8Var = (rh8) this.e;
                oh8 oh8Var = rh8Var.l1;
                int i9 = rh8Var.v0;
                setPadding(i9, nm.m, i9, 0);
                this.c = false;
                int paddingTop = size3 - getPaddingTop();
                View.MeasureSpec.getSize(i);
                ((FrameLayout.LayoutParams) rh8Var.o1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                this.c = true;
                int M3 = nm.M(80.0f);
                nk4 nk4Var = rh8Var.k1;
                int i10 = ((rh8) nk4Var.a).x1;
                for (int i11 = 0; i11 < i10; i11++) {
                    ViewGroup F1 = nk4Var.F1((Activity) this.d, i11);
                    F1.measure(i, 0);
                    M3 += F1.getMeasuredHeight();
                }
                if (M3 < paddingTop) {
                    i4 = paddingTop - M3;
                } else {
                    i4 = paddingTop / 5;
                }
                if (oh8Var.getPaddingTop() != i4) {
                    oh8Var.getPaddingTop();
                    oh8Var.setPadding(0, i4, 0, 0);
                }
                this.c = false;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size3, 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 6:
                super.onSizeChanged(i, i2, i3, i4);
                csf csfVar = (csf) this.e;
                csfVar.m0 = -1;
                csfVar.b(csfVar.g0, csfVar.j0);
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                if (((xl4) this.e).L || !super.onTouchEvent(motionEvent)) {
                    return false;
                }
                return true;
            case 2:
                if (((c06) this.e).L || !super.onTouchEvent(motionEvent)) {
                    return false;
                }
                return true;
            case 3:
            default:
                return super.onTouchEvent(motionEvent);
            case 4:
                if (((rh8) this.e).L || !super.onTouchEvent(motionEvent)) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void requestLayout() {
        switch (this.a) {
            case 1:
                if (!((xl4) this.e).r1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 2:
                if (!((c06) this.e).T1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 3:
            default:
                super.requestLayout();
                return;
            case 4:
                if (!this.c) {
                    super.requestLayout();
                    return;
                }
                return;
        }
    }

    public gc2(xl4 xl4Var, Activity activity) {
        super(activity);
        this.a = (byte) 1;
        this.e = xl4Var;
        this.b = new RectF();
    }

    public gc2(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 5:
                super(context);
                this.c = true;
                setBackgroundColor(-15066598);
                TextView textView = new TextView(context);
                this.d = textView;
                textView.setTextSize(1, 14.0f);
                textView.setTextColor(-1);
                textView.setGravity(17);
                textView.setBackground(yle.d0(-12763843, 0, -1));
                textView.setPadding(nm.M(20.0f), 0, nm.M(20.0f), 0);
                textView.setText(fj6.M0(2131752532, null).toUpperCase());
                textView.setTypeface(nm.o());
                addView(textView, euh.e(-2, -1, 51));
                TextView textView2 = new TextView(context);
                this.b = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setTextColor(-1);
                textView2.setGravity(17);
                textView2.setBackgroundDrawable(yle.d0(-12763843, 0, -1));
                textView2.setPadding(nm.M(20.0f), 0, nm.M(20.0f), 0);
                textView2.setText(fj6.M0(2131745163, null).toUpperCase());
                textView2.setTypeface(nm.o());
                addView(textView2, euh.e(-2, -1, 53));
                TextView textView3 = new TextView(context);
                this.e = textView3;
                textView3.setTypeface(nm.o());
                textView3.setTextSize(1, 13.0f);
                textView3.setTextColor(-1);
                textView3.setGravity(17);
                textView3.setBackgroundResource(2131232564);
                textView3.setMinWidth(nm.M(23.0f));
                textView3.setPadding(nm.M(8.0f), 0, nm.M(8.0f), nm.M(1.0f));
                addView(textView3, euh.d(-2, 23.0f, 53, 0.0f, 0.0f, 7.0f, 0.0f));
                return;
            default:
                return;
        }
    }

    public gc2(c06 c06Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.e = c06Var;
        this.b = new RectF();
    }

    public gc2(rh8 rh8Var, Activity activity, Activity activity2) {
        super(activity);
        this.a = (byte) 4;
        this.e = rh8Var;
        this.d = activity2;
        this.b = new RectF();
    }

    public gc2(csf csfVar, Context context) {
        super(context);
        this.a = (byte) 6;
        this.e = csfVar;
        this.d = new Matrix();
        this.b = new float[8];
        setClipChildren(false);
        setClipToPadding(false);
    }
}
