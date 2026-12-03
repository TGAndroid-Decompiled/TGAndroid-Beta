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
public class q5c extends e implements zr7, l02, dn6 {
    public static final HashSet s1 = new HashSet();
    public boolean A0;
    public HashSet B0;
    public boolean C0;
    public boolean D0;
    public byte E;
    public p42 E0;
    public boolean F;
    public g5c F0;
    public t4c G;
    public FrameLayout G0;
    public boolean H;
    public y91 H0;
    public boolean I;
    public le2 I0;
    public boolean J;
    public e5c J0;
    public TLRPC.ChatFull K;
    public boolean K0;
    public boolean L;
    public pb9 L0;
    public xfc M;
    public rl3 M0;
    public boolean N;
    public rl3 N0;
    public c5c O;
    public boolean O0;
    public v4c P;
    public final bo P0;
    public p5c Q;
    public xv8 Q0;
    public a8 R;
    public long R0;
    public a8 S;
    public q02 S0;
    public a8 T;
    public float T0;
    public a8 U;
    public boolean U0;
    public a8 V;
    public ul3 V0;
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
    public uoc b1;
    public int c;
    public boolean c0;
    public boolean c1;
    public y4c d;
    public NumberTextView d0;
    public n5c d1;
    public aeb e;
    public r7 e0;
    public boolean e1;
    public t92 f;
    public r7 f0;
    public int f1;
    public r7 g0;
    public int g1;
    public qs4 h;
    public r7 h0;
    public int h1;
    public r7 i0;
    public final us3 i1;
    public r7 j0;
    public final a35 j1;
    public a8 k0;
    public final a35 k1;
    public a8 l0;
    public final x25 l1;
    public a8 m0;
    public final im0 m1;
    public t3c n;
    public r7 n0;
    public mnc n1;
    public RadialProgressView o0;
    public final ArrayList o1;
    public rw8 p0;
    public final RectF p1;
    public r7 q0;
    public final RectF q1;
    public final h5c r;
    public r7 r0;
    public int r1;
    public final p4c s;
    public m5c s0;
    public boolean t0;
    public final boolean u0;
    public final boolean v0;
    public r5c w;
    public final boolean w0;
    public vj3 x;
    public final boolean x0;
    public int y;
    public final boolean y0;
    public String z0;

    public q5c(Bundle bundle) {
        super(bundle);
        this.b = new ArrayList();
        this.r = new h5c(this);
        this.y = 0;
        this.F = true;
        this.H = true;
        this.W = true;
        this.X = 0.0f;
        this.b0 = new HashSet();
        this.C0 = false;
        this.P0 = new bo(new int[]{ds7.t5});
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
        this.s = getMessagesController().h4;
        this.W0 = !my6.v("topics_end_reached_", j, getUserConfig().j(), false);
        x25 x25Var = new x25();
        this.l1 = x25Var;
        x25Var.a(getThemedColor(wtb.d6));
        if (Build.VERSION.SDK_INT >= 31) {
            this.i1 = new us3(false);
            this.j1 = new a35(null);
            a35 a35Var = new a35(null);
            this.k1 = a35Var;
            im0 im0Var = new im0(a35Var, a35Var, a35Var);
            this.m1 = im0Var;
            im0Var.k = true;
            return;
        }
        this.i1 = null;
        this.j1 = null;
        this.k1 = null;
        this.m1 = new im0(x25Var, x25Var, x25Var);
    }

    public static e F0(yg7 yg7Var, oj7 oj7Var, Bundle bundle) {
        long j = bundle.getLong("chat_id");
        if (j != 0) {
            TLRPC.Dialog S0 = yg7Var.S0(-j);
            if (S0 != null && S0.view_forum_as_messages) {
                return new bw1(bundle);
            }
            TLRPC.ChatFull N0 = yg7Var.N0(j);
            if (N0 == null) {
                N0 = oj7Var.F0(j, true, new CountDownLatch(1), false, false, 0);
            }
            if (N0 != null && N0.view_forum_as_messages) {
                return new bw1(bundle);
            }
        }
        return new q5c(bundle);
    }

    public static e G0(LaunchActivity launchActivity, Bundle bundle) {
        return F0(yg7.s1(launchActivity.P), oj7.a0(launchActivity.P), bundle);
    }

    public static void M0(defpackage.bw1 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q5c.M0(bw1):void");
    }

    public static int q0(q5c q5cVar) {
        return q5cVar.currentAccount;
    }

    @Override
    public final a35 A() {
        return this.k1;
    }

    public final void A0(boolean z) {
        String str;
        yg7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        le2 le2Var = this.I0;
        if (le2Var != null && ((str = this.z0) != null || this.A0)) {
            arc.l(M0, str, false, Boolean.valueOf(!le2Var.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.z0 = null;
            this.A0 = false;
        } else if (this.z0 != null && z && N0 != null && N0.call == null && this.fragmentView != null && getParentActivity() != null) {
            wt2.v(null, 2131748656, b41.b0(this), 2131624080, 36);
            this.z0 = null;
        }
    }

    public final void B0() {
        boolean z;
        p4c p4cVar = this.s;
        zl6 zl6Var = p4cVar.a;
        LongSparseIntArray longSparseIntArray = p4cVar.c;
        long j = this.a;
        if (longSparseIntArray.get(j, 0) == 1 && (zl6Var.f(j) == null || ((ArrayList) zl6Var.f(j)).isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        this.K0 = z;
        if (this.E0 != null) {
            ArrayList arrayList = this.b;
            if (arrayList.size() == 0 || (arrayList.size() == 1 && ((i5c) arrayList.get(0)).c != null && ((i5c) arrayList.get(0)).c.id == 1)) {
                this.E0.e(this.K0, this.fragmentBeginToShow);
            }
        }
        c5c c5cVar = this.O;
        if (c5cVar != null) {
            c5cVar.O0(c5cVar.D1());
        }
        U0(true);
    }

    @Override
    public final osa C() {
        return this.d;
    }

    public final void C0() {
        int i;
        float f;
        float f2;
        rl3 rl3Var = this.N0;
        float f3 = 0.0f;
        if (rl3Var != null) {
            int M = ol.M(14.0f);
            ul3 ul3Var = rl3Var.L1;
            if (ul3Var != null) {
                f = ul3Var.c(M);
            } else {
                f = 0.0f;
            }
            float f4 = f + 0.0f;
            ul3 ul3Var2 = this.V0;
            if (ul3Var2 != null) {
                float M2 = ol.M(7.0f);
                ul3 ul3Var3 = this.N0.L1;
                if (ul3Var3 != null) {
                    f2 = ul3Var3.getMetadata().c.a;
                } else {
                    f2 = 0.0f;
                }
                ul3Var2.setTranslationY(f4 - (f2 * M2));
                ul3 ul3Var4 = this.V0;
                int M3 = ol.M(14.0f);
                int M4 = ol.M(7.0f);
                ul3 ul3Var5 = this.N0.L1;
                if (ul3Var5 != null) {
                    f3 = ul3Var5.getMetadata().c.a;
                }
                f3 = ul3Var4.c(ol.V1(f3, M3, M4)) + f4;
            } else {
                f3 = f4;
            }
        } else {
            ul3 ul3Var6 = this.V0;
            if (ul3Var6 != null) {
                f3 = 0.0f + ul3Var6.c(ol.M(14.0f));
            }
        }
        int i2 = this.h1 + this.f1;
        if (this.W) {
            i = ol.M(51.0f);
        } else {
            i = 0;
        }
        this.O.setPadding(0, (int) f3, 0, i2 + i);
    }

    public final void D0() {
        this.b0.clear();
        this.actionBar.A();
        ol.W3(this.O);
        V0();
    }

    public final void E0(HashSet hashSet, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String J0 = of6.J0(hashSet.size(), "DeleteTopics");
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = J0;
        ArrayList arrayList = new ArrayList(hashSet);
        if (hashSet.size() == 1) {
            pdVar.U = of6.a0(null, null, 2131751455, this.s.f(this.a, ((Integer) arrayList.get(0)).intValue()).title);
        } else {
            pdVar.U = of6.M0(2131751454, null);
        }
        alertDialog$Builder.j(of6.M0(2131751555, null), new au(this, hashSet, arrayList, runnable, (byte) 26));
        alertDialog$Builder.g(of6.M0(2131752562, null), new jnb((byte) 13));
        pdVar.show();
        TextView textView = (TextView) pdVar.c(-1);
        if (textView != null) {
            uub.X(textView, wtb.q7, getResourceProvider());
        }
    }

    public final void H0(boolean z, boolean z2) {
        boolean z3 = true;
        this.h.e(!z, (this.fragmentBeginToShow && z2) ? false : false);
    }

    public final void I0(View view) {
        long j;
        if (getParentLayout() != null && !((ActionBarLayout) getParentLayout()).w() && (view instanceof n5c)) {
            TLRPC.TL_forumTopic tL_forumTopic = ((n5c) view).O;
            yg7 messagesController = getMessagesController();
            long j2 = this.a;
            long j3 = -j2;
            boolean A2 = messagesController.A2(j3);
            if (tL_forumTopic == null) {
                j = 0;
            } else if (A2) {
                j = uh3.n(tL_forumTopic.from_id);
            } else {
                j = tL_forumTopic.id;
            }
            if (this.u0) {
                r5c r5cVar = this.w;
                if (r5cVar != null) {
                    t5c t5cVar = r5cVar.a;
                    Bundle bundle = new Bundle();
                    w5c w5cVar = t5cVar.a;
                    bundle.putLong("dialog_id", w5cVar.c);
                    bundle.putLong("topic_id", tL_forumTopic.id);
                    bundle.putBoolean("exception", true);
                    i09 i09Var = new i09(bundle, null);
                    i09Var.s = new j2a(t5cVar, tL_forumTopic, (byte) 15);
                    w5cVar.presentFragment(i09Var);
                }
                rl3 rl3Var = this.M0;
                if (rl3Var != null) {
                    rl3Var.k3(j3, j, true, this);
                }
            } else if (this.b0.size() > 0) {
                R0(view);
            } else {
                if (this.inPreviewMode && ol.P1()) {
                    for (e eVar : getParentLayout().getFragmentStack()) {
                        if (eVar instanceof rl3) {
                            rl3 rl3Var2 = (rl3) eVar;
                            if (rl3Var2.J3()) {
                                nj7 nj7Var = rl3Var2.r2;
                                if (nj7Var.a == j3 && nj7Var.b == j) {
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
                jr4.n(this, j2, tL_forumTopic, 0);
            }
        }
    }

    public final boolean J0(View view, float f) {
        if (this.u0 || getParentLayout() == null || ((ActionBarLayout) getParentLayout()).w()) {
            return false;
        }
        if (!this.actionBar.B() && !ol.P1() && (view instanceof n5c)) {
            n5c n5cVar = (n5c) view;
            if (n5cVar.b0(f)) {
                Q0(n5cVar);
                this.O.M0(true);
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
        SharedPreferences.Editor edit = yg7.s1(this.currentAccount).X3.edit();
        edit.putLong("dialog_join_requested_time_" + (-this.a), System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean V = ne2.V(f());
        int i = f06.p1;
        f06.z0(parentActivity, this, b41.b0(this), V);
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
        profileActivity.r3(this.K);
        if (this.fragmentView.getMeasuredHeight() > this.fragmentView.getMeasuredWidth() && this.f.getAvatarImageView().getImageReceiver().C() && z) {
            i = 2;
        } else {
            i = 1;
        }
        profileActivity.y3(i);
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
            xfc xfcVar = this.M;
            if (i == 0) {
                i2 = wtb.sf;
            } else {
                i2 = wtb.q7;
            }
            xfcVar.setTextColorKey(i2);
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
        if (lka.o() == 0) {
            return;
        }
        y4c y4cVar = this.d;
        if (y4cVar != null) {
            if (z) {
                y4cVar.setLayerType(2, null);
                y4cVar.setClipChildren(false);
                y4cVar.setClipToPadding(false);
            } else {
                y4cVar.setLayerType(0, null);
                y4cVar.setClipChildren(true);
                y4cVar.setClipToPadding(true);
            }
        }
        this.d.requestLayout();
        this.actionBar.requestLayout();
    }

    public final void P0(float f) {
        if (lka.o() != 0) {
            this.T0 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            c5c c5cVar = this.O;
            if (c5cVar != null) {
                float B = my6.B(1.0f, this.T0, 0.05f, 1.0f);
                c5cVar.setPivotX(0.0f);
                c5cVar.setPivotY(0.0f);
                c5cVar.setScaleX(B);
                c5cVar.setScaleY(B);
                this.actionBar.setPivotX(0.0f);
                this.actionBar.setPivotY(0.0f);
                this.actionBar.setScaleX(B);
                this.actionBar.setScaleY(B);
            }
        }
    }

    public final void Q0(mh3 mh3Var) {
        boolean z;
        long j;
        try {
            mh3Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        ?? r3 = {new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232584, 1, getResourceProvider(), getParentActivity())};
        final TLRPC.TL_forumTopic tL_forumTopic = mh3Var.O;
        ee2 ee2Var = new ee2(getParentActivity(), this.currentAccount, r3[0].getSwipeBack(), false, new x4c(this, tL_forumTopic), getResourceProvider());
        int b = r3[0].b(ee2Var.f);
        ee2Var.o = true;
        long j2 = this.a;
        long j3 = -j2;
        ee2Var.e(j3, tL_forumTopic.id, null);
        if (ne2.y(15, f())) {
            a8 a8Var = new a8(getParentActivity(), true, false);
            if (tL_forumTopic.pinned) {
                a8Var.j(of6.M0(2131751409, null), 2131232421, null);
            } else {
                a8Var.j(of6.M0(2131751410, null), 2131232301, null);
            }
            a8Var.setMinimumWidth(160);
            z = false;
            a8Var.setOnClickListener(new View.OnClickListener(this) {
                public final q5c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    q5c q5cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            q5c q5cVar2 = this.b;
                            q5cVar2.D0 = true;
                            q5cVar2.O0 = true;
                            q5cVar2.s.t(q5cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, q5cVar2);
                            q5cVar2.finishPreviewFragment();
                            return;
                        case 1:
                            q5cVar.O0 = true;
                            q5cVar.s.z(tL_forumTopic2.id, q5cVar.a, !tL_forumTopic2.closed);
                            q5cVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            q5cVar.E0(hashSet, new hr4(q5cVar, (byte) 5));
                            return;
                    }
                }
            });
            r3[0].addView(a8Var);
        } else {
            z = false;
        }
        a8 a8Var2 = new a8(getParentActivity(), z, z);
        if (getMessagesController().p2(j3, tL_forumTopic.id, null)) {
            a8Var2.j(of6.M0(2131743490, null), 2131232264, null);
        } else {
            a8Var2.j(of6.M0(2131748057, null), 2131232420, null);
        }
        a8Var2.setMinimumWidth(160);
        a8Var2.setOnClickListener(new qf(this, tL_forumTopic, (Serializable) r3, b, (byte) 7));
        boolean z2 = false;
        r3[0].addView(a8Var2);
        if (ne2.i(this.currentAccount, f(), tL_forumTopic)) {
            a8 a8Var3 = new a8(getParentActivity(), false, false);
            if (tL_forumTopic.closed) {
                a8Var3.j(of6.M0(2131745798, null), 2131232414, null);
            } else {
                a8Var3.j(of6.M0(2131751996, null), 2131232412, null);
            }
            a8Var3.setMinimumWidth(160);
            a8Var3.setOnClickListener(new View.OnClickListener(this) {
                public final q5c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    q5c q5cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            q5c q5cVar2 = this.b;
                            q5cVar2.D0 = true;
                            q5cVar2.O0 = true;
                            q5cVar2.s.t(q5cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, q5cVar2);
                            q5cVar2.finishPreviewFragment();
                            return;
                        case 1:
                            q5cVar.O0 = true;
                            q5cVar.s.z(tL_forumTopic2.id, q5cVar.a, !tL_forumTopic2.closed);
                            q5cVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            q5cVar.E0(hashSet, new hr4(q5cVar, (byte) 5));
                            return;
                    }
                }
            });
            z2 = false;
            r3[0].addView(a8Var3);
        }
        if (ne2.e(this.currentAccount, f(), tL_forumTopic)) {
            a8 a8Var4 = new a8(getParentActivity(), z2, true);
            a8Var4.j(of6.J0(1, "DeleteTopics"), 2131232116, null);
            a8Var4.c(wtb.q7, wtb.p7);
            a8Var4.setMinimumWidth(160);
            a8Var4.setOnClickListener(new View.OnClickListener(this) {
                public final q5c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    q5c q5cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            q5c q5cVar2 = this.b;
                            q5cVar2.D0 = true;
                            q5cVar2.O0 = true;
                            q5cVar2.s.t(q5cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, q5cVar2);
                            q5cVar2.finishPreviewFragment();
                            return;
                        case 1:
                            q5cVar.O0 = true;
                            q5cVar.s.z(tL_forumTopic2.id, q5cVar.a, !tL_forumTopic2.closed);
                            q5cVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            q5cVar.E0(hashSet, new hr4(q5cVar, (byte) 5));
                            return;
                    }
                }
            });
            r3[0].addView(a8Var4);
        }
        boolean A2 = getMessagesController().A2(j3);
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
            this.parentLayout.getOverlayContainerView().addView(this.Q0, sye.c(-1.0f, -1));
        }
        bw1 bw1Var = new bw1(my6.k(j2, "chat_id"));
        TLRPC.TL_forumTopic tL_forumTopic2 = mh3Var.O;
        if (A2) {
            j = uh3.n(tL_forumTopic2.from_id);
        } else {
            j = tL_forumTopic2.id;
        }
        jr4.a(bw1Var, nj7.a(j3, j));
        presentFragmentAsPreviewWithMenu(bw1Var, r3[0]);
    }

    public final void R0(android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q5c.R0(android.view.View):void");
    }

    public final void S0(boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q5c.S0(boolean):void");
    }

    public final void T0() {
        RadialProgressView radialProgressView = this.o0;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgressColor(getThemedColor(wtb.sf));
        this.h.updateColors();
        rw8 rw8Var = this.p0;
        int i = wtb.d6;
        rw8Var.setBackgroundColor(getThemedColor(i));
        this.actionBar.setActionModeColor(getThemedColor(i));
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(getThemedColor(wtb.s8));
        }
        this.s0.setBackgroundColor(getThemedColor(i));
    }

    public final void U0(boolean z) {
        boolean z2;
        if (this.R == null) {
            return;
        }
        yg7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        int i = 0;
        if (!ne2.r0(getMessagesController().M0(Long.valueOf(j))) && ne2.w(15, M0) && !this.t0 && !this.u0 && !this.K0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.L = z2;
        a8 a8Var = this.R;
        if (!z2) {
            i = 8;
        }
        a8Var.setVisibility(i);
        H0(!this.L, z);
    }

    public final void V0() {
        boolean z;
        if (ne2.y(15, f()) && !this.b0.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (this.c0 != z) {
            this.c0 = z;
            h5c h5cVar = this.r;
            h5cVar.m(0, h5cVar.b());
        }
    }

    public final void W0(float f) {
        this.X = f;
        X0();
        this.c1 = true;
        float f2 = 1.0f - f;
        this.f.getTitleTextView().setAlpha(f2);
        this.f.getSubtitleTextView().setAlpha(f2);
        uoc uocVar = this.b1;
        if (uocVar != null) {
            uocVar.setTranslationY((-ol.M(16.0f)) * f2);
            this.b1.setAlpha(f);
        }
        this.s0.setTranslationY((-ol.M(16.0f)) * f2);
        this.s0.setAlpha(f);
        if (isInPreviewMode()) {
            this.e.invalidate();
        }
        this.d.invalidate();
        this.O.setAlpha(f2);
        if (this.a1) {
            float A = ig4.A(1.0f, this.X, 0.02f, 0.98f);
            this.O.setScaleX(A);
            this.O.setScaleY(A);
        }
    }

    @Override
    public final boolean X(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void X0() {
        int themedColor = getThemedColor(wtb.v8);
        a aVar = this.actionBar;
        int i = wtb.y8;
        aVar.L(lo2.f(this.X, themedColor, getThemedColor(i)), false);
        this.actionBar.L(lo2.f(this.X, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.K(lo2.f(this.X, getThemedColor(wtb.t8), getThemedColor(wtb.z8)), false);
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(lo2.f(this.X, getThemedColor(wtb.s8), getThemedColor(wtb.d6)));
        }
    }

    public final void Y0() {
        p42 p42Var = this.E0;
        if (p42Var != null && p42Var.e != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
            mo2 mo2Var = new mo2(2131231250, 0);
            mo2Var.c(ol.M(16.0f));
            spannableStringBuilder.setSpan(mo2Var, 0, 1, 0);
            if (ne2.y(15, f())) {
                this.E0.e.setText(ol.H2(ol.T2(of6.M0(2131747854, null)), spannableStringBuilder, "%s"));
                return;
            }
            String M0 = of6.M0(2131750427, null);
            TLRPC.TL_forumTopic f = getMessagesController().h4.f(this.a, 1L);
            if (f != null) {
                M0 = f.title;
            }
            this.E0.e.setText(ol.T2(of6.a0("NoTopicsDescriptionUser", null, 2131747853, M0)));
        }
    }

    public final void Z0(boolean z, boolean z2) {
        t4c t4cVar;
        e5c e5cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (!z && this.O0) {
            z = true;
        }
        this.O0 = false;
        p4c p4cVar = this.s;
        long j = this.a;
        ArrayList l = p4cVar.l(j);
        if (l != null) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            e5c e5cVar2 = null;
            if (lhc.w(yg7.s1(this.currentAccount).X1(Long.valueOf(-j))) && this.v0) {
                arrayList.add(new i5c(3, null));
            }
            for (int i = 0; i < l.size(); i++) {
                HashSet hashSet = this.B0;
                if (hashSet == null || !hashSet.contains(Integer.valueOf(((TLRPC.TL_forumTopic) l.get(i)).id))) {
                    arrayList.add(new i5c(0, (TLRPC.TL_forumTopic) l.get(i)));
                }
            }
            if (!arrayList.isEmpty() && !p4cVar.e(j) && this.W0) {
                arrayList.add(new i5c(1, null));
            }
            int size2 = arrayList.size();
            if (this.fragmentBeginToShow && z2 && size2 > size) {
                this.L0.b(size + 4);
                z = false;
            }
            this.y = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                i5c i5cVar = (i5c) arrayList.get(i2);
                if (i5cVar != null && (tL_forumTopic = i5cVar.c) != null && tL_forumTopic.hidden) {
                    this.y++;
                }
            }
            c5c c5cVar = this.O;
            if (c5cVar != null) {
                wc9 itemAnimator = c5cVar.getItemAnimator();
                if (z) {
                    e5cVar = this.J0;
                } else {
                    e5cVar = null;
                }
                if (itemAnimator != e5cVar) {
                    c5c c5cVar2 = this.O;
                    if (z) {
                        e5cVar2 = this.J0;
                    }
                    c5cVar2.setItemAnimator(e5cVar2);
                }
            }
            h5c h5cVar = this.r;
            if (h5cVar != null) {
                h5cVar.E(arrayList2, arrayList);
            }
            if ((this.D0 || size == 0) && (t4cVar = this.G) != null) {
                t4cVar.g1(0, 0);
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
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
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
        qo5 qo5Var;
        qo5 qo5Var2;
        rl3 rl3Var = this.N0;
        if (rl3Var != null && rl3Var.X) {
            i = ol.M(72.0f);
        } else {
            i = 0;
        }
        this.f1 = i;
        rl3 rl3Var2 = this.N0;
        if (rl3Var2 != null && rl3Var2.X) {
            i2 = ol.M(64.0f);
        } else {
            i2 = 0;
        }
        this.g1 = i2;
        y4c y4cVar = new y4c(this, context);
        this.d = y4cVar;
        this.fragmentView = y4cVar;
        uub.h(wtb.d6, getResourceProvider(), y4cVar);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setClipContent(true);
        a aVar = this.actionBar;
        if ((!ol.P1() || ((qo5Var2 = this.parentLayout) != null && ((ActionBarLayout) qo5Var2).b)) && !this.inPreviewMode) {
            z = true;
        } else {
            z = false;
        }
        aVar.setOccupyStatusBar(z);
        if (this.inPreviewMode) {
            this.actionBar.setBackgroundColor(0);
            this.actionBar.setInterceptTouches(false);
        }
        this.actionBar.setBackButtonDrawable(new de0(false));
        this.actionBar.setActionBarMenuOnItemClick(new b5c(this, context));
        this.actionBar.setOnClickListener(new View.OnClickListener(this) {
            public final q5c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                r7 r7Var;
                byte b2 = r2;
                q5c q5cVar = this.b;
                switch (b2) {
                    case 0:
                        if (!q5cVar.t0) {
                            q5cVar.L0(false);
                            return;
                        }
                        return;
                    case 1:
                        q5cVar.getMessagesController().f2(-q5cVar.a, null, q5cVar.f());
                        q5cVar.S0(false);
                        return;
                    case 2:
                        q5cVar.finishPreviewFragment();
                        return;
                    case 3:
                        rl3 rl3Var3 = q5cVar.N0;
                        if (rl3Var3 != null && (r7Var = rl3Var3.k0) != null) {
                            r7Var.performClick();
                            return;
                        }
                        return;
                    default:
                        q5cVar.presentFragment(v3c.f0(q5cVar.a, 0L));
                        return;
                }
            }
        });
        r6 w = this.actionBar.w();
        if (this.N0 != null) {
            r7 a = w.a(0, 2131232506);
            this.q0 = a;
            a.setOnClickListener(new View.OnClickListener(this) {
                public final q5c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    r7 r7Var;
                    byte b2 = r2;
                    q5c q5cVar = this.b;
                    switch (b2) {
                        case 0:
                            if (!q5cVar.t0) {
                                q5cVar.L0(false);
                                return;
                            }
                            return;
                        case 1:
                            q5cVar.getMessagesController().f2(-q5cVar.a, null, q5cVar.f());
                            q5cVar.S0(false);
                            return;
                        case 2:
                            q5cVar.finishPreviewFragment();
                            return;
                        case 3:
                            rl3 rl3Var3 = q5cVar.N0;
                            if (rl3Var3 != null && (r7Var = rl3Var3.k0) != null) {
                                r7Var.performClick();
                                return;
                            }
                            return;
                        default:
                            q5cVar.presentFragment(v3c.f0(q5cVar.a, 0L));
                            return;
                    }
                }
            });
        } else {
            r7 a2 = w.a(0, 2131232506);
            this.q0 = a2;
            a2.N();
            a2.K(new o20(this, (byte) 24));
            this.q0.setSearchPaddingStart(56);
            this.q0.setSearchFieldHint(of6.M0(2131745551, null));
            EditTextBoldCursor searchField = this.q0.getSearchField();
            uub.X(searchField, wtb.G6, getResourceProvider());
            uub.D(searchField, wtb.Jj, getResourceProvider());
            uub.v(searchField, wtb.Ne, getResourceProvider());
        }
        r7 b2 = w.b(0, 2131231250, null);
        this.r0 = b2;
        b2.setContentDescription(of6.M0(2131754834, null));
        this.r0.e(1, 2131232121, of6.M0(2131743645, null));
        this.S = this.r0.e(2, 2131232053, of6.M0(2131754394, null));
        r7 r7Var = this.r0;
        this.U = r7Var.d(14, 0, new k79(2131623944, ol.M(24.0f), ol.M(24.0f)), of6.M0(2131753570, null), true, false, r7Var.n0);
        this.R = this.r0.e(3, 2131232413, of6.M0(2131751659, null));
        this.V = this.r0.e(15, 2131232341, of6.M0(2131745944, null));
        this.T = this.r0.d(11, 2131232203, null, of6.M0(2131748733, null), true, false, null);
        t92 t92Var = new t92(context, this, false, this.resourceProvider);
        this.f = t92Var;
        t92Var.getAvatarImageView().setRoundRadius(ol.M(16.0f));
        t92 t92Var2 = this.f;
        if ((!ol.P1() || ((qo5Var = this.parentLayout) != null && ((ActionBarLayout) qo5Var).b)) && !this.inPreviewMode) {
            z2 = true;
        } else {
            z2 = false;
        }
        t92Var2.setOccupyStatusBar(z2);
        t92 t92Var3 = this.f;
        long j = -this.a;
        if (j < 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        t92Var3.b = z3;
        t92Var3.setClipChildren(false);
        this.actionBar.addView(this.f, 0, sye.d(-2, -1.0f, 51, 56.0f, 0.0f, 86.0f, 0.0f));
        if (!this.u0) {
            this.f.getAvatarImageView().setOnClickListener(new g6(this, (byte) 17));
        }
        this.O = new c5c(this, context);
        yoc yocVar = new yoc(this.d);
        ViewGroup viewGroup = this.d;
        im0 im0Var = this.m1;
        im0Var.h = yocVar;
        im0Var.i = viewGroup;
        c5c c5cVar = this.O;
        rl3 rl3Var3 = this.N0;
        if (rl3Var3 != null) {
            viewGroup = (ViewGroup) rl3Var3.getFragmentView();
        }
        c5c c5cVar2 = this.O;
        Objects.requireNonNull(c5cVar2);
        this.n1 = new mnc(c5cVar, viewGroup, new bg5(c5cVar2, (byte) 2));
        this.O.H0(new hr4(this, (byte) 6));
        SpannableString spannableString = new SpannableString("#");
        ir4 d = jr4.d(getParentActivity(), 0.85f, -1, false);
        d.setBounds(0, ol.M(2.0f), ol.M(16.0f), ol.M(18.0f));
        spannableString.setSpan(new ImageSpan(d, 2), 0, 1, 33);
        vj3 vj3Var = new vj3(this, ol.H2(of6.M0(2131754714, null), spannableString, "#"), ol.H2(of6.M0(2131754716, null), spannableString, "#"));
        this.x = vj3Var;
        vj3Var.b();
        if (this.F) {
            b = 2;
        } else {
            b = 0;
        }
        this.E = b;
        vj3 vj3Var2 = this.x;
        if (b != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        vj3Var2.X = z4;
        e5c e5cVar = new e5c(this);
        this.O.setHideIfEmpty(false);
        e5cVar.m = false;
        e5cVar.C = false;
        c5c c5cVar3 = this.O;
        this.J0 = e5cVar;
        c5cVar3.setItemAnimator(e5cVar);
        this.O.setOnScrollListener(new f5c(this, (byte) 0));
        c5c c5cVar4 = this.O;
        c5cVar4.X1 = true;
        c5cVar4.Y1 = false;
        pb9 pb9Var = new pb9(c5cVar4, true);
        this.L0 = pb9Var;
        this.O.setItemsEnterAnimator(pb9Var);
        this.O.setOnItemClickListener(new c99(this, (byte) 24));
        this.O.setOnItemLongClickListener(new r4c(this));
        this.O.setOnScrollListener(new f5c(this, (byte) 1));
        c5c c5cVar5 = this.O;
        t4c t4cVar = new t4c(this);
        this.G = t4cVar;
        c5cVar5.setLayoutManager(t4cVar);
        this.O.setAdapter(this.r);
        this.O.setClipToPadding(false);
        this.O.j(new u4c(this));
        p5c p5cVar = new p5c(this);
        this.Q = p5cVar;
        v4c v4cVar = new v4c(this, p5cVar);
        this.P = v4cVar;
        v4cVar.h(this.O);
        this.d.addView(this.O, sye.c(-1.0f, -1));
        ((ViewGroup.MarginLayoutParams) this.O.getLayoutParams()).topMargin = -ol.M(100.0f);
        qs4 qs4Var = new qs4(this.resourceProvider, getParentActivity(), false);
        this.h = qs4Var;
        this.d.addView(qs4Var, qs4.b());
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final q5c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                r7 r7Var2;
                byte b22 = r2;
                q5c q5cVar = this.b;
                switch (b22) {
                    case 0:
                        if (!q5cVar.t0) {
                            q5cVar.L0(false);
                            return;
                        }
                        return;
                    case 1:
                        q5cVar.getMessagesController().f2(-q5cVar.a, null, q5cVar.f());
                        q5cVar.S0(false);
                        return;
                    case 2:
                        q5cVar.finishPreviewFragment();
                        return;
                    case 3:
                        rl3 rl3Var32 = q5cVar.N0;
                        if (rl3Var32 != null && (r7Var2 = rl3Var32.k0) != null) {
                            r7Var2.performClick();
                            return;
                        }
                        return;
                    default:
                        q5cVar.presentFragment(v3c.f0(q5cVar.a, 0L));
                        return;
                }
            }
        });
        this.h.c.setImageResource(2131231272);
        this.h.c.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.h.c.setPadding(ol.M(12.0f), ol.M(12.0f), ol.M(12.0f), ol.M(12.0f));
        this.h.setContentDescription(of6.M0(2131751659, null));
        kn4 kn4Var = new kn4(context, null);
        kn4Var.setViewType(24);
        kn4Var.setVisibility(8);
        kn4Var.x = true;
        t3c t3cVar = new t3c(context, (byte) 1);
        TextView textView = new TextView(context);
        t3cVar.d = textView;
        if (of6.a0) {
            spannableStringBuilder = new SpannableStringBuilder("  ");
            spannableStringBuilder.setSpan(new mo2(2131230877, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) of6.M0(2131743898, null));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(of6.M0(2131743898, null));
            spannableStringBuilder.append((CharSequence) "  ");
            spannableStringBuilder.setSpan(new mo2(2131230875, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        }
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setLayerType(2, null);
        uub.X(textView, wtb.y6, getResourceProvider());
        boolean z5 = of6.a0;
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
        t3cVar.addView(textView, sye.d(-2, -2.0f, 81, f, 0.0f, f2, 32.0f));
        this.n = t3cVar;
        textView.setAlpha(0.0f);
        p42 p42Var = new p42(this, context, kn4Var);
        this.E0 = p42Var;
        try {
            p42Var.b.getImageReceiver().M(2);
        } catch (Exception unused) {
        }
        this.E0.e(this.K0, this.fragmentBeginToShow);
        this.E0.d.setText(of6.M0(2131747856, null));
        Y0();
        this.n.addView(kn4Var);
        this.n.addView(this.E0);
        this.d.addView(this.n);
        this.O.setEmptyView(this.n);
        this.p0 = new rw8(context, (byte) 18);
        xfc xfcVar = new xfc(context);
        this.M = xfcVar;
        this.p0.addView(xfcVar);
        this.d.addView(this.p0, sye.e(-1, 51, 80));
        this.M.setOnClickListener(new w4c(this));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.o0 = radialProgressView;
        radialProgressView.setSize(ol.M(22.0f));
        this.o0.setVisibility(4);
        this.p0.addView(this.o0, sye.e(30, 30, 17));
        ImageView imageView = new ImageView(context);
        this.X0 = imageView;
        imageView.setImageResource(2131231990);
        this.X0.setContentDescription(of6.M0(2131751998, null));
        ImageView imageView2 = this.X0;
        int i3 = wtb.Ue;
        imageView2.setBackground(ntb.c(null, ntb.b(getThemedColor(i3))));
        uub.s(this.X0, i3, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        this.X0.setScaleType(ImageView.ScaleType.CENTER);
        this.p0.addView(this.X0, sye.d(36, 36.0f, 53, 0.0f, 6.0f, 2.0f, 0.0f));
        this.X0.setOnClickListener(new View.OnClickListener(this) {
            public final q5c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                r7 r7Var2;
                byte b22 = r2;
                q5c q5cVar = this.b;
                switch (b22) {
                    case 0:
                        if (!q5cVar.t0) {
                            q5cVar.L0(false);
                            return;
                        }
                        return;
                    case 1:
                        q5cVar.getMessagesController().f2(-q5cVar.a, null, q5cVar.f());
                        q5cVar.S0(false);
                        return;
                    case 2:
                        q5cVar.finishPreviewFragment();
                        return;
                    case 3:
                        rl3 rl3Var32 = q5cVar.N0;
                        if (rl3Var32 != null && (r7Var2 = rl3Var32.k0) != null) {
                            r7Var2.performClick();
                            return;
                        }
                        return;
                    default:
                        q5cVar.presentFragment(v3c.f0(q5cVar.a, 0L));
                        return;
                }
            }
        });
        this.X0.setVisibility(8);
        S0(false);
        aeb aebVar = new aeb((byte) 4, context, this);
        this.e = aebVar;
        if (this.N0 == null) {
            this.d.addView(aebVar, sye.e(-1, -1, 119));
        }
        m5c m5cVar = new m5c(this, context);
        this.s0 = m5cVar;
        m5cVar.setVisibility(8);
        this.e.addView(this.s0, sye.d(-1, -1.0f, 119, 0.0f, 44.0f, 0.0f, 0.0f));
        m5c m5cVar2 = this.s0;
        int i4 = wtb.d6;
        uub.h(i4, getResourceProvider(), m5cVar2);
        this.actionBar.setDrawBlurBackground(this.d);
        getMessagesStorage().F0(this.a, true, null, true, false, 0);
        ul3 ul3Var = new ul3(context);
        this.V0 = ul3Var;
        ul3Var.setPadding(ol.M(11.0f), ol.M(21.0f), ol.M(11.0f), ol.M(21.0f));
        gm0 c = im0Var.c(this.V0, h0e.n(this.resourceProvider), false);
        np8.r(c, ol.M(24.0f), 7.0f);
        this.V0.setBlurredBackground(c);
        this.V0.setOnAnimatedHeightChangedListener(new hr4(this, (byte) 1));
        this.d.addView(this.V0, sye.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
        TLRPC.Chat f3 = f();
        if (f3 != null) {
            q02 q02Var = new q02(this, f3);
            this.S0 = q02Var;
            this.V0.addView(q02Var.b(), sye.o(-1, 40));
            this.V0.i(3, this.S0.b());
            this.V0.h(this.S0.b());
            q02 q02Var2 = this.S0;
            q02Var2.m = new r4c(this);
            TLRPC.ChatFull chatFull = this.K;
            q02Var2.j = chatFull;
            if (chatFull != null) {
                q02Var2.c(chatFull.requests_pending, chatFull.recent_requesters, false);
            }
        }
        if (!this.inPreviewMode) {
            FrameLayout frameLayout = new FrameLayout(context);
            this.G0 = frameLayout;
            this.V0.addView(frameLayout);
            this.V0.i(4, this.G0);
            this.V0.h(this.G0);
            this.V0.j(this.G0, true, false);
            y91 y91Var = new y91(this, context, this);
            this.H0 = y91Var;
            this.G0.addView(y91Var);
            this.V0.setCallFragmentContextView(this.H0);
        }
        FrameLayout.LayoutParams c2 = sye.c(-2.0f, -1);
        if (this.inPreviewMode) {
            c2.topMargin = ol.m;
        }
        if (!isInPreviewMode()) {
            this.d.addView(this.actionBar, c2);
        }
        z0();
        xv8 xv8Var = new xv8((byte) 14, context, this);
        this.Q0 = xv8Var;
        xv8Var.setForeground(new ColorDrawable(lo2.o(getThemedColor(i4), 100)));
        this.Q0.setFocusable(false);
        this.Q0.setImportantForAccessibility(2);
        this.Q0.setOnClickListener(new View.OnClickListener(this) {
            public final q5c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                r7 r7Var2;
                byte b22 = r2;
                q5c q5cVar = this.b;
                switch (b22) {
                    case 0:
                        if (!q5cVar.t0) {
                            q5cVar.L0(false);
                            return;
                        }
                        return;
                    case 1:
                        q5cVar.getMessagesController().f2(-q5cVar.a, null, q5cVar.f());
                        q5cVar.S0(false);
                        return;
                    case 2:
                        q5cVar.finishPreviewFragment();
                        return;
                    case 3:
                        rl3 rl3Var32 = q5cVar.N0;
                        if (rl3Var32 != null && (r7Var2 = rl3Var32.k0) != null) {
                            r7Var2.performClick();
                            return;
                        }
                        return;
                    default:
                        q5cVar.presentFragment(v3c.f0(q5cVar.a, 0L));
                        return;
                }
            }
        });
        this.Q0.setFitsSystemWindows(true);
        this.W = true;
        if (this.inPreviewMode && ol.P1()) {
            Iterator it = getParentLayout().getFragmentStack().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e eVar = (e) it.next();
                if (eVar instanceof rl3) {
                    rl3 rl3Var4 = (rl3) eVar;
                    if (rl3Var4.J3()) {
                        nj7 nj7Var = rl3Var4.r2;
                        if (nj7Var.a == j) {
                            this.R0 = nj7Var.b;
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
        if (ne2.R(f())) {
            getMessagesController().G0().a(j, new an9(this, (byte) 22));
        }
        View view = this.fragmentView;
        r4c r4cVar = new r4c(this);
        WeakHashMap weakHashMap = jnc.a;
        bnc.i(view, r4cVar);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        int i3 = ds7.T;
        long j = this.a;
        if (i == i3) {
            TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) objArr[0];
            TLRPC.ChatParticipants chatParticipants = chatFull2.participants;
            if (chatParticipants != null && (chatFull = this.K) != null) {
                chatFull.participants = chatParticipants;
            }
            if (chatFull2.id == j) {
                S0(false);
                q02 q02Var = this.S0;
                if (q02Var != null) {
                    q02Var.j = chatFull2;
                    q02Var.c(chatFull2.requests_pending, chatFull2.recent_requesters, true);
                }
                A0(((Boolean) objArr[3]).booleanValue());
            }
        } else if (i == ds7.y5) {
            S0(false);
        } else if (i == ds7.q3) {
            if (j == (-((Long) objArr[2]).longValue())) {
                this.Y = (TL_stories.TL_premium_boostsStatus) objArr[0];
            }
        } else if (i == ds7.t5) {
            if (j == ((Long) objArr[0]).longValue()) {
                Z0(false, true);
                if (objArr.length > 1 && ((Boolean) objArr[1]).booleanValue()) {
                    z0();
                }
                B0();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = yg7.s5;
            if (intValue == 8192) {
                S0(false);
            }
            if ((intValue & 512) > 0) {
                getMessagesController().h4.y(j, false);
                boolean canScrollVertically = this.O.canScrollVertically(-1);
                Z0(true, false);
                if (!canScrollVertically) {
                    this.G.m0(0);
                }
            }
        } else if (i == ds7.r) {
            Z0(false, false);
        } else if (i == ds7.v2) {
            Long l = (Long) objArr[0];
            if (j == l.longValue()) {
                this.I0 = getMessagesController().g1(l.longValue(), false, null);
                y91 y91Var = this.H0;
                if (y91Var != null) {
                    y91Var.a(!this.fragmentBeginToShow);
                }
                A0(false);
            }
        } else if (i == ds7.f0) {
            Z0(false, false);
            S0(true);
        } else if (i != ds7.u5 && i == ds7.s) {
            removeSelfFromStack(true);
        }
        if (i == ds7.h0 && getParentActivity() != null && this.inPreviewMode && ol.P1()) {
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
    public final le2 getGroupCall() {
        le2 le2Var = this.I0;
        if (le2Var != null && (le2Var.b instanceof TLRPC.TL_groupCall)) {
            return le2Var;
        }
        return null;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        m5c m5cVar = this.s0;
        if (m5cVar != null && m5cVar.a0 != null) {
            int i = g95.h;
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
            i = wtb.d6;
        } else {
            i = wtb.s8;
        }
        int themedColor = getThemedColor(i);
        if (this.actionBar.B()) {
            themedColor = getThemedColor(wtb.w8);
        }
        if (lo2.h(themedColor) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final a35 j() {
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
                this.actionBar.F(this.q0.T(false));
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
        yg7 messagesController = getMessagesController();
        long j = this.a;
        messagesController.d3(0, j, true);
        long j2 = -j;
        this.e1 = getMessagesController().A4(j2);
        ds7.f(this.currentAccount).b(this, ds7.y5);
        ds7.f(this.currentAccount).b(this, ds7.q3);
        ds7.f(this.currentAccount).b(this, ds7.T);
        ds7.f(this.currentAccount).b(this, ds7.t5);
        ds7.f(this.currentAccount).b(this, 2);
        ds7.f(this.currentAccount).b(this, ds7.r);
        ds7.f(this.currentAccount).b(this, ds7.v2);
        ds7.f(this.currentAccount).b(this, ds7.f0);
        ds7.f(this.currentAccount).b(this, ds7.u5);
        ds7.f(this.currentAccount).b(this, ds7.s);
        ds7.f(this.currentAccount).b(this, ds7.h0);
        Z0(false, false);
        x6a.s(this.currentAccount);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        if (ne2.T(M0)) {
            getMessagesController().i5(M0, this.classGuid, false, null);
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
        ds7.f(this.currentAccount).n(this, ds7.y5);
        ds7.f(this.currentAccount).n(this, ds7.q3);
        ds7.f(this.currentAccount).n(this, ds7.T);
        ds7.f(this.currentAccount).n(this, ds7.t5);
        ds7.f(this.currentAccount).n(this, 2);
        ds7.f(this.currentAccount).n(this, ds7.r);
        ds7.f(this.currentAccount).n(this, ds7.v2);
        ds7.f(this.currentAccount).n(this, ds7.f0);
        ds7.f(this.currentAccount).n(this, ds7.u5);
        ds7.f(this.currentAccount).n(this, ds7.s);
        ds7.f(this.currentAccount).n(this, ds7.h0);
        yg7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (ne2.T(M0)) {
            getMessagesController().i5(M0, this.classGuid, true, null);
        }
        super.onFragmentDestroy();
        if (this.e1) {
            this.e1 = false;
            getMessagesController().k4(-j);
        }
        rl3 rl3Var = this.N0;
        if (rl3Var != null && rl3Var.H3 != null) {
            rl3Var.getActionBar().setSearchAvatarImageView(null);
            this.N0.H3.N = true;
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        LongSparseIntArray longSparseIntArray = getMessagesController().h4.r;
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
        p4c p4cVar = getMessagesController().h4;
        LongSparseIntArray longSparseIntArray = p4cVar.r;
        long j = this.a;
        longSparseIntArray.put(j, longSparseIntArray.get(j, 0) + 1);
        p4cVar.y(j, true);
        this.H = false;
        ol.W3(this.O);
        this.H = true;
        setBulletinDelegate(new sy(this, (byte) 22));
        if (this.inPreviewMode && !getMessagesController().u2(-j)) {
            finishFragment();
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        if (lka.o() != 0 && this.U0) {
            P0(f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        int b;
        super.onThemeColorsChanged();
        x25 x25Var = this.l1;
        if (x25Var != null) {
            x25Var.a(getThemedColor(wtb.d6));
        }
        if (this.X0 != null && (b = ntb.b(getThemedColor(wtb.Ue))) != this.r1) {
            this.r1 = b;
            wtb.F1(this.X0.getBackground(), b, true);
        }
        for (int i = 0; i < 2; i++) {
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(wtb.G8), true);
            this.actionBar.N(getThemedColor(wtb.E8), false, true);
            this.actionBar.N(getThemedColor(wtb.F8), true, true);
            this.actionBar.O(getThemedColor(wtb.I5), true);
        }
        xv8 xv8Var = this.Q0;
        if (xv8Var != null && (xv8Var.getForeground() instanceof ColorDrawable)) {
            ((ColorDrawable) this.Q0.getForeground()).setColor(lo2.o(getThemedColor(wtb.d6), 100));
        }
        T0();
        try {
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setActionModeColor(getThemedColor(wtb.d6));
            }
            vj3 vj3Var = this.x;
            if (vj3Var != null) {
                vj3Var.h();
            }
            if (this.actionBar != null && this.c1) {
                X0();
            }
            NumberTextView numberTextView = this.d0;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(wtb.y8));
            }
            r7 r7Var = this.q0;
            if (r7Var != null && r7Var.getSearchField() != null) {
                this.q0.getSearchField().setCursorColor(getThemedColor(wtb.Ne));
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        jk3 jk3Var;
        xv8 xv8Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (xv8Var = this.Q0) != null) {
            if (xv8Var.getParent() != null) {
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
                rl3 rl3Var = this.M0;
                if (rl3Var != null) {
                    rl3Var.removeSelfFromStack();
                }
            } else if (this.J) {
                removeSelfFromStack();
                rl3 rl3Var2 = this.N0;
                if (rl3Var2 != null && (jk3Var = rl3Var2.H3) != null && jk3Var.c()) {
                    this.N0.H3.a();
                }
            }
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        xv8 xv8Var = this.Q0;
        if (xv8Var != null && xv8Var.getVisibility() == 0) {
            xv8 xv8Var2 = this.Q0;
            if (z) {
                xv8Var2.setAlpha(1.0f - f);
            } else {
                xv8Var2.setAlpha(f);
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
    public final t92 q() {
        return this.f;
    }

    @Override
    public final void setPreviewOpenedProgress(float f) {
        t92 t92Var = this.f;
        if (t92Var != null) {
            t92Var.setAlpha(f);
            this.r0.setAlpha(f);
            r7 r7Var = this.q0;
            if (r7Var != null) {
                r7Var.setAlpha(f);
            }
            this.actionBar.getBackButton().setAlpha(f);
        }
    }

    @Override
    public final void setPreviewReplaceProgress(float f) {
        t92 t92Var = this.f;
        if (t92Var != null) {
            t92Var.setAlpha(f);
            this.f.setTranslationX((1.0f - f) * ol.M(40.0f));
        }
    }

    @Override
    public final void v() {
        this.O.C0(0);
    }

    public final void x0(boolean z) {
        float f;
        boolean z2;
        jk3 jk3Var;
        this.t0 = z;
        ValueAnimator valueAnimator = this.Z0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Z0.cancel();
        }
        if (this.b1 == null) {
            uoc k = this.s0.k(8, false);
            this.b1 = k;
            if (this.N0 != null) {
                uub.h(wtb.d6, getResourceProvider(), k);
            }
            this.e.addView(this.b1, sye.c(44.0f, -1));
        }
        float f2 = this.X;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.Z0 = ValueAnimator.ofFloat(f2, f);
        ol.U3(this.s0, false, 1.0f, true, true);
        rl3 rl3Var = this.N0;
        if (rl3Var != null && (jk3Var = rl3Var.H3) != null) {
            jk3Var.N = !z;
        }
        if (!z && this.s0.getVisibility() == 0 && this.s0.getAlpha() == 1.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a1 = z2;
        this.Z0.addUpdateListener(new s2c(this, (byte) 2));
        this.s0.setVisibility(0);
        if (!z) {
            this.r0.setVisibility(0);
        } else {
            ol.W2(getParentActivity(), this.classGuid);
            U0(false);
        }
        this.Z0.addListener(new a5c(this, z, (byte) 0));
        this.Z0.setDuration(200L);
        this.Z0.setInterpolator(j63.f);
        this.Z0.start();
        ds7.e().k(ds7.u4, Boolean.TRUE);
    }

    public final void y0() {
        us3 us3Var;
        View view;
        a aVar;
        float f;
        int i;
        if (Build.VERSION.SDK_INT >= 31 && (us3Var = this.i1) != null) {
            int M = ol.M(48.0f);
            int M2 = ol.M(48.0f) + ((int) this.V0.c(ol.M(14.0f)));
            rl3 rl3Var = this.N0;
            if (rl3Var != null) {
                view = rl3Var.fragmentView;
                aVar = rl3Var.getActionBar();
            } else {
                view = this.fragmentView;
                aVar = this.actionBar;
            }
            int measuredHeight = (view.getMeasuredHeight() - this.h1) - ol.M(8.0f);
            this.p1.set(0.0f, -M, view.getMeasuredWidth(), aVar.getMeasuredHeight() + M + M2);
            RectF rectF = this.q1;
            rectF.set(0.0f, measuredHeight - ol.M(56.0f), view.getMeasuredWidth(), measuredHeight);
            if (fc6.e(262144)) {
                f = 0.0f;
            } else {
                f = -ol.M(48.0f);
            }
            rectF.inset(0.0f, f);
            if (this.N0 != null) {
                i = 2;
            } else {
                i = 1;
            }
            us3Var.g(i, this.o1);
            us3Var.e(this.n1, view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    public final void z0() {
        t4c t4cVar;
        p4c p4cVar = this.s;
        long j = this.a;
        if (!p4cVar.e(j) && (t4cVar = this.G) != null) {
            int M0 = t4cVar.M0();
            if (this.b.isEmpty() || M0 >= this.r.b() - 5) {
                p4cVar.o(j);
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
