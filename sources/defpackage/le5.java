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
public final class le5 extends e implements ap7 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public doa M;
    public boolean N;
    public final boolean O;
    public ie5 P;
    public FrameLayout a;
    public o5b b;
    public pl4 c;
    public l99 d;
    public je5 e;
    public ke5 f;
    public a66 h;
    public int n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public TLRPC.ChatFull w;
    public final long x;
    public int y;

    public le5(long j, int i) {
        super(null);
        this.n = -1;
        this.x = j;
        this.O = true;
    }

    public static int Y(le5 le5Var) {
        return le5Var.currentAccount;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.Li));
        hashSet.add(Integer.valueOf(pqb.Mi));
        hashSet.add(Integer.valueOf(pqb.z6));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.b7));
        hashSet.add(Integer.valueOf(pqb.I6));
        hashSet.add(Integer.valueOf(pqb.J6));
        hashSet.add(Integer.valueOf(pqb.B6));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
    }

    public final TLRPC.StickerSet b0(TLRPC.ChatFull chatFull) {
        if (chatFull == null) {
            return null;
        }
        if (this.O) {
            return chatFull.emojiset;
        }
        return chatFull.stickerset;
    }

    public final int c0() {
        if (this.O) {
            return 5;
        }
        return 0;
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        vna vnaVar = this.simpleActionBar;
        if (this.O) {
            i = 2131749189;
        } else {
            i = 2131749143;
        }
        vnaVar.setTitle(sc6.M0(i, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 27));
        doa a = this.simpleActionBar.v().a(0, 2131232505);
        this.M = a;
        a.N();
        a.C0 = new q10(this, (byte) 12);
        this.M.setSearchFieldHint(sc6.M0(2131745556, null));
        this.e = new je5(this, context);
        this.f = new ke5(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        l99 l99Var = new l99(context, null);
        this.d = l99Var;
        l99Var.u1();
        this.d.setSectionsDrawBackground(true);
        ic3 ic3Var = new ic3();
        ic3Var.n(200L);
        ic3Var.m = true;
        this.d.setItemAnimator(ic3Var);
        a66 a66Var = new a66();
        this.h = a66Var;
        a66Var.i1(1);
        this.d.setLayoutManager(this.h);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.a = frameLayout2;
        nrb.h(pqb.d6, null, frameLayout2);
        pl4 pl4Var = new pl4(context, getResourceProvider());
        this.c = pl4Var;
        pl4Var.setViewType(19);
        this.c.setIsSingleCell(true);
        this.c.setItemsCount((int) Math.ceil(gl.q.y / gl.O(58.0f)));
        this.a.addView(this.c, que.c(-1.0f, -1));
        o5b o5bVar = new o5b(context, this.c, 1, null);
        this.b = o5bVar;
        uq9.c(o5bVar);
        this.a.addView(this.b);
        this.a.setVisibility(8);
        this.d.setEmptyView(this.a);
        frameLayout.addView(this.d, que.c(-1.0f, -1));
        frameLayout.addView(this.a);
        this.d.setAdapter(this.e);
        this.d.setOnItemClickListener(new wh4(this, (byte) 4));
        this.d.setOnScrollListener(new cp2(this, (byte) 19));
        return this.fragmentView;
    }

    public final void d0(int i, View view) {
        if (getParentActivity() != null) {
            if (this.N) {
                if (i > this.f.d.size()) {
                    boolean a = ((f6b) view).a();
                    ke5 ke5Var = this.f;
                    f0((TLRPC.TL_messages_stickerSet) ke5Var.e.get((i - ke5Var.d.size()) - 1), a, false);
                    return;
                } else if (i != this.f.d.size()) {
                    f0((TLRPC.TL_messages_stickerSet) this.f.d.get(i), ((f6b) view).a(), true);
                    return;
                } else {
                    return;
                }
            }
            if (i >= this.F && i < this.G) {
                f0((TLRPC.TL_messages_stickerSet) ot6.d0(this.currentAccount).t0(c0()).get(i - this.F), ((f6b) view).a(), false);
            }
            if (i == this.K) {
                f0(this.r, true, false);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.x0) {
            if (((Integer) objArr[0]).intValue() == c0()) {
                j0(true);
            }
        } else if (i == ep7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.x) {
                if (this.w == null && b0(chatFull) != null) {
                    this.r = ot6.d0(this.currentAccount).a0(b0(chatFull));
                }
                this.w = chatFull;
                j0(true);
            }
        } else if (i == ep7.B0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (b0(this.w) != null && b0(this.w).id == longValue) {
                j0(true);
            }
        }
    }

    public final void e0(TLRPC.TL_error tL_error) {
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
                ot6 d0 = ot6.d0(this.currentAccount);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = this.r;
                d0.N.k(tL_messages_stickerSet2.set.id, tL_messages_stickerSet2);
            }
            k0();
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
            rg7.a0(this.currentAccount).P1(this.w, false);
            ep7.f(this.currentAccount).k(ep7.T, this.w, 0, Boolean.TRUE, Boolean.FALSE);
            ep7.f(this.currentAccount).k(ep7.s3, Long.valueOf(this.w.id), Boolean.valueOf(z));
            finishFragment();
        } else if (getParentActivity() != null) {
            Activity parentActivity = getParentActivity();
            Toast.makeText(parentActivity, sc6.M0(2131751062, null) + "\n" + tL_error.text, 0).show();
        }
    }

    public final void f0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z, boolean z2) {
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
        i7b i7bVar = new i7b(parentActivity, this, tL_inputStickerSetShortName, tL_messages_stickerSet2, null, null);
        i7bVar.X1 = new ge5(this, z, tL_messages_stickerSet);
        i7bVar.U0();
        gl.u1(getParentActivity().getCurrentFocus());
        i7bVar.show();
    }

    public final void g0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        int i = this.n;
        if (tL_messages_stickerSet == null) {
            if (this.r != null) {
                ks2.v(null, 2131749124, e31.b0(this), 2131624000, 36);
            }
            this.r = null;
            this.s = true;
        } else {
            this.r = tL_messages_stickerSet;
            this.s = false;
            ks2.v(null, 2131749124, e31.b0(this), 2131624000, 36);
        }
        k0();
        i0(this.r, false);
        if (i != -1) {
            if (!this.N) {
                for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                    View childAt = this.d.getChildAt(i2);
                    if (this.d.U(childAt).b() == this.F + i) {
                        ((f6b) childAt).b(false, true);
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
                        ((f6b) childAt2).b(true, true);
                        return;
                    }
                }
            }
            this.e.g(this.F + this.n);
        }
    }

    @Override
    public final l99 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void h0(TLRPC.ChatFull chatFull) {
        this.w = chatFull;
        if (b0(chatFull) != null) {
            this.r = ot6.d0(this.currentAccount).a0(b0(this.w));
        }
    }

    public final void i0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z) {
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
            j0(false);
            je5 je5Var = this.e;
            int i2 = this.K;
            if (z2) {
                je5Var.i(i2);
            } else {
                je5Var.g(i2);
            }
            if (z) {
                this.e.g(this.J);
            }
            ie5 ie5Var = this.P;
            ie5Var.b = true;
            ie5Var.invalidate();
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
        j0(false);
        ie5 ie5Var2 = this.P;
        ie5Var2.b = false;
        ie5Var2.invalidate();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z) {
        je5 je5Var;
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
        ArrayList t0 = ot6.d0(this.currentAccount).t0(c0());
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
        k0();
        if (z && (je5Var = this.e) != null) {
            je5Var.f();
        }
    }

    public final void k0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.le5.k0():void");
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        ot6.d0(this.currentAccount).D(c0());
        ep7.f(this.currentAccount).b(this, ep7.x0);
        ep7.f(this.currentAccount).b(this, ep7.T);
        ep7.f(this.currentAccount).b(this, ep7.B0);
        j0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        TLRPC.ChatFull chatFull;
        TLRPC.TL_channels_setStickers tL_channels_setStickers;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        super.onFragmentDestroy();
        ep7.f(this.currentAccount).n(this, ep7.x0);
        ep7.f(this.currentAccount).n(this, ep7.T);
        ep7.f(this.currentAccount).n(this, ep7.B0);
        if ((this.r != null || this.s) && (chatFull = this.w) != null) {
            if (b0(chatFull) == null || (tL_messages_stickerSet = this.r) == null || tL_messages_stickerSet.set.id != b0(this.w).id) {
                if (b0(this.w) != null || this.r != null) {
                    boolean z = this.O;
                    long j = this.x;
                    if (z) {
                        TLRPC.TL_channels_setEmojiStickers tL_channels_setEmojiStickers = new TLRPC.TL_channels_setEmojiStickers();
                        tL_channels_setEmojiStickers.channel = ce7.s1(this.currentAccount).h1(j);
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
                        tL_channels_setStickers2.channel = ce7.s1(this.currentAccount).h1(j);
                        if (this.s) {
                            tL_channels_setStickers2.stickerset = new TLRPC.TL_inputStickerSetEmpty();
                            tL_channels_setStickers = tL_channels_setStickers2;
                        } else {
                            SharedPreferences.Editor edit = ce7.s1(this.currentAccount).Z3.edit();
                            edit.remove("group_hide_stickers_" + this.w.id).apply();
                            TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                            tL_channels_setStickers2.stickerset = tL_inputStickerSetID2;
                            TLRPC.StickerSet stickerSet2 = this.r.set;
                            tL_inputStickerSetID2.id = stickerSet2.id;
                            tL_inputStickerSetID2.access_hash = stickerSet2.access_hash;
                            tL_channels_setStickers = tL_channels_setStickers2;
                        }
                    }
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_setStickers, new t25(this, (byte) 3));
                }
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public le5(long j) {
        super(null);
        this.n = -1;
        this.x = j;
    }
}
