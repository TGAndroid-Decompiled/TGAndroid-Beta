package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ri2 extends nfc {
    public final chc e;
    public final long f;
    public final ahc h;
    public String n;
    public ira r;
    public boolean s = false;

    public ri2(chc chcVar, long j, ahc ahcVar) {
        this.e = chcVar;
        this.f = j;
        this.h = ahcVar;
        qi2 qi2Var = new qi2(this, (byte) 0);
        if (chcVar.b) {
            qi2Var.run();
        } else {
            chcVar.e.add(qi2Var);
        }
    }

    @Override
    public final void Z(ArrayList arrayList, lfc lfcVar) {
        int i;
        boolean z;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            cec c = cec.c(1, 2131232061, pf6.M0(2131751192, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(cec.D(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            cq1.o(2131751191, null, arrayList);
        }
        ArrayList arrayList2 = this.e.d;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (chat != null && !ne2.n0(chat)) {
                i2++;
                if (!TextUtils.isEmpty(this.n)) {
                    String lowerCase = this.n.toLowerCase();
                    String J3 = ol.J3(lowerCase);
                    String lowerCase2 = chat.title.toLowerCase();
                    String J32 = ol.J3(lowerCase2);
                    if (!lowerCase2.startsWith(lowerCase) && !dn9.t(" ", lowerCase, lowerCase2) && !J32.startsWith(J3) && !J32.contains(" ".concat(J3))) {
                    }
                }
                long j2 = chat.id;
                cec cecVar = new cec(11);
                cecVar.x = true;
                cecVar.y = -j2;
                if (j == j2) {
                    z = true;
                } else {
                    z = false;
                }
                cecVar.M(z);
                arrayList.add(cecVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i2 == 0) {
            cec c2 = cec.c(2, 2131232097, pf6.M0(2131751189, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(cec.D(null));
        ira iraVar = this.r;
        if (iraVar != null) {
            if (i2 > 5) {
                i = 0;
            } else {
                i = 8;
            }
            iraVar.setVisibility(i);
        }
    }

    @Override
    public final CharSequence a0() {
        return pf6.M0(2131751188, null);
    }

    @Override
    public final void b0(cec cecVar, View view) {
        int i = cecVar.d;
        ahc ahcVar = this.h;
        if (i == 1) {
            ahcVar.a(null);
            finishFragment();
        } else if (i == 2) {
            this.s = true;
            SharedPreferences e1 = zg7.e1();
            boolean z = d21.a;
            presentFragment(new u8(0));
            e1.edit().putBoolean("channel_intro", true).apply();
        } else if (cecVar.a == 12) {
            finishFragment();
            ahcVar.a(getMessagesController().M0(Long.valueOf(-cecVar.y)));
        }
    }

    @Override
    public final boolean c0(cec cecVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        hra E = this.simpleActionBar.E();
        getResourceProvider();
        ira a = E.a(0, 2131232506);
        a.N();
        a.E0 = new o20(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(pf6.M0(2131745551, null));
        this.r.setContentDescription(pf6.M0(2131745551, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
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
            chc chcVar = this.e;
            chcVar.b = false;
            chcVar.e.add(new qi2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
