package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.Components.CheckBox;
public abstract class jyc extends FrameLayout implements tqb {
    public int a;
    public boolean b;
    public final iyc[] c;
    public byte d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final Paint n;
    public final Paint r;
    public final Paint s;
    public final Drawable w;

    public jyc(Context context, int i) {
        super(context);
        this.b = true;
        this.d = (byte) 3;
        this.c = new iyc[i];
        final int i2 = 0;
        while (true) {
            iyc[] iycVarArr = this.c;
            if (i2 < iycVarArr.length) {
                final iyc iycVar = new iyc(this, context);
                iycVarArr[i2] = iycVar;
                iycVar.setClipToOutline(true);
                addView(iycVar);
                iycVar.setOnClickListener(new af(this, iycVar, i2, (byte) 21));
                iycVar.setOnLongClickListener(new View.OnLongClickListener() {
                    @Override
                    public final boolean onLongClick(View view) {
                        int i3 = i2;
                        return jyc.this.b(iycVar.h, i3);
                    }
                });
                i2++;
            } else {
                Paint paint = new Paint();
                this.n = paint;
                paint.setColor(855638016);
                this.r = new Paint(1);
                this.w = b10.e(context, 2131230881);
                Paint paint2 = new Paint();
                this.s = paint2;
                paint2.setColor(brb.w0(null, brb.Ci, false));
                return;
            }
        }
    }

    public abstract void a(int i, Object obj);

    public boolean b(Object obj, int i) {
        return false;
    }

    public final void c(int i, boolean z, boolean z2) {
        float f;
        float f2;
        iyc iycVar = this.c[i];
        mc0 mc0Var = iycVar.a;
        CheckBox checkBox = iycVar.c;
        if (checkBox.getVisibility() != 0) {
            checkBox.setVisibility(0);
        }
        checkBox.b(z, z2);
        AnimatorSet animatorSet = iycVar.f;
        if (animatorSet != null) {
            animatorSet.cancel();
            iycVar.f = null;
        }
        float f3 = 1.0f;
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            iycVar.f = animatorSet2;
            if (z) {
                f2 = 0.8875f;
            } else {
                f2 = 1.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(mc0Var, "scaleX", f2);
            if (z) {
                f3 = 0.8875f;
            }
            animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(mc0Var, "scaleY", f3));
            iycVar.f.setDuration(200L);
            iycVar.f.addListener(new b4a((byte) 16, iycVar, z));
            iycVar.f.start();
        } else {
            if (z) {
                f = 0.8875f;
            } else {
                f = 1.0f;
            }
            mc0Var.setScaleX(f);
            if (z) {
                f3 = 0.8875f;
            }
            mc0Var.setScaleY(f3);
        }
        iycVar.invalidate();
    }

    public final void d(int i, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int i2;
        this.d = i;
        this.e = z;
        this.f = z2;
        int i3 = 0;
        while (true) {
            iyc[] iycVarArr = this.c;
            if (i3 < iycVarArr.length) {
                alc alcVar = null;
                if ((!z && !z2) || (i3 != 0 && i3 != i - 1)) {
                    iycVarArr[i3].setOutlineProvider(null);
                    z5 = z;
                    z6 = z2;
                } else {
                    iyc iycVar = iycVarArr[i3];
                    int L = hm.L(16.0f);
                    if (i3 == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (i3 == i - 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    yj yjVar = blc.a;
                    if ((!z3 && !z4) || (!z && !z2)) {
                        z5 = z;
                        z6 = z2;
                    } else {
                        z5 = z;
                        z6 = z2;
                        alcVar = new alc(L, z3, z5, z4, z6);
                    }
                    iycVar.setOutlineProvider(alcVar);
                }
                iyc iycVar2 = iycVarArr[i3];
                if (i3 < i) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                iycVar2.setVisibility(i2);
                iycVarArr[i3].clearAnimation();
                i3++;
                z = z5;
                z2 = z6;
            } else {
                return;
            }
        }
    }

    public final void e(Object obj, int i, int i2, Object obj2) {
        this.h = i;
        iyc[] iycVarArr = this.c;
        if (obj == null) {
            iycVarArr[i2].setVisibility(8);
            iycVarArr[i2].clearAnimation();
            return;
        }
        iycVarArr[i2].setVisibility(0);
        iycVarArr[i2].a(obj, obj2);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        for (int i = 0; i < this.d; i++) {
            this.c[i].invalidate();
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        if (this.d == 1) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int L = hm.L(12.0f);
        if (this.e) {
            i5 = hm.L(12.0f);
        } else {
            i5 = 0;
        }
        for (int i6 = 0; i6 < this.d; i6++) {
            iyc[] iycVarArr = this.c;
            int measuredWidth = iycVarArr[i6].getMeasuredWidth();
            iyc iycVar = iycVarArr[i6];
            iycVar.layout(L, i5, L + measuredWidth, iycVar.getMeasuredHeight() + i5);
            L = mk9.w(3.0f, measuredWidth, L);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int L;
        int i3;
        int i4;
        float f = 3.0f;
        int i5 = 0;
        if (this.d == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.a, 1073741824), um8.E(3.0f, this.a, 1073741824));
            setPadding(0, 0, 0, hm.L(3.0f));
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int L2 = size - hm.L(bq1.h(this.d, 1, 3, 24));
        int i6 = L2 / this.d;
        boolean z = this.h;
        if (z && !z && !z) {
            L = i6;
        } else {
            L = hm.L(180.0f);
        }
        if (this.e) {
            i3 = hm.L(12.0f);
        } else {
            i3 = 0;
        }
        int i7 = i3 + L;
        if (this.f) {
            f = 12.0f;
        }
        setMeasuredDimension(size, hm.L(f) + i7);
        while (true) {
            byte b = this.d;
            if (i5 < b) {
                iyc iycVar = this.c[i5];
                if (i5 == b - 1) {
                    i4 = L2;
                } else {
                    i4 = i6;
                }
                iycVar.measure(View.MeasureSpec.makeMeasureSpec(i4, 1073741824), View.MeasureSpec.makeMeasureSpec(L, 1073741824));
                L2 -= i6;
                i5++;
            } else {
                return;
            }
        }
    }

    public void setSize(int i) {
        if (this.a != i) {
            this.a = i;
            requestLayout();
        }
    }

    @Override
    public final void updateColors() {
        try {
            this.s.setColor(brb.w0(null, brb.Ci, false));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
