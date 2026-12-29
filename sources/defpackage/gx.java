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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.l;
public final class gx extends FrameLayout implements zt3, xje {
    public static final int c0 = 0;
    public int H;
    public int I;
    public int J;
    public int K;
    public boolean L;
    public int M;
    public boolean N;
    public final int O;
    public TL_iv.pageBlockVideo P;
    public hx Q;
    public TL_iv.PageBlock R;
    public TLRPC.Document S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final mp5 a;
    public ub7 a0;
    public final my b;
    public boolean b0;
    public kx c;
    public kx d;
    public final ImageReceiver e;
    public final FrameLayout f;
    public final ry h;
    public final TextureView n;
    public final RadialProgress2 r;
    public final nv s;
    public final byte w;
    public boolean x;
    public int y;

    public gx(Context context, mp5 mp5Var, my myVar, int i) {
        super(context);
        this.a = mp5Var;
        this.b = myVar;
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
        this.O = bu3.q(((l) mp5Var).b0).k();
        nv nvVar = new nv(context, mp5Var, myVar, 1);
        this.s = nvVar;
        ry ryVar = new ry(context);
        this.h = ryVar;
        ryVar.setResizeMode(0);
        TextureView textureView = new TextureView(context);
        this.n = textureView;
        textureView.setOpaque(false);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f = frameLayout;
        ryVar.addView(textureView, euh.e(-1, -2, 1));
        frameLayout.addView(ryVar, euh.e(-1, -1, 17));
        addView(frameLayout, euh.c(-2.0f, -1));
        addView(nvVar, euh.c(-2.0f, -1));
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
    public final void H(boolean z) {
        e(false);
    }

    @Override
    public final void T(String str) {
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
            my myVar = this.b;
            if (z) {
                imageReceiver.X(au5.b(this.S), null, au5.c(pg4.y(this.S.thumbs, 40, false, null, false), this.S), "80_80_b", null, this.S.size, null, myVar.I, 1);
            } else {
                pg4.I(i).a0(this.S, myVar.I, 1, 1);
            }
            this.M = 1;
            radialProgress2.setIcon(getIconForCurrentState(), true, true);
            invalidate();
        } else if (i2 == 1) {
            this.W = true;
            if (this.T) {
                imageReceiver.c();
            } else {
                pg4.I(i).g(this.S);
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

    public final void b(TL_iv.pageBlockVideo pageblockvideo, hx hxVar, boolean z, boolean z2) {
        boolean z3;
        mp5 mp5Var;
        VideoPlayerHolderBase videoPlayerHolderBase;
        TL_iv.pageBlockVideo pageblockvideo2 = this.P;
        if (pageblockvideo2 != null && (videoPlayerHolderBase = (mp5Var = this.a).x) != null && mp5Var.y == this) {
            sp6 sp6Var = mp5Var.H;
            long j = pageblockvideo2.video_id;
            hx a = hx.a(videoPlayerHolderBase, this);
            this.Q = a;
            sp6Var.k(j, a);
        }
        this.P = pageblockvideo;
        this.Q = hxVar;
        TLRPC.Document document = null;
        this.R = null;
        this.U = z;
        my myVar = this.b;
        if (myVar != null) {
            document = ly.b(myVar.I, pageblockvideo.video_id);
            this.S = document;
        } else {
            this.S = null;
        }
        if (!dc7.Y4(document) && !dc7.G3(this.S, false)) {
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

    public final void c(hx hxVar) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        hx hxVar2 = this.Q;
        if (hxVar2 != null && (bitmap2 = hxVar.b) != null && (bitmap3 = hxVar2.b) != null && bitmap2 != bitmap3) {
            bitmap3.recycle();
            hxVar2 = this.Q;
            hxVar2.b = null;
        }
        if (hxVar2 != null && hxVar.b == null && (bitmap = hxVar2.b) != null) {
            hxVar.a = hxVar2.a;
            hxVar.b = bitmap;
        }
        this.Q = hxVar;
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
            TL_iv.pageBlockVideo pageblockvideo = this.P;
            mp5 mp5Var = this.a;
            if (pageblockvideo != null && (videoPlayerHolderBase = mp5Var.x) != null && mp5Var.y == this) {
                sp6 sp6Var = mp5Var.H;
                long j = pageblockvideo.video_id;
                hx a = hx.a(videoPlayerHolderBase, this);
                c(a);
                sp6Var.k(j, a);
            }
            imageReceiver.J();
            bu3.q(((l) mp5Var).b0).v(this);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final void e(boolean z) {
        boolean z2;
        int i = ((l) this.a).b0;
        String t = pg4.t(null, this.S);
        pg4.I(i);
        File L = pg4.L(this.S);
        pg4.I(i);
        boolean z3 = true;
        File M = pg4.M(this.S, null, true, true);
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
            bu3.q(i).v(this);
            if (!this.T) {
                this.M = 3;
            } else {
                this.M = -1;
            }
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            bu3.q(i).a(t, null, this);
            hx hxVar = this.Q;
            float f = 0.0f;
            if (hxVar != null && hxVar.b != null) {
                this.M = -1;
            } else {
                if (!pg4.I(i).V(t)) {
                    if (!this.W && this.V && this.T) {
                        this.M = 1;
                    } else {
                        this.M = 0;
                    }
                } else {
                    this.M = 1;
                    Float s = zt5.z().s(t);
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

    public View getChannelCell() {
        return this.s;
    }

    public TL_iv.pageBlockVideo getCurrentBlock() {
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
    public final void h(ArrayList arrayList) {
        kx kxVar = this.c;
        if (kxVar != null) {
            arrayList.add(kxVar);
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null) {
            arrayList.add(kxVar2);
        }
    }

    @Override
    public final void j(long j, long j2) {
        this.r.n(true, Math.min(1.0f, ((float) j) / ((float) j2)));
        if (this.M != 1) {
            e(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        d();
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.k(this);
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null) {
            kxVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.h(this);
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null) {
            kxVar2.h(this);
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
            kx kxVar = this.c;
            mp5 mp5Var = this.a;
            int i = 0;
            if (kxVar != null) {
                canvas.save();
                canvas.translate(this.y, this.H);
                l.s(mp5Var, canvas, this, 0);
                this.c.d(canvas, this);
                canvas.restore();
                i = 1;
            }
            if (this.d != null) {
                canvas.save();
                canvas.translate(this.y, this.H + this.I);
                l.s(mp5Var, canvas, this, i);
                this.d.d(canvas, this);
                canvas.restore();
            }
            l.r(canvas, mp5Var, this.P, getMeasuredHeight());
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
        StringBuilder sb = new StringBuilder(fj6.M0(2131753886, null));
        if (this.c != null) {
            sb.append(", ");
            sb.append(this.c.d.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
    }

    @Override
    public final void onMeasure(int r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gx.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gx.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        d();
    }

    @Override
    public final void n(long j, long j2) {
    }
}
