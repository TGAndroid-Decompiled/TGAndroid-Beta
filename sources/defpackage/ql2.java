package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ql2 extends ltc {
    public final cvc e;
    public final long f;
    public final avc h;
    public String n;
    public c4b r;
    public boolean s = false;

    public ql2(cvc cvcVar, long j, avc avcVar) {
        this.e = cvcVar;
        this.f = j;
        this.h = avcVar;
        pl2 pl2Var = new pl2(this, (byte) 0);
        if (cvcVar.b) {
            pl2Var.run();
        } else {
            cvcVar.e.add(pl2Var);
        }
    }

    @Override
    public final View createView(Context context) {
        b4b F = this.simpleActionBar.F();
        getResourceProvider();
        c4b a = F.a(0, 2131232517);
        a.N();
        a.H0 = new j40(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(uo6.M0(2131745398, null));
        this.r.setContentDescription(uo6.M0(2131745398, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final void g0(ArrayList arrayList, jtc jtcVar) {
        int i;
        boolean z;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            yrc c = yrc.c(1, 2131232068, uo6.M0(2131751158, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(yrc.E(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            arrayList.add(yrc.v(uo6.M0(2131751157, null)));
        }
        ArrayList arrayList2 = this.e.d;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (chat != null && !fh2.n0(chat)) {
                i2++;
                if (!TextUtils.isEmpty(this.n)) {
                    String lowerCase = this.n.toLowerCase();
                    String M3 = cn.M3(lowerCase);
                    String lowerCase2 = chat.title.toLowerCase();
                    String M32 = cn.M3(lowerCase2);
                    if (!lowerCase2.startsWith(lowerCase) && !hd9.s(" ", lowerCase, lowerCase2) && !M32.startsWith(M3) && !M32.contains(" ".concat(M3))) {
                    }
                }
                long j2 = chat.id;
                yrc yrcVar = new yrc(11);
                yrcVar.x = true;
                yrcVar.y = -j2;
                if (j == j2) {
                    z = true;
                } else {
                    z = false;
                }
                yrcVar.N(z);
                arrayList.add(yrcVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i2 == 0) {
            yrc c2 = yrc.c(2, 2131232104, uo6.M0(2131751155, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(yrc.E(null));
        c4b c4bVar = this.r;
        if (c4bVar != null) {
            if (i2 > 5) {
                i = 0;
            } else {
                i = 8;
            }
            c4bVar.setVisibility(i);
        }
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final CharSequence h0() {
        return uo6.M0(2131751154, null);
    }

    @Override
    public final void i0(yrc yrcVar, View view) {
        int i = yrcVar.d;
        avc avcVar = this.h;
        if (i == 1) {
            avcVar.a(null);
            finishFragment();
        } else if (i == 2) {
            this.s = true;
            SharedPreferences g1 = cq7.g1();
            boolean z = e41.a;
            presentFragment(new x8(0));
            g1.edit().putBoolean("channel_intro", true).apply();
        } else if (yrcVar.a == 12) {
            finishFragment();
            avcVar.a(getMessagesController().O0(Long.valueOf(-yrcVar.y)));
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(yrc yrcVar, View view) {
        return false;
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (this.s) {
            cvc cvcVar = this.e;
            cvcVar.b = false;
            cvcVar.e.add(new pl2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
