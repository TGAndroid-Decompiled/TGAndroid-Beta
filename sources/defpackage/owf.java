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
public abstract class owf extends FrameLayout implements rle {
    public int a;
    public boolean b;
    public final nwf[] c;
    public byte d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final Paint n;
    public final Paint r;
    public final Paint s;
    public final Drawable w;

    public owf(Context context, int i) {
        super(context);
        this.b = true;
        this.d = (byte) 3;
        this.c = new nwf[i];
        final int i2 = 0;
        while (true) {
            nwf[] nwfVarArr = this.c;
            if (i2 < nwfVarArr.length) {
                final nwf nwfVar = new nwf(this, context);
                nwfVarArr[i2] = nwfVar;
                nwfVar.setClipToOutline(true);
                addView(nwfVar);
                nwfVar.setOnClickListener(new yf(this, nwfVar, i2, (byte) 22));
                nwfVar.setOnLongClickListener(new View.OnLongClickListener() {
                    @Override
                    public final boolean onLongClick(View view) {
                        int i3 = i2;
                        return owf.this.b(nwfVar.h, i3);
                    }
                });
                i2++;
            } else {
                Paint paint = new Paint();
                this.n = paint;
                paint.setColor(855638016);
                this.r = new Paint(1);
                this.w = h50.e(context, 2131230884);
                Paint paint2 = new Paint();
                this.s = paint2;
                paint2.setColor(yle.v0(null, yle.ui, false));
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
        nwf nwfVar = this.c[i];
        od0 od0Var = nwfVar.a;
        CheckBox checkBox = nwfVar.c;
        if (checkBox.getVisibility() != 0) {
            checkBox.setVisibility(0);
        }
        checkBox.b(z, z2);
        AnimatorSet animatorSet = nwfVar.f;
        if (animatorSet != null) {
            animatorSet.cancel();
            nwfVar.f = null;
        }
        float f3 = 1.0f;
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            nwfVar.f = animatorSet2;
            if (z) {
                f2 = 0.8875f;
            } else {
                f2 = 1.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(od0Var, "scaleX", f2);
            if (z) {
                f3 = 0.8875f;
            }
            animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(od0Var, "scaleY", f3));
            nwfVar.f.setDuration(200L);
            nwfVar.f.addListener(new uqa(nwfVar, z, (byte) 13));
            nwfVar.f.start();
        } else {
            if (z) {
                f = 0.8875f;
            } else {
                f = 1.0f;
            }
            od0Var.setScaleX(f);
            if (z) {
                f3 = 0.8875f;
            }
            od0Var.setScaleY(f3);
        }
        nwfVar.invalidate();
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
            nwf[] nwfVarArr = this.c;
            if (i3 < nwfVarArr.length) {
                tif tifVar = null;
                if ((!z && !z2) || (i3 != 0 && i3 != i - 1)) {
                    nwfVarArr[i3].setOutlineProvider(null);
                    z5 = z;
                    z6 = z2;
                } else {
                    nwf nwfVar = nwfVarArr[i3];
                    int M = nm.M(16.0f);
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
                    hk hkVar = uif.a;
                    if ((!z3 && !z4) || (!z && !z2)) {
                        z5 = z;
                        z6 = z2;
                    } else {
                        z5 = z;
                        z6 = z2;
                        tifVar = new tif(M, z3, z5, z4, z6);
                    }
                    nwfVar.setOutlineProvider(tifVar);
                }
                nwf nwfVar2 = nwfVarArr[i3];
                if (i3 < i) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                nwfVar2.setVisibility(i2);
                nwfVarArr[i3].clearAnimation();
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
        nwf[] nwfVarArr = this.c;
        if (obj == null) {
            nwfVarArr[i2].setVisibility(8);
            nwfVarArr[i2].clearAnimation();
            return;
        }
        nwfVarArr[i2].setVisibility(0);
        nwfVarArr[i2].a(obj, obj2);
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
        int M = nm.M(12.0f);
        if (this.e) {
            i5 = nm.M(12.0f);
        } else {
            i5 = 0;
        }
        for (int i6 = 0; i6 < this.d; i6++) {
            nwf[] nwfVarArr = this.c;
            int measuredWidth = nwfVarArr[i6].getMeasuredWidth();
            nwf nwfVar = nwfVarArr[i6];
            nwfVar.layout(M, i5, M + measuredWidth, nwfVar.getMeasuredHeight() + i5);
            M = y69.v(3.0f, measuredWidth, M);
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
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.a, 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(3.0f) + this.a, 1073741824));
            setPadding(0, 0, 0, nm.M(3.0f));
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int M2 = size - nm.M(oq1.i(this.d, 1, 3, 24));
        int i6 = M2 / this.d;
        boolean z = this.h;
        if (z && !z && !z) {
            M = i6;
        } else {
            M = nm.M(180.0f);
        }
        if (this.e) {
            i3 = nm.M(12.0f);
        } else {
            i3 = 0;
        }
        int i7 = i3 + M;
        if (this.f) {
            f = 12.0f;
        }
        setMeasuredDimension(size, nm.M(f) + i7);
        while (true) {
            byte b = this.d;
            if (i5 < b) {
                nwf nwfVar = this.c[i5];
                if (i5 == b - 1) {
                    i4 = M2;
                } else {
                    i4 = i6;
                }
                nwfVar.measure(View.MeasureSpec.makeMeasureSpec(i4, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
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
            this.s.setColor(yle.v0(null, yle.ui, false));
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
