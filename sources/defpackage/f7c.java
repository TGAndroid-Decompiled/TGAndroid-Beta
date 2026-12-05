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
public class f7c extends e implements nt7, l02, pn6 {
    public static final HashSet s1 = new HashSet();
    public boolean A0;
    public HashSet B0;
    public boolean C0;
    public boolean D0;
    public byte E;
    public p42 E0;
    public boolean F;
    public v6c F0;
    public i6c G;
    public FrameLayout G0;
    public boolean H;
    public z91 H0;
    public boolean I;
    public le2 I0;
    public boolean J;
    public t6c J0;
    public TLRPC.ChatFull K;
    public boolean K0;
    public boolean L;
    public yc9 L0;
    public nhc M;
    public rl3 M0;
    public boolean N;
    public rl3 N0;
    public r6c O;
    public boolean O0;
    public k6c P;
    public final co P0;
    public e7c Q;
    public fx8 Q0;
    public b8 R;
    public long R0;
    public b8 S;
    public q02 S0;
    public b8 T;
    public float T0;
    public b8 U;
    public boolean U0;
    public b8 V;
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
    public lqc b1;
    public int c;
    public boolean c0;
    public boolean c1;
    public n6c d;
    public NumberTextView d0;
    public c7c d1;
    public qfb e;
    public s7 e0;
    public boolean e1;
    public t92 f;
    public s7 f0;
    public int f1;
    public s7 g0;
    public int g1;
    public at4 h;
    public s7 h0;
    public int h1;
    public s7 i0;
    public final ws3 i1;
    public s7 j0;
    public final k35 j1;
    public b8 k0;
    public final k35 k1;
    public b8 l0;
    public final h35 l1;
    public b8 m0;
    public final jm0 m1;
    public i5c n;
    public s7 n0;
    public cpc n1;
    public RadialProgressView o0;
    public final ArrayList o1;
    public yx8 p0;
    public final RectF p1;
    public s7 q0;
    public final RectF q1;
    public final w6c r;
    public s7 r0;
    public int r1;
    public final e6c s;
    public b7c s0;
    public boolean t0;
    public final boolean u0;
    public final boolean v0;
    public g7c w;
    public final boolean w0;
    public vj3 x;
    public final boolean x0;
    public int y;
    public final boolean y0;
    public String z0;

    public f7c(Bundle bundle) {
        super(bundle);
        this.b = new ArrayList();
        this.r = new w6c(this);
        this.y = 0;
        this.F = true;
        this.H = true;
        this.W = true;
        this.X = 0.0f;
        this.b0 = new HashSet();
        this.C0 = false;
        this.P0 = new co(new int[]{rt7.v5});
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
        this.W0 = !wx6.w("topics_end_reached_", j, getUserConfig().j(), false);
        h35 h35Var = new h35();
        this.l1 = h35Var;
        h35Var.a(getThemedColor(lvb.d6));
        if (Build.VERSION.SDK_INT >= 31) {
            this.i1 = new ws3(false);
            this.j1 = new k35(null);
            k35 k35Var = new k35(null);
            this.k1 = k35Var;
            jm0 jm0Var = new jm0(k35Var, k35Var, k35Var);
            this.m1 = jm0Var;
            jm0Var.k = true;
            return;
        }
        this.i1 = null;
        this.j1 = null;
        this.k1 = null;
        this.m1 = new jm0(h35Var, h35Var, h35Var);
    }

    public static e F0(kh7 kh7Var, ak7 ak7Var, Bundle bundle) {
        long j = bundle.getLong("chat_id");
        if (j != 0) {
            TLRPC.Dialog S0 = kh7Var.S0(-j);
            if (S0 != null && S0.view_forum_as_messages) {
                return new bw1(bundle);
            }
            TLRPC.ChatFull N0 = kh7Var.N0(j);
            if (N0 == null) {
                N0 = ak7Var.F0(j, true, new CountDownLatch(1), false, false, 0);
            }
            if (N0 != null && N0.view_forum_as_messages) {
                return new bw1(bundle);
            }
        }
        return new f7c(bundle);
    }

    public static e G0(LaunchActivity launchActivity, Bundle bundle) {
        return F0(kh7.s1(launchActivity.P), ak7.a0(launchActivity.P), bundle);
    }

    public static void M0(defpackage.bw1 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f7c.M0(bw1):void");
    }

    public final void A0(boolean z) {
        String str;
        kh7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        le2 le2Var = this.I0;
        if (le2Var != null && ((str = this.z0) != null || this.A0)) {
            psc.l(M0, str, false, Boolean.valueOf(!le2Var.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.z0 = null;
            this.A0 = false;
        } else if (this.z0 != null && z && N0 != null && N0.call == null && this.fragmentView != null && getParentActivity() != null) {
            zt2.u(null, 2131748656, c41.b0(this), 2131624080, 36);
            this.z0 = null;
        }
    }

    @Override
    public final k35 B() {
        return this.k1;
    }

    public final void B0() {
        boolean z;
        e6c e6cVar = this.s;
        lm6 lm6Var = e6cVar.a;
        LongSparseIntArray longSparseIntArray = e6cVar.c;
        long j = this.a;
        if (longSparseIntArray.get(j, 0) == 1 && (lm6Var.f(j) == null || ((ArrayList) lm6Var.f(j)).isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        this.K0 = z;
        if (this.E0 != null) {
            ArrayList arrayList = this.b;
            if (arrayList.size() == 0 || (arrayList.size() == 1 && ((x6c) arrayList.get(0)).c != null && ((x6c) arrayList.get(0)).c.id == 1)) {
                this.E0.e(this.K0, this.fragmentBeginToShow);
            }
        }
        r6c r6cVar = this.O;
        if (r6cVar != null) {
            r6cVar.O0(r6cVar.C1());
        }
        U0(true);
    }

    public final void C0() {
        int i;
        float f;
        float f2;
        rl3 rl3Var = this.N0;
        float f3 = 0.0f;
        if (rl3Var != null) {
            int M = pl.M(14.0f);
            ul3 ul3Var = rl3Var.L1;
            if (ul3Var != null) {
                f = ul3Var.c(M);
            } else {
                f = 0.0f;
            }
            float f4 = f + 0.0f;
            ul3 ul3Var2 = this.V0;
            if (ul3Var2 != null) {
                float M2 = pl.M(7.0f);
                ul3 ul3Var3 = this.N0.L1;
                if (ul3Var3 != null) {
                    f2 = ul3Var3.getMetadata().c.a;
                } else {
                    f2 = 0.0f;
                }
                ul3Var2.setTranslationY(f4 - (f2 * M2));
                ul3 ul3Var4 = this.V0;
                int M3 = pl.M(14.0f);
                int M4 = pl.M(7.0f);
                ul3 ul3Var5 = this.N0.L1;
                if (ul3Var5 != null) {
                    f3 = ul3Var5.getMetadata().c.a;
                }
                f3 = ul3Var4.c(pl.W1(f3, M3, M4)) + f4;
            } else {
                f3 = f4;
            }
        } else {
            ul3 ul3Var6 = this.V0;
            if (ul3Var6 != null) {
                f3 = 0.0f + ul3Var6.c(pl.M(14.0f));
            }
        }
        int i2 = this.h1 + this.f1;
        if (this.W) {
            i = pl.M(51.0f);
        } else {
            i = 0;
        }
        this.O.setPadding(0, (int) f3, 0, i2 + i);
    }

    @Override
    public final bua D() {
        return this.d;
    }

    public final void D0() {
        this.b0.clear();
        this.actionBar.B();
        pl.X3(this.O);
        V0();
    }

    public final void E0(HashSet hashSet, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String J0 = ag6.J0(hashSet.size(), "DeleteTopics");
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = J0;
        ArrayList arrayList = new ArrayList(hashSet);
        if (hashSet.size() == 1) {
            qdVar.U = ag6.a0(null, null, 2131751455, this.s.f(this.a, ((Integer) arrayList.get(0)).intValue()).title);
        } else {
            qdVar.U = ag6.M0(2131751454, null);
        }
        alertDialog$Builder.j(ag6.M0(2131751555, null), new bu(this, hashSet, arrayList, runnable, (byte) 26));
        alertDialog$Builder.g(ag6.M0(2131752562, null), new xob((byte) 20));
        qdVar.show();
        TextView textView = (TextView) qdVar.c(-1);
        if (textView != null) {
            jwb.X(textView, lvb.q7, getResourceProvider());
        }
    }

    public final void H0(boolean z, boolean z2) {
        boolean z3 = true;
        this.h.e(!z, (this.fragmentBeginToShow && z2) ? false : false);
    }

    public final void I0(View view) {
        long j;
        if (getParentLayout() != null && !((ActionBarLayout) getParentLayout()).w() && (view instanceof c7c)) {
            TLRPC.TL_forumTopic tL_forumTopic = ((c7c) view).O;
            kh7 messagesController = getMessagesController();
            long j2 = this.a;
            long j3 = -j2;
            boolean B2 = messagesController.B2(j3);
            if (tL_forumTopic == null) {
                j = 0;
            } else if (B2) {
                j = uh3.n(tL_forumTopic.from_id);
            } else {
                j = tL_forumTopic.id;
            }
            if (this.u0) {
                g7c g7cVar = this.w;
                if (g7cVar != null) {
                    i7c i7cVar = g7cVar.a;
                    Bundle bundle = new Bundle();
                    l7c l7cVar = i7cVar.a;
                    bundle.putLong("dialog_id", l7cVar.c);
                    bundle.putLong("topic_id", tL_forumTopic.id);
                    bundle.putBoolean("exception", true);
                    r19 r19Var = new r19(bundle, null);
                    r19Var.s = new q3a(i7cVar, tL_forumTopic, (byte) 15);
                    l7cVar.presentFragment(r19Var);
                }
                rl3 rl3Var = this.M0;
                if (rl3Var != null) {
                    rl3Var.k3(j3, j, true, this);
                }
            } else if (this.b0.size() > 0) {
                R0(view);
            } else {
                if (this.inPreviewMode && pl.Q1()) {
                    for (e eVar : getParentLayout().getFragmentStack()) {
                        if (eVar instanceof rl3) {
                            rl3 rl3Var2 = (rl3) eVar;
                            if (rl3Var2.J3()) {
                                zj7 zj7Var = rl3Var2.r2;
                                if (zj7Var.a == j3 && zj7Var.b == j) {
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
                tr4.n(this, j2, tL_forumTopic, 0);
            }
        }
    }

    public final boolean J0(View view, float f) {
        if (this.u0 || getParentLayout() == null || ((ActionBarLayout) getParentLayout()).w()) {
            return false;
        }
        if (!this.actionBar.C() && !pl.Q1() && (view instanceof c7c)) {
            c7c c7cVar = (c7c) view;
            if (c7cVar.Z(f)) {
                Q0(c7cVar);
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
        SharedPreferences.Editor edit = kh7.s1(this.currentAccount).Z3.edit();
        edit.putLong("dialog_join_requested_time_" + (-this.a), System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean V = ne2.V(f());
        int i = q06.p1;
        q06.z0(parentActivity, this, c41.b0(this), V);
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
            nhc nhcVar = this.M;
            if (i == 0) {
                i2 = lvb.sf;
            } else {
                i2 = lvb.q7;
            }
            nhcVar.setTextColorKey(i2);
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
        if (tla.o() == 0) {
            return;
        }
        n6c n6cVar = this.d;
        if (n6cVar != null) {
            if (z) {
                n6cVar.setLayerType(2, null);
                n6cVar.setClipChildren(false);
                n6cVar.setClipToPadding(false);
            } else {
                n6cVar.setLayerType(0, null);
                n6cVar.setClipChildren(true);
                n6cVar.setClipToPadding(true);
            }
        }
        this.d.requestLayout();
        this.actionBar.requestLayout();
    }

    public final void P0(float f) {
        if (tla.o() != 0) {
            this.T0 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            r6c r6cVar = this.O;
            if (r6cVar != null) {
                float B = wx6.B(1.0f, this.T0, 0.05f, 1.0f);
                r6cVar.setPivotX(0.0f);
                r6cVar.setPivotY(0.0f);
                r6cVar.setScaleX(B);
                r6cVar.setScaleY(B);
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
        ?? r3 = {new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232588, 1, getResourceProvider(), getParentActivity())};
        final TLRPC.TL_forumTopic tL_forumTopic = mh3Var.O;
        ee2 ee2Var = new ee2(getParentActivity(), this.currentAccount, r3[0].getSwipeBack(), false, new m6c(this, tL_forumTopic), getResourceProvider());
        int b = r3[0].b(ee2Var.f);
        ee2Var.o = true;
        long j2 = this.a;
        long j3 = -j2;
        ee2Var.e(j3, tL_forumTopic.id, null);
        if (ne2.y(15, f())) {
            b8 b8Var = new b8(getParentActivity(), true, false);
            if (tL_forumTopic.pinned) {
                b8Var.j(ag6.M0(2131751409, null), 2131232421, null);
            } else {
                b8Var.j(ag6.M0(2131751410, null), 2131232301, null);
            }
            b8Var.setMinimumWidth(160);
            z = false;
            b8Var.setOnClickListener(new View.OnClickListener(this) {
                public final f7c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    f7c f7cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            f7c f7cVar2 = this.b;
                            f7cVar2.D0 = true;
                            f7cVar2.O0 = true;
                            f7cVar2.s.t(f7cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, f7cVar2);
                            f7cVar2.finishPreviewFragment();
                            return;
                        case 1:
                            f7cVar.O0 = true;
                            f7cVar.s.z(tL_forumTopic2.id, f7cVar.a, !tL_forumTopic2.closed);
                            f7cVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            f7cVar.E0(hashSet, new rr4(f7cVar, (byte) 5));
                            return;
                    }
                }
            });
            r3[0].addView(b8Var);
        } else {
            z = false;
        }
        b8 b8Var2 = new b8(getParentActivity(), z, z);
        if (getMessagesController().p2(j3, tL_forumTopic.id, null)) {
            b8Var2.j(ag6.M0(2131743445, null), 2131232264, null);
        } else {
            b8Var2.j(ag6.M0(2131748057, null), 2131232420, null);
        }
        b8Var2.setMinimumWidth(160);
        b8Var2.setOnClickListener(new rf(this, tL_forumTopic, (Serializable) r3, b, (byte) 7));
        boolean z2 = false;
        r3[0].addView(b8Var2);
        if (ne2.i(this.currentAccount, f(), tL_forumTopic)) {
            b8 b8Var3 = new b8(getParentActivity(), false, false);
            if (tL_forumTopic.closed) {
                b8Var3.j(ag6.M0(2131745755, null), 2131232414, null);
            } else {
                b8Var3.j(ag6.M0(2131751996, null), 2131232412, null);
            }
            b8Var3.setMinimumWidth(160);
            b8Var3.setOnClickListener(new View.OnClickListener(this) {
                public final f7c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    f7c f7cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            f7c f7cVar2 = this.b;
                            f7cVar2.D0 = true;
                            f7cVar2.O0 = true;
                            f7cVar2.s.t(f7cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, f7cVar2);
                            f7cVar2.finishPreviewFragment();
                            return;
                        case 1:
                            f7cVar.O0 = true;
                            f7cVar.s.z(tL_forumTopic2.id, f7cVar.a, !tL_forumTopic2.closed);
                            f7cVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            f7cVar.E0(hashSet, new rr4(f7cVar, (byte) 5));
                            return;
                    }
                }
            });
            z2 = false;
            r3[0].addView(b8Var3);
        }
        if (ne2.e(this.currentAccount, f(), tL_forumTopic)) {
            b8 b8Var4 = new b8(getParentActivity(), z2, true);
            b8Var4.j(ag6.J0(1, "DeleteTopics"), 2131232116, null);
            b8Var4.c(lvb.q7, lvb.p7);
            b8Var4.setMinimumWidth(160);
            b8Var4.setOnClickListener(new View.OnClickListener(this) {
                public final f7c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    f7c f7cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            f7c f7cVar2 = this.b;
                            f7cVar2.D0 = true;
                            f7cVar2.O0 = true;
                            f7cVar2.s.t(f7cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, f7cVar2);
                            f7cVar2.finishPreviewFragment();
                            return;
                        case 1:
                            f7cVar.O0 = true;
                            f7cVar.s.z(tL_forumTopic2.id, f7cVar.a, !tL_forumTopic2.closed);
                            f7cVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            f7cVar.E0(hashSet, new rr4(f7cVar, (byte) 5));
                            return;
                    }
                }
            });
            r3[0].addView(b8Var4);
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
            this.parentLayout.getOverlayContainerView().addView(this.Q0, j0f.c(-1.0f, -1));
        }
        bw1 bw1Var = new bw1(wx6.k(j2, "chat_id"));
        TLRPC.TL_forumTopic tL_forumTopic2 = mh3Var.O;
        if (B2) {
            j = uh3.n(tL_forumTopic2.from_id);
        } else {
            j = tL_forumTopic2.id;
        }
        tr4.a(bw1Var, zj7.a(j3, j));
        presentFragmentAsPreviewWithMenu(bw1Var, r3[0]);
    }

    public final void R0(android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f7c.R0(android.view.View):void");
    }

    public final void S0(boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f7c.S0(boolean):void");
    }

    public final void T0() {
        RadialProgressView radialProgressView = this.o0;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgressColor(getThemedColor(lvb.sf));
        this.h.updateColors();
        yx8 yx8Var = this.p0;
        int i = lvb.d6;
        yx8Var.setBackgroundColor(getThemedColor(i));
        this.actionBar.setActionModeColor(getThemedColor(i));
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(getThemedColor(lvb.s8));
        }
        this.s0.setBackgroundColor(getThemedColor(i));
    }

    public final void U0(boolean z) {
        boolean z2;
        if (this.R == null) {
            return;
        }
        kh7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        int i = 0;
        if (!ne2.r0(getMessagesController().M0(Long.valueOf(j))) && ne2.w(15, M0) && !this.t0 && !this.u0 && !this.K0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.L = z2;
        b8 b8Var = this.R;
        if (!z2) {
            i = 8;
        }
        b8Var.setVisibility(i);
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
            w6c w6cVar = this.r;
            w6cVar.m(0, w6cVar.b());
        }
    }

    public final void W0(float f) {
        this.X = f;
        X0();
        this.c1 = true;
        float f2 = 1.0f - f;
        this.f.getTitleTextView().setAlpha(f2);
        this.f.getSubtitleTextView().setAlpha(f2);
        lqc lqcVar = this.b1;
        if (lqcVar != null) {
            lqcVar.setTranslationY((-pl.M(16.0f)) * f2);
            this.b1.setAlpha(f);
        }
        this.s0.setTranslationY((-pl.M(16.0f)) * f2);
        this.s0.setAlpha(f);
        if (isInPreviewMode()) {
            this.e.invalidate();
        }
        this.d.invalidate();
        this.O.setAlpha(f2);
        if (this.a1) {
            float A = tg4.A(1.0f, this.X, 0.02f, 0.98f);
            this.O.setScaleX(A);
            this.O.setScaleY(A);
        }
    }

    @Override
    public final boolean X(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void X0() {
        int themedColor = getThemedColor(lvb.v8);
        a aVar = this.actionBar;
        int i = lvb.y8;
        aVar.L(mo2.f(this.X, themedColor, getThemedColor(i)), false);
        this.actionBar.L(mo2.f(this.X, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.K(mo2.f(this.X, getThemedColor(lvb.t8), getThemedColor(lvb.z8)), false);
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(mo2.f(this.X, getThemedColor(lvb.s8), getThemedColor(lvb.d6)));
        }
    }

    public final void Y0() {
        p42 p42Var = this.E0;
        if (p42Var != null && p42Var.e != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
            no2 no2Var = new no2(2131231250, 0);
            no2Var.c(pl.M(16.0f));
            spannableStringBuilder.setSpan(no2Var, 0, 1, 0);
            if (ne2.y(15, f())) {
                this.E0.e.setText(pl.I2(pl.U2(ag6.M0(2131747814, null)), spannableStringBuilder, "%s"));
                return;
            }
            String M0 = ag6.M0(2131750427, null);
            TLRPC.TL_forumTopic f = getMessagesController().j4.f(this.a, 1L);
            if (f != null) {
                M0 = f.title;
            }
            this.E0.e.setText(pl.U2(ag6.a0("NoTopicsDescriptionUser", null, 2131747813, M0)));
        }
    }

    public final void Z0(boolean z, boolean z2) {
        i6c i6cVar;
        t6c t6cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (!z && this.O0) {
            z = true;
        }
        this.O0 = false;
        e6c e6cVar = this.s;
        long j = this.a;
        ArrayList l = e6cVar.l(j);
        if (l != null) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            t6c t6cVar2 = null;
            if (bjc.w(kh7.s1(this.currentAccount).X1(Long.valueOf(-j))) && this.v0) {
                arrayList.add(new x6c(3, null));
            }
            for (int i = 0; i < l.size(); i++) {
                HashSet hashSet = this.B0;
                if (hashSet == null || !hashSet.contains(Integer.valueOf(((TLRPC.TL_forumTopic) l.get(i)).id))) {
                    arrayList.add(new x6c(0, (TLRPC.TL_forumTopic) l.get(i)));
                }
            }
            if (!arrayList.isEmpty() && !e6cVar.e(j) && this.W0) {
                arrayList.add(new x6c(1, null));
            }
            int size2 = arrayList.size();
            if (this.fragmentBeginToShow && z2 && size2 > size) {
                this.L0.b(size + 4);
                z = false;
            }
            this.y = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                x6c x6cVar = (x6c) arrayList.get(i2);
                if (x6cVar != null && (tL_forumTopic = x6cVar.c) != null && tL_forumTopic.hidden) {
                    this.y++;
                }
            }
            r6c r6cVar = this.O;
            if (r6cVar != null) {
                de9 itemAnimator = r6cVar.getItemAnimator();
                if (z) {
                    t6cVar = this.J0;
                } else {
                    t6cVar = null;
                }
                if (itemAnimator != t6cVar) {
                    r6c r6cVar2 = this.O;
                    if (z) {
                        t6cVar2 = this.J0;
                    }
                    r6cVar2.setItemAnimator(t6cVar2);
                }
            }
            w6c w6cVar = this.r;
            if (w6cVar != null) {
                w6cVar.E(arrayList2, arrayList);
            }
            if ((this.D0 || size == 0) && (i6cVar = this.G) != null) {
                i6cVar.g1(0, 0);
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
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.v8));
        hashSet.add(Integer.valueOf(lvb.s8));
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
        zo5 zo5Var;
        zo5 zo5Var2;
        rl3 rl3Var = this.N0;
        if (rl3Var != null && rl3Var.X) {
            i = pl.M(72.0f);
        } else {
            i = 0;
        }
        this.f1 = i;
        rl3 rl3Var2 = this.N0;
        if (rl3Var2 != null && rl3Var2.X) {
            i2 = pl.M(64.0f);
        } else {
            i2 = 0;
        }
        this.g1 = i2;
        n6c n6cVar = new n6c(this, context);
        this.d = n6cVar;
        this.fragmentView = n6cVar;
        jwb.h(lvb.d6, getResourceProvider(), n6cVar);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setClipContent(true);
        a aVar = this.actionBar;
        if ((!pl.Q1() || ((zo5Var2 = this.parentLayout) != null && ((ActionBarLayout) zo5Var2).b)) && !this.inPreviewMode) {
            z = true;
        } else {
            z = false;
        }
        aVar.setOccupyStatusBar(z);
        if (this.inPreviewMode) {
            this.actionBar.setBackgroundColor(0);
            this.actionBar.setInterceptTouches(false);
        }
        this.actionBar.setBackButtonDrawable(new ee0(false));
        this.actionBar.setActionBarMenuOnItemClick(new q6c(this, context));
        this.actionBar.setOnClickListener(new View.OnClickListener(this) {
            public final f7c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                s7 s7Var;
                byte b2 = r2;
                f7c f7cVar = this.b;
                switch (b2) {
                    case 0:
                        if (!f7cVar.t0) {
                            f7cVar.L0(false);
                            return;
                        }
                        return;
                    case 1:
                        f7cVar.getMessagesController().f2(-f7cVar.a, null, f7cVar.f());
                        f7cVar.S0(false);
                        return;
                    case 2:
                        f7cVar.finishPreviewFragment();
                        return;
                    case 3:
                        rl3 rl3Var3 = f7cVar.N0;
                        if (rl3Var3 != null && (s7Var = rl3Var3.k0) != null) {
                            s7Var.performClick();
                            return;
                        }
                        return;
                    default:
                        f7cVar.presentFragment(k5c.f0(f7cVar.a, 0L));
                        return;
                }
            }
        });
        r6 w = this.actionBar.w();
        if (this.N0 != null) {
            s7 a = w.a(0, 2131232510);
            this.q0 = a;
            a.setOnClickListener(new View.OnClickListener(this) {
                public final f7c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    s7 s7Var;
                    byte b2 = r2;
                    f7c f7cVar = this.b;
                    switch (b2) {
                        case 0:
                            if (!f7cVar.t0) {
                                f7cVar.L0(false);
                                return;
                            }
                            return;
                        case 1:
                            f7cVar.getMessagesController().f2(-f7cVar.a, null, f7cVar.f());
                            f7cVar.S0(false);
                            return;
                        case 2:
                            f7cVar.finishPreviewFragment();
                            return;
                        case 3:
                            rl3 rl3Var3 = f7cVar.N0;
                            if (rl3Var3 != null && (s7Var = rl3Var3.k0) != null) {
                                s7Var.performClick();
                                return;
                            }
                            return;
                        default:
                            f7cVar.presentFragment(k5c.f0(f7cVar.a, 0L));
                            return;
                    }
                }
            });
        } else {
            s7 a2 = w.a(0, 2131232510);
            this.q0 = a2;
            a2.N();
            a2.K(new p20(this, (byte) 25));
            this.q0.setSearchPaddingStart(56);
            this.q0.setSearchFieldHint(ag6.M0(2131745508, null));
            EditTextBoldCursor searchField = this.q0.getSearchField();
            jwb.X(searchField, lvb.G6, getResourceProvider());
            jwb.D(searchField, lvb.Jj, getResourceProvider());
            jwb.v(searchField, lvb.Ne, getResourceProvider());
        }
        s7 b2 = w.b(0, 2131231250, null);
        this.r0 = b2;
        b2.setContentDescription(ag6.M0(2131754834, null));
        this.r0.e(1, 2131232121, ag6.M0(2131743600, null));
        this.S = this.r0.e(2, 2131232053, ag6.M0(2131754394, null));
        s7 s7Var = this.r0;
        this.U = s7Var.d(14, 0, new u89(2131623944, pl.M(24.0f), pl.M(24.0f)), ag6.M0(2131753570, null), true, false, s7Var.n0);
        this.R = this.r0.e(3, 2131232413, ag6.M0(2131751659, null));
        this.V = this.r0.e(15, 2131232341, ag6.M0(2131745902, null));
        this.T = this.r0.d(11, 2131232203, null, ag6.M0(2131748733, null), true, false, null);
        t92 t92Var = new t92(context, this, false, this.resourceProvider);
        this.f = t92Var;
        t92Var.getAvatarImageView().setRoundRadius(pl.M(16.0f));
        t92 t92Var2 = this.f;
        if ((!pl.Q1() || ((zo5Var = this.parentLayout) != null && ((ActionBarLayout) zo5Var).b)) && !this.inPreviewMode) {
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
        this.actionBar.addView(this.f, 0, j0f.d(-2, -1.0f, 51, 56.0f, 0.0f, 86.0f, 0.0f));
        if (!this.u0) {
            this.f.getAvatarImageView().setOnClickListener(new g6(this, (byte) 17));
        }
        this.O = new r6c(this, context);
        pqc pqcVar = new pqc(this.d);
        ViewGroup viewGroup = this.d;
        jm0 jm0Var = this.m1;
        jm0Var.h = pqcVar;
        jm0Var.i = viewGroup;
        r6c r6cVar = this.O;
        rl3 rl3Var3 = this.N0;
        if (rl3Var3 != null) {
            viewGroup = (ViewGroup) rl3Var3.getFragmentView();
        }
        r6c r6cVar2 = this.O;
        Objects.requireNonNull(r6cVar2);
        this.n1 = new cpc(r6cVar, viewGroup, new kg5(r6cVar2, (byte) 2));
        this.O.H0(new rr4(this, (byte) 6));
        SpannableString spannableString = new SpannableString("#");
        sr4 d = tr4.d(getParentActivity(), 0.85f, -1, false);
        d.setBounds(0, pl.M(2.0f), pl.M(16.0f), pl.M(18.0f));
        spannableString.setSpan(new ImageSpan(d, 2), 0, 1, 33);
        vj3 vj3Var = new vj3(this, pl.I2(ag6.M0(2131754714, null), spannableString, "#"), pl.I2(ag6.M0(2131754716, null), spannableString, "#"));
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
        t6c t6cVar = new t6c(this);
        this.O.setHideIfEmpty(false);
        t6cVar.m = false;
        t6cVar.C = false;
        r6c r6cVar3 = this.O;
        this.J0 = t6cVar;
        r6cVar3.setItemAnimator(t6cVar);
        this.O.setOnScrollListener(new u6c(this, (byte) 0));
        r6c r6cVar4 = this.O;
        r6cVar4.X1 = true;
        r6cVar4.Y1 = false;
        yc9 yc9Var = new yc9(r6cVar4, true);
        this.L0 = yc9Var;
        this.O.setItemsEnterAnimator(yc9Var);
        this.O.setOnItemClickListener(new la9(this, (byte) 24));
        this.O.setOnItemLongClickListener(new g6c(this));
        this.O.setOnScrollListener(new u6c(this, (byte) 1));
        r6c r6cVar5 = this.O;
        i6c i6cVar = new i6c(this);
        this.G = i6cVar;
        r6cVar5.setLayoutManager(i6cVar);
        this.O.setAdapter(this.r);
        this.O.setClipToPadding(false);
        this.O.j(new j6c(this));
        e7c e7cVar = new e7c(this);
        this.Q = e7cVar;
        k6c k6cVar = new k6c(this, e7cVar);
        this.P = k6cVar;
        k6cVar.h(this.O);
        this.d.addView(this.O, j0f.c(-1.0f, -1));
        ((ViewGroup.MarginLayoutParams) this.O.getLayoutParams()).topMargin = -pl.M(100.0f);
        at4 at4Var = new at4(this.resourceProvider, getParentActivity(), false);
        this.h = at4Var;
        this.d.addView(at4Var, at4.b());
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final f7c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                s7 s7Var2;
                byte b22 = r2;
                f7c f7cVar = this.b;
                switch (b22) {
                    case 0:
                        if (!f7cVar.t0) {
                            f7cVar.L0(false);
                            return;
                        }
                        return;
                    case 1:
                        f7cVar.getMessagesController().f2(-f7cVar.a, null, f7cVar.f());
                        f7cVar.S0(false);
                        return;
                    case 2:
                        f7cVar.finishPreviewFragment();
                        return;
                    case 3:
                        rl3 rl3Var32 = f7cVar.N0;
                        if (rl3Var32 != null && (s7Var2 = rl3Var32.k0) != null) {
                            s7Var2.performClick();
                            return;
                        }
                        return;
                    default:
                        f7cVar.presentFragment(k5c.f0(f7cVar.a, 0L));
                        return;
                }
            }
        });
        this.h.c.setImageResource(2131231272);
        this.h.c.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.h.c.setPadding(pl.M(12.0f), pl.M(12.0f), pl.M(12.0f), pl.M(12.0f));
        this.h.setContentDescription(ag6.M0(2131751659, null));
        vn4 vn4Var = new vn4(context, null);
        vn4Var.setViewType(24);
        vn4Var.setVisibility(8);
        vn4Var.x = true;
        i5c i5cVar = new i5c(context, (byte) 1);
        TextView textView = new TextView(context);
        i5cVar.d = textView;
        if (ag6.a0) {
            spannableStringBuilder = new SpannableStringBuilder("  ");
            spannableStringBuilder.setSpan(new no2(2131230877, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) ag6.M0(2131743853, null));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(ag6.M0(2131743853, null));
            spannableStringBuilder.append((CharSequence) "  ");
            spannableStringBuilder.setSpan(new no2(2131230875, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        }
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setLayerType(2, null);
        jwb.X(textView, lvb.y6, getResourceProvider());
        boolean z5 = ag6.a0;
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
        i5cVar.addView(textView, j0f.d(-2, -2.0f, 81, f, 0.0f, f2, 32.0f));
        this.n = i5cVar;
        textView.setAlpha(0.0f);
        p42 p42Var = new p42(this, context, vn4Var);
        this.E0 = p42Var;
        try {
            p42Var.b.getImageReceiver().M(2);
        } catch (Exception unused) {
        }
        this.E0.e(this.K0, this.fragmentBeginToShow);
        this.E0.d.setText(ag6.M0(2131747816, null));
        Y0();
        this.n.addView(vn4Var);
        this.n.addView(this.E0);
        this.d.addView(this.n);
        this.O.setEmptyView(this.n);
        this.p0 = new yx8(context, (byte) 18);
        nhc nhcVar = new nhc(context);
        this.M = nhcVar;
        this.p0.addView(nhcVar);
        this.d.addView(this.p0, j0f.e(-1, 51, 80));
        this.M.setOnClickListener(new l6c(this));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.o0 = radialProgressView;
        radialProgressView.setSize(pl.M(22.0f));
        this.o0.setVisibility(4);
        this.p0.addView(this.o0, j0f.e(30, 30, 17));
        ImageView imageView = new ImageView(context);
        this.X0 = imageView;
        imageView.setImageResource(2131231990);
        this.X0.setContentDescription(ag6.M0(2131751998, null));
        ImageView imageView2 = this.X0;
        int i3 = lvb.Ue;
        imageView2.setBackground(dvb.c(null, dvb.b(getThemedColor(i3))));
        jwb.s(this.X0, i3, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        this.X0.setScaleType(ImageView.ScaleType.CENTER);
        this.p0.addView(this.X0, j0f.d(36, 36.0f, 53, 0.0f, 6.0f, 2.0f, 0.0f));
        this.X0.setOnClickListener(new View.OnClickListener(this) {
            public final f7c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                s7 s7Var2;
                byte b22 = r2;
                f7c f7cVar = this.b;
                switch (b22) {
                    case 0:
                        if (!f7cVar.t0) {
                            f7cVar.L0(false);
                            return;
                        }
                        return;
                    case 1:
                        f7cVar.getMessagesController().f2(-f7cVar.a, null, f7cVar.f());
                        f7cVar.S0(false);
                        return;
                    case 2:
                        f7cVar.finishPreviewFragment();
                        return;
                    case 3:
                        rl3 rl3Var32 = f7cVar.N0;
                        if (rl3Var32 != null && (s7Var2 = rl3Var32.k0) != null) {
                            s7Var2.performClick();
                            return;
                        }
                        return;
                    default:
                        f7cVar.presentFragment(k5c.f0(f7cVar.a, 0L));
                        return;
                }
            }
        });
        this.X0.setVisibility(8);
        S0(false);
        qfb qfbVar = new qfb((byte) 4, context, this);
        this.e = qfbVar;
        if (this.N0 == null) {
            this.d.addView(qfbVar, j0f.e(-1, -1, 119));
        }
        b7c b7cVar = new b7c(this, context);
        this.s0 = b7cVar;
        b7cVar.setVisibility(8);
        this.e.addView(this.s0, j0f.d(-1, -1.0f, 119, 0.0f, 44.0f, 0.0f, 0.0f));
        b7c b7cVar2 = this.s0;
        int i4 = lvb.d6;
        jwb.h(i4, getResourceProvider(), b7cVar2);
        this.actionBar.setDrawBlurBackground(this.d);
        getMessagesStorage().F0(this.a, true, null, true, false, 0);
        ul3 ul3Var = new ul3(context);
        this.V0 = ul3Var;
        ul3Var.setPadding(pl.M(11.0f), pl.M(21.0f), pl.M(11.0f), pl.M(21.0f));
        hm0 c = jm0Var.c(this.V0, x1e.n(this.resourceProvider), false);
        xq8.r(c, pl.M(24.0f), 7.0f);
        this.V0.setBlurredBackground(c);
        this.V0.setOnAnimatedHeightChangedListener(new rr4(this, (byte) 1));
        this.d.addView(this.V0, j0f.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
        TLRPC.Chat f3 = f();
        if (f3 != null) {
            q02 q02Var = new q02(this, f3);
            this.S0 = q02Var;
            this.V0.addView(q02Var.b(), j0f.o(-1, 40));
            this.V0.i(3, this.S0.b());
            this.V0.h(this.S0.b());
            q02 q02Var2 = this.S0;
            q02Var2.m = new g6c(this);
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
            z91 z91Var = new z91(this, context, this);
            this.H0 = z91Var;
            this.G0.addView(z91Var);
            this.V0.setCallFragmentContextView(this.H0);
        }
        FrameLayout.LayoutParams c2 = j0f.c(-2.0f, -1);
        if (this.inPreviewMode) {
            c2.topMargin = pl.m;
        }
        if (!isInPreviewMode()) {
            this.d.addView(this.actionBar, c2);
        }
        z0();
        fx8 fx8Var = new fx8((byte) 14, context, this);
        this.Q0 = fx8Var;
        fx8Var.setForeground(new ColorDrawable(mo2.o(getThemedColor(i4), 100)));
        this.Q0.setFocusable(false);
        this.Q0.setImportantForAccessibility(2);
        this.Q0.setOnClickListener(new View.OnClickListener(this) {
            public final f7c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                s7 s7Var2;
                byte b22 = r2;
                f7c f7cVar = this.b;
                switch (b22) {
                    case 0:
                        if (!f7cVar.t0) {
                            f7cVar.L0(false);
                            return;
                        }
                        return;
                    case 1:
                        f7cVar.getMessagesController().f2(-f7cVar.a, null, f7cVar.f());
                        f7cVar.S0(false);
                        return;
                    case 2:
                        f7cVar.finishPreviewFragment();
                        return;
                    case 3:
                        rl3 rl3Var32 = f7cVar.N0;
                        if (rl3Var32 != null && (s7Var2 = rl3Var32.k0) != null) {
                            s7Var2.performClick();
                            return;
                        }
                        return;
                    default:
                        f7cVar.presentFragment(k5c.f0(f7cVar.a, 0L));
                        return;
                }
            }
        });
        this.Q0.setFitsSystemWindows(true);
        this.W = true;
        if (this.inPreviewMode && pl.Q1()) {
            Iterator it = getParentLayout().getFragmentStack().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e eVar = (e) it.next();
                if (eVar instanceof rl3) {
                    rl3 rl3Var4 = (rl3) eVar;
                    if (rl3Var4.J3()) {
                        zj7 zj7Var = rl3Var4.r2;
                        if (zj7Var.a == j) {
                            this.R0 = zj7Var.b;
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
            getMessagesController().G0().a(j, new pw9(this, (byte) 21));
        }
        View view = this.fragmentView;
        g6c g6cVar = new g6c(this);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(view, g6cVar);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        int i3 = rt7.V;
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
        } else if (i == rt7.A5) {
            S0(false);
        } else if (i == rt7.s3) {
            if (j == (-((Long) objArr[2]).longValue())) {
                this.Y = (TL_stories.TL_premium_boostsStatus) objArr[0];
            }
        } else if (i == rt7.v5) {
            if (j == ((Long) objArr[0]).longValue()) {
                Z0(false, true);
                if (objArr.length > 1 && ((Boolean) objArr[1]).booleanValue()) {
                    z0();
                }
                B0();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = kh7.u5;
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
        } else if (i == rt7.r) {
            Z0(false, false);
        } else if (i == rt7.x2) {
            Long l = (Long) objArr[0];
            if (j == l.longValue()) {
                this.I0 = getMessagesController().g1(l.longValue(), false, null);
                z91 z91Var = this.H0;
                if (z91Var != null) {
                    z91Var.a(!this.fragmentBeginToShow);
                }
                A0(false);
            }
        } else if (i == rt7.h0) {
            Z0(false, false);
            S0(true);
        } else if (i != rt7.w5 && i == rt7.s) {
            removeSelfFromStack(true);
        }
        if (i == rt7.j0 && getParentActivity() != null && this.inPreviewMode && pl.Q1()) {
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
        b7c b7cVar = this.s0;
        if (b7cVar != null && b7cVar.a0 != null) {
            int i = q95.h;
        }
        return arrayList;
    }

    @Override
    public final TLRPC.User h() {
        return null;
    }

    @Override
    public final boolean isLightStatusBar() {
        int i;
        if (this.t0) {
            i = lvb.d6;
        } else {
            i = lvb.s8;
        }
        int themedColor = getThemedColor(i);
        if (this.actionBar.C()) {
            themedColor = getThemedColor(lvb.w8);
        }
        if (mo2.h(themedColor) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final k35 j() {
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
        kh7 messagesController = getMessagesController();
        long j = this.a;
        messagesController.e3(0, j, true);
        long j2 = -j;
        this.e1 = getMessagesController().C4(j2);
        rt7.f(this.currentAccount).b(this, rt7.A5);
        rt7.f(this.currentAccount).b(this, rt7.s3);
        rt7.f(this.currentAccount).b(this, rt7.V);
        rt7.f(this.currentAccount).b(this, rt7.v5);
        rt7.f(this.currentAccount).b(this, 2);
        rt7.f(this.currentAccount).b(this, rt7.r);
        rt7.f(this.currentAccount).b(this, rt7.x2);
        rt7.f(this.currentAccount).b(this, rt7.h0);
        rt7.f(this.currentAccount).b(this, rt7.w5);
        rt7.f(this.currentAccount).b(this, rt7.s);
        rt7.f(this.currentAccount).b(this, rt7.j0);
        Z0(false, false);
        g8a.s(this.currentAccount);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        if (ne2.T(M0)) {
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
        rt7.f(this.currentAccount).n(this, rt7.A5);
        rt7.f(this.currentAccount).n(this, rt7.s3);
        rt7.f(this.currentAccount).n(this, rt7.V);
        rt7.f(this.currentAccount).n(this, rt7.v5);
        rt7.f(this.currentAccount).n(this, 2);
        rt7.f(this.currentAccount).n(this, rt7.r);
        rt7.f(this.currentAccount).n(this, rt7.x2);
        rt7.f(this.currentAccount).n(this, rt7.h0);
        rt7.f(this.currentAccount).n(this, rt7.w5);
        rt7.f(this.currentAccount).n(this, rt7.s);
        rt7.f(this.currentAccount).n(this, rt7.j0);
        kh7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (ne2.T(M0)) {
            getMessagesController().k5(M0, this.classGuid, true, null);
        }
        super.onFragmentDestroy();
        if (this.e1) {
            this.e1 = false;
            getMessagesController().m4(-j);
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
        e6c e6cVar = getMessagesController().j4;
        LongSparseIntArray longSparseIntArray = e6cVar.r;
        long j = this.a;
        longSparseIntArray.put(j, longSparseIntArray.get(j, 0) + 1);
        e6cVar.y(j, true);
        this.H = false;
        pl.X3(this.O);
        this.H = true;
        setBulletinDelegate(new ty(this, (byte) 22));
        if (this.inPreviewMode && !getMessagesController().v2(-j)) {
            finishFragment();
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        if (tla.o() != 0 && this.U0) {
            P0(f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        int b;
        super.onThemeColorsChanged();
        h35 h35Var = this.l1;
        if (h35Var != null) {
            h35Var.a(getThemedColor(lvb.d6));
        }
        if (this.X0 != null && (b = dvb.b(getThemedColor(lvb.Ue))) != this.r1) {
            this.r1 = b;
            lvb.F1(this.X0.getBackground(), b, true);
        }
        for (int i = 0; i < 2; i++) {
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(lvb.G8), true);
            this.actionBar.N(getThemedColor(lvb.E8), false, true);
            this.actionBar.N(getThemedColor(lvb.F8), true, true);
            this.actionBar.O(getThemedColor(lvb.I5), true);
        }
        fx8 fx8Var = this.Q0;
        if (fx8Var != null && (fx8Var.getForeground() instanceof ColorDrawable)) {
            ((ColorDrawable) this.Q0.getForeground()).setColor(mo2.o(getThemedColor(lvb.d6), 100));
        }
        T0();
        try {
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setActionModeColor(getThemedColor(lvb.d6));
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
                numberTextView.setTextColor(getThemedColor(lvb.y8));
            }
            s7 s7Var = this.q0;
            if (s7Var != null && s7Var.getSearchField() != null) {
                this.q0.getSearchField().setCursorColor(getThemedColor(lvb.Ne));
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        jk3 jk3Var;
        fx8 fx8Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (fx8Var = this.Q0) != null) {
            if (fx8Var.getParent() != null) {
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
        fx8 fx8Var = this.Q0;
        if (fx8Var != null && fx8Var.getVisibility() == 0) {
            fx8 fx8Var2 = this.Q0;
            if (z) {
                fx8Var2.setAlpha(1.0f - f);
            } else {
                fx8Var2.setAlpha(f);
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
            s7 s7Var = this.q0;
            if (s7Var != null) {
                s7Var.setAlpha(f);
            }
            this.actionBar.getBackButton().setAlpha(f);
        }
    }

    @Override
    public final void setPreviewReplaceProgress(float f) {
        t92 t92Var = this.f;
        if (t92Var != null) {
            t92Var.setAlpha(f);
            this.f.setTranslationX((1.0f - f) * pl.M(40.0f));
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
            lqc k = this.s0.k(8, false);
            this.b1 = k;
            if (this.N0 != null) {
                jwb.h(lvb.d6, getResourceProvider(), k);
            }
            this.e.addView(this.b1, j0f.c(44.0f, -1));
        }
        float f2 = this.X;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.Z0 = ValueAnimator.ofFloat(f2, f);
        pl.V3(this.s0, false, 1.0f, true, true);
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
        this.Z0.addUpdateListener(new wwb(this, (byte) 6));
        this.s0.setVisibility(0);
        if (!z) {
            this.r0.setVisibility(0);
        } else {
            pl.X2(getParentActivity(), this.classGuid);
            U0(false);
        }
        this.Z0.addListener(new p6c(this, z, (byte) 0));
        this.Z0.setDuration(200L);
        this.Z0.setInterpolator(j63.f);
        this.Z0.start();
        rt7.e().k(rt7.w4, Boolean.TRUE);
    }

    public final void y0() {
        ws3 ws3Var;
        View view;
        a aVar;
        float f;
        int i;
        if (Build.VERSION.SDK_INT >= 31 && (ws3Var = this.i1) != null) {
            int M = pl.M(48.0f);
            int M2 = pl.M(48.0f) + ((int) this.V0.c(pl.M(14.0f)));
            rl3 rl3Var = this.N0;
            if (rl3Var != null) {
                view = rl3Var.fragmentView;
                aVar = rl3Var.getActionBar();
            } else {
                view = this.fragmentView;
                aVar = this.actionBar;
            }
            int measuredHeight = (view.getMeasuredHeight() - this.h1) - pl.M(8.0f);
            this.p1.set(0.0f, -M, view.getMeasuredWidth(), aVar.getMeasuredHeight() + M + M2);
            RectF rectF = this.q1;
            rectF.set(0.0f, measuredHeight - pl.M(56.0f), view.getMeasuredWidth(), measuredHeight);
            if (rc6.e(262144)) {
                f = 0.0f;
            } else {
                f = -pl.M(48.0f);
            }
            rectF.inset(0.0f, f);
            if (this.N0 != null) {
                i = 2;
            } else {
                i = 1;
            }
            ws3Var.g(i, this.o1);
            ws3Var.e(this.n1, view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    public final void z0() {
        i6c i6cVar;
        e6c e6cVar = this.s;
        long j = this.a;
        if (!e6cVar.e(j) && (i6cVar = this.G) != null) {
            int M0 = i6cVar.M0();
            if (this.b.isEmpty() || M0 >= this.r.b() - 5) {
                e6cVar.o(j);
            }
            B0();
        }
    }

    @Override
    public final void G() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void k(int i, int i2, boolean z, int i3, boolean z2, int i4) {
    }
}
