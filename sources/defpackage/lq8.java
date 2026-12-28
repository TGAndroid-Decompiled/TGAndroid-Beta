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
public class lq8 extends FrameLayout implements cnb, kc4 {
    public final m02 H;
    public Integer I;
    public final fo0 a;
    public final fo0 b;
    public final wie c;
    public final p00 d;
    public kp8 e;
    public final ImageView f;
    public final ImageView h;
    public hua n;
    public final ji2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public lq8(Context context, int i, View.OnClickListener onClickListener, wie wieVar) {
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
        h63 h63Var = h63.h;
        this.a = new fo0(0, this, h63Var, 380L, false);
        this.b = new fo0(1, this, h63Var, 380L, false);
        this.c = wieVar;
        p00 p00Var = new p00(this, context, wieVar, (byte) 2);
        this.d = p00Var;
        p00Var.setAllowTextEntitiesIntersection(true);
        cke.X(p00Var, aje.A6, wieVar);
        cke.G(p00Var, aje.Rc, wieVar);
        cke.D(p00Var, aje.B6, wieVar);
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
            boolean z = ki6.a0;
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
            addView(p00Var, nqh.d(-1, -2.0f, i13, f3, 0.0f, f4, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(2131231862);
            int i14 = aje.g6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            cke.s(imageView, i14, wieVar, mode);
            if (ki6.a0) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            addView(imageView, nqh.d(48, 48.0f, i8 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i15 = aje.Ei;
            wu9 d0 = aje.d0(aje.u0(i15, wieVar), 1, -1);
            yje M = cke.M(i15);
            imageView2.setBackground(d0);
            cke.j(imageView2, d0, null, M, wieVar);
            imageView2.setImageResource(2131232592);
            imageView2.setOnClickListener(onClickListener);
            cke.s(imageView2, i14, wieVar, mode);
            imageView2.setContentDescription(ki6.M0(2131751521, null));
            boolean z2 = ki6.a0;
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
            addView(imageView2, nqh.d(48, 50.0f, i16, f5, 0.0f, f6, 0.0f));
            hua huaVar = new hua(context);
            this.n = huaVar;
            huaVar.setTextSize(13);
            hua huaVar2 = this.n;
            if (ki6.a0) {
                i10 = 3;
            } else {
                i10 = 5;
            }
            huaVar2.setGravity(i10 | 48);
            View view = this.n;
            boolean z3 = ki6.a0;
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
            addView(view, nqh.d(48, 24.0f, i17, f7, 43.0f, f8, 0.0f));
            ji2 ji2Var = new ji2(21, wieVar, context);
            this.r = ji2Var;
            ji2Var.b(-1, i14, aje.e7);
            ji2Var.setContentDescription(ki6.M0(2131754791, null));
            ji2Var.setDrawUnchecked(true);
            ji2Var.a(true, false);
            ji2Var.setAlpha(0.0f);
            ji2Var.setDrawBackgroundAsArc(8);
            if (ki6.a0) {
                i12 = 5;
            } else {
                i12 = 3;
            }
            addView(ji2Var, nqh.d(48, 48.0f, i12 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ji2Var.setOnClickListener(new View.OnClickListener(this) {
                public final lq8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    lq8 lq8Var = this.b;
                    switch (b) {
                        case 0:
                            ji2 ji2Var2 = lq8Var.r;
                            if (ji2Var2.getTag() != null) {
                                lq8Var.i(lq8Var, !ji2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            lq8Var.k(lq8Var);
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
            boolean z4 = ki6.a0;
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
            addView(p00Var, nqh.d(-1, -2.0f, i18, f, 0.0f, z4 ? 19.0f : i2, 0.0f));
        }
        if (i == 1) {
            m02 m02Var = new m02(context);
            this.H = m02Var;
            cke.s(m02Var, aje.g6, wieVar, PorterDuff.Mode.SRC_IN);
            m02Var.j(k02.e, false);
            int M2 = nm.M(9.5f);
            m02Var.setPadding(M2, M2, M2, M2);
            m02Var.setVisibility(8);
            if (this.f == null) {
                i4 = 3;
            } else {
                i4 = 38;
            }
            boolean z5 = ki6.a0;
            if (z5) {
                f2 = i4;
                i5 = 3;
            } else {
                f2 = 0.0f;
                i5 = 5;
            }
            addView(m02Var, nqh.d(48, 48.0f, i5, f2, 0.0f, z5 ? 0.0f : i4, 0.0f));
            int i19 = aje.Ei;
            wu9 d02 = aje.d0(aje.u0(i19, wieVar), 1, -1);
            yje M3 = cke.M(i19);
            m02Var.setBackground(d02);
            cke.j(m02Var, d02, null, M3, wieVar);
            m02Var.setOnClickListener(new View.OnClickListener(this) {
                public final lq8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    lq8 lq8Var = this.b;
                    switch (b) {
                        case 0:
                            ji2 ji2Var2 = lq8Var.r;
                            if (ji2Var2.getTag() != null) {
                                lq8Var.i(lq8Var, !ji2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            lq8Var.k(lq8Var);
                            return;
                    }
                }
            });
            m02Var.setContentDescription(ki6.M0(2131751119, null));
        }
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        m02 m02Var;
        int i2;
        if (i == 0) {
            ji2 ji2Var = this.r;
            if (ji2Var != null) {
                CheckBoxBase checkBoxBase = ji2Var.getCheckBoxBase();
                float f3 = this.a.e;
                if (checkBoxBase.w != f3) {
                    checkBoxBase.w = f3;
                    checkBoxBase.b();
                }
                ji2Var.invalidate();
            }
        } else if (i == 1 && (m02Var = this.H) != null) {
            float f4 = this.b.e;
            float f5 = 0.85f * f4;
            m02Var.setScaleX(f5);
            m02Var.setScaleY(f5);
            m02Var.setAlpha(f4);
            if (f4 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            m02Var.setVisibility(i2);
            hua huaVar = this.n;
            if (huaVar != null && this.f == null && huaVar.getVisibility() == 0) {
                kp8 kp8Var = this.e;
                hua huaVar2 = this.n;
                if (kp8Var != null) {
                    huaVar2.setTranslationY(nm.M(36.0f));
                } else {
                    huaVar2.setTranslationY(nm.M(26.0f) * f4);
                }
            }
        }
    }

    @Override
    public final boolean a() {
        return false;
    }

    public final kp8 b() {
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
        kp8 kp8Var = new kp8(getContext(), 38);
        this.e = kp8Var;
        kp8Var.setFocusable(false);
        kp8 kp8Var2 = this.e;
        int i5 = aje.Ei;
        wie wieVar = this.c;
        cke.R(kp8Var2, aje.d0(aje.u0(i5, wieVar), 1, -1), null, cke.M(i5), wieVar);
        cxh.a(this.e);
        kp8 kp8Var3 = this.e;
        boolean z = ki6.a0;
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
        addView(kp8Var3, nqh.d(48, 50.0f, i7, f, 0.0f, f2, 0.0f));
        m02 m02Var = this.H;
        if (m02Var != null) {
            boolean z2 = ki6.a0;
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
            m02Var.setLayoutParams(nqh.d(48, 48.0f, i8, f4, 1.0f, f5, 0.0f));
        }
        p00 p00Var = this.d;
        if (p00Var != null) {
            if (ki6.a0) {
                i2 = ((ViewGroup.MarginLayoutParams) p00Var.getLayoutParams()).rightMargin;
            } else {
                i2 = ((ViewGroup.MarginLayoutParams) p00Var.getLayoutParams()).leftMargin;
            }
            float f6 = i2 / nm.p;
            if (m02Var != null) {
                i3 = 70;
            } else {
                i3 = 19;
            }
            int i9 = i3 + 24;
            boolean z3 = ki6.a0;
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
            p00Var.setLayoutParams(nqh.d(-1, -2.0f, i10, f3, 0.0f, f6, 0.0f));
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
        hua huaVar = new hua(getContext());
        this.n = huaVar;
        huaVar.setTextSize(13);
        hua huaVar2 = this.n;
        int i2 = 5;
        if (ki6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        huaVar2.setGravity(i | 48);
        hua huaVar3 = this.n;
        boolean z = ki6.a0;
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
        addView(huaVar3, nqh.d(48, 24.0f, i3, f, 17.0f, f2, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(lq8 lq8Var) {
        return false;
    }

    public ji2 getCheckBox() {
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

    public m02 getEmojiButton() {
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

    public hua getTextView2() {
        return this.n;
    }

    public void i(lq8 lq8Var, boolean z) {
        this.r.a(z, true);
    }

    public boolean m(ArrayList arrayList) {
        return false;
    }

    public final void n(boolean z, boolean z2) {
        boolean z3;
        float f;
        float f2;
        ji2 ji2Var = this.r;
        if (ji2Var.getTag() != null) {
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
        ji2Var.setTag(num);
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
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ji2Var, property, fArr);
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
        ji2Var.setAlpha(f);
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
        ji2 ji2Var = this.r;
        if (ji2Var != null) {
            n(p(), false);
            ji2Var.a(g(this), false);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float M;
        int i;
        if (this.w && f()) {
            boolean z = ki6.a0;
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
            if (ki6.a0) {
                if (imageView != null) {
                    f2 = 58.0f;
                }
                i = nm.M(f2);
            } else {
                i = 0;
            }
            canvas.drawLine(f3, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, aje.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        m02 m02Var;
        ImageView imageView;
        p00 p00Var;
        int i3;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int i4 = 0;
        while (true) {
            int childCount = getChildCount();
            m02Var = this.H;
            imageView = this.f;
            p00Var = this.d;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt != p00Var) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824));
                } else if (childAt == m02Var) {
                    m02Var.measure(View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824));
                    } else {
                        hua huaVar = this.n;
                        if (childAt == huaVar) {
                            huaVar.measure(View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(24.0f), 1073741824));
                        } else {
                            ji2 ji2Var = this.r;
                            if (childAt == ji2Var) {
                                ji2Var.measure(View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824));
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
        } else if (m02Var != null) {
            i3 = 144;
        } else {
            i3 = 122;
        }
        p00Var.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - nm.M(i3), 1073741824), 0);
        int measuredHeight = p00Var.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(nm.M(50.0f), p00Var.getMeasuredHeight()) + (this.w ? 1 : 0));
        hua huaVar2 = this.n;
        if (huaVar2 != null && !this.y) {
            if (measuredHeight >= nm.M(52.0f)) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            huaVar2.setAlpha(f);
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
        wie wieVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            cke.s(imageView, i, wieVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            cke.s(imageView2, i, wieVar, PorterDuff.Mode.MULTIPLY);
        }
        m02 m02Var = this.H;
        if (m02Var != null) {
            cke.s(m02Var, i, wieVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        hua huaVar = this.n;
        if (huaVar == null) {
            return;
        }
        huaVar.k(str);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.I = Integer.valueOf(i);
    }

    public void j(boolean z) {
    }

    public void k(lq8 lq8Var) {
    }

    public void l(p00 p00Var) {
    }

    @Override
    public final void a0(float f, int i) {
    }

    public void h(p00 p00Var, ActionMode actionMode) {
    }
}
