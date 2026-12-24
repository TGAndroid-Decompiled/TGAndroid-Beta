package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class sl2 extends uuc {
    public final lwc e;
    public final long f;
    public final jwc h;
    public String n;
    public c5b r;
    public boolean s = false;

    public sl2(lwc lwcVar, long j, jwc jwcVar) {
        this.e = lwcVar;
        this.f = j;
        this.h = jwcVar;
        rl2 rl2Var = new rl2(this, (byte) 0);
        if (lwcVar.b) {
            rl2Var.run();
        } else {
            lwcVar.e.add(rl2Var);
        }
    }

    @Override
    public final View createView(Context context) {
        b5b E = this.simpleActionBar.E();
        getResourceProvider();
        c5b a = E.a(0, 2131232517);
        a.N();
        a.H0 = new j40(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(xo6.M0(2131745395, null));
        this.r.setContentDescription(xo6.M0(2131745395, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final void g0(ArrayList arrayList, suc sucVar) {
        int i;
        boolean z;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            htc c = htc.c(1, 2131232068, xo6.M0(2131751158, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(htc.E(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            arrayList.add(htc.v(xo6.M0(2131751157, null)));
        }
        ArrayList arrayList2 = this.e.d;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (chat != null && !hh2.n0(chat)) {
                i2++;
                if (!TextUtils.isEmpty(this.n)) {
                    String lowerCase = this.n.toLowerCase();
                    String M3 = cn.M3(lowerCase);
                    String lowerCase2 = chat.title.toLowerCase();
                    String M32 = cn.M3(lowerCase2);
                    if (!lowerCase2.startsWith(lowerCase) && !dg9.t(" ", lowerCase, lowerCase2) && !M32.startsWith(M3) && !M32.contains(" ".concat(M3))) {
                    }
                }
                long j2 = chat.id;
                htc htcVar = new htc(11);
                htcVar.x = true;
                htcVar.y = -j2;
                if (j == j2) {
                    z = true;
                } else {
                    z = false;
                }
                htcVar.N(z);
                arrayList.add(htcVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i2 == 0) {
            htc c2 = htc.c(2, 2131232104, xo6.M0(2131751155, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(htc.E(null));
        c5b c5bVar = this.r;
        if (c5bVar != null) {
            if (i2 > 5) {
                i = 0;
            } else {
                i = 8;
            }
            c5bVar.setVisibility(i);
        }
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final CharSequence h0() {
        return xo6.M0(2131751154, null);
    }

    @Override
    public final void i0(htc htcVar, View view) {
        int i = htcVar.d;
        jwc jwcVar = this.h;
        if (i == 1) {
            jwcVar.a(null);
            finishFragment();
        } else if (i == 2) {
            this.s = true;
            SharedPreferences f1 = pq7.f1();
            boolean z = g41.a;
            presentFragment(new x8(0));
            f1.edit().putBoolean("channel_intro", true).apply();
        } else if (htcVar.a == 12) {
            finishFragment();
            jwcVar.a(getMessagesController().N0(Long.valueOf(-htcVar.y)));
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(htc htcVar, View view) {
        return false;
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (this.s) {
            lwc lwcVar = this.e;
            lwcVar.b = false;
            lwcVar.e.add(new rl2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
