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
public class in8 extends FrameLayout implements zhb, ka4 {
    public final jz1 H;
    public Integer I;
    public final zn0 a;
    public final zn0 b;
    public final wue c;
    public final l00 d;
    public im8 e;
    public final ImageView f;
    public final ImageView h;
    public kpa n;
    public final xg2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public in8(Context context, int i, View.OnClickListener onClickListener, wue wueVar) {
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
        t43 t43Var = t43.h;
        this.a = new zn0(0, this, t43Var, 380L, false);
        this.b = new zn0(1, this, t43Var, 380L, false);
        this.c = wueVar;
        l00 l00Var = new l00(this, context, wueVar, (byte) 2);
        this.d = l00Var;
        l00Var.setAllowTextEntitiesIntersection(true);
        bwe.X(l00Var, ave.A6, wueVar);
        bwe.G(l00Var, ave.Rc, wueVar);
        bwe.D(l00Var, ave.B6, wueVar);
        l00Var.setTextSize(1, 16.0f);
        l00Var.setMaxLines(Integer.MAX_VALUE);
        l00Var.setBackground(null);
        l00Var.setImeOptions(l00Var.getImeOptions() | 268435456);
        l00Var.setInputType(l00Var.getInputType() | 16384);
        l00Var.setPadding(pm.M(4.0f), pm.M(10.0f), pm.M(4.0f), pm.M(11.0f));
        if (onClickListener != null) {
            if (i == 1) {
                i6 = 92;
            } else {
                i6 = 58;
            }
            boolean z = rf6.a0;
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
            addView(l00Var, g2i.d(-1, -2.0f, i13, f3, 0.0f, f4, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(2131231862);
            int i14 = ave.g6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            bwe.s(imageView, i14, wueVar, mode);
            if (rf6.a0) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            addView(imageView, g2i.d(48, 48.0f, i8 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i15 = ave.Ei;
            rq9 d0 = ave.d0(ave.u0(i15, wueVar), 1, -1);
            xve M = bwe.M(i15);
            imageView2.setBackground(d0);
            bwe.j(imageView2, d0, null, M, wueVar);
            imageView2.setImageResource(2131232592);
            imageView2.setOnClickListener(onClickListener);
            bwe.s(imageView2, i14, wueVar, mode);
            imageView2.setContentDescription(rf6.M0(2131751521, null));
            boolean z2 = rf6.a0;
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
            addView(imageView2, g2i.d(48, 50.0f, i16, f5, 0.0f, f6, 0.0f));
            kpa kpaVar = new kpa(context);
            this.n = kpaVar;
            kpaVar.setTextSize(13);
            kpa kpaVar2 = this.n;
            if (rf6.a0) {
                i10 = 3;
            } else {
                i10 = 5;
            }
            kpaVar2.setGravity(i10 | 48);
            View view = this.n;
            boolean z3 = rf6.a0;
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
            addView(view, g2i.d(48, 24.0f, i17, f7, 43.0f, f8, 0.0f));
            xg2 xg2Var = new xg2(21, wueVar, context);
            this.r = xg2Var;
            xg2Var.b(-1, i14, ave.e7);
            xg2Var.setContentDescription(rf6.M0(2131754791, null));
            xg2Var.setDrawUnchecked(true);
            xg2Var.a(true, false);
            xg2Var.setAlpha(0.0f);
            xg2Var.setDrawBackgroundAsArc(8);
            if (rf6.a0) {
                i12 = 5;
            } else {
                i12 = 3;
            }
            addView(xg2Var, g2i.d(48, 48.0f, i12 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            xg2Var.setOnClickListener(new View.OnClickListener(this) {
                public final in8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    in8 in8Var = this.b;
                    switch (b) {
                        case 0:
                            xg2 xg2Var2 = in8Var.r;
                            if (xg2Var2.getTag() != null) {
                                in8Var.i(in8Var, !xg2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            in8Var.k(in8Var);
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
            boolean z4 = rf6.a0;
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
            addView(l00Var, g2i.d(-1, -2.0f, i18, f, 0.0f, z4 ? 19.0f : i2, 0.0f));
        }
        if (i == 1) {
            jz1 jz1Var = new jz1(context);
            this.H = jz1Var;
            bwe.s(jz1Var, ave.g6, wueVar, PorterDuff.Mode.SRC_IN);
            jz1Var.j(hz1.e, false);
            int M2 = pm.M(9.5f);
            jz1Var.setPadding(M2, M2, M2, M2);
            jz1Var.setVisibility(8);
            if (this.f == null) {
                i4 = 3;
            } else {
                i4 = 38;
            }
            boolean z5 = rf6.a0;
            if (z5) {
                f2 = i4;
                i5 = 3;
            } else {
                f2 = 0.0f;
                i5 = 5;
            }
            addView(jz1Var, g2i.d(48, 48.0f, i5, f2, 0.0f, z5 ? 0.0f : i4, 0.0f));
            int i19 = ave.Ei;
            rq9 d02 = ave.d0(ave.u0(i19, wueVar), 1, -1);
            xve M3 = bwe.M(i19);
            jz1Var.setBackground(d02);
            bwe.j(jz1Var, d02, null, M3, wueVar);
            jz1Var.setOnClickListener(new View.OnClickListener(this) {
                public final in8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    in8 in8Var = this.b;
                    switch (b) {
                        case 0:
                            xg2 xg2Var2 = in8Var.r;
                            if (xg2Var2.getTag() != null) {
                                in8Var.i(in8Var, !xg2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            in8Var.k(in8Var);
                            return;
                    }
                }
            });
            jz1Var.setContentDescription(rf6.M0(2131751119, null));
        }
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        jz1 jz1Var;
        int i2;
        if (i == 0) {
            xg2 xg2Var = this.r;
            if (xg2Var != null) {
                CheckBoxBase checkBoxBase = xg2Var.getCheckBoxBase();
                float f3 = this.a.e;
                if (checkBoxBase.w != f3) {
                    checkBoxBase.w = f3;
                    checkBoxBase.b();
                }
                xg2Var.invalidate();
            }
        } else if (i == 1 && (jz1Var = this.H) != null) {
            float f4 = this.b.e;
            float f5 = 0.85f * f4;
            jz1Var.setScaleX(f5);
            jz1Var.setScaleY(f5);
            jz1Var.setAlpha(f4);
            if (f4 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            jz1Var.setVisibility(i2);
            kpa kpaVar = this.n;
            if (kpaVar != null && this.f == null && kpaVar.getVisibility() == 0) {
                im8 im8Var = this.e;
                kpa kpaVar2 = this.n;
                if (im8Var != null) {
                    kpaVar2.setTranslationY(pm.M(36.0f));
                } else {
                    kpaVar2.setTranslationY(pm.M(26.0f) * f4);
                }
            }
        }
    }

    @Override
    public final boolean a() {
        return false;
    }

    public final im8 b() {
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
        im8 im8Var = new im8(getContext(), 38);
        this.e = im8Var;
        im8Var.setFocusable(false);
        im8 im8Var2 = this.e;
        int i5 = ave.Ei;
        wue wueVar = this.c;
        bwe.R(im8Var2, ave.d0(ave.u0(i5, wueVar), 1, -1), null, bwe.M(i5), wueVar);
        u8i.a(this.e);
        im8 im8Var3 = this.e;
        boolean z = rf6.a0;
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
        addView(im8Var3, g2i.d(48, 50.0f, i7, f, 0.0f, f2, 0.0f));
        jz1 jz1Var = this.H;
        if (jz1Var != null) {
            boolean z2 = rf6.a0;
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
            jz1Var.setLayoutParams(g2i.d(48, 48.0f, i8, f4, 1.0f, f5, 0.0f));
        }
        l00 l00Var = this.d;
        if (l00Var != null) {
            if (rf6.a0) {
                i2 = ((ViewGroup.MarginLayoutParams) l00Var.getLayoutParams()).rightMargin;
            } else {
                i2 = ((ViewGroup.MarginLayoutParams) l00Var.getLayoutParams()).leftMargin;
            }
            float f6 = i2 / pm.p;
            if (jz1Var != null) {
                i3 = 70;
            } else {
                i3 = 19;
            }
            int i9 = i3 + 24;
            boolean z3 = rf6.a0;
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
            l00Var.setLayoutParams(g2i.d(-1, -2.0f, i10, f3, 0.0f, f6, 0.0f));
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
        kpa kpaVar = new kpa(getContext());
        this.n = kpaVar;
        kpaVar.setTextSize(13);
        kpa kpaVar2 = this.n;
        int i2 = 5;
        if (rf6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        kpaVar2.setGravity(i | 48);
        kpa kpaVar3 = this.n;
        boolean z = rf6.a0;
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
        addView(kpaVar3, g2i.d(48, 24.0f, i3, f, 17.0f, f2, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(in8 in8Var) {
        return false;
    }

    public xg2 getCheckBox() {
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

    public jz1 getEmojiButton() {
        return this.H;
    }

    @Override
    public CharSequence getFieldText() {
        l00 l00Var = this.d;
        if (l00Var.length() > 0) {
            return l00Var.getText();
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

    public kpa getTextView2() {
        return this.n;
    }

    public void i(in8 in8Var, boolean z) {
        this.r.a(z, true);
    }

    public boolean m(ArrayList arrayList) {
        return false;
    }

    public final void n(boolean z, boolean z2) {
        boolean z3;
        float f;
        float f2;
        xg2 xg2Var = this.r;
        if (xg2Var.getTag() != null) {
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
        xg2Var.setTag(num);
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
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(xg2Var, property, fArr);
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
        xg2Var.setAlpha(f);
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
        l00 l00Var = this.d;
        l00Var.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            l00Var.setSelection(l00Var.length());
        }
        l00Var.setHint(str);
        this.w = z;
        setWillNotDraw(!z);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xg2 xg2Var = this.r;
        if (xg2Var != null) {
            n(p(), false);
            xg2Var.a(g(this), false);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float M;
        int i;
        if (this.w && f()) {
            boolean z = rf6.a0;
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
                M = pm.M(f);
            }
            float f3 = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (rf6.a0) {
                if (imageView != null) {
                    f2 = 58.0f;
                }
                i = pm.M(f2);
            } else {
                i = 0;
            }
            canvas.drawLine(f3, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, ave.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        jz1 jz1Var;
        ImageView imageView;
        l00 l00Var;
        int i3;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int i4 = 0;
        while (true) {
            int childCount = getChildCount();
            jz1Var = this.H;
            imageView = this.f;
            l00Var = this.d;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt != l00Var) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), 1073741824));
                } else if (childAt == jz1Var) {
                    jz1Var.measure(View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), 1073741824));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), 1073741824));
                    } else {
                        kpa kpaVar = this.n;
                        if (childAt == kpaVar) {
                            kpaVar.measure(View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(24.0f), 1073741824));
                        } else {
                            xg2 xg2Var = this.r;
                            if (childAt == xg2Var) {
                                xg2Var.measure(View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), 1073741824));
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
        } else if (jz1Var != null) {
            i3 = 144;
        } else {
            i3 = 122;
        }
        l00Var.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - pm.M(i3), 1073741824), 0);
        int measuredHeight = l00Var.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(pm.M(50.0f), l00Var.getMeasuredHeight()) + (this.w ? 1 : 0));
        kpa kpaVar2 = this.n;
        if (kpaVar2 != null && !this.y) {
            if (measuredHeight >= pm.M(52.0f)) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            kpaVar2.setAlpha(f);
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
        wue wueVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            bwe.s(imageView, i, wueVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            bwe.s(imageView2, i, wueVar, PorterDuff.Mode.MULTIPLY);
        }
        jz1 jz1Var = this.H;
        if (jz1Var != null) {
            bwe.s(jz1Var, i, wueVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        kpa kpaVar = this.n;
        if (kpaVar == null) {
            return;
        }
        kpaVar.k(str);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.I = Integer.valueOf(i);
    }

    public void j(boolean z) {
    }

    public void k(in8 in8Var) {
    }

    public void l(l00 l00Var) {
    }

    @Override
    public final void G0(float f, int i) {
    }

    public void h(l00 l00Var, ActionMode actionMode) {
    }
}
