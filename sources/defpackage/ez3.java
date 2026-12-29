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
public final class ez3 implements szf {
    public final hz3 a;

    public ez3(hz3 hz3Var) {
        this.a = hz3Var;
    }

    @Override
    public final void a(boolean z, ozf ozfVar, float f, boolean z2) {
        if (z) {
            hz3 hz3Var = this.a;
            if (hz3Var.r1 != null) {
                try {
                    hz3Var.b.setSystemUiVisibility(0);
                    hz3 hz3Var2 = this.a;
                    int i = hz3Var2.E1;
                    if (i != -2) {
                        hz3Var2.r1.setRequestedOrientation(i);
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            }
            if (this.a.n1.getVisibility() == 0) {
                ViewGroup viewGroup = this.a.b;
                viewGroup.setTranslationY(nm.M(10.0f) + viewGroup.getMeasuredHeight());
                this.a.b0.setAlpha(0);
            }
            this.a.setOnShowListener(null);
            hz3 hz3Var3 = this.a;
            if (z2) {
                TextureView textureView = hz3Var3.l1.getTextureView();
                View controlsView = this.a.l1.getControlsView();
                ImageView textureImageView = this.a.l1.getTextureImageView();
                ag9 C0 = this.a.C0(true, f);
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
                animatorSet.addListener(new u5(this, ozfVar, (byte) 21));
                animatorSet.start();
                return;
            }
            if (hz3Var3.n1.getVisibility() == 0) {
                this.a.n1.setAlpha(1.0f);
                this.a.n1.setVisibility(4);
            }
            ozfVar.run();
            this.a.C();
            return;
        }
        if (a.x) {
            try {
                this.a.r1.startService(new Intent(a.b, BringAppForegroundService.class));
            } catch (Throwable th) {
                ug4.g(th, true);
            }
        }
        hz3 hz3Var4 = this.a;
        if (z2) {
            hz3Var4.setOnShowListener(hz3Var4.K1);
            ag9 C02 = this.a.C0(false, f);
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
            hz3Var4.z0();
        }
        hz3 hz3Var5 = this.a;
        hz3Var5.g0 = true;
        hz3Var5.show();
        if (z2) {
            hz3 hz3Var6 = this.a;
            hz3Var6.I1 = 4;
            hz3Var6.b0.setAlpha(1);
            ViewGroup viewGroup3 = this.a.b;
            viewGroup3.setTranslationY(nm.M(10.0f) + viewGroup3.getMeasuredHeight());
        }
    }

    @Override
    public final TextureView b(View view, boolean z, float f, int i, boolean z2) {
        hz3 hz3Var = this.a;
        Activity activity = hz3Var.r1;
        FrameLayout frameLayout = hz3Var.n1;
        if (z) {
            frameLayout.setVisibility(0);
            frameLayout.setAlpha(1.0f);
            frameLayout.addView(hz3Var.l1.getAspectRatioView());
            hz3Var.G1 = false;
            hz3Var.F1 = z2;
            if (activity != null) {
                try {
                    hz3Var.E1 = activity.getRequestedOrientation();
                    if (z2) {
                        if (((WindowManager) activity.getSystemService("window")).getDefaultDisplay().getRotation() == 3) {
                            activity.setRequestedOrientation(8);
                        } else {
                            activity.setRequestedOrientation(0);
                        }
                    }
                    hz3Var.b.setSystemUiVisibility(1028);
                    return null;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return null;
                }
            }
            return null;
        }
        frameLayout.setVisibility(4);
        hz3Var.F1 = false;
        if (activity != null) {
            try {
                hz3Var.b.setSystemUiVisibility(0);
                activity.setRequestedOrientation(hz3Var.E1);
                return null;
            } catch (Exception e2) {
                ug4.g(e2, true);
                return null;
            }
        }
        return null;
    }

    @Override
    public final void c() {
        hz3 hz3Var = this.a;
        if (hz3Var.l1.f()) {
            hz3Var.C();
        }
    }

    @Override
    public final void e() {
        hz3 hz3Var = this.a;
        dz3 dz3Var = hz3Var.k1;
        dz3Var.setVisibility(0);
        hz3Var.s1.setVisibility(0);
        hz3Var.t1.setVisibility(4);
        dz3Var.setKeepScreenOn(true);
        vzf vzfVar = hz3Var.l1;
        vzfVar.setVisibility(4);
        vzfVar.getControlsView().setVisibility(4);
        vzfVar.getTextureView().setVisibility(4);
        if (vzfVar.getTextureImageView() != null) {
            vzfVar.getTextureImageView().setVisibility(4);
        }
        hz3Var.l1.g(null, null, null, null, false);
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", "messenger.telegram.org");
        try {
            dz3Var.loadUrl(hz3Var.D1, hashMap);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final TextureView f(View view, boolean z, int i, int i2, boolean z2) {
        hz3 hz3Var = this.a;
        vzf vzfVar = hz3Var.l1;
        int[] iArr = hz3Var.x1;
        if (z) {
            view.setTranslationY(0.0f);
            TextureView textureView = new TextureView(hz3Var.r1);
            hz3Var.F0(textureView, i, i2);
            return textureView;
        } else if (z2) {
            hz3Var.H1 = true;
            vzfVar.getAspectRatioView().getLocationInWindow(iArr);
            iArr[0] = iArr[0] - hz3Var.M();
            iArr[1] = (int) (iArr[1] - hz3Var.b.getTranslationY());
            TextureView textureView2 = vzfVar.getTextureView();
            ImageView textureImageView = vzfVar.getTextureImageView();
            AnimatorSet animatorSet = new AnimatorSet();
            Property property = View.SCALE_X;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textureImageView, property, 1.0f);
            Property property2 = View.SCALE_Y;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textureImageView, property2, 1.0f);
            Property property3 = View.TRANSLATION_X;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textureImageView, property3, iArr[0]);
            Property property4 = View.TRANSLATION_Y;
            animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(textureImageView, property4, iArr[1]), ObjectAnimator.ofFloat(textureView2, property, 1.0f), ObjectAnimator.ofFloat(textureView2, property2, 1.0f), ObjectAnimator.ofFloat(textureView2, property3, iArr[0]), ObjectAnimator.ofFloat(textureView2, property4, iArr[1]), ObjectAnimator.ofFloat(hz3Var.b, property4, 0.0f), ObjectAnimator.ofInt(hz3Var.b0, fp.d, 51));
            animatorSet.setInterpolator(new DecelerateInterpolator());
            animatorSet.setDuration(250L);
            animatorSet.addListener(new dh2(this, (byte) 19));
            animatorSet.start();
            return null;
        } else {
            hz3Var.b.setTranslationY(0.0f);
            return null;
        }
    }

    @Override
    public final void g(vzf vzfVar, boolean z) {
        Activity activity = this.a.r1;
        if (z) {
            try {
                activity.getWindow().addFlags(128);
                return;
            } catch (Exception e) {
                ug4.g(e, true);
                return;
            }
        }
        try {
            activity.getWindow().clearFlags(128);
        } catch (Exception e2) {
            ug4.g(e2, true);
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
