package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class mj2 extends vjc {
    public final klc e;
    public final long f;
    public final ilc h;
    public String n;
    public jva r;
    public boolean s = false;

    public mj2(klc klcVar, long j, ilc ilcVar) {
        this.e = klcVar;
        this.f = j;
        this.h = ilcVar;
        lj2 lj2Var = new lj2(this, (byte) 0);
        if (klcVar.b) {
            lj2Var.run();
        } else {
            klcVar.e.add(lj2Var);
        }
    }

    @Override
    public final void a0(ArrayList arrayList, tjc tjcVar) {
        int i;
        boolean z;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            iic c = iic.c(1, 2131232063, ii6.M0(2131751194, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(iic.E(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            arrayList.add(iic.v(ii6.M0(2131751193, null)));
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
                    if (!lowerCase2.startsWith(lowerCase) && !qs9.s(" ", lowerCase, lowerCase2) && !L32.startsWith(L3) && !L32.contains(" ".concat(L3))) {
                    }
                }
                long j2 = chat.id;
                iic iicVar = new iic(11);
                iicVar.x = true;
                iicVar.y = -j2;
                if (j == j2) {
                    z = true;
                } else {
                    z = false;
                }
                iicVar.N(z);
                arrayList.add(iicVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i2 == 0) {
            iic c2 = iic.c(2, 2131232099, ii6.M0(2131751191, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(iic.E(null));
        jva jvaVar = this.r;
        if (jvaVar != null) {
            if (i2 > 5) {
                i = 0;
            } else {
                i = 8;
            }
            jvaVar.setVisibility(i);
        }
    }

    @Override
    public final CharSequence b0() {
        return ii6.M0(2131751190, null);
    }

    @Override
    public final void c0(iic iicVar, View view) {
        int i = iicVar.d;
        ilc ilcVar = this.h;
        if (i == 1) {
            ilcVar.a(null);
            finishFragment();
        } else if (i == 2) {
            this.s = true;
            SharedPreferences e1 = mj7.e1();
            boolean z = o21.a;
            presentFragment(new x8(0));
            e1.edit().putBoolean("channel_intro", true).apply();
        } else if (iicVar.a == 12) {
            finishFragment();
            ilcVar.a(getMessagesController().M0(Long.valueOf(-iicVar.y)));
        }
    }

    @Override
    public final View createView(Context context) {
        iva D = this.simpleActionBar.D();
        getResourceProvider();
        jva a = D.a(0, 2131232512);
        a.N();
        a.E0 = new y20(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(ii6.M0(2131745476, null));
        this.r.setContentDescription(ii6.M0(2131745476, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final boolean d0(iic iicVar, View view) {
        return false;
    }

    @Override
    public final eg9 getListViewForSimpleGlass() {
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
            klc klcVar = this.e;
            klcVar.b = false;
            klcVar.e.add(new lj2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
