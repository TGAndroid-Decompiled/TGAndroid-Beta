package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public class v14 extends ViewGroup implements zxb {
    public boolean E;
    public Boolean F;
    public float G;
    public float H;
    public boolean I;
    public ValueAnimator J;
    public int K;
    public int L;
    public int M;
    public float N;
    public final y14 O;
    public Long a;
    public boolean b;
    public final boolean c;
    public final mf0 d;
    public final gb9 e;
    public final zt8 f;
    public final boolean h;
    public final boolean n;
    public Long r;
    public TLRPC.Document s;
    public d44 w;
    public qm x;
    public boolean y;

    public v14(y14 y14Var, Context context, int i) {
        super(context);
        this.O = y14Var;
        setFocusable(true);
        this.N = -1.0f;
        this.h = true;
        this.n = false;
        setBackground(gyb.K(y14Var.k(), 0, 0));
        gb9 gb9Var = new gb9(i, bm.M(24.0f), bm.M(24.0f), false, null);
        this.e = gb9Var;
        gb9Var.setBounds(bm.M(3.0f), bm.M(3.0f), bm.M(27.0f), bm.M(27.0f));
        gb9Var.N(this);
        gb9Var.F(true);
        gb9Var.start();
        d();
    }

    private void setColor(int i) {
        y14 y14Var = this.O;
        int i2 = y14Var.T;
        if (i2 == 5 || i2 == 7) {
            i = y14Var.Q;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        mf0 mf0Var = this.d;
        if (mf0Var != null && !this.c) {
            mf0Var.setColorFilter(porterDuffColorFilter);
            mf0Var.invalidate();
        }
        gb9 gb9Var = this.e;
        if (gb9Var != null) {
            gb9Var.setColorFilter(porterDuffColorFilter);
            invalidate();
        }
    }

    public final void a(Boolean bool) {
        zt8 zt8Var = this.f;
        if (zt8Var == null) {
            return;
        }
        this.F = bool;
        if (bool == null) {
            e(false);
            return;
        }
        e(true);
        if (bool.booleanValue()) {
            zt8Var.setImageResource(2131232254);
            return;
        }
        Drawable mutate = getResources().getDrawable(2131232236).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        zt8Var.setImageDrawable(mutate);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.yf));
        hashSet.add(Integer.valueOf(gyb.Af));
        hashSet.add(Integer.valueOf(gyb.Fl));
    }

    public final void b() {
        hm hmVar;
        qm qmVar = this.x;
        if (qmVar != null && (hmVar = qmVar.k) != null) {
            if (hmVar.y() != null) {
                hmVar.y().I(0);
                hmVar.y().stop();
            } else if (hmVar.m() != null) {
                hmVar.m().stop();
            }
        }
    }

    public final void c() {
        vt5 vt5Var;
        TLRPC.PhotoSize x;
        TLRPC.InputStickerSet tL_inputStickerSetShortName;
        qm m;
        mf0 mf0Var = this.d;
        if (mf0Var == null) {
            return;
        }
        if (this.y && this.E) {
            qm qmVar = this.x;
            if (qmVar == null) {
                if (this.s != null || this.r != null) {
                    mf0Var.c();
                    TLRPC.Document document = this.s;
                    int i = ilc.t0;
                    y14 y14Var = this.O;
                    if (document != null) {
                        m = qm.l(i, y14Var.S, document);
                        this.x = m;
                    } else {
                        m = qm.m(i, this.r.longValue(), null, y14Var.S);
                        this.x = m;
                    }
                    m.b(mf0Var);
                    mf0Var.setImageDrawable(this.x);
                }
            } else {
                qmVar.o(mf0Var);
                this.x = null;
            }
            mf0Var.c();
            d44 d44Var = this.w;
            if (d44Var != null) {
                TLRPC.StickerSet stickerSet = d44Var.b;
                if (stickerSet == null || (x = xf4.x(stickerSet.thumbs, 90, false, null, false)) == null) {
                    vt5Var = null;
                } else {
                    if (stickerSet.access_hash != 0) {
                        tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetID();
                        tL_inputStickerSetShortName.id = stickerSet.id;
                        tL_inputStickerSetShortName.access_hash = stickerSet.access_hash;
                    } else {
                        tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                        tL_inputStickerSetShortName.short_name = stickerSet.short_name;
                    }
                    TLRPC.InputStickerSet inputStickerSet = tL_inputStickerSetShortName;
                    TLRPC.FileLocation fileLocation = x.location;
                    vt5Var = vt5.h(fileLocation, x.size, null, null, null, 1, fileLocation.dc_id, inputStickerSet, x.type);
                }
                this.d.o(vt5Var, "24_24", null, null, this.w);
                if (this.w.d != null) {
                    sy6.d0(ilc.t0).n0(this.w.d, false);
                    this.w.d = null;
                }
            }
        } else {
            qm qmVar2 = this.x;
            if (qmVar2 != null) {
                qmVar2.o(mf0Var);
                this.x = null;
            }
            mf0Var.c();
        }
        if (this.y && this.E) {
            mf0Var.onAttachedToWindow();
        } else {
            mf0Var.onDetachedFromWindow();
        }
        f();
    }

    public final void d() {
        Drawable background = getBackground();
        y14 y14Var = this.O;
        int k = y14Var.k();
        cyb cybVar = y14Var.s;
        gyb.F1(background, k, false);
        if (y14Var.P) {
            setColor(hp2.o(gyb.u0(gyb.Fl, cybVar), (int) (bm.U1(0.4f, 0.8f, this.H) * 255.0f)));
            return;
        }
        setColor(hp2.f(this.H, gyb.u0(gyb.yf, cybVar), gyb.u0(gyb.Af, cybVar)));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        gb9 gb9Var = this.e;
        if (gb9Var != null && this.E) {
            gb9Var.draw(canvas);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (!this.E) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(boolean z) {
        float f;
        int i;
        float f2 = this.G;
        float f3 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (Math.abs(f2 - f) < 0.01f) {
            return;
        }
        if (z) {
            f3 = 1.0f;
        }
        this.G = f3;
        zt8 zt8Var = this.f;
        zt8Var.setScaleX(f3);
        zt8Var.setScaleY(this.G);
        zt8Var.setAlpha(this.G);
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        zt8Var.setVisibility(i);
    }

    public final void f() {
        zt8 zt8Var = this.f;
        if (zt8Var != null && !zt8Var.h && (getDrawable() instanceof qm)) {
            if (((qm) getDrawable()).c()) {
                zt8Var.setImageReceiver(null);
                zt8Var.setColor(this.O.Q);
                return;
            }
            hm hmVar = ((qm) getDrawable()).k;
            if (hmVar != null) {
                zt8Var.setImageReceiver(hmVar);
                zt8Var.invalidate();
            }
        }
    }

    public final void g(boolean z, boolean z2) {
        long j;
        mf0 mf0Var = this.d;
        if ((mf0Var != null && mf0Var.getImageReceiver().T == null && !this.O.P) || this.I == z) {
            return;
        }
        this.I = z;
        ValueAnimator valueAnimator = this.J;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.J = null;
        }
        if (!z) {
            b();
        }
        float f = 0.0f;
        if (z2) {
            float f2 = this.H;
            if (z) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.J = ofFloat;
            ofFloat.addUpdateListener(new h02(this, (byte) 24));
            this.J.addListener(new a8((byte) 29, this, z));
            ValueAnimator valueAnimator2 = this.J;
            if (dp5.d()) {
                j = 0;
            } else {
                j = 350;
            }
            valueAnimator2.setDuration(j);
            this.J.setInterpolator(f73.h);
            this.J.start();
            return;
        }
        if (z) {
            f = 1.0f;
        }
        this.H = f;
        d();
    }

    public Drawable getDrawable() {
        mf0 mf0Var = this.d;
        if (mf0Var != null) {
            return mf0Var.getImageReceiver().T;
        }
        return null;
    }

    @Override
    public final void invalidate() {
        if (dp5.b(this)) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.y = true;
        c();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        c();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (!this.E) {
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        TLRPC.Document e;
        TLRPC.StickerSet stickerSet;
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String contentDescription = accessibilityNodeInfo.getContentDescription();
        if (contentDescription == null) {
            d44 d44Var = this.w;
            if (d44Var != null && (stickerSet = d44Var.b) != null && (str = stickerSet.title) != null) {
                contentDescription = str;
            } else {
                TLRPC.Document document = this.s;
                if (document != null) {
                    contentDescription = db7.V(document, null, null);
                } else {
                    Long l = this.r;
                    if (l != null && (e = qm.e(ilc.t0, l.longValue())) != null) {
                        contentDescription = db7.V(e, null, null);
                    }
                }
            }
        }
        Boolean bool = this.F;
        if (bool != null && !bool.booleanValue()) {
            String M0 = ki6.M0(2131750790, null);
            if (contentDescription == null) {
                contentDescription = M0;
            } else {
                contentDescription = ((Object) contentDescription) + ", " + M0;
            }
        }
        if (contentDescription != null) {
            accessibilityNodeInfo.setContentDescription(contentDescription);
        }
        accessibilityNodeInfo.setSelected(this.I);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        mf0 mf0Var = this.d;
        if (mf0Var != null) {
            int i5 = (i3 - i) / 2;
            int i6 = (i4 - i2) / 2;
            mf0Var.layout(i5 - (mf0Var.getMeasuredWidth() / 2), i6 - (mf0Var.getMeasuredHeight() / 2), (mf0Var.getMeasuredWidth() / 2) + i5, (mf0Var.getMeasuredHeight() / 2) + i6);
        }
        zt8 zt8Var = this.f;
        if (zt8Var != null) {
            int i7 = i3 - i;
            int i8 = i4 - i2;
            zt8Var.layout(i7 - zt8Var.getMeasuredWidth(), i8 - zt8Var.getMeasuredHeight(), i7, i8);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(bm.M(30.0f), bm.M(30.0f));
        mf0 mf0Var = this.d;
        if (mf0Var != null) {
            mf0Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), 1073741824));
        }
        zt8 zt8Var = this.f;
        if (zt8Var != null) {
            zt8Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(12.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(12.0f), 1073741824));
        }
    }

    @Override
    public final boolean performClick() {
        hm hmVar;
        qm qmVar = this.x;
        if (qmVar != null && (hmVar = qmVar.k) != null) {
            if (hmVar.m() != null) {
                hmVar.m().y(0L, true, false);
            }
            hmVar.w0(false);
        }
        return super.performClick();
    }

    public void setAnimatedEmojiDocument(TLRPC.Document document) {
        long j;
        TLRPC.Document document2 = this.s;
        if ((document2 != null || this.r != null) && document != null) {
            Long l = this.r;
            if (l != null) {
                j = l.longValue();
            } else {
                j = document2.id;
            }
            if (j == document.id) {
                return;
            }
        }
        qm qmVar = this.x;
        mf0 mf0Var = this.d;
        if (qmVar != null) {
            qmVar.o(mf0Var);
            this.x = null;
        }
        mf0Var.c();
        this.s = document;
        this.r = null;
        c();
    }

    public void setAnimatedEmojiDocumentId(long j) {
        long j2;
        TLRPC.Document document = this.s;
        if ((document != null || this.r != null) && j != 0) {
            Long l = this.r;
            if (l != null) {
                j2 = l.longValue();
            } else {
                j2 = document.id;
            }
            if (j2 == j) {
                return;
            }
        }
        qm qmVar = this.x;
        mf0 mf0Var = this.d;
        Long l2 = null;
        if (qmVar != null) {
            qmVar.o(mf0Var);
            this.x = null;
        }
        mf0Var.c();
        this.s = null;
        if (j != 0) {
            l2 = Long.valueOf(j);
        }
        this.r = l2;
        c();
    }

    public void setDrawable(Drawable drawable) {
        setAnimatedEmojiDocument(null);
        setStickerThumb(null);
        this.d.setImageDrawable(drawable);
    }

    public void setStickerThumb(d44 d44Var) {
        if (d44Var != null && d44Var.b == null) {
            d44Var = null;
        }
        d44 d44Var2 = this.w;
        if (d44Var2 != null && d44Var != null && d44Var2.b.id == d44Var.b.id) {
            return;
        }
        qm qmVar = this.x;
        mf0 mf0Var = this.d;
        if (qmVar != null && this.s == null && this.r == null) {
            qmVar.o(mf0Var);
            this.x = null;
        }
        mf0Var.c();
        this.w = d44Var;
        c();
    }

    @Override
    public final void updateColors() {
        y14 y14Var = this.O;
        try {
            int u0 = gyb.u0(gyb.yf, y14Var.s);
            int u02 = gyb.u0(gyb.Af, y14Var.s);
            int k = y14Var.k();
            if (u0 == this.K && u02 == this.L && k == this.M && this.N == this.H) {
                return;
            }
            this.K = u0;
            this.L = u02;
            this.M = k;
            this.N = this.H;
            d();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (dp5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    public v14(y14 y14Var, Context context, int i, boolean z) {
        super(context);
        this.O = y14Var;
        setFocusable(true);
        this.N = -1.0f;
        this.h = false;
        this.n = z;
        if (z) {
            setBackground(gyb.V(y14Var.k(), 8, 8));
        }
        mf0 mf0Var = new mf0(context);
        this.d = mf0Var;
        mf0Var.x = false;
        mf0Var.setImageDrawable(context.getResources().getDrawable(i).mutate());
        d();
        addView(mf0Var);
    }

    public v14(y14 y14Var, Context context, TLRPC.Document document) {
        super(context);
        this.O = y14Var;
        setFocusable(true);
        this.N = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        s14 s14Var = new s14(this, context);
        this.d = s14Var;
        s14Var.x = false;
        this.s = document;
        this.c = true;
        s14Var.setColorFilter(y14Var.getEmojiColorFilter());
        addView(s14Var);
        int i = zt8.M;
        zt8 zt8Var = new zt8(1, y14Var.s, context);
        this.f = zt8Var;
        zt8Var.setAlpha(0.0f);
        zt8Var.setScaleX(0.0f);
        zt8Var.setScaleY(0.0f);
        f();
        addView(zt8Var);
        d();
    }

    public v14(y14 y14Var, Context context, long j) {
        super(context);
        this.O = y14Var;
        setFocusable(true);
        this.N = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        vc0 vc0Var = new vc0((byte) 4, context, this);
        this.d = vc0Var;
        vc0Var.x = false;
        this.r = Long.valueOf(j);
        this.c = true;
        vc0Var.setColorFilter(y14Var.getEmojiColorFilter());
        addView(vc0Var);
        int i = zt8.M;
        zt8 zt8Var = new zt8(1, y14Var.s, context);
        this.f = zt8Var;
        zt8Var.setAlpha(0.0f);
        zt8Var.setScaleX(0.0f);
        zt8Var.setScaleY(0.0f);
        f();
        addView(zt8Var);
        d();
    }
}
