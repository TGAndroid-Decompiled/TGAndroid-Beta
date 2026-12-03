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
public final class v20 extends a {
    public final byte I1;
    public final Object J1;

    public v20(byte b, Context context, Object obj) {
        super(context, null);
        this.I1 = b;
        this.J1 = obj;
    }

    @Override
    public final void A() {
        switch (this.I1) {
            case 1:
                super.A();
                ((sl3) this.J1).h.a(false, true);
                return;
            default:
                super.A();
                return;
        }
    }

    @Override
    public final boolean E() {
        switch (this.I1) {
            case 1:
                kk3 kk3Var = ((sl3) this.J1).H3;
                if (kk3Var != null && kk3Var.c()) {
                    return true;
                }
                return false;
            default:
                return super.E();
        }
    }

    @Override
    public final void F(boolean z) {
        float f;
        switch (this.I1) {
            case 1:
                kk3 kk3Var = ((sl3) this.J1).H3;
                if (kk3Var != null && kk3Var.c() && getBackButton() != null) {
                    ViewPropertyAnimator animate = getBackButton().animate();
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    animate.alpha(f).start();
                }
                super.F(z);
                return;
            default:
                super.F(z);
                return;
        }
    }

    @Override
    public final void I(String str) {
        switch (this.I1) {
            case 1:
                ((sl3) this.J1).Z.b(true);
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
        switch (this.I1) {
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) this.J1;
                super.L(i, z);
                if (!z) {
                    profileActivity.I5 = i;
                    profileActivity.W3();
                    ImageView imageView2 = profileActivity.Y0;
                    if (imageView2 != null) {
                        imageView2.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                    }
                }
                if (profileActivity.J0 && (imageView = this.e) != null) {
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
        switch (this.I1) {
            case 1:
                if (!super.U(view) && view != ((sl3) this.J1).n0) {
                    return false;
                }
                return true;
            default:
                return super.U(view);
        }
    }

    @Override
    public final void V(View[] viewArr, boolean[] zArr) {
        switch (this.I1) {
            case 1:
                super.V(viewArr, zArr);
                ((sl3) this.J1).h.a(true, true);
                return;
            default:
                super.V(viewArr, zArr);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.I1) {
            case 1:
                sl3 sl3Var = (sl3) this.J1;
                fl3 fl3Var = sl3Var.Y;
                if (fl3Var != null && fl3Var.getAlpha() > 0.0f && sl3Var.b.f) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.I1) {
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                RectF rectF = ProfileActivity.a7;
                ((ProfileActivity) this.J1).i4(false);
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.I1) {
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) this.J1;
                b66 b66Var = profileActivity.Y;
                Rect rect = profileActivity.M2;
                b66Var.getHitRect(rect);
                if (rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void r(boolean z) {
        switch (this.I1) {
            case 1:
                sl3 sl3Var = (sl3) this.J1;
                sl3Var.Y.r.getText().clear();
                if (z && sl3Var.Y.r.isFocused()) {
                    pl.v1(sl3Var.Y.r);
                }
                sl3Var.Y.r.clearFocus();
                sl3Var.Z.b(false);
                return;
            default:
                super.r(z);
                return;
        }
    }

    @Override
    public final void setAlpha(float f) {
        byte b = this.I1;
        Object obj = this.J1;
        switch (b) {
            case 0:
                super.setAlpha(f);
                ((g30) obj).b.invalidate();
                return;
            case 1:
            case 5:
            default:
                super.setAlpha(f);
                return;
            case 2:
                super.setAlpha(f);
                ((PhotoViewer) obj).f0.invalidate();
                return;
            case 3:
                super.setAlpha(f);
                ((bo8) obj).b.invalidate();
                return;
            case 4:
                if (getAlpha() != f) {
                    super.setAlpha(f);
                    ((dq8) obj).b.invalidate();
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
        switch (this.I1) {
            case 1:
                sl3 sl3Var = (sl3) this.J1;
                sl3Var.Y.r.setText(str);
                l7 l7Var = sl3Var.Y.r;
                l7Var.setSelection(l7Var.length());
                return;
            default:
                super.setSearchFieldText(str);
                return;
        }
    }

    @Override
    public final void setTag(Object obj) {
        boolean z;
        switch (this.I1) {
            case 4:
                super.setTag(obj);
                dq8 dq8Var = (dq8) this.J1;
                v20 v20Var = dq8Var.D1;
                if (v20Var != null && v20Var.getTag() != null) {
                    if (mo2.h(wtb.v0(wtb.h5, dq8Var.H0)) > 0.699999988079071d) {
                        z = true;
                    } else {
                        z = false;
                    }
                    pl.n3(dq8Var, z);
                    return;
                }
                e eVar = dq8Var.h1;
                if (eVar != null) {
                    pl.n3(dq8Var, eVar.isLightStatusBar());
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
        switch (this.I1) {
            case 1:
                if (f != getTranslationY() && (view = ((sl3) this.J1).fragmentView) != null) {
                    view.invalidate();
                }
                super.setTranslationY(f);
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public v20(as7 as7Var, Context context, stb stbVar, byte b) {
        super(context, stbVar);
        this.I1 = b;
        this.J1 = as7Var;
    }
}
