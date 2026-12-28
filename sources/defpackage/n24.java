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
public class n24 extends ViewGroup implements tie {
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
    public final q24 R;
    public Long a;
    public boolean b;
    public final boolean c;
    public final cg0 d;
    public final pa9 e;
    public final qt8 f;
    public final boolean h;
    public final boolean n;
    public Long r;
    public TLRPC.Document s;
    public i44 w;
    public cn x;
    public boolean y;

    public n24(q24 q24Var, Context context, int i) {
        super(context);
        this.R = q24Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.h = true;
        this.n = false;
        setBackground(aje.L(q24Var.k(), 0, 0));
        pa9 pa9Var = new pa9(i, nm.M(24.0f), nm.M(24.0f), false, null);
        this.e = pa9Var;
        pa9Var.setBounds(nm.M(3.0f), nm.M(3.0f), nm.M(27.0f), nm.M(27.0f));
        pa9Var.N(this);
        pa9Var.F(true);
        pa9Var.start();
        d();
    }

    private void setColor(int i) {
        q24 q24Var = this.R;
        int i2 = q24Var.W;
        if (i2 == 5 || i2 == 7) {
            i = q24Var.T;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        cg0 cg0Var = this.d;
        if (cg0Var != null && !this.c) {
            cg0Var.setColorFilter(porterDuffColorFilter);
            cg0Var.invalidate();
        }
        pa9 pa9Var = this.e;
        if (pa9Var != null) {
            pa9Var.setColorFilter(porterDuffColorFilter);
            invalidate();
        }
    }

    public final void a(Boolean bool) {
        qt8 qt8Var = this.f;
        if (qt8Var == null) {
            return;
        }
        this.I = bool;
        if (bool == null) {
            e(false);
            return;
        }
        e(true);
        if (bool.booleanValue()) {
            qt8Var.setImageResource(2131232259);
            return;
        }
        Drawable mutate = getResources().getDrawable(2131232241).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        qt8Var.setImageDrawable(mutate);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.yf));
        hashSet.add(Integer.valueOf(aje.Af));
        hashSet.add(Integer.valueOf(aje.Fl));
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
        yt5 yt5Var;
        TLRPC.PhotoSize y;
        x7c x7cVar;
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
                    int i = b6f.w0;
                    q24 q24Var = this.R;
                    if (document != null) {
                        m = cn.l(i, q24Var.V, document);
                        this.x = m;
                    } else {
                        m = cn.m(i, this.r.longValue(), null, q24Var.V);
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
            i44 i44Var = this.w;
            if (i44Var != null) {
                TLRPC.StickerSet stickerSet = i44Var.b;
                if (stickerSet == null || (y = og4.y(stickerSet.thumbs, 90, false, null, false)) == null) {
                    yt5Var = null;
                } else {
                    if (stickerSet.access_hash != 0) {
                        ?? tLObject = new TLObject();
                        tLObject.id = stickerSet.id;
                        tLObject.access_hash = stickerSet.access_hash;
                        x7cVar = tLObject;
                    } else {
                        ?? tLObject2 = new TLObject();
                        tLObject2.short_name = stickerSet.short_name;
                        x7cVar = tLObject2;
                    }
                    x7c x7cVar2 = x7cVar;
                    TLRPC.FileLocation fileLocation = y.location;
                    yt5Var = yt5.h(fileLocation, y.size, null, null, null, 1, fileLocation.dc_id, x7cVar2, y.type);
                }
                this.d.o(yt5Var, "24_24", null, null, this.w);
                if (this.w.d != null) {
                    sy6.e0(b6f.w0).o0(this.w.d, false);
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
        q24 q24Var = this.R;
        int k = q24Var.k();
        wie wieVar = q24Var.s;
        aje.G1(background, k, false);
        if (q24Var.S) {
            setColor(ro2.p(aje.u0(aje.Fl, wieVar), (int) (nm.V1(0.4f, 0.8f, this.K) * 255.0f)));
            return;
        }
        setColor(ro2.f(this.K, aje.u0(aje.yf, wieVar), aje.u0(aje.Af, wieVar)));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        pa9 pa9Var = this.e;
        if (pa9Var != null && this.H) {
            pa9Var.draw(canvas);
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
        qt8 qt8Var = this.f;
        qt8Var.setScaleX(f3);
        qt8Var.setScaleY(this.J);
        qt8Var.setAlpha(this.J);
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        qt8Var.setVisibility(i);
    }

    public final void f() {
        qt8 qt8Var = this.f;
        if (qt8Var != null && !qt8Var.h && (getDrawable() instanceof cn)) {
            if (((cn) getDrawable()).c()) {
                qt8Var.setImageReceiver(null);
                qt8Var.setColor(this.R.T);
                return;
            }
            tm tmVar = ((cn) getDrawable()).k;
            if (tmVar != null) {
                qt8Var.setImageReceiver(tmVar);
                qt8Var.invalidate();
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
            ofFloat.addUpdateListener(new ht1(this, (byte) 26));
            this.M.addListener(new y7(this, z, (byte) 28));
            ValueAnimator valueAnimator2 = this.M;
            if (ep5.d()) {
                j = 0;
            } else {
                j = 350;
            }
            valueAnimator2.setDuration(j);
            this.M.setInterpolator(h63.h);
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
        if (ep5.b(this)) {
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
            i44 i44Var = this.w;
            if (i44Var != null && (stickerSet = i44Var.b) != null && (str = stickerSet.title) != null) {
                contentDescription = str;
            } else {
                TLRPC.Document document = this.s;
                if (document != null) {
                    contentDescription = xa7.W(document, null, null);
                } else {
                    Long l = this.r;
                    if (l != null && (e = cn.e(b6f.w0, l.longValue())) != null) {
                        contentDescription = xa7.W(e, null, null);
                    }
                }
            }
        }
        Boolean bool = this.I;
        if (bool != null && !bool.booleanValue()) {
            String M0 = ki6.M0(2131750754, null);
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
        qt8 qt8Var = this.f;
        if (qt8Var != null) {
            int i7 = i3 - i;
            int i8 = i4 - i2;
            qt8Var.layout(i7 - qt8Var.getMeasuredWidth(), i8 - qt8Var.getMeasuredHeight(), i7, i8);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(nm.M(30.0f), nm.M(30.0f));
        cg0 cg0Var = this.d;
        if (cg0Var != null) {
            cg0Var.measure(View.MeasureSpec.makeMeasureSpec(nm.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(24.0f), 1073741824));
        }
        qt8 qt8Var = this.f;
        if (qt8Var != null) {
            qt8Var.measure(View.MeasureSpec.makeMeasureSpec(nm.M(12.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(12.0f), 1073741824));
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

    public void setStickerThumb(i44 i44Var) {
        if (i44Var != null && i44Var.b == null) {
            i44Var = null;
        }
        i44 i44Var2 = this.w;
        if (i44Var2 != null && i44Var != null && i44Var2.b.id == i44Var.b.id) {
            return;
        }
        cn cnVar = this.x;
        cg0 cg0Var = this.d;
        if (cnVar != null && this.s == null && this.r == null) {
            cnVar.o(cg0Var);
            this.x = null;
        }
        cg0Var.c();
        this.w = i44Var;
        c();
    }

    @Override
    public final void updateColors() {
        q24 q24Var = this.R;
        try {
            int u0 = aje.u0(aje.yf, q24Var.s);
            int u02 = aje.u0(aje.Af, q24Var.s);
            int k = q24Var.k();
            if (u0 == this.N && u02 == this.O && k == this.P && this.Q == this.K) {
                return;
            }
            this.N = u0;
            this.O = u02;
            this.P = k;
            this.Q = this.K;
            d();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (ep5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    public n24(q24 q24Var, Context context, int i, boolean z) {
        super(context);
        this.R = q24Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.h = false;
        this.n = z;
        if (z) {
            setBackground(aje.W(q24Var.k(), 8, 8));
        }
        cg0 cg0Var = new cg0(context);
        this.d = cg0Var;
        cg0Var.x = false;
        cg0Var.setImageDrawable(context.getResources().getDrawable(i).mutate());
        d();
        addView(cg0Var);
    }

    public n24(q24 q24Var, Context context, TLRPC.Document document) {
        super(context);
        this.R = q24Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        k24 k24Var = new k24(this, context);
        this.d = k24Var;
        k24Var.x = false;
        this.s = document;
        this.c = true;
        k24Var.setColorFilter(q24Var.getEmojiColorFilter());
        addView(k24Var);
        int i = qt8.P;
        qt8 qt8Var = new qt8(1, q24Var.s, context);
        this.f = qt8Var;
        qt8Var.setAlpha(0.0f);
        qt8Var.setScaleX(0.0f);
        qt8Var.setScaleY(0.0f);
        f();
        addView(qt8Var);
        d();
    }

    public n24(q24 q24Var, Context context, long j) {
        super(context);
        this.R = q24Var;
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
        od0Var.setColorFilter(q24Var.getEmojiColorFilter());
        addView(od0Var);
        int i = qt8.P;
        qt8 qt8Var = new qt8(1, q24Var.s, context);
        this.f = qt8Var;
        qt8Var.setAlpha(0.0f);
        qt8Var.setScaleX(0.0f);
        qt8Var.setScaleY(0.0f);
        f();
        addView(qt8Var);
        d();
    }
}
