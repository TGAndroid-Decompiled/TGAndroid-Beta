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
public final class a94 extends LinearLayout implements c6c {
    public final f6c a;
    public final FrameLayout[] b;
    public final xf0[] c;
    public final FrameLayout[] d;
    public final FrameLayout[] e;
    public final float[] f;
    public final int[] h;
    public yvc n;
    public zqc r;
    public int s;
    public ValueAnimator w;
    public int x;
    public static final int[] y = {2131624309, 2131624307, 2131624308};
    public static final int[] H = {2131743507, 2131743508, 2131743504};

    public a94(Context context, f6c f6cVar) {
        super(context);
        int i = 3;
        this.b = new FrameLayout[3];
        this.c = new xf0[3];
        this.d = new FrameLayout[3];
        this.e = new FrameLayout[3];
        this.f = new float[3];
        this.h = new int[3];
        int i2 = -1;
        this.s = -1;
        this.a = f6cVar;
        ?? r5 = 0;
        setOrientation(0);
        setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        setClipChildren(false);
        int i3 = 0;
        while (i3 < i) {
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setClipChildren(r5);
            nkf.b(frameLayout, 0.05f, 1.25f);
            frameLayout.setOnClickListener(new v0(this, i3, (byte) 6));
            addView(frameLayout, zdf.p(r5, i2, 1.0f, 119));
            this.b[i3] = frameLayout;
            xf0 xf0Var = new xf0(context);
            xf0Var.setImageDrawable(new bi9(y[i3], cm.M(160.0f), cm.M(160.0f)));
            frameLayout.addView(xf0Var, zdf.d(160, 160.0f, 49, 0.0f, 12.0f, 0.0f, 0.0f));
            this.c[i3] = xf0Var;
            FrameLayout frameLayout2 = new FrameLayout(context);
            TextView b = ymf.b(context, 14.0f, j6c.t6, true, null);
            int[] iArr = H;
            b.setText(on6.M0(iArr[i3], null));
            b.setSingleLine();
            b.setPadding(cm.M(10.0f), r5, cm.M(10.0f), r5);
            frameLayout2.addView(b, zdf.e(-2, -2, 17));
            FrameLayout frameLayout3 = new FrameLayout(context);
            frameLayout3.setPadding(cm.M(10.0f), r5, cm.M(10.0f), r5);
            int M = cm.M(13.0f);
            int i4 = j6c.xi;
            ShapeDrawable Y = j6c.Y(M, j6c.u0(i4, f6cVar));
            i7c M2 = m7c.M(i4);
            frameLayout3.setBackground(Y);
            m7c.j(frameLayout3, Y, M2, null, f6cVar);
            frameLayout2.addView(frameLayout3, zdf.e(-2, 26, 17));
            TextView b2 = ymf.b(context, 14.0f, j6c.a6, true, null);
            b2.setText(on6.M0(iArr[i3], null));
            b2.setSingleLine();
            frameLayout3.addView(b2, zdf.e(-2, -2, 17));
            frameLayout.addView(frameLayout2, zdf.e(-2, 26, 49));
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
            int i2 = j6c.w6;
            f6c f6cVar = this.a;
            int f = lq2.f(this.f[i], j6c.u0(i2, f6cVar), j6c.u0(j6c.xi, f6cVar));
            int[] iArr = this.h;
            if (f != iArr[i]) {
                iArr[i] = f;
                xf0[] xf0VarArr = this.c;
                xf0VarArr[i].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
                xf0VarArr[i].invalidate();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.w6));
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
                    wz8.u(frameLayoutArr[i2].animate().scaleX(f2).scaleY(f2).alpha(f2), i83.h, 320L);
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
                ofFloat.addUpdateListener(new y84(this, (Serializable) ((float[]) fArr.clone()), i, (byte) 0));
                this.w.addListener(new bk2(this, (byte) 22));
                this.w.setInterpolator(i83.h);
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
            bi9 x = this.c[i].getImageReceiver().x();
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
        int max = Math.max(cm.M(48.0f), Math.min(cm.M(160.0f), (int) (((((size - getPaddingLeft()) - getPaddingRight()) / 3) - cm.M(8.0f)) / 0.61f)));
        if (max != this.x) {
            this.x = max;
            for (int i3 = 0; i3 < 3; i3++) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c[i3].getLayoutParams();
                layoutParams.height = max;
                layoutParams.width = max;
                ((FrameLayout.LayoutParams) this.d[i3].getLayoutParams()).topMargin = cm.M(22.0f) + max;
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(66.0f) + max, 1073741824));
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
            pj4.g(e, true);
        }
    }
}
