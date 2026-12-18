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
import org.telegram.ui.o;
public final class bw extends FrameLayout implements zv3, j4c {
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
    public mg7 V;
    public Drawable W;
    public final bu5 a;
    public boolean a0;
    public final dy b;
    public ax c;
    public ax d;
    public final ImageReceiver e;
    public final RadialProgress2 f;
    public final dv h;
    public final byte n;
    public boolean r;
    public int s;
    public int w;
    public int x;
    public int y;

    public bw(Context context, bu5 bu5Var, dy dyVar, int i) {
        super(context);
        this.a = bu5Var;
        this.b = dyVar;
        setWillNotDraw(false);
        this.e = new ImageReceiver(this);
        dv dvVar = new dv(context, bu5Var, dyVar, 1);
        this.h = dvVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(this, null);
        this.f = radialProgress2;
        radialProgress2.d = -1;
        radialProgress2.setColors(1711276032, 2130706432, -1, -2500135);
        this.Q = bw3.q(((o) bu5Var).b0).k();
        addView(dvVar, zdf.c(-2.0f, -1));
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
    public final void F(boolean z) {
        b(false);
    }

    @Override
    public final void S(String str) {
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
            this.W = getResources().getDrawable(2131232205);
        }
        TL_iv.pageBlockPhoto pageblockphoto2 = this.R;
        if (pageblockphoto2 != null) {
            TLRPC.Photo d = cy.d(pageblockphoto2.photo_id, this.S);
            if (d != null) {
                this.L = kj4.x(d.sizes, cm.a1(false), false, null, false);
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
        int i = ((o) this.a).b0;
        String s = kj4.s(null, this.L);
        kj4.H(i);
        File L = kj4.L(this.L, null, true, true);
        kj4.H(i);
        File L2 = kj4.L(this.L, null, false, true);
        if (!L.exists() && (L2 == null || !L2.exists())) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean isEmpty = TextUtils.isEmpty(s);
        RadialProgress2 radialProgress2 = this.f;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (z2) {
            bw3.q(i).v(this);
            this.J = -1;
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            bw3.q(i).a(s, null, this);
            float f = 0.0f;
            if (!this.a0 && !kj4.H(i).U(s)) {
                this.J = 0;
            } else {
                this.J = 1;
                Float s2 = py5.z().s(s);
                if (s2 != null) {
                    f = s2.floatValue();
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
    public final void i(long j, long j2) {
        this.f.n(true, Math.min(1.0f, ((float) j) / ((float) j2)));
        if (this.J != 1) {
            b(true);
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        ax axVar = this.c;
        if (axVar != null) {
            arrayList.add(axVar);
        }
        ax axVar2 = this.d;
        if (axVar2 != null) {
            arrayList.add(axVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e.H();
        b(false);
        ax axVar = this.c;
        if (axVar != null) {
            axVar.k(this);
        }
        ax axVar2 = this.d;
        if (axVar2 != null) {
            axVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e.J();
        bw3.q(((o) this.a).b0).v(this);
        ax axVar = this.c;
        if (axVar != null) {
            axVar.h(this);
        }
        ax axVar2 = this.d;
        if (axVar2 != null) {
            axVar2.h(this);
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
            canvas2.drawRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w(), o.t1);
        }
        imageReceiver.g(canvas2);
        if (imageReceiver.U0) {
            this.f.draw(canvas2);
        }
        if (!TextUtils.isEmpty(this.R.url) && !(this.P instanceof ejd)) {
            int measuredWidth = getMeasuredWidth() - cm.M(35.0f);
            int M = (int) (imageReceiver.P0 + cm.M(11.0f));
            this.W.setBounds(measuredWidth, M, cm.M(24.0f) + measuredWidth, cm.M(24.0f) + M);
            this.W.draw(canvas2);
        }
        ax axVar = this.c;
        bu5 bu5Var = this.a;
        int i = 0;
        if (axVar != null) {
            canvas2.save();
            canvas2.translate(this.s, this.w);
            o.s(bu5Var, canvas2, this, 0);
            this.c.d(canvas2, this);
            canvas2.restore();
            i = 1;
        }
        if (this.d != null) {
            canvas2.save();
            canvas2.translate(this.s, this.w + this.x);
            o.s(bu5Var, canvas2, this, i);
            this.d.d(canvas2, this);
            canvas2.restore();
        }
        o.r(canvas2, bu5Var, this.R, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(on6.M0(2131753933, null));
        if (this.c != null) {
            sb.append(", ");
            sb.append(this.c.d.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
    }

    @Override
    public final void onMeasure(int r30, int r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setParentBlock(TL_iv.PageBlock pageBlock) {
        TL_iv.pageBlockChannel pageblockchannel;
        this.T = pageBlock;
        dy dyVar = this.b;
        if (dyVar != null && (pageblockchannel = dyVar.J) != null && (pageBlock instanceof TL_iv.pageBlockCover)) {
            dv dvVar = this.h;
            dvVar.setBlock(pageblockchannel);
            dvVar.setVisibility(0);
        }
    }

    @Override
    public final void n(long j, long j2) {
    }
}
