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
import java.util.HashSet;
public final class l44 extends LinearLayout implements tqb {
    public final wqb a;
    public final FrameLayout[] b;
    public final df0[] c;
    public final FrameLayout[] d;
    public final FrameLayout[] e;
    public final float[] f;
    public final int[] h;
    public rfc n;
    public ebc r;
    public int s;
    public ValueAnimator w;
    public int x;
    public static final int[] y = {2131624293, 2131624291, 2131624292};
    public static final int[] E = {2131743608, 2131743609, 2131743605};

    public l44(Context context, wqb wqbVar) {
        super(context);
        int i = 3;
        this.b = new FrameLayout[3];
        this.c = new df0[3];
        this.d = new FrameLayout[3];
        this.e = new FrameLayout[3];
        this.f = new float[3];
        this.h = new int[3];
        int i2 = -1;
        this.s = -1;
        this.a = wqbVar;
        ?? r5 = 0;
        setOrientation(0);
        setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
        setClipChildren(false);
        int i3 = 0;
        while (i3 < i) {
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setClipChildren(r5);
            s1f.b(frameLayout, 0.05f, 1.25f);
            frameLayout.setOnClickListener(new w0(this, i3, (byte) 6));
            addView(frameLayout, dve.p(r5, i2, 1.0f, 119));
            this.b[i3] = frameLayout;
            df0 df0Var = new df0(context);
            df0Var.setImageDrawable(new q49(y[i3], hm.L(160.0f), hm.L(160.0f)));
            frameLayout.addView(df0Var, dve.d(160, 160.0f, 49, 0.0f, 12.0f, 0.0f, 0.0f));
            this.c[i3] = df0Var;
            FrameLayout frameLayout2 = new FrameLayout(context);
            TextView b = k3f.b(context, 14.0f, brb.z6, true, null);
            int[] iArr = E;
            b.setText(nd6.M0(iArr[i3], null));
            b.setSingleLine();
            b.setPadding(hm.L(10.0f), r5, hm.L(10.0f), r5);
            frameLayout2.addView(b, dve.e(-2, -2, 17));
            FrameLayout frameLayout3 = new FrameLayout(context);
            frameLayout3.setPadding(hm.L(10.0f), r5, hm.L(10.0f), r5);
            int L = hm.L(13.0f);
            int i4 = brb.Fi;
            ShapeDrawable b0 = brb.b0(L, brb.v0(i4, wqbVar));
            wrb M = asb.M(i4);
            frameLayout3.setBackground(b0);
            asb.j(frameLayout3, b0, M, null, wqbVar);
            frameLayout2.addView(frameLayout3, dve.e(-2, 26, 17));
            TextView b2 = k3f.b(context, 14.0f, brb.g6, true, null);
            b2.setText(nd6.M0(iArr[i3], null));
            b2.setSingleLine();
            frameLayout3.addView(b2, dve.e(-2, -2, 17));
            frameLayout.addView(frameLayout2, dve.e(-2, 26, 49));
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
            int i2 = brb.C6;
            wqb wqbVar = this.a;
            int f = co2.f(this.f[i], brb.v0(i2, wqbVar), brb.v0(brb.Fi, wqbVar));
            int[] iArr = this.h;
            if (f != iArr[i]) {
                iArr[i] = f;
                df0[] df0VarArr = this.c;
                df0VarArr[i].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
                df0VarArr[i].invalidate();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.C6));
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
                    um8.t(frameLayoutArr[i2].animate().scaleX(f2).scaleY(f2).alpha(f2), r53.h, 320L);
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
                ofFloat.addUpdateListener(new j44(this, (float[]) fArr.clone(), i, (byte) 0));
                this.w.addListener(new wh2(this, (byte) 21));
                this.w.setInterpolator(r53.h);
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
            q49 y2 = this.c[i].getImageReceiver().y();
            if (y2 != null) {
                if (y2.o() > 0.8f) {
                    y2.O(false, 0.0f);
                }
                y2.C(true);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int max = Math.max(hm.L(48.0f), Math.min(hm.L(160.0f), (int) (((((size - getPaddingLeft()) - getPaddingRight()) / 3) - hm.L(8.0f)) / 0.61f)));
        if (max != this.x) {
            this.x = max;
            for (int i3 = 0; i3 < 3; i3++) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c[i3].getLayoutParams();
                layoutParams.height = max;
                layoutParams.width = max;
                ((FrameLayout.LayoutParams) this.d[i3].getLayoutParams()).topMargin = hm.L(22.0f) + max;
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(66.0f) + max, 1073741824));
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
            fd4.g(e, true);
        }
    }
}
