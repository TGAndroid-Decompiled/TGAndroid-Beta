package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.l;
public final class kw extends FrameLayout implements js3, zse {
    public int H;
    public boolean I;
    public int J;
    public boolean K;
    public TLRPC.PhotoSize L;
    public String M;
    public TLRPC.PhotoSize N;
    public String O;
    public TLRPC.Photo P;
    public final int Q;
    public jlc R;
    public TLObject S;
    public wjc T;
    public boolean U;
    public r77 V;
    public Drawable W;
    public final gm5 a;
    public boolean a0;
    public final iy b;
    public gx c;
    public gx d;
    public final ImageReceiver e;
    public final RadialProgress2 f;
    public final ov h;
    public final byte n;
    public boolean r;
    public int s;
    public int w;
    public int x;
    public int y;

    public kw(Context context, gm5 gm5Var, iy iyVar, int i) {
        super(context);
        this.a = gm5Var;
        this.b = iyVar;
        setWillNotDraw(false);
        this.e = new ImageReceiver(this);
        ov ovVar = new ov(context, gm5Var, iyVar, 1);
        this.h = ovVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(this, null);
        this.f = radialProgress2;
        radialProgress2.d = -1;
        radialProgress2.setColors(1711276032, 2130706432, -1, -2500135);
        this.Q = ls3.q(((l) gm5Var).b0).k();
        addView(ovVar, g2i.c(-2.0f, -1));
        this.n = i;
    }

    private int getIconForCurrentState() {
        int i = this.J;
        if (i == 0) {
            return 2;
        }
        if (i == 1) {
            return 3;
        }
        return 4;
    }

    @Override
    public final void G(boolean z) {
        b(false);
    }

    @Override
    public final void S(String str) {
        this.f.n(true, 1.0f);
        b(true);
    }

    public final void a(jlc jlcVar, TLObject tLObject, boolean z, boolean z2) {
        this.T = null;
        this.R = jlcVar;
        this.S = tLObject;
        this.U = z;
        this.r = z2;
        this.h.setVisibility(4);
        if (!TextUtils.isEmpty(this.R.url)) {
            this.W = getResources().getDrawable(2131232206);
        }
        jlc jlcVar2 = this.R;
        if (jlcVar2 != null) {
            TLRPC.Photo d = hy.d(jlcVar2.photo_id, this.S);
            if (d != null) {
                this.L = le4.y(d.sizes, pm.b1(false), false, null, false);
            } else {
                this.L = null;
            }
        } else {
            this.L = null;
        }
        b(false);
        requestLayout();
    }

    public final void b(boolean z) {
        boolean z2;
        int i = ((l) this.a).b0;
        String t = le4.t(null, this.L);
        le4.I(i);
        File M = le4.M(this.L, null, true, true);
        le4.I(i);
        File M2 = le4.M(this.L, null, false, true);
        if (!M.exists() && (M2 == null || !M2.exists())) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean isEmpty = TextUtils.isEmpty(t);
        RadialProgress2 radialProgress2 = this.f;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (z2) {
            ls3.q(i).v(this);
            this.J = -1;
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            ls3.q(i).a(t, null, this);
            float f = 0.0f;
            if (!this.a0 && !le4.I(i).V(t)) {
                this.J = 0;
            } else {
                this.J = 1;
                Float s = sq5.z().s(t);
                if (s != null) {
                    f = s.floatValue();
                }
            }
            radialProgress2.setIcon(getIconForCurrentState(), true, z);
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
        return this.h;
    }

    public jlc getCurrentBlock() {
        return this.R;
    }

    public TLObject getCurrentPage() {
        return this.S;
    }

    public ImageReceiver getImageView() {
        return this.e;
    }

    @Override
    public int getObserverTag() {
        return this.Q;
    }

    @Override
    public final void i(long j, long j2) {
        this.f.n(true, Math.min(1.0f, ((float) j) / ((float) j2)));
        if (this.J != 1) {
            b(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e.H();
        b(false);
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
        this.e.J();
        ls3.q(((l) this.a).b0).v(this);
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
        Canvas canvas2;
        if (this.R == null) {
            return;
        }
        ImageReceiver imageReceiver = this.e;
        if (imageReceiver.A() && imageReceiver.l1 == 1.0f) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w(), l.t1);
        }
        imageReceiver.g(canvas2);
        if (imageReceiver.U0) {
            this.f.draw(canvas2);
        }
        if (!TextUtils.isEmpty(this.R.url) && !(this.P instanceof w6g)) {
            int measuredWidth = getMeasuredWidth() - pm.M(35.0f);
            int M = (int) (imageReceiver.P0 + pm.M(11.0f));
            this.W.setBounds(measuredWidth, M, pm.M(24.0f) + measuredWidth, pm.M(24.0f) + M);
            this.W.draw(canvas2);
        }
        gx gxVar = this.c;
        gm5 gm5Var = this.a;
        int i = 0;
        if (gxVar != null) {
            canvas2.save();
            canvas2.translate(this.s, this.w);
            l.s(gm5Var, canvas2, this, 0);
            this.c.d(canvas2, this);
            canvas2.restore();
            i = 1;
        }
        if (this.d != null) {
            canvas2.save();
            canvas2.translate(this.s, this.w + this.x);
            l.s(gm5Var, canvas2, this, i);
            this.d.d(canvas2, this);
            canvas2.restore();
        }
        l.r(canvas2, gm5Var, this.R, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(rf6.M0(2131753901, null));
        if (this.c != null) {
            sb.append(", ");
            sb.append(this.c.d.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
    }

    @Override
    public final void onMeasure(int r30, int r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setParentBlock(wjc wjcVar) {
        ikc ikcVar;
        this.T = wjcVar;
        iy iyVar = this.b;
        if (iyVar != null && (ikcVar = iyVar.J) != null && (wjcVar instanceof lkc)) {
            ov ovVar = this.h;
            ovVar.setBlock(ikcVar);
            ovVar.setVisibility(0);
        }
    }

    @Override
    public final void m(long j, long j2) {
    }
}
