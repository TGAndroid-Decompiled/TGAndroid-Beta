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
public final class pe implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public pe(int i, qy0 qy0Var, nvb nvbVar, LinearLayout linearLayout, long[] jArr, hc7 hc7Var) {
        this.a = (byte) 1;
        this.b = i;
        this.c = qy0Var;
        this.d = nvbVar;
        this.e = linearLayout;
        this.f = jArr;
        this.h = hc7Var;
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
                ww7 ww7Var = (ww7) obj3;
                in6 in6Var = (in6) obj2;
                mkc mkcVar = (mkc) obj;
                TL_account.TL_birthday tL_birthday = new TL_account.TL_birthday();
                tL_birthday.day = ((ww7) obj5).getValue();
                tL_birthday.month = ((ww7) obj4).getValue() + 1;
                if (ww7Var.getValue() != i) {
                    tL_birthday.flags |= 1;
                    tL_birthday.year = ww7Var.getValue();
                }
                ((qy0) in6Var.a).w0.run();
                mkcVar.a(tL_birthday);
                return;
            case 1:
                qy0 qy0Var = (qy0) obj5;
                nvb nvbVar = (nvb) obj4;
                LinearLayout linearLayout = (LinearLayout) obj3;
                long[] jArr = (long[]) obj2;
                hc7 hc7Var = (hc7) obj;
                ou0 g = ou0.g(i);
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
                arrayList.add(0, uic.h(i).f());
                sy5 sy5Var = new sy5(qy0Var.b, nvbVar, linearLayout, false, false, true);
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
                        if (se2.V(chat)) {
                            j = -chat.id;
                        }
                    }
                    long j2 = j;
                    if (j2 == jArr[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sy5Var.f(tLObject, z, new pg2(jArr, j2, hc7Var, (byte) 13));
                }
                sy5Var.t = false;
                sy5Var.s = (short) 0;
                sy5Var.Y(5);
                sy5Var.d0(ul.M(24.0f), 0.0f);
                sy5Var.c0();
                return;
            case 2:
                cqc cqcVar = (cqc) obj5;
                LinearLayout linearLayout2 = (LinearLayout) obj4;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj3;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj2;
                ra9 ra9Var = (ra9) obj;
                int currentItem = cqcVar.getCurrentItem();
                if (i != currentItem) {
                    ra9 ra9Var2 = (ra9) linearLayout2.getChildAt(currentItem);
                    atomicBoolean.set(true);
                    cqcVar.x(i, true);
                    float scrollX = horizontalScrollView.getScrollX();
                    float x = ra9Var.getX() - ((horizontalScrollView.getWidth() - ra9Var.getWidth()) / 2.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    duration.setInterpolator(n63.f);
                    duration.addUpdateListener(new l1(horizontalScrollView, scrollX, x, ra9Var2, ra9Var));
                    duration.start();
                    return;
                }
                return;
            case 3:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (b83) obj3, (Context) obj4);
                String M0 = fg6.M0(2131748542, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = fg6.M0(2131748543, null);
                alertDialog$Builder.j(fg6.M0(2131745696, null), new sn((a43) obj5, (g61) obj2, (TL_phone.getGroupCallStreamRtmpUrl) obj, this.b, (byte) 3));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 4:
                g61 g61Var = (g61) obj5;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj4;
                qy0[] qy0VarArr = (qy0[]) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                String str = (String) obj;
                if (!g61Var.R) {
                    g61Var.setLoading(true);
                    TL_stars.TL_changeStarsSubscription tL_changeStarsSubscription = new TL_stars.TL_changeStarsSubscription();
                    tL_changeStarsSubscription.canceled = Boolean.FALSE;
                    tL_changeStarsSubscription.peer = new TLRPC.TL_inputPeerSelf();
                    tL_changeStarsSubscription.subscription_id = starsSubscription.id;
                    int i3 = this.b;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_changeStarsSubscription, new iv0(g61Var, qy0VarArr, i3, tLObject2, str));
                    return;
                }
                return;
            default:
                nvb nvbVar2 = (nvb) obj4;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) obj2;
                Context context = (Context) obj;
                sy5 I = sy5.I(((dq7[]) obj5)[0].c, nvbVar2, (ImageView) obj3);
                if (!TextUtils.isEmpty(wallettransactionArr[0].tx_hash)) {
                    I.b(2131232362, fg6.M0(2131742463, null), new fjc(context, i, wallettransactionArr, (byte) 2), false);
                }
                I.b(2131232852, fg6.M0(2131742461, null), new kf0(context, nvbVar2, (byte) 2), false);
                I.d0(0.0f, -ul.M(48.0f));
                I.c0();
                return;
        }
    }

    public pe(g61 g61Var, TL_stars.StarsSubscription starsSubscription, int i, qy0[] qy0VarArr, TLObject tLObject, String str) {
        this.a = (byte) 4;
        this.c = g61Var;
        this.d = starsSubscription;
        this.b = i;
        this.e = qy0VarArr;
        this.f = tLObject;
        this.h = str;
    }

    public pe(ww7 ww7Var, ww7 ww7Var2, ww7 ww7Var3, int i, in6 in6Var, mkc mkcVar) {
        this.a = (byte) 0;
        this.c = ww7Var;
        this.d = ww7Var2;
        this.e = ww7Var3;
        this.b = i;
        this.f = in6Var;
        this.h = mkcVar;
    }

    public pe(cqc cqcVar, int i, LinearLayout linearLayout, AtomicBoolean atomicBoolean, HorizontalScrollView horizontalScrollView, ra9 ra9Var) {
        this.a = (byte) 2;
        this.c = cqcVar;
        this.b = i;
        this.d = linearLayout;
        this.e = atomicBoolean;
        this.f = horizontalScrollView;
        this.h = ra9Var;
    }

    public pe(Object obj, Object obj2, Object obj3, int i, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
        this.b = i;
    }
}
