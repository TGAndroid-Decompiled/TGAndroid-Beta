package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ji2 extends pcc {
    public final eec e;
    public final long f;
    public final cec h;
    public String n;
    public moa r;
    public boolean s = false;

    public ji2(eec eecVar, long j, cec cecVar) {
        this.e = eecVar;
        this.f = j;
        this.h = cecVar;
        ii2 ii2Var = new ii2(this, (byte) 0);
        if (eecVar.b) {
            ii2Var.run();
        } else {
            eecVar.e.add(ii2Var);
        }
    }

    @Override
    public final void Z(ArrayList arrayList, ncc nccVar) {
        int i;
        boolean z;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            ebc c = ebc.c(1, 2131232059, nd6.M0(2131751168, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(ebc.C(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            bq1.o(2131751167, null, arrayList);
        }
        ArrayList arrayList2 = this.e.d;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (chat != null && !de2.n0(chat)) {
                i2++;
                if (!TextUtils.isEmpty(this.n)) {
                    String lowerCase = this.n.toLowerCase();
                    String I3 = hm.I3(lowerCase);
                    String lowerCase2 = chat.title.toLowerCase();
                    String I32 = hm.I3(lowerCase2);
                    if (!lowerCase2.startsWith(lowerCase) && !mk9.t(" ", lowerCase, lowerCase2) && !I32.startsWith(I3) && !I32.contains(" ".concat(I3))) {
                    }
                }
                long j2 = chat.id;
                ebc ebcVar = new ebc(11);
                ebcVar.x = true;
                ebcVar.y = -j2;
                if (j == j2) {
                    z = true;
                } else {
                    z = false;
                }
                ebcVar.L(z);
                arrayList.add(ebcVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i2 == 0) {
            ebc c2 = ebc.c(2, 2131232095, nd6.M0(2131751165, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(ebc.C(null));
        moa moaVar = this.r;
        if (moaVar != null) {
            if (i2 > 5) {
                i = 0;
            } else {
                i = 8;
            }
            moaVar.setVisibility(i);
        }
    }

    @Override
    public final CharSequence a0() {
        return nd6.M0(2131751164, null);
    }

    @Override
    public final void b0(ebc ebcVar, View view) {
        int i = ebcVar.d;
        cec cecVar = this.h;
        if (i == 1) {
            cecVar.a(null);
            finishFragment();
        } else if (i == 2) {
            this.s = true;
            SharedPreferences f1 = ye7.f1();
            boolean z = f21.a;
            presentFragment(new u8(0));
            f1.edit().putBoolean("channel_intro", true).apply();
        } else if (ebcVar.a == 12) {
            finishFragment();
            cecVar.a(getMessagesController().N0(Long.valueOf(-ebcVar.y)));
        }
    }

    @Override
    public final boolean c0(ebc ebcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        loa v = this.simpleActionBar.v();
        getResourceProvider();
        moa a = v.a(0, 2131232503);
        a.N();
        a.C0 = new q20(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(nd6.M0(2131745532, null));
        this.r.setContentDescription(nd6.M0(2131745532, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.t1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final u99 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (this.s) {
            eec eecVar = this.e;
            eecVar.b = false;
            eecVar.e.add(new ii2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
