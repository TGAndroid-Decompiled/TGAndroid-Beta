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
public final class o44 extends LinearLayout implements tue {
    public final wue a;
    public final FrameLayout[] b;
    public final wf0[] c;
    public final FrameLayout[] d;
    public final FrameLayout[] e;
    public final float[] f;
    public final int[] h;
    public yjf n;
    public aff r;
    public int s;
    public ValueAnimator w;
    public int x;
    public static final int[] y = {2131624310, 2131624308, 2131624309};
    public static final int[] H = {2131743398, 2131743399, 2131743395};

    public o44(Context context, wue wueVar) {
        super(context);
        int i = 3;
        this.b = new FrameLayout[3];
        this.c = new wf0[3];
        this.d = new FrameLayout[3];
        this.e = new FrameLayout[3];
        this.f = new float[3];
        this.h = new int[3];
        int i2 = -1;
        this.s = -1;
        this.a = wueVar;
        ?? r5 = 0;
        setOrientation(0);
        setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        setClipChildren(false);
        int i3 = 0;
        while (i3 < i) {
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setClipChildren(r5);
            u8i.b(frameLayout, 0.05f, 1.25f);
            frameLayout.setOnClickListener(new v0(this, i3, (byte) 6));
            addView(frameLayout, g2i.p(r5, i2, 1.0f, 119));
            this.b[i3] = frameLayout;
            wf0 wf0Var = new wf0(context);
            wf0Var.setImageDrawable(new a79(y[i3], pm.M(160.0f), pm.M(160.0f)));
            frameLayout.addView(wf0Var, g2i.d(160, 160.0f, 49, 0.0f, 12.0f, 0.0f, 0.0f));
            this.c[i3] = wf0Var;
            FrameLayout frameLayout2 = new FrameLayout(context);
            TextView b = nci.b(context, 14.0f, ave.t6, true, null);
            int[] iArr = H;
            b.setText(rf6.M0(iArr[i3], null));
            b.setSingleLine();
            b.setPadding(pm.M(10.0f), r5, pm.M(10.0f), r5);
            frameLayout2.addView(b, g2i.e(-2, -2, 17));
            FrameLayout frameLayout3 = new FrameLayout(context);
            frameLayout3.setPadding(pm.M(10.0f), r5, pm.M(10.0f), r5);
            int M = pm.M(13.0f);
            int i4 = ave.xi;
            ShapeDrawable Z = ave.Z(M, ave.u0(i4, wueVar));
            xve M2 = bwe.M(i4);
            frameLayout3.setBackground(Z);
            bwe.j(frameLayout3, Z, M2, null, wueVar);
            frameLayout2.addView(frameLayout3, g2i.e(-2, 26, 17));
            TextView b2 = nci.b(context, 14.0f, ave.a6, true, null);
            b2.setText(rf6.M0(iArr[i3], null));
            b2.setSingleLine();
            frameLayout3.addView(b2, g2i.e(-2, -2, 17));
            frameLayout.addView(frameLayout2, g2i.e(-2, 26, 49));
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
            int i2 = ave.w6;
            wue wueVar = this.a;
            int f = en2.f(this.f[i], ave.u0(i2, wueVar), ave.u0(ave.xi, wueVar));
            int[] iArr = this.h;
            if (f != iArr[i]) {
                iArr[i] = f;
                wf0[] wf0VarArr = this.c;
                wf0VarArr[i].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
                wf0VarArr[i].invalidate();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.w6));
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
                    qp8.u(frameLayoutArr[i2].animate().scaleX(f2).scaleY(f2).alpha(f2), t43.h, 320L);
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
                ofFloat.addUpdateListener(new m44(this, (Serializable) ((float[]) fArr.clone()), i, (byte) 0));
                this.w.addListener(new qf2(this, (byte) 23));
                this.w.setInterpolator(t43.h);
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
            a79 x = this.c[i].getImageReceiver().x();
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
        int max = Math.max(pm.M(48.0f), Math.min(pm.M(160.0f), (int) (((((size - getPaddingLeft()) - getPaddingRight()) / 3) - pm.M(8.0f)) / 0.61f)));
        if (max != this.x) {
            this.x = max;
            for (int i3 = 0; i3 < 3; i3++) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c[i3].getLayoutParams();
                layoutParams.height = max;
                layoutParams.width = max;
                ((FrameLayout.LayoutParams) this.d[i3].getLayoutParams()).topMargin = pm.M(22.0f) + max;
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(66.0f) + max, 1073741824));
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
            qe4.g(e, true);
        }
    }
}
