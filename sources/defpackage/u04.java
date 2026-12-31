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
public class u04 extends ViewGroup implements tue {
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
    public final x04 R;
    public Long a;
    public boolean b;
    public final boolean c;
    public final wf0 d;
    public final a79 e;
    public final lq8 f;
    public final boolean h;
    public final boolean n;
    public Long r;
    public TLRPC.Document s;
    public o24 w;
    public en x;
    public boolean y;

    public u04(x04 x04Var, Context context, int i) {
        super(context);
        this.R = x04Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.h = true;
        this.n = false;
        setBackground(ave.L(x04Var.k(), 0, 0));
        a79 a79Var = new a79(i, pm.M(24.0f), pm.M(24.0f), false, null);
        this.e = a79Var;
        a79Var.setBounds(pm.M(3.0f), pm.M(3.0f), pm.M(27.0f), pm.M(27.0f));
        a79Var.N(this);
        a79Var.F(true);
        a79Var.start();
        d();
    }

    private void setColor(int i) {
        x04 x04Var = this.R;
        int i2 = x04Var.W;
        if (i2 == 5 || i2 == 7) {
            i = x04Var.T;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        wf0 wf0Var = this.d;
        if (wf0Var != null && !this.c) {
            wf0Var.setColorFilter(porterDuffColorFilter);
            wf0Var.invalidate();
        }
        a79 a79Var = this.e;
        if (a79Var != null) {
            a79Var.setColorFilter(porterDuffColorFilter);
            invalidate();
        }
    }

    public final void a(Boolean bool) {
        lq8 lq8Var = this.f;
        if (lq8Var == null) {
            return;
        }
        this.I = bool;
        if (bool == null) {
            e(false);
            return;
        }
        e(true);
        if (bool.booleanValue()) {
            lq8Var.setImageResource(2131232259);
            return;
        }
        Drawable mutate = getResources().getDrawable(2131232241).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        lq8Var.setImageDrawable(mutate);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.yf));
        hashSet.add(Integer.valueOf(ave.Af));
        hashSet.add(Integer.valueOf(ave.Fl));
    }

    public final void b() {
        vm vmVar;
        en enVar = this.x;
        if (enVar != null && (vmVar = enVar.k) != null) {
            if (vmVar.x() != null) {
                vmVar.x().I(0);
                vmVar.x().stop();
            } else if (vmVar.l() != null) {
                vmVar.l().stop();
            }
        }
    }

    public final void c() {
        tq5 tq5Var;
        TLRPC.PhotoSize y;
        q6c q6cVar;
        en m;
        wf0 wf0Var = this.d;
        if (wf0Var == null) {
            return;
        }
        if (this.y && this.H) {
            en enVar = this.x;
            if (enVar == null) {
                if (this.s != null || this.r != null) {
                    wf0Var.c();
                    TLRPC.Document document = this.s;
                    int i = zhf.w0;
                    x04 x04Var = this.R;
                    if (document != null) {
                        m = en.l(i, x04Var.V, document);
                        this.x = m;
                    } else {
                        m = en.m(i, this.r.longValue(), null, x04Var.V);
                        this.x = m;
                    }
                    m.b(wf0Var);
                    wf0Var.setImageDrawable(this.x);
                }
            } else {
                enVar.o(wf0Var);
                this.x = null;
            }
            wf0Var.c();
            o24 o24Var = this.w;
            if (o24Var != null) {
                rzc rzcVar = o24Var.b;
                if (rzcVar == null || (y = le4.y(rzcVar.thumbs, 90, false, null, false)) == null) {
                    tq5Var = null;
                } else {
                    if (rzcVar.access_hash != 0) {
                        ?? tLObject = new TLObject();
                        tLObject.id = rzcVar.id;
                        tLObject.access_hash = rzcVar.access_hash;
                        q6cVar = tLObject;
                    } else {
                        ?? tLObject2 = new TLObject();
                        tLObject2.short_name = rzcVar.short_name;
                        q6cVar = tLObject2;
                    }
                    q6c q6cVar2 = q6cVar;
                    TLRPC.FileLocation fileLocation = y.location;
                    tq5Var = tq5.i(fileLocation, y.size, null, null, null, 1, fileLocation.dc_id, q6cVar2, y.type);
                }
                this.d.o(tq5Var, "24_24", null, null, this.w);
                if (this.w.d != null) {
                    cw6.e0(zhf.w0).o0(this.w.d, false);
                    this.w.d = null;
                }
            }
        } else {
            en enVar2 = this.x;
            if (enVar2 != null) {
                enVar2.o(wf0Var);
                this.x = null;
            }
            wf0Var.c();
        }
        if (this.y && this.H) {
            wf0Var.onAttachedToWindow();
        } else {
            wf0Var.onDetachedFromWindow();
        }
        f();
    }

    public final void d() {
        Drawable background = getBackground();
        x04 x04Var = this.R;
        int k = x04Var.k();
        wue wueVar = x04Var.s;
        ave.G1(background, k, false);
        if (x04Var.S) {
            setColor(en2.p(ave.u0(ave.Fl, wueVar), (int) (pm.V1(0.4f, 0.8f, this.K) * 255.0f)));
            return;
        }
        setColor(en2.f(this.K, ave.u0(ave.yf, wueVar), ave.u0(ave.Af, wueVar)));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        a79 a79Var = this.e;
        if (a79Var != null && this.H) {
            a79Var.draw(canvas);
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
        lq8 lq8Var = this.f;
        lq8Var.setScaleX(f3);
        lq8Var.setScaleY(this.J);
        lq8Var.setAlpha(this.J);
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        lq8Var.setVisibility(i);
    }

    public final void f() {
        lq8 lq8Var = this.f;
        if (lq8Var != null && !lq8Var.h && (getDrawable() instanceof en)) {
            if (((en) getDrawable()).c()) {
                lq8Var.setImageReceiver(null);
                lq8Var.setColor(this.R.T);
                return;
            }
            vm vmVar = ((en) getDrawable()).k;
            if (vmVar != null) {
                lq8Var.setImageReceiver(vmVar);
                lq8Var.invalidate();
            }
        }
    }

    public final void g(boolean z, boolean z2) {
        long j;
        wf0 wf0Var = this.d;
        if ((wf0Var != null && wf0Var.getImageReceiver().W == null && !this.R.S) || this.L == z) {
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
            ofFloat.addUpdateListener(new ls1(this, (byte) 26));
            this.M.addListener(new a8(this, z, (byte) 28));
            ValueAnimator valueAnimator2 = this.M;
            if (cm5.d()) {
                j = 0;
            } else {
                j = 350;
            }
            valueAnimator2.setDuration(j);
            this.M.setInterpolator(t43.h);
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
        wf0 wf0Var = this.d;
        if (wf0Var != null) {
            return wf0Var.getImageReceiver().W;
        }
        return null;
    }

    @Override
    public final void invalidate() {
        if (cm5.b(this)) {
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
        rzc rzcVar;
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String contentDescription = accessibilityNodeInfo.getContentDescription();
        if (contentDescription == null) {
            o24 o24Var = this.w;
            if (o24Var != null && (rzcVar = o24Var.b) != null && (str = rzcVar.title) != null) {
                contentDescription = str;
            } else {
                TLRPC.Document document = this.s;
                if (document != null) {
                    contentDescription = z77.W(document, null, null);
                } else {
                    Long l = this.r;
                    if (l != null && (e = en.e(zhf.w0, l.longValue())) != null) {
                        contentDescription = z77.W(e, null, null);
                    }
                }
            }
        }
        Boolean bool = this.I;
        if (bool != null && !bool.booleanValue()) {
            String M0 = rf6.M0(2131750754, null);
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
        wf0 wf0Var = this.d;
        if (wf0Var != null) {
            int i5 = (i3 - i) / 2;
            int i6 = (i4 - i2) / 2;
            wf0Var.layout(i5 - (wf0Var.getMeasuredWidth() / 2), i6 - (wf0Var.getMeasuredHeight() / 2), (wf0Var.getMeasuredWidth() / 2) + i5, (wf0Var.getMeasuredHeight() / 2) + i6);
        }
        lq8 lq8Var = this.f;
        if (lq8Var != null) {
            int i7 = i3 - i;
            int i8 = i4 - i2;
            lq8Var.layout(i7 - lq8Var.getMeasuredWidth(), i8 - lq8Var.getMeasuredHeight(), i7, i8);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(pm.M(30.0f), pm.M(30.0f));
        wf0 wf0Var = this.d;
        if (wf0Var != null) {
            wf0Var.measure(View.MeasureSpec.makeMeasureSpec(pm.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(24.0f), 1073741824));
        }
        lq8 lq8Var = this.f;
        if (lq8Var != null) {
            lq8Var.measure(View.MeasureSpec.makeMeasureSpec(pm.M(12.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(12.0f), 1073741824));
        }
    }

    @Override
    public final boolean performClick() {
        vm vmVar;
        en enVar = this.x;
        if (enVar != null && (vmVar = enVar.k) != null) {
            if (vmVar.l() != null) {
                vmVar.l().y(0L, true, false);
            }
            vmVar.u0(false);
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
        en enVar = this.x;
        wf0 wf0Var = this.d;
        if (enVar != null) {
            enVar.o(wf0Var);
            this.x = null;
        }
        wf0Var.c();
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
        en enVar = this.x;
        wf0 wf0Var = this.d;
        Long l2 = null;
        if (enVar != null) {
            enVar.o(wf0Var);
            this.x = null;
        }
        wf0Var.c();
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

    public void setStickerThumb(o24 o24Var) {
        if (o24Var != null && o24Var.b == null) {
            o24Var = null;
        }
        o24 o24Var2 = this.w;
        if (o24Var2 != null && o24Var != null && o24Var2.b.id == o24Var.b.id) {
            return;
        }
        en enVar = this.x;
        wf0 wf0Var = this.d;
        if (enVar != null && this.s == null && this.r == null) {
            enVar.o(wf0Var);
            this.x = null;
        }
        wf0Var.c();
        this.w = o24Var;
        c();
    }

    @Override
    public final void updateColors() {
        x04 x04Var = this.R;
        try {
            int u0 = ave.u0(ave.yf, x04Var.s);
            int u02 = ave.u0(ave.Af, x04Var.s);
            int k = x04Var.k();
            if (u0 == this.N && u02 == this.O && k == this.P && this.Q == this.K) {
                return;
            }
            this.N = u0;
            this.O = u02;
            this.P = k;
            this.Q = this.K;
            d();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (cm5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    public u04(x04 x04Var, Context context, int i, boolean z) {
        super(context);
        this.R = x04Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.h = false;
        this.n = z;
        if (z) {
            setBackground(ave.W(x04Var.k(), 8, 8));
        }
        wf0 wf0Var = new wf0(context);
        this.d = wf0Var;
        wf0Var.x = false;
        wf0Var.setImageDrawable(context.getResources().getDrawable(i).mutate());
        d();
        addView(wf0Var);
    }

    public u04(x04 x04Var, Context context, TLRPC.Document document) {
        super(context);
        this.R = x04Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        r04 r04Var = new r04(this, context);
        this.d = r04Var;
        r04Var.x = false;
        this.s = document;
        this.c = true;
        r04Var.setColorFilter(x04Var.getEmojiColorFilter());
        addView(r04Var);
        int i = lq8.P;
        lq8 lq8Var = new lq8(1, x04Var.s, context);
        this.f = lq8Var;
        lq8Var.setAlpha(0.0f);
        lq8Var.setScaleX(0.0f);
        lq8Var.setScaleY(0.0f);
        f();
        addView(lq8Var);
        d();
    }

    public u04(x04 x04Var, Context context, long j) {
        super(context);
        this.R = x04Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        jd0 jd0Var = new jd0((byte) 4, context, this);
        this.d = jd0Var;
        jd0Var.x = false;
        this.r = Long.valueOf(j);
        this.c = true;
        jd0Var.setColorFilter(x04Var.getEmojiColorFilter());
        addView(jd0Var);
        int i = lq8.P;
        lq8 lq8Var = new lq8(1, x04Var.s, context);
        this.f = lq8Var;
        lq8Var.setAlpha(0.0f);
        lq8Var.setScaleX(0.0f);
        lq8Var.setScaleY(0.0f);
        f();
        addView(lq8Var);
        d();
    }
}
