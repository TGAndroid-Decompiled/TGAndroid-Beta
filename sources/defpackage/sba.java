package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.LinearInterpolator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class sba extends View {
    public Drawable E;
    public float F;
    public boolean G;
    public ValueAnimator H;
    public rba I;
    public oy3 J;
    public boolean K;
    public boolean L;
    public float M;
    public float N;
    public int O;
    public boolean P;
    public float Q;
    public float R;
    public float S;
    public final id2 T;
    public final jca U;
    public boolean a;
    public boolean b;
    public int c;
    public TLRPC.Document d;
    public bn e;
    public ImageReceiver f;
    public final ImageReceiver h;
    public ImageReceiver n;
    public boolean r;
    public TL_stars.TL_starGiftUnique s;
    public Integer w;
    public vf9 x;
    public boolean y;

    public sba(jca jcaVar, Context context) {
        super(context);
        this.U = jcaVar;
        this.a = false;
        this.b = false;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.h = imageReceiver;
        this.S = 1.0f;
        this.T = new id2(this, (byte) 2);
        imageReceiver.y = true;
        setFocusable(true);
    }

    public final void a(lba lbaVar) {
        if (this.f == null) {
            ImageReceiver imageReceiver = new ImageReceiver(lbaVar);
            this.f = imageReceiver;
            imageReceiver.k0(7);
            if (this.G) {
                this.f.H();
            }
            this.f.S0 = true;
        }
    }

    public final void b() {
        Paint paint;
        rba rbaVar = this.I;
        if (rbaVar == null) {
            Context context = getContext();
            int i = qv8.M;
            this.I = new rba(this, context);
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.M(16.66f), 1073741824);
            this.I.measure(makeMeasureSpec, makeMeasureSpec);
            rba rbaVar2 = this.I;
            rbaVar2.layout(0, 0, rbaVar2.getMeasuredWidth(), this.I.getMeasuredHeight());
            return;
        }
        rbaVar.h = false;
        rbaVar.n = -1;
        if (rbaVar.a == 2 && (paint = rbaVar.y) != null) {
            paint.setColor(p0c.v0(null, p0c.U6, false));
        }
    }

    public final void c(TLRPC.Document document, lba lbaVar) {
        String str;
        this.d = document;
        a(lbaVar);
        tsb f = os3.f(document, p0c.g6, 0.2f, null);
        int i = this.U.a0;
        ImageReceiver imageReceiver = this.f;
        if (i == 6) {
            gu5 b = gu5.b(document);
            if (!nf6.e(16388)) {
                str = "34_34_firstframe";
            } else {
                str = "34_34";
            }
            imageReceiver.X(b, str, null, null, f, document.size, null, document, 0);
        } else {
            imageReceiver.X(gu5.b(document), "100_100_firstframe", null, null, f, 0L, "tgs", document, 0);
        }
        this.P = true;
        this.e = null;
    }

    public final void d(boolean z, boolean z2) {
        float f;
        if (this.K != z) {
            this.K = z;
            if (!z2) {
                float f2 = 0.0f;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                this.Q = f;
                if (z) {
                    f2 = 1.0f;
                }
                this.R = f2;
            }
        }
    }

    public final void e(boolean z, boolean z2) {
        if (!this.K && z && z2 && this.U.a0 != 14) {
            this.L = true;
            this.R = 1.0f;
            this.Q = 1.0f;
            ValueAnimator valueAnimator = this.H;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.H.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, 1.6f, 0.7f);
            this.H = ofFloat;
            ofFloat.addUpdateListener(new pba(this, (byte) 1));
            this.H.addListener(new qba(this, (byte) 2));
            this.H.setInterpolator(new LinearInterpolator());
            this.H.setDuration(200L);
            this.H.start();
            return;
        }
        this.L = false;
        d(z, z2);
    }

    public final void f() {
        if (this.K && this.U.a0 != 14) {
            ValueAnimator valueAnimator = this.H;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.H.cancel();
            }
            this.M = 1.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.H = ofFloat;
            ofFloat.addUpdateListener(new pba(this, (byte) 2));
            this.H.addListener(new qba(this, (byte) 1));
            o40.p(5.0f, this.H);
            this.H.setDuration(350L);
            this.H.start();
            d(false, true);
        }
    }

    public float getAnimatedScale() {
        return this.S;
    }

    @Override
    public final void invalidate() {
        if (!op5.b && getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.G) {
            return;
        }
        this.G = true;
        Drawable drawable = this.E;
        if (drawable instanceof qm) {
            ((qm) drawable).a(this.T);
        }
        ImageReceiver imageReceiver = this.f;
        if (imageReceiver != null) {
            imageReceiver.n0((View) getParent());
            this.f.H();
        }
        this.h.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (!this.G) {
            return;
        }
        this.G = false;
        Drawable drawable = this.E;
        if (drawable instanceof qm) {
            ((qm) drawable).n(this.T);
            hm hmVar = ((qm) this.E).k;
            if (hmVar != null) {
                hmVar.Q(false);
            }
        }
        ImageReceiver imageReceiver = this.f;
        if (imageReceiver != null) {
            imageReceiver.J();
            this.f.Q(false);
        }
        this.h.J();
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        bn bnVar;
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String str2 = null;
        if (this.a) {
            str2 = wi6.M0(2131745880, null);
        } else {
            vf9 vf9Var = this.x;
            if (vf9Var != null && (str = vf9Var.f) != null) {
                str2 = str;
            } else {
                TLRPC.Document document = this.d;
                if (document == null && (bnVar = this.e) != null && (document = bnVar.document) == null) {
                    document = qm.e(this.U.W, bnVar.getDocumentId());
                }
                if (document != null) {
                    str2 = fc7.W(document, null, null);
                }
            }
        }
        if (str2 != null) {
            accessibilityNodeInfo.setContentDescription(str2);
        }
        accessibilityNodeInfo.setSelected(this.K);
        accessibilityNodeInfo.setClickable(true);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824));
    }

    public void setAnimatedScale(float f) {
        this.S = f;
    }

    public void setDrawable(Drawable drawable) {
        Drawable drawable2 = this.E;
        if (drawable2 != drawable) {
            boolean z = this.G;
            id2 id2Var = this.T;
            if (z && drawable2 != null && (drawable2 instanceof qm)) {
                ((qm) drawable2).n(id2Var);
            }
            this.E = drawable;
            if (this.G && (drawable instanceof qm)) {
                ((qm) drawable).a(id2Var);
            }
        }
    }

    public void setEmojicon(String str) {
        if (TextUtils.isEmpty(str)) {
            this.J = null;
        } else {
            this.J = sy3.g(str);
        }
    }

    @Override
    public void setPressed(boolean z) {
        ValueAnimator valueAnimator;
        if (isPressed() != z) {
            super.setPressed(z);
            invalidate();
            if (z && (valueAnimator = this.H) != null) {
                valueAnimator.removeAllListeners();
                this.H.cancel();
            }
            if (!z) {
                float f = this.M;
                if (f != 0.0f && this.U.a0 != 14) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                    this.H = ofFloat;
                    ofFloat.addUpdateListener(new pba(this, (byte) 0));
                    this.H.addListener(new qba(this, (byte) 0));
                    o40.p(5.0f, this.H);
                    this.H.setDuration(350L);
                    this.H.start();
                }
            }
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (op5.b) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
