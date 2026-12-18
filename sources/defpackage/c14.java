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
public final class c14 implements sjd {
    public final f14 a;

    public c14(f14 f14Var) {
        this.a = f14Var;
    }

    @Override
    public final void a(boolean z, ojd ojdVar, float f, boolean z2) {
        if (z) {
            f14 f14Var = this.a;
            if (f14Var.r1 != null) {
                try {
                    f14Var.b.setSystemUiVisibility(0);
                    f14 f14Var2 = this.a;
                    int i = f14Var2.E1;
                    if (i != -2) {
                        f14Var2.r1.setRequestedOrientation(i);
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
            if (this.a.n1.getVisibility() == 0) {
                ViewGroup viewGroup = this.a.b;
                viewGroup.setTranslationY(cm.M(10.0f) + viewGroup.getMeasuredHeight());
                this.a.b0.setAlpha(0);
            }
            this.a.setOnShowListener(null);
            f14 f14Var3 = this.a;
            if (z2) {
                TextureView textureView = f14Var3.l1.getTextureView();
                View controlsView = this.a.l1.getControlsView();
                ImageView textureImageView = this.a.l1.getTextureImageView();
                yl9 B0 = this.a.B0(true, f);
                float width = B0.c / textureView.getWidth();
                AnimatorSet animatorSet = new AnimatorSet();
                Property property = View.SCALE_X;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textureImageView, property, width);
                Property property2 = View.SCALE_Y;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textureImageView, property2, width);
                Property property3 = View.TRANSLATION_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textureImageView, property3, B0.a);
                Property property4 = View.TRANSLATION_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(textureImageView, property4, B0.b);
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(textureView, property, width);
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(textureView, property2, width);
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(textureView, property3, B0.a);
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(textureView, property4, B0.b);
                ViewGroup viewGroup2 = this.a.b;
                ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(viewGroup2, property4, cm.M(10.0f) + viewGroup2.getMeasuredHeight());
                ObjectAnimator ofInt = ObjectAnimator.ofInt(this.a.b0, uo.d, 0);
                FrameLayout frameLayout = this.a.n1;
                Property property5 = View.ALPHA;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ofFloat9, ofInt, ObjectAnimator.ofFloat(frameLayout, property5, 0.0f), ObjectAnimator.ofFloat(controlsView, property5, 0.0f));
                animatorSet.setInterpolator(new DecelerateInterpolator());
                animatorSet.setDuration(250L);
                animatorSet.addListener(new v5(this, ojdVar, (byte) 21));
                animatorSet.start();
                return;
            }
            if (f14Var3.n1.getVisibility() == 0) {
                this.a.n1.setAlpha(1.0f);
                this.a.n1.setVisibility(4);
            }
            ojdVar.run();
            this.a.C();
            return;
        }
        if (a.x) {
            try {
                this.a.r1.startService(new Intent(a.b, BringAppForegroundService.class));
            } catch (Throwable th) {
                pj4.g(th, true);
            }
        }
        f14 f14Var4 = this.a;
        if (z2) {
            f14Var4.setOnShowListener(f14Var4.K1);
            yl9 B02 = this.a.B0(false, f);
            TextureView textureView2 = this.a.l1.getTextureView();
            ImageView textureImageView2 = this.a.l1.getTextureImageView();
            float f2 = B02.c / textureView2.getLayoutParams().width;
            textureImageView2.setScaleX(f2);
            textureImageView2.setScaleY(f2);
            textureImageView2.setTranslationX(B02.a);
            textureImageView2.setTranslationY(B02.b);
            textureView2.setScaleX(f2);
            textureView2.setScaleY(f2);
            textureView2.setTranslationX(B02.a);
            textureView2.setTranslationY(B02.b);
        } else {
            f14Var4.x0();
        }
        f14 f14Var5 = this.a;
        f14Var5.g0 = true;
        f14Var5.show();
        if (z2) {
            f14 f14Var6 = this.a;
            f14Var6.I1 = 4;
            f14Var6.b0.setAlpha(1);
            ViewGroup viewGroup3 = this.a.b;
            viewGroup3.setTranslationY(cm.M(10.0f) + viewGroup3.getMeasuredHeight());
        }
    }

    @Override
    public final TextureView b(View view, boolean z, float f, int i, boolean z2) {
        f14 f14Var = this.a;
        Activity activity = f14Var.r1;
        FrameLayout frameLayout = f14Var.n1;
        if (z) {
            frameLayout.setVisibility(0);
            frameLayout.setAlpha(1.0f);
            frameLayout.addView(f14Var.l1.getAspectRatioView());
            f14Var.G1 = false;
            f14Var.F1 = z2;
            if (activity != null) {
                try {
                    f14Var.E1 = activity.getRequestedOrientation();
                    if (z2) {
                        if (((WindowManager) activity.getSystemService("window")).getDefaultDisplay().getRotation() == 3) {
                            activity.setRequestedOrientation(8);
                        } else {
                            activity.setRequestedOrientation(0);
                        }
                    }
                    f14Var.b.setSystemUiVisibility(1028);
                    return null;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return null;
                }
            }
            return null;
        }
        frameLayout.setVisibility(4);
        f14Var.F1 = false;
        if (activity != null) {
            try {
                f14Var.b.setSystemUiVisibility(0);
                activity.setRequestedOrientation(f14Var.E1);
                return null;
            } catch (Exception e2) {
                pj4.g(e2, true);
                return null;
            }
        }
        return null;
    }

    @Override
    public final void c() {
        f14 f14Var = this.a;
        if (f14Var.l1.f()) {
            f14Var.C();
        }
    }

    @Override
    public final void e() {
        f14 f14Var = this.a;
        b14 b14Var = f14Var.k1;
        b14Var.setVisibility(0);
        f14Var.s1.setVisibility(0);
        f14Var.t1.setVisibility(4);
        b14Var.setKeepScreenOn(true);
        vjd vjdVar = f14Var.l1;
        vjdVar.setVisibility(4);
        vjdVar.getControlsView().setVisibility(4);
        vjdVar.getTextureView().setVisibility(4);
        if (vjdVar.getTextureImageView() != null) {
            vjdVar.getTextureImageView().setVisibility(4);
        }
        f14Var.l1.g(null, null, null, null, false);
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", "messenger.telegram.org");
        try {
            b14Var.loadUrl(f14Var.D1, hashMap);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final TextureView f(View view, boolean z, int i, int i2, boolean z2) {
        f14 f14Var = this.a;
        vjd vjdVar = f14Var.l1;
        int[] iArr = f14Var.x1;
        if (z) {
            view.setTranslationY(0.0f);
            TextureView textureView = new TextureView(f14Var.r1);
            f14Var.E0(textureView, i, i2);
            return textureView;
        } else if (z2) {
            f14Var.H1 = true;
            vjdVar.getAspectRatioView().getLocationInWindow(iArr);
            iArr[0] = iArr[0] - f14Var.K();
            iArr[1] = (int) (iArr[1] - f14Var.b.getTranslationY());
            TextureView textureView2 = vjdVar.getTextureView();
            ImageView textureImageView = vjdVar.getTextureImageView();
            AnimatorSet animatorSet = new AnimatorSet();
            Property property = View.SCALE_X;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textureImageView, property, 1.0f);
            Property property2 = View.SCALE_Y;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textureImageView, property2, 1.0f);
            Property property3 = View.TRANSLATION_X;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textureImageView, property3, iArr[0]);
            Property property4 = View.TRANSLATION_Y;
            animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(textureImageView, property4, iArr[1]), ObjectAnimator.ofFloat(textureView2, property, 1.0f), ObjectAnimator.ofFloat(textureView2, property2, 1.0f), ObjectAnimator.ofFloat(textureView2, property3, iArr[0]), ObjectAnimator.ofFloat(textureView2, property4, iArr[1]), ObjectAnimator.ofFloat(f14Var.b, property4, 0.0f), ObjectAnimator.ofInt(f14Var.b0, uo.d, 51));
            animatorSet.setInterpolator(new DecelerateInterpolator());
            animatorSet.setDuration(250L);
            animatorSet.addListener(new bk2(this, (byte) 18));
            animatorSet.start();
            return null;
        } else {
            f14Var.b.setTranslationY(0.0f);
            return null;
        }
    }

    @Override
    public final void g(vjd vjdVar, boolean z) {
        Activity activity = this.a.r1;
        if (z) {
            try {
                activity.getWindow().addFlags(128);
                return;
            } catch (Exception e) {
                pj4.g(e, true);
                return;
            }
        }
        try {
            activity.getWindow().clearFlags(128);
        } catch (Exception e2) {
            pj4.g(e2, true);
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
