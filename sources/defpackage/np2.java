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
public final class np2 extends e implements rr5, zr7, sa4 {
    public RadialProgressView E;
    public oc0 F;
    public sr5 G;
    public TLRPC.FileLocation H;
    public t8 I;
    public TLRPC.Chat J;
    public TLRPC.ChatFull K;
    public final pd[] L;
    public final lp2 M;
    public x25 a;
    public final cn0 b;
    public long c;
    public a91 d;
    public pfc e;
    public String f;
    public boolean h;
    public boolean n;
    public gd r;
    public mp2 s;
    public y81 w;
    public af0 x;
    public AnimatorSet y;

    public np2(Bundle bundle) {
        super(bundle);
        this.b = new cn0(0, this, j63.h, 320L, false);
        this.L = new pd[1];
        this.M = new lp2(this);
    }

    @Override
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        int i2;
        this.I.setAlpha(f);
        this.I.setScaleX(ol.S1(0.75f, 1.0f, f));
        this.I.setScaleY(ol.S1(0.75f, 1.0f, f));
        t8 t8Var = this.I;
        if (f > 0.0f) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        t8Var.setVisibility(i2);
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
        ol.d3(new zi1(this, photoSize2, inputFile, inputFile2, videoSize, d, str, photoSize));
    }

    public final void Z() {
        boolean z;
        if (this.h == this.n && TextUtils.equals(((vt0) this.r.b).getText().toString(), this.f)) {
            z = false;
        } else {
            z = true;
        }
        this.b.a(z, true);
    }

    public final void a0(long j) {
        yg7.s1(this.currentAccount).Y2(j, this.c, true, false, new jp2(this, (byte) 0));
    }

    public final void b0() {
        this.H = null;
        yg7.s1(this.currentAccount).z(this.c, null, null, null, null, 0.0d, null, null, null, null);
        f0(false, true);
        this.x.n(null, null, this.F, this.J);
    }

    public final void c0(bec becVar) {
        TLRPC.Chat M0;
        TLRPC.ChatPhoto chatPhoto;
        int i = becVar.d;
        if (i == 140) {
            if (!this.G.g() && (chatPhoto = (M0 = getMessagesController().M0(Long.valueOf(this.c))).photo) != null && chatPhoto.photo_big != null) {
                cr5 cr5Var = null;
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
                        cr5Var = cr5.j(this.K.chat_photo.video_sizes.get(0), this.K.chat_photo);
                    }
                }
                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, cr5Var, null, null, null, 0, this.M, null, 0L, 0L, 0L, true, null, null);
                return;
            }
            return;
        }
        boolean z = true;
        if (i == 141) {
            sr5 sr5Var = this.G;
            if (this.H == null) {
                z = false;
            }
            sr5Var.n(z, new ip2(this, (byte) 0), new h5((byte) 6), 0);
        } else if (i == 142) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.c);
            bundle.putInt("type", 1);
            rh2 rh2Var = new rh2(bundle);
            rh2Var.B0(this.K);
            presentFragment(rh2Var);
        } else if (i == 144) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("chat_id", this.c);
            bundle2.putInt("type", 0);
            rh2 rh2Var2 = new rh2(bundle2);
            rh2Var2.B0(this.K);
            presentFragment(rh2Var2);
        } else if (i == 143) {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("community_id", this.c);
            presentFragment(new yp2(bundle3));
        } else if (i == 150) {
            e0(true);
        } else if (i == 151) {
            e0(false);
        } else if (i == 145) {
            qj.r(this, false, this.J, null, false, true, true, false, new kp2(this));
        } else if (i == 146) {
            wq2.e(this.L, this, this.currentAccount, this.J);
        } else {
            Object obj = becVar.H;
            if (obj instanceof TLRPC.Chat) {
                presentFragment(bw1.ga(-((TLRPC.Chat) obj).id));
            } else if (obj instanceof TLRPC.User) {
                presentFragment(bw1.ga(((TLRPC.User) obj).id));
            }
        }
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.actionBar.setBackButtonDrawable(new de0(false));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new ep2(this, (byte) 1));
        x25 x25Var = new x25();
        this.a = x25Var;
        x25Var.a(getThemedColor(wtb.d6));
        this.actionBar.T(new im0(x25Var, x25Var, x25Var), h0e.o(this.resourceProvider), false);
        this.actionBar.R0 = true;
        a91 a91Var = new a91(this, context);
        this.d = a91Var;
        uub.h(wtb.a7, null, a91Var);
        this.F = new oc0(this.J);
        mp2 mp2Var = new mp2(context);
        this.s = mp2Var;
        mp2Var.a.g(this.J, this.F);
        this.x = this.s.a;
        String l = uh3.l(this.J);
        this.f = l;
        rtb rtbVar = this.resourceProvider;
        gd gdVar = new gd(context, (byte) 15);
        vt0 vt0Var = new vt0(context, (byte) 2);
        gdVar.b = vt0Var;
        uub.X(vt0Var, wtb.G6, rtbVar);
        uub.G(vt0Var, wtb.Xc, rtbVar);
        uub.D(vt0Var, wtb.H6, rtbVar);
        vt0Var.setTextSize(1, 16.0f);
        vt0Var.setMaxLines(Integer.MAX_VALUE);
        vt0Var.setBackground(null);
        vt0Var.setImeOptions(vt0Var.getImeOptions() | 268435456);
        vt0Var.setInputType(vt0Var.getInputType() | 16384);
        vt0Var.setPadding(ol.M(4.0f), ol.M(10.0f), ol.M(4.0f), ol.M(11.0f));
        vt0Var.setMinHeight(ol.M(50.0f));
        if (of6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        gdVar.addView(vt0Var, sye.d(-1, -2.0f, i | 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.r = gdVar;
        vt0Var.setText(l);
        ((vt0) this.r.b).setSelection(l.length());
        ((vt0) this.r.b).addTextChangedListener(new b7(this, (byte) 15));
        t8 t8Var = new t8(this, context);
        this.I = t8Var;
        uub.X(t8Var, wtb.Ji, getResourceProvider());
        this.I.setText(of6.M0(2131745661, null));
        this.I.setTypeface(ol.o());
        this.I.setTextSize(1, 14.0f);
        this.I.setGravity(17);
        this.I.setVisibility(8);
        this.I.setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
        this.I.setOnClickListener(new r91(this, (byte) 17));
        d5f.a(this.I);
        this.actionBar.addView(this.I, sye.d(-2, 56.0f, 85, 0.0f, 0.0f, 12.0f, 0.0f));
        y81 y81Var = new y81(this, context);
        this.w = y81Var;
        this.s.addView(y81Var, sye.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.E = radialProgressView;
        radialProgressView.setSize(ol.M(30.0f));
        this.E.setProgressColor(-1);
        this.E.setNoProgress(false);
        this.s.addView(this.E, sye.d(64, 64.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
        f0(false, false);
        pfc pfcVar = new pfc(this, new jp2(this, (byte) 1), new kp2(this), new kp2(this));
        this.e = pfcVar;
        pfcVar.setClipToPadding(false);
        pfc pfcVar2 = this.e;
        kfc kfcVar = pfcVar2.g3;
        kfcVar.r = false;
        kfcVar.s = true;
        pfcVar2.y1();
        this.actionBar.setBackground(null);
        this.d.addView(this.e, sye.c(-1.0f, -1));
        this.d.addView(this.actionBar, sye.e(-1, -2, 48));
        a91 a91Var2 = this.d;
        kp2 kp2Var = new kp2(this);
        WeakHashMap weakHashMap = jnc.a;
        bnc.i(a91Var2, kp2Var);
        a91 a91Var3 = this.d;
        this.fragmentView = a91Var3;
        return a91Var3;
    }

    @Override
    public final boolean d() {
        return true;
    }

    public final boolean d0(bec becVar, View view) {
        long j;
        boolean v;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        Object obj = becVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            j = -chat.id;
            boolean V = ne2.V(chat);
            TLRPC.Chat chat2 = this.J;
            if (chat2 != null && (chat.creator || ne2.y(27, chat2))) {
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
                v = lhc.v(user);
                TLRPC.Chat chat3 = this.J;
                if (chat3 != null && ((user.bot && user.bot_can_edit) || ne2.y(27, chat3))) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = false;
            }
            return false;
        }
        boolean z4 = z;
        int b = wq2.b(this.currentAccount, j);
        if (b != 1 && b != 2) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z4 || z3) {
            by5 I = by5.I(this.d, null, view);
            if (v) {
                i = 2131751867;
            } else if (z2) {
                i = 2131751866;
            } else {
                i = 2131751865;
            }
            I.l(2131232430, of6.M0(i, null), new hp2(this, j, (byte) 1), z3);
            I.m(2131232095, new dn1(this, v, z2, j, (byte) 1), of6.M0(2131751872, null), z4, true);
            I.Z(this.e.Z0(view, true));
            I.c0();
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.T) {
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
        q79 q79Var = (q79) this.e.I1(151);
        if (q79Var != null) {
            q79Var.a(!z);
        }
        q79 q79Var2 = (q79) this.e.I1(150);
        if (q79Var2 != null) {
            q79Var2.a(z);
        }
        this.n = z;
        Z();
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
    public final hi8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return ((vt0) this.r.b).getText().toString();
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
        sr5 sr5Var = new sr5(3, true, true);
        this.G = sr5Var;
        sr5Var.a = this;
        sr5Var.b = this;
        getNotificationCenter().b(this, ds7.T);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ds7.T);
        sr5 sr5Var = this.G;
        if (sr5Var != null) {
            sr5Var.c();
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
            x25 x25Var = this.a;
            if (x25Var != null) {
                x25Var.a(getThemedColor(wtb.d6));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        sr5 sr5Var = this.G;
        if (sr5Var != null) {
            sr5Var.f = bundle.getString("path");
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        sr5 sr5Var = this.G;
        if (sr5Var != null && (str = sr5Var.f) != null) {
            bundle.putString("path", str);
        }
        gd gdVar = this.r;
        if (gdVar != null) {
            String obj = ((vt0) gdVar.b).getText().toString();
            if (!obj.isEmpty()) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void U() {
    }

    @Override
    public final void G(float f, int i) {
    }
}
