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
public final class up5 extends e implements r28 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public c4b P;
    public boolean Q;
    public final boolean R;
    public rp5 S;
    public FrameLayout a;
    public plb b;
    public nt4 c;
    public un9 d;
    public sp5 e;
    public tp5 f;
    public bi6 h;
    public int n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public TLRPC.ChatFull w;
    public final long x;
    public int y;

    public up5(long j, int i) {
        super(null);
        this.n = -1;
        this.x = j;
        this.R = true;
    }

    public static int h0(up5 up5Var) {
        return up5Var.currentAccount;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.Di));
        hashSet.add(Integer.valueOf(d7c.Ei));
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.V6));
        hashSet.add(Integer.valueOf(d7c.C6));
        hashSet.add(Integer.valueOf(d7c.D6));
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        v3b v3bVar = this.simpleActionBar;
        if (this.R) {
            i = 2131749085;
        } else {
            i = 2131749039;
        }
        v3bVar.setTitle(uo6.M0(i, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new zk2(this, (byte) 27));
        c4b a = this.simpleActionBar.F().a(0, 2131232517);
        this.P = a;
        a.N();
        a.H0 = new j40(this, (byte) 12);
        this.P.setSearchFieldHint(uo6.M0(2131745398, null));
        this.e = new sp5(this, context);
        this.f = new tp5(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        un9 un9Var = new un9(context, null);
        this.d = un9Var;
        un9Var.z1();
        this.d.setSectionsDrawBackground(true);
        rh3 rh3Var = new rh3();
        rh3Var.n(200L);
        rh3Var.m = true;
        this.d.setItemAnimator(rh3Var);
        bi6 bi6Var = new bi6();
        this.h = bi6Var;
        bi6Var.i1(1);
        this.d.setLayoutManager(this.h);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.a = frameLayout2;
        f8c.h(d7c.X5, null, frameLayout2);
        nt4 nt4Var = new nt4(context, getResourceProvider());
        this.c = nt4Var;
        nt4Var.setViewType(19);
        this.c.setIsSingleCell(true);
        this.c.setItemsCount((int) Math.ceil(cn.q.y / cn.O(58.0f)));
        this.a.addView(this.c, eff.c(-1.0f, -1));
        plb plbVar = new plb(context, this.c, 1, null);
        this.b = plbVar;
        xg8.n(plbVar);
        this.a.addView(this.b);
        this.a.setVisibility(8);
        this.d.setEmptyView(this.a);
        frameLayout.addView(this.d, eff.c(-1.0f, -1));
        frameLayout.addView(this.a);
        this.d.setAdapter(this.e);
        this.d.setOnItemClickListener(new cp4(this, (byte) 6));
        this.d.setOnScrollListener(new zs2(this, (byte) 22));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.z0) {
            if (((Integer) objArr[0]).intValue() == l0()) {
                s0(true);
            }
        } else if (i == v28.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.x) {
                if (this.w == null && k0(chatFull) != null) {
                    this.r = i57.e0(this.currentAccount).b0(k0(chatFull));
                }
                this.w = chatFull;
                s0(true);
            }
        } else if (i == v28.D0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (k0(this.w) != null && k0(this.w).id == longValue) {
                s0(true);
            }
        }
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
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
                    boolean a = ((hmb) view).a();
                    tp5 tp5Var = this.f;
                    o0((TLRPC.TL_messages_stickerSet) tp5Var.e.get((i - tp5Var.d.size()) - 1), a, false);
                    return;
                } else if (i != this.f.d.size()) {
                    o0((TLRPC.TL_messages_stickerSet) this.f.d.get(i), ((hmb) view).a(), true);
                    return;
                } else {
                    return;
                }
            }
            if (i >= this.I && i < this.J) {
                o0((TLRPC.TL_messages_stickerSet) i57.e0(this.currentAccount).u0(l0()).get(i - this.I), ((hmb) view).a(), false);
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
                i57 e0 = i57.e0(this.currentAccount);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = this.r;
                e0.Q.k(tL_messages_stickerSet2.set.id, tL_messages_stickerSet2);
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
            qs7.a0(this.currentAccount).S1(this.w, false);
            v28.f(this.currentAccount).k(v28.V, this.w, 0, Boolean.TRUE, Boolean.FALSE);
            v28.f(this.currentAccount).k(v28.w3, Long.valueOf(this.w.id), Boolean.valueOf(z));
            finishFragment();
        } else if (getParentActivity() != null) {
            Activity parentActivity = getParentActivity();
            Toast.makeText(parentActivity, uo6.M0(2131751028, null) + "\n" + tL_error.text, 0).show();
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
        jnb jnbVar = new jnb(parentActivity, this, tL_inputStickerSetShortName, tL_messages_stickerSet2, null, null);
        jnbVar.W1 = new pp5(this, z, tL_messages_stickerSet);
        jnbVar.P0();
        cn.x1(getParentActivity().getCurrentFocus());
        jnbVar.show();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        i57.e0(this.currentAccount).E(l0());
        v28.f(this.currentAccount).b(this, v28.z0);
        v28.f(this.currentAccount).b(this, v28.V);
        v28.f(this.currentAccount).b(this, v28.D0);
        s0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        TLRPC.ChatFull chatFull;
        TLMethod_channels_setStickers tLMethod_channels_setStickers;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        super.onFragmentDestroy();
        v28.f(this.currentAccount).n(this, v28.z0);
        v28.f(this.currentAccount).n(this, v28.V);
        v28.f(this.currentAccount).n(this, v28.D0);
        if ((this.r != null || this.s) && (chatFull = this.w) != null) {
            if (k0(chatFull) == null || (tL_messages_stickerSet = this.r) == null || tL_messages_stickerSet.set.id != k0(this.w).id) {
                if (k0(this.w) != null || this.r != null) {
                    boolean z = this.R;
                    long j = this.x;
                    if (z) {
                        TLMethod_channels_setEmojiStickers tLMethod_channels_setEmojiStickers = new TLMethod_channels_setEmojiStickers();
                        tLMethod_channels_setEmojiStickers.channel = cq7.w1(this.currentAccount).j1(j);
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
                        tLMethod_channels_setStickers2.channel = cq7.w1(this.currentAccount).j1(j);
                        if (this.s) {
                            tLMethod_channels_setStickers2.stickerset = new TLRPC.TL_inputStickerSetEmpty();
                            tLMethod_channels_setStickers = tLMethod_channels_setStickers2;
                        } else {
                            SharedPreferences.Editor edit = cq7.w1(this.currentAccount).e4.edit();
                            edit.remove("group_hide_stickers_" + this.w.id).apply();
                            TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                            tLMethod_channels_setStickers2.stickerset = tL_inputStickerSetID2;
                            TLRPC.StickerSet stickerSet2 = this.r.set;
                            tL_inputStickerSetID2.id = stickerSet2.id;
                            tL_inputStickerSetID2.access_hash = stickerSet2.access_hash;
                            tLMethod_channels_setStickers = tLMethod_channels_setStickers2;
                        }
                    }
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_setStickers, new qk5(this, (byte) 1));
                }
            }
        }
    }

    public final void p0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        int i = this.n;
        if (tL_messages_stickerSet == null) {
            if (this.r != null) {
                yw2.v(null, 2131749020, b61.b0(this), 2131624000, 36);
            }
            this.r = null;
            this.s = true;
        } else {
            this.r = tL_messages_stickerSet;
            this.s = false;
            yw2.v(null, 2131749020, b61.b0(this), 2131624000, 36);
        }
        t0();
        r0(this.r, false);
        if (i != -1) {
            if (!this.Q) {
                for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                    View childAt = this.d.getChildAt(i2);
                    if (this.d.W(childAt).b() == this.I + i) {
                        ((hmb) childAt).b(false, true);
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
                        ((hmb) childAt2).b(true, true);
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
            this.r = i57.e0(this.currentAccount).b0(k0(this.w));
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
            sp5 sp5Var = this.e;
            int i2 = this.N;
            if (z2) {
                sp5Var.i(i2);
            } else {
                sp5Var.g(i2);
            }
            if (z) {
                this.e.g(this.M);
            }
            rp5 rp5Var = this.S;
            rp5Var.b = true;
            rp5Var.invalidate();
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
        rp5 rp5Var2 = this.S;
        rp5Var2.b = false;
        rp5Var2.invalidate();
    }

    public final void s0(boolean z) {
        sp5 sp5Var;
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
        ArrayList u0 = i57.e0(this.currentAccount).u0(l0());
        if (!u0.isEmpty()) {
            int i2 = this.K;
            int i3 = i2 + 1;
            this.K = i3;
            this.H = i2;
            this.I = i3;
            this.J = u0.size() + i3;
            this.K = u0.size() + this.K;
        } else {
            this.H = -1;
            this.I = -1;
            this.J = -1;
        }
        int i4 = this.K;
        this.K = i4 + 1;
        this.y = i4;
        t0();
        if (z && (sp5Var = this.e) != null) {
            sp5Var.f();
        }
    }

    public final void t0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.up5.t0():void");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public up5(long j) {
        super(null);
        this.n = -1;
        this.x = j;
    }
}
