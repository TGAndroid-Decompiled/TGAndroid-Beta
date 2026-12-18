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
public class nx8 extends FrameLayout implements exb, df4 {
    public final r12 H;
    public Integer I;
    public final fo0 a;
    public final fo0 b;
    public final f6c c;
    public final g00 d;
    public mw8 e;
    public final ImageView f;
    public final ImageView h;
    public t3b n;
    public final ck2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public nx8(Context context, int i, View.OnClickListener onClickListener, f6c f6cVar) {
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
        i83 i83Var = i83.h;
        this.a = new fo0(0, this, i83Var, 380L, false);
        this.b = new fo0(1, this, i83Var, 380L, false);
        this.c = f6cVar;
        g00 g00Var = new g00(this, context, f6cVar, (byte) 2);
        this.d = g00Var;
        g00Var.setAllowTextEntitiesIntersection(true);
        m7c.X(g00Var, j6c.A6, f6cVar);
        m7c.G(g00Var, j6c.Rc, f6cVar);
        m7c.D(g00Var, j6c.B6, f6cVar);
        g00Var.setTextSize(1, 16.0f);
        g00Var.setMaxLines(Integer.MAX_VALUE);
        g00Var.setBackground(null);
        g00Var.setImeOptions(g00Var.getImeOptions() | 268435456);
        g00Var.setInputType(g00Var.getInputType() | 16384);
        g00Var.setPadding(cm.M(4.0f), cm.M(10.0f), cm.M(4.0f), cm.M(11.0f));
        if (onClickListener != null) {
            if (i == 1) {
                i6 = 92;
            } else {
                i6 = 58;
            }
            boolean z = on6.a0;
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
            addView(g00Var, zdf.d(-1, -2.0f, i13, f3, 0.0f, f4, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(2131231861);
            int i14 = j6c.g6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            m7c.s(imageView, i14, f6cVar, mode);
            if (on6.a0) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            addView(imageView, zdf.d(48, 48.0f, i8 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i15 = j6c.Ei;
            w2a c0 = j6c.c0(j6c.u0(i15, f6cVar), 1, -1);
            i7c M = m7c.M(i15);
            imageView2.setBackground(c0);
            m7c.j(imageView2, c0, null, M, f6cVar);
            imageView2.setImageResource(2131232591);
            imageView2.setOnClickListener(onClickListener);
            m7c.s(imageView2, i14, f6cVar, mode);
            imageView2.setContentDescription(on6.M0(2131751557, null));
            boolean z2 = on6.a0;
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
            addView(imageView2, zdf.d(48, 50.0f, i16, f5, 0.0f, f6, 0.0f));
            t3b t3bVar = new t3b(context);
            this.n = t3bVar;
            t3bVar.setTextSize(13);
            t3b t3bVar2 = this.n;
            if (on6.a0) {
                i10 = 3;
            } else {
                i10 = 5;
            }
            t3bVar2.setGravity(i10 | 48);
            View view = this.n;
            boolean z3 = on6.a0;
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
            addView(view, zdf.d(48, 24.0f, i17, f7, 43.0f, f8, 0.0f));
            ck2 ck2Var = new ck2(21, f6cVar, context);
            this.r = ck2Var;
            ck2Var.b(-1, i14, j6c.e7);
            ck2Var.setContentDescription(on6.M0(2131754791, null));
            ck2Var.setDrawUnchecked(true);
            ck2Var.a(true, false);
            ck2Var.setAlpha(0.0f);
            ck2Var.setDrawBackgroundAsArc(8);
            if (on6.a0) {
                i12 = 5;
            } else {
                i12 = 3;
            }
            addView(ck2Var, zdf.d(48, 48.0f, i12 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ck2Var.setOnClickListener(new View.OnClickListener(this) {
                public final nx8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    nx8 nx8Var = this.b;
                    switch (b) {
                        case 0:
                            ck2 ck2Var2 = nx8Var.r;
                            if (ck2Var2.getTag() != null) {
                                nx8Var.i(nx8Var, !ck2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            nx8Var.k(nx8Var);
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
            boolean z4 = on6.a0;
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
            addView(g00Var, zdf.d(-1, -2.0f, i18, f, 0.0f, z4 ? 19.0f : i2, 0.0f));
        }
        if (i == 1) {
            r12 r12Var = new r12(context);
            this.H = r12Var;
            m7c.s(r12Var, j6c.g6, f6cVar, PorterDuff.Mode.SRC_IN);
            r12Var.j(p12.e, false);
            int M2 = cm.M(9.5f);
            r12Var.setPadding(M2, M2, M2, M2);
            r12Var.setVisibility(8);
            if (this.f == null) {
                i4 = 3;
            } else {
                i4 = 38;
            }
            boolean z5 = on6.a0;
            if (z5) {
                f2 = i4;
                i5 = 3;
            } else {
                f2 = 0.0f;
                i5 = 5;
            }
            addView(r12Var, zdf.d(48, 48.0f, i5, f2, 0.0f, z5 ? 0.0f : i4, 0.0f));
            int i19 = j6c.Ei;
            w2a c02 = j6c.c0(j6c.u0(i19, f6cVar), 1, -1);
            i7c M3 = m7c.M(i19);
            r12Var.setBackground(c02);
            m7c.j(r12Var, c02, null, M3, f6cVar);
            r12Var.setOnClickListener(new View.OnClickListener(this) {
                public final nx8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    nx8 nx8Var = this.b;
                    switch (b) {
                        case 0:
                            ck2 ck2Var2 = nx8Var.r;
                            if (ck2Var2.getTag() != null) {
                                nx8Var.i(nx8Var, !ck2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            nx8Var.k(nx8Var);
                            return;
                    }
                }
            });
            r12Var.setContentDescription(on6.M0(2131751155, null));
        }
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        r12 r12Var;
        int i2;
        if (i == 0) {
            ck2 ck2Var = this.r;
            if (ck2Var != null) {
                CheckBoxBase checkBoxBase = ck2Var.getCheckBoxBase();
                float f3 = this.a.e;
                if (checkBoxBase.w != f3) {
                    checkBoxBase.w = f3;
                    checkBoxBase.b();
                }
                ck2Var.invalidate();
            }
        } else if (i == 1 && (r12Var = this.H) != null) {
            float f4 = this.b.e;
            float f5 = 0.85f * f4;
            r12Var.setScaleX(f5);
            r12Var.setScaleY(f5);
            r12Var.setAlpha(f4);
            if (f4 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            r12Var.setVisibility(i2);
            t3b t3bVar = this.n;
            if (t3bVar != null && this.f == null && t3bVar.getVisibility() == 0) {
                mw8 mw8Var = this.e;
                t3b t3bVar2 = this.n;
                if (mw8Var != null) {
                    t3bVar2.setTranslationY(cm.M(36.0f));
                } else {
                    t3bVar2.setTranslationY(cm.M(26.0f) * f4);
                }
            }
        }
    }

    @Override
    public final boolean a() {
        return false;
    }

    public final mw8 b() {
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
        mw8 mw8Var = new mw8(getContext(), 38);
        this.e = mw8Var;
        mw8Var.setFocusable(false);
        mw8 mw8Var2 = this.e;
        int i5 = j6c.Ei;
        f6c f6cVar = this.c;
        m7c.R(mw8Var2, j6c.c0(j6c.u0(i5, f6cVar), 1, -1), null, m7c.M(i5), f6cVar);
        nkf.a(this.e);
        mw8 mw8Var3 = this.e;
        boolean z = on6.a0;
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
        addView(mw8Var3, zdf.d(48, 50.0f, i7, f, 0.0f, f2, 0.0f));
        r12 r12Var = this.H;
        if (r12Var != null) {
            boolean z2 = on6.a0;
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
            r12Var.setLayoutParams(zdf.d(48, 48.0f, i8, f4, 1.0f, f5, 0.0f));
        }
        g00 g00Var = this.d;
        if (g00Var != null) {
            if (on6.a0) {
                i2 = ((ViewGroup.MarginLayoutParams) g00Var.getLayoutParams()).rightMargin;
            } else {
                i2 = ((ViewGroup.MarginLayoutParams) g00Var.getLayoutParams()).leftMargin;
            }
            float f6 = i2 / cm.p;
            if (r12Var != null) {
                i3 = 70;
            } else {
                i3 = 19;
            }
            int i9 = i3 + 24;
            boolean z3 = on6.a0;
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
            g00Var.setLayoutParams(zdf.d(-1, -2.0f, i10, f3, 0.0f, f6, 0.0f));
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
        t3b t3bVar = new t3b(getContext());
        this.n = t3bVar;
        t3bVar.setTextSize(13);
        t3b t3bVar2 = this.n;
        int i2 = 5;
        if (on6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        t3bVar2.setGravity(i | 48);
        t3b t3bVar3 = this.n;
        boolean z = on6.a0;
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
        addView(t3bVar3, zdf.d(48, 24.0f, i3, f, 17.0f, f2, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(nx8 nx8Var) {
        return false;
    }

    public ck2 getCheckBox() {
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

    public r12 getEmojiButton() {
        return this.H;
    }

    @Override
    public CharSequence getFieldText() {
        g00 g00Var = this.d;
        if (g00Var.length() > 0) {
            return g00Var.getText();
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

    public t3b getTextView2() {
        return this.n;
    }

    public void i(nx8 nx8Var, boolean z) {
        this.r.a(z, true);
    }

    public boolean m(ArrayList arrayList) {
        return false;
    }

    public final void n(boolean z, boolean z2) {
        boolean z3;
        float f;
        float f2;
        ck2 ck2Var = this.r;
        if (ck2Var.getTag() != null) {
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
        ck2Var.setTag(num);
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
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ck2Var, property, fArr);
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
        ck2Var.setAlpha(f);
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
        g00 g00Var = this.d;
        g00Var.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            g00Var.setSelection(g00Var.length());
        }
        g00Var.setHint(str);
        this.w = z;
        setWillNotDraw(!z);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ck2 ck2Var = this.r;
        if (ck2Var != null) {
            n(p(), false);
            ck2Var.a(g(this), false);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float M;
        int i;
        if (this.w && f()) {
            boolean z = on6.a0;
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
                M = cm.M(f);
            }
            float f3 = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (on6.a0) {
                if (imageView != null) {
                    f2 = 58.0f;
                }
                i = cm.M(f2);
            } else {
                i = 0;
            }
            canvas.drawLine(f3, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, j6c.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        r12 r12Var;
        ImageView imageView;
        g00 g00Var;
        int i3;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int i4 = 0;
        while (true) {
            int childCount = getChildCount();
            r12Var = this.H;
            imageView = this.f;
            g00Var = this.d;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt != g00Var) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), 1073741824));
                } else if (childAt == r12Var) {
                    r12Var.measure(View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), 1073741824));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), 1073741824));
                    } else {
                        t3b t3bVar = this.n;
                        if (childAt == t3bVar) {
                            t3bVar.measure(View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(24.0f), 1073741824));
                        } else {
                            ck2 ck2Var = this.r;
                            if (childAt == ck2Var) {
                                ck2Var.measure(View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), 1073741824));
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
        } else if (r12Var != null) {
            i3 = 144;
        } else {
            i3 = 122;
        }
        g00Var.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - cm.M(i3), 1073741824), 0);
        int measuredHeight = g00Var.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(cm.M(50.0f), g00Var.getMeasuredHeight()) + (this.w ? 1 : 0));
        t3b t3bVar2 = this.n;
        if (t3bVar2 != null && !this.y) {
            if (measuredHeight >= cm.M(52.0f)) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            t3bVar2.setAlpha(f);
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
        f6c f6cVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            m7c.s(imageView, i, f6cVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            m7c.s(imageView2, i, f6cVar, PorterDuff.Mode.MULTIPLY);
        }
        r12 r12Var = this.H;
        if (r12Var != null) {
            m7c.s(r12Var, i, f6cVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        t3b t3bVar = this.n;
        if (t3bVar == null) {
            return;
        }
        t3bVar.k(str);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.I = Integer.valueOf(i);
    }

    public void j(boolean z) {
    }

    public void k(nx8 nx8Var) {
    }

    public void l(g00 g00Var) {
    }

    public void h(g00 g00Var, ActionMode actionMode) {
    }

    @Override
    public final void z0(float f, int i) {
    }
}
