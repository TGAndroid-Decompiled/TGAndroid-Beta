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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class o24 extends ViewGroup implements rle {
    public boolean H;
    public Boolean I;
    public float J;
    public float K;
    public boolean L;
    public ValueAnimator M;
    public int N;
    public int O;
    public int P;
    public float Q;
    public final r24 R;
    public Long a;
    public boolean b;
    public final boolean c;
    public final cg0 d;
    public final ic9 e;
    public final iv8 f;
    public final boolean h;
    public final boolean n;
    public Long r;
    public TLRPC.Document s;
    public j44 w;
    public cn x;
    public boolean y;

    public o24(r24 r24Var, Context context, int i) {
        super(context);
        this.R = r24Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.h = true;
        this.n = false;
        setBackground(yle.L(r24Var.k(), 0, 0));
        ic9 ic9Var = new ic9(i, nm.M(24.0f), nm.M(24.0f), false, null);
        this.e = ic9Var;
        ic9Var.setBounds(nm.M(3.0f), nm.M(3.0f), nm.M(27.0f), nm.M(27.0f));
        ic9Var.N(this);
        ic9Var.F(true);
        ic9Var.start();
        d();
    }

    private void setColor(int i) {
        r24 r24Var = this.R;
        int i2 = r24Var.W;
        if (i2 == 5 || i2 == 7) {
            i = r24Var.T;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        cg0 cg0Var = this.d;
        if (cg0Var != null && !this.c) {
            cg0Var.setColorFilter(porterDuffColorFilter);
            cg0Var.invalidate();
        }
        ic9 ic9Var = this.e;
        if (ic9Var != null) {
            ic9Var.setColorFilter(porterDuffColorFilter);
            invalidate();
        }
    }

    public final void a(Boolean bool) {
        iv8 iv8Var = this.f;
        if (iv8Var == null) {
            return;
        }
        this.I = bool;
        if (bool == null) {
            e(false);
            return;
        }
        e(true);
        if (bool.booleanValue()) {
            iv8Var.setImageResource(2131232259);
            return;
        }
        Drawable mutate = getResources().getDrawable(2131232241).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        iv8Var.setImageDrawable(mutate);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.yf));
        hashSet.add(Integer.valueOf(yle.Af));
        hashSet.add(Integer.valueOf(yle.Fl));
    }

    public final void b() {
        tm tmVar;
        cn cnVar = this.x;
        if (cnVar != null && (tmVar = cnVar.k) != null) {
            if (tmVar.x() != null) {
                tmVar.x().I(0);
                tmVar.x().stop();
            } else if (tmVar.l() != null) {
                tmVar.l().stop();
            }
        }
    }

    public final void c() {
        au5 au5Var;
        TLRPC.PhotoSize y;
        oac oacVar;
        cn m;
        cg0 cg0Var = this.d;
        if (cg0Var == null) {
            return;
        }
        if (this.y && this.H) {
            cn cnVar = this.x;
            if (cnVar == null) {
                if (this.s != null || this.r != null) {
                    cg0Var.c();
                    TLRPC.Document document = this.s;
                    int i = t9f.w0;
                    r24 r24Var = this.R;
                    if (document != null) {
                        m = cn.l(i, r24Var.V, document);
                        this.x = m;
                    } else {
                        m = cn.m(i, this.r.longValue(), null, r24Var.V);
                        this.x = m;
                    }
                    m.b(cg0Var);
                    cg0Var.setImageDrawable(this.x);
                }
            } else {
                cnVar.o(cg0Var);
                this.x = null;
            }
            cg0Var.c();
            j44 j44Var = this.w;
            if (j44Var != null) {
                TLRPC.StickerSet stickerSet = j44Var.b;
                if (stickerSet == null || (y = pg4.y(stickerSet.thumbs, 90, false, null, false)) == null) {
                    au5Var = null;
                } else {
                    if (stickerSet.access_hash != 0) {
                        ?? tLObject = new TLObject();
                        tLObject.id = stickerSet.id;
                        tLObject.access_hash = stickerSet.access_hash;
                        oacVar = tLObject;
                    } else {
                        ?? tLObject2 = new TLObject();
                        tLObject2.short_name = stickerSet.short_name;
                        oacVar = tLObject2;
                    }
                    oac oacVar2 = oacVar;
                    TLRPC.FileLocation fileLocation = y.location;
                    au5Var = au5.h(fileLocation, y.size, null, null, null, 1, fileLocation.dc_id, oacVar2, y.type);
                }
                this.d.o(au5Var, "24_24", null, null, this.w);
                if (this.w.d != null) {
                    zz6.e0(t9f.w0).o0(this.w.d, false);
                    this.w.d = null;
                }
            }
        } else {
            cn cnVar2 = this.x;
            if (cnVar2 != null) {
                cnVar2.o(cg0Var);
                this.x = null;
            }
            cg0Var.c();
        }
        if (this.y && this.H) {
            cg0Var.onAttachedToWindow();
        } else {
            cg0Var.onDetachedFromWindow();
        }
        f();
    }

    public final void d() {
        Drawable background = getBackground();
        r24 r24Var = this.R;
        int k = r24Var.k();
        ule uleVar = r24Var.s;
        yle.G1(background, k, false);
        if (r24Var.S) {
            setColor(so2.p(yle.u0(yle.Fl, uleVar), (int) (nm.V1(0.4f, 0.8f, this.K) * 255.0f)));
            return;
        }
        setColor(so2.f(this.K, yle.u0(yle.yf, uleVar), yle.u0(yle.Af, uleVar)));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        ic9 ic9Var = this.e;
        if (ic9Var != null && this.H) {
            ic9Var.draw(canvas);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (!this.H) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(boolean z) {
        float f;
        int i;
        float f2 = this.J;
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
        this.J = f3;
        iv8 iv8Var = this.f;
        iv8Var.setScaleX(f3);
        iv8Var.setScaleY(this.J);
        iv8Var.setAlpha(this.J);
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        iv8Var.setVisibility(i);
    }

    public final void f() {
        iv8 iv8Var = this.f;
        if (iv8Var != null && !iv8Var.h && (getDrawable() instanceof cn)) {
            if (((cn) getDrawable()).c()) {
                iv8Var.setImageReceiver(null);
                iv8Var.setColor(this.R.T);
                return;
            }
            tm tmVar = ((cn) getDrawable()).k;
            if (tmVar != null) {
                iv8Var.setImageReceiver(tmVar);
                iv8Var.invalidate();
            }
        }
    }

    public final void g(boolean z, boolean z2) {
        long j;
        cg0 cg0Var = this.d;
        if ((cg0Var != null && cg0Var.getImageReceiver().W == null && !this.R.S) || this.L == z) {
            return;
        }
        this.L = z;
        ValueAnimator valueAnimator = this.M;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.M = null;
        }
        if (!z) {
            b();
        }
        float f = 0.0f;
        if (z2) {
            float f2 = this.K;
            if (z) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.M = ofFloat;
            ofFloat.addUpdateListener(new jt1(this, (byte) 26));
            this.M.addListener(new y7(this, z, (byte) 28));
            ValueAnimator valueAnimator2 = this.M;
            if (gp5.d()) {
                j = 0;
            } else {
                j = 350;
            }
            valueAnimator2.setDuration(j);
            this.M.setInterpolator(i63.h);
            this.M.start();
            return;
        }
        if (z) {
            f = 1.0f;
        }
        this.K = f;
        d();
    }

    public Drawable getDrawable() {
        cg0 cg0Var = this.d;
        if (cg0Var != null) {
            return cg0Var.getImageReceiver().W;
        }
        return null;
    }

    @Override
    public final void invalidate() {
        if (gp5.b(this)) {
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
        if (!this.H) {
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
            j44 j44Var = this.w;
            if (j44Var != null && (stickerSet = j44Var.b) != null && (str = stickerSet.title) != null) {
                contentDescription = str;
            } else {
                TLRPC.Document document = this.s;
                if (document != null) {
                    contentDescription = dc7.W(document, null, null);
                } else {
                    Long l = this.r;
                    if (l != null && (e = cn.e(t9f.w0, l.longValue())) != null) {
                        contentDescription = dc7.W(e, null, null);
                    }
                }
            }
        }
        Boolean bool = this.I;
        if (bool != null && !bool.booleanValue()) {
            String M0 = fj6.M0(2131750754, null);
            if (contentDescription == null) {
                contentDescription = M0;
            } else {
                contentDescription = ((Object) contentDescription) + ", " + M0;
            }
        }
        if (contentDescription != null) {
            accessibilityNodeInfo.setContentDescription(contentDescription);
        }
        accessibilityNodeInfo.setSelected(this.L);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        cg0 cg0Var = this.d;
        if (cg0Var != null) {
            int i5 = (i3 - i) / 2;
            int i6 = (i4 - i2) / 2;
            cg0Var.layout(i5 - (cg0Var.getMeasuredWidth() / 2), i6 - (cg0Var.getMeasuredHeight() / 2), (cg0Var.getMeasuredWidth() / 2) + i5, (cg0Var.getMeasuredHeight() / 2) + i6);
        }
        iv8 iv8Var = this.f;
        if (iv8Var != null) {
            int i7 = i3 - i;
            int i8 = i4 - i2;
            iv8Var.layout(i7 - iv8Var.getMeasuredWidth(), i8 - iv8Var.getMeasuredHeight(), i7, i8);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(nm.M(30.0f), nm.M(30.0f));
        cg0 cg0Var = this.d;
        if (cg0Var != null) {
            cg0Var.measure(View.MeasureSpec.makeMeasureSpec(nm.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(24.0f), 1073741824));
        }
        iv8 iv8Var = this.f;
        if (iv8Var != null) {
            iv8Var.measure(View.MeasureSpec.makeMeasureSpec(nm.M(12.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(12.0f), 1073741824));
        }
    }

    @Override
    public final boolean performClick() {
        tm tmVar;
        cn cnVar = this.x;
        if (cnVar != null && (tmVar = cnVar.k) != null) {
            if (tmVar.l() != null) {
                tmVar.l().y(0L, true, false);
            }
            tmVar.u0(false);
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
        cn cnVar = this.x;
        cg0 cg0Var = this.d;
        if (cnVar != null) {
            cnVar.o(cg0Var);
            this.x = null;
        }
        cg0Var.c();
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
        cn cnVar = this.x;
        cg0 cg0Var = this.d;
        Long l2 = null;
        if (cnVar != null) {
            cnVar.o(cg0Var);
            this.x = null;
        }
        cg0Var.c();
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

    public void setStickerThumb(j44 j44Var) {
        if (j44Var != null && j44Var.b == null) {
            j44Var = null;
        }
        j44 j44Var2 = this.w;
        if (j44Var2 != null && j44Var != null && j44Var2.b.id == j44Var.b.id) {
            return;
        }
        cn cnVar = this.x;
        cg0 cg0Var = this.d;
        if (cnVar != null && this.s == null && this.r == null) {
            cnVar.o(cg0Var);
            this.x = null;
        }
        cg0Var.c();
        this.w = j44Var;
        c();
    }

    @Override
    public final void updateColors() {
        r24 r24Var = this.R;
        try {
            int u0 = yle.u0(yle.yf, r24Var.s);
            int u02 = yle.u0(yle.Af, r24Var.s);
            int k = r24Var.k();
            if (u0 == this.N && u02 == this.O && k == this.P && this.Q == this.K) {
                return;
            }
            this.N = u0;
            this.O = u02;
            this.P = k;
            this.Q = this.K;
            d();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (gp5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    public o24(r24 r24Var, Context context, int i, boolean z) {
        super(context);
        this.R = r24Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.h = false;
        this.n = z;
        if (z) {
            setBackground(yle.W(r24Var.k(), 8, 8));
        }
        cg0 cg0Var = new cg0(context);
        this.d = cg0Var;
        cg0Var.x = false;
        cg0Var.setImageDrawable(context.getResources().getDrawable(i).mutate());
        d();
        addView(cg0Var);
    }

    public o24(r24 r24Var, Context context, TLRPC.Document document) {
        super(context);
        this.R = r24Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        l24 l24Var = new l24(this, context);
        this.d = l24Var;
        l24Var.x = false;
        this.s = document;
        this.c = true;
        l24Var.setColorFilter(r24Var.getEmojiColorFilter());
        addView(l24Var);
        int i = iv8.P;
        iv8 iv8Var = new iv8(1, r24Var.s, context);
        this.f = iv8Var;
        iv8Var.setAlpha(0.0f);
        iv8Var.setScaleX(0.0f);
        iv8Var.setScaleY(0.0f);
        f();
        addView(iv8Var);
        d();
    }

    public o24(r24 r24Var, Context context, long j) {
        super(context);
        this.R = r24Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        od0 od0Var = new od0((byte) 4, context, this);
        this.d = od0Var;
        od0Var.x = false;
        this.r = Long.valueOf(j);
        this.c = true;
        od0Var.setColorFilter(r24Var.getEmojiColorFilter());
        addView(od0Var);
        int i = iv8.P;
        iv8 iv8Var = new iv8(1, r24Var.s, context);
        this.f = iv8Var;
        iv8Var.setAlpha(0.0f);
        iv8Var.setScaleX(0.0f);
        iv8Var.setScaleY(0.0f);
        f();
        addView(iv8Var);
        d();
    }
}
