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
public class f14 extends ViewGroup implements bwb {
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
    public final i14 O;
    public Long a;
    public boolean b;
    public final boolean c;
    public final lf0 d;
    public final z99 e;
    public final ts8 f;
    public final boolean h;
    public final boolean n;
    public Long r;
    public TLRPC.Document s;
    public m34 w;
    public pm x;
    public boolean y;

    public f14(i14 i14Var, Context context, int i) {
        super(context);
        this.O = i14Var;
        setFocusable(true);
        this.N = -1.0f;
        this.h = true;
        this.n = false;
        setBackground(jwb.N(i14Var.k(), 0, 0));
        z99 z99Var = new z99(i, am.M(24.0f), am.M(24.0f), false, null);
        this.e = z99Var;
        z99Var.setBounds(am.M(3.0f), am.M(3.0f), am.M(27.0f), am.M(27.0f));
        z99Var.N(this);
        z99Var.F(true);
        z99Var.start();
        d();
    }

    private void setColor(int i) {
        i14 i14Var = this.O;
        int i2 = i14Var.T;
        if (i2 == 5 || i2 == 7) {
            i = i14Var.Q;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        lf0 lf0Var = this.d;
        if (lf0Var != null && !this.c) {
            lf0Var.setColorFilter(porterDuffColorFilter);
            lf0Var.invalidate();
        }
        z99 z99Var = this.e;
        if (z99Var != null) {
            z99Var.setColorFilter(porterDuffColorFilter);
            invalidate();
        }
    }

    public final void a(Boolean bool) {
        ts8 ts8Var = this.f;
        if (ts8Var == null) {
            return;
        }
        this.F = bool;
        if (bool == null) {
            e(false);
            return;
        }
        e(true);
        if (bool.booleanValue()) {
            ts8Var.setImageResource(2131232254);
            return;
        }
        Drawable mutate = getResources().getDrawable(2131232236).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        ts8Var.setImageDrawable(mutate);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.Ef));
        hashSet.add(Integer.valueOf(jwb.Gf));
        hashSet.add(Integer.valueOf(jwb.Ll));
    }

    public final void b() {
        gm gmVar;
        pm pmVar = this.x;
        if (pmVar != null && (gmVar = pmVar.k) != null) {
            if (gmVar.y() != null) {
                gmVar.y().I(0);
                gmVar.y().stop();
            } else if (gmVar.m() != null) {
                gmVar.m().stop();
            }
        }
    }

    public final void c() {
        vs5 vs5Var;
        TLRPC.PhotoSize x;
        TLRPC.InputStickerSet tL_inputStickerSetShortName;
        pm m;
        lf0 lf0Var = this.d;
        if (lf0Var == null) {
            return;
        }
        if (this.y && this.E) {
            pm pmVar = this.x;
            if (pmVar == null) {
                if (this.s != null || this.r != null) {
                    lf0Var.c();
                    TLRPC.Document document = this.s;
                    int i = djc.t0;
                    i14 i14Var = this.O;
                    if (document != null) {
                        m = pm.l(i, i14Var.S, document);
                        this.x = m;
                    } else {
                        m = pm.m(i, this.r.longValue(), null, i14Var.S);
                        this.x = m;
                    }
                    m.b(lf0Var);
                    lf0Var.setImageDrawable(this.x);
                }
            } else {
                pmVar.o(lf0Var);
                this.x = null;
            }
            lf0Var.c();
            m34 m34Var = this.w;
            if (m34Var != null) {
                TLRPC.StickerSet stickerSet = m34Var.b;
                if (stickerSet == null || (x = gf4.x(stickerSet.thumbs, 90, false, null, false)) == null) {
                    vs5Var = null;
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
                    vs5Var = vs5.h(fileLocation, x.size, null, null, null, 1, fileLocation.dc_id, inputStickerSet, x.type);
                }
                this.d.o(vs5Var, "24_24", null, null, this.w);
                if (this.w.d != null) {
                    rx6.d0(djc.t0).n0(this.w.d, false);
                    this.w.d = null;
                }
            }
        } else {
            pm pmVar2 = this.x;
            if (pmVar2 != null) {
                pmVar2.o(lf0Var);
                this.x = null;
            }
            lf0Var.c();
        }
        if (this.y && this.E) {
            lf0Var.onAttachedToWindow();
        } else {
            lf0Var.onDetachedFromWindow();
        }
        f();
    }

    public final void d() {
        Drawable background = getBackground();
        i14 i14Var = this.O;
        int k = i14Var.k();
        ewb ewbVar = i14Var.s;
        jwb.H1(background, k, false);
        if (i14Var.P) {
            setColor(vo2.o(jwb.w0(jwb.Ll, ewbVar), (int) (am.U1(0.4f, 0.8f, this.H) * 255.0f)));
            return;
        }
        setColor(vo2.f(this.H, jwb.w0(jwb.Ef, ewbVar), jwb.w0(jwb.Gf, ewbVar)));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        z99 z99Var = this.e;
        if (z99Var != null && this.E) {
            z99Var.draw(canvas);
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
        ts8 ts8Var = this.f;
        ts8Var.setScaleX(f3);
        ts8Var.setScaleY(this.G);
        ts8Var.setAlpha(this.G);
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        ts8Var.setVisibility(i);
    }

    public final void f() {
        ts8 ts8Var = this.f;
        if (ts8Var != null && !ts8Var.h && (getDrawable() instanceof pm)) {
            if (((pm) getDrawable()).c()) {
                ts8Var.setImageReceiver(null);
                ts8Var.setColor(this.O.Q);
                return;
            }
            gm gmVar = ((pm) getDrawable()).k;
            if (gmVar != null) {
                ts8Var.setImageReceiver(gmVar);
                ts8Var.invalidate();
            }
        }
    }

    public final void g(boolean z, boolean z2) {
        long j;
        lf0 lf0Var = this.d;
        if ((lf0Var != null && lf0Var.getImageReceiver().T == null && !this.O.P) || this.I == z) {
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
            if (do5.d()) {
                j = 0;
            } else {
                j = 350;
            }
            valueAnimator2.setDuration(j);
            this.J.setInterpolator(r63.h);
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
        lf0 lf0Var = this.d;
        if (lf0Var != null) {
            return lf0Var.getImageReceiver().T;
        }
        return null;
    }

    @Override
    public final void invalidate() {
        if (do5.b(this)) {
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
            m34 m34Var = this.w;
            if (m34Var != null && (stickerSet = m34Var.b) != null && (str = stickerSet.title) != null) {
                contentDescription = str;
            } else {
                TLRPC.Document document = this.s;
                if (document != null) {
                    contentDescription = ca7.V(document, null, null);
                } else {
                    Long l = this.r;
                    if (l != null && (e = pm.e(djc.t0, l.longValue())) != null) {
                        contentDescription = ca7.V(e, null, null);
                    }
                }
            }
        }
        Boolean bool = this.F;
        if (bool != null && !bool.booleanValue()) {
            String M0 = jh6.M0(2131750790, null);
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
        lf0 lf0Var = this.d;
        if (lf0Var != null) {
            int i5 = (i3 - i) / 2;
            int i6 = (i4 - i2) / 2;
            lf0Var.layout(i5 - (lf0Var.getMeasuredWidth() / 2), i6 - (lf0Var.getMeasuredHeight() / 2), (lf0Var.getMeasuredWidth() / 2) + i5, (lf0Var.getMeasuredHeight() / 2) + i6);
        }
        ts8 ts8Var = this.f;
        if (ts8Var != null) {
            int i7 = i3 - i;
            int i8 = i4 - i2;
            ts8Var.layout(i7 - ts8Var.getMeasuredWidth(), i8 - ts8Var.getMeasuredHeight(), i7, i8);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(am.M(30.0f), am.M(30.0f));
        lf0 lf0Var = this.d;
        if (lf0Var != null) {
            lf0Var.measure(View.MeasureSpec.makeMeasureSpec(am.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(24.0f), 1073741824));
        }
        ts8 ts8Var = this.f;
        if (ts8Var != null) {
            ts8Var.measure(View.MeasureSpec.makeMeasureSpec(am.M(12.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(12.0f), 1073741824));
        }
    }

    @Override
    public final boolean performClick() {
        gm gmVar;
        pm pmVar = this.x;
        if (pmVar != null && (gmVar = pmVar.k) != null) {
            if (gmVar.m() != null) {
                gmVar.m().y(0L, true, false);
            }
            gmVar.w0(false);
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
        pm pmVar = this.x;
        lf0 lf0Var = this.d;
        if (pmVar != null) {
            pmVar.o(lf0Var);
            this.x = null;
        }
        lf0Var.c();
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
        pm pmVar = this.x;
        lf0 lf0Var = this.d;
        Long l2 = null;
        if (pmVar != null) {
            pmVar.o(lf0Var);
            this.x = null;
        }
        lf0Var.c();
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

    public void setStickerThumb(m34 m34Var) {
        if (m34Var != null && m34Var.b == null) {
            m34Var = null;
        }
        m34 m34Var2 = this.w;
        if (m34Var2 != null && m34Var != null && m34Var2.b.id == m34Var.b.id) {
            return;
        }
        pm pmVar = this.x;
        lf0 lf0Var = this.d;
        if (pmVar != null && this.s == null && this.r == null) {
            pmVar.o(lf0Var);
            this.x = null;
        }
        lf0Var.c();
        this.w = m34Var;
        c();
    }

    @Override
    public final void updateColors() {
        i14 i14Var = this.O;
        try {
            int w0 = jwb.w0(jwb.Ef, i14Var.s);
            int w02 = jwb.w0(jwb.Gf, i14Var.s);
            int k = i14Var.k();
            if (w0 == this.K && w02 == this.L && k == this.M && this.N == this.H) {
                return;
            }
            this.K = w0;
            this.L = w02;
            this.M = k;
            this.N = this.H;
            d();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (do5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    public f14(i14 i14Var, Context context, int i, boolean z) {
        super(context);
        this.O = i14Var;
        setFocusable(true);
        this.N = -1.0f;
        this.h = false;
        this.n = z;
        if (z) {
            setBackground(jwb.Y(i14Var.k(), 8, 8));
        }
        lf0 lf0Var = new lf0(context);
        this.d = lf0Var;
        lf0Var.x = false;
        lf0Var.setImageDrawable(context.getResources().getDrawable(i).mutate());
        d();
        addView(lf0Var);
    }

    public f14(i14 i14Var, Context context, TLRPC.Document document) {
        super(context);
        this.O = i14Var;
        setFocusable(true);
        this.N = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        c14 c14Var = new c14(this, context);
        this.d = c14Var;
        c14Var.x = false;
        this.s = document;
        this.c = true;
        c14Var.setColorFilter(i14Var.getEmojiColorFilter());
        addView(c14Var);
        int i = ts8.M;
        ts8 ts8Var = new ts8(1, i14Var.s, context);
        this.f = ts8Var;
        ts8Var.setAlpha(0.0f);
        ts8Var.setScaleX(0.0f);
        ts8Var.setScaleY(0.0f);
        f();
        addView(ts8Var);
        d();
    }

    public f14(i14 i14Var, Context context, long j) {
        super(context);
        this.O = i14Var;
        setFocusable(true);
        this.N = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        uc0 uc0Var = new uc0((byte) 4, context, this);
        this.d = uc0Var;
        uc0Var.x = false;
        this.r = Long.valueOf(j);
        this.c = true;
        uc0Var.setColorFilter(i14Var.getEmojiColorFilter());
        addView(uc0Var);
        int i = ts8.M;
        ts8 ts8Var = new ts8(1, i14Var.s, context);
        this.f = ts8Var;
        ts8Var.setAlpha(0.0f);
        ts8Var.setScaleX(0.0f);
        ts8Var.setScaleY(0.0f);
        f();
        addView(ts8Var);
        d();
    }
}
