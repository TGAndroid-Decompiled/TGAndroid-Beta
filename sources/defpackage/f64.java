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
public final class f64 extends LinearLayout implements h0c {
    public final k0c a;
    public final FrameLayout[] b;
    public final mf0[] c;
    public final FrameLayout[] d;
    public final FrameLayout[] e;
    public final float[] f;
    public final int[] h;
    public cqc n;
    public ykc r;
    public int s;
    public ValueAnimator w;
    public int x;
    public static final int[] y = {2131624297, 2131624295, 2131624296};
    public static final int[] E = {2131743462, 2131743463, 2131743459};

    public f64(Context context, k0c k0cVar) {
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
        this.a = k0cVar;
        ?? r5 = 0;
        setOrientation(0);
        setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        setClipChildren(false);
        int i3 = 0;
        while (i3 < i) {
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setClipChildren(r5);
            cdf.b(frameLayout, 0.05f, 1.25f);
            frameLayout.setOnClickListener(new w0(this, i3, (byte) 6));
            addView(frameLayout, o6f.p(r5, i2, 1.0f, 119));
            this.b[i3] = frameLayout;
            mf0 mf0Var = new mf0(context);
            mf0Var.setImageDrawable(new cd9(y[i3], bm.M(160.0f), bm.M(160.0f)));
            frameLayout.addView(mf0Var, o6f.d(160, 160.0f, 49, 0.0f, 12.0f, 0.0f, 0.0f));
            this.c[i3] = mf0Var;
            FrameLayout frameLayout2 = new FrameLayout(context);
            TextView b = tef.b(context, 14.0f, p0c.t6, true, null);
            int[] iArr = E;
            b.setText(wi6.M0(iArr[i3], null));
            b.setSingleLine();
            b.setPadding(bm.M(10.0f), r5, bm.M(10.0f), r5);
            frameLayout2.addView(b, o6f.e(-2, -2, 17));
            FrameLayout frameLayout3 = new FrameLayout(context);
            frameLayout3.setPadding(bm.M(10.0f), r5, bm.M(10.0f), r5);
            int M = bm.M(13.0f);
            int i4 = p0c.xi;
            ShapeDrawable Z = p0c.Z(M, p0c.u0(i4, k0cVar));
            n1c M2 = r1c.M(i4);
            frameLayout3.setBackground(Z);
            r1c.j(frameLayout3, Z, M2, null, k0cVar);
            frameLayout2.addView(frameLayout3, o6f.e(-2, 26, 17));
            TextView b2 = tef.b(context, 14.0f, p0c.a6, true, null);
            b2.setText(wi6.M0(iArr[i3], null));
            b2.setSingleLine();
            frameLayout3.addView(b2, o6f.e(-2, -2, 17));
            frameLayout.addView(frameLayout2, o6f.e(-2, 26, 49));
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
            int i2 = p0c.w6;
            k0c k0cVar = this.a;
            int f = fp2.f(this.f[i], p0c.u0(i2, k0cVar), p0c.u0(p0c.xi, k0cVar));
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
        hashSet.add(Integer.valueOf(p0c.w6));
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
                    vu8.u(frameLayoutArr[i2].animate().scaleX(f2).scaleY(f2).alpha(f2), a73.h, 320L);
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
                ofFloat.addUpdateListener(new d64(this, (Serializable) ((float[]) fArr.clone()), i, (byte) 0));
                this.w.addListener(new zi2(this, (byte) 21));
                this.w.setInterpolator(a73.h);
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
            cd9 x = this.c[i].getImageReceiver().x();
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
