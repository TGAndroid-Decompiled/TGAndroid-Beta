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
public final class iu0 extends e implements a38 {
    public static final d93 I = new d93(0.2d, 0.1d, 0.35d, 0.9d);
    public final RectF H;
    public final long a;
    public TLRPC.UserFull b;
    public pga c;
    public ju0 d;
    public hu0 e;
    public u4b f;
    public boolean h;
    public final du0 n;
    public float r;
    public dr s;
    public boolean w;
    public float x;
    public AnimatorSet y;

    public iu0(Bundle bundle) {
        super(bundle);
        this.n = new du0(this, (byte) 0);
        this.r = -1.0f;
        this.x = 1.0f;
        this.H = new RectF();
        this.a = bundle.getLong("user_id");
        this.hasOwnBackground = true;
    }

    public static iu0 n0(int i, long j) {
        TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(j));
        if (b2 != null && b2.bot && !z.a()) {
            TLRPC.UserFull c2 = kq7.w1(i).c2(j);
            boolean z = a41.a;
            if (c2 != null && c2.bot_profile_widget != null) {
                return new iu0(qz6.j(j, "user_id"));
            }
            return null;
        }
        return null;
    }

    public static void s0(View view, int[] iArr, RectF rectF) {
        if (view == null) {
            return;
        }
        int[] iArr2 = new int[2];
        view.getLocationInWindow(iArr2);
        int i = iArr2[0] - iArr[0];
        rectF.set(i, iArr2[1] - iArr[1], view.getWidth() + i, view.getHeight() + (iArr2[1] - iArr[1]));
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 10));
        u4b a = this.simpleActionBar.E().a(0, 2131231253);
        this.f = a;
        a.setContentDescription(qo6.M0(2131754834, null));
        this.f.e(1, 2131232200, qo6.M0(2131752949, null));
        this.f.e(2, 2131232128, qo6.M0(2131752955, null));
        this.f.e(3, 2131232369, qo6.M0(2131745398, null));
        this.f.e(4, 2131232271, qo6.M0(2131747948, null));
        this.f.e(5, 2131232427, qo6.M0(2131743298, null));
        this.f.e(6, 2131232378, qo6.M0(2131752925, null));
        this.f.e(7, 2131232083, qo6.M0(2131752950, null));
        this.f.e(8, 2131232357, qo6.M0(2131752938, null));
        this.f.e(9, 2131231874, qo6.M0(2131752956, null));
        this.f.e(10, 2131232348, qo6.M0(2131745793, null));
        x0();
        this.c = new pga(this, context);
        this.d = new ju0(context, this.currentAccount, this.a, getResourceProvider(), new fu0(this));
        pga pgaVar = this.c;
        tg0 tg0Var = new tg0(this, (byte) 14);
        WeakHashMap weakHashMap = sne.a;
        kne.i(pgaVar, tg0Var);
        this.c.addView(this.d, tzg.c(-1.0f, -1));
        this.fragmentView = this.c;
        wi0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(this.c, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new sd0(this, (byte) 1);
        this.simpleActionBar.setBackground(null);
        hu0 hu0Var = new hu0(this, context, baseSimpleGlass);
        this.e = hu0Var;
        this.c.addView(hu0Var, tzg.c(-1.0f, -1));
        eo0 eo0Var = this.e.a;
        eo0Var.q(r1g.m(getResourceProvider()));
        eo0Var.r(an.M(6.0f));
        this.e.c();
        y0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ju0 ju0Var;
        if (i == e38.G0) {
            if (((Long) objArr[0]).longValue() == this.a) {
                this.b = (TLRPC.UserFull) objArr[1];
                y0();
                x0();
            }
        } else if (i == 2) {
            hu0 hu0Var = this.e;
            if (hu0Var != null) {
                hu0Var.c();
            }
            x0();
        } else if (i == e38.r && (ju0Var = this.d) != null) {
            ju0Var.j();
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final boolean isLightStatusBar() {
        float f = this.r;
        if (f < 0.0f) {
            f = an.B(getThemedColor(ord.X5));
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

    public final boolean m0() {
        if (getMessagesController().C0.indexOfKey(this.a) < 0) {
            TLRPC.UserFull userFull = this.b;
            if (userFull == null || !userFull.blocked) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return false;
    }

    public final void o0(int i) {
        boolean z;
        String p;
        kq7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.User b2 = messagesController.b2(Long.valueOf(j));
        if (i == -1) {
            finishFragment();
            return;
        }
        boolean z2 = true;
        if (i == 1) {
            presentFragment(new ProfileActivity(qz6.j(j, "user_id"), null));
        } else if (i != 2 && i != 3) {
            if (i != 4) {
                if (i == 5) {
                    z = false;
                } else if (i == 6) {
                    if (b2 == null) {
                        p = null;
                    } else {
                        p = zfe.p(b2);
                    }
                    if (!TextUtils.isEmpty(p)) {
                        try {
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", "https://" + getMessagesController().S2 + "/" + p);
                            startActivityForResult(Intent.createChooser(intent, qo6.M0(2131752925, null)), 500);
                            return;
                        } catch (Exception e) {
                            mk4.g(e, true);
                            return;
                        }
                    }
                    return;
                } else if (i == 7 && b2 != null) {
                    dl.r(this, false, null, b2, false, true, false, true, new n(this, b2, (byte) 23));
                    return;
                } else if (i == 8) {
                    du0 du0Var = new du0(this, (byte) 1);
                    if (m0()) {
                        getMessagesController().A5(du0Var, j);
                        return;
                    } else {
                        du0Var.run();
                        return;
                    }
                } else if (i == 9) {
                    nw0.l(this.currentAccount, j);
                    return;
                } else if (i == 10) {
                    zs9.A0(this.currentAccount, getParentActivity(), x51.b0(this), j);
                    return;
                } else {
                    return;
                }
            } else {
                z = true;
            }
            getNotificationsController().G(this.a, 0L, z);
            x51.A(this, z, getResourceProvider()).j();
            x0();
        } else {
            if (i != 3) {
                z2 = false;
            }
            p0(z2);
        }
    }

    @Override
    public final android.animation.AnimatorSet onCustomTransitionAnimation(boolean r15, java.lang.Runnable r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iu0.onCustomTransitionAnimation(boolean, java.lang.Runnable):android.animation.AnimatorSet");
    }

    @Override
    public final boolean onFragmentCreate() {
        kq7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.User b2 = messagesController.b2(Long.valueOf(j));
        if (b2 == null) {
            return false;
        }
        TLRPC.UserFull c2 = getMessagesController().c2(j);
        this.b = c2;
        if (c2 == null) {
            getMessagesController().k3(b2, this.classGuid, true, null);
        }
        getNotificationCenter().a(this, e38.G0);
        getNotificationCenter().a(this, 2);
        getNotificationCenter().a(this, e38.r);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, e38.G0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, e38.r);
        ju0 ju0Var = this.d;
        if (ju0Var != null) {
            ju0Var.c();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        ju0 ju0Var = this.d;
        if (ju0Var != null) {
            ju0Var.setActive(false);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ju0 ju0Var = this.d;
        if (ju0Var != null) {
            ju0Var.setActive(true);
            this.d.j();
        }
        x0();
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            an.i3(new du0(this, (byte) 0), 32L);
        }
    }

    public final void p0(boolean z) {
        if (r0() != null && !z) {
            finishFragment();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.a);
        rx1 rx1Var = new rx1(bundle);
        presentFragment(rx1Var);
        if (z) {
            an.i3(new b10(rx1Var, (byte) 1), 300L);
        }
    }

    public final void q0(RectF rectF) {
        dr drVar = this.s;
        if (drVar != null) {
            RectF rectF2 = (RectF) drVar.a;
            float f = this.x;
            if (f < 1.0f) {
                rectF.set(an.V1(rectF2.left, 0.0f, f), an.V1(rectF2.top, 0.0f, f), an.V1(rectF2.right, this.c.getWidth(), f), an.V1(rectF2.bottom, this.c.getHeight(), f));
                return;
            }
        }
        rectF.set(0.0f, 0.0f, this.c.getWidth(), this.c.getHeight());
    }

    public final rx1 r0() {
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
            if (eVar instanceof rx1) {
                rx1 rx1Var = (rx1) eVar;
                if (rx1Var.a() == this.a) {
                    return rx1Var;
                }
            }
        }
        return null;
    }

    public final void t0() {
        if (Build.VERSION.SDK_INT >= 26 && this.c != null && getParentActivity() != null && this.c.isAttachedToWindow()) {
            int[] iArr = new int[2];
            this.c.getLocationInWindow(iArr);
            int max = Math.max(1, this.d.x.top);
            int i = iArr[0];
            Rect rect = new Rect(i, iArr[1], this.c.getWidth() + i, iArr[1] + max);
            if (rect.width() > 0) {
                Bitmap createBitmap = Bitmap.createBitmap(16, 4, Bitmap.Config.ARGB_8888);
                try {
                    PixelCopy.request(getParentActivity().getWindow(), rect, createBitmap, new im(this, createBitmap, (byte) 1), new Handler(Looper.getMainLooper()));
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            }
        }
    }

    public final float u0() {
        pga pgaVar;
        RoundedCorner roundedCorner;
        if (Build.VERSION.SDK_INT >= 31 && (pgaVar = this.c) != null && pgaVar.getRootWindowInsets() != null && (roundedCorner = this.c.getRootWindowInsets().getRoundedCorner(0)) != null) {
            return roundedCorner.getRadius();
        }
        return 0.0f;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(float f) {
        float min;
        this.x = f;
        pga pgaVar = this.c;
        if (pgaVar != null) {
            pgaVar.invalidate();
            this.d.invalidateOutline();
            ju0 ju0Var = this.d;
            dr drVar = this.s;
            float f2 = 1.0f;
            if (drVar != null && !this.w) {
                min = 0.0f;
            } else if (drVar == null) {
                min = 1.0f;
            } else {
                min = Math.min(1.0f, this.x / 0.22f);
            }
            ju0Var.setAlpha(min);
            n4b n4bVar = this.simpleActionBar;
            if (this.s != null && !this.w) {
                f2 = 0.0f;
            }
            n4bVar.setAlpha(f2);
        }
        hu0 hu0Var = this.e;
        if (hu0Var != null) {
            hu0Var.invalidate();
        }
        this.glassEngine.g();
    }

    public final void w0(int i, boolean z) {
        u4b u4bVar = this.f;
        if (z) {
            u4bVar.S(i);
        } else {
            u4bVar.u(i);
        }
    }

    public final void x0() {
        if (this.f == null) {
            return;
        }
        boolean t2 = getMessagesController().t2(this.a, 0L, null);
        boolean m0 = m0();
        w0(4, !t2);
        w0(5, t2);
        w0(7, !m0);
        w0(8, m0);
    }

    public final void y0() {
        TL_bots.TL_botProfileWidget tL_botProfileWidget;
        boolean z = a41.a;
        TLRPC.UserFull userFull = this.b;
        if (userFull != null) {
            tL_botProfileWidget = userFull.bot_profile_widget;
        } else {
            tL_botProfileWidget = null;
        }
        ju0 ju0Var = this.d;
        if (ju0Var != null) {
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
            ju0Var.setWidget(tL_botProfileWidget);
            this.d.j();
        }
    }
}
