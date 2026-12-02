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
public class r8b extends FrameLayout implements as7, oc9 {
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
    public final stb N;
    public final q8b a;
    public final iq8 b;
    public TLRPC.Document c;
    public wca d;
    public Object e;
    public String f;
    public final TextView h;
    public float n;
    public boolean r;
    public long s;
    public boolean w;
    public float x;
    public long y;

    public r8b(stb stbVar, Context context, boolean z) {
        super(context);
        this.n = 1.0f;
        this.F = ygc.t0;
        this.I = 1.0f;
        this.N = stbVar;
        this.G = z;
        q8b q8bVar = new q8b(this, stbVar);
        this.a = q8bVar;
        q8bVar.S0 = true;
        q8bVar.A1 = true;
        q8bVar.m0(1);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 16.0f);
        new Paint(1).setColor(xtb.w0(null, xtb.Fi, false));
        iq8 iq8Var = new iq8(1, null, context);
        this.b = iq8Var;
        iq8Var.setImageReceiver(q8bVar);
        iq8Var.setPadding(ol.M(4.0f), ol.M(4.0f), ol.M(4.0f), ol.M(4.0f));
        iq8Var.setImageReceiver(q8bVar);
        addView(iq8Var, tye.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        imageView.setImageResource(2131231972);
        imageView.setPadding(ol.M(2.0f), ol.M(2.0f), ol.M(2.0f), ol.M(2.0f));
        int M = ol.M(12.0f);
        int i = xtb.q5;
        ShapeDrawable b0 = xtb.b0(M, xtb.v0(i, stbVar));
        rub M2 = vub.M(i);
        imageView.setBackground(b0);
        vub.j(imageView, b0, M2, null, stbVar);
        imageView.setAlpha(0.0f);
        addView(imageView, tye.e(-2, -2, 5));
        setFocusable(true);
    }

    public final void a(boolean z) {
        ImageView imageView = this.K;
        if (z) {
            imageView.animate().alpha(0.0f).scaleX(0.4f).scaleY(0.4f).setDuration(200L).setInterpolator(j63.f).start();
        } else {
            imageView.setAlpha(0.0f);
        }
    }

    public final void b(android.graphics.Canvas r10, android.view.ViewGroup r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r8b.b(android.graphics.Canvas, android.view.ViewGroup):void");
    }

    public final void c(boolean z) {
        ImageView imageView = this.K;
        if (z) {
            imageView.setAlpha(0.0f);
            imageView.setScaleX(0.4f);
            imageView.setScaleY(0.4f);
            imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(j63.f).start();
            return;
        }
        imageView.setAlpha(1.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
    }

    public final void d(org.telegram.tgnet.TLRPC.Document r29, defpackage.wca r30, java.lang.Object r31, java.lang.String r32, boolean r33, boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r8b.d(org.telegram.tgnet.TLRPC$Document, wca, java.lang.Object, java.lang.String, boolean, boolean):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.i5) {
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
        iq8 iq8Var = this.b;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) iq8Var.getLayoutParams();
        int i = this.F;
        if (!ygc.h(i).p()) {
            int M = ol.M(24.0f);
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 81;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = ol.M(8.0f);
            iq8Var.setPadding(ol.M(4.0f), ol.M(4.0f), ol.M(4.0f), ol.M(4.0f));
        } else {
            int M2 = ol.M(16.0f);
            layoutParams.width = M2;
            layoutParams.height = M2;
            layoutParams.gravity = 85;
            layoutParams.bottomMargin = ol.M(8.0f);
            layoutParams.rightMargin = ol.M(8.0f);
            iq8Var.setPadding(ol.M(1.0f), ol.M(1.0f), ol.M(1.0f), ol.M(1.0f));
        }
        iq8Var.setLocked(!ygc.h(i).p());
        ol.U3(iq8Var, this.J, 0.9f, true, z);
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

    public p87 getSendAnimationData() {
        q8b q8bVar = this.a;
        if (!q8bVar.E()) {
            return null;
        }
        ?? obj = new Object();
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        obj.a = q8bVar.r() + iArr[0];
        obj.b = q8bVar.s() + iArr[1];
        obj.c = q8bVar.N0;
        return obj;
    }

    public TLRPC.Document getSticker() {
        return this.c;
    }

    public wca getStickerPath() {
        wca wcaVar = this.d;
        if (wcaVar != null && wcaVar.c) {
            return wcaVar;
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
        q8b q8bVar = this.a;
        if (z) {
            q8bVar.K0 = true;
            q8bVar.p0((View) getParent());
        } else {
            q8bVar.p0(this);
        }
        q8bVar.I();
        es7.f(this.F).b(this, es7.i5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
        es7.f(this.F).n(this, es7.i5);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String M0 = pf6.M0(2131753921, null);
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
                        textView.setText(sx3.m(str2, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        M0 = ny6.o(documentAttribute.alt, " ", M0, new StringBuilder());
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

    public void setSticker(wca wcaVar) {
        boolean z;
        String str = wcaVar.b;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        d(null, wcaVar, null, str, z, false);
    }
}
