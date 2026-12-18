package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public abstract class hd0 extends FrameLayout {
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public float M;
    public float N;
    public float O;
    public float P;
    public float Q;
    public dd0 R;
    public final id0 S;
    public long a;
    public TLRPC.Document b;
    public final gd0 c;
    public final ac5 d;
    public final ac5 e;
    public float f;
    public dd0 h;
    public boolean n;
    public final PorterDuffColorFilter r;
    public final hn s;
    public boolean w;
    public float x;
    public float y;

    public hd0(id0 id0Var, Activity activity) {
        super(activity);
        this.S = id0Var;
        this.d = new ac5();
        this.e = new ac5();
        this.f = 1.0f;
        this.r = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        this.s = new hn(200L, this, i83.g);
        this.x = -1.0f;
        this.L = Float.NaN;
        gd0 gd0Var = new gd0((byte) 0, activity, this);
        this.c = gd0Var;
        gd0Var.getImageReceiver().M(1);
        gd0Var.getImageReceiver().V0 = true;
        setClipChildren(false);
        addView(gd0Var, zdf.e(70, 70, 17));
    }

    public final void a(Canvas canvas, float f, float f2, float f3, float f4, Paint paint) {
        float f5 = this.s.c;
        if (f5 == 0.0f) {
            canvas.drawCircle(f, f2, f4, paint);
            return;
        }
        float U1 = cm.U1(f3, 0.0f, f5);
        RectF rectF = cm.P;
        rectF.set(f - f4, f2 - f4, f + f4, f2 + f4);
        canvas.drawRoundRect(rectF, U1, U1, paint);
    }

    public final void b(dd0 dd0Var, boolean z) {
        dd0 dd0Var2 = this.h;
        if (dd0Var2 != null) {
            this.e.d(dd0Var2.c, dd0Var2.d, dd0Var2.e, dd0Var2.f);
            this.f = 0.0f;
            this.S.n = true;
        }
        this.h = dd0Var;
        this.n = z;
        v18.e().k(v18.w4, new Object[0]);
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        float f;
        int i;
        hd0 hd0Var;
        Canvas canvas2;
        int M2;
        this.H = getMeasuredWidth() / 2.0f;
        this.I = getMeasuredHeight() / 2.0f;
        id0 id0Var = this.S;
        if (id0Var.W) {
            M = getMeasuredWidth() * 0.3f;
        } else {
            M = cm.M(50.0f);
        }
        float f2 = M;
        if (this.w) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        hn hnVar = this.s;
        hnVar.e(false, f);
        float f3 = this.x;
        if (f3 >= 0.0f) {
            hnVar.e(true, f3);
        }
        float U1 = cm.U1(f2, getMeasuredWidth() / 2.0f, hnVar.c);
        this.y = U1;
        this.y = cm.U1(U1, cm.M(21.0f), id0Var.Q);
        this.H = cm.U1(this.H, (getMeasuredWidth() - cm.M(12.0f)) - cm.M(21.0f), id0Var.Q);
        canvas.save();
        canvas.clipRect(0.0f, (-i) / 2.0f, getMeasuredWidth(), (((id0Var.d - id0Var.c) / 2.0f) * id0Var.I) + getMeasuredHeight());
        dd0 dd0Var = this.h;
        if (dd0Var != null) {
            int i2 = dd0Var.c;
            int i3 = dd0Var.d;
            int i4 = dd0Var.e;
            int i5 = dd0Var.f;
            ac5 ac5Var = this.d;
            ac5Var.d(i2, i3, i4, i5);
            Paint paint = ac5Var.c;
            float f4 = this.H;
            float f5 = this.y;
            float f6 = this.I;
            ac5Var.b(f4 - f5, f6 - f5, f4 + f5, f6 + f5);
            if (this.f != 1.0f) {
                float f7 = this.H;
                float f8 = this.y;
                float f9 = f7 - f8;
                float f10 = this.I;
                float f11 = f10 - f8;
                float f12 = f7 + f8;
                float f13 = f10 + f8;
                ac5 ac5Var2 = this.e;
                ac5Var2.b(f9, f11, f12, f13);
                Paint paint2 = ac5Var2.c;
                paint2.setAlpha(255);
                hd0Var = this;
                hd0Var.a(canvas, this.H, this.I, f2, this.y, paint2);
                paint.setAlpha((int) (hd0Var.f * 255.0f));
                hd0Var.a(canvas, hd0Var.H, hd0Var.I, f2, hd0Var.y, paint);
                float f14 = hd0Var.f + 0.064f;
                hd0Var.f = f14;
                if (f14 > 1.0f) {
                    hd0Var.f = 1.0f;
                }
                hd0Var.invalidate();
                canvas2 = canvas;
            } else {
                hd0Var = this;
                paint.setAlpha(255);
                canvas2 = canvas;
                hd0Var.a(canvas2, hd0Var.H, hd0Var.I, f2, hd0Var.y, paint);
            }
        } else {
            hd0Var = this;
            canvas2 = canvas;
        }
        if (id0Var.W) {
            M2 = (int) (f2 * 2.0f * 0.7f);
        } else {
            M2 = cm.M(70.0f);
        }
        float U12 = cm.U1(cm.X1(hnVar.c, M2, (int) (hd0Var.getMeasuredWidth() * 0.7f)), (int) (cm.M(42.0f) * 0.7f), id0Var.Q) / 2.0f;
        gd0 gd0Var = hd0Var.c;
        rm rmVar = gd0Var.e;
        if (rmVar != null) {
            im imVar = rmVar.k;
            if (imVar != null) {
                imVar.p0((int) (2.0f * U12 * 0.13f));
            }
            rm rmVar2 = gd0Var.e;
            float f15 = hd0Var.H;
            float f16 = hd0Var.I;
            rmVar2.setBounds((int) (f15 - U12), (int) (f16 - U12), (int) (f15 + U12), (int) (f16 + U12));
            gd0Var.e.setColorFilter(hd0Var.r);
            gd0Var.e.draw(canvas2);
            return;
        }
        ImageReceiver imageReceiver = gd0Var.a;
        float f17 = hd0Var.H - U12;
        float f18 = hd0Var.I - U12;
        float f19 = U12 * 2.0f;
        imageReceiver.h0(f17, f18, f19, f19);
        gd0Var.a.p0((int) (f19 * 0.13f));
        gd0Var.a.g(canvas2);
    }

    public long getDuration() {
        gd0 gd0Var = this.c;
        ImageReceiver imageReceiver = gd0Var.getImageReceiver();
        rm rmVar = gd0Var.e;
        if (rmVar != null) {
            imageReceiver = rmVar.k;
        }
        if (imageReceiver != null && imageReceiver.x() != null) {
            return imageReceiver.x().n();
        }
        return 5000L;
    }

    public ImageReceiver getImageReceiver() {
        gd0 gd0Var = this.c;
        ImageReceiver imageReceiver = gd0Var.getImageReceiver();
        rm rmVar = gd0Var.e;
        if (rmVar != null) {
            im imVar = rmVar.k;
            rmVar.setColorFilter(this.r);
            return imVar;
        }
        return imageReceiver;
    }

    @Override
    public void invalidate() {
        super.invalidate();
        this.S.fragmentView.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.S.W) {
            super.onMeasure(i, i2);
        } else {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(140.0f), 1073741824));
        }
    }

    public void setExpanded(boolean z) {
        im imVar;
        if (this.w == z) {
            return;
        }
        this.w = z;
        if (z) {
            gd0 gd0Var = this.c;
            rm rmVar = gd0Var.e;
            if (rmVar != null && (imVar = rmVar.k) != null) {
                imVar.v0(false);
            }
            gd0Var.a.v0(false);
        }
        v18.e().k(v18.w4, new Object[0]);
        invalidate();
    }
}
