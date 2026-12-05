package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ri2 extends chc {
    public final ric e;
    public final long f;
    public final pic h;
    public String n;
    public usa r;
    public boolean s = false;

    public ri2(ric ricVar, long j, pic picVar) {
        this.e = ricVar;
        this.f = j;
        this.h = picVar;
        qi2 qi2Var = new qi2(this, (byte) 0);
        if (ricVar.b) {
            qi2Var.run();
        } else {
            ricVar.e.add(qi2Var);
        }
    }

    @Override
    public final void Z(ArrayList arrayList, ahc ahcVar) {
        int i;
        boolean z;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            rfc c = rfc.c(1, 2131232061, ag6.M0(2131751192, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(rfc.D(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            cq1.p(2131751191, null, arrayList);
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
                    String K3 = pl.K3(lowerCase);
                    String lowerCase2 = chat.title.toLowerCase();
                    String K32 = pl.K3(lowerCase2);
                    if (!lowerCase2.startsWith(lowerCase) && !io9.s(" ", lowerCase, lowerCase2) && !K32.startsWith(K3) && !K32.contains(" ".concat(K3))) {
                    }
                }
                long j2 = chat.id;
                rfc rfcVar = new rfc(11);
                rfcVar.x = true;
                rfcVar.y = -j2;
                if (j == j2) {
                    z = true;
                } else {
                    z = false;
                }
                rfcVar.M(z);
                arrayList.add(rfcVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i2 == 0) {
            rfc c2 = rfc.c(2, 2131232097, ag6.M0(2131751189, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(rfc.D(null));
        usa usaVar = this.r;
        if (usaVar != null) {
            if (i2 > 5) {
                i = 0;
            } else {
                i = 8;
            }
            usaVar.setVisibility(i);
        }
    }

    @Override
    public final CharSequence a0() {
        return ag6.M0(2131751188, null);
    }

    @Override
    public final void b0(rfc rfcVar, View view) {
        int i = rfcVar.d;
        pic picVar = this.h;
        if (i == 1) {
            picVar.a(null);
            finishFragment();
        } else if (i == 2) {
            this.s = true;
            SharedPreferences e1 = kh7.e1();
            boolean z = e21.a;
            presentFragment(new v8(0));
            e1.edit().putBoolean("channel_intro", true).apply();
        } else if (rfcVar.a == 12) {
            finishFragment();
            picVar.a(getMessagesController().M0(Long.valueOf(-rfcVar.y)));
        }
    }

    @Override
    public final boolean c0(rfc rfcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        tsa D = this.simpleActionBar.D();
        getResourceProvider();
        usa a = D.a(0, 2131232510);
        a.N();
        a.E0 = new p20(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(ag6.M0(2131745508, null));
        this.r.setContentDescription(ag6.M0(2131745508, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.x1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final td9 getListViewForSimpleGlass() {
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
            ric ricVar = this.e;
            ricVar.b = false;
            ricVar.e.add(new qi2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
