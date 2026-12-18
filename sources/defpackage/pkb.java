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
public class pkb extends FrameLayout implements r18, cn9 {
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
    public final f6c Q;
    public final okb a;
    public final r09 b;
    public TLRPC.Document c;
    public goa d;
    public Object e;
    public String f;
    public final TextView h;
    public float n;
    public boolean r;
    public long s;
    public boolean w;
    public float x;
    public long y;

    public pkb(f6c f6cVar, Context context, boolean z) {
        super(context);
        this.n = 1.0f;
        this.I = ztc.w0;
        this.L = 1.0f;
        this.Q = f6cVar;
        this.J = z;
        okb okbVar = new okb(this, f6cVar);
        this.a = okbVar;
        okbVar.V0 = true;
        okbVar.C1 = true;
        okbVar.l0(1);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 16.0f);
        new Paint(1).setColor(j6c.v0(null, j6c.xi, false));
        r09 r09Var = new r09(1, null, context);
        this.b = r09Var;
        r09Var.setImageReceiver(okbVar);
        r09Var.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
        r09Var.setImageReceiver(okbVar);
        addView(r09Var, zdf.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        imageView.setImageResource(2131231978);
        imageView.setPadding(cm.M(2.0f), cm.M(2.0f), cm.M(2.0f), cm.M(2.0f));
        int M = cm.M(12.0f);
        int i = j6c.k5;
        ShapeDrawable Y = j6c.Y(M, j6c.u0(i, f6cVar));
        i7c M2 = m7c.M(i);
        imageView.setBackground(Y);
        m7c.j(imageView, Y, M2, null, f6cVar);
        imageView.setAlpha(0.0f);
        addView(imageView, zdf.e(-2, -2, 5));
        setFocusable(true);
    }

    public final void a(boolean z) {
        ImageView imageView = this.N;
        if (z) {
            imageView.animate().alpha(0.0f).scaleX(0.4f).scaleY(0.4f).setDuration(200L).setInterpolator(i83.f).start();
        } else {
            imageView.setAlpha(0.0f);
        }
    }

    public final void b(android.graphics.Canvas r10, android.view.ViewGroup r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pkb.b(android.graphics.Canvas, android.view.ViewGroup):void");
    }

    public final void c(boolean z) {
        ImageView imageView = this.N;
        if (z) {
            imageView.setAlpha(0.0f);
            imageView.setScaleX(0.4f);
            imageView.setScaleY(0.4f);
            imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(i83.f).start();
            return;
        }
        imageView.setAlpha(1.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
    }

    public final void d(org.telegram.tgnet.TLRPC.Document r29, defpackage.goa r30, java.lang.Object r31, java.lang.String r32, boolean r33, boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pkb.d(org.telegram.tgnet.TLRPC$Document, goa, java.lang.Object, java.lang.String, boolean, boolean):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.k5) {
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
        r09 r09Var = this.b;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) r09Var.getLayoutParams();
        int i = this.I;
        if (!ztc.h(i).p()) {
            int M = cm.M(24.0f);
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 81;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = cm.M(8.0f);
            r09Var.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
        } else {
            int M2 = cm.M(16.0f);
            layoutParams.width = M2;
            layoutParams.height = M2;
            layoutParams.gravity = 85;
            layoutParams.bottomMargin = cm.M(8.0f);
            layoutParams.rightMargin = cm.M(8.0f);
            r09Var.setPadding(cm.M(1.0f), cm.M(1.0f), cm.M(1.0f), cm.M(1.0f));
        }
        r09Var.setLocked(!ztc.h(i).p());
        cm.W3(r09Var, this.M, 0.9f, true, z);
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

    public qg7 getSendAnimationData() {
        okb okbVar = this.a;
        if (!okbVar.D()) {
            return null;
        }
        ?? obj = new Object();
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        obj.a = okbVar.q() + iArr[0];
        obj.b = okbVar.r() + iArr[1];
        obj.c = okbVar.Q0;
        return obj;
    }

    public TLRPC.Document getSticker() {
        return this.c;
    }

    public goa getStickerPath() {
        goa goaVar = this.d;
        if (goaVar != null && goaVar.c) {
            return goaVar;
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
        okb okbVar = this.a;
        if (z) {
            okbVar.N0 = true;
            okbVar.o0((View) getParent());
        } else {
            okbVar.o0(this);
        }
        okbVar.H();
        v18.f(this.I).b(this, v18.k5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.J();
        v18.f(this.I).n(this, v18.k5);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String M0 = on6.M0(2131753921, null);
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
                        textView.setText(m14.m(str2, textView.getPaint().getFontMetricsInt(), false, null, 0));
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
        this.H = z;
    }

    public void setScaled(boolean z) {
        this.w = z;
        this.s = System.currentTimeMillis();
        invalidate();
    }

    public void setSticker(goa goaVar) {
        boolean z;
        String str = goaVar.b;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        d(null, goaVar, null, str, z, false);
    }
}
