package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class nw8 extends FrameLayout implements tue {
    public final wue a;
    public final TextView b;
    public final lj2 c;
    public final hh3 d;
    public boolean e;
    public final un f;
    public final ge6 h;
    public boolean n;

    public nw8(ww8 ww8Var, e eVar) {
        super(eVar.getContext());
        t43 t43Var = t43.h;
        this.f = new un(320L, t43Var);
        this.n = false;
        Context context = eVar.getContext();
        wue resourceProvider = eVar.getResourceProvider();
        this.a = resourceProvider;
        LinearLayout j = dd8.j(context, 0);
        addView(j, g2i.d(-1, -2.0f, 55, 16.66f, 11.6f, 16.66f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(rf6.M0(2131746216, null));
        j.addView(textView, g2i.r(-2, -2, 51));
        lj2 lj2Var = new lj2(context);
        this.c = lj2Var;
        lj2Var.getDrawable().r(true, true);
        lj2Var.b(0.3f, 165L, t43Var);
        lj2Var.setTypeface(pm.o());
        lj2Var.setTextSize(pm.M(11.0f));
        lj2Var.setPadding(pm.M(4.33f), 0, pm.M(4.33f), 0);
        lj2Var.setGravity(3);
        j.addView(lj2Var, g2i.t(-1, 17, 51, 4, 1, 4, 0));
        hh3 hh3Var = new hh3(null, context, true, zhf.w0, resourceProvider);
        this.d = hh3Var;
        hh3Var.setBackgroundColor(0);
        hh3Var.setDialogCellDelegate(new sx8(this, eVar, context));
        hh3Var.K = (byte) 15;
        hh3Var.L = (byte) 83;
        addView(hh3Var, g2i.e(-1, -2, 87));
        updateColors();
        setWillNotDraw(false);
        ge6 ge6Var = new ge6();
        this.h = ge6Var;
        int i = ave.c6;
        ge6Var.f(ave.q1(1.25f, ave.u0(i, resourceProvider)), ave.q1(0.8f, ave.u0(i, resourceProvider)));
        ge6Var.j(8.0f);
    }

    public final void a(iqb iqbVar, ArrayList arrayList) {
        boolean z;
        float f;
        float f2;
        String S;
        boolean z2;
        float f3;
        boolean z3 = this.n;
        if (iqbVar != null && iqbVar.participants_count <= 0) {
            z = false;
        } else {
            z = true;
        }
        lj2 lj2Var = this.c;
        lj2Var.a();
        float f4 = 0.0f;
        lj2Var.setPivotX(0.0f);
        float f5 = 1.0f;
        if (z3) {
            ViewPropertyAnimator animate = lj2Var.animate();
            if (z) {
                f4 = 1.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f4);
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.8f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f3);
            if (!z) {
                f5 = 0.8f;
            }
            scaleX.scaleY(f5).setDuration(420L).setInterpolator(t43.h).start();
        } else {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            lj2Var.setAlpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            lj2Var.setScaleX(f2);
            if (z) {
                f4 = 1.0f;
            }
            lj2Var.setScaleY(f4);
        }
        if (iqbVar != null) {
            int[] iArr = new int[1];
            boolean E1 = pm.E1();
            int i = iqbVar.participants_count;
            if (E1) {
                iArr[0] = i;
                S = String.valueOf(i);
            } else {
                S = rf6.S(iArr, i);
            }
            lj2Var.c(rf6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S), true, true);
            if (arrayList != null && !arrayList.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            this.e = z2;
            hh3 hh3Var = this.d;
            if (z2) {
                hh3Var.b0(-iqbVar.id, null, 0, false, z3);
            } else {
                z77 z77Var = (z77) c50.g(1, arrayList);
                long j = -iqbVar.id;
                int i2 = z77Var.k.date;
                if (hh3Var.K0 != j) {
                    hh3Var.B4 = -1;
                }
                hh3Var.K0 = j;
                hh3Var.F4 = System.currentTimeMillis();
                hh3Var.i1 = z77Var;
                hh3Var.y2 = false;
                hh3Var.Q0 = false;
                hh3Var.U0 = i2;
                int i3 = z77Var.k.edit_date;
                hh3Var.V0 = 0;
                hh3Var.W0 = false;
                hh3Var.o1 = z77Var.j1();
                hh3Var.X0 = 0;
                hh3Var.Y0 = 0;
                hh3Var.Z0 = 0;
                hh3Var.a1 = z77Var.T4();
                hh3Var.j1 = arrayList;
                z77 z77Var2 = hh3Var.i1;
                if (z77Var2 != null) {
                    hh3Var.b1 = z77Var2.k.send_state;
                }
                hh3Var.h0(0, z3);
            }
        }
        if (!z3) {
            this.f.g(this.e, true);
        }
        invalidate();
        this.n = true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.F6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float e = this.f.e(this.e);
        if (e > 0.0f) {
            ge6 ge6Var = this.h;
            ge6Var.setAlpha((int) (e * 255.0f));
            RectF rectF = pm.P;
            hh3 hh3Var = this.d;
            rectF.set(hh3Var.getX() + pm.M(hh3Var.L + 6), hh3Var.getY() + pm.M(38.0f), (getWidth() * 0.5f) + hh3Var.getX() + pm.M(hh3Var.L + 6), hh3Var.getY() + pm.M(46.33f));
            ge6Var.e(rectF);
            ge6Var.draw(canvas);
            rectF.set(hh3Var.getX() + pm.M(hh3Var.L + 6), hh3Var.getY() + pm.M(56.0f), (getWidth() * 0.36f) + hh3Var.getX() + pm.M(hh3Var.L + 6), hh3Var.getY() + pm.M(64.33f));
            ge6Var.e(rectF);
            ge6Var.draw(canvas);
            rectF.set(((hh3Var.getX() + hh3Var.getWidth()) - pm.M(16.0f)) - pm.M(43.0f), hh3Var.getY() + pm.M(12.0f), (hh3Var.getX() + hh3Var.getWidth()) - pm.M(16.0f), hh3Var.getY() + pm.M(20.33f));
            ge6Var.e(rectF);
            ge6Var.draw(canvas);
            invalidate();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(102.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        int u0 = ave.u0(ave.F6, this.a);
        RectF rectF = ProfileActivity.o7;
        lj2 lj2Var = this.c;
        lj2Var.setTextColor(u0);
        lj2Var.setBackground(ave.a0(pm.M(9.0f), pm.M(9.0f), ave.q1(0.1f, u0)));
        this.b.setTextColor(u0);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.h != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
