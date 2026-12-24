package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.Serializable;
import java.util.HashSet;
public final class ha4 extends LinearLayout implements e8c {
    public final h8c a;
    public final FrameLayout[] b;
    public final yg0[] c;
    public final FrameLayout[] d;
    public final FrameLayout[] e;
    public final float[] f;
    public final int[] h;
    public kyc n;
    public htc r;
    public int s;
    public ValueAnimator w;
    public int x;
    public static final int[] y = {2131624310, 2131624308, 2131624309};
    public static final int[] H = {2131743431, 2131743432, 2131743428};

    public ha4(Context context, h8c h8cVar) {
        super(context);
        int i = 3;
        this.b = new FrameLayout[3];
        this.c = new yg0[3];
        this.d = new FrameLayout[3];
        this.e = new FrameLayout[3];
        this.f = new float[3];
        this.h = new int[3];
        int i2 = -1;
        this.s = -1;
        this.a = h8cVar;
        ?? r5 = 0;
        setOrientation(0);
        setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        setClipChildren(false);
        int i3 = 0;
        while (i3 < i) {
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setClipChildren(r5);
            anf.b(frameLayout, 0.05f, 1.25f);
            frameLayout.setOnClickListener(new v0(this, i3, (byte) 6));
            addView(frameLayout, mgf.p(r5, i2, 1.0f, 119));
            this.b[i3] = frameLayout;
            yg0 yg0Var = new yg0(context);
            yg0Var.setImageDrawable(new vj9(y[i3], cn.M(160.0f), cn.M(160.0f)));
            frameLayout.addView(yg0Var, mgf.d(160, 160.0f, 49, 0.0f, 12.0f, 0.0f, 0.0f));
            this.c[i3] = yg0Var;
            FrameLayout frameLayout2 = new FrameLayout(context);
            TextView b = lpf.b(context, 14.0f, l8c.t6, true, null);
            int[] iArr = H;
            b.setText(xo6.M0(iArr[i3], null));
            b.setSingleLine();
            b.setPadding(cn.M(10.0f), r5, cn.M(10.0f), r5);
            frameLayout2.addView(b, mgf.e(-2, -2, 17));
            FrameLayout frameLayout3 = new FrameLayout(context);
            frameLayout3.setPadding(cn.M(10.0f), r5, cn.M(10.0f), r5);
            int M = cn.M(13.0f);
            int i4 = l8c.xi;
            ShapeDrawable Z = l8c.Z(M, l8c.u0(i4, h8cVar));
            j9c M2 = n9c.M(i4);
            frameLayout3.setBackground(Z);
            n9c.j(frameLayout3, Z, M2, null, h8cVar);
            frameLayout2.addView(frameLayout3, mgf.e(-2, 26, 17));
            TextView b2 = lpf.b(context, 14.0f, l8c.a6, true, null);
            b2.setText(xo6.M0(iArr[i3], null));
            b2.setSingleLine();
            frameLayout3.addView(b2, mgf.e(-2, -2, 17));
            frameLayout.addView(frameLayout2, mgf.e(-2, 26, 49));
            this.d[i3] = frameLayout2;
            this.e[i3] = frameLayout3;
            i3++;
            i = 3;
            i2 = -1;
            r5 = 0;
        }
        boolean z = r5;
        b(z ? 1 : 0, z);
    }

    public final void a() {
        for (int i = 0; i < 3; i++) {
            int i2 = l8c.w6;
            h8c h8cVar = this.a;
            int f = or2.f(this.f[i], l8c.u0(i2, h8cVar), l8c.u0(l8c.xi, h8cVar));
            int[] iArr = this.h;
            if (f != iArr[i]) {
                iArr[i] = f;
                yg0[] yg0VarArr = this.c;
                yg0VarArr[i].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
                yg0VarArr[i].invalidate();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.w6));
    }

    public final void b(int i, boolean z) {
        float f;
        if (this.s != i) {
            this.s = i;
            ValueAnimator valueAnimator = this.w;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.w = null;
            }
            int i2 = 0;
            while (true) {
                float f2 = 1.0f;
                if (i2 >= 3) {
                    break;
                }
                if (i2 != i) {
                    f2 = 0.0f;
                }
                FrameLayout[] frameLayoutArr = this.e;
                if (z) {
                    j19.u(frameLayoutArr[i2].animate().scaleX(f2).scaleY(f2).alpha(f2), m93.h, 320L);
                } else {
                    frameLayoutArr[i2].animate().cancel();
                    frameLayoutArr[i2].setScaleX(f2);
                    frameLayoutArr[i2].setScaleY(f2);
                    frameLayoutArr[i2].setAlpha(f2);
                }
                i2++;
            }
            float[] fArr = this.f;
            if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.w = ofFloat;
                ofFloat.addUpdateListener(new fa4(this, (Serializable) ((float[]) fArr.clone()), i, (byte) 0));
                this.w.addListener(new zi2(this, (byte) 24));
                this.w.setInterpolator(m93.h);
                this.w.setDuration(320L);
                this.w.start();
            } else {
                for (int i3 = 0; i3 < 3; i3++) {
                    if (i3 == i) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    fArr[i3] = f;
                }
                a();
            }
            vj9 x = this.c[i].getImageReceiver().x();
            if (x != null) {
                if (x.p() > 0.8f) {
                    x.P(false, 0.0f);
                }
                x.D(true);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int max = Math.max(cn.M(48.0f), Math.min(cn.M(160.0f), (int) (((((size - getPaddingLeft()) - getPaddingRight()) / 3) - cn.M(8.0f)) / 0.61f)));
        if (max != this.x) {
            this.x = max;
            for (int i3 = 0; i3 < 3; i3++) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c[i3].getLayoutParams();
                layoutParams.height = max;
                layoutParams.width = max;
                ((FrameLayout.LayoutParams) this.d[i3].getLayoutParams()).topMargin = cn.M(22.0f) + max;
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(66.0f) + max, 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            ValueAnimator valueAnimator = this.w;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                return;
            }
            a();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
