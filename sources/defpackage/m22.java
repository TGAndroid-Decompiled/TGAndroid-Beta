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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class m22 extends g12 implements ss7 {
    public final ux0 M;
    public boolean N;
    public long O;
    public long P;
    public long Q;
    public int R;
    public long S;
    public int T;
    public String U;
    public boolean V;
    public final g22 W;
    public final tx0 a0;
    public final woa b0;
    public final c8 c0;
    public final c8 d0;
    public int e0;
    public boolean f0;
    public boolean g0;
    public int h0;
    public boolean i0;
    public boolean j0;
    public final d22 k0;
    public boolean l0;
    public int m0;
    public final Paint n0;
    public boolean o0;
    public int p0;

    public m22(s12 s12Var, wue wueVar, Context context) {
        super(s12Var, wueVar, context);
        this.k0 = new d22(this, (byte) 2);
        this.n0 = new Paint();
        this.p0 = -1;
        woa a = this.d.k2.E().a(0, 2131231253);
        this.b0 = a;
        a.setVisibility(8);
        a.e(2131296502, 2131232087, rf6.M0(2131752855, null));
        c8 e = a.e(2131296508, 2131232375, rf6.M0(2131752840, null));
        this.c0 = e;
        e.setVisibility(8);
        a.e(2131296506, 2131232357, rf6.M0(2131752854, null));
        c8 e2 = a.e(2131296492, 2131232198, rf6.M0(2131754383, null));
        this.d0 = e2;
        e2.setVisibility(8);
        a.e(2131296512, 2131231848, rf6.M0(2131752837, null));
        a.e(2131296507, 2131232348, rf6.M0(2131752853, null));
        a.e(2131296497, 2131232123, rf6.M0(2131752858, null));
        ux0 ux0Var = new ux0(this, context, wueVar, ave.u0(ave.b5, this.c), (byte) 1);
        this.M = ux0Var;
        tx0 tx0Var = new tx0((byte) 1, context, this);
        this.a0 = tx0Var;
        tx0Var.addView(ux0Var, g2i.c(-1.0f, -1));
        tx0Var.setScrollListener(new d22(this, (byte) 3));
        tx0Var.setScrollEndListener(new d22(this, (byte) 4));
        tx0Var.setDelegate(new e22(this));
        tx0Var.setIsKeyboardVisible(new e22(this));
        addView(tx0Var, g2i.c(-1.0f, -1));
        g22 g22Var = new g22(context, wueVar);
        this.W = g22Var;
        addView(g22Var, g2i.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 84.0f));
        ux0Var.setWebViewProgressListener(new lx(this, (byte) 5));
        ws7.e().b(this, ws7.w4);
    }

    private int getCaptureColor() {
        if (this.g0) {
            return this.h0;
        }
        return ave.u0(ave.b5, this.c);
    }

    @Override
    public final void A(boolean z) {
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
    public final void B() {
        this.d.u(false, false);
    }

    @Override
    public final void C() {
        if (!this.j0) {
            this.f0 = false;
            ux0 ux0Var = this.M;
            if (ux0Var.a0) {
                ux0Var.f();
                this.V = true;
            }
        }
    }

    @Override
    public final void H(boolean z) {
        if (z) {
            tx0 tx0Var = this.a0;
            float topActionBarOffsetY = tx0Var.getTopActionBarOffsetY() + (-tx0Var.getOffsetY());
            if (tx0Var.getSwipeOffsetY() != topActionBarOffsetY) {
                tx0Var.d(topActionBarOffsetY);
            }
        }
    }

    @Override
    public final void I(int i) {
        ux0 ux0Var = this.M;
        if (i == -1) {
            if (!ux0Var.A()) {
                c0();
                return;
            }
            return;
        }
        s12 s12Var = this.d;
        if (i == 2131296502) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.O);
            s12Var.n1.presentFragment(new wu1(bundle));
            s12Var.dismiss();
            return;
        }
        int i2 = 0;
        if (i == 2131296506) {
            if (ux0Var.getWebView() != null) {
                ux0Var.getWebView().animate().cancel();
                ux0Var.getWebView().animate().alpha(0.0f).start();
            }
            g22 g22Var = this.W;
            g22Var.setLoadProgress(0.0f);
            g22Var.setAlpha(1.0f);
            g22Var.setVisibility(0);
            ux0Var.setBotUser(gg7.w1(this.T).b2(Long.valueOf(this.O)));
            ux0Var.p(this.T, this.O);
            ws7.f(ux0Var.Q).d(new hv0(ux0Var, (byte) 1));
        } else if (i == 2131296497) {
            ArrayList<mkb> arrayList = cw6.e0(this.T).b.bots;
            int size = arrayList.size();
            while (i2 < size) {
                mkb mkbVar = arrayList.get(i2);
                i2++;
                mkb mkbVar2 = mkbVar;
                if (mkbVar2.bot_id == this.O) {
                    s12Var.D0(mkbVar2, gg7.w1(this.T).b2(Long.valueOf(this.O)));
                    return;
                }
            }
        } else if (i == 2131296508) {
            ux0Var.getClass();
            ux0Var.T = System.currentTimeMillis();
            ux0Var.v("settings_button_pressed", null);
        } else if (i == 2131296492) {
            cw6.e0(this.T).A0(this.O, cw6.i2 ? 1 : 0, null);
        } else if (i == 2131296512) {
            j4h.u(getContext(), rf6.M0(2131752836, null));
        } else if (i == 2131296507) {
            bg9.z0(this.T, getContext(), new j41(w21.a(getContext()), this.c), this.O);
        }
    }

    @Override
    public final void L(int i, int i2) {
        int i3;
        s12 s12Var = this.d;
        tx0 tx0Var = this.a0;
        tx0Var.e = s12Var.N0();
        if (s12Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        s12Var.M = true;
        if (i3 < 0) {
            i3 = 0;
        }
        float f = i3;
        if (tx0Var.getOffsetY() != f) {
            this.N = true;
            tx0Var.setOffsetY(f);
            this.N = false;
        }
    }

    @Override
    public final void T(g12 g12Var) {
        CharSequence r = iif.r(gg7.w1(this.T).b2(Long.valueOf(this.O)));
        int i = 0;
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(pm.M(20.0f));
            r = wx3.m(r, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        setHeaderTitle(r);
        this.a0.setSwipeOffsetY(0.0f);
        ux0 ux0Var = this.M;
        if (ux0Var.getWebView() != null) {
            ux0Var.getWebView().scrollTo(0, 0);
        }
        e eVar = this.d.n1;
        if (eVar != null) {
            ux0Var.setParentActivity(eVar.getParentActivity());
        }
        if (!ux0Var.V) {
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
        pm.h3(new d22(this, (byte) 0));
    }

    @Override
    public final void V() {
        tx0 tx0Var = this.a0;
        tx0Var.d(tx0Var.getTopActionBarOffsetY() + (-tx0Var.getOffsetY()));
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final void b0(wr wrVar) {
        int captureColor = getCaptureColor();
        wrVar.a(captureColor >>> 16);
        wrVar.a(captureColor & 65535);
    }

    public final boolean c0() {
        String str;
        if (this.i0) {
            s8d b2 = gg7.w1(this.T).b2(Long.valueOf(this.O));
            if (b2 != null) {
                str = uv2.m(0, b2.first_name, b2.last_name);
            } else {
                str = null;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = str;
            bfVar.X = rf6.M0(2131752860, null);
            alertDialog$Builder.j(rf6.M0(2131752859, null), new e22(this));
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            bfVar.show();
            bwe.X((TextView) bfVar.d(-1), ave.k7, this.c);
            return false;
        }
        this.d.dismiss();
        return true;
    }

    public final void d0() {
        if (!this.j0) {
            s12 s12Var = this.d;
            boolean z = s12Var.Q;
            e eVar = s12Var.n1;
            if (!z) {
                if (s12Var.K1 == this || s12Var.L1 == this) {
                    if ((eVar instanceof wu1) && ((wu1) eVar).q1.J() > pm.M(20.0f)) {
                        pm.x1(eVar.getFragmentView());
                        pm.i3(new d22(this, (byte) 1), 250L);
                        return;
                    }
                    setFocusable(true);
                    s12Var.u(true, true);
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.B1;
        ux0 ux0Var = this.M;
        if (i == i3) {
            if (this.Q == ((Long) objArr[0]).longValue()) {
                ux0Var.f();
                this.V = true;
                this.d.dismiss();
            }
        } else if (i == ws7.w4) {
            ux0Var.n.b(ave.u0(ave.b5, this.c), 153);
        }
    }

    @Override
    public final void f(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        tx0 tx0Var = this.a0;
        if (tx0Var.getVisibility() == 0 && tx0Var.getAlpha() > 0.0f) {
            int captureColor = getCaptureColor();
            Paint paint = this.n0;
            paint.setColor(captureColor);
            paint.setAlpha((int) (tx0Var.getAlpha() * Color.alpha(captureColor)));
            float x = tx0Var.getX();
            float y = tx0Var.getY();
            canvas2 = canvas;
            canvas2.drawRect(x, y, x + tx0Var.getWidth(), y + tx0Var.getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        h(canvas2, rectF, this.W, false);
    }

    @Override
    public int getButtonsHideOffset() {
        return pm.M(12.0f) + ((int) this.a0.getTopActionBarOffsetY());
    }

    @Override
    public int getCurrentItemTop() {
        tx0 tx0Var = this.a0;
        return (int) (tx0Var.getOffsetY() + tx0Var.getSwipeOffsetY());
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
        return pm.M(56.0f) + getListTopPadding();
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

    public ww0 getWebViewContainer() {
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

    public void setDelegate(aw0 aw0Var) {
        this.M.setDelegate(aw0Var);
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
    public final void w() {
        ws7.f(this.T).n(this, ws7.B1);
        ws7.e().n(this, ws7.w4);
        voa E = this.d.k2.E();
        woa woaVar = this.b0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = woaVar.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        E.removeView(woaVar);
        this.M.f();
        this.j0 = true;
        pm.r(this.k0);
    }

    @Override
    public final boolean z() {
        c0();
        return false;
    }
}
