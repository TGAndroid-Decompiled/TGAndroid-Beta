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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ck5 extends e implements uv7 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public tta P;
    public boolean Q;
    public final boolean R;
    public zj5 S;
    public FrameLayout a;
    public zab b;
    public kp4 c;
    public kf9 d;
    public ak5 e;
    public bk5 f;
    public tb6 h;
    public int n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public vub w;
    public final long x;
    public int y;

    public ck5(long j, int i) {
        super(null);
        this.n = -1;
        this.x = j;
        this.R = true;
    }

    public static int i0(ck5 ck5Var) {
        return ck5Var.currentAccount;
    }

    public static int j0(ck5 ck5Var) {
        return ck5Var.currentAccount;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.Di));
        hashSet.add(Integer.valueOf(aje.Ei));
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.V6));
        hashSet.add(Integer.valueOf(aje.C6));
        hashSet.add(Integer.valueOf(aje.D6));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        mta mtaVar = this.simpleActionBar;
        if (this.R) {
            i = 2131749085;
        } else {
            i = 2131749039;
        }
        mtaVar.setTitle(ki6.M0(i, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new fi2(this, (byte) 27));
        tta a = this.simpleActionBar.E().a(0, 2131232517);
        this.P = a;
        a.N();
        a.H0 = new s30(this, (byte) 12);
        this.P.setSearchFieldHint(ki6.M0(2131745398, null));
        this.e = new ak5(this, context);
        this.f = new bk5(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        kf9 kf9Var = new kf9(context, null);
        this.d = kf9Var;
        kf9Var.z1();
        this.d.setSectionsDrawBackground(true);
        qe3 qe3Var = new qe3();
        qe3Var.n(200L);
        qe3Var.m = true;
        this.d.setItemAnimator(qe3Var);
        tb6 tb6Var = new tb6();
        this.h = tb6Var;
        tb6Var.i1(1);
        this.d.setLayoutManager(this.h);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.a = frameLayout2;
        cke.h(aje.X5, null, frameLayout2);
        kp4 kp4Var = new kp4(context, getResourceProvider());
        this.c = kp4Var;
        kp4Var.setViewType(19);
        this.c.setIsSingleCell(true);
        this.c.setItemsCount((int) Math.ceil(nm.q.y / nm.O(58.0f)));
        this.a.addView(this.c, nqh.c(-1.0f, -1));
        zab zabVar = new zab(context, this.c, 1, null);
        this.b = zabVar;
        wa7.b(zabVar);
        this.a.addView(this.b);
        this.a.setVisibility(8);
        this.d.setEmptyView(this.a);
        frameLayout.addView(this.d, nqh.c(-1.0f, -1));
        frameLayout.addView(this.a);
        this.d.setAdapter(this.e);
        this.d.setOnItemClickListener(new dl4(this, (byte) 6));
        this.d.setOnScrollListener(new eq2(this, (byte) 22));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.z0) {
            if (((Integer) objArr[0]).intValue() == m0()) {
                t0(true);
            }
        } else if (i == yv7.V) {
            vub vubVar = (vub) objArr[0];
            if (vubVar.id == this.x) {
                if (this.w == null && l0(vubVar) != null) {
                    this.r = sy6.e0(this.currentAccount).b0(l0(vubVar));
                }
                this.w = vubVar;
                t0(true);
            }
        } else if (i == yv7.D0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (l0(this.w) != null && l0(this.w).id == longValue) {
                t0(true);
            }
        }
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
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

    public final TLRPC.StickerSet l0(vub vubVar) {
        if (vubVar == null) {
            return null;
        }
        if (this.R) {
            return vubVar.emojiset;
        }
        return vubVar.stickerset;
    }

    public final int m0() {
        if (this.R) {
            return 5;
        }
        return 0;
    }

    public final void n0(int i, View view) {
        if (getParentActivity() != null) {
            if (this.Q) {
                if (i > this.f.d.size()) {
                    boolean a = ((rbb) view).a();
                    bk5 bk5Var = this.f;
                    p0((TLRPC.TL_messages_stickerSet) bk5Var.e.get((i - bk5Var.d.size()) - 1), a, false);
                    return;
                } else if (i != this.f.d.size()) {
                    p0((TLRPC.TL_messages_stickerSet) this.f.d.get(i), ((rbb) view).a(), true);
                    return;
                } else {
                    return;
                }
            }
            if (i >= this.I && i < this.J) {
                p0((TLRPC.TL_messages_stickerSet) sy6.e0(this.currentAccount).u0(m0()).get(i - this.I), ((rbb) view).a(), false);
            }
            if (i == this.N) {
                p0(this.r, true, false);
            }
        }
    }

    public final void o0(TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.r;
            boolean z = this.R;
            if (tL_messages_stickerSet == null) {
                vub vubVar = this.w;
                if (z) {
                    vubVar.emojiset = null;
                } else {
                    vubVar.stickerset = null;
                }
            } else {
                TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                vub vubVar2 = this.w;
                if (z) {
                    vubVar2.emojiset = stickerSet;
                } else {
                    vubVar2.stickerset = stickerSet;
                }
                sy6 e0 = sy6.e0(this.currentAccount);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = this.r;
                e0.Q.k(tL_messages_stickerSet2.set.id, tL_messages_stickerSet2);
            }
            u0();
            vub vubVar3 = this.w;
            if (z) {
                TLRPC.StickerSet stickerSet2 = vubVar3.emojiset;
                int i = vubVar3.flags2;
                if (stickerSet2 != null) {
                    vubVar3.flags2 = i | 1024;
                } else {
                    vubVar3.flags2 = i & (-1025);
                }
            } else {
                TLRPC.StickerSet stickerSet3 = vubVar3.stickerset;
                int i2 = vubVar3.flags;
                if (stickerSet3 == null) {
                    vubVar3.flags = i2 | 256;
                } else {
                    vubVar3.flags = i2 & (-257);
                }
            }
            xl7.b0(this.currentAccount).T1(this.w, false);
            yv7.f(this.currentAccount).k(yv7.V, this.w, 0, Boolean.TRUE, Boolean.FALSE);
            yv7.f(this.currentAccount).k(yv7.w3, Long.valueOf(this.w.id), Boolean.valueOf(z));
            finishFragment();
        } else if (getParentActivity() != null) {
            Activity parentActivity = getParentActivity();
            Toast.makeText(parentActivity, ki6.M0(2131751028, null) + "\n" + tL_error.text, 0).show();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        sy6.e0(this.currentAccount).E(m0());
        yv7.f(this.currentAccount).b(this, yv7.z0);
        yv7.f(this.currentAccount).b(this, yv7.V);
        yv7.f(this.currentAccount).b(this, yv7.D0);
        t0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        vub vubVar;
        TLMethod<?> tLMethod;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        super.onFragmentDestroy();
        yv7.f(this.currentAccount).n(this, yv7.z0);
        yv7.f(this.currentAccount).n(this, yv7.V);
        yv7.f(this.currentAccount).n(this, yv7.D0);
        if ((this.r != null || this.s) && (vubVar = this.w) != null) {
            if (l0(vubVar) == null || (tL_messages_stickerSet = this.r) == null || tL_messages_stickerSet.set.id != l0(this.w).id) {
                if (l0(this.w) != null || this.r != null) {
                    boolean z = this.R;
                    long j = this.x;
                    if (z) {
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.channel = gj7.w1(this.currentAccount).j1(j);
                        if (this.s) {
                            tLMethod2.stickerset = new TLObject();
                            tLMethod = tLMethod2;
                        } else {
                            ?? tLObject = new TLObject();
                            tLMethod2.stickerset = tLObject;
                            TLRPC.StickerSet stickerSet = this.r.set;
                            tLObject.id = stickerSet.id;
                            tLObject.access_hash = stickerSet.access_hash;
                            tLMethod = tLMethod2;
                        }
                    } else {
                        ?? tLMethod3 = new TLMethod();
                        tLMethod3.channel = gj7.w1(this.currentAccount).j1(j);
                        if (this.s) {
                            tLMethod3.stickerset = new TLObject();
                            tLMethod = tLMethod3;
                        } else {
                            SharedPreferences.Editor edit = gj7.w1(this.currentAccount).e4.edit();
                            edit.remove("group_hide_stickers_" + this.w.id).apply();
                            ?? tLObject2 = new TLObject();
                            tLMethod3.stickerset = tLObject2;
                            TLRPC.StickerSet stickerSet2 = this.r.set;
                            tLObject2.id = stickerSet2.id;
                            tLObject2.access_hash = stickerSet2.access_hash;
                            tLMethod = tLMethod3;
                        }
                    }
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new wj5(this, (byte) 0));
                }
            }
        }
    }

    public final void p0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z, boolean z2) {
        x7c x7cVar;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
        if (z2) {
            ?? tLObject = new TLObject();
            tLObject.short_name = tL_messages_stickerSet.set.short_name;
            x7cVar = tLObject;
        } else {
            x7cVar = null;
        }
        Activity parentActivity = getParentActivity();
        if (!z2) {
            tL_messages_stickerSet2 = tL_messages_stickerSet;
        } else {
            tL_messages_stickerSet2 = null;
        }
        tcb tcbVar = new tcb(parentActivity, this, x7cVar, tL_messages_stickerSet2, null, null);
        tcbVar.W1 = new xj5(this, z, tL_messages_stickerSet);
        tcbVar.P0();
        nm.x1(getParentActivity().getCurrentFocus());
        tcbVar.show();
    }

    public final void q0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        int i = this.n;
        if (tL_messages_stickerSet == null) {
            if (this.r != null) {
                du2.v(null, 2131749020, u41.b0(this), 2131624000, 36);
            }
            this.r = null;
            this.s = true;
        } else {
            this.r = tL_messages_stickerSet;
            this.s = false;
            du2.v(null, 2131749020, u41.b0(this), 2131624000, 36);
        }
        u0();
        s0(this.r, false);
        if (i != -1) {
            if (!this.Q) {
                for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                    View childAt = this.d.getChildAt(i2);
                    if (this.d.W(childAt).b() == this.I + i) {
                        ((rbb) childAt).b(false, true);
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
                        ((rbb) childAt2).b(true, true);
                        return;
                    }
                }
            }
            this.e.g(this.I + this.n);
        }
    }

    public final void r0(vub vubVar) {
        this.w = vubVar;
        if (l0(vubVar) != null) {
            this.r = sy6.e0(this.currentAccount).b0(l0(this.w));
        }
    }

    public final void s0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z) {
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
            t0(false);
            ak5 ak5Var = this.e;
            int i2 = this.N;
            if (z2) {
                ak5Var.i(i2);
            } else {
                ak5Var.g(i2);
            }
            if (z) {
                this.e.g(this.M);
            }
            zj5 zj5Var = this.S;
            zj5Var.b = true;
            zj5Var.invalidate();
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
        t0(false);
        zj5 zj5Var2 = this.S;
        zj5Var2.b = false;
        zj5Var2.invalidate();
    }

    public final void t0(boolean z) {
        ak5 ak5Var;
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
        ArrayList u0 = sy6.e0(this.currentAccount).u0(m0());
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
        u0();
        if (z && (ak5Var = this.e) != null) {
            ak5Var.f();
        }
    }

    public final void u0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ck5.u0():void");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public ck5(long j) {
        super(null);
        this.n = -1;
        this.x = j;
    }
}
