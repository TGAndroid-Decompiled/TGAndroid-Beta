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
public abstract class mz8 extends FrameLayout implements evb {
    public final hvb a;
    public final TextView b;
    public final tk2 c;
    public final mh3 d;
    public boolean e;
    public final um f;
    public final gf6 h;
    public boolean n;

    public mz8(e eVar) {
        super(eVar.getContext());
        j63 j63Var = j63.h;
        this.f = new um(320L, j63Var);
        this.n = false;
        Context context = eVar.getContext();
        hvb resourceProvider = eVar.getResourceProvider();
        this.a = resourceProvider;
        LinearLayout i = io9.i(context, 0);
        addView(i, j0f.d(-1, -2.0f, 55, 16.66f, 11.6f, 16.66f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(pl.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(ag6.M0(2131746359, null));
        i.addView(textView, j0f.r(-2, -2, 51));
        tk2 tk2Var = new tk2(context);
        this.c = tk2Var;
        tk2Var.getDrawable().r(true, true);
        tk2Var.b(0.3f, 165L, j63Var);
        tk2Var.setTypeface(pl.o());
        tk2Var.setTextSize(pl.M(11.0f));
        tk2Var.setPadding(pl.M(4.33f), 0, pl.M(4.33f), 0);
        tk2Var.setGravity(3);
        i.addView(tk2Var, j0f.t(-1, 17, 51, 4, 1, 4, 0));
        mh3 mh3Var = new mh3(null, context, true, nic.t0, resourceProvider);
        this.d = mh3Var;
        mh3Var.setBackgroundColor(0);
        mh3Var.setDialogCellDelegate(new jz8((cy8) this, eVar, context));
        mh3Var.I = (byte) 15;
        mh3Var.J = (byte) 83;
        addView(mh3Var, j0f.e(-1, -2, 87));
        updateColors();
        setWillNotDraw(false);
        gf6 gf6Var = new gf6();
        this.h = gf6Var;
        int i2 = lvb.i6;
        gf6Var.f(lvb.p1(1.25f, lvb.v0(i2, resourceProvider)), lvb.p1(0.8f, lvb.v0(i2, resourceProvider)));
        gf6Var.j(8.0f);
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
            boolean C1 = pl.C1();
            int i = chat.participants_count;
            if (C1) {
                iArr[0] = i;
                S = String.valueOf(i);
            } else {
                S = ag6.S(iArr, i);
            }
            tk2Var.c(ag6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S), true, true);
            if (arrayList != null && !arrayList.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            this.e = z2;
            mh3 mh3Var = this.d;
            if (z2) {
                mh3Var.e0(-chat.id, null, 0, false, z3);
            } else {
                e97 e97Var = (e97) a10.g(1, arrayList);
                long j = -chat.id;
                int i2 = e97Var.k.date;
                if (mh3Var.I0 != j) {
                    mh3Var.y4 = -1;
                }
                mh3Var.I0 = j;
                mh3Var.C4 = System.currentTimeMillis();
                mh3Var.g1 = e97Var;
                mh3Var.v2 = false;
                mh3Var.O0 = false;
                mh3Var.S0 = i2;
                int i3 = e97Var.k.edit_date;
                mh3Var.T0 = 0;
                mh3Var.U0 = false;
                mh3Var.m1 = e97Var.f1();
                mh3Var.V0 = 0;
                mh3Var.W0 = 0;
                mh3Var.X0 = 0;
                mh3Var.Y0 = e97Var.F4();
                mh3Var.h1 = arrayList;
                e97 e97Var2 = mh3Var.g1;
                if (e97Var2 != null) {
                    mh3Var.Z0 = e97Var2.k.send_state;
                }
                mh3Var.j0(0, z3);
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
        hashSet.add(Integer.valueOf(lvb.L6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float d = this.f.d(this.e);
        if (d > 0.0f) {
            gf6 gf6Var = this.h;
            gf6Var.setAlpha((int) (d * 255.0f));
            RectF rectF = pl.P;
            mh3 mh3Var = this.d;
            rectF.set(mh3Var.getX() + pl.M(mh3Var.J + 6), mh3Var.getY() + pl.M(38.0f), (getWidth() * 0.5f) + mh3Var.getX() + pl.M(mh3Var.J + 6), mh3Var.getY() + pl.M(46.33f));
            gf6Var.e(rectF);
            gf6Var.draw(canvas);
            rectF.set(mh3Var.getX() + pl.M(mh3Var.J + 6), mh3Var.getY() + pl.M(56.0f), (getWidth() * 0.36f) + mh3Var.getX() + pl.M(mh3Var.J + 6), mh3Var.getY() + pl.M(64.33f));
            gf6Var.e(rectF);
            gf6Var.draw(canvas);
            rectF.set(((mh3Var.getX() + mh3Var.getWidth()) - pl.M(16.0f)) - pl.M(43.0f), mh3Var.getY() + pl.M(12.0f), (mh3Var.getX() + mh3Var.getWidth()) - pl.M(16.0f), mh3Var.getY() + pl.M(20.33f));
            gf6Var.e(rectF);
            gf6Var.draw(canvas);
            invalidate();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(102.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        int v0 = lvb.v0(lvb.L6, this.a);
        RectF rectF = ProfileActivity.a7;
        tk2 tk2Var = this.c;
        tk2Var.setTextColor(v0);
        tk2Var.setBackground(lvb.c0(pl.M(9.0f), pl.M(9.0f), lvb.p1(0.1f, v0)));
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
