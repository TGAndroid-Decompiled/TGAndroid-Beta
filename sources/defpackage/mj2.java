package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class mj2 extends xjc {
    public final mlc e;
    public final long f;
    public final klc h;
    public String n;
    public lva r;
    public boolean s = false;

    public mj2(mlc mlcVar, long j, klc klcVar) {
        this.e = mlcVar;
        this.f = j;
        this.h = klcVar;
        lj2 lj2Var = new lj2(this, (byte) 0);
        if (mlcVar.b) {
            lj2Var.run();
        } else {
            mlcVar.e.add(lj2Var);
        }
    }

    @Override
    public final void a0(ArrayList arrayList, vjc vjcVar) {
        int i;
        boolean z;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            kic c = kic.c(1, 2131232063, ki6.M0(2131751194, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(kic.E(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            arrayList.add(kic.v(ki6.M0(2131751193, null)));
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
                    if (!lowerCase2.startsWith(lowerCase) && !ss9.s(" ", lowerCase, lowerCase2) && !L32.startsWith(L3) && !L32.contains(" ".concat(L3))) {
                    }
                }
                long j2 = chat.id;
                kic kicVar = new kic(11);
                kicVar.x = true;
                kicVar.y = -j2;
                if (j == j2) {
                    z = true;
                } else {
                    z = false;
                }
                kicVar.N(z);
                arrayList.add(kicVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i2 == 0) {
            kic c2 = kic.c(2, 2131232099, ki6.M0(2131751191, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(kic.E(null));
        lva lvaVar = this.r;
        if (lvaVar != null) {
            if (i2 > 5) {
                i = 0;
            } else {
                i = 8;
            }
            lvaVar.setVisibility(i);
        }
    }

    @Override
    public final CharSequence b0() {
        return ki6.M0(2131751190, null);
    }

    @Override
    public final void c0(kic kicVar, View view) {
        int i = kicVar.d;
        klc klcVar = this.h;
        if (i == 1) {
            klcVar.a(null);
            finishFragment();
        } else if (i == 2) {
            this.s = true;
            SharedPreferences e1 = oj7.e1();
            boolean z = o21.a;
            presentFragment(new x8(0));
            e1.edit().putBoolean("channel_intro", true).apply();
        } else if (kicVar.a == 12) {
            finishFragment();
            klcVar.a(getMessagesController().M0(Long.valueOf(-kicVar.y)));
        }
    }

    @Override
    public final View createView(Context context) {
        kva D = this.simpleActionBar.D();
        getResourceProvider();
        lva a = D.a(0, 2131232512);
        a.N();
        a.E0 = new y20(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(ki6.M0(2131745476, null));
        this.r.setContentDescription(ki6.M0(2131745476, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final boolean d0(kic kicVar, View view) {
        return false;
    }

    @Override
    public final gg9 getListViewForSimpleGlass() {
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
            mlc mlcVar = this.e;
            mlcVar.b = false;
            mlcVar.e.add(new lj2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
