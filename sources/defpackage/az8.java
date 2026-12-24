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
public class az8 extends FrameLayout implements gzb, hg4 {
    public final o22 H;
    public Integer I;
    public final fp0 a;
    public final fp0 b;
    public final h8c c;
    public final g10 d;
    public zx8 e;
    public final ImageView f;
    public final ImageView h;
    public p5b n;
    public final fl2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public az8(Context context, int i, View.OnClickListener onClickListener, h8c h8cVar) {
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
        m93 m93Var = m93.h;
        this.a = new fp0(0, this, m93Var, 380L, false);
        this.b = new fp0(1, this, m93Var, 380L, false);
        this.c = h8cVar;
        g10 g10Var = new g10(this, context, h8cVar, (byte) 2);
        this.d = g10Var;
        g10Var.setAllowTextEntitiesIntersection(true);
        n9c.X(g10Var, l8c.A6, h8cVar);
        n9c.G(g10Var, l8c.Rc, h8cVar);
        n9c.D(g10Var, l8c.B6, h8cVar);
        g10Var.setTextSize(1, 16.0f);
        g10Var.setMaxLines(Integer.MAX_VALUE);
        g10Var.setBackground(null);
        g10Var.setImeOptions(g10Var.getImeOptions() | 268435456);
        g10Var.setInputType(g10Var.getInputType() | 16384);
        g10Var.setPadding(cn.M(4.0f), cn.M(10.0f), cn.M(4.0f), cn.M(11.0f));
        if (onClickListener != null) {
            if (i == 1) {
                i6 = 92;
            } else {
                i6 = 58;
            }
            boolean z = xo6.a0;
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
            addView(g10Var, mgf.d(-1, -2.0f, i13, f3, 0.0f, f4, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(2131231862);
            int i14 = l8c.g6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            n9c.s(imageView, i14, h8cVar, mode);
            if (xo6.a0) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            addView(imageView, mgf.d(48, 48.0f, i8 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i15 = l8c.Ei;
            l4a d0 = l8c.d0(l8c.u0(i15, h8cVar), 1, -1);
            j9c M = n9c.M(i15);
            imageView2.setBackground(d0);
            n9c.j(imageView2, d0, null, M, h8cVar);
            imageView2.setImageResource(2131232592);
            imageView2.setOnClickListener(onClickListener);
            n9c.s(imageView2, i14, h8cVar, mode);
            imageView2.setContentDescription(xo6.M0(2131751521, null));
            boolean z2 = xo6.a0;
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
            addView(imageView2, mgf.d(48, 50.0f, i16, f5, 0.0f, f6, 0.0f));
            p5b p5bVar = new p5b(context);
            this.n = p5bVar;
            p5bVar.setTextSize(13);
            p5b p5bVar2 = this.n;
            if (xo6.a0) {
                i10 = 3;
            } else {
                i10 = 5;
            }
            p5bVar2.setGravity(i10 | 48);
            View view = this.n;
            boolean z3 = xo6.a0;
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
            addView(view, mgf.d(48, 24.0f, i17, f7, 43.0f, f8, 0.0f));
            fl2 fl2Var = new fl2(21, h8cVar, context);
            this.r = fl2Var;
            fl2Var.b(-1, i14, l8c.e7);
            fl2Var.setContentDescription(xo6.M0(2131754791, null));
            fl2Var.setDrawUnchecked(true);
            fl2Var.a(true, false);
            fl2Var.setAlpha(0.0f);
            fl2Var.setDrawBackgroundAsArc(8);
            if (xo6.a0) {
                i12 = 5;
            } else {
                i12 = 3;
            }
            addView(fl2Var, mgf.d(48, 48.0f, i12 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            fl2Var.setOnClickListener(new View.OnClickListener(this) {
                public final az8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    az8 az8Var = this.b;
                    switch (b) {
                        case 0:
                            fl2 fl2Var2 = az8Var.r;
                            if (fl2Var2.getTag() != null) {
                                az8Var.i(az8Var, !fl2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            az8Var.k(az8Var);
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
            boolean z4 = xo6.a0;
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
            addView(g10Var, mgf.d(-1, -2.0f, i18, f, 0.0f, z4 ? 19.0f : i2, 0.0f));
        }
        if (i == 1) {
            o22 o22Var = new o22(context);
            this.H = o22Var;
            n9c.s(o22Var, l8c.g6, h8cVar, PorterDuff.Mode.SRC_IN);
            o22Var.j(m22.e, false);
            int M2 = cn.M(9.5f);
            o22Var.setPadding(M2, M2, M2, M2);
            o22Var.setVisibility(8);
            if (this.f == null) {
                i4 = 3;
            } else {
                i4 = 38;
            }
            boolean z5 = xo6.a0;
            if (z5) {
                f2 = i4;
                i5 = 3;
            } else {
                f2 = 0.0f;
                i5 = 5;
            }
            addView(o22Var, mgf.d(48, 48.0f, i5, f2, 0.0f, z5 ? 0.0f : i4, 0.0f));
            int i19 = l8c.Ei;
            l4a d02 = l8c.d0(l8c.u0(i19, h8cVar), 1, -1);
            j9c M3 = n9c.M(i19);
            o22Var.setBackground(d02);
            n9c.j(o22Var, d02, null, M3, h8cVar);
            o22Var.setOnClickListener(new View.OnClickListener(this) {
                public final az8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    az8 az8Var = this.b;
                    switch (b) {
                        case 0:
                            fl2 fl2Var2 = az8Var.r;
                            if (fl2Var2.getTag() != null) {
                                az8Var.i(az8Var, !fl2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            az8Var.k(az8Var);
                            return;
                    }
                }
            });
            o22Var.setContentDescription(xo6.M0(2131751119, null));
        }
    }

    @Override
    public final boolean a() {
        return false;
    }

    public final zx8 b() {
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
        zx8 zx8Var = new zx8(getContext(), 38);
        this.e = zx8Var;
        zx8Var.setFocusable(false);
        zx8 zx8Var2 = this.e;
        int i5 = l8c.Ei;
        h8c h8cVar = this.c;
        n9c.R(zx8Var2, l8c.d0(l8c.u0(i5, h8cVar), 1, -1), null, n9c.M(i5), h8cVar);
        anf.a(this.e);
        zx8 zx8Var3 = this.e;
        boolean z = xo6.a0;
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
        addView(zx8Var3, mgf.d(48, 50.0f, i7, f, 0.0f, f2, 0.0f));
        o22 o22Var = this.H;
        if (o22Var != null) {
            boolean z2 = xo6.a0;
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
            o22Var.setLayoutParams(mgf.d(48, 48.0f, i8, f4, 1.0f, f5, 0.0f));
        }
        g10 g10Var = this.d;
        if (g10Var != null) {
            if (xo6.a0) {
                i2 = ((ViewGroup.MarginLayoutParams) g10Var.getLayoutParams()).rightMargin;
            } else {
                i2 = ((ViewGroup.MarginLayoutParams) g10Var.getLayoutParams()).leftMargin;
            }
            float f6 = i2 / cn.p;
            if (o22Var != null) {
                i3 = 70;
            } else {
                i3 = 19;
            }
            int i9 = i3 + 24;
            boolean z3 = xo6.a0;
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
            g10Var.setLayoutParams(mgf.d(-1, -2.0f, i10, f3, 0.0f, f6, 0.0f));
        }
        return this.e;
    }

    @Override
    public final void c(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void d(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void e() {
        int i;
        float f;
        float f2;
        this.y = true;
        p5b p5bVar = new p5b(getContext());
        this.n = p5bVar;
        p5bVar.setTextSize(13);
        p5b p5bVar2 = this.n;
        int i2 = 5;
        if (xo6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        p5bVar2.setGravity(i | 48);
        p5b p5bVar3 = this.n;
        boolean z = xo6.a0;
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
        addView(p5bVar3, mgf.d(48, 24.0f, i3, f, 17.0f, f2, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(az8 az8Var) {
        return false;
    }

    public fl2 getCheckBox() {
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

    public o22 getEmojiButton() {
        return this.H;
    }

    @Override
    public CharSequence getFieldText() {
        g10 g10Var = this.d;
        if (g10Var.length() > 0) {
            return g10Var.getText();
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

    public p5b getTextView2() {
        return this.n;
    }

    public void i(az8 az8Var, boolean z) {
        this.r.a(z, true);
    }

    public boolean m(ArrayList arrayList) {
        return false;
    }

    public final void n(boolean z, boolean z2) {
        boolean z3;
        float f;
        float f2;
        fl2 fl2Var = this.r;
        if (fl2Var.getTag() != null) {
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
        fl2Var.setTag(num);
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
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fl2Var, property, fArr);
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
        fl2Var.setAlpha(f);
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
        g10 g10Var = this.d;
        g10Var.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            g10Var.setSelection(g10Var.length());
        }
        g10Var.setHint(str);
        this.w = z;
        setWillNotDraw(!z);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        fl2 fl2Var = this.r;
        if (fl2Var != null) {
            n(p(), false);
            fl2Var.a(g(this), false);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float M;
        int i;
        if (this.w && f()) {
            boolean z = xo6.a0;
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
                M = cn.M(f);
            }
            float f3 = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (xo6.a0) {
                if (imageView != null) {
                    f2 = 58.0f;
                }
                i = cn.M(f2);
            } else {
                i = 0;
            }
            canvas.drawLine(f3, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, l8c.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        o22 o22Var;
        ImageView imageView;
        g10 g10Var;
        int i3;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int i4 = 0;
        while (true) {
            int childCount = getChildCount();
            o22Var = this.H;
            imageView = this.f;
            g10Var = this.d;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt != g10Var) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), 1073741824));
                } else if (childAt == o22Var) {
                    o22Var.measure(View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), 1073741824));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), 1073741824));
                    } else {
                        p5b p5bVar = this.n;
                        if (childAt == p5bVar) {
                            p5bVar.measure(View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(24.0f), 1073741824));
                        } else {
                            fl2 fl2Var = this.r;
                            if (childAt == fl2Var) {
                                fl2Var.measure(View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), 1073741824));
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
        Integer num = this.I;
        if (num != null) {
            i3 = num.intValue();
        } else if (this.n == null) {
            i3 = 42;
        } else if (imageView == null) {
            i3 = 70;
        } else if (o22Var != null) {
            i3 = 144;
        } else {
            i3 = 122;
        }
        g10Var.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - cn.M(i3), 1073741824), 0);
        int measuredHeight = g10Var.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(cn.M(50.0f), g10Var.getMeasuredHeight()) + (this.w ? 1 : 0));
        p5b p5bVar2 = this.n;
        if (p5bVar2 != null && !this.y) {
            if (measuredHeight >= cn.M(52.0f)) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            p5bVar2.setAlpha(f);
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
        h8c h8cVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            n9c.s(imageView, i, h8cVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            n9c.s(imageView2, i, h8cVar, PorterDuff.Mode.MULTIPLY);
        }
        o22 o22Var = this.H;
        if (o22Var != null) {
            n9c.s(o22Var, i, h8cVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        p5b p5bVar = this.n;
        if (p5bVar == null) {
            return;
        }
        p5bVar.k(str);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.I = Integer.valueOf(i);
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        o22 o22Var;
        int i2;
        if (i == 0) {
            fl2 fl2Var = this.r;
            if (fl2Var != null) {
                CheckBoxBase checkBoxBase = fl2Var.getCheckBoxBase();
                float f3 = this.a.e;
                if (checkBoxBase.w != f3) {
                    checkBoxBase.w = f3;
                    checkBoxBase.b();
                }
                fl2Var.invalidate();
            }
        } else if (i == 1 && (o22Var = this.H) != null) {
            float f4 = this.b.e;
            float f5 = 0.85f * f4;
            o22Var.setScaleX(f5);
            o22Var.setScaleY(f5);
            o22Var.setAlpha(f4);
            if (f4 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            o22Var.setVisibility(i2);
            p5b p5bVar = this.n;
            if (p5bVar != null && this.f == null && p5bVar.getVisibility() == 0) {
                zx8 zx8Var = this.e;
                p5b p5bVar2 = this.n;
                if (zx8Var != null) {
                    p5bVar2.setTranslationY(cn.M(36.0f));
                } else {
                    p5bVar2.setTranslationY(cn.M(26.0f) * f4);
                }
            }
        }
    }

    public void j(boolean z) {
    }

    public void k(az8 az8Var) {
    }

    public void l(g10 g10Var) {
    }

    public void h(g10 g10Var, ActionMode actionMode) {
    }

    @Override
    public final void v0(float f, int i) {
    }
}
