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
public abstract class h19 extends FrameLayout implements tie {
    public final wie a;
    public final TextView b;
    public final wk2 c;
    public final xi3 d;
    public boolean e;
    public final sn f;
    public final qh6 h;
    public boolean n;

    public h19(e eVar) {
        super(eVar.getContext());
        h63 h63Var = h63.h;
        this.f = new sn(320L, h63Var);
        this.n = false;
        Context context = eVar.getContext();
        wie resourceProvider = eVar.getResourceProvider();
        this.a = resourceProvider;
        LinearLayout j = g59.j(context, 0);
        addView(j, nqh.d(-1, -2.0f, 55, 16.66f, 11.6f, 16.66f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(nm.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(ki6.M0(2131746249, null));
        j.addView(textView, nqh.r(-2, -2, 51));
        wk2 wk2Var = new wk2(context);
        this.c = wk2Var;
        wk2Var.getDrawable().r(true, true);
        wk2Var.b(0.3f, 165L, h63Var);
        wk2Var.setTypeface(nm.o());
        wk2Var.setTextSize(nm.M(11.0f));
        wk2Var.setPadding(nm.M(4.33f), 0, nm.M(4.33f), 0);
        wk2Var.setGravity(3);
        j.addView(wk2Var, nqh.t(-1, 17, 51, 4, 1, 4, 0));
        xi3 xi3Var = new xi3(null, context, true, b6f.w0, resourceProvider);
        this.d = xi3Var;
        xi3Var.setBackgroundColor(0);
        xi3Var.setDialogCellDelegate(new e19((yz8) this, eVar, context));
        xi3Var.K = (byte) 15;
        xi3Var.L = (byte) 83;
        addView(xi3Var, nqh.e(-1, -2, 87));
        updateColors();
        setWillNotDraw(false);
        qh6 qh6Var = new qh6();
        this.h = qh6Var;
        int i = aje.c6;
        qh6Var.g(aje.q1(1.25f, aje.u0(i, resourceProvider)), aje.q1(0.8f, aje.u0(i, resourceProvider)));
        qh6Var.k(8.0f);
    }

    public final void a(tub tubVar, ArrayList arrayList) {
        boolean z;
        float f;
        float f2;
        String S;
        boolean z2;
        float f3;
        boolean z3 = this.n;
        if (tubVar != null && tubVar.participants_count <= 0) {
            z = false;
        } else {
            z = true;
        }
        wk2 wk2Var = this.c;
        wk2Var.a();
        float f4 = 0.0f;
        wk2Var.setPivotX(0.0f);
        float f5 = 1.0f;
        if (z3) {
            ViewPropertyAnimator animate = wk2Var.animate();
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
            scaleX.scaleY(f5).setDuration(420L).setInterpolator(h63.h).start();
        } else {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            wk2Var.setAlpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            wk2Var.setScaleX(f2);
            if (z) {
                f4 = 1.0f;
            }
            wk2Var.setScaleY(f4);
        }
        if (tubVar != null) {
            int[] iArr = new int[1];
            boolean E1 = nm.E1();
            int i = tubVar.participants_count;
            if (E1) {
                iArr[0] = i;
                S = String.valueOf(i);
            } else {
                S = ki6.S(iArr, i);
            }
            wk2Var.c(ki6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S), true, true);
            if (arrayList != null && !arrayList.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            this.e = z2;
            xi3 xi3Var = this.d;
            if (z2) {
                xi3Var.d0(-tubVar.id, null, 0, false, z3);
            } else {
                xa7 xa7Var = (xa7) h50.g(1, arrayList);
                long j = -tubVar.id;
                int i2 = xa7Var.k.date;
                if (xi3Var.K0 != j) {
                    xi3Var.B4 = -1;
                }
                xi3Var.K0 = j;
                xi3Var.F4 = System.currentTimeMillis();
                xi3Var.i1 = xa7Var;
                xi3Var.y2 = false;
                xi3Var.Q0 = false;
                xi3Var.U0 = i2;
                int i3 = xa7Var.k.edit_date;
                xi3Var.V0 = 0;
                xi3Var.W0 = false;
                xi3Var.o1 = xa7Var.j1();
                xi3Var.X0 = 0;
                xi3Var.Y0 = 0;
                xi3Var.Z0 = 0;
                xi3Var.a1 = xa7Var.S4();
                xi3Var.j1 = arrayList;
                xa7 xa7Var2 = xi3Var.i1;
                if (xa7Var2 != null) {
                    xi3Var.b1 = xa7Var2.k.send_state;
                }
                xi3Var.j0(0, z3);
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
        hashSet.add(Integer.valueOf(aje.F6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float e = this.f.e(this.e);
        if (e > 0.0f) {
            qh6 qh6Var = this.h;
            qh6Var.setAlpha((int) (e * 255.0f));
            RectF rectF = nm.P;
            xi3 xi3Var = this.d;
            rectF.set(xi3Var.getX() + nm.M(xi3Var.L + 6), xi3Var.getY() + nm.M(38.0f), (getWidth() * 0.5f) + xi3Var.getX() + nm.M(xi3Var.L + 6), xi3Var.getY() + nm.M(46.33f));
            qh6Var.f(rectF);
            qh6Var.draw(canvas);
            rectF.set(xi3Var.getX() + nm.M(xi3Var.L + 6), xi3Var.getY() + nm.M(56.0f), (getWidth() * 0.36f) + xi3Var.getX() + nm.M(xi3Var.L + 6), xi3Var.getY() + nm.M(64.33f));
            qh6Var.f(rectF);
            qh6Var.draw(canvas);
            rectF.set(((xi3Var.getX() + xi3Var.getWidth()) - nm.M(16.0f)) - nm.M(43.0f), xi3Var.getY() + nm.M(12.0f), (xi3Var.getX() + xi3Var.getWidth()) - nm.M(16.0f), xi3Var.getY() + nm.M(20.33f));
            qh6Var.f(rectF);
            qh6Var.draw(canvas);
            invalidate();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(102.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        int u0 = aje.u0(aje.F6, this.a);
        RectF rectF = ProfileActivity.o7;
        wk2 wk2Var = this.c;
        wk2Var.setTextColor(u0);
        wk2Var.setBackground(aje.a0(nm.M(9.0f), nm.M(9.0f), aje.q1(0.1f, u0)));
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
