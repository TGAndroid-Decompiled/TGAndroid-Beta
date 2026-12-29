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
public class qcb extends FrameLayout implements ax7, dh9 {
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
    public final ule Q;
    public final pcb a;
    public final iv8 b;
    public TLRPC.Document c;
    public hha d;
    public Object e;
    public String f;
    public final TextView h;
    public float n;
    public boolean r;
    public long s;
    public boolean w;
    public float x;
    public long y;

    public qcb(ule uleVar, Context context, boolean z) {
        super(context);
        this.n = 1.0f;
        this.I = t9f.w0;
        this.L = 1.0f;
        this.Q = uleVar;
        this.J = z;
        pcb pcbVar = new pcb(this, uleVar);
        this.a = pcbVar;
        pcbVar.V0 = true;
        pcbVar.C1 = true;
        pcbVar.k0(1);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 16.0f);
        new Paint(1).setColor(yle.v0(null, yle.xi, false));
        iv8 iv8Var = new iv8(1, null, context);
        this.b = iv8Var;
        iv8Var.setImageReceiver(pcbVar);
        iv8Var.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        iv8Var.setImageReceiver(pcbVar);
        addView(iv8Var, euh.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        imageView.setImageResource(2131231979);
        imageView.setPadding(nm.M(2.0f), nm.M(2.0f), nm.M(2.0f), nm.M(2.0f));
        int M = nm.M(12.0f);
        int i = yle.k5;
        ShapeDrawable Z = yle.Z(M, yle.u0(i, uleVar));
        wme M2 = ane.M(i);
        imageView.setBackground(Z);
        ane.j(imageView, Z, M2, null, uleVar);
        imageView.setAlpha(0.0f);
        addView(imageView, euh.e(-2, -2, 5));
        setFocusable(true);
    }

    public final void a(boolean z) {
        ImageView imageView = this.N;
        if (z) {
            imageView.animate().alpha(0.0f).scaleX(0.4f).scaleY(0.4f).setDuration(200L).setInterpolator(i63.f).start();
        } else {
            imageView.setAlpha(0.0f);
        }
    }

    public final void b(android.graphics.Canvas r10, android.view.ViewGroup r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qcb.b(android.graphics.Canvas, android.view.ViewGroup):void");
    }

    public final void c(boolean z) {
        ImageView imageView = this.N;
        if (z) {
            imageView.setAlpha(0.0f);
            imageView.setScaleX(0.4f);
            imageView.setScaleY(0.4f);
            imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(i63.f).start();
            return;
        }
        imageView.setAlpha(1.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
    }

    public final void d(org.telegram.tgnet.TLRPC.Document r29, defpackage.hha r30, java.lang.Object r31, java.lang.String r32, boolean r33, boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qcb.d(org.telegram.tgnet.TLRPC$Document, hha, java.lang.Object, java.lang.String, boolean, boolean):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.o5) {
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
        iv8 iv8Var = this.b;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) iv8Var.getLayoutParams();
        int i = this.I;
        if (!t9f.h(i).p()) {
            int M = nm.M(24.0f);
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 81;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = nm.M(8.0f);
            iv8Var.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        } else {
            int M2 = nm.M(16.0f);
            layoutParams.width = M2;
            layoutParams.height = M2;
            layoutParams.gravity = 85;
            layoutParams.bottomMargin = nm.M(8.0f);
            layoutParams.rightMargin = nm.M(8.0f);
            iv8Var.setPadding(nm.M(1.0f), nm.M(1.0f), nm.M(1.0f), nm.M(1.0f));
        }
        iv8Var.setLocked(!t9f.h(i).p());
        nm.Y3(iv8Var, this.M, 0.9f, true, z);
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

    public yb7 getSendAnimationData() {
        pcb pcbVar = this.a;
        if (!pcbVar.D()) {
            return null;
        }
        ?? obj = new Object();
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        obj.a = pcbVar.q() + iArr[0];
        obj.b = pcbVar.r() + iArr[1];
        obj.c = pcbVar.Q0;
        return obj;
    }

    public TLRPC.Document getSticker() {
        return this.c;
    }

    public hha getStickerPath() {
        hha hhaVar = this.d;
        if (hhaVar != null && hhaVar.c) {
            return hhaVar;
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
        pcb pcbVar = this.a;
        if (z) {
            pcbVar.N0 = true;
            pcbVar.n0((View) getParent());
        } else {
            pcbVar.n0(this);
        }
        pcbVar.H();
        ex7.f(this.I).b(this, ex7.o5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.J();
        ex7.f(this.I).n(this, ex7.o5);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String M0 = fj6.M0(2131753889, null);
        if (this.c != null) {
            int i = 0;
            while (true) {
                if (i >= this.c.attributes.size()) {
                    break;
                }
                u0c u0cVar = this.c.attributes.get(i);
                if (u0cVar instanceof a1c) {
                    String str = u0cVar.alt;
                    if (str != null && str.length() > 0) {
                        String str2 = u0cVar.alt;
                        TextView textView = this.h;
                        textView.setText(oz3.m(str2, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        M0 = zt6.q(u0cVar.alt, " ", M0, new StringBuilder());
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

    public void setSticker(hha hhaVar) {
        boolean z;
        String str = hhaVar.b;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        d(null, hhaVar, null, str, z, false);
    }
}
