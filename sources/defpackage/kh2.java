package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class kh2 extends ecc {
    public final tdc e;
    public final long f;
    public final rdc h;
    public String n;
    public doa r;
    public boolean s = false;

    public kh2(tdc tdcVar, long j, rdc rdcVar) {
        this.e = tdcVar;
        this.f = j;
        this.h = rdcVar;
        jh2 jh2Var = new jh2(this, (byte) 0);
        if (tdcVar.b) {
            jh2Var.run();
        } else {
            tdcVar.e.add(jh2Var);
        }
    }

    @Override
    public final void X(ArrayList arrayList, ccc cccVar) {
        int i;
        boolean z;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            tac c = tac.c(1, 2131232061, sc6.M0(2131751192, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(tac.C(null));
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
            if (chat != null && !fd2.n0(chat)) {
                i2++;
                if (!TextUtils.isEmpty(this.n)) {
                    String lowerCase = this.n.toLowerCase();
                    String J3 = gl.J3(lowerCase);
                    String lowerCase2 = chat.title.toLowerCase();
                    String J32 = gl.J3(lowerCase2);
                    if (!lowerCase2.startsWith(lowerCase) && !ck9.t(" ", lowerCase, lowerCase2) && !J32.startsWith(J3) && !J32.contains(" ".concat(J3))) {
                    }
                }
                long j2 = chat.id;
                tac tacVar = new tac(11);
                tacVar.x = true;
                tacVar.y = -j2;
                if (j == j2) {
                    z = true;
                } else {
                    z = false;
                }
                tacVar.L(z);
                arrayList.add(tacVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i2 == 0) {
            tac c2 = tac.c(2, 2131232097, sc6.M0(2131751189, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(tac.C(null));
        doa doaVar = this.r;
        if (doaVar != null) {
            if (i2 > 5) {
                i = 0;
            } else {
                i = 8;
            }
            doaVar.setVisibility(i);
        }
    }

    @Override
    public final CharSequence Y() {
        return sc6.M0(2131751188, null);
    }

    @Override
    public final void Z(tac tacVar, View view) {
        int i = tacVar.d;
        rdc rdcVar = this.h;
        if (i == 1) {
            rdcVar.a(null);
            finishFragment();
        } else if (i == 2) {
            this.s = true;
            SharedPreferences e1 = ce7.e1();
            boolean z = g11.a;
            presentFragment(new u8(0));
            e1.edit().putBoolean("channel_intro", true).apply();
        } else if (tacVar.a == 12) {
            finishFragment();
            rdcVar.a(getMessagesController().M0(Long.valueOf(-tacVar.y)));
        }
    }

    @Override
    public final boolean a0(tac tacVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        coa v = this.simpleActionBar.v();
        getResourceProvider();
        doa a = v.a(0, 2131232505);
        a.N();
        a.C0 = new q10(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(sc6.M0(2131745556, null));
        this.r.setContentDescription(sc6.M0(2131745556, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.u1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final l99 getListViewForSimpleGlass() {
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
            tdc tdcVar = this.e;
            tdcVar.b = false;
            tdcVar.e.add(new jh2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
