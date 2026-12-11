package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class aj2 extends thc {
    public final ijc e;
    public final long f;
    public final fjc h;
    public String n;
    public xta r;
    public boolean s = false;

    public aj2(ijc ijcVar, long j, fjc fjcVar) {
        this.e = ijcVar;
        this.f = j;
        this.h = fjcVar;
        zi2 zi2Var = new zi2(this, (byte) 0);
        if (ijcVar.b) {
            zi2Var.run();
        } else {
            ijcVar.e.add(zi2Var);
        }
    }

    @Override
    public final void a0(ArrayList arrayList, rhc rhcVar) {
        int i;
        boolean z;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            ggc c = ggc.c(1, 2131232063, jh6.M0(2131751194, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(ggc.D(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            arrayList.add(ggc.v(jh6.M0(2131751193, null)));
        }
        ArrayList arrayList2 = this.e.d;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (chat != null && !ve2.n0(chat)) {
                i2++;
                if (!TextUtils.isEmpty(this.n)) {
                    String lowerCase = this.n.toLowerCase();
                    String L3 = am.L3(lowerCase);
                    String lowerCase2 = chat.title.toLowerCase();
                    String L32 = am.L3(lowerCase2);
                    if (!lowerCase2.startsWith(lowerCase) && !gp9.t(" ", lowerCase, lowerCase2) && !L32.startsWith(L3) && !L32.contains(" ".concat(L3))) {
                    }
                }
                long j2 = chat.id;
                ggc ggcVar = new ggc(11);
                ggcVar.x = true;
                ggcVar.y = -j2;
                if (j == j2) {
                    z = true;
                } else {
                    z = false;
                }
                ggcVar.M(z);
                arrayList.add(ggcVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i2 == 0) {
            ggc c2 = ggc.c(2, 2131232099, jh6.M0(2131751191, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(ggc.D(null));
        xta xtaVar = this.r;
        if (xtaVar != null) {
            if (i2 > 5) {
                i = 0;
            } else {
                i = 8;
            }
            xtaVar.setVisibility(i);
        }
    }

    @Override
    public final CharSequence b0() {
        return jh6.M0(2131751190, null);
    }

    @Override
    public final void c0(ggc ggcVar, View view) {
        int i = ggcVar.d;
        fjc fjcVar = this.h;
        if (i == 1) {
            fjcVar.a(null);
            finishFragment();
        } else if (i == 2) {
            this.s = true;
            SharedPreferences e1 = li7.e1();
            boolean z = o21.a;
            presentFragment(new w8(0));
            e1.edit().putBoolean("channel_intro", true).apply();
        } else if (ggcVar.a == 12) {
            finishFragment();
            fjcVar.a(getMessagesController().M0(Long.valueOf(-ggcVar.y)));
        }
    }

    @Override
    public final View createView(Context context) {
        wta D = this.simpleActionBar.D();
        getResourceProvider();
        xta a = D.a(0, 2131232512);
        a.N();
        a.E0 = new y20(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(jh6.M0(2131745492, null));
        this.r.setContentDescription(jh6.M0(2131745492, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final boolean d0(ggc ggcVar, View view) {
        return false;
    }

    @Override
    public final ye9 getListViewForSimpleGlass() {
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
            ijc ijcVar = this.e;
            ijcVar.b = false;
            ijcVar.e.add(new zi2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
