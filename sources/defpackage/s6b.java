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
public class s6b extends FrameLayout implements hq7, sa9 {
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
    public final trb N;
    public final r6b a;
    public final no8 b;
    public TLRPC.Document c;
    public dba d;
    public Object e;
    public String f;
    public final TextView h;
    public float n;
    public boolean r;
    public long s;
    public boolean w;
    public float x;
    public long y;

    public s6b(trb trbVar, Context context, boolean z) {
        super(context);
        this.n = 1.0f;
        this.F = wec.t0;
        this.I = 1.0f;
        this.N = trbVar;
        this.G = z;
        r6b r6bVar = new r6b(this, trbVar);
        this.a = r6bVar;
        r6bVar.S0 = true;
        r6bVar.A1 = true;
        r6bVar.m0(1);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 16.0f);
        new Paint(1).setColor(xrb.w0(null, xrb.Fi, false));
        no8 no8Var = new no8(1, null, context);
        this.b = no8Var;
        no8Var.setImageReceiver(r6bVar);
        no8Var.setPadding(hl.M(4.0f), hl.M(4.0f), hl.M(4.0f), hl.M(4.0f));
        no8Var.setImageReceiver(r6bVar);
        addView(no8Var, rwe.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        imageView.setImageResource(2131231972);
        imageView.setPadding(hl.M(2.0f), hl.M(2.0f), hl.M(2.0f), hl.M(2.0f));
        int M = hl.M(12.0f);
        int i = xrb.q5;
        ShapeDrawable b0 = xrb.b0(M, xrb.v0(i, trbVar));
        rsb M2 = vsb.M(i);
        imageView.setBackground(b0);
        vsb.j(imageView, b0, M2, null, trbVar);
        imageView.setAlpha(0.0f);
        addView(imageView, rwe.e(-2, -2, 5));
        setFocusable(true);
    }

    public final void a(boolean z) {
        ImageView imageView = this.K;
        if (z) {
            imageView.animate().alpha(0.0f).scaleX(0.4f).scaleY(0.4f).setDuration(200L).setInterpolator(v43.f).start();
        } else {
            imageView.setAlpha(0.0f);
        }
    }

    public final void b(android.graphics.Canvas r10, android.view.ViewGroup r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s6b.b(android.graphics.Canvas, android.view.ViewGroup):void");
    }

    public final void c(boolean z) {
        ImageView imageView = this.K;
        if (z) {
            imageView.setAlpha(0.0f);
            imageView.setScaleX(0.4f);
            imageView.setScaleY(0.4f);
            imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(v43.f).start();
            return;
        }
        imageView.setAlpha(1.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
    }

    public final void d(org.telegram.tgnet.TLRPC.Document r29, defpackage.dba r30, java.lang.Object r31, java.lang.String r32, boolean r33, boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s6b.d(org.telegram.tgnet.TLRPC$Document, dba, java.lang.Object, java.lang.String, boolean, boolean):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.i5) {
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
        no8 no8Var = this.b;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) no8Var.getLayoutParams();
        int i = this.F;
        if (!wec.h(i).p()) {
            int M = hl.M(24.0f);
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 81;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = hl.M(8.0f);
            no8Var.setPadding(hl.M(4.0f), hl.M(4.0f), hl.M(4.0f), hl.M(4.0f));
        } else {
            int M2 = hl.M(16.0f);
            layoutParams.width = M2;
            layoutParams.height = M2;
            layoutParams.gravity = 85;
            layoutParams.bottomMargin = hl.M(8.0f);
            layoutParams.rightMargin = hl.M(8.0f);
            no8Var.setPadding(hl.M(1.0f), hl.M(1.0f), hl.M(1.0f), hl.M(1.0f));
        }
        no8Var.setLocked(!wec.h(i).p());
        hl.U3(no8Var, this.J, 0.9f, true, z);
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

    public w67 getSendAnimationData() {
        r6b r6bVar = this.a;
        if (!r6bVar.E()) {
            return null;
        }
        ?? obj = new Object();
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        obj.a = r6bVar.r() + iArr[0];
        obj.b = r6bVar.s() + iArr[1];
        obj.c = r6bVar.N0;
        return obj;
    }

    public TLRPC.Document getSticker() {
        return this.c;
    }

    public dba getStickerPath() {
        dba dbaVar = this.d;
        if (dbaVar != null && dbaVar.c) {
            return dbaVar;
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
        r6b r6bVar = this.a;
        if (z) {
            r6bVar.K0 = true;
            r6bVar.p0((View) getParent());
        } else {
            r6bVar.p0(this);
        }
        r6bVar.I();
        lq7.f(this.F).b(this, lq7.i5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
        lq7.f(this.F).n(this, lq7.i5);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String M0 = xd6.M0(2131753921, null);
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
                        textView.setText(bw3.m(str2, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        M0 = uv6.p(documentAttribute.alt, " ", M0, new StringBuilder());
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

    public void setSticker(dba dbaVar) {
        boolean z;
        String str = dbaVar.b;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        d(null, dbaVar, null, str, z, false);
    }
}
