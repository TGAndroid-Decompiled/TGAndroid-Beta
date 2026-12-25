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
public abstract class g99 extends FrameLayout implements w6c {
    public final z6c a;
    public final TextView b;
    public final sn2 c;
    public final am3 d;
    public boolean e;
    public final io f;
    public final ao6 h;
    public boolean n;

    public g99(e eVar) {
        super(eVar.getContext());
        k93 k93Var = k93.h;
        this.f = new io(320L, k93Var);
        this.n = false;
        Context context = eVar.getContext();
        z6c resourceProvider = eVar.getResourceProvider();
        this.a = resourceProvider;
        LinearLayout j = hd9.j(context, 0);
        addView(j, eff.d(-1, -2.0f, 55, 16.66f, 11.6f, 16.66f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(uo6.M0(2131746249, null));
        j.addView(textView, eff.r(-2, -2, 51));
        sn2 sn2Var = new sn2(context);
        this.c = sn2Var;
        sn2Var.getDrawable().r(true, true);
        sn2Var.b(0.3f, 165L, k93Var);
        sn2Var.setTypeface(cn.o());
        sn2Var.setTextSize(cn.M(11.0f));
        sn2Var.setPadding(cn.M(4.33f), 0, cn.M(4.33f), 0);
        sn2Var.setGravity(3);
        j.addView(sn2Var, eff.t(-1, 17, 51, 4, 1, 4, 0));
        am3 am3Var = new am3(null, context, true, yuc.w0, resourceProvider);
        this.d = am3Var;
        am3Var.setBackgroundColor(0);
        am3Var.setDialogCellDelegate(new d99((x79) this, eVar, context));
        am3Var.K = (byte) 15;
        am3Var.L = (byte) 83;
        addView(am3Var, eff.e(-1, -2, 87));
        updateColors();
        setWillNotDraw(false);
        ao6 ao6Var = new ao6();
        this.h = ao6Var;
        int i = d7c.c6;
        ao6Var.g(d7c.q1(1.25f, d7c.u0(i, resourceProvider)), d7c.q1(0.8f, d7c.u0(i, resourceProvider)));
        ao6Var.k(8.0f);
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
        sn2 sn2Var = this.c;
        sn2Var.a();
        float f4 = 0.0f;
        sn2Var.setPivotX(0.0f);
        float f5 = 1.0f;
        if (z3) {
            ViewPropertyAnimator animate = sn2Var.animate();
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
            scaleX.scaleY(f5).setDuration(420L).setInterpolator(k93.h).start();
        } else {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            sn2Var.setAlpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            sn2Var.setScaleX(f2);
            if (z) {
                f4 = 1.0f;
            }
            sn2Var.setScaleY(f4);
        }
        if (chat != null) {
            int[] iArr = new int[1];
            boolean E1 = cn.E1();
            int i = chat.participants_count;
            if (E1) {
                iArr[0] = i;
                S = String.valueOf(i);
            } else {
                S = uo6.S(iArr, i);
            }
            sn2Var.c(uo6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S), true, true);
            if (arrayList != null && !arrayList.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            this.e = z2;
            am3 am3Var = this.d;
            if (z2) {
                am3Var.b0(-chat.id, null, 0, false, z3);
            } else {
                qh7 qh7Var = (qh7) y50.g(1, arrayList);
                long j = -chat.id;
                int i2 = qh7Var.k.date;
                if (am3Var.K0 != j) {
                    am3Var.A4 = -1;
                }
                am3Var.K0 = j;
                am3Var.E4 = System.currentTimeMillis();
                am3Var.i1 = qh7Var;
                am3Var.x2 = false;
                am3Var.Q0 = false;
                am3Var.U0 = i2;
                int i3 = qh7Var.k.edit_date;
                am3Var.V0 = 0;
                am3Var.W0 = false;
                am3Var.o1 = qh7Var.i1();
                am3Var.X0 = 0;
                am3Var.Y0 = 0;
                am3Var.Z0 = 0;
                am3Var.a1 = qh7Var.R4();
                am3Var.j1 = arrayList;
                qh7 qh7Var2 = am3Var.i1;
                if (qh7Var2 != null) {
                    am3Var.b1 = qh7Var2.k.send_state;
                }
                am3Var.g0(0, z3);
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
        hashSet.add(Integer.valueOf(d7c.F6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float e = this.f.e(this.e);
        if (e > 0.0f) {
            ao6 ao6Var = this.h;
            ao6Var.setAlpha((int) (e * 255.0f));
            RectF rectF = cn.P;
            am3 am3Var = this.d;
            rectF.set(am3Var.getX() + cn.M(am3Var.L + 6), am3Var.getY() + cn.M(38.0f), (getWidth() * 0.5f) + am3Var.getX() + cn.M(am3Var.L + 6), am3Var.getY() + cn.M(46.33f));
            ao6Var.f(rectF);
            ao6Var.draw(canvas);
            rectF.set(am3Var.getX() + cn.M(am3Var.L + 6), am3Var.getY() + cn.M(56.0f), (getWidth() * 0.36f) + am3Var.getX() + cn.M(am3Var.L + 6), am3Var.getY() + cn.M(64.33f));
            ao6Var.f(rectF);
            ao6Var.draw(canvas);
            rectF.set(((am3Var.getX() + am3Var.getWidth()) - cn.M(16.0f)) - cn.M(43.0f), am3Var.getY() + cn.M(12.0f), (am3Var.getX() + am3Var.getWidth()) - cn.M(16.0f), am3Var.getY() + cn.M(20.33f));
            ao6Var.f(rectF);
            ao6Var.draw(canvas);
            invalidate();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(102.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        int u0 = d7c.u0(d7c.F6, this.a);
        RectF rectF = ProfileActivity.o7;
        sn2 sn2Var = this.c;
        sn2Var.setTextColor(u0);
        sn2Var.setBackground(d7c.a0(cn.M(9.0f), cn.M(9.0f), d7c.q1(0.1f, u0)));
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
