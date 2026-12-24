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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public abstract class n39 extends FrameLayout implements h0c {
    public final k0c a;
    public final TextView b;
    public final ol2 c;
    public final ii3 d;
    public boolean e;
    public final gn f;
    public final ci6 h;
    public boolean n;

    public n39(e eVar) {
        super(eVar.getContext());
        a73 a73Var = a73.h;
        this.f = new gn(320L, a73Var);
        this.n = false;
        Context context = eVar.getContext();
        k0c resourceProvider = eVar.getResourceProvider();
        this.a = resourceProvider;
        LinearLayout i = nu9.i(context, 0);
        addView(i, n6f.d(-1, -2.0f, 55, 16.66f, 11.6f, 16.66f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(wi6.M0(2131746277, null));
        i.addView(textView, n6f.r(-2, -2, 51));
        ol2 ol2Var = new ol2(context);
        this.c = ol2Var;
        ol2Var.getDrawable().r(true, true);
        ol2Var.b(0.3f, 165L, a73Var);
        ol2Var.setTypeface(bm.o());
        ol2Var.setTextSize(bm.M(11.0f));
        ol2Var.setPadding(bm.M(4.33f), 0, bm.M(4.33f), 0);
        ol2Var.setGravity(3);
        i.addView(ol2Var, n6f.t(-1, 17, 51, 4, 1, 4, 0));
        ii3 ii3Var = new ii3(null, context, true, znc.t0, resourceProvider);
        this.d = ii3Var;
        ii3Var.setBackgroundColor(0);
        ii3Var.setDialogCellDelegate(new k39((d29) this, eVar, context));
        ii3Var.H = (byte) 15;
        ii3Var.I = (byte) 83;
        addView(ii3Var, n6f.e(-1, -2, 87));
        updateColors();
        setWillNotDraw(false);
        ci6 ci6Var = new ci6();
        this.h = ci6Var;
        int i2 = p0c.c6;
        ci6Var.g(p0c.p1(1.25f, p0c.u0(i2, resourceProvider)), p0c.p1(0.8f, p0c.u0(i2, resourceProvider)));
        ci6Var.k(8.0f);
    }

    public final void a(ArrayList arrayList, TLRPC.Chat chat) {
        boolean z;
        float f;
        float f2;
        String S;
        boolean z2;
        float f3;
        boolean z3 = this.n;
        if (chat != null && chat.participants_count <= 0) {
            z = false;
        } else {
            z = true;
        }
        ol2 ol2Var = this.c;
        ol2Var.a();
        float f4 = 0.0f;
        ol2Var.setPivotX(0.0f);
        float f5 = 1.0f;
        if (z3) {
            ViewPropertyAnimator animate = ol2Var.animate();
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
            scaleX.scaleY(f5).setDuration(420L).setInterpolator(a73.h).start();
        } else {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ol2Var.setAlpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            ol2Var.setScaleX(f2);
            if (z) {
                f4 = 1.0f;
            }
            ol2Var.setScaleY(f4);
        }
        if (chat != null) {
            int[] iArr = new int[1];
            boolean E1 = bm.E1();
            int i = chat.participants_count;
            if (E1) {
                iArr[0] = i;
                S = String.valueOf(i);
            } else {
                S = wi6.S(iArr, i);
            }
            ol2Var.c(wi6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S), true, true);
            if (arrayList != null && !arrayList.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            this.e = z2;
            ii3 ii3Var = this.d;
            if (z2) {
                ii3Var.c0(-chat.id, null, 0, false, z3);
            } else {
                fc7 fc7Var = (fc7) o40.h(1, arrayList);
                long j = -chat.id;
                int i2 = fc7Var.k.date;
                if (ii3Var.H0 != j) {
                    ii3Var.x4 = -1;
                }
                ii3Var.H0 = j;
                ii3Var.B4 = System.currentTimeMillis();
                ii3Var.f1 = fc7Var;
                ii3Var.u2 = false;
                ii3Var.N0 = false;
                ii3Var.R0 = i2;
                int i3 = fc7Var.k.edit_date;
                ii3Var.S0 = 0;
                ii3Var.T0 = false;
                ii3Var.l1 = fc7Var.i1();
                ii3Var.U0 = 0;
                ii3Var.V0 = 0;
                ii3Var.W0 = 0;
                ii3Var.X0 = fc7Var.P4();
                ii3Var.g1 = arrayList;
                fc7 fc7Var2 = ii3Var.f1;
                if (fc7Var2 != null) {
                    ii3Var.Y0 = fc7Var2.k.send_state;
                }
                ii3Var.h0(0, z3);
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
        hashSet.add(Integer.valueOf(p0c.F6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float e = this.f.e(this.e);
        if (e > 0.0f) {
            ci6 ci6Var = this.h;
            ci6Var.setAlpha((int) (e * 255.0f));
            RectF rectF = bm.P;
            ii3 ii3Var = this.d;
            rectF.set(ii3Var.getX() + bm.M(ii3Var.I + 6), ii3Var.getY() + bm.M(38.0f), (getWidth() * 0.5f) + ii3Var.getX() + bm.M(ii3Var.I + 6), ii3Var.getY() + bm.M(46.33f));
            ci6Var.f(rectF);
            ci6Var.draw(canvas);
            rectF.set(ii3Var.getX() + bm.M(ii3Var.I + 6), ii3Var.getY() + bm.M(56.0f), (getWidth() * 0.36f) + ii3Var.getX() + bm.M(ii3Var.I + 6), ii3Var.getY() + bm.M(64.33f));
            ci6Var.f(rectF);
            ci6Var.draw(canvas);
            rectF.set(((ii3Var.getX() + ii3Var.getWidth()) - bm.M(16.0f)) - bm.M(43.0f), ii3Var.getY() + bm.M(12.0f), (ii3Var.getX() + ii3Var.getWidth()) - bm.M(16.0f), ii3Var.getY() + bm.M(20.33f));
            ci6Var.f(rectF);
            ci6Var.draw(canvas);
            invalidate();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(102.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        int u0 = p0c.u0(p0c.F6, this.a);
        RectF rectF = ProfileActivity.g7;
        ol2 ol2Var = this.c;
        ol2Var.setTextColor(u0);
        ol2Var.setBackground(p0c.a0(bm.M(9.0f), bm.M(9.0f), p0c.p1(0.1f, u0)));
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
