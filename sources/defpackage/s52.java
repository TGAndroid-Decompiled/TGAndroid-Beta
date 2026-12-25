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
public final class s52 extends m42 implements r28 {
    public final jz0 M;
    public boolean N;
    public long O;
    public long P;
    public long Q;
    public int R;
    public long S;
    public int T;
    public String U;
    public boolean V;
    public final m52 W;
    public final iz0 a0;
    public final c4b b0;
    public final c8 c0;
    public final c8 d0;
    public int e0;
    public boolean f0;
    public boolean g0;
    public int h0;
    public boolean i0;
    public boolean j0;
    public final j52 k0;
    public boolean l0;
    public int m0;
    public final Paint n0;
    public boolean o0;
    public int p0;

    public s52(y42 y42Var, z6c z6cVar, Context context) {
        super(y42Var, z6cVar, context);
        this.k0 = new j52(this, (byte) 2);
        this.n0 = new Paint();
        this.p0 = -1;
        c4b a = this.d.k2.F().a(0, 2131231253);
        this.b0 = a;
        a.setVisibility(8);
        a.e(2131296502, 2131232087, uo6.M0(2131752855, null));
        c8 e = a.e(2131296508, 2131232375, uo6.M0(2131752840, null));
        this.c0 = e;
        e.setVisibility(8);
        a.e(2131296506, 2131232357, uo6.M0(2131752854, null));
        c8 e2 = a.e(2131296492, 2131232198, uo6.M0(2131754383, null));
        this.d0 = e2;
        e2.setVisibility(8);
        a.e(2131296512, 2131231848, uo6.M0(2131752837, null));
        a.e(2131296507, 2131232348, uo6.M0(2131752853, null));
        a.e(2131296497, 2131232123, uo6.M0(2131752858, null));
        jz0 jz0Var = new jz0(this, context, z6cVar, d7c.u0(d7c.b5, this.c), (byte) 1);
        this.M = jz0Var;
        iz0 iz0Var = new iz0((byte) 1, context, this);
        this.a0 = iz0Var;
        iz0Var.addView(jz0Var, eff.c(-1.0f, -1));
        iz0Var.setScrollListener(new j52(this, (byte) 3));
        iz0Var.setScrollEndListener(new j52(this, (byte) 4));
        iz0Var.setDelegate(new k52(this));
        iz0Var.setIsKeyboardVisible(new k52(this));
        addView(iz0Var, eff.c(-1.0f, -1));
        m52 m52Var = new m52(context, z6cVar);
        this.W = m52Var;
        addView(m52Var, eff.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 84.0f));
        jz0Var.setWebViewProgressListener(new gy(this, (byte) 5));
        v28.e().b(this, v28.w4);
    }

    private int getCaptureColor() {
        if (this.g0) {
            return this.h0;
        }
        return d7c.u0(d7c.b5, this.c);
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
            jz0 jz0Var = this.M;
            if (jz0Var.a0) {
                jz0Var.f();
                this.V = true;
            }
        }
    }

    @Override
    public final void I(boolean z) {
        if (z) {
            iz0 iz0Var = this.a0;
            float topActionBarOffsetY = iz0Var.getTopActionBarOffsetY() + (-iz0Var.getOffsetY());
            if (iz0Var.getSwipeOffsetY() != topActionBarOffsetY) {
                iz0Var.d(topActionBarOffsetY);
            }
        }
    }

    @Override
    public final void J(int i) {
        jz0 jz0Var = this.M;
        if (i == -1) {
            if (!jz0Var.A()) {
                c0();
                return;
            }
            return;
        }
        y42 y42Var = this.d;
        if (i == 2131296502) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.O);
            y42Var.n1.presentFragment(new wx1(bundle));
            y42Var.dismiss();
            return;
        }
        int i2 = 0;
        if (i == 2131296506) {
            if (jz0Var.getWebView() != null) {
                jz0Var.getWebView().animate().cancel();
                jz0Var.getWebView().animate().alpha(0.0f).start();
            }
            m52 m52Var = this.W;
            m52Var.setLoadProgress(0.0f);
            m52Var.setAlpha(1.0f);
            m52Var.setVisibility(0);
            jz0Var.setBotUser(cq7.w1(this.T).b2(Long.valueOf(this.O)));
            jz0Var.p(this.T, this.O);
            v28.f(jz0Var.Q).d(new ww0(jz0Var, (byte) 1));
        } else if (i == 2131296497) {
            ArrayList<TLRPC.TL_attachMenuBot> arrayList = i57.e0(this.T).b.bots;
            int size = arrayList.size();
            while (i2 < size) {
                TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList.get(i2);
                i2++;
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                if (tL_attachMenuBot2.bot_id == this.O) {
                    y42Var.E0(tL_attachMenuBot2, cq7.w1(this.T).b2(Long.valueOf(this.O)));
                    return;
                }
            }
        } else if (i == 2131296508) {
            jz0Var.getClass();
            jz0Var.T = System.currentTimeMillis();
            jz0Var.v("settings_button_pressed", null);
        } else if (i == 2131296492) {
            i57.e0(this.T).A0(this.O, i57.i2 ? 1 : 0, null);
        } else if (i == 2131296512) {
            k31.u(getContext(), uo6.M0(2131752836, null));
        } else if (i == 2131296507) {
            gs9.A0(this.T, getContext(), new b61(n41.a(getContext()), this.c), this.O);
        }
    }

    @Override
    public final void M(int i, int i2) {
        int i3;
        y42 y42Var = this.d;
        iz0 iz0Var = this.a0;
        iz0Var.e = y42Var.N0();
        if (y42Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        y42Var.M = true;
        if (i3 < 0) {
            i3 = 0;
        }
        float f = i3;
        if (iz0Var.getOffsetY() != f) {
            this.N = true;
            iz0Var.setOffsetY(f);
            this.N = false;
        }
    }

    @Override
    public final void T(m42 m42Var) {
        CharSequence r = lvc.r(cq7.w1(this.T).b2(Long.valueOf(this.O)));
        int i = 0;
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(cn.M(20.0f));
            r = s24.m(r, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        setHeaderTitle(r);
        this.a0.setSwipeOffsetY(0.0f);
        jz0 jz0Var = this.M;
        if (jz0Var.getWebView() != null) {
            jz0Var.getWebView().scrollTo(0, 0);
        }
        e eVar = this.d.n1;
        if (eVar != null) {
            jz0Var.setParentActivity(eVar.getParentActivity());
        }
        if (!jz0Var.V) {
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
        cn.g3(new j52(this, (byte) 0));
    }

    @Override
    public final void V() {
        iz0 iz0Var = this.a0;
        iz0Var.d(iz0Var.getTopActionBarOffsetY() + (-iz0Var.getOffsetY()));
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
            TLRPC.User b2 = cq7.w1(this.T).b2(Long.valueOf(this.O));
            if (b2 != null) {
                str = h03.m(0, b2.first_name, b2.last_name);
            } else {
                str = null;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            ef efVar = alertDialog$Builder.a;
            efVar.V = str;
            efVar.X = uo6.M0(2131752860, null);
            alertDialog$Builder.j(uo6.M0(2131752859, null), new k52(this));
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
            efVar.show();
            f8c.X((TextView) efVar.d(-1), d7c.k7, this.c);
            return false;
        }
        this.d.dismiss();
        return true;
    }

    public final void d0() {
        if (!this.j0) {
            y42 y42Var = this.d;
            boolean z = y42Var.Q;
            e eVar = y42Var.n1;
            if (!z) {
                if (y42Var.K1 == this || y42Var.L1 == this) {
                    if ((eVar instanceof wx1) && ((wx1) eVar).q1.J() > cn.M(20.0f)) {
                        cn.x1(eVar.getFragmentView());
                        cn.h3(new j52(this, (byte) 1), 250L);
                        return;
                    }
                    setFocusable(true);
                    y42Var.u(true, true);
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.B1;
        jz0 jz0Var = this.M;
        if (i == i3) {
            if (this.Q == ((Long) objArr[0]).longValue()) {
                jz0Var.f();
                this.V = true;
                this.d.dismiss();
            }
        } else if (i == v28.w4) {
            jz0Var.n.b(d7c.u0(d7c.b5, this.c), 153);
        }
    }

    @Override
    public final void f(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        iz0 iz0Var = this.a0;
        if (iz0Var.getVisibility() == 0 && iz0Var.getAlpha() > 0.0f) {
            int captureColor = getCaptureColor();
            Paint paint = this.n0;
            paint.setColor(captureColor);
            paint.setAlpha((int) (iz0Var.getAlpha() * Color.alpha(captureColor)));
            float x = iz0Var.getX();
            float y = iz0Var.getY();
            canvas2 = canvas;
            canvas2.drawRect(x, y, x + iz0Var.getWidth(), y + iz0Var.getHeight(), paint);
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
        iz0 iz0Var = this.a0;
        return (int) (iz0Var.getOffsetY() + iz0Var.getSwipeOffsetY());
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

    public ly0 getWebViewContainer() {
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

    public void setDelegate(ox0 ox0Var) {
        this.M.setDelegate(ox0Var);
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
        v28.f(this.T).n(this, v28.B1);
        v28.e().n(this, v28.w4);
        b4b F = this.d.k2.F();
        c4b c4bVar = this.b0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = c4bVar.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        F.removeView(c4bVar);
        this.M.f();
        this.j0 = true;
        cn.r(this.k0);
    }
}
