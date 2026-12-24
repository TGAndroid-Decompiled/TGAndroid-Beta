package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class mj2 extends lmc {
    public final doc e;
    public final long f;
    public final boc h;
    public String n;
    public kxa r;
    public boolean s = false;

    public mj2(doc docVar, long j, boc bocVar) {
        this.e = docVar;
        this.f = j;
        this.h = bocVar;
        lj2 lj2Var = new lj2(this, (byte) 0);
        if (docVar.b) {
            lj2Var.run();
        } else {
            docVar.e.add(lj2Var);
        }
    }

    @Override
    public final void Z(ArrayList arrayList, jmc jmcVar) {
        int i;
        boolean z;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            ykc c = ykc.c(1, 2131232067, wi6.M0(2131751191, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(ykc.E(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            arrayList.add(ykc.v(wi6.M0(2131751190, null)));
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
                    String M3 = bm.M3(lowerCase);
                    String lowerCase2 = chat.title.toLowerCase();
                    String M32 = bm.M3(lowerCase2);
                    if (!lowerCase2.startsWith(lowerCase) && !nu9.t(" ", lowerCase, lowerCase2) && !M32.startsWith(M3) && !M32.contains(" ".concat(M3))) {
                    }
                }
                long j2 = chat.id;
                ykc ykcVar = new ykc(11);
                ykcVar.x = true;
                ykcVar.y = -j2;
                if (j == j2) {
                    z = true;
                } else {
                    z = false;
                }
                ykcVar.N(z);
                arrayList.add(ykcVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i2 == 0) {
            ykc c2 = ykc.c(2, 2131232103, wi6.M0(2131751188, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(ykc.E(null));
        kxa kxaVar = this.r;
        if (kxaVar != null) {
            if (i2 > 5) {
                i = 0;
            } else {
                i = 8;
            }
            kxaVar.setVisibility(i);
        }
    }

    @Override
    public final CharSequence a0() {
        return wi6.M0(2131751187, null);
    }

    @Override
    public final void b0(ykc ykcVar, View view) {
        int i = ykcVar.d;
        boc bocVar = this.h;
        if (i == 1) {
            bocVar.a(null);
            finishFragment();
        } else if (i == 2) {
            this.s = true;
            SharedPreferences e1 = pk7.e1();
            boolean z = l21.a;
            presentFragment(new x8(0));
            e1.edit().putBoolean("channel_intro", true).apply();
        } else if (ykcVar.a == 12) {
            finishFragment();
            bocVar.a(getMessagesController().M0(Long.valueOf(-ykcVar.y)));
        }
    }

    @Override
    public final boolean c0(ykc ykcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        jxa D = this.simpleActionBar.D();
        getResourceProvider();
        kxa a = D.a(0, 2131232516);
        a.N();
        a.E0 = new y20(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(wi6.M0(2131745426, null));
        this.r.setContentDescription(wi6.M0(2131745426, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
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
            doc docVar = this.e;
            docVar.b = false;
            docVar.e.add(new lj2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
