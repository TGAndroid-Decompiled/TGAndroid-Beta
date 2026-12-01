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
public final class cs0 extends e implements gr7 {
    public static final q53 F = new q53(0.2d, 0.1d, 0.35d, 0.9d);
    public final RectF E;
    public final long a;
    public TLRPC.UserFull b;
    public rt c;
    public ds0 d;
    public bs0 e;
    public oqa f;
    public boolean h;
    public final wr0 n;
    public float r;
    public dp s;
    public boolean w;
    public float x;
    public AnimatorSet y;

    public cs0(Bundle bundle) {
        super(bundle);
        this.n = new wr0(this, (byte) 0);
        this.r = -1.0f;
        this.x = 1.0f;
        this.E = new RectF();
        this.a = bundle.getLong("user_id");
        this.hasOwnBackground = true;
    }

    public static cs0 e0(int i, long j) {
        TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(j));
        if (X1 != null && X1.bot && !z.a()) {
            TLRPC.UserFull Y1 = fg7.s1(i).Y1(j);
            boolean z = r11.a;
            if (Y1 != null && Y1.bot_profile_widget != null) {
                return new cs0(rw6.k(j, "user_id"));
            }
            return null;
        }
        return null;
    }

    public static void j0(View view, int[] iArr, RectF rectF) {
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
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 9));
        oqa a = this.simpleActionBar.F().a(0, 2131231250);
        this.f = a;
        a.setContentDescription(ue6.M0(2131754834, null));
        this.f.e(1, 2131232193, ue6.M0(2131752979, null));
        this.f.e(2, 2131232121, ue6.M0(2131752985, null));
        this.f.e(3, 2131232362, ue6.M0(2131745556, null));
        this.f.e(4, 2131232264, ue6.M0(2131748060, null));
        this.f.e(5, 2131232420, ue6.M0(2131743496, null));
        this.f.e(6, 2131232371, ue6.M0(2131752955, null));
        this.f.e(7, 2131232076, ue6.M0(2131752980, null));
        this.f.e(8, 2131232350, ue6.M0(2131752968, null));
        this.f.e(9, 2131231868, ue6.M0(2131752986, null));
        this.f.e(10, 2131232341, ue6.M0(2131745950, null));
        o0();
        this.c = new rt(this, context);
        this.d = new ds0(context, this.currentAccount, this.a, getResourceProvider(), new zr0(this));
        rt rtVar = this.c;
        ng0 ng0Var = new ng0(this, (byte) 12);
        WeakHashMap weakHashMap = imc.a;
        amc.i(rtVar, ng0Var);
        this.c.addView(this.d, rxe.c(-1.0f, -1));
        this.fragmentView = this.c;
        pg0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(this.c, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.o = new xr0(this, (byte) 0);
        this.simpleActionBar.setBackground(null);
        bs0 bs0Var = new bs0(this, context, baseSimpleGlass);
        this.e = bs0Var;
        this.c.addView(bs0Var, rxe.c(-1.0f, -1));
        ul0 ul0Var = this.e.a;
        ul0Var.q(ezd.l(getResourceProvider()));
        ul0Var.r(gl.M(6.0f));
        this.e.c();
        p0();
        return this.fragmentView;
    }

    public final boolean d0() {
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
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ds0 ds0Var;
        if (i == kr7.E0) {
            if (((Long) objArr[0]).longValue() == this.a) {
                this.b = (TLRPC.UserFull) objArr[1];
                p0();
                o0();
            }
        } else if (i == 2) {
            bs0 bs0Var = this.e;
            if (bs0Var != null) {
                bs0Var.c();
            }
            o0();
        } else if (i == kr7.r && (ds0Var = this.d) != null) {
            ds0Var.j();
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void f0(int i) {
        boolean z;
        String p;
        fg7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.User X1 = messagesController.X1(Long.valueOf(j));
        if (i == -1) {
            finishFragment();
            return;
        }
        boolean z2 = true;
        if (i == 1) {
            presentFragment(new ProfileActivity(rw6.k(j, "user_id"), null));
        } else if (i != 2 && i != 3) {
            if (i != 4) {
                if (i == 5) {
                    z = false;
                } else if (i == 6) {
                    if (X1 == null) {
                        p = null;
                    } else {
                        p = lgc.p(X1);
                    }
                    if (!TextUtils.isEmpty(p)) {
                        try {
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", "https://" + getMessagesController().N2 + "/" + p);
                            startActivityForResult(Intent.createChooser(intent, ue6.M0(2131752955, null)), 500);
                            return;
                        } catch (Exception e) {
                            zd4.g(e, true);
                            return;
                        }
                    }
                    return;
                } else if (i == 7 && X1 != null) {
                    ij.r(this, false, null, X1, false, true, false, true, new o(this, X1, (byte) 23));
                    return;
                } else if (i == 8) {
                    wr0 wr0Var = new wr0(this, (byte) 1);
                    if (d0()) {
                        getMessagesController().t5(wr0Var, j);
                        return;
                    } else {
                        wr0Var.run();
                        return;
                    }
                } else if (i == 9) {
                    iu0.l(this.currentAccount, j);
                    return;
                } else if (i == 10) {
                    fg9.z0(this.currentAccount, getParentActivity(), p31.b0(this), j);
                    return;
                } else {
                    return;
                }
            } else {
                z = true;
            }
            getNotificationsController().G(this.a, 0L, z);
            p31.A(this, z, getResourceProvider()).j();
            o0();
        } else {
            if (i != 3) {
                z2 = false;
            }
            g0(z2);
        }
    }

    public final void g0(boolean z) {
        if (i0() != null && !z) {
            finishFragment();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.a);
        ov1 ov1Var = new ov1(bundle);
        presentFragment(ov1Var);
        if (z) {
            gl.e3(new yy(ov1Var, (byte) 1), 300L);
        }
    }

    public final void h0(RectF rectF) {
        dp dpVar = this.s;
        if (dpVar != null) {
            RectF rectF2 = (RectF) dpVar.a;
            float f = this.x;
            if (f < 1.0f) {
                rectF.set(gl.S1(rectF2.left, 0.0f, f), gl.S1(rectF2.top, 0.0f, f), gl.S1(rectF2.right, this.c.getWidth(), f), gl.S1(rectF2.bottom, this.c.getHeight(), f));
                return;
            }
        }
        rectF.set(0.0f, 0.0f, this.c.getWidth(), this.c.getHeight());
    }

    public final ov1 i0() {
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
            if (eVar instanceof ov1) {
                ov1 ov1Var = (ov1) eVar;
                if (ov1Var.a() == this.a) {
                    return ov1Var;
                }
            }
        }
        return null;
    }

    @Override
    public final boolean isLightStatusBar() {
        float f = this.r;
        if (f < 0.0f) {
            f = gl.B(getThemedColor(zsb.d6));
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

    public final void k0() {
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
                    zd4.g(e, true);
                }
            }
        }
    }

    public final float l0() {
        rt rtVar;
        RoundedCorner roundedCorner;
        if (Build.VERSION.SDK_INT >= 31 && (rtVar = this.c) != null && rtVar.getRootWindowInsets() != null && (roundedCorner = this.c.getRootWindowInsets().getRoundedCorner(0)) != null) {
            return roundedCorner.getRadius();
        }
        return 0.0f;
    }

    public final void m0(float f) {
        float min;
        this.x = f;
        rt rtVar = this.c;
        if (rtVar != null) {
            rtVar.invalidate();
            this.d.invalidateOutline();
            ds0 ds0Var = this.d;
            dp dpVar = this.s;
            float f2 = 1.0f;
            if (dpVar != null && !this.w) {
                min = 0.0f;
            } else if (dpVar == null) {
                min = 1.0f;
            } else {
                min = Math.min(1.0f, this.x / 0.22f);
            }
            ds0Var.setAlpha(min);
            hqa hqaVar = this.simpleActionBar;
            if (this.s != null && !this.w) {
                f2 = 0.0f;
            }
            hqaVar.setAlpha(f2);
        }
        bs0 bs0Var = this.e;
        if (bs0Var != null) {
            bs0Var.invalidate();
        }
        this.glassEngine.g();
    }

    public final void n0(int i, boolean z) {
        oqa oqaVar = this.f;
        if (z) {
            oqaVar.S(i);
        } else {
            oqaVar.u(i);
        }
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return false;
    }

    public final void o0() {
        if (this.f == null) {
            return;
        }
        boolean p2 = getMessagesController().p2(this.a, 0L, null);
        boolean d0 = d0();
        n0(4, !p2);
        n0(5, p2);
        n0(7, !d0);
        n0(8, d0);
    }

    @Override
    public final android.animation.AnimatorSet onCustomTransitionAnimation(boolean r15, java.lang.Runnable r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cs0.onCustomTransitionAnimation(boolean, java.lang.Runnable):android.animation.AnimatorSet");
    }

    @Override
    public final boolean onFragmentCreate() {
        fg7 messagesController = getMessagesController();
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
        getNotificationCenter().a(this, kr7.E0);
        getNotificationCenter().a(this, 2);
        getNotificationCenter().a(this, kr7.r);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, kr7.E0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, kr7.r);
        ds0 ds0Var = this.d;
        if (ds0Var != null) {
            ds0Var.c();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        ds0 ds0Var = this.d;
        if (ds0Var != null) {
            ds0Var.setActive(false);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ds0 ds0Var = this.d;
        if (ds0Var != null) {
            ds0Var.setActive(true);
            this.d.j();
        }
        o0();
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            gl.e3(new wr0(this, (byte) 0), 32L);
        }
    }

    public final void p0() {
        TL_bots.TL_botProfileWidget tL_botProfileWidget;
        boolean z = r11.a;
        TLRPC.UserFull userFull = this.b;
        if (userFull != null) {
            tL_botProfileWidget = userFull.bot_profile_widget;
        } else {
            tL_botProfileWidget = null;
        }
        ds0 ds0Var = this.d;
        if (ds0Var != null) {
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
            ds0Var.setWidget(tL_botProfileWidget);
            this.d.j();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
