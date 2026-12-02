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
public abstract class ey8 extends FrameLayout implements ptb {
    public final stb a;
    public final TextView b;
    public final tk2 c;
    public final mh3 d;
    public boolean e;
    public final tm f;
    public final ve6 h;
    public boolean n;

    public ey8(e eVar) {
        super(eVar.getContext());
        j63 j63Var = j63.h;
        this.f = new tm(320L, j63Var);
        this.n = false;
        Context context = eVar.getContext();
        stb resourceProvider = eVar.getResourceProvider();
        this.a = resourceProvider;
        LinearLayout j = dn9.j(context, 0);
        addView(j, tye.d(-1, -2.0f, 55, 16.66f, 11.6f, 16.66f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(ol.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(pf6.M0(2131746399, null));
        j.addView(textView, tye.r(-2, -2, 51));
        tk2 tk2Var = new tk2(context);
        this.c = tk2Var;
        tk2Var.getDrawable().r(true, true);
        tk2Var.b(0.3f, 165L, j63Var);
        tk2Var.setTypeface(ol.o());
        tk2Var.setTextSize(ol.M(11.0f));
        tk2Var.setPadding(ol.M(4.33f), 0, ol.M(4.33f), 0);
        tk2Var.setGravity(3);
        j.addView(tk2Var, tye.t(-1, 17, 51, 4, 1, 4, 0));
        mh3 mh3Var = new mh3(null, context, true, ygc.t0, resourceProvider);
        this.d = mh3Var;
        mh3Var.setBackgroundColor(0);
        mh3Var.setDialogCellDelegate(new by8((ww8) this, eVar, context));
        mh3Var.I = (byte) 15;
        mh3Var.J = (byte) 83;
        addView(mh3Var, tye.e(-1, -2, 87));
        updateColors();
        setWillNotDraw(false);
        ve6 ve6Var = new ve6();
        this.h = ve6Var;
        int i = xtb.i6;
        ve6Var.f(xtb.p1(1.25f, xtb.v0(i, resourceProvider)), xtb.p1(0.8f, xtb.v0(i, resourceProvider)));
        ve6Var.j(8.0f);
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
        tk2 tk2Var = this.c;
        tk2Var.a();
        float f4 = 0.0f;
        tk2Var.setPivotX(0.0f);
        float f5 = 1.0f;
        if (z3) {
            ViewPropertyAnimator animate = tk2Var.animate();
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
            scaleX.scaleY(f5).setDuration(420L).setInterpolator(j63.h).start();
        } else {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            tk2Var.setAlpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            tk2Var.setScaleX(f2);
            if (z) {
                f4 = 1.0f;
            }
            tk2Var.setScaleY(f4);
        }
        if (chat != null) {
            int[] iArr = new int[1];
            boolean B1 = ol.B1();
            int i = chat.participants_count;
            if (B1) {
                iArr[0] = i;
                S = String.valueOf(i);
            } else {
                S = pf6.S(iArr, i);
            }
            tk2Var.c(pf6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S), true, true);
            if (arrayList != null && !arrayList.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            this.e = z2;
            mh3 mh3Var = this.d;
            if (z2) {
                mh3Var.f0(-chat.id, null, 0, false, z3);
            } else {
                t87 t87Var = (t87) z00.g(1, arrayList);
                long j = -chat.id;
                int i2 = t87Var.k.date;
                if (mh3Var.I0 != j) {
                    mh3Var.y4 = -1;
                }
                mh3Var.I0 = j;
                mh3Var.C4 = System.currentTimeMillis();
                mh3Var.g1 = t87Var;
                mh3Var.v2 = false;
                mh3Var.O0 = false;
                mh3Var.S0 = i2;
                int i3 = t87Var.k.edit_date;
                mh3Var.T0 = 0;
                mh3Var.U0 = false;
                mh3Var.m1 = t87Var.e1();
                mh3Var.V0 = 0;
                mh3Var.W0 = 0;
                mh3Var.X0 = 0;
                mh3Var.Y0 = t87Var.E4();
                mh3Var.h1 = arrayList;
                t87 t87Var2 = mh3Var.g1;
                if (t87Var2 != null) {
                    mh3Var.Z0 = t87Var2.k.send_state;
                }
                mh3Var.k0(0, z3);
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
        hashSet.add(Integer.valueOf(xtb.L6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float d = this.f.d(this.e);
        if (d > 0.0f) {
            ve6 ve6Var = this.h;
            ve6Var.setAlpha((int) (d * 255.0f));
            RectF rectF = ol.P;
            mh3 mh3Var = this.d;
            rectF.set(mh3Var.getX() + ol.M(mh3Var.J + 6), mh3Var.getY() + ol.M(38.0f), (getWidth() * 0.5f) + mh3Var.getX() + ol.M(mh3Var.J + 6), mh3Var.getY() + ol.M(46.33f));
            ve6Var.e(rectF);
            ve6Var.draw(canvas);
            rectF.set(mh3Var.getX() + ol.M(mh3Var.J + 6), mh3Var.getY() + ol.M(56.0f), (getWidth() * 0.36f) + mh3Var.getX() + ol.M(mh3Var.J + 6), mh3Var.getY() + ol.M(64.33f));
            ve6Var.e(rectF);
            ve6Var.draw(canvas);
            rectF.set(((mh3Var.getX() + mh3Var.getWidth()) - ol.M(16.0f)) - ol.M(43.0f), mh3Var.getY() + ol.M(12.0f), (mh3Var.getX() + mh3Var.getWidth()) - ol.M(16.0f), mh3Var.getY() + ol.M(20.33f));
            ve6Var.e(rectF);
            ve6Var.draw(canvas);
            invalidate();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(102.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        int v0 = xtb.v0(xtb.L6, this.a);
        RectF rectF = ProfileActivity.Z6;
        tk2 tk2Var = this.c;
        tk2Var.setTextColor(v0);
        tk2Var.setBackground(xtb.c0(ol.M(9.0f), ol.M(9.0f), xtb.p1(0.1f, v0)));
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
