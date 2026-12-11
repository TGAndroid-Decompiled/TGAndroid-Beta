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
public class ebb extends FrameLayout implements nu7, ze9 {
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
    public final ewb N;
    public final dbb a;
    public final ts8 b;
    public TLRPC.Document c;
    public bfa d;
    public Object e;
    public String f;
    public final TextView h;
    public float n;
    public boolean r;
    public long s;
    public boolean w;
    public float x;
    public long y;

    public ebb(ewb ewbVar, Context context, boolean z) {
        super(context);
        this.n = 1.0f;
        this.F = djc.t0;
        this.I = 1.0f;
        this.N = ewbVar;
        this.G = z;
        dbb dbbVar = new dbb(this, ewbVar);
        this.a = dbbVar;
        dbbVar.S0 = true;
        dbbVar.A1 = true;
        dbbVar.m0(1);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 16.0f);
        new Paint(1).setColor(jwb.x0(null, jwb.Di, false));
        ts8 ts8Var = new ts8(1, null, context);
        this.b = ts8Var;
        ts8Var.setImageReceiver(dbbVar);
        ts8Var.setPadding(am.M(4.0f), am.M(4.0f), am.M(4.0f), am.M(4.0f));
        ts8Var.setImageReceiver(dbbVar);
        addView(ts8Var, b1f.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        imageView.setImageResource(2131231974);
        imageView.setPadding(am.M(2.0f), am.M(2.0f), am.M(2.0f), am.M(2.0f));
        int M = am.M(12.0f);
        int i = jwb.q5;
        ShapeDrawable b0 = jwb.b0(M, jwb.w0(i, ewbVar));
        dxb M2 = hxb.M(i);
        imageView.setBackground(b0);
        hxb.j(imageView, b0, M2, null, ewbVar);
        imageView.setAlpha(0.0f);
        addView(imageView, b1f.e(-2, -2, 5));
        setFocusable(true);
    }

    public final void a(boolean z) {
        ImageView imageView = this.K;
        if (z) {
            imageView.animate().alpha(0.0f).scaleX(0.4f).scaleY(0.4f).setDuration(200L).setInterpolator(r63.f).start();
        } else {
            imageView.setAlpha(0.0f);
        }
    }

    public final void b(android.graphics.Canvas r10, android.view.ViewGroup r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ebb.b(android.graphics.Canvas, android.view.ViewGroup):void");
    }

    public final void c(boolean z) {
        ImageView imageView = this.K;
        if (z) {
            imageView.setAlpha(0.0f);
            imageView.setScaleX(0.4f);
            imageView.setScaleY(0.4f);
            imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(r63.f).start();
            return;
        }
        imageView.setAlpha(1.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
    }

    public final void d(org.telegram.tgnet.TLRPC.Document r29, defpackage.bfa r30, java.lang.Object r31, java.lang.String r32, boolean r33, boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ebb.d(org.telegram.tgnet.TLRPC$Document, bfa, java.lang.Object, java.lang.String, boolean, boolean):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.k5) {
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
        ts8 ts8Var = this.b;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ts8Var.getLayoutParams();
        int i = this.F;
        if (!djc.h(i).p()) {
            int M = am.M(24.0f);
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 81;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = am.M(8.0f);
            ts8Var.setPadding(am.M(4.0f), am.M(4.0f), am.M(4.0f), am.M(4.0f));
        } else {
            int M2 = am.M(16.0f);
            layoutParams.width = M2;
            layoutParams.height = M2;
            layoutParams.gravity = 85;
            layoutParams.bottomMargin = am.M(8.0f);
            layoutParams.rightMargin = am.M(8.0f);
            ts8Var.setPadding(am.M(1.0f), am.M(1.0f), am.M(1.0f), am.M(1.0f));
        }
        ts8Var.setLocked(!djc.h(i).p());
        am.W3(ts8Var, this.J, 0.9f, true, z);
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

    public y97 getSendAnimationData() {
        dbb dbbVar = this.a;
        if (!dbbVar.E()) {
            return null;
        }
        ?? obj = new Object();
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        obj.a = dbbVar.r() + iArr[0];
        obj.b = dbbVar.s() + iArr[1];
        obj.c = dbbVar.N0;
        return obj;
    }

    public TLRPC.Document getSticker() {
        return this.c;
    }

    public bfa getStickerPath() {
        bfa bfaVar = this.d;
        if (bfaVar != null && bfaVar.c) {
            return bfaVar;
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
        dbb dbbVar = this.a;
        if (z) {
            dbbVar.K0 = true;
            dbbVar.p0((View) getParent());
        } else {
            dbbVar.p0(this);
        }
        dbbVar.I();
        ru7.f(this.F).b(this, ru7.k5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
        ru7.f(this.F).n(this, ru7.k5);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String M0 = jh6.M0(2131753921, null);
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
                        textView.setText(ay3.m(str2, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        M0 = xz6.o(documentAttribute.alt, " ", M0, new StringBuilder());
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

    public void setSticker(bfa bfaVar) {
        boolean z;
        String str = bfaVar.b;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        d(null, bfaVar, null, str, z, false);
    }
}
