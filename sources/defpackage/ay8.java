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
public class ay8 extends FrameLayout implements ayb, fg4 {
    public final m22 H;
    public Integer I;
    public final ep0 a;
    public final ep0 b;
    public final z6c c;
    public final g10 d;
    public zw8 e;
    public final ImageView f;
    public final ImageView h;
    public q4b n;
    public final dl2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public ay8(Context context, int i, View.OnClickListener onClickListener, z6c z6cVar) {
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
        k93 k93Var = k93.h;
        this.a = new ep0(0, this, k93Var, 380L, false);
        this.b = new ep0(1, this, k93Var, 380L, false);
        this.c = z6cVar;
        g10 g10Var = new g10(this, context, z6cVar, (byte) 2);
        this.d = g10Var;
        g10Var.setAllowTextEntitiesIntersection(true);
        f8c.X(g10Var, d7c.A6, z6cVar);
        f8c.G(g10Var, d7c.Rc, z6cVar);
        f8c.D(g10Var, d7c.B6, z6cVar);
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
            boolean z = uo6.a0;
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
            addView(g10Var, eff.d(-1, -2.0f, i13, f3, 0.0f, f4, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(2131231862);
            int i14 = d7c.g6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            f8c.s(imageView, i14, z6cVar, mode);
            if (uo6.a0) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            addView(imageView, eff.d(48, 48.0f, i8 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i15 = d7c.Ei;
            k3a d0 = d7c.d0(d7c.u0(i15, z6cVar), 1, -1);
            b8c M = f8c.M(i15);
            imageView2.setBackground(d0);
            f8c.j(imageView2, d0, null, M, z6cVar);
            imageView2.setImageResource(2131232592);
            imageView2.setOnClickListener(onClickListener);
            f8c.s(imageView2, i14, z6cVar, mode);
            imageView2.setContentDescription(uo6.M0(2131751521, null));
            boolean z2 = uo6.a0;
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
            addView(imageView2, eff.d(48, 50.0f, i16, f5, 0.0f, f6, 0.0f));
            q4b q4bVar = new q4b(context);
            this.n = q4bVar;
            q4bVar.setTextSize(13);
            q4b q4bVar2 = this.n;
            if (uo6.a0) {
                i10 = 3;
            } else {
                i10 = 5;
            }
            q4bVar2.setGravity(i10 | 48);
            View view = this.n;
            boolean z3 = uo6.a0;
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
            addView(view, eff.d(48, 24.0f, i17, f7, 43.0f, f8, 0.0f));
            dl2 dl2Var = new dl2(21, z6cVar, context);
            this.r = dl2Var;
            dl2Var.b(-1, i14, d7c.e7);
            dl2Var.setContentDescription(uo6.M0(2131754791, null));
            dl2Var.setDrawUnchecked(true);
            dl2Var.a(true, false);
            dl2Var.setAlpha(0.0f);
            dl2Var.setDrawBackgroundAsArc(8);
            if (uo6.a0) {
                i12 = 5;
            } else {
                i12 = 3;
            }
            addView(dl2Var, eff.d(48, 48.0f, i12 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            dl2Var.setOnClickListener(new View.OnClickListener(this) {
                public final ay8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    ay8 ay8Var = this.b;
                    switch (b) {
                        case 0:
                            dl2 dl2Var2 = ay8Var.r;
                            if (dl2Var2.getTag() != null) {
                                ay8Var.i(ay8Var, !dl2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            ay8Var.k(ay8Var);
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
            boolean z4 = uo6.a0;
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
            addView(g10Var, eff.d(-1, -2.0f, i18, f, 0.0f, z4 ? 19.0f : i2, 0.0f));
        }
        if (i == 1) {
            m22 m22Var = new m22(context);
            this.H = m22Var;
            f8c.s(m22Var, d7c.g6, z6cVar, PorterDuff.Mode.SRC_IN);
            m22Var.j(k22.e, false);
            int M2 = cn.M(9.5f);
            m22Var.setPadding(M2, M2, M2, M2);
            m22Var.setVisibility(8);
            if (this.f == null) {
                i4 = 3;
            } else {
                i4 = 38;
            }
            boolean z5 = uo6.a0;
            if (z5) {
                f2 = i4;
                i5 = 3;
            } else {
                f2 = 0.0f;
                i5 = 5;
            }
            addView(m22Var, eff.d(48, 48.0f, i5, f2, 0.0f, z5 ? 0.0f : i4, 0.0f));
            int i19 = d7c.Ei;
            k3a d02 = d7c.d0(d7c.u0(i19, z6cVar), 1, -1);
            b8c M3 = f8c.M(i19);
            m22Var.setBackground(d02);
            f8c.j(m22Var, d02, null, M3, z6cVar);
            m22Var.setOnClickListener(new View.OnClickListener(this) {
                public final ay8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    ay8 ay8Var = this.b;
                    switch (b) {
                        case 0:
                            dl2 dl2Var2 = ay8Var.r;
                            if (dl2Var2.getTag() != null) {
                                ay8Var.i(ay8Var, !dl2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            ay8Var.k(ay8Var);
                            return;
                    }
                }
            });
            m22Var.setContentDescription(uo6.M0(2131751119, null));
        }
    }

    @Override
    public final boolean a() {
        return false;
    }

    public final zw8 b() {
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
        zw8 zw8Var = new zw8(getContext(), 38);
        this.e = zw8Var;
        zw8Var.setFocusable(false);
        zw8 zw8Var2 = this.e;
        int i5 = d7c.Ei;
        z6c z6cVar = this.c;
        f8c.R(zw8Var2, d7c.d0(d7c.u0(i5, z6cVar), 1, -1), null, f8c.M(i5), z6cVar);
        slf.a(this.e);
        zw8 zw8Var3 = this.e;
        boolean z = uo6.a0;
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
        addView(zw8Var3, eff.d(48, 50.0f, i7, f, 0.0f, f2, 0.0f));
        m22 m22Var = this.H;
        if (m22Var != null) {
            boolean z2 = uo6.a0;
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
            m22Var.setLayoutParams(eff.d(48, 48.0f, i8, f4, 1.0f, f5, 0.0f));
        }
        g10 g10Var = this.d;
        if (g10Var != null) {
            if (uo6.a0) {
                i2 = ((ViewGroup.MarginLayoutParams) g10Var.getLayoutParams()).rightMargin;
            } else {
                i2 = ((ViewGroup.MarginLayoutParams) g10Var.getLayoutParams()).leftMargin;
            }
            float f6 = i2 / cn.p;
            if (m22Var != null) {
                i3 = 70;
            } else {
                i3 = 19;
            }
            int i9 = i3 + 24;
            boolean z3 = uo6.a0;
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
            g10Var.setLayoutParams(eff.d(-1, -2.0f, i10, f3, 0.0f, f6, 0.0f));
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
        q4b q4bVar = new q4b(getContext());
        this.n = q4bVar;
        q4bVar.setTextSize(13);
        q4b q4bVar2 = this.n;
        int i2 = 5;
        if (uo6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        q4bVar2.setGravity(i | 48);
        q4b q4bVar3 = this.n;
        boolean z = uo6.a0;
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
        addView(q4bVar3, eff.d(48, 24.0f, i3, f, 17.0f, f2, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(ay8 ay8Var) {
        return false;
    }

    public dl2 getCheckBox() {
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

    public m22 getEmojiButton() {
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

    public q4b getTextView2() {
        return this.n;
    }

    public void i(ay8 ay8Var, boolean z) {
        this.r.a(z, true);
    }

    public boolean m(ArrayList arrayList) {
        return false;
    }

    public final void n(boolean z, boolean z2) {
        boolean z3;
        float f;
        float f2;
        dl2 dl2Var = this.r;
        if (dl2Var.getTag() != null) {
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
        dl2Var.setTag(num);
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
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(dl2Var, property, fArr);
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
        dl2Var.setAlpha(f);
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
        dl2 dl2Var = this.r;
        if (dl2Var != null) {
            n(p(), false);
            dl2Var.a(g(this), false);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float M;
        int i;
        if (this.w && f()) {
            boolean z = uo6.a0;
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
            if (uo6.a0) {
                if (imageView != null) {
                    f2 = 58.0f;
                }
                i = cn.M(f2);
            } else {
                i = 0;
            }
            canvas.drawLine(f3, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, d7c.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        m22 m22Var;
        ImageView imageView;
        g10 g10Var;
        int i3;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int i4 = 0;
        while (true) {
            int childCount = getChildCount();
            m22Var = this.H;
            imageView = this.f;
            g10Var = this.d;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt != g10Var) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), 1073741824));
                } else if (childAt == m22Var) {
                    m22Var.measure(View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), 1073741824));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), 1073741824));
                    } else {
                        q4b q4bVar = this.n;
                        if (childAt == q4bVar) {
                            q4bVar.measure(View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(24.0f), 1073741824));
                        } else {
                            dl2 dl2Var = this.r;
                            if (childAt == dl2Var) {
                                dl2Var.measure(View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), 1073741824));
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
        } else if (m22Var != null) {
            i3 = 144;
        } else {
            i3 = 122;
        }
        g10Var.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - cn.M(i3), 1073741824), 0);
        int measuredHeight = g10Var.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(cn.M(50.0f), g10Var.getMeasuredHeight()) + (this.w ? 1 : 0));
        q4b q4bVar2 = this.n;
        if (q4bVar2 != null && !this.y) {
            if (measuredHeight >= cn.M(52.0f)) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            q4bVar2.setAlpha(f);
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
        z6c z6cVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            f8c.s(imageView, i, z6cVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            f8c.s(imageView2, i, z6cVar, PorterDuff.Mode.MULTIPLY);
        }
        m22 m22Var = this.H;
        if (m22Var != null) {
            f8c.s(m22Var, i, z6cVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        q4b q4bVar = this.n;
        if (q4bVar == null) {
            return;
        }
        q4bVar.k(str);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.I = Integer.valueOf(i);
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        m22 m22Var;
        int i2;
        if (i == 0) {
            dl2 dl2Var = this.r;
            if (dl2Var != null) {
                CheckBoxBase checkBoxBase = dl2Var.getCheckBoxBase();
                float f3 = this.a.e;
                if (checkBoxBase.w != f3) {
                    checkBoxBase.w = f3;
                    checkBoxBase.b();
                }
                dl2Var.invalidate();
            }
        } else if (i == 1 && (m22Var = this.H) != null) {
            float f4 = this.b.e;
            float f5 = 0.85f * f4;
            m22Var.setScaleX(f5);
            m22Var.setScaleY(f5);
            m22Var.setAlpha(f4);
            if (f4 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            m22Var.setVisibility(i2);
            q4b q4bVar = this.n;
            if (q4bVar != null && this.f == null && q4bVar.getVisibility() == 0) {
                zw8 zw8Var = this.e;
                q4b q4bVar2 = this.n;
                if (zw8Var != null) {
                    q4bVar2.setTranslationY(cn.M(36.0f));
                } else {
                    q4bVar2.setTranslationY(cn.M(26.0f) * f4);
                }
            }
        }
    }

    public void j(boolean z) {
    }

    public void k(ay8 ay8Var) {
    }

    public void l(g10 g10Var) {
    }

    public void h(g10 g10Var, ActionMode actionMode) {
    }

    @Override
    public final void u0(float f, int i) {
    }
}
