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
public class q44 extends ViewGroup implements c6c {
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
    public final t44 R;
    public Long a;
    public boolean b;
    public final boolean c;
    public final xf0 d;
    public final bi9 e;
    public final r09 f;
    public final boolean h;
    public final boolean n;
    public Long r;
    public TLRPC.Document s;
    public w64 w;
    public rm x;
    public boolean y;

    public q44(t44 t44Var, Context context, int i) {
        super(context);
        this.R = t44Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.h = true;
        this.n = false;
        setBackground(j6c.K(t44Var.k(), 0, 0));
        bi9 bi9Var = new bi9(i, cm.M(24.0f), cm.M(24.0f), false, null);
        this.e = bi9Var;
        bi9Var.setBounds(cm.M(3.0f), cm.M(3.0f), cm.M(27.0f), cm.M(27.0f));
        bi9Var.N(this);
        bi9Var.F(true);
        bi9Var.start();
        d();
    }

    private void setColor(int i) {
        t44 t44Var = this.R;
        int i2 = t44Var.W;
        if (i2 == 5 || i2 == 7) {
            i = t44Var.T;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        xf0 xf0Var = this.d;
        if (xf0Var != null && !this.c) {
            xf0Var.setColorFilter(porterDuffColorFilter);
            xf0Var.invalidate();
        }
        bi9 bi9Var = this.e;
        if (bi9Var != null) {
            bi9Var.setColorFilter(porterDuffColorFilter);
            invalidate();
        }
    }

    public final void a(Boolean bool) {
        r09 r09Var = this.f;
        if (r09Var == null) {
            return;
        }
        this.I = bool;
        if (bool == null) {
            e(false);
            return;
        }
        e(true);
        if (bool.booleanValue()) {
            r09Var.setImageResource(2131232258);
            return;
        }
        Drawable mutate = getResources().getDrawable(2131232240).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        r09Var.setImageDrawable(mutate);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.yf));
        hashSet.add(Integer.valueOf(j6c.Af));
        hashSet.add(Integer.valueOf(j6c.Fl));
    }

    public final void b() {
        im imVar;
        rm rmVar = this.x;
        if (rmVar != null && (imVar = rmVar.k) != null) {
            if (imVar.x() != null) {
                imVar.x().I(0);
                imVar.x().stop();
            } else if (imVar.l() != null) {
                imVar.l().stop();
            }
        }
    }

    public final void c() {
        qy5 qy5Var;
        TLRPC.PhotoSize x;
        TLRPC.InputStickerSet tL_inputStickerSetShortName;
        rm m;
        xf0 xf0Var = this.d;
        if (xf0Var == null) {
            return;
        }
        if (this.y && this.H) {
            rm rmVar = this.x;
            if (rmVar == null) {
                if (this.s != null || this.r != null) {
                    xf0Var.c();
                    TLRPC.Document document = this.s;
                    int i = ztc.w0;
                    t44 t44Var = this.R;
                    if (document != null) {
                        m = rm.l(i, t44Var.V, document);
                        this.x = m;
                    } else {
                        m = rm.m(i, this.r.longValue(), null, t44Var.V);
                        this.x = m;
                    }
                    m.b(xf0Var);
                    xf0Var.setImageDrawable(this.x);
                }
            } else {
                rmVar.o(xf0Var);
                this.x = null;
            }
            xf0Var.c();
            w64 w64Var = this.w;
            if (w64Var != null) {
                TLRPC.StickerSet stickerSet = w64Var.b;
                if (stickerSet == null || (x = kj4.x(stickerSet.thumbs, 90, false, null, false)) == null) {
                    qy5Var = null;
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
                    qy5Var = qy5.h(fileLocation, x.size, null, null, null, 1, fileLocation.dc_id, inputStickerSet, x.type);
                }
                this.d.o(qy5Var, "24_24", null, null, this.w);
                if (this.w.d != null) {
                    l47.d0(ztc.w0).n0(this.w.d, false);
                    this.w.d = null;
                }
            }
        } else {
            rm rmVar2 = this.x;
            if (rmVar2 != null) {
                rmVar2.o(xf0Var);
                this.x = null;
            }
            xf0Var.c();
        }
        if (this.y && this.H) {
            xf0Var.onAttachedToWindow();
        } else {
            xf0Var.onDetachedFromWindow();
        }
        f();
    }

    public final void d() {
        Drawable background = getBackground();
        t44 t44Var = this.R;
        int k = t44Var.k();
        f6c f6cVar = t44Var.s;
        j6c.F1(background, k, false);
        if (t44Var.S) {
            setColor(lq2.o(j6c.u0(j6c.Fl, f6cVar), (int) (cm.U1(0.4f, 0.8f, this.K) * 255.0f)));
            return;
        }
        setColor(lq2.f(this.K, j6c.u0(j6c.yf, f6cVar), j6c.u0(j6c.Af, f6cVar)));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        bi9 bi9Var = this.e;
        if (bi9Var != null && this.H) {
            bi9Var.draw(canvas);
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
        r09 r09Var = this.f;
        r09Var.setScaleX(f3);
        r09Var.setScaleY(this.J);
        r09Var.setAlpha(this.J);
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        r09Var.setVisibility(i);
    }

    public final void f() {
        r09 r09Var = this.f;
        if (r09Var != null && !r09Var.h && (getDrawable() instanceof rm)) {
            if (((rm) getDrawable()).c()) {
                r09Var.setImageReceiver(null);
                r09Var.setColor(this.R.T);
                return;
            }
            im imVar = ((rm) getDrawable()).k;
            if (imVar != null) {
                r09Var.setImageReceiver(imVar);
                r09Var.invalidate();
            }
        }
    }

    public final void g(boolean z, boolean z2) {
        long j;
        xf0 xf0Var = this.d;
        if ((xf0Var != null && xf0Var.getImageReceiver().W == null && !this.R.S) || this.L == z) {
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
            ofFloat.addUpdateListener(new h12(this, (byte) 25));
            this.M.addListener(new a8((byte) 28, this, z));
            ValueAnimator valueAnimator2 = this.M;
            if (vt5.d()) {
                j = 0;
            } else {
                j = 350;
            }
            valueAnimator2.setDuration(j);
            this.M.setInterpolator(i83.h);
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
        xf0 xf0Var = this.d;
        if (xf0Var != null) {
            return xf0Var.getImageReceiver().W;
        }
        return null;
    }

    @Override
    public final void invalidate() {
        if (vt5.b(this)) {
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
            w64 w64Var = this.w;
            if (w64Var != null && (stickerSet = w64Var.b) != null && (str = stickerSet.title) != null) {
                contentDescription = str;
            } else {
                TLRPC.Document document = this.s;
                if (document != null) {
                    contentDescription = ug7.V(document, null, null);
                } else {
                    Long l = this.r;
                    if (l != null && (e = rm.e(ztc.w0, l.longValue())) != null) {
                        contentDescription = ug7.V(e, null, null);
                    }
                }
            }
        }
        Boolean bool = this.I;
        if (bool != null && !bool.booleanValue()) {
            String M0 = on6.M0(2131750790, null);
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
        xf0 xf0Var = this.d;
        if (xf0Var != null) {
            int i5 = (i3 - i) / 2;
            int i6 = (i4 - i2) / 2;
            xf0Var.layout(i5 - (xf0Var.getMeasuredWidth() / 2), i6 - (xf0Var.getMeasuredHeight() / 2), (xf0Var.getMeasuredWidth() / 2) + i5, (xf0Var.getMeasuredHeight() / 2) + i6);
        }
        r09 r09Var = this.f;
        if (r09Var != null) {
            int i7 = i3 - i;
            int i8 = i4 - i2;
            r09Var.layout(i7 - r09Var.getMeasuredWidth(), i8 - r09Var.getMeasuredHeight(), i7, i8);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(cm.M(30.0f), cm.M(30.0f));
        xf0 xf0Var = this.d;
        if (xf0Var != null) {
            xf0Var.measure(View.MeasureSpec.makeMeasureSpec(cm.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(24.0f), 1073741824));
        }
        r09 r09Var = this.f;
        if (r09Var != null) {
            r09Var.measure(View.MeasureSpec.makeMeasureSpec(cm.M(12.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(12.0f), 1073741824));
        }
    }

    @Override
    public final boolean performClick() {
        im imVar;
        rm rmVar = this.x;
        if (rmVar != null && (imVar = rmVar.k) != null) {
            if (imVar.l() != null) {
                imVar.l().y(0L, true, false);
            }
            imVar.v0(false);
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
        rm rmVar = this.x;
        xf0 xf0Var = this.d;
        if (rmVar != null) {
            rmVar.o(xf0Var);
            this.x = null;
        }
        xf0Var.c();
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
        rm rmVar = this.x;
        xf0 xf0Var = this.d;
        Long l2 = null;
        if (rmVar != null) {
            rmVar.o(xf0Var);
            this.x = null;
        }
        xf0Var.c();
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

    public void setStickerThumb(w64 w64Var) {
        if (w64Var != null && w64Var.b == null) {
            w64Var = null;
        }
        w64 w64Var2 = this.w;
        if (w64Var2 != null && w64Var != null && w64Var2.b.id == w64Var.b.id) {
            return;
        }
        rm rmVar = this.x;
        xf0 xf0Var = this.d;
        if (rmVar != null && this.s == null && this.r == null) {
            rmVar.o(xf0Var);
            this.x = null;
        }
        xf0Var.c();
        this.w = w64Var;
        c();
    }

    @Override
    public final void updateColors() {
        t44 t44Var = this.R;
        try {
            int u0 = j6c.u0(j6c.yf, t44Var.s);
            int u02 = j6c.u0(j6c.Af, t44Var.s);
            int k = t44Var.k();
            if (u0 == this.N && u02 == this.O && k == this.P && this.Q == this.K) {
                return;
            }
            this.N = u0;
            this.O = u02;
            this.P = k;
            this.Q = this.K;
            d();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (vt5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    public q44(t44 t44Var, Context context, int i, boolean z) {
        super(context);
        this.R = t44Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.h = false;
        this.n = z;
        if (z) {
            setBackground(j6c.V(t44Var.k(), 8, 8));
        }
        xf0 xf0Var = new xf0(context);
        this.d = xf0Var;
        xf0Var.x = false;
        xf0Var.setImageDrawable(context.getResources().getDrawable(i).mutate());
        d();
        addView(xf0Var);
    }

    public q44(t44 t44Var, Context context, TLRPC.Document document) {
        super(context);
        this.R = t44Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        n44 n44Var = new n44(this, context);
        this.d = n44Var;
        n44Var.x = false;
        this.s = document;
        this.c = true;
        n44Var.setColorFilter(t44Var.getEmojiColorFilter());
        addView(n44Var);
        int i = r09.P;
        r09 r09Var = new r09(1, t44Var.s, context);
        this.f = r09Var;
        r09Var.setAlpha(0.0f);
        r09Var.setScaleX(0.0f);
        r09Var.setScaleY(0.0f);
        f();
        addView(r09Var);
        d();
    }

    public q44(t44 t44Var, Context context, long j) {
        super(context);
        this.R = t44Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        gd0 gd0Var = new gd0((byte) 4, context, this);
        this.d = gd0Var;
        gd0Var.x = false;
        this.r = Long.valueOf(j);
        this.c = true;
        gd0Var.setColorFilter(t44Var.getEmojiColorFilter());
        addView(gd0Var);
        int i = r09.P;
        r09 r09Var = new r09(1, t44Var.s, context);
        this.f = r09Var;
        r09Var.setAlpha(0.0f);
        r09Var.setScaleX(0.0f);
        r09Var.setScaleY(0.0f);
        f();
        addView(r09Var);
        d();
    }
}
