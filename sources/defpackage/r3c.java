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
public class r3c extends e implements hq7, nz1, nl6 {
    public static final HashSet s1 = new HashSet();
    public boolean A0;
    public HashSet B0;
    public boolean C0;
    public boolean D0;
    public byte E;
    public m32 E0;
    public boolean F;
    public g3c F0;
    public t2c G;
    public FrameLayout G0;
    public boolean H;
    public a91 H0;
    public boolean I;
    public ed2 I0;
    public boolean J;
    public e3c J0;
    public TLRPC.ChatFull K;
    public boolean K0;
    public boolean L;
    public w99 L0;
    public wdc M;
    public gk3 M0;
    public boolean N;
    public gk3 N0;
    public c3c O;
    public boolean O0;
    public v2c P;
    public final pn P0;
    public q3c Q;
    public eu8 Q0;
    public a8 R;
    public long R0;
    public a8 S;
    public sz1 S0;
    public a8 T;
    public float T0;
    public a8 U;
    public boolean U0;
    public a8 V;
    public jk3 V0;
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
    public tmc b1;
    public int c;
    public boolean c0;
    public boolean c1;
    public y2c d;
    public NumberTextView d0;
    public n3c d1;
    public ecb e;
    public r7 e0;
    public boolean e1;
    public m82 f;
    public r7 f0;
    public int f1;
    public r7 g0;
    public int g1;
    public br4 h;
    public r7 h0;
    public int h1;
    public r7 i0;
    public final gr3 i1;
    public r7 j0;
    public final j15 j1;
    public a8 k0;
    public final j15 k1;
    public a8 l0;
    public final g15 l1;
    public a8 m0;
    public final ll0 m1;
    public s1c n;
    public r7 n0;
    public klc n1;
    public RadialProgressView o0;
    public final ArrayList o1;
    public xu8 p0;
    public final RectF p1;
    public r7 q0;
    public final RectF q1;
    public final h3c r;
    public r7 r0;
    public int r1;
    public final p2c s;
    public m3c s0;
    public boolean t0;
    public final boolean u0;
    public final boolean v0;
    public s3c w;
    public final boolean w0;
    public ji3 x;
    public final boolean x0;
    public int y;
    public final boolean y0;
    public String z0;

    public r3c(Bundle bundle) {
        super(bundle);
        this.b = new ArrayList();
        this.r = new h3c(this);
        this.y = 0;
        this.F = true;
        this.H = true;
        this.W = true;
        this.X = 0.0f;
        this.b0 = new HashSet();
        this.C0 = false;
        this.P0 = new pn(new int[]{lq7.t5});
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
        this.W0 = !uv6.w("topics_end_reached_", j, getUserConfig().j(), false);
        g15 g15Var = new g15();
        this.l1 = g15Var;
        g15Var.a(getThemedColor(xrb.d6));
        if (Build.VERSION.SDK_INT >= 31) {
            this.i1 = new gr3(false);
            this.j1 = new j15(null);
            j15 j15Var = new j15(null);
            this.k1 = j15Var;
            ll0 ll0Var = new ll0(j15Var, j15Var, j15Var);
            this.m1 = ll0Var;
            ll0Var.k = true;
            return;
        }
        this.i1 = null;
        this.j1 = null;
        this.k1 = null;
        this.m1 = new ll0(g15Var, g15Var, g15Var);
    }

    public static e E0(ef7 ef7Var, uh7 uh7Var, Bundle bundle) {
        long j = bundle.getLong("chat_id");
        if (j != 0) {
            TLRPC.Dialog S0 = ef7Var.S0(-j);
            if (S0 != null && S0.view_forum_as_messages) {
                return new cv1(bundle);
            }
            TLRPC.ChatFull N0 = ef7Var.N0(j);
            if (N0 == null) {
                N0 = uh7Var.F0(j, true, new CountDownLatch(1), false, false, 0);
            }
            if (N0 != null && N0.view_forum_as_messages) {
                return new cv1(bundle);
            }
        }
        return new r3c(bundle);
    }

    public static e F0(LaunchActivity launchActivity, Bundle bundle) {
        return E0(ef7.s1(launchActivity.P), uh7.a0(launchActivity.P), bundle);
    }

    public static void L0(defpackage.cv1 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r3c.L0(cv1):void");
    }

    public static int p0(r3c r3cVar) {
        return r3cVar.currentAccount;
    }

    public final void A0() {
        boolean z;
        p2c p2cVar = this.s;
        ik6 ik6Var = p2cVar.a;
        LongSparseIntArray longSparseIntArray = p2cVar.c;
        long j = this.a;
        if (longSparseIntArray.get(j, 0) == 1 && (ik6Var.f(j) == null || ((ArrayList) ik6Var.f(j)).isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        this.K0 = z;
        if (this.E0 != null) {
            ArrayList arrayList = this.b;
            if (arrayList.size() == 0 || (arrayList.size() == 1 && ((i3c) arrayList.get(0)).c != null && ((i3c) arrayList.get(0)).c.id == 1)) {
                this.E0.e(this.K0, this.fragmentBeginToShow);
            }
        }
        c3c c3cVar = this.O;
        if (c3cVar != null) {
            c3cVar.N0(c3cVar.z1());
        }
        T0(true);
    }

    public final void B0() {
        int i;
        float f;
        float f2;
        gk3 gk3Var = this.N0;
        float f3 = 0.0f;
        if (gk3Var != null) {
            int M = hl.M(14.0f);
            jk3 jk3Var = gk3Var.L1;
            if (jk3Var != null) {
                f = jk3Var.c(M);
            } else {
                f = 0.0f;
            }
            float f4 = f + 0.0f;
            jk3 jk3Var2 = this.V0;
            if (jk3Var2 != null) {
                float M2 = hl.M(7.0f);
                jk3 jk3Var3 = this.N0.L1;
                if (jk3Var3 != null) {
                    f2 = jk3Var3.getMetadata().c.a;
                } else {
                    f2 = 0.0f;
                }
                jk3Var2.setTranslationY(f4 - (f2 * M2));
                jk3 jk3Var4 = this.V0;
                int M3 = hl.M(14.0f);
                int M4 = hl.M(7.0f);
                jk3 jk3Var5 = this.N0.L1;
                if (jk3Var5 != null) {
                    f3 = jk3Var5.getMetadata().c.a;
                }
                f3 = jk3Var4.c(hl.V1(f3, M3, M4)) + f4;
            } else {
                f3 = f4;
            }
        } else {
            jk3 jk3Var6 = this.V0;
            if (jk3Var6 != null) {
                f3 = 0.0f + jk3Var6.c(hl.M(14.0f));
            }
        }
        int i2 = this.h1 + this.f1;
        if (this.W) {
            i = hl.M(51.0f);
        } else {
            i = 0;
        }
        this.O.setPadding(0, (int) f3, 0, i2 + i);
    }

    @Override
    public final rqa C() {
        return this.d;
    }

    public final void C0() {
        this.b0.clear();
        this.actionBar.x();
        hl.W3(this.O);
        U0();
    }

    public final void D0(HashSet hashSet, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String J0 = xd6.J0(hashSet.size(), "DeleteTopics");
        id idVar = alertDialog$Builder.a;
        idVar.S = J0;
        ArrayList arrayList = new ArrayList(hashSet);
        if (hashSet.size() == 1) {
            idVar.U = xd6.a0(null, null, 2131751455, this.s.f(this.a, ((Integer) arrayList.get(0)).intValue()).title);
        } else {
            idVar.U = xd6.M0(2131751454, null);
        }
        alertDialog$Builder.j(xd6.M0(2131751555, null), new ot(this, hashSet, arrayList, runnable, (byte) 26));
        alertDialog$Builder.g(xd6.M0(2131752562, null), new llb((byte) 14));
        idVar.show();
        TextView textView = (TextView) idVar.c(-1);
        if (textView != null) {
            vsb.X(textView, xrb.q7, getResourceProvider());
        }
    }

    public final void G0(boolean z, boolean z2) {
        boolean z3 = true;
        this.h.e(!z, (this.fragmentBeginToShow && z2) ? false : false);
    }

    public final void H0(View view) {
        long j;
        if (getParentLayout() != null && !((ActionBarLayout) getParentLayout()).w() && (view instanceof n3c)) {
            TLRPC.TL_forumTopic tL_forumTopic = ((n3c) view).O;
            ef7 messagesController = getMessagesController();
            long j2 = this.a;
            long j3 = -j2;
            boolean B2 = messagesController.B2(j3);
            if (tL_forumTopic == null) {
                j = 0;
            } else if (B2) {
                j = ig3.n(tL_forumTopic.from_id);
            } else {
                j = tL_forumTopic.id;
            }
            if (this.u0) {
                s3c s3cVar = this.w;
                if (s3cVar != null) {
                    u3c u3cVar = s3cVar.a;
                    Bundle bundle = new Bundle();
                    x3c x3cVar = u3cVar.a;
                    bundle.putLong("dialog_id", x3cVar.c);
                    bundle.putLong("topic_id", tL_forumTopic.id);
                    bundle.putBoolean("exception", true);
                    oy8 oy8Var = new oy8(bundle, null);
                    oy8Var.s = new r0a(u3cVar, tL_forumTopic, (byte) 15);
                    x3cVar.presentFragment(oy8Var);
                }
                gk3 gk3Var = this.M0;
                if (gk3Var != null) {
                    gk3Var.j3(j3, j, true, this);
                }
            } else if (this.b0.size() > 0) {
                Q0(view);
            } else {
                if (this.inPreviewMode && hl.P1()) {
                    for (e eVar : getParentLayout().getFragmentStack()) {
                        if (eVar instanceof gk3) {
                            gk3 gk3Var2 = (gk3) eVar;
                            if (gk3Var2.I3()) {
                                th7 th7Var = gk3Var2.r2;
                                if (th7Var.a == j3 && th7Var.b == j) {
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
                up4.n(this, j2, tL_forumTopic, 0);
            }
        }
    }

    public final boolean I0(View view, float f) {
        if (this.u0 || getParentLayout() == null || ((ActionBarLayout) getParentLayout()).w()) {
            return false;
        }
        if (!this.actionBar.y() && !hl.P1() && (view instanceof n3c)) {
            n3c n3cVar = (n3c) view;
            if (n3cVar.b0(f)) {
                P0(n3cVar);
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
        SharedPreferences.Editor edit = ef7.s1(this.currentAccount).X3.edit();
        edit.putLong("dialog_join_requested_time_" + (-this.a), System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean V = gd2.V(e());
        int i = ny5.t1;
        ny5.F0(parentActivity, this, e31.b0(this), V);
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
            wdc wdcVar = this.M;
            if (i == 0) {
                i2 = xrb.sf;
            } else {
                i2 = xrb.q7;
            }
            wdcVar.setTextColorKey(i2);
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
        if (qia.o() == 0) {
            return;
        }
        y2c y2cVar = this.d;
        if (y2cVar != null) {
            if (z) {
                y2cVar.setLayerType(2, null);
                y2cVar.setClipChildren(false);
                y2cVar.setClipToPadding(false);
            } else {
                y2cVar.setLayerType(0, null);
                y2cVar.setClipChildren(true);
                y2cVar.setClipToPadding(true);
            }
        }
        this.d.requestLayout();
        this.actionBar.requestLayout();
    }

    public final void O0(float f) {
        if (qia.o() != 0) {
            this.T0 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            c3c c3cVar = this.O;
            if (c3cVar != null) {
                float B = uv6.B(1.0f, this.T0, 0.05f, 1.0f);
                c3cVar.setPivotX(0.0f);
                c3cVar.setPivotY(0.0f);
                c3cVar.setScaleX(B);
                c3cVar.setScaleY(B);
                this.actionBar.setPivotX(0.0f);
                this.actionBar.setPivotY(0.0f);
                this.actionBar.setScaleX(B);
                this.actionBar.setScaleY(B);
            }
        }
    }

    public final void P0(ag3 ag3Var) {
        boolean z;
        long j;
        try {
            ag3Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        ?? r3 = {new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232583, 1, getResourceProvider(), getParentActivity())};
        final TLRPC.TL_forumTopic tL_forumTopic = ag3Var.O;
        xc2 xc2Var = new xc2(getParentActivity(), this.currentAccount, r3[0].getSwipeBack(), false, new x2c(this, tL_forumTopic), getResourceProvider());
        int b = r3[0].b(xc2Var.f);
        xc2Var.o = true;
        long j2 = this.a;
        long j3 = -j2;
        xc2Var.e(j3, tL_forumTopic.id, null);
        if (gd2.y(15, e())) {
            a8 a8Var = new a8(getParentActivity(), true, false);
            if (tL_forumTopic.pinned) {
                a8Var.j(xd6.M0(2131751409, null), 2131232421, null);
            } else {
                a8Var.j(xd6.M0(2131751410, null), 2131232301, null);
            }
            a8Var.setMinimumWidth(160);
            z = false;
            a8Var.setOnClickListener(new View.OnClickListener(this) {
                public final r3c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    r3c r3cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            r3c r3cVar2 = this.b;
                            r3cVar2.D0 = true;
                            r3cVar2.O0 = true;
                            r3cVar2.s.t(r3cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, r3cVar2);
                            r3cVar2.finishPreviewFragment();
                            return;
                        case 1:
                            r3cVar.O0 = true;
                            r3cVar.s.z(tL_forumTopic2.id, r3cVar.a, !tL_forumTopic2.closed);
                            r3cVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            r3cVar.D0(hashSet, new sp4(r3cVar, (byte) 5));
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
            a8Var2.j(xd6.M0(2131743496, null), 2131232264, null);
        } else {
            a8Var2.j(xd6.M0(2131748060, null), 2131232420, null);
        }
        a8Var2.setMinimumWidth(160);
        a8Var2.setOnClickListener(new jf(this, tL_forumTopic, (Serializable) r3, b, (byte) 7));
        boolean z2 = false;
        r3[0].addView(a8Var2);
        if (gd2.i(this.currentAccount, e(), tL_forumTopic)) {
            a8 a8Var3 = new a8(getParentActivity(), false, false);
            if (tL_forumTopic.closed) {
                a8Var3.j(xd6.M0(2131745803, null), 2131232414, null);
            } else {
                a8Var3.j(xd6.M0(2131751996, null), 2131232412, null);
            }
            a8Var3.setMinimumWidth(160);
            a8Var3.setOnClickListener(new View.OnClickListener(this) {
                public final r3c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    r3c r3cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            r3c r3cVar2 = this.b;
                            r3cVar2.D0 = true;
                            r3cVar2.O0 = true;
                            r3cVar2.s.t(r3cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, r3cVar2);
                            r3cVar2.finishPreviewFragment();
                            return;
                        case 1:
                            r3cVar.O0 = true;
                            r3cVar.s.z(tL_forumTopic2.id, r3cVar.a, !tL_forumTopic2.closed);
                            r3cVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            r3cVar.D0(hashSet, new sp4(r3cVar, (byte) 5));
                            return;
                    }
                }
            });
            z2 = false;
            r3[0].addView(a8Var3);
        }
        if (gd2.e(this.currentAccount, e(), tL_forumTopic)) {
            a8 a8Var4 = new a8(getParentActivity(), z2, true);
            a8Var4.j(xd6.J0(1, "DeleteTopics"), 2131232116, null);
            a8Var4.c(xrb.q7, xrb.p7);
            a8Var4.setMinimumWidth(160);
            a8Var4.setOnClickListener(new View.OnClickListener(this) {
                public final r3c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    r3c r3cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            r3c r3cVar2 = this.b;
                            r3cVar2.D0 = true;
                            r3cVar2.O0 = true;
                            r3cVar2.s.t(r3cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, r3cVar2);
                            r3cVar2.finishPreviewFragment();
                            return;
                        case 1:
                            r3cVar.O0 = true;
                            r3cVar.s.z(tL_forumTopic2.id, r3cVar.a, !tL_forumTopic2.closed);
                            r3cVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            r3cVar.D0(hashSet, new sp4(r3cVar, (byte) 5));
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
            this.parentLayout.getOverlayContainerView().addView(this.Q0, rwe.c(-1.0f, -1));
        }
        cv1 cv1Var = new cv1(uv6.k(j2, "chat_id"));
        TLRPC.TL_forumTopic tL_forumTopic2 = ag3Var.O;
        if (B2) {
            j = ig3.n(tL_forumTopic2.from_id);
        } else {
            j = tL_forumTopic2.id;
        }
        up4.a(cv1Var, th7.a(j3, j));
        presentFragmentAsPreviewWithMenu(cv1Var, r3[0]);
    }

    public final void Q0(android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r3c.Q0(android.view.View):void");
    }

    public final void R0(boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r3c.R0(boolean):void");
    }

    public final void S0() {
        RadialProgressView radialProgressView = this.o0;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgressColor(getThemedColor(xrb.sf));
        this.h.updateColors();
        xu8 xu8Var = this.p0;
        int i = xrb.d6;
        xu8Var.setBackgroundColor(getThemedColor(i));
        this.actionBar.setActionModeColor(getThemedColor(i));
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(getThemedColor(xrb.s8));
        }
        this.s0.setBackgroundColor(getThemedColor(i));
    }

    public final void T0(boolean z) {
        boolean z2;
        if (this.R == null) {
            return;
        }
        ef7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        int i = 0;
        if (!gd2.r0(getMessagesController().M0(Long.valueOf(j))) && gd2.w(15, M0) && !this.t0 && !this.u0 && !this.K0) {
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
        if (gd2.y(15, e()) && !this.b0.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (this.c0 != z) {
            this.c0 = z;
            h3c h3cVar = this.r;
            h3cVar.l(0, h3cVar.b());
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
        tmc tmcVar = this.b1;
        if (tmcVar != null) {
            tmcVar.setTranslationY((-hl.M(16.0f)) * f2);
            this.b1.setAlpha(f);
        }
        this.s0.setTranslationY((-hl.M(16.0f)) * f2);
        this.s0.setAlpha(f);
        if (isInPreviewMode()) {
            this.e.invalidate();
        }
        this.d.invalidate();
        this.O.setAlpha(f2);
        if (this.a1) {
            float A = se4.A(1.0f, this.X, 0.02f, 0.98f);
            this.O.setScaleX(A);
            this.O.setScaleY(A);
        }
    }

    public final void W0() {
        int themedColor = getThemedColor(xrb.v8);
        a aVar = this.actionBar;
        int i = xrb.y8;
        aVar.H(fn2.f(this.X, themedColor, getThemedColor(i)), false);
        this.actionBar.H(fn2.f(this.X, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.G(fn2.f(this.X, getThemedColor(xrb.t8), getThemedColor(xrb.z8)), false);
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(fn2.f(this.X, getThemedColor(xrb.s8), getThemedColor(xrb.d6)));
        }
    }

    public final void X0() {
        m32 m32Var = this.E0;
        if (m32Var != null && m32Var.e != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
            gn2 gn2Var = new gn2(2131231250, 0);
            gn2Var.c(hl.M(16.0f));
            spannableStringBuilder.setSpan(gn2Var, 0, 1, 0);
            if (gd2.y(15, e())) {
                this.E0.e.setText(hl.H2(hl.T2(xd6.M0(2131747859, null)), spannableStringBuilder, "%s"));
                return;
            }
            String M0 = xd6.M0(2131750427, null);
            TLRPC.TL_forumTopic f = getMessagesController().h4.f(this.a, 1L);
            if (f != null) {
                M0 = f.title;
            }
            this.E0.e.setText(hl.T2(xd6.a0("NoTopicsDescriptionUser", null, 2131747858, M0)));
        }
    }

    public final void Y0(boolean z, boolean z2) {
        t2c t2cVar;
        e3c e3cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (!z && this.O0) {
            z = true;
        }
        this.O0 = false;
        p2c p2cVar = this.s;
        long j = this.a;
        ArrayList l = p2cVar.l(j);
        if (l != null) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            e3c e3cVar2 = null;
            if (jfc.w(ef7.s1(this.currentAccount).X1(Long.valueOf(-j))) && this.v0) {
                arrayList.add(new i3c(3, null));
            }
            for (int i = 0; i < l.size(); i++) {
                HashSet hashSet = this.B0;
                if (hashSet == null || !hashSet.contains(Integer.valueOf(((TLRPC.TL_forumTopic) l.get(i)).id))) {
                    arrayList.add(new i3c(0, (TLRPC.TL_forumTopic) l.get(i)));
                }
            }
            if (!arrayList.isEmpty() && !p2cVar.e(j) && this.W0) {
                arrayList.add(new i3c(1, null));
            }
            int size2 = arrayList.size();
            if (this.fragmentBeginToShow && z2 && size2 > size) {
                this.L0.b(size + 4);
                z = false;
            }
            this.y = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                i3c i3cVar = (i3c) arrayList.get(i2);
                if (i3cVar != null && (tL_forumTopic = i3cVar.c) != null && tL_forumTopic.hidden) {
                    this.y++;
                }
            }
            c3c c3cVar = this.O;
            if (c3cVar != null) {
                cb9 itemAnimator = c3cVar.getItemAnimator();
                if (z) {
                    e3cVar = this.J0;
                } else {
                    e3cVar = null;
                }
                if (itemAnimator != e3cVar) {
                    c3c c3cVar2 = this.O;
                    if (z) {
                        e3cVar2 = this.J0;
                    }
                    c3cVar2.setItemAnimator(e3cVar2);
                }
            }
            h3c h3cVar = this.r;
            if (h3cVar != null) {
                h3cVar.E(arrayList2, arrayList);
            }
            if ((this.D0 || size == 0) && (t2cVar = this.G) != null) {
                t2cVar.g1(0, 0);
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
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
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
        zm5 zm5Var;
        zm5 zm5Var2;
        gk3 gk3Var = this.N0;
        if (gk3Var != null && gk3Var.X) {
            i = hl.M(72.0f);
        } else {
            i = 0;
        }
        this.f1 = i;
        gk3 gk3Var2 = this.N0;
        if (gk3Var2 != null && gk3Var2.X) {
            i2 = hl.M(64.0f);
        } else {
            i2 = 0;
        }
        this.g1 = i2;
        y2c y2cVar = new y2c(this, context);
        this.d = y2cVar;
        this.fragmentView = y2cVar;
        vsb.h(xrb.d6, getResourceProvider(), y2cVar);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setClipContent(true);
        a aVar = this.actionBar;
        if ((!hl.P1() || ((zm5Var2 = this.parentLayout) != null && ((ActionBarLayout) zm5Var2).b)) && !this.inPreviewMode) {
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
        this.actionBar.setActionBarMenuOnItemClick(new b3c(this, context));
        this.actionBar.setOnClickListener(new View.OnClickListener(this) {
            public final r3c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                r7 r7Var;
                byte b2 = r2;
                r3c r3cVar = this.b;
                switch (b2) {
                    case 0:
                        if (!r3cVar.t0) {
                            r3cVar.K0(false);
                            return;
                        }
                        return;
                    case 1:
                        r3cVar.getMessagesController().f2(-r3cVar.a, null, r3cVar.e());
                        r3cVar.R0(false);
                        return;
                    case 2:
                        r3cVar.finishPreviewFragment();
                        return;
                    case 3:
                        gk3 gk3Var3 = r3cVar.N0;
                        if (gk3Var3 != null && (r7Var = gk3Var3.k0) != null) {
                            r7Var.performClick();
                            return;
                        }
                        return;
                    default:
                        r3cVar.presentFragment(u1c.e0(r3cVar.a, 0L));
                        return;
                }
            }
        });
        r6 t = this.actionBar.t();
        if (this.N0 != null) {
            r7 a = t.a(0, 2131232505);
            this.q0 = a;
            a.setOnClickListener(new View.OnClickListener(this) {
                public final r3c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    r7 r7Var;
                    byte b2 = r2;
                    r3c r3cVar = this.b;
                    switch (b2) {
                        case 0:
                            if (!r3cVar.t0) {
                                r3cVar.K0(false);
                                return;
                            }
                            return;
                        case 1:
                            r3cVar.getMessagesController().f2(-r3cVar.a, null, r3cVar.e());
                            r3cVar.R0(false);
                            return;
                        case 2:
                            r3cVar.finishPreviewFragment();
                            return;
                        case 3:
                            gk3 gk3Var3 = r3cVar.N0;
                            if (gk3Var3 != null && (r7Var = gk3Var3.k0) != null) {
                                r7Var.performClick();
                                return;
                            }
                            return;
                        default:
                            r3cVar.presentFragment(u1c.e0(r3cVar.a, 0L));
                            return;
                    }
                }
            });
        } else {
            r7 a2 = t.a(0, 2131232505);
            this.q0 = a2;
            a2.N();
            a2.K(new q10(this, (byte) 24));
            this.q0.setSearchPaddingStart(56);
            this.q0.setSearchFieldHint(xd6.M0(2131745556, null));
            EditTextBoldCursor searchField = this.q0.getSearchField();
            vsb.X(searchField, xrb.G6, getResourceProvider());
            vsb.D(searchField, xrb.Jj, getResourceProvider());
            vsb.v(searchField, xrb.Ne, getResourceProvider());
        }
        r7 b2 = t.b(0, 2131231250, null);
        this.r0 = b2;
        b2.setContentDescription(xd6.M0(2131754834, null));
        this.r0.e(1, 2131232121, xd6.M0(2131743651, null));
        this.S = this.r0.e(2, 2131232053, xd6.M0(2131754394, null));
        r7 r7Var = this.r0;
        this.U = r7Var.d(14, 0, new p59(2131623944, hl.M(24.0f), hl.M(24.0f)), xd6.M0(2131753570, null), true, false, r7Var.n0);
        this.R = this.r0.e(3, 2131232413, xd6.M0(2131751659, null));
        this.V = this.r0.e(15, 2131232341, xd6.M0(2131745949, null));
        this.T = this.r0.d(11, 2131232203, null, xd6.M0(2131748736, null), true, false, null);
        m82 m82Var = new m82(context, this, false, this.resourceProvider);
        this.f = m82Var;
        m82Var.getAvatarImageView().setRoundRadius(hl.M(16.0f));
        m82 m82Var2 = this.f;
        if ((!hl.P1() || ((zm5Var = this.parentLayout) != null && ((ActionBarLayout) zm5Var).b)) && !this.inPreviewMode) {
            z2 = true;
        } else {
            z2 = false;
        }
        m82Var2.setOccupyStatusBar(z2);
        m82 m82Var3 = this.f;
        long j = -this.a;
        if (j < 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        m82Var3.b = z3;
        m82Var3.setClipChildren(false);
        this.actionBar.addView(this.f, 0, rwe.d(-2, -1.0f, 51, 56.0f, 0.0f, 86.0f, 0.0f));
        if (!this.u0) {
            this.f.getAvatarImageView().setOnClickListener(new g6(this, (byte) 17));
        }
        this.O = new c3c(this, context);
        xmc xmcVar = new xmc(this.d);
        ViewGroup viewGroup = this.d;
        ll0 ll0Var = this.m1;
        ll0Var.h = xmcVar;
        ll0Var.i = viewGroup;
        c3c c3cVar = this.O;
        gk3 gk3Var3 = this.N0;
        if (gk3Var3 != null) {
            viewGroup = (ViewGroup) gk3Var3.getFragmentView();
        }
        c3c c3cVar2 = this.O;
        Objects.requireNonNull(c3cVar2);
        this.n1 = new klc(c3cVar, viewGroup, new je5(c3cVar2, (byte) 2));
        this.O.G0(new sp4(this, (byte) 6));
        SpannableString spannableString = new SpannableString("#");
        tp4 d = up4.d(getParentActivity(), 0.85f, -1, false);
        d.setBounds(0, hl.M(2.0f), hl.M(16.0f), hl.M(18.0f));
        spannableString.setSpan(new ImageSpan(d, 2), 0, 1, 33);
        ji3 ji3Var = new ji3(this, hl.H2(xd6.M0(2131754714, null), spannableString, "#"), hl.H2(xd6.M0(2131754716, null), spannableString, "#"));
        this.x = ji3Var;
        ji3Var.b();
        if (this.F) {
            b = 2;
        } else {
            b = 0;
        }
        this.E = b;
        ji3 ji3Var2 = this.x;
        if (b != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        ji3Var2.X = z4;
        e3c e3cVar = new e3c(this);
        this.O.setHideIfEmpty(false);
        e3cVar.m = false;
        e3cVar.C = false;
        c3c c3cVar3 = this.O;
        this.J0 = e3cVar;
        c3cVar3.setItemAnimator(e3cVar);
        this.O.setOnScrollListener(new f3c(this, (byte) 0));
        c3c c3cVar4 = this.O;
        c3cVar4.X1 = true;
        c3cVar4.Y1 = false;
        w99 w99Var = new w99(c3cVar4, true);
        this.L0 = w99Var;
        this.O.setItemsEnterAnimator(w99Var);
        this.O.setOnItemClickListener(new h79(this, (byte) 24));
        this.O.setOnItemLongClickListener(new r2c(this));
        this.O.setOnScrollListener(new f3c(this, (byte) 1));
        c3c c3cVar5 = this.O;
        t2c t2cVar = new t2c(this);
        this.G = t2cVar;
        c3cVar5.setLayoutManager(t2cVar);
        this.O.setAdapter(this.r);
        this.O.setClipToPadding(false);
        this.O.j(new u2c(this));
        q3c q3cVar = new q3c(this);
        this.Q = q3cVar;
        v2c v2cVar = new v2c(this, q3cVar);
        this.P = v2cVar;
        v2cVar.h(this.O);
        this.d.addView(this.O, rwe.c(-1.0f, -1));
        ((ViewGroup.MarginLayoutParams) this.O.getLayoutParams()).topMargin = -hl.M(100.0f);
        br4 br4Var = new br4(this.resourceProvider, getParentActivity(), false);
        this.h = br4Var;
        this.d.addView(br4Var, br4.b());
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final r3c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                r7 r7Var2;
                byte b22 = r2;
                r3c r3cVar = this.b;
                switch (b22) {
                    case 0:
                        if (!r3cVar.t0) {
                            r3cVar.K0(false);
                            return;
                        }
                        return;
                    case 1:
                        r3cVar.getMessagesController().f2(-r3cVar.a, null, r3cVar.e());
                        r3cVar.R0(false);
                        return;
                    case 2:
                        r3cVar.finishPreviewFragment();
                        return;
                    case 3:
                        gk3 gk3Var32 = r3cVar.N0;
                        if (gk3Var32 != null && (r7Var2 = gk3Var32.k0) != null) {
                            r7Var2.performClick();
                            return;
                        }
                        return;
                    default:
                        r3cVar.presentFragment(u1c.e0(r3cVar.a, 0L));
                        return;
                }
            }
        });
        this.h.c.setImageResource(2131231272);
        this.h.c.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.h.c.setPadding(hl.M(12.0f), hl.M(12.0f), hl.M(12.0f), hl.M(12.0f));
        this.h.setContentDescription(xd6.M0(2131751659, null));
        ul4 ul4Var = new ul4(context, null);
        ul4Var.setViewType(24);
        ul4Var.setVisibility(8);
        ul4Var.x = true;
        s1c s1cVar = new s1c(context, (byte) 1);
        TextView textView = new TextView(context);
        s1cVar.d = textView;
        if (xd6.a0) {
            spannableStringBuilder = new SpannableStringBuilder("  ");
            spannableStringBuilder.setSpan(new gn2(2131230877, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) xd6.M0(2131743904, null));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(xd6.M0(2131743904, null));
            spannableStringBuilder.append((CharSequence) "  ");
            spannableStringBuilder.setSpan(new gn2(2131230875, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        }
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setLayerType(2, null);
        vsb.X(textView, xrb.y6, getResourceProvider());
        boolean z5 = xd6.a0;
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
        s1cVar.addView(textView, rwe.d(-2, -2.0f, 81, f, 0.0f, f2, 32.0f));
        this.n = s1cVar;
        textView.setAlpha(0.0f);
        m32 m32Var = new m32(this, context, ul4Var);
        this.E0 = m32Var;
        try {
            m32Var.b.getImageReceiver().M(2);
        } catch (Exception unused) {
        }
        this.E0.e(this.K0, this.fragmentBeginToShow);
        this.E0.d.setText(xd6.M0(2131747861, null));
        X0();
        this.n.addView(ul4Var);
        this.n.addView(this.E0);
        this.d.addView(this.n);
        this.O.setEmptyView(this.n);
        this.p0 = new xu8(context, (byte) 18);
        wdc wdcVar = new wdc(context);
        this.M = wdcVar;
        this.p0.addView(wdcVar);
        this.d.addView(this.p0, rwe.e(-1, 51, 80));
        this.M.setOnClickListener(new w2c(this));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.o0 = radialProgressView;
        radialProgressView.setSize(hl.M(22.0f));
        this.o0.setVisibility(4);
        this.p0.addView(this.o0, rwe.e(30, 30, 17));
        ImageView imageView = new ImageView(context);
        this.X0 = imageView;
        imageView.setImageResource(2131231990);
        this.X0.setContentDescription(xd6.M0(2131751998, null));
        ImageView imageView2 = this.X0;
        int i3 = xrb.Ue;
        imageView2.setBackground(prb.c(null, prb.b(getThemedColor(i3))));
        vsb.s(this.X0, i3, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        this.X0.setScaleType(ImageView.ScaleType.CENTER);
        this.p0.addView(this.X0, rwe.d(36, 36.0f, 53, 0.0f, 6.0f, 2.0f, 0.0f));
        this.X0.setOnClickListener(new View.OnClickListener(this) {
            public final r3c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                r7 r7Var2;
                byte b22 = r2;
                r3c r3cVar = this.b;
                switch (b22) {
                    case 0:
                        if (!r3cVar.t0) {
                            r3cVar.K0(false);
                            return;
                        }
                        return;
                    case 1:
                        r3cVar.getMessagesController().f2(-r3cVar.a, null, r3cVar.e());
                        r3cVar.R0(false);
                        return;
                    case 2:
                        r3cVar.finishPreviewFragment();
                        return;
                    case 3:
                        gk3 gk3Var32 = r3cVar.N0;
                        if (gk3Var32 != null && (r7Var2 = gk3Var32.k0) != null) {
                            r7Var2.performClick();
                            return;
                        }
                        return;
                    default:
                        r3cVar.presentFragment(u1c.e0(r3cVar.a, 0L));
                        return;
                }
            }
        });
        this.X0.setVisibility(8);
        R0(false);
        ecb ecbVar = new ecb((byte) 4, context, this);
        this.e = ecbVar;
        if (this.N0 == null) {
            this.d.addView(ecbVar, rwe.e(-1, -1, 119));
        }
        m3c m3cVar = new m3c(this, context);
        this.s0 = m3cVar;
        m3cVar.setVisibility(8);
        this.e.addView(this.s0, rwe.d(-1, -1.0f, 119, 0.0f, 44.0f, 0.0f, 0.0f));
        m3c m3cVar2 = this.s0;
        int i4 = xrb.d6;
        vsb.h(i4, getResourceProvider(), m3cVar2);
        this.actionBar.setDrawBlurBackground(this.d);
        getMessagesStorage().F0(this.a, true, null, true, false, 0);
        jk3 jk3Var = new jk3(context);
        this.V0 = jk3Var;
        jk3Var.setPadding(hl.M(11.0f), hl.M(21.0f), hl.M(11.0f), hl.M(21.0f));
        jl0 c = ll0Var.c(this.V0, cyd.n(this.resourceProvider), false);
        tn8.r(c, hl.M(24.0f), 7.0f);
        this.V0.setBlurredBackground(c);
        this.V0.setOnAnimatedHeightChangedListener(new sp4(this, (byte) 1));
        this.d.addView(this.V0, rwe.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
        TLRPC.Chat e = e();
        if (e != null) {
            sz1 sz1Var = new sz1(this, e);
            this.S0 = sz1Var;
            this.V0.addView(sz1Var.b(), rwe.o(-1, 40));
            this.V0.i(3, this.S0.b());
            this.V0.h(this.S0.b());
            sz1 sz1Var2 = this.S0;
            sz1Var2.m = new r2c(this);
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
        FrameLayout.LayoutParams c2 = rwe.c(-2.0f, -1);
        if (this.inPreviewMode) {
            c2.topMargin = hl.m;
        }
        if (!isInPreviewMode()) {
            this.d.addView(this.actionBar, c2);
        }
        y0();
        eu8 eu8Var = new eu8((byte) 15, context, this);
        this.Q0 = eu8Var;
        eu8Var.setForeground(new ColorDrawable(fn2.o(getThemedColor(i4), 100)));
        this.Q0.setFocusable(false);
        this.Q0.setImportantForAccessibility(2);
        this.Q0.setOnClickListener(new View.OnClickListener(this) {
            public final r3c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                r7 r7Var2;
                byte b22 = r2;
                r3c r3cVar = this.b;
                switch (b22) {
                    case 0:
                        if (!r3cVar.t0) {
                            r3cVar.K0(false);
                            return;
                        }
                        return;
                    case 1:
                        r3cVar.getMessagesController().f2(-r3cVar.a, null, r3cVar.e());
                        r3cVar.R0(false);
                        return;
                    case 2:
                        r3cVar.finishPreviewFragment();
                        return;
                    case 3:
                        gk3 gk3Var32 = r3cVar.N0;
                        if (gk3Var32 != null && (r7Var2 = gk3Var32.k0) != null) {
                            r7Var2.performClick();
                            return;
                        }
                        return;
                    default:
                        r3cVar.presentFragment(u1c.e0(r3cVar.a, 0L));
                        return;
                }
            }
        });
        this.Q0.setFitsSystemWindows(true);
        this.W = true;
        if (this.inPreviewMode && hl.P1()) {
            Iterator it = getParentLayout().getFragmentStack().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e eVar = (e) it.next();
                if (eVar instanceof gk3) {
                    gk3 gk3Var4 = (gk3) eVar;
                    if (gk3Var4.I3()) {
                        th7 th7Var = gk3Var4.r2;
                        if (th7Var.a == j) {
                            this.R0 = th7Var.b;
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
        if (gd2.R(e())) {
            getMessagesController().G0().a(j, new hl9(this, (byte) 22));
        }
        View view = this.fragmentView;
        r2c r2cVar = new r2c(this);
        WeakHashMap weakHashMap = hlc.a;
        zkc.i(view, r2cVar);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        int i3 = lq7.T;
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
        } else if (i == lq7.y5) {
            R0(false);
        } else if (i == lq7.q3) {
            if (j == (-((Long) objArr[2]).longValue())) {
                this.Y = (TL_stories.TL_premium_boostsStatus) objArr[0];
            }
        } else if (i == lq7.t5) {
            if (j == ((Long) objArr[0]).longValue()) {
                Y0(false, true);
                if (objArr.length > 1 && ((Boolean) objArr[1]).booleanValue()) {
                    y0();
                }
                A0();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = ef7.s5;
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
        } else if (i == lq7.r) {
            Y0(false, false);
        } else if (i == lq7.v2) {
            Long l = (Long) objArr[0];
            if (j == l.longValue()) {
                this.I0 = getMessagesController().g1(l.longValue(), false, null);
                a91 a91Var = this.H0;
                if (a91Var != null) {
                    a91Var.a(!this.fragmentBeginToShow);
                }
                z0(false);
            }
        } else if (i == lq7.f0) {
            Y0(false, false);
            R0(true);
        } else if (i != lq7.u5 && i == lq7.s) {
            removeSelfFromStack(true);
        }
        if (i == lq7.h0 && getParentActivity() != null && this.inPreviewMode && hl.P1()) {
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
    public final ed2 getGroupCall() {
        ed2 ed2Var = this.I0;
        if (ed2Var != null && (ed2Var.b instanceof TLRPC.TL_groupCall)) {
            return ed2Var;
        }
        return null;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        m3c m3cVar = this.s0;
        if (m3cVar != null && m3cVar.a0 != null) {
            int i = p75.h;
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
            i = xrb.d6;
        } else {
            i = xrb.s8;
        }
        int themedColor = getThemedColor(i);
        if (this.actionBar.y()) {
            themedColor = getThemedColor(xrb.w8);
        }
        if (fn2.h(themedColor) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final j15 j() {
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
        ef7 messagesController = getMessagesController();
        long j = this.a;
        messagesController.e3(0, j, true);
        long j2 = -j;
        this.e1 = getMessagesController().B4(j2);
        lq7.f(this.currentAccount).b(this, lq7.y5);
        lq7.f(this.currentAccount).b(this, lq7.q3);
        lq7.f(this.currentAccount).b(this, lq7.T);
        lq7.f(this.currentAccount).b(this, lq7.t5);
        lq7.f(this.currentAccount).b(this, 2);
        lq7.f(this.currentAccount).b(this, lq7.r);
        lq7.f(this.currentAccount).b(this, lq7.v2);
        lq7.f(this.currentAccount).b(this, lq7.f0);
        lq7.f(this.currentAccount).b(this, lq7.u5);
        lq7.f(this.currentAccount).b(this, lq7.s);
        lq7.f(this.currentAccount).b(this, lq7.h0);
        Y0(false, false);
        f5a.s(this.currentAccount);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        if (gd2.T(M0)) {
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
        lq7.f(this.currentAccount).n(this, lq7.y5);
        lq7.f(this.currentAccount).n(this, lq7.q3);
        lq7.f(this.currentAccount).n(this, lq7.T);
        lq7.f(this.currentAccount).n(this, lq7.t5);
        lq7.f(this.currentAccount).n(this, 2);
        lq7.f(this.currentAccount).n(this, lq7.r);
        lq7.f(this.currentAccount).n(this, lq7.v2);
        lq7.f(this.currentAccount).n(this, lq7.f0);
        lq7.f(this.currentAccount).n(this, lq7.u5);
        lq7.f(this.currentAccount).n(this, lq7.s);
        lq7.f(this.currentAccount).n(this, lq7.h0);
        ef7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (gd2.T(M0)) {
            getMessagesController().j5(M0, this.classGuid, true, null);
        }
        super.onFragmentDestroy();
        if (this.e1) {
            this.e1 = false;
            getMessagesController().l4(-j);
        }
        gk3 gk3Var = this.N0;
        if (gk3Var != null && gk3Var.H3 != null) {
            gk3Var.getActionBar().setSearchAvatarImageView(null);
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
        p2c p2cVar = getMessagesController().h4;
        LongSparseIntArray longSparseIntArray = p2cVar.r;
        long j = this.a;
        longSparseIntArray.put(j, longSparseIntArray.get(j, 0) + 1);
        p2cVar.y(j, true);
        this.H = false;
        hl.W3(this.O);
        this.H = true;
        setBulletinDelegate(new s10(this, (byte) 22));
        if (this.inPreviewMode && !getMessagesController().v2(-j)) {
            finishFragment();
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        if (qia.o() != 0 && this.U0) {
            O0(f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        int b;
        super.onThemeColorsChanged();
        g15 g15Var = this.l1;
        if (g15Var != null) {
            g15Var.a(getThemedColor(xrb.d6));
        }
        if (this.X0 != null && (b = prb.b(getThemedColor(xrb.Ue))) != this.r1) {
            this.r1 = b;
            xrb.F1(this.X0.getBackground(), b, true);
        }
        for (int i = 0; i < 2; i++) {
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.I(getThemedColor(xrb.G8), true);
            this.actionBar.J(getThemedColor(xrb.E8), false, true);
            this.actionBar.J(getThemedColor(xrb.F8), true, true);
            this.actionBar.K(getThemedColor(xrb.I5), true);
        }
        eu8 eu8Var = this.Q0;
        if (eu8Var != null && (eu8Var.getForeground() instanceof ColorDrawable)) {
            ((ColorDrawable) this.Q0.getForeground()).setColor(fn2.o(getThemedColor(xrb.d6), 100));
        }
        S0();
        try {
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setActionModeColor(getThemedColor(xrb.d6));
            }
            ji3 ji3Var = this.x;
            if (ji3Var != null) {
                ji3Var.h();
            }
            if (this.actionBar != null && this.c1) {
                W0();
            }
            NumberTextView numberTextView = this.d0;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(xrb.y8));
            }
            r7 r7Var = this.q0;
            if (r7Var != null && r7Var.getSearchField() != null) {
                this.q0.getSearchField().setCursorColor(getThemedColor(xrb.Ne));
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        xi3 xi3Var;
        eu8 eu8Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (eu8Var = this.Q0) != null) {
            if (eu8Var.getParent() != null) {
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
                gk3 gk3Var = this.M0;
                if (gk3Var != null) {
                    gk3Var.removeSelfFromStack();
                }
            } else if (this.J) {
                removeSelfFromStack();
                gk3 gk3Var2 = this.N0;
                if (gk3Var2 != null && (xi3Var = gk3Var2.H3) != null && xi3Var.c()) {
                    this.N0.H3.a();
                }
            }
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        eu8 eu8Var = this.Q0;
        if (eu8Var != null && eu8Var.getVisibility() == 0) {
            eu8 eu8Var2 = this.Q0;
            if (z) {
                eu8Var2.setAlpha(1.0f - f);
            } else {
                eu8Var2.setAlpha(f);
            }
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        this.P0.d();
    }

    @Override
    public final m82 p() {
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
        m82 m82Var = this.f;
        if (m82Var != null) {
            m82Var.setAlpha(f);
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
        m82 m82Var = this.f;
        if (m82Var != null) {
            m82Var.setAlpha(f);
            this.f.setTranslationX((1.0f - f) * hl.M(40.0f));
        }
    }

    @Override
    public final void u() {
        this.O.B0(0);
    }

    public final void w0(boolean z) {
        float f;
        boolean z2;
        xi3 xi3Var;
        this.t0 = z;
        ValueAnimator valueAnimator = this.Z0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Z0.cancel();
        }
        if (this.b1 == null) {
            tmc l = this.s0.l(8, false);
            this.b1 = l;
            if (this.N0 != null) {
                vsb.h(xrb.d6, getResourceProvider(), l);
            }
            this.e.addView(this.b1, rwe.c(44.0f, -1));
        }
        float f2 = this.X;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.Z0 = ValueAnimator.ofFloat(f2, f);
        hl.U3(this.s0, false, 1.0f, true, true);
        gk3 gk3Var = this.N0;
        if (gk3Var != null && (xi3Var = gk3Var.H3) != null) {
            xi3Var.N = !z;
        }
        if (!z && this.s0.getVisibility() == 0 && this.s0.getAlpha() == 1.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a1 = z2;
        this.Z0.addUpdateListener(new opa(this, (byte) 28));
        this.s0.setVisibility(0);
        if (!z) {
            this.r0.setVisibility(0);
        } else {
            hl.W2(getParentActivity(), this.classGuid);
            T0(false);
        }
        this.Z0.addListener(new a3c(this, z, (byte) 0));
        this.Z0.setDuration(200L);
        this.Z0.setInterpolator(v43.f);
        this.Z0.start();
        lq7.e().k(lq7.u4, Boolean.TRUE);
    }

    public final void x0() {
        gr3 gr3Var;
        View view;
        a aVar;
        float f;
        int i;
        if (Build.VERSION.SDK_INT >= 31 && (gr3Var = this.i1) != null) {
            int M = hl.M(48.0f);
            int M2 = hl.M(48.0f) + ((int) this.V0.c(hl.M(14.0f)));
            gk3 gk3Var = this.N0;
            if (gk3Var != null) {
                view = gk3Var.fragmentView;
                aVar = gk3Var.getActionBar();
            } else {
                view = this.fragmentView;
                aVar = this.actionBar;
            }
            int measuredHeight = (view.getMeasuredHeight() - this.h1) - hl.M(8.0f);
            this.p1.set(0.0f, -M, view.getMeasuredWidth(), aVar.getMeasuredHeight() + M + M2);
            RectF rectF = this.q1;
            rectF.set(0.0f, measuredHeight - hl.M(56.0f), view.getMeasuredWidth(), measuredHeight);
            if (oa6.e(262144)) {
                f = 0.0f;
            } else {
                f = -hl.M(48.0f);
            }
            rectF.inset(0.0f, f);
            if (this.N0 != null) {
                i = 2;
            } else {
                i = 1;
            }
            gr3Var.g(i, this.o1);
            gr3Var.e(this.n1, view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    public final void y0() {
        t2c t2cVar;
        p2c p2cVar = this.s;
        long j = this.a;
        if (!p2cVar.e(j) && (t2cVar = this.G) != null) {
            int M0 = t2cVar.M0();
            if (this.b.isEmpty() || M0 >= this.r.b() - 5) {
                p2cVar.o(j);
            }
            A0();
        }
    }

    @Override
    public final j15 z() {
        return this.k1;
    }

    public final void z0(boolean z) {
        String str;
        ef7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        ed2 ed2Var = this.I0;
        if (ed2Var != null && ((str = this.z0) != null || this.A0)) {
            yoc.l(M0, str, false, Boolean.valueOf(!ed2Var.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.z0 = null;
            this.A0 = false;
        } else if (this.z0 != null && z && N0 != null && N0.call == null && this.fragmentView != null && getParentActivity() != null) {
            ls2.u(null, 2131748659, e31.b0(this), 2131624080, 36);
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
