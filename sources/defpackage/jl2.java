package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class jl2 extends yde {
    public final qfe e;
    public final long f;
    public final ofe h;
    public String n;
    public u4b r;
    public boolean s = false;

    public jl2(qfe qfeVar, long j, ofe ofeVar) {
        this.e = qfeVar;
        this.f = j;
        this.h = ofeVar;
        il2 il2Var = new il2(this, (byte) 0);
        if (qfeVar.b) {
            il2Var.run();
        } else {
            qfeVar.e.add(il2Var);
        }
    }

    @Override
    public final View createView(Context context) {
        t4b E = this.simpleActionBar.E();
        getResourceProvider();
        u4b a = E.a(0, 2131232517);
        a.N();
        a.H0 = new h40(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(qo6.M0(2131745398, null));
        this.r.setContentDescription(qo6.M0(2131745398, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void h0(ArrayList arrayList, wde wdeVar) {
        int i;
        boolean z;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            lce c = lce.c(1, 2131232068, qo6.M0(2131751158, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(lce.E(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            arrayList.add(lce.v(qo6.M0(2131751157, null)));
        }
        ArrayList arrayList2 = this.e.d;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (chat != null && !yg2.n0(chat)) {
                i2++;
                if (!TextUtils.isEmpty(this.n)) {
                    String lowerCase = this.n.toLowerCase();
                    String N3 = an.N3(lowerCase);
                    String lowerCase2 = chat.title.toLowerCase();
                    String N32 = an.N3(lowerCase2);
                    if (!lowerCase2.startsWith(lowerCase) && !de9.s(" ", lowerCase, lowerCase2) && !N32.startsWith(N3) && !N32.contains(" ".concat(N3))) {
                    }
                }
                long j2 = chat.id;
                lce lceVar = new lce(11);
                lceVar.x = true;
                lceVar.y = -j2;
                if (j == j2) {
                    z = true;
                } else {
                    z = false;
                }
                lceVar.N(z);
                arrayList.add(lceVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i2 == 0) {
            lce c2 = lce.c(2, 2131232104, qo6.M0(2131751155, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(lce.E(null));
        u4b u4bVar = this.r;
        if (u4bVar != null) {
            if (i2 > 5) {
                i = 0;
            } else {
                i = 8;
            }
            u4bVar.setVisibility(i);
        }
    }

    @Override
    public final CharSequence i0() {
        return qo6.M0(2131751154, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(lce lceVar, View view) {
        int i = lceVar.d;
        ofe ofeVar = this.h;
        if (i == 1) {
            ofeVar.a(null);
            finishFragment();
        } else if (i == 2) {
            this.s = true;
            SharedPreferences g1 = kq7.g1();
            boolean z = a41.a;
            presentFragment(new x8(0));
            g1.edit().putBoolean("channel_intro", true).apply();
        } else if (lceVar.a == 12) {
            finishFragment();
            ofeVar.a(getMessagesController().O0(Long.valueOf(-lceVar.y)));
        }
    }

    @Override
    public final boolean k0(lce lceVar, View view) {
        return false;
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (this.s) {
            qfe qfeVar = this.e;
            qfeVar.b = false;
            qfeVar.e.add(new il2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
