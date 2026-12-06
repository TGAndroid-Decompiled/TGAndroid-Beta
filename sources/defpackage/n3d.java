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
public abstract class n3d extends FrameLayout implements kvb {
    public int a;
    public boolean b;
    public final m3d[] c;
    public byte d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final Paint n;
    public final Paint r;
    public final Paint s;
    public final Drawable w;

    public n3d(Context context, int i) {
        super(context);
        this.b = true;
        this.d = (byte) 3;
        this.c = new m3d[i];
        final int i2 = 0;
        while (true) {
            m3d[] m3dVarArr = this.c;
            if (i2 < m3dVarArr.length) {
                final m3d m3dVar = new m3d(this, context);
                m3dVarArr[i2] = m3dVar;
                m3dVar.setClipToOutline(true);
                addView(m3dVar);
                m3dVar.setOnClickListener(new oe(this, m3dVar, i2, (byte) 22));
                m3dVar.setOnLongClickListener(new View.OnLongClickListener() {
                    @Override
                    public final boolean onLongClick(View view) {
                        int i3 = i2;
                        return n3d.this.b(m3dVar.h, i3);
                    }
                });
                i2++;
            } else {
                Paint paint = new Paint();
                this.n = paint;
                paint.setColor(855638016);
                this.r = new Paint(1);
                this.w = f10.e(context, 2131230883);
                Paint paint2 = new Paint();
                this.s = paint2;
                paint2.setColor(svb.x0(null, svb.Ai, false));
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
        m3d m3dVar = this.c[i];
        pc0 pc0Var = m3dVar.a;
        CheckBox checkBox = m3dVar.c;
        if (checkBox.getVisibility() != 0) {
            checkBox.setVisibility(0);
        }
        checkBox.b(z, z2);
        AnimatorSet animatorSet = m3dVar.f;
        if (animatorSet != null) {
            animatorSet.cancel();
            m3dVar.f = null;
        }
        float f3 = 1.0f;
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            m3dVar.f = animatorSet2;
            if (z) {
                f2 = 0.8875f;
            } else {
                f2 = 1.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(pc0Var, "scaleX", f2);
            if (z) {
                f3 = 0.8875f;
            }
            animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(pc0Var, "scaleY", f3));
            m3dVar.f.setDuration(200L);
            m3dVar.f.addListener(new m8a((byte) 16, m3dVar, z));
            m3dVar.f.start();
        } else {
            if (z) {
                f = 0.8875f;
            } else {
                f = 1.0f;
            }
            pc0Var.setScaleX(f);
            if (z) {
                f3 = 0.8875f;
            }
            pc0Var.setScaleY(f3);
        }
        m3dVar.invalidate();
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
            m3d[] m3dVarArr = this.c;
            if (i3 < m3dVarArr.length) {
                vpc vpcVar = null;
                if ((!z && !z2) || (i3 != 0 && i3 != i - 1)) {
                    m3dVarArr[i3].setOutlineProvider(null);
                    z5 = z;
                    z6 = z2;
                } else {
                    m3d m3dVar = m3dVarArr[i3];
                    int M = ul.M(16.0f);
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
                    mj mjVar = wpc.a;
                    if ((!z3 && !z4) || (!z && !z2)) {
                        z5 = z;
                        z6 = z2;
                    } else {
                        z5 = z;
                        z6 = z2;
                        vpcVar = new vpc(M, z3, z5, z4, z6);
                    }
                    m3dVar.setOutlineProvider(vpcVar);
                }
                m3d m3dVar2 = m3dVarArr[i3];
                if (i3 < i) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                m3dVar2.setVisibility(i2);
                m3dVarArr[i3].clearAnimation();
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
        m3d[] m3dVarArr = this.c;
        if (obj == null) {
            m3dVarArr[i2].setVisibility(8);
            m3dVarArr[i2].clearAnimation();
            return;
        }
        m3dVarArr[i2].setVisibility(0);
        m3dVarArr[i2].a(obj, obj2);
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
        int M = ul.M(12.0f);
        if (this.e) {
            i5 = ul.M(12.0f);
        } else {
            i5 = 0;
        }
        for (int i6 = 0; i6 < this.d; i6++) {
            m3d[] m3dVarArr = this.c;
            int measuredWidth = m3dVarArr[i6].getMeasuredWidth();
            m3d m3dVar = m3dVarArr[i6];
            m3dVar.layout(M, i5, M + measuredWidth, m3dVar.getMeasuredHeight() + i5);
            M = to9.w(3.0f, measuredWidth, M);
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
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.a, 1073741824), er8.B(3.0f, this.a, 1073741824));
            setPadding(0, 0, 0, ul.M(3.0f));
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int M2 = size - ul.M(iq1.j(this.d, 1, 3, 24));
        int i6 = M2 / this.d;
        boolean z = this.h;
        if (z && !z && !z) {
            M = i6;
        } else {
            M = ul.M(180.0f);
        }
        if (this.e) {
            i3 = ul.M(12.0f);
        } else {
            i3 = 0;
        }
        int i7 = i3 + M;
        if (this.f) {
            f = 12.0f;
        }
        setMeasuredDimension(size, ul.M(f) + i7);
        while (true) {
            byte b = this.d;
            if (i5 < b) {
                m3d m3dVar = this.c[i5];
                if (i5 == b - 1) {
                    i4 = M2;
                } else {
                    i4 = i6;
                }
                m3dVar.measure(View.MeasureSpec.makeMeasureSpec(i4, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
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
            this.s.setColor(svb.x0(null, svb.Ai, false));
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
