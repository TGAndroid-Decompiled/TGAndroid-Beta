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
public final class ve implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public ve(int i, vy0 vy0Var, iwb iwbVar, LinearLayout linearLayout, long[] jArr, md7 md7Var) {
        this.a = (byte) 1;
        this.b = i;
        this.c = vy0Var;
        this.d = iwbVar;
        this.e = linearLayout;
        this.f = jArr;
        this.h = md7Var;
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
                by7 by7Var = (by7) obj3;
                oo6 oo6Var = (oo6) obj2;
                glc glcVar = (glc) obj;
                TL_account.TL_birthday tL_birthday = new TL_account.TL_birthday();
                tL_birthday.day = ((by7) obj5).getValue();
                tL_birthday.month = ((by7) obj4).getValue() + 1;
                if (by7Var.getValue() != i) {
                    tL_birthday.flags |= 1;
                    tL_birthday.year = by7Var.getValue();
                }
                ((vy0) oo6Var.a).w0.run();
                glcVar.a(tL_birthday);
                return;
            case 1:
                vy0 vy0Var = (vy0) obj5;
                iwb iwbVar = (iwb) obj4;
                LinearLayout linearLayout = (LinearLayout) obj3;
                long[] jArr = (long[]) obj2;
                md7 md7Var = (md7) obj;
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
                arrayList.add(0, njc.h(i).f());
                wz5 wz5Var = new wz5(vy0Var.b, iwbVar, linearLayout, false, false, true);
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
                        if (we2.V(chat)) {
                            j = -chat.id;
                        }
                    }
                    long j2 = j;
                    if (j2 == jArr[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    wz5Var.f(tLObject, z, new tg2(jArr, j2, md7Var, (byte) 13));
                }
                wz5Var.t = false;
                wz5Var.s = (short) 0;
                wz5Var.Y(5);
                wz5Var.d0(bm.M(24.0f), 0.0f);
                wz5Var.c0();
                return;
            case 2:
                wqc wqcVar = (wqc) obj5;
                LinearLayout linearLayout2 = (LinearLayout) obj4;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj3;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj2;
                xb9 xb9Var = (xb9) obj;
                int currentItem = wqcVar.getCurrentItem();
                if (i != currentItem) {
                    xb9 xb9Var2 = (xb9) linearLayout2.getChildAt(currentItem);
                    atomicBoolean.set(true);
                    wqcVar.x(i, true);
                    float scrollX = horizontalScrollView.getScrollX();
                    float x = xb9Var.getX() - ((horizontalScrollView.getWidth() - xb9Var.getWidth()) / 2.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    duration.setInterpolator(t63.f);
                    duration.addUpdateListener(new l1(horizontalScrollView, scrollX, x, xb9Var2, xb9Var));
                    duration.start();
                    return;
                }
                return;
            case 3:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (g83) obj3, (Context) obj4);
                String M0 = kh6.M0(2131748533, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = kh6.M0(2131748534, null);
                alertDialog$Builder.j(kh6.M0(2131745687, null), new zn((g43) obj5, (l61) obj2, (TL_phone.getGroupCallStreamRtmpUrl) obj, this.b, (byte) 3));
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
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
                iwb iwbVar2 = (iwb) obj4;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) obj2;
                Context context = (Context) obj;
                wz5 I = wz5.I(((lr7[]) obj5)[0].c, iwbVar2, (ImageView) obj3);
                if (!TextUtils.isEmpty(wallettransactionArr[0].tx_hash)) {
                    I.b(2131232364, kh6.M0(2131742454, null), new u1c(context, i, wallettransactionArr, (byte) 4), false);
                }
                I.b(2131232855, kh6.M0(2131742452, null), new pf0(context, iwbVar2, (byte) 2), false);
                I.d0(0.0f, -bm.M(48.0f));
                I.c0();
                return;
        }
    }

    public ve(l61 l61Var, TL_stars.StarsSubscription starsSubscription, int i, vy0[] vy0VarArr, TLObject tLObject, String str) {
        this.a = (byte) 4;
        this.c = l61Var;
        this.d = starsSubscription;
        this.b = i;
        this.e = vy0VarArr;
        this.f = tLObject;
        this.h = str;
    }

    public ve(by7 by7Var, by7 by7Var2, by7 by7Var3, int i, oo6 oo6Var, glc glcVar) {
        this.a = (byte) 0;
        this.c = by7Var;
        this.d = by7Var2;
        this.e = by7Var3;
        this.b = i;
        this.f = oo6Var;
        this.h = glcVar;
    }

    public ve(wqc wqcVar, int i, LinearLayout linearLayout, AtomicBoolean atomicBoolean, HorizontalScrollView horizontalScrollView, xb9 xb9Var) {
        this.a = (byte) 2;
        this.c = wqcVar;
        this.b = i;
        this.d = linearLayout;
        this.e = atomicBoolean;
        this.f = horizontalScrollView;
        this.h = xb9Var;
    }

    public ve(Object obj, Object obj2, Object obj3, int i, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
        this.b = i;
    }
}
