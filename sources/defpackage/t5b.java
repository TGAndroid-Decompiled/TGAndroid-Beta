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
public class t5b extends FrameLayout implements kp7, v99 {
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
    public final wqb N;
    public final s5b a;
    public final on8 b;
    public TLRPC.Document c;
    public caa d;
    public Object e;
    public String f;
    public final TextView h;
    public float n;
    public boolean r;
    public long s;
    public boolean w;
    public float x;
    public long y;

    public t5b(wqb wqbVar, Context context, boolean z) {
        super(context);
        this.n = 1.0f;
        this.F = aec.t0;
        this.I = 1.0f;
        this.N = wqbVar;
        this.G = z;
        s5b s5bVar = new s5b(this, wqbVar);
        this.a = s5bVar;
        s5bVar.S0 = true;
        s5bVar.A1 = true;
        s5bVar.m0(1);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 16.0f);
        new Paint(1).setColor(brb.w0(null, brb.Fi, false));
        on8 on8Var = new on8(1, null, context);
        this.b = on8Var;
        on8Var.setImageReceiver(s5bVar);
        on8Var.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(4.0f), hm.L(4.0f));
        on8Var.setImageReceiver(s5bVar);
        addView(on8Var, dve.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        imageView.setImageResource(2131231970);
        imageView.setPadding(hm.L(2.0f), hm.L(2.0f), hm.L(2.0f), hm.L(2.0f));
        int L = hm.L(12.0f);
        int i = brb.q5;
        ShapeDrawable b0 = brb.b0(L, brb.v0(i, wqbVar));
        wrb M = asb.M(i);
        imageView.setBackground(b0);
        asb.j(imageView, b0, M, null, wqbVar);
        imageView.setAlpha(0.0f);
        addView(imageView, dve.e(-2, -2, 5));
        setFocusable(true);
    }

    public final void a(boolean z) {
        ImageView imageView = this.K;
        if (z) {
            imageView.animate().alpha(0.0f).scaleX(0.4f).scaleY(0.4f).setDuration(200L).setInterpolator(r53.f).start();
        } else {
            imageView.setAlpha(0.0f);
        }
    }

    public final void b(android.graphics.Canvas r10, android.view.ViewGroup r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t5b.b(android.graphics.Canvas, android.view.ViewGroup):void");
    }

    public final void c(boolean z) {
        ImageView imageView = this.K;
        if (z) {
            imageView.setAlpha(0.0f);
            imageView.setScaleX(0.4f);
            imageView.setScaleY(0.4f);
            imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(r53.f).start();
            return;
        }
        imageView.setAlpha(1.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
    }

    public final void d(org.telegram.tgnet.TLRPC.Document r29, defpackage.caa r30, java.lang.Object r31, java.lang.String r32, boolean r33, boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t5b.d(org.telegram.tgnet.TLRPC$Document, caa, java.lang.Object, java.lang.String, boolean, boolean):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.i5) {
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
        on8 on8Var = this.b;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) on8Var.getLayoutParams();
        int i = this.F;
        if (!aec.h(i).p()) {
            int L = hm.L(24.0f);
            layoutParams.width = L;
            layoutParams.height = L;
            layoutParams.gravity = 81;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = hm.L(8.0f);
            on8Var.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(4.0f), hm.L(4.0f));
        } else {
            int L2 = hm.L(16.0f);
            layoutParams.width = L2;
            layoutParams.height = L2;
            layoutParams.gravity = 85;
            layoutParams.bottomMargin = hm.L(8.0f);
            layoutParams.rightMargin = hm.L(8.0f);
            on8Var.setPadding(hm.L(1.0f), hm.L(1.0f), hm.L(1.0f), hm.L(1.0f));
        }
        on8Var.setLocked(!aec.h(i).p());
        hm.T3(on8Var, this.J, 0.9f, true, z);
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

    public o67 getSendAnimationData() {
        s5b s5bVar = this.a;
        if (!s5bVar.E()) {
            return null;
        }
        ?? obj = new Object();
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        obj.a = s5bVar.r() + iArr[0];
        obj.b = s5bVar.s() + iArr[1];
        obj.c = s5bVar.N0;
        return obj;
    }

    public TLRPC.Document getSticker() {
        return this.c;
    }

    public caa getStickerPath() {
        caa caaVar = this.d;
        if (caaVar != null && caaVar.c) {
            return caaVar;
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
        s5b s5bVar = this.a;
        if (z) {
            s5bVar.K0 = true;
            s5bVar.p0((View) getParent());
        } else {
            s5bVar.p0(this);
        }
        s5bVar.I();
        op7.f(this.F).b(this, op7.i5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
        op7.f(this.F).n(this, op7.i5);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String M0 = nd6.M0(2131753897, null);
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
                        textView.setText(uw3.m(str2, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        M0 = ow6.o(documentAttribute.alt, " ", M0, new StringBuilder());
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

    public void setSticker(caa caaVar) {
        boolean z;
        String str = caaVar.b;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        d(null, caaVar, null, str, z, false);
    }
}
