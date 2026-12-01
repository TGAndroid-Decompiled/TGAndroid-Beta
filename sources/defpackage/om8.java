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
public class om8 extends FrameLayout implements akb, z94 {
    public final wz1 E;
    public Integer F;
    public final qm0 a;
    public final qm0 b;
    public final ysb c;
    public final bz d;
    public nl8 e;
    public final ImageView f;
    public final ImageView h;
    public dra n;
    public final qh2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public om8(Context context, int i, View.OnClickListener onClickListener, ysb ysbVar) {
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
        q53 q53Var = q53.h;
        this.a = new qm0(0, this, q53Var, 380L, false);
        this.b = new qm0(1, this, q53Var, 380L, false);
        this.c = ysbVar;
        bz bzVar = new bz(this, context, ysbVar, (byte) 2);
        this.d = bzVar;
        bzVar.setAllowTextEntitiesIntersection(true);
        aub.X(bzVar, ctb.G6, ysbVar);
        aub.G(bzVar, ctb.Xc, ysbVar);
        aub.D(bzVar, ctb.H6, ysbVar);
        bzVar.setTextSize(1, 16.0f);
        bzVar.setMaxLines(Integer.MAX_VALUE);
        bzVar.setBackground(null);
        bzVar.setImeOptions(bzVar.getImeOptions() | 268435456);
        bzVar.setInputType(bzVar.getInputType() | 16384);
        bzVar.setPadding(gl.M(4.0f), gl.M(10.0f), gl.M(4.0f), gl.M(11.0f));
        if (onClickListener != null) {
            if (i == 1) {
                i6 = 92;
            } else {
                i6 = 58;
            }
            boolean z = ve6.a0;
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
            addView(bzVar, uxe.d(-1, -2.0f, i13, f3, 0.0f, f4, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(2131231856);
            int i14 = ctb.m6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            aub.s(imageView, i14, ysbVar, mode);
            if (ve6.a0) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            addView(imageView, uxe.d(48, 48.0f, i8 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i15 = ctb.Mi;
            rf0 f0 = ctb.f0(ctb.v0(i15, ysbVar), 1, -1);
            wtb M = aub.M(i15);
            imageView2.setBackground(f0);
            aub.j(imageView2, f0, null, M, ysbVar);
            imageView2.setImageResource(2131232580);
            imageView2.setOnClickListener(onClickListener);
            aub.s(imageView2, i14, ysbVar, mode);
            imageView2.setContentDescription(ve6.M0(2131751555, null));
            boolean z2 = ve6.a0;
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
            addView(imageView2, uxe.d(48, 50.0f, i16, f5, 0.0f, f6, 0.0f));
            dra draVar = new dra(context);
            this.n = draVar;
            draVar.setTextSize(13);
            dra draVar2 = this.n;
            if (ve6.a0) {
                i10 = 3;
            } else {
                i10 = 5;
            }
            draVar2.setGravity(i10 | 48);
            View view = this.n;
            boolean z3 = ve6.a0;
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
            addView(view, uxe.d(48, 24.0f, i17, f7, 43.0f, f8, 0.0f));
            qh2 qh2Var = new qh2(21, ysbVar, context);
            this.r = qh2Var;
            qh2Var.b(-1, i14, ctb.k7);
            qh2Var.setContentDescription(ve6.M0(2131754791, null));
            qh2Var.setDrawUnchecked(true);
            qh2Var.a(true, false);
            qh2Var.setAlpha(0.0f);
            qh2Var.setDrawBackgroundAsArc(8);
            if (ve6.a0) {
                i12 = 5;
            } else {
                i12 = 3;
            }
            addView(qh2Var, uxe.d(48, 48.0f, i12 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            qh2Var.setOnClickListener(new View.OnClickListener(this) {
                public final om8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    om8 om8Var = this.b;
                    switch (b) {
                        case 0:
                            qh2 qh2Var2 = om8Var.r;
                            if (qh2Var2.getTag() != null) {
                                om8Var.i(om8Var, !qh2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            om8Var.k(om8Var);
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
            boolean z4 = ve6.a0;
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
            addView(bzVar, uxe.d(-1, -2.0f, i18, f, 0.0f, z4 ? 19.0f : i2, 0.0f));
        }
        if (i == 1) {
            wz1 wz1Var = new wz1(context);
            this.E = wz1Var;
            aub.s(wz1Var, ctb.m6, ysbVar, PorterDuff.Mode.SRC_IN);
            wz1Var.j(uz1.e, false);
            int M2 = gl.M(9.5f);
            wz1Var.setPadding(M2, M2, M2, M2);
            wz1Var.setVisibility(8);
            if (this.f == null) {
                i4 = 3;
            } else {
                i4 = 38;
            }
            boolean z5 = ve6.a0;
            if (z5) {
                f2 = i4;
                i5 = 3;
            } else {
                f2 = 0.0f;
                i5 = 5;
            }
            addView(wz1Var, uxe.d(48, 48.0f, i5, f2, 0.0f, z5 ? 0.0f : i4, 0.0f));
            int i19 = ctb.Mi;
            rf0 f02 = ctb.f0(ctb.v0(i19, ysbVar), 1, -1);
            wtb M3 = aub.M(i19);
            wz1Var.setBackground(f02);
            aub.j(wz1Var, f02, null, M3, ysbVar);
            wz1Var.setOnClickListener(new View.OnClickListener(this) {
                public final om8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    om8 om8Var = this.b;
                    switch (b) {
                        case 0:
                            qh2 qh2Var2 = om8Var.r;
                            if (qh2Var2.getTag() != null) {
                                om8Var.i(om8Var, !qh2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            om8Var.k(om8Var);
                            return;
                    }
                }
            });
            wz1Var.setContentDescription(ve6.M0(2131751153, null));
        }
    }

    @Override
    public final boolean a() {
        return false;
    }

    public final nl8 b() {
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
        nl8 nl8Var = new nl8(getContext(), 38);
        this.e = nl8Var;
        nl8Var.setFocusable(false);
        nl8 nl8Var2 = this.e;
        int i5 = ctb.Mi;
        ysb ysbVar = this.c;
        aub.R(nl8Var2, ctb.f0(ctb.v0(i5, ysbVar), 1, -1), null, aub.M(i5), ysbVar);
        f4f.a(this.e);
        nl8 nl8Var3 = this.e;
        boolean z = ve6.a0;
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
        addView(nl8Var3, uxe.d(48, 50.0f, i7, f, 0.0f, f2, 0.0f));
        wz1 wz1Var = this.E;
        if (wz1Var != null) {
            boolean z2 = ve6.a0;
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
            wz1Var.setLayoutParams(uxe.d(48, 48.0f, i8, f4, 1.0f, f5, 0.0f));
        }
        bz bzVar = this.d;
        if (bzVar != null) {
            if (ve6.a0) {
                i2 = ((ViewGroup.MarginLayoutParams) bzVar.getLayoutParams()).rightMargin;
            } else {
                i2 = ((ViewGroup.MarginLayoutParams) bzVar.getLayoutParams()).leftMargin;
            }
            float f6 = i2 / gl.p;
            if (wz1Var != null) {
                i3 = 70;
            } else {
                i3 = 19;
            }
            int i9 = i3 + 24;
            boolean z3 = ve6.a0;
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
            bzVar.setLayoutParams(uxe.d(-1, -2.0f, i10, f3, 0.0f, f6, 0.0f));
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
        dra draVar = new dra(getContext());
        this.n = draVar;
        draVar.setTextSize(13);
        dra draVar2 = this.n;
        int i2 = 5;
        if (ve6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        draVar2.setGravity(i | 48);
        dra draVar3 = this.n;
        boolean z = ve6.a0;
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
        addView(draVar3, uxe.d(48, 24.0f, i3, f, 17.0f, f2, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(om8 om8Var) {
        return false;
    }

    public qh2 getCheckBox() {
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

    public wz1 getEmojiButton() {
        return this.E;
    }

    @Override
    public CharSequence getFieldText() {
        bz bzVar = this.d;
        if (bzVar.length() > 0) {
            return bzVar.getText();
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

    public dra getTextView2() {
        return this.n;
    }

    public void i(om8 om8Var, boolean z) {
        this.r.a(z, true);
    }

    public boolean m(ArrayList arrayList) {
        return false;
    }

    public final void n(boolean z, boolean z2) {
        boolean z3;
        float f;
        float f2;
        qh2 qh2Var = this.r;
        if (qh2Var.getTag() != null) {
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
        qh2Var.setTag(num);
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
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(qh2Var, property, fArr);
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
        qh2Var.setAlpha(f);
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
        bz bzVar = this.d;
        bzVar.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            bzVar.setSelection(bzVar.length());
        }
        bzVar.setHint(str);
        this.w = z;
        setWillNotDraw(!z);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        qh2 qh2Var = this.r;
        if (qh2Var != null) {
            n(p(), false);
            qh2Var.a(g(this), false);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float M;
        int i;
        if (this.w && f()) {
            boolean z = ve6.a0;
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
            if (ve6.a0) {
                if (imageView != null) {
                    f2 = 58.0f;
                }
                i = gl.M(f2);
            } else {
                i = 0;
            }
            canvas.drawLine(f3, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, ctb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        wz1 wz1Var;
        ImageView imageView;
        bz bzVar;
        int i3;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int i4 = 0;
        while (true) {
            int childCount = getChildCount();
            wz1Var = this.E;
            imageView = this.f;
            bzVar = this.d;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt != bzVar) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824));
                } else if (childAt == wz1Var) {
                    wz1Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824));
                    } else {
                        dra draVar = this.n;
                        if (childAt == draVar) {
                            draVar.measure(View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(24.0f), 1073741824));
                        } else {
                            qh2 qh2Var = this.r;
                            if (childAt == qh2Var) {
                                qh2Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824));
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
        } else if (wz1Var != null) {
            i3 = 144;
        } else {
            i3 = 122;
        }
        bzVar.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - gl.M(i3), 1073741824), 0);
        int measuredHeight = bzVar.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(gl.M(50.0f), bzVar.getMeasuredHeight()) + (this.w ? 1 : 0));
        dra draVar2 = this.n;
        if (draVar2 != null && !this.y) {
            if (measuredHeight >= gl.M(52.0f)) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            draVar2.setAlpha(f);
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
        ysb ysbVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            aub.s(imageView, i, ysbVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            aub.s(imageView2, i, ysbVar, PorterDuff.Mode.MULTIPLY);
        }
        wz1 wz1Var = this.E;
        if (wz1Var != null) {
            aub.s(wz1Var, i, ysbVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        dra draVar = this.n;
        if (draVar == null) {
            return;
        }
        draVar.k(str);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.F = Integer.valueOf(i);
    }

    @Override
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        wz1 wz1Var;
        int i2;
        if (i == 0) {
            qh2 qh2Var = this.r;
            if (qh2Var != null) {
                CheckBoxBase checkBoxBase = qh2Var.getCheckBoxBase();
                float f3 = this.a.e;
                if (checkBoxBase.w != f3) {
                    checkBoxBase.w = f3;
                    checkBoxBase.b();
                }
                qh2Var.invalidate();
            }
        } else if (i == 1 && (wz1Var = this.E) != null) {
            float f4 = this.b.e;
            float f5 = 0.85f * f4;
            wz1Var.setScaleX(f5);
            wz1Var.setScaleY(f5);
            wz1Var.setAlpha(f4);
            if (f4 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            wz1Var.setVisibility(i2);
            dra draVar = this.n;
            if (draVar != null && this.f == null && draVar.getVisibility() == 0) {
                nl8 nl8Var = this.e;
                dra draVar2 = this.n;
                if (nl8Var != null) {
                    draVar2.setTranslationY(gl.M(36.0f));
                } else {
                    draVar2.setTranslationY(gl.M(26.0f) * f4);
                }
            }
        }
    }

    public void j(boolean z) {
    }

    public void k(om8 om8Var) {
    }

    public void l(bz bzVar) {
    }

    @Override
    public final void D(float f, int i) {
    }

    public void h(bz bzVar, ActionMode actionMode) {
    }
}
