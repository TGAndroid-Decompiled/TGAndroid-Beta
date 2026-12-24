package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.a;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.IUpdateLayout;
public final class uvc extends IUpdateLayout {
    public FrameLayout a;
    public RadialProgress2 b;
    public hl2 c;
    public final Activity d;
    public final ViewGroup e;

    public uvc(Activity activity, ViewGroup viewGroup) {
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
            this.a.setTranslationY(cn.M(44.0f));
            this.a.setBackground(l8c.d0(1090519039, 2, -1));
            viewGroup.addView(this.a, mgf.e(-1, 44, 83));
            this.a.setOnClickListener(new vid(this, i, (byte) 1));
            hl2 hl2Var = new hl2(this, activity);
            this.c = hl2Var;
            hl2Var.setTextSize(cn.M(15.0f));
            this.c.setTypeface(cn.o());
            this.c.setTextColor(-1);
            this.c.setGravity(17);
            this.a.addView(this.c, mgf.g());
            this.c.c(xo6.M0(2131754182, null), false, true);
            RadialProgress2 radialProgress2 = new RadialProgress2(this.c, null);
            this.b = radialProgress2;
            int i2 = l8c.xi;
            radialProgress2.setColors(-1, -1, l8c.v0(null, i2, false), l8c.v0(null, i2, false));
            this.b.o(0, 0, cn.M(22.0f), cn.M(22.0f));
            this.b.setCircleRadius(cn.M(11.0f));
            this.b.setAsMini();
        }
    }

    @Override
    public final void updateAppUpdateViews(int i, boolean z) {
        hk0 hk0Var;
        int i2;
        if (this.e != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            kk0 e = kk0.e();
            String str = e.a;
            if (str != null && (i2 = e.b) != 0) {
                hk0Var = new hk0(str, i2, e.c);
            } else {
                hk0Var = null;
            }
            if (hk0Var != null) {
                createUpdateUI(i);
                File g = a.a.g();
                if (g != null && g.exists()) {
                    this.b.setIcon(15, true, z);
                    this.c.c(xo6.M0(2131754178, null), z, true);
                } else {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    boolean z2 = kk0.e().j;
                    RadialProgress2 radialProgress2 = this.b;
                    if (z2) {
                        radialProgress2.setIcon(3, true, z);
                        RadialProgress2 radialProgress22 = this.b;
                        ((ApplicationLoaderImpl) a.a).getClass();
                        radialProgress22.n(true, kk0.e().k);
                        ((ApplicationLoaderImpl) a.a).getClass();
                        this.c.c(xo6.a0(null, null, 2131754179, Integer.valueOf((int) (kk0.e().k * 100.0f))), z, true);
                    } else {
                        radialProgress2.setIcon(2, true, z);
                        this.c.c(xo6.M0(2131754182, null), z, true);
                    }
                }
                if (this.a.getTag() == null) {
                    this.a.setVisibility(0);
                    this.a.setTag(1);
                    FrameLayout frameLayout = this.a;
                    if (z) {
                        frameLayout.animate().translationY(0.0f).setInterpolator(m93.g).setListener(null).setDuration(180L).start();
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
                    frameLayout3.animate().translationY(cn.M(44.0f)).setInterpolator(m93.g).setListener(new qib(this, (byte) 23)).setDuration(180L).start();
                    return;
                }
                frameLayout3.setTranslationY(cn.M(44.0f));
                this.a.setVisibility(4);
            }
        }
    }

    @Override
    public final void updateFileProgress(Object[] objArr) {
        if (this.a != null && this.c != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            if (kk0.e().j) {
                ((ApplicationLoaderImpl) a.a).getClass();
                float f = kk0.e().k;
                this.b.n(true, f);
                this.c.setText(xo6.a0(null, null, 2131754179, Integer.valueOf((int) (f * 100.0f))));
                this.a.invalidate();
            }
        }
    }
}
