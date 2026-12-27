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
public final class is2 extends e implements d06, a38, ag4 {
    public RadialProgressView H;
    public je0 I;
    public e06 J;
    public TLRPC.FileLocation K;
    public w8 L;
    public TLRPC.Chat M;
    public TLRPC.ChatFull N;
    public final df[] O;
    public final gs2 P;
    public bb5 a;
    public final bp0 b;
    public long c;
    public za1 d;
    public cee e;
    public String f;
    public boolean h;
    public boolean n;
    public me r;
    public hs2 s;
    public ya1 w;
    public vg0 x;
    public AnimatorSet y;

    public is2(Bundle bundle) {
        super(bundle);
        this.b = new bp0(0, this, d93.h, 320L, false);
        this.O = new df[1];
        this.P = new gs2(this);
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void L(float f) {
        RadialProgressView radialProgressView = this.H;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        int i2;
        this.L.setAlpha(f);
        this.L.setScaleX(an.V1(0.75f, 1.0f, f));
        this.L.setScaleY(an.V1(0.75f, 1.0f, f));
        w8 w8Var = this.L;
        if (f > 0.0f) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        w8Var.setVisibility(i2);
    }

    @Override
    public final void U(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.H;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        an.h3(new al1(this, photoSize2, inputFile, inputFile2, videoSize, d, str, photoSize));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.actionBar.setBackButtonDrawable(new yf0(false));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new sk2(this, (byte) 2));
        bb5 bb5Var = new bb5();
        this.a = bb5Var;
        bb5Var.a(getThemedColor(ord.X5));
        this.actionBar.U(new go0(bb5Var, bb5Var, bb5Var), r1g.p(this.resourceProvider), false);
        this.actionBar.U0 = true;
        za1 za1Var = new za1(this, context);
        this.d = za1Var;
        qsd.h(ord.U6, null, za1Var);
        this.I = new je0(this.M);
        hs2 hs2Var = new hs2(context);
        this.s = hs2Var;
        hs2Var.a.g(this.M, this.I);
        this.x = this.s.a;
        String l = dm3.l(this.M);
        this.f = l;
        krd krdVar = this.resourceProvider;
        me meVar = new me(context, (byte) 15);
        int i = 3;
        ad adVar = new ad(context, (byte) 3);
        meVar.b = adVar;
        qsd.X(adVar, ord.A6, krdVar);
        qsd.G(adVar, ord.Rc, krdVar);
        qsd.D(adVar, ord.B6, krdVar);
        adVar.setTextSize(1, 16.0f);
        adVar.setMaxLines(Integer.MAX_VALUE);
        adVar.setBackground(null);
        adVar.setImeOptions(adVar.getImeOptions() | 268435456);
        adVar.setInputType(adVar.getInputType() | 16384);
        adVar.setPadding(an.M(4.0f), an.M(10.0f), an.M(4.0f), an.M(11.0f));
        adVar.setMinHeight(an.M(50.0f));
        if (qo6.a0) {
            i = 5;
        }
        meVar.addView(adVar, tzg.d(-1, -2.0f, i | 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.r = meVar;
        adVar.setText(l);
        ((ad) this.r.b).setSelection(l.length());
        ((ad) this.r.b).addTextChangedListener(new d7(this, (byte) 15));
        w8 w8Var = new w8(this, context);
        this.L = w8Var;
        qsd.X(w8Var, ord.Bi, getResourceProvider());
        this.L.setText(qo6.M0(2131745508, null));
        this.L.setTypeface(an.o());
        this.L.setTextSize(1, 14.0f);
        this.L.setGravity(17);
        this.L.setVisibility(8);
        this.L.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        this.L.setOnClickListener(new t91(this, (byte) 19));
        m6h.a(this.L);
        this.actionBar.addView(this.L, tzg.d(-2, 56.0f, 85, 0.0f, 0.0f, 12.0f, 0.0f));
        ya1 ya1Var = new ya1(this, context);
        this.w = ya1Var;
        this.s.addView(ya1Var, tzg.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.H = radialProgressView;
        radialProgressView.setSize(an.M(30.0f));
        this.H.setProgressColor(-1);
        this.H.setNoProgress(false);
        this.s.addView(this.H, tzg.d(64, 64.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
        n0(false, false);
        cee ceeVar = new cee(this, new es2(this, (byte) 1), new fs2(this), new fs2(this));
        this.e = ceeVar;
        ceeVar.setClipToPadding(false);
        cee ceeVar2 = this.e;
        wde wdeVar = ceeVar2.j3;
        wdeVar.r = false;
        wdeVar.s = true;
        ceeVar2.z1();
        this.actionBar.setBackground(null);
        this.d.addView(this.e, tzg.c(-1.0f, -1));
        this.d.addView(this.actionBar, tzg.e(-1, -2, 48));
        za1 za1Var2 = this.d;
        fs2 fs2Var = new fs2(this);
        WeakHashMap weakHashMap = sne.a;
        kne.i(za1Var2, fs2Var);
        za1 za1Var3 = this.d;
        this.fragmentView = za1Var3;
        return za1Var3;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.c) {
                this.N = chatFull;
                this.e.j3.O(true);
            }
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        if (this.J.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (dialog != this.J.c && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final zt8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return ((ad) this.r.b).getText().toString();
    }

    public final void h0() {
        boolean z;
        if (this.h == this.n && TextUtils.equals(((ad) this.r.b).getText().toString(), this.f)) {
            z = false;
        } else {
            z = true;
        }
        this.b.a(z, true);
    }

    public final void i0(long j) {
        kq7.w1(this.currentAccount).d3(j, this.c, true, false, new es2(this, (byte) 0));
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        this.K = null;
        kq7.w1(this.currentAccount).z(this.c, null, null, null, null, 0.0d, null, null, null, null);
        n0(false, true);
        this.x.m(null, null, this.I, this.M);
    }

    public final void k0(lce lceVar) {
        TLRPC.Chat O0;
        TLRPC.ChatPhoto chatPhoto;
        int i = lceVar.d;
        if (i == 140) {
            if (!this.J.g() && (chatPhoto = (O0 = getMessagesController().O0(Long.valueOf(this.c))).photo) != null && chatPhoto.photo_big != null) {
                oz5 oz5Var = null;
                PhotoViewer.s0().U1(null, this, null);
                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                int i2 = chatPhoto2.dc_id;
                if (i2 != 0) {
                    chatPhoto2.photo_big.dc_id = i2;
                }
                TLRPC.ChatFull chatFull = this.N;
                if (chatFull != null) {
                    TLRPC.Photo photo = chatFull.chat_photo;
                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                        oz5Var = oz5.j(this.N.chat_photo.video_sizes.get(0), this.N.chat_photo);
                    }
                }
                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, oz5Var, null, null, null, 0, this.P, null, 0L, 0L, 0L, true, null, null);
                return;
            }
            return;
        }
        boolean z = true;
        if (i == 141) {
            e06 e06Var = this.J;
            if (this.K == null) {
                z = false;
            }
            e06Var.n(z, new ds2(this, (byte) 0), new h5((byte) 6), 0);
        } else if (i == 142) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.c);
            bundle.putInt("type", 1);
            hk2 hk2Var = new hk2(bundle);
            hk2Var.J0(this.N);
            presentFragment(hk2Var);
        } else if (i == 144) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("chat_id", this.c);
            bundle2.putInt("type", 0);
            hk2 hk2Var2 = new hk2(bundle2);
            hk2Var2.J0(this.N);
            presentFragment(hk2Var2);
        } else if (i == 143) {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("community_id", this.c);
            presentFragment(new us2(bundle3));
        } else if (i == 150) {
            m0(true);
        } else if (i == 151) {
            m0(false);
        } else if (i == 145) {
            dl.r(this, false, this.M, null, false, true, true, false, new fs2(this));
        } else if (i == 146) {
            rt2.e(this.O, this, this.currentAccount, this.M);
        } else {
            Object obj = lceVar.H;
            if (obj instanceof TLRPC.Chat) {
                presentFragment(rx1.ra(-((TLRPC.Chat) obj).id));
            } else if (obj instanceof TLRPC.User) {
                presentFragment(rx1.ra(((TLRPC.User) obj).id));
            }
        }
    }

    public final boolean l0(lce lceVar, View view) {
        long j;
        boolean v;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        Object obj = lceVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            j = -chat.id;
            boolean V = yg2.V(chat);
            TLRPC.Chat chat2 = this.M;
            if (chat2 != null && (chat.creator || yg2.y(27, chat2))) {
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
                v = zfe.v(user);
                TLRPC.Chat chat3 = this.M;
                if (chat3 != null && ((user.bot && user.bot_can_edit) || yg2.y(27, chat3))) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = false;
            }
            return false;
        }
        boolean z4 = z;
        int b = rt2.b(this.currentAccount, j);
        if (b != 1 && b != 2) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z4 || z3) {
            y66 I = y66.I(this.d, null, view);
            if (v) {
                i = 2131751833;
            } else if (z2) {
                i = 2131751832;
            } else {
                i = 2131751831;
            }
            I.l(2131232437, qo6.M0(i, null), new cs2(this, j, (byte) 1), z3);
            I.m(2131232102, new yo1(this, v, z2, j, (byte) 1), qo6.M0(2131751838, null), z4, true);
            I.Z(this.e.c1(view, true));
            I.c0();
            return true;
        }
        return false;
    }

    public final void m0(boolean z) {
        if (this.n == z) {
            return;
        }
        wj9 wj9Var = (wj9) this.e.K1(151);
        if (wj9Var != null) {
            wj9Var.a(!z);
        }
        wj9 wj9Var2 = (wj9) this.e.K1(150);
        if (wj9Var2 != null) {
            wj9Var2.a(z);
        }
        this.n = z;
        h0();
    }

    public final void n0(boolean z, boolean z2) {
        if (this.H == null) {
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
            RadialProgressView radialProgressView = this.H;
            if (z) {
                radialProgressView.setVisibility(0);
                this.w.setVisibility(0);
                AnimatorSet animatorSet3 = this.y;
                RadialProgressView radialProgressView2 = this.H;
                Property property = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView2, property, 1.0f), ObjectAnimator.ofFloat(this.w, property, 1.0f));
            } else {
                Property property2 = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView, property2, 0.0f), ObjectAnimator.ofFloat(this.w, property2, 0.0f));
            }
            this.y.setDuration(180L);
            this.y.addListener(new a8((byte) 22, this, z));
            this.y.start();
            return;
        }
        RadialProgressView radialProgressView3 = this.H;
        if (z) {
            radialProgressView3.setAlpha(1.0f);
            this.H.setVisibility(0);
            this.w.setAlpha(1.0f);
            this.w.setVisibility(0);
            return;
        }
        radialProgressView3.setAlpha(0.0f);
        this.H.setVisibility(4);
        this.w.setAlpha(0.0f);
        this.w.setVisibility(4);
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.J.h(i, i2, intent);
    }

    @Override
    public final boolean onFragmentCreate() {
        boolean z;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        this.c = this.arguments.getLong("community_id", 0L);
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.c));
        this.M = O0;
        if (O0 != null && ((tL_chatBannedRights = O0.default_banned_rights) == null || !tL_chatBannedRights.manage_linked_peers)) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        this.n = z;
        this.N = getMessagesController().P0(this.c);
        e06 e06Var = new e06(3, true, true);
        this.J = e06Var;
        e06Var.a = this;
        e06Var.b = this;
        getNotificationCenter().b(this, e38.V);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, e38.V);
        e06 e06Var = this.J;
        if (e06Var != null) {
            e06Var.c();
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        this.J.i();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        this.J.j(i, strArr, iArr);
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.J.k();
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            bb5 bb5Var = this.a;
            if (bb5Var != null) {
                bb5Var.a(getThemedColor(ord.X5));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        e06 e06Var = this.J;
        if (e06Var != null) {
            e06Var.f = bundle.getString("path");
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        e06 e06Var = this.J;
        if (e06Var != null && (str = e06Var.f) != null) {
            bundle.putString("path", str);
        }
        me meVar = this.r;
        if (meVar != null) {
            String obj = ((ad) meVar.b).getText().toString();
            if (!obj.isEmpty()) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override
    public final void a0() {
    }

    @Override
    public final void e0(float f, int i) {
    }
}
