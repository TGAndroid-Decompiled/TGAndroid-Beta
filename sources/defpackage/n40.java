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
public final class n40 extends a {
    public final byte L1;
    public final Object M1;

    public n40(byte b, Context context, Object obj) {
        super(context, null);
        this.L1 = b;
        this.M1 = obj;
    }

    @Override
    public final void C() {
        switch (this.L1) {
            case 1:
                super.C();
                ((zp3) this.M1).h.a(false, true);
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
                ro3 ro3Var = ((zp3) this.M1).K3;
                if (ro3Var != null && ro3Var.c()) {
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
                ro3 ro3Var = ((zp3) this.M1).K3;
                if (ro3Var != null && ro3Var.c() && getBackButton() != null) {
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
                ((zp3) this.M1).c0.b(true);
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
    public final boolean V(View view) {
        switch (this.L1) {
            case 1:
                if (!super.V(view) && view != ((zp3) this.M1).q0) {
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
                ((zp3) this.M1).h.a(true, true);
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
                zp3 zp3Var = (zp3) this.M1;
                mp3 mp3Var = zp3Var.b0;
                if (mp3Var != null && mp3Var.getAlpha() > 0.0f && zp3Var.b.f) {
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
                af6 af6Var = profileActivity.b0;
                Rect rect = profileActivity.P2;
                af6Var.getHitRect(rect);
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
                ((y40) obj).b.invalidate();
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
                ((sz8) obj).b.invalidate();
                return;
            case 4:
                if (getAlpha() != f) {
                    super.setAlpha(f);
                    ((w19) obj).b.invalidate();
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
                zp3 zp3Var = (zp3) this.M1;
                zp3Var.b0.r.setText(str);
                n7 n7Var = zp3Var.b0.r;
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
                w19 w19Var = (w19) this.M1;
                n40 n40Var = w19Var.G1;
                if (n40Var != null && n40Var.getTag() != null) {
                    if (gr2.h(ord.u0(ord.b5, w19Var.K0)) > 0.699999988079071d) {
                        z = true;
                    } else {
                        z = false;
                    }
                    an.q3(w19Var, z);
                    return;
                }
                e eVar = w19Var.k1;
                if (eVar != null) {
                    an.q3(w19Var, eVar.isLightStatusBar());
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
                if (f != getTranslationY() && (view = ((zp3) this.M1).fragmentView) != null) {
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
                zp3 zp3Var = (zp3) this.M1;
                zp3Var.b0.r.getText().clear();
                if (z && zp3Var.b0.r.isFocused()) {
                    an.x1(zp3Var.b0.r);
                }
                zp3Var.b0.r.clearFocus();
                zp3Var.c0.b(false);
                return;
            default:
                super.t(z);
                return;
        }
    }

    public n40(a38 a38Var, Context context, krd krdVar, byte b) {
        super(context, krdVar);
        this.L1 = b;
        this.M1 = a38Var;
    }
}
