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
public final class dp2 extends e implements tp5, kp7, v94 {
    public RadialProgressView E;
    public rc0 F;
    public up5 G;
    public TLRPC.FileLocation H;
    public t8 I;
    public TLRPC.Chat J;
    public TLRPC.ChatFull K;
    public final ie[] L;
    public final bp2 M;
    public h15 a;
    public final fn0 b;
    public long c;
    public d91 d;
    public scc e;
    public String f;
    public boolean h;
    public boolean n;
    public zd r;
    public cp2 s;
    public b91 w;
    public df0 x;
    public AnimatorSet y;

    public dp2(Bundle bundle) {
        super(bundle);
        this.b = new fn0(0, this, r53.h, 320L, false);
        this.L = new ie[1];
        this.M = new bp2(this);
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        int i2;
        this.I.setAlpha(f);
        this.I.setScaleX(hm.R1(0.75f, 1.0f, f));
        this.I.setScaleY(hm.R1(0.75f, 1.0f, f));
        t8 t8Var = this.I;
        if (f > 0.0f) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        t8Var.setVisibility(i2);
    }

    @Override
    public final void H(float f) {
        RadialProgressView radialProgressView = this.E;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override
    public final void O(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.E;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override
    public final void U(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        hm.c3(new yi1(this, photoSize2, inputFile, inputFile2, videoSize, d, str, photoSize));
    }

    public final void Z() {
        boolean z;
        if (this.h == this.n && TextUtils.equals(((wc) this.r.b).getText().toString(), this.f)) {
            z = false;
        } else {
            z = true;
        }
        this.b.a(z, true);
    }

    public final void a0(long j) {
        ye7.t1(this.currentAccount).a3(j, this.c, true, false, new zo2(this, (byte) 0));
    }

    public final void b0() {
        this.H = null;
        ye7.t1(this.currentAccount).z(this.c, null, null, null, null, 0.0d, null, null, null, null);
        f0(false, true);
        this.x.n(null, null, this.F, this.J);
    }

    public final void c0(ebc ebcVar) {
        TLRPC.Chat N0;
        TLRPC.ChatPhoto chatPhoto;
        int i = ebcVar.d;
        if (i == 140) {
            if (!this.G.g() && (chatPhoto = (N0 = getMessagesController().N0(Long.valueOf(this.c))).photo) != null && chatPhoto.photo_big != null) {
                ep5 ep5Var = null;
                PhotoViewer.r0().T1(null, this, null);
                TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                int i2 = chatPhoto2.dc_id;
                if (i2 != 0) {
                    chatPhoto2.photo_big.dc_id = i2;
                }
                TLRPC.ChatFull chatFull = this.K;
                if (chatFull != null) {
                    TLRPC.Photo photo = chatFull.chat_photo;
                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                        ep5Var = ep5.j(this.K.chat_photo.video_sizes.get(0), this.K.chat_photo);
                    }
                }
                PhotoViewer.r0().m1(null, N0.photo.photo_big, null, ep5Var, null, null, null, 0, this.M, null, 0L, 0L, 0L, true, null, null);
                return;
            }
            return;
        }
        boolean z = true;
        if (i == 141) {
            up5 up5Var = this.G;
            if (this.H == null) {
                z = false;
            }
            up5Var.n(z, new yo2(this, (byte) 0), new h5((byte) 6), 0);
        } else if (i == 142) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.c);
            bundle.putInt("type", 1);
            hh2 hh2Var = new hh2(bundle);
            hh2Var.B0(this.K);
            presentFragment(hh2Var);
        } else if (i == 144) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("chat_id", this.c);
            bundle2.putInt("type", 0);
            hh2 hh2Var2 = new hh2(bundle2);
            hh2Var2.B0(this.K);
            presentFragment(hh2Var2);
        } else if (i == 143) {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("community_id", this.c);
            presentFragment(new op2(bundle3));
        } else if (i == 150) {
            e0(true);
        } else if (i == 151) {
            e0(false);
        } else if (i == 145) {
            jk.r(this, false, this.J, null, false, true, true, false, new ap2(this));
        } else if (i == 146) {
            mq2.e(this.L, this, this.currentAccount, this.J);
        } else {
            Object obj = ebcVar.H;
            if (obj instanceof TLRPC.Chat) {
                presentFragment(zv1.ha(-((TLRPC.Chat) obj).id));
            } else if (obj instanceof TLRPC.User) {
                presentFragment(zv1.ha(((TLRPC.User) obj).id));
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.actionBar.setBackButtonDrawable(new ge0(false));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new qh2(this, (byte) 2));
        h15 h15Var = new h15();
        this.a = h15Var;
        h15Var.a(getThemedColor(brb.d6));
        this.actionBar.Q(new lm0(h15Var, h15Var, h15Var), swd.o(this.resourceProvider), false);
        this.actionBar.R0 = true;
        d91 d91Var = new d91(this, context);
        this.d = d91Var;
        asb.h(brb.a7, null, d91Var);
        this.F = new rc0(this.J);
        cp2 cp2Var = new cp2(context);
        this.s = cp2Var;
        cp2Var.a.g(this.J, this.F);
        this.x = this.s.a;
        String l = fh3.l(this.J);
        this.f = l;
        wqb wqbVar = this.resourceProvider;
        zd zdVar = new zd(context, (byte) 15);
        int i = 3;
        wc wcVar = new wc(context, (byte) 3);
        zdVar.b = wcVar;
        asb.X(wcVar, brb.G6, wqbVar);
        asb.G(wcVar, brb.Xc, wqbVar);
        asb.D(wcVar, brb.H6, wqbVar);
        wcVar.setTextSize(1, 16.0f);
        wcVar.setMaxLines(Integer.MAX_VALUE);
        wcVar.setBackground(null);
        wcVar.setImeOptions(wcVar.getImeOptions() | 268435456);
        wcVar.setInputType(wcVar.getInputType() | 16384);
        wcVar.setPadding(hm.L(4.0f), hm.L(10.0f), hm.L(4.0f), hm.L(11.0f));
        wcVar.setMinHeight(hm.L(50.0f));
        if (nd6.a0) {
            i = 5;
        }
        zdVar.addView(wcVar, dve.d(-1, -2.0f, i | 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.r = zdVar;
        wcVar.setText(l);
        ((wc) this.r.b).setSelection(l.length());
        ((wc) this.r.b).addTextChangedListener(new b7(this, (byte) 16));
        t8 t8Var = new t8(this, context);
        this.I = t8Var;
        asb.X(t8Var, brb.Ji, getResourceProvider());
        this.I.setText(nd6.M0(2131745642, null));
        this.I.setTypeface(hm.o());
        this.I.setTextSize(1, 14.0f);
        this.I.setGravity(17);
        this.I.setVisibility(8);
        this.I.setPadding(hm.L(12.0f), 0, hm.L(12.0f), 0);
        this.I.setOnClickListener(new l81(this, (byte) 18));
        s1f.a(this.I);
        this.actionBar.addView(this.I, dve.d(-2, 56.0f, 85, 0.0f, 0.0f, 12.0f, 0.0f));
        b91 b91Var = new b91(this, context);
        this.w = b91Var;
        this.s.addView(b91Var, dve.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.E = radialProgressView;
        radialProgressView.setSize(hm.L(30.0f));
        this.E.setProgressColor(-1);
        this.E.setNoProgress(false);
        this.s.addView(this.E, dve.d(64, 64.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
        f0(false, false);
        scc sccVar = new scc(this, new zo2(this, (byte) 1), new ap2(this), new ap2(this));
        this.e = sccVar;
        sccVar.setClipToPadding(false);
        scc sccVar2 = this.e;
        ncc nccVar = sccVar2.g3;
        nccVar.r = false;
        nccVar.s = true;
        sccVar2.t1();
        this.actionBar.setBackground(null);
        this.d.addView(this.e, dve.c(-1.0f, -1));
        this.d.addView(this.actionBar, dve.e(-1, -2, 48));
        d91 d91Var2 = this.d;
        ap2 ap2Var = new ap2(this);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(d91Var2, ap2Var);
        d91 d91Var3 = this.d;
        this.fragmentView = d91Var3;
        return d91Var3;
    }

    public final boolean d0(ebc ebcVar, View view) {
        long j;
        boolean v;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        Object obj = ebcVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            j = -chat.id;
            boolean V = de2.V(chat);
            TLRPC.Chat chat2 = this.J;
            if (chat2 != null && (chat.creator || de2.y(27, chat2))) {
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
                v = nec.v(user);
                TLRPC.Chat chat3 = this.J;
                if (chat3 != null && ((user.bot && user.bot_can_edit) || de2.y(27, chat3))) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = false;
            }
            return false;
        }
        boolean z4 = z;
        int b = mq2.b(this.currentAccount, j);
        if (b != 1 && b != 2) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z4 || z3) {
            bw5 G = bw5.G(this.d, null, view);
            if (v) {
                i = 2131751843;
            } else if (z2) {
                i = 2131751842;
            } else {
                i = 2131751841;
            }
            G.k(2131232428, nd6.M0(i, null), new xo2(this, j, (byte) 1), z3);
            G.l(2131232093, new cn1(this, v, z2, j, (byte) 1), nd6.M0(2131751848, null), z4, true);
            G.X(this.e.X0(view, true));
            G.a0();
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.c) {
                this.K = chatFull;
                this.e.g3.O(true);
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

    public final void e0(boolean z) {
        if (this.n == z) {
            return;
        }
        w49 w49Var = (w49) this.e.D1(151);
        if (w49Var != null) {
            w49Var.a(!z);
        }
        w49 w49Var2 = (w49) this.e.D1(150);
        if (w49Var2 != null) {
            w49Var2.a(z);
        }
        this.n = z;
        Z();
    }

    @Override
    public final boolean f() {
        return true;
    }

    public final void f0(boolean z, boolean z2) {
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
            this.y.addListener(new y7((byte) 23, this, z));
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
    public final pf8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return ((wc) this.r.b).getText().toString();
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
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.c));
        this.J = N0;
        if (N0 != null && ((tL_chatBannedRights = N0.default_banned_rights) == null || !tL_chatBannedRights.manage_linked_peers)) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        this.n = z;
        this.K = getMessagesController().O0(this.c);
        up5 up5Var = new up5(3, true, true);
        this.G = up5Var;
        up5Var.a = this;
        up5Var.b = this;
        getNotificationCenter().b(this, op7.T);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, op7.T);
        up5 up5Var = this.G;
        if (up5Var != null) {
            up5Var.c();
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
            h15 h15Var = this.a;
            if (h15Var != null) {
                h15Var.a(getThemedColor(brb.d6));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        up5 up5Var = this.G;
        if (up5Var != null) {
            up5Var.f = bundle.getString("path");
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        up5 up5Var = this.G;
        if (up5Var != null && (str = up5Var.f) != null) {
            bundle.putString("path", str);
        }
        zd zdVar = this.r;
        if (zdVar != null) {
            String obj = ((wc) zdVar.b).getText().toString();
            if (!obj.isEmpty()) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override
    public final boolean w() {
        return false;
    }

    @Override
    public final void T() {
    }

    @Override
    public final void X(float f, int i) {
    }
}
