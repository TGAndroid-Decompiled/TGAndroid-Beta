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
public final class tp2 extends e implements nu5, uv7, kc4 {
    public RadialProgressView H;
    public sd0 I;
    public ou5 J;
    public TLRPC.FileLocation K;
    public u8 L;
    public tub M;
    public vub N;
    public final ze[] O;
    public final rp2 P;
    public z65 a;
    public final fo0 b;
    public long c;
    public u91 d;
    public t4f e;
    public String f;
    public boolean h;
    public boolean n;
    public ie r;
    public sp2 s;
    public t91 w;
    public cg0 x;
    public AnimatorSet y;

    public tp2(Bundle bundle) {
        super(bundle);
        this.b = new fo0(0, this, h63.h, 320L, false);
        this.O = new ze[1];
        this.P = new rp2(this);
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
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
    public final void V(boolean z, boolean z2) {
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
        this.actionBar.setActionBarMenuOnItemClick(new fi2(this, (byte) 2));
        z65 z65Var = new z65();
        this.a = z65Var;
        z65Var.a(getThemedColor(aje.X5));
        this.actionBar.U(new kn0(z65Var, z65Var, z65Var), ksg.p(this.resourceProvider), false);
        this.actionBar.U0 = true;
        u91 u91Var = new u91(this, context);
        this.d = u91Var;
        cke.h(aje.U6, null, u91Var);
        this.I = new sd0(this.M);
        sp2 sp2Var = new sp2(context);
        this.s = sp2Var;
        sp2Var.a.g(this.M, this.I);
        this.x = this.s.a;
        String l = fj3.l(this.M);
        this.f = l;
        wie wieVar = this.resourceProvider;
        ie ieVar = new ie(context, (byte) 16);
        int i = 3;
        wc wcVar = new wc(context, (byte) 3);
        ieVar.b = wcVar;
        cke.X(wcVar, aje.A6, wieVar);
        cke.G(wcVar, aje.Rc, wieVar);
        cke.D(wcVar, aje.B6, wieVar);
        wcVar.setTextSize(1, 16.0f);
        wcVar.setMaxLines(Integer.MAX_VALUE);
        wcVar.setBackground(null);
        wcVar.setImeOptions(wcVar.getImeOptions() | 268435456);
        wcVar.setInputType(wcVar.getInputType() | 16384);
        wcVar.setPadding(nm.M(4.0f), nm.M(10.0f), nm.M(4.0f), nm.M(11.0f));
        wcVar.setMinHeight(nm.M(50.0f));
        if (ki6.a0) {
            i = 5;
        }
        ieVar.addView(wcVar, nqh.d(-1, -2.0f, i | 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.r = ieVar;
        wcVar.setText(l);
        ((wc) this.r.b).setSelection(l.length());
        ((wc) this.r.b).addTextChangedListener(new u(this, (byte) 18));
        u8 u8Var = new u8(this, context);
        this.L = u8Var;
        cke.X(u8Var, aje.Bi, getResourceProvider());
        this.L.setText(ki6.M0(2131745508, null));
        this.L.setTypeface(nm.o());
        this.L.setTextSize(1, 14.0f);
        this.L.setGravity(17);
        this.L.setVisibility(8);
        this.L.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        this.L.setOnClickListener(new o81(this, (byte) 19));
        cxh.a(this.L);
        this.actionBar.addView(this.L, nqh.d(-2, 56.0f, 85, 0.0f, 0.0f, 12.0f, 0.0f));
        t91 t91Var = new t91(this, context);
        this.w = t91Var;
        this.s.addView(t91Var, nqh.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.H = radialProgressView;
        radialProgressView.setSize(nm.M(30.0f));
        this.H.setProgressColor(-1);
        this.H.setNoProgress(false);
        this.s.addView(this.H, nqh.d(64, 64.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
        n0(false, false);
        t4f t4fVar = new t4f(this, new pp2(this, (byte) 1), new qp2(this), new qp2(this));
        this.e = t4fVar;
        t4fVar.setClipToPadding(false);
        t4f t4fVar2 = this.e;
        o4f o4fVar = t4fVar2.j3;
        o4fVar.r = false;
        o4fVar.s = true;
        t4fVar2.z1();
        this.actionBar.setBackground(null);
        this.d.addView(this.e, nqh.c(-1.0f, -1));
        this.d.addView(this.actionBar, nqh.e(-1, -2, 48));
        u91 u91Var2 = this.d;
        qp2 qp2Var = new qp2(this);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(u91Var2, qp2Var);
        u91 u91Var3 = this.d;
        this.fragmentView = u91Var3;
        return u91Var3;
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.V) {
            vub vubVar = (vub) objArr[0];
            if (vubVar.id == this.c) {
                this.N = vubVar;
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
    public final ol8 getCloseIntoObject() {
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
        gj7.w1(this.currentAccount).d3(j, this.c, true, false, new pp2(this, (byte) 0));
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        this.K = null;
        gj7.w1(this.currentAccount).z(this.c, null, null, null, null, 0.0d, null, null, null, null);
        n0(false, true);
        this.x.m(null, null, this.I, this.M);
    }

    public final void k0(d3f d3fVar) {
        tub O0;
        TLRPC.ChatPhoto chatPhoto;
        int i = d3fVar.d;
        if (i == 140) {
            if (!this.J.g() && (chatPhoto = (O0 = getMessagesController().O0(Long.valueOf(this.c))).photo) != null && chatPhoto.photo_big != null) {
                yt5 yt5Var = null;
                PhotoViewer.s0().U1(null, this, null);
                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                int i2 = chatPhoto2.dc_id;
                if (i2 != 0) {
                    chatPhoto2.photo_big.dc_id = i2;
                }
                vub vubVar = this.N;
                if (vubVar != null) {
                    TLRPC.Photo photo = vubVar.chat_photo;
                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                        yt5Var = yt5.j(this.N.chat_photo.video_sizes.get(0), this.N.chat_photo);
                    }
                }
                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, this.P, null, 0L, 0L, 0L, true, null, null);
                return;
            }
            return;
        }
        boolean z = true;
        if (i == 141) {
            ou5 ou5Var = this.J;
            if (this.K == null) {
                z = false;
            }
            ou5Var.n(z, new op2(this, (byte) 0), new h5((byte) 6), 0);
        } else if (i == 142) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.c);
            bundle.putInt("type", 1);
            uh2 uh2Var = new uh2(bundle);
            uh2Var.J0(this.N);
            presentFragment(uh2Var);
        } else if (i == 144) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("chat_id", this.c);
            bundle2.putInt("type", 0);
            uh2 uh2Var2 = new uh2(bundle2);
            uh2Var2.J0(this.N);
            presentFragment(uh2Var2);
        } else if (i == 143) {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("community_id", this.c);
            presentFragment(new fq2(bundle3));
        } else if (i == 150) {
            m0(true);
        } else if (i == 151) {
            m0(false);
        } else if (i == 145) {
            qk.r(this, false, this.M, null, false, true, true, false, new qp2(this));
        } else if (i == 146) {
            cr2.e(this.O, this, this.currentAccount, this.M);
        } else {
            Object obj = d3fVar.H;
            if (obj instanceof tub) {
                presentFragment(yv1.ra(-((tub) obj).id));
            } else if (obj instanceof qzc) {
                presentFragment(yv1.ra(((qzc) obj).id));
            }
        }
    }

    public final boolean l0(d3f d3fVar, View view) {
        long j;
        boolean v;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        Object obj = d3fVar.H;
        if (obj instanceof tub) {
            tub tubVar = (tub) obj;
            j = -tubVar.id;
            boolean V = pe2.V(tubVar);
            tub tubVar2 = this.M;
            if (tubVar2 != null && (tubVar.creator || pe2.y(27, tubVar2))) {
                z = true;
            } else {
                z = false;
            }
            z2 = V;
            v = false;
        } else {
            if (obj instanceof qzc) {
                qzc qzcVar = (qzc) obj;
                j = qzcVar.id;
                v = n6f.v(qzcVar);
                tub tubVar3 = this.M;
                if (tubVar3 != null && ((qzcVar.bot && qzcVar.bot_can_edit) || pe2.y(27, tubVar3))) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = false;
            }
            return false;
        }
        boolean z4 = z;
        int b = cr2.b(this.currentAccount, j);
        if (b != 1 && b != 2) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z4 || z3) {
            g16 I = g16.I(this.d, null, view);
            if (v) {
                i = 2131751833;
            } else if (z2) {
                i = 2131751832;
            } else {
                i = 2131751831;
            }
            I.l(2131232437, ki6.M0(i, null), new np2(this, j, (byte) 1), z3);
            I.m(2131232102, new nn1(this, v, z2, j, (byte) 1), ki6.M0(2131751838, null), z4, true);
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
        va9 va9Var = (va9) this.e.K1(151);
        if (va9Var != null) {
            va9Var.a(!z);
        }
        va9 va9Var2 = (va9) this.e.K1(150);
        if (va9Var2 != null) {
            va9Var2.a(z);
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
        tub O0 = getMessagesController().O0(Long.valueOf(this.c));
        this.M = O0;
        if (O0 != null && ((tL_chatBannedRights = O0.default_banned_rights) == null || !tL_chatBannedRights.manage_linked_peers)) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        this.n = z;
        this.N = getMessagesController().P0(this.c);
        ou5 ou5Var = new ou5(3, true, true);
        this.J = ou5Var;
        ou5Var.a = this;
        ou5Var.b = this;
        getNotificationCenter().b(this, yv7.V);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, yv7.V);
        ou5 ou5Var = this.J;
        if (ou5Var != null) {
            ou5Var.c();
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
            z65 z65Var = this.a;
            if (z65Var != null) {
                z65Var.a(getThemedColor(aje.X5));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void p(p3c p3cVar, p3c p3cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        nm.h3(new kj1(this, photoSize2, p3cVar, p3cVar2, videoSize, d, str, photoSize));
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        ou5 ou5Var = this.J;
        if (ou5Var != null) {
            ou5Var.f = bundle.getString("path");
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        ou5 ou5Var = this.J;
        if (ou5Var != null && (str = ou5Var.f) != null) {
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
    public final void a0(float f, int i) {
    }
}
