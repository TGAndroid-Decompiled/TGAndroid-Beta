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
public class h14 extends ViewGroup implements fwb {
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
    public final k14 O;
    public Long a;
    public boolean b;
    public final boolean c;
    public final lf0 d;
    public final ia9 e;
    public final dt8 f;
    public final boolean h;
    public final boolean n;
    public Long r;
    public TLRPC.Document s;
    public o34 w;
    public qm x;
    public boolean y;

    public h14(k14 k14Var, Context context, int i) {
        super(context);
        this.O = k14Var;
        setFocusable(true);
        this.N = -1.0f;
        this.h = true;
        this.n = false;
        setBackground(nwb.N(k14Var.k(), 0, 0));
        ia9 ia9Var = new ia9(i, bm.M(24.0f), bm.M(24.0f), false, null);
        this.e = ia9Var;
        ia9Var.setBounds(bm.M(3.0f), bm.M(3.0f), bm.M(27.0f), bm.M(27.0f));
        ia9Var.N(this);
        ia9Var.F(true);
        ia9Var.start();
        d();
    }

    private void setColor(int i) {
        k14 k14Var = this.O;
        int i2 = k14Var.T;
        if (i2 == 5 || i2 == 7) {
            i = k14Var.Q;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        lf0 lf0Var = this.d;
        if (lf0Var != null && !this.c) {
            lf0Var.setColorFilter(porterDuffColorFilter);
            lf0Var.invalidate();
        }
        ia9 ia9Var = this.e;
        if (ia9Var != null) {
            ia9Var.setColorFilter(porterDuffColorFilter);
            invalidate();
        }
    }

    public final void a(Boolean bool) {
        dt8 dt8Var = this.f;
        if (dt8Var == null) {
            return;
        }
        this.F = bool;
        if (bool == null) {
            e(false);
            return;
        }
        e(true);
        if (bool.booleanValue()) {
            dt8Var.setImageResource(2131232254);
            return;
        }
        Drawable mutate = getResources().getDrawable(2131232236).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        dt8Var.setImageDrawable(mutate);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.Ef));
        hashSet.add(Integer.valueOf(nwb.Gf));
        hashSet.add(Integer.valueOf(nwb.Ll));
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
        ws5 ws5Var;
        TLRPC.PhotoSize x;
        TLRPC.InputStickerSet tL_inputStickerSetShortName;
        qm m;
        lf0 lf0Var = this.d;
        if (lf0Var == null) {
            return;
        }
        if (this.y && this.E) {
            qm qmVar = this.x;
            if (qmVar == null) {
                if (this.s != null || this.r != null) {
                    lf0Var.c();
                    TLRPC.Document document = this.s;
                    int i = njc.t0;
                    k14 k14Var = this.O;
                    if (document != null) {
                        m = qm.l(i, k14Var.S, document);
                        this.x = m;
                    } else {
                        m = qm.m(i, this.r.longValue(), null, k14Var.S);
                        this.x = m;
                    }
                    m.b(lf0Var);
                    lf0Var.setImageDrawable(this.x);
                }
            } else {
                qmVar.o(lf0Var);
                this.x = null;
            }
            lf0Var.c();
            o34 o34Var = this.w;
            if (o34Var != null) {
                TLRPC.StickerSet stickerSet = o34Var.b;
                if (stickerSet == null || (x = hf4.x(stickerSet.thumbs, 90, false, null, false)) == null) {
                    ws5Var = null;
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
                    ws5Var = ws5.h(fileLocation, x.size, null, null, null, 1, fileLocation.dc_id, inputStickerSet, x.type);
                }
                this.d.o(ws5Var, "24_24", null, null, this.w);
                if (this.w.d != null) {
                    dy6.d0(njc.t0).n0(this.w.d, false);
                    this.w.d = null;
                }
            }
        } else {
            qm qmVar2 = this.x;
            if (qmVar2 != null) {
                qmVar2.o(lf0Var);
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
        k14 k14Var = this.O;
        int k = k14Var.k();
        iwb iwbVar = k14Var.s;
        nwb.H1(background, k, false);
        if (k14Var.P) {
            setColor(vo2.o(nwb.w0(nwb.Ll, iwbVar), (int) (bm.U1(0.4f, 0.8f, this.H) * 255.0f)));
            return;
        }
        setColor(vo2.f(this.H, nwb.w0(nwb.Ef, iwbVar), nwb.w0(nwb.Gf, iwbVar)));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        ia9 ia9Var = this.e;
        if (ia9Var != null && this.E) {
            ia9Var.draw(canvas);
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
        dt8 dt8Var = this.f;
        dt8Var.setScaleX(f3);
        dt8Var.setScaleY(this.G);
        dt8Var.setAlpha(this.G);
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        dt8Var.setVisibility(i);
    }

    public final void f() {
        dt8 dt8Var = this.f;
        if (dt8Var != null && !dt8Var.h && (getDrawable() instanceof qm)) {
            if (((qm) getDrawable()).c()) {
                dt8Var.setImageReceiver(null);
                dt8Var.setColor(this.O.Q);
                return;
            }
            hm hmVar = ((qm) getDrawable()).k;
            if (hmVar != null) {
                dt8Var.setImageReceiver(hmVar);
                dt8Var.invalidate();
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
            ofFloat.addUpdateListener(new eq1(this, (byte) 26));
            this.J.addListener(new a8((byte) 29, this, z));
            ValueAnimator valueAnimator2 = this.J;
            if (eo5.d()) {
                j = 0;
            } else {
                j = 350;
            }
            valueAnimator2.setDuration(j);
            this.J.setInterpolator(t63.h);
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
        if (eo5.b(this)) {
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
            o34 o34Var = this.w;
            if (o34Var != null && (stickerSet = o34Var.b) != null && (str = stickerSet.title) != null) {
                contentDescription = str;
            } else {
                TLRPC.Document document = this.s;
                if (document != null) {
                    contentDescription = pa7.V(document, null, null);
                } else {
                    Long l = this.r;
                    if (l != null && (e = qm.e(njc.t0, l.longValue())) != null) {
                        contentDescription = pa7.V(e, null, null);
                    }
                }
            }
        }
        Boolean bool = this.F;
        if (bool != null && !bool.booleanValue()) {
            String M0 = kh6.M0(2131750789, null);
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
        dt8 dt8Var = this.f;
        if (dt8Var != null) {
            int i7 = i3 - i;
            int i8 = i4 - i2;
            dt8Var.layout(i7 - dt8Var.getMeasuredWidth(), i8 - dt8Var.getMeasuredHeight(), i7, i8);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(bm.M(30.0f), bm.M(30.0f));
        lf0 lf0Var = this.d;
        if (lf0Var != null) {
            lf0Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), 1073741824));
        }
        dt8 dt8Var = this.f;
        if (dt8Var != null) {
            dt8Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(12.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(12.0f), 1073741824));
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
        lf0 lf0Var = this.d;
        if (qmVar != null) {
            qmVar.o(lf0Var);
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
        qm qmVar = this.x;
        lf0 lf0Var = this.d;
        Long l2 = null;
        if (qmVar != null) {
            qmVar.o(lf0Var);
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

    public void setStickerThumb(o34 o34Var) {
        if (o34Var != null && o34Var.b == null) {
            o34Var = null;
        }
        o34 o34Var2 = this.w;
        if (o34Var2 != null && o34Var != null && o34Var2.b.id == o34Var.b.id) {
            return;
        }
        qm qmVar = this.x;
        lf0 lf0Var = this.d;
        if (qmVar != null && this.s == null && this.r == null) {
            qmVar.o(lf0Var);
            this.x = null;
        }
        lf0Var.c();
        this.w = o34Var;
        c();
    }

    @Override
    public final void updateColors() {
        k14 k14Var = this.O;
        try {
            int w0 = nwb.w0(nwb.Ef, k14Var.s);
            int w02 = nwb.w0(nwb.Gf, k14Var.s);
            int k = k14Var.k();
            if (w0 == this.K && w02 == this.L && k == this.M && this.N == this.H) {
                return;
            }
            this.K = w0;
            this.L = w02;
            this.M = k;
            this.N = this.H;
            d();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (eo5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    public h14(k14 k14Var, Context context, int i, boolean z) {
        super(context);
        this.O = k14Var;
        setFocusable(true);
        this.N = -1.0f;
        this.h = false;
        this.n = z;
        if (z) {
            setBackground(nwb.Y(k14Var.k(), 8, 8));
        }
        lf0 lf0Var = new lf0(context);
        this.d = lf0Var;
        lf0Var.x = false;
        lf0Var.setImageDrawable(context.getResources().getDrawable(i).mutate());
        d();
        addView(lf0Var);
    }

    public h14(k14 k14Var, Context context, TLRPC.Document document) {
        super(context);
        this.O = k14Var;
        setFocusable(true);
        this.N = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        e14 e14Var = new e14(this, context);
        this.d = e14Var;
        e14Var.x = false;
        this.s = document;
        this.c = true;
        e14Var.setColorFilter(k14Var.getEmojiColorFilter());
        addView(e14Var);
        int i = dt8.M;
        dt8 dt8Var = new dt8(1, k14Var.s, context);
        this.f = dt8Var;
        dt8Var.setAlpha(0.0f);
        dt8Var.setScaleX(0.0f);
        dt8Var.setScaleY(0.0f);
        f();
        addView(dt8Var);
        d();
    }

    public h14(k14 k14Var, Context context, long j) {
        super(context);
        this.O = k14Var;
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
        uc0Var.setColorFilter(k14Var.getEmojiColorFilter());
        addView(uc0Var);
        int i = dt8.M;
        dt8 dt8Var = new dt8(1, k14Var.s, context);
        this.f = dt8Var;
        dt8Var.setAlpha(0.0f);
        dt8Var.setScaleX(0.0f);
        dt8Var.setScaleY(0.0f);
        f();
        addView(dt8Var);
        d();
    }
}
