package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class aj2 extends dic {
    public final sjc e;
    public final long f;
    public final pjc h;
    public String n;
    public eua r;
    public boolean s = false;

    public aj2(sjc sjcVar, long j, pjc pjcVar) {
        this.e = sjcVar;
        this.f = j;
        this.h = pjcVar;
        zi2 zi2Var = new zi2(this, (byte) 0);
        if (sjcVar.b) {
            zi2Var.run();
        } else {
            sjcVar.e.add(zi2Var);
        }
    }

    @Override
    public final void Z(ArrayList arrayList, bic bicVar) {
        int i;
        boolean z;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            sgc c = sgc.c(1, 2131232063, kh6.M0(2131751193, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(sgc.D(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            arrayList.add(sgc.v(kh6.M0(2131751192, null)));
        }
        ArrayList arrayList2 = this.e.d;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (chat != null && !we2.n0(chat)) {
                i2++;
                if (!TextUtils.isEmpty(this.n)) {
                    String lowerCase = this.n.toLowerCase();
                    String L3 = bm.L3(lowerCase);
                    String lowerCase2 = chat.title.toLowerCase();
                    String L32 = bm.L3(lowerCase2);
                    if (!lowerCase2.startsWith(lowerCase) && !op9.t(" ", lowerCase, lowerCase2) && !L32.startsWith(L3) && !L32.contains(" ".concat(L3))) {
                    }
                }
                long j2 = chat.id;
                sgc sgcVar = new sgc(11);
                sgcVar.x = true;
                sgcVar.y = -j2;
                if (j == j2) {
                    z = true;
                } else {
                    z = false;
                }
                sgcVar.M(z);
                arrayList.add(sgcVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i2 == 0) {
            sgc c2 = sgc.c(2, 2131232099, kh6.M0(2131751190, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(sgc.D(null));
        eua euaVar = this.r;
        if (euaVar != null) {
            if (i2 > 5) {
                i = 0;
            } else {
                i = 8;
            }
            euaVar.setVisibility(i);
        }
    }

    @Override
    public final CharSequence a0() {
        return kh6.M0(2131751189, null);
    }

    @Override
    public final void b0(sgc sgcVar, View view) {
        int i = sgcVar.d;
        pjc pjcVar = this.h;
        if (i == 1) {
            pjcVar.a(null);
            finishFragment();
        } else if (i == 2) {
            this.s = true;
            SharedPreferences e1 = xi7.e1();
            boolean z = o21.a;
            presentFragment(new w8(0));
            e1.edit().putBoolean("channel_intro", true).apply();
        } else if (sgcVar.a == 12) {
            finishFragment();
            pjcVar.a(getMessagesController().M0(Long.valueOf(-sgcVar.y)));
        }
    }

    @Override
    public final boolean c0(sgc sgcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        dua E = this.simpleActionBar.E();
        getResourceProvider();
        eua a = E.a(0, 2131232512);
        a.N();
        a.E0 = new z20(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(kh6.M0(2131745500, null));
        this.r.setContentDescription(kh6.M0(2131745500, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final hf9 getListViewForSimpleGlass() {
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
            sjc sjcVar = this.e;
            sjcVar.b = false;
            sjcVar.e.add(new zi2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
