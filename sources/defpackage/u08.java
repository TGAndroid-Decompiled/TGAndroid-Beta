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
import org.telegram.tlgen.TLMethod_feed_getHiddenChannels;
import org.telegram.ui.ActionBar.e;
public final class u08 extends ltc {
    public String H;
    public c4b I;
    public boolean J;
    public boolean K;
    public final j18 e;
    public int h;
    public boolean r;
    public boolean s;
    public boolean w;
    public int x;
    public r17 y;
    public final ArrayList f = new ArrayList();
    public String n = "";

    public u08(j18 j18Var) {
        this.e = j18Var;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        c4b a = this.simpleActionBar.F().a(0, 2131232517);
        a.N();
        a.H0 = new j40(this, (byte) 17);
        this.I = a;
        a.setSearchFieldHint(uo6.M0(2131745398, null));
        q0();
        this.a.l(new wj7(this, (byte) 2));
        return this.fragmentView;
    }

    @Override
    public final void g0(ArrayList arrayList, jtc jtcVar) {
        if (this.h == 0 && TextUtils.isEmpty(this.H)) {
            if (!this.K && this.w) {
                yrc e = yrc.e(-1, uo6.M0(2131747853, null));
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
                m35 m35Var = new m35(this, (byte) 23);
                int i2 = t08.b;
                yrc M = yrc.M(t08.class);
                M.y = longValue;
                M.H = m35Var;
                arrayList.add(M);
            }
            if (arrayList2.isEmpty() && this.w && !this.r) {
                yrc e2 = yrc.e(-1, uo6.M0(2131747736, null));
                e2.g = false;
                arrayList.add(e2);
            }
            if (!this.s && this.w) {
                arrayList.add(yrc.q(-2, 6));
            }
        }
        arrayList.add(yrc.E(uo6.M0(2131747852, null)));
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final CharSequence h0() {
        return uo6.M0(2131747854, null);
    }

    @Override
    public final void i0(yrc yrcVar, View view) {
        long j = yrcVar.y;
        if (j != 0) {
            n0(j);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(yrc yrcVar, View view) {
        return false;
    }

    public final void k0(String str, TLObject tLObject, boolean z) {
        String str2;
        long j;
        int i = 0;
        this.x = 0;
        this.r = false;
        if (TextUtils.isEmpty(this.H)) {
            str2 = null;
        } else {
            str2 = this.H;
        }
        if (!TextUtils.equals(str, str2)) {
            return;
        }
        if (!(tLObject instanceof TL_feed.HiddenChannels)) {
            this.s = true;
            return;
        }
        TL_feed.HiddenChannels hiddenChannels = (TL_feed.HiddenChannels) tLObject;
        getMessagesController().p4(hiddenChannels.users, false);
        getMessagesController().i4(hiddenChannels.chats, false);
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
                j = -im3.n(peer);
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
                ArrayList arrayList3 = g18.e(this.currentAccount).g;
                arrayList3.clear();
                arrayList3.addAll(arrayList);
            }
        }
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.j3.O(true);
        }
        q0();
    }

    public final void l0(int i, long j, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            return;
        }
        ArrayList arrayList = g18.e(this.currentAccount).g;
        arrayList.remove(Long.valueOf(j));
        arrayList.add(0, Long.valueOf(j));
        if (!isFinishing()) {
            Long valueOf = Long.valueOf(j);
            ArrayList arrayList2 = this.f;
            if (!arrayList2.contains(valueOf)) {
                this.K = false;
                arrayList2.add(Math.min(i, arrayList2.size()), Long.valueOf(j));
                int i2 = this.h + 1;
                this.h = i2;
                j18 j18Var = this.e;
                if (j18Var != null) {
                    n18 n18Var = j18Var.b;
                    n18Var.f = true;
                    n18Var.L = i2;
                }
                za zaVar = this.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                }
                q0();
                b61.b0(this).g0(tL_error, false);
                return;
            }
        }
        b61.e0(tL_error);
    }

    public final void m0(boolean z) {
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
            if (TextUtils.isEmpty(this.H)) {
                str = null;
            } else {
                str = this.H;
            }
            TLMethod_feed_getHiddenChannels tLMethod_feed_getHiddenChannels = new TLMethod_feed_getHiddenChannels();
            tLMethod_feed_getHiddenChannels.query = str;
            String str3 = this.n;
            if (str3 != null) {
                str2 = str3;
            }
            tLMethod_feed_getHiddenChannels.offset = str2;
            tLMethod_feed_getHiddenChannels.limit = 50;
            this.x = getConnectionsManager().sendRequest(tLMethod_feed_getHiddenChannels, new am1(this, str, TextUtils.isEmpty(str2), (byte) 11));
        }
    }

    public final void n0(long j) {
        Bundle j2 = jz6.j(j, "chat_id");
        if (getMessagesController().C(j2, this, null, null)) {
            presentFragment(new wx1(j2));
        }
    }

    public final void o0(String str) {
        long j;
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        if (TextUtils.equals(str, this.H)) {
            return;
        }
        this.H = str;
        r17 r17Var = this.y;
        if (r17Var != null) {
            cn.r(r17Var);
        }
        r17 r17Var2 = new r17(this, (byte) 27);
        this.y = r17Var2;
        if (str == null) {
            j = 0;
        } else {
            j = 300;
        }
        cn.h3(r17Var2, j);
    }

    @Override
    public final boolean onFragmentCreate() {
        TLRPC.Chat Q;
        ArrayList arrayList = new ArrayList(g18.e(this.currentAccount).g);
        ArrayList arrayList2 = this.f;
        arrayList2.addAll(arrayList);
        this.h = arrayList2.size();
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            Long l = (Long) obj;
            if (getMessagesController().O0(l) == null && (Q = getMessagesStorage().Q(l.longValue())) != null) {
                getMessagesController().g4(Q, true);
            }
        }
        m0(true);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        r17 r17Var = this.y;
        if (r17Var != null) {
            cn.r(r17Var);
        }
        if (this.x != 0) {
            getConnectionsManager().cancelRequest(this.x, true);
        }
        super.onFragmentDestroy();
    }

    public final void p0(long j) {
        SpannableStringBuilder W2;
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.f;
        int indexOf = arrayList.indexOf(valueOf);
        if (arrayList.remove(Long.valueOf(j))) {
            int max = Math.max(0, this.h - 1);
            this.h = max;
            if (max == 0) {
                this.K = true;
            }
            g18.m(this.currentAccount, j, new s08(this, j, indexOf, (byte) 0), false);
            j18 j18Var = this.e;
            if (j18Var != null) {
                int i = this.h;
                n18 n18Var = j18Var.b;
                n18Var.f = true;
                n18Var.L = i;
            }
            this.a.j3.O(true);
            q0();
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(j));
            e eVar = null;
            if (O0 == null) {
                W2 = null;
            } else {
                W2 = cn.W2(uo6.a0(null, null, 2131747840, O0.title));
            }
            if (this.h == 0) {
                if (getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
                }
                cn.h3(new gn7(this, eVar, W2, (byte) 18), 300L);
            } else if (W2 != null) {
                b61.b0(this).Q(2131624127, 36, W2).j();
            }
        }
    }

    public final void q0() {
        int i;
        c4b c4bVar = this.I;
        if (c4bVar != null && !this.J) {
            if (this.h >= 7) {
                i = 0;
            } else {
                i = 8;
            }
            c4bVar.setVisibility(i);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
