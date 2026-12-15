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

    public ve(int i, vy0 vy0Var, rxb rxbVar, LinearLayout linearLayout, long[] jArr, xd7 xd7Var) {
        this.a = (byte) 1;
        this.b = i;
        this.c = vy0Var;
        this.d = rxbVar;
        this.e = linearLayout;
        this.f = jArr;
        this.h = xd7Var;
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
                ly7 ly7Var = (ly7) obj3;
                rjd rjdVar = (rjd) obj2;
                qmc qmcVar = (qmc) obj;
                TL_account.TL_birthday tL_birthday = new TL_account.TL_birthday();
                tL_birthday.day = ((ly7) obj5).getValue();
                tL_birthday.month = ((ly7) obj4).getValue() + 1;
                if (ly7Var.getValue() != i) {
                    tL_birthday.flags |= 1;
                    tL_birthday.year = ly7Var.getValue();
                }
                ((vy0) rjdVar.a).w0.run();
                qmcVar.a(tL_birthday);
                return;
            case 1:
                vy0 vy0Var = (vy0) obj5;
                rxb rxbVar = (rxb) obj4;
                LinearLayout linearLayout = (LinearLayout) obj3;
                long[] jArr = (long[]) obj2;
                xd7 xd7Var = (xd7) obj;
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
                arrayList.add(0, wkc.h(i).f());
                q06 q06Var = new q06(vy0Var.b, rxbVar, linearLayout, false, false, true);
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
                        if (bf2.V(chat)) {
                            j = -chat.id;
                        }
                    }
                    long j2 = j;
                    if (j2 == jArr[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    q06Var.f(tLObject, z, new bh2(jArr, j2, xd7Var, (byte) 13));
                }
                q06Var.t = false;
                q06Var.s = (short) 0;
                q06Var.Y(5);
                q06Var.d0(bm.M(24.0f), 0.0f);
                q06Var.c0();
                return;
            case 2:
                fsc fscVar = (fsc) obj5;
                LinearLayout linearLayout2 = (LinearLayout) obj4;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj3;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj2;
                pc9 pc9Var = (pc9) obj;
                int currentItem = fscVar.getCurrentItem();
                if (i != currentItem) {
                    pc9 pc9Var2 = (pc9) linearLayout2.getChildAt(currentItem);
                    atomicBoolean.set(true);
                    fscVar.x(i, true);
                    float scrollX = horizontalScrollView.getScrollX();
                    float x = pc9Var.getX() - ((horizontalScrollView.getWidth() - pc9Var.getWidth()) / 2.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    duration.setInterpolator(f73.f);
                    duration.addUpdateListener(new l1(horizontalScrollView, scrollX, x, pc9Var2, pc9Var));
                    duration.start();
                    return;
                }
                return;
            case 3:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (s83) obj3, (Context) obj4);
                String M0 = fi6.M0(2131748516, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = fi6.M0(2131748517, null);
                alertDialog$Builder.j(fi6.M0(2131745663, null), new ao((r43) obj5, (o61) obj2, (TL_phone.getGroupCallStreamRtmpUrl) obj, this.b, (byte) 3));
                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 4:
                o61 o61Var = (o61) obj5;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj4;
                vy0[] vy0VarArr = (vy0[]) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                String str = (String) obj;
                if (!o61Var.R) {
                    o61Var.setLoading(true);
                    TL_stars.TL_changeStarsSubscription tL_changeStarsSubscription = new TL_stars.TL_changeStarsSubscription();
                    tL_changeStarsSubscription.canceled = Boolean.FALSE;
                    tL_changeStarsSubscription.peer = new TLRPC.TL_inputPeerSelf();
                    tL_changeStarsSubscription.subscription_id = starsSubscription.id;
                    int i3 = this.b;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_changeStarsSubscription, new nv0(o61Var, vy0VarArr, i3, tLObject2, str));
                    return;
                }
                return;
            default:
                rxb rxbVar2 = (rxb) obj4;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) obj2;
                Context context = (Context) obj;
                q06 I = q06.I(((ur7[]) obj5)[0].c, rxbVar2, (ImageView) obj3);
                if (!TextUtils.isEmpty(wallettransactionArr[0].tx_hash)) {
                    I.b(2131232364, fi6.M0(2131742420, null), new g3c(context, i, wallettransactionArr, (byte) 4), false);
                }
                I.b(2131232855, fi6.M0(2131742418, null), new qf0(context, rxbVar2, (byte) 2), false);
                I.d0(0.0f, -bm.M(48.0f));
                I.c0();
                return;
        }
    }

    public ve(o61 o61Var, TL_stars.StarsSubscription starsSubscription, int i, vy0[] vy0VarArr, TLObject tLObject, String str) {
        this.a = (byte) 4;
        this.c = o61Var;
        this.d = starsSubscription;
        this.b = i;
        this.e = vy0VarArr;
        this.f = tLObject;
        this.h = str;
    }

    public ve(ly7 ly7Var, ly7 ly7Var2, ly7 ly7Var3, int i, rjd rjdVar, qmc qmcVar) {
        this.a = (byte) 0;
        this.c = ly7Var;
        this.d = ly7Var2;
        this.e = ly7Var3;
        this.b = i;
        this.f = rjdVar;
        this.h = qmcVar;
    }

    public ve(fsc fscVar, int i, LinearLayout linearLayout, AtomicBoolean atomicBoolean, HorizontalScrollView horizontalScrollView, pc9 pc9Var) {
        this.a = (byte) 2;
        this.c = fscVar;
        this.b = i;
        this.d = linearLayout;
        this.e = atomicBoolean;
        this.f = horizontalScrollView;
        this.h = pc9Var;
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
