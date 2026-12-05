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
public final class r32 extends k22 implements nt7 {
    public final nx0 J;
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
    public final mx0 U;
    public final usa V;
    public final b8 W;
    public final b8 a0;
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

    public r32(w22 w22Var, hvb hvbVar, Context context) {
        super(w22Var, hvbVar, context);
        this.h0 = new h32(this, (byte) 2);
        this.k0 = new Paint();
        this.m0 = -1;
        usa a = this.d.h2.D().a(0, 2131231250);
        this.V = a;
        a.setVisibility(8);
        a.e(2131296502, 2131232080, ag6.M0(2131752885, null));
        b8 e = a.e(2131296508, 2131232368, ag6.M0(2131752870, null));
        this.W = e;
        e.setVisibility(8);
        a.e(2131296506, 2131232350, ag6.M0(2131752884, null));
        b8 e2 = a.e(2131296492, 2131232191, ag6.M0(2131754383, null));
        this.a0 = e2;
        e2.setVisibility(8);
        a.e(2131296512, 2131231842, ag6.M0(2131752867, null));
        a.e(2131296507, 2131232341, ag6.M0(2131752883, null));
        a.e(2131296497, 2131232116, ag6.M0(2131752888, null));
        nx0 nx0Var = new nx0(this, context, hvbVar, lvb.v0(lvb.h5, this.c), (byte) 1);
        this.J = nx0Var;
        mx0 mx0Var = new mx0((byte) 1, context, this);
        this.U = mx0Var;
        mx0Var.addView(nx0Var, j0f.c(-1.0f, -1));
        mx0Var.setScrollListener(new h32(this, (byte) 3));
        mx0Var.setScrollEndListener(new h32(this, (byte) 4));
        mx0Var.setDelegate(new i32(this));
        mx0Var.setIsKeyboardVisible(new i32(this));
        addView(mx0Var, j0f.c(-1.0f, -1));
        l32 l32Var = new l32(context, hvbVar);
        this.T = l32Var;
        addView(l32Var, j0f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 84.0f));
        nx0Var.setWebViewProgressListener(new tw(this, (byte) 5));
        rt7.e().b(this, rt7.s4);
    }

    private int getCaptureColor() {
        if (this.d0) {
            return this.e0;
        }
        return lvb.v0(lvb.h5, this.c);
    }

    @Override
    public final void B() {
        this.d.u(false, false);
    }

    @Override
    public final void C() {
        if (!this.g0) {
            this.c0 = false;
            nx0 nx0Var = this.J;
            if (nx0Var.U) {
                nx0Var.f();
                this.S = true;
            }
        }
    }

    @Override
    public final void H(boolean z) {
        if (z) {
            mx0 mx0Var = this.U;
            float topActionBarOffsetY = mx0Var.getTopActionBarOffsetY() + (-mx0Var.getOffsetY());
            if (mx0Var.getSwipeOffsetY() != topActionBarOffsetY) {
                mx0Var.d(topActionBarOffsetY);
            }
        }
    }

    @Override
    public final void I(int i) {
        nx0 nx0Var = this.J;
        if (i == -1) {
            if (!nx0Var.A()) {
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
            if (nx0Var.getWebView() != null) {
                nx0Var.getWebView().animate().cancel();
                nx0Var.getWebView().animate().alpha(0.0f).start();
            }
            l32 l32Var = this.T;
            l32Var.setLoadProgress(0.0f);
            l32Var.setAlpha(1.0f);
            l32Var.setVisibility(0);
            nx0Var.setBotUser(kh7.s1(this.Q).X1(Long.valueOf(this.L)));
            nx0Var.p(this.Q, this.L);
            rt7.f(nx0Var.N).d(new av0(nx0Var, (byte) 1));
        } else if (i == 2131296497) {
            ArrayList<TLRPC.TL_attachMenuBot> arrayList = sw6.d0(this.Q).b.bots;
            int size = arrayList.size();
            while (i2 < size) {
                TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList.get(i2);
                i2++;
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                if (tL_attachMenuBot2.bot_id == this.L) {
                    w22Var.E0(tL_attachMenuBot2, kh7.s1(this.Q).X1(Long.valueOf(this.L)));
                    return;
                }
            }
        } else if (i == 2131296508) {
            nx0Var.getClass();
            nx0Var.Q = System.currentTimeMillis();
            nx0Var.v("settings_button_pressed", null);
        } else if (i == 2131296492) {
            sw6.d0(this.Q).z0(this.L, sw6.f2 ? 1 : 0, null);
        } else if (i == 2131296512) {
            l11.u(getContext(), ag6.M0(2131752866, null));
        } else if (i == 2131296507) {
            di9.z0(this.Q, getContext(), new c41(n21.a(getContext()), this.c), this.L);
        }
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        w22 w22Var = this.d;
        mx0 mx0Var = this.U;
        mx0Var.e = w22Var.N0();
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
        if (mx0Var.getOffsetY() != f) {
            this.K = true;
            mx0Var.setOffsetY(f);
            this.K = false;
        }
    }

    @Override
    public final void T(k22 k22Var) {
        CharSequence r = bjc.r(kh7.s1(this.Q).X1(Long.valueOf(this.L)));
        int i = 0;
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(pl.M(20.0f));
            r = ux3.m(r, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        setHeaderTitle(r);
        this.U.setSwipeOffsetY(0.0f);
        nx0 nx0Var = this.J;
        if (nx0Var.getWebView() != null) {
            nx0Var.getWebView().scrollTo(0, 0);
        }
        e eVar = this.d.k1;
        if (eVar != null) {
            nx0Var.setParentActivity(eVar.getParentActivity());
        }
        if (!nx0Var.S) {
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
        pl.e3(new h32(this, (byte) 0));
    }

    @Override
    public final void V() {
        mx0 mx0Var = this.U;
        mx0Var.d(mx0Var.getTopActionBarOffsetY() + (-mx0Var.getOffsetY()));
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final void b0(vq vqVar) {
        int captureColor = getCaptureColor();
        vqVar.a(captureColor >>> 16);
        vqVar.a(captureColor & 65535);
    }

    public final boolean c0() {
        String str;
        if (this.f0) {
            TLRPC.User X1 = kh7.s1(this.Q).X1(Long.valueOf(this.L));
            if (X1 != null) {
                str = ix2.m(0, X1.first_name, X1.last_name);
            } else {
                str = null;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = str;
            qdVar.U = ag6.M0(2131752890, null);
            alertDialog$Builder.j(ag6.M0(2131752889, null), new i32(this));
            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
            qdVar.show();
            jwb.X((TextView) qdVar.c(-1), lvb.q7, this.c);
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
                    if ((eVar instanceof bw1) && ((bw1) eVar).m1.R() > pl.M(20.0f)) {
                        pl.v1(eVar.getFragmentView());
                        pl.f3(new h32(this, (byte) 1), 250L);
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
        int i3 = rt7.B1;
        nx0 nx0Var = this.J;
        if (i == i3) {
            if (this.N == ((Long) objArr[0]).longValue()) {
                nx0Var.f();
                this.S = true;
                this.d.dismiss();
            }
        } else if (i == rt7.s4) {
            nx0Var.n.b(lvb.v0(lvb.h5, this.c), 153);
        }
    }

    @Override
    public final void f(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        mx0 mx0Var = this.U;
        if (mx0Var.getVisibility() == 0 && mx0Var.getAlpha() > 0.0f) {
            int captureColor = getCaptureColor();
            Paint paint = this.k0;
            paint.setColor(captureColor);
            paint.setAlpha((int) (mx0Var.getAlpha() * Color.alpha(captureColor)));
            float x = mx0Var.getX();
            float y = mx0Var.getY();
            canvas2 = canvas;
            canvas2.drawRect(x, y, x + mx0Var.getWidth(), y + mx0Var.getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        h(canvas2, rectF, this.T, false);
    }

    @Override
    public int getButtonsHideOffset() {
        return pl.M(12.0f) + ((int) this.U.getTopActionBarOffsetY());
    }

    @Override
    public int getCurrentItemTop() {
        mx0 mx0Var = this.U;
        return (int) (mx0Var.getOffsetY() + mx0Var.getSwipeOffsetY());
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
        return pl.M(56.0f) + getListTopPadding();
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

    public pw0 getWebViewContainer() {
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

    public void setDelegate(tv0 tv0Var) {
        this.J.setDelegate(tv0Var);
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
        rt7.f(this.Q).n(this, rt7.B1);
        rt7.e().n(this, rt7.s4);
        tsa D = this.d.h2.D();
        usa usaVar = this.V;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = usaVar.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        D.removeView(usaVar);
        this.J.f();
        this.g0 = true;
        pl.r(this.h0);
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
