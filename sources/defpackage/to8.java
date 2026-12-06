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
public class to8 extends FrameLayout implements pmb, wa4 {
    public final o02 E;
    public Integer F;
    public final in0 a;
    public final in0 b;
    public final nvb c;
    public final uz d;
    public sn8 e;
    public final ImageView f;
    public final ImageView h;
    public tta n;
    public final ii2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public to8(Context context, int i, View.OnClickListener onClickListener, nvb nvbVar) {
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
        n63 n63Var = n63.h;
        this.a = new in0(0, this, n63Var, 380L, false);
        this.b = new in0(1, this, n63Var, 380L, false);
        this.c = nvbVar;
        uz uzVar = new uz(this, context, nvbVar, (byte) 2);
        this.d = uzVar;
        uzVar.setAllowTextEntitiesIntersection(true);
        qwb.X(uzVar, svb.G6, nvbVar);
        qwb.G(uzVar, svb.Xc, nvbVar);
        qwb.D(uzVar, svb.H6, nvbVar);
        uzVar.setTextSize(1, 16.0f);
        uzVar.setMaxLines(Integer.MAX_VALUE);
        uzVar.setBackground(null);
        uzVar.setImeOptions(uzVar.getImeOptions() | 268435456);
        uzVar.setInputType(uzVar.getInputType() | 16384);
        uzVar.setPadding(ul.M(4.0f), ul.M(10.0f), ul.M(4.0f), ul.M(11.0f));
        if (onClickListener != null) {
            if (i == 1) {
                i6 = 92;
            } else {
                i6 = 58;
            }
            boolean z = fg6.a0;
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
            addView(uzVar, n0f.d(-1, -2.0f, i13, f3, 0.0f, f4, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(2131231856);
            int i14 = svb.m6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            qwb.s(imageView, i14, nvbVar, mode);
            if (fg6.a0) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            addView(imageView, n0f.d(48, 48.0f, i8 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i15 = svb.Ki;
            kg0 f0 = svb.f0(svb.w0(i15, nvbVar), 1, -1);
            mwb M = qwb.M(i15);
            imageView2.setBackground(f0);
            qwb.j(imageView2, f0, null, M, nvbVar);
            imageView2.setImageResource(2131232585);
            imageView2.setOnClickListener(onClickListener);
            qwb.s(imageView2, i14, nvbVar, mode);
            imageView2.setContentDescription(fg6.M0(2131751556, null));
            boolean z2 = fg6.a0;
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
            addView(imageView2, n0f.d(48, 50.0f, i16, f5, 0.0f, f6, 0.0f));
            tta ttaVar = new tta(context);
            this.n = ttaVar;
            ttaVar.setTextSize(13);
            tta ttaVar2 = this.n;
            if (fg6.a0) {
                i10 = 3;
            } else {
                i10 = 5;
            }
            ttaVar2.setGravity(i10 | 48);
            View view = this.n;
            boolean z3 = fg6.a0;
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
            addView(view, n0f.d(48, 24.0f, i17, f7, 43.0f, f8, 0.0f));
            ii2 ii2Var = new ii2(21, nvbVar, context);
            this.r = ii2Var;
            ii2Var.b(-1, i14, svb.k7);
            ii2Var.setContentDescription(fg6.M0(2131754791, null));
            ii2Var.setDrawUnchecked(true);
            ii2Var.a(true, false);
            ii2Var.setAlpha(0.0f);
            ii2Var.setDrawBackgroundAsArc(8);
            if (fg6.a0) {
                i12 = 5;
            } else {
                i12 = 3;
            }
            addView(ii2Var, n0f.d(48, 48.0f, i12 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ii2Var.setOnClickListener(new View.OnClickListener(this) {
                public final to8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    to8 to8Var = this.b;
                    switch (b) {
                        case 0:
                            ii2 ii2Var2 = to8Var.r;
                            if (ii2Var2.getTag() != null) {
                                to8Var.i(to8Var, !ii2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            to8Var.k(to8Var);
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
            boolean z4 = fg6.a0;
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
            addView(uzVar, n0f.d(-1, -2.0f, i18, f, 0.0f, z4 ? 19.0f : i2, 0.0f));
        }
        if (i == 1) {
            o02 o02Var = new o02(context);
            this.E = o02Var;
            qwb.s(o02Var, svb.m6, nvbVar, PorterDuff.Mode.SRC_IN);
            o02Var.j(m02.e, false);
            int M2 = ul.M(9.5f);
            o02Var.setPadding(M2, M2, M2, M2);
            o02Var.setVisibility(8);
            if (this.f == null) {
                i4 = 3;
            } else {
                i4 = 38;
            }
            boolean z5 = fg6.a0;
            if (z5) {
                f2 = i4;
                i5 = 3;
            } else {
                f2 = 0.0f;
                i5 = 5;
            }
            addView(o02Var, n0f.d(48, 48.0f, i5, f2, 0.0f, z5 ? 0.0f : i4, 0.0f));
            int i19 = svb.Ki;
            kg0 f02 = svb.f0(svb.w0(i19, nvbVar), 1, -1);
            mwb M3 = qwb.M(i19);
            o02Var.setBackground(f02);
            qwb.j(o02Var, f02, null, M3, nvbVar);
            o02Var.setOnClickListener(new View.OnClickListener(this) {
                public final to8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    to8 to8Var = this.b;
                    switch (b) {
                        case 0:
                            ii2 ii2Var2 = to8Var.r;
                            if (ii2Var2.getTag() != null) {
                                to8Var.i(to8Var, !ii2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            to8Var.k(to8Var);
                            return;
                    }
                }
            });
            o02Var.setContentDescription(fg6.M0(2131751154, null));
        }
    }

    @Override
    public final boolean a() {
        return false;
    }

    public final sn8 b() {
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
        sn8 sn8Var = new sn8(getContext(), 38);
        this.e = sn8Var;
        sn8Var.setFocusable(false);
        sn8 sn8Var2 = this.e;
        int i5 = svb.Ki;
        nvb nvbVar = this.c;
        qwb.R(sn8Var2, svb.f0(svb.w0(i5, nvbVar), 1, -1), null, qwb.M(i5), nvbVar);
        b7f.a(this.e);
        sn8 sn8Var3 = this.e;
        boolean z = fg6.a0;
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
        addView(sn8Var3, n0f.d(48, 50.0f, i7, f, 0.0f, f2, 0.0f));
        o02 o02Var = this.E;
        if (o02Var != null) {
            boolean z2 = fg6.a0;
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
            o02Var.setLayoutParams(n0f.d(48, 48.0f, i8, f4, 1.0f, f5, 0.0f));
        }
        uz uzVar = this.d;
        if (uzVar != null) {
            if (fg6.a0) {
                i2 = ((ViewGroup.MarginLayoutParams) uzVar.getLayoutParams()).rightMargin;
            } else {
                i2 = ((ViewGroup.MarginLayoutParams) uzVar.getLayoutParams()).leftMargin;
            }
            float f6 = i2 / ul.p;
            if (o02Var != null) {
                i3 = 70;
            } else {
                i3 = 19;
            }
            int i9 = i3 + 24;
            boolean z3 = fg6.a0;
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
            uzVar.setLayoutParams(n0f.d(-1, -2.0f, i10, f3, 0.0f, f6, 0.0f));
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
        tta ttaVar = new tta(getContext());
        this.n = ttaVar;
        ttaVar.setTextSize(13);
        tta ttaVar2 = this.n;
        int i2 = 5;
        if (fg6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        ttaVar2.setGravity(i | 48);
        tta ttaVar3 = this.n;
        boolean z = fg6.a0;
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
        addView(ttaVar3, n0f.d(48, 24.0f, i3, f, 17.0f, f2, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(to8 to8Var) {
        return false;
    }

    public ii2 getCheckBox() {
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

    public o02 getEmojiButton() {
        return this.E;
    }

    @Override
    public CharSequence getFieldText() {
        uz uzVar = this.d;
        if (uzVar.length() > 0) {
            return uzVar.getText();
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

    public tta getTextView2() {
        return this.n;
    }

    public void i(to8 to8Var, boolean z) {
        this.r.a(z, true);
    }

    public boolean m(ArrayList arrayList) {
        return false;
    }

    public final void n(boolean z, boolean z2) {
        boolean z3;
        float f;
        float f2;
        ii2 ii2Var = this.r;
        if (ii2Var.getTag() != null) {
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
        ii2Var.setTag(num);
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
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ii2Var, property, fArr);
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
        ii2Var.setAlpha(f);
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
        uz uzVar = this.d;
        uzVar.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            uzVar.setSelection(uzVar.length());
        }
        uzVar.setHint(str);
        this.w = z;
        setWillNotDraw(!z);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ii2 ii2Var = this.r;
        if (ii2Var != null) {
            n(p(), false);
            ii2Var.a(g(this), false);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float M;
        int i;
        if (this.w && f()) {
            boolean z = fg6.a0;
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
                M = ul.M(f);
            }
            float f3 = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (fg6.a0) {
                if (imageView != null) {
                    f2 = 58.0f;
                }
                i = ul.M(f2);
            } else {
                i = 0;
            }
            canvas.drawLine(f3, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, svb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        o02 o02Var;
        ImageView imageView;
        uz uzVar;
        int i3;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int i4 = 0;
        while (true) {
            int childCount = getChildCount();
            o02Var = this.E;
            imageView = this.f;
            uzVar = this.d;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt != uzVar) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), 1073741824));
                } else if (childAt == o02Var) {
                    o02Var.measure(View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), 1073741824));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), 1073741824));
                    } else {
                        tta ttaVar = this.n;
                        if (childAt == ttaVar) {
                            ttaVar.measure(View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(24.0f), 1073741824));
                        } else {
                            ii2 ii2Var = this.r;
                            if (childAt == ii2Var) {
                                ii2Var.measure(View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), 1073741824));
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
        } else if (o02Var != null) {
            i3 = 144;
        } else {
            i3 = 122;
        }
        uzVar.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - ul.M(i3), 1073741824), 0);
        int measuredHeight = uzVar.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(ul.M(50.0f), uzVar.getMeasuredHeight()) + (this.w ? 1 : 0));
        tta ttaVar2 = this.n;
        if (ttaVar2 != null && !this.y) {
            if (measuredHeight >= ul.M(52.0f)) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ttaVar2.setAlpha(f);
        }
    }

    public boolean p() {
        return false;
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        o02 o02Var;
        int i2;
        if (i == 0) {
            ii2 ii2Var = this.r;
            if (ii2Var != null) {
                CheckBoxBase checkBoxBase = ii2Var.getCheckBoxBase();
                float f3 = this.a.e;
                if (checkBoxBase.w != f3) {
                    checkBoxBase.w = f3;
                    checkBoxBase.b();
                }
                ii2Var.invalidate();
            }
        } else if (i == 1 && (o02Var = this.E) != null) {
            float f4 = this.b.e;
            float f5 = 0.85f * f4;
            o02Var.setScaleX(f5);
            o02Var.setScaleY(f5);
            o02Var.setAlpha(f4);
            if (f4 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            o02Var.setVisibility(i2);
            tta ttaVar = this.n;
            if (ttaVar != null && this.f == null && ttaVar.getVisibility() == 0) {
                sn8 sn8Var = this.e;
                tta ttaVar2 = this.n;
                if (sn8Var != null) {
                    ttaVar2.setTranslationY(ul.M(36.0f));
                } else {
                    ttaVar2.setTranslationY(ul.M(26.0f) * f4);
                }
            }
        }
    }

    public void setEmojiButtonVisibility(boolean z) {
        this.b.a(z, true);
    }

    @Override
    public void setFieldText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setIconsColor(int i) {
        nvb nvbVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            qwb.s(imageView, i, nvbVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            qwb.s(imageView2, i, nvbVar, PorterDuff.Mode.MULTIPLY);
        }
        o02 o02Var = this.E;
        if (o02Var != null) {
            qwb.s(o02Var, i, nvbVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        tta ttaVar = this.n;
        if (ttaVar == null) {
            return;
        }
        ttaVar.k(str);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.F = Integer.valueOf(i);
    }

    public void j(boolean z) {
    }

    public void k(to8 to8Var) {
    }

    public void l(uz uzVar) {
    }

    @Override
    public final void J(float f, int i) {
    }

    public void h(uz uzVar, ActionMode actionMode) {
    }
}
