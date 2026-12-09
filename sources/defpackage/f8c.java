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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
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
public class f8c extends e implements zu7, u02, bp6 {
    public static final HashSet s1 = new HashSet();
    public boolean A0;
    public HashSet B0;
    public boolean C0;
    public boolean D0;
    public byte E;
    public y42 E0;
    public boolean F;
    public w7c F0;
    public j7c G;
    public FrameLayout G0;
    public boolean H;
    public ja1 H0;
    public boolean I;
    public ue2 I0;
    public boolean J;
    public u7c J0;
    public TLRPC.ChatFull K;
    public boolean K0;
    public boolean L;
    public le9 L0;
    public oic M;
    public bm3 M0;
    public boolean N;
    public bm3 N0;
    public s7c O;
    public boolean O0;
    public l7c P;
    public final po P0;
    public e8c Q;
    public uy8 Q0;
    public c8 R;
    public long R0;
    public c8 S;
    public z02 S0;
    public c8 T;
    public float T0;
    public c8 U;
    public boolean U0;
    public c8 V;
    public em3 V0;
    public boolean W;
    public final boolean W0;
    public float X;
    public ImageView X0;
    public TL_stories.TL_premium_boostsStatus Y;
    public float Y0;
    public long Z;
    public ValueAnimator Z0;
    public final long a;
    public boolean a0;
    public boolean a1;
    public final ArrayList b;
    public final HashSet b0;
    public lrc b1;
    public int c;
    public boolean c0;
    public boolean c1;
    public o7c d;
    public NumberTextView d0;
    public c8c d1;
    public rcb e;
    public t7 e0;
    public boolean e1;
    public ca2 f;
    public t7 f0;
    public int f1;
    public t7 g0;
    public int g1;
    public it4 h;
    public t7 h0;
    public int h1;
    public t7 i0;
    public final et3 i1;
    public t7 j0;
    public final v45 j1;
    public c8 k0;
    public final v45 k1;
    public c8 l0;
    public final s45 l1;
    public c8 m0;
    public final sm0 m1;
    public j6c n;
    public t7 n0;
    public dqc n1;
    public RadialProgressView o0;
    public final ArrayList o1;
    public mz8 p0;
    public final RectF p1;
    public t7 q0;
    public final RectF q1;
    public final x7c r;
    public t7 r0;
    public int r1;
    public final f7c s;
    public b8c s0;
    public boolean t0;
    public final boolean u0;
    public final boolean v0;
    public g8c w;
    public final boolean w0;
    public fk3 x;
    public final boolean x0;
    public int y;
    public final boolean y0;
    public String z0;

    public f8c(Bundle bundle) {
        super(bundle);
        this.b = new ArrayList();
        this.r = new x7c(this);
        this.y = 0;
        this.F = true;
        this.H = true;
        this.W = true;
        this.X = 0.0f;
        this.b0 = new HashSet();
        this.C0 = false;
        this.P0 = new po(new int[]{dv7.v5});
        this.T0 = 1.0f;
        ArrayList arrayList = new ArrayList();
        this.o1 = arrayList;
        RectF rectF = new RectF();
        this.p1 = rectF;
        RectF rectF2 = new RectF();
        this.q1 = rectF2;
        arrayList.add(rectF);
        arrayList.add(rectF2);
        long j = this.arguments.getLong("chat_id", 0L);
        this.a = j;
        this.u0 = this.arguments.getBoolean("for_select", false);
        this.v0 = this.arguments.getBoolean("forward_to", false);
        this.y0 = this.arguments.getBoolean("bot_share_to", false);
        this.w0 = this.arguments.getBoolean("quote", false);
        this.x0 = this.arguments.getBoolean("reply_to", false);
        this.z0 = this.arguments.getString("voicechat", null);
        this.A0 = this.arguments.getBoolean("videochat", false);
        this.s = getMessagesController().j4;
        this.W0 = !j07.v("topics_end_reached_", j, getUserConfig().j(), false);
        s45 s45Var = new s45();
        this.l1 = s45Var;
        s45Var.a(getThemedColor(nwb.d6));
        if (Build.VERSION.SDK_INT >= 31) {
            this.i1 = new et3(false);
            this.j1 = new v45(null);
            v45 v45Var = new v45(null);
            this.k1 = v45Var;
            sm0 sm0Var = new sm0(v45Var, v45Var, v45Var);
            this.m1 = sm0Var;
            sm0Var.k = true;
            return;
        }
        this.i1 = null;
        this.j1 = null;
        this.k1 = null;
        this.m1 = new sm0(s45Var, s45Var, s45Var);
    }

    public static e F0(xi7 xi7Var, ml7 ml7Var, Bundle bundle) {
        long j = bundle.getLong("chat_id");
        if (j != 0) {
            TLRPC.Dialog S0 = xi7Var.S0(-j);
            if (S0 != null && S0.view_forum_as_messages) {
                return new kw1(bundle);
            }
            TLRPC.ChatFull N0 = xi7Var.N0(j);
            if (N0 == null) {
                N0 = ml7Var.F0(j, true, new CountDownLatch(1), false, false, 0);
            }
            if (N0 != null && N0.view_forum_as_messages) {
                return new kw1(bundle);
            }
        }
        return new f8c(bundle);
    }

    public static e G0(LaunchActivity launchActivity, Bundle bundle) {
        return F0(xi7.s1(launchActivity.P), ml7.a0(launchActivity.P), bundle);
    }

    public static void M0(defpackage.kw1 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f8c.M0(kw1):void");
    }

    public final void A0(boolean z) {
        String str;
        xi7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        ue2 ue2Var = this.I0;
        if (ue2Var != null && ((str = this.z0) != null || this.A0)) {
            ptc.l(M0, str, false, Boolean.valueOf(!ue2Var.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.z0 = null;
            this.A0 = false;
        } else if (this.z0 != null && z && N0 != null && N0.call == null && this.fragmentView != null && getParentActivity() != null) {
            lu2.u(null, 2131748648, m41.b0(this), 2131624081, 36);
            this.z0 = null;
        }
    }

    @Override
    public final v45 B() {
        return this.k1;
    }

    public final void B0() {
        boolean z;
        f7c f7cVar = this.s;
        wn6 wn6Var = f7cVar.a;
        LongSparseIntArray longSparseIntArray = f7cVar.c;
        long j = this.a;
        if (longSparseIntArray.get(j, 0) == 1 && (wn6Var.f(j) == null || ((ArrayList) wn6Var.f(j)).isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        this.K0 = z;
        if (this.E0 != null) {
            ArrayList arrayList = this.b;
            if (arrayList.size() == 0 || (arrayList.size() == 1 && ((y7c) arrayList.get(0)).c != null && ((y7c) arrayList.get(0)).c.id == 1)) {
                this.E0.e(this.K0, this.fragmentBeginToShow);
            }
        }
        s7c s7cVar = this.O;
        if (s7cVar != null) {
            s7cVar.P0(s7cVar.D1());
        }
        U0(true);
    }

    public final void C0() {
        int i;
        float f;
        float f2;
        bm3 bm3Var = this.N0;
        float f3 = 0.0f;
        if (bm3Var != null) {
            int M = bm.M(14.0f);
            em3 em3Var = bm3Var.L1;
            if (em3Var != null) {
                f = em3Var.c(M);
            } else {
                f = 0.0f;
            }
            float f4 = f + 0.0f;
            em3 em3Var2 = this.V0;
            if (em3Var2 != null) {
                float M2 = bm.M(7.0f);
                em3 em3Var3 = this.N0.L1;
                if (em3Var3 != null) {
                    f2 = em3Var3.getMetadata().c.a;
                } else {
                    f2 = 0.0f;
                }
                em3Var2.setTranslationY(f4 - (f2 * M2));
                em3 em3Var4 = this.V0;
                int M3 = bm.M(14.0f);
                int M4 = bm.M(7.0f);
                em3 em3Var5 = this.N0.L1;
                if (em3Var5 != null) {
                    f3 = em3Var5.getMetadata().c.a;
                }
                f3 = em3Var4.c(bm.X1(f3, M3, M4)) + f4;
            } else {
                f3 = f4;
            }
        } else {
            em3 em3Var6 = this.V0;
            if (em3Var6 != null) {
                f3 = 0.0f + em3Var6.c(bm.M(14.0f));
            }
        }
        int i2 = this.h1 + this.f1;
        if (this.W) {
            i = bm.M(51.0f);
        } else {
            i = 0;
        }
        this.O.setPadding(0, (int) f3, 0, i2 + i);
    }

    public final void D0() {
        this.b0.clear();
        this.actionBar.B();
        bm.Y3(this.O);
        V0();
    }

    @Override
    public final hva E() {
        return this.d;
    }

    public final void E0(HashSet hashSet, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String J0 = kh6.J0(hashSet.size(), "DeleteTopics");
        de deVar = alertDialog$Builder.a;
        deVar.S = J0;
        ArrayList arrayList = new ArrayList(hashSet);
        if (hashSet.size() == 1) {
            deVar.U = kh6.a0(null, null, 2131751456, this.s.f(this.a, ((Integer) arrayList.get(0)).intValue()).title);
        } else {
            deVar.U = kh6.M0(2131751455, null);
        }
        alertDialog$Builder.j(kh6.M0(2131751556, null), new lu(this, hashSet, arrayList, runnable, (byte) 26));
        alertDialog$Builder.g(kh6.M0(2131752563, null), new bqb((byte) 19));
        deVar.show();
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            lxb.X(textView, nwb.q7, getResourceProvider());
        }
    }

    public final void H0(boolean z, boolean z2) {
        boolean z3 = true;
        this.h.e(!z, (this.fragmentBeginToShow && z2) ? false : false);
    }

    public final void I0(View view) {
        long j;
        if (getParentLayout() != null && !((ActionBarLayout) getParentLayout()).w() && (view instanceof c8c)) {
            TLRPC.TL_forumTopic tL_forumTopic = ((c8c) view).N;
            xi7 messagesController = getMessagesController();
            long j2 = this.a;
            long j3 = -j2;
            boolean B2 = messagesController.B2(j3);
            if (tL_forumTopic == null) {
                j = 0;
            } else if (B2) {
                j = gi3.n(tL_forumTopic.from_id);
            } else {
                j = tL_forumTopic.id;
            }
            if (this.u0) {
                g8c g8cVar = this.w;
                if (g8cVar != null) {
                    i8c i8cVar = g8cVar.a;
                    Bundle bundle = new Bundle();
                    l8c l8cVar = i8cVar.a;
                    bundle.putLong("dialog_id", l8cVar.c);
                    bundle.putLong("topic_id", tL_forumTopic.id);
                    bundle.putBoolean("exception", true);
                    k39 k39Var = new k39(bundle, null);
                    k39Var.s = new v7a(i8cVar, tL_forumTopic, (byte) 15);
                    l8cVar.presentFragment(k39Var);
                }
                bm3 bm3Var = this.M0;
                if (bm3Var != null) {
                    bm3Var.j3(j3, j, true, this);
                }
            } else if (this.b0.size() > 0) {
                R0(view);
            } else {
                if (this.inPreviewMode && bm.R1()) {
                    for (e eVar : getParentLayout().getFragmentStack()) {
                        if (eVar instanceof bm3) {
                            bm3 bm3Var2 = (bm3) eVar;
                            if (bm3Var2.J3()) {
                                ll7 ll7Var = bm3Var2.r2;
                                if (ll7Var.a == j3 && ll7Var.b == j) {
                                    return;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    this.R0 = j;
                    Z0(false, false);
                }
                bs4.n(this, j2, tL_forumTopic, 0);
            }
        }
    }

    public final boolean J0(View view, float f) {
        if (this.u0 || getParentLayout() == null || ((ActionBarLayout) getParentLayout()).w()) {
            return false;
        }
        if (!this.actionBar.C() && !bm.R1() && (view instanceof c8c)) {
            c8c c8cVar = (c8c) view;
            if (c8cVar.Y(f)) {
                Q0(c8cVar);
                this.O.N0(true);
                this.O.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                return false;
            }
        }
        R0(view);
        try {
            view.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        return true;
    }

    public final boolean K0(TLRPC.TL_error tL_error) {
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        SharedPreferences.Editor edit = xi7.s1(this.currentAccount).Z3.edit();
        edit.putLong("dialog_join_requested_time_" + (-this.a), System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean V = we2.V(f());
        int i = z16.p1;
        z16.z0(parentActivity, this, m41.b0(this), V);
        S0(true);
        return false;
    }

    @Override
    public final boolean L() {
        return false;
    }

    public final void L0(boolean z) {
        int i;
        TLRPC.Chat f;
        TLRPC.ChatPhoto chatPhoto;
        if (z && (f = f()) != null && ((chatPhoto = f.photo) == null || (chatPhoto instanceof TLRPC.TL_chatPhotoEmpty))) {
            z = false;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", this.a);
        ProfileActivity profileActivity = new ProfileActivity(bundle, this.f.getSharedMediaPreloader());
        profileActivity.B3(this.K);
        if (this.fragmentView.getMeasuredHeight() > this.fragmentView.getMeasuredWidth() && this.f.getAvatarImageView().getImageReceiver().C() && z) {
            i = 2;
        } else {
            i = 1;
        }
        profileActivity.I3(i);
        presentFragment(profileActivity);
    }

    @Override
    public final long N() {
        return 0L;
    }

    public final void N0(int i) {
        int i2;
        int i3;
        if (this.N != i) {
            this.N = i;
            oic oicVar = this.M;
            if (i == 0) {
                i2 = nwb.sf;
            } else {
                i2 = nwb.q7;
            }
            oicVar.setTextColorKey(i2);
            ImageView imageView = this.X0;
            if (i == 1) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            imageView.setVisibility(i3);
            S0(false);
        }
    }

    public final void O0(boolean z) {
        if (bna.o() == 0) {
            return;
        }
        o7c o7cVar = this.d;
        if (o7cVar != null) {
            if (z) {
                o7cVar.setLayerType(2, null);
                o7cVar.setClipChildren(false);
                o7cVar.setClipToPadding(false);
            } else {
                o7cVar.setLayerType(0, null);
                o7cVar.setClipChildren(true);
                o7cVar.setClipToPadding(true);
            }
        }
        this.d.requestLayout();
        this.actionBar.requestLayout();
    }

    public final void P0(float f) {
        if (bna.o() != 0) {
            this.T0 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            s7c s7cVar = this.O;
            if (s7cVar != null) {
                float B = j07.B(1.0f, this.T0, 0.05f, 1.0f);
                s7cVar.setPivotX(0.0f);
                s7cVar.setPivotY(0.0f);
                s7cVar.setScaleX(B);
                s7cVar.setScaleY(B);
                this.actionBar.setPivotX(0.0f);
                this.actionBar.setPivotY(0.0f);
                this.actionBar.setScaleX(B);
                this.actionBar.setScaleY(B);
            }
        }
    }

    public final void Q0(yh3 yh3Var) {
        boolean z;
        long j;
        try {
            yh3Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        ?? r3 = {new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232590, 1, getResourceProvider(), getParentActivity())};
        final TLRPC.TL_forumTopic tL_forumTopic = yh3Var.N;
        ne2 ne2Var = new ne2(getParentActivity(), this.currentAccount, r3[0].getSwipeBack(), false, new n7c(this, tL_forumTopic), getResourceProvider());
        int b = r3[0].b(ne2Var.f);
        ne2Var.o = true;
        long j2 = this.a;
        long j3 = -j2;
        ne2Var.e(j3, tL_forumTopic.id, null);
        if (we2.y(15, f())) {
            c8 c8Var = new c8(getParentActivity(), true, false);
            if (tL_forumTopic.pinned) {
                c8Var.k(kh6.M0(2131751410, null), 2131232423, null);
            } else {
                c8Var.k(kh6.M0(2131751411, null), 2131232303, null);
            }
            c8Var.setMinimumWidth(160);
            z = false;
            c8Var.setOnClickListener(new View.OnClickListener(this) {
                public final f8c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    f8c f8cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            f8c f8cVar2 = this.b;
                            f8cVar2.D0 = true;
                            f8cVar2.O0 = true;
                            f8cVar2.s.t(f8cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, f8cVar2);
                            f8cVar2.finishPreviewFragment();
                            return;
                        case 1:
                            f8cVar.O0 = true;
                            f8cVar.s.z(tL_forumTopic2.id, f8cVar.a, !tL_forumTopic2.closed);
                            f8cVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            f8cVar.E0(hashSet, new zr4(f8cVar, (byte) 5));
                            return;
                    }
                }
            });
            r3[0].addView(c8Var);
        } else {
            z = false;
        }
        c8 c8Var2 = new c8(getParentActivity(), z, z);
        if (getMessagesController().p2(j3, tL_forumTopic.id, null)) {
            c8Var2.k(kh6.M0(2131743437, null), 2131232266, null);
        } else {
            c8Var2.k(kh6.M0(2131748049, null), 2131232422, null);
        }
        c8Var2.setMinimumWidth(160);
        c8Var2.setOnClickListener(new dg(this, tL_forumTopic, (Serializable) r3, b, (byte) 7));
        boolean z2 = false;
        r3[0].addView(c8Var2);
        if (we2.i(this.currentAccount, f(), tL_forumTopic)) {
            c8 c8Var3 = new c8(getParentActivity(), false, false);
            if (tL_forumTopic.closed) {
                c8Var3.k(kh6.M0(2131745747, null), 2131232416, null);
            } else {
                c8Var3.k(kh6.M0(2131751997, null), 2131232414, null);
            }
            c8Var3.setMinimumWidth(160);
            c8Var3.setOnClickListener(new View.OnClickListener(this) {
                public final f8c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    f8c f8cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            f8c f8cVar2 = this.b;
                            f8cVar2.D0 = true;
                            f8cVar2.O0 = true;
                            f8cVar2.s.t(f8cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, f8cVar2);
                            f8cVar2.finishPreviewFragment();
                            return;
                        case 1:
                            f8cVar.O0 = true;
                            f8cVar.s.z(tL_forumTopic2.id, f8cVar.a, !tL_forumTopic2.closed);
                            f8cVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            f8cVar.E0(hashSet, new zr4(f8cVar, (byte) 5));
                            return;
                    }
                }
            });
            z2 = false;
            r3[0].addView(c8Var3);
        }
        if (we2.e(this.currentAccount, f(), tL_forumTopic)) {
            c8 c8Var4 = new c8(getParentActivity(), z2, true);
            c8Var4.k(kh6.J0(1, "DeleteTopics"), 2131232118, null);
            c8Var4.c(nwb.q7, nwb.p7);
            c8Var4.setMinimumWidth(160);
            c8Var4.setOnClickListener(new View.OnClickListener(this) {
                public final f8c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    f8c f8cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            f8c f8cVar2 = this.b;
                            f8cVar2.D0 = true;
                            f8cVar2.O0 = true;
                            f8cVar2.s.t(f8cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, f8cVar2);
                            f8cVar2.finishPreviewFragment();
                            return;
                        case 1:
                            f8cVar.O0 = true;
                            f8cVar.s.z(tL_forumTopic2.id, f8cVar.a, !tL_forumTopic2.closed);
                            f8cVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            f8cVar.E0(hashSet, new zr4(f8cVar, (byte) 5));
                            return;
                    }
                }
            });
            r3[0].addView(c8Var4);
        }
        boolean B2 = getMessagesController().B2(j3);
        if (this.Q0 != null && this.parentLayout != null) {
            int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 6.0f);
            int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 6.0f);
            Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.scale(0.16666667f, 0.16666667f);
            this.parentLayout.getView().draw(canvas);
            Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / 180));
            this.Q0.setBackground(new BitmapDrawable(createBitmap));
            this.Q0.setAlpha(0.0f);
            if (this.Q0.getParent() != null) {
                ((ViewGroup) this.Q0.getParent()).removeView(this.Q0);
            }
            this.parentLayout.getOverlayContainerView().addView(this.Q0, k1f.c(-1.0f, -1));
        }
        kw1 kw1Var = new kw1(j07.k(j2, "chat_id"));
        TLRPC.TL_forumTopic tL_forumTopic2 = yh3Var.N;
        if (B2) {
            j = gi3.n(tL_forumTopic2.from_id);
        } else {
            j = tL_forumTopic2.id;
        }
        bs4.a(kw1Var, ll7.a(j3, j));
        presentFragmentAsPreviewWithMenu(kw1Var, r3[0]);
    }

    public final void R0(android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f8c.R0(android.view.View):void");
    }

    public final void S0(boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f8c.S0(boolean):void");
    }

    public final void T0() {
        RadialProgressView radialProgressView = this.o0;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgressColor(getThemedColor(nwb.sf));
        this.h.updateColors();
        mz8 mz8Var = this.p0;
        int i = nwb.d6;
        mz8Var.setBackgroundColor(getThemedColor(i));
        this.actionBar.setActionModeColor(getThemedColor(i));
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(getThemedColor(nwb.s8));
        }
        this.s0.setBackgroundColor(getThemedColor(i));
    }

    public final void U0(boolean z) {
        boolean z2;
        if (this.R == null) {
            return;
        }
        xi7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        int i = 0;
        if (!we2.r0(getMessagesController().M0(Long.valueOf(j))) && we2.w(15, M0) && !this.t0 && !this.u0 && !this.K0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.L = z2;
        c8 c8Var = this.R;
        if (!z2) {
            i = 8;
        }
        c8Var.setVisibility(i);
        H0(!this.L, z);
    }

    public final void V0() {
        boolean z;
        if (we2.y(15, f()) && !this.b0.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (this.c0 != z) {
            this.c0 = z;
            x7c x7cVar = this.r;
            x7cVar.m(0, x7cVar.b());
        }
    }

    public final void W0(float f) {
        this.X = f;
        X0();
        this.c1 = true;
        float f2 = 1.0f - f;
        this.f.getTitleTextView().setAlpha(f2);
        this.f.getSubtitleTextView().setAlpha(f2);
        lrc lrcVar = this.b1;
        if (lrcVar != null) {
            lrcVar.setTranslationY((-bm.M(16.0f)) * f2);
            this.b1.setAlpha(f);
        }
        this.s0.setTranslationY((-bm.M(16.0f)) * f2);
        this.s0.setAlpha(f);
        if (isInPreviewMode()) {
            this.e.invalidate();
        }
        this.d.invalidate();
        this.O.setAlpha(f2);
        if (this.a1) {
            float A = bh4.A(1.0f, this.X, 0.02f, 0.98f);
            this.O.setScaleX(A);
            this.O.setScaleY(A);
        }
    }

    @Override
    public final boolean X(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void X0() {
        int themedColor = getThemedColor(nwb.v8);
        a aVar = this.actionBar;
        int i = nwb.y8;
        aVar.L(vo2.f(this.X, themedColor, getThemedColor(i)), false);
        this.actionBar.L(vo2.f(this.X, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.K(vo2.f(this.X, getThemedColor(nwb.t8), getThemedColor(nwb.z8)), false);
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(vo2.f(this.X, getThemedColor(nwb.s8), getThemedColor(nwb.d6)));
        }
    }

    public final void Y0() {
        y42 y42Var = this.E0;
        if (y42Var != null && y42Var.e != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
            wo2 wo2Var = new wo2(2131231250, 0);
            wo2Var.c(bm.M(16.0f));
            spannableStringBuilder.setSpan(wo2Var, 0, 1, 0);
            if (we2.y(15, f())) {
                this.E0.e.setText(bm.J2(bm.V2(kh6.M0(2131747806, null)), spannableStringBuilder, "%s"));
                return;
            }
            String M0 = kh6.M0(2131750428, null);
            TLRPC.TL_forumTopic f = getMessagesController().j4.f(this.a, 1L);
            if (f != null) {
                M0 = f.title;
            }
            this.E0.e.setText(bm.V2(kh6.a0("NoTopicsDescriptionUser", null, 2131747805, M0)));
        }
    }

    public final void Z0(boolean z, boolean z2) {
        j7c j7cVar;
        u7c u7cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (!z && this.O0) {
            z = true;
        }
        this.O0 = false;
        f7c f7cVar = this.s;
        long j = this.a;
        ArrayList l = f7cVar.l(j);
        if (l != null) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            u7c u7cVar2 = null;
            if (bkc.w(xi7.s1(this.currentAccount).X1(Long.valueOf(-j))) && this.v0) {
                arrayList.add(new y7c(3, null));
            }
            for (int i = 0; i < l.size(); i++) {
                HashSet hashSet = this.B0;
                if (hashSet == null || !hashSet.contains(Integer.valueOf(((TLRPC.TL_forumTopic) l.get(i)).id))) {
                    arrayList.add(new y7c(0, (TLRPC.TL_forumTopic) l.get(i)));
                }
            }
            if (!arrayList.isEmpty() && !f7cVar.e(j) && this.W0) {
                arrayList.add(new y7c(1, null));
            }
            int size2 = arrayList.size();
            if (this.fragmentBeginToShow && z2 && size2 > size) {
                this.L0.b(size + 4);
                z = false;
            }
            this.y = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                y7c y7cVar = (y7c) arrayList.get(i2);
                if (y7cVar != null && (tL_forumTopic = y7cVar.c) != null && tL_forumTopic.hidden) {
                    this.y++;
                }
            }
            s7c s7cVar = this.O;
            if (s7cVar != null) {
                rf9 itemAnimator = s7cVar.getItemAnimator();
                if (z) {
                    u7cVar = this.J0;
                } else {
                    u7cVar = null;
                }
                if (itemAnimator != u7cVar) {
                    s7c s7cVar2 = this.O;
                    if (z) {
                        u7cVar2 = this.J0;
                    }
                    s7cVar2.setItemAnimator(u7cVar2);
                }
            }
            x7c x7cVar = this.r;
            if (x7cVar != null) {
                x7cVar.E(arrayList2, arrayList);
            }
            if ((this.D0 || size == 0) && (j7cVar = this.G) != null) {
                j7cVar.g1(0, 0);
                this.D0 = false;
            }
        }
        B0();
        Y0();
    }

    @Override
    public final long a() {
        return -this.a;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
    }

    @Override
    public final boolean allowFinishFragmentInsteadOfRemoveFromStack() {
        return false;
    }

    @Override
    public final long c() {
        return 0L;
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        byte b;
        boolean z4;
        SpannableStringBuilder spannableStringBuilder;
        float f;
        float f2;
        jq5 jq5Var;
        jq5 jq5Var2;
        bm3 bm3Var = this.N0;
        if (bm3Var != null && bm3Var.X) {
            i = bm.M(72.0f);
        } else {
            i = 0;
        }
        this.f1 = i;
        bm3 bm3Var2 = this.N0;
        if (bm3Var2 != null && bm3Var2.X) {
            i2 = bm.M(64.0f);
        } else {
            i2 = 0;
        }
        this.g1 = i2;
        o7c o7cVar = new o7c(this, context);
        this.d = o7cVar;
        this.fragmentView = o7cVar;
        lxb.h(nwb.d6, getResourceProvider(), o7cVar);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setClipContent(true);
        a aVar = this.actionBar;
        if ((!bm.R1() || ((jq5Var2 = this.parentLayout) != null && ((ActionBarLayout) jq5Var2).b)) && !this.inPreviewMode) {
            z = true;
        } else {
            z = false;
        }
        aVar.setOccupyStatusBar(z);
        if (this.inPreviewMode) {
            this.actionBar.setBackgroundColor(0);
            this.actionBar.setInterceptTouches(false);
        }
        this.actionBar.setBackButtonDrawable(new oe0(false));
        this.actionBar.setActionBarMenuOnItemClick(new r7c(this, context));
        this.actionBar.setOnClickListener(new View.OnClickListener(this) {
            public final f8c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                t7 t7Var;
                byte b2 = r2;
                f8c f8cVar = this.b;
                switch (b2) {
                    case 0:
                        if (!f8cVar.t0) {
                            f8cVar.L0(false);
                            return;
                        }
                        return;
                    case 1:
                        f8cVar.presentFragment(l6c.f0(f8cVar.a, 0L));
                        return;
                    case 2:
                        f8cVar.getMessagesController().f2(-f8cVar.a, null, f8cVar.f());
                        f8cVar.S0(false);
                        return;
                    case 3:
                        f8cVar.finishPreviewFragment();
                        return;
                    default:
                        bm3 bm3Var3 = f8cVar.N0;
                        if (bm3Var3 != null && (t7Var = bm3Var3.k0) != null) {
                            t7Var.performClick();
                            return;
                        }
                        return;
                }
            }
        });
        s6 x = this.actionBar.x();
        if (this.N0 != null) {
            t7 a = x.a(0, 2131232512);
            this.q0 = a;
            a.setOnClickListener(new View.OnClickListener(this) {
                public final f8c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    t7 t7Var;
                    byte b2 = r2;
                    f8c f8cVar = this.b;
                    switch (b2) {
                        case 0:
                            if (!f8cVar.t0) {
                                f8cVar.L0(false);
                                return;
                            }
                            return;
                        case 1:
                            f8cVar.presentFragment(l6c.f0(f8cVar.a, 0L));
                            return;
                        case 2:
                            f8cVar.getMessagesController().f2(-f8cVar.a, null, f8cVar.f());
                            f8cVar.S0(false);
                            return;
                        case 3:
                            f8cVar.finishPreviewFragment();
                            return;
                        default:
                            bm3 bm3Var3 = f8cVar.N0;
                            if (bm3Var3 != null && (t7Var = bm3Var3.k0) != null) {
                                t7Var.performClick();
                                return;
                            }
                            return;
                    }
                }
            });
        } else {
            t7 a2 = x.a(0, 2131232512);
            this.q0 = a2;
            a2.N();
            a2.K(new z20(this, (byte) 24));
            this.q0.setSearchPaddingStart(56);
            this.q0.setSearchFieldHint(kh6.M0(2131745500, null));
            EditTextBoldCursor searchField = this.q0.getSearchField();
            lxb.X(searchField, nwb.G6, getResourceProvider());
            lxb.D(searchField, nwb.Hj, getResourceProvider());
            lxb.v(searchField, nwb.Ne, getResourceProvider());
        }
        t7 b2 = x.b(0, 2131231250, null);
        this.r0 = b2;
        b2.setContentDescription(kh6.M0(2131754834, null));
        this.r0.e(1, 2131232123, kh6.M0(2131743592, null));
        this.S = this.r0.e(2, 2131232055, kh6.M0(2131754394, null));
        t7 t7Var = this.r0;
        this.U = t7Var.d(14, 0, new ia9(2131623944, bm.M(24.0f), bm.M(24.0f)), kh6.M0(2131753571, null), true, false, t7Var.n0);
        this.R = this.r0.e(3, 2131232415, kh6.M0(2131751660, null));
        this.V = this.r0.e(15, 2131232343, kh6.M0(2131745894, null));
        this.T = this.r0.d(11, 2131232205, null, kh6.M0(2131748725, null), true, false, null);
        ca2 ca2Var = new ca2(context, this, false, this.resourceProvider);
        this.f = ca2Var;
        ca2Var.getAvatarImageView().setRoundRadius(bm.M(16.0f));
        ca2 ca2Var2 = this.f;
        if ((!bm.R1() || ((jq5Var = this.parentLayout) != null && ((ActionBarLayout) jq5Var).b)) && !this.inPreviewMode) {
            z2 = true;
        } else {
            z2 = false;
        }
        ca2Var2.setOccupyStatusBar(z2);
        ca2 ca2Var3 = this.f;
        long j = -this.a;
        if (j < 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        ca2Var3.b = z3;
        ca2Var3.setClipChildren(false);
        this.actionBar.addView(this.f, 0, k1f.d(-2, -1.0f, 51, 56.0f, 0.0f, 86.0f, 0.0f));
        if (!this.u0) {
            this.f.getAvatarImageView().setOnClickListener(new h6(this, (byte) 17));
        }
        this.O = new s7c(this, context);
        prc prcVar = new prc(this.d);
        ViewGroup viewGroup = this.d;
        sm0 sm0Var = this.m1;
        sm0Var.h = prcVar;
        sm0Var.i = viewGroup;
        s7c s7cVar = this.O;
        bm3 bm3Var3 = this.N0;
        if (bm3Var3 != null) {
            viewGroup = (ViewGroup) bm3Var3.getFragmentView();
        }
        s7c s7cVar2 = this.O;
        Objects.requireNonNull(s7cVar2);
        this.n1 = new dqc(s7cVar, viewGroup, new uh5(s7cVar2, (byte) 2));
        this.O.H0(new zr4(this, (byte) 6));
        SpannableString spannableString = new SpannableString("#");
        as4 d = bs4.d(getParentActivity(), 0.85f, -1, false);
        d.setBounds(0, bm.M(2.0f), bm.M(16.0f), bm.M(18.0f));
        spannableString.setSpan(new ImageSpan(d, 2), 0, 1, 33);
        fk3 fk3Var = new fk3(this, bm.J2(kh6.M0(2131754714, null), spannableString, "#"), bm.J2(kh6.M0(2131754716, null), spannableString, "#"));
        this.x = fk3Var;
        fk3Var.b();
        if (this.F) {
            b = 2;
        } else {
            b = 0;
        }
        this.E = b;
        fk3 fk3Var2 = this.x;
        if (b != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        fk3Var2.X = z4;
        u7c u7cVar = new u7c(this);
        this.O.setHideIfEmpty(false);
        u7cVar.m = false;
        u7cVar.C = false;
        s7c s7cVar3 = this.O;
        this.J0 = u7cVar;
        s7cVar3.setItemAnimator(u7cVar);
        this.O.setOnScrollListener(new v7c(this, (byte) 0));
        s7c s7cVar4 = this.O;
        s7cVar4.X1 = true;
        s7cVar4.Y1 = false;
        le9 le9Var = new le9(s7cVar4, true);
        this.L0 = le9Var;
        this.O.setItemsEnterAnimator(le9Var);
        this.O.setOnItemClickListener(new lb9(this, (byte) 25));
        this.O.setOnItemLongClickListener(new h7c(this));
        this.O.setOnScrollListener(new v7c(this, (byte) 1));
        s7c s7cVar5 = this.O;
        j7c j7cVar = new j7c(this);
        this.G = j7cVar;
        s7cVar5.setLayoutManager(j7cVar);
        this.O.setAdapter(this.r);
        this.O.setClipToPadding(false);
        this.O.j(new k7c(this));
        e8c e8cVar = new e8c(this);
        this.Q = e8cVar;
        l7c l7cVar = new l7c(this, e8cVar);
        this.P = l7cVar;
        l7cVar.h(this.O);
        this.d.addView(this.O, k1f.c(-1.0f, -1));
        ((ViewGroup.MarginLayoutParams) this.O.getLayoutParams()).topMargin = -bm.M(100.0f);
        it4 it4Var = new it4(this.resourceProvider, getParentActivity(), false);
        this.h = it4Var;
        this.d.addView(it4Var, it4.b());
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final f8c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                t7 t7Var2;
                byte b22 = r2;
                f8c f8cVar = this.b;
                switch (b22) {
                    case 0:
                        if (!f8cVar.t0) {
                            f8cVar.L0(false);
                            return;
                        }
                        return;
                    case 1:
                        f8cVar.presentFragment(l6c.f0(f8cVar.a, 0L));
                        return;
                    case 2:
                        f8cVar.getMessagesController().f2(-f8cVar.a, null, f8cVar.f());
                        f8cVar.S0(false);
                        return;
                    case 3:
                        f8cVar.finishPreviewFragment();
                        return;
                    default:
                        bm3 bm3Var32 = f8cVar.N0;
                        if (bm3Var32 != null && (t7Var2 = bm3Var32.k0) != null) {
                            t7Var2.performClick();
                            return;
                        }
                        return;
                }
            }
        });
        this.h.c.setImageResource(2131231272);
        this.h.c.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.h.c.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        this.h.setContentDescription(kh6.M0(2131751660, null));
        bo4 bo4Var = new bo4(context, null);
        bo4Var.setViewType(24);
        bo4Var.setVisibility(8);
        bo4Var.x = true;
        j6c j6cVar = new j6c(context, (byte) 1);
        TextView textView = new TextView(context);
        j6cVar.d = textView;
        if (kh6.a0) {
            spannableStringBuilder = new SpannableStringBuilder("  ");
            spannableStringBuilder.setSpan(new wo2(2131230877, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) kh6.M0(2131743845, null));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(kh6.M0(2131743845, null));
            spannableStringBuilder.append((CharSequence) "  ");
            spannableStringBuilder.setSpan(new wo2(2131230875, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        }
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setLayerType(2, null);
        lxb.X(textView, nwb.y6, getResourceProvider());
        boolean z5 = kh6.a0;
        if (z5) {
            f = 72.0f;
        } else {
            f = 32.0f;
        }
        if (z5) {
            f2 = 32.0f;
        } else {
            f2 = 72.0f;
        }
        j6cVar.addView(textView, k1f.d(-2, -2.0f, 81, f, 0.0f, f2, 32.0f));
        this.n = j6cVar;
        textView.setAlpha(0.0f);
        y42 y42Var = new y42(this, context, bo4Var);
        this.E0 = y42Var;
        try {
            y42Var.b.getImageReceiver().M(2);
        } catch (Exception unused) {
        }
        this.E0.e(this.K0, this.fragmentBeginToShow);
        this.E0.d.setText(kh6.M0(2131747808, null));
        Y0();
        this.n.addView(bo4Var);
        this.n.addView(this.E0);
        this.d.addView(this.n);
        this.O.setEmptyView(this.n);
        this.p0 = new mz8(context, (byte) 18);
        oic oicVar = new oic(context);
        this.M = oicVar;
        this.p0.addView(oicVar);
        this.d.addView(this.p0, k1f.e(-1, 51, 80));
        this.M.setOnClickListener(new m7c(this));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.o0 = radialProgressView;
        radialProgressView.setSize(bm.M(22.0f));
        this.o0.setVisibility(4);
        this.p0.addView(this.o0, k1f.e(30, 30, 17));
        ImageView imageView = new ImageView(context);
        this.X0 = imageView;
        imageView.setImageResource(2131231992);
        this.X0.setContentDescription(kh6.M0(2131751999, null));
        ImageView imageView2 = this.X0;
        int i3 = nwb.Ue;
        imageView2.setBackground(ewb.c(null, ewb.b(getThemedColor(i3))));
        lxb.s(this.X0, i3, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        this.X0.setScaleType(ImageView.ScaleType.CENTER);
        this.p0.addView(this.X0, k1f.d(36, 36.0f, 53, 0.0f, 6.0f, 2.0f, 0.0f));
        this.X0.setOnClickListener(new View.OnClickListener(this) {
            public final f8c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                t7 t7Var2;
                byte b22 = r2;
                f8c f8cVar = this.b;
                switch (b22) {
                    case 0:
                        if (!f8cVar.t0) {
                            f8cVar.L0(false);
                            return;
                        }
                        return;
                    case 1:
                        f8cVar.presentFragment(l6c.f0(f8cVar.a, 0L));
                        return;
                    case 2:
                        f8cVar.getMessagesController().f2(-f8cVar.a, null, f8cVar.f());
                        f8cVar.S0(false);
                        return;
                    case 3:
                        f8cVar.finishPreviewFragment();
                        return;
                    default:
                        bm3 bm3Var32 = f8cVar.N0;
                        if (bm3Var32 != null && (t7Var2 = bm3Var32.k0) != null) {
                            t7Var2.performClick();
                            return;
                        }
                        return;
                }
            }
        });
        this.X0.setVisibility(8);
        S0(false);
        rcb rcbVar = new rcb((byte) 5, context, this);
        this.e = rcbVar;
        if (this.N0 == null) {
            this.d.addView(rcbVar, k1f.e(-1, -1, 119));
        }
        b8c b8cVar = new b8c(this, context);
        this.s0 = b8cVar;
        b8cVar.setVisibility(8);
        this.e.addView(this.s0, k1f.d(-1, -1.0f, 119, 0.0f, 44.0f, 0.0f, 0.0f));
        b8c b8cVar2 = this.s0;
        int i4 = nwb.d6;
        lxb.h(i4, getResourceProvider(), b8cVar2);
        this.actionBar.setDrawBlurBackground(new h7c(this));
        getMessagesStorage().F0(this.a, true, null, true, false, 0);
        em3 em3Var = new em3(context);
        this.V0 = em3Var;
        em3Var.setPadding(bm.M(11.0f), bm.M(21.0f), bm.M(11.0f), bm.M(21.0f));
        qm0 c = sm0Var.c(this.V0, v2e.n(this.resourceProvider), false);
        js8.r(c, bm.M(24.0f), 7.0f);
        this.V0.setBlurredBackground(c);
        this.V0.setOnAnimatedHeightChangedListener(new zr4(this, (byte) 1));
        this.d.addView(this.V0, k1f.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
        TLRPC.Chat f3 = f();
        if (f3 != null) {
            z02 z02Var = new z02(this, f3);
            this.S0 = z02Var;
            this.V0.addView(z02Var.b(), k1f.o(-1, 40));
            this.V0.i(3, this.S0.b());
            this.V0.h(this.S0.b());
            z02 z02Var2 = this.S0;
            z02Var2.m = new h7c(this);
            TLRPC.ChatFull chatFull = this.K;
            z02Var2.j = chatFull;
            if (chatFull != null) {
                z02Var2.c(chatFull.requests_pending, chatFull.recent_requesters, false);
            }
        }
        if (!this.inPreviewMode) {
            FrameLayout frameLayout = new FrameLayout(context);
            this.G0 = frameLayout;
            this.V0.addView(frameLayout);
            this.V0.i(4, this.G0);
            this.V0.h(this.G0);
            this.V0.j(this.G0, true, false);
            ja1 ja1Var = new ja1(this, context, this);
            this.H0 = ja1Var;
            this.G0.addView(ja1Var);
            this.V0.setCallFragmentContextView(this.H0);
        }
        FrameLayout.LayoutParams c2 = k1f.c(-2.0f, -1);
        if (this.inPreviewMode) {
            c2.topMargin = bm.m;
        }
        if (!isInPreviewMode()) {
            this.d.addView(this.actionBar, c2);
        }
        z0();
        uy8 uy8Var = new uy8((byte) 15, context, this);
        this.Q0 = uy8Var;
        uy8Var.setForeground(new ColorDrawable(vo2.o(getThemedColor(i4), 100)));
        this.Q0.setFocusable(false);
        this.Q0.setImportantForAccessibility(2);
        this.Q0.setOnClickListener(new View.OnClickListener(this) {
            public final f8c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                t7 t7Var2;
                byte b22 = r2;
                f8c f8cVar = this.b;
                switch (b22) {
                    case 0:
                        if (!f8cVar.t0) {
                            f8cVar.L0(false);
                            return;
                        }
                        return;
                    case 1:
                        f8cVar.presentFragment(l6c.f0(f8cVar.a, 0L));
                        return;
                    case 2:
                        f8cVar.getMessagesController().f2(-f8cVar.a, null, f8cVar.f());
                        f8cVar.S0(false);
                        return;
                    case 3:
                        f8cVar.finishPreviewFragment();
                        return;
                    default:
                        bm3 bm3Var32 = f8cVar.N0;
                        if (bm3Var32 != null && (t7Var2 = bm3Var32.k0) != null) {
                            t7Var2.performClick();
                            return;
                        }
                        return;
                }
            }
        });
        this.Q0.setFitsSystemWindows(true);
        this.W = true;
        if (this.inPreviewMode && bm.R1()) {
            Iterator it = getParentLayout().getFragmentStack().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e eVar = (e) it.next();
                if (eVar instanceof bm3) {
                    bm3 bm3Var4 = (bm3) eVar;
                    if (bm3Var4.J3()) {
                        ll7 ll7Var = bm3Var4.r2;
                        if (ll7Var.a == j) {
                            this.R0 = ll7Var.b;
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
            Z0(false, false);
        }
        S0(false);
        T0();
        if (we2.R(f())) {
            getMessagesController().G0().a(j, new xx9(this, (byte) 22));
        }
        View view = this.fragmentView;
        h7c h7cVar = new h7c(this);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(view, h7cVar);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        int i3 = dv7.V;
        long j = this.a;
        if (i == i3) {
            TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) objArr[0];
            TLRPC.ChatParticipants chatParticipants = chatFull2.participants;
            if (chatParticipants != null && (chatFull = this.K) != null) {
                chatFull.participants = chatParticipants;
            }
            if (chatFull2.id == j) {
                S0(false);
                z02 z02Var = this.S0;
                if (z02Var != null) {
                    z02Var.j = chatFull2;
                    z02Var.c(chatFull2.requests_pending, chatFull2.recent_requesters, true);
                }
                A0(((Boolean) objArr[3]).booleanValue());
            }
        } else if (i == dv7.A5) {
            S0(false);
        } else if (i == dv7.s3) {
            if (j == (-((Long) objArr[2]).longValue())) {
                this.Y = (TL_stories.TL_premium_boostsStatus) objArr[0];
            }
        } else if (i == dv7.v5) {
            if (j == ((Long) objArr[0]).longValue()) {
                Z0(false, true);
                if (objArr.length > 1 && ((Boolean) objArr[1]).booleanValue()) {
                    z0();
                }
                B0();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = xi7.w5;
            if (intValue == 8192) {
                S0(false);
            }
            if ((intValue & 512) > 0) {
                getMessagesController().j4.y(j, false);
                boolean canScrollVertically = this.O.canScrollVertically(-1);
                Z0(true, false);
                if (!canScrollVertically) {
                    this.G.m0(0);
                }
            }
        } else if (i == dv7.r) {
            Z0(false, false);
        } else if (i == dv7.x2) {
            Long l = (Long) objArr[0];
            if (j == l.longValue()) {
                this.I0 = getMessagesController().g1(l.longValue(), false, null);
                ja1 ja1Var = this.H0;
                if (ja1Var != null) {
                    ja1Var.a(!this.fragmentBeginToShow);
                }
                A0(false);
            }
        } else if (i == dv7.h0) {
            Z0(false, false);
            S0(true);
        } else if (i != dv7.w5 && i == dv7.s) {
            removeSelfFromStack(true);
        }
        if (i == dv7.j0 && getParentActivity() != null && this.inPreviewMode && bm.R1()) {
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            long longValue = ((Long) objArr[0]).longValue();
            long longValue2 = ((Long) objArr[1]).longValue();
            if (longValue == (-j) && !booleanValue) {
                if (this.R0 != longValue2) {
                    this.R0 = longValue2;
                    Z0(false, false);
                }
            } else if (this.R0 != 0) {
                this.R0 = 0L;
                Z0(false, false);
            }
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final TLRPC.Chat f() {
        return getMessagesController().M0(Long.valueOf(this.a));
    }

    @Override
    public final ue2 getGroupCall() {
        ue2 ue2Var = this.I0;
        if (ue2Var != null && (ue2Var.b instanceof TLRPC.TL_groupCall)) {
            return ue2Var;
        }
        return null;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        b8c b8cVar = this.s0;
        if (b8cVar != null && b8cVar.a0 != null) {
            int i = bb5.h;
        }
        return arrayList;
    }

    @Override
    public final TLRPC.User i() {
        return null;
    }

    @Override
    public final boolean isLightStatusBar() {
        int i;
        if (this.t0) {
            i = nwb.d6;
        } else {
            i = nwb.s8;
        }
        int themedColor = getThemedColor(i);
        if (this.actionBar.C()) {
            themedColor = getThemedColor(nwb.w8);
        }
        if (vo2.h(themedColor) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final v45 j() {
        return this.j1;
    }

    @Override
    public final boolean o() {
        return false;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (!this.b0.isEmpty()) {
            if (z) {
                D0();
                return false;
            }
        } else if (this.t0) {
            if (z) {
                this.actionBar.G(this.q0.T(false));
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
            aVar.r(true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        xi7 messagesController = getMessagesController();
        long j = this.a;
        messagesController.e3(0, j, true);
        long j2 = -j;
        this.e1 = getMessagesController().C4(j2);
        dv7.f(this.currentAccount).b(this, dv7.A5);
        dv7.f(this.currentAccount).b(this, dv7.s3);
        dv7.f(this.currentAccount).b(this, dv7.V);
        dv7.f(this.currentAccount).b(this, dv7.v5);
        dv7.f(this.currentAccount).b(this, 2);
        dv7.f(this.currentAccount).b(this, dv7.r);
        dv7.f(this.currentAccount).b(this, dv7.x2);
        dv7.f(this.currentAccount).b(this, dv7.h0);
        dv7.f(this.currentAccount).b(this, dv7.w5);
        dv7.f(this.currentAccount).b(this, dv7.s);
        dv7.f(this.currentAccount).b(this, dv7.j0);
        Z0(false, false);
        m9a.s(this.currentAccount);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        if (we2.T(M0)) {
            getMessagesController().k5(M0, this.classGuid, false, null);
        }
        Long valueOf = Long.valueOf(j);
        HashSet hashSet = s1;
        if (!hashSet.contains(valueOf)) {
            hashSet.add(Long.valueOf(j));
            TL_account.getNotifyExceptions getnotifyexceptions = new TL_account.getNotifyExceptions();
            TLRPC.TL_inputNotifyPeer tL_inputNotifyPeer = new TLRPC.TL_inputNotifyPeer();
            getnotifyexceptions.peer = tL_inputNotifyPeer;
            getnotifyexceptions.flags |= 1;
            tL_inputNotifyPeer.peer = getMessagesController().j1(j2);
            getConnectionsManager().sendRequest(getnotifyexceptions, null);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        this.P0.e();
        dv7.f(this.currentAccount).n(this, dv7.A5);
        dv7.f(this.currentAccount).n(this, dv7.s3);
        dv7.f(this.currentAccount).n(this, dv7.V);
        dv7.f(this.currentAccount).n(this, dv7.v5);
        dv7.f(this.currentAccount).n(this, 2);
        dv7.f(this.currentAccount).n(this, dv7.r);
        dv7.f(this.currentAccount).n(this, dv7.x2);
        dv7.f(this.currentAccount).n(this, dv7.h0);
        dv7.f(this.currentAccount).n(this, dv7.w5);
        dv7.f(this.currentAccount).n(this, dv7.s);
        dv7.f(this.currentAccount).n(this, dv7.j0);
        xi7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (we2.T(M0)) {
            getMessagesController().k5(M0, this.classGuid, true, null);
        }
        super.onFragmentDestroy();
        if (this.e1) {
            this.e1 = false;
            getMessagesController().m4(-j);
        }
        bm3 bm3Var = this.N0;
        if (bm3Var != null && bm3Var.H3 != null) {
            bm3Var.getActionBar().setSearchAvatarImageView(null);
            this.N0.H3.N = true;
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        LongSparseIntArray longSparseIntArray = getMessagesController().j4.r;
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
        f7c f7cVar = getMessagesController().j4;
        LongSparseIntArray longSparseIntArray = f7cVar.r;
        long j = this.a;
        longSparseIntArray.put(j, longSparseIntArray.get(j, 0) + 1);
        f7cVar.y(j, true);
        this.H = false;
        bm.Y3(this.O);
        this.H = true;
        setBulletinDelegate(new ez(this, (byte) 22));
        if (this.inPreviewMode && !getMessagesController().v2(-j)) {
            finishFragment();
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        if (bna.o() != 0 && this.U0) {
            P0(f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        int b;
        super.onThemeColorsChanged();
        s45 s45Var = this.l1;
        if (s45Var != null) {
            s45Var.a(getThemedColor(nwb.d6));
        }
        if (this.X0 != null && (b = ewb.b(getThemedColor(nwb.Ue))) != this.r1) {
            this.r1 = b;
            nwb.H1(this.X0.getBackground(), b, true);
        }
        for (int i = 0; i < 2; i++) {
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(nwb.G8), true);
            this.actionBar.N(getThemedColor(nwb.E8), false, true);
            this.actionBar.N(getThemedColor(nwb.F8), true, true);
            this.actionBar.O(getThemedColor(nwb.I5), true);
        }
        uy8 uy8Var = this.Q0;
        if (uy8Var != null && (uy8Var.getForeground() instanceof ColorDrawable)) {
            ((ColorDrawable) this.Q0.getForeground()).setColor(vo2.o(getThemedColor(nwb.d6), 100));
        }
        T0();
        try {
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setActionModeColor(getThemedColor(nwb.d6));
            }
            fk3 fk3Var = this.x;
            if (fk3Var != null) {
                fk3Var.h();
            }
            if (this.actionBar != null && this.c1) {
                X0();
            }
            NumberTextView numberTextView = this.d0;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(nwb.y8));
            }
            t7 t7Var = this.q0;
            if (t7Var != null && t7Var.getSearchField() != null) {
                this.q0.getSearchField().setCursorColor(getThemedColor(nwb.Ne));
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        tk3 tk3Var;
        uy8 uy8Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (uy8Var = this.Q0) != null) {
            if (uy8Var.getParent() != null) {
                ((ViewGroup) this.Q0.getParent()).removeView(this.Q0);
            }
            this.Q0.setBackground(null);
        }
        if (z) {
            A0(false);
        }
        this.P0.e();
        if (!z) {
            if (this.u0 && this.I) {
                removeSelfFromStack();
                bm3 bm3Var = this.M0;
                if (bm3Var != null) {
                    bm3Var.removeSelfFromStack();
                }
            } else if (this.J) {
                removeSelfFromStack();
                bm3 bm3Var2 = this.N0;
                if (bm3Var2 != null && (tk3Var = bm3Var2.H3) != null && tk3Var.c()) {
                    this.N0.H3.a();
                }
            }
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        uy8 uy8Var = this.Q0;
        if (uy8Var != null && uy8Var.getVisibility() == 0) {
            uy8 uy8Var2 = this.Q0;
            if (z) {
                uy8Var2.setAlpha(1.0f - f);
            } else {
                uy8Var2.setAlpha(f);
            }
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        this.P0.d();
    }

    @Override
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        if (!z && z2) {
            this.U0 = true;
            O0(true);
            return;
        }
        this.U0 = false;
        O0(false);
        P0(1.0f);
    }

    @Override
    public final ca2 q() {
        return this.f;
    }

    @Override
    public final void setPreviewOpenedProgress(float f) {
        ca2 ca2Var = this.f;
        if (ca2Var != null) {
            ca2Var.setAlpha(f);
            this.r0.setAlpha(f);
            t7 t7Var = this.q0;
            if (t7Var != null) {
                t7Var.setAlpha(f);
            }
            this.actionBar.getBackButton().setAlpha(f);
        }
    }

    @Override
    public final void setPreviewReplaceProgress(float f) {
        ca2 ca2Var = this.f;
        if (ca2Var != null) {
            ca2Var.setAlpha(f);
            this.f.setTranslationX((1.0f - f) * bm.M(40.0f));
        }
    }

    @Override
    public final void w() {
        this.O.C0(0);
    }

    public final void x0(boolean z) {
        float f;
        boolean z2;
        tk3 tk3Var;
        this.t0 = z;
        ValueAnimator valueAnimator = this.Z0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Z0.cancel();
        }
        if (this.b1 == null) {
            lrc k = this.s0.k(8, false);
            this.b1 = k;
            if (this.N0 != null) {
                lxb.h(nwb.d6, getResourceProvider(), k);
            }
            this.e.addView(this.b1, k1f.c(44.0f, -1));
        }
        float f2 = this.X;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.Z0 = ValueAnimator.ofFloat(f2, f);
        bm.W3(this.s0, false, 1.0f, true, true);
        bm3 bm3Var = this.N0;
        if (bm3Var != null && (tk3Var = bm3Var.H3) != null) {
            tk3Var.N = !z;
        }
        if (!z && this.s0.getVisibility() == 0 && this.s0.getAlpha() == 1.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a1 = z2;
        this.Z0.addUpdateListener(new whb(this, (byte) 10));
        this.s0.setVisibility(0);
        if (!z) {
            this.r0.setVisibility(0);
        } else {
            bm.Y2(getParentActivity(), this.classGuid);
            U0(false);
        }
        this.Z0.addListener(new q7c(this, z, (byte) 0));
        this.Z0.setDuration(200L);
        this.Z0.setInterpolator(t63.f);
        this.Z0.start();
        dv7.e().k(dv7.w4, Boolean.TRUE);
    }

    public final void y0() {
        et3 et3Var;
        View view;
        a aVar;
        float f;
        int i;
        if (Build.VERSION.SDK_INT >= 31 && (et3Var = this.i1) != null) {
            int M = bm.M(48.0f);
            int M2 = bm.M(48.0f) + ((int) this.V0.c(bm.M(14.0f)));
            bm3 bm3Var = this.N0;
            if (bm3Var != null) {
                view = bm3Var.fragmentView;
                aVar = bm3Var.getActionBar();
            } else {
                view = this.fragmentView;
                aVar = this.actionBar;
            }
            int measuredHeight = (view.getMeasuredHeight() - this.h1) - bm.M(8.0f);
            this.p1.set(0.0f, -M, view.getMeasuredWidth(), aVar.getMeasuredHeight() + M + M2);
            RectF rectF = this.q1;
            rectF.set(0.0f, measuredHeight - bm.M(56.0f), view.getMeasuredWidth(), measuredHeight);
            if (be6.e(262144)) {
                f = 0.0f;
            } else {
                f = -bm.M(48.0f);
            }
            rectF.inset(0.0f, f);
            if (this.N0 != null) {
                i = 2;
            } else {
                i = 1;
            }
            et3Var.g(i, this.o1);
            et3Var.e(this.n1, view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    public final void z0() {
        j7c j7cVar;
        f7c f7cVar = this.s;
        long j = this.a;
        if (!f7cVar.e(j) && (j7cVar = this.G) != null) {
            int M0 = j7cVar.M0();
            if (this.b.isEmpty() || M0 >= this.r.b() - 5) {
                f7cVar.o(j);
            }
            B0();
        }
    }

    @Override
    public final void H() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void k(int i, int i2, boolean z, int i3, boolean z2, int i4) {
    }
}
