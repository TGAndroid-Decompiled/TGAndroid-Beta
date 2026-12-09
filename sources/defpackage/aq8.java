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
public class aq8 extends FrameLayout implements lnb, ab4 {
    public final s02 E;
    public Integer F;
    public final nn0 a;
    public final nn0 b;
    public final iwb c;
    public final a00 d;
    public zo8 e;
    public final ImageView f;
    public final ImageView h;
    public qua n;
    public final mi2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public aq8(Context context, int i, View.OnClickListener onClickListener, iwb iwbVar) {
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
        t63 t63Var = t63.h;
        this.a = new nn0(0, this, t63Var, 380L, false);
        this.b = new nn0(1, this, t63Var, 380L, false);
        this.c = iwbVar;
        a00 a00Var = new a00(this, context, iwbVar, (byte) 2);
        this.d = a00Var;
        a00Var.setAllowTextEntitiesIntersection(true);
        lxb.X(a00Var, nwb.G6, iwbVar);
        lxb.G(a00Var, nwb.Xc, iwbVar);
        lxb.D(a00Var, nwb.H6, iwbVar);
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
            boolean z = kh6.a0;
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
            addView(a00Var, k1f.d(-1, -2.0f, i13, f3, 0.0f, f4, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(2131231857);
            int i14 = nwb.m6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            lxb.s(imageView, i14, iwbVar, mode);
            if (kh6.a0) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            addView(imageView, k1f.d(48, 48.0f, i8 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i15 = nwb.Ki;
            pg0 f0 = nwb.f0(nwb.w0(i15, iwbVar), 1, -1);
            hxb M = lxb.M(i15);
            imageView2.setBackground(f0);
            lxb.j(imageView2, f0, null, M, iwbVar);
            imageView2.setImageResource(2131232587);
            imageView2.setOnClickListener(onClickListener);
            lxb.s(imageView2, i14, iwbVar, mode);
            imageView2.setContentDescription(kh6.M0(2131751556, null));
            boolean z2 = kh6.a0;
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
            addView(imageView2, k1f.d(48, 50.0f, i16, f5, 0.0f, f6, 0.0f));
            qua quaVar = new qua(context);
            this.n = quaVar;
            quaVar.setTextSize(13);
            qua quaVar2 = this.n;
            if (kh6.a0) {
                i10 = 3;
            } else {
                i10 = 5;
            }
            quaVar2.setGravity(i10 | 48);
            View view = this.n;
            boolean z3 = kh6.a0;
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
            addView(view, k1f.d(48, 24.0f, i17, f7, 43.0f, f8, 0.0f));
            mi2 mi2Var = new mi2(21, iwbVar, context);
            this.r = mi2Var;
            mi2Var.b(-1, i14, nwb.k7);
            mi2Var.setContentDescription(kh6.M0(2131754791, null));
            mi2Var.setDrawUnchecked(true);
            mi2Var.a(true, false);
            mi2Var.setAlpha(0.0f);
            mi2Var.setDrawBackgroundAsArc(8);
            if (kh6.a0) {
                i12 = 5;
            } else {
                i12 = 3;
            }
            addView(mi2Var, k1f.d(48, 48.0f, i12 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            mi2Var.setOnClickListener(new View.OnClickListener(this) {
                public final aq8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    aq8 aq8Var = this.b;
                    switch (b) {
                        case 0:
                            mi2 mi2Var2 = aq8Var.r;
                            if (mi2Var2.getTag() != null) {
                                aq8Var.i(aq8Var, !mi2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            aq8Var.k(aq8Var);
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
            boolean z4 = kh6.a0;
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
            addView(a00Var, k1f.d(-1, -2.0f, i18, f, 0.0f, z4 ? 19.0f : i2, 0.0f));
        }
        if (i == 1) {
            s02 s02Var = new s02(context);
            this.E = s02Var;
            lxb.s(s02Var, nwb.m6, iwbVar, PorterDuff.Mode.SRC_IN);
            s02Var.j(q02.e, false);
            int M2 = bm.M(9.5f);
            s02Var.setPadding(M2, M2, M2, M2);
            s02Var.setVisibility(8);
            if (this.f == null) {
                i4 = 3;
            } else {
                i4 = 38;
            }
            boolean z5 = kh6.a0;
            if (z5) {
                f2 = i4;
                i5 = 3;
            } else {
                f2 = 0.0f;
                i5 = 5;
            }
            addView(s02Var, k1f.d(48, 48.0f, i5, f2, 0.0f, z5 ? 0.0f : i4, 0.0f));
            int i19 = nwb.Ki;
            pg0 f02 = nwb.f0(nwb.w0(i19, iwbVar), 1, -1);
            hxb M3 = lxb.M(i19);
            s02Var.setBackground(f02);
            lxb.j(s02Var, f02, null, M3, iwbVar);
            s02Var.setOnClickListener(new View.OnClickListener(this) {
                public final aq8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    aq8 aq8Var = this.b;
                    switch (b) {
                        case 0:
                            mi2 mi2Var2 = aq8Var.r;
                            if (mi2Var2.getTag() != null) {
                                aq8Var.i(aq8Var, !mi2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            aq8Var.k(aq8Var);
                            return;
                    }
                }
            });
            s02Var.setContentDescription(kh6.M0(2131751154, null));
        }
    }

    @Override
    public final boolean a() {
        return false;
    }

    public final zo8 b() {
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
        zo8 zo8Var = new zo8(getContext(), 38);
        this.e = zo8Var;
        zo8Var.setFocusable(false);
        zo8 zo8Var2 = this.e;
        int i5 = nwb.Ki;
        iwb iwbVar = this.c;
        lxb.R(zo8Var2, nwb.f0(nwb.w0(i5, iwbVar), 1, -1), null, lxb.M(i5), iwbVar);
        w7f.a(this.e);
        zo8 zo8Var3 = this.e;
        boolean z = kh6.a0;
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
        addView(zo8Var3, k1f.d(48, 50.0f, i7, f, 0.0f, f2, 0.0f));
        s02 s02Var = this.E;
        if (s02Var != null) {
            boolean z2 = kh6.a0;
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
            s02Var.setLayoutParams(k1f.d(48, 48.0f, i8, f4, 1.0f, f5, 0.0f));
        }
        a00 a00Var = this.d;
        if (a00Var != null) {
            if (kh6.a0) {
                i2 = ((ViewGroup.MarginLayoutParams) a00Var.getLayoutParams()).rightMargin;
            } else {
                i2 = ((ViewGroup.MarginLayoutParams) a00Var.getLayoutParams()).leftMargin;
            }
            float f6 = i2 / bm.p;
            if (s02Var != null) {
                i3 = 70;
            } else {
                i3 = 19;
            }
            int i9 = i3 + 24;
            boolean z3 = kh6.a0;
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
            a00Var.setLayoutParams(k1f.d(-1, -2.0f, i10, f3, 0.0f, f6, 0.0f));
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
        qua quaVar = new qua(getContext());
        this.n = quaVar;
        quaVar.setTextSize(13);
        qua quaVar2 = this.n;
        int i2 = 5;
        if (kh6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        quaVar2.setGravity(i | 48);
        qua quaVar3 = this.n;
        boolean z = kh6.a0;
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
        addView(quaVar3, k1f.d(48, 24.0f, i3, f, 17.0f, f2, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(aq8 aq8Var) {
        return false;
    }

    public mi2 getCheckBox() {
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

    public s02 getEmojiButton() {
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

    public qua getTextView2() {
        return this.n;
    }

    public void i(aq8 aq8Var, boolean z) {
        this.r.a(z, true);
    }

    public boolean m(ArrayList arrayList) {
        return false;
    }

    public final void n(boolean z, boolean z2) {
        boolean z3;
        float f;
        float f2;
        mi2 mi2Var = this.r;
        if (mi2Var.getTag() != null) {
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
        mi2Var.setTag(num);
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
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(mi2Var, property, fArr);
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
        mi2Var.setAlpha(f);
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
        mi2 mi2Var = this.r;
        if (mi2Var != null) {
            n(p(), false);
            mi2Var.a(g(this), false);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float M;
        int i;
        if (this.w && f()) {
            boolean z = kh6.a0;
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
            if (kh6.a0) {
                if (imageView != null) {
                    f2 = 58.0f;
                }
                i = bm.M(f2);
            } else {
                i = 0;
            }
            canvas.drawLine(f3, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, nwb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        s02 s02Var;
        ImageView imageView;
        a00 a00Var;
        int i3;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int i4 = 0;
        while (true) {
            int childCount = getChildCount();
            s02Var = this.E;
            imageView = this.f;
            a00Var = this.d;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt != a00Var) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
                } else if (childAt == s02Var) {
                    s02Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
                    } else {
                        qua quaVar = this.n;
                        if (childAt == quaVar) {
                            quaVar.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), 1073741824));
                        } else {
                            mi2 mi2Var = this.r;
                            if (childAt == mi2Var) {
                                mi2Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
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
        } else if (s02Var != null) {
            i3 = 144;
        } else {
            i3 = 122;
        }
        a00Var.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - bm.M(i3), 1073741824), 0);
        int measuredHeight = a00Var.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(bm.M(50.0f), a00Var.getMeasuredHeight()) + (this.w ? 1 : 0));
        qua quaVar2 = this.n;
        if (quaVar2 != null && !this.y) {
            if (measuredHeight >= bm.M(52.0f)) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            quaVar2.setAlpha(f);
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
        iwb iwbVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            lxb.s(imageView, i, iwbVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            lxb.s(imageView2, i, iwbVar, PorterDuff.Mode.MULTIPLY);
        }
        s02 s02Var = this.E;
        if (s02Var != null) {
            lxb.s(s02Var, i, iwbVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        qua quaVar = this.n;
        if (quaVar == null) {
            return;
        }
        quaVar.k(str);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.F = Integer.valueOf(i);
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        s02 s02Var;
        int i2;
        if (i == 0) {
            mi2 mi2Var = this.r;
            if (mi2Var != null) {
                CheckBoxBase checkBoxBase = mi2Var.getCheckBoxBase();
                float f3 = this.a.e;
                if (checkBoxBase.w != f3) {
                    checkBoxBase.w = f3;
                    checkBoxBase.b();
                }
                mi2Var.invalidate();
            }
        } else if (i == 1 && (s02Var = this.E) != null) {
            float f4 = this.b.e;
            float f5 = 0.85f * f4;
            s02Var.setScaleX(f5);
            s02Var.setScaleY(f5);
            s02Var.setAlpha(f4);
            if (f4 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            s02Var.setVisibility(i2);
            qua quaVar = this.n;
            if (quaVar != null && this.f == null && quaVar.getVisibility() == 0) {
                zo8 zo8Var = this.e;
                qua quaVar2 = this.n;
                if (zo8Var != null) {
                    quaVar2.setTranslationY(bm.M(36.0f));
                } else {
                    quaVar2.setTranslationY(bm.M(26.0f) * f4);
                }
            }
        }
    }

    public void j(boolean z) {
    }

    public void k(aq8 aq8Var) {
    }

    public void l(a00 a00Var) {
    }

    @Override
    public final void D(float f, int i) {
    }

    public void h(a00 a00Var, ActionMode actionMode) {
    }
}
