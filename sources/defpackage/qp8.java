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
public class qp8 extends FrameLayout implements hnb, za4 {
    public final p02 E;
    public Integer F;
    public final on0 a;
    public final on0 b;
    public final ewb c;
    public final zz d;
    public po8 e;
    public final ImageView f;
    public final ImageView h;
    public kua n;
    public final mi2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public qp8(Context context, int i, View.OnClickListener onClickListener, ewb ewbVar) {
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
        r63 r63Var = r63.h;
        this.a = new on0(0, this, r63Var, 380L, false);
        this.b = new on0(1, this, r63Var, 380L, false);
        this.c = ewbVar;
        zz zzVar = new zz(this, context, ewbVar, (byte) 2);
        this.d = zzVar;
        zzVar.setAllowTextEntitiesIntersection(true);
        hxb.X(zzVar, jwb.G6, ewbVar);
        hxb.G(zzVar, jwb.Xc, ewbVar);
        hxb.D(zzVar, jwb.H6, ewbVar);
        zzVar.setTextSize(1, 16.0f);
        zzVar.setMaxLines(Integer.MAX_VALUE);
        zzVar.setBackground(null);
        zzVar.setImeOptions(zzVar.getImeOptions() | 268435456);
        zzVar.setInputType(zzVar.getInputType() | 16384);
        zzVar.setPadding(am.M(4.0f), am.M(10.0f), am.M(4.0f), am.M(11.0f));
        if (onClickListener != null) {
            if (i == 1) {
                i6 = 92;
            } else {
                i6 = 58;
            }
            boolean z = jh6.a0;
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
            addView(zzVar, b1f.d(-1, -2.0f, i13, f3, 0.0f, f4, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(2131231857);
            int i14 = jwb.m6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            hxb.s(imageView, i14, ewbVar, mode);
            if (jh6.a0) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            addView(imageView, b1f.d(48, 48.0f, i8 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i15 = jwb.Ki;
            pg0 f0 = jwb.f0(jwb.w0(i15, ewbVar), 1, -1);
            dxb M = hxb.M(i15);
            imageView2.setBackground(f0);
            hxb.j(imageView2, f0, null, M, ewbVar);
            imageView2.setImageResource(2131232587);
            imageView2.setOnClickListener(onClickListener);
            hxb.s(imageView2, i14, ewbVar, mode);
            imageView2.setContentDescription(jh6.M0(2131751557, null));
            boolean z2 = jh6.a0;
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
            addView(imageView2, b1f.d(48, 50.0f, i16, f5, 0.0f, f6, 0.0f));
            kua kuaVar = new kua(context);
            this.n = kuaVar;
            kuaVar.setTextSize(13);
            kua kuaVar2 = this.n;
            if (jh6.a0) {
                i10 = 3;
            } else {
                i10 = 5;
            }
            kuaVar2.setGravity(i10 | 48);
            View view = this.n;
            boolean z3 = jh6.a0;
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
            addView(view, b1f.d(48, 24.0f, i17, f7, 43.0f, f8, 0.0f));
            mi2 mi2Var = new mi2(21, ewbVar, context);
            this.r = mi2Var;
            mi2Var.b(-1, i14, jwb.k7);
            mi2Var.setContentDescription(jh6.M0(2131754791, null));
            mi2Var.setDrawUnchecked(true);
            mi2Var.a(true, false);
            mi2Var.setAlpha(0.0f);
            mi2Var.setDrawBackgroundAsArc(8);
            if (jh6.a0) {
                i12 = 5;
            } else {
                i12 = 3;
            }
            addView(mi2Var, b1f.d(48, 48.0f, i12 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            mi2Var.setOnClickListener(new View.OnClickListener(this) {
                public final qp8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    qp8 qp8Var = this.b;
                    switch (b) {
                        case 0:
                            mi2 mi2Var2 = qp8Var.r;
                            if (mi2Var2.getTag() != null) {
                                qp8Var.i(qp8Var, !mi2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            qp8Var.k(qp8Var);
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
            boolean z4 = jh6.a0;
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
            addView(zzVar, b1f.d(-1, -2.0f, i18, f, 0.0f, z4 ? 19.0f : i2, 0.0f));
        }
        if (i == 1) {
            p02 p02Var = new p02(context);
            this.E = p02Var;
            hxb.s(p02Var, jwb.m6, ewbVar, PorterDuff.Mode.SRC_IN);
            p02Var.j(n02.e, false);
            int M2 = am.M(9.5f);
            p02Var.setPadding(M2, M2, M2, M2);
            p02Var.setVisibility(8);
            if (this.f == null) {
                i4 = 3;
            } else {
                i4 = 38;
            }
            boolean z5 = jh6.a0;
            if (z5) {
                f2 = i4;
                i5 = 3;
            } else {
                f2 = 0.0f;
                i5 = 5;
            }
            addView(p02Var, b1f.d(48, 48.0f, i5, f2, 0.0f, z5 ? 0.0f : i4, 0.0f));
            int i19 = jwb.Ki;
            pg0 f02 = jwb.f0(jwb.w0(i19, ewbVar), 1, -1);
            dxb M3 = hxb.M(i19);
            p02Var.setBackground(f02);
            hxb.j(p02Var, f02, null, M3, ewbVar);
            p02Var.setOnClickListener(new View.OnClickListener(this) {
                public final qp8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    qp8 qp8Var = this.b;
                    switch (b) {
                        case 0:
                            mi2 mi2Var2 = qp8Var.r;
                            if (mi2Var2.getTag() != null) {
                                qp8Var.i(qp8Var, !mi2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            qp8Var.k(qp8Var);
                            return;
                    }
                }
            });
            p02Var.setContentDescription(jh6.M0(2131751155, null));
        }
    }

    @Override
    public final boolean a() {
        return false;
    }

    public final po8 b() {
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
        po8 po8Var = new po8(getContext(), 38);
        this.e = po8Var;
        po8Var.setFocusable(false);
        po8 po8Var2 = this.e;
        int i5 = jwb.Ki;
        ewb ewbVar = this.c;
        hxb.R(po8Var2, jwb.f0(jwb.w0(i5, ewbVar), 1, -1), null, hxb.M(i5), ewbVar);
        n7f.a(this.e);
        po8 po8Var3 = this.e;
        boolean z = jh6.a0;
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
        addView(po8Var3, b1f.d(48, 50.0f, i7, f, 0.0f, f2, 0.0f));
        p02 p02Var = this.E;
        if (p02Var != null) {
            boolean z2 = jh6.a0;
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
            p02Var.setLayoutParams(b1f.d(48, 48.0f, i8, f4, 1.0f, f5, 0.0f));
        }
        zz zzVar = this.d;
        if (zzVar != null) {
            if (jh6.a0) {
                i2 = ((ViewGroup.MarginLayoutParams) zzVar.getLayoutParams()).rightMargin;
            } else {
                i2 = ((ViewGroup.MarginLayoutParams) zzVar.getLayoutParams()).leftMargin;
            }
            float f6 = i2 / am.p;
            if (p02Var != null) {
                i3 = 70;
            } else {
                i3 = 19;
            }
            int i9 = i3 + 24;
            boolean z3 = jh6.a0;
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
            zzVar.setLayoutParams(b1f.d(-1, -2.0f, i10, f3, 0.0f, f6, 0.0f));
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
        kua kuaVar = new kua(getContext());
        this.n = kuaVar;
        kuaVar.setTextSize(13);
        kua kuaVar2 = this.n;
        int i2 = 5;
        if (jh6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        kuaVar2.setGravity(i | 48);
        kua kuaVar3 = this.n;
        boolean z = jh6.a0;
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
        addView(kuaVar3, b1f.d(48, 24.0f, i3, f, 17.0f, f2, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(qp8 qp8Var) {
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

    public p02 getEmojiButton() {
        return this.E;
    }

    @Override
    public CharSequence getFieldText() {
        zz zzVar = this.d;
        if (zzVar.length() > 0) {
            return zzVar.getText();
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

    public kua getTextView2() {
        return this.n;
    }

    public void i(qp8 qp8Var, boolean z) {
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
        zz zzVar = this.d;
        zzVar.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            zzVar.setSelection(zzVar.length());
        }
        zzVar.setHint(str);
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
            boolean z = jh6.a0;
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
                M = am.M(f);
            }
            float f3 = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (jh6.a0) {
                if (imageView != null) {
                    f2 = 58.0f;
                }
                i = am.M(f2);
            } else {
                i = 0;
            }
            canvas.drawLine(f3, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, jwb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        p02 p02Var;
        ImageView imageView;
        zz zzVar;
        int i3;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int i4 = 0;
        while (true) {
            int childCount = getChildCount();
            p02Var = this.E;
            imageView = this.f;
            zzVar = this.d;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt != zzVar) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(am.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(48.0f), 1073741824));
                } else if (childAt == p02Var) {
                    p02Var.measure(View.MeasureSpec.makeMeasureSpec(am.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(48.0f), 1073741824));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(am.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(48.0f), 1073741824));
                    } else {
                        kua kuaVar = this.n;
                        if (childAt == kuaVar) {
                            kuaVar.measure(View.MeasureSpec.makeMeasureSpec(am.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(24.0f), 1073741824));
                        } else {
                            mi2 mi2Var = this.r;
                            if (childAt == mi2Var) {
                                mi2Var.measure(View.MeasureSpec.makeMeasureSpec(am.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(48.0f), 1073741824));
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
        zzVar.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - am.M(i3), 1073741824), 0);
        int measuredHeight = zzVar.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(am.M(50.0f), zzVar.getMeasuredHeight()) + (this.w ? 1 : 0));
        kua kuaVar2 = this.n;
        if (kuaVar2 != null && !this.y) {
            if (measuredHeight >= am.M(52.0f)) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            kuaVar2.setAlpha(f);
        }
    }

    public boolean p() {
        return false;
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        p02 p02Var;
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
            kua kuaVar = this.n;
            if (kuaVar != null && this.f == null && kuaVar.getVisibility() == 0) {
                po8 po8Var = this.e;
                kua kuaVar2 = this.n;
                if (po8Var != null) {
                    kuaVar2.setTranslationY(am.M(36.0f));
                } else {
                    kuaVar2.setTranslationY(am.M(26.0f) * f4);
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
        ewb ewbVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            hxb.s(imageView, i, ewbVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            hxb.s(imageView2, i, ewbVar, PorterDuff.Mode.MULTIPLY);
        }
        p02 p02Var = this.E;
        if (p02Var != null) {
            hxb.s(p02Var, i, ewbVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        kua kuaVar = this.n;
        if (kuaVar == null) {
            return;
        }
        kuaVar.k(str);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.F = Integer.valueOf(i);
    }

    public void j(boolean z) {
    }

    public void k(qp8 qp8Var) {
    }

    public void l(zz zzVar) {
    }

    @Override
    public final void I(float f, int i) {
    }

    public void h(zz zzVar, ActionMode actionMode) {
    }
}
