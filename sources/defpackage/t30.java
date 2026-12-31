package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
public final class t30 extends a {
    public final byte L1;
    public final Object M1;

    public t30(byte b, Context context, Object obj) {
        super(context, null);
        this.L1 = b;
        this.M1 = obj;
    }

    @Override
    public final void C() {
        switch (this.L1) {
            case 1:
                super.C();
                ((jl3) this.M1).h.a(false, true);
                return;
            default:
                super.C();
                return;
        }
    }

    @Override
    public final boolean F() {
        switch (this.L1) {
            case 1:
                ek3 ek3Var = ((jl3) this.M1).K3;
                if (ek3Var != null && ek3Var.c()) {
                    return true;
                }
                return false;
            default:
                return super.F();
        }
    }

    @Override
    public final void G(boolean z) {
        float f;
        switch (this.L1) {
            case 1:
                ek3 ek3Var = ((jl3) this.M1).K3;
                if (ek3Var != null && ek3Var.c() && getBackButton() != null) {
                    ViewPropertyAnimator animate = getBackButton().animate();
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    animate.alpha(f).start();
                }
                super.G(z);
                return;
            default:
                super.G(z);
                return;
        }
    }

    @Override
    public final void I(String str) {
        switch (this.L1) {
            case 1:
                ((jl3) this.M1).c0.b(true);
                setSearchFieldText("");
                return;
            default:
                super.I(str);
                return;
        }
    }

    @Override
    public final void L(int i, boolean z) {
        ImageView imageView;
        switch (this.L1) {
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) this.M1;
                super.L(i, z);
                if (!z) {
                    profileActivity.T5 = i;
                    profileActivity.t4();
                    ImageView imageView2 = profileActivity.b1;
                    if (imageView2 != null) {
                        imageView2.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                    }
                }
                if (profileActivity.M0 && (imageView = this.e) != null) {
                    imageView.setColorFilter(i, PorterDuff.Mode.SRC_IN);
                    return;
                }
                return;
            default:
                super.L(i, z);
                return;
        }
    }

    @Override
    public final boolean V(View view) {
        switch (this.L1) {
            case 1:
                if (!super.V(view) && view != ((jl3) this.M1).q0) {
                    return false;
                }
                return true;
            default:
                return super.V(view);
        }
    }

    @Override
    public final void W(View[] viewArr, boolean[] zArr) {
        switch (this.L1) {
            case 1:
                super.W(viewArr, zArr);
                ((jl3) this.M1).h.a(true, true);
                return;
            default:
                super.W(viewArr, zArr);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.L1) {
            case 1:
                jl3 jl3Var = (jl3) this.M1;
                xk3 xk3Var = jl3Var.b0;
                if (xk3Var != null && xk3Var.getAlpha() > 0.0f && jl3Var.b.f) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.L1) {
            case 6:
                super.onLayout(z, i, i2, i3, i4);
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) this.M1).F4(false);
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.L1) {
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) this.M1;
                ju5 ju5Var = profileActivity.b0;
                Rect rect = profileActivity.P2;
                ju5Var.getHitRect(rect);
                if (rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void setAlpha(float f) {
        byte b = this.L1;
        Object obj = this.M1;
        switch (b) {
            case 0:
                super.setAlpha(f);
                ((e40) obj).b.invalidate();
                return;
            case 1:
            case 6:
            default:
                super.setAlpha(f);
                return;
            case 2:
                super.setAlpha(f);
                ((vc8) obj).b.invalidate();
                return;
            case 3:
                super.setAlpha(f);
                ((PhotoViewer) obj).i0.invalidate();
                return;
            case 4:
                super.setAlpha(f);
                ((do8) obj).b.invalidate();
                return;
            case 5:
                if (getAlpha() != f) {
                    super.setAlpha(f);
                    ((gq8) obj).b.invalidate();
                    return;
                }
                return;
            case 7:
                super.setAlpha(f);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                secretMediaViewer.r.setAlpha(f);
                secretMediaViewer.n.setAlpha(f);
                return;
        }
    }

    @Override
    public final void setSearchFieldText(String str) {
        switch (this.L1) {
            case 1:
                jl3 jl3Var = (jl3) this.M1;
                jl3Var.b0.r.setText(str);
                n7 n7Var = jl3Var.b0.r;
                n7Var.setSelection(n7Var.length());
                return;
            default:
                super.setSearchFieldText(str);
                return;
        }
    }

    @Override
    public final void setTag(Object obj) {
        boolean z;
        switch (this.L1) {
            case 5:
                super.setTag(obj);
                gq8 gq8Var = (gq8) this.M1;
                t30 t30Var = gq8Var.G1;
                if (t30Var != null && t30Var.getTag() != null) {
                    if (en2.h(ave.u0(ave.b5, gq8Var.K0)) > 0.699999988079071d) {
                        z = true;
                    } else {
                        z = false;
                    }
                    pm.q3(gq8Var, z);
                    return;
                }
                e eVar = gq8Var.k1;
                if (eVar != null) {
                    pm.q3(gq8Var, eVar.isLightStatusBar());
                    return;
                }
                return;
            default:
                super.setTag(obj);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        View view;
        switch (this.L1) {
            case 1:
                if (f != getTranslationY() && (view = ((jl3) this.M1).fragmentView) != null) {
                    view.invalidate();
                }
                super.setTranslationY(f);
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    @Override
    public final void t(boolean z) {
        switch (this.L1) {
            case 1:
                jl3 jl3Var = (jl3) this.M1;
                jl3Var.b0.r.getText().clear();
                if (z && jl3Var.b0.r.isFocused()) {
                    pm.x1(jl3Var.b0.r);
                }
                jl3Var.b0.r.clearFocus();
                jl3Var.c0.b(false);
                return;
            default:
                super.t(z);
                return;
        }
    }

    public t30(ss7 ss7Var, Context context, wue wueVar, byte b) {
        super(context, wueVar);
        this.L1 = b;
        this.M1 = ss7Var;
    }
}
