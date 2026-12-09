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
public final class s54 extends LinearLayout implements fwb {
    public final iwb a;
    public final FrameLayout[] b;
    public final lf0[] c;
    public final FrameLayout[] d;
    public final FrameLayout[] e;
    public final float[] f;
    public final int[] h;
    public glc n;
    public sgc r;
    public int s;
    public ValueAnimator w;
    public int x;
    public static final int[] y = {2131624296, 2131624294, 2131624295};
    public static final int[] E = {2131743573, 2131743574, 2131743570};

    public s54(Context context, iwb iwbVar) {
        super(context);
        int i = 3;
        this.b = new FrameLayout[3];
        this.c = new lf0[3];
        this.d = new FrameLayout[3];
        this.e = new FrameLayout[3];
        this.f = new float[3];
        this.h = new int[3];
        int i2 = -1;
        this.s = -1;
        this.a = iwbVar;
        ?? r5 = 0;
        setOrientation(0);
        setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        setClipChildren(false);
        int i3 = 0;
        while (i3 < i) {
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setClipChildren(r5);
            w7f.b(frameLayout, 0.05f, 1.25f);
            frameLayout.setOnClickListener(new w0(this, i3, (byte) 6));
            addView(frameLayout, k1f.p(r5, i2, 1.0f, 119));
            this.b[i3] = frameLayout;
            lf0 lf0Var = new lf0(context);
            lf0Var.setImageDrawable(new ia9(y[i3], bm.M(160.0f), bm.M(160.0f)));
            frameLayout.addView(lf0Var, k1f.d(160, 160.0f, 49, 0.0f, 12.0f, 0.0f, 0.0f));
            this.c[i3] = lf0Var;
            FrameLayout frameLayout2 = new FrameLayout(context);
            TextView b = n9f.b(context, 14.0f, nwb.z6, true, null);
            int[] iArr = E;
            b.setText(kh6.M0(iArr[i3], null));
            b.setSingleLine();
            b.setPadding(bm.M(10.0f), r5, bm.M(10.0f), r5);
            frameLayout2.addView(b, k1f.e(-2, -2, 17));
            FrameLayout frameLayout3 = new FrameLayout(context);
            frameLayout3.setPadding(bm.M(10.0f), r5, bm.M(10.0f), r5);
            int M = bm.M(13.0f);
            int i4 = nwb.Di;
            ShapeDrawable b0 = nwb.b0(M, nwb.w0(i4, iwbVar));
            hxb M2 = lxb.M(i4);
            frameLayout3.setBackground(b0);
            lxb.j(frameLayout3, b0, M2, null, iwbVar);
            frameLayout2.addView(frameLayout3, k1f.e(-2, 26, 17));
            TextView b2 = n9f.b(context, 14.0f, nwb.g6, true, null);
            b2.setText(kh6.M0(iArr[i3], null));
            b2.setSingleLine();
            frameLayout3.addView(b2, k1f.e(-2, -2, 17));
            frameLayout.addView(frameLayout2, k1f.e(-2, 26, 49));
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
            int i2 = nwb.C6;
            iwb iwbVar = this.a;
            int f = vo2.f(this.f[i], nwb.w0(i2, iwbVar), nwb.w0(nwb.Di, iwbVar));
            int[] iArr = this.h;
            if (f != iArr[i]) {
                iArr[i] = f;
                lf0[] lf0VarArr = this.c;
                lf0VarArr[i].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
                lf0VarArr[i].invalidate();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.C6));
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
                    js8.t(frameLayoutArr[i2].animate().scaleX(f2).scaleY(f2).alpha(f2), t63.h, 320L);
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
                ofFloat.addUpdateListener(new q54(this, (Serializable) ((float[]) fArr.clone()), i, (byte) 0));
                this.w.addListener(new ni2(this, (byte) 21));
                this.w.setInterpolator(t63.h);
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
            ia9 y2 = this.c[i].getImageReceiver().y();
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
            mf4.g(e, true);
        }
    }
}
