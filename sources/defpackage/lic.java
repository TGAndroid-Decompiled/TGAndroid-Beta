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
public class lic extends e implements r18, t12, hv6 {
    public static final HashSet v1 = new HashSet();
    public final boolean A0;
    public final boolean B0;
    public String C0;
    public boolean D0;
    public HashSet E0;
    public boolean F0;
    public boolean G0;
    public byte H;
    public w52 H0;
    public boolean I;
    public cic I0;
    public phc J;
    public FrameLayout J0;
    public boolean K;
    public db1 K0;
    public boolean L;
    public bg2 L0;
    public boolean M;
    public aic M0;
    public TLRPC.ChatFull N;
    public boolean N0;
    public boolean O;
    public fm9 O0;
    public atc P;
    public bp3 P0;
    public boolean Q;
    public bp3 Q0;
    public yhc R;
    public boolean R0;
    public rhc S;
    public final ro S0;
    public kic T;
    public l69 T0;
    public c8 U;
    public long U0;
    public c8 V;
    public y12 V0;
    public c8 W;
    public float W0;
    public c8 X;
    public boolean X0;
    public c8 Y;
    public ep3 Y0;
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
    public uhc d;
    public boolean d0;
    public boolean d1;
    public ylb e;
    public final HashSet e0;
    public o3d e1;
    public db2 f;
    public boolean f0;
    public boolean f1;
    public NumberTextView g0;
    public iic g1;
    public sx4 h;
    public t7 h0;
    public boolean h1;
    public t7 i0;
    public int i1;
    public t7 j0;
    public int j1;
    public t7 k0;
    public int k1;
    public t7 l0;
    public final jw3 l1;
    public t7 m0;
    public final ca5 m1;
    public ogc n;
    public c8 n0;
    public final ca5 n1;
    public c8 o0;
    public final y95 o1;
    public c8 p0;
    public final jn0 p1;
    public t7 q0;
    public f2d q1;
    public final dic r;
    public RadialProgressView r0;
    public final ArrayList r1;
    public final khc s;
    public d79 s0;
    public final RectF s1;
    public t7 t0;
    public final RectF t1;
    public t7 u0;
    public int u1;
    public hic v0;
    public mic w;
    public boolean w0;
    public fn3 x;
    public final boolean x0;
    public int y;
    public final boolean y0;
    public final boolean z0;

    public lic(Bundle bundle) {
        super(bundle);
        this.b = new ArrayList();
        this.r = new dic(this);
        this.y = 0;
        this.I = true;
        this.K = true;
        this.Z = true;
        this.a0 = 0.0f;
        this.e0 = new HashSet();
        this.F0 = false;
        this.S0 = new ro(new int[]{v18.v5});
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
        this.Z0 = !ny6.w("topics_end_reached_", j, getUserConfig().j(), false);
        y95 y95Var = new y95();
        this.o1 = y95Var;
        y95Var.a(getThemedColor(j6c.X5));
        if (Build.VERSION.SDK_INT >= 31) {
            this.l1 = new jw3(false);
            this.m1 = new ca5(null);
            ca5 ca5Var = new ca5(null);
            this.n1 = ca5Var;
            jn0 jn0Var = new jn0(ca5Var, ca5Var, ca5Var);
            this.p1 = jn0Var;
            jn0Var.k = true;
            return;
        }
        this.l1 = null;
        this.m1 = null;
        this.n1 = null;
        this.p1 = new jn0(y95Var, y95Var, y95Var);
    }

    public static e N0(ep7 ep7Var, sr7 sr7Var, Bundle bundle) {
        long j = bundle.getLong("chat_id");
        if (j != 0) {
            TLRPC.Dialog S0 = ep7Var.S0(-j);
            if (S0 != null && S0.view_forum_as_messages) {
                return new zw1(bundle);
            }
            TLRPC.ChatFull N0 = ep7Var.N0(j);
            if (N0 == null) {
                N0 = sr7Var.H0(j, true, new CountDownLatch(1), false, false, 0);
            }
            if (N0 != null && N0.view_forum_as_messages) {
                return new zw1(bundle);
            }
        }
        return new lic(bundle);
    }

    public static e O0(LaunchActivity launchActivity, Bundle bundle) {
        return N0(ep7.s1(launchActivity.S), sr7.a0(launchActivity.S), bundle);
    }

    public static void U0(defpackage.zw1 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lic.U0(zw1):void");
    }

    public static int x0(lic licVar) {
        return licVar.currentAccount;
    }

    @Override
    public final ca5 E() {
        return this.n1;
    }

    public final void F0(boolean z) {
        float f;
        boolean z2;
        tn3 tn3Var;
        this.w0 = z;
        ValueAnimator valueAnimator = this.c1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.c1.cancel();
        }
        if (this.e1 == null) {
            o3d n = this.v0.n(8, false);
            this.e1 = n;
            if (this.Q0 != null) {
                m7c.h(j6c.X5, getResourceProvider(), n);
            }
            this.e.addView(this.e1, zdf.c(44.0f, -1));
        }
        float f2 = this.a0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.c1 = ValueAnimator.ofFloat(f2, f);
        cm.W3(this.v0, false, 1.0f, true, true);
        bp3 bp3Var = this.Q0;
        if (bp3Var != null && (tn3Var = bp3Var.K3) != null) {
            tn3Var.Q = !z;
        }
        if (!z && this.v0.getVisibility() == 0 && this.v0.getAlpha() == 1.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.d1 = z2;
        this.c1.addUpdateListener(new grb(this, (byte) 11));
        this.v0.setVisibility(0);
        if (!z) {
            this.u0.setVisibility(0);
        } else {
            cm.Y2(getParentActivity(), this.classGuid);
            c1(false);
        }
        this.c1.addListener(new whc(this, z, (byte) 0));
        this.c1.setDuration(200L);
        this.c1.setInterpolator(i83.f);
        this.c1.start();
        v18.e().k(v18.w4, Boolean.TRUE);
    }

    @Override
    public final l4b G() {
        return this.d;
    }

    public final void G0() {
        jw3 jw3Var;
        View view;
        a aVar;
        float f;
        int i;
        if (Build.VERSION.SDK_INT >= 31 && (jw3Var = this.l1) != null) {
            int M = cm.M(48.0f);
            int M2 = cm.M(48.0f) + ((int) this.Y0.c(cm.M(14.0f)));
            bp3 bp3Var = this.Q0;
            if (bp3Var != null) {
                view = bp3Var.fragmentView;
                aVar = bp3Var.getActionBar();
            } else {
                view = this.fragmentView;
                aVar = this.actionBar;
            }
            int measuredHeight = (view.getMeasuredHeight() - this.k1) - cm.M(8.0f);
            this.s1.set(0.0f, -M, view.getMeasuredWidth(), aVar.getMeasuredHeight() + M + M2);
            RectF rectF = this.t1;
            rectF.set(0.0f, measuredHeight - cm.M(56.0f), view.getMeasuredWidth(), measuredHeight);
            if (fk6.e(262144)) {
                f = 0.0f;
            } else {
                f = -cm.M(48.0f);
            }
            rectF.inset(0.0f, f);
            if (this.Q0 != null) {
                i = 2;
            } else {
                i = 1;
            }
            jw3Var.g(i, this.r1);
            jw3Var.e(this.q1, view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    public final void H0() {
        phc phcVar;
        khc khcVar = this.s;
        long j = this.a;
        if (!khcVar.e(j) && (phcVar = this.J) != null) {
            int M0 = phcVar.M0();
            if (this.b.isEmpty() || M0 >= this.r.b() - 5) {
                khcVar.o(j);
            }
            J0();
        }
    }

    public final void I0(boolean z) {
        String str;
        ep7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        bg2 bg2Var = this.L0;
        if (bg2Var != null && ((str = this.C0) != null || this.D0)) {
            u5d.l(M0, str, false, Boolean.valueOf(!bg2Var.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.C0 = null;
            this.D0 = false;
        } else if (this.C0 != null && z && N0 != null && N0.call == null && this.fragmentView != null && getParentActivity() != null) {
            xv2.v(null, 2131748595, d51.b0(this), 2131624097, 36);
            this.C0 = null;
        }
    }

    public final void J0() {
        boolean z;
        khc khcVar = this.s;
        cu6 cu6Var = khcVar.a;
        LongSparseIntArray longSparseIntArray = khcVar.c;
        long j = this.a;
        if (longSparseIntArray.get(j, 0) == 1 && (cu6Var.f(j) == null || ((ArrayList) cu6Var.f(j)).isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        this.N0 = z;
        if (this.H0 != null) {
            ArrayList arrayList = this.b;
            if (arrayList.size() == 0 || (arrayList.size() == 1 && ((eic) arrayList.get(0)).c != null && ((eic) arrayList.get(0)).c.id == 1)) {
                this.H0.e(this.N0, this.fragmentBeginToShow);
            }
        }
        yhc yhcVar = this.R;
        if (yhcVar != null) {
            yhcVar.Q0(yhcVar.D1());
        }
        c1(true);
    }

    public final void K0() {
        int i;
        float f;
        float f2;
        bp3 bp3Var = this.Q0;
        float f3 = 0.0f;
        if (bp3Var != null) {
            int M = cm.M(14.0f);
            ep3 ep3Var = bp3Var.O1;
            if (ep3Var != null) {
                f = ep3Var.c(M);
            } else {
                f = 0.0f;
            }
            float f4 = f + 0.0f;
            ep3 ep3Var2 = this.Y0;
            if (ep3Var2 != null) {
                float M2 = cm.M(7.0f);
                ep3 ep3Var3 = this.Q0.O1;
                if (ep3Var3 != null) {
                    f2 = ep3Var3.getMetadata().c.a;
                } else {
                    f2 = 0.0f;
                }
                ep3Var2.setTranslationY(f4 - (f2 * M2));
                ep3 ep3Var4 = this.Y0;
                int M3 = cm.M(14.0f);
                int M4 = cm.M(7.0f);
                ep3 ep3Var5 = this.Q0.O1;
                if (ep3Var5 != null) {
                    f3 = ep3Var5.getMetadata().c.a;
                }
                f3 = ep3Var4.c(cm.X1(f3, M3, M4)) + f4;
            } else {
                f3 = f4;
            }
        } else {
            ep3 ep3Var6 = this.Y0;
            if (ep3Var6 != null) {
                f3 = 0.0f + ep3Var6.c(cm.M(14.0f));
            }
        }
        int i2 = this.k1 + this.i1;
        if (this.Z) {
            i = cm.M(51.0f);
        } else {
            i = 0;
        }
        this.R.setPadding(0, (int) f3, 0, i2 + i);
    }

    public final void L0() {
        this.e0.clear();
        this.actionBar.A();
        cm.Y3(this.R);
        d1();
    }

    public final void M0(HashSet hashSet, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String J0 = on6.J0(hashSet.size(), "DeleteTopics");
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = J0;
        ArrayList arrayList = new ArrayList(hashSet);
        if (hashSet.size() == 1) {
            eeVar.X = on6.a0(null, null, 2131751457, this.s.f(this.a, ((Integer) arrayList.get(0)).intValue()).title);
        } else {
            eeVar.X = on6.M0(2131751456, null);
        }
        alertDialog$Builder.j(on6.M0(2131751557, null), new ou(this, hashSet, arrayList, runnable, (byte) 27));
        alertDialog$Builder.g(on6.M0(2131752564, null), new nhc((byte) 0));
        eeVar.show();
        TextView textView = (TextView) eeVar.d(-1);
        if (textView != null) {
            m7c.X(textView, j6c.k7, getResourceProvider());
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
        if (getParentLayout() != null && !((ActionBarLayout) getParentLayout()).v() && (view instanceof iic)) {
            TLRPC.TL_forumTopic tL_forumTopic = ((iic) view).Q;
            ep7 messagesController = getMessagesController();
            long j2 = this.a;
            long j3 = -j2;
            boolean B2 = messagesController.B2(j3);
            if (tL_forumTopic == null) {
                j = 0;
            } else if (B2) {
                j = gl3.n(tL_forumTopic.from_id);
            } else {
                j = tL_forumTopic.id;
            }
            if (this.x0) {
                mic micVar = this.w;
                if (micVar != null) {
                    pic picVar = micVar.a;
                    Bundle bundle = new Bundle();
                    sic sicVar = picVar.a;
                    bundle.putLong("dialog_id", sicVar.c);
                    bundle.putLong("topic_id", tL_forumTopic.id);
                    bundle.putBoolean("exception", true);
                    za9 za9Var = new za9(bundle, null);
                    za9Var.s = new g8a(picVar, tL_forumTopic, (byte) 19);
                    sicVar.presentFragment(za9Var);
                }
                bp3 bp3Var = this.P0;
                if (bp3Var != null) {
                    bp3Var.r3(j3, j, true, this);
                }
            } else if (this.e0.size() > 0) {
                Z0(view);
            } else {
                if (this.inPreviewMode && cm.R1()) {
                    for (e eVar : getParentLayout().getFragmentStack()) {
                        if (eVar instanceof bp3) {
                            bp3 bp3Var2 = (bp3) eVar;
                            if (bp3Var2.R3()) {
                                rr7 rr7Var = bp3Var2.u2;
                                if (rr7Var.a == j3 && rr7Var.b == j) {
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
                lw4.m(this, j2, tL_forumTopic, 0);
            }
        }
    }

    @Override
    public final long R() {
        return 0L;
    }

    public final boolean R0(View view, float f) {
        if (this.x0 || getParentLayout() == null || ((ActionBarLayout) getParentLayout()).v()) {
            return false;
        }
        if (!this.actionBar.B() && !cm.R1() && (view instanceof iic)) {
            iic iicVar = (iic) view;
            if (iicVar.Y(f)) {
                Y0(iicVar);
                this.R.O0(true);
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
        SharedPreferences.Editor edit = ep7.s1(this.currentAccount).c4.edit();
        edit.putLong("dialog_join_requested_time_" + (-this.a), System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean V = dg2.V(e());
        int i = d86.s1;
        d86.y0(parentActivity, this, d51.b0(this), V);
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
        profileActivity.J3(this.N);
        if (this.fragmentView.getMeasuredHeight() > this.fragmentView.getMeasuredWidth() && this.f.getAvatarImageView().getImageReceiver().B() && z) {
            i = 2;
        } else {
            i = 1;
        }
        profileActivity.Q3(i);
        presentFragment(profileActivity);
    }

    public final void V0(int i) {
        int i2;
        int i3;
        if (this.Q != i) {
            this.Q = i;
            atc atcVar = this.P;
            if (i == 0) {
                i2 = j6c.mf;
            } else {
                i2 = j6c.k7;
            }
            atcVar.setTextColorKey(i2);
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
        if (hwa.o() == 0) {
            return;
        }
        uhc uhcVar = this.d;
        if (uhcVar != null) {
            if (z) {
                uhcVar.setLayerType(2, null);
                uhcVar.setClipChildren(false);
                uhcVar.setClipToPadding(false);
            } else {
                uhcVar.setLayerType(0, null);
                uhcVar.setClipChildren(true);
                uhcVar.setClipToPadding(true);
            }
        }
        this.d.requestLayout();
        this.actionBar.requestLayout();
    }

    public final void X0(float f) {
        if (hwa.o() != 0) {
            this.W0 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            yhc yhcVar = this.R;
            if (yhcVar != null) {
                float e = le9.e(1.0f, this.W0, 0.05f, 1.0f);
                yhcVar.setPivotX(0.0f);
                yhcVar.setPivotY(0.0f);
                yhcVar.setScaleX(e);
                yhcVar.setScaleY(e);
                this.actionBar.setPivotX(0.0f);
                this.actionBar.setPivotY(0.0f);
                this.actionBar.setScaleX(e);
                this.actionBar.setScaleY(e);
            }
        }
    }

    public final void Y0(yk3 yk3Var) {
        boolean z;
        long j;
        try {
            yk3Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        ?? r3 = {new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232594, 1, getResourceProvider(), getParentActivity())};
        final TLRPC.TL_forumTopic tL_forumTopic = yk3Var.Q;
        uf2 uf2Var = new uf2(getParentActivity(), this.currentAccount, r3[0].getSwipeBack(), false, new thc(this, tL_forumTopic), getResourceProvider());
        int b = r3[0].b(uf2Var.f);
        uf2Var.o = true;
        long j2 = this.a;
        long j3 = -j2;
        uf2Var.e(j3, tL_forumTopic.id, null);
        if (dg2.y(15, e())) {
            c8 c8Var = new c8(getParentActivity(), true, false);
            if (tL_forumTopic.pinned) {
                c8Var.k(on6.M0(2131751411, null), 2131232427, null);
            } else {
                c8Var.k(on6.M0(2131751412, null), 2131232307, null);
            }
            c8Var.setMinimumWidth(160);
            z = false;
            c8Var.setOnClickListener(new View.OnClickListener(this) {
                public final lic b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    lic licVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            lic licVar2 = this.b;
                            licVar2.G0 = true;
                            licVar2.R0 = true;
                            licVar2.s.t(licVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, licVar2);
                            licVar2.finishPreviewFragment();
                            return;
                        case 1:
                            licVar.R0 = true;
                            licVar.s.z(tL_forumTopic2.id, licVar.a, !tL_forumTopic2.closed);
                            licVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            licVar.M0(hashSet, new jw4(licVar, (byte) 5));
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
            c8Var2.k(on6.M0(2131743371, null), 2131232270, null);
        } else {
            c8Var2.k(on6.M0(2131747989, null), 2131232426, null);
        }
        c8Var2.setMinimumWidth(160);
        c8Var2.setOnClickListener(new eg(this, tL_forumTopic, (Serializable) r3, b, (byte) 7));
        boolean z2 = false;
        r3[0].addView(c8Var2);
        if (dg2.i(this.currentAccount, e(), tL_forumTopic)) {
            c8 c8Var3 = new c8(getParentActivity(), false, false);
            if (tL_forumTopic.closed) {
                c8Var3.k(on6.M0(2131745687, null), 2131232420, null);
            } else {
                c8Var3.k(on6.M0(2131751998, null), 2131232418, null);
            }
            c8Var3.setMinimumWidth(160);
            c8Var3.setOnClickListener(new View.OnClickListener(this) {
                public final lic b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    lic licVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            lic licVar2 = this.b;
                            licVar2.G0 = true;
                            licVar2.R0 = true;
                            licVar2.s.t(licVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, licVar2);
                            licVar2.finishPreviewFragment();
                            return;
                        case 1:
                            licVar.R0 = true;
                            licVar.s.z(tL_forumTopic2.id, licVar.a, !tL_forumTopic2.closed);
                            licVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            licVar.M0(hashSet, new jw4(licVar, (byte) 5));
                            return;
                    }
                }
            });
            z2 = false;
            r3[0].addView(c8Var3);
        }
        if (dg2.e(this.currentAccount, e(), tL_forumTopic)) {
            c8 c8Var4 = new c8(getParentActivity(), z2, true);
            c8Var4.k(on6.J0(1, "DeleteTopics"), 2131232122, null);
            c8Var4.c(j6c.k7, j6c.j7);
            c8Var4.setMinimumWidth(160);
            c8Var4.setOnClickListener(new View.OnClickListener(this) {
                public final lic b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    lic licVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            lic licVar2 = this.b;
                            licVar2.G0 = true;
                            licVar2.R0 = true;
                            licVar2.s.t(licVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, licVar2);
                            licVar2.finishPreviewFragment();
                            return;
                        case 1:
                            licVar.R0 = true;
                            licVar.s.z(tL_forumTopic2.id, licVar.a, !tL_forumTopic2.closed);
                            licVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            licVar.M0(hashSet, new jw4(licVar, (byte) 5));
                            return;
                    }
                }
            });
            r3[0].addView(c8Var4);
        }
        boolean B2 = getMessagesController().B2(j3);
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
            this.parentLayout.getOverlayContainerView().addView(this.T0, zdf.c(-1.0f, -1));
        }
        zw1 zw1Var = new zw1(ny6.i(j2, "chat_id"));
        TLRPC.TL_forumTopic tL_forumTopic2 = yk3Var.Q;
        if (B2) {
            j = gl3.n(tL_forumTopic2.from_id);
        } else {
            j = tL_forumTopic2.id;
        }
        lw4.a(zw1Var, rr7.a(j3, j));
        presentFragmentAsPreviewWithMenu(zw1Var, r3[0]);
    }

    public final void Z0(android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lic.Z0(android.view.View):void");
    }

    @Override
    public final long a() {
        return -this.a;
    }

    public final void a1(boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lic.a1(boolean):void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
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
        radialProgressView.setProgressColor(getThemedColor(j6c.mf));
        this.h.updateColors();
        d79 d79Var = this.s0;
        int i = j6c.X5;
        d79Var.setBackgroundColor(getThemedColor(i));
        this.actionBar.setActionModeColor(getThemedColor(i));
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(getThemedColor(j6c.m8));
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
        ep7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        int i = 0;
        if (!dg2.r0(getMessagesController().M0(Long.valueOf(j))) && dg2.w(15, M0) && !this.w0 && !this.x0 && !this.N0) {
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
        aw5 aw5Var;
        aw5 aw5Var2;
        bp3 bp3Var = this.Q0;
        if (bp3Var != null && bp3Var.a0) {
            i = cm.M(72.0f);
        } else {
            i = 0;
        }
        this.i1 = i;
        bp3 bp3Var2 = this.Q0;
        if (bp3Var2 != null && bp3Var2.a0) {
            i2 = cm.M(64.0f);
        } else {
            i2 = 0;
        }
        this.j1 = i2;
        uhc uhcVar = new uhc(this, context);
        this.d = uhcVar;
        this.fragmentView = uhcVar;
        m7c.h(j6c.X5, getResourceProvider(), uhcVar);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setClipContent(true);
        a aVar = this.actionBar;
        if ((!cm.R1() || ((aw5Var2 = this.parentLayout) != null && ((ActionBarLayout) aw5Var2).b)) && !this.inPreviewMode) {
            z = true;
        } else {
            z = false;
        }
        aVar.setOccupyStatusBar(z);
        if (this.inPreviewMode) {
            this.actionBar.setBackgroundColor(0);
            this.actionBar.setInterceptTouches(false);
        }
        this.actionBar.setBackButtonDrawable(new af0(false));
        this.actionBar.setActionBarMenuOnItemClick(new xhc(this, context));
        this.actionBar.setOnClickListener(new View.OnClickListener(this) {
            public final lic b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                t7 t7Var;
                byte b2 = r2;
                lic licVar = this.b;
                switch (b2) {
                    case 0:
                        if (!licVar.w0) {
                            licVar.T0(false);
                            return;
                        }
                        return;
                    case 1:
                        licVar.presentFragment(qgc.m0(licVar.a, 0L));
                        return;
                    case 2:
                        licVar.getMessagesController().f2(-licVar.a, null, licVar.e());
                        licVar.a1(false);
                        return;
                    case 3:
                        licVar.finishPreviewFragment();
                        return;
                    default:
                        bp3 bp3Var3 = licVar.Q0;
                        if (bp3Var3 != null && (t7Var = bp3Var3.n0) != null) {
                            t7Var.performClick();
                            return;
                        }
                        return;
                }
            }
        });
        s6 w = this.actionBar.w();
        if (this.Q0 != null) {
            t7 a = w.a(0, 2131232516);
            this.t0 = a;
            a.setOnClickListener(new View.OnClickListener(this) {
                public final lic b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    t7 t7Var;
                    byte b2 = r2;
                    lic licVar = this.b;
                    switch (b2) {
                        case 0:
                            if (!licVar.w0) {
                                licVar.T0(false);
                                return;
                            }
                            return;
                        case 1:
                            licVar.presentFragment(qgc.m0(licVar.a, 0L));
                            return;
                        case 2:
                            licVar.getMessagesController().f2(-licVar.a, null, licVar.e());
                            licVar.a1(false);
                            return;
                        case 3:
                            licVar.finishPreviewFragment();
                            return;
                        default:
                            bp3 bp3Var3 = licVar.Q0;
                            if (bp3Var3 != null && (t7Var = bp3Var3.n0) != null) {
                                t7Var.performClick();
                                return;
                            }
                            return;
                    }
                }
            });
        } else {
            t7 a2 = w.a(0, 2131232516);
            this.t0 = a2;
            a2.N();
            a2.K(new i30(this, (byte) 24));
            this.t0.setSearchPaddingStart(56);
            this.t0.setSearchFieldHint(on6.M0(2131745440, null));
            EditTextBoldCursor searchField = this.t0.getSearchField();
            m7c.X(searchField, j6c.A6, getResourceProvider());
            m7c.D(searchField, j6c.Bj, getResourceProvider());
            m7c.v(searchField, j6c.He, getResourceProvider());
        }
        boolean z5 = w.c;
        a aVar2 = w.b;
        if (z5) {
            i3 = aVar2.u0;
        } else {
            i3 = aVar2.t0;
        }
        t7 b2 = w.b(0, 2131231252, null, i3, null, cm.M(48.0f), null, null);
        this.u0 = b2;
        b2.setContentDescription(on6.M0(2131754834, null));
        this.u0.e(1, 2131232127, on6.M0(2131743526, null));
        this.V = this.u0.e(2, 2131232059, on6.M0(2131754394, null));
        t7 t7Var = this.u0;
        this.X = t7Var.d(14, 0, new bi9(2131623944, cm.M(24.0f), cm.M(24.0f)), on6.M0(2131753572, null), true, false, t7Var.q0);
        this.U = this.u0.e(3, 2131232419, on6.M0(2131751661, null));
        this.Y = this.u0.e(15, 2131232347, on6.M0(2131745834, null));
        this.W = this.u0.d(11, 2131232209, null, on6.M0(2131748672, null), true, false, null);
        db2 db2Var = new db2(context, this, false, this.resourceProvider);
        this.f = db2Var;
        db2Var.getAvatarImageView().setRoundRadius(cm.M(16.0f));
        db2 db2Var2 = this.f;
        if ((!cm.R1() || ((aw5Var = this.parentLayout) != null && ((ActionBarLayout) aw5Var).b)) && !this.inPreviewMode) {
            z2 = true;
        } else {
            z2 = false;
        }
        db2Var2.setOccupyStatusBar(z2);
        db2 db2Var3 = this.f;
        long j = -this.a;
        if (j < 0) {
            f = 16.0f;
            z3 = true;
        } else {
            f = 16.0f;
            z3 = false;
        }
        db2Var3.b = z3;
        db2Var3.setClipChildren(false);
        this.actionBar.addView(this.f, 0, zdf.d(-2, -1.0f, 51, 56.0f, 0.0f, 86.0f, 0.0f));
        if (!this.x0) {
            this.f.getAvatarImageView().setOnClickListener(new h6(this, (byte) 17));
        }
        this.R = new yhc(this, context);
        s3d s3dVar = new s3d(this.d);
        ViewGroup viewGroup = this.d;
        jn0 jn0Var = this.p1;
        jn0Var.h = s3dVar;
        jn0Var.i = viewGroup;
        yhc yhcVar = this.R;
        bp3 bp3Var3 = this.Q0;
        if (bp3Var3 != null) {
            viewGroup = (ViewGroup) bp3Var3.getFragmentView();
        }
        yhc yhcVar2 = this.R;
        Objects.requireNonNull(yhcVar2);
        this.q1 = new f2d(yhcVar, viewGroup, new nn5(yhcVar2, (byte) 2));
        this.R.J0(new jw4(this, (byte) 6));
        SpannableString spannableString = new SpannableString("#");
        kw4 c = lw4.c(getParentActivity(), 0.85f, -1, false);
        c.setBounds(0, cm.M(2.0f), cm.M(f), cm.M(18.0f));
        spannableString.setSpan(new ImageSpan(c, 2), 0, 1, 33);
        fn3 fn3Var = new fn3(this, cm.J2(on6.M0(2131754714, null), spannableString, "#"), cm.J2(on6.M0(2131754716, null), spannableString, "#"));
        this.x = fn3Var;
        fn3Var.b();
        if (this.I) {
            b = 2;
        } else {
            b = 0;
        }
        this.H = b;
        fn3 fn3Var2 = this.x;
        if (b != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        fn3Var2.X = z4;
        aic aicVar = new aic(this);
        this.R.setHideIfEmpty(false);
        aicVar.m = false;
        aicVar.C = false;
        yhc yhcVar3 = this.R;
        this.M0 = aicVar;
        yhcVar3.setItemAnimator(aicVar);
        this.R.setOnScrollListener(new bic(this, (byte) 0));
        yhc yhcVar4 = this.R;
        yhcVar4.a2 = true;
        yhcVar4.b2 = false;
        fm9 fm9Var = new fm9(yhcVar4, true);
        this.O0 = fm9Var;
        this.R.setItemsEnterAnimator(fm9Var);
        this.R.setOnItemClickListener(new fj9(this, (byte) 25));
        this.R.setOnItemLongClickListener(new mhc(this));
        this.R.setOnScrollListener(new bic(this, (byte) 1));
        yhc yhcVar5 = this.R;
        phc phcVar = new phc(this);
        this.J = phcVar;
        yhcVar5.setLayoutManager(phcVar);
        this.R.setAdapter(this.r);
        this.R.setClipToPadding(false);
        this.R.l(new qhc(this));
        kic kicVar = new kic(this);
        this.T = kicVar;
        rhc rhcVar = new rhc(this, kicVar);
        this.S = rhcVar;
        rhcVar.h(this.R);
        this.d.addView(this.R, zdf.c(-1.0f, -1));
        ((ViewGroup.MarginLayoutParams) this.R.getLayoutParams()).topMargin = -cm.M(100.0f);
        sx4 sx4Var = new sx4(this.resourceProvider, getParentActivity(), false);
        this.h = sx4Var;
        this.d.addView(sx4Var, sx4.b());
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final lic b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                t7 t7Var2;
                byte b22 = r2;
                lic licVar = this.b;
                switch (b22) {
                    case 0:
                        if (!licVar.w0) {
                            licVar.T0(false);
                            return;
                        }
                        return;
                    case 1:
                        licVar.presentFragment(qgc.m0(licVar.a, 0L));
                        return;
                    case 2:
                        licVar.getMessagesController().f2(-licVar.a, null, licVar.e());
                        licVar.a1(false);
                        return;
                    case 3:
                        licVar.finishPreviewFragment();
                        return;
                    default:
                        bp3 bp3Var32 = licVar.Q0;
                        if (bp3Var32 != null && (t7Var2 = bp3Var32.n0) != null) {
                            t7Var2.performClick();
                            return;
                        }
                        return;
                }
            }
        });
        this.h.c.setImageResource(2131231274);
        this.h.c.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.h.c.setPadding(cm.M(12.0f), cm.M(12.0f), cm.M(12.0f), cm.M(12.0f));
        this.h.setContentDescription(on6.M0(2131751661, null));
        js4 js4Var = new js4(context, null);
        js4Var.setViewType(24);
        js4Var.setVisibility(8);
        js4Var.x = true;
        ogc ogcVar = new ogc(context, (byte) 1);
        TextView textView = new TextView(context);
        ogcVar.d = textView;
        if (on6.a0) {
            spannableStringBuilder = new SpannableStringBuilder("  ");
            spannableStringBuilder.setSpan(new mq2(2131230877, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) on6.M0(2131743779, null));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131743779, null));
            spannableStringBuilder.append((CharSequence) "  ");
            spannableStringBuilder.setSpan(new mq2(2131230875, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        }
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setLayerType(2, null);
        m7c.X(textView, j6c.s6, getResourceProvider());
        boolean z6 = on6.a0;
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
        ogcVar.addView(textView, zdf.d(-2, -2.0f, 81, f2, 0.0f, f3, 32.0f));
        this.n = ogcVar;
        textView.setAlpha(0.0f);
        w52 w52Var = new w52(this, context, js4Var);
        this.H0 = w52Var;
        try {
            w52Var.b.getImageReceiver().L(2);
        } catch (Exception unused) {
        }
        this.H0.e(this.N0, this.fragmentBeginToShow);
        this.H0.d.setText(on6.M0(2131747748, null));
        g1();
        this.n.addView(js4Var);
        this.n.addView(this.H0);
        this.d.addView(this.n);
        this.R.setEmptyView(this.n);
        this.s0 = new d79(context, (byte) 17);
        atc atcVar = new atc(context);
        this.P = atcVar;
        this.s0.addView(atcVar);
        this.d.addView(this.s0, zdf.e(-1, 51, 80));
        this.P.setOnClickListener(new shc(this));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.r0 = radialProgressView;
        radialProgressView.setSize(cm.M(22.0f));
        this.r0.setVisibility(4);
        this.s0.addView(this.r0, zdf.e(30, 30, 17));
        ImageView imageView = new ImageView(context);
        this.a1 = imageView;
        imageView.setImageResource(2131231996);
        this.a1.setContentDescription(on6.M0(2131752000, null));
        ImageView imageView2 = this.a1;
        int i4 = j6c.Oe;
        imageView2.setBackground(b6c.c(null, b6c.b(getThemedColor(i4))));
        m7c.s(this.a1, i4, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        this.a1.setScaleType(ImageView.ScaleType.CENTER);
        this.s0.addView(this.a1, zdf.d(36, 36.0f, 53, 0.0f, 6.0f, 2.0f, 0.0f));
        this.a1.setOnClickListener(new View.OnClickListener(this) {
            public final lic b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                t7 t7Var2;
                byte b22 = r2;
                lic licVar = this.b;
                switch (b22) {
                    case 0:
                        if (!licVar.w0) {
                            licVar.T0(false);
                            return;
                        }
                        return;
                    case 1:
                        licVar.presentFragment(qgc.m0(licVar.a, 0L));
                        return;
                    case 2:
                        licVar.getMessagesController().f2(-licVar.a, null, licVar.e());
                        licVar.a1(false);
                        return;
                    case 3:
                        licVar.finishPreviewFragment();
                        return;
                    default:
                        bp3 bp3Var32 = licVar.Q0;
                        if (bp3Var32 != null && (t7Var2 = bp3Var32.n0) != null) {
                            t7Var2.performClick();
                            return;
                        }
                        return;
                }
            }
        });
        this.a1.setVisibility(8);
        a1(false);
        ylb ylbVar = new ylb((byte) 5, context, this);
        this.e = ylbVar;
        if (this.Q0 == null) {
            this.d.addView(ylbVar, zdf.e(-1, -1, 119));
        }
        hic hicVar = new hic(this, context);
        this.v0 = hicVar;
        hicVar.setVisibility(8);
        this.e.addView(this.v0, zdf.d(-1, -1.0f, 119, 0.0f, 44.0f, 0.0f, 0.0f));
        hic hicVar2 = this.v0;
        int i5 = j6c.X5;
        m7c.h(i5, getResourceProvider(), hicVar2);
        this.actionBar.setDrawBlurBackground(new mhc(this));
        getMessagesStorage().H0(this.a, true, null, true, false, 0);
        ep3 ep3Var = new ep3(context);
        this.Y0 = ep3Var;
        ep3Var.setPadding(cm.M(11.0f), cm.M(21.0f), cm.M(11.0f), cm.M(21.0f));
        hn0 c2 = jn0Var.c(this.Y0, pfe.n(this.resourceProvider), false);
        wz8.s(c2, cm.M(24.0f), 7.0f);
        this.Y0.setBlurredBackground(c2);
        this.Y0.setOnAnimatedHeightChangedListener(new jw4(this, (byte) 1));
        this.d.addView(this.Y0, zdf.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
        TLRPC.Chat e = e();
        if (e != null) {
            y12 y12Var = new y12(this, e);
            this.V0 = y12Var;
            this.Y0.addView(y12Var.b(), zdf.o(-1, 40));
            this.Y0.i(3, this.V0.b());
            this.Y0.h(this.V0.b());
            y12 y12Var2 = this.V0;
            y12Var2.m = new mhc(this);
            TLRPC.ChatFull chatFull = this.N;
            y12Var2.j = chatFull;
            if (chatFull != null) {
                y12Var2.c(chatFull.requests_pending, chatFull.recent_requesters, false);
            }
        }
        if (!this.inPreviewMode) {
            FrameLayout frameLayout = new FrameLayout(context);
            this.J0 = frameLayout;
            this.Y0.addView(frameLayout);
            this.Y0.i(4, this.J0);
            this.Y0.h(this.J0);
            this.Y0.j(this.J0, true, false);
            db1 db1Var = new db1(this, context, this);
            this.K0 = db1Var;
            this.J0.addView(db1Var);
            this.Y0.setCallFragmentContextView(this.K0);
        }
        FrameLayout.LayoutParams c3 = zdf.c(-2.0f, -1);
        if (this.inPreviewMode) {
            c3.topMargin = cm.m;
        }
        if (!isInPreviewMode()) {
            this.d.addView(this.actionBar, c3);
        }
        H0();
        l69 l69Var = new l69((byte) 15, context, this);
        this.T0 = l69Var;
        l69Var.setForeground(new ColorDrawable(lq2.o(getThemedColor(i5), 100)));
        this.T0.setFocusable(false);
        this.T0.setImportantForAccessibility(2);
        this.T0.setOnClickListener(new View.OnClickListener(this) {
            public final lic b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                t7 t7Var2;
                byte b22 = r2;
                lic licVar = this.b;
                switch (b22) {
                    case 0:
                        if (!licVar.w0) {
                            licVar.T0(false);
                            return;
                        }
                        return;
                    case 1:
                        licVar.presentFragment(qgc.m0(licVar.a, 0L));
                        return;
                    case 2:
                        licVar.getMessagesController().f2(-licVar.a, null, licVar.e());
                        licVar.a1(false);
                        return;
                    case 3:
                        licVar.finishPreviewFragment();
                        return;
                    default:
                        bp3 bp3Var32 = licVar.Q0;
                        if (bp3Var32 != null && (t7Var2 = bp3Var32.n0) != null) {
                            t7Var2.performClick();
                            return;
                        }
                        return;
                }
            }
        });
        this.T0.setFitsSystemWindows(true);
        this.Z = true;
        if (this.inPreviewMode && cm.R1()) {
            Iterator it = getParentLayout().getFragmentStack().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e eVar = (e) it.next();
                if (eVar instanceof bp3) {
                    bp3 bp3Var4 = (bp3) eVar;
                    if (bp3Var4.R3()) {
                        rr7 rr7Var = bp3Var4.u2;
                        if (rr7Var.a == j) {
                            this.U0 = rr7Var.b;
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
        if (dg2.R(e())) {
            getMessagesController().G0().a(j, new nx9(this, (byte) 23));
        }
        View view = this.fragmentView;
        mhc mhcVar = new mhc(this);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(view, mhcVar);
        return this.fragmentView;
    }

    @Override
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void d1() {
        boolean z;
        if (dg2.y(15, e()) && !this.e0.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (this.f0 != z) {
            this.f0 = z;
            dic dicVar = this.r;
            dicVar.m(0, dicVar.b());
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        int i3 = v18.V;
        long j = this.a;
        if (i == i3) {
            TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) objArr[0];
            TLRPC.ChatParticipants chatParticipants = chatFull2.participants;
            if (chatParticipants != null && (chatFull = this.N) != null) {
                chatFull.participants = chatParticipants;
            }
            if (chatFull2.id == j) {
                a1(false);
                y12 y12Var = this.V0;
                if (y12Var != null) {
                    y12Var.j = chatFull2;
                    y12Var.c(chatFull2.requests_pending, chatFull2.recent_requesters, true);
                }
                I0(((Boolean) objArr[3]).booleanValue());
            }
        } else if (i == v18.A5) {
            a1(false);
        } else if (i == v18.s3) {
            if (j == (-((Long) objArr[2]).longValue())) {
                this.b0 = (TL_stories.TL_premium_boostsStatus) objArr[0];
            }
        } else if (i == v18.v5) {
            if (j == ((Long) objArr[0]).longValue()) {
                h1(false, true);
                if (objArr.length > 1 && ((Boolean) objArr[1]).booleanValue()) {
                    H0();
                }
                J0();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = ep7.z5;
            if (intValue == 8192) {
                a1(false);
            }
            if ((intValue & 512) > 0) {
                getMessagesController().m4.y(j, false);
                boolean canScrollVertically = this.R.canScrollVertically(-1);
                h1(true, false);
                if (!canScrollVertically) {
                    this.J.m0(0);
                }
            }
        } else if (i == v18.r) {
            h1(false, false);
        } else if (i == v18.x2) {
            Long l = (Long) objArr[0];
            if (j == l.longValue()) {
                this.L0 = getMessagesController().g1(l.longValue(), false, null);
                db1 db1Var = this.K0;
                if (db1Var != null) {
                    db1Var.a(!this.fragmentBeginToShow);
                }
                I0(false);
            }
        } else if (i == v18.h0) {
            h1(false, false);
            a1(true);
        } else if (i != v18.w5 && i == v18.s) {
            removeSelfFromStack(true);
        }
        if (i == v18.j0 && getParentActivity() != null && this.inPreviewMode && cm.R1()) {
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
        return getMessagesController().M0(Long.valueOf(this.a));
    }

    public final void e1(float f) {
        this.a0 = f;
        f1();
        this.f1 = true;
        float f2 = 1.0f - f;
        this.f.getTitleTextView().setAlpha(f2);
        this.f.getSubtitleTextView().setAlpha(f2);
        o3d o3dVar = this.e1;
        if (o3dVar != null) {
            o3dVar.setTranslationY((-cm.M(16.0f)) * f2);
            this.e1.setAlpha(f);
        }
        this.v0.setTranslationY((-cm.M(16.0f)) * f2);
        this.v0.setAlpha(f);
        if (isInPreviewMode()) {
            this.e.invalidate();
        }
        this.d.invalidate();
        this.R.setAlpha(f2);
        if (this.d1) {
            float z = nk4.z(1.0f, this.a0, 0.02f, 0.98f);
            this.R.setScaleX(z);
            this.R.setScaleY(z);
        }
    }

    public final void f1() {
        int themedColor = getThemedColor(j6c.p8);
        a aVar = this.actionBar;
        int i = j6c.s8;
        aVar.J(lq2.f(this.a0, themedColor, getThemedColor(i)), false);
        this.actionBar.J(lq2.f(this.a0, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.I(lq2.f(this.a0, getThemedColor(j6c.n8), getThemedColor(j6c.t8)), false);
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(lq2.f(this.a0, getThemedColor(j6c.m8), getThemedColor(j6c.X5)));
        }
    }

    public final void g1() {
        w52 w52Var = this.H0;
        if (w52Var != null && w52Var.e != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
            mq2 mq2Var = new mq2(2131231252, 0);
            mq2Var.c(cm.M(16.0f));
            spannableStringBuilder.setSpan(mq2Var, 0, 1, 0);
            if (dg2.y(15, e())) {
                this.H0.e.setText(cm.J2(cm.V2(on6.M0(2131747746, null)), spannableStringBuilder, "%s"));
                return;
            }
            String M0 = on6.M0(2131750401, null);
            TLRPC.TL_forumTopic f = getMessagesController().m4.f(this.a, 1L);
            if (f != null) {
                M0 = f.title;
            }
            this.H0.e.setText(cm.V2(on6.a0("NoTopicsDescriptionUser", null, 2131747745, M0)));
        }
    }

    @Override
    public final bg2 getGroupCall() {
        bg2 bg2Var = this.L0;
        if (bg2Var != null && (bg2Var.b instanceof TLRPC.TL_groupCall)) {
            return bg2Var;
        }
        return null;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        hic hicVar = this.v0;
        if (hicVar != null && hicVar.d0 != null) {
            int i = og5.h;
        }
        return arrayList;
    }

    public final void h1(boolean z, boolean z2) {
        phc phcVar;
        aic aicVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (!z && this.R0) {
            z = true;
        }
        this.R0 = false;
        khc khcVar = this.s;
        long j = this.a;
        ArrayList l = khcVar.l(j);
        if (l != null) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            aic aicVar2 = null;
            if (muc.w(ep7.s1(this.currentAccount).X1(Long.valueOf(-j))) && this.y0) {
                arrayList.add(new eic(3, null));
            }
            for (int i = 0; i < l.size(); i++) {
                HashSet hashSet = this.E0;
                if (hashSet == null || !hashSet.contains(Integer.valueOf(((TLRPC.TL_forumTopic) l.get(i)).id))) {
                    arrayList.add(new eic(0, (TLRPC.TL_forumTopic) l.get(i)));
                }
            }
            if (!arrayList.isEmpty() && !khcVar.e(j) && this.Z0) {
                arrayList.add(new eic(1, null));
            }
            int size2 = arrayList.size();
            if (this.fragmentBeginToShow && z2 && size2 > size) {
                this.O0.b(size + 4);
                z = false;
            }
            this.y = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                eic eicVar = (eic) arrayList.get(i2);
                if (eicVar != null && (tL_forumTopic = eicVar.c) != null && tL_forumTopic.hidden) {
                    this.y++;
                }
            }
            yhc yhcVar = this.R;
            if (yhcVar != null) {
                ln9 itemAnimator = yhcVar.getItemAnimator();
                if (z) {
                    aicVar = this.M0;
                } else {
                    aicVar = null;
                }
                if (itemAnimator != aicVar) {
                    yhc yhcVar2 = this.R;
                    if (z) {
                        aicVar2 = this.M0;
                    }
                    yhcVar2.setItemAnimator(aicVar2);
                }
            }
            dic dicVar = this.r;
            if (dicVar != null) {
                dicVar.E(arrayList2, arrayList);
            }
            if ((this.G0 || size == 0) && (phcVar = this.J) != null) {
                phcVar.g1(0, 0);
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
            i = j6c.X5;
        } else {
            i = j6c.m8;
        }
        int themedColor = getThemedColor(i);
        if (this.actionBar.B()) {
            themedColor = getThemedColor(j6c.q8);
        }
        if (lq2.h(themedColor) > 0.699999988079071d) {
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
    public final ca5 k() {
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
                this.actionBar.E(this.t0.T(false));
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
        ep7 messagesController = getMessagesController();
        long j = this.a;
        messagesController.e3(0, j, true);
        long j2 = -j;
        this.h1 = getMessagesController().C4(j2);
        v18.f(this.currentAccount).b(this, v18.A5);
        v18.f(this.currentAccount).b(this, v18.s3);
        v18.f(this.currentAccount).b(this, v18.V);
        v18.f(this.currentAccount).b(this, v18.v5);
        v18.f(this.currentAccount).b(this, 2);
        v18.f(this.currentAccount).b(this, v18.r);
        v18.f(this.currentAccount).b(this, v18.x2);
        v18.f(this.currentAccount).b(this, v18.h0);
        v18.f(this.currentAccount).b(this, v18.w5);
        v18.f(this.currentAccount).b(this, v18.s);
        v18.f(this.currentAccount).b(this, v18.j0);
        h1(false, false);
        iia.r(this.currentAccount);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        if (dg2.T(M0)) {
            getMessagesController().k5(M0, this.classGuid, false, null);
        }
        Long valueOf = Long.valueOf(j);
        HashSet hashSet = v1;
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
        this.S0.e();
        v18.f(this.currentAccount).n(this, v18.A5);
        v18.f(this.currentAccount).n(this, v18.s3);
        v18.f(this.currentAccount).n(this, v18.V);
        v18.f(this.currentAccount).n(this, v18.v5);
        v18.f(this.currentAccount).n(this, 2);
        v18.f(this.currentAccount).n(this, v18.r);
        v18.f(this.currentAccount).n(this, v18.x2);
        v18.f(this.currentAccount).n(this, v18.h0);
        v18.f(this.currentAccount).n(this, v18.w5);
        v18.f(this.currentAccount).n(this, v18.s);
        v18.f(this.currentAccount).n(this, v18.j0);
        ep7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (dg2.T(M0)) {
            getMessagesController().k5(M0, this.classGuid, true, null);
        }
        super.onFragmentDestroy();
        if (this.h1) {
            this.h1 = false;
            getMessagesController().m4(-j);
        }
        bp3 bp3Var = this.Q0;
        if (bp3Var != null && bp3Var.K3 != null) {
            bp3Var.getActionBar().setSearchAvatarImageView(null);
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
        khc khcVar = getMessagesController().m4;
        LongSparseIntArray longSparseIntArray = khcVar.r;
        long j = this.a;
        longSparseIntArray.put(j, longSparseIntArray.get(j, 0) + 1);
        khcVar.y(j, true);
        this.K = false;
        cm.Y3(this.R);
        this.K = true;
        setBulletinDelegate(new iz(this, (byte) 24));
        if (this.inPreviewMode && !getMessagesController().v2(-j)) {
            finishFragment();
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        if (hwa.o() != 0 && this.X0) {
            X0(f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        int b;
        super.onThemeColorsChanged();
        y95 y95Var = this.o1;
        if (y95Var != null) {
            y95Var.a(getThemedColor(j6c.X5));
        }
        if (this.a1 != null && (b = b6c.b(getThemedColor(j6c.Oe))) != this.u1) {
            this.u1 = b;
            j6c.F1(this.a1.getBackground(), b, true);
        }
        for (int i = 0; i < 2; i++) {
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.K(getThemedColor(j6c.A8), true);
            this.actionBar.M(getThemedColor(j6c.y8), false, true);
            this.actionBar.M(getThemedColor(j6c.z8), true, true);
            this.actionBar.N(getThemedColor(j6c.C5), true);
        }
        l69 l69Var = this.T0;
        if (l69Var != null && (l69Var.getForeground() instanceof ColorDrawable)) {
            ((ColorDrawable) this.T0.getForeground()).setColor(lq2.o(getThemedColor(j6c.X5), 100));
        }
        b1();
        try {
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setActionModeColor(getThemedColor(j6c.X5));
            }
            fn3 fn3Var = this.x;
            if (fn3Var != null) {
                fn3Var.h();
            }
            if (this.actionBar != null && this.f1) {
                f1();
            }
            NumberTextView numberTextView = this.g0;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(j6c.s8));
            }
            t7 t7Var = this.t0;
            if (t7Var != null && t7Var.getSearchField() != null) {
                this.t0.getSearchField().setCursorColor(getThemedColor(j6c.He));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        tn3 tn3Var;
        l69 l69Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (l69Var = this.T0) != null) {
            if (l69Var.getParent() != null) {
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
                bp3 bp3Var = this.P0;
                if (bp3Var != null) {
                    bp3Var.removeSelfFromStack();
                }
            } else if (this.M) {
                removeSelfFromStack();
                bp3 bp3Var2 = this.Q0;
                if (bp3Var2 != null && (tn3Var = bp3Var2.K3) != null && tn3Var.c()) {
                    this.Q0.K3.a();
                }
            }
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        l69 l69Var = this.T0;
        if (l69Var != null && l69Var.getVisibility() == 0) {
            l69 l69Var2 = this.T0;
            if (z) {
                l69Var2.setAlpha(1.0f - f);
            } else {
                l69Var2.setAlpha(f);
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
    public final db2 r() {
        return this.f;
    }

    @Override
    public final void setPreviewOpenedProgress(float f) {
        db2 db2Var = this.f;
        if (db2Var != null) {
            db2Var.setAlpha(f);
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
        db2 db2Var = this.f;
        if (db2Var != null) {
            db2Var.setAlpha(f);
            this.f.setTranslationX((1.0f - f) * cm.M(40.0f));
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
    public final void s() {
    }

    @Override
    public final void l(int i, int i2, boolean z, int i3, boolean z2, int i4) {
    }
}
