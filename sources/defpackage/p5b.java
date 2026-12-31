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
public class p5b extends FrameLayout implements ss7, sb9 {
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
    public final wue Q;
    public final o5b a;
    public final lq8 b;
    public TLRPC.Document c;
    public bba d;
    public Object e;
    public String f;
    public final TextView h;
    public float n;
    public boolean r;
    public long s;
    public boolean w;
    public float x;
    public long y;

    public p5b(wue wueVar, Context context, boolean z) {
        super(context);
        this.n = 1.0f;
        this.I = zhf.w0;
        this.L = 1.0f;
        this.Q = wueVar;
        this.J = z;
        o5b o5bVar = new o5b(this, wueVar);
        this.a = o5bVar;
        o5bVar.V0 = true;
        o5bVar.C1 = true;
        o5bVar.k0(1);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 16.0f);
        new Paint(1).setColor(ave.v0(null, ave.xi, false));
        lq8 lq8Var = new lq8(1, null, context);
        this.b = lq8Var;
        lq8Var.setImageReceiver(o5bVar);
        lq8Var.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        lq8Var.setImageReceiver(o5bVar);
        addView(lq8Var, g2i.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        imageView.setImageResource(2131231979);
        imageView.setPadding(pm.M(2.0f), pm.M(2.0f), pm.M(2.0f), pm.M(2.0f));
        int M = pm.M(12.0f);
        int i = ave.k5;
        ShapeDrawable Z = ave.Z(M, ave.u0(i, wueVar));
        xve M2 = bwe.M(i);
        imageView.setBackground(Z);
        bwe.j(imageView, Z, M2, null, wueVar);
        imageView.setAlpha(0.0f);
        addView(imageView, g2i.e(-2, -2, 5));
        setFocusable(true);
    }

    public final void a(boolean z) {
        ImageView imageView = this.N;
        if (z) {
            imageView.animate().alpha(0.0f).scaleX(0.4f).scaleY(0.4f).setDuration(200L).setInterpolator(t43.f).start();
        } else {
            imageView.setAlpha(0.0f);
        }
    }

    public final void b(android.graphics.Canvas r10, android.view.ViewGroup r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p5b.b(android.graphics.Canvas, android.view.ViewGroup):void");
    }

    public final void c(boolean z) {
        ImageView imageView = this.N;
        if (z) {
            imageView.setAlpha(0.0f);
            imageView.setScaleX(0.4f);
            imageView.setScaleY(0.4f);
            imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(t43.f).start();
            return;
        }
        imageView.setAlpha(1.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
    }

    public final void d(org.telegram.tgnet.TLRPC.Document r29, defpackage.bba r30, java.lang.Object r31, java.lang.String r32, boolean r33, boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p5b.d(org.telegram.tgnet.TLRPC$Document, bba, java.lang.Object, java.lang.String, boolean, boolean):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.o5) {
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
        lq8 lq8Var = this.b;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) lq8Var.getLayoutParams();
        int i = this.I;
        if (!zhf.h(i).p()) {
            int M = pm.M(24.0f);
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 81;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = pm.M(8.0f);
            lq8Var.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        } else {
            int M2 = pm.M(16.0f);
            layoutParams.width = M2;
            layoutParams.height = M2;
            layoutParams.gravity = 85;
            layoutParams.bottomMargin = pm.M(8.0f);
            layoutParams.rightMargin = pm.M(8.0f);
            lq8Var.setPadding(pm.M(1.0f), pm.M(1.0f), pm.M(1.0f), pm.M(1.0f));
        }
        lq8Var.setLocked(!zhf.h(i).p());
        pm.Y3(lq8Var, this.M, 0.9f, true, z);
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

    public v77 getSendAnimationData() {
        o5b o5bVar = this.a;
        if (!o5bVar.D()) {
            return null;
        }
        ?? obj = new Object();
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        obj.a = o5bVar.q() + iArr[0];
        obj.b = o5bVar.r() + iArr[1];
        obj.c = o5bVar.Q0;
        return obj;
    }

    public TLRPC.Document getSticker() {
        return this.c;
    }

    public bba getStickerPath() {
        bba bbaVar = this.d;
        if (bbaVar != null && bbaVar.c) {
            return bbaVar;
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
        o5b o5bVar = this.a;
        if (z) {
            o5bVar.N0 = true;
            o5bVar.n0((View) getParent());
        } else {
            o5bVar.n0(this);
        }
        o5bVar.H();
        ws7.f(this.I).b(this, ws7.o5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.J();
        ws7.f(this.I).n(this, ws7.o5);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String M0 = rf6.M0(2131753889, null);
        if (this.c != null) {
            int i = 0;
            while (true) {
                if (i >= this.c.attributes.size()) {
                    break;
                }
                jvb jvbVar = this.c.attributes.get(i);
                if (jvbVar instanceof pvb) {
                    String str = jvbVar.alt;
                    if (str != null && str.length() > 0) {
                        String str2 = jvbVar.alt;
                        TextView textView = this.h;
                        textView.setText(wx3.m(str2, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        M0 = zo6.q(jvbVar.alt, " ", M0, new StringBuilder());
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

    public void setSticker(bba bbaVar) {
        boolean z;
        String str = bbaVar.b;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        d(null, bbaVar, null, str, z, false);
    }
}
