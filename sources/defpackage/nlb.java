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
public class nlb extends FrameLayout implements r28, vn9 {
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
    public final z6c Q;
    public final mlb a;
    public final f19 b;
    public TLRPC.Document c;
    public xoa d;
    public Object e;
    public String f;
    public final TextView h;
    public float n;
    public boolean r;
    public long s;
    public boolean w;
    public float x;
    public long y;

    public nlb(z6c z6cVar, Context context, boolean z) {
        super(context);
        this.n = 1.0f;
        this.I = yuc.w0;
        this.L = 1.0f;
        this.Q = z6cVar;
        this.J = z;
        mlb mlbVar = new mlb(this, z6cVar);
        this.a = mlbVar;
        mlbVar.V0 = true;
        mlbVar.C1 = true;
        mlbVar.l0(1);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 16.0f);
        new Paint(1).setColor(d7c.v0(null, d7c.xi, false));
        f19 f19Var = new f19(1, null, context);
        this.b = f19Var;
        f19Var.setImageReceiver(mlbVar);
        f19Var.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        f19Var.setImageReceiver(mlbVar);
        addView(f19Var, eff.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        imageView.setImageResource(2131231979);
        imageView.setPadding(cn.M(2.0f), cn.M(2.0f), cn.M(2.0f), cn.M(2.0f));
        int M = cn.M(12.0f);
        int i = d7c.k5;
        ShapeDrawable Z = d7c.Z(M, d7c.u0(i, z6cVar));
        b8c M2 = f8c.M(i);
        imageView.setBackground(Z);
        f8c.j(imageView, Z, M2, null, z6cVar);
        imageView.setAlpha(0.0f);
        addView(imageView, eff.e(-2, -2, 5));
        setFocusable(true);
    }

    public final void a(boolean z) {
        ImageView imageView = this.N;
        if (z) {
            imageView.animate().alpha(0.0f).scaleX(0.4f).scaleY(0.4f).setDuration(200L).setInterpolator(k93.f).start();
        } else {
            imageView.setAlpha(0.0f);
        }
    }

    public final void b(android.graphics.Canvas r10, android.view.ViewGroup r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nlb.b(android.graphics.Canvas, android.view.ViewGroup):void");
    }

    public final void c(boolean z) {
        ImageView imageView = this.N;
        if (z) {
            imageView.setAlpha(0.0f);
            imageView.setScaleX(0.4f);
            imageView.setScaleY(0.4f);
            imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(k93.f).start();
            return;
        }
        imageView.setAlpha(1.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
    }

    public final void d(org.telegram.tgnet.TLRPC.Document r29, defpackage.xoa r30, java.lang.Object r31, java.lang.String r32, boolean r33, boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nlb.d(org.telegram.tgnet.TLRPC$Document, xoa, java.lang.Object, java.lang.String, boolean, boolean):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.o5) {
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
        f19 f19Var = this.b;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) f19Var.getLayoutParams();
        int i = this.I;
        if (!yuc.h(i).p()) {
            int M = cn.M(24.0f);
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 81;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = cn.M(8.0f);
            f19Var.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        } else {
            int M2 = cn.M(16.0f);
            layoutParams.width = M2;
            layoutParams.height = M2;
            layoutParams.gravity = 85;
            layoutParams.bottomMargin = cn.M(8.0f);
            layoutParams.rightMargin = cn.M(8.0f);
            f19Var.setPadding(cn.M(1.0f), cn.M(1.0f), cn.M(1.0f), cn.M(1.0f));
        }
        f19Var.setLocked(!yuc.h(i).p());
        cn.X3(f19Var, this.M, 0.9f, true, z);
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

    public mh7 getSendAnimationData() {
        mlb mlbVar = this.a;
        if (!mlbVar.D()) {
            return null;
        }
        ?? obj = new Object();
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        obj.a = mlbVar.q() + iArr[0];
        obj.b = mlbVar.r() + iArr[1];
        obj.c = mlbVar.Q0;
        return obj;
    }

    public TLRPC.Document getSticker() {
        return this.c;
    }

    public xoa getStickerPath() {
        xoa xoaVar = this.d;
        if (xoaVar != null && xoaVar.c) {
            return xoaVar;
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
        mlb mlbVar = this.a;
        if (z) {
            mlbVar.N0 = true;
            mlbVar.o0((View) getParent());
        } else {
            mlbVar.o0(this);
        }
        mlbVar.H();
        v28.f(this.I).b(this, v28.o5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.J();
        v28.f(this.I).n(this, v28.o5);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String M0 = uo6.M0(2131753889, null);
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
                        textView.setText(s24.m(str2, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        M0 = jz6.p(documentAttribute.alt, " ", M0, new StringBuilder());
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

    public void setSticker(xoa xoaVar) {
        boolean z;
        String str = xoaVar.b;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        d(null, xoaVar, null, str, z, false);
    }
}
