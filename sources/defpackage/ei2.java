package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ei2 extends qec {
    public final fgc e;
    public final long f;
    public final dgc h;
    public String n;
    public rqa r;
    public boolean s = false;

    public ei2(fgc fgcVar, long j, dgc dgcVar) {
        this.e = fgcVar;
        this.f = j;
        this.h = dgcVar;
        di2 di2Var = new di2(this, (byte) 0);
        if (fgcVar.b) {
            di2Var.run();
        } else {
            fgcVar.e.add(di2Var);
        }
    }

    @Override
    public final void Y(ArrayList arrayList, oec oecVar) {
        int i;
        boolean z;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            fdc c = fdc.c(1, 2131232061, ve6.M0(2131751192, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(fdc.D(null));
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
                    if (!lowerCase2.startsWith(lowerCase) && !mm9.s(" ", lowerCase, lowerCase2) && !J32.startsWith(J3) && !J32.contains(" ".concat(J3))) {
                    }
                }
                long j2 = chat.id;
                fdc fdcVar = new fdc(11);
                fdcVar.x = true;
                fdcVar.y = -j2;
                if (j == j2) {
                    z = true;
                } else {
                    z = false;
                }
                fdcVar.M(z);
                arrayList.add(fdcVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i2 == 0) {
            fdc c2 = fdc.c(2, 2131232097, ve6.M0(2131751189, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(fdc.D(null));
        rqa rqaVar = this.r;
        if (rqaVar != null) {
            if (i2 > 5) {
                i = 0;
            } else {
                i = 8;
            }
            rqaVar.setVisibility(i);
        }
    }

    @Override
    public final CharSequence Z() {
        return ve6.M0(2131751188, null);
    }

    @Override
    public final void a0(fdc fdcVar, View view) {
        int i = fdcVar.d;
        dgc dgcVar = this.h;
        if (i == 1) {
            dgcVar.a(null);
            finishFragment();
        } else if (i == 2) {
            this.s = true;
            SharedPreferences e1 = fg7.e1();
            boolean z = r11.a;
            presentFragment(new u8(0));
            e1.edit().putBoolean("channel_intro", true).apply();
        } else if (fdcVar.a == 12) {
            finishFragment();
            dgcVar.a(getMessagesController().M0(Long.valueOf(-fdcVar.y)));
        }
    }

    @Override
    public final boolean b0(fdc fdcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        qqa F = this.simpleActionBar.F();
        getResourceProvider();
        rqa a = F.a(0, 2131232505);
        a.N();
        a.E0 = new b20(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(ve6.M0(2131745556, null));
        this.r.setContentDescription(ve6.M0(2131745556, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.x1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final tb9 getListViewForSimpleGlass() {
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
            fgc fgcVar = this.e;
            fgcVar.b = false;
            fgcVar.e.add(new di2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
