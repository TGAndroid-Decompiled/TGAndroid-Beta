package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ei2 extends nec {
    public final cgc e;
    public final long f;
    public final agc h;
    public String n;
    public oqa r;
    public boolean s = false;

    public ei2(cgc cgcVar, long j, agc agcVar) {
        this.e = cgcVar;
        this.f = j;
        this.h = agcVar;
        di2 di2Var = new di2(this, (byte) 0);
        if (cgcVar.b) {
            di2Var.run();
        } else {
            cgcVar.e.add(di2Var);
        }
    }

    @Override
    public final void Y(ArrayList arrayList, lec lecVar) {
        int i;
        boolean z;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            cdc c = cdc.c(1, 2131232061, ue6.M0(2131751192, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(cdc.C(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            pp1.o(2131751191, null, arrayList);
        }
        ArrayList arrayList2 = this.e.d;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (chat != null && !ae2.n0(chat)) {
                i2++;
                if (!TextUtils.isEmpty(this.n)) {
                    String lowerCase = this.n.toLowerCase();
                    String J3 = gl.J3(lowerCase);
                    String lowerCase2 = chat.title.toLowerCase();
                    String J32 = gl.J3(lowerCase2);
                    if (!lowerCase2.startsWith(lowerCase) && !jm9.s(" ", lowerCase, lowerCase2) && !J32.startsWith(J3) && !J32.contains(" ".concat(J3))) {
                    }
                }
                long j2 = chat.id;
                cdc cdcVar = new cdc(11);
                cdcVar.x = true;
                cdcVar.y = -j2;
                if (j == j2) {
                    z = true;
                } else {
                    z = false;
                }
                cdcVar.L(z);
                arrayList.add(cdcVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i2 == 0) {
            cdc c2 = cdc.c(2, 2131232097, ue6.M0(2131751189, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(cdc.C(null));
        oqa oqaVar = this.r;
        if (oqaVar != null) {
            if (i2 > 5) {
                i = 0;
            } else {
                i = 8;
            }
            oqaVar.setVisibility(i);
        }
    }

    @Override
    public final CharSequence Z() {
        return ue6.M0(2131751188, null);
    }

    @Override
    public final void a0(cdc cdcVar, View view) {
        int i = cdcVar.d;
        agc agcVar = this.h;
        if (i == 1) {
            agcVar.a(null);
            finishFragment();
        } else if (i == 2) {
            this.s = true;
            SharedPreferences e1 = fg7.e1();
            boolean z = r11.a;
            presentFragment(new u8(0));
            e1.edit().putBoolean("channel_intro", true).apply();
        } else if (cdcVar.a == 12) {
            finishFragment();
            agcVar.a(getMessagesController().M0(Long.valueOf(-cdcVar.y)));
        }
    }

    @Override
    public final boolean b0(cdc cdcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        nqa F = this.simpleActionBar.F();
        getResourceProvider();
        oqa a = F.a(0, 2131232505);
        a.N();
        a.E0 = new b20(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(ue6.M0(2131745556, null));
        this.r.setContentDescription(ue6.M0(2131745556, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.x1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final qb9 getListViewForSimpleGlass() {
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
            cgc cgcVar = this.e;
            cgcVar.b = false;
            cgcVar.e.add(new di2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
