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

    public ae(int i, yx0 yx0Var, atb atbVar, LinearLayout linearLayout, long[] jArr, va7 va7Var) {
        this.a = (byte) 1;
        this.b = i;
        this.c = yx0Var;
        this.d = atbVar;
        this.e = linearLayout;
        this.f = jArr;
        this.h = va7Var;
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
                pu7 pu7Var = (pu7) obj3;
                sed sedVar = (sed) obj2;
                vhc vhcVar = (vhc) obj;
                TL_account.TL_birthday tL_birthday = new TL_account.TL_birthday();
                tL_birthday.day = ((pu7) obj5).getValue();
                tL_birthday.month = ((pu7) obj4).getValue() + 1;
                if (pu7Var.getValue() != i) {
                    tL_birthday.flags |= 1;
                    tL_birthday.year = pu7Var.getValue();
                }
                ((yx0) sedVar.a).w0.run();
                vhcVar.a(tL_birthday);
                return;
            case 1:
                yx0 yx0Var = (yx0) obj5;
                atb atbVar = (atb) obj4;
                LinearLayout linearLayout = (LinearLayout) obj3;
                long[] jArr = (long[]) obj2;
                va7 va7Var = (va7) obj;
                wt0 g = wt0.g(i);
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
                arrayList.add(0, dgc.h(i).f());
                hx5 hx5Var = new hx5(yx0Var.b, atbVar, linearLayout, false, false, true);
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
                        if (ae2.V(chat)) {
                            j = -chat.id;
                        }
                    }
                    long j2 = j;
                    if (j2 == jArr[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    hx5Var.f(tLObject, z, new xf2(jArr, j2, va7Var, (byte) 13));
                }
                hx5Var.t = false;
                hx5Var.s = (short) 0;
                hx5Var.Y(5);
                hx5Var.d0(gl.M(24.0f), 0.0f);
                hx5Var.c0();
                return;
            case 2:
                lnc lncVar = (lnc) obj5;
                LinearLayout linearLayout2 = (LinearLayout) obj4;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj3;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj2;
                i89 i89Var = (i89) obj;
                int currentItem = lncVar.getCurrentItem();
                if (i != currentItem) {
                    i89 i89Var2 = (i89) linearLayout2.getChildAt(currentItem);
                    atomicBoolean.set(true);
                    lncVar.x(i, true);
                    float scrollX = horizontalScrollView.getScrollX();
                    float x = i89Var.getX() - ((horizontalScrollView.getWidth() - i89Var.getWidth()) / 2.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    duration.setInterpolator(q53.f);
                    duration.addUpdateListener(new l1(horizontalScrollView, scrollX, x, i89Var2, i89Var));
                    duration.start();
                    return;
                }
                return;
            case 3:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (d73) obj3, (Context) obj4);
                String M0 = ue6.M0(2131748544, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ue6.M0(2131748545, null);
                alertDialog$Builder.j(ue6.M0(2131745741, null), new zm((c33) obj5, (o51) obj2, (TL_phone.getGroupCallStreamRtmpUrl) obj, this.b, (byte) 3));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 4:
                o51 o51Var = (o51) obj5;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj4;
                yx0[] yx0VarArr = (yx0[]) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                String str = (String) obj;
                if (!o51Var.R) {
                    o51Var.setLoading(true);
                    TL_stars.TL_changeStarsSubscription tL_changeStarsSubscription = new TL_stars.TL_changeStarsSubscription();
                    tL_changeStarsSubscription.canceled = Boolean.FALSE;
                    tL_changeStarsSubscription.peer = new TLRPC.TL_inputPeerSelf();
                    tL_changeStarsSubscription.subscription_id = starsSubscription.id;
                    int i3 = this.b;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_changeStarsSubscription, new qu0(o51Var, yx0VarArr, i3, tLObject2, str));
                    return;
                }
                return;
            default:
                atb atbVar2 = (atb) obj4;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) obj2;
                Context context = (Context) obj;
                hx5 I = hx5.I(((wo7[]) obj5)[0].c, atbVar2, (ImageView) obj3);
                if (!TextUtils.isEmpty(wallettransactionArr[0].tx_hash)) {
                    I.b(2131232362, ue6.M0(2131742511, null), new ogc(context, i, wallettransactionArr, (byte) 2), false);
                }
                I.b(2131232848, ue6.M0(2131742509, null), new re0(context, atbVar2, (byte) 2), false);
                I.d0(0.0f, -gl.M(48.0f));
                I.c0();
                return;
        }
    }

    public ae(o51 o51Var, TL_stars.StarsSubscription starsSubscription, int i, yx0[] yx0VarArr, TLObject tLObject, String str) {
        this.a = (byte) 4;
        this.c = o51Var;
        this.d = starsSubscription;
        this.b = i;
        this.e = yx0VarArr;
        this.f = tLObject;
        this.h = str;
    }

    public ae(pu7 pu7Var, pu7 pu7Var2, pu7 pu7Var3, int i, sed sedVar, vhc vhcVar) {
        this.a = (byte) 0;
        this.c = pu7Var;
        this.d = pu7Var2;
        this.e = pu7Var3;
        this.b = i;
        this.f = sedVar;
        this.h = vhcVar;
    }

    public ae(lnc lncVar, int i, LinearLayout linearLayout, AtomicBoolean atomicBoolean, HorizontalScrollView horizontalScrollView, i89 i89Var) {
        this.a = (byte) 2;
        this.c = lncVar;
        this.b = i;
        this.d = linearLayout;
        this.e = atomicBoolean;
        this.f = horizontalScrollView;
        this.h = i89Var;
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
