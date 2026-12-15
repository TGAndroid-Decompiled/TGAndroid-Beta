package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.a;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.IUpdateLayout;
public final class skc extends IUpdateLayout {
    public FrameLayout a;
    public RadialProgress2 b;
    public bj2 c;
    public final Activity d;
    public final ViewGroup e;

    public skc(Activity activity, ViewGroup viewGroup) {
        super(activity, viewGroup);
        this.d = activity;
        this.e = viewGroup;
    }

    @Override
    public final void createUpdateUI(int i) {
        ViewGroup viewGroup = this.e;
        if (viewGroup != null && this.a == null) {
            Activity activity = this.d;
            FrameLayout frameLayout = new FrameLayout(activity);
            this.a = frameLayout;
            frameLayout.setVisibility(4);
            this.a.setTranslationY(bm.M(44.0f));
            this.a.setBackground(eyb.c0(1090519039, 2, -1));
            viewGroup.addView(this.a, j3f.e(-1, 44, 83));
            this.a.setOnClickListener(new x5d(this, i, (byte) 1));
            bj2 bj2Var = new bj2(this, activity);
            this.c = bj2Var;
            bj2Var.setTextSize(bm.M(15.0f));
            this.c.setTypeface(bm.o());
            this.c.setTextColor(-1);
            this.c.setGravity(17);
            this.a.addView(this.c, j3f.g());
            this.c.c(ii6.M0(2131754214, null), false, true);
            RadialProgress2 radialProgress2 = new RadialProgress2(this.c, null);
            this.b = radialProgress2;
            int i2 = eyb.xi;
            radialProgress2.setColors(-1, -1, eyb.v0(null, i2, false), eyb.v0(null, i2, false));
            this.b.o(0, 0, bm.M(22.0f), bm.M(22.0f));
            this.b.setCircleRadius(bm.M(11.0f));
            this.b.setAsMini();
        }
    }

    @Override
    public final void updateAppUpdateViews(int i, boolean z) {
        vi0 vi0Var;
        int i2;
        if (this.e != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            yi0 e = yi0.e();
            String str = e.a;
            if (str != null && (i2 = e.b) != 0) {
                vi0Var = new vi0(str, i2, e.c);
            } else {
                vi0Var = null;
            }
            if (vi0Var != null) {
                createUpdateUI(i);
                File g = a.a.g();
                if (g != null && g.exists()) {
                    this.b.setIcon(15, true, z);
                    this.c.c(ii6.M0(2131754210, null), z, true);
                } else {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    boolean z2 = yi0.e().j;
                    RadialProgress2 radialProgress2 = this.b;
                    if (z2) {
                        radialProgress2.setIcon(3, true, z);
                        RadialProgress2 radialProgress22 = this.b;
                        ((ApplicationLoaderImpl) a.a).getClass();
                        radialProgress22.n(true, yi0.e().k);
                        ((ApplicationLoaderImpl) a.a).getClass();
                        this.c.c(ii6.a0(null, null, 2131754211, Integer.valueOf((int) (yi0.e().k * 100.0f))), z, true);
                    } else {
                        radialProgress2.setIcon(2, true, z);
                        this.c.c(ii6.M0(2131754214, null), z, true);
                    }
                }
                if (this.a.getTag() == null) {
                    this.a.setVisibility(0);
                    this.a.setTag(1);
                    FrameLayout frameLayout = this.a;
                    if (z) {
                        frameLayout.animate().translationY(0.0f).setInterpolator(f73.g).setListener(null).setDuration(180L).start();
                        return;
                    } else {
                        frameLayout.setTranslationY(0.0f);
                        return;
                    }
                }
                return;
            }
            FrameLayout frameLayout2 = this.a;
            if (frameLayout2 != null && frameLayout2.getTag() != null) {
                this.a.setTag(null);
                FrameLayout frameLayout3 = this.a;
                if (z) {
                    frameLayout3.animate().translationY(bm.M(44.0f)).setInterpolator(f73.g).setListener(new icb(this, (byte) 21)).setDuration(180L).start();
                    return;
                }
                frameLayout3.setTranslationY(bm.M(44.0f));
                this.a.setVisibility(4);
            }
        }
    }

    @Override
    public final void updateFileProgress(Object[] objArr) {
        if (this.a != null && this.c != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            if (yi0.e().j) {
                ((ApplicationLoaderImpl) a.a).getClass();
                float f = yi0.e().k;
                this.b.n(true, f);
                this.c.setText(ii6.a0(null, null, 2131754211, Integer.valueOf((int) (f * 100.0f))));
                this.a.invalidate();
            }
        }
    }
}
