package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import j$.util.Objects;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public class l6f extends e implements ss7, lz1, gn6 {
    public static final HashSet v1 = new HashSet();
    public final boolean A0;
    public final boolean B0;
    public String C0;
    public boolean D0;
    public HashSet E0;
    public boolean F0;
    public boolean G0;
    public byte H;
    public l32 H0;
    public boolean I;
    public i91 I0;
    public v5f J;
    public FrameLayout J0;
    public boolean K;
    public ea1 K0;
    public boolean L;
    public ed2 L0;
    public boolean M;
    public e6f M0;
    public lqb N;
    public boolean N0;
    public boolean O;
    public wa9 O0;
    public ygf P;
    public jl3 P0;
    public boolean Q;
    public jl3 Q0;
    public c6f R;
    public boolean R0;
    public x5f S;
    public final ep S0;
    public k6f T;
    public ti8 T0;
    public c8 U;
    public long U0;
    public c8 V;
    public qz1 V0;
    public c8 W;
    public float W0;
    public c8 X;
    public boolean X0;
    public c8 Y;
    public ml3 Y0;
    public boolean Z;
    public final boolean Z0;
    public final long a;
    public float a0;
    public ImageView a1;
    public final ArrayList b;
    public osd b0;
    public float b1;
    public int c;
    public long c0;
    public ValueAnimator c1;
    public z5f d;
    public boolean d0;
    public boolean d1;
    public kna e;
    public final HashSet e0;
    public trf e1;
    public o82 f;
    public boolean f0;
    public boolean f1;
    public NumberTextView g0;
    public j6f g1;
    public ds4 h;
    public t7 h0;
    public boolean h1;
    public t7 i0;
    public int i1;
    public t7 j0;
    public int j1;
    public t7 k0;
    public int k1;
    public t7 l0;
    public final ts3 l1;
    public t7 m0;
    public final k45 m1;
    public w4f n;
    public c8 n0;
    public final k45 n1;
    public c8 o0;
    public final g45 o1;
    public c8 p0;
    public final en0 p1;
    public t7 q0;
    public iqf q1;
    public final i93 r;
    public RadialProgressView r0;
    public final ArrayList r1;
    public final r5f s;
    public yi8 s0;
    public final RectF s1;
    public t7 t0;
    public final RectF t1;
    public t7 u0;
    public int u1;
    public i6f v0;
    public m6f w;
    public boolean w0;
    public qj3 x;
    public final boolean x0;
    public int y;
    public final boolean y0;
    public final boolean z0;

    public l6f(Bundle bundle) {
        super(bundle);
        this.b = new ArrayList();
        this.r = new i93(this, (byte) 8);
        this.y = 0;
        this.I = true;
        this.K = true;
        this.Z = true;
        this.a0 = 0.0f;
        this.e0 = new HashSet();
        this.F0 = false;
        this.S0 = new ep(new int[]{ws7.z5});
        this.W0 = 1.0f;
        ArrayList arrayList = new ArrayList();
        this.r1 = arrayList;
        RectF rectF = new RectF();
        this.s1 = rectF;
        RectF rectF2 = new RectF();
        this.t1 = rectF2;
        arrayList.add(rectF);
        arrayList.add(rectF2);
        long j = this.arguments.getLong("chat_id", 0L);
        this.a = j;
        this.x0 = this.arguments.getBoolean("for_select", false);
        this.y0 = this.arguments.getBoolean("forward_to", false);
        this.B0 = this.arguments.getBoolean("bot_share_to", false);
        this.z0 = this.arguments.getBoolean("quote", false);
        this.A0 = this.arguments.getBoolean("reply_to", false);
        this.C0 = this.arguments.getString("voicechat", null);
        this.D0 = this.arguments.getBoolean("videochat", false);
        this.s = getMessagesController().m4;
        this.Z0 = !zo6.y("topics_end_reached_", j, getUserConfig().j(), false);
        g45 g45Var = new g45();
        this.o1 = g45Var;
        g45Var.a(getThemedColor(ave.X5));
        if (Build.VERSION.SDK_INT >= 31) {
            this.l1 = new ts3(false);
            this.m1 = new k45(null);
            k45 k45Var = new k45(null);
            this.n1 = k45Var;
            en0 en0Var = new en0(k45Var, k45Var, k45Var);
            this.p1 = en0Var;
            en0Var.k = true;
            return;
        }
        this.l1 = null;
        this.m1 = null;
        this.n1 = null;
        this.p1 = new en0(g45Var, g45Var, g45Var);
    }

    public static e N0(gg7 gg7Var, wi7 wi7Var, Bundle bundle) {
        long j = bundle.getLong("chat_id");
        if (j != 0) {
            qub U0 = gg7Var.U0(-j);
            if (U0 != null && U0.view_forum_as_messages) {
                return new wu1(bundle);
            }
            lqb P0 = gg7Var.P0(j);
            if (P0 == null) {
                P0 = wi7Var.J0(j, true, new CountDownLatch(1), false, false, 0);
            }
            if (P0 != null && P0.view_forum_as_messages) {
                return new wu1(bundle);
            }
        }
        return new l6f(bundle);
    }

    public static e O0(LaunchActivity launchActivity, Bundle bundle) {
        return N0(gg7.w1(launchActivity.S), wi7.c0(launchActivity.S), bundle);
    }

    public static void U0(defpackage.wu1 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l6f.U0(wu1):void");
    }

    public static int x0(l6f l6fVar) {
        return l6fVar.currentAccount;
    }

    public final void E0(boolean z) {
        float f;
        boolean z2;
        ek3 ek3Var;
        this.w0 = z;
        ValueAnimator valueAnimator = this.c1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.c1.cancel();
        }
        if (this.e1 == null) {
            trf k = this.v0.k(8, false);
            this.e1 = k;
            if (this.Q0 != null) {
                bwe.h(ave.X5, getResourceProvider(), k);
            }
            this.e.addView(this.e1, g2i.c(44.0f, -1));
        }
        float f2 = this.a0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.c1 = ValueAnimator.ofFloat(f2, f);
        pm.Y3(this.v0, false, 1.0f, true, true);
        jl3 jl3Var = this.Q0;
        if (jl3Var != null && (ek3Var = jl3Var.K3) != null) {
            ek3Var.Q = !z;
        }
        if (!z && this.v0.getVisibility() == 0 && this.v0.getAlpha() == 1.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.d1 = z2;
        this.c1.addUpdateListener(new fbb(this, (byte) 13));
        this.v0.setVisibility(0);
        if (!z) {
            this.u0.setVisibility(0);
        } else {
            pm.a3(getParentActivity(), this.classGuid);
            c1(false);
        }
        this.c1.addListener(new b6f(this, z, (byte) 0));
        this.c1.setDuration(200L);
        this.c1.setInterpolator(t43.f);
        this.c1.start();
        ws7.e().k(ws7.A4, Boolean.TRUE);
    }

    @Override
    public final k45 F() {
        return this.n1;
    }

    public final void F0() {
        ts3 ts3Var;
        View view;
        a aVar;
        float f;
        int i;
        if (Build.VERSION.SDK_INT >= 31 && (ts3Var = this.l1) != null) {
            int M = pm.M(48.0f);
            int M2 = pm.M(48.0f) + ((int) this.Y0.c(pm.M(14.0f)));
            jl3 jl3Var = this.Q0;
            if (jl3Var != null) {
                view = jl3Var.fragmentView;
                aVar = jl3Var.getActionBar();
            } else {
                view = this.fragmentView;
                aVar = this.actionBar;
            }
            int measuredHeight = (view.getMeasuredHeight() - this.k1) - pm.M(8.0f);
            this.s1.set(0.0f, -M, view.getMeasuredWidth(), aVar.getMeasuredHeight() + M + M2);
            RectF rectF = this.t1;
            rectF.set(0.0f, measuredHeight - pm.M(56.0f), view.getMeasuredWidth(), measuredHeight);
            if (a3i.e(262144)) {
                f = 0.0f;
            } else {
                f = -pm.M(48.0f);
            }
            rectF.inset(0.0f, f);
            if (this.Q0 != null) {
                i = 2;
            } else {
                i = 1;
            }
            ts3Var.g(i, this.r1);
            ts3Var.e(this.q1, view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    @Override
    public final cqa H() {
        return this.d;
    }

    public final void H0() {
        v5f v5fVar;
        r5f r5fVar = this.s;
        long j = this.a;
        if (!r5fVar.f(j) && (v5fVar = this.J) != null) {
            int M0 = v5fVar.M0();
            if (this.b.isEmpty() || M0 >= this.r.b() - 5) {
                r5fVar.p(j);
            }
            J0();
        }
    }

    public final void I0(boolean z) {
        String str;
        gg7 messagesController = getMessagesController();
        long j = this.a;
        iqb O0 = messagesController.O0(Long.valueOf(j));
        lqb P0 = getMessagesController().P0(j);
        ed2 ed2Var = this.L0;
        if (ed2Var != null && ((str = this.C0) != null || this.D0)) {
            pei.l(O0, str, false, Boolean.valueOf(!ed2Var.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.C0 = null;
            this.D0 = false;
        } else if (this.C0 != null && z && P0 != null && P0.call == null && this.fragmentView != null && getParentActivity() != null) {
            os2.v(null, 2131748549, j41.b0(this), 2131624098, 36);
            this.C0 = null;
        }
    }

    public final void J0() {
        boolean z;
        r5f r5fVar = this.s;
        bm6 bm6Var = r5fVar.a;
        LongSparseIntArray longSparseIntArray = r5fVar.c;
        long j = this.a;
        if (longSparseIntArray.get(j, 0) == 1 && (bm6Var.f(j) == null || ((ArrayList) bm6Var.f(j)).isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        this.N0 = z;
        if (this.H0 != null) {
            ArrayList arrayList = this.b;
            if (arrayList.size() == 0 || (arrayList.size() == 1 && ((g6f) arrayList.get(0)).c != null && ((g6f) arrayList.get(0)).c.id == 1)) {
                this.H0.e(this.N0, this.fragmentBeginToShow);
            }
        }
        c6f c6fVar = this.R;
        if (c6fVar != null) {
            c6fVar.R0(c6fVar.E1());
        }
        c1(true);
    }

    public final void K0() {
        int i;
        float f;
        float f2;
        jl3 jl3Var = this.Q0;
        float f3 = 0.0f;
        if (jl3Var != null) {
            int M = pm.M(14.0f);
            ml3 ml3Var = jl3Var.O1;
            if (ml3Var != null) {
                f = ml3Var.c(M);
            } else {
                f = 0.0f;
            }
            float f4 = f + 0.0f;
            ml3 ml3Var2 = this.Y0;
            if (ml3Var2 != null) {
                float M2 = pm.M(7.0f);
                ml3 ml3Var3 = this.Q0.O1;
                if (ml3Var3 != null) {
                    f2 = ml3Var3.getMetadata().c.a;
                } else {
                    f2 = 0.0f;
                }
                ml3Var2.setTranslationY(f4 - (f2 * M2));
                ml3 ml3Var4 = this.Y0;
                int M3 = pm.M(14.0f);
                int M4 = pm.M(7.0f);
                ml3 ml3Var5 = this.Q0.O1;
                if (ml3Var5 != null) {
                    f3 = ml3Var5.getMetadata().c.a;
                }
                f3 = ml3Var4.c(pm.Y1(f3, M3, M4)) + f4;
            } else {
                f3 = f4;
            }
        } else {
            ml3 ml3Var6 = this.Y0;
            if (ml3Var6 != null) {
                f3 = 0.0f + ml3Var6.c(pm.M(14.0f));
            }
        }
        int i2 = this.k1 + this.i1;
        if (this.Z) {
            i = pm.M(51.0f);
        } else {
            i = 0;
        }
        this.R.setPadding(0, (int) f3, 0, i2 + i);
    }

    public final void L0() {
        this.e0.clear();
        this.actionBar.C();
        pm.a4(this.R);
        d1();
    }

    public final void M0(HashSet hashSet, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String J0 = rf6.J0(hashSet.size(), "DeleteTopics");
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = J0;
        ArrayList arrayList = new ArrayList(hashSet);
        if (hashSet.size() == 1) {
            bfVar.X = rf6.a0(null, null, 2131751421, this.s.g(this.a, ((Integer) arrayList.get(0)).intValue()).title);
        } else {
            bfVar.X = rf6.M0(2131751420, null);
        }
        alertDialog$Builder.j(rf6.M0(2131751521, null), new zu(this, hashSet, arrayList, runnable, (byte) 27));
        alertDialog$Builder.g(rf6.M0(2131752532, null), new une((byte) 27));
        bfVar.show();
        TextView textView = (TextView) bfVar.d(-1);
        if (textView != null) {
            bwe.X(textView, ave.k7, getResourceProvider());
        }
    }

    @Override
    public final boolean O() {
        return false;
    }

    public final void P0(boolean z, boolean z2) {
        boolean z3 = true;
        this.h.e(!z, (this.fragmentBeginToShow && z2) ? false : false);
    }

    public final void Q0(View view) {
        long j;
        if (getParentLayout() != null && !((ActionBarLayout) getParentLayout()).w() && (view instanceof j6f)) {
            fyb fybVar = ((j6f) view).Q;
            gg7 messagesController = getMessagesController();
            long j2 = this.a;
            long j3 = -j2;
            boolean F2 = messagesController.F2(j3);
            if (fybVar == null) {
                j = 0;
            } else if (F2) {
                j = nth.n(fybVar.from_id);
            } else {
                j = fybVar.id;
            }
            if (this.x0) {
                m6f m6fVar = this.w;
                if (m6fVar != null) {
                    qf1 qf1Var = m6fVar.a;
                    Bundle bundle = new Bundle();
                    o6f o6fVar = (o6f) qf1Var.b;
                    bundle.putLong("dialog_id", o6fVar.c);
                    bundle.putLong("topic_id", fybVar.id);
                    bundle.putBoolean("exception", true);
                    d09 d09Var = new d09(bundle, null);
                    d09Var.s = new zs9(qf1Var, fybVar, (byte) 20);
                    o6fVar.presentFragment(d09Var);
                }
                jl3 jl3Var = this.P0;
                if (jl3Var != null) {
                    jl3Var.r3(j3, j, true, this);
                }
            } else if (this.e0.size() > 0) {
                Z0(view);
            } else {
                if (this.inPreviewMode && pm.S1()) {
                    for (e eVar : getParentLayout().getFragmentStack()) {
                        if (eVar instanceof jl3) {
                            jl3 jl3Var2 = (jl3) eVar;
                            if (jl3Var2.R3()) {
                                vi7 vi7Var = jl3Var2.u2;
                                if (vi7Var.a == j3 && vi7Var.b == j) {
                                    return;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    this.U0 = j;
                    h1(false, false);
                }
                xq4.m(this, j2, fybVar, 0);
            }
        }
    }

    @Override
    public final long R() {
        return 0L;
    }

    public final boolean R0(View view, float f) {
        if (this.x0 || getParentLayout() == null || ((ActionBarLayout) getParentLayout()).w()) {
            return false;
        }
        if (!this.actionBar.D() && !pm.S1() && (view instanceof j6f)) {
            j6f j6fVar = (j6f) view;
            if (j6fVar.X(f)) {
                Y0(j6fVar);
                this.R.P0(true);
                this.R.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                return false;
            }
        }
        Z0(view);
        try {
            view.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        return true;
    }

    public final boolean S0(jxb jxbVar) {
        if (jxbVar == null || !"INVITE_REQUEST_SENT".equals(jxbVar.text)) {
            return true;
        }
        SharedPreferences.Editor edit = gg7.w1(this.currentAccount).c4.edit();
        edit.putLong("dialog_join_requested_time_" + (-this.a), System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean V = gd2.V(g());
        int i = wz5.s1;
        wz5.z0(parentActivity, this, j41.b0(this), V);
        a1(true);
        return false;
    }

    public final void T0(boolean z) {
        int i;
        iqb g;
        wsb wsbVar;
        if (z && (g = g()) != null && ((wsbVar = g.photo) == null || (wsbVar instanceof ysb))) {
            z = false;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", this.a);
        ProfileActivity profileActivity = new ProfileActivity(bundle, this.f.getSharedMediaPreloader());
        profileActivity.O3(this.N);
        if (this.fragmentView.getMeasuredHeight() > this.fragmentView.getMeasuredWidth() && this.f.getAvatarImageView().getImageReceiver().B() && z) {
            i = 2;
        } else {
            i = 1;
        }
        profileActivity.V3(i);
        presentFragment(profileActivity);
    }

    public final void V0(int i) {
        int i2;
        int i3;
        if (this.Q != i) {
            this.Q = i;
            ygf ygfVar = this.P;
            if (i == 0) {
                i2 = ave.mf;
            } else {
                i2 = ave.k7;
            }
            ygfVar.setTextColorKey(i2);
            ImageView imageView = this.a1;
            if (i == 1) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            imageView.setVisibility(i3);
            a1(false);
        }
    }

    public final void W0(boolean z) {
        if (oia.o() == 0) {
            return;
        }
        z5f z5fVar = this.d;
        if (z5fVar != null) {
            if (z) {
                z5fVar.setLayerType(2, null);
                z5fVar.setClipChildren(false);
                z5fVar.setClipToPadding(false);
            } else {
                z5fVar.setLayerType(0, null);
                z5fVar.setClipChildren(true);
                z5fVar.setClipToPadding(true);
            }
        }
        this.d.requestLayout();
        this.actionBar.requestLayout();
    }

    public final void X0(float f) {
        if (oia.o() != 0) {
            this.W0 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            c6f c6fVar = this.R;
            if (c6fVar != null) {
                float u = dd8.u(1.0f, this.W0, 0.05f, 1.0f);
                c6fVar.setPivotX(0.0f);
                c6fVar.setPivotY(0.0f);
                c6fVar.setScaleX(u);
                c6fVar.setScaleY(u);
                this.actionBar.setPivotX(0.0f);
                this.actionBar.setPivotY(0.0f);
                this.actionBar.setScaleX(u);
                this.actionBar.setScaleY(u);
            }
        }
    }

    public final void Y0(hh3 hh3Var) {
        boolean z;
        long j;
        try {
            hh3Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        ?? r3 = {new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232595, 1, getResourceProvider(), getParentActivity())};
        final fyb fybVar = hh3Var.Q;
        yc2 yc2Var = new yc2(getParentActivity(), this.currentAccount, r3[0].getSwipeBack(), false, new xc9(this, fybVar, false, (byte) 14), getResourceProvider());
        int b = r3[0].b(yc2Var.f);
        yc2Var.o = true;
        long j2 = this.a;
        long j3 = -j2;
        yc2Var.e(j3, fybVar.id, null);
        if (gd2.y(15, g())) {
            c8 c8Var = new c8(getParentActivity(), true, false);
            if (fybVar.pinned) {
                c8Var.k(rf6.M0(2131751375, null), 2131232428, null);
            } else {
                c8Var.k(rf6.M0(2131751376, null), 2131232308, null);
            }
            c8Var.setMinimumWidth(160);
            z = false;
            c8Var.setOnClickListener(new View.OnClickListener(this) {
                public final l6f b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    l6f l6fVar = this.b;
                    fyb fybVar2 = fybVar;
                    switch (b2) {
                        case 0:
                            l6f l6fVar2 = this.b;
                            l6fVar2.G0 = true;
                            l6fVar2.R0 = true;
                            l6fVar2.s.u(l6fVar2.a, fybVar2.id, !fybVar2.pinned, l6fVar2);
                            l6fVar2.finishPreviewFragment();
                            return;
                        case 1:
                            l6fVar.R0 = true;
                            l6fVar.s.A(fybVar2.id, l6fVar.a, !fybVar2.closed);
                            l6fVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(fybVar2.id));
                            l6fVar.M0(hashSet, new vq4(l6fVar, (byte) 5));
                            return;
                    }
                }
            });
            r3[0].addView(c8Var);
        } else {
            z = false;
        }
        c8 c8Var2 = new c8(getParentActivity(), z, z);
        if (getMessagesController().t2(j3, fybVar.id, null)) {
            c8Var2.k(rf6.M0(2131743262, null), 2131232271, null);
        } else {
            c8Var2.k(rf6.M0(2131747915, null), 2131232427, null);
        }
        c8Var2.setMinimumWidth(160);
        c8Var2.setOnClickListener(new ch(this, fybVar, (Serializable) r3, b, (byte) 7));
        boolean z2 = false;
        r3[0].addView(c8Var2);
        if (gd2.i(this.currentAccount, g(), fybVar)) {
            c8 c8Var3 = new c8(getParentActivity(), false, false);
            if (fybVar.closed) {
                c8Var3.k(rf6.M0(2131745612, null), 2131232421, null);
            } else {
                c8Var3.k(rf6.M0(2131751962, null), 2131232419, null);
            }
            c8Var3.setMinimumWidth(160);
            c8Var3.setOnClickListener(new View.OnClickListener(this) {
                public final l6f b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    l6f l6fVar = this.b;
                    fyb fybVar2 = fybVar;
                    switch (b2) {
                        case 0:
                            l6f l6fVar2 = this.b;
                            l6fVar2.G0 = true;
                            l6fVar2.R0 = true;
                            l6fVar2.s.u(l6fVar2.a, fybVar2.id, !fybVar2.pinned, l6fVar2);
                            l6fVar2.finishPreviewFragment();
                            return;
                        case 1:
                            l6fVar.R0 = true;
                            l6fVar.s.A(fybVar2.id, l6fVar.a, !fybVar2.closed);
                            l6fVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(fybVar2.id));
                            l6fVar.M0(hashSet, new vq4(l6fVar, (byte) 5));
                            return;
                    }
                }
            });
            z2 = false;
            r3[0].addView(c8Var3);
        }
        if (gd2.e(this.currentAccount, g(), fybVar)) {
            c8 c8Var4 = new c8(getParentActivity(), z2, true);
            c8Var4.k(rf6.J0(1, "DeleteTopics"), 2131232123, null);
            c8Var4.c(ave.k7, ave.j7);
            c8Var4.setMinimumWidth(160);
            c8Var4.setOnClickListener(new View.OnClickListener(this) {
                public final l6f b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    l6f l6fVar = this.b;
                    fyb fybVar2 = fybVar;
                    switch (b2) {
                        case 0:
                            l6f l6fVar2 = this.b;
                            l6fVar2.G0 = true;
                            l6fVar2.R0 = true;
                            l6fVar2.s.u(l6fVar2.a, fybVar2.id, !fybVar2.pinned, l6fVar2);
                            l6fVar2.finishPreviewFragment();
                            return;
                        case 1:
                            l6fVar.R0 = true;
                            l6fVar.s.A(fybVar2.id, l6fVar.a, !fybVar2.closed);
                            l6fVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(fybVar2.id));
                            l6fVar.M0(hashSet, new vq4(l6fVar, (byte) 5));
                            return;
                    }
                }
            });
            r3[0].addView(c8Var4);
        }
        boolean F2 = getMessagesController().F2(j3);
        if (this.T0 != null && this.parentLayout != null) {
            int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 6.0f);
            int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 6.0f);
            Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.scale(0.16666667f, 0.16666667f);
            this.parentLayout.getView().draw(canvas);
            Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / 180));
            this.T0.setBackground(new BitmapDrawable(createBitmap));
            this.T0.setAlpha(0.0f);
            if (this.T0.getParent() != null) {
                ((ViewGroup) this.T0.getParent()).removeView(this.T0);
            }
            this.parentLayout.getOverlayContainerView().addView(this.T0, g2i.c(-1.0f, -1));
        }
        wu1 wu1Var = new wu1(dd8.i(j2, "chat_id"));
        fyb fybVar2 = hh3Var.Q;
        if (F2) {
            j = nth.n(fybVar2.from_id);
        } else {
            j = fybVar2.id;
        }
        xq4.a(wu1Var, vi7.a(j3, j));
        presentFragmentAsPreviewWithMenu(wu1Var, r3[0]);
    }

    public final void Z0(android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l6f.Z0(android.view.View):void");
    }

    @Override
    public final long a() {
        return -this.a;
    }

    public final void a1(boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l6f.a1(boolean):void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    @Override
    public final boolean allowFinishFragmentInsteadOfRemoveFromStack() {
        return false;
    }

    @Override
    public final long b() {
        return 0L;
    }

    public final void b1() {
        RadialProgressView radialProgressView = this.r0;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgressColor(getThemedColor(ave.mf));
        this.h.updateColors();
        yi8 yi8Var = this.s0;
        int i = ave.X5;
        yi8Var.setBackgroundColor(getThemedColor(i));
        this.actionBar.setActionModeColor(getThemedColor(i));
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(getThemedColor(ave.m8));
        }
        this.v0.setBackgroundColor(getThemedColor(i));
    }

    @Override
    public final boolean c0(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void c1(boolean z) {
        boolean z2;
        if (this.U == null) {
            return;
        }
        gg7 messagesController = getMessagesController();
        long j = this.a;
        iqb O0 = messagesController.O0(Long.valueOf(j));
        int i = 0;
        if (!gd2.r0(getMessagesController().O0(Long.valueOf(j))) && gd2.w(15, O0) && !this.w0 && !this.x0 && !this.N0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.O = z2;
        c8 c8Var = this.U;
        if (!z2) {
            i = 8;
        }
        c8Var.setVisibility(i);
        P0(!this.O, z);
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        boolean z;
        int i3;
        boolean z2;
        float f;
        boolean z3;
        byte b;
        boolean z4;
        SpannableStringBuilder spannableStringBuilder;
        float f2;
        float f3;
        fo5 fo5Var;
        fo5 fo5Var2;
        jl3 jl3Var = this.Q0;
        if (jl3Var != null && jl3Var.a0) {
            i = pm.M(72.0f);
        } else {
            i = 0;
        }
        this.i1 = i;
        jl3 jl3Var2 = this.Q0;
        if (jl3Var2 != null && jl3Var2.a0) {
            i2 = pm.M(64.0f);
        } else {
            i2 = 0;
        }
        this.j1 = i2;
        z5f z5fVar = new z5f(this, context);
        this.d = z5fVar;
        this.fragmentView = z5fVar;
        bwe.h(ave.X5, getResourceProvider(), z5fVar);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setClipContent(true);
        a aVar = this.actionBar;
        if ((!pm.S1() || ((fo5Var2 = this.parentLayout) != null && ((ActionBarLayout) fo5Var2).b)) && !this.inPreviewMode) {
            z = true;
        } else {
            z = false;
        }
        aVar.setOccupyStatusBar(z);
        if (this.inPreviewMode) {
            this.actionBar.setBackgroundColor(0);
            this.actionBar.setInterceptTouches(false);
        }
        this.actionBar.setBackButtonDrawable(new ze0(false));
        this.actionBar.setActionBarMenuOnItemClick(new aa2(this, context, (byte) 5));
        this.actionBar.setOnClickListener(new View.OnClickListener(this) {
            public final l6f b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                t7 t7Var;
                byte b2 = r2;
                l6f l6fVar = this.b;
                switch (b2) {
                    case 0:
                        if (!l6fVar.w0) {
                            l6fVar.T0(false);
                            return;
                        }
                        return;
                    case 1:
                        l6fVar.presentFragment(y4f.m0(l6fVar.a, 0L));
                        return;
                    case 2:
                        l6fVar.getMessagesController().j2(-l6fVar.a, null, l6fVar.g());
                        l6fVar.a1(false);
                        return;
                    case 3:
                        l6fVar.finishPreviewFragment();
                        return;
                    default:
                        jl3 jl3Var3 = l6fVar.Q0;
                        if (jl3Var3 != null && (t7Var = jl3Var3.n0) != null) {
                            t7Var.performClick();
                            return;
                        }
                        return;
                }
            }
        });
        t6 y = this.actionBar.y();
        if (this.Q0 != null) {
            t7 a = y.a(0, 2131232517);
            this.t0 = a;
            a.setOnClickListener(new View.OnClickListener(this) {
                public final l6f b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    t7 t7Var;
                    byte b2 = r2;
                    l6f l6fVar = this.b;
                    switch (b2) {
                        case 0:
                            if (!l6fVar.w0) {
                                l6fVar.T0(false);
                                return;
                            }
                            return;
                        case 1:
                            l6fVar.presentFragment(y4f.m0(l6fVar.a, 0L));
                            return;
                        case 2:
                            l6fVar.getMessagesController().j2(-l6fVar.a, null, l6fVar.g());
                            l6fVar.a1(false);
                            return;
                        case 3:
                            l6fVar.finishPreviewFragment();
                            return;
                        default:
                            jl3 jl3Var3 = l6fVar.Q0;
                            if (jl3Var3 != null && (t7Var = jl3Var3.n0) != null) {
                                t7Var.performClick();
                                return;
                            }
                            return;
                    }
                }
            });
        } else {
            t7 a2 = y.a(0, 2131232517);
            this.t0 = a2;
            a2.O();
            a2.L(new n30(this, (byte) 25));
            this.t0.setSearchPaddingStart(56);
            this.t0.setSearchFieldHint(rf6.M0(2131745365, null));
            EditTextBoldCursor searchField = this.t0.getSearchField();
            bwe.X(searchField, ave.A6, getResourceProvider());
            bwe.D(searchField, ave.Bj, getResourceProvider());
            bwe.v(searchField, ave.He, getResourceProvider());
        }
        boolean z5 = y.c;
        a aVar2 = y.b;
        if (z5) {
            i3 = aVar2.u0;
        } else {
            i3 = aVar2.t0;
        }
        t7 b2 = y.b(0, 2131231253, null, i3, null, pm.M(48.0f), null, null);
        this.u0 = b2;
        b2.setContentDescription(rf6.M0(2131754834, null));
        this.u0.e(1, 2131232128, rf6.M0(2131743417, null));
        this.V = this.u0.e(2, 2131232060, rf6.M0(2131754394, null));
        t7 t7Var = this.u0;
        this.X = t7Var.d(14, 0, new a79(2131623944, pm.M(24.0f), pm.M(24.0f)), rf6.M0(2131753540, null), true, false, t7Var.q0);
        this.U = this.u0.e(3, 2131232420, rf6.M0(2131751625, null));
        this.Y = this.u0.e(15, 2131232348, rf6.M0(2131745759, null));
        this.W = this.u0.d(11, 2131232210, null, rf6.M0(2131748626, null), true, false, null);
        o82 o82Var = new o82(context, this, false, this.resourceProvider);
        this.f = o82Var;
        o82Var.getAvatarImageView().setRoundRadius(pm.M(16.0f));
        o82 o82Var2 = this.f;
        if ((!pm.S1() || ((fo5Var = this.parentLayout) != null && ((ActionBarLayout) fo5Var).b)) && !this.inPreviewMode) {
            z2 = true;
        } else {
            z2 = false;
        }
        o82Var2.setOccupyStatusBar(z2);
        o82 o82Var3 = this.f;
        long j = -this.a;
        if (j < 0) {
            f = 24.0f;
            z3 = true;
        } else {
            f = 24.0f;
            z3 = false;
        }
        o82Var3.b = z3;
        o82Var3.setClipChildren(false);
        this.actionBar.addView(this.f, 0, g2i.d(-2, -1.0f, 51, 56.0f, 0.0f, 86.0f, 0.0f));
        if (!this.x0) {
            this.f.getAvatarImageView().setOnClickListener(new i6(this, (byte) 19));
        }
        this.R = new c6f(this, context);
        xrf xrfVar = new xrf(this.d);
        ViewGroup viewGroup = this.d;
        en0 en0Var = this.p1;
        en0Var.h = xrfVar;
        en0Var.i = viewGroup;
        c6f c6fVar = this.R;
        jl3 jl3Var3 = this.Q0;
        if (jl3Var3 != null) {
            viewGroup = (ViewGroup) jl3Var3.getFragmentView();
        }
        c6f c6fVar2 = this.R;
        Objects.requireNonNull(c6fVar2);
        this.q1 = new iqf(c6fVar, viewGroup, new dg5(c6fVar2, (byte) 2));
        this.R.J0(new vq4(this, (byte) 6));
        SpannableString spannableString = new SpannableString("#");
        wq4 c = xq4.c(getParentActivity(), 0.85f, -1, false);
        c.setBounds(0, pm.M(2.0f), pm.M(16.0f), pm.M(18.0f));
        spannableString.setSpan(new ImageSpan(c, 2), 0, 1, 33);
        qj3 qj3Var = new qj3(this, pm.L2(rf6.M0(2131754714, null), spannableString, "#"), pm.L2(rf6.M0(2131754716, null), spannableString, "#"));
        this.x = qj3Var;
        qj3Var.b();
        if (this.I) {
            b = 2;
        } else {
            b = 0;
        }
        this.H = b;
        qj3 qj3Var2 = this.x;
        if (b != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        qj3Var2.X = z4;
        e6f e6fVar = new e6f(this);
        this.R.setHideIfEmpty(false);
        e6fVar.m = false;
        e6fVar.C = false;
        c6f c6fVar3 = this.R;
        this.M0 = e6fVar;
        c6fVar3.setItemAnimator(e6fVar);
        this.R.setOnScrollListener(new f6f(this, (byte) 0));
        c6f c6fVar4 = this.R;
        c6fVar4.a2 = true;
        c6fVar4.b2 = false;
        wa9 wa9Var = new wa9(c6fVar4, true);
        this.O0 = wa9Var;
        this.R.setItemsEnterAnimator(wa9Var);
        this.R.setOnItemClickListener(new t39(this, (byte) 26));
        this.R.setOnItemLongClickListener(new t5f(this));
        this.R.setOnScrollListener(new f6f(this, (byte) 1));
        c6f c6fVar5 = this.R;
        v5f v5fVar = new v5f(this);
        this.J = v5fVar;
        c6fVar5.setLayoutManager(v5fVar);
        this.R.setAdapter(this.r);
        this.R.setClipToPadding(false);
        this.R.l(new w5f(this));
        k6f k6fVar = new k6f(this);
        this.T = k6fVar;
        x5f x5fVar = new x5f(this, k6fVar);
        this.S = x5fVar;
        x5fVar.h(this.R);
        this.d.addView(this.R, g2i.c(-1.0f, -1));
        ((ViewGroup.MarginLayoutParams) this.R.getLayoutParams()).topMargin = -pm.M(100.0f);
        ds4 ds4Var = new ds4(this.resourceProvider, getParentActivity(), false);
        this.h = ds4Var;
        this.d.addView(ds4Var, ds4.b());
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final l6f b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                t7 t7Var2;
                byte b22 = r2;
                l6f l6fVar = this.b;
                switch (b22) {
                    case 0:
                        if (!l6fVar.w0) {
                            l6fVar.T0(false);
                            return;
                        }
                        return;
                    case 1:
                        l6fVar.presentFragment(y4f.m0(l6fVar.a, 0L));
                        return;
                    case 2:
                        l6fVar.getMessagesController().j2(-l6fVar.a, null, l6fVar.g());
                        l6fVar.a1(false);
                        return;
                    case 3:
                        l6fVar.finishPreviewFragment();
                        return;
                    default:
                        jl3 jl3Var32 = l6fVar.Q0;
                        if (jl3Var32 != null && (t7Var2 = jl3Var32.n0) != null) {
                            t7Var2.performClick();
                            return;
                        }
                        return;
                }
            }
        });
        this.h.c.setImageResource(2131231275);
        this.h.c.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.h.c.setPadding(pm.M(12.0f), pm.M(12.0f), pm.M(12.0f), pm.M(12.0f));
        this.h.setContentDescription(rf6.M0(2131751625, null));
        zm4 zm4Var = new zm4(context, null);
        zm4Var.setViewType(24);
        zm4Var.setVisibility(8);
        zm4Var.x = true;
        w4f w4fVar = new w4f(context, (byte) 1);
        TextView textView = new TextView(context);
        w4fVar.d = textView;
        if (rf6.a0) {
            spannableStringBuilder = new SpannableStringBuilder("  ");
            spannableStringBuilder.setSpan(new fn2(2131230878, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) rf6.M0(2131743672, null));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131743672, null));
            spannableStringBuilder.append((CharSequence) "  ");
            spannableStringBuilder.setSpan(new fn2(2131230876, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        }
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setLayerType(2, null);
        bwe.X(textView, ave.s6, getResourceProvider());
        boolean z6 = rf6.a0;
        if (z6) {
            f2 = 72.0f;
        } else {
            f2 = 32.0f;
        }
        if (z6) {
            f3 = 32.0f;
        } else {
            f3 = 72.0f;
        }
        w4fVar.addView(textView, g2i.d(-2, -2.0f, 81, f2, 0.0f, f3, 32.0f));
        this.n = w4fVar;
        textView.setAlpha(0.0f);
        l32 l32Var = new l32(this, context, zm4Var);
        this.H0 = l32Var;
        try {
            l32Var.b.getImageReceiver().L(2);
        } catch (Exception unused) {
        }
        this.H0.e(this.N0, this.fragmentBeginToShow);
        this.H0.d.setText(rf6.M0(2131747674, null));
        g1();
        this.n.addView(zm4Var);
        this.n.addView(this.H0);
        this.d.addView(this.n);
        this.R.setEmptyView(this.n);
        this.s0 = new yi8(context, (byte) 23);
        ygf ygfVar = new ygf(context);
        this.P = ygfVar;
        this.s0.addView(ygfVar);
        this.d.addView(this.s0, g2i.e(-1, 51, 80));
        this.P.setOnClickListener(new y5f(this));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.r0 = radialProgressView;
        radialProgressView.setSize(pm.M(22.0f));
        this.r0.setVisibility(4);
        this.s0.addView(this.r0, g2i.e(30, 30, 17));
        ImageView imageView = new ImageView(context);
        this.a1 = imageView;
        imageView.setImageResource(2131231997);
        this.a1.setContentDescription(rf6.M0(2131751964, null));
        ImageView imageView2 = this.a1;
        int i4 = ave.Oe;
        imageView2.setBackground(sue.c(null, sue.b(getThemedColor(i4))));
        bwe.s(this.a1, i4, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        this.a1.setScaleType(ImageView.ScaleType.CENTER);
        this.s0.addView(this.a1, g2i.d(36, 36.0f, 53, 0.0f, 6.0f, 2.0f, 0.0f));
        this.a1.setOnClickListener(new View.OnClickListener(this) {
            public final l6f b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                t7 t7Var2;
                byte b22 = r2;
                l6f l6fVar = this.b;
                switch (b22) {
                    case 0:
                        if (!l6fVar.w0) {
                            l6fVar.T0(false);
                            return;
                        }
                        return;
                    case 1:
                        l6fVar.presentFragment(y4f.m0(l6fVar.a, 0L));
                        return;
                    case 2:
                        l6fVar.getMessagesController().j2(-l6fVar.a, null, l6fVar.g());
                        l6fVar.a1(false);
                        return;
                    case 3:
                        l6fVar.finishPreviewFragment();
                        return;
                    default:
                        jl3 jl3Var32 = l6fVar.Q0;
                        if (jl3Var32 != null && (t7Var2 = jl3Var32.n0) != null) {
                            t7Var2.performClick();
                            return;
                        }
                        return;
                }
            }
        });
        this.a1.setVisibility(8);
        a1(false);
        kna knaVar = new kna((byte) 10, context, this);
        this.e = knaVar;
        if (this.Q0 == null) {
            this.d.addView(knaVar, g2i.e(-1, -1, 119));
        }
        i6f i6fVar = new i6f(this, context);
        this.v0 = i6fVar;
        i6fVar.setVisibility(8);
        this.e.addView(this.v0, g2i.d(-1, -1.0f, 119, 0.0f, 44.0f, 0.0f, 0.0f));
        i6f i6fVar2 = this.v0;
        int i5 = ave.X5;
        bwe.h(i5, getResourceProvider(), i6fVar2);
        this.actionBar.setDrawBlurBackground(new t5f(this));
        getMessagesStorage().J0(this.a, true, null, true, false, 0);
        ml3 ml3Var = new ml3(context);
        this.Y0 = ml3Var;
        ml3Var.setPadding(pm.M(11.0f), pm.M(21.0f), pm.M(11.0f), pm.M(21.0f));
        cn0 c2 = en0Var.c(this.Y0, u3h.o(this.resourceProvider), false);
        qp8.s(c2, pm.M(f), 7.0f);
        this.Y0.setBlurredBackground(c2);
        this.Y0.setOnAnimatedHeightChangedListener(new vq4(this, (byte) 1));
        this.d.addView(this.Y0, g2i.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
        iqb g = g();
        if (g != null) {
            qz1 qz1Var = new qz1(this, g);
            this.V0 = qz1Var;
            this.Y0.addView(qz1Var.f(), g2i.o(-1, 40));
            this.Y0.i(3, this.V0.f());
            this.Y0.h(this.V0.f());
            qz1 qz1Var2 = this.V0;
            qz1Var2.m = new t5f(this);
            lqb lqbVar = this.N;
            qz1Var2.l = lqbVar;
            if (lqbVar != null) {
                qz1Var2.g(lqbVar.requests_pending, lqbVar.recent_requesters, false);
            }
        }
        if (!this.inPreviewMode) {
            FrameLayout frameLayout = new FrameLayout(context);
            this.J0 = frameLayout;
            this.Y0.addView(frameLayout);
            this.Y0.i(4, this.J0);
            this.Y0.h(this.J0);
            this.Y0.j(this.J0, true, false);
            ea1 ea1Var = new ea1(this, context, this);
            this.K0 = ea1Var;
            this.J0.addView(ea1Var);
            this.Y0.setCallFragmentContextView(this.K0);
        }
        FrameLayout.LayoutParams c3 = g2i.c(-2.0f, -1);
        if (this.inPreviewMode) {
            c3.topMargin = pm.m;
        }
        if (!isInPreviewMode()) {
            this.d.addView(this.actionBar, c3);
        }
        H0();
        ti8 ti8Var = new ti8((byte) 18, context, this);
        this.T0 = ti8Var;
        ti8Var.setForeground(new ColorDrawable(en2.p(getThemedColor(i5), 100)));
        this.T0.setFocusable(false);
        this.T0.setImportantForAccessibility(2);
        this.T0.setOnClickListener(new View.OnClickListener(this) {
            public final l6f b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                t7 t7Var2;
                byte b22 = r2;
                l6f l6fVar = this.b;
                switch (b22) {
                    case 0:
                        if (!l6fVar.w0) {
                            l6fVar.T0(false);
                            return;
                        }
                        return;
                    case 1:
                        l6fVar.presentFragment(y4f.m0(l6fVar.a, 0L));
                        return;
                    case 2:
                        l6fVar.getMessagesController().j2(-l6fVar.a, null, l6fVar.g());
                        l6fVar.a1(false);
                        return;
                    case 3:
                        l6fVar.finishPreviewFragment();
                        return;
                    default:
                        jl3 jl3Var32 = l6fVar.Q0;
                        if (jl3Var32 != null && (t7Var2 = jl3Var32.n0) != null) {
                            t7Var2.performClick();
                            return;
                        }
                        return;
                }
            }
        });
        this.T0.setFitsSystemWindows(true);
        this.Z = true;
        if (this.inPreviewMode && pm.S1()) {
            Iterator it = getParentLayout().getFragmentStack().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e eVar = (e) it.next();
                if (eVar instanceof jl3) {
                    jl3 jl3Var4 = (jl3) eVar;
                    if (jl3Var4.R3()) {
                        vi7 vi7Var = jl3Var4.u2;
                        if (vi7Var.a == j) {
                            this.U0 = vi7Var.b;
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
            h1(false, false);
        }
        a1(false);
        b1();
        if (gd2.R(g())) {
            getMessagesController().I0().j(j, new pk9(this, (byte) 26));
        }
        View view = this.fragmentView;
        t5f t5fVar = new t5f(this);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(view, t5fVar);
        return this.fragmentView;
    }

    public final void d1() {
        boolean z;
        if (gd2.y(15, g()) && !this.e0.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (this.f0 != z) {
            this.f0 = z;
            i93 i93Var = this.r;
            i93Var.m(0, i93Var.b());
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lqb lqbVar;
        int i3 = ws7.V;
        long j = this.a;
        if (i == i3) {
            lqb lqbVar2 = (lqb) objArr[0];
            rsb rsbVar = lqbVar2.participants;
            if (rsbVar != null && (lqbVar = this.N) != null) {
                lqbVar.participants = rsbVar;
            }
            if (lqbVar2.id == j) {
                a1(false);
                qz1 qz1Var = this.V0;
                if (qz1Var != null) {
                    qz1Var.l = lqbVar2;
                    qz1Var.g(lqbVar2.requests_pending, lqbVar2.recent_requesters, true);
                }
                I0(((Boolean) objArr[3]).booleanValue());
            }
        } else if (i == ws7.E5) {
            a1(false);
        } else if (i == ws7.v3) {
            if (j == (-((Long) objArr[2]).longValue())) {
                this.b0 = (osd) objArr[0];
            }
        } else if (i == ws7.z5) {
            if (j == ((Long) objArr[0]).longValue()) {
                h1(false, true);
                if (objArr.length > 1 && ((Boolean) objArr[1]).booleanValue()) {
                    H0();
                }
                J0();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = gg7.A5;
            if (intValue == 8192) {
                a1(false);
            }
            if ((intValue & 512) > 0) {
                getMessagesController().m4.z(j, false);
                boolean canScrollVertically = this.R.canScrollVertically(-1);
                h1(true, false);
                if (!canScrollVertically) {
                    this.J.m0(0);
                }
            }
        } else if (i == ws7.r) {
            h1(false, false);
        } else if (i == ws7.x2) {
            Long l = (Long) objArr[0];
            if (j == l.longValue()) {
                this.L0 = getMessagesController().i1(l.longValue(), false, null);
                ea1 ea1Var = this.K0;
                if (ea1Var != null) {
                    ea1Var.a(!this.fragmentBeginToShow);
                }
                I0(false);
            }
        } else if (i == ws7.h0) {
            h1(false, false);
            a1(true);
        } else if (i != ws7.A5 && i == ws7.s) {
            removeSelfFromStack(true);
        }
        if (i == ws7.j0 && getParentActivity() != null && this.inPreviewMode && pm.S1()) {
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            long longValue = ((Long) objArr[0]).longValue();
            long longValue2 = ((Long) objArr[1]).longValue();
            if (longValue == (-j) && !booleanValue) {
                if (this.U0 != longValue2) {
                    this.U0 = longValue2;
                    h1(false, false);
                }
            } else if (this.U0 != 0) {
                this.U0 = 0L;
                h1(false, false);
            }
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e1(float f) {
        this.a0 = f;
        f1();
        this.f1 = true;
        float f2 = 1.0f - f;
        this.f.getTitleTextView().setAlpha(f2);
        this.f.getSubtitleTextView().setAlpha(f2);
        trf trfVar = this.e1;
        if (trfVar != null) {
            trfVar.setTranslationY((-pm.M(16.0f)) * f2);
            this.e1.setAlpha(f);
        }
        this.v0.setTranslationY((-pm.M(16.0f)) * f2);
        this.v0.setAlpha(f);
        if (isInPreviewMode()) {
            this.e.invalidate();
        }
        this.d.invalidate();
        this.R.setAlpha(f2);
        if (this.d1) {
            float A = of4.A(1.0f, this.a0, 0.02f, 0.98f);
            this.R.setScaleX(A);
            this.R.setScaleY(A);
        }
    }

    public final void f1() {
        int themedColor = getThemedColor(ave.p8);
        a aVar = this.actionBar;
        int i = ave.s8;
        aVar.L(en2.f(this.a0, themedColor, getThemedColor(i)), false);
        this.actionBar.L(en2.f(this.a0, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.K(en2.f(this.a0, getThemedColor(ave.n8), getThemedColor(ave.t8)), false);
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(en2.f(this.a0, getThemedColor(ave.m8), getThemedColor(ave.X5)));
        }
    }

    @Override
    public final iqb g() {
        return getMessagesController().O0(Long.valueOf(this.a));
    }

    public final void g1() {
        l32 l32Var = this.H0;
        if (l32Var != null && l32Var.e != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
            fn2 fn2Var = new fn2(2131231253, 0);
            fn2Var.c(pm.M(16.0f));
            spannableStringBuilder.setSpan(fn2Var, 0, 1, 0);
            if (gd2.y(15, g())) {
                this.H0.e.setText(pm.L2(pm.X2(rf6.M0(2131747672, null)), spannableStringBuilder, "%s"));
                return;
            }
            String M0 = rf6.M0(2131750354, null);
            fyb g = getMessagesController().m4.g(this.a, 1L);
            if (g != null) {
                M0 = g.title;
            }
            this.H0.e.setText(pm.X2(rf6.a0("NoTopicsDescriptionUser", null, 2131747671, M0)));
        }
    }

    @Override
    public final ed2 getGroupCall() {
        ed2 ed2Var = this.L0;
        if (ed2Var != null && (ed2Var.b instanceof dzb)) {
            return ed2Var;
        }
        return null;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        i6f i6fVar = this.v0;
        if (i6fVar != null && i6fVar.d0 != null) {
            int i = qa5.h;
        }
        return arrayList;
    }

    @Override
    public final s8d h() {
        return null;
    }

    public final void h1(boolean z, boolean z2) {
        v5f v5fVar;
        e6f e6fVar;
        fyb fybVar;
        if (!z && this.R0) {
            z = true;
        }
        this.R0 = false;
        r5f r5fVar = this.s;
        long j = this.a;
        ArrayList m = r5fVar.m(j);
        if (m != null) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            e6f e6fVar2 = null;
            if (iif.w(gg7.w1(this.currentAccount).b2(Long.valueOf(-j))) && this.y0) {
                arrayList.add(new g6f(3, null));
            }
            for (int i = 0; i < m.size(); i++) {
                HashSet hashSet = this.E0;
                if (hashSet == null || !hashSet.contains(Integer.valueOf(((fyb) m.get(i)).id))) {
                    arrayList.add(new g6f(0, (fyb) m.get(i)));
                }
            }
            if (!arrayList.isEmpty() && !r5fVar.f(j) && this.Z0) {
                arrayList.add(new g6f(1, null));
            }
            int size2 = arrayList.size();
            if (this.fragmentBeginToShow && z2 && size2 > size) {
                this.O0.b(size + 4);
                z = false;
            }
            this.y = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                g6f g6fVar = (g6f) arrayList.get(i2);
                if (g6fVar != null && (fybVar = g6fVar.c) != null && fybVar.hidden) {
                    this.y++;
                }
            }
            c6f c6fVar = this.R;
            if (c6fVar != null) {
                ac9 itemAnimator = c6fVar.getItemAnimator();
                if (z) {
                    e6fVar = this.M0;
                } else {
                    e6fVar = null;
                }
                if (itemAnimator != e6fVar) {
                    c6f c6fVar2 = this.R;
                    if (z) {
                        e6fVar2 = this.M0;
                    }
                    c6fVar2.setItemAnimator(e6fVar2);
                }
            }
            i93 i93Var = this.r;
            if (i93Var != null) {
                i93Var.E(arrayList2, arrayList);
            }
            if ((this.G0 || size == 0) && (v5fVar = this.J) != null) {
                v5fVar.g1(0, 0);
                this.G0 = false;
            }
        }
        J0();
        g1();
    }

    @Override
    public final boolean isLightStatusBar() {
        int i;
        if (this.w0) {
            i = ave.X5;
        } else {
            i = ave.m8;
        }
        int themedColor = getThemedColor(i);
        if (this.actionBar.D()) {
            themedColor = getThemedColor(ave.q8);
        }
        if (en2.h(themedColor) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final k45 j() {
        return this.m1;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (!this.e0.isEmpty()) {
            if (z) {
                L0();
                return false;
            }
        } else if (this.w0) {
            if (z) {
                this.actionBar.G(this.t0.U(false));
            }
        } else {
            return super.onBackPressed(z);
        }
        return false;
    }

    @Override
    public final void onBecomeFullyHidden() {
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.t(true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        gg7 messagesController = getMessagesController();
        long j = this.a;
        messagesController.h3(0, j, true);
        long j2 = -j;
        this.h1 = getMessagesController().G4(j2);
        ws7.f(this.currentAccount).b(this, ws7.E5);
        ws7.f(this.currentAccount).b(this, ws7.v3);
        ws7.f(this.currentAccount).b(this, ws7.V);
        ws7.f(this.currentAccount).b(this, ws7.z5);
        ws7.f(this.currentAccount).b(this, 2);
        ws7.f(this.currentAccount).b(this, ws7.r);
        ws7.f(this.currentAccount).b(this, ws7.x2);
        ws7.f(this.currentAccount).b(this, ws7.h0);
        ws7.f(this.currentAccount).b(this, ws7.A5);
        ws7.f(this.currentAccount).b(this, ws7.s);
        ws7.f(this.currentAccount).b(this, ws7.j0);
        h1(false, false);
        q5a.r(this.currentAccount);
        iqb O0 = getMessagesController().O0(Long.valueOf(j));
        if (gd2.T(O0)) {
            getMessagesController().o5(O0, this.classGuid, false, null);
        }
        Long valueOf = Long.valueOf(j);
        HashSet hashSet = v1;
        if (!hashSet.contains(valueOf)) {
            hashSet.add(Long.valueOf(j));
            ?? tLMethod = new TLMethod();
            ?? tLObject = new TLObject();
            tLMethod.peer = tLObject;
            tLObject.peer = getMessagesController().n1(j2);
            getConnectionsManager().sendRequest(tLMethod, null);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        this.S0.e();
        ws7.f(this.currentAccount).n(this, ws7.E5);
        ws7.f(this.currentAccount).n(this, ws7.v3);
        ws7.f(this.currentAccount).n(this, ws7.V);
        ws7.f(this.currentAccount).n(this, ws7.z5);
        ws7.f(this.currentAccount).n(this, 2);
        ws7.f(this.currentAccount).n(this, ws7.r);
        ws7.f(this.currentAccount).n(this, ws7.x2);
        ws7.f(this.currentAccount).n(this, ws7.h0);
        ws7.f(this.currentAccount).n(this, ws7.A5);
        ws7.f(this.currentAccount).n(this, ws7.s);
        ws7.f(this.currentAccount).n(this, ws7.j0);
        gg7 messagesController = getMessagesController();
        long j = this.a;
        iqb O0 = messagesController.O0(Long.valueOf(j));
        if (gd2.T(O0)) {
            getMessagesController().o5(O0, this.classGuid, true, null);
        }
        super.onFragmentDestroy();
        if (this.h1) {
            this.h1 = false;
            getMessagesController().q4(-j);
        }
        jl3 jl3Var = this.Q0;
        if (jl3Var != null && jl3Var.K3 != null) {
            jl3Var.getActionBar().setSearchAvatarImageView(null);
            this.Q0.K3.Q = true;
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        LongSparseIntArray longSparseIntArray = getMessagesController().m4.r;
        long j = this.a;
        int i = 0;
        int i2 = longSparseIntArray.get(j, 0) - 1;
        if (i2 >= 0) {
            i = i2;
        }
        longSparseIntArray.put(j, i);
        setBulletinDelegate(null);
    }

    @Override
    public final void onResume() {
        super.onResume();
        r5f r5fVar = getMessagesController().m4;
        LongSparseIntArray longSparseIntArray = r5fVar.r;
        long j = this.a;
        longSparseIntArray.put(j, longSparseIntArray.get(j, 0) + 1);
        r5fVar.z(j, true);
        this.K = false;
        pm.a4(this.R);
        this.K = true;
        setBulletinDelegate(new pz(this, (byte) 25));
        if (this.inPreviewMode && !getMessagesController().z2(-j)) {
            finishFragment();
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        if (oia.o() != 0 && this.X0) {
            X0(f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        int b;
        super.onThemeColorsChanged();
        g45 g45Var = this.o1;
        if (g45Var != null) {
            g45Var.a(getThemedColor(ave.X5));
        }
        if (this.a1 != null && (b = sue.b(getThemedColor(ave.Oe))) != this.u1) {
            this.u1 = b;
            ave.G1(this.a1.getBackground(), b, true);
        }
        for (int i = 0; i < 2; i++) {
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(ave.A8), true);
            this.actionBar.N(getThemedColor(ave.y8), false, true);
            this.actionBar.N(getThemedColor(ave.z8), true, true);
            this.actionBar.O(getThemedColor(ave.C5), true);
        }
        ti8 ti8Var = this.T0;
        if (ti8Var != null && (ti8Var.getForeground() instanceof ColorDrawable)) {
            ((ColorDrawable) this.T0.getForeground()).setColor(en2.p(getThemedColor(ave.X5), 100));
        }
        b1();
        try {
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setActionModeColor(getThemedColor(ave.X5));
            }
            qj3 qj3Var = this.x;
            if (qj3Var != null) {
                qj3Var.h();
            }
            if (this.actionBar != null && this.f1) {
                f1();
            }
            NumberTextView numberTextView = this.g0;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(ave.s8));
            }
            t7 t7Var = this.t0;
            if (t7Var != null && t7Var.getSearchField() != null) {
                this.t0.getSearchField().setCursorColor(getThemedColor(ave.He));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        ek3 ek3Var;
        ti8 ti8Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (ti8Var = this.T0) != null) {
            if (ti8Var.getParent() != null) {
                ((ViewGroup) this.T0.getParent()).removeView(this.T0);
            }
            this.T0.setBackground(null);
        }
        if (z) {
            I0(false);
        }
        this.S0.e();
        if (!z) {
            if (this.x0 && this.L) {
                removeSelfFromStack();
                jl3 jl3Var = this.P0;
                if (jl3Var != null) {
                    jl3Var.removeSelfFromStack();
                }
            } else if (this.M) {
                removeSelfFromStack();
                jl3 jl3Var2 = this.Q0;
                if (jl3Var2 != null && (ek3Var = jl3Var2.K3) != null && ek3Var.c()) {
                    this.Q0.K3.a();
                }
            }
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        ti8 ti8Var = this.T0;
        if (ti8Var != null && ti8Var.getVisibility() == 0) {
            ti8 ti8Var2 = this.T0;
            if (z) {
                ti8Var2.setAlpha(1.0f - f);
            } else {
                ti8Var2.setAlpha(f);
            }
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        this.S0.d();
    }

    @Override
    public final boolean p() {
        return false;
    }

    @Override
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        if (!z && z2) {
            this.X0 = true;
            W0(true);
            return;
        }
        this.X0 = false;
        W0(false);
        X0(1.0f);
    }

    @Override
    public final o82 r() {
        return this.f;
    }

    @Override
    public final void setPreviewOpenedProgress(float f) {
        o82 o82Var = this.f;
        if (o82Var != null) {
            o82Var.setAlpha(f);
            this.u0.setAlpha(f);
            t7 t7Var = this.t0;
            if (t7Var != null) {
                t7Var.setAlpha(f);
            }
            this.actionBar.getBackButton().setAlpha(f);
        }
    }

    @Override
    public final void setPreviewReplaceProgress(float f) {
        o82 o82Var = this.f;
        if (o82Var != null) {
            o82Var.setAlpha(f);
            this.f.setTranslationX((1.0f - f) * pm.M(40.0f));
        }
    }

    @Override
    public final void v() {
        this.R.E0(0);
    }

    @Override
    public final void K() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void k(int i, int i2, boolean z, int i3, boolean z2, int i4) {
    }
}
