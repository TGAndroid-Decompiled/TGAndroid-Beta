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
public final class be implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public be(int i, nx0 nx0Var, trb trbVar, LinearLayout linearLayout, long[] jArr, u97 u97Var) {
        this.a = (byte) 1;
        this.b = i;
        this.c = nx0Var;
        this.d = trbVar;
        this.e = linearLayout;
        this.f = jArr;
        this.h = u97Var;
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
                kt7 kt7Var = (kt7) obj3;
                pdd pddVar = (pdd) obj2;
                ngc ngcVar = (ngc) obj;
                TL_account.TL_birthday tL_birthday = new TL_account.TL_birthday();
                tL_birthday.day = ((kt7) obj5).getValue();
                tL_birthday.month = ((kt7) obj4).getValue() + 1;
                if (kt7Var.getValue() != i) {
                    tL_birthday.flags |= 1;
                    tL_birthday.year = kt7Var.getValue();
                }
                ((nx0) pddVar.b).y0.run();
                ngcVar.a(tL_birthday);
                return;
            case 1:
                nx0 nx0Var = (nx0) obj5;
                trb trbVar = (trb) obj4;
                LinearLayout linearLayout = (LinearLayout) obj3;
                long[] jArr = (long[]) obj2;
                u97 u97Var = (u97) obj;
                kt0 g = kt0.g(i);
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
                arrayList.add(0, wec.h(i).f());
                jw5 jw5Var = new jw5(nx0Var.b, trbVar, linearLayout, false, false, true);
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
                        if (gd2.V(chat)) {
                            j = -chat.id;
                        }
                    }
                    long j2 = j;
                    if (j2 == jArr[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    jw5Var.f(tLObject, z, new ef2(jArr, j2, u97Var, (byte) 13));
                }
                jw5Var.t = false;
                jw5Var.s = (short) 0;
                jw5Var.Y(5);
                jw5Var.d0(hl.M(24.0f), 0.0f);
                jw5Var.c0();
                return;
            case 2:
                emc emcVar = (emc) obj5;
                LinearLayout linearLayout2 = (LinearLayout) obj4;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj3;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj2;
                e79 e79Var = (e79) obj;
                int currentItem = emcVar.getCurrentItem();
                if (i != currentItem) {
                    e79 e79Var2 = (e79) linearLayout2.getChildAt(currentItem);
                    atomicBoolean.set(true);
                    emcVar.x(i, true);
                    float scrollX = horizontalScrollView.getScrollX();
                    float x = e79Var.getX() - ((horizontalScrollView.getWidth() - e79Var.getWidth()) / 2.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    duration.setInterpolator(v43.f);
                    duration.addUpdateListener(new l1(horizontalScrollView, scrollX, x, e79Var2, e79Var));
                    duration.start();
                    return;
                }
                return;
            case 3:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (j63) obj3, (Context) obj4);
                String M0 = xd6.M0(2131748544, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                idVar.U = xd6.M0(2131748545, null);
                alertDialog$Builder.j(xd6.M0(2131745743, null), new an((i23) obj5, (d51) obj2, (TL_phone.getGroupCallStreamRtmpUrl) obj, this.b, (byte) 3));
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 4:
                d51 d51Var = (d51) obj5;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj4;
                nx0[] nx0VarArr = (nx0[]) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                String str = (String) obj;
                if (!d51Var.R) {
                    d51Var.setLoading(true);
                    TL_stars.TL_changeStarsSubscription tL_changeStarsSubscription = new TL_stars.TL_changeStarsSubscription();
                    tL_changeStarsSubscription.canceled = Boolean.FALSE;
                    tL_changeStarsSubscription.peer = new TLRPC.TL_inputPeerSelf();
                    tL_changeStarsSubscription.subscription_id = starsSubscription.id;
                    int i3 = this.b;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_changeStarsSubscription, new eu0(d51Var, nx0VarArr, i3, tLObject2, str));
                    return;
                }
                return;
            default:
                trb trbVar2 = (trb) obj4;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) obj2;
                Context context = (Context) obj;
                jw5 I = jw5.I(((wn7[]) obj5)[0].c, trbVar2, (ImageView) obj3);
                if (!TextUtils.isEmpty(wallettransactionArr[0].tx_hash)) {
                    I.b(2131232362, xd6.M0(2131742513, null), new rtc(context, i, wallettransactionArr, (byte) 1), false);
                }
                I.b(2131232847, xd6.M0(2131742511, null), new he0(context, trbVar2, (byte) 2), false);
                I.d0(0.0f, -hl.M(48.0f));
                I.c0();
                return;
        }
    }

    public be(d51 d51Var, TL_stars.StarsSubscription starsSubscription, int i, nx0[] nx0VarArr, TLObject tLObject, String str) {
        this.a = (byte) 4;
        this.c = d51Var;
        this.d = starsSubscription;
        this.b = i;
        this.e = nx0VarArr;
        this.f = tLObject;
        this.h = str;
    }

    public be(kt7 kt7Var, kt7 kt7Var2, kt7 kt7Var3, int i, pdd pddVar, ngc ngcVar) {
        this.a = (byte) 0;
        this.c = kt7Var;
        this.d = kt7Var2;
        this.e = kt7Var3;
        this.b = i;
        this.f = pddVar;
        this.h = ngcVar;
    }

    public be(emc emcVar, int i, LinearLayout linearLayout, AtomicBoolean atomicBoolean, HorizontalScrollView horizontalScrollView, e79 e79Var) {
        this.a = (byte) 2;
        this.c = emcVar;
        this.b = i;
        this.d = linearLayout;
        this.e = atomicBoolean;
        this.f = horizontalScrollView;
        this.h = e79Var;
    }

    public be(Object obj, Object obj2, Object obj3, int i, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
        this.b = i;
    }
}
