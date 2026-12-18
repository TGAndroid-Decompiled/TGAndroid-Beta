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
public final class ro5 extends e implements r18 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public g3b P;
    public boolean Q;
    public final boolean R;
    public oo5 S;
    public FrameLayout a;
    public rkb b;
    public js4 c;
    public bn9 d;
    public po5 e;
    public qo5 f;
    public ug6 h;
    public int n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public TLRPC.ChatFull w;
    public final long x;
    public int y;

    public ro5(long j, int i) {
        super(null);
        this.n = -1;
        this.x = j;
        this.R = true;
    }

    public static int h0(ro5 ro5Var) {
        return ro5Var.currentAccount;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.Di));
        hashSet.add(Integer.valueOf(j6c.Ei));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.V6));
        hashSet.add(Integer.valueOf(j6c.C6));
        hashSet.add(Integer.valueOf(j6c.D6));
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        z2b z2bVar = this.simpleActionBar;
        if (this.R) {
            i = 2131749128;
        } else {
            i = 2131749082;
        }
        z2bVar.setTitle(on6.M0(i, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new xj2(this, (byte) 27));
        g3b a = this.simpleActionBar.C().a(0, 2131232516);
        this.P = a;
        a.N();
        a.H0 = new i30(this, (byte) 12);
        this.P.setSearchFieldHint(on6.M0(2131745440, null));
        this.e = new po5(this, context);
        this.f = new qo5(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        bn9 bn9Var = new bn9(context, null);
        this.d = bn9Var;
        bn9Var.y1();
        this.d.setSectionsDrawBackground(true);
        pg3 pg3Var = new pg3();
        pg3Var.n(200L);
        pg3Var.m = true;
        this.d.setItemAnimator(pg3Var);
        ug6 ug6Var = new ug6();
        this.h = ug6Var;
        ug6Var.i1(1);
        this.d.setLayoutManager(this.h);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.a = frameLayout2;
        m7c.h(j6c.X5, null, frameLayout2);
        js4 js4Var = new js4(context, getResourceProvider());
        this.c = js4Var;
        js4Var.setViewType(19);
        this.c.setIsSingleCell(true);
        this.c.setItemsCount((int) Math.ceil(cm.q.y / cm.O(58.0f)));
        this.a.addView(this.c, zdf.c(-1.0f, -1));
        rkb rkbVar = new rkb(context, this.c, 1, null);
        this.b = rkbVar;
        e29.w(rkbVar);
        this.a.addView(this.b);
        this.a.setVisibility(8);
        this.d.setEmptyView(this.a);
        frameLayout.addView(this.d, zdf.c(-1.0f, -1));
        frameLayout.addView(this.a);
        this.d.setAdapter(this.e);
        this.d.setOnItemClickListener(new qo4(this, (byte) 5));
        this.d.setOnScrollListener(new gs2(this, (byte) 21));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.z0) {
            if (((Integer) objArr[0]).intValue() == l0()) {
                s0(true);
            }
        } else if (i == v18.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.x) {
                if (this.w == null && k0(chatFull) != null) {
                    this.r = l47.d0(this.currentAccount).a0(k0(chatFull));
                }
                this.w = chatFull;
                s0(true);
            }
        } else if (i == v18.D0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (k0(this.w) != null && k0(this.w).id == longValue) {
                s0(true);
            }
        }
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final TLRPC.StickerSet k0(TLRPC.ChatFull chatFull) {
        if (chatFull == null) {
            return null;
        }
        if (this.R) {
            return chatFull.emojiset;
        }
        return chatFull.stickerset;
    }

    public final int l0() {
        if (this.R) {
            return 5;
        }
        return 0;
    }

    public final void m0(int i, View view) {
        if (getParentActivity() != null) {
            if (this.Q) {
                if (i > this.f.d.size()) {
                    boolean a = ((ilb) view).a();
                    qo5 qo5Var = this.f;
                    o0((TLRPC.TL_messages_stickerSet) qo5Var.e.get((i - qo5Var.d.size()) - 1), a, false);
                    return;
                } else if (i != this.f.d.size()) {
                    o0((TLRPC.TL_messages_stickerSet) this.f.d.get(i), ((ilb) view).a(), true);
                    return;
                } else {
                    return;
                }
            }
            if (i >= this.I && i < this.J) {
                o0((TLRPC.TL_messages_stickerSet) l47.d0(this.currentAccount).t0(l0()).get(i - this.I), ((ilb) view).a(), false);
            }
            if (i == this.N) {
                o0(this.r, true, false);
            }
        }
    }

    public final void n0(TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.r;
            boolean z = this.R;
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
                l47 d0 = l47.d0(this.currentAccount);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = this.r;
                d0.Q.k(tL_messages_stickerSet2.set.id, tL_messages_stickerSet2);
            }
            t0();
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
            sr7.a0(this.currentAccount).S1(this.w, false);
            v18.f(this.currentAccount).k(v18.V, this.w, 0, Boolean.TRUE, Boolean.FALSE);
            v18.f(this.currentAccount).k(v18.t3, Long.valueOf(this.w.id), Boolean.valueOf(z));
            finishFragment();
        } else if (getParentActivity() != null) {
            Activity parentActivity = getParentActivity();
            Toast.makeText(parentActivity, on6.M0(2131751064, null) + "\n" + tL_error.text, 0).show();
        }
    }

    public final void o0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z, boolean z2) {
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
        lmb lmbVar = new lmb(parentActivity, this, tL_inputStickerSetShortName, tL_messages_stickerSet2, null, null);
        lmbVar.W1 = new mo5(this, z, tL_messages_stickerSet);
        lmbVar.O0();
        cm.w1(getParentActivity().getCurrentFocus());
        lmbVar.show();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        l47.d0(this.currentAccount).D(l0());
        v18.f(this.currentAccount).b(this, v18.z0);
        v18.f(this.currentAccount).b(this, v18.V);
        v18.f(this.currentAccount).b(this, v18.D0);
        s0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        TLRPC.ChatFull chatFull;
        TLRPC.TL_channels_setStickers tL_channels_setStickers;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        super.onFragmentDestroy();
        v18.f(this.currentAccount).n(this, v18.z0);
        v18.f(this.currentAccount).n(this, v18.V);
        v18.f(this.currentAccount).n(this, v18.D0);
        if ((this.r != null || this.s) && (chatFull = this.w) != null) {
            if (k0(chatFull) == null || (tL_messages_stickerSet = this.r) == null || tL_messages_stickerSet.set.id != k0(this.w).id) {
                if (k0(this.w) != null || this.r != null) {
                    boolean z = this.R;
                    long j = this.x;
                    if (z) {
                        TLRPC.TL_channels_setEmojiStickers tL_channels_setEmojiStickers = new TLRPC.TL_channels_setEmojiStickers();
                        tL_channels_setEmojiStickers.channel = ep7.s1(this.currentAccount).h1(j);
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
                        tL_channels_setStickers2.channel = ep7.s1(this.currentAccount).h1(j);
                        if (this.s) {
                            tL_channels_setStickers2.stickerset = new TLRPC.TL_inputStickerSetEmpty();
                            tL_channels_setStickers = tL_channels_setStickers2;
                        } else {
                            SharedPreferences.Editor edit = ep7.s1(this.currentAccount).e4.edit();
                            edit.remove("group_hide_stickers_" + this.w.id).apply();
                            TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                            tL_channels_setStickers2.stickerset = tL_inputStickerSetID2;
                            TLRPC.StickerSet stickerSet2 = this.r.set;
                            tL_inputStickerSetID2.id = stickerSet2.id;
                            tL_inputStickerSetID2.access_hash = stickerSet2.access_hash;
                            tL_channels_setStickers = tL_channels_setStickers2;
                        }
                    }
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_setStickers, new ic5(this, (byte) 3));
                }
            }
        }
    }

    public final void p0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        int i = this.n;
        if (tL_messages_stickerSet == null) {
            if (this.r != null) {
                xv2.v(null, 2131749063, d51.b0(this), 2131624000, 36);
            }
            this.r = null;
            this.s = true;
        } else {
            this.r = tL_messages_stickerSet;
            this.s = false;
            xv2.v(null, 2131749063, d51.b0(this), 2131624000, 36);
        }
        t0();
        r0(this.r, false);
        if (i != -1) {
            if (!this.Q) {
                for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                    View childAt = this.d.getChildAt(i2);
                    if (this.d.W(childAt).b() == this.I + i) {
                        ((ilb) childAt).b(false, true);
                        break;
                    }
                }
            }
            this.e.g(this.I + i);
        }
        if (this.n != -1) {
            if (!this.Q) {
                for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
                    View childAt2 = this.d.getChildAt(i3);
                    if (this.d.W(childAt2).b() == this.I + this.n) {
                        ((ilb) childAt2).b(true, true);
                        return;
                    }
                }
            }
            this.e.g(this.I + this.n);
        }
    }

    public final void q0(TLRPC.ChatFull chatFull) {
        this.w = chatFull;
        if (k0(chatFull) != null) {
            this.r = l47.d0(this.currentAccount).a0(k0(this.w));
        }
    }

    public final void r0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z) {
        boolean z2;
        if (!this.R) {
            return;
        }
        int i = this.N;
        boolean z3 = true;
        if (tL_messages_stickerSet != null) {
            if (i == -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.r = tL_messages_stickerSet;
            s0(false);
            po5 po5Var = this.e;
            int i2 = this.N;
            if (z2) {
                po5Var.i(i2);
            } else {
                po5Var.g(i2);
            }
            if (z) {
                this.e.g(this.M);
            }
            oo5 oo5Var = this.S;
            oo5Var.b = true;
            oo5Var.invalidate();
            return;
        }
        if (i <= 0) {
            z3 = false;
        }
        this.r = null;
        if (z3) {
            this.e.s(i);
            if (z) {
                this.e.g(this.M);
            }
        }
        s0(false);
        oo5 oo5Var2 = this.S;
        oo5Var2.b = false;
        oo5Var2.invalidate();
    }

    public final void s0(boolean z) {
        po5 po5Var;
        this.L = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.K = 0;
        if (this.R) {
            this.L = 0;
            int i = 2;
            this.K = 2;
            this.M = 1;
            if (this.r != null) {
                this.K = 3;
                this.N = 2;
                i = 3;
            }
            this.K = i + 1;
            this.O = i;
        }
        ArrayList t0 = l47.d0(this.currentAccount).t0(l0());
        if (!t0.isEmpty()) {
            int i2 = this.K;
            int i3 = i2 + 1;
            this.K = i3;
            this.H = i2;
            this.I = i3;
            this.J = t0.size() + i3;
            this.K = t0.size() + this.K;
        } else {
            this.H = -1;
            this.I = -1;
            this.J = -1;
        }
        int i4 = this.K;
        this.K = i4 + 1;
        this.y = i4;
        t0();
        if (z && (po5Var = this.e) != null) {
            po5Var.f();
        }
    }

    public final void t0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ro5.t0():void");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public ro5(long j) {
        super(null);
        this.n = -1;
        this.x = j;
    }
}
