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
public class v54 extends ViewGroup implements w6c {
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
    public final y54 R;
    public Long a;
    public boolean b;
    public final boolean c;
    public final yg0 d;
    public final vi9 e;
    public final f19 f;
    public final boolean h;
    public final boolean n;
    public Long r;
    public TLRPC.Document s;
    public b84 w;
    public rn x;
    public boolean y;

    public v54(y54 y54Var, Context context, int i) {
        super(context);
        this.R = y54Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.h = true;
        this.n = false;
        setBackground(d7c.L(y54Var.k(), 0, 0));
        vi9 vi9Var = new vi9(i, cn.M(24.0f), cn.M(24.0f), false, null);
        this.e = vi9Var;
        vi9Var.setBounds(cn.M(3.0f), cn.M(3.0f), cn.M(27.0f), cn.M(27.0f));
        vi9Var.N(this);
        vi9Var.F(true);
        vi9Var.start();
        d();
    }

    private void setColor(int i) {
        y54 y54Var = this.R;
        int i2 = y54Var.W;
        if (i2 == 5 || i2 == 7) {
            i = y54Var.T;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        yg0 yg0Var = this.d;
        if (yg0Var != null && !this.c) {
            yg0Var.setColorFilter(porterDuffColorFilter);
            yg0Var.invalidate();
        }
        vi9 vi9Var = this.e;
        if (vi9Var != null) {
            vi9Var.setColorFilter(porterDuffColorFilter);
            invalidate();
        }
    }

    public final void a(Boolean bool) {
        f19 f19Var = this.f;
        if (f19Var == null) {
            return;
        }
        this.I = bool;
        if (bool == null) {
            e(false);
            return;
        }
        e(true);
        if (bool.booleanValue()) {
            f19Var.setImageResource(2131232259);
            return;
        }
        Drawable mutate = getResources().getDrawable(2131232241).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        f19Var.setImageDrawable(mutate);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.yf));
        hashSet.add(Integer.valueOf(d7c.Af));
        hashSet.add(Integer.valueOf(d7c.Fl));
    }

    public final void b() {
        in inVar;
        rn rnVar = this.x;
        if (rnVar != null && (inVar = rnVar.k) != null) {
            if (inVar.x() != null) {
                inVar.x().I(0);
                inVar.x().stop();
            } else if (inVar.l() != null) {
                inVar.l().stop();
            }
        }
    }

    public final void c() {
        tz5 tz5Var;
        TLRPC.PhotoSize y;
        TLRPC.InputStickerSet tL_inputStickerSetShortName;
        rn m;
        yg0 yg0Var = this.d;
        if (yg0Var == null) {
            return;
        }
        if (this.y && this.H) {
            rn rnVar = this.x;
            if (rnVar == null) {
                if (this.s != null || this.r != null) {
                    yg0Var.c();
                    TLRPC.Document document = this.s;
                    int i = yuc.w0;
                    y54 y54Var = this.R;
                    if (document != null) {
                        m = rn.l(i, y54Var.V, document);
                        this.x = m;
                    } else {
                        m = rn.m(i, this.r.longValue(), null, y54Var.V);
                        this.x = m;
                    }
                    m.b(yg0Var);
                    yg0Var.setImageDrawable(this.x);
                }
            } else {
                rnVar.o(yg0Var);
                this.x = null;
            }
            yg0Var.c();
            b84 b84Var = this.w;
            if (b84Var != null) {
                TLRPC.StickerSet stickerSet = b84Var.b;
                if (stickerSet == null || (y = mk4.y(stickerSet.thumbs, 90, false, null, false)) == null) {
                    tz5Var = null;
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
                    tz5Var = tz5.h(fileLocation, y.size, null, null, null, 1, fileLocation.dc_id, inputStickerSet, y.type);
                }
                this.d.o(tz5Var, "24_24", null, null, this.w);
                if (this.w.d != null) {
                    i57.e0(yuc.w0).o0(this.w.d, false);
                    this.w.d = null;
                }
            }
        } else {
            rn rnVar2 = this.x;
            if (rnVar2 != null) {
                rnVar2.o(yg0Var);
                this.x = null;
            }
            yg0Var.c();
        }
        if (this.y && this.H) {
            yg0Var.onAttachedToWindow();
        } else {
            yg0Var.onDetachedFromWindow();
        }
        f();
    }

    public final void d() {
        Drawable background = getBackground();
        y54 y54Var = this.R;
        int k = y54Var.k();
        z6c z6cVar = y54Var.s;
        d7c.G1(background, k, false);
        if (y54Var.S) {
            setColor(mr2.p(d7c.u0(d7c.Fl, z6cVar), (int) (cn.V1(0.4f, 0.8f, this.K) * 255.0f)));
            return;
        }
        setColor(mr2.f(this.K, d7c.u0(d7c.yf, z6cVar), d7c.u0(d7c.Af, z6cVar)));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        vi9 vi9Var = this.e;
        if (vi9Var != null && this.H) {
            vi9Var.draw(canvas);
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
        f19 f19Var = this.f;
        f19Var.setScaleX(f3);
        f19Var.setScaleY(this.J);
        f19Var.setAlpha(this.J);
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        f19Var.setVisibility(i);
    }

    public final void f() {
        f19 f19Var = this.f;
        if (f19Var != null && !f19Var.h && (getDrawable() instanceof rn)) {
            if (((rn) getDrawable()).c()) {
                f19Var.setImageReceiver(null);
                f19Var.setColor(this.R.T);
                return;
            }
            in inVar = ((rn) getDrawable()).k;
            if (inVar != null) {
                f19Var.setImageReceiver(inVar);
                f19Var.invalidate();
            }
        }
    }

    public final void g(boolean z, boolean z2) {
        long j;
        yg0 yg0Var = this.d;
        if ((yg0Var != null && yg0Var.getImageReceiver().W == null && !this.R.S) || this.L == z) {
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
            ofFloat.addUpdateListener(new av1(this, (byte) 26));
            this.M.addListener(new a8((byte) 28, this, z));
            ValueAnimator valueAnimator2 = this.M;
            if (yu5.d()) {
                j = 0;
            } else {
                j = 350;
            }
            valueAnimator2.setDuration(j);
            this.M.setInterpolator(k93.h);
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
        yg0 yg0Var = this.d;
        if (yg0Var != null) {
            return yg0Var.getImageReceiver().W;
        }
        return null;
    }

    @Override
    public final void invalidate() {
        if (yu5.b(this)) {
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
            b84 b84Var = this.w;
            if (b84Var != null && (stickerSet = b84Var.b) != null && (str = stickerSet.title) != null) {
                contentDescription = str;
            } else {
                TLRPC.Document document = this.s;
                if (document != null) {
                    contentDescription = qh7.W(document, null, null);
                } else {
                    Long l = this.r;
                    if (l != null && (e = rn.e(yuc.w0, l.longValue())) != null) {
                        contentDescription = qh7.W(e, null, null);
                    }
                }
            }
        }
        Boolean bool = this.I;
        if (bool != null && !bool.booleanValue()) {
            String M0 = uo6.M0(2131750754, null);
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
        yg0 yg0Var = this.d;
        if (yg0Var != null) {
            int i5 = (i3 - i) / 2;
            int i6 = (i4 - i2) / 2;
            yg0Var.layout(i5 - (yg0Var.getMeasuredWidth() / 2), i6 - (yg0Var.getMeasuredHeight() / 2), (yg0Var.getMeasuredWidth() / 2) + i5, (yg0Var.getMeasuredHeight() / 2) + i6);
        }
        f19 f19Var = this.f;
        if (f19Var != null) {
            int i7 = i3 - i;
            int i8 = i4 - i2;
            f19Var.layout(i7 - f19Var.getMeasuredWidth(), i8 - f19Var.getMeasuredHeight(), i7, i8);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(cn.M(30.0f), cn.M(30.0f));
        yg0 yg0Var = this.d;
        if (yg0Var != null) {
            yg0Var.measure(View.MeasureSpec.makeMeasureSpec(cn.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(24.0f), 1073741824));
        }
        f19 f19Var = this.f;
        if (f19Var != null) {
            f19Var.measure(View.MeasureSpec.makeMeasureSpec(cn.M(12.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(12.0f), 1073741824));
        }
    }

    @Override
    public final boolean performClick() {
        in inVar;
        rn rnVar = this.x;
        if (rnVar != null && (inVar = rnVar.k) != null) {
            if (inVar.l() != null) {
                inVar.l().y(0L, true, false);
            }
            inVar.v0(false);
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
        rn rnVar = this.x;
        yg0 yg0Var = this.d;
        if (rnVar != null) {
            rnVar.o(yg0Var);
            this.x = null;
        }
        yg0Var.c();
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
        rn rnVar = this.x;
        yg0 yg0Var = this.d;
        Long l2 = null;
        if (rnVar != null) {
            rnVar.o(yg0Var);
            this.x = null;
        }
        yg0Var.c();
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

    public void setStickerThumb(b84 b84Var) {
        if (b84Var != null && b84Var.b == null) {
            b84Var = null;
        }
        b84 b84Var2 = this.w;
        if (b84Var2 != null && b84Var != null && b84Var2.b.id == b84Var.b.id) {
            return;
        }
        rn rnVar = this.x;
        yg0 yg0Var = this.d;
        if (rnVar != null && this.s == null && this.r == null) {
            rnVar.o(yg0Var);
            this.x = null;
        }
        yg0Var.c();
        this.w = b84Var;
        c();
    }

    @Override
    public final void updateColors() {
        y54 y54Var = this.R;
        try {
            int u0 = d7c.u0(d7c.yf, y54Var.s);
            int u02 = d7c.u0(d7c.Af, y54Var.s);
            int k = y54Var.k();
            if (u0 == this.N && u02 == this.O && k == this.P && this.Q == this.K) {
                return;
            }
            this.N = u0;
            this.O = u02;
            this.P = k;
            this.Q = this.K;
            d();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (yu5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    public v54(y54 y54Var, Context context, int i, boolean z) {
        super(context);
        this.R = y54Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.h = false;
        this.n = z;
        if (z) {
            setBackground(d7c.W(y54Var.k(), 8, 8));
        }
        yg0 yg0Var = new yg0(context);
        this.d = yg0Var;
        yg0Var.x = false;
        yg0Var.setImageDrawable(context.getResources().getDrawable(i).mutate());
        d();
        addView(yg0Var);
    }

    public v54(y54 y54Var, Context context, TLRPC.Document document) {
        super(context);
        this.R = y54Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        s54 s54Var = new s54(this, context);
        this.d = s54Var;
        s54Var.x = false;
        this.s = document;
        this.c = true;
        s54Var.setColorFilter(y54Var.getEmojiColorFilter());
        addView(s54Var);
        int i = f19.P;
        f19 f19Var = new f19(1, y54Var.s, context);
        this.f = f19Var;
        f19Var.setAlpha(0.0f);
        f19Var.setScaleX(0.0f);
        f19Var.setScaleY(0.0f);
        f();
        addView(f19Var);
        d();
    }

    public v54(y54 y54Var, Context context, long j) {
        super(context);
        this.R = y54Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        ge0 ge0Var = new ge0((byte) 4, context, this);
        this.d = ge0Var;
        ge0Var.x = false;
        this.r = Long.valueOf(j);
        this.c = true;
        ge0Var.setColorFilter(y54Var.getEmojiColorFilter());
        addView(ge0Var);
        int i = f19.P;
        f19 f19Var = new f19(1, y54Var.s, context);
        this.f = f19Var;
        f19Var.setAlpha(0.0f);
        f19Var.setScaleX(0.0f);
        f19Var.setScaleY(0.0f);
        f();
        addView(f19Var);
        d();
    }
}
