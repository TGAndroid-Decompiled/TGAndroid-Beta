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
public class k2c extends e implements ap7, nz1, jk6 {
    public static final HashSet s1 = new HashSet();
    public boolean A0;
    public HashSet B0;
    public boolean C0;
    public boolean D0;
    public byte E;
    public m32 E0;
    public boolean F;
    public z1c F0;
    public m1c G;
    public FrameLayout G0;
    public boolean H;
    public a91 H0;
    public boolean I;
    public dd2 I0;
    public boolean J;
    public x1c J0;
    public TLRPC.ChatFull K;
    public boolean K0;
    public boolean L;
    public q89 L0;
    public pcc M;
    public dk3 M0;
    public boolean N;
    public dk3 N0;
    public v1c O;
    public boolean O0;
    public o1c P;
    public final on P0;
    public j2c Q;
    public vs8 Q0;
    public a8 R;
    public long R0;
    public a8 S;
    public sz1 S0;
    public a8 T;
    public float T0;
    public a8 U;
    public boolean U0;
    public a8 V;
    public gk3 V0;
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
    public llc b1;
    public int c;
    public boolean c0;
    public boolean c1;
    public r1c d;
    public NumberTextView d0;
    public g2c d1;
    public wab e;
    public r7 e0;
    public boolean e1;
    public l82 f;
    public r7 f0;
    public int f1;
    public r7 g0;
    public int g1;
    public wq4 h;
    public r7 h0;
    public int h1;
    public r7 i0;
    public final dr3 i1;
    public r7 j0;
    public final o05 j1;
    public a8 k0;
    public final o05 k1;
    public a8 l0;
    public final l05 l1;
    public a8 m0;
    public final ll0 m1;
    public l0c n;
    public r7 n0;
    public ckc n1;
    public RadialProgressView o0;
    public final ArrayList o1;
    public ot8 p0;
    public final RectF p1;
    public r7 q0;
    public final RectF q1;
    public final a2c r;
    public r7 r0;
    public int r1;
    public final h1c s;
    public f2c s0;
    public boolean t0;
    public final boolean u0;
    public final boolean v0;
    public l2c w;
    public final boolean w0;
    public gi3 x;
    public final boolean x0;
    public int y;
    public final boolean y0;
    public String z0;

    public k2c(Bundle bundle) {
        super(bundle);
        this.b = new ArrayList();
        this.r = new a2c(this);
        this.y = 0;
        this.F = true;
        this.H = true;
        this.W = true;
        this.X = 0.0f;
        this.b0 = new HashSet();
        this.C0 = false;
        this.P0 = new on(new int[]{ep7.t5});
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
        this.W0 = !uv6.v("topics_end_reached_", j, getUserConfig().j(), false);
        l05 l05Var = new l05();
        this.l1 = l05Var;
        l05Var.a(getThemedColor(pqb.d6));
        if (Build.VERSION.SDK_INT >= 31) {
            this.i1 = new dr3(false);
            this.j1 = new o05(null);
            o05 o05Var = new o05(null);
            this.k1 = o05Var;
            ll0 ll0Var = new ll0(o05Var, o05Var, o05Var);
            this.m1 = ll0Var;
            ll0Var.k = true;
            return;
        }
        this.i1 = null;
        this.j1 = null;
        this.k1 = null;
        this.m1 = new ll0(l05Var, l05Var, l05Var);
    }

    public static e E0(ce7 ce7Var, rg7 rg7Var, Bundle bundle) {
        long j = bundle.getLong("chat_id");
        if (j != 0) {
            TLRPC.Dialog S0 = ce7Var.S0(-j);
            if (S0 != null && S0.view_forum_as_messages) {
                return new cv1(bundle);
            }
            TLRPC.ChatFull N0 = ce7Var.N0(j);
            if (N0 == null) {
                N0 = rg7Var.F0(j, true, new CountDownLatch(1), false, false, 0);
            }
            if (N0 != null && N0.view_forum_as_messages) {
                return new cv1(bundle);
            }
        }
        return new k2c(bundle);
    }

    public static e F0(LaunchActivity launchActivity, Bundle bundle) {
        return E0(ce7.s1(launchActivity.P), rg7.a0(launchActivity.P), bundle);
    }

    public static void L0(defpackage.cv1 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k2c.L0(cv1):void");
    }

    public static int o0(k2c k2cVar) {
        return k2cVar.currentAccount;
    }

    @Override
    public final o05 A() {
        return this.k1;
    }

    public final void A0() {
        boolean z;
        h1c h1cVar = this.s;
        ej6 ej6Var = h1cVar.a;
        LongSparseIntArray longSparseIntArray = h1cVar.c;
        long j = this.a;
        if (longSparseIntArray.get(j, 0) == 1 && (ej6Var.f(j) == null || ((ArrayList) ej6Var.f(j)).isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        this.K0 = z;
        if (this.E0 != null) {
            ArrayList arrayList = this.b;
            if (arrayList.size() == 0 || (arrayList.size() == 1 && ((b2c) arrayList.get(0)).c != null && ((b2c) arrayList.get(0)).c.id == 1)) {
                this.E0.e(this.K0, this.fragmentBeginToShow);
            }
        }
        v1c v1cVar = this.O;
        if (v1cVar != null) {
            v1cVar.N0(v1cVar.z1());
        }
        T0(true);
    }

    public final void B0() {
        int i;
        float f;
        float f2;
        dk3 dk3Var = this.N0;
        float f3 = 0.0f;
        if (dk3Var != null) {
            int M = gl.M(14.0f);
            gk3 gk3Var = dk3Var.L1;
            if (gk3Var != null) {
                f = gk3Var.c(M);
            } else {
                f = 0.0f;
            }
            float f4 = f + 0.0f;
            gk3 gk3Var2 = this.V0;
            if (gk3Var2 != null) {
                float M2 = gl.M(7.0f);
                gk3 gk3Var3 = this.N0.L1;
                if (gk3Var3 != null) {
                    f2 = gk3Var3.getMetadata().c.a;
                } else {
                    f2 = 0.0f;
                }
                gk3Var2.setTranslationY(f4 - (f2 * M2));
                gk3 gk3Var4 = this.V0;
                int M3 = gl.M(14.0f);
                int M4 = gl.M(7.0f);
                gk3 gk3Var5 = this.N0.L1;
                if (gk3Var5 != null) {
                    f3 = gk3Var5.getMetadata().c.a;
                }
                f3 = gk3Var4.c(gl.V1(f3, M3, M4)) + f4;
            } else {
                f3 = f4;
            }
        } else {
            gk3 gk3Var6 = this.V0;
            if (gk3Var6 != null) {
                f3 = 0.0f + gk3Var6.c(gl.M(14.0f));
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
    public final jpa C() {
        return this.d;
    }

    public final void C0() {
        this.b0.clear();
        this.actionBar.y();
        gl.W3(this.O);
        U0();
    }

    public final void D0(HashSet hashSet, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String J0 = sc6.J0(hashSet.size(), "DeleteTopics");
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = J0;
        ArrayList arrayList = new ArrayList(hashSet);
        if (hashSet.size() == 1) {
            hdVar.U = sc6.a0(null, null, 2131751455, this.s.f(this.a, ((Integer) arrayList.get(0)).intValue()).title);
        } else {
            hdVar.U = sc6.M0(2131751454, null);
        }
        alertDialog$Builder.j(sc6.M0(2131751555, null), new ot(this, hashSet, arrayList, runnable, (byte) 26));
        alertDialog$Builder.g(sc6.M0(2131752562, null), new wtb((byte) 3));
        hdVar.show();
        TextView textView = (TextView) hdVar.c(-1);
        if (textView != null) {
            nrb.X(textView, pqb.q7, getResourceProvider());
        }
    }

    public final void G0(boolean z, boolean z2) {
        boolean z3 = true;
        this.h.e(!z, (this.fragmentBeginToShow && z2) ? false : false);
    }

    public final void H0(View view) {
        long j;
        if (getParentLayout() != null && !((ActionBarLayout) getParentLayout()).w() && (view instanceof g2c)) {
            TLRPC.TL_forumTopic tL_forumTopic = ((g2c) view).O;
            ce7 messagesController = getMessagesController();
            long j2 = this.a;
            long j3 = -j2;
            boolean B2 = messagesController.B2(j3);
            if (tL_forumTopic == null) {
                j = 0;
            } else if (B2) {
                j = fg3.n(tL_forumTopic.from_id);
            } else {
                j = tL_forumTopic.id;
            }
            if (this.u0) {
                l2c l2cVar = this.w;
                if (l2cVar != null) {
                    n2c n2cVar = l2cVar.a;
                    Bundle bundle = new Bundle();
                    q2c q2cVar = n2cVar.a;
                    bundle.putLong("dialog_id", q2cVar.c);
                    bundle.putLong("topic_id", tL_forumTopic.id);
                    bundle.putBoolean("exception", true);
                    fx8 fx8Var = new fx8(bundle, null);
                    fx8Var.s = new kz9(n2cVar, tL_forumTopic, (byte) 15);
                    q2cVar.presentFragment(fx8Var);
                }
                dk3 dk3Var = this.M0;
                if (dk3Var != null) {
                    dk3Var.j3(j3, j, true, this);
                }
            } else if (this.b0.size() > 0) {
                Q0(view);
            } else {
                if (this.inPreviewMode && gl.P1()) {
                    for (e eVar : getParentLayout().getFragmentStack()) {
                        if (eVar instanceof dk3) {
                            dk3 dk3Var2 = (dk3) eVar;
                            if (dk3Var2.I3()) {
                                qg7 qg7Var = dk3Var2.r2;
                                if (qg7Var.a == j3 && qg7Var.b == j) {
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
                pp4.n(this, j2, tL_forumTopic, 0);
            }
        }
    }

    public final boolean I0(View view, float f) {
        if (this.u0 || getParentLayout() == null || ((ActionBarLayout) getParentLayout()).w()) {
            return false;
        }
        if (!this.actionBar.z() && !gl.P1() && (view instanceof g2c)) {
            g2c g2cVar = (g2c) view;
            if (g2cVar.a0(f)) {
                P0(g2cVar);
                this.O.L0(true);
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

    @Override
    public final boolean J() {
        return false;
    }

    public final boolean J0(TLRPC.TL_error tL_error) {
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        SharedPreferences.Editor edit = ce7.s1(this.currentAccount).X3.edit();
        edit.putLong("dialog_join_requested_time_" + (-this.a), System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean V = fd2.V(e());
        int i = kx5.t1;
        kx5.F0(parentActivity, this, e31.b0(this), V);
        R0(true);
        return false;
    }

    public final void K0(boolean z) {
        int i;
        TLRPC.Chat e;
        TLRPC.ChatPhoto chatPhoto;
        if (z && (e = e()) != null && ((chatPhoto = e.photo) == null || (chatPhoto instanceof TLRPC.TL_chatPhotoEmpty))) {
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
    public final long L() {
        return 0L;
    }

    public final void M0(int i) {
        int i2;
        int i3;
        if (this.N != i) {
            this.N = i;
            pcc pccVar = this.M;
            if (i == 0) {
                i2 = pqb.sf;
            } else {
                i2 = pqb.q7;
            }
            pccVar.setTextColorKey(i2);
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
        if (kha.o() == 0) {
            return;
        }
        r1c r1cVar = this.d;
        if (r1cVar != null) {
            if (z) {
                r1cVar.setLayerType(2, null);
                r1cVar.setClipChildren(false);
                r1cVar.setClipToPadding(false);
            } else {
                r1cVar.setLayerType(0, null);
                r1cVar.setClipChildren(true);
                r1cVar.setClipToPadding(true);
            }
        }
        this.d.requestLayout();
        this.actionBar.requestLayout();
    }

    public final void O0(float f) {
        if (kha.o() != 0) {
            this.T0 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            v1c v1cVar = this.O;
            if (v1cVar != null) {
                float B = uv6.B(1.0f, this.T0, 0.05f, 1.0f);
                v1cVar.setPivotX(0.0f);
                v1cVar.setPivotY(0.0f);
                v1cVar.setScaleX(B);
                v1cVar.setScaleY(B);
                this.actionBar.setPivotX(0.0f);
                this.actionBar.setPivotY(0.0f);
                this.actionBar.setScaleX(B);
                this.actionBar.setScaleY(B);
            }
        }
    }

    public final void P0(xf3 xf3Var) {
        boolean z;
        long j;
        try {
            xf3Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        ?? r3 = {new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232583, 1, getResourceProvider(), getParentActivity())};
        final TLRPC.TL_forumTopic tL_forumTopic = xf3Var.O;
        wc2 wc2Var = new wc2(getParentActivity(), this.currentAccount, r3[0].getSwipeBack(), false, new q1c(this, tL_forumTopic), getResourceProvider());
        int b = r3[0].b(wc2Var.f);
        wc2Var.o = true;
        long j2 = this.a;
        long j3 = -j2;
        wc2Var.e(j3, tL_forumTopic.id, null);
        if (fd2.y(15, e())) {
            a8 a8Var = new a8(getParentActivity(), true, false);
            if (tL_forumTopic.pinned) {
                a8Var.j(sc6.M0(2131751409, null), 2131232421, null);
            } else {
                a8Var.j(sc6.M0(2131751410, null), 2131232301, null);
            }
            a8Var.setMinimumWidth(160);
            z = false;
            a8Var.setOnClickListener(new View.OnClickListener(this) {
                public final k2c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    k2c k2cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            k2c k2cVar2 = this.b;
                            k2cVar2.D0 = true;
                            k2cVar2.O0 = true;
                            k2cVar2.s.t(k2cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, k2cVar2);
                            k2cVar2.finishPreviewFragment();
                            return;
                        case 1:
                            k2cVar.O0 = true;
                            k2cVar.s.z(tL_forumTopic2.id, k2cVar.a, !tL_forumTopic2.closed);
                            k2cVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            k2cVar.D0(hashSet, new np4(k2cVar, (byte) 5));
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
            a8Var2.j(sc6.M0(2131743496, null), 2131232264, null);
        } else {
            a8Var2.j(sc6.M0(2131748060, null), 2131232420, null);
        }
        a8Var2.setMinimumWidth(160);
        a8Var2.setOnClickListener(new hf(this, tL_forumTopic, (Serializable) r3, b, (byte) 7));
        boolean z2 = false;
        r3[0].addView(a8Var2);
        if (fd2.i(this.currentAccount, e(), tL_forumTopic)) {
            a8 a8Var3 = new a8(getParentActivity(), false, false);
            if (tL_forumTopic.closed) {
                a8Var3.j(sc6.M0(2131745803, null), 2131232414, null);
            } else {
                a8Var3.j(sc6.M0(2131751996, null), 2131232412, null);
            }
            a8Var3.setMinimumWidth(160);
            a8Var3.setOnClickListener(new View.OnClickListener(this) {
                public final k2c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    k2c k2cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            k2c k2cVar2 = this.b;
                            k2cVar2.D0 = true;
                            k2cVar2.O0 = true;
                            k2cVar2.s.t(k2cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, k2cVar2);
                            k2cVar2.finishPreviewFragment();
                            return;
                        case 1:
                            k2cVar.O0 = true;
                            k2cVar.s.z(tL_forumTopic2.id, k2cVar.a, !tL_forumTopic2.closed);
                            k2cVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            k2cVar.D0(hashSet, new np4(k2cVar, (byte) 5));
                            return;
                    }
                }
            });
            z2 = false;
            r3[0].addView(a8Var3);
        }
        if (fd2.e(this.currentAccount, e(), tL_forumTopic)) {
            a8 a8Var4 = new a8(getParentActivity(), z2, true);
            a8Var4.j(sc6.J0(1, "DeleteTopics"), 2131232116, null);
            a8Var4.c(pqb.q7, pqb.p7);
            a8Var4.setMinimumWidth(160);
            a8Var4.setOnClickListener(new View.OnClickListener(this) {
                public final k2c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    k2c k2cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            k2c k2cVar2 = this.b;
                            k2cVar2.D0 = true;
                            k2cVar2.O0 = true;
                            k2cVar2.s.t(k2cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, k2cVar2);
                            k2cVar2.finishPreviewFragment();
                            return;
                        case 1:
                            k2cVar.O0 = true;
                            k2cVar.s.z(tL_forumTopic2.id, k2cVar.a, !tL_forumTopic2.closed);
                            k2cVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            k2cVar.D0(hashSet, new np4(k2cVar, (byte) 5));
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
            this.parentLayout.getOverlayContainerView().addView(this.Q0, que.c(-1.0f, -1));
        }
        cv1 cv1Var = new cv1(uv6.k(j2, "chat_id"));
        TLRPC.TL_forumTopic tL_forumTopic2 = xf3Var.O;
        if (B2) {
            j = fg3.n(tL_forumTopic2.from_id);
        } else {
            j = tL_forumTopic2.id;
        }
        pp4.a(cv1Var, qg7.a(j3, j));
        presentFragmentAsPreviewWithMenu(cv1Var, r3[0]);
    }

    public final void Q0(android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k2c.Q0(android.view.View):void");
    }

    public final void R0(boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k2c.R0(boolean):void");
    }

    public final void S0() {
        RadialProgressView radialProgressView = this.o0;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgressColor(getThemedColor(pqb.sf));
        this.h.updateColors();
        ot8 ot8Var = this.p0;
        int i = pqb.d6;
        ot8Var.setBackgroundColor(getThemedColor(i));
        this.actionBar.setActionModeColor(getThemedColor(i));
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(getThemedColor(pqb.s8));
        }
        this.s0.setBackgroundColor(getThemedColor(i));
    }

    public final void T0(boolean z) {
        boolean z2;
        if (this.R == null) {
            return;
        }
        ce7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        int i = 0;
        if (!fd2.r0(getMessagesController().M0(Long.valueOf(j))) && fd2.w(15, M0) && !this.t0 && !this.u0 && !this.K0) {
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
        if (fd2.y(15, e()) && !this.b0.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (this.c0 != z) {
            this.c0 = z;
            a2c a2cVar = this.r;
            a2cVar.l(0, a2cVar.b());
        }
    }

    @Override
    public final boolean V(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void V0(float f) {
        this.X = f;
        W0();
        this.c1 = true;
        float f2 = 1.0f - f;
        this.f.getTitleTextView().setAlpha(f2);
        this.f.getSubtitleTextView().setAlpha(f2);
        llc llcVar = this.b1;
        if (llcVar != null) {
            llcVar.setTranslationY((-gl.M(16.0f)) * f2);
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
            float A = me4.A(1.0f, this.X, 0.02f, 0.98f);
            this.O.setScaleX(A);
            this.O.setScaleY(A);
        }
    }

    public final void W0() {
        int themedColor = getThemedColor(pqb.v8);
        a aVar = this.actionBar;
        int i = pqb.y8;
        aVar.H(en2.f(this.X, themedColor, getThemedColor(i)), false);
        this.actionBar.H(en2.f(this.X, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.G(en2.f(this.X, getThemedColor(pqb.t8), getThemedColor(pqb.z8)), false);
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(en2.f(this.X, getThemedColor(pqb.s8), getThemedColor(pqb.d6)));
        }
    }

    public final void X0() {
        m32 m32Var = this.E0;
        if (m32Var != null && m32Var.e != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
            fn2 fn2Var = new fn2(2131231250, 0);
            fn2Var.c(gl.M(16.0f));
            spannableStringBuilder.setSpan(fn2Var, 0, 1, 0);
            if (fd2.y(15, e())) {
                this.E0.e.setText(gl.H2(gl.T2(sc6.M0(2131747859, null)), spannableStringBuilder, "%s"));
                return;
            }
            String M0 = sc6.M0(2131750427, null);
            TLRPC.TL_forumTopic f = getMessagesController().h4.f(this.a, 1L);
            if (f != null) {
                M0 = f.title;
            }
            this.E0.e.setText(gl.T2(sc6.a0("NoTopicsDescriptionUser", null, 2131747858, M0)));
        }
    }

    public final void Y0(boolean z, boolean z2) {
        m1c m1cVar;
        x1c x1cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (!z && this.O0) {
            z = true;
        }
        this.O0 = false;
        h1c h1cVar = this.s;
        long j = this.a;
        ArrayList l = h1cVar.l(j);
        if (l != null) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            x1c x1cVar2 = null;
            if (cec.w(ce7.s1(this.currentAccount).X1(Long.valueOf(-j))) && this.v0) {
                arrayList.add(new b2c(3, null));
            }
            for (int i = 0; i < l.size(); i++) {
                HashSet hashSet = this.B0;
                if (hashSet == null || !hashSet.contains(Integer.valueOf(((TLRPC.TL_forumTopic) l.get(i)).id))) {
                    arrayList.add(new b2c(0, (TLRPC.TL_forumTopic) l.get(i)));
                }
            }
            if (!arrayList.isEmpty() && !h1cVar.e(j) && this.W0) {
                arrayList.add(new b2c(1, null));
            }
            int size2 = arrayList.size();
            if (this.fragmentBeginToShow && z2 && size2 > size) {
                this.L0.b(size + 4);
                z = false;
            }
            this.y = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                b2c b2cVar = (b2c) arrayList.get(i2);
                if (b2cVar != null && (tL_forumTopic = b2cVar.c) != null && tL_forumTopic.hidden) {
                    this.y++;
                }
            }
            v1c v1cVar = this.O;
            if (v1cVar != null) {
                w99 itemAnimator = v1cVar.getItemAnimator();
                if (z) {
                    x1cVar = this.J0;
                } else {
                    x1cVar = null;
                }
                if (itemAnimator != x1cVar) {
                    v1c v1cVar2 = this.O;
                    if (z) {
                        x1cVar2 = this.J0;
                    }
                    v1cVar2.setItemAnimator(x1cVar2);
                }
            }
            a2c a2cVar = this.r;
            if (a2cVar != null) {
                a2cVar.E(arrayList2, arrayList);
            }
            if ((this.D0 || size == 0) && (m1cVar = this.G) != null) {
                m1cVar.g1(0, 0);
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
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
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
        vl5 vl5Var;
        vl5 vl5Var2;
        dk3 dk3Var = this.N0;
        if (dk3Var != null && dk3Var.X) {
            i = gl.M(72.0f);
        } else {
            i = 0;
        }
        this.f1 = i;
        dk3 dk3Var2 = this.N0;
        if (dk3Var2 != null && dk3Var2.X) {
            i2 = gl.M(64.0f);
        } else {
            i2 = 0;
        }
        this.g1 = i2;
        r1c r1cVar = new r1c(this, context);
        this.d = r1cVar;
        this.fragmentView = r1cVar;
        nrb.h(pqb.d6, getResourceProvider(), r1cVar);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setClipContent(true);
        a aVar = this.actionBar;
        if ((!gl.P1() || ((vl5Var2 = this.parentLayout) != null && ((ActionBarLayout) vl5Var2).b)) && !this.inPreviewMode) {
            z = true;
        } else {
            z = false;
        }
        aVar.setOccupyStatusBar(z);
        if (this.inPreviewMode) {
            this.actionBar.setBackgroundColor(0);
            this.actionBar.setInterceptTouches(false);
        }
        this.actionBar.setBackButtonDrawable(new gd0(false));
        this.actionBar.setActionBarMenuOnItemClick(new u1c(this, context));
        this.actionBar.setOnClickListener(new View.OnClickListener(this) {
            public final k2c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                r7 r7Var;
                byte b2 = r2;
                k2c k2cVar = this.b;
                switch (b2) {
                    case 0:
                        if (!k2cVar.t0) {
                            k2cVar.K0(false);
                            return;
                        }
                        return;
                    case 1:
                        k2cVar.getMessagesController().f2(-k2cVar.a, null, k2cVar.e());
                        k2cVar.R0(false);
                        return;
                    case 2:
                        k2cVar.finishPreviewFragment();
                        return;
                    case 3:
                        dk3 dk3Var3 = k2cVar.N0;
                        if (dk3Var3 != null && (r7Var = dk3Var3.k0) != null) {
                            r7Var.performClick();
                            return;
                        }
                        return;
                    default:
                        k2cVar.presentFragment(n0c.d0(k2cVar.a, 0L));
                        return;
                }
            }
        });
        r6 u = this.actionBar.u();
        if (this.N0 != null) {
            r7 a = u.a(0, 2131232505);
            this.q0 = a;
            a.setOnClickListener(new View.OnClickListener(this) {
                public final k2c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    r7 r7Var;
                    byte b2 = r2;
                    k2c k2cVar = this.b;
                    switch (b2) {
                        case 0:
                            if (!k2cVar.t0) {
                                k2cVar.K0(false);
                                return;
                            }
                            return;
                        case 1:
                            k2cVar.getMessagesController().f2(-k2cVar.a, null, k2cVar.e());
                            k2cVar.R0(false);
                            return;
                        case 2:
                            k2cVar.finishPreviewFragment();
                            return;
                        case 3:
                            dk3 dk3Var3 = k2cVar.N0;
                            if (dk3Var3 != null && (r7Var = dk3Var3.k0) != null) {
                                r7Var.performClick();
                                return;
                            }
                            return;
                        default:
                            k2cVar.presentFragment(n0c.d0(k2cVar.a, 0L));
                            return;
                    }
                }
            });
        } else {
            r7 a2 = u.a(0, 2131232505);
            this.q0 = a2;
            a2.N();
            a2.K(new q10(this, (byte) 24));
            this.q0.setSearchPaddingStart(56);
            this.q0.setSearchFieldHint(sc6.M0(2131745556, null));
            EditTextBoldCursor searchField = this.q0.getSearchField();
            nrb.X(searchField, pqb.G6, getResourceProvider());
            nrb.D(searchField, pqb.Jj, getResourceProvider());
            nrb.v(searchField, pqb.Ne, getResourceProvider());
        }
        r7 b2 = u.b(0, 2131231250, null);
        this.r0 = b2;
        b2.setContentDescription(sc6.M0(2131754834, null));
        this.r0.e(1, 2131232121, sc6.M0(2131743651, null));
        this.S = this.r0.e(2, 2131232053, sc6.M0(2131754394, null));
        r7 r7Var = this.r0;
        this.U = r7Var.d(14, 0, new j49(2131623944, gl.M(24.0f), gl.M(24.0f)), sc6.M0(2131753570, null), true, false, r7Var.n0);
        this.R = this.r0.e(3, 2131232413, sc6.M0(2131751659, null));
        this.V = this.r0.e(15, 2131232341, sc6.M0(2131745949, null));
        this.T = this.r0.d(11, 2131232203, null, sc6.M0(2131748736, null), true, false, null);
        l82 l82Var = new l82(context, this, false, this.resourceProvider);
        this.f = l82Var;
        l82Var.getAvatarImageView().setRoundRadius(gl.M(16.0f));
        l82 l82Var2 = this.f;
        if ((!gl.P1() || ((vl5Var = this.parentLayout) != null && ((ActionBarLayout) vl5Var).b)) && !this.inPreviewMode) {
            z2 = true;
        } else {
            z2 = false;
        }
        l82Var2.setOccupyStatusBar(z2);
        l82 l82Var3 = this.f;
        long j = -this.a;
        if (j < 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        l82Var3.b = z3;
        l82Var3.setClipChildren(false);
        this.actionBar.addView(this.f, 0, que.d(-2, -1.0f, 51, 56.0f, 0.0f, 86.0f, 0.0f));
        if (!this.u0) {
            this.f.getAvatarImageView().setOnClickListener(new g6(this, (byte) 17));
        }
        this.O = new v1c(this, context);
        plc plcVar = new plc(this.d);
        ViewGroup viewGroup = this.d;
        ll0 ll0Var = this.m1;
        ll0Var.h = plcVar;
        ll0Var.i = viewGroup;
        v1c v1cVar = this.O;
        dk3 dk3Var3 = this.N0;
        if (dk3Var3 != null) {
            viewGroup = (ViewGroup) dk3Var3.getFragmentView();
        }
        v1c v1cVar2 = this.O;
        Objects.requireNonNull(v1cVar2);
        this.n1 = new ckc(v1cVar, viewGroup, new fd5(v1cVar2, (byte) 2));
        this.O.G0(new np4(this, (byte) 6));
        SpannableString spannableString = new SpannableString("#");
        op4 d = pp4.d(getParentActivity(), 0.85f, -1, false);
        d.setBounds(0, gl.M(2.0f), gl.M(16.0f), gl.M(18.0f));
        spannableString.setSpan(new ImageSpan(d, 2), 0, 1, 33);
        gi3 gi3Var = new gi3(this, gl.H2(sc6.M0(2131754714, null), spannableString, "#"), gl.H2(sc6.M0(2131754716, null), spannableString, "#"));
        this.x = gi3Var;
        gi3Var.b();
        if (this.F) {
            b = 2;
        } else {
            b = 0;
        }
        this.E = b;
        gi3 gi3Var2 = this.x;
        if (b != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        gi3Var2.X = z4;
        x1c x1cVar = new x1c(this);
        this.O.setHideIfEmpty(false);
        x1cVar.m = false;
        x1cVar.C = false;
        v1c v1cVar3 = this.O;
        this.J0 = x1cVar;
        v1cVar3.setItemAnimator(x1cVar);
        this.O.setOnScrollListener(new y1c(this, (byte) 0));
        v1c v1cVar4 = this.O;
        v1cVar4.X1 = true;
        v1cVar4.Y1 = false;
        q89 q89Var = new q89(v1cVar4, true);
        this.L0 = q89Var;
        this.O.setItemsEnterAnimator(q89Var);
        this.O.setOnItemClickListener(new b69(this, (byte) 24));
        this.O.setOnItemLongClickListener(new j1c(this));
        this.O.setOnScrollListener(new y1c(this, (byte) 1));
        v1c v1cVar5 = this.O;
        m1c m1cVar = new m1c(this);
        this.G = m1cVar;
        v1cVar5.setLayoutManager(m1cVar);
        this.O.setAdapter(this.r);
        this.O.setClipToPadding(false);
        this.O.j(new n1c(this));
        j2c j2cVar = new j2c(this);
        this.Q = j2cVar;
        o1c o1cVar = new o1c(this, j2cVar);
        this.P = o1cVar;
        o1cVar.h(this.O);
        this.d.addView(this.O, que.c(-1.0f, -1));
        ((ViewGroup.MarginLayoutParams) this.O.getLayoutParams()).topMargin = -gl.M(100.0f);
        wq4 wq4Var = new wq4(this.resourceProvider, getParentActivity(), false);
        this.h = wq4Var;
        this.d.addView(wq4Var, wq4.b());
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final k2c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                r7 r7Var2;
                byte b22 = r2;
                k2c k2cVar = this.b;
                switch (b22) {
                    case 0:
                        if (!k2cVar.t0) {
                            k2cVar.K0(false);
                            return;
                        }
                        return;
                    case 1:
                        k2cVar.getMessagesController().f2(-k2cVar.a, null, k2cVar.e());
                        k2cVar.R0(false);
                        return;
                    case 2:
                        k2cVar.finishPreviewFragment();
                        return;
                    case 3:
                        dk3 dk3Var32 = k2cVar.N0;
                        if (dk3Var32 != null && (r7Var2 = dk3Var32.k0) != null) {
                            r7Var2.performClick();
                            return;
                        }
                        return;
                    default:
                        k2cVar.presentFragment(n0c.d0(k2cVar.a, 0L));
                        return;
                }
            }
        });
        this.h.c.setImageResource(2131231272);
        this.h.c.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.h.c.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), gl.M(12.0f));
        this.h.setContentDescription(sc6.M0(2131751659, null));
        pl4 pl4Var = new pl4(context, null);
        pl4Var.setViewType(24);
        pl4Var.setVisibility(8);
        pl4Var.x = true;
        l0c l0cVar = new l0c(context, (byte) 1);
        TextView textView = new TextView(context);
        l0cVar.d = textView;
        if (sc6.a0) {
            spannableStringBuilder = new SpannableStringBuilder("  ");
            spannableStringBuilder.setSpan(new fn2(2131230877, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) sc6.M0(2131743904, null));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(sc6.M0(2131743904, null));
            spannableStringBuilder.append((CharSequence) "  ");
            spannableStringBuilder.setSpan(new fn2(2131230875, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        }
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setLayerType(2, null);
        nrb.X(textView, pqb.y6, getResourceProvider());
        boolean z5 = sc6.a0;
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
        l0cVar.addView(textView, que.d(-2, -2.0f, 81, f, 0.0f, f2, 32.0f));
        this.n = l0cVar;
        textView.setAlpha(0.0f);
        m32 m32Var = new m32(this, context, pl4Var);
        this.E0 = m32Var;
        try {
            m32Var.b.getImageReceiver().M(2);
        } catch (Exception unused) {
        }
        this.E0.e(this.K0, this.fragmentBeginToShow);
        this.E0.d.setText(sc6.M0(2131747861, null));
        X0();
        this.n.addView(pl4Var);
        this.n.addView(this.E0);
        this.d.addView(this.n);
        this.O.setEmptyView(this.n);
        this.p0 = new ot8(context, (byte) 18);
        pcc pccVar = new pcc(context);
        this.M = pccVar;
        this.p0.addView(pccVar);
        this.d.addView(this.p0, que.e(-1, 51, 80));
        this.M.setOnClickListener(new p1c(this));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.o0 = radialProgressView;
        radialProgressView.setSize(gl.M(22.0f));
        this.o0.setVisibility(4);
        this.p0.addView(this.o0, que.e(30, 30, 17));
        ImageView imageView = new ImageView(context);
        this.X0 = imageView;
        imageView.setImageResource(2131231990);
        this.X0.setContentDescription(sc6.M0(2131751998, null));
        ImageView imageView2 = this.X0;
        int i3 = pqb.Ue;
        imageView2.setBackground(gqb.c(null, gqb.b(getThemedColor(i3))));
        nrb.s(this.X0, i3, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        this.X0.setScaleType(ImageView.ScaleType.CENTER);
        this.p0.addView(this.X0, que.d(36, 36.0f, 53, 0.0f, 6.0f, 2.0f, 0.0f));
        this.X0.setOnClickListener(new View.OnClickListener(this) {
            public final k2c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                r7 r7Var2;
                byte b22 = r2;
                k2c k2cVar = this.b;
                switch (b22) {
                    case 0:
                        if (!k2cVar.t0) {
                            k2cVar.K0(false);
                            return;
                        }
                        return;
                    case 1:
                        k2cVar.getMessagesController().f2(-k2cVar.a, null, k2cVar.e());
                        k2cVar.R0(false);
                        return;
                    case 2:
                        k2cVar.finishPreviewFragment();
                        return;
                    case 3:
                        dk3 dk3Var32 = k2cVar.N0;
                        if (dk3Var32 != null && (r7Var2 = dk3Var32.k0) != null) {
                            r7Var2.performClick();
                            return;
                        }
                        return;
                    default:
                        k2cVar.presentFragment(n0c.d0(k2cVar.a, 0L));
                        return;
                }
            }
        });
        this.X0.setVisibility(8);
        R0(false);
        wab wabVar = new wab((byte) 4, context, this);
        this.e = wabVar;
        if (this.N0 == null) {
            this.d.addView(wabVar, que.e(-1, -1, 119));
        }
        f2c f2cVar = new f2c(this, context);
        this.s0 = f2cVar;
        f2cVar.setVisibility(8);
        this.e.addView(this.s0, que.d(-1, -1.0f, 119, 0.0f, 44.0f, 0.0f, 0.0f));
        f2c f2cVar2 = this.s0;
        int i4 = pqb.d6;
        nrb.h(i4, getResourceProvider(), f2cVar2);
        this.actionBar.setDrawBlurBackground(this.d);
        getMessagesStorage().F0(this.a, true, null, true, false, 0);
        gk3 gk3Var = new gk3(context);
        this.V0 = gk3Var;
        gk3Var.setPadding(gl.M(11.0f), gl.M(21.0f), gl.M(11.0f), gl.M(21.0f));
        jl0 c = ll0Var.c(this.V0, awd.n(this.resourceProvider), false);
        km8.r(c, gl.M(24.0f), 7.0f);
        this.V0.setBlurredBackground(c);
        this.V0.setOnAnimatedHeightChangedListener(new np4(this, (byte) 1));
        this.d.addView(this.V0, que.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
        TLRPC.Chat e = e();
        if (e != null) {
            sz1 sz1Var = new sz1(this, e);
            this.S0 = sz1Var;
            this.V0.addView(sz1Var.b(), que.o(-1, 40));
            this.V0.i(3, this.S0.b());
            this.V0.h(this.S0.b());
            sz1 sz1Var2 = this.S0;
            sz1Var2.m = new j1c(this);
            TLRPC.ChatFull chatFull = this.K;
            sz1Var2.j = chatFull;
            if (chatFull != null) {
                sz1Var2.c(chatFull.requests_pending, chatFull.recent_requesters, false);
            }
        }
        if (!this.inPreviewMode) {
            FrameLayout frameLayout = new FrameLayout(context);
            this.G0 = frameLayout;
            this.V0.addView(frameLayout);
            this.V0.i(4, this.G0);
            this.V0.h(this.G0);
            this.V0.j(this.G0, true, false);
            a91 a91Var = new a91(this, context, this);
            this.H0 = a91Var;
            this.G0.addView(a91Var);
            this.V0.setCallFragmentContextView(this.H0);
        }
        FrameLayout.LayoutParams c2 = que.c(-2.0f, -1);
        if (this.inPreviewMode) {
            c2.topMargin = gl.m;
        }
        if (!isInPreviewMode()) {
            this.d.addView(this.actionBar, c2);
        }
        y0();
        vs8 vs8Var = new vs8((byte) 15, context, this);
        this.Q0 = vs8Var;
        vs8Var.setForeground(new ColorDrawable(en2.o(getThemedColor(i4), 100)));
        this.Q0.setFocusable(false);
        this.Q0.setImportantForAccessibility(2);
        this.Q0.setOnClickListener(new View.OnClickListener(this) {
            public final k2c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                r7 r7Var2;
                byte b22 = r2;
                k2c k2cVar = this.b;
                switch (b22) {
                    case 0:
                        if (!k2cVar.t0) {
                            k2cVar.K0(false);
                            return;
                        }
                        return;
                    case 1:
                        k2cVar.getMessagesController().f2(-k2cVar.a, null, k2cVar.e());
                        k2cVar.R0(false);
                        return;
                    case 2:
                        k2cVar.finishPreviewFragment();
                        return;
                    case 3:
                        dk3 dk3Var32 = k2cVar.N0;
                        if (dk3Var32 != null && (r7Var2 = dk3Var32.k0) != null) {
                            r7Var2.performClick();
                            return;
                        }
                        return;
                    default:
                        k2cVar.presentFragment(n0c.d0(k2cVar.a, 0L));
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
                if (eVar instanceof dk3) {
                    dk3 dk3Var4 = (dk3) eVar;
                    if (dk3Var4.I3()) {
                        qg7 qg7Var = dk3Var4.r2;
                        if (qg7Var.a == j) {
                            this.R0 = qg7Var.b;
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
        if (fd2.R(e())) {
            getMessagesController().G0().a(j, new ak9(this, (byte) 22));
        }
        View view = this.fragmentView;
        j1c j1cVar = new j1c(this);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(view, j1cVar);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        int i3 = ep7.T;
        long j = this.a;
        if (i == i3) {
            TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) objArr[0];
            TLRPC.ChatParticipants chatParticipants = chatFull2.participants;
            if (chatParticipants != null && (chatFull = this.K) != null) {
                chatFull.participants = chatParticipants;
            }
            if (chatFull2.id == j) {
                R0(false);
                sz1 sz1Var = this.S0;
                if (sz1Var != null) {
                    sz1Var.j = chatFull2;
                    sz1Var.c(chatFull2.requests_pending, chatFull2.recent_requesters, true);
                }
                z0(((Boolean) objArr[3]).booleanValue());
            }
        } else if (i == ep7.y5) {
            R0(false);
        } else if (i == ep7.r3) {
            if (j == (-((Long) objArr[2]).longValue())) {
                this.Y = (TL_stories.TL_premium_boostsStatus) objArr[0];
            }
        } else if (i == ep7.t5) {
            if (j == ((Long) objArr[0]).longValue()) {
                Y0(false, true);
                if (objArr.length > 1 && ((Boolean) objArr[1]).booleanValue()) {
                    y0();
                }
                A0();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = ce7.s5;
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
        } else if (i == ep7.r) {
            Y0(false, false);
        } else if (i == ep7.w2) {
            Long l = (Long) objArr[0];
            if (j == l.longValue()) {
                this.I0 = getMessagesController().g1(l.longValue(), false, null);
                a91 a91Var = this.H0;
                if (a91Var != null) {
                    a91Var.a(!this.fragmentBeginToShow);
                }
                z0(false);
            }
        } else if (i == ep7.f0) {
            Y0(false, false);
            R0(true);
        } else if (i != ep7.u5 && i == ep7.s) {
            removeSelfFromStack(true);
        }
        if (i == ep7.h0 && getParentActivity() != null && this.inPreviewMode && gl.P1()) {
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
    public final TLRPC.Chat e() {
        return getMessagesController().M0(Long.valueOf(this.a));
    }

    @Override
    public final dd2 getGroupCall() {
        dd2 dd2Var = this.I0;
        if (dd2Var != null && (dd2Var.b instanceof TLRPC.TL_groupCall)) {
            return dd2Var;
        }
        return null;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        f2c f2cVar = this.s0;
        if (f2cVar != null && f2cVar.a0 != null) {
            int i = m65.h;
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
            i = pqb.d6;
        } else {
            i = pqb.s8;
        }
        int themedColor = getThemedColor(i);
        if (this.actionBar.z()) {
            themedColor = getThemedColor(pqb.w8);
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
    public final o05 j() {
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
                this.actionBar.C(this.q0.T(false));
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
            aVar.o(true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        ce7 messagesController = getMessagesController();
        long j = this.a;
        messagesController.e3(0, j, true);
        long j2 = -j;
        this.e1 = getMessagesController().B4(j2);
        ep7.f(this.currentAccount).b(this, ep7.y5);
        ep7.f(this.currentAccount).b(this, ep7.r3);
        ep7.f(this.currentAccount).b(this, ep7.T);
        ep7.f(this.currentAccount).b(this, ep7.t5);
        ep7.f(this.currentAccount).b(this, 2);
        ep7.f(this.currentAccount).b(this, ep7.r);
        ep7.f(this.currentAccount).b(this, ep7.w2);
        ep7.f(this.currentAccount).b(this, ep7.f0);
        ep7.f(this.currentAccount).b(this, ep7.u5);
        ep7.f(this.currentAccount).b(this, ep7.s);
        ep7.f(this.currentAccount).b(this, ep7.h0);
        Y0(false, false);
        y3a.s(this.currentAccount);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        if (fd2.T(M0)) {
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
        ep7.f(this.currentAccount).n(this, ep7.y5);
        ep7.f(this.currentAccount).n(this, ep7.r3);
        ep7.f(this.currentAccount).n(this, ep7.T);
        ep7.f(this.currentAccount).n(this, ep7.t5);
        ep7.f(this.currentAccount).n(this, 2);
        ep7.f(this.currentAccount).n(this, ep7.r);
        ep7.f(this.currentAccount).n(this, ep7.w2);
        ep7.f(this.currentAccount).n(this, ep7.f0);
        ep7.f(this.currentAccount).n(this, ep7.u5);
        ep7.f(this.currentAccount).n(this, ep7.s);
        ep7.f(this.currentAccount).n(this, ep7.h0);
        ce7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (fd2.T(M0)) {
            getMessagesController().j5(M0, this.classGuid, true, null);
        }
        super.onFragmentDestroy();
        if (this.e1) {
            this.e1 = false;
            getMessagesController().l4(-j);
        }
        dk3 dk3Var = this.N0;
        if (dk3Var != null && dk3Var.H3 != null) {
            dk3Var.getActionBar().setSearchAvatarImageView(null);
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
        h1c h1cVar = getMessagesController().h4;
        LongSparseIntArray longSparseIntArray = h1cVar.r;
        long j = this.a;
        longSparseIntArray.put(j, longSparseIntArray.get(j, 0) + 1);
        h1cVar.y(j, true);
        this.H = false;
        gl.W3(this.O);
        this.H = true;
        setBulletinDelegate(new s10(this, (byte) 22));
        if (this.inPreviewMode && !getMessagesController().v2(-j)) {
            finishFragment();
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        if (kha.o() != 0 && this.U0) {
            O0(f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        int b;
        super.onThemeColorsChanged();
        l05 l05Var = this.l1;
        if (l05Var != null) {
            l05Var.a(getThemedColor(pqb.d6));
        }
        if (this.X0 != null && (b = gqb.b(getThemedColor(pqb.Ue))) != this.r1) {
            this.r1 = b;
            pqb.F1(this.X0.getBackground(), b, true);
        }
        for (int i = 0; i < 2; i++) {
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.I(getThemedColor(pqb.G8), true);
            this.actionBar.J(getThemedColor(pqb.E8), false, true);
            this.actionBar.J(getThemedColor(pqb.F8), true, true);
            this.actionBar.K(getThemedColor(pqb.I5), true);
        }
        vs8 vs8Var = this.Q0;
        if (vs8Var != null && (vs8Var.getForeground() instanceof ColorDrawable)) {
            ((ColorDrawable) this.Q0.getForeground()).setColor(en2.o(getThemedColor(pqb.d6), 100));
        }
        S0();
        try {
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setActionModeColor(getThemedColor(pqb.d6));
            }
            gi3 gi3Var = this.x;
            if (gi3Var != null) {
                gi3Var.h();
            }
            if (this.actionBar != null && this.c1) {
                W0();
            }
            NumberTextView numberTextView = this.d0;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(pqb.y8));
            }
            r7 r7Var = this.q0;
            if (r7Var != null && r7Var.getSearchField() != null) {
                this.q0.getSearchField().setCursorColor(getThemedColor(pqb.Ne));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        ui3 ui3Var;
        vs8 vs8Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (vs8Var = this.Q0) != null) {
            if (vs8Var.getParent() != null) {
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
                dk3 dk3Var = this.M0;
                if (dk3Var != null) {
                    dk3Var.removeSelfFromStack();
                }
            } else if (this.J) {
                removeSelfFromStack();
                dk3 dk3Var2 = this.N0;
                if (dk3Var2 != null && (ui3Var = dk3Var2.H3) != null && ui3Var.c()) {
                    this.N0.H3.a();
                }
            }
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        vs8 vs8Var = this.Q0;
        if (vs8Var != null && vs8Var.getVisibility() == 0) {
            vs8 vs8Var2 = this.Q0;
            if (z) {
                vs8Var2.setAlpha(1.0f - f);
            } else {
                vs8Var2.setAlpha(f);
            }
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        this.P0.d();
    }

    @Override
    public final l82 p() {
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
        l82 l82Var = this.f;
        if (l82Var != null) {
            l82Var.setAlpha(f);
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
        l82 l82Var = this.f;
        if (l82Var != null) {
            l82Var.setAlpha(f);
            this.f.setTranslationX((1.0f - f) * gl.M(40.0f));
        }
    }

    @Override
    public final void v() {
        this.O.B0(0);
    }

    public final void w0(boolean z) {
        float f;
        boolean z2;
        ui3 ui3Var;
        this.t0 = z;
        ValueAnimator valueAnimator = this.Z0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Z0.cancel();
        }
        if (this.b1 == null) {
            llc l = this.s0.l(8, false);
            this.b1 = l;
            if (this.N0 != null) {
                nrb.h(pqb.d6, getResourceProvider(), l);
            }
            this.e.addView(this.b1, que.c(44.0f, -1));
        }
        float f2 = this.X;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.Z0 = ValueAnimator.ofFloat(f2, f);
        gl.U3(this.s0, false, 1.0f, true, true);
        dk3 dk3Var = this.N0;
        if (dk3Var != null && (ui3Var = dk3Var.H3) != null) {
            ui3Var.N = !z;
        }
        if (!z && this.s0.getVisibility() == 0 && this.s0.getAlpha() == 1.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a1 = z2;
        this.Z0.addUpdateListener(new hoa(this, (byte) 28));
        this.s0.setVisibility(0);
        if (!z) {
            this.r0.setVisibility(0);
        } else {
            gl.W2(getParentActivity(), this.classGuid);
            T0(false);
        }
        this.Z0.addListener(new t1c(this, z, (byte) 0));
        this.Z0.setDuration(200L);
        this.Z0.setInterpolator(t43.f);
        this.Z0.start();
        ep7.e().k(ep7.u4, Boolean.TRUE);
    }

    public final void x0() {
        dr3 dr3Var;
        View view;
        a aVar;
        float f;
        int i;
        if (Build.VERSION.SDK_INT >= 31 && (dr3Var = this.i1) != null) {
            int M = gl.M(48.0f);
            int M2 = gl.M(48.0f) + ((int) this.V0.c(gl.M(14.0f)));
            dk3 dk3Var = this.N0;
            if (dk3Var != null) {
                view = dk3Var.fragmentView;
                aVar = dk3Var.getActionBar();
            } else {
                view = this.fragmentView;
                aVar = this.actionBar;
            }
            int measuredHeight = (view.getMeasuredHeight() - this.h1) - gl.M(8.0f);
            this.p1.set(0.0f, -M, view.getMeasuredWidth(), aVar.getMeasuredHeight() + M + M2);
            RectF rectF = this.q1;
            rectF.set(0.0f, measuredHeight - gl.M(56.0f), view.getMeasuredWidth(), measuredHeight);
            if (l96.e(262144)) {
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
            dr3Var.g(i, this.o1);
            dr3Var.e(this.n1, view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    public final void y0() {
        m1c m1cVar;
        h1c h1cVar = this.s;
        long j = this.a;
        if (!h1cVar.e(j) && (m1cVar = this.G) != null) {
            int M0 = m1cVar.M0();
            if (this.b.isEmpty() || M0 >= this.r.b() - 5) {
                h1cVar.o(j);
            }
            A0();
        }
    }

    public final void z0(boolean z) {
        String str;
        ce7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        dd2 dd2Var = this.I0;
        if (dd2Var != null && ((str = this.z0) != null || this.A0)) {
            pnc.l(M0, str, false, Boolean.valueOf(!dd2Var.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.z0 = null;
            this.A0 = false;
        } else if (this.z0 != null && z && N0 != null && N0.call == null && this.fragmentView != null && getParentActivity() != null) {
            ks2.v(null, 2131748659, e31.b0(this), 2131624080, 36);
            this.z0 = null;
        }
    }

    @Override
    public final void r() {
    }

    @Override
    public final void I(int i, int i2, int i3, int i4, boolean z, boolean z2) {
    }
}
