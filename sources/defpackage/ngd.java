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
public abstract class ngd extends FrameLayout implements c6c {
    public int a;
    public boolean b;
    public final mgd[] c;
    public byte d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final Paint n;
    public final Paint r;
    public final Paint s;
    public final Drawable w;

    public ngd(Context context, int i) {
        super(context);
        this.b = true;
        this.d = (byte) 3;
        this.c = new mgd[i];
        final int i2 = 0;
        while (true) {
            mgd[] mgdVarArr = this.c;
            if (i2 < mgdVarArr.length) {
                final mgd mgdVar = new mgd(this, context);
                mgdVarArr[i2] = mgdVar;
                mgdVar.setClipToOutline(true);
                addView(mgdVar);
                mgdVar.setOnClickListener(new ve(this, mgdVar, i2, (byte) 22));
                mgdVar.setOnLongClickListener(new View.OnLongClickListener() {
                    @Override
                    public final boolean onLongClick(View view) {
                        int i3 = i2;
                        return ngd.this.b(mgdVar.h, i3);
                    }
                });
                i2++;
            } else {
                Paint paint = new Paint();
                this.n = paint;
                paint.setColor(855638016);
                this.r = new Paint(1);
                this.w = y40.e(context, 2131230883);
                Paint paint2 = new Paint();
                this.s = paint2;
                paint2.setColor(j6c.v0(null, j6c.ui, false));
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
        mgd mgdVar = this.c[i];
        gd0 gd0Var = mgdVar.a;
        CheckBox checkBox = mgdVar.c;
        if (checkBox.getVisibility() != 0) {
            checkBox.setVisibility(0);
        }
        checkBox.b(z, z2);
        AnimatorSet animatorSet = mgdVar.f;
        if (animatorSet != null) {
            animatorSet.cancel();
            mgdVar.f = null;
        }
        float f3 = 1.0f;
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            mgdVar.f = animatorSet2;
            if (z) {
                f2 = 0.8875f;
            } else {
                f2 = 1.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(gd0Var, "scaleX", f2);
            if (z) {
                f3 = 0.8875f;
            }
            animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(gd0Var, "scaleY", f3));
            mgdVar.f.setDuration(200L);
            mgdVar.f.addListener(new tsa((byte) 14, mgdVar, z));
            mgdVar.f.start();
        } else {
            if (z) {
                f = 0.8875f;
            } else {
                f = 1.0f;
            }
            gd0Var.setScaleX(f);
            if (z) {
                f3 = 0.8875f;
            }
            gd0Var.setScaleY(f3);
        }
        mgdVar.invalidate();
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
            mgd[] mgdVarArr = this.c;
            if (i3 < mgdVarArr.length) {
                s2d s2dVar = null;
                if ((!z && !z2) || (i3 != 0 && i3 != i - 1)) {
                    mgdVarArr[i3].setOutlineProvider(null);
                    z5 = z;
                    z6 = z2;
                } else {
                    mgd mgdVar = mgdVarArr[i3];
                    int M = cm.M(16.0f);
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
                    tj tjVar = t2d.a;
                    if ((!z3 && !z4) || (!z && !z2)) {
                        z5 = z;
                        z6 = z2;
                    } else {
                        z5 = z;
                        z6 = z2;
                        s2dVar = new s2d(M, z3, z5, z4, z6);
                    }
                    mgdVar.setOutlineProvider(s2dVar);
                }
                mgd mgdVar2 = mgdVarArr[i3];
                if (i3 < i) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                mgdVar2.setVisibility(i2);
                mgdVarArr[i3].clearAnimation();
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
        mgd[] mgdVarArr = this.c;
        if (obj == null) {
            mgdVarArr[i2].setVisibility(8);
            mgdVarArr[i2].clearAnimation();
            return;
        }
        mgdVarArr[i2].setVisibility(0);
        mgdVarArr[i2].a(obj, obj2);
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
        int M = cm.M(12.0f);
        if (this.e) {
            i5 = cm.M(12.0f);
        } else {
            i5 = 0;
        }
        for (int i6 = 0; i6 < this.d; i6++) {
            mgd[] mgdVarArr = this.c;
            int measuredWidth = mgdVarArr[i6].getMeasuredWidth();
            mgd mgdVar = mgdVarArr[i6];
            mgdVar.layout(M, i5, M + measuredWidth, mgdVar.getMeasuredHeight() + i5);
            M = le9.w(3.0f, measuredWidth, M);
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
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.a, 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(3.0f) + this.a, 1073741824));
            setPadding(0, 0, 0, cm.M(3.0f));
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int M2 = size - cm.M(fr1.i(this.d, 1, 3, 24));
        int i6 = M2 / this.d;
        boolean z = this.h;
        if (z && !z && !z) {
            M = i6;
        } else {
            M = cm.M(180.0f);
        }
        if (this.e) {
            i3 = cm.M(12.0f);
        } else {
            i3 = 0;
        }
        int i7 = i3 + M;
        if (this.f) {
            f = 12.0f;
        }
        setMeasuredDimension(size, cm.M(f) + i7);
        while (true) {
            byte b = this.d;
            if (i5 < b) {
                mgd mgdVar = this.c[i5];
                if (i5 == b - 1) {
                    i4 = M2;
                } else {
                    i4 = i6;
                }
                mgdVar.measure(View.MeasureSpec.makeMeasureSpec(i4, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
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
            this.s.setColor(j6c.v0(null, j6c.ui, false));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
