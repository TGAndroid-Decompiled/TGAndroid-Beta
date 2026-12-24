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
public class ms8 extends FrameLayout implements lrb, nb4 {
    public final i02 E;
    public Integer F;
    public final mn0 a;
    public final mn0 b;
    public final k0c c;
    public final b00 d;
    public lr8 e;
    public final ImageView f;
    public final ImageView h;
    public xxa n;
    public final yi2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public ms8(Context context, int i, View.OnClickListener onClickListener, k0c k0cVar) {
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
        a73 a73Var = a73.h;
        this.a = new mn0(0, this, a73Var, 380L, false);
        this.b = new mn0(1, this, a73Var, 380L, false);
        this.c = k0cVar;
        b00 b00Var = new b00(this, context, k0cVar, (byte) 2);
        this.d = b00Var;
        b00Var.setAllowTextEntitiesIntersection(true);
        r1c.X(b00Var, p0c.A6, k0cVar);
        r1c.G(b00Var, p0c.Rc, k0cVar);
        r1c.D(b00Var, p0c.B6, k0cVar);
        b00Var.setTextSize(1, 16.0f);
        b00Var.setMaxLines(Integer.MAX_VALUE);
        b00Var.setBackground(null);
        b00Var.setImeOptions(b00Var.getImeOptions() | 268435456);
        b00Var.setInputType(b00Var.getInputType() | 16384);
        b00Var.setPadding(bm.M(4.0f), bm.M(10.0f), bm.M(4.0f), bm.M(11.0f));
        if (onClickListener != null) {
            if (i == 1) {
                i6 = 92;
            } else {
                i6 = 58;
            }
            boolean z = wi6.a0;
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
            addView(b00Var, o6f.d(-1, -2.0f, i13, f3, 0.0f, f4, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(2131231861);
            int i14 = p0c.g6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            r1c.s(imageView, i14, k0cVar, mode);
            if (wi6.a0) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            addView(imageView, o6f.d(48, 48.0f, i8 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i15 = p0c.Ei;
            tx9 d0 = p0c.d0(p0c.u0(i15, k0cVar), 1, -1);
            n1c M = r1c.M(i15);
            imageView2.setBackground(d0);
            r1c.j(imageView2, d0, null, M, k0cVar);
            imageView2.setImageResource(2131232591);
            imageView2.setOnClickListener(onClickListener);
            r1c.s(imageView2, i14, k0cVar, mode);
            imageView2.setContentDescription(wi6.M0(2131751554, null));
            boolean z2 = wi6.a0;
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
            addView(imageView2, o6f.d(48, 50.0f, i16, f5, 0.0f, f6, 0.0f));
            xxa xxaVar = new xxa(context);
            this.n = xxaVar;
            xxaVar.setTextSize(13);
            xxa xxaVar2 = this.n;
            if (wi6.a0) {
                i10 = 3;
            } else {
                i10 = 5;
            }
            xxaVar2.setGravity(i10 | 48);
            View view = this.n;
            boolean z3 = wi6.a0;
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
            addView(view, o6f.d(48, 24.0f, i17, f7, 43.0f, f8, 0.0f));
            yi2 yi2Var = new yi2(21, k0cVar, context);
            this.r = yi2Var;
            yi2Var.b(-1, i14, p0c.e7);
            yi2Var.setContentDescription(wi6.M0(2131754791, null));
            yi2Var.setDrawUnchecked(true);
            yi2Var.a(true, false);
            yi2Var.setAlpha(0.0f);
            yi2Var.setDrawBackgroundAsArc(8);
            if (wi6.a0) {
                i12 = 5;
            } else {
                i12 = 3;
            }
            addView(yi2Var, o6f.d(48, 48.0f, i12 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            yi2Var.setOnClickListener(new View.OnClickListener(this) {
                public final ms8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    ms8 ms8Var = this.b;
                    switch (b) {
                        case 0:
                            yi2 yi2Var2 = ms8Var.r;
                            if (yi2Var2.getTag() != null) {
                                ms8Var.i(ms8Var, !yi2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            ms8Var.k(ms8Var);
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
            boolean z4 = wi6.a0;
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
            addView(b00Var, o6f.d(-1, -2.0f, i18, f, 0.0f, z4 ? 19.0f : i2, 0.0f));
        }
        if (i == 1) {
            i02 i02Var = new i02(context);
            this.E = i02Var;
            r1c.s(i02Var, p0c.g6, k0cVar, PorterDuff.Mode.SRC_IN);
            i02Var.j(g02.e, false);
            int M2 = bm.M(9.5f);
            i02Var.setPadding(M2, M2, M2, M2);
            i02Var.setVisibility(8);
            if (this.f == null) {
                i4 = 3;
            } else {
                i4 = 38;
            }
            boolean z5 = wi6.a0;
            if (z5) {
                f2 = i4;
                i5 = 3;
            } else {
                f2 = 0.0f;
                i5 = 5;
            }
            addView(i02Var, o6f.d(48, 48.0f, i5, f2, 0.0f, z5 ? 0.0f : i4, 0.0f));
            int i19 = p0c.Ei;
            tx9 d02 = p0c.d0(p0c.u0(i19, k0cVar), 1, -1);
            n1c M3 = r1c.M(i19);
            i02Var.setBackground(d02);
            r1c.j(i02Var, d02, null, M3, k0cVar);
            i02Var.setOnClickListener(new View.OnClickListener(this) {
                public final ms8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    ms8 ms8Var = this.b;
                    switch (b) {
                        case 0:
                            yi2 yi2Var2 = ms8Var.r;
                            if (yi2Var2.getTag() != null) {
                                ms8Var.i(ms8Var, !yi2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            ms8Var.k(ms8Var);
                            return;
                    }
                }
            });
            i02Var.setContentDescription(wi6.M0(2131751152, null));
        }
    }

    @Override
    public final boolean a() {
        return false;
    }

    public final lr8 b() {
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
        lr8 lr8Var = new lr8(getContext(), 38);
        this.e = lr8Var;
        lr8Var.setFocusable(false);
        lr8 lr8Var2 = this.e;
        int i5 = p0c.Ei;
        k0c k0cVar = this.c;
        r1c.R(lr8Var2, p0c.d0(p0c.u0(i5, k0cVar), 1, -1), null, r1c.M(i5), k0cVar);
        cdf.a(this.e);
        lr8 lr8Var3 = this.e;
        boolean z = wi6.a0;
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
        addView(lr8Var3, o6f.d(48, 50.0f, i7, f, 0.0f, f2, 0.0f));
        i02 i02Var = this.E;
        if (i02Var != null) {
            boolean z2 = wi6.a0;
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
            i02Var.setLayoutParams(o6f.d(48, 48.0f, i8, f4, 1.0f, f5, 0.0f));
        }
        b00 b00Var = this.d;
        if (b00Var != null) {
            if (wi6.a0) {
                i2 = ((ViewGroup.MarginLayoutParams) b00Var.getLayoutParams()).rightMargin;
            } else {
                i2 = ((ViewGroup.MarginLayoutParams) b00Var.getLayoutParams()).leftMargin;
            }
            float f6 = i2 / bm.p;
            if (i02Var != null) {
                i3 = 70;
            } else {
                i3 = 19;
            }
            int i9 = i3 + 24;
            boolean z3 = wi6.a0;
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
            b00Var.setLayoutParams(o6f.d(-1, -2.0f, i10, f3, 0.0f, f6, 0.0f));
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
        xxa xxaVar = new xxa(getContext());
        this.n = xxaVar;
        xxaVar.setTextSize(13);
        xxa xxaVar2 = this.n;
        int i2 = 5;
        if (wi6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        xxaVar2.setGravity(i | 48);
        xxa xxaVar3 = this.n;
        boolean z = wi6.a0;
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
        addView(xxaVar3, o6f.d(48, 24.0f, i3, f, 17.0f, f2, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(ms8 ms8Var) {
        return false;
    }

    public yi2 getCheckBox() {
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

    public i02 getEmojiButton() {
        return this.E;
    }

    @Override
    public CharSequence getFieldText() {
        b00 b00Var = this.d;
        if (b00Var.length() > 0) {
            return b00Var.getText();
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

    public xxa getTextView2() {
        return this.n;
    }

    public void i(ms8 ms8Var, boolean z) {
        this.r.a(z, true);
    }

    public boolean m(ArrayList arrayList) {
        return false;
    }

    public final void n(boolean z, boolean z2) {
        boolean z3;
        float f;
        float f2;
        yi2 yi2Var = this.r;
        if (yi2Var.getTag() != null) {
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
        yi2Var.setTag(num);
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
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(yi2Var, property, fArr);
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
        yi2Var.setAlpha(f);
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
        b00 b00Var = this.d;
        b00Var.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            b00Var.setSelection(b00Var.length());
        }
        b00Var.setHint(str);
        this.w = z;
        setWillNotDraw(!z);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yi2 yi2Var = this.r;
        if (yi2Var != null) {
            n(p(), false);
            yi2Var.a(g(this), false);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float M;
        int i;
        if (this.w && f()) {
            boolean z = wi6.a0;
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
                M = bm.M(f);
            }
            float f3 = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (wi6.a0) {
                if (imageView != null) {
                    f2 = 58.0f;
                }
                i = bm.M(f2);
            } else {
                i = 0;
            }
            canvas.drawLine(f3, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, p0c.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        i02 i02Var;
        ImageView imageView;
        b00 b00Var;
        int i3;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int i4 = 0;
        while (true) {
            int childCount = getChildCount();
            i02Var = this.E;
            imageView = this.f;
            b00Var = this.d;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt != b00Var) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
                } else if (childAt == i02Var) {
                    i02Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
                    } else {
                        xxa xxaVar = this.n;
                        if (childAt == xxaVar) {
                            xxaVar.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), 1073741824));
                        } else {
                            yi2 yi2Var = this.r;
                            if (childAt == yi2Var) {
                                yi2Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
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
        } else if (i02Var != null) {
            i3 = 144;
        } else {
            i3 = 122;
        }
        b00Var.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - bm.M(i3), 1073741824), 0);
        int measuredHeight = b00Var.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(bm.M(50.0f), b00Var.getMeasuredHeight()) + (this.w ? 1 : 0));
        xxa xxaVar2 = this.n;
        if (xxaVar2 != null && !this.y) {
            if (measuredHeight >= bm.M(52.0f)) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            xxaVar2.setAlpha(f);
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
        k0c k0cVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            r1c.s(imageView, i, k0cVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            r1c.s(imageView2, i, k0cVar, PorterDuff.Mode.MULTIPLY);
        }
        i02 i02Var = this.E;
        if (i02Var != null) {
            r1c.s(i02Var, i, k0cVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        xxa xxaVar = this.n;
        if (xxaVar == null) {
            return;
        }
        xxaVar.k(str);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.F = Integer.valueOf(i);
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        i02 i02Var;
        int i2;
        if (i == 0) {
            yi2 yi2Var = this.r;
            if (yi2Var != null) {
                CheckBoxBase checkBoxBase = yi2Var.getCheckBoxBase();
                float f3 = this.a.e;
                if (checkBoxBase.w != f3) {
                    checkBoxBase.w = f3;
                    checkBoxBase.b();
                }
                yi2Var.invalidate();
            }
        } else if (i == 1 && (i02Var = this.E) != null) {
            float f4 = this.b.e;
            float f5 = 0.85f * f4;
            i02Var.setScaleX(f5);
            i02Var.setScaleY(f5);
            i02Var.setAlpha(f4);
            if (f4 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            i02Var.setVisibility(i2);
            xxa xxaVar = this.n;
            if (xxaVar != null && this.f == null && xxaVar.getVisibility() == 0) {
                lr8 lr8Var = this.e;
                xxa xxaVar2 = this.n;
                if (lr8Var != null) {
                    xxaVar2.setTranslationY(bm.M(36.0f));
                } else {
                    xxaVar2.setTranslationY(bm.M(26.0f) * f4);
                }
            }
        }
    }

    public void j(boolean z) {
    }

    public void k(ms8 ms8Var) {
    }

    public void l(b00 b00Var) {
    }

    public void h(b00 b00Var, ActionMode actionMode) {
    }

    @Override
    public final void o0(float f, int i) {
    }
}
