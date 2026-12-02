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
import org.telegram.ui.ActionBar.e;
public final class hh5 extends e implements as7 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public ira M;
    public boolean N;
    public final boolean O;
    public eh5 P;
    public FrameLayout a;
    public t8b b;
    public ln4 c;
    public mc9 d;
    public fh5 e;
    public gh5 f;
    public v86 h;
    public int n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public TLRPC.ChatFull w;
    public final long x;
    public int y;

    public hh5(long j, int i) {
        super(null);
        this.n = -1;
        this.x = j;
        this.O = true;
    }

    public static int a0(hh5 hh5Var) {
        return hh5Var.currentAccount;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xtb.Li));
        hashSet.add(Integer.valueOf(xtb.Mi));
        hashSet.add(Integer.valueOf(xtb.z6));
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.b7));
        hashSet.add(Integer.valueOf(xtb.I6));
        hashSet.add(Integer.valueOf(xtb.J6));
        hashSet.add(Integer.valueOf(xtb.B6));
        hashSet.add(Integer.valueOf(xtb.d7));
        hashSet.add(Integer.valueOf(xtb.i6));
        hashSet.add(Integer.valueOf(xtb.t8));
        hashSet.add(Integer.valueOf(xtb.A8));
        hashSet.add(Integer.valueOf(xtb.v8));
        hashSet.add(Integer.valueOf(xtb.s8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        bra braVar = this.simpleActionBar;
        if (this.O) {
            i = 2131749189;
        } else {
            i = 2131749143;
        }
        braVar.setTitle(pf6.M0(i, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ep2(this, (byte) 26));
        ira a = this.simpleActionBar.E().a(0, 2131232506);
        this.M = a;
        a.N();
        a.E0 = new o20(this, (byte) 12);
        this.M.setSearchFieldHint(pf6.M0(2131745551, null));
        this.e = new fh5(this, context);
        this.f = new gh5(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        mc9 mc9Var = new mc9(context, null);
        this.d = mc9Var;
        mc9Var.y1();
        this.d.setSectionsDrawBackground(true);
        yd3 yd3Var = new yd3();
        yd3Var.n(200L);
        yd3Var.m = true;
        this.d.setItemAnimator(yd3Var);
        v86 v86Var = new v86();
        this.h = v86Var;
        v86Var.i1(1);
        this.d.setLayoutManager(this.h);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.a = frameLayout2;
        vub.h(xtb.d6, null, frameLayout2);
        ln4 ln4Var = new ln4(context, getResourceProvider());
        this.c = ln4Var;
        ln4Var.setViewType(19);
        this.c.setIsSingleCell(true);
        this.c.setItemsCount((int) Math.ceil(ol.q.y / ol.O(58.0f)));
        this.a.addView(this.c, tye.c(-1.0f, -1));
        t8b t8bVar = new t8b(context, this.c, 1, null);
        this.b = t8bVar;
        ys9.b(t8bVar);
        this.a.addView(this.b);
        this.a.setVisibility(8);
        this.d.setEmptyView(this.a);
        frameLayout.addView(this.d, tye.c(-1.0f, -1));
        frameLayout.addView(this.a);
        this.d.setAdapter(this.e);
        this.d.setOnItemClickListener(new vj4(this, (byte) 4));
        this.d.setOnScrollListener(new gq2(this, (byte) 20));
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
        if (i == es7.x0) {
            if (((Integer) objArr[0]).intValue() == e0()) {
                l0(true);
            }
        } else if (i == es7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.x) {
                if (this.w == null && d0(chatFull) != null) {
                    this.r = hw6.d0(this.currentAccount).a0(d0(chatFull));
                }
                this.w = chatFull;
                l0(true);
            }
        } else if (i == es7.B0) {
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
                    boolean a = ((k9b) view).a();
                    gh5 gh5Var = this.f;
                    h0((TLRPC.TL_messages_stickerSet) gh5Var.e.get((i - gh5Var.d.size()) - 1), a, false);
                    return;
                } else if (i != this.f.d.size()) {
                    h0((TLRPC.TL_messages_stickerSet) this.f.d.get(i), ((k9b) view).a(), true);
                    return;
                } else {
                    return;
                }
            }
            if (i >= this.F && i < this.G) {
                h0((TLRPC.TL_messages_stickerSet) hw6.d0(this.currentAccount).t0(e0()).get(i - this.F), ((k9b) view).a(), false);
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
                hw6 d0 = hw6.d0(this.currentAccount);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = this.r;
                d0.N.k(tL_messages_stickerSet2.set.id, tL_messages_stickerSet2);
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
            pj7.a0(this.currentAccount).P1(this.w, false);
            es7.f(this.currentAccount).k(es7.T, this.w, 0, Boolean.TRUE, Boolean.FALSE);
            es7.f(this.currentAccount).k(es7.r3, Long.valueOf(this.w.id), Boolean.valueOf(z));
            finishFragment();
        } else if (getParentActivity() != null) {
            Activity parentActivity = getParentActivity();
            Toast.makeText(parentActivity, pf6.M0(2131751062, null) + "\n" + tL_error.text, 0).show();
        }
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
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
        nab nabVar = new nab(parentActivity, this, tL_inputStickerSetShortName, tL_messages_stickerSet2, null, null);
        nabVar.T1 = new ch5(this, z, tL_messages_stickerSet);
        nabVar.O0();
        ol.u1(getParentActivity().getCurrentFocus());
        nabVar.show();
    }

    public final void i0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        int i = this.n;
        if (tL_messages_stickerSet == null) {
            if (this.r != null) {
                wt2.v(null, 2131749124, b41.b0(this), 2131624000, 36);
            }
            this.r = null;
            this.s = true;
        } else {
            this.r = tL_messages_stickerSet;
            this.s = false;
            wt2.v(null, 2131749124, b41.b0(this), 2131624000, 36);
        }
        m0();
        k0(this.r, false);
        if (i != -1) {
            if (!this.N) {
                for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                    View childAt = this.d.getChildAt(i2);
                    if (this.d.U(childAt).b() == this.F + i) {
                        ((k9b) childAt).b(false, true);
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
                    if (this.d.U(childAt2).b() == this.F + this.n) {
                        ((k9b) childAt2).b(true, true);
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
            this.r = hw6.d0(this.currentAccount).a0(d0(this.w));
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
            fh5 fh5Var = this.e;
            int i2 = this.K;
            if (z2) {
                fh5Var.i(i2);
            } else {
                fh5Var.g(i2);
            }
            if (z) {
                this.e.g(this.J);
            }
            eh5 eh5Var = this.P;
            eh5Var.b = true;
            eh5Var.invalidate();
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
        eh5 eh5Var2 = this.P;
        eh5Var2.b = false;
        eh5Var2.invalidate();
    }

    public final void l0(boolean z) {
        fh5 fh5Var;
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
        ArrayList t0 = hw6.d0(this.currentAccount).t0(e0());
        if (!t0.isEmpty()) {
            int i2 = this.H;
            int i3 = i2 + 1;
            this.H = i3;
            this.E = i2;
            this.F = i3;
            this.G = t0.size() + i3;
            this.H = t0.size() + this.H;
        } else {
            this.E = -1;
            this.F = -1;
            this.G = -1;
        }
        int i4 = this.H;
        this.H = i4 + 1;
        this.y = i4;
        m0();
        if (z && (fh5Var = this.e) != null) {
            fh5Var.f();
        }
    }

    public final void m0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hh5.m0():void");
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        hw6.d0(this.currentAccount).D(e0());
        es7.f(this.currentAccount).b(this, es7.x0);
        es7.f(this.currentAccount).b(this, es7.T);
        es7.f(this.currentAccount).b(this, es7.B0);
        l0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        TLRPC.ChatFull chatFull;
        TLRPC.TL_channels_setStickers tL_channels_setStickers;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        super.onFragmentDestroy();
        es7.f(this.currentAccount).n(this, es7.x0);
        es7.f(this.currentAccount).n(this, es7.T);
        es7.f(this.currentAccount).n(this, es7.B0);
        if ((this.r != null || this.s) && (chatFull = this.w) != null) {
            if (d0(chatFull) == null || (tL_messages_stickerSet = this.r) == null || tL_messages_stickerSet.set.id != d0(this.w).id) {
                if (d0(this.w) != null || this.r != null) {
                    boolean z = this.O;
                    long j = this.x;
                    if (z) {
                        TLRPC.TL_channels_setEmojiStickers tL_channels_setEmojiStickers = new TLRPC.TL_channels_setEmojiStickers();
                        tL_channels_setEmojiStickers.channel = zg7.s1(this.currentAccount).h1(j);
                        if (this.s) {
                            tL_channels_setEmojiStickers.stickerset = new TLRPC.TL_inputStickerSetEmpty();
                            tL_channels_setStickers = tL_channels_setEmojiStickers;
                        } else {
                            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                            tL_channels_setEmojiStickers.stickerset = tL_inputStickerSetID;
                            TLRPC.StickerSet stickerSet = this.r.set;
                            tL_inputStickerSetID.id = stickerSet.id;
                            tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                            tL_channels_setStickers = tL_channels_setEmojiStickers;
                        }
                    } else {
                        TLRPC.TL_channels_setStickers tL_channels_setStickers2 = new TLRPC.TL_channels_setStickers();
                        tL_channels_setStickers2.channel = zg7.s1(this.currentAccount).h1(j);
                        if (this.s) {
                            tL_channels_setStickers2.stickerset = new TLRPC.TL_inputStickerSetEmpty();
                            tL_channels_setStickers = tL_channels_setStickers2;
                        } else {
                            SharedPreferences.Editor edit = zg7.s1(this.currentAccount).Z3.edit();
                            edit.remove("group_hide_stickers_" + this.w.id).apply();
                            TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                            tL_channels_setStickers2.stickerset = tL_inputStickerSetID2;
                            TLRPC.StickerSet stickerSet2 = this.r.set;
                            tL_inputStickerSetID2.id = stickerSet2.id;
                            tL_inputStickerSetID2.access_hash = stickerSet2.access_hash;
                            tL_channels_setStickers = tL_channels_setStickers2;
                        }
                    }
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_setStickers, new g55(this, (byte) 3));
                }
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public hh5(long j) {
        super(null);
        this.n = -1;
        this.x = j;
    }
}
