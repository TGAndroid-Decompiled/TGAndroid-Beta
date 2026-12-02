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
public abstract class nx8 extends FrameLayout implements xsb {
    public final atb a;
    public final TextView b;
    public final gk2 c;
    public final tg3 d;
    public boolean e;
    public final lm f;
    public final ae6 h;
    public boolean n;

    public nx8(e eVar) {
        super(eVar.getContext());
        q53 q53Var = q53.h;
        this.f = new lm(320L, q53Var);
        this.n = false;
        Context context = eVar.getContext();
        atb resourceProvider = eVar.getResourceProvider();
        this.a = resourceProvider;
        LinearLayout i = nm9.i(context, 0);
        addView(i, vxe.d(-1, -2.0f, 55, 16.66f, 11.6f, 16.66f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(ue6.M0(2131746399, null));
        i.addView(textView, vxe.r(-2, -2, 51));
        gk2 gk2Var = new gk2(context);
        this.c = gk2Var;
        gk2Var.getDrawable().r(true, true);
        gk2Var.b(0.3f, 165L, q53Var);
        gk2Var.setTypeface(gl.o());
        gk2Var.setTextSize(gl.M(11.0f));
        gk2Var.setPadding(gl.M(4.33f), 0, gl.M(4.33f), 0);
        gk2Var.setGravity(3);
        i.addView(gk2Var, vxe.t(-1, 17, 51, 4, 1, 4, 0));
        tg3 tg3Var = new tg3(null, context, true, dgc.t0, resourceProvider);
        this.d = tg3Var;
        tg3Var.setBackgroundColor(0);
        tg3Var.setDialogCellDelegate(new kx8((fw8) this, eVar, context));
        tg3Var.I = (byte) 15;
        tg3Var.J = (byte) 83;
        addView(tg3Var, vxe.e(-1, -2, 87));
        updateColors();
        setWillNotDraw(false);
        ae6 ae6Var = new ae6();
        this.h = ae6Var;
        int i2 = etb.i6;
        ae6Var.f(etb.p1(1.25f, etb.v0(i2, resourceProvider)), etb.p1(0.8f, etb.v0(i2, resourceProvider)));
        ae6Var.j(8.0f);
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
        gk2 gk2Var = this.c;
        gk2Var.a();
        float f4 = 0.0f;
        gk2Var.setPivotX(0.0f);
        float f5 = 1.0f;
        if (z3) {
            ViewPropertyAnimator animate = gk2Var.animate();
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
            scaleX.scaleY(f5).setDuration(420L).setInterpolator(q53.h).start();
        } else {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            gk2Var.setAlpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            gk2Var.setScaleX(f2);
            if (z) {
                f4 = 1.0f;
            }
            gk2Var.setScaleY(f4);
        }
        if (chat != null) {
            int[] iArr = new int[1];
            boolean B1 = gl.B1();
            int i = chat.participants_count;
            if (B1) {
                iArr[0] = i;
                S = String.valueOf(i);
            } else {
                S = ue6.S(iArr, i);
            }
            gk2Var.c(ue6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S), true, true);
            if (arrayList != null && !arrayList.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            this.e = z2;
            tg3 tg3Var = this.d;
            if (z2) {
                tg3Var.e0(-chat.id, null, 0, false, z3);
            } else {
                z77 z77Var = (z77) m00.g(1, arrayList);
                long j = -chat.id;
                int i2 = z77Var.k.date;
                if (tg3Var.I0 != j) {
                    tg3Var.y4 = -1;
                }
                tg3Var.I0 = j;
                tg3Var.C4 = System.currentTimeMillis();
                tg3Var.g1 = z77Var;
                tg3Var.v2 = false;
                tg3Var.O0 = false;
                tg3Var.S0 = i2;
                int i3 = z77Var.k.edit_date;
                tg3Var.T0 = 0;
                tg3Var.U0 = false;
                tg3Var.m1 = z77Var.e1();
                tg3Var.V0 = 0;
                tg3Var.W0 = 0;
                tg3Var.X0 = 0;
                tg3Var.Y0 = z77Var.E4();
                tg3Var.h1 = arrayList;
                z77 z77Var2 = tg3Var.g1;
                if (z77Var2 != null) {
                    tg3Var.Z0 = z77Var2.k.send_state;
                }
                tg3Var.j0(0, z3);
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
        hashSet.add(Integer.valueOf(etb.L6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float d = this.f.d(this.e);
        if (d > 0.0f) {
            ae6 ae6Var = this.h;
            ae6Var.setAlpha((int) (d * 255.0f));
            RectF rectF = gl.P;
            tg3 tg3Var = this.d;
            rectF.set(tg3Var.getX() + gl.M(tg3Var.J + 6), tg3Var.getY() + gl.M(38.0f), (getWidth() * 0.5f) + tg3Var.getX() + gl.M(tg3Var.J + 6), tg3Var.getY() + gl.M(46.33f));
            ae6Var.e(rectF);
            ae6Var.draw(canvas);
            rectF.set(tg3Var.getX() + gl.M(tg3Var.J + 6), tg3Var.getY() + gl.M(56.0f), (getWidth() * 0.36f) + tg3Var.getX() + gl.M(tg3Var.J + 6), tg3Var.getY() + gl.M(64.33f));
            ae6Var.e(rectF);
            ae6Var.draw(canvas);
            rectF.set(((tg3Var.getX() + tg3Var.getWidth()) - gl.M(16.0f)) - gl.M(43.0f), tg3Var.getY() + gl.M(12.0f), (tg3Var.getX() + tg3Var.getWidth()) - gl.M(16.0f), tg3Var.getY() + gl.M(20.33f));
            ae6Var.e(rectF);
            ae6Var.draw(canvas);
            invalidate();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(102.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        int v0 = etb.v0(etb.L6, this.a);
        RectF rectF = ProfileActivity.Z6;
        gk2 gk2Var = this.c;
        gk2Var.setTextColor(v0);
        gk2Var.setBackground(etb.c0(gl.M(9.0f), gl.M(9.0f), etb.p1(0.1f, v0)));
        this.b.setTextColor(v0);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.h != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
