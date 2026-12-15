package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class mj2 extends tjc {
    public final ilc e;
    public final long f;
    public final flc h;
    public String n;
    public iva r;
    public boolean s = false;

    public mj2(ilc ilcVar, long j, flc flcVar) {
        this.e = ilcVar;
        this.f = j;
        this.h = flcVar;
        lj2 lj2Var = new lj2(this, (byte) 0);
        if (ilcVar.b) {
            lj2Var.run();
        } else {
            ilcVar.e.add(lj2Var);
        }
    }

    @Override
    public final void a0(ArrayList arrayList, rjc rjcVar) {
        int i;
        boolean z;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            gic c = gic.c(1, 2131232063, hi6.M0(2131751194, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(gic.E(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            arrayList.add(gic.v(hi6.M0(2131751193, null)));
        }
        ArrayList arrayList2 = this.e.d;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (chat != null && !bf2.n0(chat)) {
                i2++;
                if (!TextUtils.isEmpty(this.n)) {
                    String lowerCase = this.n.toLowerCase();
                    String L3 = bm.L3(lowerCase);
                    String lowerCase2 = chat.title.toLowerCase();
                    String L32 = bm.L3(lowerCase2);
                    if (!lowerCase2.startsWith(lowerCase) && !ps9.s(" ", lowerCase, lowerCase2) && !L32.startsWith(L3) && !L32.contains(" ".concat(L3))) {
                    }
                }
                long j2 = chat.id;
                gic gicVar = new gic(11);
                gicVar.x = true;
                gicVar.y = -j2;
                if (j == j2) {
                    z = true;
                } else {
                    z = false;
                }
                gicVar.N(z);
                arrayList.add(gicVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i2 == 0) {
            gic c2 = gic.c(2, 2131232099, hi6.M0(2131751191, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(gic.E(null));
        iva ivaVar = this.r;
        if (ivaVar != null) {
            if (i2 > 5) {
                i = 0;
            } else {
                i = 8;
            }
            ivaVar.setVisibility(i);
        }
    }

    @Override
    public final CharSequence b0() {
        return hi6.M0(2131751190, null);
    }

    @Override
    public final void c0(gic gicVar, View view) {
        int i = gicVar.d;
        flc flcVar = this.h;
        if (i == 1) {
            flcVar.a(null);
            finishFragment();
        } else if (i == 2) {
            this.s = true;
            SharedPreferences e1 = lj7.e1();
            boolean z = o21.a;
            presentFragment(new x8(0));
            e1.edit().putBoolean("channel_intro", true).apply();
        } else if (gicVar.a == 12) {
            finishFragment();
            flcVar.a(getMessagesController().M0(Long.valueOf(-gicVar.y)));
        }
    }

    @Override
    public final View createView(Context context) {
        hva D = this.simpleActionBar.D();
        getResourceProvider();
        iva a = D.a(0, 2131232512);
        a.N();
        a.E0 = new y20(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(hi6.M0(2131745476, null));
        this.r.setContentDescription(hi6.M0(2131745476, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final boolean d0(gic gicVar, View view) {
        return false;
    }

    @Override
    public final dg9 getListViewForSimpleGlass() {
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
            ilc ilcVar = this.e;
            ilcVar.b = false;
            ilcVar.e.add(new lj2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
