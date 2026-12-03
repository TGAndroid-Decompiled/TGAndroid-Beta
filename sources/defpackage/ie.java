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
public final class ie implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public ie(int i, ky0 ky0Var, rtb rtbVar, LinearLayout linearLayout, long[] jArr, nb7 nb7Var) {
        this.a = (byte) 1;
        this.b = i;
        this.c = ky0Var;
        this.d = rtbVar;
        this.e = linearLayout;
        this.f = jArr;
        this.h = nb7Var;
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
                ev7 ev7Var = (ev7) obj3;
                rfd rfdVar = (rfd) obj2;
                pic picVar = (pic) obj;
                TL_account.TL_birthday tL_birthday = new TL_account.TL_birthday();
                tL_birthday.day = ((ev7) obj5).getValue();
                tL_birthday.month = ((ev7) obj4).getValue() + 1;
                if (ev7Var.getValue() != i) {
                    tL_birthday.flags |= 1;
                    tL_birthday.year = ev7Var.getValue();
                }
                ((ky0) rfdVar.a).w0.run();
                picVar.a(tL_birthday);
                return;
            case 1:
                ky0 ky0Var = (ky0) obj5;
                rtb rtbVar = (rtb) obj4;
                LinearLayout linearLayout = (LinearLayout) obj3;
                long[] jArr = (long[]) obj2;
                nb7 nb7Var = (nb7) obj;
                iu0 g = iu0.g(i);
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
                arrayList.add(0, xgc.h(i).f());
                by5 by5Var = new by5(ky0Var.b, rtbVar, linearLayout, false, false, true);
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
                        if (ne2.V(chat)) {
                            j = -chat.id;
                        }
                    }
                    long j2 = j;
                    if (j2 == jArr[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    by5Var.f(tLObject, z, new kg2(jArr, j2, nb7Var, (byte) 13));
                }
                by5Var.t = false;
                by5Var.s = (short) 0;
                by5Var.Y(5);
                by5Var.d0(ol.M(24.0f), 0.0f);
                by5Var.c0();
                return;
            case 2:
                foc focVar = (foc) obj5;
                LinearLayout linearLayout2 = (LinearLayout) obj4;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj3;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj2;
                z89 z89Var = (z89) obj;
                int currentItem = focVar.getCurrentItem();
                if (i != currentItem) {
                    z89 z89Var2 = (z89) linearLayout2.getChildAt(currentItem);
                    atomicBoolean.set(true);
                    focVar.x(i, true);
                    float scrollX = horizontalScrollView.getScrollX();
                    float x = z89Var.getX() - ((horizontalScrollView.getWidth() - z89Var.getWidth()) / 2.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    duration.setInterpolator(j63.f);
                    duration.addUpdateListener(new l1(horizontalScrollView, scrollX, x, z89Var2, z89Var));
                    duration.start();
                    return;
                }
                return;
            case 3:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (w73) obj3, (Context) obj4);
                String M0 = of6.M0(2131748541, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = of6.M0(2131748542, null);
                alertDialog$Builder.j(of6.M0(2131745738, null), new mn((v33) obj5, (a61) obj2, (TL_phone.getGroupCallStreamRtmpUrl) obj, this.b, (byte) 3));
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 4:
                a61 a61Var = (a61) obj5;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj4;
                ky0[] ky0VarArr = (ky0[]) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                String str = (String) obj;
                if (!a61Var.R) {
                    a61Var.setLoading(true);
                    TL_stars.TL_changeStarsSubscription tL_changeStarsSubscription = new TL_stars.TL_changeStarsSubscription();
                    tL_changeStarsSubscription.canceled = Boolean.FALSE;
                    tL_changeStarsSubscription.peer = new TLRPC.TL_inputPeerSelf();
                    tL_changeStarsSubscription.subscription_id = starsSubscription.id;
                    int i3 = this.b;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_changeStarsSubscription, new cv0(a61Var, ky0VarArr, i3, tLObject2, str));
                    return;
                }
                return;
            default:
                rtb rtbVar2 = (rtb) obj4;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) obj2;
                Context context = (Context) obj;
                by5 I = by5.I(((lp7[]) obj5)[0].c, rtbVar2, (ImageView) obj3);
                if (!TextUtils.isEmpty(wallettransactionArr[0].tx_hash)) {
                    I.b(2131232362, of6.M0(2131742507, null), new ihc(context, i, wallettransactionArr, (byte) 2), false);
                }
                I.b(2131232848, of6.M0(2131742505, null), new ef0(context, rtbVar2, (byte) 2), false);
                I.d0(0.0f, -ol.M(48.0f));
                I.c0();
                return;
        }
    }

    public ie(a61 a61Var, TL_stars.StarsSubscription starsSubscription, int i, ky0[] ky0VarArr, TLObject tLObject, String str) {
        this.a = (byte) 4;
        this.c = a61Var;
        this.d = starsSubscription;
        this.b = i;
        this.e = ky0VarArr;
        this.f = tLObject;
        this.h = str;
    }

    public ie(ev7 ev7Var, ev7 ev7Var2, ev7 ev7Var3, int i, rfd rfdVar, pic picVar) {
        this.a = (byte) 0;
        this.c = ev7Var;
        this.d = ev7Var2;
        this.e = ev7Var3;
        this.b = i;
        this.f = rfdVar;
        this.h = picVar;
    }

    public ie(foc focVar, int i, LinearLayout linearLayout, AtomicBoolean atomicBoolean, HorizontalScrollView horizontalScrollView, z89 z89Var) {
        this.a = (byte) 2;
        this.c = focVar;
        this.b = i;
        this.d = linearLayout;
        this.e = atomicBoolean;
        this.f = horizontalScrollView;
        this.h = z89Var;
    }

    public ie(Object obj, Object obj2, Object obj3, int i, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
        this.b = i;
    }
}
