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
public class t4c extends e implements gr7, yz1, km6 {
    public static final HashSet s1 = new HashSet();
    public boolean A0;
    public HashSet B0;
    public boolean C0;
    public boolean D0;
    public byte E;
    public c42 E0;
    public boolean F;
    public j4c F0;
    public w3c G;
    public FrameLayout G0;
    public boolean H;
    public m91 H0;
    public boolean I;
    public yd2 I0;
    public boolean J;
    public h4c J0;
    public TLRPC.ChatFull K;
    public boolean K0;
    public boolean L;
    public ua9 L0;
    public yec M;
    public yk3 M0;
    public boolean N;
    public yk3 N0;
    public f4c O;
    public boolean O0;
    public y3c P;
    public final on P0;
    public s4c Q;
    public ev8 Q0;
    public a8 R;
    public long R0;
    public a8 S;
    public d02 S0;
    public a8 T;
    public float T0;
    public a8 U;
    public boolean U0;
    public a8 V;
    public bl3 V0;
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
    public tnc b1;
    public int c;
    public boolean c0;
    public boolean c1;
    public b4c d;
    public NumberTextView d0;
    public q4c d1;
    public edb e;
    public r7 e0;
    public boolean e1;
    public g92 f;
    public r7 f0;
    public int f1;
    public r7 g0;
    public int g1;
    public xr4 h;
    public r7 h0;
    public int h1;
    public r7 i0;
    public final as3 i1;
    public r7 j0;
    public final g25 j1;
    public a8 k0;
    public final g25 k1;
    public a8 l0;
    public final d25 l1;
    public a8 m0;
    public final wl0 m1;
    public w2c n;
    public r7 n0;
    public lmc n1;
    public RadialProgressView o0;
    public final ArrayList o1;
    public xv8 p0;
    public final RectF p1;
    public r7 q0;
    public final RectF q1;
    public final k4c r;
    public r7 r0;
    public int r1;
    public final s3c s;
    public p4c s0;
    public boolean t0;
    public final boolean u0;
    public final boolean v0;
    public u4c w;
    public final boolean w0;
    public cj3 x;
    public final boolean x0;
    public int y;
    public final boolean y0;
    public String z0;

    public t4c(Bundle bundle) {
        super(bundle);
        this.b = new ArrayList();
        this.r = new k4c(this);
        this.y = 0;
        this.F = true;
        this.H = true;
        this.W = true;
        this.X = 0.0f;
        this.b0 = new HashSet();
        this.C0 = false;
        this.P0 = new on(new int[]{kr7.t5});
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
        this.W0 = !rw6.w("topics_end_reached_", j, getUserConfig().j(), false);
        d25 d25Var = new d25();
        this.l1 = d25Var;
        d25Var.a(getThemedColor(zsb.d6));
        if (Build.VERSION.SDK_INT >= 31) {
            this.i1 = new as3(false);
            this.j1 = new g25(null);
            g25 g25Var = new g25(null);
            this.k1 = g25Var;
            wl0 wl0Var = new wl0(g25Var, g25Var, g25Var);
            this.m1 = wl0Var;
            wl0Var.k = true;
            return;
        }
        this.i1 = null;
        this.j1 = null;
        this.k1 = null;
        this.m1 = new wl0(d25Var, d25Var, d25Var);
    }

    public static e E0(fg7 fg7Var, ui7 ui7Var, Bundle bundle) {
        long j = bundle.getLong("chat_id");
        if (j != 0) {
            TLRPC.Dialog S0 = fg7Var.S0(-j);
            if (S0 != null && S0.view_forum_as_messages) {
                return new ov1(bundle);
            }
            TLRPC.ChatFull N0 = fg7Var.N0(j);
            if (N0 == null) {
                N0 = ui7Var.F0(j, true, new CountDownLatch(1), false, false, 0);
            }
            if (N0 != null && N0.view_forum_as_messages) {
                return new ov1(bundle);
            }
        }
        return new t4c(bundle);
    }

    public static e F0(LaunchActivity launchActivity, Bundle bundle) {
        return E0(fg7.s1(launchActivity.P), ui7.a0(launchActivity.P), bundle);
    }

    public static void L0(defpackage.ov1 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t4c.L0(ov1):void");
    }

    public static int p0(t4c t4cVar) {
        return t4cVar.currentAccount;
    }

    @Override
    public final g25 A() {
        return this.k1;
    }

    public final void A0() {
        boolean z;
        s3c s3cVar = this.s;
        fl6 fl6Var = s3cVar.a;
        LongSparseIntArray longSparseIntArray = s3cVar.c;
        long j = this.a;
        if (longSparseIntArray.get(j, 0) == 1 && (fl6Var.f(j) == null || ((ArrayList) fl6Var.f(j)).isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        this.K0 = z;
        if (this.E0 != null) {
            ArrayList arrayList = this.b;
            if (arrayList.size() == 0 || (arrayList.size() == 1 && ((l4c) arrayList.get(0)).c != null && ((l4c) arrayList.get(0)).c.id == 1)) {
                this.E0.e(this.K0, this.fragmentBeginToShow);
            }
        }
        f4c f4cVar = this.O;
        if (f4cVar != null) {
            f4cVar.O0(f4cVar.C1());
        }
        T0(true);
    }

    public final void B0() {
        int i;
        float f;
        float f2;
        yk3 yk3Var = this.N0;
        float f3 = 0.0f;
        if (yk3Var != null) {
            int M = gl.M(14.0f);
            bl3 bl3Var = yk3Var.L1;
            if (bl3Var != null) {
                f = bl3Var.c(M);
            } else {
                f = 0.0f;
            }
            float f4 = f + 0.0f;
            bl3 bl3Var2 = this.V0;
            if (bl3Var2 != null) {
                float M2 = gl.M(7.0f);
                bl3 bl3Var3 = this.N0.L1;
                if (bl3Var3 != null) {
                    f2 = bl3Var3.getMetadata().c.a;
                } else {
                    f2 = 0.0f;
                }
                bl3Var2.setTranslationY(f4 - (f2 * M2));
                bl3 bl3Var4 = this.V0;
                int M3 = gl.M(14.0f);
                int M4 = gl.M(7.0f);
                bl3 bl3Var5 = this.N0.L1;
                if (bl3Var5 != null) {
                    f3 = bl3Var5.getMetadata().c.a;
                }
                f3 = bl3Var4.c(gl.V1(f3, M3, M4)) + f4;
            } else {
                f3 = f4;
            }
        } else {
            bl3 bl3Var6 = this.V0;
            if (bl3Var6 != null) {
                f3 = 0.0f + bl3Var6.c(gl.M(14.0f));
            }
        }
        int i2 = this.h1 + this.f1;
        if (this.W) {
            i = gl.M(51.0f);
        } else {
            i = 0;
        }
        this.O.setPadding(0, (int) f3, 0, i2 + i);
    }

    @Override
    public final sra C() {
        return this.d;
    }

    public final void C0() {
        this.b0.clear();
        this.actionBar.B();
        gl.W3(this.O);
        U0();
    }

    public final void D0(HashSet hashSet, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String J0 = ue6.J0(hashSet.size(), "DeleteTopics");
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = J0;
        ArrayList arrayList = new ArrayList(hashSet);
        if (hashSet.size() == 1) {
            hdVar.U = ue6.a0(null, null, 2131751455, this.s.f(this.a, ((Integer) arrayList.get(0)).intValue()).title);
        } else {
            hdVar.U = ue6.M0(2131751454, null);
        }
        alertDialog$Builder.j(ue6.M0(2131751555, null), new nt(this, hashSet, arrayList, runnable, (byte) 26));
        alertDialog$Builder.g(ue6.M0(2131752562, null), new nmb((byte) 14));
        hdVar.show();
        TextView textView = (TextView) hdVar.c(-1);
        if (textView != null) {
            xtb.X(textView, zsb.q7, getResourceProvider());
        }
    }

    public final void G0(boolean z, boolean z2) {
        boolean z3 = true;
        this.h.e(!z, (this.fragmentBeginToShow && z2) ? false : false);
    }

    public final void H0(View view) {
        long j;
        if (getParentLayout() != null && !((ActionBarLayout) getParentLayout()).w() && (view instanceof q4c)) {
            TLRPC.TL_forumTopic tL_forumTopic = ((q4c) view).O;
            fg7 messagesController = getMessagesController();
            long j2 = this.a;
            long j3 = -j2;
            boolean B2 = messagesController.B2(j3);
            if (tL_forumTopic == null) {
                j = 0;
            } else if (B2) {
                j = bh3.n(tL_forumTopic.from_id);
            } else {
                j = tL_forumTopic.id;
            }
            if (this.u0) {
                u4c u4cVar = this.w;
                if (u4cVar != null) {
                    w4c w4cVar = u4cVar.a;
                    Bundle bundle = new Bundle();
                    z4c z4cVar = w4cVar.a;
                    bundle.putLong("dialog_id", z4cVar.c);
                    bundle.putLong("topic_id", tL_forumTopic.id);
                    bundle.putBoolean("exception", true);
                    oz8 oz8Var = new oz8(bundle, null);
                    oz8Var.s = new q1a(w4cVar, tL_forumTopic, (byte) 15);
                    z4cVar.presentFragment(oz8Var);
                }
                yk3 yk3Var = this.M0;
                if (yk3Var != null) {
                    yk3Var.j3(j3, j, true, this);
                }
            } else if (this.b0.size() > 0) {
                Q0(view);
            } else {
                if (this.inPreviewMode && gl.P1()) {
                    for (e eVar : getParentLayout().getFragmentStack()) {
                        if (eVar instanceof yk3) {
                            yk3 yk3Var2 = (yk3) eVar;
                            if (yk3Var2.I3()) {
                                ti7 ti7Var = yk3Var2.r2;
                                if (ti7Var.a == j3 && ti7Var.b == j) {
                                    return;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    this.R0 = j;
                    Y0(false, false);
                }
                qq4.n(this, j2, tL_forumTopic, 0);
            }
        }
    }

    public final boolean I0(View view, float f) {
        if (this.u0 || getParentLayout() == null || ((ActionBarLayout) getParentLayout()).w()) {
            return false;
        }
        if (!this.actionBar.C() && !gl.P1() && (view instanceof q4c)) {
            q4c q4cVar = (q4c) view;
            if (q4cVar.Z(f)) {
                P0(q4cVar);
                this.O.M0(true);
                this.O.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                return false;
            }
        }
        Q0(view);
        try {
            view.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        return true;
    }

    public final boolean J0(TLRPC.TL_error tL_error) {
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        SharedPreferences.Editor edit = fg7.s1(this.currentAccount).X3.edit();
        edit.putLong("dialog_join_requested_time_" + (-this.a), System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean V = ae2.V(f());
        int i = lz5.p1;
        lz5.z0(parentActivity, this, p31.b0(this), V);
        R0(true);
        return false;
    }

    @Override
    public final boolean K() {
        return false;
    }

    public final void K0(boolean z) {
        int i;
        TLRPC.Chat f;
        TLRPC.ChatPhoto chatPhoto;
        if (z && (f = f()) != null && ((chatPhoto = f.photo) == null || (chatPhoto instanceof TLRPC.TL_chatPhotoEmpty))) {
            z = false;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", this.a);
        ProfileActivity profileActivity = new ProfileActivity(bundle, this.f.getSharedMediaPreloader());
        profileActivity.q3(this.K);
        if (this.fragmentView.getMeasuredHeight() > this.fragmentView.getMeasuredWidth() && this.f.getAvatarImageView().getImageReceiver().C() && z) {
            i = 2;
        } else {
            i = 1;
        }
        profileActivity.x3(i);
        presentFragment(profileActivity);
    }

    @Override
    public final long M() {
        return 0L;
    }

    public final void M0(int i) {
        int i2;
        int i3;
        if (this.N != i) {
            this.N = i;
            yec yecVar = this.M;
            if (i == 0) {
                i2 = zsb.sf;
            } else {
                i2 = zsb.q7;
            }
            yecVar.setTextColorKey(i2);
            ImageView imageView = this.X0;
            if (i == 1) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            imageView.setVisibility(i3);
            R0(false);
        }
    }

    public final void N0(boolean z) {
        if (sja.o() == 0) {
            return;
        }
        b4c b4cVar = this.d;
        if (b4cVar != null) {
            if (z) {
                b4cVar.setLayerType(2, null);
                b4cVar.setClipChildren(false);
                b4cVar.setClipToPadding(false);
            } else {
                b4cVar.setLayerType(0, null);
                b4cVar.setClipChildren(true);
                b4cVar.setClipToPadding(true);
            }
        }
        this.d.requestLayout();
        this.actionBar.requestLayout();
    }

    public final void O0(float f) {
        if (sja.o() != 0) {
            this.T0 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            f4c f4cVar = this.O;
            if (f4cVar != null) {
                float B = rw6.B(1.0f, this.T0, 0.05f, 1.0f);
                f4cVar.setPivotX(0.0f);
                f4cVar.setPivotY(0.0f);
                f4cVar.setScaleX(B);
                f4cVar.setScaleY(B);
                this.actionBar.setPivotX(0.0f);
                this.actionBar.setPivotY(0.0f);
                this.actionBar.setScaleX(B);
                this.actionBar.setScaleY(B);
            }
        }
    }

    public final void P0(tg3 tg3Var) {
        boolean z;
        long j;
        try {
            tg3Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        ?? r3 = {new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232583, 1, getResourceProvider(), getParentActivity())};
        final TLRPC.TL_forumTopic tL_forumTopic = tg3Var.O;
        rd2 rd2Var = new rd2(getParentActivity(), this.currentAccount, r3[0].getSwipeBack(), false, new a4c(this, tL_forumTopic), getResourceProvider());
        int b = r3[0].b(rd2Var.f);
        rd2Var.o = true;
        long j2 = this.a;
        long j3 = -j2;
        rd2Var.e(j3, tL_forumTopic.id, null);
        if (ae2.y(15, f())) {
            a8 a8Var = new a8(getParentActivity(), true, false);
            if (tL_forumTopic.pinned) {
                a8Var.j(ue6.M0(2131751409, null), 2131232421, null);
            } else {
                a8Var.j(ue6.M0(2131751410, null), 2131232301, null);
            }
            a8Var.setMinimumWidth(160);
            z = false;
            a8Var.setOnClickListener(new View.OnClickListener(this) {
                public final t4c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    t4c t4cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            t4c t4cVar2 = this.b;
                            t4cVar2.D0 = true;
                            t4cVar2.O0 = true;
                            t4cVar2.s.t(t4cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, t4cVar2);
                            t4cVar2.finishPreviewFragment();
                            return;
                        case 1:
                            t4cVar.O0 = true;
                            t4cVar.s.z(tL_forumTopic2.id, t4cVar.a, !tL_forumTopic2.closed);
                            t4cVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            t4cVar.D0(hashSet, new oq4(t4cVar, (byte) 5));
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
            a8Var2.j(ue6.M0(2131743496, null), 2131232264, null);
        } else {
            a8Var2.j(ue6.M0(2131748060, null), 2131232420, null);
        }
        a8Var2.setMinimumWidth(160);
        a8Var2.setOnClickListener(new hf(this, tL_forumTopic, (Serializable) r3, b, (byte) 7));
        boolean z2 = false;
        r3[0].addView(a8Var2);
        if (ae2.i(this.currentAccount, f(), tL_forumTopic)) {
            a8 a8Var3 = new a8(getParentActivity(), false, false);
            if (tL_forumTopic.closed) {
                a8Var3.j(ue6.M0(2131745803, null), 2131232414, null);
            } else {
                a8Var3.j(ue6.M0(2131751996, null), 2131232412, null);
            }
            a8Var3.setMinimumWidth(160);
            a8Var3.setOnClickListener(new View.OnClickListener(this) {
                public final t4c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    t4c t4cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            t4c t4cVar2 = this.b;
                            t4cVar2.D0 = true;
                            t4cVar2.O0 = true;
                            t4cVar2.s.t(t4cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, t4cVar2);
                            t4cVar2.finishPreviewFragment();
                            return;
                        case 1:
                            t4cVar.O0 = true;
                            t4cVar.s.z(tL_forumTopic2.id, t4cVar.a, !tL_forumTopic2.closed);
                            t4cVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            t4cVar.D0(hashSet, new oq4(t4cVar, (byte) 5));
                            return;
                    }
                }
            });
            z2 = false;
            r3[0].addView(a8Var3);
        }
        if (ae2.e(this.currentAccount, f(), tL_forumTopic)) {
            a8 a8Var4 = new a8(getParentActivity(), z2, true);
            a8Var4.j(ue6.J0(1, "DeleteTopics"), 2131232116, null);
            a8Var4.c(zsb.q7, zsb.p7);
            a8Var4.setMinimumWidth(160);
            a8Var4.setOnClickListener(new View.OnClickListener(this) {
                public final t4c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    t4c t4cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            t4c t4cVar2 = this.b;
                            t4cVar2.D0 = true;
                            t4cVar2.O0 = true;
                            t4cVar2.s.t(t4cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, t4cVar2);
                            t4cVar2.finishPreviewFragment();
                            return;
                        case 1:
                            t4cVar.O0 = true;
                            t4cVar.s.z(tL_forumTopic2.id, t4cVar.a, !tL_forumTopic2.closed);
                            t4cVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            t4cVar.D0(hashSet, new oq4(t4cVar, (byte) 5));
                            return;
                    }
                }
            });
            r3[0].addView(a8Var4);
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
            this.parentLayout.getOverlayContainerView().addView(this.Q0, rxe.c(-1.0f, -1));
        }
        ov1 ov1Var = new ov1(rw6.k(j2, "chat_id"));
        TLRPC.TL_forumTopic tL_forumTopic2 = tg3Var.O;
        if (B2) {
            j = bh3.n(tL_forumTopic2.from_id);
        } else {
            j = tL_forumTopic2.id;
        }
        qq4.a(ov1Var, ti7.a(j3, j));
        presentFragmentAsPreviewWithMenu(ov1Var, r3[0]);
    }

    public final void Q0(android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t4c.Q0(android.view.View):void");
    }

    public final void R0(boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t4c.R0(boolean):void");
    }

    public final void S0() {
        RadialProgressView radialProgressView = this.o0;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgressColor(getThemedColor(zsb.sf));
        this.h.updateColors();
        xv8 xv8Var = this.p0;
        int i = zsb.d6;
        xv8Var.setBackgroundColor(getThemedColor(i));
        this.actionBar.setActionModeColor(getThemedColor(i));
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(getThemedColor(zsb.s8));
        }
        this.s0.setBackgroundColor(getThemedColor(i));
    }

    public final void T0(boolean z) {
        boolean z2;
        if (this.R == null) {
            return;
        }
        fg7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        int i = 0;
        if (!ae2.r0(getMessagesController().M0(Long.valueOf(j))) && ae2.w(15, M0) && !this.t0 && !this.u0 && !this.K0) {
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
        G0(!this.L, z);
    }

    public final void U0() {
        boolean z;
        if (ae2.y(15, f()) && !this.b0.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (this.c0 != z) {
            this.c0 = z;
            k4c k4cVar = this.r;
            k4cVar.l(0, k4cVar.b());
        }
    }

    public final void V0(float f) {
        this.X = f;
        W0();
        this.c1 = true;
        float f2 = 1.0f - f;
        this.f.getTitleTextView().setAlpha(f2);
        this.f.getSubtitleTextView().setAlpha(f2);
        tnc tncVar = this.b1;
        if (tncVar != null) {
            tncVar.setTranslationY((-gl.M(16.0f)) * f2);
            this.b1.setAlpha(f);
        }
        this.s0.setTranslationY((-gl.M(16.0f)) * f2);
        this.s0.setAlpha(f);
        if (isInPreviewMode()) {
            this.e.invalidate();
        }
        this.d.invalidate();
        this.O.setAlpha(f2);
        if (this.a1) {
            float A = nf4.A(1.0f, this.X, 0.02f, 0.98f);
            this.O.setScaleX(A);
            this.O.setScaleY(A);
        }
    }

    @Override
    public final boolean W(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void W0() {
        int themedColor = getThemedColor(zsb.v8);
        a aVar = this.actionBar;
        int i = zsb.y8;
        aVar.L(yn2.f(this.X, themedColor, getThemedColor(i)), false);
        this.actionBar.L(yn2.f(this.X, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.K(yn2.f(this.X, getThemedColor(zsb.t8), getThemedColor(zsb.z8)), false);
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(yn2.f(this.X, getThemedColor(zsb.s8), getThemedColor(zsb.d6)));
        }
    }

    public final void X0() {
        c42 c42Var = this.E0;
        if (c42Var != null && c42Var.e != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
            zn2 zn2Var = new zn2(2131231250, 0);
            zn2Var.c(gl.M(16.0f));
            spannableStringBuilder.setSpan(zn2Var, 0, 1, 0);
            if (ae2.y(15, f())) {
                this.E0.e.setText(gl.H2(gl.T2(ue6.M0(2131747859, null)), spannableStringBuilder, "%s"));
                return;
            }
            String M0 = ue6.M0(2131750427, null);
            TLRPC.TL_forumTopic f = getMessagesController().h4.f(this.a, 1L);
            if (f != null) {
                M0 = f.title;
            }
            this.E0.e.setText(gl.T2(ue6.a0("NoTopicsDescriptionUser", null, 2131747858, M0)));
        }
    }

    public final void Y0(boolean z, boolean z2) {
        w3c w3cVar;
        h4c h4cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (!z && this.O0) {
            z = true;
        }
        this.O0 = false;
        s3c s3cVar = this.s;
        long j = this.a;
        ArrayList l = s3cVar.l(j);
        if (l != null) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            h4c h4cVar2 = null;
            if (lgc.w(fg7.s1(this.currentAccount).X1(Long.valueOf(-j))) && this.v0) {
                arrayList.add(new l4c(3, null));
            }
            for (int i = 0; i < l.size(); i++) {
                HashSet hashSet = this.B0;
                if (hashSet == null || !hashSet.contains(Integer.valueOf(((TLRPC.TL_forumTopic) l.get(i)).id))) {
                    arrayList.add(new l4c(0, (TLRPC.TL_forumTopic) l.get(i)));
                }
            }
            if (!arrayList.isEmpty() && !s3cVar.e(j) && this.W0) {
                arrayList.add(new l4c(1, null));
            }
            int size2 = arrayList.size();
            if (this.fragmentBeginToShow && z2 && size2 > size) {
                this.L0.b(size + 4);
                z = false;
            }
            this.y = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                l4c l4cVar = (l4c) arrayList.get(i2);
                if (l4cVar != null && (tL_forumTopic = l4cVar.c) != null && tL_forumTopic.hidden) {
                    this.y++;
                }
            }
            f4c f4cVar = this.O;
            if (f4cVar != null) {
                dc9 itemAnimator = f4cVar.getItemAnimator();
                if (z) {
                    h4cVar = this.J0;
                } else {
                    h4cVar = null;
                }
                if (itemAnimator != h4cVar) {
                    f4c f4cVar2 = this.O;
                    if (z) {
                        h4cVar2 = this.J0;
                    }
                    f4cVar2.setItemAnimator(h4cVar2);
                }
            }
            k4c k4cVar = this.r;
            if (k4cVar != null) {
                k4cVar.E(arrayList2, arrayList);
            }
            if ((this.D0 || size == 0) && (w3cVar = this.G) != null) {
                w3cVar.g1(0, 0);
                this.D0 = false;
            }
        }
        A0();
        X0();
    }

    @Override
    public final long a() {
        return -this.a;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(zsb.t8));
        hashSet.add(Integer.valueOf(zsb.A8));
        hashSet.add(Integer.valueOf(zsb.v8));
        hashSet.add(Integer.valueOf(zsb.s8));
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
        wn5 wn5Var;
        wn5 wn5Var2;
        yk3 yk3Var = this.N0;
        if (yk3Var != null && yk3Var.X) {
            i = gl.M(72.0f);
        } else {
            i = 0;
        }
        this.f1 = i;
        yk3 yk3Var2 = this.N0;
        if (yk3Var2 != null && yk3Var2.X) {
            i2 = gl.M(64.0f);
        } else {
            i2 = 0;
        }
        this.g1 = i2;
        b4c b4cVar = new b4c(this, context);
        this.d = b4cVar;
        this.fragmentView = b4cVar;
        xtb.h(zsb.d6, getResourceProvider(), b4cVar);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setClipContent(true);
        a aVar = this.actionBar;
        if ((!gl.P1() || ((wn5Var2 = this.parentLayout) != null && ((ActionBarLayout) wn5Var2).b)) && !this.inPreviewMode) {
            z = true;
        } else {
            z = false;
        }
        aVar.setOccupyStatusBar(z);
        if (this.inPreviewMode) {
            this.actionBar.setBackgroundColor(0);
            this.actionBar.setInterceptTouches(false);
        }
        this.actionBar.setBackButtonDrawable(new qd0(false));
        this.actionBar.setActionBarMenuOnItemClick(new e4c(this, context));
        this.actionBar.setOnClickListener(new View.OnClickListener(this) {
            public final t4c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                r7 r7Var;
                byte b2 = r2;
                t4c t4cVar = this.b;
                switch (b2) {
                    case 0:
                        if (!t4cVar.t0) {
                            t4cVar.K0(false);
                            return;
                        }
                        return;
                    case 1:
                        t4cVar.getMessagesController().f2(-t4cVar.a, null, t4cVar.f());
                        t4cVar.R0(false);
                        return;
                    case 2:
                        t4cVar.finishPreviewFragment();
                        return;
                    case 3:
                        yk3 yk3Var3 = t4cVar.N0;
                        if (yk3Var3 != null && (r7Var = yk3Var3.k0) != null) {
                            r7Var.performClick();
                            return;
                        }
                        return;
                    default:
                        t4cVar.presentFragment(y2c.e0(t4cVar.a, 0L));
                        return;
                }
            }
        });
        r6 x = this.actionBar.x();
        if (this.N0 != null) {
            r7 a = x.a(0, 2131232505);
            this.q0 = a;
            a.setOnClickListener(new View.OnClickListener(this) {
                public final t4c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    r7 r7Var;
                    byte b2 = r2;
                    t4c t4cVar = this.b;
                    switch (b2) {
                        case 0:
                            if (!t4cVar.t0) {
                                t4cVar.K0(false);
                                return;
                            }
                            return;
                        case 1:
                            t4cVar.getMessagesController().f2(-t4cVar.a, null, t4cVar.f());
                            t4cVar.R0(false);
                            return;
                        case 2:
                            t4cVar.finishPreviewFragment();
                            return;
                        case 3:
                            yk3 yk3Var3 = t4cVar.N0;
                            if (yk3Var3 != null && (r7Var = yk3Var3.k0) != null) {
                                r7Var.performClick();
                                return;
                            }
                            return;
                        default:
                            t4cVar.presentFragment(y2c.e0(t4cVar.a, 0L));
                            return;
                    }
                }
            });
        } else {
            r7 a2 = x.a(0, 2131232505);
            this.q0 = a2;
            a2.N();
            a2.K(new b20(this, (byte) 24));
            this.q0.setSearchPaddingStart(56);
            this.q0.setSearchFieldHint(ue6.M0(2131745556, null));
            EditTextBoldCursor searchField = this.q0.getSearchField();
            xtb.X(searchField, zsb.G6, getResourceProvider());
            xtb.D(searchField, zsb.Jj, getResourceProvider());
            xtb.v(searchField, zsb.Ne, getResourceProvider());
        }
        r7 b2 = x.b(0, 2131231250, null);
        this.r0 = b2;
        b2.setContentDescription(ue6.M0(2131754834, null));
        this.r0.e(1, 2131232121, ue6.M0(2131743651, null));
        this.S = this.r0.e(2, 2131232053, ue6.M0(2131754394, null));
        r7 r7Var = this.r0;
        this.U = r7Var.d(14, 0, new o69(2131623944, gl.M(24.0f), gl.M(24.0f)), ue6.M0(2131753570, null), true, false, r7Var.n0);
        this.R = this.r0.e(3, 2131232413, ue6.M0(2131751659, null));
        this.V = this.r0.e(15, 2131232341, ue6.M0(2131745949, null));
        this.T = this.r0.d(11, 2131232203, null, ue6.M0(2131748736, null), true, false, null);
        g92 g92Var = new g92(context, this, false, this.resourceProvider);
        this.f = g92Var;
        g92Var.getAvatarImageView().setRoundRadius(gl.M(16.0f));
        g92 g92Var2 = this.f;
        if ((!gl.P1() || ((wn5Var = this.parentLayout) != null && ((ActionBarLayout) wn5Var).b)) && !this.inPreviewMode) {
            z2 = true;
        } else {
            z2 = false;
        }
        g92Var2.setOccupyStatusBar(z2);
        g92 g92Var3 = this.f;
        long j = -this.a;
        if (j < 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        g92Var3.b = z3;
        g92Var3.setClipChildren(false);
        this.actionBar.addView(this.f, 0, rxe.d(-2, -1.0f, 51, 56.0f, 0.0f, 86.0f, 0.0f));
        if (!this.u0) {
            this.f.getAvatarImageView().setOnClickListener(new g6(this, (byte) 17));
        }
        this.O = new f4c(this, context);
        xnc xncVar = new xnc(this.d);
        ViewGroup viewGroup = this.d;
        wl0 wl0Var = this.m1;
        wl0Var.h = xncVar;
        wl0Var.i = viewGroup;
        f4c f4cVar = this.O;
        yk3 yk3Var3 = this.N0;
        if (yk3Var3 != null) {
            viewGroup = (ViewGroup) yk3Var3.getFragmentView();
        }
        f4c f4cVar2 = this.O;
        Objects.requireNonNull(f4cVar2);
        this.n1 = new lmc(f4cVar, viewGroup, new hf5(f4cVar2, (byte) 2));
        this.O.H0(new oq4(this, (byte) 6));
        SpannableString spannableString = new SpannableString("#");
        pq4 d = qq4.d(getParentActivity(), 0.85f, -1, false);
        d.setBounds(0, gl.M(2.0f), gl.M(16.0f), gl.M(18.0f));
        spannableString.setSpan(new ImageSpan(d, 2), 0, 1, 33);
        cj3 cj3Var = new cj3(this, gl.H2(ue6.M0(2131754714, null), spannableString, "#"), gl.H2(ue6.M0(2131754716, null), spannableString, "#"));
        this.x = cj3Var;
        cj3Var.b();
        if (this.F) {
            b = 2;
        } else {
            b = 0;
        }
        this.E = b;
        cj3 cj3Var2 = this.x;
        if (b != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        cj3Var2.X = z4;
        h4c h4cVar = new h4c(this);
        this.O.setHideIfEmpty(false);
        h4cVar.m = false;
        h4cVar.C = false;
        f4c f4cVar3 = this.O;
        this.J0 = h4cVar;
        f4cVar3.setItemAnimator(h4cVar);
        this.O.setOnScrollListener(new i4c(this, (byte) 0));
        f4c f4cVar4 = this.O;
        f4cVar4.X1 = true;
        f4cVar4.Y1 = false;
        ua9 ua9Var = new ua9(f4cVar4, true);
        this.L0 = ua9Var;
        this.O.setItemsEnterAnimator(ua9Var);
        this.O.setOnItemClickListener(new h89(this, (byte) 24));
        this.O.setOnItemLongClickListener(new u3c(this));
        this.O.setOnScrollListener(new i4c(this, (byte) 1));
        f4c f4cVar5 = this.O;
        w3c w3cVar = new w3c(this);
        this.G = w3cVar;
        f4cVar5.setLayoutManager(w3cVar);
        this.O.setAdapter(this.r);
        this.O.setClipToPadding(false);
        this.O.j(new x3c(this));
        s4c s4cVar = new s4c(this);
        this.Q = s4cVar;
        y3c y3cVar = new y3c(this, s4cVar);
        this.P = y3cVar;
        y3cVar.h(this.O);
        this.d.addView(this.O, rxe.c(-1.0f, -1));
        ((ViewGroup.MarginLayoutParams) this.O.getLayoutParams()).topMargin = -gl.M(100.0f);
        xr4 xr4Var = new xr4(this.resourceProvider, getParentActivity(), false);
        this.h = xr4Var;
        this.d.addView(xr4Var, xr4.b());
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final t4c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                r7 r7Var2;
                byte b22 = r2;
                t4c t4cVar = this.b;
                switch (b22) {
                    case 0:
                        if (!t4cVar.t0) {
                            t4cVar.K0(false);
                            return;
                        }
                        return;
                    case 1:
                        t4cVar.getMessagesController().f2(-t4cVar.a, null, t4cVar.f());
                        t4cVar.R0(false);
                        return;
                    case 2:
                        t4cVar.finishPreviewFragment();
                        return;
                    case 3:
                        yk3 yk3Var32 = t4cVar.N0;
                        if (yk3Var32 != null && (r7Var2 = yk3Var32.k0) != null) {
                            r7Var2.performClick();
                            return;
                        }
                        return;
                    default:
                        t4cVar.presentFragment(y2c.e0(t4cVar.a, 0L));
                        return;
                }
            }
        });
        this.h.c.setImageResource(2131231272);
        this.h.c.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.h.c.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), gl.M(12.0f));
        this.h.setContentDescription(ue6.M0(2131751659, null));
        rm4 rm4Var = new rm4(context, null);
        rm4Var.setViewType(24);
        rm4Var.setVisibility(8);
        rm4Var.x = true;
        w2c w2cVar = new w2c(context, (byte) 1);
        TextView textView = new TextView(context);
        w2cVar.d = textView;
        if (ue6.a0) {
            spannableStringBuilder = new SpannableStringBuilder("  ");
            spannableStringBuilder.setSpan(new zn2(2131230877, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) ue6.M0(2131743904, null));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(ue6.M0(2131743904, null));
            spannableStringBuilder.append((CharSequence) "  ");
            spannableStringBuilder.setSpan(new zn2(2131230875, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        }
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setLayerType(2, null);
        xtb.X(textView, zsb.y6, getResourceProvider());
        boolean z5 = ue6.a0;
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
        w2cVar.addView(textView, rxe.d(-2, -2.0f, 81, f, 0.0f, f2, 32.0f));
        this.n = w2cVar;
        textView.setAlpha(0.0f);
        c42 c42Var = new c42(this, context, rm4Var);
        this.E0 = c42Var;
        try {
            c42Var.b.getImageReceiver().M(2);
        } catch (Exception unused) {
        }
        this.E0.e(this.K0, this.fragmentBeginToShow);
        this.E0.d.setText(ue6.M0(2131747861, null));
        X0();
        this.n.addView(rm4Var);
        this.n.addView(this.E0);
        this.d.addView(this.n);
        this.O.setEmptyView(this.n);
        this.p0 = new xv8(context, (byte) 18);
        yec yecVar = new yec(context);
        this.M = yecVar;
        this.p0.addView(yecVar);
        this.d.addView(this.p0, rxe.e(-1, 51, 80));
        this.M.setOnClickListener(new z3c(this));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.o0 = radialProgressView;
        radialProgressView.setSize(gl.M(22.0f));
        this.o0.setVisibility(4);
        this.p0.addView(this.o0, rxe.e(30, 30, 17));
        ImageView imageView = new ImageView(context);
        this.X0 = imageView;
        imageView.setImageResource(2131231990);
        this.X0.setContentDescription(ue6.M0(2131751998, null));
        ImageView imageView2 = this.X0;
        int i3 = zsb.Ue;
        imageView2.setBackground(rsb.c(null, rsb.b(getThemedColor(i3))));
        xtb.s(this.X0, i3, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        this.X0.setScaleType(ImageView.ScaleType.CENTER);
        this.p0.addView(this.X0, rxe.d(36, 36.0f, 53, 0.0f, 6.0f, 2.0f, 0.0f));
        this.X0.setOnClickListener(new View.OnClickListener(this) {
            public final t4c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                r7 r7Var2;
                byte b22 = r2;
                t4c t4cVar = this.b;
                switch (b22) {
                    case 0:
                        if (!t4cVar.t0) {
                            t4cVar.K0(false);
                            return;
                        }
                        return;
                    case 1:
                        t4cVar.getMessagesController().f2(-t4cVar.a, null, t4cVar.f());
                        t4cVar.R0(false);
                        return;
                    case 2:
                        t4cVar.finishPreviewFragment();
                        return;
                    case 3:
                        yk3 yk3Var32 = t4cVar.N0;
                        if (yk3Var32 != null && (r7Var2 = yk3Var32.k0) != null) {
                            r7Var2.performClick();
                            return;
                        }
                        return;
                    default:
                        t4cVar.presentFragment(y2c.e0(t4cVar.a, 0L));
                        return;
                }
            }
        });
        this.X0.setVisibility(8);
        R0(false);
        edb edbVar = new edb((byte) 4, context, this);
        this.e = edbVar;
        if (this.N0 == null) {
            this.d.addView(edbVar, rxe.e(-1, -1, 119));
        }
        p4c p4cVar = new p4c(this, context);
        this.s0 = p4cVar;
        p4cVar.setVisibility(8);
        this.e.addView(this.s0, rxe.d(-1, -1.0f, 119, 0.0f, 44.0f, 0.0f, 0.0f));
        p4c p4cVar2 = this.s0;
        int i4 = zsb.d6;
        xtb.h(i4, getResourceProvider(), p4cVar2);
        this.actionBar.setDrawBlurBackground(this.d);
        getMessagesStorage().F0(this.a, true, null, true, false, 0);
        bl3 bl3Var = new bl3(context);
        this.V0 = bl3Var;
        bl3Var.setPadding(gl.M(11.0f), gl.M(21.0f), gl.M(11.0f), gl.M(21.0f));
        ul0 c = wl0Var.c(this.V0, ezd.n(this.resourceProvider), false);
        vo8.r(c, gl.M(24.0f), 7.0f);
        this.V0.setBlurredBackground(c);
        this.V0.setOnAnimatedHeightChangedListener(new oq4(this, (byte) 1));
        this.d.addView(this.V0, rxe.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
        TLRPC.Chat f3 = f();
        if (f3 != null) {
            d02 d02Var = new d02(this, f3);
            this.S0 = d02Var;
            this.V0.addView(d02Var.b(), rxe.o(-1, 40));
            this.V0.i(3, this.S0.b());
            this.V0.h(this.S0.b());
            d02 d02Var2 = this.S0;
            d02Var2.m = new u3c(this);
            TLRPC.ChatFull chatFull = this.K;
            d02Var2.j = chatFull;
            if (chatFull != null) {
                d02Var2.c(chatFull.requests_pending, chatFull.recent_requesters, false);
            }
        }
        if (!this.inPreviewMode) {
            FrameLayout frameLayout = new FrameLayout(context);
            this.G0 = frameLayout;
            this.V0.addView(frameLayout);
            this.V0.i(4, this.G0);
            this.V0.h(this.G0);
            this.V0.j(this.G0, true, false);
            m91 m91Var = new m91(this, context, this);
            this.H0 = m91Var;
            this.G0.addView(m91Var);
            this.V0.setCallFragmentContextView(this.H0);
        }
        FrameLayout.LayoutParams c2 = rxe.c(-2.0f, -1);
        if (this.inPreviewMode) {
            c2.topMargin = gl.m;
        }
        if (!isInPreviewMode()) {
            this.d.addView(this.actionBar, c2);
        }
        y0();
        ev8 ev8Var = new ev8((byte) 15, context, this);
        this.Q0 = ev8Var;
        ev8Var.setForeground(new ColorDrawable(yn2.o(getThemedColor(i4), 100)));
        this.Q0.setFocusable(false);
        this.Q0.setImportantForAccessibility(2);
        this.Q0.setOnClickListener(new View.OnClickListener(this) {
            public final t4c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                r7 r7Var2;
                byte b22 = r2;
                t4c t4cVar = this.b;
                switch (b22) {
                    case 0:
                        if (!t4cVar.t0) {
                            t4cVar.K0(false);
                            return;
                        }
                        return;
                    case 1:
                        t4cVar.getMessagesController().f2(-t4cVar.a, null, t4cVar.f());
                        t4cVar.R0(false);
                        return;
                    case 2:
                        t4cVar.finishPreviewFragment();
                        return;
                    case 3:
                        yk3 yk3Var32 = t4cVar.N0;
                        if (yk3Var32 != null && (r7Var2 = yk3Var32.k0) != null) {
                            r7Var2.performClick();
                            return;
                        }
                        return;
                    default:
                        t4cVar.presentFragment(y2c.e0(t4cVar.a, 0L));
                        return;
                }
            }
        });
        this.Q0.setFitsSystemWindows(true);
        this.W = true;
        if (this.inPreviewMode && gl.P1()) {
            Iterator it = getParentLayout().getFragmentStack().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e eVar = (e) it.next();
                if (eVar instanceof yk3) {
                    yk3 yk3Var4 = (yk3) eVar;
                    if (yk3Var4.I3()) {
                        ti7 ti7Var = yk3Var4.r2;
                        if (ti7Var.a == j) {
                            this.R0 = ti7Var.b;
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
            Y0(false, false);
        }
        R0(false);
        S0();
        if (ae2.R(f())) {
            getMessagesController().G0().a(j, new hm9(this, (byte) 22));
        }
        View view = this.fragmentView;
        u3c u3cVar = new u3c(this);
        WeakHashMap weakHashMap = imc.a;
        amc.i(view, u3cVar);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        int i3 = kr7.T;
        long j = this.a;
        if (i == i3) {
            TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) objArr[0];
            TLRPC.ChatParticipants chatParticipants = chatFull2.participants;
            if (chatParticipants != null && (chatFull = this.K) != null) {
                chatFull.participants = chatParticipants;
            }
            if (chatFull2.id == j) {
                R0(false);
                d02 d02Var = this.S0;
                if (d02Var != null) {
                    d02Var.j = chatFull2;
                    d02Var.c(chatFull2.requests_pending, chatFull2.recent_requesters, true);
                }
                z0(((Boolean) objArr[3]).booleanValue());
            }
        } else if (i == kr7.y5) {
            R0(false);
        } else if (i == kr7.q3) {
            if (j == (-((Long) objArr[2]).longValue())) {
                this.Y = (TL_stories.TL_premium_boostsStatus) objArr[0];
            }
        } else if (i == kr7.t5) {
            if (j == ((Long) objArr[0]).longValue()) {
                Y0(false, true);
                if (objArr.length > 1 && ((Boolean) objArr[1]).booleanValue()) {
                    y0();
                }
                A0();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = fg7.s5;
            if (intValue == 8192) {
                R0(false);
            }
            if ((intValue & 512) > 0) {
                getMessagesController().h4.y(j, false);
                boolean canScrollVertically = this.O.canScrollVertically(-1);
                Y0(true, false);
                if (!canScrollVertically) {
                    this.G.m0(0);
                }
            }
        } else if (i == kr7.r) {
            Y0(false, false);
        } else if (i == kr7.v2) {
            Long l = (Long) objArr[0];
            if (j == l.longValue()) {
                this.I0 = getMessagesController().g1(l.longValue(), false, null);
                m91 m91Var = this.H0;
                if (m91Var != null) {
                    m91Var.a(!this.fragmentBeginToShow);
                }
                z0(false);
            }
        } else if (i == kr7.f0) {
            Y0(false, false);
            R0(true);
        } else if (i != kr7.u5 && i == kr7.s) {
            removeSelfFromStack(true);
        }
        if (i == kr7.h0 && getParentActivity() != null && this.inPreviewMode && gl.P1()) {
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            long longValue = ((Long) objArr[0]).longValue();
            long longValue2 = ((Long) objArr[1]).longValue();
            if (longValue == (-j) && !booleanValue) {
                if (this.R0 != longValue2) {
                    this.R0 = longValue2;
                    Y0(false, false);
                }
            } else if (this.R0 != 0) {
                this.R0 = 0L;
                Y0(false, false);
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
    public final yd2 getGroupCall() {
        yd2 yd2Var = this.I0;
        if (yd2Var != null && (yd2Var.b instanceof TLRPC.TL_groupCall)) {
            return yd2Var;
        }
        return null;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        p4c p4cVar = this.s0;
        if (p4cVar != null && p4cVar.a0 != null) {
            int i = m85.h;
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
            i = zsb.d6;
        } else {
            i = zsb.s8;
        }
        int themedColor = getThemedColor(i);
        if (this.actionBar.C()) {
            themedColor = getThemedColor(zsb.w8);
        }
        if (yn2.h(themedColor) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final g25 j() {
        return this.j1;
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (!this.b0.isEmpty()) {
            if (z) {
                C0();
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
        fg7 messagesController = getMessagesController();
        long j = this.a;
        messagesController.e3(0, j, true);
        long j2 = -j;
        this.e1 = getMessagesController().B4(j2);
        kr7.f(this.currentAccount).b(this, kr7.y5);
        kr7.f(this.currentAccount).b(this, kr7.q3);
        kr7.f(this.currentAccount).b(this, kr7.T);
        kr7.f(this.currentAccount).b(this, kr7.t5);
        kr7.f(this.currentAccount).b(this, 2);
        kr7.f(this.currentAccount).b(this, kr7.r);
        kr7.f(this.currentAccount).b(this, kr7.v2);
        kr7.f(this.currentAccount).b(this, kr7.f0);
        kr7.f(this.currentAccount).b(this, kr7.u5);
        kr7.f(this.currentAccount).b(this, kr7.s);
        kr7.f(this.currentAccount).b(this, kr7.h0);
        Y0(false, false);
        e6a.s(this.currentAccount);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        if (ae2.T(M0)) {
            getMessagesController().j5(M0, this.classGuid, false, null);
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
        kr7.f(this.currentAccount).n(this, kr7.y5);
        kr7.f(this.currentAccount).n(this, kr7.q3);
        kr7.f(this.currentAccount).n(this, kr7.T);
        kr7.f(this.currentAccount).n(this, kr7.t5);
        kr7.f(this.currentAccount).n(this, 2);
        kr7.f(this.currentAccount).n(this, kr7.r);
        kr7.f(this.currentAccount).n(this, kr7.v2);
        kr7.f(this.currentAccount).n(this, kr7.f0);
        kr7.f(this.currentAccount).n(this, kr7.u5);
        kr7.f(this.currentAccount).n(this, kr7.s);
        kr7.f(this.currentAccount).n(this, kr7.h0);
        fg7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (ae2.T(M0)) {
            getMessagesController().j5(M0, this.classGuid, true, null);
        }
        super.onFragmentDestroy();
        if (this.e1) {
            this.e1 = false;
            getMessagesController().l4(-j);
        }
        yk3 yk3Var = this.N0;
        if (yk3Var != null && yk3Var.H3 != null) {
            yk3Var.getActionBar().setSearchAvatarImageView(null);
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
        s3c s3cVar = getMessagesController().h4;
        LongSparseIntArray longSparseIntArray = s3cVar.r;
        long j = this.a;
        longSparseIntArray.put(j, longSparseIntArray.get(j, 0) + 1);
        s3cVar.y(j, true);
        this.H = false;
        gl.W3(this.O);
        this.H = true;
        setBulletinDelegate(new fy(this, (byte) 22));
        if (this.inPreviewMode && !getMessagesController().v2(-j)) {
            finishFragment();
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        if (sja.o() != 0 && this.U0) {
            O0(f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        int b;
        super.onThemeColorsChanged();
        d25 d25Var = this.l1;
        if (d25Var != null) {
            d25Var.a(getThemedColor(zsb.d6));
        }
        if (this.X0 != null && (b = rsb.b(getThemedColor(zsb.Ue))) != this.r1) {
            this.r1 = b;
            zsb.F1(this.X0.getBackground(), b, true);
        }
        for (int i = 0; i < 2; i++) {
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(zsb.G8), true);
            this.actionBar.N(getThemedColor(zsb.E8), false, true);
            this.actionBar.N(getThemedColor(zsb.F8), true, true);
            this.actionBar.O(getThemedColor(zsb.I5), true);
        }
        ev8 ev8Var = this.Q0;
        if (ev8Var != null && (ev8Var.getForeground() instanceof ColorDrawable)) {
            ((ColorDrawable) this.Q0.getForeground()).setColor(yn2.o(getThemedColor(zsb.d6), 100));
        }
        S0();
        try {
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setActionModeColor(getThemedColor(zsb.d6));
            }
            cj3 cj3Var = this.x;
            if (cj3Var != null) {
                cj3Var.h();
            }
            if (this.actionBar != null && this.c1) {
                W0();
            }
            NumberTextView numberTextView = this.d0;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(zsb.y8));
            }
            r7 r7Var = this.q0;
            if (r7Var != null && r7Var.getSearchField() != null) {
                this.q0.getSearchField().setCursorColor(getThemedColor(zsb.Ne));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        qj3 qj3Var;
        ev8 ev8Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (ev8Var = this.Q0) != null) {
            if (ev8Var.getParent() != null) {
                ((ViewGroup) this.Q0.getParent()).removeView(this.Q0);
            }
            this.Q0.setBackground(null);
        }
        if (z) {
            z0(false);
        }
        this.P0.e();
        if (!z) {
            if (this.u0 && this.I) {
                removeSelfFromStack();
                yk3 yk3Var = this.M0;
                if (yk3Var != null) {
                    yk3Var.removeSelfFromStack();
                }
            } else if (this.J) {
                removeSelfFromStack();
                yk3 yk3Var2 = this.N0;
                if (yk3Var2 != null && (qj3Var = yk3Var2.H3) != null && qj3Var.c()) {
                    this.N0.H3.a();
                }
            }
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        ev8 ev8Var = this.Q0;
        if (ev8Var != null && ev8Var.getVisibility() == 0) {
            ev8 ev8Var2 = this.Q0;
            if (z) {
                ev8Var2.setAlpha(1.0f - f);
            } else {
                ev8Var2.setAlpha(f);
            }
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        this.P0.d();
    }

    @Override
    public final g92 p() {
        return this.f;
    }

    @Override
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        if (!z && z2) {
            this.U0 = true;
            N0(true);
            return;
        }
        this.U0 = false;
        N0(false);
        O0(1.0f);
    }

    @Override
    public final void setPreviewOpenedProgress(float f) {
        g92 g92Var = this.f;
        if (g92Var != null) {
            g92Var.setAlpha(f);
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
        g92 g92Var = this.f;
        if (g92Var != null) {
            g92Var.setAlpha(f);
            this.f.setTranslationX((1.0f - f) * gl.M(40.0f));
        }
    }

    @Override
    public final void u() {
        this.O.C0(0);
    }

    public final void w0(boolean z) {
        float f;
        boolean z2;
        qj3 qj3Var;
        this.t0 = z;
        ValueAnimator valueAnimator = this.Z0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Z0.cancel();
        }
        if (this.b1 == null) {
            tnc k = this.s0.k(8, false);
            this.b1 = k;
            if (this.N0 != null) {
                xtb.h(zsb.d6, getResourceProvider(), k);
            }
            this.e.addView(this.b1, rxe.c(44.0f, -1));
        }
        float f2 = this.X;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.Z0 = ValueAnimator.ofFloat(f2, f);
        gl.U3(this.s0, false, 1.0f, true, true);
        yk3 yk3Var = this.N0;
        if (yk3Var != null && (qj3Var = yk3Var.H3) != null) {
            qj3Var.N = !z;
        }
        if (!z && this.s0.getVisibility() == 0 && this.s0.getAlpha() == 1.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a1 = z2;
        this.Z0.addUpdateListener(new v1c(this, (byte) 2));
        this.s0.setVisibility(0);
        if (!z) {
            this.r0.setVisibility(0);
        } else {
            gl.W2(getParentActivity(), this.classGuid);
            T0(false);
        }
        this.Z0.addListener(new d4c(this, z, (byte) 0));
        this.Z0.setDuration(200L);
        this.Z0.setInterpolator(q53.f);
        this.Z0.start();
        kr7.e().k(kr7.u4, Boolean.TRUE);
    }

    public final void x0() {
        as3 as3Var;
        View view;
        a aVar;
        float f;
        int i;
        if (Build.VERSION.SDK_INT >= 31 && (as3Var = this.i1) != null) {
            int M = gl.M(48.0f);
            int M2 = gl.M(48.0f) + ((int) this.V0.c(gl.M(14.0f)));
            yk3 yk3Var = this.N0;
            if (yk3Var != null) {
                view = yk3Var.fragmentView;
                aVar = yk3Var.getActionBar();
            } else {
                view = this.fragmentView;
                aVar = this.actionBar;
            }
            int measuredHeight = (view.getMeasuredHeight() - this.h1) - gl.M(8.0f);
            this.p1.set(0.0f, -M, view.getMeasuredWidth(), aVar.getMeasuredHeight() + M + M2);
            RectF rectF = this.q1;
            rectF.set(0.0f, measuredHeight - gl.M(56.0f), view.getMeasuredWidth(), measuredHeight);
            if (mb6.e(262144)) {
                f = 0.0f;
            } else {
                f = -gl.M(48.0f);
            }
            rectF.inset(0.0f, f);
            if (this.N0 != null) {
                i = 2;
            } else {
                i = 1;
            }
            as3Var.g(i, this.o1);
            as3Var.e(this.n1, view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    public final void y0() {
        w3c w3cVar;
        s3c s3cVar = this.s;
        long j = this.a;
        if (!s3cVar.e(j) && (w3cVar = this.G) != null) {
            int M0 = w3cVar.M0();
            if (this.b.isEmpty() || M0 >= this.r.b() - 5) {
                s3cVar.o(j);
            }
            A0();
        }
    }

    public final void z0(boolean z) {
        String str;
        fg7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        yd2 yd2Var = this.I0;
        if (yd2Var != null && ((str = this.z0) != null || this.A0)) {
            aqc.l(M0, str, false, Boolean.valueOf(!yd2Var.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.z0 = null;
            this.A0 = false;
        } else if (this.z0 != null && z && N0 != null && N0.call == null && this.fragmentView != null && getParentActivity() != null) {
            et2.u(null, 2131748659, p31.b0(this), 2131624080, 36);
            this.z0 = null;
        }
    }

    @Override
    public final void r() {
    }

    @Override
    public final void J(int i, int i2, int i3, int i4, boolean z, boolean z2) {
    }
}
