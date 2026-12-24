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
public class scc extends e implements tw7, k02, pq6 {
    public static final HashSet s1 = new HashSet();
    public boolean A0;
    public HashSet B0;
    public boolean C0;
    public boolean D0;
    public byte E;
    public o42 E0;
    public boolean F;
    public jcc F0;
    public wbc G;
    public FrameLayout G0;
    public boolean H;
    public ja1 H0;
    public boolean I;
    public ze2 I0;
    public boolean J;
    public hcc J0;
    public TLRPC.ChatFull K;
    public boolean K0;
    public boolean L;
    public fh9 L0;
    public anc M;
    public om3 M0;
    public boolean N;
    public om3 N0;
    public fcc O;
    public boolean O0;
    public ybc P;
    public final qo P0;
    public rcc Q;
    public g19 Q0;
    public c8 R;
    public long R0;
    public c8 S;
    public p02 S0;
    public c8 T;
    public float T0;
    public c8 U;
    public boolean U0;
    public c8 V;
    public rm3 V0;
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
    public nwc b1;
    public int c;
    public boolean c0;
    public boolean c1;
    public bcc d;
    public NumberTextView d0;
    public pcc d1;
    public lnb e;
    public t7 e0;
    public boolean e1;
    public z92 f;
    public t7 f0;
    public int f1;
    public t7 g0;
    public int g1;
    public wt4 h;
    public t7 h0;
    public int h1;
    public t7 i0;
    public final wt3 i1;
    public t7 j0;
    public final y55 j1;
    public c8 k0;
    public final y55 k1;
    public c8 l0;
    public final u55 l1;
    public c8 m0;
    public final sm0 m1;
    public wac n;
    public t7 n0;
    public fvc n1;
    public RadialProgressView o0;
    public final ArrayList o1;
    public y19 p0;
    public final RectF p1;
    public t7 q0;
    public final RectF q1;
    public final kcc r;
    public t7 r0;
    public int r1;
    public final sbc s;
    public occ s0;
    public boolean t0;
    public final boolean u0;
    public final boolean v0;
    public tcc w;
    public final boolean w0;
    public rk3 x;
    public final boolean x0;
    public int y;
    public final boolean y0;
    public String z0;

    public scc(Bundle bundle) {
        super(bundle);
        this.b = new ArrayList();
        this.r = new kcc(this);
        this.y = 0;
        this.F = true;
        this.H = true;
        this.W = true;
        this.X = 0.0f;
        this.b0 = new HashSet();
        this.C0 = false;
        this.P0 = new qo(new int[]{xw7.y5});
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
        this.W0 = !j47.v("topics_end_reached_", j, getUserConfig().j(), false);
        u55 u55Var = new u55();
        this.l1 = u55Var;
        u55Var.a(getThemedColor(p0c.X5));
        if (Build.VERSION.SDK_INT >= 31) {
            this.i1 = new wt3(false);
            this.j1 = new y55(null);
            y55 y55Var = new y55(null);
            this.k1 = y55Var;
            sm0 sm0Var = new sm0(y55Var, y55Var, y55Var);
            this.m1 = sm0Var;
            sm0Var.k = true;
            return;
        }
        this.i1 = null;
        this.j1 = null;
        this.k1 = null;
        this.m1 = new sm0(u55Var, u55Var, u55Var);
    }

    public static e G0(pk7 pk7Var, en7 en7Var, Bundle bundle) {
        long j = bundle.getLong("chat_id");
        if (j != 0) {
            TLRPC.Dialog S0 = pk7Var.S0(-j);
            if (S0 != null && S0.view_forum_as_messages) {
                return new zv1(bundle);
            }
            TLRPC.ChatFull N0 = pk7Var.N0(j);
            if (N0 == null) {
                N0 = en7Var.H0(j, true, new CountDownLatch(1), false, false, 0);
            }
            if (N0 != null && N0.view_forum_as_messages) {
                return new zv1(bundle);
            }
        }
        return new scc(bundle);
    }

    public static e H0(LaunchActivity launchActivity, Bundle bundle) {
        return G0(pk7.u1(launchActivity.P), en7.a0(launchActivity.P), bundle);
    }

    public static void N0(defpackage.zv1 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.scc.N0(zv1):void");
    }

    public static int r0(scc sccVar) {
        return sccVar.currentAccount;
    }

    public final void A0() {
        wbc wbcVar;
        sbc sbcVar = this.s;
        long j = this.a;
        if (!sbcVar.f(j) && (wbcVar = this.G) != null) {
            int M0 = wbcVar.M0();
            if (this.b.isEmpty() || M0 >= this.r.b() - 5) {
                sbcVar.p(j);
            }
            C0();
        }
    }

    @Override
    public final y55 B() {
        return this.k1;
    }

    public final void B0(boolean z) {
        String str;
        pk7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        ze2 ze2Var = this.I0;
        if (ze2Var != null && ((str = this.z0) != null || this.A0)) {
            syc.l(M0, str, false, Boolean.valueOf(!ze2Var.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.z0 = null;
            this.A0 = false;
        } else if (this.z0 != null && z && N0 != null && N0.call == null && this.fragmentView != null && getParentActivity() != null) {
            xu2.u(null, 2131748582, j41.b0(this), 2131624082, 36);
            this.z0 = null;
        }
    }

    public final void C0() {
        boolean z;
        sbc sbcVar = this.s;
        kp6 kp6Var = sbcVar.a;
        LongSparseIntArray longSparseIntArray = sbcVar.c;
        long j = this.a;
        if (longSparseIntArray.get(j, 0) == 1 && (kp6Var.f(j) == null || ((ArrayList) kp6Var.f(j)).isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        this.K0 = z;
        if (this.E0 != null) {
            ArrayList arrayList = this.b;
            if (arrayList.size() == 0 || (arrayList.size() == 1 && ((lcc) arrayList.get(0)).c != null && ((lcc) arrayList.get(0)).c.id == 1)) {
                this.E0.e(this.K0, this.fragmentBeginToShow);
            }
        }
        fcc fccVar = this.O;
        if (fccVar != null) {
            fccVar.R0(fccVar.E1());
        }
        V0(true);
    }

    @Override
    public final oya D() {
        return this.d;
    }

    public final void D0() {
        int i;
        float f;
        float f2;
        om3 om3Var = this.N0;
        float f3 = 0.0f;
        if (om3Var != null) {
            int M = bm.M(14.0f);
            rm3 rm3Var = om3Var.L1;
            if (rm3Var != null) {
                f = rm3Var.c(M);
            } else {
                f = 0.0f;
            }
            float f4 = f + 0.0f;
            rm3 rm3Var2 = this.V0;
            if (rm3Var2 != null) {
                float M2 = bm.M(7.0f);
                rm3 rm3Var3 = this.N0.L1;
                if (rm3Var3 != null) {
                    f2 = rm3Var3.getMetadata().c.a;
                } else {
                    f2 = 0.0f;
                }
                rm3Var2.setTranslationY(f4 - (f2 * M2));
                rm3 rm3Var4 = this.V0;
                int M3 = bm.M(14.0f);
                int M4 = bm.M(7.0f);
                rm3 rm3Var5 = this.N0.L1;
                if (rm3Var5 != null) {
                    f3 = rm3Var5.getMetadata().c.a;
                }
                f3 = rm3Var4.c(bm.Y1(f3, M3, M4)) + f4;
            } else {
                f3 = f4;
            }
        } else {
            rm3 rm3Var6 = this.V0;
            if (rm3Var6 != null) {
                f3 = 0.0f + rm3Var6.c(bm.M(14.0f));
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

    public final void E0() {
        this.b0.clear();
        this.actionBar.B();
        bm.Z3(this.O);
        W0();
    }

    public final void F0(HashSet hashSet, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String J0 = wi6.J0(hashSet.size(), "DeleteTopics");
        de deVar = alertDialog$Builder.a;
        deVar.S = J0;
        ArrayList arrayList = new ArrayList(hashSet);
        if (hashSet.size() == 1) {
            deVar.U = wi6.a0(null, null, 2131751454, this.s.g(this.a, ((Integer) arrayList.get(0)).intValue()).title);
        } else {
            deVar.U = wi6.M0(2131751453, null);
        }
        alertDialog$Builder.j(wi6.M0(2131751554, null), new mu(this, hashSet, arrayList, runnable, (byte) 27));
        alertDialog$Builder.g(wi6.M0(2131752564, null), new cub((byte) 23));
        deVar.show();
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            r1c.X(textView, p0c.k7, getResourceProvider());
        }
    }

    public final void I0(boolean z, boolean z2) {
        boolean z3 = true;
        this.h.e(!z, (this.fragmentBeginToShow && z2) ? false : false);
    }

    public final void J0(View view) {
        long j;
        if (getParentLayout() != null && !((ActionBarLayout) getParentLayout()).v() && (view instanceof pcc)) {
            TLRPC.TL_forumTopic tL_forumTopic = ((pcc) view).N;
            pk7 messagesController = getMessagesController();
            long j2 = this.a;
            long j3 = -j2;
            boolean C2 = messagesController.C2(j3);
            if (tL_forumTopic == null) {
                j = 0;
            } else if (C2) {
                j = qi3.n(tL_forumTopic.from_id);
            } else {
                j = tL_forumTopic.id;
            }
            if (this.u0) {
                tcc tccVar = this.w;
                if (tccVar != null) {
                    vcc vccVar = tccVar.a;
                    Bundle bundle = new Bundle();
                    ycc yccVar = vccVar.a;
                    bundle.putLong("dialog_id", yccVar.c);
                    bundle.putLong("topic_id", tL_forumTopic.id);
                    bundle.putBoolean("exception", true);
                    b69 b69Var = new b69(bundle, null);
                    b69Var.s = new n2a(vccVar, tL_forumTopic, (byte) 18);
                    yccVar.presentFragment(b69Var);
                }
                om3 om3Var = this.M0;
                if (om3Var != null) {
                    om3Var.k3(j3, j, true, this);
                }
            } else if (this.b0.size() > 0) {
                S0(view);
            } else {
                if (this.inPreviewMode && bm.S1()) {
                    for (e eVar : getParentLayout().getFragmentStack()) {
                        if (eVar instanceof om3) {
                            om3 om3Var2 = (om3) eVar;
                            if (om3Var2.K3()) {
                                dn7 dn7Var = om3Var2.r2;
                                if (dn7Var.a == j3 && dn7Var.b == j) {
                                    return;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    this.R0 = j;
                    a1(false, false);
                }
                ps4.m(this, j2, tL_forumTopic, 0);
            }
        }
    }

    @Override
    public final boolean K() {
        return false;
    }

    public final boolean K0(View view, float f) {
        if (this.u0 || getParentLayout() == null || ((ActionBarLayout) getParentLayout()).v()) {
            return false;
        }
        if (!this.actionBar.C() && !bm.S1() && (view instanceof pcc)) {
            pcc pccVar = (pcc) view;
            if (pccVar.Y(f)) {
                R0(pccVar);
                this.O.P0(true);
                this.O.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                return false;
            }
        }
        S0(view);
        try {
            view.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        return true;
    }

    public final boolean L0(TLRPC.TL_error tL_error) {
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        SharedPreferences.Editor edit = pk7.u1(this.currentAccount).Z3.edit();
        edit.putLong("dialog_join_requested_time_" + (-this.a), System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean V = bf2.V(f());
        int i = j36.p1;
        j36.A0(parentActivity, this, j41.b0(this), V);
        T0(true);
        return false;
    }

    @Override
    public final long M() {
        return 0L;
    }

    public final void M0(boolean z) {
        int i;
        TLRPC.Chat f;
        TLRPC.ChatPhoto chatPhoto;
        if (z && (f = f()) != null && ((chatPhoto = f.photo) == null || (chatPhoto instanceof TLRPC.TL_chatPhotoEmpty))) {
            z = false;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", this.a);
        ProfileActivity profileActivity = new ProfileActivity(bundle, this.f.getSharedMediaPreloader());
        profileActivity.E3(this.K);
        if (this.fragmentView.getMeasuredHeight() > this.fragmentView.getMeasuredWidth() && this.f.getAvatarImageView().getImageReceiver().B() && z) {
            i = 2;
        } else {
            i = 1;
        }
        profileActivity.L3(i);
        presentFragment(profileActivity);
    }

    public final void O0(int i) {
        int i2;
        int i3;
        if (this.N != i) {
            this.N = i;
            anc ancVar = this.M;
            if (i == 0) {
                i2 = p0c.mf;
            } else {
                i2 = p0c.k7;
            }
            ancVar.setTextColorKey(i2);
            ImageView imageView = this.X0;
            if (i == 1) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            imageView.setVisibility(i3);
            T0(false);
        }
    }

    public final void P0(boolean z) {
        if (hqa.o() == 0) {
            return;
        }
        bcc bccVar = this.d;
        if (bccVar != null) {
            if (z) {
                bccVar.setLayerType(2, null);
                bccVar.setClipChildren(false);
                bccVar.setClipToPadding(false);
            } else {
                bccVar.setLayerType(0, null);
                bccVar.setClipChildren(true);
                bccVar.setClipToPadding(true);
            }
        }
        this.d.requestLayout();
        this.actionBar.requestLayout();
    }

    public final void Q0(float f) {
        if (hqa.o() != 0) {
            this.T0 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            fcc fccVar = this.O;
            if (fccVar != null) {
                float z = j47.z(1.0f, this.T0, 0.05f, 1.0f);
                fccVar.setPivotX(0.0f);
                fccVar.setPivotY(0.0f);
                fccVar.setScaleX(z);
                fccVar.setScaleY(z);
                this.actionBar.setPivotX(0.0f);
                this.actionBar.setPivotY(0.0f);
                this.actionBar.setScaleX(z);
                this.actionBar.setScaleY(z);
            }
        }
    }

    public final void R0(ii3 ii3Var) {
        boolean z;
        long j;
        try {
            ii3Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        ?? r3 = {new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232594, 1, getResourceProvider(), getParentActivity())};
        final TLRPC.TL_forumTopic tL_forumTopic = ii3Var.N;
        se2 se2Var = new se2(getParentActivity(), this.currentAccount, r3[0].getSwipeBack(), false, new acc(this, tL_forumTopic), getResourceProvider());
        int b = r3[0].b(se2Var.f);
        se2Var.o = true;
        long j2 = this.a;
        long j3 = -j2;
        se2Var.e(j3, tL_forumTopic.id, null);
        if (bf2.y(15, f())) {
            c8 c8Var = new c8(getParentActivity(), true, false);
            if (tL_forumTopic.pinned) {
                c8Var.k(wi6.M0(2131751408, null), 2131232427, null);
            } else {
                c8Var.k(wi6.M0(2131751409, null), 2131232307, null);
            }
            c8Var.setMinimumWidth(160);
            z = false;
            c8Var.setOnClickListener(new View.OnClickListener(this) {
                public final scc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    scc sccVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            scc sccVar2 = this.b;
                            sccVar2.D0 = true;
                            sccVar2.O0 = true;
                            sccVar2.s.u(sccVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, sccVar2);
                            sccVar2.finishPreviewFragment();
                            return;
                        case 1:
                            sccVar.O0 = true;
                            sccVar.s.A(tL_forumTopic2.id, sccVar.a, !tL_forumTopic2.closed);
                            sccVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            sccVar.F0(hashSet, new ns4(sccVar, (byte) 5));
                            return;
                    }
                }
            });
            r3[0].addView(c8Var);
        } else {
            z = false;
        }
        c8 c8Var2 = new c8(getParentActivity(), z, z);
        if (getMessagesController().r2(j3, tL_forumTopic.id, null)) {
            c8Var2.k(wi6.M0(2131743326, null), 2131232270, null);
        } else {
            c8Var2.k(wi6.M0(2131747976, null), 2131232426, null);
        }
        c8Var2.setMinimumWidth(160);
        c8Var2.setOnClickListener(new dg(this, tL_forumTopic, (Serializable) r3, b, (byte) 7));
        boolean z2 = false;
        r3[0].addView(c8Var2);
        if (bf2.i(this.currentAccount, f(), tL_forumTopic)) {
            c8 c8Var3 = new c8(getParentActivity(), false, false);
            if (tL_forumTopic.closed) {
                c8Var3.k(wi6.M0(2131745673, null), 2131232420, null);
            } else {
                c8Var3.k(wi6.M0(2131751995, null), 2131232418, null);
            }
            c8Var3.setMinimumWidth(160);
            c8Var3.setOnClickListener(new View.OnClickListener(this) {
                public final scc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    scc sccVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            scc sccVar2 = this.b;
                            sccVar2.D0 = true;
                            sccVar2.O0 = true;
                            sccVar2.s.u(sccVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, sccVar2);
                            sccVar2.finishPreviewFragment();
                            return;
                        case 1:
                            sccVar.O0 = true;
                            sccVar.s.A(tL_forumTopic2.id, sccVar.a, !tL_forumTopic2.closed);
                            sccVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            sccVar.F0(hashSet, new ns4(sccVar, (byte) 5));
                            return;
                    }
                }
            });
            z2 = false;
            r3[0].addView(c8Var3);
        }
        if (bf2.e(this.currentAccount, f(), tL_forumTopic)) {
            c8 c8Var4 = new c8(getParentActivity(), z2, true);
            c8Var4.k(wi6.J0(1, "DeleteTopics"), 2131232122, null);
            c8Var4.c(p0c.k7, p0c.j7);
            c8Var4.setMinimumWidth(160);
            c8Var4.setOnClickListener(new View.OnClickListener(this) {
                public final scc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    scc sccVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            scc sccVar2 = this.b;
                            sccVar2.D0 = true;
                            sccVar2.O0 = true;
                            sccVar2.s.u(sccVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, sccVar2);
                            sccVar2.finishPreviewFragment();
                            return;
                        case 1:
                            sccVar.O0 = true;
                            sccVar.s.A(tL_forumTopic2.id, sccVar.a, !tL_forumTopic2.closed);
                            sccVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            sccVar.F0(hashSet, new ns4(sccVar, (byte) 5));
                            return;
                    }
                }
            });
            r3[0].addView(c8Var4);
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
            this.parentLayout.getOverlayContainerView().addView(this.Q0, n6f.c(-1.0f, -1));
        }
        zv1 zv1Var = new zv1(j47.k(j2, "chat_id"));
        TLRPC.TL_forumTopic tL_forumTopic2 = ii3Var.N;
        if (C2) {
            j = qi3.n(tL_forumTopic2.from_id);
        } else {
            j = tL_forumTopic2.id;
        }
        ps4.a(zv1Var, dn7.a(j3, j));
        presentFragmentAsPreviewWithMenu(zv1Var, r3[0]);
    }

    public final void S0(android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.scc.S0(android.view.View):void");
    }

    public final void T0(boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.scc.T0(boolean):void");
    }

    public final void U0() {
        RadialProgressView radialProgressView = this.o0;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgressColor(getThemedColor(p0c.mf));
        this.h.updateColors();
        y19 y19Var = this.p0;
        int i = p0c.X5;
        y19Var.setBackgroundColor(getThemedColor(i));
        this.actionBar.setActionModeColor(getThemedColor(i));
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(getThemedColor(p0c.m8));
        }
        this.s0.setBackgroundColor(getThemedColor(i));
    }

    public final void V0(boolean z) {
        boolean z2;
        if (this.R == null) {
            return;
        }
        pk7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        int i = 0;
        if (!bf2.r0(getMessagesController().M0(Long.valueOf(j))) && bf2.w(15, M0) && !this.t0 && !this.u0 && !this.K0) {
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
        I0(!this.L, z);
    }

    @Override
    public final boolean W(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void W0() {
        boolean z;
        if (bf2.y(15, f()) && !this.b0.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (this.c0 != z) {
            this.c0 = z;
            kcc kccVar = this.r;
            kccVar.m(0, kccVar.b());
        }
    }

    public final void X0(float f) {
        this.X = f;
        Y0();
        this.c1 = true;
        float f2 = 1.0f - f;
        this.f.getTitleTextView().setAlpha(f2);
        this.f.getSubtitleTextView().setAlpha(f2);
        nwc nwcVar = this.b1;
        if (nwcVar != null) {
            nwcVar.setTranslationY((-bm.M(16.0f)) * f2);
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
            float z = ho4.z(1.0f, this.X, 0.02f, 0.98f);
            this.O.setScaleX(z);
            this.O.setScaleY(z);
        }
    }

    public final void Y0() {
        int themedColor = getThemedColor(p0c.p8);
        a aVar = this.actionBar;
        int i = p0c.s8;
        aVar.K(fp2.f(this.X, themedColor, getThemedColor(i)), false);
        this.actionBar.K(fp2.f(this.X, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.J(fp2.f(this.X, getThemedColor(p0c.n8), getThemedColor(p0c.t8)), false);
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(fp2.f(this.X, getThemedColor(p0c.m8), getThemedColor(p0c.X5)));
        }
    }

    public final void Z0() {
        o42 o42Var = this.E0;
        if (o42Var != null && o42Var.e != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
            gp2 gp2Var = new gp2(2131231252, 0);
            gp2Var.c(bm.M(16.0f));
            spannableStringBuilder.setSpan(gp2Var, 0, 1, 0);
            if (bf2.y(15, f())) {
                this.E0.e.setText(bm.K2(bm.W2(wi6.M0(2131747733, null)), spannableStringBuilder, "%s"));
                return;
            }
            String M0 = wi6.M0(2131750388, null);
            TLRPC.TL_forumTopic g = getMessagesController().j4.g(this.a, 1L);
            if (g != null) {
                M0 = g.title;
            }
            this.E0.e.setText(bm.W2(wi6.a0("NoTopicsDescriptionUser", null, 2131747732, M0)));
        }
    }

    @Override
    public final long a() {
        return -this.a;
    }

    public final void a1(boolean z, boolean z2) {
        wbc wbcVar;
        hcc hccVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (!z && this.O0) {
            z = true;
        }
        this.O0 = false;
        sbc sbcVar = this.s;
        long j = this.a;
        ArrayList m = sbcVar.m(j);
        if (m != null) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            hcc hccVar2 = null;
            if (moc.w(pk7.u1(this.currentAccount).Z1(Long.valueOf(-j))) && this.v0) {
                arrayList.add(new lcc(3, null));
            }
            for (int i = 0; i < m.size(); i++) {
                HashSet hashSet = this.B0;
                if (hashSet == null || !hashSet.contains(Integer.valueOf(((TLRPC.TL_forumTopic) m.get(i)).id))) {
                    arrayList.add(new lcc(0, (TLRPC.TL_forumTopic) m.get(i)));
                }
            }
            if (!arrayList.isEmpty() && !sbcVar.f(j) && this.W0) {
                arrayList.add(new lcc(1, null));
            }
            int size2 = arrayList.size();
            if (this.fragmentBeginToShow && z2 && size2 > size) {
                this.L0.b(size + 4);
                z = false;
            }
            this.y = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                lcc lccVar = (lcc) arrayList.get(i2);
                if (lccVar != null && (tL_forumTopic = lccVar.c) != null && tL_forumTopic.hidden) {
                    this.y++;
                }
            }
            fcc fccVar = this.O;
            if (fccVar != null) {
                li9 itemAnimator = fccVar.getItemAnimator();
                if (z) {
                    hccVar = this.J0;
                } else {
                    hccVar = null;
                }
                if (itemAnimator != hccVar) {
                    fcc fccVar2 = this.O;
                    if (z) {
                        hccVar2 = this.J0;
                    }
                    fccVar2.setItemAnimator(hccVar2);
                }
            }
            kcc kccVar = this.r;
            if (kccVar != null) {
                kccVar.E(arrayList2, arrayList);
            }
            if ((this.D0 || size == 0) && (wbcVar = this.G) != null) {
                wbcVar.g1(0, 0);
                this.D0 = false;
            }
        }
        C0();
        Z0();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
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
        int i3;
        boolean z2;
        float f;
        boolean z3;
        byte b;
        boolean z4;
        SpannableStringBuilder spannableStringBuilder;
        float f2;
        float f3;
        tr5 tr5Var;
        tr5 tr5Var2;
        om3 om3Var = this.N0;
        if (om3Var != null && om3Var.X) {
            i = bm.M(72.0f);
        } else {
            i = 0;
        }
        this.f1 = i;
        om3 om3Var2 = this.N0;
        if (om3Var2 != null && om3Var2.X) {
            i2 = bm.M(64.0f);
        } else {
            i2 = 0;
        }
        this.g1 = i2;
        bcc bccVar = new bcc(this, context);
        this.d = bccVar;
        this.fragmentView = bccVar;
        r1c.h(p0c.X5, getResourceProvider(), bccVar);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setClipContent(true);
        a aVar = this.actionBar;
        if ((!bm.S1() || ((tr5Var2 = this.parentLayout) != null && ((ActionBarLayout) tr5Var2).b)) && !this.inPreviewMode) {
            z = true;
        } else {
            z = false;
        }
        aVar.setOccupyStatusBar(z);
        if (this.inPreviewMode) {
            this.actionBar.setBackgroundColor(0);
            this.actionBar.setInterceptTouches(false);
        }
        this.actionBar.setBackButtonDrawable(new pe0(false));
        this.actionBar.setActionBarMenuOnItemClick(new ecc(this, context));
        this.actionBar.setOnClickListener(new View.OnClickListener(this) {
            public final scc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                t7 t7Var;
                byte b2 = r2;
                scc sccVar = this.b;
                switch (b2) {
                    case 0:
                        if (!sccVar.t0) {
                            sccVar.M0(false);
                            return;
                        }
                        return;
                    case 1:
                        sccVar.presentFragment(yac.f0(sccVar.a, 0L));
                        return;
                    case 2:
                        sccVar.getMessagesController().h2(-sccVar.a, null, sccVar.f());
                        sccVar.T0(false);
                        return;
                    case 3:
                        sccVar.finishPreviewFragment();
                        return;
                    default:
                        om3 om3Var3 = sccVar.N0;
                        if (om3Var3 != null && (t7Var = om3Var3.k0) != null) {
                            t7Var.performClick();
                            return;
                        }
                        return;
                }
            }
        });
        s6 w = this.actionBar.w();
        if (this.N0 != null) {
            t7 a = w.a(0, 2131232516);
            this.q0 = a;
            a.setOnClickListener(new View.OnClickListener(this) {
                public final scc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    t7 t7Var;
                    byte b2 = r2;
                    scc sccVar = this.b;
                    switch (b2) {
                        case 0:
                            if (!sccVar.t0) {
                                sccVar.M0(false);
                                return;
                            }
                            return;
                        case 1:
                            sccVar.presentFragment(yac.f0(sccVar.a, 0L));
                            return;
                        case 2:
                            sccVar.getMessagesController().h2(-sccVar.a, null, sccVar.f());
                            sccVar.T0(false);
                            return;
                        case 3:
                            sccVar.finishPreviewFragment();
                            return;
                        default:
                            om3 om3Var3 = sccVar.N0;
                            if (om3Var3 != null && (t7Var = om3Var3.k0) != null) {
                                t7Var.performClick();
                                return;
                            }
                            return;
                    }
                }
            });
        } else {
            t7 a2 = w.a(0, 2131232516);
            this.q0 = a2;
            a2.N();
            a2.K(new y20(this, (byte) 24));
            this.q0.setSearchPaddingStart(56);
            this.q0.setSearchFieldHint(wi6.M0(2131745426, null));
            EditTextBoldCursor searchField = this.q0.getSearchField();
            r1c.X(searchField, p0c.A6, getResourceProvider());
            r1c.D(searchField, p0c.Bj, getResourceProvider());
            r1c.v(searchField, p0c.He, getResourceProvider());
        }
        boolean z5 = w.c;
        a aVar2 = w.b;
        if (z5) {
            i3 = aVar2.r0;
        } else {
            i3 = aVar2.q0;
        }
        t7 b2 = w.b(0, 2131231252, null, i3, null, bm.M(48.0f), null, null);
        this.r0 = b2;
        b2.setContentDescription(wi6.M0(2131754834, null));
        this.r0.e(1, 2131232127, wi6.M0(2131743481, null));
        this.S = this.r0.e(2, 2131232059, wi6.M0(2131754394, null));
        t7 t7Var = this.r0;
        this.U = t7Var.d(14, 0, new cd9(2131623944, bm.M(24.0f), bm.M(24.0f)), wi6.M0(2131753572, null), true, false, t7Var.n0);
        this.R = this.r0.e(3, 2131232419, wi6.M0(2131751658, null));
        this.V = this.r0.e(15, 2131232347, wi6.M0(2131745820, null));
        this.T = this.r0.d(11, 2131232209, null, wi6.M0(2131748659, null), true, false, null);
        z92 z92Var = new z92(context, this, false, this.resourceProvider);
        this.f = z92Var;
        z92Var.getAvatarImageView().setRoundRadius(bm.M(16.0f));
        z92 z92Var2 = this.f;
        if ((!bm.S1() || ((tr5Var = this.parentLayout) != null && ((ActionBarLayout) tr5Var).b)) && !this.inPreviewMode) {
            z2 = true;
        } else {
            z2 = false;
        }
        z92Var2.setOccupyStatusBar(z2);
        z92 z92Var3 = this.f;
        long j = -this.a;
        if (j < 0) {
            f = 16.0f;
            z3 = true;
        } else {
            f = 16.0f;
            z3 = false;
        }
        z92Var3.b = z3;
        z92Var3.setClipChildren(false);
        this.actionBar.addView(this.f, 0, n6f.d(-2, -1.0f, 51, 56.0f, 0.0f, 86.0f, 0.0f));
        if (!this.u0) {
            this.f.getAvatarImageView().setOnClickListener(new h6(this, (byte) 17));
        }
        this.O = new fcc(this, context);
        rwc rwcVar = new rwc(this.d);
        ViewGroup viewGroup = this.d;
        sm0 sm0Var = this.m1;
        sm0Var.h = rwcVar;
        sm0Var.i = viewGroup;
        fcc fccVar = this.O;
        om3 om3Var3 = this.N0;
        if (om3Var3 != null) {
            viewGroup = (ViewGroup) om3Var3.getFragmentView();
        }
        fcc fccVar2 = this.O;
        Objects.requireNonNull(fccVar2);
        this.n1 = new fvc(fccVar, viewGroup, new fj5(fccVar2, (byte) 2));
        this.O.J0(new ns4(this, (byte) 6));
        SpannableString spannableString = new SpannableString("#");
        os4 c = ps4.c(getParentActivity(), 0.85f, -1, false);
        c.setBounds(0, bm.M(2.0f), bm.M(f), bm.M(18.0f));
        spannableString.setSpan(new ImageSpan(c, 2), 0, 1, 33);
        rk3 rk3Var = new rk3(this, bm.K2(wi6.M0(2131754714, null), spannableString, "#"), bm.K2(wi6.M0(2131754716, null), spannableString, "#"));
        this.x = rk3Var;
        rk3Var.b();
        if (this.F) {
            b = 2;
        } else {
            b = 0;
        }
        this.E = b;
        rk3 rk3Var2 = this.x;
        if (b != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        rk3Var2.X = z4;
        hcc hccVar = new hcc(this);
        this.O.setHideIfEmpty(false);
        hccVar.m = false;
        hccVar.C = false;
        fcc fccVar3 = this.O;
        this.J0 = hccVar;
        fccVar3.setItemAnimator(hccVar);
        this.O.setOnScrollListener(new icc(this, (byte) 0));
        fcc fccVar4 = this.O;
        fccVar4.X1 = true;
        fccVar4.Y1 = false;
        fh9 fh9Var = new fh9(fccVar4, true);
        this.L0 = fh9Var;
        this.O.setItemsEnterAnimator(fh9Var);
        this.O.setOnItemClickListener(new fe9(this, (byte) 25));
        this.O.setOnItemLongClickListener(new ubc(this));
        this.O.setOnScrollListener(new icc(this, (byte) 1));
        fcc fccVar5 = this.O;
        wbc wbcVar = new wbc(this);
        this.G = wbcVar;
        fccVar5.setLayoutManager(wbcVar);
        this.O.setAdapter(this.r);
        this.O.setClipToPadding(false);
        this.O.l(new xbc(this));
        rcc rccVar = new rcc(this);
        this.Q = rccVar;
        ybc ybcVar = new ybc(this, rccVar);
        this.P = ybcVar;
        ybcVar.h(this.O);
        this.d.addView(this.O, n6f.c(-1.0f, -1));
        ((ViewGroup.MarginLayoutParams) this.O.getLayoutParams()).topMargin = -bm.M(100.0f);
        wt4 wt4Var = new wt4(this.resourceProvider, getParentActivity(), false);
        this.h = wt4Var;
        this.d.addView(wt4Var, wt4.b());
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final scc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                t7 t7Var2;
                byte b22 = r2;
                scc sccVar = this.b;
                switch (b22) {
                    case 0:
                        if (!sccVar.t0) {
                            sccVar.M0(false);
                            return;
                        }
                        return;
                    case 1:
                        sccVar.presentFragment(yac.f0(sccVar.a, 0L));
                        return;
                    case 2:
                        sccVar.getMessagesController().h2(-sccVar.a, null, sccVar.f());
                        sccVar.T0(false);
                        return;
                    case 3:
                        sccVar.finishPreviewFragment();
                        return;
                    default:
                        om3 om3Var32 = sccVar.N0;
                        if (om3Var32 != null && (t7Var2 = om3Var32.k0) != null) {
                            t7Var2.performClick();
                            return;
                        }
                        return;
                }
            }
        });
        this.h.c.setImageResource(2131231274);
        this.h.c.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.h.c.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        this.h.setContentDescription(wi6.M0(2131751658, null));
        po4 po4Var = new po4(context, null);
        po4Var.setViewType(24);
        po4Var.setVisibility(8);
        po4Var.x = true;
        wac wacVar = new wac(context, (byte) 1);
        TextView textView = new TextView(context);
        wacVar.d = textView;
        if (wi6.a0) {
            spannableStringBuilder = new SpannableStringBuilder("  ");
            spannableStringBuilder.setSpan(new gp2(2131230877, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) wi6.M0(2131743736, null));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(wi6.M0(2131743736, null));
            spannableStringBuilder.append((CharSequence) "  ");
            spannableStringBuilder.setSpan(new gp2(2131230875, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        }
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setLayerType(2, null);
        r1c.X(textView, p0c.s6, getResourceProvider());
        boolean z6 = wi6.a0;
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
        wacVar.addView(textView, n6f.d(-2, -2.0f, 81, f2, 0.0f, f3, 32.0f));
        this.n = wacVar;
        textView.setAlpha(0.0f);
        o42 o42Var = new o42(this, context, po4Var);
        this.E0 = o42Var;
        try {
            o42Var.b.getImageReceiver().L(2);
        } catch (Exception unused) {
        }
        this.E0.e(this.K0, this.fragmentBeginToShow);
        this.E0.d.setText(wi6.M0(2131747735, null));
        Z0();
        this.n.addView(po4Var);
        this.n.addView(this.E0);
        this.d.addView(this.n);
        this.O.setEmptyView(this.n);
        this.p0 = new y19(context, (byte) 17);
        anc ancVar = new anc(context);
        this.M = ancVar;
        this.p0.addView(ancVar);
        this.d.addView(this.p0, n6f.e(-1, 51, 80));
        this.M.setOnClickListener(new zbc(this));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.o0 = radialProgressView;
        radialProgressView.setSize(bm.M(22.0f));
        this.o0.setVisibility(4);
        this.p0.addView(this.o0, n6f.e(30, 30, 17));
        ImageView imageView = new ImageView(context);
        this.X0 = imageView;
        imageView.setImageResource(2131231996);
        this.X0.setContentDescription(wi6.M0(2131751997, null));
        ImageView imageView2 = this.X0;
        int i4 = p0c.Oe;
        imageView2.setBackground(g0c.c(null, g0c.b(getThemedColor(i4))));
        r1c.s(this.X0, i4, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        this.X0.setScaleType(ImageView.ScaleType.CENTER);
        this.p0.addView(this.X0, n6f.d(36, 36.0f, 53, 0.0f, 6.0f, 2.0f, 0.0f));
        this.X0.setOnClickListener(new View.OnClickListener(this) {
            public final scc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                t7 t7Var2;
                byte b22 = r2;
                scc sccVar = this.b;
                switch (b22) {
                    case 0:
                        if (!sccVar.t0) {
                            sccVar.M0(false);
                            return;
                        }
                        return;
                    case 1:
                        sccVar.presentFragment(yac.f0(sccVar.a, 0L));
                        return;
                    case 2:
                        sccVar.getMessagesController().h2(-sccVar.a, null, sccVar.f());
                        sccVar.T0(false);
                        return;
                    case 3:
                        sccVar.finishPreviewFragment();
                        return;
                    default:
                        om3 om3Var32 = sccVar.N0;
                        if (om3Var32 != null && (t7Var2 = om3Var32.k0) != null) {
                            t7Var2.performClick();
                            return;
                        }
                        return;
                }
            }
        });
        this.X0.setVisibility(8);
        T0(false);
        lnb lnbVar = new lnb((byte) 3, context, this);
        this.e = lnbVar;
        if (this.N0 == null) {
            this.d.addView(lnbVar, n6f.e(-1, -1, 119));
        }
        occ occVar = new occ(this, context);
        this.s0 = occVar;
        occVar.setVisibility(8);
        this.e.addView(this.s0, n6f.d(-1, -1.0f, 119, 0.0f, 44.0f, 0.0f, 0.0f));
        occ occVar2 = this.s0;
        int i5 = p0c.X5;
        r1c.h(i5, getResourceProvider(), occVar2);
        this.actionBar.setDrawBlurBackground(new ubc(this));
        getMessagesStorage().H0(this.a, true, null, true, false, 0);
        rm3 rm3Var = new rm3(context);
        this.V0 = rm3Var;
        rm3Var.setPadding(bm.M(11.0f), bm.M(21.0f), bm.M(11.0f), bm.M(21.0f));
        qm0 c2 = sm0Var.c(this.V0, v7e.o(this.resourceProvider), false);
        vu8.s(c2, bm.M(24.0f), 7.0f);
        this.V0.setBlurredBackground(c2);
        this.V0.setOnAnimatedHeightChangedListener(new ns4(this, (byte) 1));
        this.d.addView(this.V0, n6f.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
        TLRPC.Chat f4 = f();
        if (f4 != null) {
            p02 p02Var = new p02(this, f4);
            this.S0 = p02Var;
            this.V0.addView(p02Var.b(), n6f.o(-1, 40));
            this.V0.i(3, this.S0.b());
            this.V0.h(this.S0.b());
            p02 p02Var2 = this.S0;
            p02Var2.m = new ubc(this);
            TLRPC.ChatFull chatFull = this.K;
            p02Var2.j = chatFull;
            if (chatFull != null) {
                p02Var2.c(chatFull.requests_pending, chatFull.recent_requesters, false);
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
        FrameLayout.LayoutParams c3 = n6f.c(-2.0f, -1);
        if (this.inPreviewMode) {
            c3.topMargin = bm.m;
        }
        if (!isInPreviewMode()) {
            this.d.addView(this.actionBar, c3);
        }
        A0();
        g19 g19Var = new g19((byte) 15, context, this);
        this.Q0 = g19Var;
        g19Var.setForeground(new ColorDrawable(fp2.p(getThemedColor(i5), 100)));
        this.Q0.setFocusable(false);
        this.Q0.setImportantForAccessibility(2);
        this.Q0.setOnClickListener(new View.OnClickListener(this) {
            public final scc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                t7 t7Var2;
                byte b22 = r2;
                scc sccVar = this.b;
                switch (b22) {
                    case 0:
                        if (!sccVar.t0) {
                            sccVar.M0(false);
                            return;
                        }
                        return;
                    case 1:
                        sccVar.presentFragment(yac.f0(sccVar.a, 0L));
                        return;
                    case 2:
                        sccVar.getMessagesController().h2(-sccVar.a, null, sccVar.f());
                        sccVar.T0(false);
                        return;
                    case 3:
                        sccVar.finishPreviewFragment();
                        return;
                    default:
                        om3 om3Var32 = sccVar.N0;
                        if (om3Var32 != null && (t7Var2 = om3Var32.k0) != null) {
                            t7Var2.performClick();
                            return;
                        }
                        return;
                }
            }
        });
        this.Q0.setFitsSystemWindows(true);
        this.W = true;
        if (this.inPreviewMode && bm.S1()) {
            Iterator it = getParentLayout().getFragmentStack().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e eVar = (e) it.next();
                if (eVar instanceof om3) {
                    om3 om3Var4 = (om3) eVar;
                    if (om3Var4.K3()) {
                        dn7 dn7Var = om3Var4.r2;
                        if (dn7Var.a == j) {
                            this.R0 = dn7Var.b;
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
            a1(false, false);
        }
        T0(false);
        U0();
        if (bf2.R(f())) {
            getMessagesController().G0().a(j, new gr9(this, (byte) 27));
        }
        View view = this.fragmentView;
        ubc ubcVar = new ubc(this);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(view, ubcVar);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        int i3 = xw7.V;
        long j = this.a;
        if (i == i3) {
            TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) objArr[0];
            TLRPC.ChatParticipants chatParticipants = chatFull2.participants;
            if (chatParticipants != null && (chatFull = this.K) != null) {
                chatFull.participants = chatParticipants;
            }
            if (chatFull2.id == j) {
                T0(false);
                p02 p02Var = this.S0;
                if (p02Var != null) {
                    p02Var.j = chatFull2;
                    p02Var.c(chatFull2.requests_pending, chatFull2.recent_requesters, true);
                }
                B0(((Boolean) objArr[3]).booleanValue());
            }
        } else if (i == xw7.D5) {
            T0(false);
        } else if (i == xw7.v3) {
            if (j == (-((Long) objArr[2]).longValue())) {
                this.Y = (TL_stories.TL_premium_boostsStatus) objArr[0];
            }
        } else if (i == xw7.y5) {
            if (j == ((Long) objArr[0]).longValue()) {
                a1(false, true);
                if (objArr.length > 1 && ((Boolean) objArr[1]).booleanValue()) {
                    A0();
                }
                C0();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = pk7.w5;
            if (intValue == 8192) {
                T0(false);
            }
            if ((intValue & 512) > 0) {
                getMessagesController().j4.z(j, false);
                boolean canScrollVertically = this.O.canScrollVertically(-1);
                a1(true, false);
                if (!canScrollVertically) {
                    this.G.m0(0);
                }
            }
        } else if (i == xw7.r) {
            a1(false, false);
        } else if (i == xw7.x2) {
            Long l = (Long) objArr[0];
            if (j == l.longValue()) {
                this.I0 = getMessagesController().g1(l.longValue(), false, null);
                ja1 ja1Var = this.H0;
                if (ja1Var != null) {
                    ja1Var.a(!this.fragmentBeginToShow);
                }
                B0(false);
            }
        } else if (i == xw7.h0) {
            a1(false, false);
            T0(true);
        } else if (i != xw7.z5 && i == xw7.s) {
            removeSelfFromStack(true);
        }
        if (i == xw7.j0 && getParentActivity() != null && this.inPreviewMode && bm.S1()) {
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            long longValue = ((Long) objArr[0]).longValue();
            long longValue2 = ((Long) objArr[1]).longValue();
            if (longValue == (-j) && !booleanValue) {
                if (this.R0 != longValue2) {
                    this.R0 = longValue2;
                    a1(false, false);
                }
            } else if (this.R0 != 0) {
                this.R0 = 0L;
                a1(false, false);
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
    public final ze2 getGroupCall() {
        ze2 ze2Var = this.I0;
        if (ze2Var != null && (ze2Var.b instanceof TLRPC.TL_groupCall)) {
            return ze2Var;
        }
        return null;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        occ occVar = this.s0;
        if (occVar != null && occVar.a0 != null) {
            int i = ec5.h;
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
            i = p0c.X5;
        } else {
            i = p0c.m8;
        }
        int themedColor = getThemedColor(i);
        if (this.actionBar.C()) {
            themedColor = getThemedColor(p0c.q8);
        }
        if (fp2.h(themedColor) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final y55 j() {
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
                E0();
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
        pk7 messagesController = getMessagesController();
        long j = this.a;
        messagesController.g3(0, j, true);
        long j2 = -j;
        this.e1 = getMessagesController().E4(j2);
        xw7.f(this.currentAccount).b(this, xw7.D5);
        xw7.f(this.currentAccount).b(this, xw7.v3);
        xw7.f(this.currentAccount).b(this, xw7.V);
        xw7.f(this.currentAccount).b(this, xw7.y5);
        xw7.f(this.currentAccount).b(this, 2);
        xw7.f(this.currentAccount).b(this, xw7.r);
        xw7.f(this.currentAccount).b(this, xw7.x2);
        xw7.f(this.currentAccount).b(this, xw7.h0);
        xw7.f(this.currentAccount).b(this, xw7.z5);
        xw7.f(this.currentAccount).b(this, xw7.s);
        xw7.f(this.currentAccount).b(this, xw7.j0);
        a1(false, false);
        jca.r(this.currentAccount);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        if (bf2.T(M0)) {
            getMessagesController().m5(M0, this.classGuid, false, null);
        }
        Long valueOf = Long.valueOf(j);
        HashSet hashSet = s1;
        if (!hashSet.contains(valueOf)) {
            hashSet.add(Long.valueOf(j));
            TLMethod_account_getNotifyExceptions tLMethod_account_getNotifyExceptions = new TLMethod_account_getNotifyExceptions();
            TLRPC.TL_inputNotifyPeer tL_inputNotifyPeer = new TLRPC.TL_inputNotifyPeer();
            tLMethod_account_getNotifyExceptions.peer = tL_inputNotifyPeer;
            tL_inputNotifyPeer.peer = getMessagesController().l1(j2);
            getConnectionsManager().sendRequest(tLMethod_account_getNotifyExceptions, null);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        this.P0.e();
        xw7.f(this.currentAccount).n(this, xw7.D5);
        xw7.f(this.currentAccount).n(this, xw7.v3);
        xw7.f(this.currentAccount).n(this, xw7.V);
        xw7.f(this.currentAccount).n(this, xw7.y5);
        xw7.f(this.currentAccount).n(this, 2);
        xw7.f(this.currentAccount).n(this, xw7.r);
        xw7.f(this.currentAccount).n(this, xw7.x2);
        xw7.f(this.currentAccount).n(this, xw7.h0);
        xw7.f(this.currentAccount).n(this, xw7.z5);
        xw7.f(this.currentAccount).n(this, xw7.s);
        xw7.f(this.currentAccount).n(this, xw7.j0);
        pk7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (bf2.T(M0)) {
            getMessagesController().m5(M0, this.classGuid, true, null);
        }
        super.onFragmentDestroy();
        if (this.e1) {
            this.e1 = false;
            getMessagesController().o4(-j);
        }
        om3 om3Var = this.N0;
        if (om3Var != null && om3Var.H3 != null) {
            om3Var.getActionBar().setSearchAvatarImageView(null);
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
        sbc sbcVar = getMessagesController().j4;
        LongSparseIntArray longSparseIntArray = sbcVar.r;
        long j = this.a;
        longSparseIntArray.put(j, longSparseIntArray.get(j, 0) + 1);
        sbcVar.z(j, true);
        this.H = false;
        bm.Z3(this.O);
        this.H = true;
        setBulletinDelegate(new dz(this, (byte) 25));
        if (this.inPreviewMode && !getMessagesController().w2(-j)) {
            finishFragment();
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        if (hqa.o() != 0 && this.U0) {
            Q0(f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        int b;
        super.onThemeColorsChanged();
        u55 u55Var = this.l1;
        if (u55Var != null) {
            u55Var.a(getThemedColor(p0c.X5));
        }
        if (this.X0 != null && (b = g0c.b(getThemedColor(p0c.Oe))) != this.r1) {
            this.r1 = b;
            p0c.F1(this.X0.getBackground(), b, true);
        }
        for (int i = 0; i < 2; i++) {
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.L(getThemedColor(p0c.A8), true);
            this.actionBar.M(getThemedColor(p0c.y8), false, true);
            this.actionBar.M(getThemedColor(p0c.z8), true, true);
            this.actionBar.N(getThemedColor(p0c.C5), true);
        }
        g19 g19Var = this.Q0;
        if (g19Var != null && (g19Var.getForeground() instanceof ColorDrawable)) {
            ((ColorDrawable) this.Q0.getForeground()).setColor(fp2.p(getThemedColor(p0c.X5), 100));
        }
        U0();
        try {
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setActionModeColor(getThemedColor(p0c.X5));
            }
            rk3 rk3Var = this.x;
            if (rk3Var != null) {
                rk3Var.h();
            }
            if (this.actionBar != null && this.c1) {
                Y0();
            }
            NumberTextView numberTextView = this.d0;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(p0c.s8));
            }
            t7 t7Var = this.q0;
            if (t7Var != null && t7Var.getSearchField() != null) {
                this.q0.getSearchField().setCursorColor(getThemedColor(p0c.He));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        fl3 fl3Var;
        g19 g19Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (g19Var = this.Q0) != null) {
            if (g19Var.getParent() != null) {
                ((ViewGroup) this.Q0.getParent()).removeView(this.Q0);
            }
            this.Q0.setBackground(null);
        }
        if (z) {
            B0(false);
        }
        this.P0.e();
        if (!z) {
            if (this.u0 && this.I) {
                removeSelfFromStack();
                om3 om3Var = this.M0;
                if (om3Var != null) {
                    om3Var.removeSelfFromStack();
                }
            } else if (this.J) {
                removeSelfFromStack();
                om3 om3Var2 = this.N0;
                if (om3Var2 != null && (fl3Var = om3Var2.H3) != null && fl3Var.c()) {
                    this.N0.H3.a();
                }
            }
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        g19 g19Var = this.Q0;
        if (g19Var != null && g19Var.getVisibility() == 0) {
            g19 g19Var2 = this.Q0;
            if (z) {
                g19Var2.setAlpha(1.0f - f);
            } else {
                g19Var2.setAlpha(f);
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
            P0(true);
            return;
        }
        this.U0 = false;
        P0(false);
        Q0(1.0f);
    }

    @Override
    public final z92 q() {
        return this.f;
    }

    @Override
    public final void setPreviewOpenedProgress(float f) {
        z92 z92Var = this.f;
        if (z92Var != null) {
            z92Var.setAlpha(f);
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
        z92 z92Var = this.f;
        if (z92Var != null) {
            z92Var.setAlpha(f);
            this.f.setTranslationX((1.0f - f) * bm.M(40.0f));
        }
    }

    @Override
    public final void v() {
        this.O.E0(0);
    }

    public final void y0(boolean z) {
        float f;
        boolean z2;
        fl3 fl3Var;
        this.t0 = z;
        ValueAnimator valueAnimator = this.Z0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Z0.cancel();
        }
        if (this.b1 == null) {
            nwc n = this.s0.n(8, false);
            this.b1 = n;
            if (this.N0 != null) {
                r1c.h(p0c.X5, getResourceProvider(), n);
            }
            this.e.addView(this.b1, n6f.c(44.0f, -1));
        }
        float f2 = this.X;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.Z0 = ValueAnimator.ofFloat(f2, f);
        bm.X3(this.s0, false, 1.0f, true, true);
        om3 om3Var = this.N0;
        if (om3Var != null && (fl3Var = om3Var.H3) != null) {
            fl3Var.N = !z;
        }
        if (!z && this.s0.getVisibility() == 0 && this.s0.getAlpha() == 1.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a1 = z2;
        this.Z0.addUpdateListener(new wlb(this, (byte) 10));
        this.s0.setVisibility(0);
        if (!z) {
            this.r0.setVisibility(0);
        } else {
            bm.Z2(getParentActivity(), this.classGuid);
            V0(false);
        }
        this.Z0.addListener(new dcc(this, z, (byte) 0));
        this.Z0.setDuration(200L);
        this.Z0.setInterpolator(a73.f);
        this.Z0.start();
        xw7.e().k(xw7.z4, Boolean.TRUE);
    }

    public final void z0() {
        wt3 wt3Var;
        View view;
        a aVar;
        float f;
        int i;
        if (Build.VERSION.SDK_INT >= 31 && (wt3Var = this.i1) != null) {
            int M = bm.M(48.0f);
            int M2 = bm.M(48.0f) + ((int) this.V0.c(bm.M(14.0f)));
            om3 om3Var = this.N0;
            if (om3Var != null) {
                view = om3Var.fragmentView;
                aVar = om3Var.getActionBar();
            } else {
                view = this.fragmentView;
                aVar = this.actionBar;
            }
            int measuredHeight = (view.getMeasuredHeight() - this.h1) - bm.M(8.0f);
            this.p1.set(0.0f, -M, view.getMeasuredWidth(), aVar.getMeasuredHeight() + M + M2);
            RectF rectF = this.q1;
            rectF.set(0.0f, measuredHeight - bm.M(56.0f), view.getMeasuredWidth(), measuredHeight);
            if (nf6.e(262144)) {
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
            wt3Var.g(i, this.o1);
            wt3Var.e(this.n1, view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    @Override
    public final void F() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void k(int i, int i2, boolean z, int i3, boolean z2, int i4) {
    }
}
