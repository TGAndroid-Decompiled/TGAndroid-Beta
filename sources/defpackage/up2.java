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
public final class up2 extends e implements pu5, ax7, lc4 {
    public RadialProgressView H;
    public sd0 I;
    public qu5 J;
    public TLRPC.FileLocation K;
    public u8 L;
    public bxb M;
    public dxb N;
    public final ze[] O;
    public final sp2 P;
    public a75 a;
    public final fo0 b;
    public long c;
    public v91 d;
    public l8f e;
    public String f;
    public boolean h;
    public boolean n;
    public ie r;
    public tp2 s;
    public u91 w;
    public cg0 x;
    public AnimatorSet y;

    public up2(Bundle bundle) {
        super(bundle);
        this.b = new fo0(0, this, i63.h, 320L, false);
        this.O = new ze[1];
        this.P = new sp2(this);
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        int i2;
        this.L.setAlpha(f);
        this.L.setScaleX(nm.V1(0.75f, 1.0f, f));
        this.L.setScaleY(nm.V1(0.75f, 1.0f, f));
        u8 u8Var = this.L;
        if (f > 0.0f) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        u8Var.setVisibility(i2);
    }

    @Override
    public final void N(float f) {
        RadialProgressView radialProgressView = this.H;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override
    public final void W(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.H;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.actionBar.setBackButtonDrawable(new ff0(false));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new gi2(this, (byte) 2));
        a75 a75Var = new a75();
        this.a = a75Var;
        a75Var.a(getThemedColor(yle.X5));
        this.actionBar.U(new kn0(a75Var, a75Var, a75Var), awg.p(this.resourceProvider), false);
        this.actionBar.U0 = true;
        v91 v91Var = new v91(this, context);
        this.d = v91Var;
        ane.h(yle.U6, null, v91Var);
        this.I = new sd0(this.M);
        tp2 tp2Var = new tp2(context);
        this.s = tp2Var;
        tp2Var.a.g(this.M, this.I);
        this.x = this.s.a;
        String l = gj3.l(this.M);
        this.f = l;
        ule uleVar = this.resourceProvider;
        ie ieVar = new ie(context, (byte) 16);
        int i = 3;
        wc wcVar = new wc(context, (byte) 3);
        ieVar.b = wcVar;
        ane.X(wcVar, yle.A6, uleVar);
        ane.G(wcVar, yle.Rc, uleVar);
        ane.D(wcVar, yle.B6, uleVar);
        wcVar.setTextSize(1, 16.0f);
        wcVar.setMaxLines(Integer.MAX_VALUE);
        wcVar.setBackground(null);
        wcVar.setImeOptions(wcVar.getImeOptions() | 268435456);
        wcVar.setInputType(wcVar.getInputType() | 16384);
        wcVar.setPadding(nm.M(4.0f), nm.M(10.0f), nm.M(4.0f), nm.M(11.0f));
        wcVar.setMinHeight(nm.M(50.0f));
        if (fj6.a0) {
            i = 5;
        }
        ieVar.addView(wcVar, euh.d(-1, -2.0f, i | 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.r = ieVar;
        wcVar.setText(l);
        ((wc) this.r.b).setSelection(l.length());
        ((wc) this.r.b).addTextChangedListener(new u(this, (byte) 18));
        u8 u8Var = new u8(this, context);
        this.L = u8Var;
        ane.X(u8Var, yle.Bi, getResourceProvider());
        this.L.setText(fj6.M0(2131745475, null));
        this.L.setTypeface(nm.o());
        this.L.setTextSize(1, 14.0f);
        this.L.setGravity(17);
        this.L.setVisibility(8);
        this.L.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        this.L.setOnClickListener(new p81(this, (byte) 19));
        u0i.a(this.L);
        this.actionBar.addView(this.L, euh.d(-2, 56.0f, 85, 0.0f, 0.0f, 12.0f, 0.0f));
        u91 u91Var = new u91(this, context);
        this.w = u91Var;
        this.s.addView(u91Var, euh.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.H = radialProgressView;
        radialProgressView.setSize(nm.M(30.0f));
        this.H.setProgressColor(-1);
        this.H.setNoProgress(false);
        this.s.addView(this.H, euh.d(64, 64.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
        n0(false, false);
        l8f l8fVar = new l8f(this, new qp2(this, (byte) 1), new rp2(this), new rp2(this));
        this.e = l8fVar;
        l8fVar.setClipToPadding(false);
        l8f l8fVar2 = this.e;
        f8f f8fVar = l8fVar2.j3;
        f8fVar.r = false;
        f8fVar.s = true;
        l8fVar2.z1();
        this.actionBar.setBackground(null);
        this.d.addView(this.e, euh.c(-1.0f, -1));
        this.d.addView(this.actionBar, euh.e(-1, -2, 48));
        v91 v91Var2 = this.d;
        rp2 rp2Var = new rp2(this);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(v91Var2, rp2Var);
        v91 v91Var3 = this.d;
        this.fragmentView = v91Var3;
        return v91Var3;
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.V) {
            dxb dxbVar = (dxb) objArr[0];
            if (dxbVar.id == this.c) {
                this.N = dxbVar;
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
    public final gn8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return ((wc) this.r.b).getText().toString();
    }

    public final void h0() {
        boolean z;
        if (this.h == this.n && TextUtils.equals(((wc) this.r.b).getText().toString(), this.f)) {
            z = false;
        } else {
            z = true;
        }
        this.b.a(z, true);
    }

    public final void i0(long j) {
        mk7.w1(this.currentAccount).b3(j, this.c, true, false, new qp2(this, (byte) 0));
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        this.K = null;
        mk7.w1(this.currentAccount).z(this.c, null, null, null, null, 0.0d, null, null, null, null);
        n0(false, true);
        this.x.m(null, null, this.I, this.M);
    }

    public final void k0(v6f v6fVar) {
        bxb O0;
        TLRPC.ChatPhoto chatPhoto;
        int i = v6fVar.d;
        if (i == 140) {
            if (!this.J.g() && (chatPhoto = (O0 = getMessagesController().O0(Long.valueOf(this.c))).photo) != null && chatPhoto.photo_big != null) {
                au5 au5Var = null;
                PhotoViewer.s0().U1(null, this, null);
                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                int i2 = chatPhoto2.dc_id;
                if (i2 != 0) {
                    chatPhoto2.photo_big.dc_id = i2;
                }
                dxb dxbVar = this.N;
                if (dxbVar != null) {
                    TLRPC.Photo photo = dxbVar.chat_photo;
                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                        au5Var = au5.j(this.N.chat_photo.video_sizes.get(0), this.N.chat_photo);
                    }
                }
                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, this.P, null, 0L, 0L, 0L, true, null, null);
                return;
            }
            return;
        }
        boolean z = true;
        if (i == 141) {
            qu5 qu5Var = this.J;
            if (this.K == null) {
                z = false;
            }
            qu5Var.n(z, new pp2(this, (byte) 0), new h5((byte) 6), 0);
        } else if (i == 142) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.c);
            bundle.putInt("type", 1);
            vh2 vh2Var = new vh2(bundle);
            vh2Var.J0(this.N);
            presentFragment(vh2Var);
        } else if (i == 144) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("chat_id", this.c);
            bundle2.putInt("type", 0);
            vh2 vh2Var2 = new vh2(bundle2);
            vh2Var2.J0(this.N);
            presentFragment(vh2Var2);
        } else if (i == 143) {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("community_id", this.c);
            presentFragment(new gq2(bundle3));
        } else if (i == 150) {
            m0(true);
        } else if (i == 151) {
            m0(false);
        } else if (i == 145) {
            qk.r(this, false, this.M, null, false, true, true, false, new rp2(this));
        } else if (i == 146) {
            dr2.e(this.O, this, this.currentAccount, this.M);
        } else {
            Object obj = v6fVar.H;
            if (obj instanceof bxb) {
                presentFragment(yv1.ra(-((bxb) obj).id));
            } else if (obj instanceof k2d) {
                presentFragment(yv1.ra(((k2d) obj).id));
            }
        }
    }

    public final boolean l0(v6f v6fVar, View view) {
        long j;
        boolean v;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        Object obj = v6fVar.H;
        if (obj instanceof bxb) {
            bxb bxbVar = (bxb) obj;
            j = -bxbVar.id;
            boolean V = qe2.V(bxbVar);
            bxb bxbVar2 = this.M;
            if (bxbVar2 != null && (bxbVar.creator || qe2.y(27, bxbVar2))) {
                z = true;
            } else {
                z = false;
            }
            z2 = V;
            v = false;
        } else {
            if (obj instanceof k2d) {
                k2d k2dVar = (k2d) obj;
                j = k2dVar.id;
                v = faf.v(k2dVar);
                bxb bxbVar3 = this.M;
                if (bxbVar3 != null && ((k2dVar.bot && k2dVar.bot_can_edit) || qe2.y(27, bxbVar3))) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = false;
            }
            return false;
        }
        boolean z4 = z;
        int b = dr2.b(this.currentAccount, j);
        if (b != 1 && b != 2) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z4 || z3) {
            h16 I = h16.I(this.d, null, view);
            if (v) {
                i = 2131751833;
            } else if (z2) {
                i = 2131751832;
            } else {
                i = 2131751831;
            }
            I.l(2131232437, fj6.M0(i, null), new op2(this, j, (byte) 1), z3);
            I.m(2131232102, new on1(this, v, z2, j, (byte) 1), fj6.M0(2131751838, null), z4, true);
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
        oc9 oc9Var = (oc9) this.e.K1(151);
        if (oc9Var != null) {
            oc9Var.a(!z);
        }
        oc9 oc9Var2 = (oc9) this.e.K1(150);
        if (oc9Var2 != null) {
            oc9Var2.a(z);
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
            this.y.addListener(new y7(this, z, (byte) 22));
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
        bxb O0 = getMessagesController().O0(Long.valueOf(this.c));
        this.M = O0;
        if (O0 != null && ((tL_chatBannedRights = O0.default_banned_rights) == null || !tL_chatBannedRights.manage_linked_peers)) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        this.n = z;
        this.N = getMessagesController().P0(this.c);
        qu5 qu5Var = new qu5(3, true, true);
        this.J = qu5Var;
        qu5Var.a = this;
        qu5Var.b = this;
        getNotificationCenter().b(this, ex7.V);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ex7.V);
        qu5 qu5Var = this.J;
        if (qu5Var != null) {
            qu5Var.c();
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
            a75 a75Var = this.a;
            if (a75Var != null) {
                a75Var.a(getThemedColor(yle.X5));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void p(g6c g6cVar, g6c g6cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        nm.h3(new lj1(this, photoSize2, g6cVar, g6cVar2, videoSize, d, str, photoSize));
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        qu5 qu5Var = this.J;
        if (qu5Var != null) {
            qu5Var.f = bundle.getString("path");
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        qu5 qu5Var = this.J;
        if (qu5Var != null && (str = qu5Var.f) != null) {
            bundle.putString("path", str);
        }
        ie ieVar = this.r;
        if (ieVar != null) {
            String obj = ((wc) ieVar.b).getText().toString();
            if (!obj.isEmpty()) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override
    public final void c0() {
    }

    @Override
    public final void V(float f, int i) {
    }
}
