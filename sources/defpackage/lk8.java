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
public class lk8 extends FrameLayout implements yhb, v94 {
    public final h02 E;
    public Integer F;
    public final fn0 a;
    public final fn0 b;
    public final wqb c;
    public final pz d;
    public kj8 e;
    public final ImageView f;
    public final ImageView h;
    public yoa n;
    public final vh2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public lk8(Context context, int i, View.OnClickListener onClickListener, wqb wqbVar) {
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
        r53 r53Var = r53.h;
        this.a = new fn0(0, this, r53Var, 380L, false);
        this.b = new fn0(1, this, r53Var, 380L, false);
        this.c = wqbVar;
        pz pzVar = new pz(this, context, wqbVar, (byte) 2);
        this.d = pzVar;
        pzVar.setAllowTextEntitiesIntersection(true);
        asb.X(pzVar, brb.G6, wqbVar);
        asb.G(pzVar, brb.Xc, wqbVar);
        asb.D(pzVar, brb.H6, wqbVar);
        pzVar.setTextSize(1, 16.0f);
        pzVar.setMaxLines(Integer.MAX_VALUE);
        pzVar.setBackground(null);
        pzVar.setImeOptions(pzVar.getImeOptions() | 268435456);
        pzVar.setInputType(pzVar.getInputType() | 16384);
        pzVar.setPadding(hm.L(4.0f), hm.L(10.0f), hm.L(4.0f), hm.L(11.0f));
        if (onClickListener != null) {
            if (i == 1) {
                i6 = 92;
            } else {
                i6 = 58;
            }
            boolean z = nd6.a0;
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
            addView(pzVar, dve.d(-1, -2.0f, i13, f3, 0.0f, f4, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(2131231854);
            int i14 = brb.m6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            asb.s(imageView, i14, wqbVar, mode);
            if (nd6.a0) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            addView(imageView, dve.d(48, 48.0f, i8 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i15 = brb.Mi;
            hg0 f0 = brb.f0(brb.v0(i15, wqbVar), 1, -1);
            wrb M = asb.M(i15);
            imageView2.setBackground(f0);
            asb.j(imageView2, f0, null, M, wqbVar);
            imageView2.setImageResource(2131232578);
            imageView2.setOnClickListener(onClickListener);
            asb.s(imageView2, i14, wqbVar, mode);
            imageView2.setContentDescription(nd6.M0(2131751531, null));
            boolean z2 = nd6.a0;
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
            addView(imageView2, dve.d(48, 50.0f, i16, f5, 0.0f, f6, 0.0f));
            yoa yoaVar = new yoa(context);
            this.n = yoaVar;
            yoaVar.setTextSize(13);
            yoa yoaVar2 = this.n;
            if (nd6.a0) {
                i10 = 3;
            } else {
                i10 = 5;
            }
            yoaVar2.setGravity(i10 | 48);
            View view = this.n;
            boolean z3 = nd6.a0;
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
            addView(view, dve.d(48, 24.0f, i17, f7, 43.0f, f8, 0.0f));
            vh2 vh2Var = new vh2(21, wqbVar, context);
            this.r = vh2Var;
            vh2Var.b(-1, i14, brb.k7);
            vh2Var.setContentDescription(nd6.M0(2131754791, null));
            vh2Var.setDrawUnchecked(true);
            vh2Var.a(true, false);
            vh2Var.setAlpha(0.0f);
            vh2Var.setDrawBackgroundAsArc(8);
            if (nd6.a0) {
                i12 = 5;
            } else {
                i12 = 3;
            }
            addView(vh2Var, dve.d(48, 48.0f, i12 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            vh2Var.setOnClickListener(new View.OnClickListener(this) {
                public final lk8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    lk8 lk8Var = this.b;
                    switch (b) {
                        case 0:
                            vh2 vh2Var2 = lk8Var.r;
                            if (vh2Var2.getTag() != null) {
                                lk8Var.i(lk8Var, !vh2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            lk8Var.k(lk8Var);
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
            boolean z4 = nd6.a0;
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
            addView(pzVar, dve.d(-1, -2.0f, i18, f, 0.0f, z4 ? 19.0f : i2, 0.0f));
        }
        if (i == 1) {
            h02 h02Var = new h02(context);
            this.E = h02Var;
            asb.s(h02Var, brb.m6, wqbVar, PorterDuff.Mode.SRC_IN);
            h02Var.j(f02.e, false);
            int L = hm.L(9.5f);
            h02Var.setPadding(L, L, L, L);
            h02Var.setVisibility(8);
            if (this.f == null) {
                i4 = 3;
            } else {
                i4 = 38;
            }
            boolean z5 = nd6.a0;
            if (z5) {
                f2 = i4;
                i5 = 3;
            } else {
                f2 = 0.0f;
                i5 = 5;
            }
            addView(h02Var, dve.d(48, 48.0f, i5, f2, 0.0f, z5 ? 0.0f : i4, 0.0f));
            int i19 = brb.Mi;
            hg0 f02 = brb.f0(brb.v0(i19, wqbVar), 1, -1);
            wrb M2 = asb.M(i19);
            h02Var.setBackground(f02);
            asb.j(h02Var, f02, null, M2, wqbVar);
            h02Var.setOnClickListener(new View.OnClickListener(this) {
                public final lk8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    lk8 lk8Var = this.b;
                    switch (b) {
                        case 0:
                            vh2 vh2Var2 = lk8Var.r;
                            if (vh2Var2.getTag() != null) {
                                lk8Var.i(lk8Var, !vh2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            lk8Var.k(lk8Var);
                            return;
                    }
                }
            });
            h02Var.setContentDescription(nd6.M0(2131751129, null));
        }
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        h02 h02Var;
        int i2;
        if (i == 0) {
            vh2 vh2Var = this.r;
            if (vh2Var != null) {
                CheckBoxBase checkBoxBase = vh2Var.getCheckBoxBase();
                float f3 = this.a.e;
                if (checkBoxBase.w != f3) {
                    checkBoxBase.w = f3;
                    checkBoxBase.b();
                }
                vh2Var.invalidate();
            }
        } else if (i == 1 && (h02Var = this.E) != null) {
            float f4 = this.b.e;
            float f5 = 0.85f * f4;
            h02Var.setScaleX(f5);
            h02Var.setScaleY(f5);
            h02Var.setAlpha(f4);
            if (f4 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            h02Var.setVisibility(i2);
            yoa yoaVar = this.n;
            if (yoaVar != null && this.f == null && yoaVar.getVisibility() == 0) {
                kj8 kj8Var = this.e;
                yoa yoaVar2 = this.n;
                if (kj8Var != null) {
                    yoaVar2.setTranslationY(hm.L(36.0f));
                } else {
                    yoaVar2.setTranslationY(hm.L(26.0f) * f4);
                }
            }
        }
    }

    @Override
    public final boolean a() {
        return false;
    }

    public final kj8 b() {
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
        kj8 kj8Var = new kj8(getContext(), 38);
        this.e = kj8Var;
        kj8Var.setFocusable(false);
        kj8 kj8Var2 = this.e;
        int i5 = brb.Mi;
        wqb wqbVar = this.c;
        asb.R(kj8Var2, brb.f0(brb.v0(i5, wqbVar), 1, -1), null, asb.M(i5), wqbVar);
        s1f.a(this.e);
        kj8 kj8Var3 = this.e;
        boolean z = nd6.a0;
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
        addView(kj8Var3, dve.d(48, 50.0f, i7, f, 0.0f, f2, 0.0f));
        h02 h02Var = this.E;
        if (h02Var != null) {
            boolean z2 = nd6.a0;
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
            h02Var.setLayoutParams(dve.d(48, 48.0f, i8, f4, 1.0f, f5, 0.0f));
        }
        pz pzVar = this.d;
        if (pzVar != null) {
            if (nd6.a0) {
                i2 = ((ViewGroup.MarginLayoutParams) pzVar.getLayoutParams()).rightMargin;
            } else {
                i2 = ((ViewGroup.MarginLayoutParams) pzVar.getLayoutParams()).leftMargin;
            }
            float f6 = i2 / hm.p;
            if (h02Var != null) {
                i3 = 70;
            } else {
                i3 = 19;
            }
            int i9 = i3 + 24;
            boolean z3 = nd6.a0;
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
            pzVar.setLayoutParams(dve.d(-1, -2.0f, i10, f3, 0.0f, f6, 0.0f));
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
        yoa yoaVar = new yoa(getContext());
        this.n = yoaVar;
        yoaVar.setTextSize(13);
        yoa yoaVar2 = this.n;
        int i2 = 5;
        if (nd6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        yoaVar2.setGravity(i | 48);
        yoa yoaVar3 = this.n;
        boolean z = nd6.a0;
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
        addView(yoaVar3, dve.d(48, 24.0f, i3, f, 17.0f, f2, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(lk8 lk8Var) {
        return false;
    }

    public vh2 getCheckBox() {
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

    public h02 getEmojiButton() {
        return this.E;
    }

    @Override
    public CharSequence getFieldText() {
        pz pzVar = this.d;
        if (pzVar.length() > 0) {
            return pzVar.getText();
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

    public yoa getTextView2() {
        return this.n;
    }

    public void i(lk8 lk8Var, boolean z) {
        this.r.a(z, true);
    }

    public boolean m(ArrayList arrayList) {
        return false;
    }

    public final void n(boolean z, boolean z2) {
        boolean z3;
        float f;
        float f2;
        vh2 vh2Var = this.r;
        if (vh2Var.getTag() != null) {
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
        vh2Var.setTag(num);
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
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(vh2Var, property, fArr);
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
        vh2Var.setAlpha(f);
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
        pz pzVar = this.d;
        pzVar.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            pzVar.setSelection(pzVar.length());
        }
        pzVar.setHint(str);
        this.w = z;
        setWillNotDraw(!z);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        vh2 vh2Var = this.r;
        if (vh2Var != null) {
            n(p(), false);
            vh2Var.a(g(this), false);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float L;
        int i;
        if (this.w && f()) {
            boolean z = nd6.a0;
            float f2 = 20.0f;
            ImageView imageView = this.h;
            if (z) {
                L = 0.0f;
            } else {
                if (imageView != null) {
                    f = 58.0f;
                } else {
                    f = 20.0f;
                }
                L = hm.L(f);
            }
            float f3 = L;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (nd6.a0) {
                if (imageView != null) {
                    f2 = 58.0f;
                }
                i = hm.L(f2);
            } else {
                i = 0;
            }
            canvas.drawLine(f3, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, brb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        h02 h02Var;
        ImageView imageView;
        pz pzVar;
        int i3;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int i4 = 0;
        while (true) {
            int childCount = getChildCount();
            h02Var = this.E;
            imageView = this.f;
            pzVar = this.d;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt != pzVar) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), 1073741824));
                } else if (childAt == h02Var) {
                    h02Var.measure(View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), 1073741824));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), 1073741824));
                    } else {
                        yoa yoaVar = this.n;
                        if (childAt == yoaVar) {
                            yoaVar.measure(View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(24.0f), 1073741824));
                        } else {
                            vh2 vh2Var = this.r;
                            if (childAt == vh2Var) {
                                vh2Var.measure(View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), 1073741824));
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
        } else if (h02Var != null) {
            i3 = 144;
        } else {
            i3 = 122;
        }
        pzVar.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - hm.L(i3), 1073741824), 0);
        int measuredHeight = pzVar.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(hm.L(50.0f), pzVar.getMeasuredHeight()) + (this.w ? 1 : 0));
        yoa yoaVar2 = this.n;
        if (yoaVar2 != null && !this.y) {
            if (measuredHeight >= hm.L(52.0f)) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            yoaVar2.setAlpha(f);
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
        wqb wqbVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            asb.s(imageView, i, wqbVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            asb.s(imageView2, i, wqbVar, PorterDuff.Mode.MULTIPLY);
        }
        h02 h02Var = this.E;
        if (h02Var != null) {
            asb.s(h02Var, i, wqbVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        yoa yoaVar = this.n;
        if (yoaVar == null) {
            return;
        }
        yoaVar.l(str, false);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.F = Integer.valueOf(i);
    }

    public void j(boolean z) {
    }

    public void k(lk8 lk8Var) {
    }

    public void l(pz pzVar) {
    }

    @Override
    public final void X(float f, int i) {
    }

    public void h(pz pzVar, ActionMode actionMode) {
    }
}
