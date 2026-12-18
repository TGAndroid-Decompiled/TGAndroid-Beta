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
public abstract class u89 extends FrameLayout implements c6c {
    public final e79 a;
    public final TextView b;
    public final rm2 c;
    public final yk3 d;
    public boolean e;
    public final hn f;
    public final um6 h;
    public boolean n;

    public u89(e eVar, e79 e79Var) {
        super(eVar.getContext());
        i83 i83Var = i83.h;
        this.f = new hn(320L, i83Var);
        this.n = false;
        Context context = eVar.getContext();
        this.a = e79Var;
        LinearLayout k = le9.k(context, 0);
        addView(k, zdf.d(-1, -2.0f, 55, 16.66f, 11.6f, 16.66f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(cm.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(on6.M0(2131746291, null));
        k.addView(textView, zdf.r(-2, -2, 51));
        rm2 rm2Var = new rm2(context);
        this.c = rm2Var;
        rm2Var.getDrawable().r(true, true);
        rm2Var.b(0.3f, 165L, i83Var);
        rm2Var.setTypeface(cm.o());
        rm2Var.setTextSize(cm.M(11.0f));
        rm2Var.setPadding(cm.M(4.33f), 0, cm.M(4.33f), 0);
        rm2Var.setGravity(3);
        k.addView(rm2Var, zdf.t(-1, 17, 51, 4, 1, 4, 0));
        yk3 yk3Var = new yk3(null, context, true, ztc.w0, e79Var);
        this.d = yk3Var;
        yk3Var.setBackgroundColor(0);
        yk3Var.setDialogCellDelegate(new r89((i79) this, eVar, context));
        yk3Var.K = (byte) 15;
        yk3Var.L = (byte) 83;
        addView(yk3Var, zdf.e(-1, -2, 87));
        updateColors();
        setWillNotDraw(false);
        um6 um6Var = new um6();
        this.h = um6Var;
        int i = j6c.c6;
        um6Var.g(j6c.p1(1.25f, j6c.u0(i, e79Var)), j6c.p1(0.8f, j6c.u0(i, e79Var)));
        um6Var.k(8.0f);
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
        rm2 rm2Var = this.c;
        rm2Var.a();
        float f4 = 0.0f;
        rm2Var.setPivotX(0.0f);
        float f5 = 1.0f;
        if (z3) {
            ViewPropertyAnimator animate = rm2Var.animate();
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
            scaleX.scaleY(f5).setDuration(420L).setInterpolator(i83.h).start();
        } else {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            rm2Var.setAlpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            rm2Var.setScaleX(f2);
            if (z) {
                f4 = 1.0f;
            }
            rm2Var.setScaleY(f4);
        }
        if (chat != null) {
            int[] iArr = new int[1];
            boolean D1 = cm.D1();
            int i = chat.participants_count;
            if (D1) {
                iArr[0] = i;
                S = String.valueOf(i);
            } else {
                S = on6.S(iArr, i);
            }
            rm2Var.c(on6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S), true, true);
            if (arrayList != null && !arrayList.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            this.e = z2;
            yk3 yk3Var = this.d;
            if (z2) {
                yk3Var.c0(-chat.id, null, 0, false, z3);
            } else {
                ug7 ug7Var = (ug7) y40.g(1, arrayList);
                long j = -chat.id;
                int i2 = ug7Var.k.date;
                if (yk3Var.K0 != j) {
                    yk3Var.A4 = -1;
                }
                yk3Var.K0 = j;
                yk3Var.E4 = System.currentTimeMillis();
                yk3Var.i1 = ug7Var;
                yk3Var.x2 = false;
                yk3Var.Q0 = false;
                yk3Var.U0 = i2;
                int i3 = ug7Var.k.edit_date;
                yk3Var.V0 = 0;
                yk3Var.W0 = false;
                yk3Var.o1 = ug7Var.f1();
                yk3Var.X0 = 0;
                yk3Var.Y0 = 0;
                yk3Var.Z0 = 0;
                yk3Var.a1 = ug7Var.K4();
                yk3Var.j1 = arrayList;
                ug7 ug7Var2 = yk3Var.i1;
                if (ug7Var2 != null) {
                    yk3Var.b1 = ug7Var2.k.send_state;
                }
                yk3Var.h0(0, z3);
            }
        }
        if (!z3) {
            this.f.f(this.e, true);
        }
        invalidate();
        this.n = true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.F6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float d = this.f.d(this.e);
        if (d > 0.0f) {
            um6 um6Var = this.h;
            um6Var.setAlpha((int) (d * 255.0f));
            RectF rectF = cm.P;
            yk3 yk3Var = this.d;
            rectF.set(yk3Var.getX() + cm.M(yk3Var.L + 6), yk3Var.getY() + cm.M(38.0f), (getWidth() * 0.5f) + yk3Var.getX() + cm.M(yk3Var.L + 6), yk3Var.getY() + cm.M(46.33f));
            um6Var.f(rectF);
            um6Var.draw(canvas);
            rectF.set(yk3Var.getX() + cm.M(yk3Var.L + 6), yk3Var.getY() + cm.M(56.0f), (getWidth() * 0.36f) + yk3Var.getX() + cm.M(yk3Var.L + 6), yk3Var.getY() + cm.M(64.33f));
            um6Var.f(rectF);
            um6Var.draw(canvas);
            rectF.set(((yk3Var.getX() + yk3Var.getWidth()) - cm.M(16.0f)) - cm.M(43.0f), yk3Var.getY() + cm.M(12.0f), (yk3Var.getX() + yk3Var.getWidth()) - cm.M(16.0f), yk3Var.getY() + cm.M(20.33f));
            um6Var.f(rectF);
            um6Var.draw(canvas);
            invalidate();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(102.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        int u0 = j6c.u0(j6c.F6, this.a);
        RectF rectF = ProfileActivity.v7;
        rm2 rm2Var = this.c;
        rm2Var.setTextColor(u0);
        rm2Var.setBackground(j6c.Z(cm.M(9.0f), cm.M(9.0f), j6c.p1(0.1f, u0)));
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
