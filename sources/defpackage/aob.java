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
public final class aob implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public aob(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onClick(View view) {
        long j;
        sn2 sn2Var;
        long j2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((xl3) this.b).a((TLRPC.Chat) this.c);
                return;
            case 1:
                pl.g((CharSequence) this.b);
                ((p2b) this.c).run();
                return;
            case 2:
                boolean[] zArr = (boolean[]) this.c;
                ((ly0) this.b).dismiss();
                if (!zArr[0]) {
                    ah7.e1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    return;
                }
                return;
            case 3:
                uwb uwbVar = (uwb) this.b;
                Context context = (Context) this.c;
                if (uwbVar.getParentActivity() != null) {
                    rfd rfdVar = new rfd(uwbVar.getParentActivity(), null);
                    ((ly0) rfdVar.a).u0 = false;
                    LinearLayout i2 = ep9.i(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(qf6.M0(2131752069, null));
                    zt2.t(textView, wtb.j5, null, 1, 20.0f);
                    i2.addView(textView, sye.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new swb((byte) 0));
                    ((ly0) rfdVar.a).N = i2;
                    ArrayList arrayList = new ArrayList();
                    int size = wtb.F.size();
                    while (i < size) {
                        vtb vtbVar = (vtb) wtb.F.get(i);
                        TLRPC.TL_theme tL_theme = vtbVar.G;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(vtbVar);
                        }
                        i++;
                    }
                    lub lubVar = new lub(context, uwbVar, arrayList, new ArrayList(), rfdVar);
                    i2.addView(lubVar, sye.k(0.0f, 7.0f, 0.0f, 1.0f, -1, 148));
                    lubVar.H1(uwbVar.fragmentView.getMeasuredWidth());
                    uwbVar.showDialog((ly0) rfdVar.a);
                    return;
                }
                return;
            case 4:
                ((l6c) this.b).d();
                cw1 cw1Var = ((dt1) this.c).a;
                w3c f0 = w3c.f0(-cw1Var.l6, 0L);
                f0.E = cw1Var;
                cw1Var.presentFragment(f0);
                return;
            case 5:
                z9c z9cVar = (z9c) this.b;
                z9cVar.b2 = false;
                z9cVar.N0();
                ((lfc) this.c).O(true);
                z9cVar.y0();
                return;
            case 6:
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = ((u9c) this.b).s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(k63.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 7:
                bt1 bt1Var = (bt1) this.b;
                ((m8) this.c).d(true);
                eac.a(bt1Var.getContext(), bt1Var.d);
                return;
            case 8:
                b61 b61Var = (b61) this.b;
                ly0 ly0Var = (ly0) this.c;
                if (b61Var.J > 0) {
                    pl.C3(3.0f, b61Var, null);
                    wx0.APP_ERROR.a();
                    return;
                }
                ly0Var.dismiss();
                return;
            case 9:
                UndoView undoView = (UndoView) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                int i3 = UndoView.j0;
                undoView.d(1, true);
                TLRPC.TL_payments_getPaymentReceipt tL_payments_getPaymentReceipt = new TLRPC.TL_payments_getPaymentReceipt();
                tL_payments_getPaymentReceipt.msg_id = message.id;
                e eVar = undoView.s;
                tL_payments_getPaymentReceipt.peer = eVar.getMessagesController().m1(message.peer_id);
                eVar.getConnectionsManager().sendRequest(tL_payments_getPaymentReceipt, new iv9(undoView, (byte) 19), 2);
                return;
            case 10:
                jgc jgcVar = (jgc) this.b;
                File file = (File) this.c;
                Activity X = pl.X(jgcVar.getContext());
                if (X != null) {
                    pl.u2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    jgcVar.dismiss();
                    return;
                }
                return;
            case 11:
                thc thcVar = (thc) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = thcVar.X1;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    thcVar.d2.remove(l);
                }
                thcVar.T0();
                thcVar.Q1.b(true, hashSet, new nhc(thcVar, (byte) 5), null);
                thcVar.b1(true, true);
                thcVar.U0();
                return;
            case 12:
                final thc thcVar2 = (thc) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                dy5 I = dy5.I(thcVar2.c, thcVar2.H0, (View) view.getParent());
                I.b(2131232602, qf6.M0(2131745313, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        TLRPC.User user2 = user;
                        thc thcVar3 = thcVar2;
                        switch (b) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = thcVar3.n1;
                                    if (eVar2 == null) {
                                        e S = LaunchActivity.S();
                                        ?? obj2 = new Object();
                                        obj2.a = true;
                                        if (S != 0) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("user_id", user2.id);
                                            S.showAsSheet(new cw1(bundle), obj2);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("user_id", user2.id);
                                    eVar2.presentFragment(new cw1(bundle2));
                                    return;
                                }
                                return;
                            default:
                                if (user2 != null) {
                                    e eVar3 = thcVar3.n1;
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
                I.b(2131232274, qf6.M0(2131747500, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        TLRPC.User user2 = user;
                        thc thcVar3 = thcVar2;
                        switch (b) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = thcVar3.n1;
                                    if (eVar2 == null) {
                                        e S = LaunchActivity.S();
                                        ?? obj2 = new Object();
                                        obj2.a = true;
                                        if (S != 0) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("user_id", user2.id);
                                            S.showAsSheet(new cw1(bundle), obj2);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("user_id", user2.id);
                                    eVar2.presentFragment(new cw1(bundle2));
                                    return;
                                }
                                return;
                            default:
                                if (user2 != null) {
                                    e eVar3 = thcVar3.n1;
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
            case 13:
                ((VideoAds) this.b).lambda$show$2((VideoAds.CloseDrawable) this.c, view);
                return;
            case 14:
                ((VideoAds) this.b).lambda$show$18((TLRPC.TL_sponsoredMessage) this.c, view);
                return;
            case 15:
                qqc qqcVar = (qqc) this.b;
                Activity activity = (Activity) this.c;
                thc thcVar3 = qqcVar.N;
                if (thcVar3 != null) {
                    thcVar3.dismiss();
                    qqcVar.N = null;
                }
                thc thcVar4 = new thc(activity, qqcVar.a, new w73());
                TLRPC.User user2 = qqcVar.c;
                if (user2 != null) {
                    j = user2.id;
                } else {
                    j = 0;
                }
                TLRPC.User user3 = qqcVar.d;
                if (user3 != null) {
                    j2 = user3.id;
                }
                long[] jArr = {j, j2};
                for (int i4 = 0; i4 < 2; i4++) {
                    thcVar4.o2.add(Long.valueOf(jArr[i4]));
                }
                thcVar4.a1(false, true);
                thcVar4.p2 = new nq0((byte) 4);
                qqcVar.N = thcVar4;
                thcVar4.show();
                return;
            case 16:
                boolean[] zArr2 = (boolean[]) this.b;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                ((ji2) this.c).c(z, true);
                return;
            case 17:
                hrc hrcVar = (hrc) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (!a.x) {
                        qqc.n((Activity) context2, hrcVar.N);
                        return;
                    }
                    Intent intent = new Intent(context2, LaunchActivity.class);
                    intent.setAction("voip");
                    context2.startActivity(intent);
                    return;
                }
                return;
            case 18:
                wvc wvcVar = (wvc) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e S = LaunchActivity.S();
                if (S != null) {
                    wvcVar.dismiss();
                    s0d s0dVar = new s0d();
                    s0dVar.n0(nftitem);
                    S.presentFragment(s0dVar);
                    return;
                }
                return;
            case 19:
                ((yl1) this.b).run();
                ((mp7[]) this.c)[0].dismiss();
                return;
            case 20:
                ji2 ji2Var = (ji2) this.b;
                TextView textView2 = (TextView) this.c;
                ji2Var.c(!ji2Var.b(), true);
                if (!ji2Var.b()) {
                    i = 8;
                }
                textView2.setVisibility(i);
                return;
            case 21:
                ((z0d) this.b).i0((Context) this.c);
                return;
            case 22:
                ((ly0) this.b).dismiss();
                ((gvc) this.c).run();
                return;
            case 23:
                ((ly0) this.b).dismiss();
                ((gvc) this.c).run();
                return;
            case 24:
                gvc gvcVar = (gvc) this.c;
                ((ly0) this.b).dismiss();
                if (gvcVar != null) {
                    gvcVar.run();
                    return;
                }
                return;
            default:
                b61 b61Var2 = (b61) this.b;
                int[] iArr = (int[]) this.c;
                if (!b61Var2.R && (sn2Var = b3d.d) != null) {
                    b61Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] k = sn2Var.k();
                        fdd fddVar = new jd4(applicationContext, r35.c).i;
                        ybe ybeVar = new ybe(fddVar, (String) sn2Var.e, "/tg-wear-auth/answer", k);
                        fddVar.b.d(0, ybeVar);
                        lnd.a(ybeVar, lj5.f).addOnSuccessListener(new o98(sn2Var, b61Var2, iArr, (byte) 25)).addOnFailureListener(new z2d(b61Var2, (byte) 0));
                        return;
                    } catch (Exception e) {
                        ve4.g(e, true);
                        b61Var2.setLoading(false);
                        return;
                    }
                }
                return;
        }
    }
}
