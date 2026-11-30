package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class lh2 extends ldc {
    public final afc e;
    public final long f;
    public final yec h;
    public String n;
    public kpa r;
    public boolean s = false;

    public lh2(afc afcVar, long j, yec yecVar) {
        this.e = afcVar;
        this.f = j;
        this.h = yecVar;
        kh2 kh2Var = new kh2(this, (byte) 0);
        if (afcVar.b) {
            kh2Var.run();
        } else {
            afcVar.e.add(kh2Var);
        }
    }

    @Override
    public final void Y(ArrayList arrayList, jdc jdcVar) {
        int i;
        boolean z;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            acc c = acc.c(1, 2131232061, xd6.M0(2131751192, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(acc.C(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            dp1.o(2131751191, null, arrayList);
        }
        ArrayList arrayList2 = this.e.d;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (chat != null && !gd2.n0(chat)) {
                i2++;
                if (!TextUtils.isEmpty(this.n)) {
                    String lowerCase = this.n.toLowerCase();
                    String J3 = hl.J3(lowerCase);
                    String lowerCase2 = chat.title.toLowerCase();
                    String J32 = hl.J3(lowerCase2);
                    if (!lowerCase2.startsWith(lowerCase) && !jl9.s(" ", lowerCase, lowerCase2) && !J32.startsWith(J3) && !J32.contains(" ".concat(J3))) {
                    }
                }
                long j2 = chat.id;
                acc accVar = new acc(11);
                accVar.x = true;
                accVar.y = -j2;
                if (j == j2) {
                    z = true;
                } else {
                    z = false;
                }
                accVar.L(z);
                arrayList.add(accVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i2 == 0) {
            acc c2 = acc.c(2, 2131232097, xd6.M0(2131751189, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(acc.C(null));
        kpa kpaVar = this.r;
        if (kpaVar != null) {
            if (i2 > 5) {
                i = 0;
            } else {
                i = 8;
            }
            kpaVar.setVisibility(i);
        }
    }

    @Override
    public final CharSequence Z() {
        return xd6.M0(2131751188, null);
    }

    @Override
    public final void a0(acc accVar, View view) {
        int i = accVar.d;
        yec yecVar = this.h;
        if (i == 1) {
            yecVar.a(null);
            finishFragment();
        } else if (i == 2) {
            this.s = true;
            SharedPreferences e1 = ef7.e1();
            boolean z = g11.a;
            presentFragment(new u8(0));
            e1.edit().putBoolean("channel_intro", true).apply();
        } else if (accVar.a == 12) {
            finishFragment();
            yecVar.a(getMessagesController().M0(Long.valueOf(-accVar.y)));
        }
    }

    @Override
    public final boolean b0(acc accVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        jpa u = this.simpleActionBar.u();
        getResourceProvider();
        kpa a = u.a(0, 2131232505);
        a.N();
        a.C0 = new q10(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(xd6.M0(2131745556, null));
        this.r.setContentDescription(xd6.M0(2131745556, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.u1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final ra9 getListViewForSimpleGlass() {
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
            afc afcVar = this.e;
            afcVar.b = false;
            afcVar.e.add(new kh2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
