package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ue implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public ue(int i, vy0 vy0Var, ewb ewbVar, LinearLayout linearLayout, long[] jArr, ad7 ad7Var) {
        this.a = (byte) 1;
        this.b = i;
        this.c = vy0Var;
        this.d = ewbVar;
        this.e = linearLayout;
        this.f = jArr;
        this.h = ad7Var;
    }

    @Override
    public final void onClick(View view) {
        long j;
        boolean z;
        byte b = this.a;
        int i = this.b;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                ox7 ox7Var = (ox7) obj3;
                xhd xhdVar = (xhd) obj2;
                xkc xkcVar = (xkc) obj;
                TL_account.TL_birthday tL_birthday = new TL_account.TL_birthday();
                tL_birthday.day = ((ox7) obj5).getValue();
                tL_birthday.month = ((ox7) obj4).getValue() + 1;
                if (ox7Var.getValue() != i) {
                    tL_birthday.flags |= 1;
                    tL_birthday.year = ox7Var.getValue();
                }
                ((vy0) xhdVar.a).w0.run();
                xkcVar.a(tL_birthday);
                return;
            case 1:
                vy0 vy0Var = (vy0) obj5;
                ewb ewbVar = (ewb) obj4;
                LinearLayout linearLayout = (LinearLayout) obj3;
                long[] jArr = (long[]) obj2;
                ad7 ad7Var = (ad7) obj;
                tu0 g = tu0.g(i);
                g.n();
                g.o();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = g.j;
                if (arrayList2 != null) {
                    arrayList.addAll(arrayList2);
                }
                ArrayList arrayList3 = g.l;
                if (arrayList3 != null) {
                    arrayList.addAll(arrayList3);
                }
                arrayList.add(0, djc.h(i).f());
                uz5 uz5Var = new uz5(vy0Var.b, ewbVar, linearLayout, false, false, true);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj6 = arrayList.get(i2);
                    i2++;
                    TLObject tLObject = (TLObject) obj6;
                    if (tLObject instanceof TLRPC.User) {
                        j = ((TLRPC.User) tLObject).id;
                    } else if (tLObject instanceof TLRPC.Chat) {
                        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                        if (ve2.V(chat)) {
                            j = -chat.id;
                        }
                    }
                    long j2 = j;
                    if (j2 == jArr[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    uz5Var.f(tLObject, z, new sg2(jArr, j2, ad7Var, (byte) 13));
                }
                uz5Var.t = false;
                uz5Var.s = (short) 0;
                uz5Var.Y(5);
                uz5Var.d0(am.M(24.0f), 0.0f);
                uz5Var.c0();
                return;
            case 2:
                mqc mqcVar = (mqc) obj5;
                LinearLayout linearLayout2 = (LinearLayout) obj4;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj3;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj2;
                ob9 ob9Var = (ob9) obj;
                int currentItem = mqcVar.getCurrentItem();
                if (i != currentItem) {
                    ob9 ob9Var2 = (ob9) linearLayout2.getChildAt(currentItem);
                    atomicBoolean.set(true);
                    mqcVar.x(i, true);
                    float scrollX = horizontalScrollView.getScrollX();
                    float x = ob9Var.getX() - ((horizontalScrollView.getWidth() - ob9Var.getWidth()) / 2.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    duration.setInterpolator(r63.f);
                    duration.addUpdateListener(new l1(horizontalScrollView, scrollX, x, ob9Var2, ob9Var));
                    duration.start();
                    return;
                }
                return;
            case 3:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (e83) obj3, (Context) obj4);
                String M0 = jh6.M0(2131748525, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = jh6.M0(2131748526, null);
                alertDialog$Builder.j(jh6.M0(2131745679, null), new zn((e43) obj5, (l61) obj2, (TL_phone.getGroupCallStreamRtmpUrl) obj, this.b, (byte) 3));
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 4:
                l61 l61Var = (l61) obj5;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj4;
                vy0[] vy0VarArr = (vy0[]) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                String str = (String) obj;
                if (!l61Var.R) {
                    l61Var.setLoading(true);
                    TL_stars.TL_changeStarsSubscription tL_changeStarsSubscription = new TL_stars.TL_changeStarsSubscription();
                    tL_changeStarsSubscription.canceled = Boolean.FALSE;
                    tL_changeStarsSubscription.peer = new TLRPC.TL_inputPeerSelf();
                    tL_changeStarsSubscription.subscription_id = starsSubscription.id;
                    int i3 = this.b;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_changeStarsSubscription, new nv0(l61Var, vy0VarArr, i3, tLObject2, str));
                    return;
                }
                return;
            default:
                ewb ewbVar2 = (ewb) obj4;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) obj2;
                Context context = (Context) obj;
                uz5 I = uz5.I(((yq7[]) obj5)[0].c, ewbVar2, (ImageView) obj3);
                if (!TextUtils.isEmpty(wallettransactionArr[0].tx_hash)) {
                    I.b(2131232364, jh6.M0(2131742440, null), new o1c(context, i, wallettransactionArr, (byte) 4), false);
                }
                I.b(2131232855, jh6.M0(2131742438, null), new pf0(context, ewbVar2, (byte) 2), false);
                I.d0(0.0f, -am.M(48.0f));
                I.c0();
                return;
        }
    }

    public ue(l61 l61Var, TL_stars.StarsSubscription starsSubscription, int i, vy0[] vy0VarArr, TLObject tLObject, String str) {
        this.a = (byte) 4;
        this.c = l61Var;
        this.d = starsSubscription;
        this.b = i;
        this.e = vy0VarArr;
        this.f = tLObject;
        this.h = str;
    }

    public ue(ox7 ox7Var, ox7 ox7Var2, ox7 ox7Var3, int i, xhd xhdVar, xkc xkcVar) {
        this.a = (byte) 0;
        this.c = ox7Var;
        this.d = ox7Var2;
        this.e = ox7Var3;
        this.b = i;
        this.f = xhdVar;
        this.h = xkcVar;
    }

    public ue(mqc mqcVar, int i, LinearLayout linearLayout, AtomicBoolean atomicBoolean, HorizontalScrollView horizontalScrollView, ob9 ob9Var) {
        this.a = (byte) 2;
        this.c = mqcVar;
        this.b = i;
        this.d = linearLayout;
        this.e = atomicBoolean;
        this.f = horizontalScrollView;
        this.h = ob9Var;
    }

    public ue(Object obj, Object obj2, Object obj3, int i, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
        this.b = i;
    }
}
