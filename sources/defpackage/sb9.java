package defpackage;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
public final class sb9 extends Dialog {
    public final RectF H;
    public final x95 I;
    public final jn0 J;
    public Bitmap K;
    public u16 L;
    public float M;
    public float N;
    public boolean O;
    public final re3 P;
    public final RectF Q;
    public final RectF R;
    public ValueAnimator S;
    public ValueAnimator T;
    public float U;
    public boolean V;
    public boolean W;
    public boolean X;
    public Runnable Y;
    public final int[] Z;
    public final e a;
    public final j89 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final RectF f;
    public final qb9 h;
    public final rb9 n;
    public final hcd r;
    public final zdd s;
    public final d79 w;
    public final TextView x;
    public final Paint y;

    public sb9(final org.telegram.ui.ActionBar.e r24, defpackage.j89 r25, org.telegram.tgnet.TLRPC.User r26, final org.telegram.tgnet.tl.TL_wallet.card r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sb9.<init>(org.telegram.ui.ActionBar.e, j89, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.tl.TL_wallet$card):void");
    }

    public final void a(float f) {
        boolean z;
        long j;
        ValueAnimator valueAnimator = this.S;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i == 0) {
            if (this.X) {
                return;
            }
            this.X = true;
            z = true;
        } else {
            z = false;
        }
        this.O = z;
        hcd hcdVar = this.r;
        hcdVar.getClass();
        hcdVar.setLayerType(2, null);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
        this.S = ofFloat;
        if (i == 0) {
            j = 650;
        } else {
            j = 380;
        }
        ofFloat.setDuration(j);
        this.S.setInterpolator(new LinearInterpolator());
        this.S.addUpdateListener(new nb9(this, (byte) 1));
        this.S.addListener(new v7(this, f, (byte) 5));
        this.S.start();
    }

    public final void b() {
        if (!this.W) {
            this.W = true;
            this.r.setLayerType(0, null);
            this.b.setEjectProgress(0.0f);
            super.dismiss();
            this.s.p();
            this.I.c(null);
            this.K = null;
            if (this.Y != null && this.a.getParentActivity() != null) {
                Runnable runnable = this.Y;
                this.Y = null;
                cm.f3(runnable);
            }
        }
    }

    public final boolean c() {
        if (!this.c && !this.d && !this.e) {
            return false;
        }
        return true;
    }

    public final void d() {
        int i;
        boolean o = j6c.I.o();
        Bitmap bitmap = this.K;
        TextView textView = this.x;
        if (bitmap != null && !bitmap.isRecycled()) {
            qb9 qb9Var = this.h;
            if (qb9Var.getWidth() > 0 && qb9Var.getHeight() > 0) {
                o = cm.B(this.K.getPixel(Utilities.j((int) (((((float) (textView.getRight() + textView.getLeft())) / 2.0f) / ((float) qb9Var.getWidth())) * ((float) this.K.getWidth())), this.K.getWidth() - 1, 0), Utilities.j((int) (((((float) (textView.getBottom() + textView.getTop())) / 2.0f) / ((float) qb9Var.getHeight())) * ((float) this.K.getHeight())), this.K.getHeight() - 1, 0))) < 0.5f;
            }
        }
        if (o) {
            i = -1;
        } else {
            i = -16777216;
        }
        textView.setTextColor(j6c.p1(0.41f, i));
    }

    @Override
    public final void dismiss() {
        if (!this.W && !this.V) {
            this.V = true;
            ValueAnimator valueAnimator = this.T;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.w.setEnabled(false);
            if (this.h.isAttachedToWindow() && this.M != 0.0f) {
                a(0.0f);
            } else {
                b();
            }
        }
    }

    public final void e() {
        float f;
        float f2;
        float interpolation = i83.g.getInterpolation(Math.max(0.0f, Math.min(1.0f, this.M / 0.4f)));
        float j = xv2.j(this.M, 0.3f, 0.7f, 1.0f, 0.0f);
        float interpolation2 = i83.h.getInterpolation(j);
        if (this.O) {
            double d = 6.614378f * j;
            f = 1.0f - (((1.1338935f * ((float) Math.sin(d))) + ((float) Math.cos(d))) * ((float) Math.exp((-7.5f) * j)));
        } else {
            f = interpolation2;
        }
        hcd hcdVar = this.r;
        float width = hcdVar.getWidth();
        float height = hcdVar.getHeight();
        RectF rectF = this.f;
        float max = Math.max(0.2f, Math.min(1.0f, rectF.width() / Math.max(1.0f, height)));
        float U1 = cm.U1(max, 1.0f, f);
        float centerY = rectF.centerY();
        int[] iArr = this.Z;
        float f3 = centerY - iArr[1];
        float f4 = max * width;
        float centerX = rectF.centerX() - iArr[0];
        float f5 = width / 2.0f;
        float f6 = height / 2.0f;
        float U12 = cm.U1(centerX, hcdVar.getLeft() + f5, f);
        float U13 = cm.U1((f4 * interpolation) + (f3 - (f4 / 2.0f)), hcdVar.getTop() + f6, f);
        float f7 = 1.0f - f;
        float f8 = (-90.0f) * f7;
        double d2 = f8;
        float cos = (float) Math.cos(Math.toRadians(d2));
        float sin = (float) Math.sin(Math.toRadians(d2));
        float f9 = centerX - U12;
        float f10 = f3 - U13;
        float U14 = cm.U1((((sin * f10) + (cos * f9)) / U1) + f5, f5, interpolation2);
        float U15 = cm.U1((((cos * f10) + ((-sin) * f9)) / U1) + f6, f6, interpolation2);
        float f11 = U14 - f5;
        float f12 = U15 - f6;
        hcdVar.setPivotX(U14);
        hcdVar.setPivotY(U15);
        hcdVar.setScaleX(U1);
        hcdVar.setScaleY(U1);
        hcdVar.setRotation(f8);
        hcdVar.setRotationX(35.0f * f7);
        hcdVar.setTranslationX((((cos * f11) - (sin * f12)) * U1) + ((U12 - hcdVar.getLeft()) - U14));
        hcdVar.setTranslationY(fr1.g(cos, f12, sin * f11, U1, (U13 - hcdVar.getTop()) - U15));
        if (this.M > 0.0f) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        hcdVar.setAlpha(f2);
        hcdVar.setUseGyroscope(this.U * interpolation2);
        float f13 = 1.0f - interpolation2;
        this.N = Math.max(0.0f, f3 * f13);
        this.b.setEjectProgress(interpolation);
        this.n.setAlpha(this.M);
        this.s.setAlpha(interpolation2);
        d79 d79Var = this.w;
        d79Var.setAlpha(interpolation2);
        TextView textView = this.x;
        textView.setAlpha(interpolation2);
        textView.setTranslationY((-cm.M(8.0f)) * f13);
        d79Var.setTranslationY(cm.M(16.0f) * f13);
        d79Var.setScaleX(cm.U1(0.8f, 1.0f, interpolation2));
        d79Var.setScaleY(cm.U1(0.8f, 1.0f, interpolation2));
        this.h.invalidate();
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        qb9 qb9Var = this.h;
        setContentView(qb9Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -1;
        attributes.width = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.flags = (attributes.flags & (-3)) | (-2147286784);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        qb9Var.setSystemUiVisibility(1792);
        cm.m3(qb9Var, !j6c.I.o());
        cm.q3(window, !j6c.I.o());
    }

    @Override
    public final void show() {
        if (!cm.N1(getContext())) {
            return;
        }
        cba.d(new zx8(this, (byte) 7));
        super.show();
        WeakHashMap weakHashMap = c2d.a;
        s1d.c(this.h);
    }
}
