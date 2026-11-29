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
public class u2c extends e implements kp7, j02, el6 {
    public static final HashSet s1 = new HashSet();
    public boolean A0;
    public HashSet B0;
    public boolean C0;
    public boolean D0;
    public byte E;
    public i42 E0;
    public boolean F;
    public k2c F0;
    public x1c G;
    public FrameLayout G0;
    public boolean H;
    public aa1 H0;
    public boolean I;
    public be2 I0;
    public boolean J;
    public i2c J0;
    public TLRPC.ChatFull K;
    public boolean K0;
    public boolean L;
    public x89 L0;
    public adc M;
    public bl3 M0;
    public boolean N;
    public bl3 N0;
    public g2c O;
    public boolean O0;
    public z1c P;
    public final qo P0;
    public t2c Q;
    public fi9 Q0;
    public a8 R;
    public long R0;
    public a8 S;
    public o02 S0;
    public a8 T;
    public float T0;
    public a8 U;
    public boolean U0;
    public a8 V;
    public el3 V0;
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
    public wlc b1;
    public int c;
    public boolean c0;
    public boolean c1;
    public c2c d;
    public NumberTextView d0;
    public r2c d1;
    public ebb e;
    public r7 e0;
    public boolean e1;
    public i92 f;
    public r7 f0;
    public int f1;
    public r7 g0;
    public int g1;
    public br4 h;
    public r7 h0;
    public int h1;
    public r7 i0;
    public final as3 i1;
    public r7 j0;
    public final k15 j1;
    public a8 k0;
    public final k15 k1;
    public a8 l0;
    public final h15 l1;
    public a8 m0;
    public final lm0 m1;
    public w0c n;
    public r7 n0;
    public okc n1;
    public RadialProgressView o0;
    public final ArrayList o1;
    public xt8 p0;
    public final RectF p1;
    public r7 q0;
    public final RectF q1;
    public final l2c r;
    public r7 r0;
    public int r1;
    public final s1c s;
    public q2c s0;
    public boolean t0;
    public final boolean u0;
    public final boolean v0;
    public v2c w;
    public final boolean w0;
    public ej3 x;
    public final boolean x0;
    public int y;
    public final boolean y0;
    public String z0;

    public u2c(Bundle bundle) {
        super(bundle);
        this.b = new ArrayList();
        this.r = new l2c(this);
        this.y = 0;
        this.F = true;
        this.H = true;
        this.W = true;
        this.X = 0.0f;
        this.b0 = new HashSet();
        this.C0 = false;
        this.P0 = new qo(new int[]{op7.t5});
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
        this.W0 = !ow6.v("topics_end_reached_", j, getUserConfig().j(), false);
        h15 h15Var = new h15();
        this.l1 = h15Var;
        h15Var.a(getThemedColor(brb.d6));
        if (Build.VERSION.SDK_INT >= 31) {
            this.i1 = new as3(false);
            this.j1 = new k15(null);
            k15 k15Var = new k15(null);
            this.k1 = k15Var;
            lm0 lm0Var = new lm0(k15Var, k15Var, k15Var);
            this.m1 = lm0Var;
            lm0Var.k = true;
            return;
        }
        this.i1 = null;
        this.j1 = null;
        this.k1 = null;
        this.m1 = new lm0(h15Var, h15Var, h15Var);
    }

    public static e F0(ye7 ye7Var, nh7 nh7Var, Bundle bundle) {
        long j = bundle.getLong("chat_id");
        if (j != 0) {
            TLRPC.Dialog T0 = ye7Var.T0(-j);
            if (T0 != null && T0.view_forum_as_messages) {
                return new zv1(bundle);
            }
            TLRPC.ChatFull O0 = ye7Var.O0(j);
            if (O0 == null) {
                O0 = nh7Var.F0(j, true, new CountDownLatch(1), false, false, 0);
            }
            if (O0 != null && O0.view_forum_as_messages) {
                return new zv1(bundle);
            }
        }
        return new u2c(bundle);
    }

    public static e G0(LaunchActivity launchActivity, Bundle bundle) {
        return F0(ye7.t1(launchActivity.P), nh7.a0(launchActivity.P), bundle);
    }

    public static void M0(defpackage.zv1 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u2c.M0(zv1):void");
    }

    public static int q0(u2c u2cVar) {
        return u2cVar.currentAccount;
    }

    public final void A0(boolean z) {
        String str;
        ye7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat N0 = messagesController.N0(Long.valueOf(j));
        TLRPC.ChatFull O0 = getMessagesController().O0(j);
        be2 be2Var = this.I0;
        if (be2Var != null && ((str = this.z0) != null || this.A0)) {
            aoc.l(N0, str, false, Boolean.valueOf(!be2Var.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.z0 = null;
            this.A0 = false;
        } else if (this.z0 != null && z && O0 != null && O0.call == null && this.fragmentView != null && getParentActivity() != null) {
            ht2.v(null, 2131748635, d41.b0(this), 2131624080, 36);
            this.z0 = null;
        }
    }

    public final void B0() {
        boolean z;
        s1c s1cVar = this.s;
        zj6 zj6Var = s1cVar.a;
        LongSparseIntArray longSparseIntArray = s1cVar.c;
        long j = this.a;
        if (longSparseIntArray.get(j, 0) == 1 && (zj6Var.f(j) == null || ((ArrayList) zj6Var.f(j)).isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        this.K0 = z;
        if (this.E0 != null) {
            ArrayList arrayList = this.b;
            if (arrayList.size() == 0 || (arrayList.size() == 1 && ((m2c) arrayList.get(0)).c != null && ((m2c) arrayList.get(0)).c.id == 1)) {
                this.E0.e(this.K0, this.fragmentBeginToShow);
            }
        }
        g2c g2cVar = this.O;
        if (g2cVar != null) {
            g2cVar.M0(g2cVar.y1());
        }
        U0(true);
    }

    @Override
    public final rpa C() {
        return this.d;
    }

    public final void C0() {
        int i;
        float f;
        float f2;
        bl3 bl3Var = this.N0;
        float f3 = 0.0f;
        if (bl3Var != null) {
            int L = hm.L(14.0f);
            el3 el3Var = bl3Var.L1;
            if (el3Var != null) {
                f = el3Var.c(L);
            } else {
                f = 0.0f;
            }
            float f4 = f + 0.0f;
            el3 el3Var2 = this.V0;
            if (el3Var2 != null) {
                float L2 = hm.L(7.0f);
                el3 el3Var3 = this.N0.L1;
                if (el3Var3 != null) {
                    f2 = el3Var3.getMetadata().c.a;
                } else {
                    f2 = 0.0f;
                }
                el3Var2.setTranslationY(f4 - (f2 * L2));
                el3 el3Var4 = this.V0;
                int L3 = hm.L(14.0f);
                int L4 = hm.L(7.0f);
                el3 el3Var5 = this.N0.L1;
                if (el3Var5 != null) {
                    f3 = el3Var5.getMetadata().c.a;
                }
                f3 = el3Var4.c(hm.U1(f3, L3, L4)) + f4;
            } else {
                f3 = f4;
            }
        } else {
            el3 el3Var6 = this.V0;
            if (el3Var6 != null) {
                f3 = 0.0f + el3Var6.c(hm.L(14.0f));
            }
        }
        int i2 = this.h1 + this.f1;
        if (this.W) {
            i = hm.L(51.0f);
        } else {
            i = 0;
        }
        this.O.setPadding(0, (int) f3, 0, i2 + i);
    }

    public final void D0() {
        this.b0.clear();
        this.actionBar.y();
        hm.V3(this.O);
        V0();
    }

    public final void E0(HashSet hashSet, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String J0 = nd6.J0(hashSet.size(), "DeleteTopics");
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = J0;
        ArrayList arrayList = new ArrayList(hashSet);
        if (hashSet.size() == 1) {
            ieVar.U = nd6.a0(null, null, 2131751431, this.s.f(this.a, ((Integer) arrayList.get(0)).intValue()).title);
        } else {
            ieVar.U = nd6.M0(2131751430, null);
        }
        alertDialog$Builder.j(nd6.M0(2131751531, null), new ou(this, hashSet, arrayList, runnable, (byte) 26));
        alertDialog$Builder.g(nd6.M0(2131752538, null), new okb((byte) 12));
        ieVar.show();
        TextView textView = (TextView) ieVar.c(-1);
        if (textView != null) {
            asb.X(textView, brb.q7, getResourceProvider());
        }
    }

    public final void H0(boolean z, boolean z2) {
        boolean z3 = true;
        this.h.e(!z, (this.fragmentBeginToShow && z2) ? false : false);
    }

    public final void I0(View view) {
        long j;
        if (getParentLayout() != null && !((ActionBarLayout) getParentLayout()).w() && (view instanceof r2c)) {
            TLRPC.TL_forumTopic tL_forumTopic = ((r2c) view).O;
            ye7 messagesController = getMessagesController();
            long j2 = this.a;
            long j3 = -j2;
            boolean C2 = messagesController.C2(j3);
            if (tL_forumTopic == null) {
                j = 0;
            } else if (C2) {
                j = fh3.n(tL_forumTopic.from_id);
            } else {
                j = tL_forumTopic.id;
            }
            if (this.u0) {
                v2c v2cVar = this.w;
                if (v2cVar != null) {
                    x2c x2cVar = v2cVar.a;
                    Bundle bundle = new Bundle();
                    a3c a3cVar = x2cVar.a;
                    bundle.putLong("dialog_id", a3cVar.c);
                    bundle.putLong("topic_id", tL_forumTopic.id);
                    bundle.putBoolean("exception", true);
                    px8 px8Var = new px8(bundle, null);
                    px8Var.s = new sz9(x2cVar, tL_forumTopic, (byte) 15);
                    a3cVar.presentFragment(px8Var);
                }
                bl3 bl3Var = this.M0;
                if (bl3Var != null) {
                    bl3Var.k3(j3, j, true, this);
                }
            } else if (this.b0.size() > 0) {
                R0(view);
            } else {
                if (this.inPreviewMode && hm.O1()) {
                    for (e eVar : getParentLayout().getFragmentStack()) {
                        if (eVar instanceof bl3) {
                            bl3 bl3Var2 = (bl3) eVar;
                            if (bl3Var2.J3()) {
                                mh7 mh7Var = bl3Var2.r2;
                                if (mh7Var.a == j3 && mh7Var.b == j) {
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
                up4.n(this, j2, tL_forumTopic, 0);
            }
        }
    }

    public final boolean J0(View view, float f) {
        if (this.u0 || getParentLayout() == null || ((ActionBarLayout) getParentLayout()).w()) {
            return false;
        }
        if (!this.actionBar.z() && !hm.O1() && (view instanceof r2c)) {
            r2c r2cVar = (r2c) view;
            if (r2cVar.b0(f)) {
                Q0(r2cVar);
                this.O.K0(true);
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

    @Override
    public final boolean K() {
        return false;
    }

    public final boolean K0(TLRPC.TL_error tL_error) {
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        SharedPreferences.Editor edit = ye7.t1(this.currentAccount).X3.edit();
        edit.putLong("dialog_join_requested_time_" + (-this.a), System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean V = de2.V(e());
        int i = fy5.t1;
        fy5.F0(parentActivity, this, d41.b0(this), V);
        S0(true);
        return false;
    }

    public final void L0(boolean z) {
        int i;
        TLRPC.Chat e;
        TLRPC.ChatPhoto chatPhoto;
        if (z && (e = e()) != null && ((chatPhoto = e.photo) == null || (chatPhoto instanceof TLRPC.TL_chatPhotoEmpty))) {
            z = false;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", this.a);
        ProfileActivity profileActivity = new ProfileActivity(bundle, this.f.getSharedMediaPreloader());
        profileActivity.u3(this.K);
        if (this.fragmentView.getMeasuredHeight() > this.fragmentView.getMeasuredWidth() && this.f.getAvatarImageView().getImageReceiver().C() && z) {
            i = 2;
        } else {
            i = 1;
        }
        profileActivity.B3(i);
        presentFragment(profileActivity);
    }

    @Override
    public final long M() {
        return 0L;
    }

    public final void N0(int i) {
        int i2;
        int i3;
        if (this.N != i) {
            this.N = i;
            adc adcVar = this.M;
            if (i == 0) {
                i2 = brb.sf;
            } else {
                i2 = brb.q7;
            }
            adcVar.setTextColorKey(i2);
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
        if (rha.o() == 0) {
            return;
        }
        c2c c2cVar = this.d;
        if (c2cVar != null) {
            if (z) {
                c2cVar.setLayerType(2, null);
                c2cVar.setClipChildren(false);
                c2cVar.setClipToPadding(false);
            } else {
                c2cVar.setLayerType(0, null);
                c2cVar.setClipChildren(true);
                c2cVar.setClipToPadding(true);
            }
        }
        this.d.requestLayout();
        this.actionBar.requestLayout();
    }

    public final void P0(float f) {
        if (rha.o() != 0) {
            this.T0 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            g2c g2cVar = this.O;
            if (g2cVar != null) {
                float B = ow6.B(1.0f, this.T0, 0.05f, 1.0f);
                g2cVar.setPivotX(0.0f);
                g2cVar.setPivotY(0.0f);
                g2cVar.setScaleX(B);
                g2cVar.setScaleY(B);
                this.actionBar.setPivotX(0.0f);
                this.actionBar.setPivotY(0.0f);
                this.actionBar.setScaleX(B);
                this.actionBar.setScaleY(B);
            }
        }
    }

    public final void Q0(xg3 xg3Var) {
        boolean z;
        long j;
        try {
            xg3Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        ?? r3 = {new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232581, 1, getResourceProvider(), getParentActivity())};
        final TLRPC.TL_forumTopic tL_forumTopic = xg3Var.O;
        ud2 ud2Var = new ud2(getParentActivity(), this.currentAccount, r3[0].getSwipeBack(), false, new b2c(this, tL_forumTopic), getResourceProvider());
        int b = r3[0].b(ud2Var.f);
        ud2Var.o = true;
        long j2 = this.a;
        long j3 = -j2;
        ud2Var.e(j3, tL_forumTopic.id, null);
        if (de2.y(15, e())) {
            a8 a8Var = new a8(getParentActivity(), true, false);
            if (tL_forumTopic.pinned) {
                a8Var.j(nd6.M0(2131751385, null), 2131232419, null);
            } else {
                a8Var.j(nd6.M0(2131751386, null), 2131232299, null);
            }
            a8Var.setMinimumWidth(160);
            z = false;
            a8Var.setOnClickListener(new View.OnClickListener(this) {
                public final u2c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    u2c u2cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            u2c u2cVar2 = this.b;
                            u2cVar2.D0 = true;
                            u2cVar2.O0 = true;
                            u2cVar2.s.t(u2cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, u2cVar2);
                            u2cVar2.finishPreviewFragment();
                            return;
                        case 1:
                            u2cVar.O0 = true;
                            u2cVar.s.z(tL_forumTopic2.id, u2cVar.a, !tL_forumTopic2.closed);
                            u2cVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            u2cVar.E0(hashSet, new sp4(u2cVar, (byte) 5));
                            return;
                    }
                }
            });
            r3[0].addView(a8Var);
        } else {
            z = false;
        }
        a8 a8Var2 = new a8(getParentActivity(), z, z);
        if (getMessagesController().q2(j3, tL_forumTopic.id, null)) {
            a8Var2.j(nd6.M0(2131743472, null), 2131232262, null);
        } else {
            a8Var2.j(nd6.M0(2131748036, null), 2131232418, null);
        }
        a8Var2.setMinimumWidth(160);
        a8Var2.setOnClickListener(new jg(this, tL_forumTopic, (Serializable) r3, b, (byte) 7));
        boolean z2 = false;
        r3[0].addView(a8Var2);
        if (de2.i(this.currentAccount, e(), tL_forumTopic)) {
            a8 a8Var3 = new a8(getParentActivity(), false, false);
            if (tL_forumTopic.closed) {
                a8Var3.j(nd6.M0(2131745779, null), 2131232412, null);
            } else {
                a8Var3.j(nd6.M0(2131751972, null), 2131232410, null);
            }
            a8Var3.setMinimumWidth(160);
            a8Var3.setOnClickListener(new View.OnClickListener(this) {
                public final u2c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    u2c u2cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            u2c u2cVar2 = this.b;
                            u2cVar2.D0 = true;
                            u2cVar2.O0 = true;
                            u2cVar2.s.t(u2cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, u2cVar2);
                            u2cVar2.finishPreviewFragment();
                            return;
                        case 1:
                            u2cVar.O0 = true;
                            u2cVar.s.z(tL_forumTopic2.id, u2cVar.a, !tL_forumTopic2.closed);
                            u2cVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            u2cVar.E0(hashSet, new sp4(u2cVar, (byte) 5));
                            return;
                    }
                }
            });
            z2 = false;
            r3[0].addView(a8Var3);
        }
        if (de2.e(this.currentAccount, e(), tL_forumTopic)) {
            a8 a8Var4 = new a8(getParentActivity(), z2, true);
            a8Var4.j(nd6.J0(1, "DeleteTopics"), 2131232114, null);
            a8Var4.c(brb.q7, brb.p7);
            a8Var4.setMinimumWidth(160);
            a8Var4.setOnClickListener(new View.OnClickListener(this) {
                public final u2c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    u2c u2cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            u2c u2cVar2 = this.b;
                            u2cVar2.D0 = true;
                            u2cVar2.O0 = true;
                            u2cVar2.s.t(u2cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, u2cVar2);
                            u2cVar2.finishPreviewFragment();
                            return;
                        case 1:
                            u2cVar.O0 = true;
                            u2cVar.s.z(tL_forumTopic2.id, u2cVar.a, !tL_forumTopic2.closed);
                            u2cVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            u2cVar.E0(hashSet, new sp4(u2cVar, (byte) 5));
                            return;
                    }
                }
            });
            r3[0].addView(a8Var4);
        }
        boolean C2 = getMessagesController().C2(j3);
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
            this.parentLayout.getOverlayContainerView().addView(this.Q0, dve.c(-1.0f, -1));
        }
        zv1 zv1Var = new zv1(ow6.k(j2, "chat_id"));
        TLRPC.TL_forumTopic tL_forumTopic2 = xg3Var.O;
        if (C2) {
            j = fh3.n(tL_forumTopic2.from_id);
        } else {
            j = tL_forumTopic2.id;
        }
        up4.a(zv1Var, mh7.a(j3, j));
        presentFragmentAsPreviewWithMenu(zv1Var, r3[0]);
    }

    public final void R0(android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u2c.R0(android.view.View):void");
    }

    public final void S0(boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u2c.S0(boolean):void");
    }

    public final void T0() {
        RadialProgressView radialProgressView = this.o0;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgressColor(getThemedColor(brb.sf));
        this.h.updateColors();
        xt8 xt8Var = this.p0;
        int i = brb.d6;
        xt8Var.setBackgroundColor(getThemedColor(i));
        this.actionBar.setActionModeColor(getThemedColor(i));
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(getThemedColor(brb.s8));
        }
        this.s0.setBackgroundColor(getThemedColor(i));
    }

    public final void U0(boolean z) {
        boolean z2;
        if (this.R == null) {
            return;
        }
        ye7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat N0 = messagesController.N0(Long.valueOf(j));
        int i = 0;
        if (!de2.r0(getMessagesController().N0(Long.valueOf(j))) && de2.w(15, N0) && !this.t0 && !this.u0 && !this.K0) {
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
        if (de2.y(15, e()) && !this.b0.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (this.c0 != z) {
            this.c0 = z;
            l2c l2cVar = this.r;
            l2cVar.l(0, l2cVar.b());
        }
    }

    @Override
    public final boolean W(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void W0(float f) {
        this.X = f;
        X0();
        this.c1 = true;
        float f2 = 1.0f - f;
        this.f.getTitleTextView().setAlpha(f2);
        this.f.getSubtitleTextView().setAlpha(f2);
        wlc wlcVar = this.b1;
        if (wlcVar != null) {
            wlcVar.setTranslationY((-hm.L(16.0f)) * f2);
            this.b1.setAlpha(f);
        }
        this.s0.setTranslationY((-hm.L(16.0f)) * f2);
        this.s0.setAlpha(f);
        if (isInPreviewMode()) {
            this.e.invalidate();
        }
        this.d.invalidate();
        this.O.setAlpha(f2);
        if (this.a1) {
            float A = te4.A(1.0f, this.X, 0.02f, 0.98f);
            this.O.setScaleX(A);
            this.O.setScaleY(A);
        }
    }

    public final void X0() {
        int themedColor = getThemedColor(brb.v8);
        a aVar = this.actionBar;
        int i = brb.y8;
        aVar.I(co2.f(this.X, themedColor, getThemedColor(i)), false);
        this.actionBar.I(co2.f(this.X, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.H(co2.f(this.X, getThemedColor(brb.t8), getThemedColor(brb.z8)), false);
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(co2.f(this.X, getThemedColor(brb.s8), getThemedColor(brb.d6)));
        }
    }

    public final void Y0() {
        i42 i42Var = this.E0;
        if (i42Var != null && i42Var.e != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
            do2 do2Var = new do2(2131231248, 0);
            do2Var.c(hm.L(16.0f));
            spannableStringBuilder.setSpan(do2Var, 0, 1, 0);
            if (de2.y(15, e())) {
                this.E0.e.setText(hm.G2(hm.S2(nd6.M0(2131747835, null)), spannableStringBuilder, "%s"));
                return;
            }
            String M0 = nd6.M0(2131750403, null);
            TLRPC.TL_forumTopic f = getMessagesController().h4.f(this.a, 1L);
            if (f != null) {
                M0 = f.title;
            }
            this.E0.e.setText(hm.S2(nd6.a0("NoTopicsDescriptionUser", null, 2131747834, M0)));
        }
    }

    public final void Z0(boolean z, boolean z2) {
        x1c x1cVar;
        i2c i2cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (!z && this.O0) {
            z = true;
        }
        this.O0 = false;
        s1c s1cVar = this.s;
        long j = this.a;
        ArrayList l = s1cVar.l(j);
        if (l != null) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            i2c i2cVar2 = null;
            if (nec.w(ye7.t1(this.currentAccount).Y1(Long.valueOf(-j))) && this.v0) {
                arrayList.add(new m2c(3, null));
            }
            for (int i = 0; i < l.size(); i++) {
                HashSet hashSet = this.B0;
                if (hashSet == null || !hashSet.contains(Integer.valueOf(((TLRPC.TL_forumTopic) l.get(i)).id))) {
                    arrayList.add(new m2c(0, (TLRPC.TL_forumTopic) l.get(i)));
                }
            }
            if (!arrayList.isEmpty() && !s1cVar.e(j) && this.W0) {
                arrayList.add(new m2c(1, null));
            }
            int size2 = arrayList.size();
            if (this.fragmentBeginToShow && z2 && size2 > size) {
                this.L0.b(size + 4);
                z = false;
            }
            this.y = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                m2c m2cVar = (m2c) arrayList.get(i2);
                if (m2cVar != null && (tL_forumTopic = m2cVar.c) != null && tL_forumTopic.hidden) {
                    this.y++;
                }
            }
            g2c g2cVar = this.O;
            if (g2cVar != null) {
                fa9 itemAnimator = g2cVar.getItemAnimator();
                if (z) {
                    i2cVar = this.J0;
                } else {
                    i2cVar = null;
                }
                if (itemAnimator != i2cVar) {
                    g2c g2cVar2 = this.O;
                    if (z) {
                        i2cVar2 = this.J0;
                    }
                    g2cVar2.setItemAnimator(i2cVar2);
                }
            }
            l2c l2cVar = this.r;
            if (l2cVar != null) {
                l2cVar.E(arrayList2, arrayList);
            }
            if ((this.D0 || size == 0) && (x1cVar = this.G) != null) {
                x1cVar.g1(0, 0);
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
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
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
        qm5 qm5Var;
        qm5 qm5Var2;
        bl3 bl3Var = this.N0;
        if (bl3Var != null && bl3Var.X) {
            i = hm.L(72.0f);
        } else {
            i = 0;
        }
        this.f1 = i;
        bl3 bl3Var2 = this.N0;
        if (bl3Var2 != null && bl3Var2.X) {
            i2 = hm.L(64.0f);
        } else {
            i2 = 0;
        }
        this.g1 = i2;
        c2c c2cVar = new c2c(this, context);
        this.d = c2cVar;
        this.fragmentView = c2cVar;
        asb.h(brb.d6, getResourceProvider(), c2cVar);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setClipContent(true);
        a aVar = this.actionBar;
        if ((!hm.O1() || ((qm5Var2 = this.parentLayout) != null && ((ActionBarLayout) qm5Var2).b)) && !this.inPreviewMode) {
            z = true;
        } else {
            z = false;
        }
        aVar.setOccupyStatusBar(z);
        if (this.inPreviewMode) {
            this.actionBar.setBackgroundColor(0);
            this.actionBar.setInterceptTouches(false);
        }
        this.actionBar.setBackButtonDrawable(new ge0(false));
        this.actionBar.setActionBarMenuOnItemClick(new f2c(this, context));
        this.actionBar.setOnClickListener(new View.OnClickListener(this) {
            public final u2c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                r7 r7Var;
                byte b2 = r2;
                u2c u2cVar = this.b;
                switch (b2) {
                    case 0:
                        if (!u2cVar.t0) {
                            u2cVar.L0(false);
                            return;
                        }
                        return;
                    case 1:
                        u2cVar.getMessagesController().g2(-u2cVar.a, null, u2cVar.e());
                        u2cVar.S0(false);
                        return;
                    case 2:
                        u2cVar.finishPreviewFragment();
                        return;
                    case 3:
                        bl3 bl3Var3 = u2cVar.N0;
                        if (bl3Var3 != null && (r7Var = bl3Var3.k0) != null) {
                            r7Var.performClick();
                            return;
                        }
                        return;
                    default:
                        u2cVar.presentFragment(y0c.f0(u2cVar.a, 0L));
                        return;
                }
            }
        });
        r6 u = this.actionBar.u();
        if (this.N0 != null) {
            r7 a = u.a(0, 2131232503);
            this.q0 = a;
            a.setOnClickListener(new View.OnClickListener(this) {
                public final u2c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    r7 r7Var;
                    byte b2 = r2;
                    u2c u2cVar = this.b;
                    switch (b2) {
                        case 0:
                            if (!u2cVar.t0) {
                                u2cVar.L0(false);
                                return;
                            }
                            return;
                        case 1:
                            u2cVar.getMessagesController().g2(-u2cVar.a, null, u2cVar.e());
                            u2cVar.S0(false);
                            return;
                        case 2:
                            u2cVar.finishPreviewFragment();
                            return;
                        case 3:
                            bl3 bl3Var3 = u2cVar.N0;
                            if (bl3Var3 != null && (r7Var = bl3Var3.k0) != null) {
                                r7Var.performClick();
                                return;
                            }
                            return;
                        default:
                            u2cVar.presentFragment(y0c.f0(u2cVar.a, 0L));
                            return;
                    }
                }
            });
        } else {
            r7 a2 = u.a(0, 2131232503);
            this.q0 = a2;
            a2.N();
            a2.K(new q20(this, (byte) 24));
            this.q0.setSearchPaddingStart(56);
            this.q0.setSearchFieldHint(nd6.M0(2131745532, null));
            EditTextBoldCursor searchField = this.q0.getSearchField();
            asb.X(searchField, brb.G6, getResourceProvider());
            asb.D(searchField, brb.Jj, getResourceProvider());
            asb.v(searchField, brb.Ne, getResourceProvider());
        }
        r7 b2 = u.b(0, 2131231248, null);
        this.r0 = b2;
        b2.setContentDescription(nd6.M0(2131754834, null));
        this.r0.e(1, 2131232119, nd6.M0(2131743627, null));
        this.S = this.r0.e(2, 2131232051, nd6.M0(2131754394, null));
        r7 r7Var = this.r0;
        this.U = r7Var.d(14, 0, new q49(2131623944, hm.L(24.0f), hm.L(24.0f)), nd6.M0(2131753546, null), true, false, r7Var.n0);
        this.R = this.r0.e(3, 2131232411, nd6.M0(2131751635, null));
        this.V = this.r0.e(15, 2131232339, nd6.M0(2131745925, null));
        this.T = this.r0.d(11, 2131232201, null, nd6.M0(2131748712, null), true, false, null);
        i92 i92Var = new i92(context, this, false, this.resourceProvider);
        this.f = i92Var;
        i92Var.getAvatarImageView().setRoundRadius(hm.L(16.0f));
        i92 i92Var2 = this.f;
        if ((!hm.O1() || ((qm5Var = this.parentLayout) != null && ((ActionBarLayout) qm5Var).b)) && !this.inPreviewMode) {
            z2 = true;
        } else {
            z2 = false;
        }
        i92Var2.setOccupyStatusBar(z2);
        i92 i92Var3 = this.f;
        long j = -this.a;
        if (j < 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        i92Var3.b = z3;
        i92Var3.setClipChildren(false);
        this.actionBar.addView(this.f, 0, dve.d(-2, -1.0f, 51, 56.0f, 0.0f, 86.0f, 0.0f));
        if (!this.u0) {
            this.f.getAvatarImageView().setOnClickListener(new g6(this, (byte) 17));
        }
        this.O = new g2c(this, context);
        amc amcVar = new amc(this.d);
        ViewGroup viewGroup = this.d;
        lm0 lm0Var = this.m1;
        lm0Var.h = amcVar;
        lm0Var.i = viewGroup;
        g2c g2cVar = this.O;
        bl3 bl3Var3 = this.N0;
        if (bl3Var3 != null) {
            viewGroup = (ViewGroup) bl3Var3.getFragmentView();
        }
        g2c g2cVar2 = this.O;
        Objects.requireNonNull(g2cVar2);
        this.n1 = new okc(g2cVar, viewGroup, new be5(g2cVar2, (byte) 2));
        this.O.F0(new sp4(this, (byte) 6));
        SpannableString spannableString = new SpannableString("#");
        tp4 d = up4.d(getParentActivity(), 0.85f, -1, false);
        d.setBounds(0, hm.L(2.0f), hm.L(16.0f), hm.L(18.0f));
        spannableString.setSpan(new ImageSpan(d, 2), 0, 1, 33);
        ej3 ej3Var = new ej3(this, hm.G2(nd6.M0(2131754714, null), spannableString, "#"), hm.G2(nd6.M0(2131754716, null), spannableString, "#"));
        this.x = ej3Var;
        ej3Var.b();
        if (this.F) {
            b = 2;
        } else {
            b = 0;
        }
        this.E = b;
        ej3 ej3Var2 = this.x;
        if (b != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        ej3Var2.X = z4;
        i2c i2cVar = new i2c(this);
        this.O.setHideIfEmpty(false);
        i2cVar.m = false;
        i2cVar.C = false;
        g2c g2cVar3 = this.O;
        this.J0 = i2cVar;
        g2cVar3.setItemAnimator(i2cVar);
        this.O.setOnScrollListener(new j2c(this, (byte) 0));
        g2c g2cVar4 = this.O;
        g2cVar4.X1 = true;
        g2cVar4.Y1 = false;
        x89 x89Var = new x89(g2cVar4, true);
        this.L0 = x89Var;
        this.O.setItemsEnterAnimator(x89Var);
        this.O.setOnItemClickListener(new u59(this, (byte) 25));
        this.O.setOnItemLongClickListener(new u1c(this));
        this.O.setOnScrollListener(new j2c(this, (byte) 1));
        g2c g2cVar5 = this.O;
        x1c x1cVar = new x1c(this);
        this.G = x1cVar;
        g2cVar5.setLayoutManager(x1cVar);
        this.O.setAdapter(this.r);
        this.O.setClipToPadding(false);
        this.O.j(new y1c(this));
        t2c t2cVar = new t2c(this);
        this.Q = t2cVar;
        z1c z1cVar = new z1c(this, t2cVar);
        this.P = z1cVar;
        z1cVar.h(this.O);
        this.d.addView(this.O, dve.c(-1.0f, -1));
        ((ViewGroup.MarginLayoutParams) this.O.getLayoutParams()).topMargin = -hm.L(100.0f);
        br4 br4Var = new br4(this.resourceProvider, getParentActivity(), false);
        this.h = br4Var;
        this.d.addView(br4Var, br4.b());
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final u2c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                r7 r7Var2;
                byte b22 = r2;
                u2c u2cVar = this.b;
                switch (b22) {
                    case 0:
                        if (!u2cVar.t0) {
                            u2cVar.L0(false);
                            return;
                        }
                        return;
                    case 1:
                        u2cVar.getMessagesController().g2(-u2cVar.a, null, u2cVar.e());
                        u2cVar.S0(false);
                        return;
                    case 2:
                        u2cVar.finishPreviewFragment();
                        return;
                    case 3:
                        bl3 bl3Var32 = u2cVar.N0;
                        if (bl3Var32 != null && (r7Var2 = bl3Var32.k0) != null) {
                            r7Var2.performClick();
                            return;
                        }
                        return;
                    default:
                        u2cVar.presentFragment(y0c.f0(u2cVar.a, 0L));
                        return;
                }
            }
        });
        this.h.c.setImageResource(2131231270);
        this.h.c.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.h.c.setPadding(hm.L(12.0f), hm.L(12.0f), hm.L(12.0f), hm.L(12.0f));
        this.h.setContentDescription(nd6.M0(2131751635, null));
        xl4 xl4Var = new xl4(context, null);
        xl4Var.setViewType(24);
        xl4Var.setVisibility(8);
        xl4Var.x = true;
        w0c w0cVar = new w0c(context, (byte) 1);
        TextView textView = new TextView(context);
        w0cVar.d = textView;
        if (nd6.a0) {
            spannableStringBuilder = new SpannableStringBuilder("  ");
            spannableStringBuilder.setSpan(new do2(2131230875, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) nd6.M0(2131743880, null));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(nd6.M0(2131743880, null));
            spannableStringBuilder.append((CharSequence) "  ");
            spannableStringBuilder.setSpan(new do2(2131230873, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        }
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setLayerType(2, null);
        asb.X(textView, brb.y6, getResourceProvider());
        boolean z5 = nd6.a0;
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
        w0cVar.addView(textView, dve.d(-2, -2.0f, 81, f, 0.0f, f2, 32.0f));
        this.n = w0cVar;
        textView.setAlpha(0.0f);
        i42 i42Var = new i42(this, context, xl4Var);
        this.E0 = i42Var;
        try {
            i42Var.b.getImageReceiver().M(2);
        } catch (Exception unused) {
        }
        this.E0.e(this.K0, this.fragmentBeginToShow);
        this.E0.d.setText(nd6.M0(2131747837, null));
        Y0();
        this.n.addView(xl4Var);
        this.n.addView(this.E0);
        this.d.addView(this.n);
        this.O.setEmptyView(this.n);
        this.p0 = new xt8(context, (byte) 18);
        adc adcVar = new adc(context);
        this.M = adcVar;
        this.p0.addView(adcVar);
        this.d.addView(this.p0, dve.e(-1, 51, 80));
        this.M.setOnClickListener(new a2c(this));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.o0 = radialProgressView;
        radialProgressView.setSize(hm.L(22.0f));
        this.o0.setVisibility(4);
        this.p0.addView(this.o0, dve.e(30, 30, 17));
        ImageView imageView = new ImageView(context);
        this.X0 = imageView;
        imageView.setImageResource(2131231988);
        this.X0.setContentDescription(nd6.M0(2131751974, null));
        ImageView imageView2 = this.X0;
        int i3 = brb.Ue;
        imageView2.setBackground(sqb.c(null, sqb.b(getThemedColor(i3))));
        asb.s(this.X0, i3, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        this.X0.setScaleType(ImageView.ScaleType.CENTER);
        this.p0.addView(this.X0, dve.d(36, 36.0f, 53, 0.0f, 6.0f, 2.0f, 0.0f));
        this.X0.setOnClickListener(new View.OnClickListener(this) {
            public final u2c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                r7 r7Var2;
                byte b22 = r2;
                u2c u2cVar = this.b;
                switch (b22) {
                    case 0:
                        if (!u2cVar.t0) {
                            u2cVar.L0(false);
                            return;
                        }
                        return;
                    case 1:
                        u2cVar.getMessagesController().g2(-u2cVar.a, null, u2cVar.e());
                        u2cVar.S0(false);
                        return;
                    case 2:
                        u2cVar.finishPreviewFragment();
                        return;
                    case 3:
                        bl3 bl3Var32 = u2cVar.N0;
                        if (bl3Var32 != null && (r7Var2 = bl3Var32.k0) != null) {
                            r7Var2.performClick();
                            return;
                        }
                        return;
                    default:
                        u2cVar.presentFragment(y0c.f0(u2cVar.a, 0L));
                        return;
                }
            }
        });
        this.X0.setVisibility(8);
        S0(false);
        ebb ebbVar = new ebb((byte) 4, context, this);
        this.e = ebbVar;
        if (this.N0 == null) {
            this.d.addView(ebbVar, dve.e(-1, -1, 119));
        }
        q2c q2cVar = new q2c(this, context);
        this.s0 = q2cVar;
        q2cVar.setVisibility(8);
        this.e.addView(this.s0, dve.d(-1, -1.0f, 119, 0.0f, 44.0f, 0.0f, 0.0f));
        q2c q2cVar2 = this.s0;
        int i4 = brb.d6;
        asb.h(i4, getResourceProvider(), q2cVar2);
        this.actionBar.setDrawBlurBackground(this.d);
        getMessagesStorage().F0(this.a, true, null, true, false, 0);
        el3 el3Var = new el3(context);
        this.V0 = el3Var;
        el3Var.setPadding(hm.L(11.0f), hm.L(21.0f), hm.L(11.0f), hm.L(21.0f));
        jm0 c = lm0Var.c(this.V0, swd.n(this.resourceProvider), false);
        um8.r(c, hm.L(24.0f), 7.0f);
        this.V0.setBlurredBackground(c);
        this.V0.setOnAnimatedHeightChangedListener(new sp4(this, (byte) 1));
        this.d.addView(this.V0, dve.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
        TLRPC.Chat e = e();
        if (e != null) {
            o02 o02Var = new o02(this, e);
            this.S0 = o02Var;
            this.V0.addView(o02Var.b(), dve.o(-1, 40));
            this.V0.i(3, this.S0.b());
            this.V0.h(this.S0.b());
            o02 o02Var2 = this.S0;
            o02Var2.m = new u1c(this);
            TLRPC.ChatFull chatFull = this.K;
            o02Var2.j = chatFull;
            if (chatFull != null) {
                o02Var2.c(chatFull.requests_pending, chatFull.recent_requesters, false);
            }
        }
        if (!this.inPreviewMode) {
            FrameLayout frameLayout = new FrameLayout(context);
            this.G0 = frameLayout;
            this.V0.addView(frameLayout);
            this.V0.i(4, this.G0);
            this.V0.h(this.G0);
            this.V0.j(this.G0, true, false);
            aa1 aa1Var = new aa1(this, context, this);
            this.H0 = aa1Var;
            this.G0.addView(aa1Var);
            this.V0.setCallFragmentContextView(this.H0);
        }
        FrameLayout.LayoutParams c2 = dve.c(-2.0f, -1);
        if (this.inPreviewMode) {
            c2.topMargin = hm.m;
        }
        if (!isInPreviewMode()) {
            this.d.addView(this.actionBar, c2);
        }
        z0();
        fi9 fi9Var = new fi9((byte) 14, context, this);
        this.Q0 = fi9Var;
        fi9Var.setForeground(new ColorDrawable(co2.p(getThemedColor(i4), 100)));
        this.Q0.setFocusable(false);
        this.Q0.setImportantForAccessibility(2);
        this.Q0.setOnClickListener(new View.OnClickListener(this) {
            public final u2c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                r7 r7Var2;
                byte b22 = r2;
                u2c u2cVar = this.b;
                switch (b22) {
                    case 0:
                        if (!u2cVar.t0) {
                            u2cVar.L0(false);
                            return;
                        }
                        return;
                    case 1:
                        u2cVar.getMessagesController().g2(-u2cVar.a, null, u2cVar.e());
                        u2cVar.S0(false);
                        return;
                    case 2:
                        u2cVar.finishPreviewFragment();
                        return;
                    case 3:
                        bl3 bl3Var32 = u2cVar.N0;
                        if (bl3Var32 != null && (r7Var2 = bl3Var32.k0) != null) {
                            r7Var2.performClick();
                            return;
                        }
                        return;
                    default:
                        u2cVar.presentFragment(y0c.f0(u2cVar.a, 0L));
                        return;
                }
            }
        });
        this.Q0.setFitsSystemWindows(true);
        this.W = true;
        if (this.inPreviewMode && hm.O1()) {
            Iterator it = getParentLayout().getFragmentStack().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e eVar = (e) it.next();
                if (eVar instanceof bl3) {
                    bl3 bl3Var4 = (bl3) eVar;
                    if (bl3Var4.J3()) {
                        mh7 mh7Var = bl3Var4.r2;
                        if (mh7Var.a == j) {
                            this.R0 = mh7Var.b;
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
        if (de2.R(e())) {
            getMessagesController().H0().a(j, new kk9(this, (byte) 22));
        }
        View view = this.fragmentView;
        u1c u1cVar = new u1c(this);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(view, u1cVar);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        int i3 = op7.T;
        long j = this.a;
        if (i == i3) {
            TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) objArr[0];
            TLRPC.ChatParticipants chatParticipants = chatFull2.participants;
            if (chatParticipants != null && (chatFull = this.K) != null) {
                chatFull.participants = chatParticipants;
            }
            if (chatFull2.id == j) {
                S0(false);
                o02 o02Var = this.S0;
                if (o02Var != null) {
                    o02Var.j = chatFull2;
                    o02Var.c(chatFull2.requests_pending, chatFull2.recent_requesters, true);
                }
                A0(((Boolean) objArr[3]).booleanValue());
            }
        } else if (i == op7.y5) {
            S0(false);
        } else if (i == op7.q3) {
            if (j == (-((Long) objArr[2]).longValue())) {
                this.Y = (TL_stories.TL_premium_boostsStatus) objArr[0];
            }
        } else if (i == op7.t5) {
            if (j == ((Long) objArr[0]).longValue()) {
                Z0(false, true);
                if (objArr.length > 1 && ((Boolean) objArr[1]).booleanValue()) {
                    z0();
                }
                B0();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = ye7.t5;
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
        } else if (i == op7.r) {
            Z0(false, false);
        } else if (i == op7.v2) {
            Long l = (Long) objArr[0];
            if (j == l.longValue()) {
                this.I0 = getMessagesController().h1(l.longValue(), false, null);
                aa1 aa1Var = this.H0;
                if (aa1Var != null) {
                    aa1Var.a(!this.fragmentBeginToShow);
                }
                A0(false);
            }
        } else if (i == op7.f0) {
            Z0(false, false);
            S0(true);
        } else if (i != op7.u5 && i == op7.s) {
            removeSelfFromStack(true);
        }
        if (i == op7.h0 && getParentActivity() != null && this.inPreviewMode && hm.O1()) {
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
    public final TLRPC.Chat e() {
        return getMessagesController().N0(Long.valueOf(this.a));
    }

    @Override
    public final be2 getGroupCall() {
        be2 be2Var = this.I0;
        if (be2Var != null && (be2Var.b instanceof TLRPC.TL_groupCall)) {
            return be2Var;
        }
        return null;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        q2c q2cVar = this.s0;
        if (q2cVar != null && q2cVar.a0 != null) {
            int i = h75.h;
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
            i = brb.d6;
        } else {
            i = brb.s8;
        }
        int themedColor = getThemedColor(i);
        if (this.actionBar.z()) {
            themedColor = getThemedColor(brb.w8);
        }
        if (co2.h(themedColor) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final k15 j() {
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
                D0();
                return false;
            }
        } else if (this.t0) {
            if (z) {
                this.actionBar.D(this.q0.T(false));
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
            aVar.p(true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        ye7 messagesController = getMessagesController();
        long j = this.a;
        messagesController.f3(0, j, true);
        long j2 = -j;
        this.e1 = getMessagesController().C4(j2);
        op7.f(this.currentAccount).b(this, op7.y5);
        op7.f(this.currentAccount).b(this, op7.q3);
        op7.f(this.currentAccount).b(this, op7.T);
        op7.f(this.currentAccount).b(this, op7.t5);
        op7.f(this.currentAccount).b(this, 2);
        op7.f(this.currentAccount).b(this, op7.r);
        op7.f(this.currentAccount).b(this, op7.v2);
        op7.f(this.currentAccount).b(this, op7.f0);
        op7.f(this.currentAccount).b(this, op7.u5);
        op7.f(this.currentAccount).b(this, op7.s);
        op7.f(this.currentAccount).b(this, op7.h0);
        Z0(false, false);
        g4a.s(this.currentAccount);
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(j));
        if (de2.T(N0)) {
            getMessagesController().k5(N0, this.classGuid, false, null);
        }
        Long valueOf = Long.valueOf(j);
        HashSet hashSet = s1;
        if (!hashSet.contains(valueOf)) {
            hashSet.add(Long.valueOf(j));
            TL_account.getNotifyExceptions getnotifyexceptions = new TL_account.getNotifyExceptions();
            TLRPC.TL_inputNotifyPeer tL_inputNotifyPeer = new TLRPC.TL_inputNotifyPeer();
            getnotifyexceptions.peer = tL_inputNotifyPeer;
            getnotifyexceptions.flags |= 1;
            tL_inputNotifyPeer.peer = getMessagesController().k1(j2);
            getConnectionsManager().sendRequest(getnotifyexceptions, null);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        this.P0.e();
        op7.f(this.currentAccount).n(this, op7.y5);
        op7.f(this.currentAccount).n(this, op7.q3);
        op7.f(this.currentAccount).n(this, op7.T);
        op7.f(this.currentAccount).n(this, op7.t5);
        op7.f(this.currentAccount).n(this, 2);
        op7.f(this.currentAccount).n(this, op7.r);
        op7.f(this.currentAccount).n(this, op7.v2);
        op7.f(this.currentAccount).n(this, op7.f0);
        op7.f(this.currentAccount).n(this, op7.u5);
        op7.f(this.currentAccount).n(this, op7.s);
        op7.f(this.currentAccount).n(this, op7.h0);
        ye7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat N0 = messagesController.N0(Long.valueOf(j));
        if (de2.T(N0)) {
            getMessagesController().k5(N0, this.classGuid, true, null);
        }
        super.onFragmentDestroy();
        if (this.e1) {
            this.e1 = false;
            getMessagesController().m4(-j);
        }
        bl3 bl3Var = this.N0;
        if (bl3Var != null && bl3Var.H3 != null) {
            bl3Var.getActionBar().setSearchAvatarImageView(null);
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
        s1c s1cVar = getMessagesController().h4;
        LongSparseIntArray longSparseIntArray = s1cVar.r;
        long j = this.a;
        longSparseIntArray.put(j, longSparseIntArray.get(j, 0) + 1);
        s1cVar.y(j, true);
        this.H = false;
        hm.V3(this.O);
        this.H = true;
        setBulletinDelegate(new s20(this, (byte) 22));
        if (this.inPreviewMode && !getMessagesController().w2(-j)) {
            finishFragment();
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        if (rha.o() != 0 && this.U0) {
            P0(f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        int b;
        super.onThemeColorsChanged();
        h15 h15Var = this.l1;
        if (h15Var != null) {
            h15Var.a(getThemedColor(brb.d6));
        }
        if (this.X0 != null && (b = sqb.b(getThemedColor(brb.Ue))) != this.r1) {
            this.r1 = b;
            brb.F1(this.X0.getBackground(), b, true);
        }
        for (int i = 0; i < 2; i++) {
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.J(getThemedColor(brb.G8), true);
            this.actionBar.K(getThemedColor(brb.E8), false, true);
            this.actionBar.K(getThemedColor(brb.F8), true, true);
            this.actionBar.L(getThemedColor(brb.I5), true);
        }
        fi9 fi9Var = this.Q0;
        if (fi9Var != null && (fi9Var.getForeground() instanceof ColorDrawable)) {
            ((ColorDrawable) this.Q0.getForeground()).setColor(co2.p(getThemedColor(brb.d6), 100));
        }
        T0();
        try {
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setActionModeColor(getThemedColor(brb.d6));
            }
            ej3 ej3Var = this.x;
            if (ej3Var != null) {
                ej3Var.h();
            }
            if (this.actionBar != null && this.c1) {
                X0();
            }
            NumberTextView numberTextView = this.d0;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(brb.y8));
            }
            r7 r7Var = this.q0;
            if (r7Var != null && r7Var.getSearchField() != null) {
                this.q0.getSearchField().setCursorColor(getThemedColor(brb.Ne));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        sj3 sj3Var;
        fi9 fi9Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (fi9Var = this.Q0) != null) {
            if (fi9Var.getParent() != null) {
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
                bl3 bl3Var = this.M0;
                if (bl3Var != null) {
                    bl3Var.removeSelfFromStack();
                }
            } else if (this.J) {
                removeSelfFromStack();
                bl3 bl3Var2 = this.N0;
                if (bl3Var2 != null && (sj3Var = bl3Var2.H3) != null && sj3Var.c()) {
                    this.N0.H3.a();
                }
            }
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        fi9 fi9Var = this.Q0;
        if (fi9Var != null && fi9Var.getVisibility() == 0) {
            fi9 fi9Var2 = this.Q0;
            if (z) {
                fi9Var2.setAlpha(1.0f - f);
            } else {
                fi9Var2.setAlpha(f);
            }
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        this.P0.d();
    }

    @Override
    public final i92 p() {
        return this.f;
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
    public final void setPreviewOpenedProgress(float f) {
        i92 i92Var = this.f;
        if (i92Var != null) {
            i92Var.setAlpha(f);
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
        i92 i92Var = this.f;
        if (i92Var != null) {
            i92Var.setAlpha(f);
            this.f.setTranslationX((1.0f - f) * hm.L(40.0f));
        }
    }

    @Override
    public final void u() {
        this.O.A0(0);
    }

    public final void x0(boolean z) {
        float f;
        boolean z2;
        sj3 sj3Var;
        this.t0 = z;
        ValueAnimator valueAnimator = this.Z0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Z0.cancel();
        }
        if (this.b1 == null) {
            wlc l = this.s0.l(8, false);
            this.b1 = l;
            if (this.N0 != null) {
                asb.h(brb.d6, getResourceProvider(), l);
            }
            this.e.addView(this.b1, dve.c(44.0f, -1));
        }
        float f2 = this.X;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.Z0 = ValueAnimator.ofFloat(f2, f);
        hm.T3(this.s0, false, 1.0f, true, true);
        bl3 bl3Var = this.N0;
        if (bl3Var != null && (sj3Var = bl3Var.H3) != null) {
            sj3Var.N = !z;
        }
        if (!z && this.s0.getVisibility() == 0 && this.s0.getAlpha() == 1.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a1 = z2;
        this.Z0.addUpdateListener(new w1c(this, (byte) 0));
        this.s0.setVisibility(0);
        if (!z) {
            this.r0.setVisibility(0);
        } else {
            hm.V2(getParentActivity(), this.classGuid);
            U0(false);
        }
        this.Z0.addListener(new e2c(this, z, (byte) 0));
        this.Z0.setDuration(200L);
        this.Z0.setInterpolator(r53.f);
        this.Z0.start();
        op7.e().k(op7.u4, Boolean.TRUE);
    }

    public final void y0() {
        as3 as3Var;
        View view;
        a aVar;
        float f;
        int i;
        if (Build.VERSION.SDK_INT >= 31 && (as3Var = this.i1) != null) {
            int L = hm.L(48.0f);
            int L2 = hm.L(48.0f) + ((int) this.V0.c(hm.L(14.0f)));
            bl3 bl3Var = this.N0;
            if (bl3Var != null) {
                view = bl3Var.fragmentView;
                aVar = bl3Var.getActionBar();
            } else {
                view = this.fragmentView;
                aVar = this.actionBar;
            }
            int measuredHeight = (view.getMeasuredHeight() - this.h1) - hm.L(8.0f);
            this.p1.set(0.0f, -L, view.getMeasuredWidth(), aVar.getMeasuredHeight() + L + L2);
            RectF rectF = this.q1;
            rectF.set(0.0f, measuredHeight - hm.L(56.0f), view.getMeasuredWidth(), measuredHeight);
            if (ga6.e(262144)) {
                f = 0.0f;
            } else {
                f = -hm.L(48.0f);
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

    @Override
    public final k15 z() {
        return this.k1;
    }

    public final void z0() {
        x1c x1cVar;
        s1c s1cVar = this.s;
        long j = this.a;
        if (!s1cVar.e(j) && (x1cVar = this.G) != null) {
            int M0 = x1cVar.M0();
            if (this.b.isEmpty() || M0 >= this.r.b() - 5) {
                s1cVar.o(j);
            }
            B0();
        }
    }

    @Override
    public final void F() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void J(int i, int i2, int i3, int i4, boolean z, boolean z2) {
    }
}
