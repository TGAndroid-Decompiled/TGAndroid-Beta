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
public final class bx extends FrameLayout implements gx3, l6c {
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
    public xh7 V;
    public Drawable W;
    public final iv5 a;
    public boolean a0;
    public final dz b;
    public ay c;
    public ay d;
    public final ImageReceiver e;
    public final RadialProgress2 f;
    public final dw h;
    public final byte n;
    public boolean r;
    public int s;
    public int w;
    public int x;
    public int y;

    public bx(Context context, iv5 iv5Var, dz dzVar, int i) {
        super(context);
        this.a = iv5Var;
        this.b = dzVar;
        setWillNotDraw(false);
        this.e = new ImageReceiver(this);
        dw dwVar = new dw(context, iv5Var, dzVar, 1);
        this.h = dwVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(this, null);
        this.f = radialProgress2;
        radialProgress2.d = -1;
        radialProgress2.setColors(1711276032, 2130706432, -1, -2500135);
        this.Q = ix3.q(((o) iv5Var).b0).k();
        addView(dwVar, mgf.c(-2.0f, -1));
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
            TLRPC.Photo d = cz.d(pageblockphoto2.photo_id, this.S);
            if (d != null) {
                this.L = ok4.y(d.sizes, cn.b1(false), false, null, false);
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
        String t = ok4.t(null, this.L);
        ok4.I(i);
        File M = ok4.M(this.L, null, true, true);
        ok4.I(i);
        File M2 = ok4.M(this.L, null, false, true);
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
            ix3.q(i).v(this);
            this.J = -1;
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            ix3.q(i).a(t, null, this);
            float f = 0.0f;
            if (!this.a0 && !ok4.I(i).V(t)) {
                this.J = 0;
            } else {
                this.J = 1;
                Float s = wz5.z().s(t);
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
    public final void g(ArrayList arrayList) {
        ay ayVar = this.c;
        if (ayVar != null) {
            arrayList.add(ayVar);
        }
        ay ayVar2 = this.d;
        if (ayVar2 != null) {
            arrayList.add(ayVar2);
        }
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
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e.H();
        b(false);
        ay ayVar = this.c;
        if (ayVar != null) {
            ayVar.k(this);
        }
        ay ayVar2 = this.d;
        if (ayVar2 != null) {
            ayVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e.J();
        ix3.q(((o) this.a).b0).v(this);
        ay ayVar = this.c;
        if (ayVar != null) {
            ayVar.h(this);
        }
        ay ayVar2 = this.d;
        if (ayVar2 != null) {
            ayVar2.h(this);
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
        if (!TextUtils.isEmpty(this.R.url) && !(this.P instanceof rld)) {
            int measuredWidth = getMeasuredWidth() - cn.M(35.0f);
            int M = (int) (imageReceiver.P0 + cn.M(11.0f));
            this.W.setBounds(measuredWidth, M, cn.M(24.0f) + measuredWidth, cn.M(24.0f) + M);
            this.W.draw(canvas2);
        }
        ay ayVar = this.c;
        iv5 iv5Var = this.a;
        int i = 0;
        if (ayVar != null) {
            canvas2.save();
            canvas2.translate(this.s, this.w);
            o.s(iv5Var, canvas2, this, 0);
            this.c.d(canvas2, this);
            canvas2.restore();
            i = 1;
        }
        if (this.d != null) {
            canvas2.save();
            canvas2.translate(this.s, this.w + this.x);
            o.s(iv5Var, canvas2, this, i);
            this.d.d(canvas2, this);
            canvas2.restore();
        }
        o.r(canvas2, iv5Var, this.R, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(xo6.M0(2131753901, null));
        if (this.c != null) {
            sb.append(", ");
            sb.append(this.c.d.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
    }

    @Override
    public final void onMeasure(int r30, int r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bx.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bx.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setParentBlock(TL_iv.PageBlock pageBlock) {
        TL_iv.pageBlockChannel pageblockchannel;
        this.T = pageBlock;
        dz dzVar = this.b;
        if (dzVar != null && (pageblockchannel = dzVar.J) != null && (pageBlock instanceof TL_iv.pageBlockCover)) {
            dw dwVar = this.h;
            dwVar.setBlock(pageblockchannel);
            dwVar.setVisibility(0);
        }
    }

    @Override
    public final void n(long j, long j2) {
    }
}
