package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.TextPaint;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class u52 extends o42 implements f38 {
    public final kz0 M;
    public boolean N;
    public long O;
    public long P;
    public long Q;
    public int R;
    public long S;
    public int T;
    public String U;
    public boolean V;
    public final o52 W;
    public final jz0 a0;
    public final c5b b0;
    public final c8 c0;
    public final c8 d0;
    public int e0;
    public boolean f0;
    public boolean g0;
    public int h0;
    public boolean i0;
    public boolean j0;
    public final l52 k0;
    public boolean l0;
    public int m0;
    public final Paint n0;
    public boolean o0;
    public int p0;

    public u52(a52 a52Var, h8c h8cVar, Context context) {
        super(a52Var, h8cVar, context);
        this.k0 = new l52(this, (byte) 2);
        this.n0 = new Paint();
        this.p0 = -1;
        c5b a = this.d.k2.E().a(0, 2131231253);
        this.b0 = a;
        a.setVisibility(8);
        a.e(2131296502, 2131232087, xo6.M0(2131752855, null));
        c8 e = a.e(2131296508, 2131232375, xo6.M0(2131752840, null));
        this.c0 = e;
        e.setVisibility(8);
        a.e(2131296506, 2131232357, xo6.M0(2131752854, null));
        c8 e2 = a.e(2131296492, 2131232198, xo6.M0(2131754383, null));
        this.d0 = e2;
        e2.setVisibility(8);
        a.e(2131296512, 2131231848, xo6.M0(2131752837, null));
        a.e(2131296507, 2131232348, xo6.M0(2131752853, null));
        a.e(2131296497, 2131232123, xo6.M0(2131752858, null));
        kz0 kz0Var = new kz0(this, context, h8cVar, l8c.u0(l8c.b5, this.c), (byte) 1);
        this.M = kz0Var;
        jz0 jz0Var = new jz0((byte) 1, context, this);
        this.a0 = jz0Var;
        jz0Var.addView(kz0Var, mgf.c(-1.0f, -1));
        jz0Var.setScrollListener(new l52(this, (byte) 3));
        jz0Var.setScrollEndListener(new l52(this, (byte) 4));
        jz0Var.setDelegate(new m52(this));
        jz0Var.setIsKeyboardVisible(new m52(this));
        addView(jz0Var, mgf.c(-1.0f, -1));
        o52 o52Var = new o52(context, h8cVar);
        this.W = o52Var;
        addView(o52Var, mgf.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 84.0f));
        kz0Var.setWebViewProgressListener(new gy(this, (byte) 5));
        j38.e().b(this, j38.w4);
    }

    private int getCaptureColor() {
        if (this.g0) {
            return this.h0;
        }
        return l8c.u0(l8c.b5, this.c);
    }

    @Override
    public final boolean A() {
        c0();
        return false;
    }

    @Override
    public final void B(boolean z) {
        int i;
        if (this.j0) {
            return;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.b0.setVisibility(i);
    }

    @Override
    public final void C() {
        this.d.u(false, false);
    }

    @Override
    public final void D() {
        if (!this.j0) {
            this.f0 = false;
            kz0 kz0Var = this.M;
            if (kz0Var.a0) {
                kz0Var.f();
                this.V = true;
            }
        }
    }

    @Override
    public final void I(boolean z) {
        if (z) {
            jz0 jz0Var = this.a0;
            float topActionBarOffsetY = jz0Var.getTopActionBarOffsetY() + (-jz0Var.getOffsetY());
            if (jz0Var.getSwipeOffsetY() != topActionBarOffsetY) {
                jz0Var.d(topActionBarOffsetY);
            }
        }
    }

    @Override
    public final void J(int i) {
        kz0 kz0Var = this.M;
        if (i == -1) {
            if (!kz0Var.A()) {
                c0();
                return;
            }
            return;
        }
        a52 a52Var = this.d;
        if (i == 2131296502) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.O);
            a52Var.n1.presentFragment(new yx1(bundle));
            a52Var.dismiss();
            return;
        }
        int i2 = 0;
        if (i == 2131296506) {
            if (kz0Var.getWebView() != null) {
                kz0Var.getWebView().animate().cancel();
                kz0Var.getWebView().animate().alpha(0.0f).start();
            }
            o52 o52Var = this.W;
            o52Var.setLoadProgress(0.0f);
            o52Var.setAlpha(1.0f);
            o52Var.setVisibility(0);
            kz0Var.setBotUser(pq7.v1(this.T).a2(Long.valueOf(this.O)));
            kz0Var.p(this.T, this.O);
            j38.f(kz0Var.Q).d(new xw0(kz0Var, (byte) 1));
        } else if (i == 2131296497) {
            ArrayList<TLRPC.TL_attachMenuBot> arrayList = x57.e0(this.T).b.bots;
            int size = arrayList.size();
            while (i2 < size) {
                TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList.get(i2);
                i2++;
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                if (tL_attachMenuBot2.bot_id == this.O) {
                    a52Var.E0(tL_attachMenuBot2, pq7.v1(this.T).a2(Long.valueOf(this.O)));
                    return;
                }
            }
        } else if (i == 2131296508) {
            kz0Var.getClass();
            kz0Var.T = System.currentTimeMillis();
            kz0Var.v("settings_button_pressed", null);
        } else if (i == 2131296492) {
            x57.e0(this.T).A0(this.O, x57.i2 ? 1 : 0, null);
        } else if (i == 2131296512) {
            m31.u(getContext(), xo6.M0(2131752836, null));
        } else if (i == 2131296507) {
            gt9.A0(this.T, getContext(), new d61(p41.a(getContext()), this.c), this.O);
        }
    }

    @Override
    public final void M(int i, int i2) {
        int i3;
        a52 a52Var = this.d;
        jz0 jz0Var = this.a0;
        jz0Var.e = a52Var.N0();
        if (a52Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        a52Var.M = true;
        if (i3 < 0) {
            i3 = 0;
        }
        float f = i3;
        if (jz0Var.getOffsetY() != f) {
            this.N = true;
            jz0Var.setOffsetY(f);
            this.N = false;
        }
    }

    @Override
    public final void T(o42 o42Var) {
        CharSequence r = uwc.r(pq7.v1(this.T).a2(Long.valueOf(this.O)));
        int i = 0;
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(cn.M(20.0f));
            r = u24.m(r, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        setHeaderTitle(r);
        this.a0.setSwipeOffsetY(0.0f);
        kz0 kz0Var = this.M;
        if (kz0Var.getWebView() != null) {
            kz0Var.getWebView().scrollTo(0, 0);
        }
        e eVar = this.d.n1;
        if (eVar != null) {
            kz0Var.setParentActivity(eVar.getParentActivity());
        }
        if (!kz0Var.V) {
            i = 2131231278;
        }
        setHeaderBackIcon(i);
    }

    @Override
    public final void U() {
        if (this.M.R) {
            d0();
        }
        this.a0.setSwipeOffsetAnimationDisallowed(false);
        cn.g3(new l52(this, (byte) 0));
    }

    @Override
    public final void V() {
        jz0 jz0Var = this.a0;
        jz0Var.d(jz0Var.getTopActionBarOffsetY() + (-jz0Var.getOffsetY()));
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final void b0(js jsVar) {
        int captureColor = getCaptureColor();
        jsVar.a(captureColor >>> 16);
        jsVar.a(captureColor & 65535);
    }

    public final boolean c0() {
        String str;
        if (this.i0) {
            TLRPC.User a2 = pq7.v1(this.T).a2(Long.valueOf(this.O));
            if (a2 != null) {
                str = j03.m(0, a2.first_name, a2.last_name);
            } else {
                str = null;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            ef efVar = alertDialog$Builder.a;
            efVar.V = str;
            efVar.X = xo6.M0(2131752860, null);
            alertDialog$Builder.j(xo6.M0(2131752859, null), new m52(this));
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
            efVar.show();
            n9c.X((TextView) efVar.d(-1), l8c.k7, this.c);
            return false;
        }
        this.d.dismiss();
        return true;
    }

    public final void d0() {
        if (!this.j0) {
            a52 a52Var = this.d;
            boolean z = a52Var.Q;
            e eVar = a52Var.n1;
            if (!z) {
                if (a52Var.K1 == this || a52Var.L1 == this) {
                    if ((eVar instanceof yx1) && ((yx1) eVar).q1.J() > cn.M(20.0f)) {
                        cn.x1(eVar.getFragmentView());
                        cn.h3(new l52(this, (byte) 1), 250L);
                        return;
                    }
                    setFocusable(true);
                    a52Var.u(true, true);
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = j38.B1;
        kz0 kz0Var = this.M;
        if (i == i3) {
            if (this.Q == ((Long) objArr[0]).longValue()) {
                kz0Var.f();
                this.V = true;
                this.d.dismiss();
            }
        } else if (i == j38.w4) {
            kz0Var.n.b(l8c.u0(l8c.b5, this.c), 153);
        }
    }

    @Override
    public final void f(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        jz0 jz0Var = this.a0;
        if (jz0Var.getVisibility() == 0 && jz0Var.getAlpha() > 0.0f) {
            int captureColor = getCaptureColor();
            Paint paint = this.n0;
            paint.setColor(captureColor);
            paint.setAlpha((int) (jz0Var.getAlpha() * Color.alpha(captureColor)));
            float x = jz0Var.getX();
            float y = jz0Var.getY();
            canvas2 = canvas;
            canvas2.drawRect(x, y, x + jz0Var.getWidth(), y + jz0Var.getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        h(canvas2, rectF, this.W, false);
    }

    @Override
    public int getButtonsHideOffset() {
        return cn.M(12.0f) + ((int) this.a0.getTopActionBarOffsetY());
    }

    @Override
    public int getCurrentItemTop() {
        jz0 jz0Var = this.a0;
        return (int) (jz0Var.getOffsetY() + jz0Var.getSwipeOffsetY());
    }

    @Override
    public int getCustomActionBarBackground() {
        return this.m0;
    }

    public int getCustomActionBarColorKey() {
        return this.p0;
    }

    @Override
    public int getCustomBackground() {
        return this.h0;
    }

    @Override
    public int getFirstOffset() {
        return cn.M(56.0f) + getListTopPadding();
    }

    @Override
    public int getImeMode() {
        return 2;
    }

    @Override
    public int getListTopPadding() {
        return (int) this.a0.getOffsetY();
    }

    public String getStartCommand() {
        return this.U;
    }

    public my0 getWebViewContainer() {
        return this.M;
    }

    @Override
    public final void j(ArrayList arrayList) {
        arrayList.add(this.a0);
        arrayList.add(this.W);
    }

    @Override
    public final int r() {
        return 1;
    }

    @Override
    public final void requestLayout() {
        if (this.N) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final boolean s() {
        if (this.M.A()) {
            return true;
        }
        c0();
        return true;
    }

    public void setAllowSwipes(boolean z) {
        this.a0.setAllowSwipes(z);
    }

    public void setCustomActionBarBackground(int i) {
        this.l0 = true;
        this.m0 = i;
    }

    public void setCustomActionBarColorKey(int i) {
        this.p0 = i;
    }

    public void setCustomActionBarColorsOverride(boolean z) {
        this.o0 = z;
    }

    public void setCustomBackground(int i) {
        this.h0 = i;
        this.g0 = true;
    }

    public void setDelegate(px0 px0Var) {
        this.M.setDelegate(px0Var);
    }

    public void setMeasureOffsetY(int i) {
        this.e0 = i;
        this.a0.requestLayout();
    }

    public void setNeedCloseConfirmation(boolean z) {
        this.i0 = z;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    @Override
    public final void x() {
        j38.f(this.T).n(this, j38.B1);
        j38.e().n(this, j38.w4);
        b5b E = this.d.k2.E();
        c5b c5bVar = this.b0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = c5bVar.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        E.removeView(c5bVar);
        this.M.f();
        this.j0 = true;
        cn.r(this.k0);
    }
}
