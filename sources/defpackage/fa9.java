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
public abstract class fa9 extends FrameLayout implements e8c {
    public final h8c a;
    public final TextView b;
    public final un2 c;
    public final cm3 d;
    public boolean e;
    public final io f;
    public final do6 h;
    public boolean n;

    public fa9(e eVar) {
        super(eVar.getContext());
        m93 m93Var = m93.h;
        this.f = new io(320L, m93Var);
        this.n = false;
        Context context = eVar.getContext();
        h8c resourceProvider = eVar.getResourceProvider();
        this.a = resourceProvider;
        LinearLayout j = dg9.j(context, 0);
        addView(j, mgf.d(-1, -2.0f, 55, 16.66f, 11.6f, 16.66f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(xo6.M0(2131746246, null));
        j.addView(textView, mgf.r(-2, -2, 51));
        un2 un2Var = new un2(context);
        this.c = un2Var;
        un2Var.getDrawable().r(true, true);
        un2Var.b(0.3f, 165L, m93Var);
        un2Var.setTypeface(cn.o());
        un2Var.setTextSize(cn.M(11.0f));
        un2Var.setPadding(cn.M(4.33f), 0, cn.M(4.33f), 0);
        un2Var.setGravity(3);
        j.addView(un2Var, mgf.t(-1, 17, 51, 4, 1, 4, 0));
        cm3 cm3Var = new cm3(null, context, true, hwc.w0, resourceProvider);
        this.d = cm3Var;
        cm3Var.setBackgroundColor(0);
        cm3Var.setDialogCellDelegate(new ca9((u89) this, eVar, context));
        cm3Var.K = (byte) 15;
        cm3Var.L = (byte) 83;
        addView(cm3Var, mgf.e(-1, -2, 87));
        updateColors();
        setWillNotDraw(false);
        do6 do6Var = new do6();
        this.h = do6Var;
        int i = l8c.c6;
        do6Var.g(l8c.q1(1.25f, l8c.u0(i, resourceProvider)), l8c.q1(0.8f, l8c.u0(i, resourceProvider)));
        do6Var.k(8.0f);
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
        un2 un2Var = this.c;
        un2Var.a();
        float f4 = 0.0f;
        un2Var.setPivotX(0.0f);
        float f5 = 1.0f;
        if (z3) {
            ViewPropertyAnimator animate = un2Var.animate();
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
            scaleX.scaleY(f5).setDuration(420L).setInterpolator(m93.h).start();
        } else {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            un2Var.setAlpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            un2Var.setScaleX(f2);
            if (z) {
                f4 = 1.0f;
            }
            un2Var.setScaleY(f4);
        }
        if (chat != null) {
            int[] iArr = new int[1];
            boolean E1 = cn.E1();
            int i = chat.participants_count;
            if (E1) {
                iArr[0] = i;
                S = String.valueOf(i);
            } else {
                S = xo6.S(iArr, i);
            }
            un2Var.c(xo6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S), true, true);
            if (arrayList != null && !arrayList.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            this.e = z2;
            cm3 cm3Var = this.d;
            if (z2) {
                cm3Var.b0(-chat.id, null, 0, false, z3);
            } else {
                fi7 fi7Var = (fi7) y50.g(1, arrayList);
                long j = -chat.id;
                int i2 = fi7Var.k.date;
                if (cm3Var.K0 != j) {
                    cm3Var.A4 = -1;
                }
                cm3Var.K0 = j;
                cm3Var.E4 = System.currentTimeMillis();
                cm3Var.i1 = fi7Var;
                cm3Var.x2 = false;
                cm3Var.Q0 = false;
                cm3Var.U0 = i2;
                int i3 = fi7Var.k.edit_date;
                cm3Var.V0 = 0;
                cm3Var.W0 = false;
                cm3Var.o1 = fi7Var.i1();
                cm3Var.X0 = 0;
                cm3Var.Y0 = 0;
                cm3Var.Z0 = 0;
                cm3Var.a1 = fi7Var.R4();
                cm3Var.j1 = arrayList;
                fi7 fi7Var2 = cm3Var.i1;
                if (fi7Var2 != null) {
                    cm3Var.b1 = fi7Var2.k.send_state;
                }
                cm3Var.g0(0, z3);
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
        hashSet.add(Integer.valueOf(l8c.F6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float e = this.f.e(this.e);
        if (e > 0.0f) {
            do6 do6Var = this.h;
            do6Var.setAlpha((int) (e * 255.0f));
            RectF rectF = cn.P;
            cm3 cm3Var = this.d;
            rectF.set(cm3Var.getX() + cn.M(cm3Var.L + 6), cm3Var.getY() + cn.M(38.0f), (getWidth() * 0.5f) + cm3Var.getX() + cn.M(cm3Var.L + 6), cm3Var.getY() + cn.M(46.33f));
            do6Var.f(rectF);
            do6Var.draw(canvas);
            rectF.set(cm3Var.getX() + cn.M(cm3Var.L + 6), cm3Var.getY() + cn.M(56.0f), (getWidth() * 0.36f) + cm3Var.getX() + cn.M(cm3Var.L + 6), cm3Var.getY() + cn.M(64.33f));
            do6Var.f(rectF);
            do6Var.draw(canvas);
            rectF.set(((cm3Var.getX() + cm3Var.getWidth()) - cn.M(16.0f)) - cn.M(43.0f), cm3Var.getY() + cn.M(12.0f), (cm3Var.getX() + cm3Var.getWidth()) - cn.M(16.0f), cm3Var.getY() + cn.M(20.33f));
            do6Var.f(rectF);
            do6Var.draw(canvas);
            invalidate();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(102.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        int u0 = l8c.u0(l8c.F6, this.a);
        RectF rectF = ProfileActivity.o7;
        un2 un2Var = this.c;
        un2Var.setTextColor(u0);
        un2Var.setBackground(l8c.a0(cn.M(9.0f), cn.M(9.0f), l8c.q1(0.1f, u0)));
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
