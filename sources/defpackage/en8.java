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
public class en8 extends FrameLayout implements tkb, sa4 {
    public final j02 E;
    public Integer F;
    public final cn0 a;
    public final cn0 b;
    public final rtb c;
    public final oz d;
    public dm8 e;
    public final ImageView f;
    public final ImageView h;
    public tra n;
    public final di2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public en8(Context context, int i, View.OnClickListener onClickListener, rtb rtbVar) {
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
        this.c = rtbVar;
        oz ozVar = new oz(this, context, rtbVar, (byte) 2);
        this.d = ozVar;
        ozVar.setAllowTextEntitiesIntersection(true);
        uub.X(ozVar, wtb.G6, rtbVar);
        uub.G(ozVar, wtb.Xc, rtbVar);
        uub.D(ozVar, wtb.H6, rtbVar);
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
            boolean z = of6.a0;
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
            addView(ozVar, sye.d(-1, -2.0f, i13, f3, 0.0f, f4, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(2131231856);
            int i14 = wtb.m6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            uub.s(imageView, i14, rtbVar, mode);
            if (of6.a0) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            addView(imageView, sye.d(48, 48.0f, i8 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i15 = wtb.Mi;
            eg0 f0 = wtb.f0(wtb.v0(i15, rtbVar), 1, -1);
            qub M = uub.M(i15);
            imageView2.setBackground(f0);
            uub.j(imageView2, f0, null, M, rtbVar);
            imageView2.setImageResource(2131232581);
            imageView2.setOnClickListener(onClickListener);
            uub.s(imageView2, i14, rtbVar, mode);
            imageView2.setContentDescription(of6.M0(2131751555, null));
            boolean z2 = of6.a0;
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
            addView(imageView2, sye.d(48, 50.0f, i16, f5, 0.0f, f6, 0.0f));
            tra traVar = new tra(context);
            this.n = traVar;
            traVar.setTextSize(13);
            tra traVar2 = this.n;
            if (of6.a0) {
                i10 = 3;
            } else {
                i10 = 5;
            }
            traVar2.setGravity(i10 | 48);
            View view = this.n;
            boolean z3 = of6.a0;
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
            addView(view, sye.d(48, 24.0f, i17, f7, 43.0f, f8, 0.0f));
            di2 di2Var = new di2(21, rtbVar, context);
            this.r = di2Var;
            di2Var.b(-1, i14, wtb.k7);
            di2Var.setContentDescription(of6.M0(2131754791, null));
            di2Var.setDrawUnchecked(true);
            di2Var.a(true, false);
            di2Var.setAlpha(0.0f);
            di2Var.setDrawBackgroundAsArc(8);
            if (of6.a0) {
                i12 = 5;
            } else {
                i12 = 3;
            }
            addView(di2Var, sye.d(48, 48.0f, i12 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            di2Var.setOnClickListener(new View.OnClickListener(this) {
                public final en8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    en8 en8Var = this.b;
                    switch (b) {
                        case 0:
                            di2 di2Var2 = en8Var.r;
                            if (di2Var2.getTag() != null) {
                                en8Var.i(en8Var, !di2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            en8Var.k(en8Var);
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
            boolean z4 = of6.a0;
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
            addView(ozVar, sye.d(-1, -2.0f, i18, f, 0.0f, z4 ? 19.0f : i2, 0.0f));
        }
        if (i == 1) {
            j02 j02Var = new j02(context);
            this.E = j02Var;
            uub.s(j02Var, wtb.m6, rtbVar, PorterDuff.Mode.SRC_IN);
            j02Var.j(h02.e, false);
            int M2 = ol.M(9.5f);
            j02Var.setPadding(M2, M2, M2, M2);
            j02Var.setVisibility(8);
            if (this.f == null) {
                i4 = 3;
            } else {
                i4 = 38;
            }
            boolean z5 = of6.a0;
            if (z5) {
                f2 = i4;
                i5 = 3;
            } else {
                f2 = 0.0f;
                i5 = 5;
            }
            addView(j02Var, sye.d(48, 48.0f, i5, f2, 0.0f, z5 ? 0.0f : i4, 0.0f));
            int i19 = wtb.Mi;
            eg0 f02 = wtb.f0(wtb.v0(i19, rtbVar), 1, -1);
            qub M3 = uub.M(i19);
            j02Var.setBackground(f02);
            uub.j(j02Var, f02, null, M3, rtbVar);
            j02Var.setOnClickListener(new View.OnClickListener(this) {
                public final en8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    en8 en8Var = this.b;
                    switch (b) {
                        case 0:
                            di2 di2Var2 = en8Var.r;
                            if (di2Var2.getTag() != null) {
                                en8Var.i(en8Var, !di2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            en8Var.k(en8Var);
                            return;
                    }
                }
            });
            j02Var.setContentDescription(of6.M0(2131751153, null));
        }
    }

    @Override
    public final void D(int i, float f, float f2, ta4 ta4Var) {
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
            tra traVar = this.n;
            if (traVar != null && this.f == null && traVar.getVisibility() == 0) {
                dm8 dm8Var = this.e;
                tra traVar2 = this.n;
                if (dm8Var != null) {
                    traVar2.setTranslationY(ol.M(36.0f));
                } else {
                    traVar2.setTranslationY(ol.M(26.0f) * f4);
                }
            }
        }
    }

    @Override
    public final boolean a() {
        return false;
    }

    public final dm8 b() {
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
        dm8 dm8Var = new dm8(getContext(), 38);
        this.e = dm8Var;
        dm8Var.setFocusable(false);
        dm8 dm8Var2 = this.e;
        int i5 = wtb.Mi;
        rtb rtbVar = this.c;
        uub.R(dm8Var2, wtb.f0(wtb.v0(i5, rtbVar), 1, -1), null, uub.M(i5), rtbVar);
        d5f.a(this.e);
        dm8 dm8Var3 = this.e;
        boolean z = of6.a0;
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
        addView(dm8Var3, sye.d(48, 50.0f, i7, f, 0.0f, f2, 0.0f));
        j02 j02Var = this.E;
        if (j02Var != null) {
            boolean z2 = of6.a0;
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
            j02Var.setLayoutParams(sye.d(48, 48.0f, i8, f4, 1.0f, f5, 0.0f));
        }
        oz ozVar = this.d;
        if (ozVar != null) {
            if (of6.a0) {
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
            boolean z3 = of6.a0;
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
            ozVar.setLayoutParams(sye.d(-1, -2.0f, i10, f3, 0.0f, f6, 0.0f));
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
        tra traVar = new tra(getContext());
        this.n = traVar;
        traVar.setTextSize(13);
        tra traVar2 = this.n;
        int i2 = 5;
        if (of6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        traVar2.setGravity(i | 48);
        tra traVar3 = this.n;
        boolean z = of6.a0;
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
        addView(traVar3, sye.d(48, 24.0f, i3, f, 17.0f, f2, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(en8 en8Var) {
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

    public tra getTextView2() {
        return this.n;
    }

    public void i(en8 en8Var, boolean z) {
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
            boolean z = of6.a0;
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
            if (of6.a0) {
                if (imageView != null) {
                    f2 = 58.0f;
                }
                i = ol.M(f2);
            } else {
                i = 0;
            }
            canvas.drawLine(f3, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, wtb.j0);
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
                        tra traVar = this.n;
                        if (childAt == traVar) {
                            traVar.measure(View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(24.0f), 1073741824));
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
        tra traVar2 = this.n;
        if (traVar2 != null && !this.y) {
            if (measuredHeight >= ol.M(52.0f)) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            traVar2.setAlpha(f);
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
        rtb rtbVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            uub.s(imageView, i, rtbVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            uub.s(imageView2, i, rtbVar, PorterDuff.Mode.MULTIPLY);
        }
        j02 j02Var = this.E;
        if (j02Var != null) {
            uub.s(j02Var, i, rtbVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        tra traVar = this.n;
        if (traVar == null) {
            return;
        }
        traVar.k(str);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.F = Integer.valueOf(i);
    }

    public void j(boolean z) {
    }

    public void k(en8 en8Var) {
    }

    public void l(oz ozVar) {
    }

    @Override
    public final void G(float f, int i) {
    }

    public void h(oz ozVar, ActionMode actionMode) {
    }
}
