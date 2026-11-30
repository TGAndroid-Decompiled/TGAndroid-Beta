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
public class dz3 extends ViewGroup implements hqb {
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
    public final gz3 O;
    public Long a;
    public boolean b;
    public final boolean c;
    public final de0 d;
    public final j49 e;
    public final fn8 f;
    public final boolean h;
    public final boolean n;
    public Long r;
    public TLRPC.Document s;
    public l14 w;
    public vl x;
    public boolean y;

    public dz3(gz3 gz3Var, Context context, int i) {
        super(context);
        this.O = gz3Var;
        setFocusable(true);
        this.N = -1.0f;
        this.h = true;
        this.n = false;
        setBackground(pqb.N(gz3Var.k(), 0, 0));
        j49 j49Var = new j49(i, gl.M(24.0f), gl.M(24.0f), false, null);
        this.e = j49Var;
        j49Var.setBounds(gl.M(3.0f), gl.M(3.0f), gl.M(27.0f), gl.M(27.0f));
        j49Var.M(this);
        j49Var.E(true);
        j49Var.start();
        d();
    }

    private void setColor(int i) {
        gz3 gz3Var = this.O;
        int i2 = gz3Var.T;
        if (i2 == 5 || i2 == 7) {
            i = gz3Var.Q;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        de0 de0Var = this.d;
        if (de0Var != null && !this.c) {
            de0Var.setColorFilter(porterDuffColorFilter);
            de0Var.invalidate();
        }
        j49 j49Var = this.e;
        if (j49Var != null) {
            j49Var.setColorFilter(porterDuffColorFilter);
            invalidate();
        }
    }

    public final void a(Boolean bool) {
        fn8 fn8Var = this.f;
        if (fn8Var == null) {
            return;
        }
        this.F = bool;
        if (bool == null) {
            e(false);
            return;
        }
        e(true);
        if (bool.booleanValue()) {
            fn8Var.setImageResource(2131232252);
            return;
        }
        Drawable mutate = getResources().getDrawable(2131232234).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        fn8Var.setImageDrawable(mutate);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.Ef));
        hashSet.add(Integer.valueOf(pqb.Gf));
        hashSet.add(Integer.valueOf(pqb.Nl));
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
        io5 io5Var;
        TLRPC.PhotoSize x;
        TLRPC.InputStickerSet tL_inputStickerSetShortName;
        vl m;
        de0 de0Var = this.d;
        if (de0Var == null) {
            return;
        }
        if (this.y && this.E) {
            vl vlVar = this.x;
            if (vlVar == null) {
                if (this.s != null || this.r != null) {
                    de0Var.b();
                    TLRPC.Document document = this.s;
                    int i = pdc.t0;
                    gz3 gz3Var = this.O;
                    if (document != null) {
                        m = vl.l(i, gz3Var.S, document);
                        this.x = m;
                    } else {
                        m = vl.m(i, this.r.longValue(), null, gz3Var.S);
                        this.x = m;
                    }
                    m.b(de0Var);
                    de0Var.setImageDrawable(this.x);
                }
            } else {
                vlVar.o(de0Var);
                this.x = null;
            }
            de0Var.b();
            l14 l14Var = this.w;
            if (l14Var != null) {
                TLRPC.StickerSet stickerSet = l14Var.b;
                if (stickerSet == null || (x = tc4.x(stickerSet.thumbs, 90, false, null, false)) == null) {
                    io5Var = null;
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
                    io5Var = io5.h(fileLocation, x.size, null, null, null, 1, fileLocation.dc_id, inputStickerSet, x.type);
                }
                this.d.o(io5Var, "24_24", null, null, this.w);
                if (this.w.d != null) {
                    ot6.d0(pdc.t0).n0(this.w.d, false);
                    this.w.d = null;
                }
            }
        } else {
            vl vlVar2 = this.x;
            if (vlVar2 != null) {
                vlVar2.o(de0Var);
                this.x = null;
            }
            de0Var.b();
        }
        if (this.y && this.E) {
            de0Var.onAttachedToWindow();
        } else {
            de0Var.onDetachedFromWindow();
        }
        f();
    }

    public final void d() {
        Drawable background = getBackground();
        gz3 gz3Var = this.O;
        int k = gz3Var.k();
        kqb kqbVar = gz3Var.s;
        pqb.F1(background, k, false);
        if (gz3Var.P) {
            setColor(en2.o(pqb.v0(pqb.Nl, kqbVar), (int) (gl.S1(0.4f, 0.8f, this.H) * 255.0f)));
            return;
        }
        setColor(en2.f(this.H, pqb.v0(pqb.Ef, kqbVar), pqb.v0(pqb.Gf, kqbVar)));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        j49 j49Var = this.e;
        if (j49Var != null && this.E) {
            j49Var.draw(canvas);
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
        fn8 fn8Var = this.f;
        fn8Var.setScaleX(f3);
        fn8Var.setScaleY(this.G);
        fn8Var.setAlpha(this.G);
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        fn8Var.setVisibility(i);
    }

    public final void f() {
        fn8 fn8Var = this.f;
        if (fn8Var != null && !fn8Var.h && (getDrawable() instanceof vl)) {
            if (((vl) getDrawable()).c()) {
                fn8Var.setImageReceiver(null);
                fn8Var.setColor(this.O.Q);
                return;
            }
            ml mlVar = ((vl) getDrawable()).k;
            if (mlVar != null) {
                fn8Var.setImageReceiver(mlVar);
                fn8Var.invalidate();
            }
        }
    }

    public final void g(boolean z, boolean z2) {
        long j;
        de0 de0Var = this.d;
        if ((de0Var != null && de0Var.getImageReceiver().T == null && !this.O.P) || this.I == z) {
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
            ofFloat.addUpdateListener(new dz1(this, (byte) 22));
            this.J.addListener(new y7((byte) 29, this, z));
            ValueAnimator valueAnimator2 = this.J;
            if (qj5.d()) {
                j = 0;
            } else {
                j = 350;
            }
            valueAnimator2.setDuration(j);
            this.J.setInterpolator(t43.h);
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
        de0 de0Var = this.d;
        if (de0Var != null) {
            return de0Var.getImageReceiver().T;
        }
        return null;
    }

    @Override
    public final void invalidate() {
        if (qj5.b(this)) {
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
            l14 l14Var = this.w;
            if (l14Var != null && (stickerSet = l14Var.b) != null && (str = stickerSet.title) != null) {
                contentDescription = str;
            } else {
                TLRPC.Document document = this.s;
                if (document != null) {
                    contentDescription = y57.V(document, null, null);
                } else {
                    Long l = this.r;
                    if (l != null && (e = vl.e(pdc.t0, l.longValue())) != null) {
                        contentDescription = y57.V(e, null, null);
                    }
                }
            }
        }
        Boolean bool = this.F;
        if (bool != null && !bool.booleanValue()) {
            String M0 = sc6.M0(2131750788, null);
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
        de0 de0Var = this.d;
        if (de0Var != null) {
            int i5 = (i3 - i) / 2;
            int i6 = (i4 - i2) / 2;
            de0Var.layout(i5 - (de0Var.getMeasuredWidth() / 2), i6 - (de0Var.getMeasuredHeight() / 2), (de0Var.getMeasuredWidth() / 2) + i5, (de0Var.getMeasuredHeight() / 2) + i6);
        }
        fn8 fn8Var = this.f;
        if (fn8Var != null) {
            int i7 = i3 - i;
            int i8 = i4 - i2;
            fn8Var.layout(i7 - fn8Var.getMeasuredWidth(), i8 - fn8Var.getMeasuredHeight(), i7, i8);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(gl.M(30.0f), gl.M(30.0f));
        de0 de0Var = this.d;
        if (de0Var != null) {
            de0Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(24.0f), 1073741824));
        }
        fn8 fn8Var = this.f;
        if (fn8Var != null) {
            fn8Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(12.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(12.0f), 1073741824));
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
        de0 de0Var = this.d;
        if (vlVar != null) {
            vlVar.o(de0Var);
            this.x = null;
        }
        de0Var.b();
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
        de0 de0Var = this.d;
        Long l2 = null;
        if (vlVar != null) {
            vlVar.o(de0Var);
            this.x = null;
        }
        de0Var.b();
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

    public void setStickerThumb(l14 l14Var) {
        if (l14Var != null && l14Var.b == null) {
            l14Var = null;
        }
        l14 l14Var2 = this.w;
        if (l14Var2 != null && l14Var != null && l14Var2.b.id == l14Var.b.id) {
            return;
        }
        vl vlVar = this.x;
        de0 de0Var = this.d;
        if (vlVar != null && this.s == null && this.r == null) {
            vlVar.o(de0Var);
            this.x = null;
        }
        de0Var.b();
        this.w = l14Var;
        c();
    }

    @Override
    public final void updateColors() {
        gz3 gz3Var = this.O;
        try {
            int v0 = pqb.v0(pqb.Ef, gz3Var.s);
            int v02 = pqb.v0(pqb.Gf, gz3Var.s);
            int k = gz3Var.k();
            if (v0 == this.K && v02 == this.L && k == this.M && this.N == this.H) {
                return;
            }
            this.K = v0;
            this.L = v02;
            this.M = k;
            this.N = this.H;
            d();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (qj5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    public dz3(gz3 gz3Var, Context context, int i, boolean z) {
        super(context);
        this.O = gz3Var;
        setFocusable(true);
        this.N = -1.0f;
        this.h = false;
        this.n = z;
        if (z) {
            setBackground(pqb.Y(gz3Var.k(), 8, 8));
        }
        de0 de0Var = new de0(context);
        this.d = de0Var;
        de0Var.x = false;
        de0Var.setImageDrawable(context.getResources().getDrawable(i).mutate());
        d();
        addView(de0Var);
    }

    public dz3(gz3 gz3Var, Context context, TLRPC.Document document) {
        super(context);
        this.O = gz3Var;
        setFocusable(true);
        this.N = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        az3 az3Var = new az3(this, context);
        this.d = az3Var;
        az3Var.x = false;
        this.s = document;
        this.c = true;
        az3Var.setColorFilter(gz3Var.getEmojiColorFilter());
        addView(az3Var);
        int i = fn8.M;
        fn8 fn8Var = new fn8(1, gz3Var.s, context);
        this.f = fn8Var;
        fn8Var.setAlpha(0.0f);
        fn8Var.setScaleX(0.0f);
        fn8Var.setScaleY(0.0f);
        f();
        addView(fn8Var);
        d();
    }

    public dz3(gz3 gz3Var, Context context, long j) {
        super(context);
        this.O = gz3Var;
        setFocusable(true);
        this.N = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        mb0 mb0Var = new mb0((byte) 4, context, this);
        this.d = mb0Var;
        mb0Var.x = false;
        this.r = Long.valueOf(j);
        this.c = true;
        mb0Var.setColorFilter(gz3Var.getEmojiColorFilter());
        addView(mb0Var);
        int i = fn8.M;
        fn8 fn8Var = new fn8(1, gz3Var.s, context);
        this.f = fn8Var;
        fn8Var.setAlpha(0.0f);
        fn8Var.setScaleX(0.0f);
        fn8Var.setScaleY(0.0f);
        f();
        addView(fn8Var);
        d();
    }
}
