package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Property;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.EditTextBoldCursor;
public class kl8 extends FrameLayout implements vib, d94 {
    public final lz1 E;
    public Integer F;
    public final fm0 a;
    public final fm0 b;
    public final trb c;
    public final py d;
    public jk8 e;
    public final ImageView f;
    public final ImageView h;
    public xpa n;
    public final yg2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public kl8(Context context, int i, View.OnClickListener onClickListener, trb trbVar) {
        super(context);
        int i2;
        int i3;
        float f;
        int i4;
        float f2;
        int i5;
        int i6;
        int i7;
        float f3;
        float f4;
        int i8;
        int i9;
        float f5;
        float f6;
        int i10;
        int i11;
        float f7;
        float f8;
        int i12;
        v43 v43Var = v43.h;
        this.a = new fm0(0, this, v43Var, 380L, false);
        this.b = new fm0(1, this, v43Var, 380L, false);
        this.c = trbVar;
        py pyVar = new py(this, context, trbVar, (byte) 2);
        this.d = pyVar;
        pyVar.setAllowTextEntitiesIntersection(true);
        vsb.X(pyVar, xrb.G6, trbVar);
        vsb.G(pyVar, xrb.Xc, trbVar);
        vsb.D(pyVar, xrb.H6, trbVar);
        pyVar.setTextSize(1, 16.0f);
        pyVar.setMaxLines(Integer.MAX_VALUE);
        pyVar.setBackground(null);
        pyVar.setImeOptions(pyVar.getImeOptions() | 268435456);
        pyVar.setInputType(pyVar.getInputType() | 16384);
        pyVar.setPadding(hl.M(4.0f), hl.M(10.0f), hl.M(4.0f), hl.M(11.0f));
        if (onClickListener != null) {
            if (i == 1) {
                i6 = 92;
            } else {
                i6 = 58;
            }
            boolean z = xd6.a0;
            if (z) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            int i13 = i7 | 16;
            if (z) {
                f3 = i6;
            } else {
                f3 = 54.0f;
            }
            if (!z) {
                f4 = i6;
            } else {
                f4 = 54.0f;
            }
            addView(pyVar, rwe.d(-1, -2.0f, i13, f3, 0.0f, f4, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(2131231856);
            int i14 = xrb.m6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            vsb.s(imageView, i14, trbVar, mode);
            if (xd6.a0) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            addView(imageView, rwe.d(48, 48.0f, i8 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i15 = xrb.Mi;
            hf0 f0 = xrb.f0(xrb.v0(i15, trbVar), 1, -1);
            rsb M = vsb.M(i15);
            imageView2.setBackground(f0);
            vsb.j(imageView2, f0, null, M, trbVar);
            imageView2.setImageResource(2131232580);
            imageView2.setOnClickListener(onClickListener);
            vsb.s(imageView2, i14, trbVar, mode);
            imageView2.setContentDescription(xd6.M0(2131751555, null));
            boolean z2 = xd6.a0;
            if (z2) {
                i9 = 3;
            } else {
                i9 = 5;
            }
            int i16 = i9 | 48;
            if (z2) {
                f5 = 3.0f;
            } else {
                f5 = 0.0f;
            }
            if (z2) {
                f6 = 0.0f;
            } else {
                f6 = 3.0f;
            }
            addView(imageView2, rwe.d(48, 50.0f, i16, f5, 0.0f, f6, 0.0f));
            xpa xpaVar = new xpa(context);
            this.n = xpaVar;
            xpaVar.setTextSize(13);
            xpa xpaVar2 = this.n;
            if (xd6.a0) {
                i10 = 3;
            } else {
                i10 = 5;
            }
            xpaVar2.setGravity(i10 | 48);
            View view = this.n;
            boolean z3 = xd6.a0;
            if (z3) {
                i11 = 3;
            } else {
                i11 = 5;
            }
            int i17 = i11 | 48;
            if (z3) {
                f7 = 20.0f;
            } else {
                f7 = 0.0f;
            }
            if (z3) {
                f8 = 0.0f;
            } else {
                f8 = 20.0f;
            }
            addView(view, rwe.d(48, 24.0f, i17, f7, 43.0f, f8, 0.0f));
            yg2 yg2Var = new yg2(21, trbVar, context);
            this.r = yg2Var;
            yg2Var.b(-1, i14, xrb.k7);
            yg2Var.setContentDescription(xd6.M0(2131754791, null));
            yg2Var.setDrawUnchecked(true);
            yg2Var.a(true, false);
            yg2Var.setAlpha(0.0f);
            yg2Var.setDrawBackgroundAsArc(8);
            if (xd6.a0) {
                i12 = 5;
            } else {
                i12 = 3;
            }
            addView(yg2Var, rwe.d(48, 48.0f, i12 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            yg2Var.setOnClickListener(new View.OnClickListener(this) {
                public final kl8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    kl8 kl8Var = this.b;
                    switch (b) {
                        case 0:
                            yg2 yg2Var2 = kl8Var.r;
                            if (yg2Var2.getTag() != null) {
                                kl8Var.i(kl8Var, !yg2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            kl8Var.k(kl8Var);
                            return;
                    }
                }
            });
        } else {
            if (i == 1) {
                i2 = 70;
            } else {
                i2 = 19;
            }
            boolean z4 = xd6.a0;
            if (z4) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            int i18 = i3 | 16;
            if (z4) {
                f = i2;
            } else {
                f = 19.0f;
            }
            addView(pyVar, rwe.d(-1, -2.0f, i18, f, 0.0f, z4 ? 19.0f : i2, 0.0f));
        }
        if (i == 1) {
            lz1 lz1Var = new lz1(context);
            this.E = lz1Var;
            vsb.s(lz1Var, xrb.m6, trbVar, PorterDuff.Mode.SRC_IN);
            lz1Var.j(jz1.e, false);
            int M2 = hl.M(9.5f);
            lz1Var.setPadding(M2, M2, M2, M2);
            lz1Var.setVisibility(8);
            if (this.f == null) {
                i4 = 3;
            } else {
                i4 = 38;
            }
            boolean z5 = xd6.a0;
            if (z5) {
                f2 = i4;
                i5 = 3;
            } else {
                f2 = 0.0f;
                i5 = 5;
            }
            addView(lz1Var, rwe.d(48, 48.0f, i5, f2, 0.0f, z5 ? 0.0f : i4, 0.0f));
            int i19 = xrb.Mi;
            hf0 f02 = xrb.f0(xrb.v0(i19, trbVar), 1, -1);
            rsb M3 = vsb.M(i19);
            lz1Var.setBackground(f02);
            vsb.j(lz1Var, f02, null, M3, trbVar);
            lz1Var.setOnClickListener(new View.OnClickListener(this) {
                public final kl8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    kl8 kl8Var = this.b;
                    switch (b) {
                        case 0:
                            yg2 yg2Var2 = kl8Var.r;
                            if (yg2Var2.getTag() != null) {
                                kl8Var.i(kl8Var, !yg2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            kl8Var.k(kl8Var);
                            return;
                    }
                }
            });
            lz1Var.setContentDescription(xd6.M0(2131751153, null));
        }
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        lz1 lz1Var;
        int i2;
        if (i == 0) {
            yg2 yg2Var = this.r;
            if (yg2Var != null) {
                CheckBoxBase checkBoxBase = yg2Var.getCheckBoxBase();
                float f3 = this.a.e;
                if (checkBoxBase.w != f3) {
                    checkBoxBase.w = f3;
                    checkBoxBase.b();
                }
                yg2Var.invalidate();
            }
        } else if (i == 1 && (lz1Var = this.E) != null) {
            float f4 = this.b.e;
            float f5 = 0.85f * f4;
            lz1Var.setScaleX(f5);
            lz1Var.setScaleY(f5);
            lz1Var.setAlpha(f4);
            if (f4 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            lz1Var.setVisibility(i2);
            xpa xpaVar = this.n;
            if (xpaVar != null && this.f == null && xpaVar.getVisibility() == 0) {
                jk8 jk8Var = this.e;
                xpa xpaVar2 = this.n;
                if (jk8Var != null) {
                    xpaVar2.setTranslationY(hl.M(36.0f));
                } else {
                    xpaVar2.setTranslationY(hl.M(26.0f) * f4);
                }
            }
        }
    }

    @Override
    public final boolean a() {
        return false;
    }

    public final jk8 b() {
        int i;
        float f;
        float f2;
        int i2;
        int i3;
        float f3;
        int i4;
        float f4;
        float f5;
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        jk8 jk8Var = new jk8(getContext(), 38);
        this.e = jk8Var;
        jk8Var.setFocusable(false);
        jk8 jk8Var2 = this.e;
        int i5 = xrb.Mi;
        trb trbVar = this.c;
        vsb.R(jk8Var2, xrb.f0(xrb.v0(i5, trbVar), 1, -1), null, vsb.M(i5), trbVar);
        c3f.a(this.e);
        jk8 jk8Var3 = this.e;
        boolean z = xd6.a0;
        int i6 = 5;
        if (z) {
            i = 3;
        } else {
            i = 5;
        }
        int i7 = i | 48;
        if (z) {
            f = 4.0f;
        } else {
            f = 0.0f;
        }
        if (z) {
            f2 = 0.0f;
        } else {
            f2 = 4.0f;
        }
        addView(jk8Var3, rwe.d(48, 50.0f, i7, f, 0.0f, f2, 0.0f));
        lz1 lz1Var = this.E;
        if (lz1Var != null) {
            boolean z2 = xd6.a0;
            if (z2) {
                i4 = 3;
            } else {
                i4 = 5;
            }
            int i8 = i4 | 48;
            if (z2) {
                f4 = 44.0f;
            } else {
                f4 = 0.0f;
            }
            if (z2) {
                f5 = 0.0f;
            } else {
                f5 = 44.0f;
            }
            lz1Var.setLayoutParams(rwe.d(48, 48.0f, i8, f4, 1.0f, f5, 0.0f));
        }
        py pyVar = this.d;
        if (pyVar != null) {
            if (xd6.a0) {
                i2 = ((ViewGroup.MarginLayoutParams) pyVar.getLayoutParams()).rightMargin;
            } else {
                i2 = ((ViewGroup.MarginLayoutParams) pyVar.getLayoutParams()).leftMargin;
            }
            float f6 = i2 / hl.p;
            if (lz1Var != null) {
                i3 = 70;
            } else {
                i3 = 19;
            }
            int i9 = i3 + 24;
            boolean z3 = xd6.a0;
            if (!z3) {
                i6 = 3;
            }
            int i10 = i6 | 16;
            if (z3) {
                f3 = i9;
            } else {
                f3 = f6;
            }
            if (!z3) {
                f6 = i9;
            }
            pyVar.setLayoutParams(rwe.d(-1, -2.0f, i10, f3, 0.0f, f6, 0.0f));
        }
        return this.e;
    }

    public final void c(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    @Override
    public final void d(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void e() {
        int i;
        float f;
        float f2;
        this.y = true;
        xpa xpaVar = new xpa(getContext());
        this.n = xpaVar;
        xpaVar.setTextSize(13);
        xpa xpaVar2 = this.n;
        int i2 = 5;
        if (xd6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        xpaVar2.setGravity(i | 48);
        xpa xpaVar3 = this.n;
        boolean z = xd6.a0;
        if (z) {
            i2 = 3;
        }
        int i3 = i2 | 48;
        if (z) {
            f = 20.0f;
        } else {
            f = 0.0f;
        }
        if (z) {
            f2 = 0.0f;
        } else {
            f2 = 20.0f;
        }
        addView(xpaVar3, rwe.d(48, 24.0f, i3, f, 17.0f, f2, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(kl8 kl8Var) {
        return false;
    }

    public yg2 getCheckBox() {
        return this.r;
    }

    @Override
    public EditTextBoldCursor getEditField() {
        return this.d;
    }

    @Override
    public float getEditFieldBottomOffset() {
        return 0.0f;
    }

    @Override
    public Editable getEditText() {
        return this.d.getText();
    }

    public lz1 getEmojiButton() {
        return this.E;
    }

    @Override
    public CharSequence getFieldText() {
        py pyVar = this.d;
        if (pyVar.length() > 0) {
            return pyVar.getText();
        }
        return null;
    }

    @Override
    public e getParentFragment() {
        return null;
    }

    public String getText() {
        return this.d.getText().toString();
    }

    public EditTextBoldCursor getTextView() {
        return this.d;
    }

    public xpa getTextView2() {
        return this.n;
    }

    public void i(kl8 kl8Var, boolean z) {
        this.r.a(z, true);
    }

    public boolean m(ArrayList arrayList) {
        return false;
    }

    public final void n(boolean z, boolean z2) {
        boolean z3;
        float f;
        float f2;
        yg2 yg2Var = this.r;
        if (yg2Var.getTag() != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z == z3) {
            return;
        }
        AnimatorSet animatorSet = this.x;
        Integer num = null;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.x = null;
        }
        if (z) {
            num = 1;
        }
        yg2Var.setTag(num);
        ImageView imageView = this.h;
        float f3 = 0.0f;
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.x = animatorSet2;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            float[] fArr = {f2};
            Property property = View.ALPHA;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(yg2Var, property, fArr);
            if (!z) {
                f3 = 1.0f;
            }
            animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(imageView, property, f3));
            this.x.setDuration(180L);
            this.x.start();
            return;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        yg2Var.setAlpha(f);
        if (!z) {
            f3 = 1.0f;
        }
        imageView.setAlpha(f3);
    }

    public final void o(CharSequence charSequence, String str, boolean z) {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setTag(null);
        }
        py pyVar = this.d;
        pyVar.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            pyVar.setSelection(pyVar.length());
        }
        pyVar.setHint(str);
        this.w = z;
        setWillNotDraw(!z);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yg2 yg2Var = this.r;
        if (yg2Var != null) {
            n(p(), false);
            yg2Var.a(g(this), false);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float M;
        int i;
        if (this.w && f()) {
            boolean z = xd6.a0;
            float f2 = 20.0f;
            ImageView imageView = this.h;
            if (z) {
                M = 0.0f;
            } else {
                if (imageView != null) {
                    f = 58.0f;
                } else {
                    f = 20.0f;
                }
                M = hl.M(f);
            }
            float f3 = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (xd6.a0) {
                if (imageView != null) {
                    f2 = 58.0f;
                }
                i = hl.M(f2);
            } else {
                i = 0;
            }
            canvas.drawLine(f3, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, xrb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        lz1 lz1Var;
        ImageView imageView;
        py pyVar;
        int i3;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int i4 = 0;
        while (true) {
            int childCount = getChildCount();
            lz1Var = this.E;
            imageView = this.f;
            pyVar = this.d;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt != pyVar) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(hl.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(48.0f), 1073741824));
                } else if (childAt == lz1Var) {
                    lz1Var.measure(View.MeasureSpec.makeMeasureSpec(hl.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(48.0f), 1073741824));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(hl.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(48.0f), 1073741824));
                    } else {
                        xpa xpaVar = this.n;
                        if (childAt == xpaVar) {
                            xpaVar.measure(View.MeasureSpec.makeMeasureSpec(hl.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(24.0f), 1073741824));
                        } else {
                            yg2 yg2Var = this.r;
                            if (childAt == yg2Var) {
                                yg2Var.measure(View.MeasureSpec.makeMeasureSpec(hl.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(48.0f), 1073741824));
                            } else {
                                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                                if (layoutParams != null) {
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec(layoutParams.width, 1073741824), View.MeasureSpec.makeMeasureSpec(layoutParams.height, 1073741824));
                                } else {
                                    childAt.measure(i, i2);
                                }
                            }
                        }
                    }
                }
            }
            i4++;
        }
        Integer num = this.F;
        if (num != null) {
            i3 = num.intValue();
        } else if (this.n == null) {
            i3 = 42;
        } else if (imageView == null) {
            i3 = 70;
        } else if (lz1Var != null) {
            i3 = 144;
        } else {
            i3 = 122;
        }
        pyVar.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - hl.M(i3), 1073741824), 0);
        int measuredHeight = pyVar.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(hl.M(50.0f), pyVar.getMeasuredHeight()) + (this.w ? 1 : 0));
        xpa xpaVar2 = this.n;
        if (xpaVar2 != null && !this.y) {
            if (measuredHeight >= hl.M(52.0f)) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            xpaVar2.setAlpha(f);
        }
    }

    public boolean p() {
        return false;
    }

    public void setEmojiButtonVisibility(boolean z) {
        this.b.a(z, true);
    }

    @Override
    public void setFieldText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setIconsColor(int i) {
        trb trbVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            vsb.s(imageView, i, trbVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            vsb.s(imageView2, i, trbVar, PorterDuff.Mode.MULTIPLY);
        }
        lz1 lz1Var = this.E;
        if (lz1Var != null) {
            vsb.s(lz1Var, i, trbVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        xpa xpaVar = this.n;
        if (xpaVar == null) {
            return;
        }
        xpaVar.l(str, false);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.F = Integer.valueOf(i);
    }

    public void j(boolean z) {
    }

    public void k(kl8 kl8Var) {
    }

    public void l(py pyVar) {
    }

    @Override
    public final void X(float f, int i) {
    }

    public void h(py pyVar, ActionMode actionMode) {
    }
}
