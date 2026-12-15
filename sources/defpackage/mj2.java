package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class mj2 extends mjc {
    public final blc e;
    public final long f;
    public final ykc h;
    public String n;
    public fva r;
    public boolean s = false;

    public mj2(blc blcVar, long j, ykc ykcVar) {
        this.e = blcVar;
        this.f = j;
        this.h = ykcVar;
        lj2 lj2Var = new lj2(this, (byte) 0);
        if (blcVar.b) {
            lj2Var.run();
        } else {
            blcVar.e.add(lj2Var);
        }
    }

    @Override
    public final void a0(ArrayList arrayList, kjc kjcVar) {
        int i;
        boolean z;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            zhc c = zhc.c(1, 2131232063, fi6.M0(2131751194, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(zhc.E(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            arrayList.add(zhc.v(fi6.M0(2131751193, null)));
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
                    if (!lowerCase2.startsWith(lowerCase) && !ms9.s(" ", lowerCase, lowerCase2) && !L32.startsWith(L3) && !L32.contains(" ".concat(L3))) {
                    }
                }
                long j2 = chat.id;
                zhc zhcVar = new zhc(11);
                zhcVar.x = true;
                zhcVar.y = -j2;
                if (j == j2) {
                    z = true;
                } else {
                    z = false;
                }
                zhcVar.N(z);
                arrayList.add(zhcVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i2 == 0) {
            zhc c2 = zhc.c(2, 2131232099, fi6.M0(2131751191, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(zhc.E(null));
        fva fvaVar = this.r;
        if (fvaVar != null) {
            if (i2 > 5) {
                i = 0;
            } else {
                i = 8;
            }
            fvaVar.setVisibility(i);
        }
    }

    @Override
    public final CharSequence b0() {
        return fi6.M0(2131751190, null);
    }

    @Override
    public final void c0(zhc zhcVar, View view) {
        int i = zhcVar.d;
        ykc ykcVar = this.h;
        if (i == 1) {
            ykcVar.a(null);
            finishFragment();
        } else if (i == 2) {
            this.s = true;
            SharedPreferences e1 = ij7.e1();
            boolean z = o21.a;
            presentFragment(new x8(0));
            e1.edit().putBoolean("channel_intro", true).apply();
        } else if (zhcVar.a == 12) {
            finishFragment();
            ykcVar.a(getMessagesController().M0(Long.valueOf(-zhcVar.y)));
        }
    }

    @Override
    public final View createView(Context context) {
        eva D = this.simpleActionBar.D();
        getResourceProvider();
        fva a = D.a(0, 2131232512);
        a.N();
        a.E0 = new y20(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(fi6.M0(2131745476, null));
        this.r.setContentDescription(fi6.M0(2131745476, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final boolean d0(zhc zhcVar, View view) {
        return false;
    }

    @Override
    public final ag9 getListViewForSimpleGlass() {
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
            blc blcVar = this.e;
            blcVar.b = false;
            blcVar.e.add(new lj2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
