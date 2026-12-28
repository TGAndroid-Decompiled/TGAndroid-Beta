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
public final class dz3 implements xvf {
    public final gz3 a;

    public dz3(gz3 gz3Var) {
        this.a = gz3Var;
    }

    @Override
    public final void a(boolean z, svf svfVar, float f, boolean z2) {
        if (z) {
            gz3 gz3Var = this.a;
            if (gz3Var.r1 != null) {
                try {
                    gz3Var.b.setSystemUiVisibility(0);
                    gz3 gz3Var2 = this.a;
                    int i = gz3Var2.E1;
                    if (i != -2) {
                        gz3Var2.r1.setRequestedOrientation(i);
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            }
            if (this.a.n1.getVisibility() == 0) {
                ViewGroup viewGroup = this.a.b;
                viewGroup.setTranslationY(nm.M(10.0f) + viewGroup.getMeasuredHeight());
                this.a.b0.setAlpha(0);
            }
            this.a.setOnShowListener(null);
            gz3 gz3Var3 = this.a;
            if (z2) {
                TextureView textureView = gz3Var3.l1.getTextureView();
                View controlsView = this.a.l1.getControlsView();
                ImageView textureImageView = this.a.l1.getTextureImageView();
                ie9 C0 = this.a.C0(true, f);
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
                ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(viewGroup2, property4, nm.M(10.0f) + viewGroup2.getMeasuredHeight());
                ObjectAnimator ofInt = ObjectAnimator.ofInt(this.a.b0, fp.d, 0);
                FrameLayout frameLayout = this.a.n1;
                Property property5 = View.ALPHA;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ofFloat9, ofInt, ObjectAnimator.ofFloat(frameLayout, property5, 0.0f), ObjectAnimator.ofFloat(controlsView, property5, 0.0f));
                animatorSet.setInterpolator(new DecelerateInterpolator());
                animatorSet.setDuration(250L);
                animatorSet.addListener(new u5(this, svfVar, (byte) 21));
                animatorSet.start();
                return;
            }
            if (gz3Var3.n1.getVisibility() == 0) {
                this.a.n1.setAlpha(1.0f);
                this.a.n1.setVisibility(4);
            }
            svfVar.run();
            this.a.C();
            return;
        }
        if (a.x) {
            try {
                this.a.r1.startService(new Intent(a.b, BringAppForegroundService.class));
            } catch (Throwable th) {
                tg4.g(th, true);
            }
        }
        gz3 gz3Var4 = this.a;
        if (z2) {
            gz3Var4.setOnShowListener(gz3Var4.K1);
            ie9 C02 = this.a.C0(false, f);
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
            gz3Var4.z0();
        }
        gz3 gz3Var5 = this.a;
        gz3Var5.g0 = true;
        gz3Var5.show();
        if (z2) {
            gz3 gz3Var6 = this.a;
            gz3Var6.I1 = 4;
            gz3Var6.b0.setAlpha(1);
            ViewGroup viewGroup3 = this.a.b;
            viewGroup3.setTranslationY(nm.M(10.0f) + viewGroup3.getMeasuredHeight());
        }
    }

    @Override
    public final TextureView b(View view, boolean z, float f, int i, boolean z2) {
        gz3 gz3Var = this.a;
        Activity activity = gz3Var.r1;
        FrameLayout frameLayout = gz3Var.n1;
        if (z) {
            frameLayout.setVisibility(0);
            frameLayout.setAlpha(1.0f);
            frameLayout.addView(gz3Var.l1.getAspectRatioView());
            gz3Var.G1 = false;
            gz3Var.F1 = z2;
            if (activity != null) {
                try {
                    gz3Var.E1 = activity.getRequestedOrientation();
                    if (z2) {
                        if (((WindowManager) activity.getSystemService("window")).getDefaultDisplay().getRotation() == 3) {
                            activity.setRequestedOrientation(8);
                        } else {
                            activity.setRequestedOrientation(0);
                        }
                    }
                    gz3Var.b.setSystemUiVisibility(1028);
                    return null;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return null;
                }
            }
            return null;
        }
        frameLayout.setVisibility(4);
        gz3Var.F1 = false;
        if (activity != null) {
            try {
                gz3Var.b.setSystemUiVisibility(0);
                activity.setRequestedOrientation(gz3Var.E1);
                return null;
            } catch (Exception e2) {
                tg4.g(e2, true);
                return null;
            }
        }
        return null;
    }

    @Override
    public final void c() {
        gz3 gz3Var = this.a;
        if (gz3Var.l1.f()) {
            gz3Var.C();
        }
    }

    @Override
    public final void e() {
        gz3 gz3Var = this.a;
        cz3 cz3Var = gz3Var.k1;
        cz3Var.setVisibility(0);
        gz3Var.s1.setVisibility(0);
        gz3Var.t1.setVisibility(4);
        cz3Var.setKeepScreenOn(true);
        awf awfVar = gz3Var.l1;
        awfVar.setVisibility(4);
        awfVar.getControlsView().setVisibility(4);
        awfVar.getTextureView().setVisibility(4);
        if (awfVar.getTextureImageView() != null) {
            awfVar.getTextureImageView().setVisibility(4);
        }
        gz3Var.l1.g(null, null, null, null, false);
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", "messenger.telegram.org");
        try {
            cz3Var.loadUrl(gz3Var.D1, hashMap);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final TextureView f(View view, boolean z, int i, int i2, boolean z2) {
        gz3 gz3Var = this.a;
        awf awfVar = gz3Var.l1;
        int[] iArr = gz3Var.x1;
        if (z) {
            view.setTranslationY(0.0f);
            TextureView textureView = new TextureView(gz3Var.r1);
            gz3Var.F0(textureView, i, i2);
            return textureView;
        } else if (z2) {
            gz3Var.H1 = true;
            awfVar.getAspectRatioView().getLocationInWindow(iArr);
            iArr[0] = iArr[0] - gz3Var.M();
            iArr[1] = (int) (iArr[1] - gz3Var.b.getTranslationY());
            TextureView textureView2 = awfVar.getTextureView();
            ImageView textureImageView = awfVar.getTextureImageView();
            AnimatorSet animatorSet = new AnimatorSet();
            Property property = View.SCALE_X;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textureImageView, property, 1.0f);
            Property property2 = View.SCALE_Y;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textureImageView, property2, 1.0f);
            Property property3 = View.TRANSLATION_X;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textureImageView, property3, iArr[0]);
            Property property4 = View.TRANSLATION_Y;
            animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(textureImageView, property4, iArr[1]), ObjectAnimator.ofFloat(textureView2, property, 1.0f), ObjectAnimator.ofFloat(textureView2, property2, 1.0f), ObjectAnimator.ofFloat(textureView2, property3, iArr[0]), ObjectAnimator.ofFloat(textureView2, property4, iArr[1]), ObjectAnimator.ofFloat(gz3Var.b, property4, 0.0f), ObjectAnimator.ofInt(gz3Var.b0, fp.d, 51));
            animatorSet.setInterpolator(new DecelerateInterpolator());
            animatorSet.setDuration(250L);
            animatorSet.addListener(new ch2(this, (byte) 19));
            animatorSet.start();
            return null;
        } else {
            gz3Var.b.setTranslationY(0.0f);
            return null;
        }
    }

    @Override
    public final void g(awf awfVar, boolean z) {
        Activity activity = this.a.r1;
        if (z) {
            try {
                activity.getWindow().addFlags(128);
                return;
            } catch (Exception e) {
                tg4.g(e, true);
                return;
            }
        }
        try {
            activity.getWindow().clearFlags(128);
        } catch (Exception e2) {
            tg4.g(e2, true);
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
