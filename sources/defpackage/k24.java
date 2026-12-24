package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Intent;
import android.util.Property;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashMap;
import org.telegram.messenger.BringAppForegroundService;
import org.telegram.messenger.a;
public final class k24 implements hmd {
    public final n24 a;

    public k24(n24 n24Var) {
        this.a = n24Var;
    }

    @Override
    public final void a(boolean z, dmd dmdVar, float f, boolean z2) {
        if (z) {
            n24 n24Var = this.a;
            if (n24Var.r1 != null) {
                try {
                    n24Var.b.setSystemUiVisibility(0);
                    n24 n24Var2 = this.a;
                    int i = n24Var2.E1;
                    if (i != -2) {
                        n24Var2.r1.setRequestedOrientation(i);
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            }
            if (this.a.n1.getVisibility() == 0) {
                ViewGroup viewGroup = this.a.b;
                viewGroup.setTranslationY(cn.M(10.0f) + viewGroup.getMeasuredHeight());
                this.a.b0.setAlpha(0);
            }
            this.a.setOnShowListener(null);
            n24 n24Var3 = this.a;
            if (z2) {
                TextureView textureView = n24Var3.l1.getTextureView();
                View controlsView = this.a.l1.getControlsView();
                ImageView textureImageView = this.a.l1.getTextureImageView();
                sn9 C0 = this.a.C0(true, f);
                float width = C0.c / textureView.getWidth();
                AnimatorSet animatorSet = new AnimatorSet();
                Property property = View.SCALE_X;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textureImageView, property, width);
                Property property2 = View.SCALE_Y;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textureImageView, property2, width);
                Property property3 = View.TRANSLATION_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textureImageView, property3, C0.a);
                Property property4 = View.TRANSLATION_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(textureImageView, property4, C0.b);
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(textureView, property, width);
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(textureView, property2, width);
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(textureView, property3, C0.a);
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(textureView, property4, C0.b);
                ViewGroup viewGroup2 = this.a.b;
                ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(viewGroup2, property4, cn.M(10.0f) + viewGroup2.getMeasuredHeight());
                ObjectAnimator ofInt = ObjectAnimator.ofInt(this.a.b0, up.d, 0);
                FrameLayout frameLayout = this.a.n1;
                Property property5 = View.ALPHA;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ofFloat9, ofInt, ObjectAnimator.ofFloat(frameLayout, property5, 0.0f), ObjectAnimator.ofFloat(controlsView, property5, 0.0f));
                animatorSet.setInterpolator(new DecelerateInterpolator());
                animatorSet.setDuration(250L);
                animatorSet.addListener(new v5(this, dmdVar, (byte) 21));
                animatorSet.start();
                return;
            }
            if (n24Var3.n1.getVisibility() == 0) {
                this.a.n1.setAlpha(1.0f);
                this.a.n1.setVisibility(4);
            }
            dmdVar.run();
            this.a.D();
            return;
        }
        if (a.x) {
            try {
                this.a.r1.startService(new Intent(a.b, BringAppForegroundService.class));
            } catch (Throwable th) {
                tk4.g(th, true);
            }
        }
        n24 n24Var4 = this.a;
        if (z2) {
            n24Var4.setOnShowListener(n24Var4.K1);
            sn9 C02 = this.a.C0(false, f);
            TextureView textureView2 = this.a.l1.getTextureView();
            ImageView textureImageView2 = this.a.l1.getTextureImageView();
            float f2 = C02.c / textureView2.getLayoutParams().width;
            textureImageView2.setScaleX(f2);
            textureImageView2.setScaleY(f2);
            textureImageView2.setTranslationX(C02.a);
            textureImageView2.setTranslationY(C02.b);
            textureView2.setScaleX(f2);
            textureView2.setScaleY(f2);
            textureView2.setTranslationX(C02.a);
            textureView2.setTranslationY(C02.b);
        } else {
            n24Var4.z0();
        }
        n24 n24Var5 = this.a;
        n24Var5.g0 = true;
        n24Var5.show();
        if (z2) {
            n24 n24Var6 = this.a;
            n24Var6.I1 = 4;
            n24Var6.b0.setAlpha(1);
            ViewGroup viewGroup3 = this.a.b;
            viewGroup3.setTranslationY(cn.M(10.0f) + viewGroup3.getMeasuredHeight());
        }
    }

    @Override
    public final TextureView b(View view, boolean z, float f, int i, boolean z2) {
        n24 n24Var = this.a;
        Activity activity = n24Var.r1;
        FrameLayout frameLayout = n24Var.n1;
        if (z) {
            frameLayout.setVisibility(0);
            frameLayout.setAlpha(1.0f);
            frameLayout.addView(n24Var.l1.getAspectRatioView());
            n24Var.G1 = false;
            n24Var.F1 = z2;
            if (activity != null) {
                try {
                    n24Var.E1 = activity.getRequestedOrientation();
                    if (z2) {
                        if (((WindowManager) activity.getSystemService("window")).getDefaultDisplay().getRotation() == 3) {
                            activity.setRequestedOrientation(8);
                        } else {
                            activity.setRequestedOrientation(0);
                        }
                    }
                    n24Var.b.setSystemUiVisibility(1028);
                    return null;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return null;
                }
            }
            return null;
        }
        frameLayout.setVisibility(4);
        n24Var.F1 = false;
        if (activity != null) {
            try {
                n24Var.b.setSystemUiVisibility(0);
                activity.setRequestedOrientation(n24Var.E1);
                return null;
            } catch (Exception e2) {
                tk4.g(e2, true);
                return null;
            }
        }
        return null;
    }

    @Override
    public final void c() {
        n24 n24Var = this.a;
        if (n24Var.l1.f()) {
            n24Var.D();
        }
    }

    @Override
    public final void e() {
        n24 n24Var = this.a;
        i24 i24Var = n24Var.k1;
        i24Var.setVisibility(0);
        n24Var.s1.setVisibility(0);
        n24Var.t1.setVisibility(4);
        i24Var.setKeepScreenOn(true);
        kmd kmdVar = n24Var.l1;
        kmdVar.setVisibility(4);
        kmdVar.getControlsView().setVisibility(4);
        kmdVar.getTextureView().setVisibility(4);
        if (kmdVar.getTextureImageView() != null) {
            kmdVar.getTextureImageView().setVisibility(4);
        }
        n24Var.l1.g(null, null, null, null, false);
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", "messenger.telegram.org");
        try {
            i24Var.loadUrl(n24Var.D1, hashMap);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final TextureView f(View view, boolean z, int i, int i2, boolean z2) {
        n24 n24Var = this.a;
        kmd kmdVar = n24Var.l1;
        int[] iArr = n24Var.x1;
        if (z) {
            view.setTranslationY(0.0f);
            TextureView textureView = new TextureView(n24Var.r1);
            n24Var.F0(textureView, i, i2);
            return textureView;
        } else if (z2) {
            n24Var.H1 = true;
            kmdVar.getAspectRatioView().getLocationInWindow(iArr);
            iArr[0] = iArr[0] - n24Var.M();
            iArr[1] = (int) (iArr[1] - n24Var.b.getTranslationY());
            TextureView textureView2 = kmdVar.getTextureView();
            ImageView textureImageView = kmdVar.getTextureImageView();
            AnimatorSet animatorSet = new AnimatorSet();
            Property property = View.SCALE_X;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textureImageView, property, 1.0f);
            Property property2 = View.SCALE_Y;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textureImageView, property2, 1.0f);
            Property property3 = View.TRANSLATION_X;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textureImageView, property3, iArr[0]);
            Property property4 = View.TRANSLATION_Y;
            animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(textureImageView, property4, iArr[1]), ObjectAnimator.ofFloat(textureView2, property, 1.0f), ObjectAnimator.ofFloat(textureView2, property2, 1.0f), ObjectAnimator.ofFloat(textureView2, property3, iArr[0]), ObjectAnimator.ofFloat(textureView2, property4, iArr[1]), ObjectAnimator.ofFloat(n24Var.b, property4, 0.0f), ObjectAnimator.ofInt(n24Var.b0, up.d, 51));
            animatorSet.setInterpolator(new DecelerateInterpolator());
            animatorSet.setDuration(250L);
            animatorSet.addListener(new zi2(this, (byte) 20));
            animatorSet.start();
            return null;
        } else {
            n24Var.b.setTranslationY(0.0f);
            return null;
        }
    }

    @Override
    public final void g(kmd kmdVar, boolean z) {
        Activity activity = this.a.r1;
        if (z) {
            try {
                activity.getWindow().addFlags(128);
                return;
            } catch (Exception e) {
                tk4.g(e, true);
                return;
            }
        }
        try {
            activity.getWindow().clearFlags(128);
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
    }

    @Override
    public final ViewGroup h() {
        return this.a.c;
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final void d(float f) {
    }
}
