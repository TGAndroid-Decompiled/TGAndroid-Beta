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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_phone_getGroupCallStreamRtmpUrl;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ve implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public ve(int i, ry0 ry0Var, k0c k0cVar, LinearLayout linearLayout, long[] jArr, ef7 ef7Var) {
        this.a = (byte) 1;
        this.b = i;
        this.c = ry0Var;
        this.d = k0cVar;
        this.e = linearLayout;
        this.f = jArr;
        this.h = ef7Var;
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
                uz7 uz7Var = (uz7) obj3;
                mnd mndVar = (mnd) obj2;
                cqc cqcVar = (cqc) obj;
                TL_account.TL_birthday tL_birthday = new TL_account.TL_birthday();
                tL_birthday.day = ((uz7) obj5).getValue();
                tL_birthday.month = ((uz7) obj4).getValue() + 1;
                if (uz7Var.getValue() != i) {
                    tL_birthday.flags |= 1;
                    tL_birthday.year = uz7Var.getValue();
                }
                ((ry0) mndVar.b).w0.run();
                cqcVar.a(tL_birthday);
                return;
            case 1:
                ry0 ry0Var = (ry0) obj5;
                k0c k0cVar = (k0c) obj4;
                LinearLayout linearLayout = (LinearLayout) obj3;
                long[] jArr = (long[]) obj2;
                ef7 ef7Var = (ef7) obj;
                pu0 g = pu0.g(i);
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
                arrayList.add(0, znc.h(i).f());
                g16 g16Var = new g16(ry0Var.b, k0cVar, linearLayout, false, false, true);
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
                    g16Var.f(tLObject, z, new bh2(jArr, j2, ef7Var, (byte) 13));
                }
                g16Var.t = false;
                g16Var.s = (short) 0;
                g16Var.Y(5);
                g16Var.d0(bm.M(24.0f), 0.0f);
                g16Var.c0();
                return;
            case 2:
                yvc yvcVar = (yvc) obj5;
                LinearLayout linearLayout2 = (LinearLayout) obj4;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj3;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj2;
                re9 re9Var = (re9) obj;
                int currentItem = yvcVar.getCurrentItem();
                if (i != currentItem) {
                    re9 re9Var2 = (re9) linearLayout2.getChildAt(currentItem);
                    atomicBoolean.set(true);
                    yvcVar.x(i, true);
                    float x = re9Var.getX() - ((horizontalScrollView.getWidth() - re9Var.getWidth()) / 2.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    duration.setInterpolator(a73.f);
                    duration.addUpdateListener(new l1(horizontalScrollView, horizontalScrollView.getScrollX(), x, re9Var2, re9Var));
                    duration.start();
                    return;
                }
                return;
            case 3:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (n83) obj3, (Context) obj4);
                String M0 = wi6.M0(2131748467, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = wi6.M0(2131748468, null);
                alertDialog$Builder.j(wi6.M0(2131745613, null), new ao((n43) obj5, (l61) obj2, (TLMethod_phone_getGroupCallStreamRtmpUrl) obj, this.b, (byte) 3));
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 4:
                l61 l61Var = (l61) obj5;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj4;
                ry0[] ry0VarArr = (ry0[]) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                String str = (String) obj;
                if (!l61Var.R) {
                    l61Var.setLoading(true);
                    TL_stars.TL_changeStarsSubscription tL_changeStarsSubscription = new TL_stars.TL_changeStarsSubscription();
                    tL_changeStarsSubscription.canceled = Boolean.FALSE;
                    tL_changeStarsSubscription.peer = new TLRPC.TL_inputPeerSelf();
                    tL_changeStarsSubscription.subscription_id = starsSubscription.id;
                    int i3 = this.b;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_changeStarsSubscription, new jv0(l61Var, ry0VarArr, i3, tLObject2, str));
                    return;
                }
                return;
            default:
                k0c k0cVar2 = (k0c) obj4;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) obj2;
                Context context = (Context) obj;
                g16 I = g16.I(((ct7[]) obj5)[0].c, k0cVar2, (ImageView) obj3);
                if (!TextUtils.isEmpty(wallettransactionArr[0].tx_hash)) {
                    I.b(2131232368, wi6.M0(2131742337, null), new h6c(context, i, wallettransactionArr, (byte) 5), false);
                }
                I.b(2131232859, wi6.M0(2131742335, null), new qf0(context, k0cVar2, (byte) 2), false);
                I.d0(0.0f, -bm.M(48.0f));
                I.c0();
                return;
        }
    }

    public ve(l61 l61Var, TL_stars.StarsSubscription starsSubscription, int i, ry0[] ry0VarArr, TLObject tLObject, String str) {
        this.a = (byte) 4;
        this.c = l61Var;
        this.d = starsSubscription;
        this.b = i;
        this.e = ry0VarArr;
        this.f = tLObject;
        this.h = str;
    }

    public ve(uz7 uz7Var, uz7 uz7Var2, uz7 uz7Var3, int i, mnd mndVar, cqc cqcVar) {
        this.a = (byte) 0;
        this.c = uz7Var;
        this.d = uz7Var2;
        this.e = uz7Var3;
        this.b = i;
        this.f = mndVar;
        this.h = cqcVar;
    }

    public ve(yvc yvcVar, int i, LinearLayout linearLayout, AtomicBoolean atomicBoolean, HorizontalScrollView horizontalScrollView, re9 re9Var) {
        this.a = (byte) 2;
        this.c = yvcVar;
        this.b = i;
        this.d = linearLayout;
        this.e = atomicBoolean;
        this.f = horizontalScrollView;
        this.h = re9Var;
    }

    public ve(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
        this.b = i;
    }
}
