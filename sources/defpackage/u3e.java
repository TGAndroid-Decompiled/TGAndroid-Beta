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
import org.telegram.tgnet.TLRPC;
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
public class u3e extends e implements a38, j22, kw6 {
    public static final HashSet v1 = new HashSet();
    public final boolean A0;
    public final boolean B0;
    public String C0;
    public boolean D0;
    public HashSet E0;
    public boolean F0;
    public boolean G0;
    public byte H;
    public m62 H0;
    public boolean I;
    public l3e I0;
    public y2e J;
    public FrameLayout J0;
    public boolean K;
    public wb1 K0;
    public boolean L;
    public wg2 L0;
    public boolean M;
    public j3e M0;
    public TLRPC.ChatFull N;
    public boolean N0;
    public boolean O;
    public tn9 O0;
    public mee P;
    public zp3 P0;
    public boolean Q;
    public zp3 Q0;
    public h3e R;
    public boolean R0;
    public a3e S;
    public final pp S0;
    public t3e T;
    public u79 T0;
    public c8 U;
    public long U0;
    public c8 V;
    public o22 V0;
    public c8 W;
    public float W0;
    public c8 X;
    public boolean X0;
    public c8 Y;
    public cq3 Y0;
    public boolean Z;
    public final boolean Z0;
    public final long a;
    public float a0;
    public ImageView a1;
    public final ArrayList b;
    public opc b0;
    public float b1;
    public int c;
    public long c0;
    public ValueAnimator c1;
    public d3e d;
    public boolean d0;
    public boolean d1;
    public asb e;
    public final HashSet e0;
    public epe e1;
    public wb2 f;
    public boolean f0;
    public boolean f1;
    public NumberTextView g0;
    public r3e g1;
    public qy4 h;
    public t7 h0;
    public boolean h1;
    public t7 i0;
    public int i1;
    public t7 j0;
    public int j1;
    public t7 k0;
    public int k1;
    public t7 l0;
    public final kx3 l1;
    public t7 m0;
    public final fb5 m1;
    public y1e n;
    public c8 n0;
    public final fb5 n1;
    public c8 o0;
    public final bb5 o1;
    public c8 p0;
    public final go0 p1;
    public t7 q0;
    public vne q1;
    public final m3e r;
    public RadialProgressView r0;
    public final ArrayList r1;
    public final u2e s;
    public k79 s0;
    public final RectF s1;
    public t7 t0;
    public final RectF t1;
    public t7 u0;
    public int u1;
    public q3e v0;
    public v3e w;
    public boolean w0;
    public do3 x;
    public final boolean x0;
    public int y;
    public final boolean y0;
    public final boolean z0;

    public u3e(Bundle bundle) {
        super(bundle);
        this.b = new ArrayList();
        this.r = new m3e(this);
        this.y = 0;
        this.I = true;
        this.K = true;
        this.Z = true;
        this.a0 = 0.0f;
        this.e0 = new HashSet();
        this.F0 = false;
        this.S0 = new pp(new int[]{e38.z5});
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
        this.Z0 = !qz6.x("topics_end_reached_", j, getUserConfig().j(), false);
        bb5 bb5Var = new bb5();
        this.o1 = bb5Var;
        bb5Var.a(getThemedColor(ord.X5));
        if (Build.VERSION.SDK_INT >= 31) {
            this.l1 = new kx3(false);
            this.m1 = new fb5(null);
            fb5 fb5Var = new fb5(null);
            this.n1 = fb5Var;
            go0 go0Var = new go0(fb5Var, fb5Var, fb5Var);
            this.p1 = go0Var;
            go0Var.k = true;
            return;
        }
        this.l1 = null;
        this.m1 = null;
        this.n1 = null;
        this.p1 = new go0(bb5Var, bb5Var, bb5Var);
    }

    public static e N0(kq7 kq7Var, at7 at7Var, Bundle bundle) {
        long j = bundle.getLong("chat_id");
        if (j != 0) {
            TLRPC.Dialog U0 = kq7Var.U0(-j);
            if (U0 != null && U0.view_forum_as_messages) {
                return new rx1(bundle);
            }
            TLRPC.ChatFull P0 = kq7Var.P0(j);
            if (P0 == null) {
                P0 = at7Var.I0(j, true, new CountDownLatch(1), false, false, 0);
            }
            if (P0 != null && P0.view_forum_as_messages) {
                return new rx1(bundle);
            }
        }
        return new u3e(bundle);
    }

    public static e O0(LaunchActivity launchActivity, Bundle bundle) {
        return N0(kq7.w1(launchActivity.S), at7.b0(launchActivity.S), bundle);
    }

    public static void U0(defpackage.rx1 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u3e.U0(rx1):void");
    }

    public static int y0(u3e u3eVar) {
        return u3eVar.currentAccount;
    }

    @Override
    public final fb5 E() {
        return this.n1;
    }

    public final void F0(boolean z) {
        float f;
        boolean z2;
        ro3 ro3Var;
        this.w0 = z;
        ValueAnimator valueAnimator = this.c1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.c1.cancel();
        }
        if (this.e1 == null) {
            epe k = this.v0.k(8, false);
            this.e1 = k;
            if (this.Q0 != null) {
                qsd.h(ord.X5, getResourceProvider(), k);
            }
            this.e.addView(this.e1, tzg.c(44.0f, -1));
        }
        float f2 = this.a0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.c1 = ValueAnimator.ofFloat(f2, f);
        an.Y3(this.v0, false, 1.0f, true, true);
        zp3 zp3Var = this.Q0;
        if (zp3Var != null && (ro3Var = zp3Var.K3) != null) {
            ro3Var.Q = !z;
        }
        if (!z && this.v0.getVisibility() == 0 && this.v0.getAlpha() == 1.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.d1 = z2;
        this.c1.addUpdateListener(new yrb(this, (byte) 13));
        this.v0.setVisibility(0);
        if (!z) {
            this.u0.setVisibility(0);
        } else {
            an.a3(getParentActivity(), this.classGuid);
            c1(false);
        }
        this.c1.addListener(new f3e(this, z, (byte) 0));
        this.c1.setDuration(200L);
        this.c1.setInterpolator(d93.f);
        this.c1.start();
        e38.e().k(e38.A4, Boolean.TRUE);
    }

    @Override
    public final b6b G() {
        return this.d;
    }

    public final void G0() {
        kx3 kx3Var;
        View view;
        a aVar;
        float f;
        int i;
        if (Build.VERSION.SDK_INT >= 31 && (kx3Var = this.l1) != null) {
            int M = an.M(48.0f);
            int M2 = an.M(48.0f) + ((int) this.Y0.c(an.M(14.0f)));
            zp3 zp3Var = this.Q0;
            if (zp3Var != null) {
                view = zp3Var.fragmentView;
                aVar = zp3Var.getActionBar();
            } else {
                view = this.fragmentView;
                aVar = this.actionBar;
            }
            int measuredHeight = (view.getMeasuredHeight() - this.k1) - an.M(8.0f);
            this.s1.set(0.0f, -M, view.getMeasuredWidth(), aVar.getMeasuredHeight() + M + M2);
            RectF rectF = this.t1;
            rectF.set(0.0f, measuredHeight - an.M(56.0f), view.getMeasuredWidth(), measuredHeight);
            if (il6.e(262144)) {
                f = 0.0f;
            } else {
                f = -an.M(48.0f);
            }
            rectF.inset(0.0f, f);
            if (this.Q0 != null) {
                i = 2;
            } else {
                i = 1;
            }
            kx3Var.g(i, this.r1);
            kx3Var.e(this.q1, view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    public final void H0() {
        y2e y2eVar;
        u2e u2eVar = this.s;
        long j = this.a;
        if (!u2eVar.f(j) && (y2eVar = this.J) != null) {
            int M0 = y2eVar.M0();
            if (this.b.isEmpty() || M0 >= this.r.b() - 5) {
                u2eVar.p(j);
            }
            J0();
        }
    }

    public final void I0(boolean z) {
        String str;
        kq7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
        TLRPC.ChatFull P0 = getMessagesController().P0(j);
        wg2 wg2Var = this.L0;
        if (wg2Var != null && ((str = this.C0) != null || this.D0)) {
            lre.l(O0, str, false, Boolean.valueOf(!wg2Var.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.C0 = null;
            this.D0 = false;
        } else if (this.C0 != null && z && P0 != null && P0.call == null && this.fragmentView != null && getParentActivity() != null) {
            sw2.v(null, 2131748552, x51.b0(this), 2131624098, 36);
            this.C0 = null;
        }
    }

    public final void J0() {
        boolean z;
        u2e u2eVar = this.s;
        fv6 fv6Var = u2eVar.a;
        LongSparseIntArray longSparseIntArray = u2eVar.c;
        long j = this.a;
        if (longSparseIntArray.get(j, 0) == 1 && (fv6Var.f(j) == null || ((ArrayList) fv6Var.f(j)).isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        this.N0 = z;
        if (this.H0 != null) {
            ArrayList arrayList = this.b;
            if (arrayList.size() == 0 || (arrayList.size() == 1 && ((n3e) arrayList.get(0)).c != null && ((n3e) arrayList.get(0)).c.id == 1)) {
                this.H0.e(this.N0, this.fragmentBeginToShow);
            }
        }
        h3e h3eVar = this.R;
        if (h3eVar != null) {
            h3eVar.R0(h3eVar.E1());
        }
        c1(true);
    }

    public final void K0() {
        int i;
        float f;
        float f2;
        zp3 zp3Var = this.Q0;
        float f3 = 0.0f;
        if (zp3Var != null) {
            int M = an.M(14.0f);
            cq3 cq3Var = zp3Var.O1;
            if (cq3Var != null) {
                f = cq3Var.c(M);
            } else {
                f = 0.0f;
            }
            float f4 = f + 0.0f;
            cq3 cq3Var2 = this.Y0;
            if (cq3Var2 != null) {
                float M2 = an.M(7.0f);
                cq3 cq3Var3 = this.Q0.O1;
                if (cq3Var3 != null) {
                    f2 = cq3Var3.getMetadata().c.a;
                } else {
                    f2 = 0.0f;
                }
                cq3Var2.setTranslationY(f4 - (f2 * M2));
                cq3 cq3Var4 = this.Y0;
                int M3 = an.M(14.0f);
                int M4 = an.M(7.0f);
                cq3 cq3Var5 = this.Q0.O1;
                if (cq3Var5 != null) {
                    f3 = cq3Var5.getMetadata().c.a;
                }
                f3 = cq3Var4.c(an.Y1(f3, M3, M4)) + f4;
            } else {
                f3 = f4;
            }
        } else {
            cq3 cq3Var6 = this.Y0;
            if (cq3Var6 != null) {
                f3 = 0.0f + cq3Var6.c(an.M(14.0f));
            }
        }
        int i2 = this.k1 + this.i1;
        if (this.Z) {
            i = an.M(51.0f);
        } else {
            i = 0;
        }
        this.R.setPadding(0, (int) f3, 0, i2 + i);
    }

    public final void L0() {
        this.e0.clear();
        this.actionBar.C();
        an.a4(this.R);
        d1();
    }

    public final void M0(HashSet hashSet, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String J0 = qo6.J0(hashSet.size(), "DeleteTopics");
        df dfVar = alertDialog$Builder.a;
        dfVar.V = J0;
        ArrayList arrayList = new ArrayList(hashSet);
        if (hashSet.size() == 1) {
            dfVar.X = qo6.a0(null, null, 2131751421, this.s.g(this.a, ((Integer) arrayList.get(0)).intValue()).title);
        } else {
            dfVar.X = qo6.M0(2131751420, null);
        }
        alertDialog$Builder.j(qo6.M0(2131751521, null), new mv(this, hashSet, arrayList, runnable, (byte) 27));
        alertDialog$Builder.g(qo6.M0(2131752532, null), new zwd((byte) 1));
        dfVar.show();
        TextView textView = (TextView) dfVar.d(-1);
        if (textView != null) {
            qsd.X(textView, ord.k7, getResourceProvider());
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
        if (getParentLayout() != null && !((ActionBarLayout) getParentLayout()).w() && (view instanceof r3e)) {
            TLRPC.TL_forumTopic tL_forumTopic = ((r3e) view).Q;
            kq7 messagesController = getMessagesController();
            long j2 = this.a;
            long j3 = -j2;
            boolean F2 = messagesController.F2(j3);
            if (tL_forumTopic == null) {
                j = 0;
            } else if (F2) {
                j = dm3.n(tL_forumTopic.from_id);
            } else {
                j = tL_forumTopic.id;
            }
            if (this.x0) {
                v3e v3eVar = this.w;
                if (v3eVar != null) {
                    x3e x3eVar = v3eVar.a;
                    Bundle bundle = new Bundle();
                    a4e a4eVar = x3eVar.a;
                    bundle.putLong("dialog_id", a4eVar.c);
                    bundle.putLong("topic_id", tL_forumTopic.id);
                    bundle.putBoolean("exception", true);
                    nc9 nc9Var = new nc9(bundle, null);
                    nc9Var.s = new m6a(x3eVar, tL_forumTopic, (byte) 20);
                    a4eVar.presentFragment(nc9Var);
                }
                zp3 zp3Var = this.P0;
                if (zp3Var != null) {
                    zp3Var.r3(j3, j, true, this);
                }
            } else if (this.e0.size() > 0) {
                Z0(view);
            } else {
                if (this.inPreviewMode && an.S1()) {
                    for (e eVar : getParentLayout().getFragmentStack()) {
                        if (eVar instanceof zp3) {
                            zp3 zp3Var2 = (zp3) eVar;
                            if (zp3Var2.R3()) {
                                zs7 zs7Var = zp3Var2.u2;
                                if (zs7Var.a == j3 && zs7Var.b == j) {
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
                jx4.m(this, j2, tL_forumTopic, 0);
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
        if (!this.actionBar.D() && !an.S1() && (view instanceof r3e)) {
            r3e r3eVar = (r3e) view;
            if (r3eVar.W(f)) {
                Y0(r3eVar);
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

    public final boolean S0(TLRPC.TL_error tL_error) {
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        SharedPreferences.Editor edit = kq7.w1(this.currentAccount).c4.edit();
        edit.putLong("dialog_join_requested_time_" + (-this.a), System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean V = yg2.V(e());
        int i = d96.s1;
        d96.A0(parentActivity, this, x51.b0(this), V);
        a1(true);
        return false;
    }

    public final void T0(boolean z) {
        int i;
        TLRPC.Chat e;
        TLRPC.ChatPhoto chatPhoto;
        if (z && (e = e()) != null && ((chatPhoto = e.photo) == null || (chatPhoto instanceof TLRPC.TL_chatPhotoEmpty))) {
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
            mee meeVar = this.P;
            if (i == 0) {
                i2 = ord.mf;
            } else {
                i2 = ord.k7;
            }
            meeVar.setTextColorKey(i2);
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
        if (pxa.o() == 0) {
            return;
        }
        d3e d3eVar = this.d;
        if (d3eVar != null) {
            if (z) {
                d3eVar.setLayerType(2, null);
                d3eVar.setClipChildren(false);
                d3eVar.setClipToPadding(false);
            } else {
                d3eVar.setLayerType(0, null);
                d3eVar.setClipChildren(true);
                d3eVar.setClipToPadding(true);
            }
        }
        this.d.requestLayout();
        this.actionBar.requestLayout();
    }

    public final void X0(float f) {
        if (pxa.o() != 0) {
            this.W0 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            h3e h3eVar = this.R;
            if (h3eVar != null) {
                float d = de9.d(1.0f, this.W0, 0.05f, 1.0f);
                h3eVar.setPivotX(0.0f);
                h3eVar.setPivotY(0.0f);
                h3eVar.setScaleX(d);
                h3eVar.setScaleY(d);
                this.actionBar.setPivotX(0.0f);
                this.actionBar.setPivotY(0.0f);
                this.actionBar.setScaleX(d);
                this.actionBar.setScaleY(d);
            }
        }
    }

    public final void Y0(vl3 vl3Var) {
        boolean z;
        long j;
        try {
            vl3Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        ?? r3 = {new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232595, 1, getResourceProvider(), getParentActivity())};
        final TLRPC.TL_forumTopic tL_forumTopic = vl3Var.Q;
        pg2 pg2Var = new pg2(getParentActivity(), this.currentAccount, r3[0].getSwipeBack(), false, new c3e(this, tL_forumTopic), getResourceProvider());
        int b = r3[0].b(pg2Var.f);
        pg2Var.o = true;
        long j2 = this.a;
        long j3 = -j2;
        pg2Var.e(j3, tL_forumTopic.id, null);
        if (yg2.y(15, e())) {
            c8 c8Var = new c8(getParentActivity(), true, false);
            if (tL_forumTopic.pinned) {
                c8Var.k(qo6.M0(2131751375, null), 2131232428, null);
            } else {
                c8Var.k(qo6.M0(2131751376, null), 2131232308, null);
            }
            c8Var.setMinimumWidth(160);
            z = false;
            c8Var.setOnClickListener(new View.OnClickListener(this) {
                public final u3e b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    u3e u3eVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            u3e u3eVar2 = this.b;
                            u3eVar2.G0 = true;
                            u3eVar2.R0 = true;
                            u3eVar2.s.u(u3eVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, u3eVar2);
                            u3eVar2.finishPreviewFragment();
                            return;
                        case 1:
                            u3eVar.R0 = true;
                            u3eVar.s.A(tL_forumTopic2.id, u3eVar.a, !tL_forumTopic2.closed);
                            u3eVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            u3eVar.M0(hashSet, new hx4(u3eVar, (byte) 5));
                            return;
                    }
                }
            });
            r3[0].addView(c8Var);
        } else {
            z = false;
        }
        c8 c8Var2 = new c8(getParentActivity(), z, z);
        if (getMessagesController().t2(j3, tL_forumTopic.id, null)) {
            c8Var2.k(qo6.M0(2131743298, null), 2131232271, null);
        } else {
            c8Var2.k(qo6.M0(2131747948, null), 2131232427, null);
        }
        c8Var2.setMinimumWidth(160);
        c8Var2.setOnClickListener(new dh(this, tL_forumTopic, (Serializable) r3, b, (byte) 7));
        boolean z2 = false;
        r3[0].addView(c8Var2);
        if (yg2.i(this.currentAccount, e(), tL_forumTopic)) {
            c8 c8Var3 = new c8(getParentActivity(), false, false);
            if (tL_forumTopic.closed) {
                c8Var3.k(qo6.M0(2131745645, null), 2131232421, null);
            } else {
                c8Var3.k(qo6.M0(2131751962, null), 2131232419, null);
            }
            c8Var3.setMinimumWidth(160);
            c8Var3.setOnClickListener(new View.OnClickListener(this) {
                public final u3e b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    u3e u3eVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            u3e u3eVar2 = this.b;
                            u3eVar2.G0 = true;
                            u3eVar2.R0 = true;
                            u3eVar2.s.u(u3eVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, u3eVar2);
                            u3eVar2.finishPreviewFragment();
                            return;
                        case 1:
                            u3eVar.R0 = true;
                            u3eVar.s.A(tL_forumTopic2.id, u3eVar.a, !tL_forumTopic2.closed);
                            u3eVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            u3eVar.M0(hashSet, new hx4(u3eVar, (byte) 5));
                            return;
                    }
                }
            });
            z2 = false;
            r3[0].addView(c8Var3);
        }
        if (yg2.e(this.currentAccount, e(), tL_forumTopic)) {
            c8 c8Var4 = new c8(getParentActivity(), z2, true);
            c8Var4.k(qo6.J0(1, "DeleteTopics"), 2131232123, null);
            c8Var4.c(ord.k7, ord.j7);
            c8Var4.setMinimumWidth(160);
            c8Var4.setOnClickListener(new View.OnClickListener(this) {
                public final u3e b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    u3e u3eVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            u3e u3eVar2 = this.b;
                            u3eVar2.G0 = true;
                            u3eVar2.R0 = true;
                            u3eVar2.s.u(u3eVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, u3eVar2);
                            u3eVar2.finishPreviewFragment();
                            return;
                        case 1:
                            u3eVar.R0 = true;
                            u3eVar.s.A(tL_forumTopic2.id, u3eVar.a, !tL_forumTopic2.closed);
                            u3eVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            u3eVar.M0(hashSet, new hx4(u3eVar, (byte) 5));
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
            this.parentLayout.getOverlayContainerView().addView(this.T0, tzg.c(-1.0f, -1));
        }
        rx1 rx1Var = new rx1(qz6.j(j2, "chat_id"));
        TLRPC.TL_forumTopic tL_forumTopic2 = vl3Var.Q;
        if (F2) {
            j = dm3.n(tL_forumTopic2.from_id);
        } else {
            j = tL_forumTopic2.id;
        }
        jx4.a(rx1Var, zs7.a(j3, j));
        presentFragmentAsPreviewWithMenu(rx1Var, r3[0]);
    }

    public final void Z0(android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u3e.Z0(android.view.View):void");
    }

    @Override
    public final long a() {
        return -this.a;
    }

    public final void a1(boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u3e.a1(boolean):void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
    }

    @Override
    public final boolean allowFinishFragmentInsteadOfRemoveFromStack() {
        return false;
    }

    public final void b1() {
        RadialProgressView radialProgressView = this.r0;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgressColor(getThemedColor(ord.mf));
        this.h.updateColors();
        k79 k79Var = this.s0;
        int i = ord.X5;
        k79Var.setBackgroundColor(getThemedColor(i));
        this.actionBar.setActionModeColor(getThemedColor(i));
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(getThemedColor(ord.m8));
        }
        this.v0.setBackgroundColor(getThemedColor(i));
    }

    @Override
    public final long c() {
        return 0L;
    }

    public final void c1(boolean z) {
        boolean z2;
        if (this.U == null) {
            return;
        }
        kq7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
        int i = 0;
        if (!yg2.r0(getMessagesController().O0(Long.valueOf(j))) && yg2.w(15, O0) && !this.w0 && !this.x0 && !this.N0) {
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
        yw5 yw5Var;
        yw5 yw5Var2;
        zp3 zp3Var = this.Q0;
        if (zp3Var != null && zp3Var.a0) {
            i = an.M(72.0f);
        } else {
            i = 0;
        }
        this.i1 = i;
        zp3 zp3Var2 = this.Q0;
        if (zp3Var2 != null && zp3Var2.a0) {
            i2 = an.M(64.0f);
        } else {
            i2 = 0;
        }
        this.j1 = i2;
        d3e d3eVar = new d3e(this, context);
        this.d = d3eVar;
        this.fragmentView = d3eVar;
        qsd.h(ord.X5, getResourceProvider(), d3eVar);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setClipContent(true);
        a aVar = this.actionBar;
        if ((!an.S1() || ((yw5Var2 = this.parentLayout) != null && ((ActionBarLayout) yw5Var2).b)) && !this.inPreviewMode) {
            z = true;
        } else {
            z = false;
        }
        aVar.setOccupyStatusBar(z);
        if (this.inPreviewMode) {
            this.actionBar.setBackgroundColor(0);
            this.actionBar.setInterceptTouches(false);
        }
        this.actionBar.setBackButtonDrawable(new yf0(false));
        this.actionBar.setActionBarMenuOnItemClick(new g3e(this, context));
        this.actionBar.setOnClickListener(new View.OnClickListener(this) {
            public final u3e b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                t7 t7Var;
                byte b2 = r2;
                u3e u3eVar = this.b;
                switch (b2) {
                    case 0:
                        if (!u3eVar.w0) {
                            u3eVar.T0(false);
                            return;
                        }
                        return;
                    case 1:
                        u3eVar.presentFragment(a2e.n0(u3eVar.a, 0L));
                        return;
                    case 2:
                        u3eVar.getMessagesController().j2(-u3eVar.a, null, u3eVar.e());
                        u3eVar.a1(false);
                        return;
                    case 3:
                        u3eVar.finishPreviewFragment();
                        return;
                    default:
                        zp3 zp3Var3 = u3eVar.Q0;
                        if (zp3Var3 != null && (t7Var = zp3Var3.n0) != null) {
                            t7Var.performClick();
                            return;
                        }
                        return;
                }
            }
        });
        s6 y = this.actionBar.y();
        if (this.Q0 != null) {
            t7 a = y.a(0, 2131232517);
            this.t0 = a;
            a.setOnClickListener(new View.OnClickListener(this) {
                public final u3e b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    t7 t7Var;
                    byte b2 = r2;
                    u3e u3eVar = this.b;
                    switch (b2) {
                        case 0:
                            if (!u3eVar.w0) {
                                u3eVar.T0(false);
                                return;
                            }
                            return;
                        case 1:
                            u3eVar.presentFragment(a2e.n0(u3eVar.a, 0L));
                            return;
                        case 2:
                            u3eVar.getMessagesController().j2(-u3eVar.a, null, u3eVar.e());
                            u3eVar.a1(false);
                            return;
                        case 3:
                            u3eVar.finishPreviewFragment();
                            return;
                        default:
                            zp3 zp3Var3 = u3eVar.Q0;
                            if (zp3Var3 != null && (t7Var = zp3Var3.n0) != null) {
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
            a2.N();
            a2.K(new h40(this, (byte) 24));
            this.t0.setSearchPaddingStart(56);
            this.t0.setSearchFieldHint(qo6.M0(2131745398, null));
            EditTextBoldCursor searchField = this.t0.getSearchField();
            qsd.X(searchField, ord.A6, getResourceProvider());
            qsd.D(searchField, ord.Bj, getResourceProvider());
            qsd.v(searchField, ord.He, getResourceProvider());
        }
        boolean z5 = y.c;
        a aVar2 = y.b;
        if (z5) {
            i3 = aVar2.u0;
        } else {
            i3 = aVar2.t0;
        }
        t7 b2 = y.b(0, 2131231253, null, i3, null, an.M(48.0f), null, null);
        this.u0 = b2;
        b2.setContentDescription(qo6.M0(2131754834, null));
        this.u0.e(1, 2131232128, qo6.M0(2131743453, null));
        this.V = this.u0.e(2, 2131232060, qo6.M0(2131754394, null));
        t7 t7Var = this.u0;
        this.X = t7Var.d(14, 0, new qj9(2131623944, an.M(24.0f), an.M(24.0f)), qo6.M0(2131753540, null), true, false, t7Var.q0);
        this.U = this.u0.e(3, 2131232420, qo6.M0(2131751625, null));
        this.Y = this.u0.e(15, 2131232348, qo6.M0(2131745792, null));
        this.W = this.u0.d(11, 2131232210, null, qo6.M0(2131748629, null), true, false, null);
        wb2 wb2Var = new wb2(context, this, false, this.resourceProvider);
        this.f = wb2Var;
        wb2Var.getAvatarImageView().setRoundRadius(an.M(16.0f));
        wb2 wb2Var2 = this.f;
        if ((!an.S1() || ((yw5Var = this.parentLayout) != null && ((ActionBarLayout) yw5Var).b)) && !this.inPreviewMode) {
            z2 = true;
        } else {
            z2 = false;
        }
        wb2Var2.setOccupyStatusBar(z2);
        wb2 wb2Var3 = this.f;
        long j = -this.a;
        if (j < 0) {
            f = 16.0f;
            z3 = true;
        } else {
            f = 16.0f;
            z3 = false;
        }
        wb2Var3.b = z3;
        wb2Var3.setClipChildren(false);
        this.actionBar.addView(this.f, 0, tzg.d(-2, -1.0f, 51, 56.0f, 0.0f, 86.0f, 0.0f));
        if (!this.x0) {
            this.f.getAvatarImageView().setOnClickListener(new h6(this, (byte) 17));
        }
        this.R = new h3e(this, context);
        ipe ipeVar = new ipe(this.d);
        ViewGroup viewGroup = this.d;
        go0 go0Var = this.p1;
        go0Var.h = ipeVar;
        go0Var.i = viewGroup;
        h3e h3eVar = this.R;
        zp3 zp3Var3 = this.Q0;
        if (zp3Var3 != null) {
            viewGroup = (ViewGroup) zp3Var3.getFragmentView();
        }
        h3e h3eVar2 = this.R;
        Objects.requireNonNull(h3eVar2);
        this.q1 = new vne(h3eVar, viewGroup, new lo5(h3eVar2, (byte) 2));
        this.R.J0(new hx4(this, (byte) 6));
        SpannableString spannableString = new SpannableString("#");
        ix4 c = jx4.c(getParentActivity(), 0.85f, -1, false);
        c.setBounds(0, an.M(2.0f), an.M(f), an.M(18.0f));
        spannableString.setSpan(new ImageSpan(c, 2), 0, 1, 33);
        do3 do3Var = new do3(this, an.L2(qo6.M0(2131754714, null), spannableString, "#"), an.L2(qo6.M0(2131754716, null), spannableString, "#"));
        this.x = do3Var;
        do3Var.b();
        if (this.I) {
            b = 2;
        } else {
            b = 0;
        }
        this.H = b;
        do3 do3Var2 = this.x;
        if (b != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        do3Var2.X = z4;
        j3e j3eVar = new j3e(this);
        this.R.setHideIfEmpty(false);
        j3eVar.m = false;
        j3eVar.C = false;
        h3e h3eVar3 = this.R;
        this.M0 = j3eVar;
        h3eVar3.setItemAnimator(j3eVar);
        this.R.setOnScrollListener(new k3e(this, (byte) 0));
        h3e h3eVar4 = this.R;
        h3eVar4.a2 = true;
        h3eVar4.b2 = false;
        tn9 tn9Var = new tn9(h3eVar4, true);
        this.O0 = tn9Var;
        this.R.setItemsEnterAnimator(tn9Var);
        this.R.setOnItemClickListener(new ig9(this, (byte) 26));
        this.R.setOnItemLongClickListener(new w2e(this));
        this.R.setOnScrollListener(new k3e(this, (byte) 1));
        h3e h3eVar5 = this.R;
        y2e y2eVar = new y2e(this);
        this.J = y2eVar;
        h3eVar5.setLayoutManager(y2eVar);
        this.R.setAdapter(this.r);
        this.R.setClipToPadding(false);
        this.R.l(new z2e(this));
        t3e t3eVar = new t3e(this);
        this.T = t3eVar;
        a3e a3eVar = new a3e(this, t3eVar);
        this.S = a3eVar;
        a3eVar.h(this.R);
        this.d.addView(this.R, tzg.c(-1.0f, -1));
        ((ViewGroup.MarginLayoutParams) this.R.getLayoutParams()).topMargin = -an.M(100.0f);
        qy4 qy4Var = new qy4(this.resourceProvider, getParentActivity(), false);
        this.h = qy4Var;
        this.d.addView(qy4Var, qy4.b());
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final u3e b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                t7 t7Var2;
                byte b22 = r2;
                u3e u3eVar = this.b;
                switch (b22) {
                    case 0:
                        if (!u3eVar.w0) {
                            u3eVar.T0(false);
                            return;
                        }
                        return;
                    case 1:
                        u3eVar.presentFragment(a2e.n0(u3eVar.a, 0L));
                        return;
                    case 2:
                        u3eVar.getMessagesController().j2(-u3eVar.a, null, u3eVar.e());
                        u3eVar.a1(false);
                        return;
                    case 3:
                        u3eVar.finishPreviewFragment();
                        return;
                    default:
                        zp3 zp3Var32 = u3eVar.Q0;
                        if (zp3Var32 != null && (t7Var2 = zp3Var32.n0) != null) {
                            t7Var2.performClick();
                            return;
                        }
                        return;
                }
            }
        });
        this.h.c.setImageResource(2131231275);
        this.h.c.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.h.c.setPadding(an.M(12.0f), an.M(12.0f), an.M(12.0f), an.M(12.0f));
        this.h.setContentDescription(qo6.M0(2131751625, null));
        it4 it4Var = new it4(context, null);
        it4Var.setViewType(24);
        it4Var.setVisibility(8);
        it4Var.x = true;
        y1e y1eVar = new y1e(context, (byte) 1);
        TextView textView = new TextView(context);
        y1eVar.d = textView;
        if (qo6.a0) {
            spannableStringBuilder = new SpannableStringBuilder("  ");
            spannableStringBuilder.setSpan(new hr2(2131230878, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) qo6.M0(2131743708, null));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(qo6.M0(2131743708, null));
            spannableStringBuilder.append((CharSequence) "  ");
            spannableStringBuilder.setSpan(new hr2(2131230876, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        }
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setLayerType(2, null);
        qsd.X(textView, ord.s6, getResourceProvider());
        boolean z6 = qo6.a0;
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
        y1eVar.addView(textView, tzg.d(-2, -2.0f, 81, f2, 0.0f, f3, 32.0f));
        this.n = y1eVar;
        textView.setAlpha(0.0f);
        m62 m62Var = new m62(this, context, it4Var);
        this.H0 = m62Var;
        try {
            m62Var.b.getImageReceiver().L(2);
        } catch (Exception unused) {
        }
        this.H0.e(this.N0, this.fragmentBeginToShow);
        this.H0.d.setText(qo6.M0(2131747707, null));
        g1();
        this.n.addView(it4Var);
        this.n.addView(this.H0);
        this.d.addView(this.n);
        this.R.setEmptyView(this.n);
        this.s0 = new k79(context, (byte) 18);
        mee meeVar = new mee(context);
        this.P = meeVar;
        this.s0.addView(meeVar);
        this.d.addView(this.s0, tzg.e(-1, 51, 80));
        this.P.setOnClickListener(new b3e(this));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.r0 = radialProgressView;
        radialProgressView.setSize(an.M(22.0f));
        this.r0.setVisibility(4);
        this.s0.addView(this.r0, tzg.e(30, 30, 17));
        ImageView imageView = new ImageView(context);
        this.a1 = imageView;
        imageView.setImageResource(2131231997);
        this.a1.setContentDescription(qo6.M0(2131751964, null));
        ImageView imageView2 = this.a1;
        int i4 = ord.Oe;
        imageView2.setBackground(grd.c(null, grd.b(getThemedColor(i4))));
        qsd.s(this.a1, i4, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        this.a1.setScaleType(ImageView.ScaleType.CENTER);
        this.s0.addView(this.a1, tzg.d(36, 36.0f, 53, 0.0f, 6.0f, 2.0f, 0.0f));
        this.a1.setOnClickListener(new View.OnClickListener(this) {
            public final u3e b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                t7 t7Var2;
                byte b22 = r2;
                u3e u3eVar = this.b;
                switch (b22) {
                    case 0:
                        if (!u3eVar.w0) {
                            u3eVar.T0(false);
                            return;
                        }
                        return;
                    case 1:
                        u3eVar.presentFragment(a2e.n0(u3eVar.a, 0L));
                        return;
                    case 2:
                        u3eVar.getMessagesController().j2(-u3eVar.a, null, u3eVar.e());
                        u3eVar.a1(false);
                        return;
                    case 3:
                        u3eVar.finishPreviewFragment();
                        return;
                    default:
                        zp3 zp3Var32 = u3eVar.Q0;
                        if (zp3Var32 != null && (t7Var2 = zp3Var32.n0) != null) {
                            t7Var2.performClick();
                            return;
                        }
                        return;
                }
            }
        });
        this.a1.setVisibility(8);
        a1(false);
        asb asbVar = new asb((byte) 4, context, this);
        this.e = asbVar;
        if (this.Q0 == null) {
            this.d.addView(asbVar, tzg.e(-1, -1, 119));
        }
        q3e q3eVar = new q3e(this, context);
        this.v0 = q3eVar;
        q3eVar.setVisibility(8);
        this.e.addView(this.v0, tzg.d(-1, -1.0f, 119, 0.0f, 44.0f, 0.0f, 0.0f));
        q3e q3eVar2 = this.v0;
        int i5 = ord.X5;
        qsd.h(i5, getResourceProvider(), q3eVar2);
        this.actionBar.setDrawBlurBackground(new w2e(this));
        getMessagesStorage().I0(this.a, true, null, true, false, 0);
        cq3 cq3Var = new cq3(context);
        this.Y0 = cq3Var;
        cq3Var.setPadding(an.M(11.0f), an.M(21.0f), an.M(11.0f), an.M(21.0f));
        eo0 c2 = go0Var.c(this.Y0, r1g.o(this.resourceProvider), false);
        g19.s(c2, an.M(24.0f), 7.0f);
        this.Y0.setBlurredBackground(c2);
        this.Y0.setOnAnimatedHeightChangedListener(new hx4(this, (byte) 1));
        this.d.addView(this.Y0, tzg.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
        TLRPC.Chat e = e();
        if (e != null) {
            o22 o22Var = new o22(this, e);
            this.V0 = o22Var;
            this.Y0.addView(o22Var.b(), tzg.o(-1, 40));
            this.Y0.i(3, this.V0.b());
            this.Y0.h(this.V0.b());
            o22 o22Var2 = this.V0;
            o22Var2.m = new w2e(this);
            TLRPC.ChatFull chatFull = this.N;
            o22Var2.j = chatFull;
            if (chatFull != null) {
                o22Var2.c(chatFull.requests_pending, chatFull.recent_requesters, false);
            }
        }
        if (!this.inPreviewMode) {
            FrameLayout frameLayout = new FrameLayout(context);
            this.J0 = frameLayout;
            this.Y0.addView(frameLayout);
            this.Y0.i(4, this.J0);
            this.Y0.h(this.J0);
            this.Y0.j(this.J0, true, false);
            wb1 wb1Var = new wb1(this, context, this);
            this.K0 = wb1Var;
            this.J0.addView(wb1Var);
            this.Y0.setCallFragmentContextView(this.K0);
        }
        FrameLayout.LayoutParams c3 = tzg.c(-2.0f, -1);
        if (this.inPreviewMode) {
            c3.topMargin = an.m;
        }
        if (!isInPreviewMode()) {
            this.d.addView(this.actionBar, c3);
        }
        H0();
        u79 u79Var = new u79((byte) 15, context, this);
        this.T0 = u79Var;
        u79Var.setForeground(new ColorDrawable(gr2.p(getThemedColor(i5), 100)));
        this.T0.setFocusable(false);
        this.T0.setImportantForAccessibility(2);
        this.T0.setOnClickListener(new View.OnClickListener(this) {
            public final u3e b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                t7 t7Var2;
                byte b22 = r2;
                u3e u3eVar = this.b;
                switch (b22) {
                    case 0:
                        if (!u3eVar.w0) {
                            u3eVar.T0(false);
                            return;
                        }
                        return;
                    case 1:
                        u3eVar.presentFragment(a2e.n0(u3eVar.a, 0L));
                        return;
                    case 2:
                        u3eVar.getMessagesController().j2(-u3eVar.a, null, u3eVar.e());
                        u3eVar.a1(false);
                        return;
                    case 3:
                        u3eVar.finishPreviewFragment();
                        return;
                    default:
                        zp3 zp3Var32 = u3eVar.Q0;
                        if (zp3Var32 != null && (t7Var2 = zp3Var32.n0) != null) {
                            t7Var2.performClick();
                            return;
                        }
                        return;
                }
            }
        });
        this.T0.setFitsSystemWindows(true);
        this.Z = true;
        if (this.inPreviewMode && an.S1()) {
            Iterator it = getParentLayout().getFragmentStack().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e eVar = (e) it.next();
                if (eVar instanceof zp3) {
                    zp3 zp3Var4 = (zp3) eVar;
                    if (zp3Var4.R3()) {
                        zs7 zs7Var = zp3Var4.u2;
                        if (zs7Var.a == j) {
                            this.U0 = zs7Var.b;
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
        if (yg2.R(e())) {
            getMessagesController().I0().a(j, new rx9(this, (byte) 26));
        }
        View view = this.fragmentView;
        w2e w2eVar = new w2e(this);
        WeakHashMap weakHashMap = sne.a;
        kne.i(view, w2eVar);
        return this.fragmentView;
    }

    @Override
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void d1() {
        boolean z;
        if (yg2.y(15, e()) && !this.e0.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (this.f0 != z) {
            this.f0 = z;
            m3e m3eVar = this.r;
            m3eVar.m(0, m3eVar.b());
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        int i3 = e38.V;
        long j = this.a;
        if (i == i3) {
            TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) objArr[0];
            TLRPC.ChatParticipants chatParticipants = chatFull2.participants;
            if (chatParticipants != null && (chatFull = this.N) != null) {
                chatFull.participants = chatParticipants;
            }
            if (chatFull2.id == j) {
                a1(false);
                o22 o22Var = this.V0;
                if (o22Var != null) {
                    o22Var.j = chatFull2;
                    o22Var.c(chatFull2.requests_pending, chatFull2.recent_requesters, true);
                }
                I0(((Boolean) objArr[3]).booleanValue());
            }
        } else if (i == e38.E5) {
            a1(false);
        } else if (i == e38.v3) {
            if (j == (-((Long) objArr[2]).longValue())) {
                this.b0 = (opc) objArr[0];
            }
        } else if (i == e38.z5) {
            if (j == ((Long) objArr[0]).longValue()) {
                h1(false, true);
                if (objArr.length > 1 && ((Boolean) objArr[1]).booleanValue()) {
                    H0();
                }
                J0();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = kq7.A5;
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
        } else if (i == e38.r) {
            h1(false, false);
        } else if (i == e38.x2) {
            Long l = (Long) objArr[0];
            if (j == l.longValue()) {
                this.L0 = getMessagesController().i1(l.longValue(), false, null);
                wb1 wb1Var = this.K0;
                if (wb1Var != null) {
                    wb1Var.a(!this.fragmentBeginToShow);
                }
                I0(false);
            }
        } else if (i == e38.h0) {
            h1(false, false);
            a1(true);
        } else if (i != e38.A5 && i == e38.s) {
            removeSelfFromStack(true);
        }
        if (i == e38.j0 && getParentActivity() != null && this.inPreviewMode && an.S1()) {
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

    @Override
    public final TLRPC.Chat e() {
        return getMessagesController().O0(Long.valueOf(this.a));
    }

    public final void e1(float f) {
        this.a0 = f;
        f1();
        this.f1 = true;
        float f2 = 1.0f - f;
        this.f.getTitleTextView().setAlpha(f2);
        this.f.getSubtitleTextView().setAlpha(f2);
        epe epeVar = this.e1;
        if (epeVar != null) {
            epeVar.setTranslationY((-an.M(16.0f)) * f2);
            this.e1.setAlpha(f);
        }
        this.v0.setTranslationY((-an.M(16.0f)) * f2);
        this.v0.setAlpha(f);
        if (isInPreviewMode()) {
            this.e.invalidate();
        }
        this.d.invalidate();
        this.R.setAlpha(f2);
        if (this.d1) {
            float z = kl4.z(1.0f, this.a0, 0.02f, 0.98f);
            this.R.setScaleX(z);
            this.R.setScaleY(z);
        }
    }

    public final void f1() {
        int themedColor = getThemedColor(ord.p8);
        a aVar = this.actionBar;
        int i = ord.s8;
        aVar.L(gr2.f(this.a0, themedColor, getThemedColor(i)), false);
        this.actionBar.L(gr2.f(this.a0, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.K(gr2.f(this.a0, getThemedColor(ord.n8), getThemedColor(ord.t8)), false);
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(gr2.f(this.a0, getThemedColor(ord.m8), getThemedColor(ord.X5)));
        }
    }

    public final void g1() {
        m62 m62Var = this.H0;
        if (m62Var != null && m62Var.e != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
            hr2 hr2Var = new hr2(2131231253, 0);
            hr2Var.c(an.M(16.0f));
            spannableStringBuilder.setSpan(hr2Var, 0, 1, 0);
            if (yg2.y(15, e())) {
                this.H0.e.setText(an.L2(an.X2(qo6.M0(2131747705, null)), spannableStringBuilder, "%s"));
                return;
            }
            String M0 = qo6.M0(2131750354, null);
            TLRPC.TL_forumTopic g = getMessagesController().m4.g(this.a, 1L);
            if (g != null) {
                M0 = g.title;
            }
            this.H0.e.setText(an.X2(qo6.a0("NoTopicsDescriptionUser", null, 2131747704, M0)));
        }
    }

    @Override
    public final wg2 getGroupCall() {
        wg2 wg2Var = this.L0;
        if (wg2Var != null && (wg2Var.b instanceof TLRPC.TL_groupCall)) {
            return wg2Var;
        }
        return null;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        q3e q3eVar = this.v0;
        if (q3eVar != null && q3eVar.d0 != null) {
            int i = mh5.h;
        }
        return arrayList;
    }

    public final void h1(boolean z, boolean z2) {
        y2e y2eVar;
        j3e j3eVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (!z && this.R0) {
            z = true;
        }
        this.R0 = false;
        u2e u2eVar = this.s;
        long j = this.a;
        ArrayList m = u2eVar.m(j);
        if (m != null) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            j3e j3eVar2 = null;
            if (zfe.w(kq7.w1(this.currentAccount).b2(Long.valueOf(-j))) && this.y0) {
                arrayList.add(new n3e(3, null));
            }
            for (int i = 0; i < m.size(); i++) {
                HashSet hashSet = this.E0;
                if (hashSet == null || !hashSet.contains(Integer.valueOf(((TLRPC.TL_forumTopic) m.get(i)).id))) {
                    arrayList.add(new n3e(0, (TLRPC.TL_forumTopic) m.get(i)));
                }
            }
            if (!arrayList.isEmpty() && !u2eVar.f(j) && this.Z0) {
                arrayList.add(new n3e(1, null));
            }
            int size2 = arrayList.size();
            if (this.fragmentBeginToShow && z2 && size2 > size) {
                this.O0.b(size + 4);
                z = false;
            }
            this.y = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                n3e n3eVar = (n3e) arrayList.get(i2);
                if (n3eVar != null && (tL_forumTopic = n3eVar.c) != null && tL_forumTopic.hidden) {
                    this.y++;
                }
            }
            h3e h3eVar = this.R;
            if (h3eVar != null) {
                yo9 itemAnimator = h3eVar.getItemAnimator();
                if (z) {
                    j3eVar = this.M0;
                } else {
                    j3eVar = null;
                }
                if (itemAnimator != j3eVar) {
                    h3e h3eVar2 = this.R;
                    if (z) {
                        j3eVar2 = this.M0;
                    }
                    h3eVar2.setItemAnimator(j3eVar2);
                }
            }
            m3e m3eVar = this.r;
            if (m3eVar != null) {
                m3eVar.E(arrayList2, arrayList);
            }
            if ((this.G0 || size == 0) && (y2eVar = this.J) != null) {
                y2eVar.g1(0, 0);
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
            i = ord.X5;
        } else {
            i = ord.m8;
        }
        int themedColor = getThemedColor(i);
        if (this.actionBar.D()) {
            themedColor = getThemedColor(ord.q8);
        }
        if (gr2.h(themedColor) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final TLRPC.User j() {
        return null;
    }

    @Override
    public final fb5 k() {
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
                this.actionBar.G(this.t0.T(false));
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
        kq7 messagesController = getMessagesController();
        long j = this.a;
        messagesController.j3(0, j, true);
        long j2 = -j;
        this.h1 = getMessagesController().I4(j2);
        e38.f(this.currentAccount).b(this, e38.E5);
        e38.f(this.currentAccount).b(this, e38.v3);
        e38.f(this.currentAccount).b(this, e38.V);
        e38.f(this.currentAccount).b(this, e38.z5);
        e38.f(this.currentAccount).b(this, 2);
        e38.f(this.currentAccount).b(this, e38.r);
        e38.f(this.currentAccount).b(this, e38.x2);
        e38.f(this.currentAccount).b(this, e38.h0);
        e38.f(this.currentAccount).b(this, e38.A5);
        e38.f(this.currentAccount).b(this, e38.s);
        e38.f(this.currentAccount).b(this, e38.j0);
        h1(false, false);
        pja.r(this.currentAccount);
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(j));
        if (yg2.T(O0)) {
            getMessagesController().q5(O0, this.classGuid, false, null);
        }
        Long valueOf = Long.valueOf(j);
        HashSet hashSet = v1;
        if (!hashSet.contains(valueOf)) {
            hashSet.add(Long.valueOf(j));
            ?? tLMethod = new TLMethod();
            TLRPC.TL_inputNotifyPeer tL_inputNotifyPeer = new TLRPC.TL_inputNotifyPeer();
            tLMethod.peer = tL_inputNotifyPeer;
            tL_inputNotifyPeer.peer = getMessagesController().n1(j2);
            getConnectionsManager().sendRequest(tLMethod, null);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        this.S0.e();
        e38.f(this.currentAccount).n(this, e38.E5);
        e38.f(this.currentAccount).n(this, e38.v3);
        e38.f(this.currentAccount).n(this, e38.V);
        e38.f(this.currentAccount).n(this, e38.z5);
        e38.f(this.currentAccount).n(this, 2);
        e38.f(this.currentAccount).n(this, e38.r);
        e38.f(this.currentAccount).n(this, e38.x2);
        e38.f(this.currentAccount).n(this, e38.h0);
        e38.f(this.currentAccount).n(this, e38.A5);
        e38.f(this.currentAccount).n(this, e38.s);
        e38.f(this.currentAccount).n(this, e38.j0);
        kq7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
        if (yg2.T(O0)) {
            getMessagesController().q5(O0, this.classGuid, true, null);
        }
        super.onFragmentDestroy();
        if (this.h1) {
            this.h1 = false;
            getMessagesController().s4(-j);
        }
        zp3 zp3Var = this.Q0;
        if (zp3Var != null && zp3Var.K3 != null) {
            zp3Var.getActionBar().setSearchAvatarImageView(null);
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
        u2e u2eVar = getMessagesController().m4;
        LongSparseIntArray longSparseIntArray = u2eVar.r;
        long j = this.a;
        longSparseIntArray.put(j, longSparseIntArray.get(j, 0) + 1);
        u2eVar.z(j, true);
        this.K = false;
        an.a4(this.R);
        this.K = true;
        setBulletinDelegate(new i00(this, (byte) 25));
        if (this.inPreviewMode && !getMessagesController().z2(-j)) {
            finishFragment();
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        if (pxa.o() != 0 && this.X0) {
            X0(f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        int b;
        super.onThemeColorsChanged();
        bb5 bb5Var = this.o1;
        if (bb5Var != null) {
            bb5Var.a(getThemedColor(ord.X5));
        }
        if (this.a1 != null && (b = grd.b(getThemedColor(ord.Oe))) != this.u1) {
            this.u1 = b;
            ord.G1(this.a1.getBackground(), b, true);
        }
        for (int i = 0; i < 2; i++) {
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(ord.A8), true);
            this.actionBar.N(getThemedColor(ord.y8), false, true);
            this.actionBar.N(getThemedColor(ord.z8), true, true);
            this.actionBar.O(getThemedColor(ord.C5), true);
        }
        u79 u79Var = this.T0;
        if (u79Var != null && (u79Var.getForeground() instanceof ColorDrawable)) {
            ((ColorDrawable) this.T0.getForeground()).setColor(gr2.p(getThemedColor(ord.X5), 100));
        }
        b1();
        try {
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setActionModeColor(getThemedColor(ord.X5));
            }
            do3 do3Var = this.x;
            if (do3Var != null) {
                do3Var.h();
            }
            if (this.actionBar != null && this.f1) {
                f1();
            }
            NumberTextView numberTextView = this.g0;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(ord.s8));
            }
            t7 t7Var = this.t0;
            if (t7Var != null && t7Var.getSearchField() != null) {
                this.t0.getSearchField().setCursorColor(getThemedColor(ord.He));
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        ro3 ro3Var;
        u79 u79Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (u79Var = this.T0) != null) {
            if (u79Var.getParent() != null) {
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
                zp3 zp3Var = this.P0;
                if (zp3Var != null) {
                    zp3Var.removeSelfFromStack();
                }
            } else if (this.M) {
                removeSelfFromStack();
                zp3 zp3Var2 = this.Q0;
                if (zp3Var2 != null && (ro3Var = zp3Var2.K3) != null && ro3Var.c()) {
                    this.Q0.K3.a();
                }
            }
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        u79 u79Var = this.T0;
        if (u79Var != null && u79Var.getVisibility() == 0) {
            u79 u79Var2 = this.T0;
            if (z) {
                u79Var2.setAlpha(1.0f - f);
            } else {
                u79Var2.setAlpha(f);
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
    public final wb2 r() {
        return this.f;
    }

    @Override
    public final void setPreviewOpenedProgress(float f) {
        wb2 wb2Var = this.f;
        if (wb2Var != null) {
            wb2Var.setAlpha(f);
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
        wb2 wb2Var = this.f;
        if (wb2Var != null) {
            wb2Var.setAlpha(f);
            this.f.setTranslationX((1.0f - f) * an.M(40.0f));
        }
    }

    @Override
    public final void x() {
        this.R.E0(0);
    }

    @Override
    public final void J() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void l(int i, int i2, boolean z, int i3, boolean z2, int i4) {
    }
}
