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
    public final k02 E;
    public Integer F;
    public final dn0 a;
    public final dn0 b;
    public final stb c;
    public final pz d;
    public em8 e;
    public final ImageView f;
    public final ImageView h;
    public ura n;
    public final ei2 r;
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
        k63 k63Var = k63.h;
        this.a = new dn0(0, this, k63Var, 380L, false);
        this.b = new dn0(1, this, k63Var, 380L, false);
        this.c = stbVar;
        pz pzVar = new pz(this, context, stbVar, (byte) 2);
        this.d = pzVar;
        pzVar.setAllowTextEntitiesIntersection(true);
        uub.X(pzVar, wtb.G6, stbVar);
        uub.G(pzVar, wtb.Xc, stbVar);
        uub.D(pzVar, wtb.H6, stbVar);
        pzVar.setTextSize(1, 16.0f);
        pzVar.setMaxLines(Integer.MAX_VALUE);
        pzVar.setBackground(null);
        pzVar.setImeOptions(pzVar.getImeOptions() | 268435456);
        pzVar.setInputType(pzVar.getInputType() | 16384);
        pzVar.setPadding(pl.M(4.0f), pl.M(10.0f), pl.M(4.0f), pl.M(11.0f));
        if (onClickListener != null) {
            if (i == 1) {
                i6 = 92;
            } else {
                i6 = 58;
            }
            boolean z = qf6.a0;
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
            addView(pzVar, sye.d(-1, -2.0f, i13, f3, 0.0f, f4, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(2131231856);
            int i14 = wtb.m6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            uub.s(imageView, i14, stbVar, mode);
            if (qf6.a0) {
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
            fg0 f0 = wtb.f0(wtb.v0(i15, stbVar), 1, -1);
            qub M = uub.M(i15);
            imageView2.setBackground(f0);
            uub.j(imageView2, f0, null, M, stbVar);
            imageView2.setImageResource(2131232581);
            imageView2.setOnClickListener(onClickListener);
            uub.s(imageView2, i14, stbVar, mode);
            imageView2.setContentDescription(qf6.M0(2131751555, null));
            boolean z2 = qf6.a0;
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
            ura uraVar = new ura(context);
            this.n = uraVar;
            uraVar.setTextSize(13);
            ura uraVar2 = this.n;
            if (qf6.a0) {
                i10 = 3;
            } else {
                i10 = 5;
            }
            uraVar2.setGravity(i10 | 48);
            View view = this.n;
            boolean z3 = qf6.a0;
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
            ei2 ei2Var = new ei2(21, stbVar, context);
            this.r = ei2Var;
            ei2Var.b(-1, i14, wtb.k7);
            ei2Var.setContentDescription(qf6.M0(2131754791, null));
            ei2Var.setDrawUnchecked(true);
            ei2Var.a(true, false);
            ei2Var.setAlpha(0.0f);
            ei2Var.setDrawBackgroundAsArc(8);
            if (qf6.a0) {
                i12 = 5;
            } else {
                i12 = 3;
            }
            addView(ei2Var, sye.d(48, 48.0f, i12 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ei2Var.setOnClickListener(new View.OnClickListener(this) {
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
                            ei2 ei2Var2 = fn8Var.r;
                            if (ei2Var2.getTag() != null) {
                                fn8Var.i(fn8Var, !ei2Var2.a.q);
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
            boolean z4 = qf6.a0;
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
            addView(pzVar, sye.d(-1, -2.0f, i18, f, 0.0f, z4 ? 19.0f : i2, 0.0f));
        }
        if (i == 1) {
            k02 k02Var = new k02(context);
            this.E = k02Var;
            uub.s(k02Var, wtb.m6, stbVar, PorterDuff.Mode.SRC_IN);
            k02Var.j(i02.e, false);
            int M2 = pl.M(9.5f);
            k02Var.setPadding(M2, M2, M2, M2);
            k02Var.setVisibility(8);
            if (this.f == null) {
                i4 = 3;
            } else {
                i4 = 38;
            }
            boolean z5 = qf6.a0;
            if (z5) {
                f2 = i4;
                i5 = 3;
            } else {
                f2 = 0.0f;
                i5 = 5;
            }
            addView(k02Var, sye.d(48, 48.0f, i5, f2, 0.0f, z5 ? 0.0f : i4, 0.0f));
            int i19 = wtb.Mi;
            fg0 f02 = wtb.f0(wtb.v0(i19, stbVar), 1, -1);
            qub M3 = uub.M(i19);
            k02Var.setBackground(f02);
            uub.j(k02Var, f02, null, M3, stbVar);
            k02Var.setOnClickListener(new View.OnClickListener(this) {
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
                            ei2 ei2Var2 = fn8Var.r;
                            if (ei2Var2.getTag() != null) {
                                fn8Var.i(fn8Var, !ei2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            fn8Var.k(fn8Var);
                            return;
                    }
                }
            });
            k02Var.setContentDescription(qf6.M0(2131751153, null));
        }
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        k02 k02Var;
        int i2;
        if (i == 0) {
            ei2 ei2Var = this.r;
            if (ei2Var != null) {
                CheckBoxBase checkBoxBase = ei2Var.getCheckBoxBase();
                float f3 = this.a.e;
                if (checkBoxBase.w != f3) {
                    checkBoxBase.w = f3;
                    checkBoxBase.b();
                }
                ei2Var.invalidate();
            }
        } else if (i == 1 && (k02Var = this.E) != null) {
            float f4 = this.b.e;
            float f5 = 0.85f * f4;
            k02Var.setScaleX(f5);
            k02Var.setScaleY(f5);
            k02Var.setAlpha(f4);
            if (f4 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            k02Var.setVisibility(i2);
            ura uraVar = this.n;
            if (uraVar != null && this.f == null && uraVar.getVisibility() == 0) {
                em8 em8Var = this.e;
                ura uraVar2 = this.n;
                if (em8Var != null) {
                    uraVar2.setTranslationY(pl.M(36.0f));
                } else {
                    uraVar2.setTranslationY(pl.M(26.0f) * f4);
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
        int i5 = wtb.Mi;
        stb stbVar = this.c;
        uub.R(em8Var2, wtb.f0(wtb.v0(i5, stbVar), 1, -1), null, uub.M(i5), stbVar);
        d5f.a(this.e);
        em8 em8Var3 = this.e;
        boolean z = qf6.a0;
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
        addView(em8Var3, sye.d(48, 50.0f, i7, f, 0.0f, f2, 0.0f));
        k02 k02Var = this.E;
        if (k02Var != null) {
            boolean z2 = qf6.a0;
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
            k02Var.setLayoutParams(sye.d(48, 48.0f, i8, f4, 1.0f, f5, 0.0f));
        }
        pz pzVar = this.d;
        if (pzVar != null) {
            if (qf6.a0) {
                i2 = ((ViewGroup.MarginLayoutParams) pzVar.getLayoutParams()).rightMargin;
            } else {
                i2 = ((ViewGroup.MarginLayoutParams) pzVar.getLayoutParams()).leftMargin;
            }
            float f6 = i2 / pl.p;
            if (k02Var != null) {
                i3 = 70;
            } else {
                i3 = 19;
            }
            int i9 = i3 + 24;
            boolean z3 = qf6.a0;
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
            pzVar.setLayoutParams(sye.d(-1, -2.0f, i10, f3, 0.0f, f6, 0.0f));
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
        if (qf6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        uraVar2.setGravity(i | 48);
        ura uraVar3 = this.n;
        boolean z = qf6.a0;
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
        addView(uraVar3, sye.d(48, 24.0f, i3, f, 17.0f, f2, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(fn8 fn8Var) {
        return false;
    }

    public ei2 getCheckBox() {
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

    public k02 getEmojiButton() {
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
        ei2 ei2Var = this.r;
        if (ei2Var.getTag() != null) {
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
        ei2Var.setTag(num);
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
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ei2Var, property, fArr);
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
        ei2Var.setAlpha(f);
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
        ei2 ei2Var = this.r;
        if (ei2Var != null) {
            n(p(), false);
            ei2Var.a(g(this), false);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float M;
        int i;
        if (this.w && f()) {
            boolean z = qf6.a0;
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
                M = pl.M(f);
            }
            float f3 = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (qf6.a0) {
                if (imageView != null) {
                    f2 = 58.0f;
                }
                i = pl.M(f2);
            } else {
                i = 0;
            }
            canvas.drawLine(f3, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, wtb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        k02 k02Var;
        ImageView imageView;
        pz pzVar;
        int i3;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int i4 = 0;
        while (true) {
            int childCount = getChildCount();
            k02Var = this.E;
            imageView = this.f;
            pzVar = this.d;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt != pzVar) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), 1073741824));
                } else if (childAt == k02Var) {
                    k02Var.measure(View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), 1073741824));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), 1073741824));
                    } else {
                        ura uraVar = this.n;
                        if (childAt == uraVar) {
                            uraVar.measure(View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(24.0f), 1073741824));
                        } else {
                            ei2 ei2Var = this.r;
                            if (childAt == ei2Var) {
                                ei2Var.measure(View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), 1073741824));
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
        } else if (k02Var != null) {
            i3 = 144;
        } else {
            i3 = 122;
        }
        pzVar.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - pl.M(i3), 1073741824), 0);
        int measuredHeight = pzVar.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(pl.M(50.0f), pzVar.getMeasuredHeight()) + (this.w ? 1 : 0));
        ura uraVar2 = this.n;
        if (uraVar2 != null && !this.y) {
            if (measuredHeight >= pl.M(52.0f)) {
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
            uub.s(imageView, i, stbVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            uub.s(imageView2, i, stbVar, PorterDuff.Mode.MULTIPLY);
        }
        k02 k02Var = this.E;
        if (k02Var != null) {
            uub.s(k02Var, i, stbVar, PorterDuff.Mode.SRC_IN);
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

    public void l(pz pzVar) {
    }

    @Override
    public final void G(float f, int i) {
    }

    public void h(pz pzVar, ActionMode actionMode) {
    }
}
