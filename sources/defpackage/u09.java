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
public abstract class u09 extends FrameLayout implements bwb {
    public final ez8 a;
    public final TextView b;
    public final cl2 c;
    public final xh3 d;
    public boolean e;
    public final fn f;
    public final pg6 h;
    public boolean n;

    public u09(e eVar, ez8 ez8Var) {
        super(eVar.getContext());
        r63 r63Var = r63.h;
        this.f = new fn(320L, r63Var);
        this.n = false;
        Context context = eVar.getContext();
        this.a = ez8Var;
        LinearLayout j = gp9.j(context, 0);
        addView(j, b1f.d(-1, -2.0f, 55, 16.66f, 11.6f, 16.66f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(am.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(jh6.M0(2131746343, null));
        j.addView(textView, b1f.r(-2, -2, 51));
        cl2 cl2Var = new cl2(context);
        this.c = cl2Var;
        cl2Var.getDrawable().r(true, true);
        cl2Var.b(0.3f, 165L, r63Var);
        cl2Var.setTypeface(am.o());
        cl2Var.setTextSize(am.M(11.0f));
        cl2Var.setPadding(am.M(4.33f), 0, am.M(4.33f), 0);
        cl2Var.setGravity(3);
        j.addView(cl2Var, b1f.t(-1, 17, 51, 4, 1, 4, 0));
        xh3 xh3Var = new xh3(null, context, true, djc.t0, ez8Var);
        this.d = xh3Var;
        xh3Var.setBackgroundColor(0);
        xh3Var.setDialogCellDelegate(new r09((kz8) this, eVar, context));
        xh3Var.H = (byte) 15;
        xh3Var.I = (byte) 83;
        addView(xh3Var, b1f.e(-1, -2, 87));
        updateColors();
        setWillNotDraw(false);
        pg6 pg6Var = new pg6();
        this.h = pg6Var;
        int i = jwb.i6;
        pg6Var.f(jwb.r1(1.25f, jwb.w0(i, ez8Var)), jwb.r1(0.8f, jwb.w0(i, ez8Var)));
        pg6Var.j(8.0f);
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
        cl2 cl2Var = this.c;
        cl2Var.a();
        float f4 = 0.0f;
        cl2Var.setPivotX(0.0f);
        float f5 = 1.0f;
        if (z3) {
            ViewPropertyAnimator animate = cl2Var.animate();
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
            scaleX.scaleY(f5).setDuration(420L).setInterpolator(r63.h).start();
        } else {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            cl2Var.setAlpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            cl2Var.setScaleX(f2);
            if (z) {
                f4 = 1.0f;
            }
            cl2Var.setScaleY(f4);
        }
        if (chat != null) {
            int[] iArr = new int[1];
            boolean D1 = am.D1();
            int i = chat.participants_count;
            if (D1) {
                iArr[0] = i;
                S = String.valueOf(i);
            } else {
                S = jh6.S(iArr, i);
            }
            cl2Var.c(jh6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S), true, true);
            if (arrayList != null && !arrayList.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            this.e = z2;
            xh3 xh3Var = this.d;
            if (z2) {
                xh3Var.d0(-chat.id, null, 0, false, z3);
            } else {
                ca7 ca7Var = (ca7) j10.g(1, arrayList);
                long j = -chat.id;
                int i2 = ca7Var.k.date;
                if (xh3Var.H0 != j) {
                    xh3Var.x4 = -1;
                }
                xh3Var.H0 = j;
                xh3Var.B4 = System.currentTimeMillis();
                xh3Var.f1 = ca7Var;
                xh3Var.u2 = false;
                xh3Var.N0 = false;
                xh3Var.R0 = i2;
                int i3 = ca7Var.k.edit_date;
                xh3Var.S0 = 0;
                xh3Var.T0 = false;
                xh3Var.l1 = ca7Var.f1();
                xh3Var.U0 = 0;
                xh3Var.V0 = 0;
                xh3Var.W0 = 0;
                xh3Var.X0 = ca7Var.F4();
                xh3Var.g1 = arrayList;
                ca7 ca7Var2 = xh3Var.f1;
                if (ca7Var2 != null) {
                    xh3Var.Y0 = ca7Var2.k.send_state;
                }
                xh3Var.i0(0, z3);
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
        hashSet.add(Integer.valueOf(jwb.L6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float d = this.f.d(this.e);
        if (d > 0.0f) {
            pg6 pg6Var = this.h;
            pg6Var.setAlpha((int) (d * 255.0f));
            RectF rectF = am.P;
            xh3 xh3Var = this.d;
            rectF.set(xh3Var.getX() + am.M(xh3Var.I + 6), xh3Var.getY() + am.M(38.0f), (getWidth() * 0.5f) + xh3Var.getX() + am.M(xh3Var.I + 6), xh3Var.getY() + am.M(46.33f));
            pg6Var.e(rectF);
            pg6Var.draw(canvas);
            rectF.set(xh3Var.getX() + am.M(xh3Var.I + 6), xh3Var.getY() + am.M(56.0f), (getWidth() * 0.36f) + xh3Var.getX() + am.M(xh3Var.I + 6), xh3Var.getY() + am.M(64.33f));
            pg6Var.e(rectF);
            pg6Var.draw(canvas);
            rectF.set(((xh3Var.getX() + xh3Var.getWidth()) - am.M(16.0f)) - am.M(43.0f), xh3Var.getY() + am.M(12.0f), (xh3Var.getX() + xh3Var.getWidth()) - am.M(16.0f), xh3Var.getY() + am.M(20.33f));
            pg6Var.e(rectF);
            pg6Var.draw(canvas);
            invalidate();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(102.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        int w0 = jwb.w0(jwb.L6, this.a);
        RectF rectF = ProfileActivity.s7;
        cl2 cl2Var = this.c;
        cl2Var.setTextColor(w0);
        cl2Var.setBackground(jwb.c0(am.M(9.0f), am.M(9.0f), jwb.r1(0.1f, w0)));
        this.b.setTextColor(w0);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.h != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
