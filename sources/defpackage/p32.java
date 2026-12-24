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
public final class p32 extends i22 implements tw7 {
    public final tx0 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public String R;
    public boolean S;
    public final j32 T;
    public final sx0 U;
    public final kxa V;
    public final c8 W;
    public final c8 a0;
    public int b0;
    public boolean c0;
    public boolean d0;
    public int e0;
    public boolean f0;
    public boolean g0;
    public final f32 h0;
    public boolean i0;
    public int j0;
    public final Paint k0;
    public boolean l0;
    public int m0;

    public p32(u22 u22Var, k0c k0cVar, Context context) {
        super(u22Var, k0cVar, context);
        this.h0 = new f32(this, (byte) 2);
        this.k0 = new Paint();
        this.m0 = -1;
        kxa a = this.d.h2.D().a(0, 2131231252);
        this.V = a;
        a.setVisibility(8);
        a.e(2131296502, 2131232086, wi6.M0(2131752887, null));
        c8 e = a.e(2131296508, 2131232374, wi6.M0(2131752872, null));
        this.W = e;
        e.setVisibility(8);
        a.e(2131296506, 2131232356, wi6.M0(2131752886, null));
        c8 e2 = a.e(2131296492, 2131232197, wi6.M0(2131754383, null));
        this.a0 = e2;
        e2.setVisibility(8);
        a.e(2131296512, 2131231847, wi6.M0(2131752869, null));
        a.e(2131296507, 2131232347, wi6.M0(2131752885, null));
        a.e(2131296497, 2131232122, wi6.M0(2131752890, null));
        tx0 tx0Var = new tx0(this, context, k0cVar, p0c.u0(p0c.b5, this.c), (byte) 1);
        this.J = tx0Var;
        sx0 sx0Var = new sx0((byte) 1, context, this);
        this.U = sx0Var;
        sx0Var.addView(tx0Var, o6f.c(-1.0f, -1));
        sx0Var.setScrollListener(new f32(this, (byte) 3));
        sx0Var.setScrollEndListener(new f32(this, (byte) 4));
        sx0Var.setDelegate(new g32(this));
        sx0Var.setIsKeyboardVisible(new g32(this));
        addView(sx0Var, o6f.c(-1.0f, -1));
        j32 j32Var = new j32(context, k0cVar);
        this.T = j32Var;
        addView(j32Var, o6f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 84.0f));
        tx0Var.setWebViewProgressListener(new dx(this, (byte) 5));
        xw7.e().b(this, xw7.v4);
    }

    private int getCaptureColor() {
        if (this.d0) {
            return this.e0;
        }
        return p0c.u0(p0c.b5, this.c);
    }

    @Override
    public final boolean A() {
        c0();
        return false;
    }

    @Override
    public final void B(boolean z) {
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

    @Override
    public final void C() {
        this.d.u(false, false);
    }

    @Override
    public final void D() {
        if (!this.g0) {
            this.c0 = false;
            tx0 tx0Var = this.J;
            if (tx0Var.U) {
                tx0Var.f();
                this.S = true;
            }
        }
    }

    @Override
    public final void I(boolean z) {
        if (z) {
            sx0 sx0Var = this.U;
            float topActionBarOffsetY = sx0Var.getTopActionBarOffsetY() + (-sx0Var.getOffsetY());
            if (sx0Var.getSwipeOffsetY() != topActionBarOffsetY) {
                sx0Var.d(topActionBarOffsetY);
            }
        }
    }

    @Override
    public final void J(int i) {
        tx0 tx0Var = this.J;
        if (i == -1) {
            if (!tx0Var.A()) {
                c0();
                return;
            }
            return;
        }
        u22 u22Var = this.d;
        if (i == 2131296502) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.L);
            u22Var.k1.presentFragment(new zv1(bundle));
            u22Var.dismiss();
            return;
        }
        int i2 = 0;
        if (i == 2131296506) {
            if (tx0Var.getWebView() != null) {
                tx0Var.getWebView().animate().cancel();
                tx0Var.getWebView().animate().alpha(0.0f).start();
            }
            j32 j32Var = this.T;
            j32Var.setLoadProgress(0.0f);
            j32Var.setAlpha(1.0f);
            j32Var.setVisibility(0);
            tx0Var.setBotUser(pk7.u1(this.Q).Z1(Long.valueOf(this.L)));
            tx0Var.p(this.Q, this.L);
            xw7.f(tx0Var.N).d(new gv0(tx0Var, (byte) 1));
        } else if (i == 2131296497) {
            ArrayList<TLRPC.TL_attachMenuBot> arrayList = uz6.e0(this.Q).b.bots;
            int size = arrayList.size();
            while (i2 < size) {
                TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList.get(i2);
                i2++;
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                if (tL_attachMenuBot2.bot_id == this.L) {
                    u22Var.E0(tL_attachMenuBot2, pk7.u1(this.Q).Z1(Long.valueOf(this.L)));
                    return;
                }
            }
        } else if (i == 2131296508) {
            tx0Var.getClass();
            tx0Var.Q = System.currentTimeMillis();
            tx0Var.v("settings_button_pressed", null);
        } else if (i == 2131296492) {
            uz6.e0(this.Q).A0(this.L, uz6.f2 ? 1 : 0, null);
        } else if (i == 2131296512) {
            s11.u(getContext(), wi6.M0(2131752868, null));
        } else if (i == 2131296507) {
            mm9.A0(this.Q, getContext(), new j41(u21.a(getContext()), this.c), this.L);
        }
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        u22 u22Var = this.d;
        sx0 sx0Var = this.U;
        sx0Var.e = u22Var.N0();
        if (u22Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        u22Var.J = true;
        if (i3 < 0) {
            i3 = 0;
        }
        float f = i3;
        if (sx0Var.getOffsetY() != f) {
            this.K = true;
            sx0Var.setOffsetY(f);
            this.K = false;
        }
    }

    @Override
    public final void T(i22 i22Var) {
        CharSequence r = moc.r(pk7.u1(this.Q).Z1(Long.valueOf(this.L)));
        int i = 0;
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(bm.M(20.0f));
            r = sy3.m(r, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        setHeaderTitle(r);
        this.U.setSwipeOffsetY(0.0f);
        tx0 tx0Var = this.J;
        if (tx0Var.getWebView() != null) {
            tx0Var.getWebView().scrollTo(0, 0);
        }
        e eVar = this.d.k1;
        if (eVar != null) {
            tx0Var.setParentActivity(eVar.getParentActivity());
        }
        if (!tx0Var.S) {
            i = 2131231277;
        }
        setHeaderBackIcon(i);
    }

    @Override
    public final void U() {
        if (this.J.O) {
            d0();
        }
        this.U.setSwipeOffsetAnimationDisallowed(false);
        bm.g3(new f32(this, (byte) 0));
    }

    @Override
    public final void V() {
        sx0 sx0Var = this.U;
        sx0Var.d(sx0Var.getTopActionBarOffsetY() + (-sx0Var.getOffsetY()));
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final void b0(ir irVar) {
        int captureColor = getCaptureColor();
        irVar.a(captureColor >>> 16);
        irVar.a(captureColor & 65535);
    }

    public final boolean c0() {
        String str;
        if (this.f0) {
            TLRPC.User Z1 = pk7.u1(this.Q).Z1(Long.valueOf(this.L));
            if (Z1 != null) {
                str = yx2.m(0, Z1.first_name, Z1.last_name);
            } else {
                str = null;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            de deVar = alertDialog$Builder.a;
            deVar.S = str;
            deVar.U = wi6.M0(2131752892, null);
            alertDialog$Builder.j(wi6.M0(2131752891, null), new g32(this));
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
            deVar.show();
            r1c.X((TextView) deVar.d(-1), p0c.k7, this.c);
            return false;
        }
        this.d.dismiss();
        return true;
    }

    public final void d0() {
        if (!this.g0) {
            u22 u22Var = this.d;
            boolean z = u22Var.N;
            e eVar = u22Var.k1;
            if (!z) {
                if (u22Var.H1 == this || u22Var.I1 == this) {
                    if ((eVar instanceof zv1) && ((zv1) eVar).n1.J() > bm.M(20.0f)) {
                        bm.x1(eVar.getFragmentView());
                        bm.h3(new f32(this, (byte) 1), 250L);
                        return;
                    }
                    setFocusable(true);
                    u22Var.u(true, true);
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = xw7.B1;
        tx0 tx0Var = this.J;
        if (i == i3) {
            if (this.N == ((Long) objArr[0]).longValue()) {
                tx0Var.f();
                this.S = true;
                this.d.dismiss();
            }
        } else if (i == xw7.v4) {
            tx0Var.n.b(p0c.u0(p0c.b5, this.c), 153);
        }
    }

    @Override
    public final void f(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        sx0 sx0Var = this.U;
        if (sx0Var.getVisibility() == 0 && sx0Var.getAlpha() > 0.0f) {
            int captureColor = getCaptureColor();
            Paint paint = this.k0;
            paint.setColor(captureColor);
            paint.setAlpha((int) (sx0Var.getAlpha() * Color.alpha(captureColor)));
            float x = sx0Var.getX();
            float y = sx0Var.getY();
            canvas2 = canvas;
            canvas2.drawRect(x, y, x + sx0Var.getWidth(), y + sx0Var.getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        h(canvas2, rectF, this.T, false);
    }

    @Override
    public int getButtonsHideOffset() {
        return bm.M(12.0f) + ((int) this.U.getTopActionBarOffsetY());
    }

    @Override
    public int getCurrentItemTop() {
        sx0 sx0Var = this.U;
        return (int) (sx0Var.getOffsetY() + sx0Var.getSwipeOffsetY());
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
        return bm.M(56.0f) + getListTopPadding();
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

    public vw0 getWebViewContainer() {
        return this.J;
    }

    @Override
    public final void j(ArrayList arrayList) {
        arrayList.add(this.U);
        arrayList.add(this.T);
    }

    @Override
    public final int r() {
        return 1;
    }

    @Override
    public final void requestLayout() {
        if (this.K) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final boolean s() {
        if (this.J.A()) {
            return true;
        }
        c0();
        return true;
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

    public void setDelegate(yv0 yv0Var) {
        this.J.setDelegate(yv0Var);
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
    public final void w() {
        xw7.f(this.Q).n(this, xw7.B1);
        xw7.e().n(this, xw7.v4);
        jxa D = this.d.h2.D();
        kxa kxaVar = this.V;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = kxaVar.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        D.removeView(kxaVar);
        this.J.f();
        this.g0 = true;
        bm.r(this.h0);
    }
}
