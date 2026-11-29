package defpackage;

import android.animation.ValueAnimator;
import android.os.Bundle;
import android.text.TextPaint;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class k32 extends g22 implements kp7 {
    public int E;
    public long F;
    public int G;
    public String H;
    public boolean I;
    public e32 J;
    public nx0 K;
    public r7 L;
    public a8 M;
    public a8 N;
    public int O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public int S;
    public boolean T;
    public boolean U;
    public z22 V;
    public boolean W;
    public int a0;
    public ox0 n;
    public ValueAnimator r;
    public boolean s;
    public long w;
    public long x;
    public long y;

    @Override
    public final void C(int r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k32.C(int, int):void");
    }

    @Override
    public final void H(g22 g22Var) {
        ox0 ox0Var = this.n;
        CharSequence r = nec.r(ye7.t1(this.G).Y1(Long.valueOf(this.w)));
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(hm.L(20.0f));
            r = uw3.m(r, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        o22 o22Var = this.b;
        o22Var.U2.setTitle(r);
        this.K.setSwipeOffsetY(0.0f);
        if (ox0Var.getWebView() != null) {
            ox0Var.getWebView().scrollTo(0, 0);
        }
        e eVar = o22Var.Z1;
        if (eVar != null) {
            ox0Var.setParentActivity(eVar.getParentActivity());
        }
        this.L.setVisibility(0);
        if (!ox0Var.S) {
            hm.L3(o22Var.U2.getBackButton(), 2131231273);
        }
    }

    @Override
    public final void I() {
        if (this.n.O) {
            P();
        }
        this.K.setSwipeOffsetAnimationDisallowed(false);
        hm.c3(new z22(this, (byte) 0));
    }

    @Override
    public final void J() {
        nx0 nx0Var = this.K;
        nx0Var.d(nx0Var.getTopActionBarOffsetY() + (-nx0Var.getOffsetY()));
    }

    @Override
    public final boolean M() {
        return false;
    }

    public final boolean O() {
        String str;
        if (this.T) {
            TLRPC.User Y1 = ye7.t1(this.G).Y1(Long.valueOf(this.w));
            if (Y1 != null) {
                str = rw2.m(0, Y1.first_name, Y1.last_name);
            } else {
                str = null;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = str;
            ieVar.U = nd6.M0(2131752866, null);
            alertDialog$Builder.j(nd6.M0(2131752865, null), new b32(this));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            ieVar.show();
            asb.X((TextView) ieVar.c(-1), brb.q7, this.a);
            return false;
        }
        this.b.dismiss();
        return true;
    }

    public final void P() {
        o22 o22Var = this.b;
        e eVar = o22Var.Z1;
        if ((eVar instanceof zv1) && ((zv1) eVar).m1.Q() > hm.L(20.0f)) {
            hm.t1(o22Var.Z1.getFragmentView());
            hm.d3(new z22(this, (byte) 1), 250L);
            return;
        }
        o22Var.getWindow().setSoftInputMode(20);
        setFocusable(true);
        o22Var.w0(true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ox0 ox0Var = this.n;
        if (i == op7.z1) {
            if (this.y == ((Long) objArr[0]).longValue()) {
                ox0Var.f();
                this.I = true;
                this.b.dismiss();
            }
        } else if (i == op7.q4) {
            ox0Var.n.b(brb.v0(brb.h5, this.a), 153);
        }
    }

    @Override
    public final boolean g() {
        return this.W;
    }

    @Override
    public int getButtonsHideOffset() {
        return hm.L(12.0f) + ((int) this.K.getTopActionBarOffsetY());
    }

    @Override
    public int getCurrentItemTop() {
        nx0 nx0Var = this.K;
        return (int) (nx0Var.getOffsetY() + nx0Var.getSwipeOffsetY());
    }

    @Override
    public int getCustomActionBarBackground() {
        return this.a0;
    }

    @Override
    public int getCustomBackground() {
        return this.S;
    }

    @Override
    public int getFirstOffset() {
        return hm.L(56.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return (int) this.K.getOffsetY();
    }

    public String getStartCommand() {
        return this.H;
    }

    public qw0 getWebViewContainer() {
        return this.n;
    }

    @Override
    public final boolean h() {
        return this.R;
    }

    @Override
    public final int j() {
        return 1;
    }

    @Override
    public final boolean k() {
        if (this.n.A()) {
            return true;
        }
        O();
        return true;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.P) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
        } else {
            super.onMeasure(i, i2);
        }
    }

    @Override
    public final void p() {
        op7.f(this.G).n(this, op7.z1);
        op7.e().n(this, op7.q4);
        r6 u = this.b.U2.u();
        r7 r7Var = this.L;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = r7Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        u.removeView(r7Var);
        this.n.f();
        this.U = true;
        hm.r(this.V);
    }

    @Override
    public final void requestLayout() {
        if (this.s) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final boolean s() {
        O();
        return false;
    }

    public void setAllowSwipes(boolean z) {
        this.K.setAllowSwipes(z);
    }

    public void setCustomActionBarBackground(int i) {
        this.W = true;
        this.a0 = i;
    }

    public void setCustomBackground(int i) {
        this.S = i;
        this.R = true;
    }

    public void setDelegate(uv0 uv0Var) {
        this.n.setDelegate(uv0Var);
    }

    public void setMeasureOffsetY(int i) {
        this.O = i;
        this.K.requestLayout();
    }

    public void setNeedCloseConfirmation(boolean z) {
        this.T = z;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
    }

    @Override
    public final void t() {
        o22 o22Var = this.b;
        o22Var.w0(false);
        o22Var.getWindow().setSoftInputMode(48);
    }

    @Override
    public final void u() {
        this.L.setVisibility(8);
        this.Q = false;
        ox0 ox0Var = this.n;
        boolean z = ox0Var.S;
        o22 o22Var = this.b;
        if (!z) {
            hm.L3(o22Var.U2.getBackButton(), 2131231244);
        }
        o22Var.U2.setBackground(null);
        if (ox0Var.U) {
            ox0Var.f();
            this.I = true;
        }
    }

    @Override
    public final void w(int i) {
        e32 e32Var = this.J;
        ox0 ox0Var = this.n;
        if (i == -1) {
            if (!ox0Var.A()) {
                O();
                return;
            }
            return;
        }
        o22 o22Var = this.b;
        if (i == 2131296502) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.w);
            o22Var.Z1.presentFragment(new zv1(bundle));
            o22Var.dismiss();
            return;
        }
        int i2 = 0;
        if (i == 2131296506) {
            if (ox0Var.getWebView() != null) {
                ox0Var.getWebView().animate().cancel();
                ox0Var.getWebView().animate().alpha(0.0f).start();
            }
            e32Var.setLoadProgress(0.0f);
            e32Var.setAlpha(1.0f);
            e32Var.setVisibility(0);
            ox0Var.setBotUser(ye7.t1(this.G).Y1(Long.valueOf(this.w)));
            ox0Var.p(this.G, this.w);
            op7.f(ox0Var.N).d(new bv0(ox0Var, (byte) 1));
        } else if (i == 2131296497) {
            ArrayList<TLRPC.TL_attachMenuBot> arrayList = iu6.d0(this.G).b.bots;
            int size = arrayList.size();
            while (i2 < size) {
                TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList.get(i2);
                i2++;
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                if (tL_attachMenuBot2.bot_id == this.w) {
                    o22Var.g1(tL_attachMenuBot2, ye7.t1(this.G).Y1(Long.valueOf(this.w)));
                    return;
                }
            }
        } else if (i == 2131296508) {
            ox0Var.getClass();
            ox0Var.Q = System.currentTimeMillis();
            ox0Var.v("settings_button_pressed", null);
        } else if (i == 2131296492) {
            iu6.d0(this.G).z0(this.w, iu6.f2 ? 1 : 0, null);
        } else if (i == 2131296512) {
            m11.u(getContext(), nd6.M0(2131752842, null));
        } else if (i == 2131296507) {
            he9.F0(this.G, getContext(), new d41(o21.a(getContext()), this.a), this.w);
        }
    }

    @Override
    public final void y() {
        this.P = false;
        this.K.setSwipeOffsetAnimationDisallowed(false);
        this.n.setViewPortByMeasureSuppressed(false);
        requestLayout();
    }

    @Override
    public final void z(int i, boolean z) {
        boolean z2;
        ox0 ox0Var = this.n;
        nx0 nx0Var = this.K;
        if (z) {
            ox0Var.setViewPortByMeasureSuppressed(true);
            float topActionBarOffsetY = nx0Var.getTopActionBarOffsetY() + (-nx0Var.getOffsetY());
            if (nx0Var.getSwipeOffsetY() != topActionBarOffsetY) {
                nx0Var.d(topActionBarOffsetY);
                z2 = true;
            } else {
                z2 = false;
            }
            int Q = this.b.o3.Q() + i;
            setMeasuredDimension(getMeasuredWidth(), i);
            this.P = true;
            nx0Var.setSwipeOffsetAnimationDisallowed(true);
            if (!z2) {
                ValueAnimator valueAnimator = this.r;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.r = null;
                }
                if (ox0Var.getWebView() != null) {
                    int scrollY = ox0Var.getWebView().getScrollY();
                    int i2 = (Q - i) + scrollY;
                    ValueAnimator duration = ValueAnimator.ofInt(scrollY, i2).setDuration(250L);
                    this.r = duration;
                    duration.setInterpolator(fc2.V);
                    this.r.addUpdateListener(new a32(this, (byte) 1));
                    this.r.addListener(new eo(this, i2, (byte) 4));
                    this.r.start();
                }
            }
        }
    }
}
