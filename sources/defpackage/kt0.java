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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.utils.twidget.z;
public final class kt0 extends e implements uv7 {
    public static final h63 I = new h63(0.2d, 0.1d, 0.35d, 0.9d);
    public final RectF H;
    public final long a;
    public rzc b;
    public u6a c;
    public lt0 d;
    public jt0 e;
    public tta f;
    public boolean h;
    public final gt0 n;
    public float r;
    public qq s;
    public boolean w;
    public float x;
    public AnimatorSet y;

    public kt0(Bundle bundle) {
        super(bundle);
        this.n = new gt0(this, (byte) 0);
        this.r = -1.0f;
        this.x = 1.0f;
        this.H = new RectF();
        this.a = bundle.getLong("user_id");
        this.hasOwnBackground = true;
    }

    public static kt0 n0(int i, long j) {
        qzc b2 = gj7.w1(i).b2(Long.valueOf(j));
        if (b2 != null && b2.bot && !z.a()) {
            rzc c2 = gj7.w1(i).c2(j);
            boolean z = y21.a;
            if (c2 != null && c2.bot_profile_widget != null) {
                return new kt0(ss6.k(j, "user_id"));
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 10));
        tta a = this.simpleActionBar.E().a(0, 2131231253);
        this.f = a;
        a.setContentDescription(ki6.M0(2131754834, null));
        this.f.e(1, 2131232200, ki6.M0(2131752949, null));
        this.f.e(2, 2131232128, ki6.M0(2131752955, null));
        this.f.e(3, 2131232369, ki6.M0(2131745398, null));
        this.f.e(4, 2131232271, ki6.M0(2131747948, null));
        this.f.e(5, 2131232427, ki6.M0(2131743298, null));
        this.f.e(6, 2131232378, ki6.M0(2131752925, null));
        this.f.e(7, 2131232083, ki6.M0(2131752950, null));
        this.f.e(8, 2131232357, ki6.M0(2131752938, null));
        this.f.e(9, 2131231874, ki6.M0(2131752956, null));
        this.f.e(10, 2131232348, ki6.M0(2131745793, null));
        x0();
        this.c = new u6a(this, context);
        this.d = new lt0(context, this.currentAccount, this.a, getResourceProvider(), new pp6(this, (byte) 9));
        u6a u6aVar = this.c;
        ag0 ag0Var = new ag0(this, (byte) 14);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(u6aVar, ag0Var);
        this.c.addView(this.d, nqh.c(-1.0f, -1));
        this.fragmentView = this.c;
        di0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(this.c, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new cd0(this, (byte) 1);
        this.simpleActionBar.setBackground(null);
        jt0 jt0Var = new jt0(this, context, baseSimpleGlass);
        this.e = jt0Var;
        this.c.addView(jt0Var, nqh.c(-1.0f, -1));
        in0 in0Var = this.e.a;
        in0Var.q(ksg.m(getResourceProvider()));
        in0Var.r(nm.M(6.0f));
        this.e.c();
        y0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lt0 lt0Var;
        if (i == yv7.G0) {
            if (((Long) objArr[0]).longValue() == this.a) {
                this.b = (rzc) objArr[1];
                y0();
                x0();
            }
        } else if (i == 2) {
            jt0 jt0Var = this.e;
            if (jt0Var != null) {
                jt0Var.c();
            }
            x0();
        } else if (i == yv7.r && (lt0Var = this.d) != null) {
            lt0Var.k();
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
            f = nm.B(getThemedColor(aje.X5));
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
            rzc rzcVar = this.b;
            if (rzcVar == null || !rzcVar.blocked) {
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
        gj7 messagesController = getMessagesController();
        long j = this.a;
        qzc b2 = messagesController.b2(Long.valueOf(j));
        if (i == -1) {
            finishFragment();
            return;
        }
        boolean z2 = true;
        if (i == 1) {
            presentFragment(new ProfileActivity(ss6.k(j, "user_id"), null));
        } else if (i != 2 && i != 3) {
            if (i != 4) {
                if (i == 5) {
                    z = false;
                } else if (i == 6) {
                    if (b2 == null) {
                        p = null;
                    } else {
                        p = n6f.p(b2);
                    }
                    if (!TextUtils.isEmpty(p)) {
                        try {
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", "https://" + getMessagesController().S2 + "/" + p);
                            startActivityForResult(Intent.createChooser(intent, ki6.M0(2131752925, null)), 500);
                            return;
                        } catch (Exception e) {
                            tg4.g(e, true);
                            return;
                        }
                    }
                    return;
                } else if (i == 7 && b2 != null) {
                    qk.r(this, false, null, b2, false, true, false, true, new n(this, b2, (byte) 23));
                    return;
                } else if (i == 8) {
                    gt0 gt0Var = new gt0(this, (byte) 1);
                    if (m0()) {
                        getMessagesController().A5(gt0Var, j);
                        return;
                    } else {
                        gt0Var.run();
                        return;
                    }
                } else if (i == 9) {
                    nv0.l(this.currentAccount, j);
                    return;
                } else if (i == 10) {
                    uj9.A0(this.currentAccount, getParentActivity(), u41.b0(this), j);
                    return;
                } else {
                    return;
                }
            } else {
                z = true;
            }
            getNotificationsController().G(this.a, 0L, z);
            u41.A(this, z, getResourceProvider()).j();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kt0.onCustomTransitionAnimation(boolean, java.lang.Runnable):android.animation.AnimatorSet");
    }

    @Override
    public final boolean onFragmentCreate() {
        gj7 messagesController = getMessagesController();
        long j = this.a;
        qzc b2 = messagesController.b2(Long.valueOf(j));
        if (b2 == null) {
            return false;
        }
        rzc c2 = getMessagesController().c2(j);
        this.b = c2;
        if (c2 == null) {
            getMessagesController().k3(b2, this.classGuid, true, null);
        }
        getNotificationCenter().a(this, yv7.G0);
        getNotificationCenter().a(this, 2);
        getNotificationCenter().a(this, yv7.r);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yv7.G0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, yv7.r);
        lt0 lt0Var = this.d;
        if (lt0Var != null) {
            lt0Var.f();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        lt0 lt0Var = this.d;
        if (lt0Var != null) {
            lt0Var.setActive(false);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        lt0 lt0Var = this.d;
        if (lt0Var != null) {
            lt0Var.setActive(true);
            this.d.k();
        }
        x0();
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            nm.i3(new gt0(this, (byte) 0), 32L);
        }
    }

    public final void p0(boolean z) {
        if (r0() != null && !z) {
            finishFragment();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.a);
        yv1 yv1Var = new yv1(bundle);
        presentFragment(yv1Var);
        if (z) {
            nm.i3(new m00(yv1Var, (byte) 1), 300L);
        }
    }

    public final void q0(RectF rectF) {
        qq qqVar = this.s;
        if (qqVar != null) {
            RectF rectF2 = (RectF) qqVar.a;
            float f = this.x;
            if (f < 1.0f) {
                rectF.set(nm.V1(rectF2.left, 0.0f, f), nm.V1(rectF2.top, 0.0f, f), nm.V1(rectF2.right, this.c.getWidth(), f), nm.V1(rectF2.bottom, this.c.getHeight(), f));
                return;
            }
        }
        rectF.set(0.0f, 0.0f, this.c.getWidth(), this.c.getHeight());
    }

    public final yv1 r0() {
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
            if (eVar instanceof yv1) {
                yv1 yv1Var = (yv1) eVar;
                if (yv1Var.a() == this.a) {
                    return yv1Var;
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
                    PixelCopy.request(getParentActivity().getWindow(), rect, createBitmap, new vl(this, createBitmap, (byte) 1), new Handler(Looper.getMainLooper()));
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            }
        }
    }

    public final float u0() {
        u6a u6aVar;
        RoundedCorner roundedCorner;
        if (Build.VERSION.SDK_INT >= 31 && (u6aVar = this.c) != null && u6aVar.getRootWindowInsets() != null && (roundedCorner = this.c.getRootWindowInsets().getRoundedCorner(0)) != null) {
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
        u6a u6aVar = this.c;
        if (u6aVar != null) {
            u6aVar.invalidate();
            this.d.invalidateOutline();
            lt0 lt0Var = this.d;
            qq qqVar = this.s;
            float f2 = 1.0f;
            if (qqVar != null && !this.w) {
                min = 0.0f;
            } else if (qqVar == null) {
                min = 1.0f;
            } else {
                min = Math.min(1.0f, this.x / 0.22f);
            }
            lt0Var.setAlpha(min);
            mta mtaVar = this.simpleActionBar;
            if (this.s != null && !this.w) {
                f2 = 0.0f;
            }
            mtaVar.setAlpha(f2);
        }
        jt0 jt0Var = this.e;
        if (jt0Var != null) {
            jt0Var.invalidate();
        }
        this.glassEngine.g();
    }

    public final void w0(int i, boolean z) {
        tta ttaVar = this.f;
        if (z) {
            ttaVar.S(i);
        } else {
            ttaVar.u(i);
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
        nrb nrbVar;
        boolean z = y21.a;
        rzc rzcVar = this.b;
        if (rzcVar != null) {
            nrbVar = rzcVar.bot_profile_widget;
        } else {
            nrbVar = null;
        }
        lt0 lt0Var = this.d;
        if (lt0Var != null) {
            if (nrbVar == null) {
                if (rzcVar != null && !this.h && !this.finishing) {
                    this.h = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", this.a);
                    presentFragment(new ProfileActivity(bundle, null), true);
                    return;
                }
                return;
            }
            lt0Var.setWidget(nrbVar);
            this.d.k();
        }
    }
}
