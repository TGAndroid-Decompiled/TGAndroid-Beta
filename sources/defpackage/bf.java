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
public final class bf implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public bf(int i, my0 my0Var, wqb wqbVar, LinearLayout linearLayout, long[] jArr, o97 o97Var) {
        this.a = (byte) 1;
        this.b = i;
        this.c = my0Var;
        this.d = wqbVar;
        this.e = linearLayout;
        this.f = jArr;
        this.h = o97Var;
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
                ns7 ns7Var = (ns7) obj3;
                jcd jcdVar = (jcd) obj2;
                rfc rfcVar = (rfc) obj;
                TL_account.TL_birthday tL_birthday = new TL_account.TL_birthday();
                tL_birthday.day = ((ns7) obj5).getValue();
                tL_birthday.month = ((ns7) obj4).getValue() + 1;
                if (ns7Var.getValue() != i) {
                    tL_birthday.flags |= 1;
                    tL_birthday.year = ns7Var.getValue();
                }
                ((my0) jcdVar.b).y0.run();
                rfcVar.a(tL_birthday);
                return;
            case 1:
                my0 my0Var = (my0) obj5;
                wqb wqbVar = (wqb) obj4;
                LinearLayout linearLayout = (LinearLayout) obj3;
                long[] jArr = (long[]) obj2;
                o97 o97Var = (o97) obj;
                ku0 g = ku0.g(i);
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
                arrayList.add(0, aec.h(i).f());
                bw5 bw5Var = new bw5(my0Var.b, wqbVar, linearLayout, false, false, true);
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
                        if (de2.V(chat)) {
                            j = -chat.id;
                        }
                    }
                    long j2 = j;
                    if (j2 == jArr[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bw5Var.f(tLObject, z, new ag2(jArr, j2, o97Var, (byte) 13));
                }
                bw5Var.t = false;
                bw5Var.s = (short) 0;
                bw5Var.W(5);
                bw5Var.b0(hm.L(24.0f), 0.0f);
                bw5Var.a0();
                return;
            case 2:
                hlc hlcVar = (hlc) obj5;
                LinearLayout linearLayout2 = (LinearLayout) obj4;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj3;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj2;
                g69 g69Var = (g69) obj;
                int currentItem = hlcVar.getCurrentItem();
                if (i != currentItem) {
                    g69 g69Var2 = (g69) linearLayout2.getChildAt(currentItem);
                    atomicBoolean.set(true);
                    hlcVar.x(i, true);
                    float scrollX = horizontalScrollView.getScrollX();
                    float x = g69Var.getX() - ((horizontalScrollView.getWidth() - g69Var.getWidth()) / 2.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    duration.setInterpolator(r53.f);
                    duration.addUpdateListener(new l1(horizontalScrollView, scrollX, x, g69Var2, g69Var));
                    duration.start();
                    return;
                }
                return;
            case 3:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (f73) obj3, (Context) obj4);
                String M0 = nd6.M0(2131748520, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = nd6.M0(2131748521, null);
                alertDialog$Builder.j(nd6.M0(2131745719, null), new ao((e33) obj5, (c61) obj2, (TL_phone.getGroupCallStreamRtmpUrl) obj, this.b, (byte) 3));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 4:
                c61 c61Var = (c61) obj5;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj4;
                my0[] my0VarArr = (my0[]) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                String str = (String) obj;
                if (!c61Var.R) {
                    c61Var.setLoading(true);
                    TL_stars.TL_changeStarsSubscription tL_changeStarsSubscription = new TL_stars.TL_changeStarsSubscription();
                    tL_changeStarsSubscription.canceled = Boolean.FALSE;
                    tL_changeStarsSubscription.peer = new TLRPC.TL_inputPeerSelf();
                    tL_changeStarsSubscription.subscription_id = starsSubscription.id;
                    int i3 = this.b;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_changeStarsSubscription, new ev0(c61Var, my0VarArr, i3, tLObject2, str));
                    return;
                }
                return;
            default:
                wqb wqbVar2 = (wqb) obj4;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) obj2;
                Context context = (Context) obj;
                bw5 G = bw5.G(((pn7[]) obj5)[0].c, wqbVar2, (ImageView) obj3);
                if (!TextUtils.isEmpty(wallettransactionArr[0].tx_hash)) {
                    G.b(2131232360, nd6.M0(2131742562, null), new qsc(context, i, wallettransactionArr, (byte) 1), false);
                }
                G.b(2131232845, nd6.M0(2131742560, null), new hf0(context, wqbVar2, (byte) 2), false);
                G.b0(0.0f, -hm.L(48.0f));
                G.a0();
                return;
        }
    }

    public bf(c61 c61Var, TL_stars.StarsSubscription starsSubscription, int i, my0[] my0VarArr, TLObject tLObject, String str) {
        this.a = (byte) 4;
        this.c = c61Var;
        this.d = starsSubscription;
        this.b = i;
        this.e = my0VarArr;
        this.f = tLObject;
        this.h = str;
    }

    public bf(ns7 ns7Var, ns7 ns7Var2, ns7 ns7Var3, int i, jcd jcdVar, rfc rfcVar) {
        this.a = (byte) 0;
        this.c = ns7Var;
        this.d = ns7Var2;
        this.e = ns7Var3;
        this.b = i;
        this.f = jcdVar;
        this.h = rfcVar;
    }

    public bf(hlc hlcVar, int i, LinearLayout linearLayout, AtomicBoolean atomicBoolean, HorizontalScrollView horizontalScrollView, g69 g69Var) {
        this.a = (byte) 2;
        this.c = hlcVar;
        this.b = i;
        this.d = linearLayout;
        this.e = atomicBoolean;
        this.f = horizontalScrollView;
        this.h = g69Var;
    }

    public bf(Object obj, Object obj2, Object obj3, int i, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
        this.b = i;
    }
}
