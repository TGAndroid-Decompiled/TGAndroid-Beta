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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.l;
public final class lw extends FrameLayout implements yt3, bhe {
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
    public TL_iv.pageBlockPhoto R;
    public TLObject S;
    public TL_iv.PageBlock T;
    public boolean U;
    public oa7 V;
    public Drawable W;
    public final kp5 a;
    public boolean a0;
    public final my b;
    public kx c;
    public kx d;
    public final ImageReceiver e;
    public final RadialProgress2 f;
    public final nv h;
    public final byte n;
    public boolean r;
    public int s;
    public int w;
    public int x;
    public int y;

    public lw(Context context, kp5 kp5Var, my myVar, int i) {
        super(context);
        this.a = kp5Var;
        this.b = myVar;
        setWillNotDraw(false);
        this.e = new ImageReceiver(this);
        nv nvVar = new nv(context, kp5Var, myVar, 1);
        this.h = nvVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(this, null);
        this.f = radialProgress2;
        radialProgress2.d = -1;
        radialProgress2.setColors(1711276032, 2130706432, -1, -2500135);
        this.Q = au3.q(((l) kp5Var).b0).k();
        addView(nvVar, nqh.c(-2.0f, -1));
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
    public final void H(boolean z) {
        b(false);
    }

    @Override
    public final void T(String str) {
        this.f.n(true, 1.0f);
        b(true);
    }

    public final void a(TL_iv.pageBlockPhoto pageblockphoto, TLObject tLObject, boolean z, boolean z2) {
        this.T = null;
        this.R = pageblockphoto;
        this.S = tLObject;
        this.U = z;
        this.r = z2;
        this.h.setVisibility(4);
        if (!TextUtils.isEmpty(this.R.url)) {
            this.W = getResources().getDrawable(2131232206);
        }
        TL_iv.pageBlockPhoto pageblockphoto2 = this.R;
        if (pageblockphoto2 != null) {
            TLRPC.Photo d = ly.d(pageblockphoto2.photo_id, this.S);
            if (d != null) {
                this.L = og4.y(d.sizes, nm.b1(false), false, null, false);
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
        String t = og4.t(null, this.L);
        og4.I(i);
        File M = og4.M(this.L, null, true, true);
        og4.I(i);
        File M2 = og4.M(this.L, null, false, true);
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
            au3.q(i).v(this);
            this.J = -1;
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            au3.q(i).a(t, null, this);
            float f = 0.0f;
            if (!this.a0 && !og4.I(i).V(t)) {
                this.J = 0;
            } else {
                this.J = 1;
                Float s = xt5.z().s(t);
                if (s != null) {
                    f = s.floatValue();
                }
            }
            radialProgress2.setIcon(getIconForCurrentState(), true, z);
            radialProgress2.n(false, f);
        }
        invalidate();
    }

    public View getChannelCell() {
        return this.h;
    }

    public TL_iv.pageBlockPhoto getCurrentBlock() {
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
        this.e.J();
        au3.q(((l) this.a).b0).v(this);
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
        if (!TextUtils.isEmpty(this.R.url) && !(this.P instanceof ivf)) {
            int measuredWidth = getMeasuredWidth() - nm.M(35.0f);
            int M = (int) (imageReceiver.P0 + nm.M(11.0f));
            this.W.setBounds(measuredWidth, M, nm.M(24.0f) + measuredWidth, nm.M(24.0f) + M);
            this.W.draw(canvas2);
        }
        kx kxVar = this.c;
        kp5 kp5Var = this.a;
        int i = 0;
        if (kxVar != null) {
            canvas2.save();
            canvas2.translate(this.s, this.w);
            l.s(kp5Var, canvas2, this, 0);
            this.c.d(canvas2, this);
            canvas2.restore();
            i = 1;
        }
        if (this.d != null) {
            canvas2.save();
            canvas2.translate(this.s, this.w + this.x);
            l.s(kp5Var, canvas2, this, i);
            this.d.d(canvas2, this);
            canvas2.restore();
        }
        l.r(canvas2, kp5Var, this.R, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(ki6.M0(2131753901, null));
        if (this.c != null) {
            sb.append(", ");
            sb.append(this.c.d.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
    }

    @Override
    public final void onMeasure(int r30, int r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lw.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lw.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setParentBlock(TL_iv.PageBlock pageBlock) {
        TL_iv.pageBlockChannel pageblockchannel;
        this.T = pageBlock;
        my myVar = this.b;
        if (myVar != null && (pageblockchannel = myVar.J) != null && (pageBlock instanceof TL_iv.pageBlockCover)) {
            nv nvVar = this.h;
            nvVar.setBlock(pageblockchannel);
            nvVar.setVisibility(0);
        }
    }

    @Override
    public final void n(long j, long j2) {
    }
}
