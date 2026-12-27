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
public class r54 extends ViewGroup implements hrd {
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
    public final u54 R;
    public Long a;
    public boolean b;
    public final boolean c;
    public final vg0 d;
    public final qj9 e;
    public final b29 f;
    public final boolean h;
    public final boolean n;
    public Long r;
    public TLRPC.Document s;
    public x74 w;
    public pn x;
    public boolean y;

    public r54(u54 u54Var, Context context, int i) {
        super(context);
        this.R = u54Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.h = true;
        this.n = false;
        setBackground(ord.L(u54Var.k(), 0, 0));
        qj9 qj9Var = new qj9(i, an.M(24.0f), an.M(24.0f), false, null);
        this.e = qj9Var;
        qj9Var.setBounds(an.M(3.0f), an.M(3.0f), an.M(27.0f), an.M(27.0f));
        qj9Var.N(this);
        qj9Var.F(true);
        qj9Var.start();
        d();
    }

    private void setColor(int i) {
        u54 u54Var = this.R;
        int i2 = u54Var.W;
        if (i2 == 5 || i2 == 7) {
            i = u54Var.T;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        vg0 vg0Var = this.d;
        if (vg0Var != null && !this.c) {
            vg0Var.setColorFilter(porterDuffColorFilter);
            vg0Var.invalidate();
        }
        qj9 qj9Var = this.e;
        if (qj9Var != null) {
            qj9Var.setColorFilter(porterDuffColorFilter);
            invalidate();
        }
    }

    public final void a(Boolean bool) {
        b29 b29Var = this.f;
        if (b29Var == null) {
            return;
        }
        this.I = bool;
        if (bool == null) {
            e(false);
            return;
        }
        e(true);
        if (bool.booleanValue()) {
            b29Var.setImageResource(2131232259);
            return;
        }
        Drawable mutate = getResources().getDrawable(2131232241).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        b29Var.setImageDrawable(mutate);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.yf));
        hashSet.add(Integer.valueOf(ord.Af));
        hashSet.add(Integer.valueOf(ord.Fl));
    }

    public final void b() {
        gn gnVar;
        pn pnVar = this.x;
        if (pnVar != null && (gnVar = pnVar.k) != null) {
            if (gnVar.x() != null) {
                gnVar.x().I(0);
                gnVar.x().stop();
            } else if (gnVar.l() != null) {
                gnVar.l().stop();
            }
        }
    }

    public final void c() {
        oz5 oz5Var;
        TLRPC.PhotoSize y;
        TLRPC.InputStickerSet tL_inputStickerSetShortName;
        pn m;
        vg0 vg0Var = this.d;
        if (vg0Var == null) {
            return;
        }
        if (this.y && this.H) {
            pn pnVar = this.x;
            if (pnVar == null) {
                if (this.s != null || this.r != null) {
                    vg0Var.c();
                    TLRPC.Document document = this.s;
                    int i = mfe.w0;
                    u54 u54Var = this.R;
                    if (document != null) {
                        m = pn.l(i, u54Var.V, document);
                        this.x = m;
                    } else {
                        m = pn.m(i, this.r.longValue(), null, u54Var.V);
                        this.x = m;
                    }
                    m.b(vg0Var);
                    vg0Var.setImageDrawable(this.x);
                }
            } else {
                pnVar.o(vg0Var);
                this.x = null;
            }
            vg0Var.c();
            x74 x74Var = this.w;
            if (x74Var != null) {
                TLRPC.StickerSet stickerSet = x74Var.b;
                if (stickerSet == null || (y = hk4.y(stickerSet.thumbs, 90, false, null, false)) == null) {
                    oz5Var = null;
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
                    TLRPC.FileLocation fileLocation = y.location;
                    oz5Var = oz5.h(fileLocation, y.size, null, null, null, 1, fileLocation.dc_id, inputStickerSet, y.type);
                }
                this.d.o(oz5Var, "24_24", null, null, this.w);
                if (this.w.d != null) {
                    q57.e0(mfe.w0).o0(this.w.d, false);
                    this.w.d = null;
                }
            }
        } else {
            pn pnVar2 = this.x;
            if (pnVar2 != null) {
                pnVar2.o(vg0Var);
                this.x = null;
            }
            vg0Var.c();
        }
        if (this.y && this.H) {
            vg0Var.onAttachedToWindow();
        } else {
            vg0Var.onDetachedFromWindow();
        }
        f();
    }

    public final void d() {
        Drawable background = getBackground();
        u54 u54Var = this.R;
        int k = u54Var.k();
        krd krdVar = u54Var.s;
        ord.G1(background, k, false);
        if (u54Var.S) {
            setColor(gr2.p(ord.u0(ord.Fl, krdVar), (int) (an.V1(0.4f, 0.8f, this.K) * 255.0f)));
            return;
        }
        setColor(gr2.f(this.K, ord.u0(ord.yf, krdVar), ord.u0(ord.Af, krdVar)));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        qj9 qj9Var = this.e;
        if (qj9Var != null && this.H) {
            qj9Var.draw(canvas);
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
        b29 b29Var = this.f;
        b29Var.setScaleX(f3);
        b29Var.setScaleY(this.J);
        b29Var.setAlpha(this.J);
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        b29Var.setVisibility(i);
    }

    public final void f() {
        b29 b29Var = this.f;
        if (b29Var != null && !b29Var.h && (getDrawable() instanceof pn)) {
            if (((pn) getDrawable()).c()) {
                b29Var.setImageReceiver(null);
                b29Var.setColor(this.R.T);
                return;
            }
            gn gnVar = ((pn) getDrawable()).k;
            if (gnVar != null) {
                b29Var.setImageReceiver(gnVar);
                b29Var.invalidate();
            }
        }
    }

    public final void g(boolean z, boolean z2) {
        long j;
        vg0 vg0Var = this.d;
        if ((vg0Var != null && vg0Var.getImageReceiver().W == null && !this.R.S) || this.L == z) {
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
            ofFloat.addUpdateListener(new vu1(this, (byte) 26));
            this.M.addListener(new a8((byte) 28, this, z));
            ValueAnimator valueAnimator2 = this.M;
            if (tu5.d()) {
                j = 0;
            } else {
                j = 350;
            }
            valueAnimator2.setDuration(j);
            this.M.setInterpolator(d93.h);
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
        vg0 vg0Var = this.d;
        if (vg0Var != null) {
            return vg0Var.getImageReceiver().W;
        }
        return null;
    }

    @Override
    public final void invalidate() {
        if (tu5.b(this)) {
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
            x74 x74Var = this.w;
            if (x74Var != null && (stickerSet = x74Var.b) != null && (str = stickerSet.title) != null) {
                contentDescription = str;
            } else {
                TLRPC.Document document = this.s;
                if (document != null) {
                    contentDescription = vh7.W(document, null, null);
                } else {
                    Long l = this.r;
                    if (l != null && (e = pn.e(mfe.w0, l.longValue())) != null) {
                        contentDescription = vh7.W(e, null, null);
                    }
                }
            }
        }
        Boolean bool = this.I;
        if (bool != null && !bool.booleanValue()) {
            String M0 = qo6.M0(2131750754, null);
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
        vg0 vg0Var = this.d;
        if (vg0Var != null) {
            int i5 = (i3 - i) / 2;
            int i6 = (i4 - i2) / 2;
            vg0Var.layout(i5 - (vg0Var.getMeasuredWidth() / 2), i6 - (vg0Var.getMeasuredHeight() / 2), (vg0Var.getMeasuredWidth() / 2) + i5, (vg0Var.getMeasuredHeight() / 2) + i6);
        }
        b29 b29Var = this.f;
        if (b29Var != null) {
            int i7 = i3 - i;
            int i8 = i4 - i2;
            b29Var.layout(i7 - b29Var.getMeasuredWidth(), i8 - b29Var.getMeasuredHeight(), i7, i8);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(an.M(30.0f), an.M(30.0f));
        vg0 vg0Var = this.d;
        if (vg0Var != null) {
            vg0Var.measure(View.MeasureSpec.makeMeasureSpec(an.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(24.0f), 1073741824));
        }
        b29 b29Var = this.f;
        if (b29Var != null) {
            b29Var.measure(View.MeasureSpec.makeMeasureSpec(an.M(12.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(12.0f), 1073741824));
        }
    }

    @Override
    public final boolean performClick() {
        gn gnVar;
        pn pnVar = this.x;
        if (pnVar != null && (gnVar = pnVar.k) != null) {
            if (gnVar.l() != null) {
                gnVar.l().y(0L, true, false);
            }
            gnVar.v0(false);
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
        pn pnVar = this.x;
        vg0 vg0Var = this.d;
        if (pnVar != null) {
            pnVar.o(vg0Var);
            this.x = null;
        }
        vg0Var.c();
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
        pn pnVar = this.x;
        vg0 vg0Var = this.d;
        Long l2 = null;
        if (pnVar != null) {
            pnVar.o(vg0Var);
            this.x = null;
        }
        vg0Var.c();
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

    public void setStickerThumb(x74 x74Var) {
        if (x74Var != null && x74Var.b == null) {
            x74Var = null;
        }
        x74 x74Var2 = this.w;
        if (x74Var2 != null && x74Var != null && x74Var2.b.id == x74Var.b.id) {
            return;
        }
        pn pnVar = this.x;
        vg0 vg0Var = this.d;
        if (pnVar != null && this.s == null && this.r == null) {
            pnVar.o(vg0Var);
            this.x = null;
        }
        vg0Var.c();
        this.w = x74Var;
        c();
    }

    @Override
    public final void updateColors() {
        u54 u54Var = this.R;
        try {
            int u0 = ord.u0(ord.yf, u54Var.s);
            int u02 = ord.u0(ord.Af, u54Var.s);
            int k = u54Var.k();
            if (u0 == this.N && u02 == this.O && k == this.P && this.Q == this.K) {
                return;
            }
            this.N = u0;
            this.O = u02;
            this.P = k;
            this.Q = this.K;
            d();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (tu5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    public r54(u54 u54Var, Context context, int i, boolean z) {
        super(context);
        this.R = u54Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.h = false;
        this.n = z;
        if (z) {
            setBackground(ord.W(u54Var.k(), 8, 8));
        }
        vg0 vg0Var = new vg0(context);
        this.d = vg0Var;
        vg0Var.x = false;
        vg0Var.setImageDrawable(context.getResources().getDrawable(i).mutate());
        d();
        addView(vg0Var);
    }

    public r54(u54 u54Var, Context context, TLRPC.Document document) {
        super(context);
        this.R = u54Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        o54 o54Var = new o54(this, context);
        this.d = o54Var;
        o54Var.x = false;
        this.s = document;
        this.c = true;
        o54Var.setColorFilter(u54Var.getEmojiColorFilter());
        addView(o54Var);
        int i = b29.P;
        b29 b29Var = new b29(1, u54Var.s, context);
        this.f = b29Var;
        b29Var.setAlpha(0.0f);
        b29Var.setScaleX(0.0f);
        b29Var.setScaleY(0.0f);
        f();
        addView(b29Var);
        d();
    }

    public r54(u54 u54Var, Context context, long j) {
        super(context);
        this.R = u54Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        ee0 ee0Var = new ee0((byte) 4, context, this);
        this.d = ee0Var;
        ee0Var.x = false;
        this.r = Long.valueOf(j);
        this.c = true;
        ee0Var.setColorFilter(u54Var.getEmojiColorFilter());
        addView(ee0Var);
        int i = b29.P;
        b29 b29Var = new b29(1, u54Var.s, context);
        this.f = b29Var;
        b29Var.setAlpha(0.0f);
        b29Var.setScaleX(0.0f);
        b29Var.setScaleY(0.0f);
        f();
        addView(b29Var);
        d();
    }
}
