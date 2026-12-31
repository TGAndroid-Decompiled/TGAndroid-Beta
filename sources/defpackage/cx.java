package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.l;
public final class cx extends FrameLayout implements js3, zse {
    public static final int c0 = 0;
    public int H;
    public int I;
    public int J;
    public int K;
    public boolean L;
    public int M;
    public boolean N;
    public final int O;
    public wlc P;
    public dx Q;
    public wjc R;
    public TLRPC.Document S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final gm5 a;
    public r77 a0;
    public final iy b;
    public boolean b0;
    public gx c;
    public gx d;
    public final ImageReceiver e;
    public final FrameLayout f;
    public final ny h;
    public final TextureView n;
    public final RadialProgress2 r;
    public final ov s;
    public final byte w;
    public boolean x;
    public int y;

    public cx(Context context, gm5 gm5Var, iy iyVar, int i) {
        super(context);
        this.a = gm5Var;
        this.b = iyVar;
        setWillNotDraw(false);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.e = imageReceiver;
        imageReceiver.J0 = true;
        imageReceiver.K0 = true;
        this.w = i;
        RadialProgress2 radialProgress2 = new RadialProgress2(this, null);
        this.r = radialProgress2;
        radialProgress2.d = -1;
        radialProgress2.setColors(1711276032, 2130706432, -1, -2500135);
        this.O = ls3.q(((l) gm5Var).b0).k();
        ov ovVar = new ov(context, gm5Var, iyVar, 1);
        this.s = ovVar;
        ny nyVar = new ny(context);
        this.h = nyVar;
        nyVar.setResizeMode(0);
        TextureView textureView = new TextureView(context);
        this.n = textureView;
        textureView.setOpaque(false);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f = frameLayout;
        nyVar.addView(textureView, g2i.e(-1, -2, 1));
        frameLayout.addView(nyVar, g2i.e(-1, -1, 17));
        addView(frameLayout, g2i.c(-2.0f, -1));
        addView(ovVar, g2i.c(-2.0f, -1));
    }

    private int getIconForCurrentState() {
        int i = this.M;
        if (i == 0) {
            return 2;
        }
        if (i == 1) {
            return 3;
        }
        if (i == 2) {
            return 8;
        }
        if (i == 3) {
            return 0;
        }
        return 4;
    }

    @Override
    public final void G(boolean z) {
        e(false);
    }

    @Override
    public final void S(String str) {
        this.r.n(true, 1.0f);
        if (this.T) {
            this.M = 2;
            a();
            return;
        }
        e(true);
    }

    public final void a() {
        int i = ((l) this.a).b0;
        int i2 = this.M;
        ImageReceiver imageReceiver = this.e;
        RadialProgress2 radialProgress2 = this.r;
        if (i2 == 0) {
            this.W = false;
            radialProgress2.n(false, 0.0f);
            boolean z = this.T;
            iy iyVar = this.b;
            if (z) {
                imageReceiver.X(tq5.c(this.S), null, tq5.d(le4.y(this.S.thumbs, 40, false, null, false), this.S), "80_80_b", null, this.S.size, null, iyVar.I, 1);
            } else {
                le4.I(i).a0(this.S, iyVar.I, 1, 1);
            }
            this.M = 1;
            radialProgress2.setIcon(getIconForCurrentState(), true, true);
            invalidate();
        } else if (i2 == 1) {
            this.W = true;
            if (this.T) {
                imageReceiver.c();
            } else {
                le4.I(i).g(this.S);
            }
            this.M = 0;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        } else if (i2 == 2) {
            imageReceiver.x0 = true;
            imageReceiver.u0(false);
            this.M = -1;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
        }
    }

    public final void b(wlc wlcVar, dx dxVar, boolean z, boolean z2) {
        boolean z3;
        gm5 gm5Var;
        VideoPlayerHolderBase videoPlayerHolderBase;
        wlc wlcVar2 = this.P;
        if (wlcVar2 != null && (videoPlayerHolderBase = (gm5Var = this.a).x) != null && gm5Var.y == this) {
            bm6 bm6Var = gm5Var.H;
            long j = wlcVar2.video_id;
            dx a = dx.a(videoPlayerHolderBase, this);
            this.Q = a;
            bm6Var.k(j, a);
        }
        this.P = wlcVar;
        this.Q = dxVar;
        TLRPC.Document document = null;
        this.R = null;
        this.U = z;
        iy iyVar = this.b;
        if (iyVar != null) {
            document = hy.b(iyVar.I, wlcVar.video_id);
            this.S = document;
        } else {
            this.S = null;
        }
        if (!z77.Y4(document) && !z77.G3(this.S, false)) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.T = z3;
        this.x = z2;
        this.s.setVisibility(4);
        e(false);
        requestLayout();
    }

    public final void c(dx dxVar) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        dx dxVar2 = this.Q;
        if (dxVar2 != null && (bitmap2 = dxVar.b) != null && (bitmap3 = dxVar2.b) != null && bitmap2 != bitmap3) {
            bitmap3.recycle();
            dxVar2 = this.Q;
            dxVar2.b = null;
        }
        if (dxVar2 != null && dxVar.b == null && (bitmap = dxVar2.b) != null) {
            dxVar.a = dxVar2.a;
            dxVar.b = bitmap;
        }
        this.Q = dxVar;
    }

    public final void d() {
        VideoPlayerHolderBase videoPlayerHolderBase;
        int visibility = getVisibility();
        ImageReceiver imageReceiver = this.e;
        if (visibility == 0 && isAttachedToWindow()) {
            if (!this.b0) {
                this.b0 = true;
                imageReceiver.H();
                e(false);
            }
        } else if (!this.b0) {
        } else {
            this.b0 = false;
            wlc wlcVar = this.P;
            gm5 gm5Var = this.a;
            if (wlcVar != null && (videoPlayerHolderBase = gm5Var.x) != null && gm5Var.y == this) {
                bm6 bm6Var = gm5Var.H;
                long j = wlcVar.video_id;
                dx a = dx.a(videoPlayerHolderBase, this);
                c(a);
                bm6Var.k(j, a);
            }
            imageReceiver.J();
            ls3.q(((l) gm5Var).b0).v(this);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final void e(boolean z) {
        boolean z2;
        int i = ((l) this.a).b0;
        String t = le4.t(null, this.S);
        le4.I(i);
        File L = le4.L(this.S);
        le4.I(i);
        boolean z3 = true;
        File M = le4.M(this.S, null, true, true);
        if (!L.exists() && !M.exists()) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean isEmpty = TextUtils.isEmpty(t);
        RadialProgress2 radialProgress2 = this.r;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (z2) {
            ls3.q(i).v(this);
            if (!this.T) {
                this.M = 3;
            } else {
                this.M = -1;
            }
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            ls3.q(i).a(t, null, this);
            dx dxVar = this.Q;
            float f = 0.0f;
            if (dxVar != null && dxVar.b != null) {
                this.M = -1;
            } else {
                if (!le4.I(i).V(t)) {
                    if (!this.W && this.V && this.T) {
                        this.M = 1;
                    } else {
                        this.M = 0;
                    }
                } else {
                    this.M = 1;
                    Float s = sq5.z().s(t);
                    if (s != null) {
                        f = s.floatValue();
                    }
                }
                radialProgress2.setIcon(getIconForCurrentState(), z3, z);
                radialProgress2.n(false, f);
            }
            z3 = false;
            radialProgress2.setIcon(getIconForCurrentState(), z3, z);
            radialProgress2.n(false, f);
        }
        invalidate();
    }

    @Override
    public final void f(ArrayList arrayList) {
        gx gxVar = this.c;
        if (gxVar != null) {
            arrayList.add(gxVar);
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            arrayList.add(gxVar2);
        }
    }

    public View getChannelCell() {
        return this.s;
    }

    public wlc getCurrentBlock() {
        return this.P;
    }

    public ImageReceiver getImageView() {
        return this.e;
    }

    @Override
    public int getObserverTag() {
        return this.O;
    }

    public TextureView getTextureView() {
        return this.n;
    }

    @Override
    public final void i(long j, long j2) {
        this.r.n(true, Math.min(1.0f, ((float) j) / ((float) j2)));
        if (this.M != 1) {
            e(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        d();
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.k(this);
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            gxVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.h(this);
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            gxVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.P != null) {
            ImageReceiver imageReceiver = this.e;
            if (!imageReceiver.A() || imageReceiver.l1 != 1.0f) {
                canvas.drawRect(imageReceiver.T0, l.t1);
            }
            imageReceiver.g(canvas);
            gx gxVar = this.c;
            gm5 gm5Var = this.a;
            int i = 0;
            if (gxVar != null) {
                canvas.save();
                canvas.translate(this.y, this.H);
                l.s(gm5Var, canvas, this, 0);
                this.c.d(canvas, this);
                canvas.restore();
                i = 1;
            }
            if (this.d != null) {
                canvas.save();
                canvas.translate(this.y, this.H + this.I);
                l.s(gm5Var, canvas, this, i);
                this.d.d(canvas, this);
                canvas.restore();
            }
            l.r(canvas, gm5Var, this.P, getMeasuredHeight());
            super.onDraw(canvas);
            if (imageReceiver.U0) {
                this.r.draw(canvas);
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(rf6.M0(2131753886, null));
        if (this.c != null) {
            sb.append(", ");
            sb.append(this.c.d.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
    }

    @Override
    public final void onMeasure(int r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cx.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cx.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        d();
    }

    @Override
    public final void m(long j, long j2) {
    }
}
