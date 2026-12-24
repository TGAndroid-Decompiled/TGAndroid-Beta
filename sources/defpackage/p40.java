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
public final class p40 extends a {
    public final byte L1;
    public final Object M1;

    public p40(byte b, Context context, Object obj) {
        super(context, null);
        this.L1 = b;
        this.M1 = obj;
    }

    @Override
    public final void C() {
        switch (this.L1) {
            case 1:
                super.C();
                ((gq3) this.M1).h.a(false, true);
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
                yo3 yo3Var = ((gq3) this.M1).K3;
                if (yo3Var != null && yo3Var.c()) {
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
                yo3 yo3Var = ((gq3) this.M1).K3;
                if (yo3Var != null && yo3Var.c() && getBackButton() != null) {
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
                ((gq3) this.M1).c0.b(true);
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
            case 5:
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
    public final boolean U(View view) {
        switch (this.L1) {
            case 1:
                if (!super.U(view) && view != ((gq3) this.M1).q0) {
                    return false;
                }
                return true;
            default:
                return super.U(view);
        }
    }

    @Override
    public final void V(View[] viewArr, boolean[] zArr) {
        switch (this.L1) {
            case 1:
                super.V(viewArr, zArr);
                ((gq3) this.M1).h.a(true, true);
                return;
            default:
                super.V(viewArr, zArr);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.L1) {
            case 1:
                gq3 gq3Var = (gq3) this.M1;
                tp3 tp3Var = gq3Var.b0;
                if (tp3Var != null && tp3Var.getAlpha() > 0.0f && gq3Var.b.f) {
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
            case 5:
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
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) this.M1;
                if6 if6Var = profileActivity.b0;
                Rect rect = profileActivity.P2;
                if6Var.getHitRect(rect);
                if (rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void s(boolean z) {
        switch (this.L1) {
            case 1:
                gq3 gq3Var = (gq3) this.M1;
                gq3Var.b0.r.getText().clear();
                if (z && gq3Var.b0.r.isFocused()) {
                    cn.x1(gq3Var.b0.r);
                }
                gq3Var.b0.r.clearFocus();
                gq3Var.c0.b(false);
                return;
            default:
                super.s(z);
                return;
        }
    }

    @Override
    public final void setAlpha(float f) {
        byte b = this.L1;
        Object obj = this.M1;
        switch (b) {
            case 0:
                super.setAlpha(f);
                ((a50) obj).b.invalidate();
                return;
            case 1:
            case 5:
            default:
                super.setAlpha(f);
                return;
            case 2:
                super.setAlpha(f);
                ((PhotoViewer) obj).i0.invalidate();
                return;
            case 3:
                super.setAlpha(f);
                ((wz8) obj).b.invalidate();
                return;
            case 4:
                if (getAlpha() != f) {
                    super.setAlpha(f);
                    ((z19) obj).b.invalidate();
                    return;
                }
                return;
            case 6:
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
                gq3 gq3Var = (gq3) this.M1;
                gq3Var.b0.r.setText(str);
                n7 n7Var = gq3Var.b0.r;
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
            case 4:
                super.setTag(obj);
                z19 z19Var = (z19) this.M1;
                p40 p40Var = z19Var.G1;
                if (p40Var != null && p40Var.getTag() != null) {
                    if (or2.h(l8c.u0(l8c.b5, z19Var.K0)) > 0.699999988079071d) {
                        z = true;
                    } else {
                        z = false;
                    }
                    cn.p3(z19Var, z);
                    return;
                }
                e eVar = z19Var.k1;
                if (eVar != null) {
                    cn.p3(z19Var, eVar.isLightStatusBar());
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
                if (f != getTranslationY() && (view = ((gq3) this.M1).fragmentView) != null) {
                    view.invalidate();
                }
                super.setTranslationY(f);
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public p40(f38 f38Var, Context context, h8c h8cVar, byte b) {
        super(context, h8cVar);
        this.L1 = b;
        this.M1 = f38Var;
    }
}
