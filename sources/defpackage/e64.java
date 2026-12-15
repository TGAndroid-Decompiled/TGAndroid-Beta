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
public final class e64 extends LinearLayout implements oxb {
    public final rxb a;
    public final FrameLayout[] b;
    public final mf0[] c;
    public final FrameLayout[] d;
    public final FrameLayout[] e;
    public final float[] f;
    public final int[] h;
    public qmc n;
    public zhc r;
    public int s;
    public ValueAnimator w;
    public int x;
    public static final int[] y = {2131624296, 2131624294, 2131624295};
    public static final int[] E = {2131743543, 2131743544, 2131743540};

    public e64(Context context, rxb rxbVar) {
        super(context);
        int i = 3;
        this.b = new FrameLayout[3];
        this.c = new mf0[3];
        this.d = new FrameLayout[3];
        this.e = new FrameLayout[3];
        this.f = new float[3];
        this.h = new int[3];
        int i2 = -1;
        this.s = -1;
        this.a = rxbVar;
        ?? r5 = 0;
        setOrientation(0);
        setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        setClipChildren(false);
        int i3 = 0;
        while (i3 < i) {
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setClipChildren(r5);
            h9f.b(frameLayout, 0.05f, 1.25f);
            frameLayout.setOnClickListener(new w0(this, i3, (byte) 6));
            addView(frameLayout, x2f.p(r5, i2, 1.0f, 119));
            this.b[i3] = frameLayout;
            mf0 mf0Var = new mf0(context);
            mf0Var.setImageDrawable(new ab9(y[i3], bm.M(160.0f), bm.M(160.0f)));
            frameLayout.addView(mf0Var, x2f.d(160, 160.0f, 49, 0.0f, 12.0f, 0.0f, 0.0f));
            this.c[i3] = mf0Var;
            FrameLayout frameLayout2 = new FrameLayout(context);
            TextView b = abf.b(context, 14.0f, vxb.t6, true, null);
            int[] iArr = E;
            b.setText(fi6.M0(iArr[i3], null));
            b.setSingleLine();
            b.setPadding(bm.M(10.0f), r5, bm.M(10.0f), r5);
            frameLayout2.addView(b, x2f.e(-2, -2, 17));
            FrameLayout frameLayout3 = new FrameLayout(context);
            frameLayout3.setPadding(bm.M(10.0f), r5, bm.M(10.0f), r5);
            int M = bm.M(13.0f);
            int i4 = vxb.xi;
            ShapeDrawable Y = vxb.Y(M, vxb.u0(i4, rxbVar));
            tyb M2 = xyb.M(i4);
            frameLayout3.setBackground(Y);
            xyb.j(frameLayout3, Y, M2, null, rxbVar);
            frameLayout2.addView(frameLayout3, x2f.e(-2, 26, 17));
            TextView b2 = abf.b(context, 14.0f, vxb.a6, true, null);
            b2.setText(fi6.M0(iArr[i3], null));
            b2.setSingleLine();
            frameLayout3.addView(b2, x2f.e(-2, -2, 17));
            frameLayout.addView(frameLayout2, x2f.e(-2, 26, 49));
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
            int i2 = vxb.w6;
            rxb rxbVar = this.a;
            int f = hp2.f(this.f[i], vxb.u0(i2, rxbVar), vxb.u0(vxb.xi, rxbVar));
            int[] iArr = this.h;
            if (f != iArr[i]) {
                iArr[i] = f;
                mf0[] mf0VarArr = this.c;
                mf0VarArr[i].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
                mf0VarArr[i].invalidate();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.w6));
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
                    zs8.u(frameLayoutArr[i2].animate().scaleX(f2).scaleY(f2).alpha(f2), f73.h, 320L);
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
                ofFloat.addUpdateListener(new c64(this, (Serializable) ((float[]) fArr.clone()), i, (byte) 0));
                this.w.addListener(new zi2(this, (byte) 21));
                this.w.setInterpolator(f73.h);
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
            ab9 y2 = this.c[i].getImageReceiver().y();
            if (y2 != null) {
                if (y2.p() > 0.8f) {
                    y2.P(false, 0.0f);
                }
                y2.D(true);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int max = Math.max(bm.M(48.0f), Math.min(bm.M(160.0f), (int) (((((size - getPaddingLeft()) - getPaddingRight()) / 3) - bm.M(8.0f)) / 0.61f)));
        if (max != this.x) {
            this.x = max;
            for (int i3 = 0; i3 < 3; i3++) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c[i3].getLayoutParams();
                layoutParams.height = max;
                layoutParams.width = max;
                ((FrameLayout.LayoutParams) this.d[i3].getLayoutParams()).topMargin = bm.M(22.0f) + max;
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(66.0f) + max, 1073741824));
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
            zf4.g(e, true);
        }
    }
}
