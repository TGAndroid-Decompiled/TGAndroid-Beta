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
public final class os2 extends e implements h06, r28, fg4 {
    public RadialProgressView H;
    public le0 I;
    public i06 J;
    public TLRPC.FileLocation K;
    public w8 L;
    public TLRPC.Chat M;
    public TLRPC.ChatFull N;
    public final ef[] O;
    public final ms2 P;
    public fb5 a;
    public final ep0 b;
    public long c;
    public db1 d;
    public ptc e;
    public String f;
    public boolean h;
    public boolean n;
    public me r;
    public ns2 s;
    public cb1 w;
    public yg0 x;
    public AnimatorSet y;

    public os2(Bundle bundle) {
        super(bundle);
        this.b = new ep0(0, this, k93.h, 320L, false);
        this.O = new ef[1];
        this.P = new ms2(this);
    }

    @Override
    public final boolean C() {
        return false;
    }

    @Override
    public final void M(float f) {
        RadialProgressView radialProgressView = this.H;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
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
        cn.g3(new el1(this, photoSize2, inputFile, inputFile2, videoSize, d, str, photoSize));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.actionBar.setBackButtonDrawable(new ag0(false));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new zk2(this, (byte) 2));
        fb5 fb5Var = new fb5();
        this.a = fb5Var;
        fb5Var.a(getThemedColor(d7c.X5));
        this.actionBar.U(new jo0(fb5Var, fb5Var, fb5Var), che.p(this.resourceProvider), false);
        this.actionBar.U0 = true;
        db1 db1Var = new db1(this, context);
        this.d = db1Var;
        f8c.h(d7c.U6, null, db1Var);
        this.I = new le0(this.M);
        ns2 ns2Var = new ns2(context);
        this.s = ns2Var;
        ns2Var.a.g(this.M, this.I);
        this.x = this.s.a;
        String l = im3.l(this.M);
        this.f = l;
        z6c z6cVar = this.resourceProvider;
        me meVar = new me(context, (byte) 15);
        int i = 3;
        ad adVar = new ad(context, (byte) 3);
        meVar.b = adVar;
        f8c.X(adVar, d7c.A6, z6cVar);
        f8c.G(adVar, d7c.Rc, z6cVar);
        f8c.D(adVar, d7c.B6, z6cVar);
        adVar.setTextSize(1, 16.0f);
        adVar.setMaxLines(Integer.MAX_VALUE);
        adVar.setBackground(null);
        adVar.setImeOptions(adVar.getImeOptions() | 268435456);
        adVar.setInputType(adVar.getInputType() | 16384);
        adVar.setPadding(cn.M(4.0f), cn.M(10.0f), cn.M(4.0f), cn.M(11.0f));
        adVar.setMinHeight(cn.M(50.0f));
        if (uo6.a0) {
            i = 5;
        }
        meVar.addView(adVar, eff.d(-1, -2.0f, i | 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.r = meVar;
        adVar.setText(l);
        ((ad) this.r.b).setSelection(l.length());
        ((ad) this.r.b).addTextChangedListener(new d7(this, (byte) 15));
        w8 w8Var = new w8(this, context);
        this.L = w8Var;
        f8c.X(w8Var, d7c.Bi, getResourceProvider());
        this.L.setText(uo6.M0(2131745508, null));
        this.L.setTypeface(cn.o());
        this.L.setTextSize(1, 14.0f);
        this.L.setGravity(17);
        this.L.setVisibility(8);
        this.L.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        this.L.setOnClickListener(new x91(this, (byte) 19));
        slf.a(this.L);
        this.actionBar.addView(this.L, eff.d(-2, 56.0f, 85, 0.0f, 0.0f, 12.0f, 0.0f));
        cb1 cb1Var = new cb1(this, context);
        this.w = cb1Var;
        this.s.addView(cb1Var, eff.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.H = radialProgressView;
        radialProgressView.setSize(cn.M(30.0f));
        this.H.setProgressColor(-1);
        this.H.setNoProgress(false);
        this.s.addView(this.H, eff.d(64, 64.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
        m0(false, false);
        ptc ptcVar = new ptc(this, new ks2(this, (byte) 1), new ls2(this), new ls2(this));
        this.e = ptcVar;
        ptcVar.setClipToPadding(false);
        ptc ptcVar2 = this.e;
        jtc jtcVar = ptcVar2.j3;
        jtcVar.r = false;
        jtcVar.s = true;
        ptcVar2.z1();
        this.actionBar.setBackground(null);
        this.d.addView(this.e, eff.c(-1.0f, -1));
        this.d.addView(this.actionBar, eff.e(-1, -2, 48));
        db1 db1Var2 = this.d;
        ls2 ls2Var = new ls2(this);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(db1Var2, ls2Var);
        db1 db1Var3 = this.d;
        this.fragmentView = db1Var3;
        return db1Var3;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.V) {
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
    public final boolean f() {
        return true;
    }

    public final void g0() {
        boolean z;
        if (this.h == this.n && TextUtils.equals(((ad) this.r.b).getText().toString(), this.f)) {
            z = false;
        } else {
            z = true;
        }
        this.b.a(z, true);
    }

    @Override
    public final dt8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return ((ad) this.r.b).getText().toString();
    }

    public final void h0(long j) {
        cq7.w1(this.currentAccount).d3(j, this.c, true, false, new ks2(this, (byte) 0));
    }

    public final void i0() {
        this.K = null;
        cq7.w1(this.currentAccount).z(this.c, null, null, null, null, 0.0d, null, null, null, null);
        m0(false, true);
        this.x.m(null, null, this.I, this.M);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(yrc yrcVar) {
        TLRPC.Chat O0;
        TLRPC.ChatPhoto chatPhoto;
        int i = yrcVar.d;
        if (i == 140) {
            if (!this.J.g() && (chatPhoto = (O0 = getMessagesController().O0(Long.valueOf(this.c))).photo) != null && chatPhoto.photo_big != null) {
                tz5 tz5Var = null;
                PhotoViewer.r0().U1(null, this, null);
                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                int i2 = chatPhoto2.dc_id;
                if (i2 != 0) {
                    chatPhoto2.photo_big.dc_id = i2;
                }
                TLRPC.ChatFull chatFull = this.N;
                if (chatFull != null) {
                    TLRPC.Photo photo = chatFull.chat_photo;
                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                        tz5Var = tz5.j(this.N.chat_photo.video_sizes.get(0), this.N.chat_photo);
                    }
                }
                PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, this.P, null, 0L, 0L, 0L, true, null, null);
                return;
            }
            return;
        }
        boolean z = true;
        if (i == 141) {
            i06 i06Var = this.J;
            if (this.K == null) {
                z = false;
            }
            i06Var.n(z, new js2(this, (byte) 0), new h5((byte) 6), 0);
        } else if (i == 142) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.c);
            bundle.putInt("type", 1);
            ok2 ok2Var = new ok2(bundle);
            ok2Var.J0(this.N);
            presentFragment(ok2Var);
        } else if (i == 144) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("chat_id", this.c);
            bundle2.putInt("type", 0);
            ok2 ok2Var2 = new ok2(bundle2);
            ok2Var2.J0(this.N);
            presentFragment(ok2Var2);
        } else if (i == 143) {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("community_id", this.c);
            presentFragment(new at2(bundle3));
        } else if (i == 150) {
            l0(true);
        } else if (i == 151) {
            l0(false);
        } else if (i == 145) {
            el.r(this, false, this.M, null, false, true, true, false, new ls2(this));
        } else if (i == 146) {
            xt2.e(this.O, this, this.currentAccount, this.M);
        } else {
            Object obj = yrcVar.H;
            if (obj instanceof TLRPC.Chat) {
                presentFragment(wx1.oa(-((TLRPC.Chat) obj).id));
            } else if (obj instanceof TLRPC.User) {
                presentFragment(wx1.oa(((TLRPC.User) obj).id));
            }
        }
    }

    public final boolean k0(yrc yrcVar, View view) {
        long j;
        boolean v;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        Object obj = yrcVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            j = -chat.id;
            boolean V = fh2.V(chat);
            TLRPC.Chat chat2 = this.M;
            if (chat2 != null && (chat.creator || fh2.y(27, chat2))) {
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
                v = lvc.v(user);
                TLRPC.Chat chat3 = this.M;
                if (chat3 != null && ((user.bot && user.bot_can_edit) || fh2.y(27, chat3))) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = false;
            }
            return false;
        }
        boolean z4 = z;
        int b = xt2.b(this.currentAccount, j);
        if (b != 1 && b != 2) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z4 || z3) {
            d76 I = d76.I(this.d, null, view);
            if (v) {
                i = 2131751833;
            } else if (z2) {
                i = 2131751832;
            } else {
                i = 2131751831;
            }
            I.l(2131232437, uo6.M0(i, null), new is2(this, j, (byte) 1), z3);
            I.m(2131232102, new cp1(this, v, z2, j, (byte) 1), uo6.M0(2131751838, null), z4, true);
            I.Z(this.e.c1(view, true));
            I.c0();
            return true;
        }
        return false;
    }

    public final void l0(boolean z) {
        if (this.n == z) {
            return;
        }
        bj9 bj9Var = (bj9) this.e.K1(151);
        if (bj9Var != null) {
            bj9Var.a(!z);
        }
        bj9 bj9Var2 = (bj9) this.e.K1(150);
        if (bj9Var2 != null) {
            bj9Var2.a(z);
        }
        this.n = z;
        g0();
    }

    public final void m0(boolean z, boolean z2) {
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
        i06 i06Var = new i06(3, true, true);
        this.J = i06Var;
        i06Var.a = this;
        i06Var.b = this;
        getNotificationCenter().b(this, v28.V);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, v28.V);
        i06 i06Var = this.J;
        if (i06Var != null) {
            i06Var.c();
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
            fb5 fb5Var = this.a;
            if (fb5Var != null) {
                fb5Var.a(getThemedColor(d7c.X5));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        i06 i06Var = this.J;
        if (i06Var != null) {
            i06Var.f = bundle.getString("path");
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        i06 i06Var = this.J;
        if (i06Var != null && (str = i06Var.f) != null) {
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
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        int i2;
        this.L.setAlpha(f);
        this.L.setScaleX(cn.V1(0.75f, 1.0f, f));
        this.L.setScaleY(cn.V1(0.75f, 1.0f, f));
        w8 w8Var = this.L;
        if (f > 0.0f) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        w8Var.setVisibility(i2);
    }

    @Override
    public final void a0() {
    }

    @Override
    public final void u0(float f, int i) {
    }
}
