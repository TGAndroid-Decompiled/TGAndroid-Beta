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
public abstract class e19 extends FrameLayout implements fwb {
    public final nz8 a;
    public final TextView b;
    public final cl2 c;
    public final yh3 d;
    public boolean e;
    public final gn f;
    public final qg6 h;
    public boolean n;

    public e19(e eVar, nz8 nz8Var) {
        super(eVar.getContext());
        t63 t63Var = t63.h;
        this.f = new gn(320L, t63Var);
        this.n = false;
        Context context = eVar.getContext();
        this.a = nz8Var;
        LinearLayout j = op9.j(context, 0);
        addView(j, k1f.d(-1, -2.0f, 55, 16.66f, 11.6f, 16.66f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(kh6.M0(2131746351, null));
        j.addView(textView, k1f.r(-2, -2, 51));
        cl2 cl2Var = new cl2(context);
        this.c = cl2Var;
        cl2Var.getDrawable().r(true, true);
        cl2Var.b(0.3f, 165L, t63Var);
        cl2Var.setTypeface(bm.o());
        cl2Var.setTextSize(bm.M(11.0f));
        cl2Var.setPadding(bm.M(4.33f), 0, bm.M(4.33f), 0);
        cl2Var.setGravity(3);
        j.addView(cl2Var, k1f.t(-1, 17, 51, 4, 1, 4, 0));
        yh3 yh3Var = new yh3(null, context, true, njc.t0, nz8Var);
        this.d = yh3Var;
        yh3Var.setBackgroundColor(0);
        yh3Var.setDialogCellDelegate(new b19((tz8) this, eVar, context));
        yh3Var.H = (byte) 15;
        yh3Var.I = (byte) 83;
        addView(yh3Var, k1f.e(-1, -2, 87));
        updateColors();
        setWillNotDraw(false);
        qg6 qg6Var = new qg6();
        this.h = qg6Var;
        int i = nwb.i6;
        qg6Var.f(nwb.r1(1.25f, nwb.w0(i, nz8Var)), nwb.r1(0.8f, nwb.w0(i, nz8Var)));
        qg6Var.j(8.0f);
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
            scaleX.scaleY(f5).setDuration(420L).setInterpolator(t63.h).start();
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
            boolean D1 = bm.D1();
            int i = chat.participants_count;
            if (D1) {
                iArr[0] = i;
                S = String.valueOf(i);
            } else {
                S = kh6.S(iArr, i);
            }
            cl2Var.c(kh6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S), true, true);
            if (arrayList != null && !arrayList.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            this.e = z2;
            yh3 yh3Var = this.d;
            if (z2) {
                yh3Var.d0(-chat.id, null, 0, false, z3);
            } else {
                pa7 pa7Var = (pa7) k10.g(1, arrayList);
                long j = -chat.id;
                int i2 = pa7Var.k.date;
                if (yh3Var.H0 != j) {
                    yh3Var.x4 = -1;
                }
                yh3Var.H0 = j;
                yh3Var.B4 = System.currentTimeMillis();
                yh3Var.f1 = pa7Var;
                yh3Var.u2 = false;
                yh3Var.N0 = false;
                yh3Var.R0 = i2;
                int i3 = pa7Var.k.edit_date;
                yh3Var.S0 = 0;
                yh3Var.T0 = false;
                yh3Var.l1 = pa7Var.f1();
                yh3Var.U0 = 0;
                yh3Var.V0 = 0;
                yh3Var.W0 = 0;
                yh3Var.X0 = pa7Var.F4();
                yh3Var.g1 = arrayList;
                pa7 pa7Var2 = yh3Var.f1;
                if (pa7Var2 != null) {
                    yh3Var.Y0 = pa7Var2.k.send_state;
                }
                yh3Var.i0(0, z3);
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
        hashSet.add(Integer.valueOf(nwb.L6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float d = this.f.d(this.e);
        if (d > 0.0f) {
            qg6 qg6Var = this.h;
            qg6Var.setAlpha((int) (d * 255.0f));
            RectF rectF = bm.P;
            yh3 yh3Var = this.d;
            rectF.set(yh3Var.getX() + bm.M(yh3Var.I + 6), yh3Var.getY() + bm.M(38.0f), (getWidth() * 0.5f) + yh3Var.getX() + bm.M(yh3Var.I + 6), yh3Var.getY() + bm.M(46.33f));
            qg6Var.e(rectF);
            qg6Var.draw(canvas);
            rectF.set(yh3Var.getX() + bm.M(yh3Var.I + 6), yh3Var.getY() + bm.M(56.0f), (getWidth() * 0.36f) + yh3Var.getX() + bm.M(yh3Var.I + 6), yh3Var.getY() + bm.M(64.33f));
            qg6Var.e(rectF);
            qg6Var.draw(canvas);
            rectF.set(((yh3Var.getX() + yh3Var.getWidth()) - bm.M(16.0f)) - bm.M(43.0f), yh3Var.getY() + bm.M(12.0f), (yh3Var.getX() + yh3Var.getWidth()) - bm.M(16.0f), yh3Var.getY() + bm.M(20.33f));
            qg6Var.e(rectF);
            qg6Var.draw(canvas);
            invalidate();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(102.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        int w0 = nwb.w0(nwb.L6, this.a);
        RectF rectF = ProfileActivity.s7;
        cl2 cl2Var = this.c;
        cl2Var.setTextColor(w0);
        cl2Var.setBackground(nwb.c0(bm.M(9.0f), bm.M(9.0f), nwb.r1(0.1f, w0)));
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
