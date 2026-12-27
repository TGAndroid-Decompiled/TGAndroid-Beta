package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class aj1 implements qhe {
    public final byte a = 0;
    public final long b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;

    public aj1(int i, long j, d01 d01Var, j2c j2cVar, krd krdVar, Context context) {
        this.d = i;
        this.f = j2cVar;
        this.g = d01Var;
        this.c = context;
        this.b = j;
        this.e = krdVar;
    }

    @Override
    public final void a(Object obj) {
        int i;
        SpannableStringBuilder X2;
        byte b = this.a;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.c;
        Object obj4 = this.g;
        Object obj5 = this.f;
        switch (b) {
            case 0:
                j2c j2cVar = (j2c) obj5;
                d01 d01Var = (d01) obj4;
                Context context = (Context) obj3;
                krd krdVar = (krd) obj2;
                j2c j2cVar2 = (j2c) obj;
                int i2 = this.d;
                long j2 = this.b;
                if (j2cVar2 == null) {
                    TLRPC.User b2 = kq7.w1(i2).b2(Long.valueOf(j2cVar.bot_id));
                    if (b2 != null) {
                        kq7.w1(i2).k3(b2, 0, true, new yi1(d01Var, context, i2, j2, krdVar, (byte) 1));
                        return;
                    }
                    return;
                }
                d01Var.dismiss();
                lj1.S0(context, i2, j2cVar2, j2, krdVar);
                return;
            case 1:
                rn7 rn7Var = (rn7) obj5;
                Context context2 = (Context) obj3;
                krd krdVar2 = (krd) obj2;
                x51 x51Var = (x51) obj4;
                String str = (String) obj;
                if (str != null) {
                    b98.g(j);
                    rn7Var.run();
                    u98.v(context2, this.d, krdVar2, x51Var, str, null);
                    return;
                }
                return;
            case 2:
                geb gebVar = (geb) obj5;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                mn7 mn7Var = (mn7) obj2;
                Boolean bool = (Boolean) obj;
                ((kt2) obj4).a(bool);
                if (!bool.booleanValue()) {
                    x51 U0 = gebVar.U0();
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_starGiftUnique.title);
                    sb.append(" #");
                    U0.Q(2131624012, 36, qo6.a0(null, null, 2131749484, qz6.l(tL_starGiftUnique.num, ',', sb))).j();
                    mn7Var.a(Boolean.FALSE);
                    return;
                }
                int i3 = this.d;
                sgb.v(i3, false).M(j);
                u98.z(i3, tL_starGiftUnique.slug, false, new kt2(gebVar, mn7Var, i3, tL_starGiftUnique, (byte) 7));
                return;
            default:
                kmc kmcVar = (kmc) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                kmc kmcVar2 = (kmc) obj;
                u3e u3eVar = ((g3e) obj5).b;
                if (kmcVar2 != null) {
                    kmcVar.missing_invitees.addAll(kmcVar2.missing_invitees);
                }
                int i4 = iArr[0] + 1;
                iArr[0] = i4;
                if (i4 == this.d) {
                    if (kmcVar.missing_invitees.isEmpty()) {
                        x51 b0 = x51.b0(u3eVar);
                        TLRPC.Chat O0 = u3eVar.getMessagesController().O0(Long.valueOf(j));
                        b0.getClass();
                        if (arrayList.size() == 0) {
                            X2 = null;
                        } else if (arrayList.size() == 1) {
                            if (yg2.V(O0)) {
                                X2 = an.X2(qo6.a0("HasBeenAddedToChannel", null, 2131749006, "**" + zfe.k((TLRPC.User) arrayList.get(0), true) + "**"));
                            } else {
                                X2 = an.X2(qo6.a0("HasBeenAddedToGroup", null, 2131749005, "**" + zfe.k((TLRPC.User) arrayList.get(0), true) + "**"));
                            }
                        } else if (yg2.V(O0)) {
                            X2 = an.X2(qo6.G(arrayList.size(), "AddedMembersToChannel", new Object[0]));
                        } else {
                            X2 = an.X2(qo6.G(arrayList.size(), "AddedSubscribersToChannel", new Object[0]));
                        }
                        b0.V(arrayList, X2, null, null).j();
                        return;
                    }
                    TLRPC.Chat O02 = u3eVar.getMessagesController().O0(Long.valueOf(j));
                    i = ((e) u3eVar).currentAccount;
                    dl.f(i, O02, kmcVar);
                    return;
                }
                return;
        }
    }

    public aj1(long j, rn7 rn7Var, Context context, int i, krd krdVar, x51 x51Var) {
        this.b = j;
        this.f = rn7Var;
        this.c = context;
        this.d = i;
        this.e = krdVar;
        this.g = x51Var;
    }

    public aj1(geb gebVar, kt2 kt2Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, mn7 mn7Var, int i, long j) {
        this.f = gebVar;
        this.g = kt2Var;
        this.c = tL_starGiftUnique;
        this.e = mn7Var;
        this.d = i;
        this.b = j;
    }

    public aj1(g3e g3eVar, kmc kmcVar, int[] iArr, int i, ArrayList arrayList, long j) {
        this.f = g3eVar;
        this.g = kmcVar;
        this.c = iArr;
        this.d = i;
        this.e = arrayList;
        this.b = j;
    }
}
