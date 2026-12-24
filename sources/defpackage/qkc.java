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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_account_getNotifyExceptions;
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
public class qkc extends e implements f38, q22, rw6 {
    public static final HashSet v1 = new HashSet();
    public final boolean A0;
    public final boolean B0;
    public String C0;
    public boolean D0;
    public HashSet E0;
    public boolean F0;
    public boolean G0;
    public byte H;
    public t62 H0;
    public boolean I;
    public hkc I0;
    public ujc J;
    public FrameLayout J0;
    public boolean K;
    public cc1 K0;
    public boolean L;
    public fh2 L0;
    public boolean M;
    public fkc M0;
    public TLRPC.ChatFull N;
    public boolean N0;
    public boolean O;
    public zn9 O0;
    public ivc P;
    public gq3 P0;
    public boolean Q;
    public gq3 Q0;
    public dkc R;
    public boolean R0;
    public wjc S;
    public final rp S0;
    public pkc T;
    public x79 T0;
    public c8 U;
    public long U0;
    public c8 V;
    public v22 V0;
    public c8 W;
    public float W0;
    public c8 X;
    public boolean X0;
    public c8 Y;
    public jq3 Y0;
    public boolean Z;
    public final boolean Z0;
    public final long a;
    public float a0;
    public ImageView a1;
    public final ArrayList b;
    public TL_stories.TL_premium_boostsStatus b0;
    public float b1;
    public int c;
    public long c0;
    public ValueAnimator c1;
    public zjc d;
    public boolean d0;
    public boolean d1;
    public gsb e;
    public final HashSet e0;
    public y5d e1;
    public ec2 f;
    public boolean f0;
    public boolean f1;
    public NumberTextView g0;
    public nkc g1;
    public wy4 h;
    public t7 h0;
    public boolean h1;
    public t7 i0;
    public int i1;
    public t7 j0;
    public int j1;
    public t7 k0;
    public int k1;
    public t7 l0;
    public final qx3 l1;
    public t7 m0;
    public final lb5 m1;
    public uic n;
    public c8 n0;
    public final lb5 n1;
    public c8 o0;
    public final hb5 o1;
    public c8 p0;
    public final ko0 p1;
    public t7 q0;
    public p4d q1;
    public final ikc r;
    public RadialProgressView r0;
    public final ArrayList r1;
    public final qjc s;
    public p89 s0;
    public final RectF s1;
    public t7 t0;
    public final RectF t1;
    public t7 u0;
    public int u1;
    public mkc v0;
    public rkc w;
    public boolean w0;
    public ko3 x;
    public final boolean x0;
    public int y;
    public final boolean y0;
    public final boolean z0;

    public qkc(Bundle bundle) {
        super(bundle);
        this.b = new ArrayList();
        this.r = new ikc(this);
        this.y = 0;
        this.I = true;
        this.K = true;
        this.Z = true;
        this.a0 = 0.0f;
        this.e0 = new HashSet();
        this.F0 = false;
        this.S0 = new rp(new int[]{j38.z5});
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
        this.Z0 = !yz6.w("topics_end_reached_", j, getUserConfig().j(), false);
        hb5 hb5Var = new hb5();
        this.o1 = hb5Var;
        hb5Var.a(getThemedColor(l8c.X5));
        if (Build.VERSION.SDK_INT >= 31) {
            this.l1 = new qx3(false);
            this.m1 = new lb5(null);
            lb5 lb5Var = new lb5(null);
            this.n1 = lb5Var;
            ko0 ko0Var = new ko0(lb5Var, lb5Var, lb5Var);
            this.p1 = ko0Var;
            ko0Var.k = true;
            return;
        }
        this.l1 = null;
        this.m1 = null;
        this.n1 = null;
        this.p1 = new ko0(hb5Var, hb5Var, hb5Var);
    }

    public static e N0(pq7 pq7Var, et7 et7Var, Bundle bundle) {
        long j = bundle.getLong("chat_id");
        if (j != 0) {
            TLRPC.Dialog T0 = pq7Var.T0(-j);
            if (T0 != null && T0.view_forum_as_messages) {
                return new yx1(bundle);
            }
            TLRPC.ChatFull O0 = pq7Var.O0(j);
            if (O0 == null) {
                O0 = et7Var.H0(j, true, new CountDownLatch(1), false, false, 0);
            }
            if (O0 != null && O0.view_forum_as_messages) {
                return new yx1(bundle);
            }
        }
        return new qkc(bundle);
    }

    public static e O0(LaunchActivity launchActivity, Bundle bundle) {
        return N0(pq7.v1(launchActivity.S), et7.a0(launchActivity.S), bundle);
    }

    public static void U0(defpackage.yx1 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qkc.U0(yx1):void");
    }

    public static int y0(qkc qkcVar) {
        return qkcVar.currentAccount;
    }

    @Override
    public final lb5 F() {
        return this.n1;
    }

    public final void F0(boolean z) {
        float f;
        boolean z2;
        yo3 yo3Var;
        this.w0 = z;
        ValueAnimator valueAnimator = this.c1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.c1.cancel();
        }
        if (this.e1 == null) {
            y5d m = this.v0.m(8, false);
            this.e1 = m;
            if (this.Q0 != null) {
                n9c.h(l8c.X5, getResourceProvider(), m);
            }
            this.e.addView(this.e1, mgf.c(44.0f, -1));
        }
        float f2 = this.a0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.c1 = ValueAnimator.ofFloat(f2, f);
        cn.X3(this.v0, false, 1.0f, true, true);
        gq3 gq3Var = this.Q0;
        if (gq3Var != null && (yo3Var = gq3Var.K3) != null) {
            yo3Var.Q = !z;
        }
        if (!z && this.v0.getVisibility() == 0 && this.v0.getAlpha() == 1.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.d1 = z2;
        this.c1.addUpdateListener(new usb(this, (byte) 12));
        this.v0.setVisibility(0);
        if (!z) {
            this.u0.setVisibility(0);
        } else {
            cn.Z2(getParentActivity(), this.classGuid);
            c1(false);
        }
        this.c1.addListener(new bkc(this, z, (byte) 0));
        this.c1.setDuration(200L);
        this.c1.setInterpolator(m93.f);
        this.c1.start();
        j38.e().k(j38.A4, Boolean.TRUE);
    }

    public final void G0() {
        qx3 qx3Var;
        View view;
        a aVar;
        float f;
        int i;
        if (Build.VERSION.SDK_INT >= 31 && (qx3Var = this.l1) != null) {
            int M = cn.M(48.0f);
            int M2 = cn.M(48.0f) + ((int) this.Y0.c(cn.M(14.0f)));
            gq3 gq3Var = this.Q0;
            if (gq3Var != null) {
                view = gq3Var.fragmentView;
                aVar = gq3Var.getActionBar();
            } else {
                view = this.fragmentView;
                aVar = this.actionBar;
            }
            int measuredHeight = (view.getMeasuredHeight() - this.k1) - cn.M(8.0f);
            this.s1.set(0.0f, -M, view.getMeasuredWidth(), aVar.getMeasuredHeight() + M + M2);
            RectF rectF = this.t1;
            rectF.set(0.0f, measuredHeight - cn.M(56.0f), view.getMeasuredWidth(), measuredHeight);
            if (ol6.e(262144)) {
                f = 0.0f;
            } else {
                f = -cn.M(48.0f);
            }
            rectF.inset(0.0f, f);
            if (this.Q0 != null) {
                i = 2;
            } else {
                i = 1;
            }
            qx3Var.g(i, this.r1);
            qx3Var.e(this.q1, view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    @Override
    public final i6b H() {
        return this.d;
    }

    public final void H0() {
        ujc ujcVar;
        qjc qjcVar = this.s;
        long j = this.a;
        if (!qjcVar.f(j) && (ujcVar = this.J) != null) {
            int M0 = ujcVar.M0();
            if (this.b.isEmpty() || M0 >= this.r.b() - 5) {
                qjcVar.p(j);
            }
            J0();
        }
    }

    public final void I0(boolean z) {
        String str;
        pq7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat N0 = messagesController.N0(Long.valueOf(j));
        TLRPC.ChatFull O0 = getMessagesController().O0(j);
        fh2 fh2Var = this.L0;
        if (fh2Var != null && ((str = this.C0) != null || this.D0)) {
            d8d.l(N0, str, false, Boolean.valueOf(!fh2Var.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.C0 = null;
            this.D0 = false;
        } else if (this.C0 != null && z && O0 != null && O0.call == null && this.fragmentView != null && getParentActivity() != null) {
            ax2.v(null, 2131748549, d61.b0(this), 2131624098, 36);
            this.C0 = null;
        }
    }

    public final void J0() {
        boolean z;
        qjc qjcVar = this.s;
        mv6 mv6Var = qjcVar.a;
        LongSparseIntArray longSparseIntArray = qjcVar.c;
        long j = this.a;
        if (longSparseIntArray.get(j, 0) == 1 && (mv6Var.f(j) == null || ((ArrayList) mv6Var.f(j)).isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        this.N0 = z;
        if (this.H0 != null) {
            ArrayList arrayList = this.b;
            if (arrayList.size() == 0 || (arrayList.size() == 1 && ((jkc) arrayList.get(0)).c != null && ((jkc) arrayList.get(0)).c.id == 1)) {
                this.H0.e(this.N0, this.fragmentBeginToShow);
            }
        }
        dkc dkcVar = this.R;
        if (dkcVar != null) {
            dkcVar.R0(dkcVar.E1());
        }
        c1(true);
    }

    public final void K0() {
        int i;
        float f;
        float f2;
        gq3 gq3Var = this.Q0;
        float f3 = 0.0f;
        if (gq3Var != null) {
            int M = cn.M(14.0f);
            jq3 jq3Var = gq3Var.O1;
            if (jq3Var != null) {
                f = jq3Var.c(M);
            } else {
                f = 0.0f;
            }
            float f4 = f + 0.0f;
            jq3 jq3Var2 = this.Y0;
            if (jq3Var2 != null) {
                float M2 = cn.M(7.0f);
                jq3 jq3Var3 = this.Q0.O1;
                if (jq3Var3 != null) {
                    f2 = jq3Var3.getMetadata().c.a;
                } else {
                    f2 = 0.0f;
                }
                jq3Var2.setTranslationY(f4 - (f2 * M2));
                jq3 jq3Var4 = this.Y0;
                int M3 = cn.M(14.0f);
                int M4 = cn.M(7.0f);
                jq3 jq3Var5 = this.Q0.O1;
                if (jq3Var5 != null) {
                    f3 = jq3Var5.getMetadata().c.a;
                }
                f3 = jq3Var4.c(cn.Y1(f3, M3, M4)) + f4;
            } else {
                f3 = f4;
            }
        } else {
            jq3 jq3Var6 = this.Y0;
            if (jq3Var6 != null) {
                f3 = 0.0f + jq3Var6.c(cn.M(14.0f));
            }
        }
        int i2 = this.k1 + this.i1;
        if (this.Z) {
            i = cn.M(51.0f);
        } else {
            i = 0;
        }
        this.R.setPadding(0, (int) f3, 0, i2 + i);
    }

    public final void L0() {
        this.e0.clear();
        this.actionBar.C();
        cn.Z3(this.R);
        d1();
    }

    public final void M0(HashSet hashSet, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String J0 = xo6.J0(hashSet.size(), "DeleteTopics");
        ef efVar = alertDialog$Builder.a;
        efVar.V = J0;
        ArrayList arrayList = new ArrayList(hashSet);
        if (hashSet.size() == 1) {
            efVar.X = xo6.a0(null, null, 2131751421, this.s.g(this.a, ((Integer) arrayList.get(0)).intValue()).title);
        } else {
            efVar.X = xo6.M0(2131751420, null);
        }
        alertDialog$Builder.j(xo6.M0(2131751521, null), new ov(this, hashSet, arrayList, runnable, (byte) 27));
        alertDialog$Builder.g(xo6.M0(2131752532, null), new w5c((byte) 5));
        efVar.show();
        TextView textView = (TextView) efVar.d(-1);
        if (textView != null) {
            n9c.X(textView, l8c.k7, getResourceProvider());
        }
    }

    @Override
    public final boolean P() {
        return false;
    }

    public final void P0(boolean z, boolean z2) {
        boolean z3 = true;
        this.h.e(!z, (this.fragmentBeginToShow && z2) ? false : false);
    }

    public final void Q0(View view) {
        long j;
        if (getParentLayout() != null && !((ActionBarLayout) getParentLayout()).w() && (view instanceof nkc)) {
            TLRPC.TL_forumTopic tL_forumTopic = ((nkc) view).Q;
            pq7 messagesController = getMessagesController();
            long j2 = this.a;
            long j3 = -j2;
            boolean E2 = messagesController.E2(j3);
            if (tL_forumTopic == null) {
                j = 0;
            } else if (E2) {
                j = km3.n(tL_forumTopic.from_id);
            } else {
                j = tL_forumTopic.id;
            }
            if (this.x0) {
                rkc rkcVar = this.w;
                if (rkcVar != null) {
                    tkc tkcVar = rkcVar.a;
                    Bundle bundle = new Bundle();
                    wkc wkcVar = tkcVar.a;
                    bundle.putLong("dialog_id", wkcVar.c);
                    bundle.putLong("topic_id", tL_forumTopic.id);
                    bundle.putBoolean("exception", true);
                    rc9 rc9Var = new rc9(bundle, null);
                    rc9Var.s = new l9a(tkcVar, tL_forumTopic, (byte) 19);
                    wkcVar.presentFragment(rc9Var);
                }
                gq3 gq3Var = this.P0;
                if (gq3Var != null) {
                    gq3Var.r3(j3, j, true, this);
                }
            } else if (this.e0.size() > 0) {
                Z0(view);
            } else {
                if (this.inPreviewMode && cn.S1()) {
                    for (e eVar : getParentLayout().getFragmentStack()) {
                        if (eVar instanceof gq3) {
                            gq3 gq3Var2 = (gq3) eVar;
                            if (gq3Var2.R3()) {
                                dt7 dt7Var = gq3Var2.u2;
                                if (dt7Var.a == j3 && dt7Var.b == j) {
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
                px4.m(this, j2, tL_forumTopic, 0);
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
        if (!this.actionBar.D() && !cn.S1() && (view instanceof nkc)) {
            nkc nkcVar = (nkc) view;
            if (nkcVar.W(f)) {
                Y0(nkcVar);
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
        SharedPreferences.Editor edit = pq7.v1(this.currentAccount).c4.edit();
        edit.putLong("dialog_join_requested_time_" + (-this.a), System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean V = hh2.V(e());
        int i = l96.s1;
        l96.A0(parentActivity, this, d61.b0(this), V);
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
            ivc ivcVar = this.P;
            if (i == 0) {
                i2 = l8c.mf;
            } else {
                i2 = l8c.k7;
            }
            ivcVar.setTextColorKey(i2);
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
        if (yxa.o() == 0) {
            return;
        }
        zjc zjcVar = this.d;
        if (zjcVar != null) {
            if (z) {
                zjcVar.setLayerType(2, null);
                zjcVar.setClipChildren(false);
                zjcVar.setClipToPadding(false);
            } else {
                zjcVar.setLayerType(0, null);
                zjcVar.setClipChildren(true);
                zjcVar.setClipToPadding(true);
            }
        }
        this.d.requestLayout();
        this.actionBar.requestLayout();
    }

    public final void X0(float f) {
        if (yxa.o() != 0) {
            this.W0 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            dkc dkcVar = this.R;
            if (dkcVar != null) {
                float d = dg9.d(1.0f, this.W0, 0.05f, 1.0f);
                dkcVar.setPivotX(0.0f);
                dkcVar.setPivotY(0.0f);
                dkcVar.setScaleX(d);
                dkcVar.setScaleY(d);
                this.actionBar.setPivotX(0.0f);
                this.actionBar.setPivotY(0.0f);
                this.actionBar.setScaleX(d);
                this.actionBar.setScaleY(d);
            }
        }
    }

    public final void Y0(cm3 cm3Var) {
        boolean z;
        long j;
        try {
            cm3Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        ?? r3 = {new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232595, 1, getResourceProvider(), getParentActivity())};
        final TLRPC.TL_forumTopic tL_forumTopic = cm3Var.Q;
        yg2 yg2Var = new yg2(getParentActivity(), this.currentAccount, r3[0].getSwipeBack(), false, new yjc(this, tL_forumTopic), getResourceProvider());
        int b = r3[0].b(yg2Var.f);
        yg2Var.o = true;
        long j2 = this.a;
        long j3 = -j2;
        yg2Var.e(j3, tL_forumTopic.id, null);
        if (hh2.y(15, e())) {
            c8 c8Var = new c8(getParentActivity(), true, false);
            if (tL_forumTopic.pinned) {
                c8Var.k(xo6.M0(2131751375, null), 2131232428, null);
            } else {
                c8Var.k(xo6.M0(2131751376, null), 2131232308, null);
            }
            c8Var.setMinimumWidth(160);
            z = false;
            c8Var.setOnClickListener(new View.OnClickListener(this) {
                public final qkc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    qkc qkcVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            qkc qkcVar2 = this.b;
                            qkcVar2.G0 = true;
                            qkcVar2.R0 = true;
                            qkcVar2.s.u(qkcVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, qkcVar2);
                            qkcVar2.finishPreviewFragment();
                            return;
                        case 1:
                            qkcVar.R0 = true;
                            qkcVar.s.A(tL_forumTopic2.id, qkcVar.a, !tL_forumTopic2.closed);
                            qkcVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            qkcVar.M0(hashSet, new nx4(qkcVar, (byte) 5));
                            return;
                    }
                }
            });
            r3[0].addView(c8Var);
        } else {
            z = false;
        }
        c8 c8Var2 = new c8(getParentActivity(), z, z);
        if (getMessagesController().s2(j3, tL_forumTopic.id, null)) {
            c8Var2.k(xo6.M0(2131743295, null), 2131232271, null);
        } else {
            c8Var2.k(xo6.M0(2131747945, null), 2131232427, null);
        }
        c8Var2.setMinimumWidth(160);
        c8Var2.setOnClickListener(new eh(this, tL_forumTopic, (Serializable) r3, b, (byte) 7));
        boolean z2 = false;
        r3[0].addView(c8Var2);
        if (hh2.i(this.currentAccount, e(), tL_forumTopic)) {
            c8 c8Var3 = new c8(getParentActivity(), false, false);
            if (tL_forumTopic.closed) {
                c8Var3.k(xo6.M0(2131745642, null), 2131232421, null);
            } else {
                c8Var3.k(xo6.M0(2131751962, null), 2131232419, null);
            }
            c8Var3.setMinimumWidth(160);
            c8Var3.setOnClickListener(new View.OnClickListener(this) {
                public final qkc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    qkc qkcVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            qkc qkcVar2 = this.b;
                            qkcVar2.G0 = true;
                            qkcVar2.R0 = true;
                            qkcVar2.s.u(qkcVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, qkcVar2);
                            qkcVar2.finishPreviewFragment();
                            return;
                        case 1:
                            qkcVar.R0 = true;
                            qkcVar.s.A(tL_forumTopic2.id, qkcVar.a, !tL_forumTopic2.closed);
                            qkcVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            qkcVar.M0(hashSet, new nx4(qkcVar, (byte) 5));
                            return;
                    }
                }
            });
            z2 = false;
            r3[0].addView(c8Var3);
        }
        if (hh2.e(this.currentAccount, e(), tL_forumTopic)) {
            c8 c8Var4 = new c8(getParentActivity(), z2, true);
            c8Var4.k(xo6.J0(1, "DeleteTopics"), 2131232123, null);
            c8Var4.c(l8c.k7, l8c.j7);
            c8Var4.setMinimumWidth(160);
            c8Var4.setOnClickListener(new View.OnClickListener(this) {
                public final qkc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    qkc qkcVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            qkc qkcVar2 = this.b;
                            qkcVar2.G0 = true;
                            qkcVar2.R0 = true;
                            qkcVar2.s.u(qkcVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, qkcVar2);
                            qkcVar2.finishPreviewFragment();
                            return;
                        case 1:
                            qkcVar.R0 = true;
                            qkcVar.s.A(tL_forumTopic2.id, qkcVar.a, !tL_forumTopic2.closed);
                            qkcVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            qkcVar.M0(hashSet, new nx4(qkcVar, (byte) 5));
                            return;
                    }
                }
            });
            r3[0].addView(c8Var4);
        }
        boolean E2 = getMessagesController().E2(j3);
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
            this.parentLayout.getOverlayContainerView().addView(this.T0, mgf.c(-1.0f, -1));
        }
        yx1 yx1Var = new yx1(yz6.i(j2, "chat_id"));
        TLRPC.TL_forumTopic tL_forumTopic2 = cm3Var.Q;
        if (E2) {
            j = km3.n(tL_forumTopic2.from_id);
        } else {
            j = tL_forumTopic2.id;
        }
        px4.a(yx1Var, dt7.a(j3, j));
        presentFragmentAsPreviewWithMenu(yx1Var, r3[0]);
    }

    public final void Z0(android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qkc.Z0(android.view.View):void");
    }

    @Override
    public final long a() {
        return -this.a;
    }

    public final void a1(boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qkc.a1(boolean):void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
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
        radialProgressView.setProgressColor(getThemedColor(l8c.mf));
        this.h.updateColors();
        p89 p89Var = this.s0;
        int i = l8c.X5;
        p89Var.setBackgroundColor(getThemedColor(i));
        this.actionBar.setActionModeColor(getThemedColor(i));
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(getThemedColor(l8c.m8));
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
        pq7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat N0 = messagesController.N0(Long.valueOf(j));
        int i = 0;
        if (!hh2.r0(getMessagesController().N0(Long.valueOf(j))) && hh2.w(15, N0) && !this.w0 && !this.x0 && !this.N0) {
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
        hx5 hx5Var;
        hx5 hx5Var2;
        gq3 gq3Var = this.Q0;
        if (gq3Var != null && gq3Var.a0) {
            i = cn.M(72.0f);
        } else {
            i = 0;
        }
        this.i1 = i;
        gq3 gq3Var2 = this.Q0;
        if (gq3Var2 != null && gq3Var2.a0) {
            i2 = cn.M(64.0f);
        } else {
            i2 = 0;
        }
        this.j1 = i2;
        zjc zjcVar = new zjc(this, context);
        this.d = zjcVar;
        this.fragmentView = zjcVar;
        n9c.h(l8c.X5, getResourceProvider(), zjcVar);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setClipContent(true);
        a aVar = this.actionBar;
        if ((!cn.S1() || ((hx5Var2 = this.parentLayout) != null && ((ActionBarLayout) hx5Var2).b)) && !this.inPreviewMode) {
            z = true;
        } else {
            z = false;
        }
        aVar.setOccupyStatusBar(z);
        if (this.inPreviewMode) {
            this.actionBar.setBackgroundColor(0);
            this.actionBar.setInterceptTouches(false);
        }
        this.actionBar.setBackButtonDrawable(new ag0(false));
        this.actionBar.setActionBarMenuOnItemClick(new ckc(this, context));
        this.actionBar.setOnClickListener(new View.OnClickListener(this) {
            public final qkc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                t7 t7Var;
                byte b2 = r2;
                qkc qkcVar = this.b;
                switch (b2) {
                    case 0:
                        if (!qkcVar.w0) {
                            qkcVar.T0(false);
                            return;
                        }
                        return;
                    case 1:
                        qkcVar.presentFragment(wic.m0(qkcVar.a, 0L));
                        return;
                    case 2:
                        qkcVar.getMessagesController().i2(-qkcVar.a, null, qkcVar.e());
                        qkcVar.a1(false);
                        return;
                    case 3:
                        qkcVar.finishPreviewFragment();
                        return;
                    default:
                        gq3 gq3Var3 = qkcVar.Q0;
                        if (gq3Var3 != null && (t7Var = gq3Var3.n0) != null) {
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
                public final qkc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    t7 t7Var;
                    byte b2 = r2;
                    qkc qkcVar = this.b;
                    switch (b2) {
                        case 0:
                            if (!qkcVar.w0) {
                                qkcVar.T0(false);
                                return;
                            }
                            return;
                        case 1:
                            qkcVar.presentFragment(wic.m0(qkcVar.a, 0L));
                            return;
                        case 2:
                            qkcVar.getMessagesController().i2(-qkcVar.a, null, qkcVar.e());
                            qkcVar.a1(false);
                            return;
                        case 3:
                            qkcVar.finishPreviewFragment();
                            return;
                        default:
                            gq3 gq3Var3 = qkcVar.Q0;
                            if (gq3Var3 != null && (t7Var = gq3Var3.n0) != null) {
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
            a2.K(new j40(this, (byte) 24));
            this.t0.setSearchPaddingStart(56);
            this.t0.setSearchFieldHint(xo6.M0(2131745395, null));
            EditTextBoldCursor searchField = this.t0.getSearchField();
            n9c.X(searchField, l8c.A6, getResourceProvider());
            n9c.D(searchField, l8c.Bj, getResourceProvider());
            n9c.v(searchField, l8c.He, getResourceProvider());
        }
        boolean z5 = y.c;
        a aVar2 = y.b;
        if (z5) {
            i3 = aVar2.u0;
        } else {
            i3 = aVar2.t0;
        }
        t7 b2 = y.b(0, 2131231253, null, i3, null, cn.M(48.0f), null, null);
        this.u0 = b2;
        b2.setContentDescription(xo6.M0(2131754834, null));
        this.u0.e(1, 2131232128, xo6.M0(2131743450, null));
        this.V = this.u0.e(2, 2131232060, xo6.M0(2131754394, null));
        t7 t7Var = this.u0;
        this.X = t7Var.d(14, 0, new vj9(2131623944, cn.M(24.0f), cn.M(24.0f)), xo6.M0(2131753540, null), true, false, t7Var.q0);
        this.U = this.u0.e(3, 2131232420, xo6.M0(2131751625, null));
        this.Y = this.u0.e(15, 2131232348, xo6.M0(2131745789, null));
        this.W = this.u0.d(11, 2131232210, null, xo6.M0(2131748626, null), true, false, null);
        ec2 ec2Var = new ec2(context, this, false, this.resourceProvider);
        this.f = ec2Var;
        ec2Var.getAvatarImageView().setRoundRadius(cn.M(16.0f));
        ec2 ec2Var2 = this.f;
        if ((!cn.S1() || ((hx5Var = this.parentLayout) != null && ((ActionBarLayout) hx5Var).b)) && !this.inPreviewMode) {
            z2 = true;
        } else {
            z2 = false;
        }
        ec2Var2.setOccupyStatusBar(z2);
        ec2 ec2Var3 = this.f;
        long j = -this.a;
        if (j < 0) {
            f = 16.0f;
            z3 = true;
        } else {
            f = 16.0f;
            z3 = false;
        }
        ec2Var3.b = z3;
        ec2Var3.setClipChildren(false);
        this.actionBar.addView(this.f, 0, mgf.d(-2, -1.0f, 51, 56.0f, 0.0f, 86.0f, 0.0f));
        if (!this.x0) {
            this.f.getAvatarImageView().setOnClickListener(new h6(this, (byte) 17));
        }
        this.R = new dkc(this, context);
        c6d c6dVar = new c6d(this.d);
        ViewGroup viewGroup = this.d;
        ko0 ko0Var = this.p1;
        ko0Var.h = c6dVar;
        ko0Var.i = viewGroup;
        dkc dkcVar = this.R;
        gq3 gq3Var3 = this.Q0;
        if (gq3Var3 != null) {
            viewGroup = (ViewGroup) gq3Var3.getFragmentView();
        }
        dkc dkcVar2 = this.R;
        Objects.requireNonNull(dkcVar2);
        this.q1 = new p4d(dkcVar, viewGroup, new uo5(dkcVar2, (byte) 2));
        this.R.J0(new nx4(this, (byte) 6));
        SpannableString spannableString = new SpannableString("#");
        ox4 c = px4.c(getParentActivity(), 0.85f, -1, false);
        c.setBounds(0, cn.M(2.0f), cn.M(f), cn.M(18.0f));
        spannableString.setSpan(new ImageSpan(c, 2), 0, 1, 33);
        ko3 ko3Var = new ko3(this, cn.K2(xo6.M0(2131754714, null), spannableString, "#"), cn.K2(xo6.M0(2131754716, null), spannableString, "#"));
        this.x = ko3Var;
        ko3Var.b();
        if (this.I) {
            b = 2;
        } else {
            b = 0;
        }
        this.H = b;
        ko3 ko3Var2 = this.x;
        if (b != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        ko3Var2.X = z4;
        fkc fkcVar = new fkc(this);
        this.R.setHideIfEmpty(false);
        fkcVar.m = false;
        fkcVar.C = false;
        dkc dkcVar3 = this.R;
        this.M0 = fkcVar;
        dkcVar3.setItemAnimator(fkcVar);
        this.R.setOnScrollListener(new gkc(this, (byte) 0));
        dkc dkcVar4 = this.R;
        dkcVar4.a2 = true;
        dkcVar4.b2 = false;
        zn9 zn9Var = new zn9(dkcVar4, true);
        this.O0 = zn9Var;
        this.R.setItemsEnterAnimator(zn9Var);
        this.R.setOnItemClickListener(new ng9(this, (byte) 26));
        this.R.setOnItemLongClickListener(new sjc(this));
        this.R.setOnScrollListener(new gkc(this, (byte) 1));
        dkc dkcVar5 = this.R;
        ujc ujcVar = new ujc(this);
        this.J = ujcVar;
        dkcVar5.setLayoutManager(ujcVar);
        this.R.setAdapter(this.r);
        this.R.setClipToPadding(false);
        this.R.l(new vjc(this));
        pkc pkcVar = new pkc(this);
        this.T = pkcVar;
        wjc wjcVar = new wjc(this, pkcVar);
        this.S = wjcVar;
        wjcVar.h(this.R);
        this.d.addView(this.R, mgf.c(-1.0f, -1));
        ((ViewGroup.MarginLayoutParams) this.R.getLayoutParams()).topMargin = -cn.M(100.0f);
        wy4 wy4Var = new wy4(this.resourceProvider, getParentActivity(), false);
        this.h = wy4Var;
        this.d.addView(wy4Var, wy4.b());
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final qkc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                t7 t7Var2;
                byte b22 = r2;
                qkc qkcVar = this.b;
                switch (b22) {
                    case 0:
                        if (!qkcVar.w0) {
                            qkcVar.T0(false);
                            return;
                        }
                        return;
                    case 1:
                        qkcVar.presentFragment(wic.m0(qkcVar.a, 0L));
                        return;
                    case 2:
                        qkcVar.getMessagesController().i2(-qkcVar.a, null, qkcVar.e());
                        qkcVar.a1(false);
                        return;
                    case 3:
                        qkcVar.finishPreviewFragment();
                        return;
                    default:
                        gq3 gq3Var32 = qkcVar.Q0;
                        if (gq3Var32 != null && (t7Var2 = gq3Var32.n0) != null) {
                            t7Var2.performClick();
                            return;
                        }
                        return;
                }
            }
        });
        this.h.c.setImageResource(2131231275);
        this.h.c.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.h.c.setPadding(cn.M(12.0f), cn.M(12.0f), cn.M(12.0f), cn.M(12.0f));
        this.h.setContentDescription(xo6.M0(2131751625, null));
        pt4 pt4Var = new pt4(context, null);
        pt4Var.setViewType(24);
        pt4Var.setVisibility(8);
        pt4Var.x = true;
        uic uicVar = new uic(context, (byte) 1);
        TextView textView = new TextView(context);
        uicVar.d = textView;
        if (xo6.a0) {
            spannableStringBuilder = new SpannableStringBuilder("  ");
            spannableStringBuilder.setSpan(new pr2(2131230878, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) xo6.M0(2131743705, null));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(xo6.M0(2131743705, null));
            spannableStringBuilder.append((CharSequence) "  ");
            spannableStringBuilder.setSpan(new pr2(2131230876, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        }
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setLayerType(2, null);
        n9c.X(textView, l8c.s6, getResourceProvider());
        boolean z6 = xo6.a0;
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
        uicVar.addView(textView, mgf.d(-2, -2.0f, 81, f2, 0.0f, f3, 32.0f));
        this.n = uicVar;
        textView.setAlpha(0.0f);
        t62 t62Var = new t62(this, context, pt4Var);
        this.H0 = t62Var;
        try {
            t62Var.b.getImageReceiver().L(2);
        } catch (Exception unused) {
        }
        this.H0.e(this.N0, this.fragmentBeginToShow);
        this.H0.d.setText(xo6.M0(2131747704, null));
        g1();
        this.n.addView(pt4Var);
        this.n.addView(this.H0);
        this.d.addView(this.n);
        this.R.setEmptyView(this.n);
        this.s0 = new p89(context, (byte) 17);
        ivc ivcVar = new ivc(context);
        this.P = ivcVar;
        this.s0.addView(ivcVar);
        this.d.addView(this.s0, mgf.e(-1, 51, 80));
        this.P.setOnClickListener(new xjc(this));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.r0 = radialProgressView;
        radialProgressView.setSize(cn.M(22.0f));
        this.r0.setVisibility(4);
        this.s0.addView(this.r0, mgf.e(30, 30, 17));
        ImageView imageView = new ImageView(context);
        this.a1 = imageView;
        imageView.setImageResource(2131231997);
        this.a1.setContentDescription(xo6.M0(2131751964, null));
        ImageView imageView2 = this.a1;
        int i4 = l8c.Oe;
        imageView2.setBackground(d8c.c(null, d8c.b(getThemedColor(i4))));
        n9c.s(this.a1, i4, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        this.a1.setScaleType(ImageView.ScaleType.CENTER);
        this.s0.addView(this.a1, mgf.d(36, 36.0f, 53, 0.0f, 6.0f, 2.0f, 0.0f));
        this.a1.setOnClickListener(new View.OnClickListener(this) {
            public final qkc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                t7 t7Var2;
                byte b22 = r2;
                qkc qkcVar = this.b;
                switch (b22) {
                    case 0:
                        if (!qkcVar.w0) {
                            qkcVar.T0(false);
                            return;
                        }
                        return;
                    case 1:
                        qkcVar.presentFragment(wic.m0(qkcVar.a, 0L));
                        return;
                    case 2:
                        qkcVar.getMessagesController().i2(-qkcVar.a, null, qkcVar.e());
                        qkcVar.a1(false);
                        return;
                    case 3:
                        qkcVar.finishPreviewFragment();
                        return;
                    default:
                        gq3 gq3Var32 = qkcVar.Q0;
                        if (gq3Var32 != null && (t7Var2 = gq3Var32.n0) != null) {
                            t7Var2.performClick();
                            return;
                        }
                        return;
                }
            }
        });
        this.a1.setVisibility(8);
        a1(false);
        gsb gsbVar = new gsb((byte) 4, context, this);
        this.e = gsbVar;
        if (this.Q0 == null) {
            this.d.addView(gsbVar, mgf.e(-1, -1, 119));
        }
        mkc mkcVar = new mkc(this, context);
        this.v0 = mkcVar;
        mkcVar.setVisibility(8);
        this.e.addView(this.v0, mgf.d(-1, -1.0f, 119, 0.0f, 44.0f, 0.0f, 0.0f));
        mkc mkcVar2 = this.v0;
        int i5 = l8c.X5;
        n9c.h(i5, getResourceProvider(), mkcVar2);
        this.actionBar.setDrawBlurBackground(new sjc(this));
        getMessagesStorage().H0(this.a, true, null, true, false, 0);
        jq3 jq3Var = new jq3(context);
        this.Y0 = jq3Var;
        jq3Var.setPadding(cn.M(11.0f), cn.M(21.0f), cn.M(11.0f), cn.M(21.0f));
        io0 c2 = ko0Var.c(this.Y0, fie.o(this.resourceProvider), false);
        j19.s(c2, cn.M(24.0f), 7.0f);
        this.Y0.setBlurredBackground(c2);
        this.Y0.setOnAnimatedHeightChangedListener(new nx4(this, (byte) 1));
        this.d.addView(this.Y0, mgf.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
        TLRPC.Chat e = e();
        if (e != null) {
            v22 v22Var = new v22(this, e);
            this.V0 = v22Var;
            this.Y0.addView(v22Var.b(), mgf.o(-1, 40));
            this.Y0.i(3, this.V0.b());
            this.Y0.h(this.V0.b());
            v22 v22Var2 = this.V0;
            v22Var2.m = new sjc(this);
            TLRPC.ChatFull chatFull = this.N;
            v22Var2.j = chatFull;
            if (chatFull != null) {
                v22Var2.c(chatFull.requests_pending, chatFull.recent_requesters, false);
            }
        }
        if (!this.inPreviewMode) {
            FrameLayout frameLayout = new FrameLayout(context);
            this.J0 = frameLayout;
            this.Y0.addView(frameLayout);
            this.Y0.i(4, this.J0);
            this.Y0.h(this.J0);
            this.Y0.j(this.J0, true, false);
            cc1 cc1Var = new cc1(this, context, this);
            this.K0 = cc1Var;
            this.J0.addView(cc1Var);
            this.Y0.setCallFragmentContextView(this.K0);
        }
        FrameLayout.LayoutParams c3 = mgf.c(-2.0f, -1);
        if (this.inPreviewMode) {
            c3.topMargin = cn.m;
        }
        if (!isInPreviewMode()) {
            this.d.addView(this.actionBar, c3);
        }
        H0();
        x79 x79Var = new x79((byte) 15, context, this);
        this.T0 = x79Var;
        x79Var.setForeground(new ColorDrawable(or2.p(getThemedColor(i5), 100)));
        this.T0.setFocusable(false);
        this.T0.setImportantForAccessibility(2);
        this.T0.setOnClickListener(new View.OnClickListener(this) {
            public final qkc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                t7 t7Var2;
                byte b22 = r2;
                qkc qkcVar = this.b;
                switch (b22) {
                    case 0:
                        if (!qkcVar.w0) {
                            qkcVar.T0(false);
                            return;
                        }
                        return;
                    case 1:
                        qkcVar.presentFragment(wic.m0(qkcVar.a, 0L));
                        return;
                    case 2:
                        qkcVar.getMessagesController().i2(-qkcVar.a, null, qkcVar.e());
                        qkcVar.a1(false);
                        return;
                    case 3:
                        qkcVar.finishPreviewFragment();
                        return;
                    default:
                        gq3 gq3Var32 = qkcVar.Q0;
                        if (gq3Var32 != null && (t7Var2 = gq3Var32.n0) != null) {
                            t7Var2.performClick();
                            return;
                        }
                        return;
                }
            }
        });
        this.T0.setFitsSystemWindows(true);
        this.Z = true;
        if (this.inPreviewMode && cn.S1()) {
            Iterator it = getParentLayout().getFragmentStack().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e eVar = (e) it.next();
                if (eVar instanceof gq3) {
                    gq3 gq3Var4 = (gq3) eVar;
                    if (gq3Var4.R3()) {
                        dt7 dt7Var = gq3Var4.u2;
                        if (dt7Var.a == j) {
                            this.U0 = dt7Var.b;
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
        if (hh2.R(e())) {
            getMessagesController().H0().a(j, new fz9(this, (byte) 26));
        }
        View view = this.fragmentView;
        sjc sjcVar = new sjc(this);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(view, sjcVar);
        return this.fragmentView;
    }

    @Override
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void d1() {
        boolean z;
        if (hh2.y(15, e()) && !this.e0.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (this.f0 != z) {
            this.f0 = z;
            ikc ikcVar = this.r;
            ikcVar.m(0, ikcVar.b());
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        int i3 = j38.V;
        long j = this.a;
        if (i == i3) {
            TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) objArr[0];
            TLRPC.ChatParticipants chatParticipants = chatFull2.participants;
            if (chatParticipants != null && (chatFull = this.N) != null) {
                chatFull.participants = chatParticipants;
            }
            if (chatFull2.id == j) {
                a1(false);
                v22 v22Var = this.V0;
                if (v22Var != null) {
                    v22Var.j = chatFull2;
                    v22Var.c(chatFull2.requests_pending, chatFull2.recent_requesters, true);
                }
                I0(((Boolean) objArr[3]).booleanValue());
            }
        } else if (i == j38.E5) {
            a1(false);
        } else if (i == j38.v3) {
            if (j == (-((Long) objArr[2]).longValue())) {
                this.b0 = (TL_stories.TL_premium_boostsStatus) objArr[0];
            }
        } else if (i == j38.z5) {
            if (j == ((Long) objArr[0]).longValue()) {
                h1(false, true);
                if (objArr.length > 1 && ((Boolean) objArr[1]).booleanValue()) {
                    H0();
                }
                J0();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = pq7.A5;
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
        } else if (i == j38.r) {
            h1(false, false);
        } else if (i == j38.x2) {
            Long l = (Long) objArr[0];
            if (j == l.longValue()) {
                this.L0 = getMessagesController().h1(l.longValue(), false, null);
                cc1 cc1Var = this.K0;
                if (cc1Var != null) {
                    cc1Var.a(!this.fragmentBeginToShow);
                }
                I0(false);
            }
        } else if (i == j38.h0) {
            h1(false, false);
            a1(true);
        } else if (i != j38.A5 && i == j38.s) {
            removeSelfFromStack(true);
        }
        if (i == j38.j0 && getParentActivity() != null && this.inPreviewMode && cn.S1()) {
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
        return getMessagesController().N0(Long.valueOf(this.a));
    }

    public final void e1(float f) {
        this.a0 = f;
        f1();
        this.f1 = true;
        float f2 = 1.0f - f;
        this.f.getTitleTextView().setAlpha(f2);
        this.f.getSubtitleTextView().setAlpha(f2);
        y5d y5dVar = this.e1;
        if (y5dVar != null) {
            y5dVar.setTranslationY((-cn.M(16.0f)) * f2);
            this.e1.setAlpha(f);
        }
        this.v0.setTranslationY((-cn.M(16.0f)) * f2);
        this.v0.setAlpha(f);
        if (isInPreviewMode()) {
            this.e.invalidate();
        }
        this.d.invalidate();
        this.R.setAlpha(f2);
        if (this.d1) {
            float z = rl4.z(1.0f, this.a0, 0.02f, 0.98f);
            this.R.setScaleX(z);
            this.R.setScaleY(z);
        }
    }

    public final void f1() {
        int themedColor = getThemedColor(l8c.p8);
        a aVar = this.actionBar;
        int i = l8c.s8;
        aVar.L(or2.f(this.a0, themedColor, getThemedColor(i)), false);
        this.actionBar.L(or2.f(this.a0, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.K(or2.f(this.a0, getThemedColor(l8c.n8), getThemedColor(l8c.t8)), false);
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(or2.f(this.a0, getThemedColor(l8c.m8), getThemedColor(l8c.X5)));
        }
    }

    public final void g1() {
        t62 t62Var = this.H0;
        if (t62Var != null && t62Var.e != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
            pr2 pr2Var = new pr2(2131231253, 0);
            pr2Var.c(cn.M(16.0f));
            spannableStringBuilder.setSpan(pr2Var, 0, 1, 0);
            if (hh2.y(15, e())) {
                this.H0.e.setText(cn.K2(cn.W2(xo6.M0(2131747702, null)), spannableStringBuilder, "%s"));
                return;
            }
            String M0 = xo6.M0(2131750355, null);
            TLRPC.TL_forumTopic g = getMessagesController().m4.g(this.a, 1L);
            if (g != null) {
                M0 = g.title;
            }
            this.H0.e.setText(cn.W2(xo6.a0("NoTopicsDescriptionUser", null, 2131747701, M0)));
        }
    }

    @Override
    public final fh2 getGroupCall() {
        fh2 fh2Var = this.L0;
        if (fh2Var != null && (fh2Var.b instanceof TLRPC.TL_groupCall)) {
            return fh2Var;
        }
        return null;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        mkc mkcVar = this.v0;
        if (mkcVar != null && mkcVar.d0 != null) {
            int i = vh5.h;
        }
        return arrayList;
    }

    public final void h1(boolean z, boolean z2) {
        ujc ujcVar;
        fkc fkcVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (!z && this.R0) {
            z = true;
        }
        this.R0 = false;
        qjc qjcVar = this.s;
        long j = this.a;
        ArrayList m = qjcVar.m(j);
        if (m != null) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            fkc fkcVar2 = null;
            if (uwc.w(pq7.v1(this.currentAccount).a2(Long.valueOf(-j))) && this.y0) {
                arrayList.add(new jkc(3, null));
            }
            for (int i = 0; i < m.size(); i++) {
                HashSet hashSet = this.E0;
                if (hashSet == null || !hashSet.contains(Integer.valueOf(((TLRPC.TL_forumTopic) m.get(i)).id))) {
                    arrayList.add(new jkc(0, (TLRPC.TL_forumTopic) m.get(i)));
                }
            }
            if (!arrayList.isEmpty() && !qjcVar.f(j) && this.Z0) {
                arrayList.add(new jkc(1, null));
            }
            int size2 = arrayList.size();
            if (this.fragmentBeginToShow && z2 && size2 > size) {
                this.O0.b(size + 4);
                z = false;
            }
            this.y = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                jkc jkcVar = (jkc) arrayList.get(i2);
                if (jkcVar != null && (tL_forumTopic = jkcVar.c) != null && tL_forumTopic.hidden) {
                    this.y++;
                }
            }
            dkc dkcVar = this.R;
            if (dkcVar != null) {
                ep9 itemAnimator = dkcVar.getItemAnimator();
                if (z) {
                    fkcVar = this.M0;
                } else {
                    fkcVar = null;
                }
                if (itemAnimator != fkcVar) {
                    dkc dkcVar2 = this.R;
                    if (z) {
                        fkcVar2 = this.M0;
                    }
                    dkcVar2.setItemAnimator(fkcVar2);
                }
            }
            ikc ikcVar = this.r;
            if (ikcVar != null) {
                ikcVar.E(arrayList2, arrayList);
            }
            if ((this.G0 || size == 0) && (ujcVar = this.J) != null) {
                ujcVar.g1(0, 0);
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
            i = l8c.X5;
        } else {
            i = l8c.m8;
        }
        int themedColor = getThemedColor(i);
        if (this.actionBar.D()) {
            themedColor = getThemedColor(l8c.q8);
        }
        if (or2.h(themedColor) > 0.699999988079071d) {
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
    public final lb5 k() {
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
            aVar.s(true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        pq7 messagesController = getMessagesController();
        long j = this.a;
        messagesController.i3(0, j, true);
        long j2 = -j;
        this.h1 = getMessagesController().G4(j2);
        j38.f(this.currentAccount).b(this, j38.E5);
        j38.f(this.currentAccount).b(this, j38.v3);
        j38.f(this.currentAccount).b(this, j38.V);
        j38.f(this.currentAccount).b(this, j38.z5);
        j38.f(this.currentAccount).b(this, 2);
        j38.f(this.currentAccount).b(this, j38.r);
        j38.f(this.currentAccount).b(this, j38.x2);
        j38.f(this.currentAccount).b(this, j38.h0);
        j38.f(this.currentAccount).b(this, j38.A5);
        j38.f(this.currentAccount).b(this, j38.s);
        j38.f(this.currentAccount).b(this, j38.j0);
        h1(false, false);
        xja.r(this.currentAccount);
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(j));
        if (hh2.T(N0)) {
            getMessagesController().o5(N0, this.classGuid, false, null);
        }
        Long valueOf = Long.valueOf(j);
        HashSet hashSet = v1;
        if (!hashSet.contains(valueOf)) {
            hashSet.add(Long.valueOf(j));
            TLMethod_account_getNotifyExceptions tLMethod_account_getNotifyExceptions = new TLMethod_account_getNotifyExceptions();
            TLRPC.TL_inputNotifyPeer tL_inputNotifyPeer = new TLRPC.TL_inputNotifyPeer();
            tLMethod_account_getNotifyExceptions.peer = tL_inputNotifyPeer;
            tL_inputNotifyPeer.peer = getMessagesController().m1(j2);
            getConnectionsManager().sendRequest(tLMethod_account_getNotifyExceptions, null);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        this.S0.e();
        j38.f(this.currentAccount).n(this, j38.E5);
        j38.f(this.currentAccount).n(this, j38.v3);
        j38.f(this.currentAccount).n(this, j38.V);
        j38.f(this.currentAccount).n(this, j38.z5);
        j38.f(this.currentAccount).n(this, 2);
        j38.f(this.currentAccount).n(this, j38.r);
        j38.f(this.currentAccount).n(this, j38.x2);
        j38.f(this.currentAccount).n(this, j38.h0);
        j38.f(this.currentAccount).n(this, j38.A5);
        j38.f(this.currentAccount).n(this, j38.s);
        j38.f(this.currentAccount).n(this, j38.j0);
        pq7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat N0 = messagesController.N0(Long.valueOf(j));
        if (hh2.T(N0)) {
            getMessagesController().o5(N0, this.classGuid, true, null);
        }
        super.onFragmentDestroy();
        if (this.h1) {
            this.h1 = false;
            getMessagesController().q4(-j);
        }
        gq3 gq3Var = this.Q0;
        if (gq3Var != null && gq3Var.K3 != null) {
            gq3Var.getActionBar().setSearchAvatarImageView(null);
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
        qjc qjcVar = getMessagesController().m4;
        LongSparseIntArray longSparseIntArray = qjcVar.r;
        long j = this.a;
        longSparseIntArray.put(j, longSparseIntArray.get(j, 0) + 1);
        qjcVar.z(j, true);
        this.K = false;
        cn.Z3(this.R);
        this.K = true;
        setBulletinDelegate(new k00(this, (byte) 25));
        if (this.inPreviewMode && !getMessagesController().y2(-j)) {
            finishFragment();
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        if (yxa.o() != 0 && this.X0) {
            X0(f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        int b;
        super.onThemeColorsChanged();
        hb5 hb5Var = this.o1;
        if (hb5Var != null) {
            hb5Var.a(getThemedColor(l8c.X5));
        }
        if (this.a1 != null && (b = d8c.b(getThemedColor(l8c.Oe))) != this.u1) {
            this.u1 = b;
            l8c.G1(this.a1.getBackground(), b, true);
        }
        for (int i = 0; i < 2; i++) {
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(l8c.A8), true);
            this.actionBar.N(getThemedColor(l8c.y8), false, true);
            this.actionBar.N(getThemedColor(l8c.z8), true, true);
            this.actionBar.O(getThemedColor(l8c.C5), true);
        }
        x79 x79Var = this.T0;
        if (x79Var != null && (x79Var.getForeground() instanceof ColorDrawable)) {
            ((ColorDrawable) this.T0.getForeground()).setColor(or2.p(getThemedColor(l8c.X5), 100));
        }
        b1();
        try {
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setActionModeColor(getThemedColor(l8c.X5));
            }
            ko3 ko3Var = this.x;
            if (ko3Var != null) {
                ko3Var.h();
            }
            if (this.actionBar != null && this.f1) {
                f1();
            }
            NumberTextView numberTextView = this.g0;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(l8c.s8));
            }
            t7 t7Var = this.t0;
            if (t7Var != null && t7Var.getSearchField() != null) {
                this.t0.getSearchField().setCursorColor(getThemedColor(l8c.He));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        yo3 yo3Var;
        x79 x79Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (x79Var = this.T0) != null) {
            if (x79Var.getParent() != null) {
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
                gq3 gq3Var = this.P0;
                if (gq3Var != null) {
                    gq3Var.removeSelfFromStack();
                }
            } else if (this.M) {
                removeSelfFromStack();
                gq3 gq3Var2 = this.Q0;
                if (gq3Var2 != null && (yo3Var = gq3Var2.K3) != null && yo3Var.c()) {
                    this.Q0.K3.a();
                }
            }
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        x79 x79Var = this.T0;
        if (x79Var != null && x79Var.getVisibility() == 0) {
            x79 x79Var2 = this.T0;
            if (z) {
                x79Var2.setAlpha(1.0f - f);
            } else {
                x79Var2.setAlpha(f);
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
    public final ec2 r() {
        return this.f;
    }

    @Override
    public final void setPreviewOpenedProgress(float f) {
        ec2 ec2Var = this.f;
        if (ec2Var != null) {
            ec2Var.setAlpha(f);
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
        ec2 ec2Var = this.f;
        if (ec2Var != null) {
            ec2Var.setAlpha(f);
            this.f.setTranslationX((1.0f - f) * cn.M(40.0f));
        }
    }

    @Override
    public final void y() {
        this.R.E0(0);
    }

    @Override
    public final void K() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void l(int i, int i2, boolean z, int i3, boolean z2, int i4) {
    }
}
