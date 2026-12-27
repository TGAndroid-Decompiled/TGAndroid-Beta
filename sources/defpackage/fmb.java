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
public class fmb extends FrameLayout implements a38, po9 {
    public static final AccelerateInterpolator R = new AccelerateInterpolator(0.5f);
    public boolean H;
    public final int I;
    public final boolean J;
    public boolean K;
    public final float L;
    public boolean M;
    public final ImageView N;
    public int O;
    public boolean P;
    public final krd Q;
    public final emb a;
    public final b29 b;
    public TLRPC.Document c;
    public ppa d;
    public Object e;
    public String f;
    public final TextView h;
    public float n;
    public boolean r;
    public long s;
    public boolean w;
    public float x;
    public long y;

    public fmb(krd krdVar, Context context, boolean z) {
        super(context);
        this.n = 1.0f;
        this.I = mfe.w0;
        this.L = 1.0f;
        this.Q = krdVar;
        this.J = z;
        emb embVar = new emb(this, krdVar);
        this.a = embVar;
        embVar.V0 = true;
        embVar.C1 = true;
        embVar.l0(1);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 16.0f);
        new Paint(1).setColor(ord.v0(null, ord.xi, false));
        b29 b29Var = new b29(1, null, context);
        this.b = b29Var;
        b29Var.setImageReceiver(embVar);
        b29Var.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
        b29Var.setImageReceiver(embVar);
        addView(b29Var, tzg.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        imageView.setImageResource(2131231979);
        imageView.setPadding(an.M(2.0f), an.M(2.0f), an.M(2.0f), an.M(2.0f));
        int M = an.M(12.0f);
        int i = ord.k5;
        ShapeDrawable Z = ord.Z(M, ord.u0(i, krdVar));
        msd M2 = qsd.M(i);
        imageView.setBackground(Z);
        qsd.j(imageView, Z, M2, null, krdVar);
        imageView.setAlpha(0.0f);
        addView(imageView, tzg.e(-2, -2, 5));
        setFocusable(true);
    }

    public final void a(boolean z) {
        ImageView imageView = this.N;
        if (z) {
            imageView.animate().alpha(0.0f).scaleX(0.4f).scaleY(0.4f).setDuration(200L).setInterpolator(d93.f).start();
        } else {
            imageView.setAlpha(0.0f);
        }
    }

    public final void b(android.graphics.Canvas r10, android.view.ViewGroup r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fmb.b(android.graphics.Canvas, android.view.ViewGroup):void");
    }

    public final void c(boolean z) {
        ImageView imageView = this.N;
        if (z) {
            imageView.setAlpha(0.0f);
            imageView.setScaleX(0.4f);
            imageView.setScaleY(0.4f);
            imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(d93.f).start();
            return;
        }
        imageView.setAlpha(1.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
    }

    public final void d(org.telegram.tgnet.TLRPC.Document r29, defpackage.ppa r30, java.lang.Object r31, java.lang.String r32, boolean r33, boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fmb.d(org.telegram.tgnet.TLRPC$Document, ppa, java.lang.Object, java.lang.String, boolean, boolean):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.o5) {
            e(true);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (!this.P) {
            b(canvas, this);
        }
        super.dispatchDraw(canvas);
    }

    public final void e(boolean z) {
        if (this.K) {
            this.M = true;
        } else {
            this.M = false;
        }
        b29 b29Var = this.b;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) b29Var.getLayoutParams();
        int i = this.I;
        if (!mfe.h(i).p()) {
            int M = an.M(24.0f);
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 81;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = an.M(8.0f);
            b29Var.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
        } else {
            int M2 = an.M(16.0f);
            layoutParams.width = M2;
            layoutParams.height = M2;
            layoutParams.gravity = 85;
            layoutParams.bottomMargin = an.M(8.0f);
            layoutParams.rightMargin = an.M(8.0f);
            b29Var.setPadding(an.M(1.0f), an.M(1.0f), an.M(1.0f), an.M(1.0f));
        }
        b29Var.setLocked(!mfe.h(i).p());
        an.Y3(b29Var, this.M, 0.9f, true, z);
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

    public rh7 getSendAnimationData() {
        emb embVar = this.a;
        if (!embVar.D()) {
            return null;
        }
        ?? obj = new Object();
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        obj.a = embVar.q() + iArr[0];
        obj.b = embVar.r() + iArr[1];
        obj.c = embVar.Q0;
        return obj;
    }

    public TLRPC.Document getSticker() {
        return this.c;
    }

    public ppa getStickerPath() {
        ppa ppaVar = this.d;
        if (ppaVar != null && ppaVar.c) {
            return ppaVar;
        }
        return null;
    }

    @Override
    public final void invalidate() {
        if (this.P && getParent() != null) {
            ((View) getParent()).invalidate();
        }
        this.h.invalidate();
        super.invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        boolean z = this.P;
        emb embVar = this.a;
        if (z) {
            embVar.N0 = true;
            embVar.o0((View) getParent());
        } else {
            embVar.o0(this);
        }
        embVar.H();
        e38.f(this.I).b(this, e38.o5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.J();
        e38.f(this.I).n(this, e38.o5);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String M0 = qo6.M0(2131753889, null);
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
                        textView.setText(p24.m(str2, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        M0 = qz6.p(documentAttribute.alt, " ", M0, new StringBuilder());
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
        this.H = z;
    }

    public void setScaled(boolean z) {
        this.w = z;
        this.s = System.currentTimeMillis();
        invalidate();
    }

    public void setSticker(ppa ppaVar) {
        boolean z;
        String str = ppaVar.b;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        d(null, ppaVar, null, str, z, false);
    }
}
