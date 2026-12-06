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
public class c14 extends ViewGroup implements kvb {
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
    public final f14 O;
    public Long a;
    public boolean b;
    public final boolean c;
    public final gf0 d;
    public final d99 e;
    public final yr8 f;
    public final boolean h;
    public final boolean n;
    public Long r;
    public TLRPC.Document s;
    public k34 w;
    public jm x;
    public boolean y;

    public c14(f14 f14Var, Context context, int i) {
        super(context);
        this.O = f14Var;
        setFocusable(true);
        this.N = -1.0f;
        this.h = true;
        this.n = false;
        setBackground(svb.N(f14Var.k(), 0, 0));
        d99 d99Var = new d99(i, ul.M(24.0f), ul.M(24.0f), false, null);
        this.e = d99Var;
        d99Var.setBounds(ul.M(3.0f), ul.M(3.0f), ul.M(27.0f), ul.M(27.0f));
        d99Var.N(this);
        d99Var.F(true);
        d99Var.start();
        d();
    }

    private void setColor(int i) {
        f14 f14Var = this.O;
        int i2 = f14Var.T;
        if (i2 == 5 || i2 == 7) {
            i = f14Var.Q;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        gf0 gf0Var = this.d;
        if (gf0Var != null && !this.c) {
            gf0Var.setColorFilter(porterDuffColorFilter);
            gf0Var.invalidate();
        }
        d99 d99Var = this.e;
        if (d99Var != null) {
            d99Var.setColorFilter(porterDuffColorFilter);
            invalidate();
        }
    }

    public final void a(Boolean bool) {
        yr8 yr8Var = this.f;
        if (yr8Var == null) {
            return;
        }
        this.F = bool;
        if (bool == null) {
            e(false);
            return;
        }
        e(true);
        if (bool.booleanValue()) {
            yr8Var.setImageResource(2131232252);
            return;
        }
        Drawable mutate = getResources().getDrawable(2131232234).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        yr8Var.setImageDrawable(mutate);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.Ef));
        hashSet.add(Integer.valueOf(svb.Gf));
        hashSet.add(Integer.valueOf(svb.Ll));
    }

    public final void b() {
        am amVar;
        jm jmVar = this.x;
        if (jmVar != null && (amVar = jmVar.k) != null) {
            if (amVar.y() != null) {
                amVar.y().I(0);
                amVar.y().stop();
            } else if (amVar.m() != null) {
                amVar.m().stop();
            }
        }
    }

    public final void c() {
        sr5 sr5Var;
        TLRPC.PhotoSize x;
        TLRPC.InputStickerSet tL_inputStickerSetShortName;
        jm m;
        gf0 gf0Var = this.d;
        if (gf0Var == null) {
            return;
        }
        if (this.y && this.E) {
            jm jmVar = this.x;
            if (jmVar == null) {
                if (this.s != null || this.r != null) {
                    gf0Var.c();
                    TLRPC.Document document = this.s;
                    int i = uic.t0;
                    f14 f14Var = this.O;
                    if (document != null) {
                        m = jm.l(i, f14Var.S, document);
                        this.x = m;
                    } else {
                        m = jm.m(i, this.r.longValue(), null, f14Var.S);
                        this.x = m;
                    }
                    m.b(gf0Var);
                    gf0Var.setImageDrawable(this.x);
                }
            } else {
                jmVar.o(gf0Var);
                this.x = null;
            }
            gf0Var.c();
            k34 k34Var = this.w;
            if (k34Var != null) {
                TLRPC.StickerSet stickerSet = k34Var.b;
                if (stickerSet == null || (x = df4.x(stickerSet.thumbs, 90, false, null, false)) == null) {
                    sr5Var = null;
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
                    sr5Var = sr5.h(fileLocation, x.size, null, null, null, 1, fileLocation.dc_id, inputStickerSet, x.type);
                }
                this.d.o(sr5Var, "24_24", null, null, this.w);
                if (this.w.d != null) {
                    yw6.d0(uic.t0).n0(this.w.d, false);
                    this.w.d = null;
                }
            }
        } else {
            jm jmVar2 = this.x;
            if (jmVar2 != null) {
                jmVar2.o(gf0Var);
                this.x = null;
            }
            gf0Var.c();
        }
        if (this.y && this.E) {
            gf0Var.onAttachedToWindow();
        } else {
            gf0Var.onDetachedFromWindow();
        }
        f();
    }

    public final void d() {
        Drawable background = getBackground();
        f14 f14Var = this.O;
        int k = f14Var.k();
        nvb nvbVar = f14Var.s;
        svb.H1(background, k, false);
        if (f14Var.P) {
            setColor(qo2.o(svb.w0(svb.Ll, nvbVar), (int) (ul.T1(0.4f, 0.8f, this.H) * 255.0f)));
            return;
        }
        setColor(qo2.f(this.H, svb.w0(svb.Ef, nvbVar), svb.w0(svb.Gf, nvbVar)));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        d99 d99Var = this.e;
        if (d99Var != null && this.E) {
            d99Var.draw(canvas);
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
        yr8 yr8Var = this.f;
        yr8Var.setScaleX(f3);
        yr8Var.setScaleY(this.G);
        yr8Var.setAlpha(this.G);
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        yr8Var.setVisibility(i);
    }

    public final void f() {
        yr8 yr8Var = this.f;
        if (yr8Var != null && !yr8Var.h && (getDrawable() instanceof jm)) {
            if (((jm) getDrawable()).c()) {
                yr8Var.setImageReceiver(null);
                yr8Var.setColor(this.O.Q);
                return;
            }
            am amVar = ((jm) getDrawable()).k;
            if (amVar != null) {
                yr8Var.setImageReceiver(amVar);
                yr8Var.invalidate();
            }
        }
    }

    public final void g(boolean z, boolean z2) {
        long j;
        gf0 gf0Var = this.d;
        if ((gf0Var != null && gf0Var.getImageReceiver().T == null && !this.O.P) || this.I == z) {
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
            ofFloat.addUpdateListener(new lt1(this, (byte) 25));
            this.J.addListener(new a8((byte) 29, this, z));
            ValueAnimator valueAnimator2 = this.J;
            if (an5.d()) {
                j = 0;
            } else {
                j = 350;
            }
            valueAnimator2.setDuration(j);
            this.J.setInterpolator(n63.h);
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
        gf0 gf0Var = this.d;
        if (gf0Var != null) {
            return gf0Var.getImageReceiver().T;
        }
        return null;
    }

    @Override
    public final void invalidate() {
        if (an5.b(this)) {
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
            k34 k34Var = this.w;
            if (k34Var != null && (stickerSet = k34Var.b) != null && (str = stickerSet.title) != null) {
                contentDescription = str;
            } else {
                TLRPC.Document document = this.s;
                if (document != null) {
                    contentDescription = k97.V(document, null, null);
                } else {
                    Long l = this.r;
                    if (l != null && (e = jm.e(uic.t0, l.longValue())) != null) {
                        contentDescription = k97.V(e, null, null);
                    }
                }
            }
        }
        Boolean bool = this.F;
        if (bool != null && !bool.booleanValue()) {
            String M0 = fg6.M0(2131750789, null);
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
        gf0 gf0Var = this.d;
        if (gf0Var != null) {
            int i5 = (i3 - i) / 2;
            int i6 = (i4 - i2) / 2;
            gf0Var.layout(i5 - (gf0Var.getMeasuredWidth() / 2), i6 - (gf0Var.getMeasuredHeight() / 2), (gf0Var.getMeasuredWidth() / 2) + i5, (gf0Var.getMeasuredHeight() / 2) + i6);
        }
        yr8 yr8Var = this.f;
        if (yr8Var != null) {
            int i7 = i3 - i;
            int i8 = i4 - i2;
            yr8Var.layout(i7 - yr8Var.getMeasuredWidth(), i8 - yr8Var.getMeasuredHeight(), i7, i8);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(ul.M(30.0f), ul.M(30.0f));
        gf0 gf0Var = this.d;
        if (gf0Var != null) {
            gf0Var.measure(View.MeasureSpec.makeMeasureSpec(ul.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(24.0f), 1073741824));
        }
        yr8 yr8Var = this.f;
        if (yr8Var != null) {
            yr8Var.measure(View.MeasureSpec.makeMeasureSpec(ul.M(12.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(12.0f), 1073741824));
        }
    }

    @Override
    public final boolean performClick() {
        am amVar;
        jm jmVar = this.x;
        if (jmVar != null && (amVar = jmVar.k) != null) {
            if (amVar.m() != null) {
                amVar.m().y(0L, true, false);
            }
            amVar.w0(false);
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
        jm jmVar = this.x;
        gf0 gf0Var = this.d;
        if (jmVar != null) {
            jmVar.o(gf0Var);
            this.x = null;
        }
        gf0Var.c();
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
        jm jmVar = this.x;
        gf0 gf0Var = this.d;
        Long l2 = null;
        if (jmVar != null) {
            jmVar.o(gf0Var);
            this.x = null;
        }
        gf0Var.c();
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

    public void setStickerThumb(k34 k34Var) {
        if (k34Var != null && k34Var.b == null) {
            k34Var = null;
        }
        k34 k34Var2 = this.w;
        if (k34Var2 != null && k34Var != null && k34Var2.b.id == k34Var.b.id) {
            return;
        }
        jm jmVar = this.x;
        gf0 gf0Var = this.d;
        if (jmVar != null && this.s == null && this.r == null) {
            jmVar.o(gf0Var);
            this.x = null;
        }
        gf0Var.c();
        this.w = k34Var;
        c();
    }

    @Override
    public final void updateColors() {
        f14 f14Var = this.O;
        try {
            int w0 = svb.w0(svb.Ef, f14Var.s);
            int w02 = svb.w0(svb.Gf, f14Var.s);
            int k = f14Var.k();
            if (w0 == this.K && w02 == this.L && k == this.M && this.N == this.H) {
                return;
            }
            this.K = w0;
            this.L = w02;
            this.M = k;
            this.N = this.H;
            d();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (an5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    public c14(f14 f14Var, Context context, int i, boolean z) {
        super(context);
        this.O = f14Var;
        setFocusable(true);
        this.N = -1.0f;
        this.h = false;
        this.n = z;
        if (z) {
            setBackground(svb.Y(f14Var.k(), 8, 8));
        }
        gf0 gf0Var = new gf0(context);
        this.d = gf0Var;
        gf0Var.x = false;
        gf0Var.setImageDrawable(context.getResources().getDrawable(i).mutate());
        d();
        addView(gf0Var);
    }

    public c14(f14 f14Var, Context context, TLRPC.Document document) {
        super(context);
        this.O = f14Var;
        setFocusable(true);
        this.N = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        z04 z04Var = new z04(this, context);
        this.d = z04Var;
        z04Var.x = false;
        this.s = document;
        this.c = true;
        z04Var.setColorFilter(f14Var.getEmojiColorFilter());
        addView(z04Var);
        int i = yr8.M;
        yr8 yr8Var = new yr8(1, f14Var.s, context);
        this.f = yr8Var;
        yr8Var.setAlpha(0.0f);
        yr8Var.setScaleX(0.0f);
        yr8Var.setScaleY(0.0f);
        f();
        addView(yr8Var);
        d();
    }

    public c14(f14 f14Var, Context context, long j) {
        super(context);
        this.O = f14Var;
        setFocusable(true);
        this.N = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        pc0 pc0Var = new pc0((byte) 4, context, this);
        this.d = pc0Var;
        pc0Var.x = false;
        this.r = Long.valueOf(j);
        this.c = true;
        pc0Var.setColorFilter(f14Var.getEmojiColorFilter());
        addView(pc0Var);
        int i = yr8.M;
        yr8 yr8Var = new yr8(1, f14Var.s, context);
        this.f = yr8Var;
        yr8Var.setAlpha(0.0f);
        yr8Var.setScaleX(0.0f);
        yr8Var.setScaleY(0.0f);
        f();
        addView(yr8Var);
        d();
    }
}
