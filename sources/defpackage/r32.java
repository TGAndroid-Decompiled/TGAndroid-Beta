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
public final class r32 extends k22 implements zr7 {
    public final mx0 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public String R;
    public boolean S;
    public final l32 T;
    public final lx0 U;
    public final hra V;
    public final a8 W;
    public final a8 a0;
    public int b0;
    public boolean c0;
    public boolean d0;
    public int e0;
    public boolean f0;
    public boolean g0;
    public final h32 h0;
    public boolean i0;
    public int j0;
    public final Paint k0;
    public boolean l0;
    public int m0;

    public r32(w22 w22Var, rtb rtbVar, Context context) {
        super(w22Var, rtbVar, context);
        this.h0 = new h32(this, (byte) 2);
        this.k0 = new Paint();
        this.m0 = -1;
        hra a = this.d.h2.E().a(0, 2131231250);
        this.V = a;
        a.setVisibility(8);
        a.e(2131296502, 2131232080, of6.M0(2131752885, null));
        a8 e = a.e(2131296508, 2131232368, of6.M0(2131752870, null));
        this.W = e;
        e.setVisibility(8);
        a.e(2131296506, 2131232350, of6.M0(2131752884, null));
        a8 e2 = a.e(2131296492, 2131232191, of6.M0(2131754383, null));
        this.a0 = e2;
        e2.setVisibility(8);
        a.e(2131296512, 2131231842, of6.M0(2131752867, null));
        a.e(2131296507, 2131232341, of6.M0(2131752883, null));
        a.e(2131296497, 2131232116, of6.M0(2131752888, null));
        mx0 mx0Var = new mx0(this, context, rtbVar, wtb.v0(wtb.h5, this.c), (byte) 1);
        this.J = mx0Var;
        lx0 lx0Var = new lx0((byte) 1, context, this);
        this.U = lx0Var;
        lx0Var.addView(mx0Var, sye.c(-1.0f, -1));
        lx0Var.setScrollListener(new h32(this, (byte) 3));
        lx0Var.setScrollEndListener(new h32(this, (byte) 4));
        lx0Var.setDelegate(new i32(this));
        lx0Var.setIsKeyboardVisible(new i32(this));
        addView(lx0Var, sye.c(-1.0f, -1));
        l32 l32Var = new l32(context, rtbVar);
        this.T = l32Var;
        addView(l32Var, sye.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 84.0f));
        mx0Var.setWebViewProgressListener(new sw(this, (byte) 5));
        ds7.e().b(this, ds7.q4);
    }

    private int getCaptureColor() {
        if (this.d0) {
            return this.e0;
        }
        return wtb.v0(wtb.h5, this.c);
    }

    @Override
    public final void A() {
        this.d.u(false, false);
    }

    @Override
    public final void B() {
        if (!this.g0) {
            this.c0 = false;
            mx0 mx0Var = this.J;
            if (mx0Var.U) {
                mx0Var.f();
                this.S = true;
            }
        }
    }

    @Override
    public final void I(boolean z) {
        if (z) {
            lx0 lx0Var = this.U;
            float topActionBarOffsetY = lx0Var.getTopActionBarOffsetY() + (-lx0Var.getOffsetY());
            if (lx0Var.getSwipeOffsetY() != topActionBarOffsetY) {
                lx0Var.d(topActionBarOffsetY);
            }
        }
    }

    @Override
    public final void J(int i) {
        mx0 mx0Var = this.J;
        if (i == -1) {
            if (!mx0Var.A()) {
                c0();
                return;
            }
            return;
        }
        w22 w22Var = this.d;
        if (i == 2131296502) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.L);
            w22Var.k1.presentFragment(new bw1(bundle));
            w22Var.dismiss();
            return;
        }
        int i2 = 0;
        if (i == 2131296506) {
            if (mx0Var.getWebView() != null) {
                mx0Var.getWebView().animate().cancel();
                mx0Var.getWebView().animate().alpha(0.0f).start();
            }
            l32 l32Var = this.T;
            l32Var.setLoadProgress(0.0f);
            l32Var.setAlpha(1.0f);
            l32Var.setVisibility(0);
            mx0Var.setBotUser(yg7.s1(this.Q).X1(Long.valueOf(this.L)));
            mx0Var.p(this.Q, this.L);
            ds7.f(mx0Var.N).d(new zu0(mx0Var, (byte) 1));
        } else if (i == 2131296497) {
            ArrayList<TLRPC.TL_attachMenuBot> arrayList = gw6.d0(this.Q).b.bots;
            int size = arrayList.size();
            while (i2 < size) {
                TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList.get(i2);
                i2++;
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                if (tL_attachMenuBot2.bot_id == this.L) {
                    w22Var.E0(tL_attachMenuBot2, yg7.s1(this.Q).X1(Long.valueOf(this.L)));
                    return;
                }
            }
        } else if (i == 2131296508) {
            mx0Var.getClass();
            mx0Var.Q = System.currentTimeMillis();
            mx0Var.v("settings_button_pressed", null);
        } else if (i == 2131296492) {
            gw6.d0(this.Q).z0(this.L, gw6.f2 ? 1 : 0, null);
        } else if (i == 2131296512) {
            k11.u(getContext(), of6.M0(2131752866, null));
        } else if (i == 2131296507) {
            xg9.z0(this.Q, getContext(), new b41(m21.a(getContext()), this.c), this.L);
        }
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        w22 w22Var = this.d;
        lx0 lx0Var = this.U;
        lx0Var.e = w22Var.N0();
        if (w22Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        w22Var.J = true;
        if (i3 < 0) {
            i3 = 0;
        }
        float f = i3;
        if (lx0Var.getOffsetY() != f) {
            this.K = true;
            lx0Var.setOffsetY(f);
            this.K = false;
        }
    }

    @Override
    public final void T(k22 k22Var) {
        CharSequence r = lhc.r(yg7.s1(this.Q).X1(Long.valueOf(this.L)));
        int i = 0;
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(ol.M(20.0f));
            r = sx3.m(r, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        setHeaderTitle(r);
        this.U.setSwipeOffsetY(0.0f);
        mx0 mx0Var = this.J;
        if (mx0Var.getWebView() != null) {
            mx0Var.getWebView().scrollTo(0, 0);
        }
        e eVar = this.d.k1;
        if (eVar != null) {
            mx0Var.setParentActivity(eVar.getParentActivity());
        }
        if (!mx0Var.S) {
            i = 2131231275;
        }
        setHeaderBackIcon(i);
    }

    @Override
    public final void U() {
        if (this.J.O) {
            d0();
        }
        this.U.setSwipeOffsetAnimationDisallowed(false);
        ol.d3(new h32(this, (byte) 0));
    }

    @Override
    public final void V() {
        lx0 lx0Var = this.U;
        lx0Var.d(lx0Var.getTopActionBarOffsetY() + (-lx0Var.getOffsetY()));
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final void b0(uq uqVar) {
        int captureColor = getCaptureColor();
        uqVar.a(captureColor >>> 16);
        uqVar.a(captureColor & 65535);
    }

    public final boolean c0() {
        String str;
        if (this.f0) {
            TLRPC.User X1 = yg7.s1(this.Q).X1(Long.valueOf(this.L));
            if (X1 != null) {
                str = ix2.m(0, X1.first_name, X1.last_name);
            } else {
                str = null;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = str;
            pdVar.U = of6.M0(2131752890, null);
            alertDialog$Builder.j(of6.M0(2131752889, null), new i32(this));
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
            pdVar.show();
            uub.X((TextView) pdVar.c(-1), wtb.q7, this.c);
            return false;
        }
        this.d.dismiss();
        return true;
    }

    public final void d0() {
        if (!this.g0) {
            w22 w22Var = this.d;
            boolean z = w22Var.N;
            e eVar = w22Var.k1;
            if (!z) {
                if (w22Var.H1 == this || w22Var.I1 == this) {
                    if ((eVar instanceof bw1) && ((bw1) eVar).m1.R() > ol.M(20.0f)) {
                        ol.u1(eVar.getFragmentView());
                        ol.e3(new h32(this, (byte) 1), 250L);
                        return;
                    }
                    setFocusable(true);
                    w22Var.u(true, true);
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ds7.z1;
        mx0 mx0Var = this.J;
        if (i == i3) {
            if (this.N == ((Long) objArr[0]).longValue()) {
                mx0Var.f();
                this.S = true;
                this.d.dismiss();
            }
        } else if (i == ds7.q4) {
            mx0Var.n.b(wtb.v0(wtb.h5, this.c), 153);
        }
    }

    @Override
    public final void f(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        lx0 lx0Var = this.U;
        if (lx0Var.getVisibility() == 0 && lx0Var.getAlpha() > 0.0f) {
            int captureColor = getCaptureColor();
            Paint paint = this.k0;
            paint.setColor(captureColor);
            paint.setAlpha((int) (lx0Var.getAlpha() * Color.alpha(captureColor)));
            float x = lx0Var.getX();
            float y = lx0Var.getY();
            canvas2 = canvas;
            canvas2.drawRect(x, y, x + lx0Var.getWidth(), y + lx0Var.getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        h(canvas2, rectF, this.T, false);
    }

    @Override
    public int getButtonsHideOffset() {
        return ol.M(12.0f) + ((int) this.U.getTopActionBarOffsetY());
    }

    @Override
    public int getCurrentItemTop() {
        lx0 lx0Var = this.U;
        return (int) (lx0Var.getOffsetY() + lx0Var.getSwipeOffsetY());
    }

    @Override
    public int getCustomActionBarBackground() {
        return this.j0;
    }

    public int getCustomActionBarColorKey() {
        return this.m0;
    }

    @Override
    public int getCustomBackground() {
        return this.e0;
    }

    @Override
    public int getFirstOffset() {
        return ol.M(56.0f) + getListTopPadding();
    }

    @Override
    public int getImeMode() {
        return 2;
    }

    @Override
    public int getListTopPadding() {
        return (int) this.U.getOffsetY();
    }

    public String getStartCommand() {
        return this.R;
    }

    public ow0 getWebViewContainer() {
        return this.J;
    }

    @Override
    public final void j(ArrayList arrayList) {
        arrayList.add(this.U);
        arrayList.add(this.T);
    }

    @Override
    public final int q() {
        return 1;
    }

    @Override
    public final boolean r() {
        if (this.J.A()) {
            return true;
        }
        c0();
        return true;
    }

    @Override
    public final void requestLayout() {
        if (this.K) {
            return;
        }
        super.requestLayout();
    }

    public void setAllowSwipes(boolean z) {
        this.U.setAllowSwipes(z);
    }

    public void setCustomActionBarBackground(int i) {
        this.i0 = true;
        this.j0 = i;
    }

    public void setCustomActionBarColorKey(int i) {
        this.m0 = i;
    }

    public void setCustomActionBarColorsOverride(boolean z) {
        this.l0 = z;
    }

    public void setCustomBackground(int i) {
        this.e0 = i;
        this.d0 = true;
    }

    public void setDelegate(sv0 sv0Var) {
        this.J.setDelegate(sv0Var);
    }

    public void setMeasureOffsetY(int i) {
        this.b0 = i;
        this.U.requestLayout();
    }

    public void setNeedCloseConfirmation(boolean z) {
        this.f0 = z;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    @Override
    public final void v() {
        ds7.f(this.Q).n(this, ds7.z1);
        ds7.e().n(this, ds7.q4);
        gra E = this.d.h2.E();
        hra hraVar = this.V;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = hraVar.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        E.removeView(hraVar);
        this.J.f();
        this.g0 = true;
        ol.r(this.h0);
    }

    @Override
    public final boolean y() {
        c0();
        return false;
    }

    @Override
    public final void z(boolean z) {
        int i;
        if (this.g0) {
            return;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.V.setVisibility(i);
    }
}
