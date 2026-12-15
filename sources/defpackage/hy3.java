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
public final class hy3 implements l9d {
    public final ky3 a;

    public hy3(ky3 ky3Var) {
        this.a = ky3Var;
    }

    @Override
    public final void a(boolean z, h9d h9dVar, float f, boolean z2) {
        if (z) {
            ky3 ky3Var = this.a;
            if (ky3Var.o1 != null) {
                try {
                    ky3Var.b.setSystemUiVisibility(0);
                    ky3 ky3Var2 = this.a;
                    int i = ky3Var2.B1;
                    if (i != -2) {
                        ky3Var2.o1.setRequestedOrientation(i);
                    }
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            }
            if (this.a.k1.getVisibility() == 0) {
                ViewGroup viewGroup = this.a.b;
                viewGroup.setTranslationY(bm.M(10.0f) + viewGroup.getMeasuredHeight());
                this.a.Y.setAlpha(0);
            }
            this.a.setOnShowListener(null);
            ky3 ky3Var3 = this.a;
            if (z2) {
                TextureView textureView = ky3Var3.i1.getTextureView();
                View controlsView = this.a.i1.getControlsView();
                ImageView textureImageView = this.a.i1.getTextureImageView();
                df9 B0 = this.a.B0(true, f);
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
                ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(viewGroup2, property4, bm.M(10.0f) + viewGroup2.getMeasuredHeight());
                ObjectAnimator ofInt = ObjectAnimator.ofInt(this.a.Y, to.d, 0);
                FrameLayout frameLayout = this.a.k1;
                Property property5 = View.ALPHA;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ofFloat9, ofInt, ObjectAnimator.ofFloat(frameLayout, property5, 0.0f), ObjectAnimator.ofFloat(controlsView, property5, 0.0f));
                animatorSet.setInterpolator(new DecelerateInterpolator());
                animatorSet.setDuration(250L);
                animatorSet.addListener(new v5(this, h9dVar, (byte) 21));
                animatorSet.start();
                return;
            }
            if (ky3Var3.k1.getVisibility() == 0) {
                this.a.k1.setAlpha(1.0f);
                this.a.k1.setVisibility(4);
            }
            h9dVar.run();
            this.a.F();
            return;
        }
        if (a.x) {
            try {
                this.a.o1.startService(new Intent(a.b, BringAppForegroundService.class));
            } catch (Throwable th) {
                cg4.g(th, true);
            }
        }
        ky3 ky3Var4 = this.a;
        if (z2) {
            ky3Var4.setOnShowListener(ky3Var4.H1);
            df9 B02 = this.a.B0(false, f);
            TextureView textureView2 = this.a.i1.getTextureView();
            ImageView textureImageView2 = this.a.i1.getTextureImageView();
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
            ky3Var4.y0();
        }
        ky3 ky3Var5 = this.a;
        ky3Var5.d0 = true;
        ky3Var5.show();
        if (z2) {
            ky3 ky3Var6 = this.a;
            ky3Var6.F1 = 4;
            ky3Var6.Y.setAlpha(1);
            ViewGroup viewGroup3 = this.a.b;
            viewGroup3.setTranslationY(bm.M(10.0f) + viewGroup3.getMeasuredHeight());
        }
    }

    @Override
    public final TextureView b(View view, boolean z, float f, int i, boolean z2) {
        ky3 ky3Var = this.a;
        Activity activity = ky3Var.o1;
        FrameLayout frameLayout = ky3Var.k1;
        if (z) {
            frameLayout.setVisibility(0);
            frameLayout.setAlpha(1.0f);
            frameLayout.addView(ky3Var.i1.getAspectRatioView());
            ky3Var.D1 = false;
            ky3Var.C1 = z2;
            if (activity != null) {
                try {
                    ky3Var.B1 = activity.getRequestedOrientation();
                    if (z2) {
                        if (((WindowManager) activity.getSystemService("window")).getDefaultDisplay().getRotation() == 3) {
                            activity.setRequestedOrientation(8);
                        } else {
                            activity.setRequestedOrientation(0);
                        }
                    }
                    ky3Var.b.setSystemUiVisibility(1028);
                    return null;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return null;
                }
            }
            return null;
        }
        frameLayout.setVisibility(4);
        ky3Var.C1 = false;
        if (activity != null) {
            try {
                ky3Var.b.setSystemUiVisibility(0);
                activity.setRequestedOrientation(ky3Var.B1);
                return null;
            } catch (Exception e2) {
                cg4.g(e2, true);
                return null;
            }
        }
        return null;
    }

    @Override
    public final void c() {
        ky3 ky3Var = this.a;
        if (ky3Var.i1.f()) {
            ky3Var.F();
        }
    }

    @Override
    public final void e() {
        ky3 ky3Var = this.a;
        gy3 gy3Var = ky3Var.h1;
        gy3Var.setVisibility(0);
        ky3Var.p1.setVisibility(0);
        ky3Var.q1.setVisibility(4);
        gy3Var.setKeepScreenOn(true);
        o9d o9dVar = ky3Var.i1;
        o9dVar.setVisibility(4);
        o9dVar.getControlsView().setVisibility(4);
        o9dVar.getTextureView().setVisibility(4);
        if (o9dVar.getTextureImageView() != null) {
            o9dVar.getTextureImageView().setVisibility(4);
        }
        ky3Var.i1.g(null, null, null, null, false);
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", "messenger.telegram.org");
        try {
            gy3Var.loadUrl(ky3Var.A1, hashMap);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final TextureView f(View view, boolean z, int i, int i2, boolean z2) {
        ky3 ky3Var = this.a;
        o9d o9dVar = ky3Var.i1;
        int[] iArr = ky3Var.u1;
        if (z) {
            view.setTranslationY(0.0f);
            TextureView textureView = new TextureView(ky3Var.o1);
            ky3Var.E0(textureView, i, i2);
            return textureView;
        } else if (z2) {
            ky3Var.E1 = true;
            o9dVar.getAspectRatioView().getLocationInWindow(iArr);
            iArr[0] = iArr[0] - ky3Var.M();
            iArr[1] = (int) (iArr[1] - ky3Var.b.getTranslationY());
            TextureView textureView2 = o9dVar.getTextureView();
            ImageView textureImageView = o9dVar.getTextureImageView();
            AnimatorSet animatorSet = new AnimatorSet();
            Property property = View.SCALE_X;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textureImageView, property, 1.0f);
            Property property2 = View.SCALE_Y;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textureImageView, property2, 1.0f);
            Property property3 = View.TRANSLATION_X;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textureImageView, property3, iArr[0]);
            Property property4 = View.TRANSLATION_Y;
            animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(textureImageView, property4, iArr[1]), ObjectAnimator.ofFloat(textureView2, property, 1.0f), ObjectAnimator.ofFloat(textureView2, property2, 1.0f), ObjectAnimator.ofFloat(textureView2, property3, iArr[0]), ObjectAnimator.ofFloat(textureView2, property4, iArr[1]), ObjectAnimator.ofFloat(ky3Var.b, property4, 0.0f), ObjectAnimator.ofInt(ky3Var.Y, to.d, 51));
            animatorSet.setInterpolator(new DecelerateInterpolator());
            animatorSet.setDuration(250L);
            animatorSet.addListener(new zi2(this, (byte) 17));
            animatorSet.start();
            return null;
        } else {
            ky3Var.b.setTranslationY(0.0f);
            return null;
        }
    }

    @Override
    public final void g(o9d o9dVar, boolean z) {
        Activity activity = this.a.o1;
        if (z) {
            try {
                activity.getWindow().addFlags(128);
                return;
            } catch (Exception e) {
                cg4.g(e, true);
                return;
            }
        }
        try {
            activity.getWindow().clearFlags(128);
        } catch (Exception e2) {
            cg4.g(e2, true);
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
