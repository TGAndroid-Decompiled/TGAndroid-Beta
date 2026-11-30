package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.PixelCopy;
import android.view.RoundedCorner;
import android.view.View;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.utils.twidget.z;
public final class rr0 extends e implements ap7 {
    public static final t43 F = new t43(0.2d, 0.1d, 0.35d, 0.9d);
    public final RectF E;
    public final long a;
    public TLRPC.UserFull b;
    public st c;
    public sr0 d;
    public qr0 e;
    public doa f;
    public boolean h;
    public final lr0 n;
    public float r;
    public ep s;
    public boolean w;
    public float x;
    public AnimatorSet y;

    public rr0(Bundle bundle) {
        super(bundle);
        this.n = new lr0(this, (byte) 0);
        this.r = -1.0f;
        this.x = 1.0f;
        this.E = new RectF();
        this.a = bundle.getLong("user_id");
        this.hasOwnBackground = true;
    }

    public static rr0 d0(int i, long j) {
        TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(j));
        if (X1 != null && X1.bot && !z.a()) {
            TLRPC.UserFull Y1 = ce7.s1(i).Y1(j);
            boolean z = g11.a;
            if (Y1 != null && Y1.bot_profile_widget != null) {
                return new rr0(uv6.k(j, "user_id"));
            }
            return null;
        }
        return null;
    }

    public static void i0(View view, int[] iArr, RectF rectF) {
        if (view == null) {
            return;
        }
        int[] iArr2 = new int[2];
        view.getLocationInWindow(iArr2);
        int i = iArr2[0] - iArr[0];
        rectF.set(i, iArr2[1] - iArr[1], view.getWidth() + i, view.getHeight() + (iArr2[1] - iArr[1]));
    }

    public final boolean c0() {
        if (getMessagesController().x0.indexOfKey(this.a) < 0) {
            TLRPC.UserFull userFull = this.b;
            if (userFull == null || !userFull.blocked) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 9));
        doa a = this.simpleActionBar.v().a(0, 2131231250);
        this.f = a;
        a.setContentDescription(sc6.M0(2131754834, null));
        this.f.e(1, 2131232193, sc6.M0(2131752979, null));
        this.f.e(2, 2131232121, sc6.M0(2131752985, null));
        this.f.e(3, 2131232362, sc6.M0(2131745556, null));
        this.f.e(4, 2131232264, sc6.M0(2131748060, null));
        this.f.e(5, 2131232420, sc6.M0(2131743496, null));
        this.f.e(6, 2131232371, sc6.M0(2131752955, null));
        this.f.e(7, 2131232076, sc6.M0(2131752980, null));
        this.f.e(8, 2131232350, sc6.M0(2131752968, null));
        this.f.e(9, 2131231868, sc6.M0(2131752986, null));
        this.f.e(10, 2131232341, sc6.M0(2131745950, null));
        n0();
        this.c = new st(this, context);
        this.d = new sr0(context, this.currentAccount, this.a, getResourceProvider(), new or0(this));
        st stVar = this.c;
        tg0 tg0Var = new tg0(this, (byte) 11);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(stVar, tg0Var);
        this.c.addView(this.d, que.c(-1.0f, -1));
        this.fragmentView = this.c;
        eg0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.i(this.c, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.o = new mr0(this, (byte) 0);
        this.simpleActionBar.setBackground(null);
        qr0 qr0Var = new qr0(this, context, baseSimpleGlass);
        this.e = qr0Var;
        this.c.addView(qr0Var, que.c(-1.0f, -1));
        jl0 jl0Var = this.e.a;
        jl0Var.q(awd.l(getResourceProvider()));
        jl0Var.r(gl.M(6.0f));
        this.e.c();
        o0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        sr0 sr0Var;
        if (i == ep7.E0) {
            if (((Long) objArr[0]).longValue() == this.a) {
                this.b = (TLRPC.UserFull) objArr[1];
                o0();
                n0();
            }
        } else if (i == 2) {
            qr0 qr0Var = this.e;
            if (qr0Var != null) {
                qr0Var.c();
            }
            n0();
        } else if (i == ep7.r && (sr0Var = this.d) != null) {
            sr0Var.k();
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e0(int i) {
        boolean z;
        String p;
        ce7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.User X1 = messagesController.X1(Long.valueOf(j));
        if (i == -1) {
            finishFragment();
            return;
        }
        boolean z2 = true;
        if (i == 1) {
            presentFragment(new ProfileActivity(uv6.k(j, "user_id"), null));
        } else if (i != 2 && i != 3) {
            if (i != 4) {
                if (i == 5) {
                    z = false;
                } else if (i == 6) {
                    if (X1 == null) {
                        p = null;
                    } else {
                        p = cec.p(X1);
                    }
                    if (!TextUtils.isEmpty(p)) {
                        try {
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", "https://" + getMessagesController().N2 + "/" + p);
                            startActivityForResult(Intent.createChooser(intent, sc6.M0(2131752955, null)), 500);
                            return;
                        } catch (Exception e) {
                            yc4.g(e, true);
                            return;
                        }
                    }
                    return;
                } else if (i == 7 && X1 != null) {
                    ij.r(this, false, null, X1, false, true, false, true, new o(this, X1, (byte) 23));
                    return;
                } else if (i == 8) {
                    lr0 lr0Var = new lr0(this, (byte) 1);
                    if (c0()) {
                        getMessagesController().t5(lr0Var, j);
                        return;
                    } else {
                        lr0Var.run();
                        return;
                    }
                } else if (i == 9) {
                    wt0.l(this.currentAccount, j);
                    return;
                } else if (i == 10) {
                    xd9.F0(this.currentAccount, getParentActivity(), e31.b0(this), j);
                    return;
                } else {
                    return;
                }
            } else {
                z = true;
            }
            getNotificationsController().G(this.a, 0L, z);
            e31.A(this, z, getResourceProvider()).j();
            n0();
        } else {
            if (i != 3) {
                z2 = false;
            }
            f0(z2);
        }
    }

    public final void f0(boolean z) {
        if (h0() != null && !z) {
            finishFragment();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.a);
        cv1 cv1Var = new cv1(bundle);
        presentFragment(cv1Var);
        if (z) {
            gl.e3(new my(cv1Var, (byte) 1), 300L);
        }
    }

    public final void g0(RectF rectF) {
        ep epVar = this.s;
        if (epVar != null) {
            RectF rectF2 = (RectF) epVar.a;
            float f = this.x;
            if (f < 1.0f) {
                rectF.set(gl.S1(rectF2.left, 0.0f, f), gl.S1(rectF2.top, 0.0f, f), gl.S1(rectF2.right, this.c.getWidth(), f), gl.S1(rectF2.bottom, this.c.getHeight(), f));
                return;
            }
        }
        rectF.set(0.0f, 0.0f, this.c.getWidth(), this.c.getHeight());
    }

    public final cv1 h0() {
        int indexOf;
        e eVar;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            if (fragmentStack == null) {
                indexOf = -1;
            } else {
                indexOf = fragmentStack.indexOf(this);
            }
            if (indexOf > 0) {
                eVar = (e) fragmentStack.get(indexOf - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof cv1) {
                cv1 cv1Var = (cv1) eVar;
                if (cv1Var.a() == this.a) {
                    return cv1Var;
                }
            }
        }
        return null;
    }

    @Override
    public final boolean isLightStatusBar() {
        float f = this.r;
        if (f < 0.0f) {
            f = gl.B(getThemedColor(pqb.d6));
        }
        if (f > 0.721f) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        if (Build.VERSION.SDK_INT >= 26 && this.c != null && getParentActivity() != null && this.c.isAttachedToWindow()) {
            int[] iArr = new int[2];
            this.c.getLocationInWindow(iArr);
            int max = Math.max(1, this.d.x.top);
            int i = iArr[0];
            Rect rect = new Rect(i, iArr[1], this.c.getWidth() + i, iArr[1] + max);
            if (rect.width() > 0) {
                Bitmap createBitmap = Bitmap.createBitmap(16, 4, Bitmap.Config.ARGB_8888);
                try {
                    PixelCopy.request(getParentActivity().getWindow(), rect, createBitmap, new ok(this, createBitmap, (byte) 1), new Handler(Looper.getMainLooper()));
                } catch (Exception e) {
                    yc4.g(e, true);
                }
            }
        }
    }

    public final float k0() {
        st stVar;
        RoundedCorner roundedCorner;
        if (Build.VERSION.SDK_INT >= 31 && (stVar = this.c) != null && stVar.getRootWindowInsets() != null && (roundedCorner = this.c.getRootWindowInsets().getRoundedCorner(0)) != null) {
            return roundedCorner.getRadius();
        }
        return 0.0f;
    }

    public final void l0(float f) {
        float min;
        this.x = f;
        st stVar = this.c;
        if (stVar != null) {
            stVar.invalidate();
            this.d.invalidateOutline();
            sr0 sr0Var = this.d;
            ep epVar = this.s;
            float f2 = 1.0f;
            if (epVar != null && !this.w) {
                min = 0.0f;
            } else if (epVar == null) {
                min = 1.0f;
            } else {
                min = Math.min(1.0f, this.x / 0.22f);
            }
            sr0Var.setAlpha(min);
            vna vnaVar = this.simpleActionBar;
            if (this.s != null && !this.w) {
                f2 = 0.0f;
            }
            vnaVar.setAlpha(f2);
        }
        qr0 qr0Var = this.e;
        if (qr0Var != null) {
            qr0Var.invalidate();
        }
        this.glassEngine.g();
    }

    public final void m0(int i, boolean z) {
        doa doaVar = this.f;
        if (z) {
            doaVar.S(i);
        } else {
            doaVar.u(i);
        }
    }

    public final void n0() {
        if (this.f == null) {
            return;
        }
        boolean p2 = getMessagesController().p2(this.a, 0L, null);
        boolean c0 = c0();
        m0(4, !p2);
        m0(5, p2);
        m0(7, !c0);
        m0(8, c0);
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return false;
    }

    public final void o0() {
        TL_bots.TL_botProfileWidget tL_botProfileWidget;
        boolean z = g11.a;
        TLRPC.UserFull userFull = this.b;
        if (userFull != null) {
            tL_botProfileWidget = userFull.bot_profile_widget;
        } else {
            tL_botProfileWidget = null;
        }
        sr0 sr0Var = this.d;
        if (sr0Var != null) {
            if (tL_botProfileWidget == null) {
                if (userFull != null && !this.h && !this.finishing) {
                    this.h = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", this.a);
                    presentFragment(new ProfileActivity(bundle, null), true);
                    return;
                }
                return;
            }
            sr0Var.setWidget(tL_botProfileWidget);
            this.d.k();
        }
    }

    @Override
    public final android.animation.AnimatorSet onCustomTransitionAnimation(boolean r15, java.lang.Runnable r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rr0.onCustomTransitionAnimation(boolean, java.lang.Runnable):android.animation.AnimatorSet");
    }

    @Override
    public final boolean onFragmentCreate() {
        ce7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.User X1 = messagesController.X1(Long.valueOf(j));
        if (X1 == null) {
            return false;
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(j);
        this.b = Y1;
        if (Y1 == null) {
            getMessagesController().f3(X1, this.classGuid, true, null);
        }
        getNotificationCenter().a(this, ep7.E0);
        getNotificationCenter().a(this, 2);
        getNotificationCenter().a(this, ep7.r);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ep7.E0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ep7.r);
        sr0 sr0Var = this.d;
        if (sr0Var != null) {
            sr0Var.c();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        sr0 sr0Var = this.d;
        if (sr0Var != null) {
            sr0Var.setActive(false);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        sr0 sr0Var = this.d;
        if (sr0Var != null) {
            sr0Var.setActive(true);
            this.d.k();
        }
        n0();
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            gl.e3(new lr0(this, (byte) 0), 32L);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
