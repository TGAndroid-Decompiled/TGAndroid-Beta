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
public final class kw extends FrameLayout implements ls3, yrb {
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
    public lw N;
    public TL_iv.PageBlock O;
    public TLRPC.Document P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public m87 U;
    public boolean V;
    public final tm5 a;
    public final qx b;
    public ow c;
    public ow d;
    public final ImageReceiver e;
    public final FrameLayout f;
    public final vx h;
    public final TextureView n;
    public final RadialProgress2 r;
    public final ru s;
    public final byte w;
    public boolean x;
    public int y;

    public kw(Context context, tm5 tm5Var, qx qxVar, int i) {
        super(context);
        this.a = tm5Var;
        this.b = qxVar;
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
        this.L = ns3.q(((o) tm5Var).Y).k();
        ru ruVar = new ru(context, tm5Var, qxVar, 1);
        this.s = ruVar;
        vx vxVar = new vx(context);
        this.h = vxVar;
        vxVar.setResizeMode(0);
        TextureView textureView = new TextureView(context);
        this.n = textureView;
        textureView.setOpaque(false);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f = frameLayout;
        vxVar.addView(textureView, sye.e(-1, -2, 1));
        frameLayout.addView(vxVar, sye.e(-1, -1, 17));
        addView(frameLayout, sye.c(-2.0f, -1));
        addView(ruVar, sye.c(-2.0f, -1));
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
    public final void B(boolean z) {
        e(false);
    }

    @Override
    public final void O(String str) {
        this.r.o(true, 1.0f);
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
            radialProgress2.o(false, 0.0f);
            boolean z = this.Q;
            qx qxVar = this.b;
            if (z) {
                imageReceiver.Z(er5.b(this.P), null, er5.c(qe4.x(this.P.thumbs, 40, false, null, false), this.P), "80_80_b", null, this.P.size, null, qxVar.F, 1);
            } else {
                qe4.H(i).Z(this.P, qxVar.F, 1, 1);
            }
            this.J = 1;
            radialProgress2.setIcon(getIconForCurrentState(), true, true);
            invalidate();
        } else if (i2 == 1) {
            this.T = true;
            if (this.Q) {
                imageReceiver.c();
            } else {
                qe4.H(i).g(this.P);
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

    public final void b(TL_iv.pageBlockVideo pageblockvideo, lw lwVar, boolean z, boolean z2) {
        boolean z3;
        tm5 tm5Var;
        VideoPlayerHolderBase videoPlayerHolderBase;
        TL_iv.pageBlockVideo pageblockvideo2 = this.M;
        if (pageblockvideo2 != null && (videoPlayerHolderBase = (tm5Var = this.a).x) != null && tm5Var.y == this) {
            bm6 bm6Var = tm5Var.E;
            long j = pageblockvideo2.video_id;
            lw a = lw.a(videoPlayerHolderBase, this);
            this.N = a;
            bm6Var.k(j, a);
        }
        this.M = pageblockvideo;
        this.N = lwVar;
        TLRPC.Document document = null;
        this.O = null;
        this.R = z;
        qx qxVar = this.b;
        if (qxVar != null) {
            document = px.a(qxVar.F, pageblockvideo.video_id);
            this.P = document;
        } else {
            this.P = null;
        }
        if (!u87.K4(document) && !u87.t3(this.P, false)) {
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

    public final void c(lw lwVar) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        lw lwVar2 = this.N;
        if (lwVar2 != null && (bitmap2 = lwVar.b) != null && (bitmap3 = lwVar2.b) != null && bitmap2 != bitmap3) {
            bitmap3.recycle();
            lwVar2 = this.N;
            lwVar2.b = null;
        }
        if (lwVar2 != null && lwVar.b == null && (bitmap = lwVar2.b) != null) {
            lwVar.a = lwVar2.a;
            lwVar.b = bitmap;
        }
        this.N = lwVar;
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
            tm5 tm5Var = this.a;
            if (pageblockvideo != null && (videoPlayerHolderBase = tm5Var.x) != null && tm5Var.y == this) {
                bm6 bm6Var = tm5Var.E;
                long j = pageblockvideo.video_id;
                lw a = lw.a(videoPlayerHolderBase, this);
                c(a);
                bm6Var.k(j, a);
            }
            imageReceiver.K();
            ns3.q(((o) tm5Var).Y).v(this);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final void e(boolean z) {
        boolean z2;
        int i = ((o) this.a).Y;
        String s = qe4.s(null, this.P);
        qe4.H(i);
        File J = qe4.J(this.P);
        qe4.H(i);
        boolean z3 = true;
        File L = qe4.L(this.P, null, true, true);
        if (!J.exists() && !L.exists()) {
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
            ns3.q(i).v(this);
            if (!this.Q) {
                this.J = 3;
            } else {
                this.J = -1;
            }
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            ns3.q(i).a(s, null, this);
            lw lwVar = this.N;
            float f = 0.0f;
            if (lwVar != null && lwVar.b != null) {
                this.J = -1;
            } else {
                if (!qe4.H(i).U(s)) {
                    if (!this.T && this.S && this.Q) {
                        this.J = 1;
                    } else {
                        this.J = 0;
                    }
                } else {
                    this.J = 1;
                    Float s2 = dr5.z().s(s);
                    if (s2 != null) {
                        f = s2.floatValue();
                    }
                }
                radialProgress2.setIcon(getIconForCurrentState(), z3, z);
                radialProgress2.o(false, f);
            }
            z3 = false;
            radialProgress2.setIcon(getIconForCurrentState(), z3, z);
            radialProgress2.o(false, f);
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
    public final void h(long j, long j2) {
        this.r.o(true, Math.min(1.0f, ((float) j) / ((float) j2)));
        if (this.J != 1) {
            e(true);
        }
    }

    @Override
    public final void k(ArrayList arrayList) {
        ow owVar = this.c;
        if (owVar != null) {
            arrayList.add(owVar);
        }
        ow owVar2 = this.d;
        if (owVar2 != null) {
            arrayList.add(owVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        d();
        ow owVar = this.c;
        if (owVar != null) {
            owVar.k(this);
        }
        ow owVar2 = this.d;
        if (owVar2 != null) {
            owVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        ow owVar = this.c;
        if (owVar != null) {
            owVar.h(this);
        }
        ow owVar2 = this.d;
        if (owVar2 != null) {
            owVar2.h(this);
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
            ow owVar = this.c;
            tm5 tm5Var = this.a;
            int i = 0;
            if (owVar != null) {
                canvas.save();
                canvas.translate(this.y, this.E);
                o.s(tm5Var, canvas, this, 0);
                this.c.d(canvas, this);
                canvas.restore();
                i = 1;
            }
            if (this.d != null) {
                canvas.save();
                canvas.translate(this.y, this.E + this.F);
                o.s(tm5Var, canvas, this, i);
                this.d.d(canvas, this);
                canvas.restore();
            }
            o.r(canvas, tm5Var, this.M, getMeasuredHeight());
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
        StringBuilder sb = new StringBuilder(qf6.M0(2131753918, null));
        if (this.c != null) {
            sb.append(", ");
            sb.append(this.c.d.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
    }

    @Override
    public final void onMeasure(int r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw.onTouchEvent(android.view.MotionEvent):boolean");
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
