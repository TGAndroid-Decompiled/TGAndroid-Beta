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
public final class ae implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public ae(int i, nx0 nx0Var, kqb kqbVar, LinearLayout linearLayout, long[] jArr, s87 s87Var) {
        this.a = (byte) 1;
        this.b = i;
        this.c = nx0Var;
        this.d = kqbVar;
        this.e = linearLayout;
        this.f = jArr;
        this.h = s87Var;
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
                cs7 cs7Var = (cs7) obj3;
                wbd wbdVar = (wbd) obj2;
                gfc gfcVar = (gfc) obj;
                TL_account.TL_birthday tL_birthday = new TL_account.TL_birthday();
                tL_birthday.day = ((cs7) obj5).getValue();
                tL_birthday.month = ((cs7) obj4).getValue() + 1;
                if (cs7Var.getValue() != i) {
                    tL_birthday.flags |= 1;
                    tL_birthday.year = cs7Var.getValue();
                }
                ((nx0) wbdVar.b).y0.run();
                gfcVar.a(tL_birthday);
                return;
            case 1:
                nx0 nx0Var = (nx0) obj5;
                kqb kqbVar = (kqb) obj4;
                LinearLayout linearLayout = (LinearLayout) obj3;
                long[] jArr = (long[]) obj2;
                s87 s87Var = (s87) obj;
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
                arrayList.add(0, pdc.h(i).f());
                gv5 gv5Var = new gv5(nx0Var.b, kqbVar, linearLayout, false, false, true);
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
                        if (fd2.V(chat)) {
                            j = -chat.id;
                        }
                    }
                    long j2 = j;
                    if (j2 == jArr[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    gv5Var.f(tLObject, z, new df2(jArr, j2, s87Var, (byte) 13));
                }
                gv5Var.t = false;
                gv5Var.s = (short) 0;
                gv5Var.Y(5);
                gv5Var.d0(gl.M(24.0f), 0.0f);
                gv5Var.c0();
                return;
            case 2:
                wkc wkcVar = (wkc) obj5;
                LinearLayout linearLayout2 = (LinearLayout) obj4;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj3;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj2;
                y59 y59Var = (y59) obj;
                int currentItem = wkcVar.getCurrentItem();
                if (i != currentItem) {
                    y59 y59Var2 = (y59) linearLayout2.getChildAt(currentItem);
                    atomicBoolean.set(true);
                    wkcVar.x(i, true);
                    float scrollX = horizontalScrollView.getScrollX();
                    float x = y59Var.getX() - ((horizontalScrollView.getWidth() - y59Var.getWidth()) / 2.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    duration.setInterpolator(t43.f);
                    duration.addUpdateListener(new l1(horizontalScrollView, scrollX, x, y59Var2, y59Var));
                    duration.start();
                    return;
                }
                return;
            case 3:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (g63) obj3, (Context) obj4);
                String M0 = sc6.M0(2131748544, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = sc6.M0(2131748545, null);
                alertDialog$Builder.j(sc6.M0(2131745743, null), new zm((h23) obj5, (d51) obj2, (TL_phone.getGroupCallStreamRtmpUrl) obj, this.b, (byte) 3));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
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
                kqb kqbVar2 = (kqb) obj4;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) obj2;
                Context context = (Context) obj;
                gv5 I = gv5.I(((um7[]) obj5)[0].c, kqbVar2, (ImageView) obj3);
                if (!TextUtils.isEmpty(wallettransactionArr[0].tx_hash)) {
                    I.b(2131232362, sc6.M0(2131742586, null), new gsc(context, i, wallettransactionArr, (byte) 1), false);
                }
                I.b(2131232847, sc6.M0(2131742584, null), new he0(context, kqbVar2, (byte) 2), false);
                I.d0(0.0f, -gl.M(48.0f));
                I.c0();
                return;
        }
    }

    public ae(d51 d51Var, TL_stars.StarsSubscription starsSubscription, int i, nx0[] nx0VarArr, TLObject tLObject, String str) {
        this.a = (byte) 4;
        this.c = d51Var;
        this.d = starsSubscription;
        this.b = i;
        this.e = nx0VarArr;
        this.f = tLObject;
        this.h = str;
    }

    public ae(cs7 cs7Var, cs7 cs7Var2, cs7 cs7Var3, int i, wbd wbdVar, gfc gfcVar) {
        this.a = (byte) 0;
        this.c = cs7Var;
        this.d = cs7Var2;
        this.e = cs7Var3;
        this.b = i;
        this.f = wbdVar;
        this.h = gfcVar;
    }

    public ae(wkc wkcVar, int i, LinearLayout linearLayout, AtomicBoolean atomicBoolean, HorizontalScrollView horizontalScrollView, y59 y59Var) {
        this.a = (byte) 2;
        this.c = wkcVar;
        this.b = i;
        this.d = linearLayout;
        this.e = atomicBoolean;
        this.f = horizontalScrollView;
        this.h = y59Var;
    }

    public ae(Object obj, Object obj2, Object obj3, int i, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
        this.b = i;
    }
}
