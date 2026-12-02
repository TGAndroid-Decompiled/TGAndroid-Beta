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
public class fn8 extends FrameLayout implements ukb, ta4 {
    public final j02 E;
    public Integer F;
    public final cn0 a;
    public final cn0 b;
    public final stb c;
    public final oz d;
    public em8 e;
    public final ImageView f;
    public final ImageView h;
    public ura n;
    public final di2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public fn8(Context context, int i, View.OnClickListener onClickListener, stb stbVar) {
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
        j63 j63Var = j63.h;
        this.a = new cn0(0, this, j63Var, 380L, false);
        this.b = new cn0(1, this, j63Var, 380L, false);
        this.c = stbVar;
        oz ozVar = new oz(this, context, stbVar, (byte) 2);
        this.d = ozVar;
        ozVar.setAllowTextEntitiesIntersection(true);
        vub.X(ozVar, xtb.G6, stbVar);
        vub.G(ozVar, xtb.Xc, stbVar);
        vub.D(ozVar, xtb.H6, stbVar);
        ozVar.setTextSize(1, 16.0f);
        ozVar.setMaxLines(Integer.MAX_VALUE);
        ozVar.setBackground(null);
        ozVar.setImeOptions(ozVar.getImeOptions() | 268435456);
        ozVar.setInputType(ozVar.getInputType() | 16384);
        ozVar.setPadding(ol.M(4.0f), ol.M(10.0f), ol.M(4.0f), ol.M(11.0f));
        if (onClickListener != null) {
            if (i == 1) {
                i6 = 92;
            } else {
                i6 = 58;
            }
            boolean z = pf6.a0;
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
            addView(ozVar, tye.d(-1, -2.0f, i13, f3, 0.0f, f4, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(2131231856);
            int i14 = xtb.m6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            vub.s(imageView, i14, stbVar, mode);
            if (pf6.a0) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            addView(imageView, tye.d(48, 48.0f, i8 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i15 = xtb.Mi;
            eg0 f0 = xtb.f0(xtb.v0(i15, stbVar), 1, -1);
            rub M = vub.M(i15);
            imageView2.setBackground(f0);
            vub.j(imageView2, f0, null, M, stbVar);
            imageView2.setImageResource(2131232581);
            imageView2.setOnClickListener(onClickListener);
            vub.s(imageView2, i14, stbVar, mode);
            imageView2.setContentDescription(pf6.M0(2131751555, null));
            boolean z2 = pf6.a0;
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
            addView(imageView2, tye.d(48, 50.0f, i16, f5, 0.0f, f6, 0.0f));
            ura uraVar = new ura(context);
            this.n = uraVar;
            uraVar.setTextSize(13);
            ura uraVar2 = this.n;
            if (pf6.a0) {
                i10 = 3;
            } else {
                i10 = 5;
            }
            uraVar2.setGravity(i10 | 48);
            View view = this.n;
            boolean z3 = pf6.a0;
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
            addView(view, tye.d(48, 24.0f, i17, f7, 43.0f, f8, 0.0f));
            di2 di2Var = new di2(21, stbVar, context);
            this.r = di2Var;
            di2Var.b(-1, i14, xtb.k7);
            di2Var.setContentDescription(pf6.M0(2131754791, null));
            di2Var.setDrawUnchecked(true);
            di2Var.a(true, false);
            di2Var.setAlpha(0.0f);
            di2Var.setDrawBackgroundAsArc(8);
            if (pf6.a0) {
                i12 = 5;
            } else {
                i12 = 3;
            }
            addView(di2Var, tye.d(48, 48.0f, i12 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            di2Var.setOnClickListener(new View.OnClickListener(this) {
                public final fn8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    fn8 fn8Var = this.b;
                    switch (b) {
                        case 0:
                            di2 di2Var2 = fn8Var.r;
                            if (di2Var2.getTag() != null) {
                                fn8Var.i(fn8Var, !di2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            fn8Var.k(fn8Var);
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
            boolean z4 = pf6.a0;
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
            addView(ozVar, tye.d(-1, -2.0f, i18, f, 0.0f, z4 ? 19.0f : i2, 0.0f));
        }
        if (i == 1) {
            j02 j02Var = new j02(context);
            this.E = j02Var;
            vub.s(j02Var, xtb.m6, stbVar, PorterDuff.Mode.SRC_IN);
            j02Var.j(h02.e, false);
            int M2 = ol.M(9.5f);
            j02Var.setPadding(M2, M2, M2, M2);
            j02Var.setVisibility(8);
            if (this.f == null) {
                i4 = 3;
            } else {
                i4 = 38;
            }
            boolean z5 = pf6.a0;
            if (z5) {
                f2 = i4;
                i5 = 3;
            } else {
                f2 = 0.0f;
                i5 = 5;
            }
            addView(j02Var, tye.d(48, 48.0f, i5, f2, 0.0f, z5 ? 0.0f : i4, 0.0f));
            int i19 = xtb.Mi;
            eg0 f02 = xtb.f0(xtb.v0(i19, stbVar), 1, -1);
            rub M3 = vub.M(i19);
            j02Var.setBackground(f02);
            vub.j(j02Var, f02, null, M3, stbVar);
            j02Var.setOnClickListener(new View.OnClickListener(this) {
                public final fn8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    fn8 fn8Var = this.b;
                    switch (b) {
                        case 0:
                            di2 di2Var2 = fn8Var.r;
                            if (di2Var2.getTag() != null) {
                                fn8Var.i(fn8Var, !di2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            fn8Var.k(fn8Var);
                            return;
                    }
                }
            });
            j02Var.setContentDescription(pf6.M0(2131751153, null));
        }
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        j02 j02Var;
        int i2;
        if (i == 0) {
            di2 di2Var = this.r;
            if (di2Var != null) {
                CheckBoxBase checkBoxBase = di2Var.getCheckBoxBase();
                float f3 = this.a.e;
                if (checkBoxBase.w != f3) {
                    checkBoxBase.w = f3;
                    checkBoxBase.b();
                }
                di2Var.invalidate();
            }
        } else if (i == 1 && (j02Var = this.E) != null) {
            float f4 = this.b.e;
            float f5 = 0.85f * f4;
            j02Var.setScaleX(f5);
            j02Var.setScaleY(f5);
            j02Var.setAlpha(f4);
            if (f4 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            j02Var.setVisibility(i2);
            ura uraVar = this.n;
            if (uraVar != null && this.f == null && uraVar.getVisibility() == 0) {
                em8 em8Var = this.e;
                ura uraVar2 = this.n;
                if (em8Var != null) {
                    uraVar2.setTranslationY(ol.M(36.0f));
                } else {
                    uraVar2.setTranslationY(ol.M(26.0f) * f4);
                }
            }
        }
    }

    @Override
    public final boolean a() {
        return false;
    }

    public final em8 b() {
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
        em8 em8Var = new em8(getContext(), 38);
        this.e = em8Var;
        em8Var.setFocusable(false);
        em8 em8Var2 = this.e;
        int i5 = xtb.Mi;
        stb stbVar = this.c;
        vub.R(em8Var2, xtb.f0(xtb.v0(i5, stbVar), 1, -1), null, vub.M(i5), stbVar);
        e5f.a(this.e);
        em8 em8Var3 = this.e;
        boolean z = pf6.a0;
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
        addView(em8Var3, tye.d(48, 50.0f, i7, f, 0.0f, f2, 0.0f));
        j02 j02Var = this.E;
        if (j02Var != null) {
            boolean z2 = pf6.a0;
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
            j02Var.setLayoutParams(tye.d(48, 48.0f, i8, f4, 1.0f, f5, 0.0f));
        }
        oz ozVar = this.d;
        if (ozVar != null) {
            if (pf6.a0) {
                i2 = ((ViewGroup.MarginLayoutParams) ozVar.getLayoutParams()).rightMargin;
            } else {
                i2 = ((ViewGroup.MarginLayoutParams) ozVar.getLayoutParams()).leftMargin;
            }
            float f6 = i2 / ol.p;
            if (j02Var != null) {
                i3 = 70;
            } else {
                i3 = 19;
            }
            int i9 = i3 + 24;
            boolean z3 = pf6.a0;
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
            ozVar.setLayoutParams(tye.d(-1, -2.0f, i10, f3, 0.0f, f6, 0.0f));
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
        ura uraVar = new ura(getContext());
        this.n = uraVar;
        uraVar.setTextSize(13);
        ura uraVar2 = this.n;
        int i2 = 5;
        if (pf6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        uraVar2.setGravity(i | 48);
        ura uraVar3 = this.n;
        boolean z = pf6.a0;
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
        addView(uraVar3, tye.d(48, 24.0f, i3, f, 17.0f, f2, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(fn8 fn8Var) {
        return false;
    }

    public di2 getCheckBox() {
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

    public j02 getEmojiButton() {
        return this.E;
    }

    @Override
    public CharSequence getFieldText() {
        oz ozVar = this.d;
        if (ozVar.length() > 0) {
            return ozVar.getText();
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

    public ura getTextView2() {
        return this.n;
    }

    public void i(fn8 fn8Var, boolean z) {
        this.r.a(z, true);
    }

    public boolean m(ArrayList arrayList) {
        return false;
    }

    public final void n(boolean z, boolean z2) {
        boolean z3;
        float f;
        float f2;
        di2 di2Var = this.r;
        if (di2Var.getTag() != null) {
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
        di2Var.setTag(num);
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
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(di2Var, property, fArr);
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
        di2Var.setAlpha(f);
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
        oz ozVar = this.d;
        ozVar.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            ozVar.setSelection(ozVar.length());
        }
        ozVar.setHint(str);
        this.w = z;
        setWillNotDraw(!z);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        di2 di2Var = this.r;
        if (di2Var != null) {
            n(p(), false);
            di2Var.a(g(this), false);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float M;
        int i;
        if (this.w && f()) {
            boolean z = pf6.a0;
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
                M = ol.M(f);
            }
            float f3 = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (pf6.a0) {
                if (imageView != null) {
                    f2 = 58.0f;
                }
                i = ol.M(f2);
            } else {
                i = 0;
            }
            canvas.drawLine(f3, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, xtb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        j02 j02Var;
        ImageView imageView;
        oz ozVar;
        int i3;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int i4 = 0;
        while (true) {
            int childCount = getChildCount();
            j02Var = this.E;
            imageView = this.f;
            ozVar = this.d;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt != ozVar) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), 1073741824));
                } else if (childAt == j02Var) {
                    j02Var.measure(View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), 1073741824));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), 1073741824));
                    } else {
                        ura uraVar = this.n;
                        if (childAt == uraVar) {
                            uraVar.measure(View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(24.0f), 1073741824));
                        } else {
                            di2 di2Var = this.r;
                            if (childAt == di2Var) {
                                di2Var.measure(View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), 1073741824));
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
        } else if (j02Var != null) {
            i3 = 144;
        } else {
            i3 = 122;
        }
        ozVar.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - ol.M(i3), 1073741824), 0);
        int measuredHeight = ozVar.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(ol.M(50.0f), ozVar.getMeasuredHeight()) + (this.w ? 1 : 0));
        ura uraVar2 = this.n;
        if (uraVar2 != null && !this.y) {
            if (measuredHeight >= ol.M(52.0f)) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            uraVar2.setAlpha(f);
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
        stb stbVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            vub.s(imageView, i, stbVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            vub.s(imageView2, i, stbVar, PorterDuff.Mode.MULTIPLY);
        }
        j02 j02Var = this.E;
        if (j02Var != null) {
            vub.s(j02Var, i, stbVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        ura uraVar = this.n;
        if (uraVar == null) {
            return;
        }
        uraVar.k(str);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.F = Integer.valueOf(i);
    }

    public void j(boolean z) {
    }

    public void k(fn8 fn8Var) {
    }

    public void l(oz ozVar) {
    }

    @Override
    public final void G(float f, int i) {
    }

    public void h(oz ozVar, ActionMode actionMode) {
    }
}
