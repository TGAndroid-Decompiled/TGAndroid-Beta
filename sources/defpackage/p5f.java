package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.a;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.IUpdateLayout;
public final class p5f extends IUpdateLayout {
    public FrameLayout a;
    public RadialProgress2 b;
    public li2 c;
    public final Activity d;
    public final ViewGroup e;

    public p5f(Activity activity, ViewGroup viewGroup) {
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
            this.a.setTranslationY(nm.M(44.0f));
            this.a.setBackground(aje.d0(1090519039, 2, -1));
            viewGroup.addView(this.a, nqh.e(-1, 44, 83));
            this.a.setOnClickListener(new osf(this, i, (byte) 1));
            li2 li2Var = new li2(this, activity);
            this.c = li2Var;
            li2Var.setTextSize(nm.M(15.0f));
            this.c.setTypeface(nm.o());
            this.c.setTextColor(-1);
            this.c.setGravity(17);
            this.a.addView(this.c, nqh.g());
            this.c.c(ki6.M0(2131754182, null), false, true);
            RadialProgress2 radialProgress2 = new RadialProgress2(this.c, null);
            this.b = radialProgress2;
            int i2 = aje.xi;
            radialProgress2.setColors(-1, -1, aje.v0(null, i2, false), aje.v0(null, i2, false));
            this.b.o(0, 0, nm.M(22.0f), nm.M(22.0f));
            this.b.setCircleRadius(nm.M(11.0f));
            this.b.setAsMini();
        }
    }

    @Override
    public final void updateAppUpdateViews(int i, boolean z) {
        lj0 lj0Var;
        int i2;
        if (this.e != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            oj0 e = oj0.e();
            String str = e.a;
            if (str != null && (i2 = e.b) != 0) {
                lj0Var = new lj0(str, i2, e.c);
            } else {
                lj0Var = null;
            }
            if (lj0Var != null) {
                createUpdateUI(i);
                File g = a.a.g();
                if (g != null && g.exists()) {
                    this.b.setIcon(15, true, z);
                    this.c.c(ki6.M0(2131754178, null), z, true);
                } else {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    boolean z2 = oj0.e().j;
                    RadialProgress2 radialProgress2 = this.b;
                    if (z2) {
                        radialProgress2.setIcon(3, true, z);
                        RadialProgress2 radialProgress22 = this.b;
                        ((ApplicationLoaderImpl) a.a).getClass();
                        radialProgress22.n(true, oj0.e().k);
                        ((ApplicationLoaderImpl) a.a).getClass();
                        this.c.c(ki6.a0(null, null, 2131754179, Integer.valueOf((int) (oj0.e().k * 100.0f))), z, true);
                    } else {
                        radialProgress2.setIcon(2, true, z);
                        this.c.c(ki6.M0(2131754182, null), z, true);
                    }
                }
                if (this.a.getTag() == null) {
                    this.a.setVisibility(0);
                    this.a.setTag(1);
                    FrameLayout frameLayout = this.a;
                    if (z) {
                        frameLayout.animate().translationY(0.0f).setInterpolator(h63.g).setListener(null).setDuration(180L).start();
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
                    frameLayout3.animate().translationY(nm.M(44.0f)).setInterpolator(h63.g).setListener(new jxa(this, (byte) 25)).setDuration(180L).start();
                    return;
                }
                frameLayout3.setTranslationY(nm.M(44.0f));
                this.a.setVisibility(4);
            }
        }
    }

    @Override
    public final void updateFileProgress(Object[] objArr) {
        if (this.a != null && this.c != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            if (oj0.e().j) {
                ((ApplicationLoaderImpl) a.a).getClass();
                float f = oj0.e().k;
                this.b.n(true, f);
                this.c.setText(ki6.a0(null, null, 2131754179, Integer.valueOf((int) (f * 100.0f))));
                this.a.invalidate();
            }
        }
    }
}
