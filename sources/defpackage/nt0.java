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
public final class nt0 extends e implements r18 {
    public static final i83 I = new i83(0.2d, 0.1d, 0.35d, 0.9d);
    public final RectF H;
    public final long a;
    public TLRPC.UserFull b;
    public gfa c;
    public ot0 d;
    public mt0 e;
    public g3b f;
    public boolean h;
    public final it0 n;
    public float r;
    public fq s;
    public boolean w;
    public float x;
    public AnimatorSet y;

    public nt0(Bundle bundle) {
        super(bundle);
        this.n = new it0(this, (byte) 0);
        this.r = -1.0f;
        this.x = 1.0f;
        this.H = new RectF();
        this.a = bundle.getLong("user_id");
        this.hasOwnBackground = true;
    }

    public static nt0 m0(int i, long j) {
        TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(j));
        if (X1 != null && X1.bot && !z.a()) {
            TLRPC.UserFull Y1 = ep7.s1(i).Y1(j);
            boolean z = g31.a;
            if (Y1 != null && Y1.bot_profile_widget != null) {
                return new nt0(ny6.i(j, "user_id"));
            }
            return null;
        }
        return null;
    }

    public static void r0(View view, int[] iArr, RectF rectF) {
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
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 10));
        g3b a = this.simpleActionBar.C().a(0, 2131231252);
        this.f = a;
        a.setContentDescription(on6.M0(2131754834, null));
        this.f.e(1, 2131232199, on6.M0(2131752981, null));
        this.f.e(2, 2131232127, on6.M0(2131752987, null));
        this.f.e(3, 2131232368, on6.M0(2131745440, null));
        this.f.e(4, 2131232270, on6.M0(2131747989, null));
        this.f.e(5, 2131232426, on6.M0(2131743371, null));
        this.f.e(6, 2131232377, on6.M0(2131752957, null));
        this.f.e(7, 2131232082, on6.M0(2131752982, null));
        this.f.e(8, 2131232356, on6.M0(2131752970, null));
        this.f.e(9, 2131231873, on6.M0(2131752988, null));
        this.f.e(10, 2131232347, on6.M0(2131745835, null));
        w0();
        this.c = new gfa(this, context);
        this.d = new ot0(context, this.currentAccount, this.a, getResourceProvider(), new kt0(this));
        gfa gfaVar = this.c;
        xh0 xh0Var = new xh0(this, (byte) 12);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(gfaVar, xh0Var);
        this.c.addView(this.d, zdf.c(-1.0f, -1));
        this.fragmentView = this.c;
        zh0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(this.c, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new uc0(this, (byte) 1);
        this.simpleActionBar.setBackground(null);
        mt0 mt0Var = new mt0(this, context, baseSimpleGlass);
        this.e = mt0Var;
        this.c.addView(mt0Var, zdf.c(-1.0f, -1));
        hn0 hn0Var = this.e.a;
        hn0Var.q(pfe.l(getResourceProvider()));
        hn0Var.r(cm.M(6.0f));
        this.e.c();
        x0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ot0 ot0Var;
        if (i == v18.G0) {
            if (((Long) objArr[0]).longValue() == this.a) {
                this.b = (TLRPC.UserFull) objArr[1];
                x0();
                w0();
            }
        } else if (i == 2) {
            mt0 mt0Var = this.e;
            if (mt0Var != null) {
                mt0Var.c();
            }
            w0();
        } else if (i == v18.r && (ot0Var = this.d) != null) {
            ot0Var.k();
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
            f = cm.B(getThemedColor(j6c.X5));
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

    public final boolean l0() {
        if (getMessagesController().C0.indexOfKey(this.a) < 0) {
            TLRPC.UserFull userFull = this.b;
            if (userFull == null || !userFull.blocked) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void n0(int i) {
        boolean z;
        String p;
        ep7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.User X1 = messagesController.X1(Long.valueOf(j));
        if (i == -1) {
            finishFragment();
            return;
        }
        boolean z2 = true;
        if (i == 1) {
            presentFragment(new ProfileActivity(ny6.i(j, "user_id"), null));
        } else if (i != 2 && i != 3) {
            if (i != 4) {
                if (i == 5) {
                    z = false;
                } else if (i == 6) {
                    if (X1 == null) {
                        p = null;
                    } else {
                        p = muc.p(X1);
                    }
                    if (!TextUtils.isEmpty(p)) {
                        try {
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", "https://" + getMessagesController().S2 + "/" + p);
                            startActivityForResult(Intent.createChooser(intent, on6.M0(2131752957, null)), 500);
                            return;
                        } catch (Exception e) {
                            pj4.g(e, true);
                            return;
                        }
                    }
                    return;
                } else if (i == 7 && X1 != null) {
                    ek.r(this, false, null, X1, false, true, false, true, new n(this, X1, (byte) 23));
                    return;
                } else if (i == 8) {
                    it0 it0Var = new it0(this, (byte) 1);
                    if (l0()) {
                        getMessagesController().u5(it0Var, j);
                        return;
                    } else {
                        it0Var.run();
                        return;
                    }
                } else if (i == 9) {
                    tv0.l(this.currentAccount, j);
                    return;
                } else if (i == 10) {
                    or9.y0(this.currentAccount, getParentActivity(), d51.b0(this), j);
                    return;
                } else {
                    return;
                }
            } else {
                z = true;
            }
            getNotificationsController().G(this.a, 0L, z);
            d51.A(this, z, getResourceProvider()).j();
            w0();
        } else {
            if (i != 3) {
                z2 = false;
            }
            o0(z2);
        }
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return false;
    }

    public final void o0(boolean z) {
        if (q0() != null && !z) {
            finishFragment();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.a);
        zw1 zw1Var = new zw1(bundle);
        presentFragment(zw1Var);
        if (z) {
            cm.g3(new d00(zw1Var, (byte) 1), 300L);
        }
    }

    @Override
    public final android.animation.AnimatorSet onCustomTransitionAnimation(boolean r15, java.lang.Runnable r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nt0.onCustomTransitionAnimation(boolean, java.lang.Runnable):android.animation.AnimatorSet");
    }

    @Override
    public final boolean onFragmentCreate() {
        ep7 messagesController = getMessagesController();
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
        getNotificationCenter().a(this, v18.G0);
        getNotificationCenter().a(this, 2);
        getNotificationCenter().a(this, v18.r);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v18.G0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, v18.r);
        ot0 ot0Var = this.d;
        if (ot0Var != null) {
            ot0Var.c();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        ot0 ot0Var = this.d;
        if (ot0Var != null) {
            ot0Var.setActive(false);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ot0 ot0Var = this.d;
        if (ot0Var != null) {
            ot0Var.setActive(true);
            this.d.k();
        }
        w0();
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            cm.g3(new it0(this, (byte) 0), 32L);
        }
    }

    public final void p0(RectF rectF) {
        fq fqVar = this.s;
        if (fqVar != null) {
            RectF rectF2 = (RectF) fqVar.a;
            float f = this.x;
            if (f < 1.0f) {
                rectF.set(cm.U1(rectF2.left, 0.0f, f), cm.U1(rectF2.top, 0.0f, f), cm.U1(rectF2.right, this.c.getWidth(), f), cm.U1(rectF2.bottom, this.c.getHeight(), f));
                return;
            }
        }
        rectF.set(0.0f, 0.0f, this.c.getWidth(), this.c.getHeight());
    }

    public final zw1 q0() {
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
            if (eVar instanceof zw1) {
                zw1 zw1Var = (zw1) eVar;
                if (zw1Var.a() == this.a) {
                    return zw1Var;
                }
            }
        }
        return null;
    }

    public final void s0() {
        if (Build.VERSION.SDK_INT >= 26 && this.c != null && getParentActivity() != null && this.c.isAttachedToWindow()) {
            int[] iArr = new int[2];
            this.c.getLocationInWindow(iArr);
            int max = Math.max(1, this.d.x.top);
            int i = iArr[0];
            Rect rect = new Rect(i, iArr[1], this.c.getWidth() + i, iArr[1] + max);
            if (rect.width() > 0) {
                Bitmap createBitmap = Bitmap.createBitmap(16, 4, Bitmap.Config.ARGB_8888);
                try {
                    PixelCopy.request(getParentActivity().getWindow(), rect, createBitmap, new kl(this, createBitmap, (byte) 1), new Handler(Looper.getMainLooper()));
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
        }
    }

    public final float t0() {
        gfa gfaVar;
        RoundedCorner roundedCorner;
        if (Build.VERSION.SDK_INT >= 31 && (gfaVar = this.c) != null && gfaVar.getRootWindowInsets() != null && (roundedCorner = this.c.getRootWindowInsets().getRoundedCorner(0)) != null) {
            return roundedCorner.getRadius();
        }
        return 0.0f;
    }

    public final void u0(float f) {
        float min;
        this.x = f;
        gfa gfaVar = this.c;
        if (gfaVar != null) {
            gfaVar.invalidate();
            this.d.invalidateOutline();
            ot0 ot0Var = this.d;
            fq fqVar = this.s;
            float f2 = 1.0f;
            if (fqVar != null && !this.w) {
                min = 0.0f;
            } else if (fqVar == null) {
                min = 1.0f;
            } else {
                min = Math.min(1.0f, this.x / 0.22f);
            }
            ot0Var.setAlpha(min);
            z2b z2bVar = this.simpleActionBar;
            if (this.s != null && !this.w) {
                f2 = 0.0f;
            }
            z2bVar.setAlpha(f2);
        }
        mt0 mt0Var = this.e;
        if (mt0Var != null) {
            mt0Var.invalidate();
        }
        this.glassEngine.g();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(int i, boolean z) {
        g3b g3bVar = this.f;
        if (z) {
            g3bVar.S(i);
        } else {
            g3bVar.u(i);
        }
    }

    public final void w0() {
        if (this.f == null) {
            return;
        }
        boolean p2 = getMessagesController().p2(this.a, 0L, null);
        boolean l0 = l0();
        v0(4, !p2);
        v0(5, p2);
        v0(7, !l0);
        v0(8, l0);
    }

    public final void x0() {
        TL_bots.TL_botProfileWidget tL_botProfileWidget;
        boolean z = g31.a;
        TLRPC.UserFull userFull = this.b;
        if (userFull != null) {
            tL_botProfileWidget = userFull.bot_profile_widget;
        } else {
            tL_botProfileWidget = null;
        }
        ot0 ot0Var = this.d;
        if (ot0Var != null) {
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
            ot0Var.setWidget(tL_botProfileWidget);
            this.d.k();
        }
    }
}
