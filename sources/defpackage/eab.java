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
public class eab extends FrameLayout implements nt7, ud9 {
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
    public final hvb N;
    public final dab a;
    public final rr8 b;
    public TLRPC.Document c;
    public dea d;
    public Object e;
    public String f;
    public final TextView h;
    public float n;
    public boolean r;
    public long s;
    public boolean w;
    public float x;
    public long y;

    public eab(hvb hvbVar, Context context, boolean z) {
        super(context);
        this.n = 1.0f;
        this.F = nic.t0;
        this.I = 1.0f;
        this.N = hvbVar;
        this.G = z;
        dab dabVar = new dab(this, hvbVar);
        this.a = dabVar;
        dabVar.S0 = true;
        dabVar.A1 = true;
        dabVar.m0(1);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 16.0f);
        new Paint(1).setColor(lvb.w0(null, lvb.Fi, false));
        rr8 rr8Var = new rr8(1, null, context);
        this.b = rr8Var;
        rr8Var.setImageReceiver(dabVar);
        rr8Var.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
        rr8Var.setImageReceiver(dabVar);
        addView(rr8Var, j0f.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        imageView.setImageResource(2131231972);
        imageView.setPadding(pl.M(2.0f), pl.M(2.0f), pl.M(2.0f), pl.M(2.0f));
        int M = pl.M(12.0f);
        int i = lvb.q5;
        ShapeDrawable b0 = lvb.b0(M, lvb.v0(i, hvbVar));
        fwb M2 = jwb.M(i);
        imageView.setBackground(b0);
        jwb.j(imageView, b0, M2, null, hvbVar);
        imageView.setAlpha(0.0f);
        addView(imageView, j0f.e(-2, -2, 5));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eab.b(android.graphics.Canvas, android.view.ViewGroup):void");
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

    public final void d(org.telegram.tgnet.TLRPC.Document r29, defpackage.dea r30, java.lang.Object r31, java.lang.String r32, boolean r33, boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eab.d(org.telegram.tgnet.TLRPC$Document, dea, java.lang.Object, java.lang.String, boolean, boolean):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.k5) {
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
        rr8 rr8Var = this.b;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) rr8Var.getLayoutParams();
        int i = this.F;
        if (!nic.h(i).p()) {
            int M = pl.M(24.0f);
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 81;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = pl.M(8.0f);
            rr8Var.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
        } else {
            int M2 = pl.M(16.0f);
            layoutParams.width = M2;
            layoutParams.height = M2;
            layoutParams.gravity = 85;
            layoutParams.bottomMargin = pl.M(8.0f);
            layoutParams.rightMargin = pl.M(8.0f);
            rr8Var.setPadding(pl.M(1.0f), pl.M(1.0f), pl.M(1.0f), pl.M(1.0f));
        }
        rr8Var.setLocked(!nic.h(i).p());
        pl.V3(rr8Var, this.J, 0.9f, true, z);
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

    public a97 getSendAnimationData() {
        dab dabVar = this.a;
        if (!dabVar.E()) {
            return null;
        }
        ?? obj = new Object();
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        obj.a = dabVar.r() + iArr[0];
        obj.b = dabVar.s() + iArr[1];
        obj.c = dabVar.N0;
        return obj;
    }

    public TLRPC.Document getSticker() {
        return this.c;
    }

    public dea getStickerPath() {
        dea deaVar = this.d;
        if (deaVar != null && deaVar.c) {
            return deaVar;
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
        dab dabVar = this.a;
        if (z) {
            dabVar.K0 = true;
            dabVar.p0((View) getParent());
        } else {
            dabVar.p0(this);
        }
        dabVar.I();
        rt7.f(this.F).b(this, rt7.k5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
        rt7.f(this.F).n(this, rt7.k5);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String M0 = ag6.M0(2131753921, null);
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
                        textView.setText(ux3.m(str2, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        M0 = wx6.p(documentAttribute.alt, " ", M0, new StringBuilder());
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

    public void setSticker(dea deaVar) {
        boolean z;
        String str = deaVar.b;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        d(null, deaVar, null, str, z, false);
    }
}
