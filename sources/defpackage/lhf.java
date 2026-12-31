package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.a;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.IUpdateLayout;
public final class lhf extends IUpdateLayout {
    public FrameLayout a;
    public RadialProgress2 b;
    public zg2 c;
    public final Activity d;
    public final ViewGroup e;

    public lhf(Activity activity, ViewGroup viewGroup) {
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
            this.a.setTranslationY(pm.M(44.0f));
            this.a.setBackground(ave.d0(1090519039, 2, -1));
            viewGroup.addView(this.a, g2i.e(-1, 44, 83));
            this.a.setOnClickListener(new c4g(this, i, (byte) 1));
            zg2 zg2Var = new zg2(this, activity);
            this.c = zg2Var;
            zg2Var.setTextSize(pm.M(15.0f));
            this.c.setTypeface(pm.o());
            this.c.setTextColor(-1);
            this.c.setGravity(17);
            this.a.addView(this.c, g2i.g());
            this.c.c(rf6.M0(2131754182, null), false, true);
            RadialProgress2 radialProgress2 = new RadialProgress2(this.c, null);
            this.b = radialProgress2;
            int i2 = ave.xi;
            radialProgress2.setColors(-1, -1, ave.v0(null, i2, false), ave.v0(null, i2, false));
            this.b.o(0, 0, pm.M(22.0f), pm.M(22.0f));
            this.b.setCircleRadius(pm.M(11.0f));
            this.b.setAsMini();
        }
    }

    @Override
    public final void updateAppUpdateViews(int i, boolean z) {
        fj0 fj0Var;
        int i2;
        if (this.e != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            ij0 e = ij0.e();
            String str = e.a;
            if (str != null && (i2 = e.b) != 0) {
                fj0Var = new fj0(str, i2, e.c);
            } else {
                fj0Var = null;
            }
            if (fj0Var != null) {
                createUpdateUI(i);
                File g = a.a.g();
                if (g != null && g.exists()) {
                    this.b.setIcon(15, true, z);
                    this.c.c(rf6.M0(2131754178, null), z, true);
                } else {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    boolean z2 = ij0.e().j;
                    RadialProgress2 radialProgress2 = this.b;
                    if (z2) {
                        radialProgress2.setIcon(3, true, z);
                        RadialProgress2 radialProgress22 = this.b;
                        ((ApplicationLoaderImpl) a.a).getClass();
                        radialProgress22.n(true, ij0.e().k);
                        ((ApplicationLoaderImpl) a.a).getClass();
                        this.c.c(rf6.a0(null, null, 2131754179, Integer.valueOf((int) (ij0.e().k * 100.0f))), z, true);
                    } else {
                        radialProgress2.setIcon(2, true, z);
                        this.c.c(rf6.M0(2131754182, null), z, true);
                    }
                }
                if (this.a.getTag() == null) {
                    this.a.setVisibility(0);
                    this.a.setTag(1);
                    FrameLayout frameLayout = this.a;
                    if (z) {
                        frameLayout.animate().translationY(0.0f).setInterpolator(t43.g).setListener(null).setDuration(180L).start();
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
                    frameLayout3.animate().translationY(pm.M(44.0f)).setInterpolator(t43.g).setListener(new msa(this, (byte) 25)).setDuration(180L).start();
                    return;
                }
                frameLayout3.setTranslationY(pm.M(44.0f));
                this.a.setVisibility(4);
            }
        }
    }

    @Override
    public final void updateFileProgress(Object[] objArr) {
        if (this.a != null && this.c != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            if (ij0.e().j) {
                ((ApplicationLoaderImpl) a.a).getClass();
                float f = ij0.e().k;
                this.b.n(true, f);
                this.c.setText(rf6.a0(null, null, 2131754179, Integer.valueOf((int) (f * 100.0f))));
                this.a.invalidate();
            }
        }
    }
}
