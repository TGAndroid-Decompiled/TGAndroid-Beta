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
public final class je implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public je(int i, ly0 ly0Var, stb stbVar, LinearLayout linearLayout, long[] jArr, ob7 ob7Var) {
        this.a = (byte) 1;
        this.b = i;
        this.c = ly0Var;
        this.d = stbVar;
        this.e = linearLayout;
        this.f = jArr;
        this.h = ob7Var;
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
                fv7 fv7Var = (fv7) obj3;
                rfd rfdVar = (rfd) obj2;
                qic qicVar = (qic) obj;
                TL_account.TL_birthday tL_birthday = new TL_account.TL_birthday();
                tL_birthday.day = ((fv7) obj5).getValue();
                tL_birthday.month = ((fv7) obj4).getValue() + 1;
                if (fv7Var.getValue() != i) {
                    tL_birthday.flags |= 1;
                    tL_birthday.year = fv7Var.getValue();
                }
                ((ly0) rfdVar.a).w0.run();
                qicVar.a(tL_birthday);
                return;
            case 1:
                ly0 ly0Var = (ly0) obj5;
                stb stbVar = (stb) obj4;
                LinearLayout linearLayout = (LinearLayout) obj3;
                long[] jArr = (long[]) obj2;
                ob7 ob7Var = (ob7) obj;
                ju0 g = ju0.g(i);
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
                arrayList.add(0, ygc.h(i).f());
                dy5 dy5Var = new dy5(ly0Var.b, stbVar, linearLayout, false, false, true);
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
                        if (oe2.V(chat)) {
                            j = -chat.id;
                        }
                    }
                    long j2 = j;
                    if (j2 == jArr[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    dy5Var.f(tLObject, z, new lg2(jArr, j2, ob7Var, (byte) 13));
                }
                dy5Var.t = false;
                dy5Var.s = (short) 0;
                dy5Var.Y(5);
                dy5Var.d0(pl.M(24.0f), 0.0f);
                dy5Var.c0();
                return;
            case 2:
                goc gocVar = (goc) obj5;
                LinearLayout linearLayout2 = (LinearLayout) obj4;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj3;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj2;
                a99 a99Var = (a99) obj;
                int currentItem = gocVar.getCurrentItem();
                if (i != currentItem) {
                    a99 a99Var2 = (a99) linearLayout2.getChildAt(currentItem);
                    atomicBoolean.set(true);
                    gocVar.x(i, true);
                    float scrollX = horizontalScrollView.getScrollX();
                    float x = a99Var.getX() - ((horizontalScrollView.getWidth() - a99Var.getWidth()) / 2.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    duration.setInterpolator(k63.f);
                    duration.addUpdateListener(new l1(horizontalScrollView, scrollX, x, a99Var2, a99Var));
                    duration.start();
                    return;
                }
                return;
            case 3:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (x73) obj3, (Context) obj4);
                String M0 = qf6.M0(2131748541, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = qf6.M0(2131748542, null);
                alertDialog$Builder.j(qf6.M0(2131745735, null), new nn((w33) obj5, (b61) obj2, (TL_phone.getGroupCallStreamRtmpUrl) obj, this.b, (byte) 3));
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 4:
                b61 b61Var = (b61) obj5;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj4;
                ly0[] ly0VarArr = (ly0[]) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                String str = (String) obj;
                if (!b61Var.R) {
                    b61Var.setLoading(true);
                    TL_stars.TL_changeStarsSubscription tL_changeStarsSubscription = new TL_stars.TL_changeStarsSubscription();
                    tL_changeStarsSubscription.canceled = Boolean.FALSE;
                    tL_changeStarsSubscription.peer = new TLRPC.TL_inputPeerSelf();
                    tL_changeStarsSubscription.subscription_id = starsSubscription.id;
                    int i3 = this.b;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_changeStarsSubscription, new dv0(b61Var, ly0VarArr, i3, tLObject2, str));
                    return;
                }
                return;
            default:
                stb stbVar2 = (stb) obj4;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) obj2;
                Context context = (Context) obj;
                dy5 I = dy5.I(((mp7[]) obj5)[0].c, stbVar2, (ImageView) obj3);
                if (!TextUtils.isEmpty(wallettransactionArr[0].tx_hash)) {
                    I.b(2131232362, qf6.M0(2131742504, null), new jhc(context, i, wallettransactionArr, (byte) 2), false);
                }
                I.b(2131232848, qf6.M0(2131742502, null), new ff0(context, stbVar2, (byte) 2), false);
                I.d0(0.0f, -pl.M(48.0f));
                I.c0();
                return;
        }
    }

    public je(b61 b61Var, TL_stars.StarsSubscription starsSubscription, int i, ly0[] ly0VarArr, TLObject tLObject, String str) {
        this.a = (byte) 4;
        this.c = b61Var;
        this.d = starsSubscription;
        this.b = i;
        this.e = ly0VarArr;
        this.f = tLObject;
        this.h = str;
    }

    public je(fv7 fv7Var, fv7 fv7Var2, fv7 fv7Var3, int i, rfd rfdVar, qic qicVar) {
        this.a = (byte) 0;
        this.c = fv7Var;
        this.d = fv7Var2;
        this.e = fv7Var3;
        this.b = i;
        this.f = rfdVar;
        this.h = qicVar;
    }

    public je(goc gocVar, int i, LinearLayout linearLayout, AtomicBoolean atomicBoolean, HorizontalScrollView horizontalScrollView, a99 a99Var) {
        this.a = (byte) 2;
        this.c = gocVar;
        this.b = i;
        this.d = linearLayout;
        this.e = atomicBoolean;
        this.f = horizontalScrollView;
        this.h = a99Var;
    }

    public je(Object obj, Object obj2, Object obj3, int i, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
        this.b = i;
    }
}
