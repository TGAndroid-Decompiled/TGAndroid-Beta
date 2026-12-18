package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.messenger.video.VideoAds;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class n0c implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public n0c(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onClick(View view) {
        long j;
        pp2 pp2Var;
        long j2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((gp3) this.b).a((TLRPC.TL_payments_checkedGiftCode) this.c);
                return;
            case 1:
                ((gp3) this.b).a((TLRPC.Chat) this.c);
                return;
            case 2:
                cm.g((CharSequence) this.b);
                ((gab) this.c).run();
                return;
            case 3:
                boolean[] zArr = (boolean[]) this.c;
                ((jz0) this.b).dismiss();
                if (!zArr[0]) {
                    ep7.e1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    return;
                }
                return;
            case 4:
                o9c o9cVar = (o9c) this.b;
                Context context = (Context) this.c;
                if (o9cVar.getParentActivity() != null) {
                    sud sudVar = new sud(o9cVar.getParentActivity(), (f6c) null);
                    ((jz0) sudVar.b).x0 = false;
                    LinearLayout k = le9.k(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(on6.M0(2131752071, null));
                    nk4.w(textView, j6c.d5, null, 1, 20.0f);
                    k.addView(textView, zdf.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new a72((byte) 26));
                    ((jz0) sudVar.b).Q = k;
                    ArrayList arrayList = new ArrayList();
                    int size = j6c.F.size();
                    while (i < size) {
                        i6c i6cVar = (i6c) j6c.F.get(i);
                        TLRPC.TL_theme tL_theme = i6cVar.J;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(i6cVar);
                        }
                        i++;
                    }
                    z6c z6cVar = new z6c(context, o9cVar, arrayList, new ArrayList(), sudVar);
                    k.addView(z6cVar, zdf.k(0.0f, 7.0f, 0.0f, 1.0f, -1, 148));
                    z6cVar.H1(o9cVar.fragmentView.getMeasuredWidth());
                    o9cVar.showDialog((jz0) sudVar.b);
                    return;
                }
                return;
            case 5:
                ((fjc) this.b).d();
                zw1 zw1Var = ((cu1) this.c).a;
                qgc m0 = qgc.m0(-zw1Var.o6, 0L);
                m0.H = zw1Var;
                zw1Var.presentFragment(m0);
                return;
            case 6:
                bnc bncVar = (bnc) this.b;
                bncVar.e2 = false;
                bncVar.N0();
                ((ksc) this.c).O(true);
                bncVar.x0();
                return;
            case 7:
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = ((wmc) this.b).s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(i83.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 8:
                au1 au1Var = (au1) this.b;
                ((o8) this.c).d(true);
                fnc.a(au1Var.getContext(), au1Var.d);
                return;
            case 9:
                f71 f71Var = (f71) this.b;
                jz0 jz0Var = (jz0) this.c;
                if (f71Var.M > 0) {
                    cm.D3(3.0f, f71Var, null);
                    uy0.APP_ERROR.a();
                    return;
                }
                jz0Var.dismiss();
                return;
            case 10:
                UndoView undoView = (UndoView) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                int i2 = UndoView.m0;
                undoView.d(1, true);
                TLRPC.TL_payments_getPaymentReceipt tL_payments_getPaymentReceipt = new TLRPC.TL_payments_getPaymentReceipt();
                tL_payments_getPaymentReceipt.msg_id = message.id;
                e eVar = undoView.s;
                tL_payments_getPaymentReceipt.peer = eVar.getMessagesController().m1(message.peer_id);
                eVar.getConnectionsManager().sendRequest(tL_payments_getPaymentReceipt, new u2a(undoView, (byte) 20), 2);
                return;
            case 11:
                ltc ltcVar = (ltc) this.b;
                File file = (File) this.c;
                Activity X = cm.X(ltcVar.getContext());
                if (X != null) {
                    cm.v2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    ltcVar.dismiss();
                    return;
                }
                return;
            case 12:
                tuc tucVar = (tuc) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = tucVar.a2;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    tucVar.g2.remove(l);
                }
                tucVar.T0();
                tucVar.T1.b(true, hashSet, new nuc(tucVar, (byte) 5), null);
                tucVar.b1(true, true);
                tucVar.U0();
                return;
            case 13:
                final tuc tucVar2 = (tuc) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                y56 I = y56.I(tucVar2.c, tucVar2.K0, (View) view.getParent());
                I.b(2131232612, on6.M0(2131745199, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        TLRPC.User user2 = user;
                        tuc tucVar3 = tucVar2;
                        switch (b) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = tucVar3.q1;
                                    if (eVar2 == null) {
                                        e S = LaunchActivity.S();
                                        ?? obj2 = new Object();
                                        obj2.a = true;
                                        if (S != 0) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("user_id", user2.id);
                                            S.showAsSheet(new zw1(bundle), obj2);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("user_id", user2.id);
                                    eVar2.presentFragment(new zw1(bundle2));
                                    return;
                                }
                                return;
                            default:
                                if (user2 != null) {
                                    e eVar3 = tucVar3.q1;
                                    if (eVar3 == null) {
                                        e S2 = LaunchActivity.S();
                                        if (S2 != 0) {
                                            ?? obj3 = new Object();
                                            obj3.a = true;
                                            Bundle bundle3 = new Bundle();
                                            bundle3.putLong("user_id", user2.id);
                                            S2.showAsSheet(new ProfileActivity(bundle3, null), obj3);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("user_id", user2.id);
                                    eVar3.presentFragment(new ProfileActivity(bundle4, null));
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                I.b(2131232280, on6.M0(2131747392, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        TLRPC.User user2 = user;
                        tuc tucVar3 = tucVar2;
                        switch (b) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = tucVar3.q1;
                                    if (eVar2 == null) {
                                        e S = LaunchActivity.S();
                                        ?? obj2 = new Object();
                                        obj2.a = true;
                                        if (S != 0) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("user_id", user2.id);
                                            S.showAsSheet(new zw1(bundle), obj2);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("user_id", user2.id);
                                    eVar2.presentFragment(new zw1(bundle2));
                                    return;
                                }
                                return;
                            default:
                                if (user2 != null) {
                                    e eVar3 = tucVar3.q1;
                                    if (eVar3 == null) {
                                        e S2 = LaunchActivity.S();
                                        if (S2 != 0) {
                                            ?? obj3 = new Object();
                                            obj3.a = true;
                                            Bundle bundle3 = new Bundle();
                                            bundle3.putLong("user_id", user2.id);
                                            S2.showAsSheet(new ProfileActivity(bundle3, null), obj3);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("user_id", user2.id);
                                    eVar3.presentFragment(new ProfileActivity(bundle4, null));
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                I.c0();
                return;
            case 14:
                ((VideoAds) this.b).lambda$show$2((VideoAds.CloseDrawable) this.c, view);
                return;
            case 15:
                ((VideoAds) this.b).lambda$show$18((TLRPC.TL_sponsoredMessage) this.c, view);
                return;
            case 16:
                i5d i5dVar = (i5d) this.b;
                Activity activity = (Activity) this.c;
                tuc tucVar3 = i5dVar.Q;
                if (tucVar3 != null) {
                    tucVar3.dismiss();
                    i5dVar.Q = null;
                }
                tuc tucVar4 = new tuc(activity, i5dVar.a, new x93());
                TLRPC.User user2 = i5dVar.c;
                if (user2 != null) {
                    j = user2.id;
                } else {
                    j = 0;
                }
                TLRPC.User user3 = i5dVar.d;
                if (user3 != null) {
                    j2 = user3.id;
                }
                long[] jArr = {j, j2};
                for (int i3 = 0; i3 < 2; i3++) {
                    tucVar4.r2.add(Long.valueOf(jArr[i3]));
                }
                tucVar4.a1(false, true);
                tucVar4.s2 = new or0((byte) 4);
                i5dVar.Q = tucVar4;
                tucVar4.show();
                return;
            case 17:
                boolean[] zArr2 = (boolean[]) this.b;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                ((gk2) this.c).c(z, true);
                return;
            case 18:
                a6d a6dVar = (a6d) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (!a.x) {
                        i5d.n((Activity) context2, a6dVar.Q);
                        return;
                    }
                    Intent intent = new Intent(context2, LaunchActivity.class);
                    intent.setAction("voip");
                    context2.startActivity(intent);
                    return;
                }
                return;
            case 19:
                tad tadVar = (tad) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e S = LaunchActivity.S();
                if (S != null) {
                    tadVar.dismiss();
                    nfd nfdVar = new nfd();
                    nfdVar.u0(nftitem);
                    S.presentFragment(nfdVar);
                    return;
                }
                return;
            case 20:
                ((nj2) this.b).run();
                ((dy7[]) this.c)[0].dismiss();
                return;
            case 21:
                gk2 gk2Var = (gk2) this.b;
                TextView textView2 = (TextView) this.c;
                gk2Var.c(!gk2Var.b(), true);
                if (!gk2Var.b()) {
                    i = 8;
                }
                textView2.setVisibility(i);
                return;
            case 22:
                ((vfd) this.b).p0((Context) this.c);
                return;
            case 23:
                ((jz0) this.b).dismiss();
                ((dad) this.c).run();
                return;
            case 24:
                ((jz0) this.b).dismiss();
                ((dad) this.c).run();
                return;
            default:
                f71 f71Var2 = (f71) this.b;
                int[] iArr = (int[]) this.c;
                if (!f71Var2.U && (pp2Var = xhd.d) != null) {
                    f71Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] j3 = pp2Var.j();
                        esd esdVar = new di4(applicationContext, sa5.c).i;
                        rqe rqeVar = new rqe(esdVar, (String) pp2Var.e, "/tg-wear-auth/answer", j3);
                        esdVar.b.d(0, rqeVar);
                        g2e.a(rqeVar, ewe.e).addOnSuccessListener(new xj8(pp2Var, f71Var2, iArr, (byte) 25)).addOnFailureListener(new vhd(f71Var2, (byte) 0));
                        return;
                    } catch (Exception e) {
                        pj4.g(e, true);
                        f71Var2.setLoading(false);
                        return;
                    }
                }
                return;
        }
    }
}
