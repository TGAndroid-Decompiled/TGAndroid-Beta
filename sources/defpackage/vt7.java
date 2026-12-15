package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.e;
public final class vt7 extends xjc {
    public String E;
    public lva F;
    public boolean G;
    public boolean H;
    public final ku7 e;
    public int h;
    public boolean r;
    public boolean s;
    public boolean w;
    public int x;
    public da7 y;
    public final ArrayList f = new ArrayList();
    public String n = "";

    public vt7(ku7 ku7Var) {
        this.e = ku7Var;
    }

    @Override
    public final void a0(ArrayList arrayList, vjc vjcVar) {
        if (this.h == 0 && TextUtils.isEmpty(this.E)) {
            if (!this.H && this.w) {
                kic e = kic.e(-1, ki6.M0(2131747930, null));
                e.g = false;
                arrayList.add(e);
            }
        } else {
            ArrayList arrayList2 = this.f;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                jy4 jy4Var = new jy4(this, (byte) 23);
                int i2 = ut7.b;
                kic M = kic.M(ut7.class);
                M.y = longValue;
                M.H = jy4Var;
                arrayList.add(M);
            }
            if (arrayList2.isEmpty() && this.w && !this.r) {
                kic e2 = kic.e(-1, ki6.M0(2131747813, null));
                e2.g = false;
                arrayList.add(e2);
            }
            if (!this.s && this.w) {
                arrayList.add(kic.q(-2, 6));
            }
        }
        arrayList.add(kic.E(ki6.M0(2131747929, null)));
    }

    @Override
    public final CharSequence b0() {
        return ki6.M0(2131747931, null);
    }

    @Override
    public final void c0(kic kicVar, View view) {
        long j = kicVar.y;
        if (j != 0) {
            h0(j);
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        lva a = this.simpleActionBar.D().a(0, 2131232512);
        a.N();
        a.E0 = new y20(this, (byte) 17);
        this.F = a;
        a.setSearchFieldHint(ki6.M0(2131745476, null));
        k0();
        this.a.k(new cp7(this, (byte) 1));
        return this.fragmentView;
    }

    @Override
    public final boolean d0(kic kicVar, View view) {
        return false;
    }

    public final void e0(String str, TLObject tLObject, boolean z) {
        String str2;
        long j;
        int i = 0;
        this.x = 0;
        this.r = false;
        if (TextUtils.isEmpty(this.E)) {
            str2 = null;
        } else {
            str2 = this.E;
        }
        if (!TextUtils.equals(str, str2)) {
            return;
        }
        if (!(tLObject instanceof TL_feed.HiddenChannels)) {
            this.s = true;
            return;
        }
        TL_feed.HiddenChannels hiddenChannels = (TL_feed.HiddenChannels) tLObject;
        getMessagesController().k4(hiddenChannels.users, false);
        getMessagesController().d4(hiddenChannels.chats, false);
        ArrayList arrayList = this.f;
        if (z) {
            arrayList.clear();
        }
        ArrayList<TL_feed.HiddenChannel> arrayList2 = hiddenChannels.items;
        int size = arrayList2.size();
        while (i < size) {
            TL_feed.HiddenChannel hiddenChannel = arrayList2.get(i);
            i++;
            TLRPC.Peer peer = hiddenChannel.peer;
            if (peer == null) {
                j = 0;
            } else {
                j = -si3.n(peer);
            }
            if (j > 0 && !arrayList.contains(Long.valueOf(j))) {
                arrayList.add(Long.valueOf(j));
            }
        }
        String str3 = hiddenChannels.next_offset;
        this.n = str3;
        boolean isEmpty = TextUtils.isEmpty(str3);
        this.s = isEmpty;
        this.w = true;
        if (str == null) {
            this.h = hiddenChannels.count;
            if (z && isEmpty) {
                ArrayList arrayList3 = hu7.e(this.currentAccount).g;
                arrayList3.clear();
                arrayList3.addAll(arrayList);
            }
        }
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.h3.O(true);
        }
        k0();
    }

    public final void f0(int i, long j, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            return;
        }
        ArrayList arrayList = hu7.e(this.currentAccount).g;
        arrayList.remove(Long.valueOf(j));
        arrayList.add(0, Long.valueOf(j));
        if (!isFinishing()) {
            Long valueOf = Long.valueOf(j);
            ArrayList arrayList2 = this.f;
            if (!arrayList2.contains(valueOf)) {
                this.H = false;
                arrayList2.add(Math.min(i, arrayList2.size()), Long.valueOf(j));
                int i2 = this.h + 1;
                this.h = i2;
                ku7 ku7Var = this.e;
                if (ku7Var != null) {
                    ou7 ou7Var = ku7Var.b;
                    ou7Var.f = true;
                    ou7Var.I = i2;
                }
                za zaVar = this.a;
                if (zaVar != null) {
                    zaVar.h3.O(true);
                }
                k0();
                m41.b0(this).g0(tL_error, false);
                return;
            }
        }
        m41.e0(tL_error);
    }

    public final void g0(boolean z) {
        String str;
        String str2 = "";
        if (z) {
            if (this.x != 0) {
                getConnectionsManager().cancelRequest(this.x, true);
            }
            this.x = 0;
            this.r = false;
            this.n = "";
            this.s = false;
        }
        if (!this.r && !this.s) {
            this.r = true;
            if (TextUtils.isEmpty(this.E)) {
                str = null;
            } else {
                str = this.E;
            }
            TL_feed.TL_feed_getHiddenChannels tL_feed_getHiddenChannels = new TL_feed.TL_feed_getHiddenChannels();
            tL_feed_getHiddenChannels.query = str;
            String str3 = this.n;
            if (str3 != null) {
                str2 = str3;
            }
            tL_feed_getHiddenChannels.offset = str2;
            tL_feed_getHiddenChannels.limit = 50;
            this.x = getConnectionsManager().sendRequest(tL_feed_getHiddenChannels, new ik1(this, str, TextUtils.isEmpty(str2), (byte) 11));
        }
    }

    @Override
    public final gg9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(long j) {
        Bundle k = g37.k(j, "chat_id");
        if (getMessagesController().C(k, this, null, null)) {
            presentFragment(new gw1(k));
        }
    }

    public final void i0(String str) {
        long j;
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        if (TextUtils.equals(str, this.E)) {
            return;
        }
        this.E = str;
        da7 da7Var = this.y;
        if (da7Var != null) {
            bm.r(da7Var);
        }
        da7 da7Var2 = new da7(this, (byte) 18);
        this.y = da7Var2;
        if (str == null) {
            j = 0;
        } else {
            j = 300;
        }
        bm.g3(da7Var2, j);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(long j) {
        SpannableStringBuilder V2;
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.f;
        int indexOf = arrayList.indexOf(valueOf);
        if (arrayList.remove(Long.valueOf(j))) {
            int max = Math.max(0, this.h - 1);
            this.h = max;
            if (max == 0) {
                this.H = true;
            }
            hu7.m(this.currentAccount, j, new tt7(this, j, indexOf, (byte) 0), false);
            ku7 ku7Var = this.e;
            if (ku7Var != null) {
                int i = this.h;
                ou7 ou7Var = ku7Var.b;
                ou7Var.f = true;
                ou7Var.I = i;
            }
            this.a.h3.O(true);
            k0();
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
            e eVar = null;
            if (M0 == null) {
                V2 = null;
            } else {
                V2 = bm.V2(ki6.a0(null, null, 2131747917, M0.title));
            }
            if (this.h == 0) {
                if (getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
                }
                bm.g3(new ij7(this, eVar, V2, (byte) 13), 300L);
            } else if (V2 != null) {
                m41.b0(this).Q(2131624110, 36, V2).j();
            }
        }
    }

    public final void k0() {
        int i;
        lva lvaVar = this.F;
        if (lvaVar != null && !this.G) {
            if (this.h >= 7) {
                i = 0;
            } else {
                i = 8;
            }
            lvaVar.setVisibility(i);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        TLRPC.Chat Q;
        ArrayList arrayList = new ArrayList(hu7.e(this.currentAccount).g);
        ArrayList arrayList2 = this.f;
        arrayList2.addAll(arrayList);
        this.h = arrayList2.size();
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            Long l = (Long) obj;
            if (getMessagesController().M0(l) == null && (Q = getMessagesStorage().Q(l.longValue())) != null) {
                getMessagesController().b4(Q, true);
            }
        }
        g0(true);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        da7 da7Var = this.y;
        if (da7Var != null) {
            bm.r(da7Var);
        }
        if (this.x != 0) {
            getConnectionsManager().cancelRequest(this.x, true);
        }
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
