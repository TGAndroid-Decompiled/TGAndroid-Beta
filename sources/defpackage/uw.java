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
import org.telegram.ui.o;
public final class uw extends FrameLayout implements it3, ewb {
    public static final int W = 0;
    public int E;
    public int F;
    public int G;
    public int H;
    public boolean I;
    public int J;
    public boolean K;
    public final int L;
    public TL_iv.pageBlockVideo M;
    public vw N;
    public TL_iv.PageBlock O;
    public TLRPC.Document P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public sa7 U;
    public boolean V;
    public final gp5 a;
    public final ay b;
    public yw c;
    public yw d;
    public final ImageReceiver e;
    public final FrameLayout f;
    public final gy h;
    public final TextureView n;
    public final RadialProgress2 r;
    public final bv s;
    public final byte w;
    public boolean x;
    public int y;

    public uw(Context context, gp5 gp5Var, ay ayVar, int i) {
        super(context);
        this.a = gp5Var;
        this.b = ayVar;
        setWillNotDraw(false);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.e = imageReceiver;
        imageReceiver.G0 = true;
        imageReceiver.H0 = true;
        this.w = i;
        RadialProgress2 radialProgress2 = new RadialProgress2(this, null);
        this.r = radialProgress2;
        radialProgress2.d = -1;
        radialProgress2.setColors(1711276032, 2130706432, -1, -2500135);
        this.L = kt3.q(((o) gp5Var).Y).k();
        bv bvVar = new bv(context, gp5Var, ayVar, 1);
        this.s = bvVar;
        gy gyVar = new gy(context);
        this.h = gyVar;
        gyVar.setResizeMode(0);
        TextureView textureView = new TextureView(context);
        this.n = textureView;
        textureView.setOpaque(false);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f = frameLayout;
        gyVar.addView(textureView, h3f.e(-1, -2, 1));
        frameLayout.addView(gyVar, h3f.e(-1, -1, 17));
        addView(frameLayout, h3f.c(-2.0f, -1));
        addView(bvVar, h3f.c(-2.0f, -1));
    }

    private int getIconForCurrentState() {
        int i = this.J;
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
    public final void C(boolean z) {
        e(false);
    }

    @Override
    public final void O(String str) {
        this.r.n(true, 1.0f);
        if (this.Q) {
            this.J = 2;
            a();
            return;
        }
        e(true);
    }

    public final void a() {
        int i = ((o) this.a).Y;
        int i2 = this.J;
        ImageReceiver imageReceiver = this.e;
        RadialProgress2 radialProgress2 = this.r;
        if (i2 == 0) {
            this.T = false;
            radialProgress2.n(false, 0.0f);
            boolean z = this.Q;
            ay ayVar = this.b;
            if (z) {
                imageReceiver.Z(st5.b(this.P), null, st5.c(wf4.x(this.P.thumbs, 40, false, null, false), this.P), "80_80_b", null, this.P.size, null, ayVar.F, 1);
            } else {
                wf4.H(i).Z(this.P, ayVar.F, 1, 1);
            }
            this.J = 1;
            radialProgress2.setIcon(getIconForCurrentState(), true, true);
            invalidate();
        } else if (i2 == 1) {
            this.T = true;
            if (this.Q) {
                imageReceiver.c();
            } else {
                wf4.H(i).g(this.P);
            }
            this.J = 0;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        } else if (i2 == 2) {
            imageReceiver.u0 = true;
            imageReceiver.w0(false);
            this.J = -1;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
        }
    }

    public final void b(TL_iv.pageBlockVideo pageblockvideo, vw vwVar, boolean z, boolean z2) {
        boolean z3;
        gp5 gp5Var;
        VideoPlayerHolderBase videoPlayerHolderBase;
        TL_iv.pageBlockVideo pageblockvideo2 = this.M;
        if (pageblockvideo2 != null && (videoPlayerHolderBase = (gp5Var = this.a).x) != null && gp5Var.y == this) {
            to6 to6Var = gp5Var.E;
            long j = pageblockvideo2.video_id;
            vw a = vw.a(videoPlayerHolderBase, this);
            this.N = a;
            to6Var.k(j, a);
        }
        this.M = pageblockvideo;
        this.N = vwVar;
        TLRPC.Document document = null;
        this.O = null;
        this.R = z;
        ay ayVar = this.b;
        if (ayVar != null) {
            document = zx.a(ayVar.F, pageblockvideo.video_id);
            this.P = document;
        } else {
            this.P = null;
        }
        if (!ab7.M4(document) && !ab7.u3(this.P, false)) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.Q = z3;
        this.x = z2;
        this.s.setVisibility(4);
        e(false);
        requestLayout();
    }

    public final void c(vw vwVar) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        vw vwVar2 = this.N;
        if (vwVar2 != null && (bitmap2 = vwVar.b) != null && (bitmap3 = vwVar2.b) != null && bitmap2 != bitmap3) {
            bitmap3.recycle();
            vwVar2 = this.N;
            vwVar2.b = null;
        }
        if (vwVar2 != null && vwVar.b == null && (bitmap = vwVar2.b) != null) {
            vwVar.a = vwVar2.a;
            vwVar.b = bitmap;
        }
        this.N = vwVar;
    }

    public final void d() {
        VideoPlayerHolderBase videoPlayerHolderBase;
        int visibility = getVisibility();
        ImageReceiver imageReceiver = this.e;
        if (visibility == 0 && isAttachedToWindow()) {
            if (!this.V) {
                this.V = true;
                imageReceiver.I();
                e(false);
            }
        } else if (!this.V) {
        } else {
            this.V = false;
            TL_iv.pageBlockVideo pageblockvideo = this.M;
            gp5 gp5Var = this.a;
            if (pageblockvideo != null && (videoPlayerHolderBase = gp5Var.x) != null && gp5Var.y == this) {
                to6 to6Var = gp5Var.E;
                long j = pageblockvideo.video_id;
                vw a = vw.a(videoPlayerHolderBase, this);
                c(a);
                to6Var.k(j, a);
            }
            imageReceiver.K();
            kt3.q(((o) gp5Var).Y).v(this);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final void e(boolean z) {
        boolean z2;
        int i = ((o) this.a).Y;
        String s = wf4.s(null, this.P);
        wf4.H(i);
        File K = wf4.K(this.P);
        wf4.H(i);
        boolean z3 = true;
        File L = wf4.L(this.P, null, true, true);
        if (!K.exists() && !L.exists()) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean isEmpty = TextUtils.isEmpty(s);
        RadialProgress2 radialProgress2 = this.r;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (z2) {
            kt3.q(i).v(this);
            if (!this.Q) {
                this.J = 3;
            } else {
                this.J = -1;
            }
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            kt3.q(i).a(s, null, this);
            vw vwVar = this.N;
            float f = 0.0f;
            if (vwVar != null && vwVar.b != null) {
                this.J = -1;
            } else {
                if (!wf4.H(i).U(s)) {
                    if (!this.T && this.S && this.Q) {
                        this.J = 1;
                    } else {
                        this.J = 0;
                    }
                } else {
                    this.J = 1;
                    Float s2 = rt5.z().s(s);
                    if (s2 != null) {
                        f = s2.floatValue();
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
        return this.M;
    }

    public ImageReceiver getImageView() {
        return this.e;
    }

    @Override
    public int getObserverTag() {
        return this.L;
    }

    public TextureView getTextureView() {
        return this.n;
    }

    @Override
    public final void i(long j, long j2) {
        this.r.n(true, Math.min(1.0f, ((float) j) / ((float) j2)));
        if (this.J != 1) {
            e(true);
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        yw ywVar = this.c;
        if (ywVar != null) {
            arrayList.add(ywVar);
        }
        yw ywVar2 = this.d;
        if (ywVar2 != null) {
            arrayList.add(ywVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        d();
        yw ywVar = this.c;
        if (ywVar != null) {
            ywVar.k(this);
        }
        yw ywVar2 = this.d;
        if (ywVar2 != null) {
            ywVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        yw ywVar = this.c;
        if (ywVar != null) {
            ywVar.h(this);
        }
        yw ywVar2 = this.d;
        if (ywVar2 != null) {
            ywVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.M != null) {
            ImageReceiver imageReceiver = this.e;
            if (!imageReceiver.B() || imageReceiver.i1 != 1.0f) {
                canvas.drawRect(imageReceiver.Q0, o.q1);
            }
            imageReceiver.h(canvas, null);
            yw ywVar = this.c;
            gp5 gp5Var = this.a;
            int i = 0;
            if (ywVar != null) {
                canvas.save();
                canvas.translate(this.y, this.E);
                o.s(gp5Var, canvas, this, 0);
                this.c.d(canvas, this);
                canvas.restore();
                i = 1;
            }
            if (this.d != null) {
                canvas.save();
                canvas.translate(this.y, this.E + this.F);
                o.s(gp5Var, canvas, this, i);
                this.d.d(canvas, this);
                canvas.restore();
            }
            o.r(canvas, gp5Var, this.M, getMeasuredHeight());
            super.onDraw(canvas);
            if (imageReceiver.R0) {
                this.r.draw(canvas);
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(hi6.M0(2131753918, null));
        if (this.c != null) {
            sb.append(", ");
            sb.append(this.c.d.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
    }

    @Override
    public final void onMeasure(int r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uw.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uw.onTouchEvent(android.view.MotionEvent):boolean");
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
