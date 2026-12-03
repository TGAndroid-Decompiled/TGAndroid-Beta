package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ri2 extends mfc {
    public final bhc e;
    public final long f;
    public final zgc h;
    public String n;
    public hra r;
    public boolean s = false;

    public ri2(bhc bhcVar, long j, zgc zgcVar) {
        this.e = bhcVar;
        this.f = j;
        this.h = zgcVar;
        qi2 qi2Var = new qi2(this, (byte) 0);
        if (bhcVar.b) {
            qi2Var.run();
        } else {
            bhcVar.e.add(qi2Var);
        }
    }

    @Override
    public final void Z(ArrayList arrayList, kfc kfcVar) {
        int i;
        boolean z;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            bec c = bec.c(1, 2131232061, of6.M0(2131751192, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(bec.D(null));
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
                    if (!lowerCase2.startsWith(lowerCase) && !cn9.t(" ", lowerCase, lowerCase2) && !J32.startsWith(J3) && !J32.contains(" ".concat(J3))) {
                    }
                }
                long j2 = chat.id;
                bec becVar = new bec(11);
                becVar.x = true;
                becVar.y = -j2;
                if (j == j2) {
                    z = true;
                } else {
                    z = false;
                }
                becVar.M(z);
                arrayList.add(becVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i2 == 0) {
            bec c2 = bec.c(2, 2131232097, of6.M0(2131751189, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(bec.D(null));
        hra hraVar = this.r;
        if (hraVar != null) {
            if (i2 > 5) {
                i = 0;
            } else {
                i = 8;
            }
            hraVar.setVisibility(i);
        }
    }

    @Override
    public final CharSequence a0() {
        return of6.M0(2131751188, null);
    }

    @Override
    public final void b0(bec becVar, View view) {
        int i = becVar.d;
        zgc zgcVar = this.h;
        if (i == 1) {
            zgcVar.a(null);
            finishFragment();
        } else if (i == 2) {
            this.s = true;
            SharedPreferences e1 = yg7.e1();
            boolean z = d21.a;
            presentFragment(new u8(0));
            e1.edit().putBoolean("channel_intro", true).apply();
        } else if (becVar.a == 12) {
            finishFragment();
            zgcVar.a(getMessagesController().M0(Long.valueOf(-becVar.y)));
        }
    }

    @Override
    public final boolean c0(bec becVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        gra E = this.simpleActionBar.E();
        getResourceProvider();
        hra a = E.a(0, 2131232506);
        a.N();
        a.E0 = new o20(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(of6.M0(2131745551, null));
        this.r.setContentDescription(of6.M0(2131745551, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final lc9 getListViewForSimpleGlass() {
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
            bhc bhcVar = this.e;
            bhcVar.b = false;
            bhcVar.e.add(new qi2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
