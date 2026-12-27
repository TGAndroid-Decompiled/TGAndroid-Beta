package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class e18 extends yde {
    public String H;
    public u4b I;
    public boolean J;
    public boolean K;
    public final s18 e;
    public int h;
    public boolean r;
    public boolean s;
    public boolean w;
    public int x;
    public c57 y;
    public final ArrayList f = new ArrayList();
    public String n = "";

    public e18(s18 s18Var) {
        this.e = s18Var;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        u4b a = this.simpleActionBar.E().a(0, 2131232517);
        a.N();
        a.H0 = new h40(this, (byte) 17);
        this.I = a;
        a.setSearchFieldHint(qo6.M0(2131745398, null));
        r0();
        this.a.l(new bk7(this, (byte) 2));
        return this.fragmentView;
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void h0(ArrayList arrayList, wde wdeVar) {
        if (this.h == 0 && TextUtils.isEmpty(this.H)) {
            if (!this.K && this.w) {
                lce e = lce.e(-1, qo6.M0(2131747853, null));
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
                j35 j35Var = new j35(this, (byte) 23);
                int i2 = d18.b;
                lce M = lce.M(d18.class);
                M.y = longValue;
                M.H = j35Var;
                arrayList.add(M);
            }
            if (arrayList2.isEmpty() && this.w && !this.r) {
                lce e2 = lce.e(-1, qo6.M0(2131747736, null));
                e2.g = false;
                arrayList.add(e2);
            }
            if (!this.s && this.w) {
                arrayList.add(lce.q(-2, 6));
            }
        }
        arrayList.add(lce.E(qo6.M0(2131747852, null)));
    }

    @Override
    public final CharSequence i0() {
        return qo6.M0(2131747854, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(lce lceVar, View view) {
        long j = lceVar.y;
        if (j != 0) {
            o0(j);
        }
    }

    @Override
    public final boolean k0(lce lceVar, View view) {
        return false;
    }

    public final void l0(String str, TLObject tLObject, boolean z) {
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
        if (!(tLObject instanceof xjc)) {
            this.s = true;
            return;
        }
        xjc xjcVar = (xjc) tLObject;
        getMessagesController().q4(xjcVar.users, false);
        getMessagesController().j4(xjcVar.chats, false);
        ArrayList arrayList = this.f;
        if (z) {
            arrayList.clear();
        }
        ArrayList<wjc> arrayList2 = xjcVar.items;
        int size = arrayList2.size();
        while (i < size) {
            wjc wjcVar = arrayList2.get(i);
            i++;
            TLRPC.Peer peer = wjcVar.peer;
            if (peer == null) {
                j = 0;
            } else {
                j = -dm3.n(peer);
            }
            if (j > 0 && !arrayList.contains(Long.valueOf(j))) {
                arrayList.add(Long.valueOf(j));
            }
        }
        String str3 = xjcVar.next_offset;
        this.n = str3;
        boolean isEmpty = TextUtils.isEmpty(str3);
        this.s = isEmpty;
        this.w = true;
        if (str == null) {
            this.h = xjcVar.count;
            if (z && isEmpty) {
                ArrayList arrayList3 = p18.e(this.currentAccount).g;
                arrayList3.clear();
                arrayList3.addAll(arrayList);
            }
        }
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.j3.O(true);
        }
        r0();
    }

    public final void m0(int i, long j, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            return;
        }
        ArrayList arrayList = p18.e(this.currentAccount).g;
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
                s18 s18Var = this.e;
                if (s18Var != null) {
                    w18 w18Var = s18Var.b;
                    w18Var.f = true;
                    w18Var.L = i2;
                }
                za zaVar = this.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                }
                r0();
                x51.b0(this).g0(tL_error, false);
                return;
            }
        }
        x51.e0(tL_error);
    }

    public final void n0(boolean z) {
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
            ?? tLMethod = new TLMethod();
            tLMethod.query = str;
            String str3 = this.n;
            if (str3 != null) {
                str2 = str3;
            }
            tLMethod.offset = str2;
            tLMethod.limit = 50;
            this.x = getConnectionsManager().sendRequest(tLMethod, new wl1(this, str, TextUtils.isEmpty(str2), (byte) 11));
        }
    }

    public final void o0(long j) {
        Bundle j2 = qz6.j(j, "chat_id");
        if (getMessagesController().C(j2, this, null, null)) {
            presentFragment(new rx1(j2));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        TLRPC.Chat R;
        ArrayList arrayList = new ArrayList(p18.e(this.currentAccount).g);
        ArrayList arrayList2 = this.f;
        arrayList2.addAll(arrayList);
        this.h = arrayList2.size();
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            Long l = (Long) obj;
            if (getMessagesController().O0(l) == null && (R = getMessagesStorage().R(l.longValue())) != null) {
                getMessagesController().h4(R, true);
            }
        }
        n0(true);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        c57 c57Var = this.y;
        if (c57Var != null) {
            an.r(c57Var);
        }
        if (this.x != 0) {
            getConnectionsManager().cancelRequest(this.x, true);
        }
        super.onFragmentDestroy();
    }

    public final void p0(String str) {
        long j;
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        if (TextUtils.equals(str, this.H)) {
            return;
        }
        this.H = str;
        c57 c57Var = this.y;
        if (c57Var != null) {
            an.r(c57Var);
        }
        c57 c57Var2 = new c57(this, (byte) 25);
        this.y = c57Var2;
        if (str == null) {
            j = 0;
        } else {
            j = 300;
        }
        an.i3(c57Var2, j);
    }

    public final void q0(long j) {
        SpannableStringBuilder X2;
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.f;
        int indexOf = arrayList.indexOf(valueOf);
        if (arrayList.remove(Long.valueOf(j))) {
            int max = Math.max(0, this.h - 1);
            this.h = max;
            if (max == 0) {
                this.K = true;
            }
            p18.m(this.currentAccount, j, new c18(this, j, indexOf, (byte) 0), false);
            s18 s18Var = this.e;
            if (s18Var != null) {
                int i = this.h;
                w18 w18Var = s18Var.b;
                w18Var.f = true;
                w18Var.L = i;
            }
            this.a.j3.O(true);
            r0();
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(j));
            e eVar = null;
            if (O0 == null) {
                X2 = null;
            } else {
                X2 = an.X2(qo6.a0(null, null, 2131747840, O0.title));
            }
            if (this.h == 0) {
                if (getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
                }
                an.i3(new rn7(this, eVar, X2, (byte) 18), 300L);
            } else if (X2 != null) {
                x51.b0(this).Q(2131624127, 36, X2).j();
            }
        }
    }

    public final void r0() {
        int i;
        u4b u4bVar = this.I;
        if (u4bVar != null && !this.J) {
            if (this.h >= 7) {
                i = 0;
            } else {
                i = 8;
            }
            u4bVar.setVisibility(i);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
