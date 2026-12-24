package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_setEmojiStickers;
import org.telegram.tlgen.TLMethod_channels_setStickers;
import org.telegram.ui.ActionBar.e;
public final class kk5 extends e implements tw7 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public kxa M;
    public boolean N;
    public final boolean O;
    public hk5 P;
    public FrameLayout a;
    public teb b;
    public po4 c;
    public bi9 d;
    public ik5 e;
    public jk5 f;
    public cc6 h;
    public int n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public TLRPC.ChatFull w;
    public final long x;
    public int y;

    public kk5(long j, int i) {
        super(null);
        this.n = -1;
        this.x = j;
        this.O = true;
    }

    public static int a0(kk5 kk5Var) {
        return kk5Var.currentAccount;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.Di));
        hashSet.add(Integer.valueOf(p0c.Ei));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.V6));
        hashSet.add(Integer.valueOf(p0c.C6));
        hashSet.add(Integer.valueOf(p0c.D6));
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        dxa dxaVar = this.simpleActionBar;
        if (this.O) {
            i = 2131749115;
        } else {
            i = 2131749069;
        }
        dxaVar.setTitle(wi6.M0(i, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 27));
        kxa a = this.simpleActionBar.D().a(0, 2131232516);
        this.M = a;
        a.N();
        a.E0 = new y20(this, (byte) 12);
        this.M.setSearchFieldHint(wi6.M0(2131745426, null));
        this.e = new ik5(this, context);
        this.f = new jk5(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        bi9 bi9Var = new bi9(context, null);
        this.d = bi9Var;
        bi9Var.z1();
        this.d.setSectionsDrawBackground(true);
        qe3 qe3Var = new qe3();
        qe3Var.n(200L);
        qe3Var.m = true;
        this.d.setItemAnimator(qe3Var);
        cc6 cc6Var = new cc6();
        this.h = cc6Var;
        cc6Var.i1(1);
        this.d.setLayoutManager(this.h);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.a = frameLayout2;
        r1c.h(p0c.X5, null, frameLayout2);
        po4 po4Var = new po4(context, getResourceProvider());
        this.c = po4Var;
        po4Var.setViewType(19);
        this.c.setIsSingleCell(true);
        this.c.setItemsCount((int) Math.ceil(bm.q.y / bm.O(58.0f)));
        this.a.addView(this.c, o6f.c(-1.0f, -1));
        teb tebVar = new teb(context, this.c, 1, null);
        this.b = tebVar;
        on9.b(tebVar);
        this.a.addView(this.b);
        this.a.setVisibility(8);
        this.d.setEmptyView(this.a);
        frameLayout.addView(this.d, o6f.c(-1.0f, -1));
        frameLayout.addView(this.a);
        this.d.setAdapter(this.e);
        this.d.setOnItemClickListener(new wk4(this, (byte) 5));
        this.d.setOnScrollListener(new zq2(this, (byte) 21));
        return this.fragmentView;
    }

    public final TLRPC.StickerSet d0(TLRPC.ChatFull chatFull) {
        if (chatFull == null) {
            return null;
        }
        if (this.O) {
            return chatFull.emojiset;
        }
        return chatFull.stickerset;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.z0) {
            if (((Integer) objArr[0]).intValue() == e0()) {
                l0(true);
            }
        } else if (i == xw7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.x) {
                if (this.w == null && d0(chatFull) != null) {
                    this.r = uz6.e0(this.currentAccount).b0(d0(chatFull));
                }
                this.w = chatFull;
                l0(true);
            }
        } else if (i == xw7.D0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (d0(this.w) != null && d0(this.w).id == longValue) {
                l0(true);
            }
        }
    }

    public final int e0() {
        if (this.O) {
            return 5;
        }
        return 0;
    }

    public final void f0(int i, View view) {
        if (getParentActivity() != null) {
            if (this.N) {
                if (i > this.f.d.size()) {
                    boolean a = ((lfb) view).a();
                    jk5 jk5Var = this.f;
                    h0((TLRPC.TL_messages_stickerSet) jk5Var.e.get((i - jk5Var.d.size()) - 1), a, false);
                    return;
                } else if (i != this.f.d.size()) {
                    h0((TLRPC.TL_messages_stickerSet) this.f.d.get(i), ((lfb) view).a(), true);
                    return;
                } else {
                    return;
                }
            }
            if (i >= this.F && i < this.G) {
                h0((TLRPC.TL_messages_stickerSet) uz6.e0(this.currentAccount).u0(e0()).get(i - this.F), ((lfb) view).a(), false);
            }
            if (i == this.K) {
                h0(this.r, true, false);
            }
        }
    }

    public final void g0(TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.r;
            boolean z = this.O;
            if (tL_messages_stickerSet == null) {
                TLRPC.ChatFull chatFull = this.w;
                if (z) {
                    chatFull.emojiset = null;
                } else {
                    chatFull.stickerset = null;
                }
            } else {
                TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                TLRPC.ChatFull chatFull2 = this.w;
                if (z) {
                    chatFull2.emojiset = stickerSet;
                } else {
                    chatFull2.stickerset = stickerSet;
                }
                uz6 e0 = uz6.e0(this.currentAccount);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = this.r;
                e0.N.k(tL_messages_stickerSet2.set.id, tL_messages_stickerSet2);
            }
            m0();
            TLRPC.ChatFull chatFull3 = this.w;
            if (z) {
                TLRPC.StickerSet stickerSet2 = chatFull3.emojiset;
                int i = chatFull3.flags2;
                if (stickerSet2 != null) {
                    chatFull3.flags2 = i | 1024;
                } else {
                    chatFull3.flags2 = i & (-1025);
                }
            } else {
                TLRPC.StickerSet stickerSet3 = chatFull3.stickerset;
                int i2 = chatFull3.flags;
                if (stickerSet3 == null) {
                    chatFull3.flags = i2 | 256;
                } else {
                    chatFull3.flags = i2 & (-257);
                }
            }
            en7.a0(this.currentAccount).S1(this.w, false);
            xw7.f(this.currentAccount).k(xw7.V, this.w, 0, Boolean.TRUE, Boolean.FALSE);
            xw7.f(this.currentAccount).k(xw7.w3, Long.valueOf(this.w.id), Boolean.valueOf(z));
            finishFragment();
        } else if (getParentActivity() != null) {
            Activity parentActivity = getParentActivity();
            Toast.makeText(parentActivity, wi6.M0(2131751061, null) + "\n" + tL_error.text, 0).show();
        }
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void h0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z, boolean z2) {
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
        if (z2) {
            TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName2 = new TLRPC.TL_inputStickerSetShortName();
            tL_inputStickerSetShortName2.short_name = tL_messages_stickerSet.set.short_name;
            tL_inputStickerSetShortName = tL_inputStickerSetShortName2;
        } else {
            tL_inputStickerSetShortName = null;
        }
        Activity parentActivity = getParentActivity();
        if (!z2) {
            tL_messages_stickerSet2 = tL_messages_stickerSet;
        } else {
            tL_messages_stickerSet2 = null;
        }
        ngb ngbVar = new ngb(parentActivity, this, tL_inputStickerSetShortName, tL_messages_stickerSet2, null, null);
        ngbVar.T1 = new fk5(this, z, tL_messages_stickerSet);
        ngbVar.P0();
        bm.x1(getParentActivity().getCurrentFocus());
        ngbVar.show();
    }

    public final void i0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        int i = this.n;
        if (tL_messages_stickerSet == null) {
            if (this.r != null) {
                xu2.u(null, 2131749050, j41.b0(this), 2131624000, 36);
            }
            this.r = null;
            this.s = true;
        } else {
            this.r = tL_messages_stickerSet;
            this.s = false;
            xu2.u(null, 2131749050, j41.b0(this), 2131624000, 36);
        }
        m0();
        k0(this.r, false);
        if (i != -1) {
            if (!this.N) {
                for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                    View childAt = this.d.getChildAt(i2);
                    if (this.d.W(childAt).b() == this.F + i) {
                        ((lfb) childAt).b(false, true);
                        break;
                    }
                }
            }
            this.e.g(this.F + i);
        }
        if (this.n != -1) {
            if (!this.N) {
                for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
                    View childAt2 = this.d.getChildAt(i3);
                    if (this.d.W(childAt2).b() == this.F + this.n) {
                        ((lfb) childAt2).b(true, true);
                        return;
                    }
                }
            }
            this.e.g(this.F + this.n);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(TLRPC.ChatFull chatFull) {
        this.w = chatFull;
        if (d0(chatFull) != null) {
            this.r = uz6.e0(this.currentAccount).b0(d0(this.w));
        }
    }

    public final void k0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z) {
        boolean z2;
        if (!this.O) {
            return;
        }
        int i = this.K;
        boolean z3 = true;
        if (tL_messages_stickerSet != null) {
            if (i == -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.r = tL_messages_stickerSet;
            l0(false);
            ik5 ik5Var = this.e;
            int i2 = this.K;
            if (z2) {
                ik5Var.i(i2);
            } else {
                ik5Var.g(i2);
            }
            if (z) {
                this.e.g(this.J);
            }
            hk5 hk5Var = this.P;
            hk5Var.b = true;
            hk5Var.invalidate();
            return;
        }
        if (i <= 0) {
            z3 = false;
        }
        this.r = null;
        if (z3) {
            this.e.s(i);
            if (z) {
                this.e.g(this.J);
            }
        }
        l0(false);
        hk5 hk5Var2 = this.P;
        hk5Var2.b = false;
        hk5Var2.invalidate();
    }

    public final void l0(boolean z) {
        ik5 ik5Var;
        this.I = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.H = 0;
        if (this.O) {
            this.I = 0;
            int i = 2;
            this.H = 2;
            this.J = 1;
            if (this.r != null) {
                this.H = 3;
                this.K = 2;
                i = 3;
            }
            this.H = i + 1;
            this.L = i;
        }
        ArrayList u0 = uz6.e0(this.currentAccount).u0(e0());
        if (!u0.isEmpty()) {
            int i2 = this.H;
            int i3 = i2 + 1;
            this.H = i3;
            this.E = i2;
            this.F = i3;
            this.G = u0.size() + i3;
            this.H = u0.size() + this.H;
        } else {
            this.E = -1;
            this.F = -1;
            this.G = -1;
        }
        int i4 = this.H;
        this.H = i4 + 1;
        this.y = i4;
        m0();
        if (z && (ik5Var = this.e) != null) {
            ik5Var.f();
        }
    }

    public final void m0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kk5.m0():void");
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        uz6.e0(this.currentAccount).E(e0());
        xw7.f(this.currentAccount).b(this, xw7.z0);
        xw7.f(this.currentAccount).b(this, xw7.V);
        xw7.f(this.currentAccount).b(this, xw7.D0);
        l0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        TLRPC.ChatFull chatFull;
        TLMethod_channels_setStickers tLMethod_channels_setStickers;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        super.onFragmentDestroy();
        xw7.f(this.currentAccount).n(this, xw7.z0);
        xw7.f(this.currentAccount).n(this, xw7.V);
        xw7.f(this.currentAccount).n(this, xw7.D0);
        if ((this.r != null || this.s) && (chatFull = this.w) != null) {
            if (d0(chatFull) == null || (tL_messages_stickerSet = this.r) == null || tL_messages_stickerSet.set.id != d0(this.w).id) {
                if (d0(this.w) != null || this.r != null) {
                    boolean z = this.O;
                    long j = this.x;
                    if (z) {
                        TLMethod_channels_setEmojiStickers tLMethod_channels_setEmojiStickers = new TLMethod_channels_setEmojiStickers();
                        tLMethod_channels_setEmojiStickers.channel = pk7.u1(this.currentAccount).h1(j);
                        if (this.s) {
                            tLMethod_channels_setEmojiStickers.stickerset = new TLRPC.TL_inputStickerSetEmpty();
                            tLMethod_channels_setStickers = tLMethod_channels_setEmojiStickers;
                        } else {
                            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                            tLMethod_channels_setEmojiStickers.stickerset = tL_inputStickerSetID;
                            TLRPC.StickerSet stickerSet = this.r.set;
                            tL_inputStickerSetID.id = stickerSet.id;
                            tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                            tLMethod_channels_setStickers = tLMethod_channels_setEmojiStickers;
                        }
                    } else {
                        TLMethod_channels_setStickers tLMethod_channels_setStickers2 = new TLMethod_channels_setStickers();
                        tLMethod_channels_setStickers2.channel = pk7.u1(this.currentAccount).h1(j);
                        if (this.s) {
                            tLMethod_channels_setStickers2.stickerset = new TLRPC.TL_inputStickerSetEmpty();
                            tLMethod_channels_setStickers = tLMethod_channels_setStickers2;
                        } else {
                            SharedPreferences.Editor edit = pk7.u1(this.currentAccount).b4.edit();
                            edit.remove("group_hide_stickers_" + this.w.id).apply();
                            TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                            tLMethod_channels_setStickers2.stickerset = tL_inputStickerSetID2;
                            TLRPC.StickerSet stickerSet2 = this.r.set;
                            tL_inputStickerSetID2.id = stickerSet2.id;
                            tL_inputStickerSetID2.access_hash = stickerSet2.access_hash;
                            tLMethod_channels_setStickers = tLMethod_channels_setStickers2;
                        }
                    }
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_setStickers, new ef5(this, (byte) 1));
                }
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public kk5(long j) {
        super(null);
        this.n = -1;
        this.x = j;
    }
}
