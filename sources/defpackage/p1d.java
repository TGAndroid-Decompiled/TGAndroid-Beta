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
public abstract class p1d extends FrameLayout implements otb {
    public int a;
    public boolean b;
    public final o1d[] c;
    public byte d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final Paint n;
    public final Paint r;
    public final Paint s;
    public final Drawable w;

    public p1d(Context context, int i) {
        super(context);
        this.b = true;
        this.d = (byte) 3;
        this.c = new o1d[i];
        final int i2 = 0;
        while (true) {
            o1d[] o1dVarArr = this.c;
            if (i2 < o1dVarArr.length) {
                final o1d o1dVar = new o1d(this, context);
                o1dVarArr[i2] = o1dVar;
                o1dVar.setClipToOutline(true);
                addView(o1dVar);
                o1dVar.setOnClickListener(new he(this, o1dVar, i2, (byte) 22));
                o1dVar.setOnLongClickListener(new View.OnLongClickListener() {
                    @Override
                    public final boolean onLongClick(View view) {
                        int i3 = i2;
                        return p1d.this.b(o1dVar.h, i3);
                    }
                });
                i2++;
            } else {
                Paint paint = new Paint();
                this.n = paint;
                paint.setColor(855638016);
                this.r = new Paint(1);
                this.w = z00.e(context, 2131230883);
                Paint paint2 = new Paint();
                this.s = paint2;
                paint2.setColor(wtb.w0(null, wtb.Ci, false));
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
        o1d o1dVar = this.c[i];
        jc0 jc0Var = o1dVar.a;
        CheckBox checkBox = o1dVar.c;
        if (checkBox.getVisibility() != 0) {
            checkBox.setVisibility(0);
        }
        checkBox.b(z, z2);
        AnimatorSet animatorSet = o1dVar.f;
        if (animatorSet != null) {
            animatorSet.cancel();
            o1dVar.f = null;
        }
        float f3 = 1.0f;
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            o1dVar.f = animatorSet2;
            if (z) {
                f2 = 0.8875f;
            } else {
                f2 = 1.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(jc0Var, "scaleX", f2);
            if (z) {
                f3 = 0.8875f;
            }
            animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(jc0Var, "scaleY", f3));
            o1dVar.f.setDuration(200L);
            o1dVar.f.addListener(new s6a((byte) 16, o1dVar, z));
            o1dVar.f.start();
        } else {
            if (z) {
                f = 0.8875f;
            } else {
                f = 1.0f;
            }
            jc0Var.setScaleX(f);
            if (z) {
                f3 = 0.8875f;
            }
            jc0Var.setScaleY(f3);
        }
        o1dVar.invalidate();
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
            o1d[] o1dVarArr = this.c;
            if (i3 < o1dVarArr.length) {
                ync yncVar = null;
                if ((!z && !z2) || (i3 != 0 && i3 != i - 1)) {
                    o1dVarArr[i3].setOutlineProvider(null);
                    z5 = z;
                    z6 = z2;
                } else {
                    o1d o1dVar = o1dVarArr[i3];
                    int M = ol.M(16.0f);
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
                    fj fjVar = znc.a;
                    if ((!z3 && !z4) || (!z && !z2)) {
                        z5 = z;
                        z6 = z2;
                    } else {
                        z5 = z;
                        z6 = z2;
                        yncVar = new ync(M, z3, z5, z4, z6);
                    }
                    o1dVar.setOutlineProvider(yncVar);
                }
                o1d o1dVar2 = o1dVarArr[i3];
                if (i3 < i) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                o1dVar2.setVisibility(i2);
                o1dVarArr[i3].clearAnimation();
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
        o1d[] o1dVarArr = this.c;
        if (obj == null) {
            o1dVarArr[i2].setVisibility(8);
            o1dVarArr[i2].clearAnimation();
            return;
        }
        o1dVarArr[i2].setVisibility(0);
        o1dVarArr[i2].a(obj, obj2);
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
        int M = ol.M(12.0f);
        if (this.e) {
            i5 = ol.M(12.0f);
        } else {
            i5 = 0;
        }
        for (int i6 = 0; i6 < this.d; i6++) {
            o1d[] o1dVarArr = this.c;
            int measuredWidth = o1dVarArr[i6].getMeasuredWidth();
            o1d o1dVar = o1dVarArr[i6];
            o1dVar.layout(M, i5, M + measuredWidth, o1dVar.getMeasuredHeight() + i5);
            M = cn9.w(3.0f, measuredWidth, M);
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
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.a, 1073741824), np8.E(3.0f, this.a, 1073741824));
            setPadding(0, 0, 0, ol.M(3.0f));
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int M2 = size - ol.M(cq1.h(this.d, 1, 3, 24));
        int i6 = M2 / this.d;
        boolean z = this.h;
        if (z && !z && !z) {
            M = i6;
        } else {
            M = ol.M(180.0f);
        }
        if (this.e) {
            i3 = ol.M(12.0f);
        } else {
            i3 = 0;
        }
        int i7 = i3 + M;
        if (this.f) {
            f = 12.0f;
        }
        setMeasuredDimension(size, ol.M(f) + i7);
        while (true) {
            byte b = this.d;
            if (i5 < b) {
                o1d o1dVar = this.c[i5];
                if (i5 == b - 1) {
                    i4 = M2;
                } else {
                    i4 = i6;
                }
                o1dVar.measure(View.MeasureSpec.makeMeasureSpec(i4, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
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
            this.s.setColor(wtb.w0(null, wtb.Ci, false));
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
