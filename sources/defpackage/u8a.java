package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.LinearInterpolator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class u8a extends View {
    public boolean E;
    public Drawable F;
    public Rect G;
    public float H;
    public boolean I;
    public ValueAnimator J;
    public t8a K;
    public zx3 L;
    public boolean M;
    public boolean N;
    public float O;
    public float P;
    public int Q;
    public boolean R;
    public float S;
    public float T;
    public float U;
    public final gd2 V;
    public final m9a W;
    public boolean a;
    public boolean b;
    public int c;
    public TLRPC.Document d;
    public bn e;
    public final ys5[] f;
    public ImageReceiver h;
    public final ImageReceiver n;
    public ImageReceiver r;
    public boolean s;
    public TL_stars.TL_starGiftUnique w;
    public Integer x;
    public bd9 y;

    public u8a(m9a m9aVar, Context context) {
        super(context);
        this.W = m9aVar;
        this.a = false;
        this.b = false;
        this.f = new ys5[2];
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.n = imageReceiver;
        this.U = 1.0f;
        this.V = new gd2(this, (byte) 2);
        imageReceiver.y = true;
        setFocusable(true);
    }

    public final void a(n8a n8aVar) {
        if (this.h == null) {
            ImageReceiver imageReceiver = new ImageReceiver(n8aVar);
            this.h = imageReceiver;
            imageReceiver.m0(7);
            if (this.I) {
                this.h.I();
            }
            this.h.S0 = true;
        }
    }

    public final void b() {
        Paint paint;
        t8a t8aVar = this.K;
        if (t8aVar == null) {
            Context context = getContext();
            int i = dt8.M;
            this.K = new t8a(this, context);
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.M(16.66f), 1073741824);
            this.K.measure(makeMeasureSpec, makeMeasureSpec);
            t8a t8aVar2 = this.K;
            t8aVar2.layout(0, 0, t8aVar2.getMeasuredWidth(), this.K.getMeasuredHeight());
            return;
        }
        t8aVar.h = false;
        t8aVar.n = -1;
        if (t8aVar.a == 2 && (paint = t8aVar.y) != null) {
            paint.setColor(nwb.x0(null, nwb.a7, false));
        }
    }

    public final void c(TLRPC.Document document, n8a n8aVar) {
        String str;
        this.d = document;
        a(n8aVar);
        tob f = vr3.f(document, nwb.m6, 0.2f, null);
        int i = this.W.a0;
        ImageReceiver imageReceiver = this.h;
        if (i == 6) {
            ws5 b = ws5.b(document);
            if (!be6.e(16388)) {
                str = "34_34_firstframe";
            } else {
                str = "34_34";
            }
            imageReceiver.Z(b, str, null, null, f, document.size, null, document, 0);
        } else {
            imageReceiver.Z(ws5.b(document), "100_100_firstframe", null, null, f, 0L, "tgs", document, 0);
        }
        this.R = true;
        this.e = null;
    }

    public final void d(boolean z, boolean z2) {
        float f;
        if (this.M != z) {
            this.M = z;
            if (!z2) {
                float f2 = 0.0f;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                this.S = f;
                if (z) {
                    f2 = 1.0f;
                }
                this.T = f2;
            }
        }
    }

    public final void e(boolean z, boolean z2) {
        if (!this.M && z && z2 && this.W.a0 != 14) {
            this.N = true;
            this.T = 1.0f;
            this.S = 1.0f;
            ValueAnimator valueAnimator = this.J;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.J.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.O, 1.6f, 0.7f);
            this.J = ofFloat;
            ofFloat.addUpdateListener(new r8a(this, (byte) 1));
            this.J.addListener(new s8a(this, (byte) 2));
            this.J.setInterpolator(new LinearInterpolator());
            this.J.setDuration(200L);
            this.J.start();
            return;
        }
        this.N = false;
        d(z, z2);
    }

    public final void f() {
        if (this.M && this.W.a0 != 14) {
            ValueAnimator valueAnimator = this.J;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.J.cancel();
            }
            this.O = 1.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.J = ofFloat;
            ofFloat.addUpdateListener(new r8a(this, (byte) 2));
            this.J.addListener(new s8a(this, (byte) 1));
            k10.o(5.0f, this.J);
            this.J.setDuration(350L);
            this.J.start();
            d(false, true);
        }
    }

    public float getAnimatedScale() {
        return this.U;
    }

    @Override
    public final void invalidate() {
        if (!eo5.b && getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.I) {
            return;
        }
        this.I = true;
        Drawable drawable = this.F;
        if (drawable instanceof qm) {
            ((qm) drawable).a(this.V);
        }
        ImageReceiver imageReceiver = this.h;
        if (imageReceiver != null) {
            imageReceiver.p0((View) getParent());
            this.h.I();
        }
        this.n.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (!this.I) {
            return;
        }
        this.I = false;
        Drawable drawable = this.F;
        if (drawable instanceof qm) {
            ((qm) drawable).n(this.V);
            hm hmVar = ((qm) this.F).k;
            if (hmVar != null) {
                hmVar.S(false);
            }
        }
        ImageReceiver imageReceiver = this.h;
        if (imageReceiver != null) {
            imageReceiver.K();
            this.h.S(false);
        }
        this.n.K();
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        bn bnVar;
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String str2 = null;
        if (this.a) {
            str2 = kh6.M0(2131745954, null);
        } else {
            bd9 bd9Var = this.y;
            if (bd9Var != null && (str = bd9Var.f) != null) {
                str2 = str;
            } else {
                TLRPC.Document document = this.d;
                if (document == null && (bnVar = this.e) != null && (document = bnVar.document) == null) {
                    document = qm.e(this.W.W, bnVar.getDocumentId());
                }
                if (document != null) {
                    str2 = pa7.V(document, null, null);
                }
            }
        }
        if (str2 != null) {
            accessibilityNodeInfo.setContentDescription(str2);
        }
        accessibilityNodeInfo.setSelected(this.M);
        accessibilityNodeInfo.setClickable(true);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824));
    }

    public void setAnimatedScale(float f) {
        this.U = f;
    }

    public void setDrawable(Drawable drawable) {
        Drawable drawable2 = this.F;
        if (drawable2 != drawable) {
            boolean z = this.I;
            gd2 gd2Var = this.V;
            if (z && drawable2 != null && (drawable2 instanceof qm)) {
                ((qm) drawable2).n(gd2Var);
            }
            this.F = drawable;
            if (this.I && (drawable instanceof qm)) {
                ((qm) drawable).a(gd2Var);
            }
        }
    }

    public void setEmojicon(String str) {
        if (TextUtils.isEmpty(str)) {
            this.L = null;
        } else {
            this.L = dy3.g(str);
        }
    }

    @Override
    public void setPressed(boolean z) {
        ValueAnimator valueAnimator;
        if (isPressed() != z) {
            super.setPressed(z);
            invalidate();
            if (z && (valueAnimator = this.J) != null) {
                valueAnimator.removeAllListeners();
                this.J.cancel();
            }
            if (!z) {
                float f = this.O;
                if (f != 0.0f && this.W.a0 != 14) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                    this.J = ofFloat;
                    ofFloat.addUpdateListener(new r8a(this, (byte) 0));
                    this.J.addListener(new s8a(this, (byte) 0));
                    k10.o(5.0f, this.J);
                    this.J.setDuration(350L);
                    this.J.start();
                }
            }
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (eo5.b) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
