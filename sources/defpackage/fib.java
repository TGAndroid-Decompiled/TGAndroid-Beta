package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class fib extends ahb {
    public final id9 M;
    public final eib N;
    public final ec9 O;
    public final ImageReceiver P;
    public final sn Q;
    public final uo R;
    public boolean S;

    public fib(Context context, chb chbVar, ebc ebcVar, rz3 rz3Var) {
        super(context, chbVar, ebcVar);
        dqb dqbVar;
        ArrayList arrayList;
        eib eibVar = new eib(this);
        this.N = eibVar;
        ec9 ec9Var = new ec9(this);
        this.O = ec9Var;
        this.P = new ImageReceiver(this);
        this.Q = new sn(this);
        this.R = new uo(false, false, false);
        id9 e = id9.e(ebcVar.reaction);
        this.M = e;
        if (ebcVar.flipped) {
            eibVar.b(true, false);
        }
        eibVar.c(getScaleX());
        ec9Var.e(e);
        rz3Var.getClass();
        String str = e.f;
        str = str == null ? xa7.V(cn.e(rz3Var.b, e.g)) : str;
        if (str != null && (arrayList = (ArrayList) rz3Var.e.get(str)) != null && !arrayList.isEmpty()) {
            int min = Math.min(1, arrayList.size());
            for (int i = 0; i < min; i++) {
                rz3Var.m((TLRPC.Document) arrayList.get(i));
            }
        }
        if (this.M.f != null && (dqbVar = (dqb) sy6.e0(b6f.w0).r.get(this.M.f)) != null) {
            this.P.b0(yt5.b(dqbVar.center_icon), "40_40_lastreactframe", null, "webp", dqbVar, 1);
        }
        uo uoVar = this.R;
        uoVar.b = 17;
        uoVar.x(nm.r1("fonts/rcondensedbold.ttf"));
        this.R.w(nm.M(18.0f));
        this.R.N = nm.q.x;
        if (ebcVar.dark) {
            this.N.a();
            this.R.u(-1);
        }
    }

    @Override
    public final void a(Canvas canvas) {
        float f;
        int i;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        eib eibVar = this.N;
        eibVar.setBounds(0, 0, measuredWidth, measuredHeight);
        eibVar.draw(canvas);
        float measuredWidth2 = ((int) (getMeasuredWidth() * 0.61f)) / 2.0f;
        float centerX = eibVar.getBounds().centerX() - measuredWidth2;
        float centerY = eibVar.getBounds().centerY() - measuredWidth2;
        float centerX2 = eibVar.getBounds().centerX() + measuredWidth2;
        float centerY2 = eibVar.getBounds().centerY() + measuredWidth2;
        float height = (eibVar.getBounds().height() * 0.427f) + eibVar.getBounds().top;
        float f2 = height - measuredWidth2;
        float f3 = height + measuredWidth2;
        if (this.S) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f4 = this.Q.f(false, f);
        Rect rect = nm.Q;
        rect.set((int) centerX, (int) nm.V1(centerY, f2, f4), (int) centerX2, (int) nm.V1(centerY2, f3, f4));
        if (eibVar.a == 1) {
            i = -1;
        } else {
            i = -16777216;
        }
        ec9 ec9Var = this.O;
        ec9Var.d(i);
        ec9Var.c(rect);
        ec9Var.a(canvas);
        float height2 = (eibVar.getBounds().height() * 0.839f) + eibVar.getBounds().top;
        uo uoVar = this.R;
        uoVar.setBounds(eibVar.getBounds().left, (int) (height2 - nm.M(10.0f)), eibVar.getBounds().right, (int) (nm.M(10.0f) + height2));
        canvas.save();
        canvas.scale(f4, f4, eibVar.getBounds().centerX(), height2);
        uoVar.draw(canvas);
        canvas.restore();
    }

    public final void c(dsc dscVar, boolean z) {
        boolean z2;
        boolean z3;
        float f = 0.0f;
        sn snVar = this.Q;
        if (dscVar != null) {
            for (int i = 0; i < dscVar.reactions.size(); i++) {
                if (ld9.c(dscVar.reactions.get(i).reaction, this.M)) {
                    if (z && this.S) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (dscVar.reactions.get(i).count > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    this.S = z3;
                    this.R.t(nm.p0(dscVar.reactions.get(i).count, 0), z2, true);
                    if (!z) {
                        if (this.S) {
                            f = 1.0f;
                        }
                        snVar.f(true, f);
                        return;
                    }
                    return;
                }
            }
        }
        this.S = false;
        invalidate();
        if (!z) {
            if (this.S) {
                f = 1.0f;
            }
            snVar.f(true, f);
        }
    }

    public cn getAnimatedEmojiDrawable() {
        return this.O.b;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.O.b(true);
        this.P.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.O.b(false);
        this.P.J();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.R.w(Math.min(nm.M(18.0f), getMeasuredHeight() * 0.156f));
    }

    @Override
    public void setScaleX(float f) {
        if (getScaleX() != f) {
            this.N.c(f);
            super.setScaleX(f);
        }
    }
}
