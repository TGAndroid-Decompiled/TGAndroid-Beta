package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class akb extends wib {
    public final af9 M;
    public final zjb N;
    public final wd9 O;
    public final ImageReceiver P;
    public final sn Q;
    public final uo R;
    public boolean S;

    public akb(Context context, yib yibVar, wdc wdcVar, sz3 sz3Var) {
        super(context, yibVar, wdcVar);
        lsb lsbVar;
        ArrayList arrayList;
        zjb zjbVar = new zjb(this);
        this.N = zjbVar;
        wd9 wd9Var = new wd9(this);
        this.O = wd9Var;
        this.P = new ImageReceiver(this);
        this.Q = new sn(this);
        this.R = new uo(false, false, false);
        af9 e = af9.e(wdcVar.reaction);
        this.M = e;
        if (wdcVar.flipped) {
            zjbVar.b(true, false);
        }
        zjbVar.c(getScaleX());
        wd9Var.e(e);
        sz3Var.getClass();
        String str = e.f;
        str = str == null ? dc7.V(cn.e(sz3Var.b, e.g)) : str;
        if (str != null && (arrayList = (ArrayList) sz3Var.e.get(str)) != null && !arrayList.isEmpty()) {
            int min = Math.min(1, arrayList.size());
            for (int i = 0; i < min; i++) {
                sz3Var.m((TLRPC.Document) arrayList.get(i));
            }
        }
        if (this.M.f != null && (lsbVar = (lsb) zz6.e0(t9f.w0).r.get(this.M.f)) != null) {
            this.P.b0(au5.b(lsbVar.center_icon), "40_40_lastreactframe", null, "webp", lsbVar, 1);
        }
        uo uoVar = this.R;
        uoVar.b = 17;
        uoVar.x(nm.r1("fonts/rcondensedbold.ttf"));
        this.R.w(nm.M(18.0f));
        this.R.N = nm.q.x;
        if (wdcVar.dark) {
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
        zjb zjbVar = this.N;
        zjbVar.setBounds(0, 0, measuredWidth, measuredHeight);
        zjbVar.draw(canvas);
        float measuredWidth2 = ((int) (getMeasuredWidth() * 0.61f)) / 2.0f;
        float centerX = zjbVar.getBounds().centerX() - measuredWidth2;
        float centerY = zjbVar.getBounds().centerY() - measuredWidth2;
        float centerX2 = zjbVar.getBounds().centerX() + measuredWidth2;
        float centerY2 = zjbVar.getBounds().centerY() + measuredWidth2;
        float height = (zjbVar.getBounds().height() * 0.427f) + zjbVar.getBounds().top;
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
        if (zjbVar.a == 1) {
            i = -1;
        } else {
            i = -16777216;
        }
        wd9 wd9Var = this.O;
        wd9Var.d(i);
        wd9Var.c(rect);
        wd9Var.a(canvas);
        float height2 = (zjbVar.getBounds().height() * 0.839f) + zjbVar.getBounds().top;
        uo uoVar = this.R;
        uoVar.setBounds(zjbVar.getBounds().left, (int) (height2 - nm.M(10.0f)), zjbVar.getBounds().right, (int) (nm.M(10.0f) + height2));
        canvas.save();
        canvas.scale(f4, f4, zjbVar.getBounds().centerX(), height2);
        uoVar.draw(canvas);
        canvas.restore();
    }

    public final void c(vuc vucVar, boolean z) {
        boolean z2;
        boolean z3;
        float f = 0.0f;
        sn snVar = this.Q;
        if (vucVar != null) {
            for (int i = 0; i < vucVar.reactions.size(); i++) {
                if (df9.c(vucVar.reactions.get(i).reaction, this.M)) {
                    if (z && this.S) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (vucVar.reactions.get(i).count > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    this.S = z3;
                    this.R.t(nm.p0(vucVar.reactions.get(i).count, 0), z2, true);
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
