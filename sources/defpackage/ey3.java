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
public final class ey3 implements y8d {
    public final hy3 a;

    public ey3(hy3 hy3Var) {
        this.a = hy3Var;
    }

    @Override
    public final void a(boolean z, u8d u8dVar, float f, boolean z2) {
        if (z) {
            hy3 hy3Var = this.a;
            if (hy3Var.o1 != null) {
                try {
                    hy3Var.b.setSystemUiVisibility(0);
                    hy3 hy3Var2 = this.a;
                    int i = hy3Var2.B1;
                    if (i != -2) {
                        hy3Var2.o1.setRequestedOrientation(i);
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
            if (this.a.k1.getVisibility() == 0) {
                ViewGroup viewGroup = this.a.b;
                viewGroup.setTranslationY(bm.M(10.0f) + viewGroup.getMeasuredHeight());
                this.a.Y.setAlpha(0);
            }
            this.a.setOnShowListener(null);
            hy3 hy3Var3 = this.a;
            if (z2) {
                TextureView textureView = hy3Var3.i1.getTextureView();
                View controlsView = this.a.i1.getControlsView();
                ImageView textureImageView = this.a.i1.getTextureImageView();
                xe9 B0 = this.a.B0(true, f);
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
                animatorSet.addListener(new v5(this, u8dVar, (byte) 21));
                animatorSet.start();
                return;
            }
            if (hy3Var3.k1.getVisibility() == 0) {
                this.a.k1.setAlpha(1.0f);
                this.a.k1.setVisibility(4);
            }
            u8dVar.run();
            this.a.E();
            return;
        }
        if (a.x) {
            try {
                this.a.o1.startService(new Intent(a.b, BringAppForegroundService.class));
            } catch (Throwable th) {
                zf4.g(th, true);
            }
        }
        hy3 hy3Var4 = this.a;
        if (z2) {
            hy3Var4.setOnShowListener(hy3Var4.H1);
            xe9 B02 = this.a.B0(false, f);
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
            hy3Var4.y0();
        }
        hy3 hy3Var5 = this.a;
        hy3Var5.d0 = true;
        hy3Var5.show();
        if (z2) {
            hy3 hy3Var6 = this.a;
            hy3Var6.F1 = 4;
            hy3Var6.Y.setAlpha(1);
            ViewGroup viewGroup3 = this.a.b;
            viewGroup3.setTranslationY(bm.M(10.0f) + viewGroup3.getMeasuredHeight());
        }
    }

    @Override
    public final TextureView b(View view, boolean z, float f, int i, boolean z2) {
        hy3 hy3Var = this.a;
        Activity activity = hy3Var.o1;
        FrameLayout frameLayout = hy3Var.k1;
        if (z) {
            frameLayout.setVisibility(0);
            frameLayout.setAlpha(1.0f);
            frameLayout.addView(hy3Var.i1.getAspectRatioView());
            hy3Var.D1 = false;
            hy3Var.C1 = z2;
            if (activity != null) {
                try {
                    hy3Var.B1 = activity.getRequestedOrientation();
                    if (z2) {
                        if (((WindowManager) activity.getSystemService("window")).getDefaultDisplay().getRotation() == 3) {
                            activity.setRequestedOrientation(8);
                        } else {
                            activity.setRequestedOrientation(0);
                        }
                    }
                    hy3Var.b.setSystemUiVisibility(1028);
                    return null;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return null;
                }
            }
            return null;
        }
        frameLayout.setVisibility(4);
        hy3Var.C1 = false;
        if (activity != null) {
            try {
                hy3Var.b.setSystemUiVisibility(0);
                activity.setRequestedOrientation(hy3Var.B1);
                return null;
            } catch (Exception e2) {
                zf4.g(e2, true);
                return null;
            }
        }
        return null;
    }

    @Override
    public final void c() {
        hy3 hy3Var = this.a;
        if (hy3Var.i1.f()) {
            hy3Var.E();
        }
    }

    @Override
    public final void e() {
        hy3 hy3Var = this.a;
        dy3 dy3Var = hy3Var.h1;
        dy3Var.setVisibility(0);
        hy3Var.p1.setVisibility(0);
        hy3Var.q1.setVisibility(4);
        dy3Var.setKeepScreenOn(true);
        b9d b9dVar = hy3Var.i1;
        b9dVar.setVisibility(4);
        b9dVar.getControlsView().setVisibility(4);
        b9dVar.getTextureView().setVisibility(4);
        if (b9dVar.getTextureImageView() != null) {
            b9dVar.getTextureImageView().setVisibility(4);
        }
        hy3Var.i1.g(null, null, null, null, false);
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", "messenger.telegram.org");
        try {
            dy3Var.loadUrl(hy3Var.A1, hashMap);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final TextureView f(View view, boolean z, int i, int i2, boolean z2) {
        hy3 hy3Var = this.a;
        b9d b9dVar = hy3Var.i1;
        int[] iArr = hy3Var.u1;
        if (z) {
            view.setTranslationY(0.0f);
            TextureView textureView = new TextureView(hy3Var.o1);
            hy3Var.E0(textureView, i, i2);
            return textureView;
        } else if (z2) {
            hy3Var.E1 = true;
            b9dVar.getAspectRatioView().getLocationInWindow(iArr);
            iArr[0] = iArr[0] - hy3Var.M();
            iArr[1] = (int) (iArr[1] - hy3Var.b.getTranslationY());
            TextureView textureView2 = b9dVar.getTextureView();
            ImageView textureImageView = b9dVar.getTextureImageView();
            AnimatorSet animatorSet = new AnimatorSet();
            Property property = View.SCALE_X;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textureImageView, property, 1.0f);
            Property property2 = View.SCALE_Y;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textureImageView, property2, 1.0f);
            Property property3 = View.TRANSLATION_X;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textureImageView, property3, iArr[0]);
            Property property4 = View.TRANSLATION_Y;
            animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(textureImageView, property4, iArr[1]), ObjectAnimator.ofFloat(textureView2, property, 1.0f), ObjectAnimator.ofFloat(textureView2, property2, 1.0f), ObjectAnimator.ofFloat(textureView2, property3, iArr[0]), ObjectAnimator.ofFloat(textureView2, property4, iArr[1]), ObjectAnimator.ofFloat(hy3Var.b, property4, 0.0f), ObjectAnimator.ofInt(hy3Var.Y, to.d, 51));
            animatorSet.setInterpolator(new DecelerateInterpolator());
            animatorSet.setDuration(250L);
            animatorSet.addListener(new zi2(this, (byte) 17));
            animatorSet.start();
            return null;
        } else {
            hy3Var.b.setTranslationY(0.0f);
            return null;
        }
    }

    @Override
    public final void g(b9d b9dVar, boolean z) {
        Activity activity = this.a.o1;
        if (z) {
            try {
                activity.getWindow().addFlags(128);
                return;
            } catch (Exception e) {
                zf4.g(e, true);
                return;
            }
        }
        try {
            activity.getWindow().clearFlags(128);
        } catch (Exception e2) {
            zf4.g(e2, true);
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
