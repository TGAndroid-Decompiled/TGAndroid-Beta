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
public class c04 extends ViewGroup implements ssb {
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
    public final f04 O;
    public Long a;
    public boolean b;
    public final boolean c;
    public final ne0 d;
    public final o69 e;
    public final pp8 f;
    public final boolean h;
    public final boolean n;
    public Long r;
    public TLRPC.Document s;
    public k24 w;
    public vl x;
    public boolean y;

    public c04(f04 f04Var, Context context, int i) {
        super(context);
        this.O = f04Var;
        setFocusable(true);
        this.N = -1.0f;
        this.h = true;
        this.n = false;
        setBackground(zsb.N(f04Var.k(), 0, 0));
        o69 o69Var = new o69(i, gl.M(24.0f), gl.M(24.0f), false, null);
        this.e = o69Var;
        o69Var.setBounds(gl.M(3.0f), gl.M(3.0f), gl.M(27.0f), gl.M(27.0f));
        o69Var.M(this);
        o69Var.E(true);
        o69Var.start();
        d();
    }

    private void setColor(int i) {
        f04 f04Var = this.O;
        int i2 = f04Var.T;
        if (i2 == 5 || i2 == 7) {
            i = f04Var.Q;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        ne0 ne0Var = this.d;
        if (ne0Var != null && !this.c) {
            ne0Var.setColorFilter(porterDuffColorFilter);
            ne0Var.invalidate();
        }
        o69 o69Var = this.e;
        if (o69Var != null) {
            o69Var.setColorFilter(porterDuffColorFilter);
            invalidate();
        }
    }

    public final void a(Boolean bool) {
        pp8 pp8Var = this.f;
        if (pp8Var == null) {
            return;
        }
        this.F = bool;
        if (bool == null) {
            e(false);
            return;
        }
        e(true);
        if (bool.booleanValue()) {
            pp8Var.setImageResource(2131232252);
            return;
        }
        Drawable mutate = getResources().getDrawable(2131232234).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        pp8Var.setImageDrawable(mutate);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(zsb.Ef));
        hashSet.add(Integer.valueOf(zsb.Gf));
        hashSet.add(Integer.valueOf(zsb.Nl));
    }

    public final void b() {
        ml mlVar;
        vl vlVar = this.x;
        if (vlVar != null && (mlVar = vlVar.k) != null) {
            if (mlVar.y() != null) {
                mlVar.y().H(0);
                mlVar.y().stop();
            } else if (mlVar.m() != null) {
                mlVar.m().stop();
            }
        }
    }

    public final void c() {
        iq5 iq5Var;
        TLRPC.PhotoSize x;
        TLRPC.InputStickerSet tL_inputStickerSetShortName;
        vl m;
        ne0 ne0Var = this.d;
        if (ne0Var == null) {
            return;
        }
        if (this.y && this.E) {
            vl vlVar = this.x;
            if (vlVar == null) {
                if (this.s != null || this.r != null) {
                    ne0Var.b();
                    TLRPC.Document document = this.s;
                    int i = yfc.t0;
                    f04 f04Var = this.O;
                    if (document != null) {
                        m = vl.l(i, f04Var.S, document);
                        this.x = m;
                    } else {
                        m = vl.m(i, this.r.longValue(), null, f04Var.S);
                        this.x = m;
                    }
                    m.b(ne0Var);
                    ne0Var.setImageDrawable(this.x);
                }
            } else {
                vlVar.o(ne0Var);
                this.x = null;
            }
            ne0Var.b();
            k24 k24Var = this.w;
            if (k24Var != null) {
                TLRPC.StickerSet stickerSet = k24Var.b;
                if (stickerSet == null || (x = ud4.x(stickerSet.thumbs, 90, false, null, false)) == null) {
                    iq5Var = null;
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
                    iq5Var = iq5.h(fileLocation, x.size, null, null, null, 1, fileLocation.dc_id, inputStickerSet, x.type);
                }
                this.d.o(iq5Var, "24_24", null, null, this.w);
                if (this.w.d != null) {
                    nv6.d0(yfc.t0).n0(this.w.d, false);
                    this.w.d = null;
                }
            }
        } else {
            vl vlVar2 = this.x;
            if (vlVar2 != null) {
                vlVar2.o(ne0Var);
                this.x = null;
            }
            ne0Var.b();
        }
        if (this.y && this.E) {
            ne0Var.onAttachedToWindow();
        } else {
            ne0Var.onDetachedFromWindow();
        }
        f();
    }

    public final void d() {
        Drawable background = getBackground();
        f04 f04Var = this.O;
        int k = f04Var.k();
        vsb vsbVar = f04Var.s;
        zsb.F1(background, k, false);
        if (f04Var.P) {
            setColor(yn2.o(zsb.v0(zsb.Nl, vsbVar), (int) (gl.S1(0.4f, 0.8f, this.H) * 255.0f)));
            return;
        }
        setColor(yn2.f(this.H, zsb.v0(zsb.Ef, vsbVar), zsb.v0(zsb.Gf, vsbVar)));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        o69 o69Var = this.e;
        if (o69Var != null && this.E) {
            o69Var.draw(canvas);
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
        pp8 pp8Var = this.f;
        pp8Var.setScaleX(f3);
        pp8Var.setScaleY(this.G);
        pp8Var.setAlpha(this.G);
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        pp8Var.setVisibility(i);
    }

    public final void f() {
        pp8 pp8Var = this.f;
        if (pp8Var != null && !pp8Var.h && (getDrawable() instanceof vl)) {
            if (((vl) getDrawable()).c()) {
                pp8Var.setImageReceiver(null);
                pp8Var.setColor(this.O.Q);
                return;
            }
            ml mlVar = ((vl) getDrawable()).k;
            if (mlVar != null) {
                pp8Var.setImageReceiver(mlVar);
                pp8Var.invalidate();
            }
        }
    }

    public final void g(boolean z, boolean z2) {
        long j;
        ne0 ne0Var = this.d;
        if ((ne0Var != null && ne0Var.getImageReceiver().T == null && !this.O.P) || this.I == z) {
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
            ofFloat.addUpdateListener(new ts1(this, (byte) 25));
            this.J.addListener(new y7((byte) 29, this, z));
            ValueAnimator valueAnimator2 = this.J;
            if (rl5.d()) {
                j = 0;
            } else {
                j = 350;
            }
            valueAnimator2.setDuration(j);
            this.J.setInterpolator(q53.h);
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
        ne0 ne0Var = this.d;
        if (ne0Var != null) {
            return ne0Var.getImageReceiver().T;
        }
        return null;
    }

    @Override
    public final void invalidate() {
        if (rl5.b(this)) {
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
            k24 k24Var = this.w;
            if (k24Var != null && (stickerSet = k24Var.b) != null && (str = stickerSet.title) != null) {
                contentDescription = str;
            } else {
                TLRPC.Document document = this.s;
                if (document != null) {
                    contentDescription = z77.V(document, null, null);
                } else {
                    Long l = this.r;
                    if (l != null && (e = vl.e(yfc.t0, l.longValue())) != null) {
                        contentDescription = z77.V(e, null, null);
                    }
                }
            }
        }
        Boolean bool = this.F;
        if (bool != null && !bool.booleanValue()) {
            String M0 = ue6.M0(2131750788, null);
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
        ne0 ne0Var = this.d;
        if (ne0Var != null) {
            int i5 = (i3 - i) / 2;
            int i6 = (i4 - i2) / 2;
            ne0Var.layout(i5 - (ne0Var.getMeasuredWidth() / 2), i6 - (ne0Var.getMeasuredHeight() / 2), (ne0Var.getMeasuredWidth() / 2) + i5, (ne0Var.getMeasuredHeight() / 2) + i6);
        }
        pp8 pp8Var = this.f;
        if (pp8Var != null) {
            int i7 = i3 - i;
            int i8 = i4 - i2;
            pp8Var.layout(i7 - pp8Var.getMeasuredWidth(), i8 - pp8Var.getMeasuredHeight(), i7, i8);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(gl.M(30.0f), gl.M(30.0f));
        ne0 ne0Var = this.d;
        if (ne0Var != null) {
            ne0Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(24.0f), 1073741824));
        }
        pp8 pp8Var = this.f;
        if (pp8Var != null) {
            pp8Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(12.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(12.0f), 1073741824));
        }
    }

    @Override
    public final boolean performClick() {
        ml mlVar;
        vl vlVar = this.x;
        if (vlVar != null && (mlVar = vlVar.k) != null) {
            if (mlVar.m() != null) {
                mlVar.m().y(0L, true, false);
            }
            mlVar.w0(false);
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
        vl vlVar = this.x;
        ne0 ne0Var = this.d;
        if (vlVar != null) {
            vlVar.o(ne0Var);
            this.x = null;
        }
        ne0Var.b();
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
        vl vlVar = this.x;
        ne0 ne0Var = this.d;
        Long l2 = null;
        if (vlVar != null) {
            vlVar.o(ne0Var);
            this.x = null;
        }
        ne0Var.b();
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

    public void setStickerThumb(k24 k24Var) {
        if (k24Var != null && k24Var.b == null) {
            k24Var = null;
        }
        k24 k24Var2 = this.w;
        if (k24Var2 != null && k24Var != null && k24Var2.b.id == k24Var.b.id) {
            return;
        }
        vl vlVar = this.x;
        ne0 ne0Var = this.d;
        if (vlVar != null && this.s == null && this.r == null) {
            vlVar.o(ne0Var);
            this.x = null;
        }
        ne0Var.b();
        this.w = k24Var;
        c();
    }

    @Override
    public final void updateColors() {
        f04 f04Var = this.O;
        try {
            int v0 = zsb.v0(zsb.Ef, f04Var.s);
            int v02 = zsb.v0(zsb.Gf, f04Var.s);
            int k = f04Var.k();
            if (v0 == this.K && v02 == this.L && k == this.M && this.N == this.H) {
                return;
            }
            this.K = v0;
            this.L = v02;
            this.M = k;
            this.N = this.H;
            d();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (rl5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    public c04(f04 f04Var, Context context, int i, boolean z) {
        super(context);
        this.O = f04Var;
        setFocusable(true);
        this.N = -1.0f;
        this.h = false;
        this.n = z;
        if (z) {
            setBackground(zsb.Y(f04Var.k(), 8, 8));
        }
        ne0 ne0Var = new ne0(context);
        this.d = ne0Var;
        ne0Var.x = false;
        ne0Var.setImageDrawable(context.getResources().getDrawable(i).mutate());
        d();
        addView(ne0Var);
    }

    public c04(f04 f04Var, Context context, TLRPC.Document document) {
        super(context);
        this.O = f04Var;
        setFocusable(true);
        this.N = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        zz3 zz3Var = new zz3(this, context);
        this.d = zz3Var;
        zz3Var.x = false;
        this.s = document;
        this.c = true;
        zz3Var.setColorFilter(f04Var.getEmojiColorFilter());
        addView(zz3Var);
        int i = pp8.M;
        pp8 pp8Var = new pp8(1, f04Var.s, context);
        this.f = pp8Var;
        pp8Var.setAlpha(0.0f);
        pp8Var.setScaleX(0.0f);
        pp8Var.setScaleY(0.0f);
        f();
        addView(pp8Var);
        d();
    }

    public c04(f04 f04Var, Context context, long j) {
        super(context);
        this.O = f04Var;
        setFocusable(true);
        this.N = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        wb0 wb0Var = new wb0((byte) 4, context, this);
        this.d = wb0Var;
        wb0Var.x = false;
        this.r = Long.valueOf(j);
        this.c = true;
        wb0Var.setColorFilter(f04Var.getEmojiColorFilter());
        addView(wb0Var);
        int i = pp8.M;
        pp8 pp8Var = new pp8(1, f04Var.s, context);
        this.f = pp8Var;
        pp8Var.setAlpha(0.0f);
        pp8Var.setScaleX(0.0f);
        pp8Var.setScaleY(0.0f);
        f();
        addView(pp8Var);
        d();
    }
}
