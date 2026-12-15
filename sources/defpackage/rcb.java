package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class rcb extends FrameLayout implements kv7, bg9 {
    public static final AccelerateInterpolator O = new AccelerateInterpolator(0.5f);
    public boolean E;
    public final int F;
    public final boolean G;
    public boolean H;
    public final float I;
    public boolean J;
    public final ImageView K;
    public int L;
    public boolean M;
    public final rxb N;
    public final qcb a;
    public final tt8 b;
    public TLRPC.Document c;
    public gga d;
    public Object e;
    public String f;
    public final TextView h;
    public float n;
    public boolean r;
    public long s;
    public boolean w;
    public float x;
    public long y;

    public rcb(rxb rxbVar, Context context, boolean z) {
        super(context);
        this.n = 1.0f;
        this.F = wkc.t0;
        this.I = 1.0f;
        this.N = rxbVar;
        this.G = z;
        qcb qcbVar = new qcb(this, rxbVar);
        this.a = qcbVar;
        qcbVar.S0 = true;
        qcbVar.A1 = true;
        qcbVar.m0(1);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 16.0f);
        new Paint(1).setColor(vxb.v0(null, vxb.xi, false));
        tt8 tt8Var = new tt8(1, null, context);
        this.b = tt8Var;
        tt8Var.setImageReceiver(qcbVar);
        tt8Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        tt8Var.setImageReceiver(qcbVar);
        addView(tt8Var, x2f.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        imageView.setImageResource(2131231974);
        imageView.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
        int M = bm.M(12.0f);
        int i = vxb.k5;
        ShapeDrawable Y = vxb.Y(M, vxb.u0(i, rxbVar));
        tyb M2 = xyb.M(i);
        imageView.setBackground(Y);
        xyb.j(imageView, Y, M2, null, rxbVar);
        imageView.setAlpha(0.0f);
        addView(imageView, x2f.e(-2, -2, 5));
        setFocusable(true);
    }

    public final void a(boolean z) {
        ImageView imageView = this.K;
        if (z) {
            imageView.animate().alpha(0.0f).scaleX(0.4f).scaleY(0.4f).setDuration(200L).setInterpolator(f73.f).start();
        } else {
            imageView.setAlpha(0.0f);
        }
    }

    public final void b(android.graphics.Canvas r10, android.view.ViewGroup r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rcb.b(android.graphics.Canvas, android.view.ViewGroup):void");
    }

    public final void c(boolean z) {
        ImageView imageView = this.K;
        if (z) {
            imageView.setAlpha(0.0f);
            imageView.setScaleX(0.4f);
            imageView.setScaleY(0.4f);
            imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(f73.f).start();
            return;
        }
        imageView.setAlpha(1.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
    }

    public final void d(org.telegram.tgnet.TLRPC.Document r29, defpackage.gga r30, java.lang.Object r31, java.lang.String r32, boolean r33, boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rcb.d(org.telegram.tgnet.TLRPC$Document, gga, java.lang.Object, java.lang.String, boolean, boolean):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.k5) {
            e(true);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (!this.M) {
            b(canvas, this);
        }
        super.dispatchDraw(canvas);
    }

    public final void e(boolean z) {
        if (this.H) {
            this.J = true;
        } else {
            this.J = false;
        }
        tt8 tt8Var = this.b;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) tt8Var.getLayoutParams();
        int i = this.F;
        if (!wkc.h(i).p()) {
            int M = bm.M(24.0f);
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 81;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = bm.M(8.0f);
            tt8Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        } else {
            int M2 = bm.M(16.0f);
            layoutParams.width = M2;
            layoutParams.height = M2;
            layoutParams.gravity = 85;
            layoutParams.bottomMargin = bm.M(8.0f);
            layoutParams.rightMargin = bm.M(8.0f);
            tt8Var.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
        }
        tt8Var.setLocked(!wkc.h(i).p());
        bm.W3(tt8Var, this.J, 0.9f, true, z);
        invalidate();
    }

    public String getEmoji() {
        return this.f;
    }

    public ImageReceiver getImageView() {
        return this.a;
    }

    public Object getParentObject() {
        return this.e;
    }

    public ta7 getSendAnimationData() {
        qcb qcbVar = this.a;
        if (!qcbVar.E()) {
            return null;
        }
        ?? obj = new Object();
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        obj.a = qcbVar.r() + iArr[0];
        obj.b = qcbVar.s() + iArr[1];
        obj.c = qcbVar.N0;
        return obj;
    }

    public TLRPC.Document getSticker() {
        return this.c;
    }

    public gga getStickerPath() {
        gga ggaVar = this.d;
        if (ggaVar != null && ggaVar.c) {
            return ggaVar;
        }
        return null;
    }

    @Override
    public final void invalidate() {
        if (this.M && getParent() != null) {
            ((View) getParent()).invalidate();
        }
        this.h.invalidate();
        super.invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        boolean z = this.M;
        qcb qcbVar = this.a;
        if (z) {
            qcbVar.K0 = true;
            qcbVar.p0((View) getParent());
        } else {
            qcbVar.p0(this);
        }
        qcbVar.I();
        ov7.f(this.F).b(this, ov7.k5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
        ov7.f(this.F).n(this, ov7.k5);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String M0 = fi6.M0(2131753921, null);
        if (this.c != null) {
            int i = 0;
            while (true) {
                if (i >= this.c.attributes.size()) {
                    break;
                }
                TLRPC.DocumentAttribute documentAttribute = this.c.attributes.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                    String str = documentAttribute.alt;
                    if (str != null && str.length() > 0) {
                        String str2 = documentAttribute.alt;
                        TextView textView = this.h;
                        textView.setText(oy3.m(str2, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        M0 = a37.o(documentAttribute.alt, " ", M0, new StringBuilder());
                    }
                } else {
                    i++;
                }
            }
        }
        accessibilityNodeInfo.setContentDescription(M0);
        accessibilityNodeInfo.setEnabled(true);
    }

    public void setRecent(boolean z) {
        this.E = z;
    }

    public void setScaled(boolean z) {
        this.w = z;
        this.s = System.currentTimeMillis();
        invalidate();
    }

    public void setSticker(gga ggaVar) {
        boolean z;
        String str = ggaVar.b;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        d(null, ggaVar, null, str, z, false);
    }
}
