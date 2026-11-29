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
public abstract class jv8 extends FrameLayout implements tqb {
    public final wqb a;
    public final TextView b;
    public final lk2 c;
    public final xg3 d;
    public boolean e;
    public final mn f;
    public final uc6 h;
    public boolean n;

    public jv8(e eVar) {
        super(eVar.getContext());
        r53 r53Var = r53.h;
        this.f = new mn(320L, r53Var);
        this.n = false;
        Context context = eVar.getContext();
        wqb resourceProvider = eVar.getResourceProvider();
        this.a = resourceProvider;
        LinearLayout j = mk9.j(context, 0);
        addView(j, dve.d(-1, -2.0f, 55, 16.66f, 11.6f, 16.66f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(hm.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(nd6.M0(2131746380, null));
        j.addView(textView, dve.r(-2, -2, 51));
        lk2 lk2Var = new lk2(context);
        this.c = lk2Var;
        lk2Var.getDrawable().r(true, true);
        lk2Var.b(0.3f, 165L, r53Var);
        lk2Var.setTypeface(hm.o());
        lk2Var.setTextSize(hm.L(11.0f));
        lk2Var.setPadding(hm.L(4.33f), 0, hm.L(4.33f), 0);
        lk2Var.setGravity(3);
        j.addView(lk2Var, dve.t(-1, 17, 51, 4, 1, 4, 0));
        xg3 xg3Var = new xg3(null, context, true, aec.t0, resourceProvider);
        this.d = xg3Var;
        xg3Var.setBackgroundColor(0);
        xg3Var.setDialogCellDelegate(new gv8((bu8) this, eVar, context));
        xg3Var.I = (byte) 15;
        xg3Var.J = (byte) 83;
        addView(xg3Var, dve.e(-1, -2, 87));
        updateColors();
        setWillNotDraw(false);
        uc6 uc6Var = new uc6();
        this.h = uc6Var;
        int i = brb.i6;
        uc6Var.f(brb.p1(1.25f, brb.v0(i, resourceProvider)), brb.p1(0.8f, brb.v0(i, resourceProvider)));
        uc6Var.j(8.0f);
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
        lk2 lk2Var = this.c;
        lk2Var.a();
        float f4 = 0.0f;
        lk2Var.setPivotX(0.0f);
        float f5 = 1.0f;
        if (z3) {
            ViewPropertyAnimator animate = lk2Var.animate();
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
            scaleX.scaleY(f5).setDuration(420L).setInterpolator(r53.h).start();
        } else {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            lk2Var.setAlpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            lk2Var.setScaleX(f2);
            if (z) {
                f4 = 1.0f;
            }
            lk2Var.setScaleY(f4);
        }
        if (chat != null) {
            int[] iArr = new int[1];
            boolean A1 = hm.A1();
            int i = chat.participants_count;
            if (A1) {
                iArr[0] = i;
                S = String.valueOf(i);
            } else {
                S = nd6.S(iArr, i);
            }
            lk2Var.c(nd6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S), true, true);
            if (arrayList != null && !arrayList.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            this.e = z2;
            xg3 xg3Var = this.d;
            if (z2) {
                xg3Var.f0(-chat.id, null, 0, false, z3);
            } else {
                s67 s67Var = (s67) b10.g(1, arrayList);
                long j = -chat.id;
                int i2 = s67Var.k.date;
                if (xg3Var.I0 != j) {
                    xg3Var.y4 = -1;
                }
                xg3Var.I0 = j;
                xg3Var.C4 = System.currentTimeMillis();
                xg3Var.g1 = s67Var;
                xg3Var.v2 = false;
                xg3Var.O0 = false;
                xg3Var.S0 = i2;
                int i3 = s67Var.k.edit_date;
                xg3Var.T0 = 0;
                xg3Var.U0 = false;
                xg3Var.m1 = s67Var.e1();
                xg3Var.V0 = 0;
                xg3Var.W0 = 0;
                xg3Var.X0 = 0;
                xg3Var.Y0 = s67Var.E4();
                xg3Var.h1 = arrayList;
                s67 s67Var2 = xg3Var.g1;
                if (s67Var2 != null) {
                    xg3Var.Z0 = s67Var2.k.send_state;
                }
                xg3Var.k0(0, z3);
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
        hashSet.add(Integer.valueOf(brb.L6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float d = this.f.d(this.e);
        if (d > 0.0f) {
            uc6 uc6Var = this.h;
            uc6Var.setAlpha((int) (d * 255.0f));
            RectF rectF = hm.P;
            xg3 xg3Var = this.d;
            rectF.set(xg3Var.getX() + hm.L(xg3Var.J + 6), xg3Var.getY() + hm.L(38.0f), (getWidth() * 0.5f) + xg3Var.getX() + hm.L(xg3Var.J + 6), xg3Var.getY() + hm.L(46.33f));
            uc6Var.e(rectF);
            uc6Var.draw(canvas);
            rectF.set(xg3Var.getX() + hm.L(xg3Var.J + 6), xg3Var.getY() + hm.L(56.0f), (getWidth() * 0.36f) + xg3Var.getX() + hm.L(xg3Var.J + 6), xg3Var.getY() + hm.L(64.33f));
            uc6Var.e(rectF);
            uc6Var.draw(canvas);
            rectF.set(((xg3Var.getX() + xg3Var.getWidth()) - hm.L(16.0f)) - hm.L(43.0f), xg3Var.getY() + hm.L(12.0f), (xg3Var.getX() + xg3Var.getWidth()) - hm.L(16.0f), xg3Var.getY() + hm.L(20.33f));
            uc6Var.e(rectF);
            uc6Var.draw(canvas);
            invalidate();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(102.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        int v0 = brb.v0(brb.L6, this.a);
        RectF rectF = ProfileActivity.e7;
        lk2 lk2Var = this.c;
        lk2Var.setTextColor(v0);
        lk2Var.setBackground(brb.c0(hm.L(9.0f), hm.L(9.0f), brb.p1(0.1f, v0)));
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
