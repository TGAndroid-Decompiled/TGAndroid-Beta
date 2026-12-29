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
public class ds8 extends FrameLayout implements kpb, lc4 {
    public final n02 H;
    public Integer I;
    public final fo0 a;
    public final fo0 b;
    public final ule c;
    public final p00 d;
    public cr8 e;
    public final ImageView f;
    public final ImageView h;
    public bwa n;
    public final ki2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public ds8(Context context, int i, View.OnClickListener onClickListener, ule uleVar) {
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
        i63 i63Var = i63.h;
        this.a = new fo0(0, this, i63Var, 380L, false);
        this.b = new fo0(1, this, i63Var, 380L, false);
        this.c = uleVar;
        p00 p00Var = new p00(this, context, uleVar, (byte) 2);
        this.d = p00Var;
        p00Var.setAllowTextEntitiesIntersection(true);
        ane.X(p00Var, yle.A6, uleVar);
        ane.G(p00Var, yle.Rc, uleVar);
        ane.D(p00Var, yle.B6, uleVar);
        p00Var.setTextSize(1, 16.0f);
        p00Var.setMaxLines(Integer.MAX_VALUE);
        p00Var.setBackground(null);
        p00Var.setImeOptions(p00Var.getImeOptions() | 268435456);
        p00Var.setInputType(p00Var.getInputType() | 16384);
        p00Var.setPadding(nm.M(4.0f), nm.M(10.0f), nm.M(4.0f), nm.M(11.0f));
        if (onClickListener != null) {
            if (i == 1) {
                i6 = 92;
            } else {
                i6 = 58;
            }
            boolean z = fj6.a0;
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
            addView(p00Var, euh.d(-1, -2.0f, i13, f3, 0.0f, f4, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(2131231862);
            int i14 = yle.g6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            ane.s(imageView, i14, uleVar, mode);
            if (fj6.a0) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            addView(imageView, euh.d(48, 48.0f, i8 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i15 = yle.Ei;
            qw9 d0 = yle.d0(yle.u0(i15, uleVar), 1, -1);
            wme M = ane.M(i15);
            imageView2.setBackground(d0);
            ane.j(imageView2, d0, null, M, uleVar);
            imageView2.setImageResource(2131232592);
            imageView2.setOnClickListener(onClickListener);
            ane.s(imageView2, i14, uleVar, mode);
            imageView2.setContentDescription(fj6.M0(2131751521, null));
            boolean z2 = fj6.a0;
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
            addView(imageView2, euh.d(48, 50.0f, i16, f5, 0.0f, f6, 0.0f));
            bwa bwaVar = new bwa(context);
            this.n = bwaVar;
            bwaVar.setTextSize(13);
            bwa bwaVar2 = this.n;
            if (fj6.a0) {
                i10 = 3;
            } else {
                i10 = 5;
            }
            bwaVar2.setGravity(i10 | 48);
            View view = this.n;
            boolean z3 = fj6.a0;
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
            addView(view, euh.d(48, 24.0f, i17, f7, 43.0f, f8, 0.0f));
            ki2 ki2Var = new ki2(21, uleVar, context);
            this.r = ki2Var;
            ki2Var.b(-1, i14, yle.e7);
            ki2Var.setContentDescription(fj6.M0(2131754791, null));
            ki2Var.setDrawUnchecked(true);
            ki2Var.a(true, false);
            ki2Var.setAlpha(0.0f);
            ki2Var.setDrawBackgroundAsArc(8);
            if (fj6.a0) {
                i12 = 5;
            } else {
                i12 = 3;
            }
            addView(ki2Var, euh.d(48, 48.0f, i12 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ki2Var.setOnClickListener(new View.OnClickListener(this) {
                public final ds8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    ds8 ds8Var = this.b;
                    switch (b) {
                        case 0:
                            ki2 ki2Var2 = ds8Var.r;
                            if (ki2Var2.getTag() != null) {
                                ds8Var.i(ds8Var, !ki2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            ds8Var.k(ds8Var);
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
            boolean z4 = fj6.a0;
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
            addView(p00Var, euh.d(-1, -2.0f, i18, f, 0.0f, z4 ? 19.0f : i2, 0.0f));
        }
        if (i == 1) {
            n02 n02Var = new n02(context);
            this.H = n02Var;
            ane.s(n02Var, yle.g6, uleVar, PorterDuff.Mode.SRC_IN);
            n02Var.j(l02.e, false);
            int M2 = nm.M(9.5f);
            n02Var.setPadding(M2, M2, M2, M2);
            n02Var.setVisibility(8);
            if (this.f == null) {
                i4 = 3;
            } else {
                i4 = 38;
            }
            boolean z5 = fj6.a0;
            if (z5) {
                f2 = i4;
                i5 = 3;
            } else {
                f2 = 0.0f;
                i5 = 5;
            }
            addView(n02Var, euh.d(48, 48.0f, i5, f2, 0.0f, z5 ? 0.0f : i4, 0.0f));
            int i19 = yle.Ei;
            qw9 d02 = yle.d0(yle.u0(i19, uleVar), 1, -1);
            wme M3 = ane.M(i19);
            n02Var.setBackground(d02);
            ane.j(n02Var, d02, null, M3, uleVar);
            n02Var.setOnClickListener(new View.OnClickListener(this) {
                public final ds8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    ds8 ds8Var = this.b;
                    switch (b) {
                        case 0:
                            ki2 ki2Var2 = ds8Var.r;
                            if (ki2Var2.getTag() != null) {
                                ds8Var.i(ds8Var, !ki2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            ds8Var.k(ds8Var);
                            return;
                    }
                }
            });
            n02Var.setContentDescription(fj6.M0(2131751119, null));
        }
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        n02 n02Var;
        int i2;
        if (i == 0) {
            ki2 ki2Var = this.r;
            if (ki2Var != null) {
                CheckBoxBase checkBoxBase = ki2Var.getCheckBoxBase();
                float f3 = this.a.e;
                if (checkBoxBase.w != f3) {
                    checkBoxBase.w = f3;
                    checkBoxBase.b();
                }
                ki2Var.invalidate();
            }
        } else if (i == 1 && (n02Var = this.H) != null) {
            float f4 = this.b.e;
            float f5 = 0.85f * f4;
            n02Var.setScaleX(f5);
            n02Var.setScaleY(f5);
            n02Var.setAlpha(f4);
            if (f4 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            n02Var.setVisibility(i2);
            bwa bwaVar = this.n;
            if (bwaVar != null && this.f == null && bwaVar.getVisibility() == 0) {
                cr8 cr8Var = this.e;
                bwa bwaVar2 = this.n;
                if (cr8Var != null) {
                    bwaVar2.setTranslationY(nm.M(36.0f));
                } else {
                    bwaVar2.setTranslationY(nm.M(26.0f) * f4);
                }
            }
        }
    }

    @Override
    public final boolean a() {
        return false;
    }

    public final cr8 b() {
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
        cr8 cr8Var = new cr8(getContext(), 38);
        this.e = cr8Var;
        cr8Var.setFocusable(false);
        cr8 cr8Var2 = this.e;
        int i5 = yle.Ei;
        ule uleVar = this.c;
        ane.R(cr8Var2, yle.d0(yle.u0(i5, uleVar), 1, -1), null, ane.M(i5), uleVar);
        u0i.a(this.e);
        cr8 cr8Var3 = this.e;
        boolean z = fj6.a0;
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
        addView(cr8Var3, euh.d(48, 50.0f, i7, f, 0.0f, f2, 0.0f));
        n02 n02Var = this.H;
        if (n02Var != null) {
            boolean z2 = fj6.a0;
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
            n02Var.setLayoutParams(euh.d(48, 48.0f, i8, f4, 1.0f, f5, 0.0f));
        }
        p00 p00Var = this.d;
        if (p00Var != null) {
            if (fj6.a0) {
                i2 = ((ViewGroup.MarginLayoutParams) p00Var.getLayoutParams()).rightMargin;
            } else {
                i2 = ((ViewGroup.MarginLayoutParams) p00Var.getLayoutParams()).leftMargin;
            }
            float f6 = i2 / nm.p;
            if (n02Var != null) {
                i3 = 70;
            } else {
                i3 = 19;
            }
            int i9 = i3 + 24;
            boolean z3 = fj6.a0;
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
            p00Var.setLayoutParams(euh.d(-1, -2.0f, i10, f3, 0.0f, f6, 0.0f));
        }
        return this.e;
    }

    @Override
    public final void c(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void d(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void e() {
        int i;
        float f;
        float f2;
        this.y = true;
        bwa bwaVar = new bwa(getContext());
        this.n = bwaVar;
        bwaVar.setTextSize(13);
        bwa bwaVar2 = this.n;
        int i2 = 5;
        if (fj6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        bwaVar2.setGravity(i | 48);
        bwa bwaVar3 = this.n;
        boolean z = fj6.a0;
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
        addView(bwaVar3, euh.d(48, 24.0f, i3, f, 17.0f, f2, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(ds8 ds8Var) {
        return false;
    }

    public ki2 getCheckBox() {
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

    public n02 getEmojiButton() {
        return this.H;
    }

    @Override
    public CharSequence getFieldText() {
        p00 p00Var = this.d;
        if (p00Var.length() > 0) {
            return p00Var.getText();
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

    public bwa getTextView2() {
        return this.n;
    }

    public void i(ds8 ds8Var, boolean z) {
        this.r.a(z, true);
    }

    public boolean m(ArrayList arrayList) {
        return false;
    }

    public final void n(boolean z, boolean z2) {
        boolean z3;
        float f;
        float f2;
        ki2 ki2Var = this.r;
        if (ki2Var.getTag() != null) {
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
        ki2Var.setTag(num);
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
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ki2Var, property, fArr);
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
        ki2Var.setAlpha(f);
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
        p00 p00Var = this.d;
        p00Var.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            p00Var.setSelection(p00Var.length());
        }
        p00Var.setHint(str);
        this.w = z;
        setWillNotDraw(!z);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ki2 ki2Var = this.r;
        if (ki2Var != null) {
            n(p(), false);
            ki2Var.a(g(this), false);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float M;
        int i;
        if (this.w && f()) {
            boolean z = fj6.a0;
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
                M = nm.M(f);
            }
            float f3 = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (fj6.a0) {
                if (imageView != null) {
                    f2 = 58.0f;
                }
                i = nm.M(f2);
            } else {
                i = 0;
            }
            canvas.drawLine(f3, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, yle.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        n02 n02Var;
        ImageView imageView;
        p00 p00Var;
        int i3;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int i4 = 0;
        while (true) {
            int childCount = getChildCount();
            n02Var = this.H;
            imageView = this.f;
            p00Var = this.d;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt != p00Var) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824));
                } else if (childAt == n02Var) {
                    n02Var.measure(View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824));
                    } else {
                        bwa bwaVar = this.n;
                        if (childAt == bwaVar) {
                            bwaVar.measure(View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(24.0f), 1073741824));
                        } else {
                            ki2 ki2Var = this.r;
                            if (childAt == ki2Var) {
                                ki2Var.measure(View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824));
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
        Integer num = this.I;
        if (num != null) {
            i3 = num.intValue();
        } else if (this.n == null) {
            i3 = 42;
        } else if (imageView == null) {
            i3 = 70;
        } else if (n02Var != null) {
            i3 = 144;
        } else {
            i3 = 122;
        }
        p00Var.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - nm.M(i3), 1073741824), 0);
        int measuredHeight = p00Var.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(nm.M(50.0f), p00Var.getMeasuredHeight()) + (this.w ? 1 : 0));
        bwa bwaVar2 = this.n;
        if (bwaVar2 != null && !this.y) {
            if (measuredHeight >= nm.M(52.0f)) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            bwaVar2.setAlpha(f);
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
        ule uleVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            ane.s(imageView, i, uleVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            ane.s(imageView2, i, uleVar, PorterDuff.Mode.MULTIPLY);
        }
        n02 n02Var = this.H;
        if (n02Var != null) {
            ane.s(n02Var, i, uleVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        bwa bwaVar = this.n;
        if (bwaVar == null) {
            return;
        }
        bwaVar.k(str);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.I = Integer.valueOf(i);
    }

    public void j(boolean z) {
    }

    public void k(ds8 ds8Var) {
    }

    public void l(p00 p00Var) {
    }

    @Override
    public final void V(float f, int i) {
    }

    public void h(p00 p00Var, ActionMode actionMode) {
    }
}
