package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class pk2 extends msc {
    public final duc e;
    public final long f;
    public final buc h;
    public String n;
    public g3b r;
    public boolean s = false;

    public pk2(duc ducVar, long j, buc bucVar) {
        this.e = ducVar;
        this.f = j;
        this.h = bucVar;
        ok2 ok2Var = new ok2(this, (byte) 0);
        if (ducVar.b) {
            ok2Var.run();
        } else {
            ducVar.e.add(ok2Var);
        }
    }

    @Override
    public final View createView(Context context) {
        f3b C = this.simpleActionBar.C();
        getResourceProvider();
        g3b a = C.a(0, 2131232516);
        a.N();
        a.H0 = new i30(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(on6.M0(2131745440, null));
        this.r.setContentDescription(on6.M0(2131745440, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final void g0(ArrayList arrayList, ksc kscVar) {
        int i;
        boolean z;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            zqc c = zqc.c(1, 2131232067, on6.M0(2131751194, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(zqc.E(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            arrayList.add(zqc.v(on6.M0(2131751193, null)));
        }
        ArrayList arrayList2 = this.e.d;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (chat != null && !dg2.n0(chat)) {
                i2++;
                if (!TextUtils.isEmpty(this.n)) {
                    String lowerCase = this.n.toLowerCase();
                    String L3 = cm.L3(lowerCase);
                    String lowerCase2 = chat.title.toLowerCase();
                    String L32 = cm.L3(lowerCase2);
                    if (!lowerCase2.startsWith(lowerCase) && !le9.t(" ", lowerCase, lowerCase2) && !L32.startsWith(L3) && !L32.contains(" ".concat(L3))) {
                    }
                }
                long j2 = chat.id;
                zqc zqcVar = new zqc(11);
                zqcVar.x = true;
                zqcVar.y = -j2;
                if (j == j2) {
                    z = true;
                } else {
                    z = false;
                }
                zqcVar.N(z);
                arrayList.add(zqcVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i2 == 0) {
            zqc c2 = zqc.c(2, 2131232103, on6.M0(2131751191, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(zqc.E(null));
        g3b g3bVar = this.r;
        if (g3bVar != null) {
            if (i2 > 5) {
                i = 0;
            } else {
                i = 8;
            }
            g3bVar.setVisibility(i);
        }
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final CharSequence h0() {
        return on6.M0(2131751190, null);
    }

    @Override
    public final void i0(zqc zqcVar, View view) {
        int i = zqcVar.d;
        buc bucVar = this.h;
        if (i == 1) {
            bucVar.a(null);
            finishFragment();
        } else if (i == 2) {
            this.s = true;
            SharedPreferences e1 = ep7.e1();
            boolean z = g31.a;
            presentFragment(new x8(0));
            e1.edit().putBoolean("channel_intro", true).apply();
        } else if (zqcVar.a == 12) {
            finishFragment();
            bucVar.a(getMessagesController().M0(Long.valueOf(-zqcVar.y)));
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(zqc zqcVar, View view) {
        return false;
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (this.s) {
            duc ducVar = this.e;
            ducVar.b = false;
            ducVar.e.add(new ok2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
