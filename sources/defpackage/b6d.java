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
public abstract class b6d extends FrameLayout implements vxb {
    public int a;
    public boolean b;
    public final a6d[] c;
    public byte d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final Paint n;
    public final Paint r;
    public final Paint s;
    public final Drawable w;

    public b6d(Context context, int i) {
        super(context);
        this.b = true;
        this.d = (byte) 3;
        this.c = new a6d[i];
        final int i2 = 0;
        while (true) {
            a6d[] a6dVarArr = this.c;
            if (i2 < a6dVarArr.length) {
                final a6d a6dVar = new a6d(this, context);
                a6dVarArr[i2] = a6dVar;
                a6dVar.setClipToOutline(true);
                addView(a6dVar);
                a6dVar.setOnClickListener(new ue(this, a6dVar, i2, (byte) 22));
                a6dVar.setOnLongClickListener(new View.OnLongClickListener() {
                    @Override
                    public final boolean onLongClick(View view) {
                        int i3 = i2;
                        return b6d.this.b(a6dVar.h, i3);
                    }
                });
                i2++;
            } else {
                Paint paint = new Paint();
                this.n = paint;
                paint.setColor(855638016);
                this.r = new Paint(1);
                this.w = o40.e(context, 2131230883);
                Paint paint2 = new Paint();
                this.s = paint2;
                paint2.setColor(cyb.v0(null, cyb.ui, false));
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
        a6d a6dVar = this.c[i];
        vc0 vc0Var = a6dVar.a;
        CheckBox checkBox = a6dVar.c;
        if (checkBox.getVisibility() != 0) {
            checkBox.setVisibility(0);
        }
        checkBox.b(z, z2);
        AnimatorSet animatorSet = a6dVar.f;
        if (animatorSet != null) {
            animatorSet.cancel();
            a6dVar.f = null;
        }
        float f3 = 1.0f;
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            a6dVar.f = animatorSet2;
            if (z) {
                f2 = 0.8875f;
            } else {
                f2 = 1.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(vc0Var, "scaleX", f2);
            if (z) {
                f3 = 0.8875f;
            }
            animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(vc0Var, "scaleY", f3));
            a6dVar.f.setDuration(200L);
            a6dVar.f.addListener(new haa((byte) 15, a6dVar, z));
            a6dVar.f.start();
        } else {
            if (z) {
                f = 0.8875f;
            } else {
                f = 1.0f;
            }
            vc0Var.setScaleX(f);
            if (z) {
                f3 = 0.8875f;
            }
            vc0Var.setScaleY(f3);
        }
        a6dVar.invalidate();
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
            a6d[] a6dVarArr = this.c;
            if (i3 < a6dVarArr.length) {
                gsc gscVar = null;
                if ((!z && !z2) || (i3 != 0 && i3 != i - 1)) {
                    a6dVarArr[i3].setOutlineProvider(null);
                    z5 = z;
                    z6 = z2;
                } else {
                    a6d a6dVar = a6dVarArr[i3];
                    int M = bm.M(16.0f);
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
                    sj sjVar = hsc.a;
                    if ((!z3 && !z4) || (!z && !z2)) {
                        z5 = z;
                        z6 = z2;
                    } else {
                        z5 = z;
                        z6 = z2;
                        gscVar = new gsc(M, z3, z5, z4, z6);
                    }
                    a6dVar.setOutlineProvider(gscVar);
                }
                a6d a6dVar2 = a6dVarArr[i3];
                if (i3 < i) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                a6dVar2.setVisibility(i2);
                a6dVarArr[i3].clearAnimation();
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
        a6d[] a6dVarArr = this.c;
        if (obj == null) {
            a6dVarArr[i2].setVisibility(8);
            a6dVarArr[i2].clearAnimation();
            return;
        }
        a6dVarArr[i2].setVisibility(0);
        a6dVarArr[i2].a(obj, obj2);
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
        int M = bm.M(12.0f);
        if (this.e) {
            i5 = bm.M(12.0f);
        } else {
            i5 = 0;
        }
        for (int i6 = 0; i6 < this.d; i6++) {
            a6d[] a6dVarArr = this.c;
            int measuredWidth = a6dVarArr[i6].getMeasuredWidth();
            a6d a6dVar = a6dVarArr[i6];
            a6dVar.layout(M, i5, M + measuredWidth, a6dVar.getMeasuredHeight() + i5);
            M = ps9.v(3.0f, measuredWidth, M);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        int i3;
        int i4;
        float f = 3.0f;
        int i5 = 0;
        if (this.d == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.a, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(3.0f) + this.a, 1073741824));
            setPadding(0, 0, 0, bm.M(3.0f));
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int M2 = size - bm.M(ds1.l(this.d, 1, 3, 24));
        int i6 = M2 / this.d;
        boolean z = this.h;
        if (z && !z && !z) {
            M = i6;
        } else {
            M = bm.M(180.0f);
        }
        if (this.e) {
            i3 = bm.M(12.0f);
        } else {
            i3 = 0;
        }
        int i7 = i3 + M;
        if (this.f) {
            f = 12.0f;
        }
        setMeasuredDimension(size, bm.M(f) + i7);
        while (true) {
            byte b = this.d;
            if (i5 < b) {
                a6d a6dVar = this.c[i5];
                if (i5 == b - 1) {
                    i4 = M2;
                } else {
                    i4 = i6;
                }
                a6dVar.measure(View.MeasureSpec.makeMeasureSpec(i4, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
                M2 -= i6;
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
            this.s.setColor(cyb.v0(null, cyb.ui, false));
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
