package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class iq2 extends e implements hu5, nv7, pb4 {
    public RadialProgressView E;
    public ad0 F;
    public iu5 G;
    public TLRPC.FileLocation H;
    public w8 I;
    public TLRPC.Chat J;
    public TLRPC.ChatFull K;
    public final de[] L;
    public final gq2 M;
    public i55 a;
    public final on0 b;
    public long c;
    public p91 d;
    public wjc e;
    public String f;
    public boolean h;
    public boolean n;
    public kd r;
    public hq2 s;
    public n91 w;
    public mf0 x;
    public AnimatorSet y;

    public iq2(Bundle bundle) {
        super(bundle);
        this.b = new on0(0, this, f73.h, 320L, false);
        this.L = new de[1];
        this.M = new gq2(this);
    }

    @Override
    public final void J(float f) {
        RadialProgressView radialProgressView = this.E;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override
    public final void P(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.E;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bm.f3(new nj1(this, photoSize2, inputFile, inputFile2, videoSize, d, str, photoSize));
    }

    public final void a0() {
        boolean z;
        if (this.h == this.n && TextUtils.equals(((gu0) this.r.b).getText().toString(), this.f)) {
            z = false;
        } else {
            z = true;
        }
        this.b.a(z, true);
    }

    public final void b0(long j) {
        lj7.s1(this.currentAccount).Z2(j, this.c, true, false, new eq2(this, (byte) 0));
    }

    public final void c0() {
        this.H = null;
        lj7.s1(this.currentAccount).z(this.c, null, null, null, null, 0.0d, null, null, null, null);
        g0(false, true);
        this.x.n(null, null, this.F, this.J);
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.actionBar.setBackButtonDrawable(new pe0(false));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 2));
        i55 i55Var = new i55();
        this.a = i55Var;
        i55Var.a(getThemedColor(cyb.X5));
        this.actionBar.T(new tm0(i55Var, i55Var, i55Var), q4e.o(this.resourceProvider), false);
        this.actionBar.R0 = true;
        p91 p91Var = new p91(this, context);
        this.d = p91Var;
        ezb.h(cyb.U6, null, p91Var);
        this.F = new ad0(this.J);
        hq2 hq2Var = new hq2(context);
        this.s = hq2Var;
        hq2Var.a.g(this.J, this.F);
        this.x = this.s.a;
        String l = si3.l(this.J);
        this.f = l;
        yxb yxbVar = this.resourceProvider;
        kd kdVar = new kd(context, (byte) 15);
        gu0 gu0Var = new gu0(context, (byte) 2);
        kdVar.b = gu0Var;
        ezb.X(gu0Var, cyb.A6, yxbVar);
        ezb.G(gu0Var, cyb.Rc, yxbVar);
        ezb.D(gu0Var, cyb.B6, yxbVar);
        gu0Var.setTextSize(1, 16.0f);
        gu0Var.setMaxLines(Integer.MAX_VALUE);
        gu0Var.setBackground(null);
        gu0Var.setImeOptions(gu0Var.getImeOptions() | 268435456);
        gu0Var.setInputType(gu0Var.getInputType() | 16384);
        gu0Var.setPadding(bm.M(4.0f), bm.M(10.0f), bm.M(4.0f), bm.M(11.0f));
        gu0Var.setMinHeight(bm.M(50.0f));
        if (hi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        kdVar.addView(gu0Var, h3f.d(-1, -2.0f, i | 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.r = kdVar;
        gu0Var.setText(l);
        ((gu0) this.r.b).setSelection(l.length());
        ((gu0) this.r.b).addTextChangedListener(new d7(this, (byte) 14));
        w8 w8Var = new w8(this, context);
        this.I = w8Var;
        ezb.X(w8Var, cyb.Bi, getResourceProvider());
        this.I.setText(hi6.M0(2131745586, null));
        this.I.setTypeface(bm.o());
        this.I.setTextSize(1, 14.0f);
        this.I.setGravity(17);
        this.I.setVisibility(8);
        this.I.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        this.I.setOnClickListener(new x81(this, (byte) 18));
        r9f.a(this.I);
        this.actionBar.addView(this.I, h3f.d(-2, 56.0f, 85, 0.0f, 0.0f, 12.0f, 0.0f));
        n91 n91Var = new n91(this, context);
        this.w = n91Var;
        this.s.addView(n91Var, h3f.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.E = radialProgressView;
        radialProgressView.setSize(bm.M(30.0f));
        this.E.setProgressColor(-1);
        this.E.setNoProgress(false);
        this.s.addView(this.E, h3f.d(64, 64.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
        g0(false, false);
        wjc wjcVar = new wjc(this, new eq2(this, (byte) 1), new fq2(this), new fq2(this));
        this.e = wjcVar;
        wjcVar.setClipToPadding(false);
        wjc wjcVar2 = this.e;
        rjc rjcVar = wjcVar2.h3;
        rjcVar.r = false;
        rjcVar.s = true;
        wjcVar2.y1();
        this.actionBar.setBackground(null);
        this.d.addView(this.e, h3f.c(-1.0f, -1));
        this.d.addView(this.actionBar, h3f.e(-1, -2, 48));
        p91 p91Var2 = this.d;
        fq2 fq2Var = new fq2(this);
        WeakHashMap weakHashMap = rrc.a;
        jrc.i(p91Var2, fq2Var);
        p91 p91Var3 = this.d;
        this.fragmentView = p91Var3;
        return p91Var3;
    }

    public final void d0(gic gicVar) {
        TLRPC.Chat M0;
        TLRPC.ChatPhoto chatPhoto;
        int i = gicVar.d;
        if (i == 140) {
            if (!this.G.g() && (chatPhoto = (M0 = getMessagesController().M0(Long.valueOf(this.c))).photo) != null && chatPhoto.photo_big != null) {
                st5 st5Var = null;
                PhotoViewer.r0().T1(null, this, null);
                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                int i2 = chatPhoto2.dc_id;
                if (i2 != 0) {
                    chatPhoto2.photo_big.dc_id = i2;
                }
                TLRPC.ChatFull chatFull = this.K;
                if (chatFull != null) {
                    TLRPC.Photo photo = chatFull.chat_photo;
                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                        st5Var = st5.j(this.K.chat_photo.video_sizes.get(0), this.K.chat_photo);
                    }
                }
                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, st5Var, null, null, null, 0, this.M, null, 0L, 0L, 0L, true, null, null);
                return;
            }
            return;
        }
        boolean z = true;
        if (i == 141) {
            iu5 iu5Var = this.G;
            if (this.H == null) {
                z = false;
            }
            iu5Var.n(z, new dq2(this, (byte) 0), new h5((byte) 6), 0);
        } else if (i == 142) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.c);
            bundle.putInt("type", 1);
            ji2 ji2Var = new ji2(bundle);
            ji2Var.C0(this.K);
            presentFragment(ji2Var);
        } else if (i == 144) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("chat_id", this.c);
            bundle2.putInt("type", 0);
            ji2 ji2Var2 = new ji2(bundle2);
            ji2Var2.C0(this.K);
            presentFragment(ji2Var2);
        } else if (i == 143) {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("community_id", this.c);
            presentFragment(new tq2(bundle3));
        } else if (i == 150) {
            f0(true);
        } else if (i == 151) {
            f0(false);
        } else if (i == 145) {
            dk.r(this, false, this.J, null, false, true, true, false, new fq2(this));
        } else if (i == 146) {
            rr2.e(this.L, this, this.currentAccount, this.J);
        } else {
            Object obj = gicVar.H;
            if (obj instanceof TLRPC.Chat) {
                presentFragment(gw1.da(-((TLRPC.Chat) obj).id));
            } else if (obj instanceof TLRPC.User) {
                presentFragment(gw1.da(((TLRPC.User) obj).id));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.c) {
                this.K = chatFull;
                this.e.h3.O(true);
            }
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        if (this.G.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (dialog != this.G.c && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final boolean e() {
        return true;
    }

    public final boolean e0(gic gicVar, View view) {
        long j;
        boolean v;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        Object obj = gicVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            j = -chat.id;
            boolean V = bf2.V(chat);
            TLRPC.Chat chat2 = this.J;
            if (chat2 != null && (chat.creator || bf2.y(27, chat2))) {
                z = true;
            } else {
                z = false;
            }
            z2 = V;
            v = false;
        } else {
            if (obj instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) obj;
                j = user.id;
                v = rlc.v(user);
                TLRPC.Chat chat3 = this.J;
                if (chat3 != null && ((user.bot && user.bot_can_edit) || bf2.y(27, chat3))) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = false;
            }
            return false;
        }
        boolean z4 = z;
        int b = rr2.b(this.currentAccount, j);
        if (b != 1 && b != 2) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z4 || z3) {
            s06 I = s06.I(this.d, null, view);
            if (v) {
                i = 2131751869;
            } else if (z2) {
                i = 2131751868;
            } else {
                i = 2131751867;
            }
            I.l(2131232432, hi6.M0(i, null), new cq2(this, j, (byte) 1), z3);
            I.m(2131232097, new kn1(this, v, z2, j, (byte) 1), hi6.M0(2131751874, null), z4, true);
            I.Z(this.e.b1(view, true));
            I.c0();
            return true;
        }
        return false;
    }

    public final void f0(boolean z) {
        if (this.n == z) {
            return;
        }
        jb9 jb9Var = (jb9) this.e.I1(151);
        if (jb9Var != null) {
            jb9Var.a(!z);
        }
        jb9 jb9Var2 = (jb9) this.e.I1(150);
        if (jb9Var2 != null) {
            jb9Var2.a(z);
        }
        this.n = z;
        a0();
    }

    public final void g0(boolean z, boolean z2) {
        if (this.E == null) {
            return;
        }
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.y = null;
        }
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.y = animatorSet2;
            RadialProgressView radialProgressView = this.E;
            if (z) {
                radialProgressView.setVisibility(0);
                this.w.setVisibility(0);
                AnimatorSet animatorSet3 = this.y;
                RadialProgressView radialProgressView2 = this.E;
                Property property = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView2, property, 1.0f), ObjectAnimator.ofFloat(this.w, property, 1.0f));
            } else {
                Property property2 = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView, property2, 0.0f), ObjectAnimator.ofFloat(this.w, property2, 0.0f));
            }
            this.y.setDuration(180L);
            this.y.addListener(new a8((byte) 23, this, z));
            this.y.start();
            return;
        }
        RadialProgressView radialProgressView3 = this.E;
        if (z) {
            radialProgressView3.setAlpha(1.0f);
            this.E.setVisibility(0);
            this.w.setAlpha(1.0f);
            this.w.setVisibility(0);
            return;
        }
        radialProgressView3.setAlpha(0.0f);
        this.E.setVisibility(4);
        this.w.setAlpha(0.0f);
        this.w.setVisibility(4);
    }

    @Override
    public final yl8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return ((gu0) this.r.b).getText().toString();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.G.h(i, i2, intent);
    }

    @Override
    public final boolean onFragmentCreate() {
        boolean z;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        this.c = this.arguments.getLong("community_id", 0L);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.c));
        this.J = M0;
        if (M0 != null && ((tL_chatBannedRights = M0.default_banned_rights) == null || !tL_chatBannedRights.manage_linked_peers)) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        this.n = z;
        this.K = getMessagesController().N0(this.c);
        iu5 iu5Var = new iu5(3, true, true);
        this.G = iu5Var;
        iu5Var.a = this;
        iu5Var.b = this;
        getNotificationCenter().b(this, rv7.V);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, rv7.V);
        iu5 iu5Var = this.G;
        if (iu5Var != null) {
            iu5Var.c();
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        this.G.i();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        this.G.j(i, strArr, iArr);
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.G.k();
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            i55 i55Var = this.a;
            if (i55Var != null) {
                i55Var.a(getThemedColor(cyb.X5));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        iu5 iu5Var = this.G;
        if (iu5Var != null) {
            iu5Var.f = bundle.getString("path");
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        iu5 iu5Var = this.G;
        if (iu5Var != null && (str = iu5Var.f) != null) {
            bundle.putString("path", str);
        }
        kd kdVar = this.r;
        if (kdVar != null) {
            String obj = ((gu0) kdVar.b).getText().toString();
            if (!obj.isEmpty()) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        int i2;
        this.I.setAlpha(f);
        this.I.setScaleX(bm.U1(0.75f, 1.0f, f));
        this.I.setScaleY(bm.U1(0.75f, 1.0f, f));
        w8 w8Var = this.I;
        if (f > 0.0f) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        w8Var.setVisibility(i2);
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void U() {
    }

    @Override
    public final void E(float f, int i) {
    }
}
