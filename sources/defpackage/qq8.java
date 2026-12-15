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
public class qq8 extends FrameLayout implements sob, nb4 {
    public final p02 E;
    public Integer F;
    public final on0 a;
    public final on0 b;
    public final rxb c;
    public final a00 d;
    public pp8 e;
    public final ImageView f;
    public final ImageView h;
    public sva n;
    public final yi2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public qq8(Context context, int i, View.OnClickListener onClickListener, rxb rxbVar) {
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
        f73 f73Var = f73.h;
        this.a = new on0(0, this, f73Var, 380L, false);
        this.b = new on0(1, this, f73Var, 380L, false);
        this.c = rxbVar;
        a00 a00Var = new a00(this, context, rxbVar, (byte) 2);
        this.d = a00Var;
        a00Var.setAllowTextEntitiesIntersection(true);
        xyb.X(a00Var, vxb.A6, rxbVar);
        xyb.G(a00Var, vxb.Rc, rxbVar);
        xyb.D(a00Var, vxb.B6, rxbVar);
        a00Var.setTextSize(1, 16.0f);
        a00Var.setMaxLines(Integer.MAX_VALUE);
        a00Var.setBackground(null);
        a00Var.setImeOptions(a00Var.getImeOptions() | 268435456);
        a00Var.setInputType(a00Var.getInputType() | 16384);
        a00Var.setPadding(bm.M(4.0f), bm.M(10.0f), bm.M(4.0f), bm.M(11.0f));
        if (onClickListener != null) {
            if (i == 1) {
                i6 = 92;
            } else {
                i6 = 58;
            }
            boolean z = fi6.a0;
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
            addView(a00Var, x2f.d(-1, -2.0f, i13, f3, 0.0f, f4, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(2131231857);
            int i14 = vxb.g6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            xyb.s(imageView, i14, rxbVar, mode);
            if (fi6.a0) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            addView(imageView, x2f.d(48, 48.0f, i8 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i15 = vxb.Ei;
            tv9 c0 = vxb.c0(vxb.u0(i15, rxbVar), 1, -1);
            tyb M = xyb.M(i15);
            imageView2.setBackground(c0);
            xyb.j(imageView2, c0, null, M, rxbVar);
            imageView2.setImageResource(2131232587);
            imageView2.setOnClickListener(onClickListener);
            xyb.s(imageView2, i14, rxbVar, mode);
            imageView2.setContentDescription(fi6.M0(2131751557, null));
            boolean z2 = fi6.a0;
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
            addView(imageView2, x2f.d(48, 50.0f, i16, f5, 0.0f, f6, 0.0f));
            sva svaVar = new sva(context);
            this.n = svaVar;
            svaVar.setTextSize(13);
            sva svaVar2 = this.n;
            if (fi6.a0) {
                i10 = 3;
            } else {
                i10 = 5;
            }
            svaVar2.setGravity(i10 | 48);
            View view = this.n;
            boolean z3 = fi6.a0;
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
            addView(view, x2f.d(48, 24.0f, i17, f7, 43.0f, f8, 0.0f));
            yi2 yi2Var = new yi2(21, rxbVar, context);
            this.r = yi2Var;
            yi2Var.b(-1, i14, vxb.e7);
            yi2Var.setContentDescription(fi6.M0(2131754791, null));
            yi2Var.setDrawUnchecked(true);
            yi2Var.a(true, false);
            yi2Var.setAlpha(0.0f);
            yi2Var.setDrawBackgroundAsArc(8);
            if (fi6.a0) {
                i12 = 5;
            } else {
                i12 = 3;
            }
            addView(yi2Var, x2f.d(48, 48.0f, i12 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            yi2Var.setOnClickListener(new View.OnClickListener(this) {
                public final qq8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    qq8 qq8Var = this.b;
                    switch (b) {
                        case 0:
                            yi2 yi2Var2 = qq8Var.r;
                            if (yi2Var2.getTag() != null) {
                                qq8Var.i(qq8Var, !yi2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            qq8Var.k(qq8Var);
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
            boolean z4 = fi6.a0;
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
            addView(a00Var, x2f.d(-1, -2.0f, i18, f, 0.0f, z4 ? 19.0f : i2, 0.0f));
        }
        if (i == 1) {
            p02 p02Var = new p02(context);
            this.E = p02Var;
            xyb.s(p02Var, vxb.g6, rxbVar, PorterDuff.Mode.SRC_IN);
            p02Var.j(n02.e, false);
            int M2 = bm.M(9.5f);
            p02Var.setPadding(M2, M2, M2, M2);
            p02Var.setVisibility(8);
            if (this.f == null) {
                i4 = 3;
            } else {
                i4 = 38;
            }
            boolean z5 = fi6.a0;
            if (z5) {
                f2 = i4;
                i5 = 3;
            } else {
                f2 = 0.0f;
                i5 = 5;
            }
            addView(p02Var, x2f.d(48, 48.0f, i5, f2, 0.0f, z5 ? 0.0f : i4, 0.0f));
            int i19 = vxb.Ei;
            tv9 c02 = vxb.c0(vxb.u0(i19, rxbVar), 1, -1);
            tyb M3 = xyb.M(i19);
            p02Var.setBackground(c02);
            xyb.j(p02Var, c02, null, M3, rxbVar);
            p02Var.setOnClickListener(new View.OnClickListener(this) {
                public final qq8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    qq8 qq8Var = this.b;
                    switch (b) {
                        case 0:
                            yi2 yi2Var2 = qq8Var.r;
                            if (yi2Var2.getTag() != null) {
                                qq8Var.i(qq8Var, !yi2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            qq8Var.k(qq8Var);
                            return;
                    }
                }
            });
            p02Var.setContentDescription(fi6.M0(2131751155, null));
        }
    }

    @Override
    public final boolean a() {
        return false;
    }

    public final pp8 b() {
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
        pp8 pp8Var = new pp8(getContext(), 38);
        this.e = pp8Var;
        pp8Var.setFocusable(false);
        pp8 pp8Var2 = this.e;
        int i5 = vxb.Ei;
        rxb rxbVar = this.c;
        xyb.R(pp8Var2, vxb.c0(vxb.u0(i5, rxbVar), 1, -1), null, xyb.M(i5), rxbVar);
        h9f.a(this.e);
        pp8 pp8Var3 = this.e;
        boolean z = fi6.a0;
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
        addView(pp8Var3, x2f.d(48, 50.0f, i7, f, 0.0f, f2, 0.0f));
        p02 p02Var = this.E;
        if (p02Var != null) {
            boolean z2 = fi6.a0;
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
            p02Var.setLayoutParams(x2f.d(48, 48.0f, i8, f4, 1.0f, f5, 0.0f));
        }
        a00 a00Var = this.d;
        if (a00Var != null) {
            if (fi6.a0) {
                i2 = ((ViewGroup.MarginLayoutParams) a00Var.getLayoutParams()).rightMargin;
            } else {
                i2 = ((ViewGroup.MarginLayoutParams) a00Var.getLayoutParams()).leftMargin;
            }
            float f6 = i2 / bm.p;
            if (p02Var != null) {
                i3 = 70;
            } else {
                i3 = 19;
            }
            int i9 = i3 + 24;
            boolean z3 = fi6.a0;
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
            a00Var.setLayoutParams(x2f.d(-1, -2.0f, i10, f3, 0.0f, f6, 0.0f));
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
        sva svaVar = new sva(getContext());
        this.n = svaVar;
        svaVar.setTextSize(13);
        sva svaVar2 = this.n;
        int i2 = 5;
        if (fi6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        svaVar2.setGravity(i | 48);
        sva svaVar3 = this.n;
        boolean z = fi6.a0;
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
        addView(svaVar3, x2f.d(48, 24.0f, i3, f, 17.0f, f2, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(qq8 qq8Var) {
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

    public p02 getEmojiButton() {
        return this.E;
    }

    @Override
    public CharSequence getFieldText() {
        a00 a00Var = this.d;
        if (a00Var.length() > 0) {
            return a00Var.getText();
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

    public sva getTextView2() {
        return this.n;
    }

    public void i(qq8 qq8Var, boolean z) {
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
        a00 a00Var = this.d;
        a00Var.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            a00Var.setSelection(a00Var.length());
        }
        a00Var.setHint(str);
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
            boolean z = fi6.a0;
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
            if (fi6.a0) {
                if (imageView != null) {
                    f2 = 58.0f;
                }
                i = bm.M(f2);
            } else {
                i = 0;
            }
            canvas.drawLine(f3, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, vxb.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        p02 p02Var;
        ImageView imageView;
        a00 a00Var;
        int i3;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int i4 = 0;
        while (true) {
            int childCount = getChildCount();
            p02Var = this.E;
            imageView = this.f;
            a00Var = this.d;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt != a00Var) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
                } else if (childAt == p02Var) {
                    p02Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
                    } else {
                        sva svaVar = this.n;
                        if (childAt == svaVar) {
                            svaVar.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), 1073741824));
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
        } else if (p02Var != null) {
            i3 = 144;
        } else {
            i3 = 122;
        }
        a00Var.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - bm.M(i3), 1073741824), 0);
        int measuredHeight = a00Var.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(bm.M(50.0f), a00Var.getMeasuredHeight()) + (this.w ? 1 : 0));
        sva svaVar2 = this.n;
        if (svaVar2 != null && !this.y) {
            if (measuredHeight >= bm.M(52.0f)) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            svaVar2.setAlpha(f);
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
        rxb rxbVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            xyb.s(imageView, i, rxbVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            xyb.s(imageView2, i, rxbVar, PorterDuff.Mode.MULTIPLY);
        }
        p02 p02Var = this.E;
        if (p02Var != null) {
            xyb.s(p02Var, i, rxbVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        sva svaVar = this.n;
        if (svaVar == null) {
            return;
        }
        svaVar.k(str);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.F = Integer.valueOf(i);
    }

    @Override
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        p02 p02Var;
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
        } else if (i == 1 && (p02Var = this.E) != null) {
            float f4 = this.b.e;
            float f5 = 0.85f * f4;
            p02Var.setScaleX(f5);
            p02Var.setScaleY(f5);
            p02Var.setAlpha(f4);
            if (f4 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            p02Var.setVisibility(i2);
            sva svaVar = this.n;
            if (svaVar != null && this.f == null && svaVar.getVisibility() == 0) {
                pp8 pp8Var = this.e;
                sva svaVar2 = this.n;
                if (pp8Var != null) {
                    svaVar2.setTranslationY(bm.M(36.0f));
                } else {
                    svaVar2.setTranslationY(bm.M(26.0f) * f4);
                }
            }
        }
    }

    public void j(boolean z) {
    }

    public void k(qq8 qq8Var) {
    }

    public void l(a00 a00Var) {
    }

    @Override
    public final void F(float f, int i) {
    }

    public void h(a00 a00Var, ActionMode actionMode) {
    }
}
