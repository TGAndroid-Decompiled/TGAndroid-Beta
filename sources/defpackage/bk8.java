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
public class bk8 extends FrameLayout implements ohb, b94 {
    public final lz1 E;
    public Integer F;
    public final fm0 a;
    public final fm0 b;
    public final kqb c;
    public final py d;
    public aj8 e;
    public final ImageView f;
    public final ImageView h;
    public qoa n;
    public final xg2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public bk8(Context context, int i, View.OnClickListener onClickListener, kqb kqbVar) {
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
        this.a = new fm0(0, this, t43Var, 380L, false);
        this.b = new fm0(1, this, t43Var, 380L, false);
        this.c = kqbVar;
        py pyVar = new py(this, context, kqbVar, (byte) 2);
        this.d = pyVar;
        pyVar.setAllowTextEntitiesIntersection(true);
        nrb.X(pyVar, pqb.G6, kqbVar);
        nrb.G(pyVar, pqb.Xc, kqbVar);
        nrb.D(pyVar, pqb.H6, kqbVar);
        pyVar.setTextSize(1, 16.0f);
        pyVar.setMaxLines(Integer.MAX_VALUE);
        pyVar.setBackground(null);
        pyVar.setImeOptions(pyVar.getImeOptions() | 268435456);
        pyVar.setInputType(pyVar.getInputType() | 16384);
        pyVar.setPadding(gl.M(4.0f), gl.M(10.0f), gl.M(4.0f), gl.M(11.0f));
        if (onClickListener != null) {
            if (i == 1) {
                i6 = 92;
            } else {
                i6 = 58;
            }
            boolean z = sc6.a0;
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
            addView(pyVar, que.d(-1, -2.0f, i13, f3, 0.0f, f4, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(2131231856);
            int i14 = pqb.m6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            nrb.s(imageView, i14, kqbVar, mode);
            if (sc6.a0) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            addView(imageView, que.d(48, 48.0f, i8 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i15 = pqb.Mi;
            hf0 f0 = pqb.f0(pqb.v0(i15, kqbVar), 1, -1);
            jrb M = nrb.M(i15);
            imageView2.setBackground(f0);
            nrb.j(imageView2, f0, null, M, kqbVar);
            imageView2.setImageResource(2131232580);
            imageView2.setOnClickListener(onClickListener);
            nrb.s(imageView2, i14, kqbVar, mode);
            imageView2.setContentDescription(sc6.M0(2131751555, null));
            boolean z2 = sc6.a0;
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
            addView(imageView2, que.d(48, 50.0f, i16, f5, 0.0f, f6, 0.0f));
            qoa qoaVar = new qoa(context);
            this.n = qoaVar;
            qoaVar.setTextSize(13);
            qoa qoaVar2 = this.n;
            if (sc6.a0) {
                i10 = 3;
            } else {
                i10 = 5;
            }
            qoaVar2.setGravity(i10 | 48);
            View view = this.n;
            boolean z3 = sc6.a0;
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
            addView(view, que.d(48, 24.0f, i17, f7, 43.0f, f8, 0.0f));
            xg2 xg2Var = new xg2(21, kqbVar, context);
            this.r = xg2Var;
            xg2Var.b(-1, i14, pqb.k7);
            xg2Var.setContentDescription(sc6.M0(2131754791, null));
            xg2Var.setDrawUnchecked(true);
            xg2Var.a(true, false);
            xg2Var.setAlpha(0.0f);
            xg2Var.setDrawBackgroundAsArc(8);
            if (sc6.a0) {
                i12 = 5;
            } else {
                i12 = 3;
            }
            addView(xg2Var, que.d(48, 48.0f, i12 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            xg2Var.setOnClickListener(new View.OnClickListener(this) {
                public final bk8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    bk8 bk8Var = this.b;
                    switch (b) {
                        case 0:
                            xg2 xg2Var2 = bk8Var.r;
                            if (xg2Var2.getTag() != null) {
                                bk8Var.i(bk8Var, !xg2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            bk8Var.k(bk8Var);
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
            boolean z4 = sc6.a0;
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
            addView(pyVar, que.d(-1, -2.0f, i18, f, 0.0f, z4 ? 19.0f : i2, 0.0f));
        }
        if (i == 1) {
            lz1 lz1Var = new lz1(context);
            this.E = lz1Var;
            nrb.s(lz1Var, pqb.m6, kqbVar, PorterDuff.Mode.SRC_IN);
            lz1Var.j(jz1.e, false);
            int M2 = gl.M(9.5f);
            lz1Var.setPadding(M2, M2, M2, M2);
            lz1Var.setVisibility(8);
            if (this.f == null) {
                i4 = 3;
            } else {
                i4 = 38;
            }
            boolean z5 = sc6.a0;
            if (z5) {
                f2 = i4;
                i5 = 3;
            } else {
                f2 = 0.0f;
                i5 = 5;
            }
            addView(lz1Var, que.d(48, 48.0f, i5, f2, 0.0f, z5 ? 0.0f : i4, 0.0f));
            int i19 = pqb.Mi;
            hf0 f02 = pqb.f0(pqb.v0(i19, kqbVar), 1, -1);
            jrb M3 = nrb.M(i19);
            lz1Var.setBackground(f02);
            nrb.j(lz1Var, f02, null, M3, kqbVar);
            lz1Var.setOnClickListener(new View.OnClickListener(this) {
                public final bk8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    bk8 bk8Var = this.b;
                    switch (b) {
                        case 0:
                            xg2 xg2Var2 = bk8Var.r;
                            if (xg2Var2.getTag() != null) {
                                bk8Var.i(bk8Var, !xg2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            bk8Var.k(bk8Var);
                            return;
                    }
                }
            });
            lz1Var.setContentDescription(sc6.M0(2131751153, null));
        }
    }

    @Override
    public final boolean a() {
        return false;
    }

    public final aj8 b() {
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
        aj8 aj8Var = new aj8(getContext(), 38);
        this.e = aj8Var;
        aj8Var.setFocusable(false);
        aj8 aj8Var2 = this.e;
        int i5 = pqb.Mi;
        kqb kqbVar = this.c;
        nrb.R(aj8Var2, pqb.f0(pqb.v0(i5, kqbVar), 1, -1), null, nrb.M(i5), kqbVar);
        g1f.a(this.e);
        aj8 aj8Var3 = this.e;
        boolean z = sc6.a0;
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
        addView(aj8Var3, que.d(48, 50.0f, i7, f, 0.0f, f2, 0.0f));
        lz1 lz1Var = this.E;
        if (lz1Var != null) {
            boolean z2 = sc6.a0;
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
            lz1Var.setLayoutParams(que.d(48, 48.0f, i8, f4, 1.0f, f5, 0.0f));
        }
        py pyVar = this.d;
        if (pyVar != null) {
            if (sc6.a0) {
                i2 = ((ViewGroup.MarginLayoutParams) pyVar.getLayoutParams()).rightMargin;
            } else {
                i2 = ((ViewGroup.MarginLayoutParams) pyVar.getLayoutParams()).leftMargin;
            }
            float f6 = i2 / gl.p;
            if (lz1Var != null) {
                i3 = 70;
            } else {
                i3 = 19;
            }
            int i9 = i3 + 24;
            boolean z3 = sc6.a0;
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
            pyVar.setLayoutParams(que.d(-1, -2.0f, i10, f3, 0.0f, f6, 0.0f));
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
        qoa qoaVar = new qoa(getContext());
        this.n = qoaVar;
        qoaVar.setTextSize(13);
        qoa qoaVar2 = this.n;
        int i2 = 5;
        if (sc6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        qoaVar2.setGravity(i | 48);
        qoa qoaVar3 = this.n;
        boolean z = sc6.a0;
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
        addView(qoaVar3, que.d(48, 24.0f, i3, f, 17.0f, f2, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(bk8 bk8Var) {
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

    public lz1 getEmojiButton() {
        return this.E;
    }

    @Override
    public CharSequence getFieldText() {
        py pyVar = this.d;
        if (pyVar.length() > 0) {
            return pyVar.getText();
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

    public qoa getTextView2() {
        return this.n;
    }

    public void i(bk8 bk8Var, boolean z) {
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
        py pyVar = this.d;
        pyVar.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            pyVar.setSelection(pyVar.length());
        }
        pyVar.setHint(str);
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
            boolean z = sc6.a0;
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
                M = gl.M(f);
            }
            float f3 = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (sc6.a0) {
                if (imageView != null) {
                    f2 = 58.0f;
                }
                i = gl.M(f2);
            } else {
                i = 0;
            }
            canvas.drawLine(f3, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, pqb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        lz1 lz1Var;
        ImageView imageView;
        py pyVar;
        int i3;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int i4 = 0;
        while (true) {
            int childCount = getChildCount();
            lz1Var = this.E;
            imageView = this.f;
            pyVar = this.d;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt != pyVar) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824));
                } else if (childAt == lz1Var) {
                    lz1Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824));
                    } else {
                        qoa qoaVar = this.n;
                        if (childAt == qoaVar) {
                            qoaVar.measure(View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(24.0f), 1073741824));
                        } else {
                            xg2 xg2Var = this.r;
                            if (childAt == xg2Var) {
                                xg2Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824));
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
        } else if (lz1Var != null) {
            i3 = 144;
        } else {
            i3 = 122;
        }
        pyVar.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - gl.M(i3), 1073741824), 0);
        int measuredHeight = pyVar.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(gl.M(50.0f), pyVar.getMeasuredHeight()) + (this.w ? 1 : 0));
        qoa qoaVar2 = this.n;
        if (qoaVar2 != null && !this.y) {
            if (measuredHeight >= gl.M(52.0f)) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            qoaVar2.setAlpha(f);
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
        kqb kqbVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            nrb.s(imageView, i, kqbVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            nrb.s(imageView2, i, kqbVar, PorterDuff.Mode.MULTIPLY);
        }
        lz1 lz1Var = this.E;
        if (lz1Var != null) {
            nrb.s(lz1Var, i, kqbVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        qoa qoaVar = this.n;
        if (qoaVar == null) {
            return;
        }
        qoaVar.l(str, false);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.F = Integer.valueOf(i);
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        lz1 lz1Var;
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
        } else if (i == 1 && (lz1Var = this.E) != null) {
            float f4 = this.b.e;
            float f5 = 0.85f * f4;
            lz1Var.setScaleX(f5);
            lz1Var.setScaleY(f5);
            lz1Var.setAlpha(f4);
            if (f4 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            lz1Var.setVisibility(i2);
            qoa qoaVar = this.n;
            if (qoaVar != null && this.f == null && qoaVar.getVisibility() == 0) {
                aj8 aj8Var = this.e;
                qoa qoaVar2 = this.n;
                if (aj8Var != null) {
                    qoaVar2.setTranslationY(gl.M(36.0f));
                } else {
                    qoaVar2.setTranslationY(gl.M(26.0f) * f4);
                }
            }
        }
    }

    public void j(boolean z) {
    }

    public void k(bk8 bk8Var) {
    }

    public void l(py pyVar) {
    }

    public void h(py pyVar, ActionMode actionMode) {
    }

    @Override
    public final void v0(float f, int i) {
    }
}
