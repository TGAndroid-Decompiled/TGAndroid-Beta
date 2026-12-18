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
public final class o30 extends a {
    public final byte L1;
    public final Object M1;

    public o30(byte b, Context context, Object obj) {
        super(context, null);
        this.L1 = b;
        this.M1 = obj;
    }

    @Override
    public final void A() {
        switch (this.L1) {
            case 1:
                super.A();
                ((bp3) this.M1).h.a(false, true);
                return;
            default:
                super.A();
                return;
        }
    }

    @Override
    public final boolean D() {
        switch (this.L1) {
            case 1:
                tn3 tn3Var = ((bp3) this.M1).K3;
                if (tn3Var != null && tn3Var.c()) {
                    return true;
                }
                return false;
            default:
                return super.D();
        }
    }

    @Override
    public final void E(boolean z) {
        float f;
        switch (this.L1) {
            case 1:
                tn3 tn3Var = ((bp3) this.M1).K3;
                if (tn3Var != null && tn3Var.c() && getBackButton() != null) {
                    ViewPropertyAnimator animate = getBackButton().animate();
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    animate.alpha(f).start();
                }
                super.E(z);
                return;
            default:
                super.E(z);
                return;
        }
    }

    @Override
    public final void G(String str) {
        switch (this.L1) {
            case 1:
                ((bp3) this.M1).c0.b(true);
                setSearchFieldText("");
                return;
            default:
                super.G(str);
                return;
        }
    }

    @Override
    public final void J(int i, boolean z) {
        ImageView imageView;
        switch (this.L1) {
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) this.M1;
                super.J(i, z);
                if (!z) {
                    profileActivity.Z5 = i;
                    profileActivity.o4();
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
                super.J(i, z);
                return;
        }
    }

    @Override
    public final boolean T(View view) {
        switch (this.L1) {
            case 1:
                if (!super.T(view) && view != ((bp3) this.M1).q0) {
                    return false;
                }
                return true;
            default:
                return super.T(view);
        }
    }

    @Override
    public final void U(View[] viewArr, boolean[] zArr) {
        switch (this.L1) {
            case 1:
                super.U(viewArr, zArr);
                ((bp3) this.M1).h.a(true, true);
                return;
            default:
                super.U(viewArr, zArr);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.L1) {
            case 1:
                bp3 bp3Var = (bp3) this.M1;
                oo3 oo3Var = bp3Var.b0;
                if (oo3Var != null && oo3Var.getAlpha() > 0.0f && bp3Var.b.f) {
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
                RectF rectF = ProfileActivity.v7;
                ((ProfileActivity) this.M1).A4(false);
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
                la6 la6Var = profileActivity.b0;
                Rect rect = profileActivity.P2;
                la6Var.getHitRect(rect);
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
        switch (this.L1) {
            case 1:
                bp3 bp3Var = (bp3) this.M1;
                bp3Var.b0.r.getText().clear();
                if (z && bp3Var.b0.r.isFocused()) {
                    cm.w1(bp3Var.b0.r);
                }
                bp3Var.b0.r.clearFocus();
                bp3Var.c0.b(false);
                return;
            default:
                super.r(z);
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
                ((z30) obj).b.invalidate();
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
                ((jy8) obj).b.invalidate();
                return;
            case 4:
                if (getAlpha() != f) {
                    super.setAlpha(f);
                    ((m09) obj).b.invalidate();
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
                bp3 bp3Var = (bp3) this.M1;
                bp3Var.b0.r.setText(str);
                n7 n7Var = bp3Var.b0.r;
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
                m09 m09Var = (m09) this.M1;
                o30 o30Var = m09Var.G1;
                if (o30Var != null && o30Var.getTag() != null) {
                    if (lq2.h(j6c.u0(j6c.b5, m09Var.K0)) > 0.699999988079071d) {
                        z = true;
                    } else {
                        z = false;
                    }
                    cm.o3(m09Var, z);
                    return;
                }
                e eVar = m09Var.k1;
                if (eVar != null) {
                    cm.o3(m09Var, eVar.isLightStatusBar());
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
                if (f != getTranslationY() && (view = ((bp3) this.M1).fragmentView) != null) {
                    view.invalidate();
                }
                super.setTranslationY(f);
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public o30(r18 r18Var, Context context, f6c f6cVar, byte b) {
        super(context, f6cVar);
        this.L1 = b;
        this.M1 = r18Var;
    }
}
