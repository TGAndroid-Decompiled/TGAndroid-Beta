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
public final class msb implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public msb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onClick(View view) {
        long j;
        mo2 mo2Var;
        long j2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((bi3) this.b).a((TLRPC.TL_payments_checkedGiftCode) this.c);
                return;
            case 1:
                ((bi3) this.b).a((TLRPC.Chat) this.c);
                return;
            case 2:
                bm.g((CharSequence) this.b);
                ((dra) this.c).run();
                return;
            case 3:
                boolean[] zArr = (boolean[]) this.c;
                ((vy0) this.b).dismiss();
                if (!zArr[0]) {
                    oj7.e1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    return;
                }
                return;
            case 4:
                j1c j1cVar = (j1c) this.b;
                Context context = (Context) this.c;
                if (j1cVar.getParentActivity() != null) {
                    ekd ekdVar = new ekd(j1cVar.getParentActivity(), (cyb) null);
                    ((vy0) ekdVar.a).u0 = false;
                    LinearLayout i2 = ss9.i(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(ki6.M0(2131752071, null));
                    zu2.s(textView, gyb.d5, null, 1, 20.0f);
                    i2.addView(textView, l3f.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new y52((byte) 26));
                    ((vy0) ekdVar.a).N = i2;
                    ArrayList arrayList = new ArrayList();
                    int size = gyb.F.size();
                    while (i < size) {
                        fyb fybVar = (fyb) gyb.F.get(i);
                        TLRPC.TL_theme tL_theme = fybVar.G;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(fybVar);
                        }
                        i++;
                    }
                    vyb vybVar = new vyb(context, j1cVar, arrayList, new ArrayList(), ekdVar);
                    i2.addView(vybVar, l3f.k(0.0f, 7.0f, 0.0f, 1.0f, -1, 148));
                    vybVar.H1(j1cVar.fragmentView.getMeasuredWidth());
                    j1cVar.showDialog((vy0) ekdVar.a);
                    return;
                }
                return;
            case 5:
                ((wac) this.b).d();
                gw1 gw1Var = ((kt1) this.c).a;
                j8c g0 = j8c.g0(-gw1Var.l6, 0L);
                g0.E = gw1Var;
                gw1Var.presentFragment(g0);
                return;
            case 6:
                lec lecVar = (lec) this.b;
                lecVar.b2 = false;
                lecVar.N0();
                ((vjc) this.c).O(true);
                lecVar.y0();
                return;
            case 7:
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = ((gec) this.b).s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(f73.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 8:
                it1 it1Var = (it1) this.b;
                ((o8) this.c).d(true);
                pec.a(it1Var.getContext(), it1Var.d);
                return;
            case 9:
                o61 o61Var = (o61) this.b;
                vy0 vy0Var = (vy0) this.c;
                if (o61Var.J > 0) {
                    bm.D3(3.0f, o61Var, null);
                    gy0.APP_ERROR.a();
                    return;
                }
                vy0Var.dismiss();
                return;
            case 10:
                UndoView undoView = (UndoView) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                int i3 = UndoView.j0;
                undoView.d(1, true);
                TLRPC.TL_payments_getPaymentReceipt tL_payments_getPaymentReceipt = new TLRPC.TL_payments_getPaymentReceipt();
                tL_payments_getPaymentReceipt.msg_id = message.id;
                e eVar = undoView.s;
                tL_payments_getPaymentReceipt.peer = eVar.getMessagesController().m1(message.peer_id);
                eVar.getConnectionsManager().sendRequest(tL_payments_getPaymentReceipt, new xv9(undoView, (byte) 20), 2);
                return;
            case 11:
                tkc tkcVar = (tkc) this.b;
                File file = (File) this.c;
                Activity X = bm.X(tkcVar.getContext());
                if (X != null) {
                    bm.v2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    tkcVar.dismiss();
                    return;
                }
                return;
            case 12:
                dmc dmcVar = (dmc) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = dmcVar.X1;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    dmcVar.d2.remove(l);
                }
                dmcVar.T0();
                dmcVar.Q1.b(true, hashSet, new xlc(dmcVar, (byte) 5), null);
                dmcVar.b1(true, true);
                dmcVar.U0();
                return;
            case 13:
                final dmc dmcVar2 = (dmc) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                v06 I = v06.I(dmcVar2.c, dmcVar2.H0, (View) view.getParent());
                I.b(2131232608, ki6.M0(2131745235, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        TLRPC.User user2 = user;
                        dmc dmcVar3 = dmcVar2;
                        switch (b) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = dmcVar3.n1;
                                    if (eVar2 == null) {
                                        e S = LaunchActivity.S();
                                        ?? obj2 = new Object();
                                        obj2.a = true;
                                        if (S != 0) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("user_id", user2.id);
                                            S.showAsSheet(new gw1(bundle), obj2);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("user_id", user2.id);
                                    eVar2.presentFragment(new gw1(bundle2));
                                    return;
                                }
                                return;
                            default:
                                if (user2 != null) {
                                    e eVar3 = dmcVar3.n1;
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
                I.b(2131232276, ki6.M0(2131747428, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        TLRPC.User user2 = user;
                        dmc dmcVar3 = dmcVar2;
                        switch (b) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = dmcVar3.n1;
                                    if (eVar2 == null) {
                                        e S = LaunchActivity.S();
                                        ?? obj2 = new Object();
                                        obj2.a = true;
                                        if (S != 0) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("user_id", user2.id);
                                            S.showAsSheet(new gw1(bundle), obj2);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("user_id", user2.id);
                                    eVar2.presentFragment(new gw1(bundle2));
                                    return;
                                }
                                return;
                            default:
                                if (user2 != null) {
                                    e eVar3 = dmcVar3.n1;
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
                avc avcVar = (avc) this.b;
                Activity activity = (Activity) this.c;
                dmc dmcVar3 = avcVar.N;
                if (dmcVar3 != null) {
                    dmcVar3.dismiss();
                    avcVar.N = null;
                }
                dmc dmcVar4 = new dmc(activity, avcVar.a, new r83());
                TLRPC.User user2 = avcVar.c;
                if (user2 != null) {
                    j = user2.id;
                } else {
                    j = 0;
                }
                TLRPC.User user3 = avcVar.d;
                if (user3 != null) {
                    j2 = user3.id;
                }
                long[] jArr = {j, j2};
                for (int i4 = 0; i4 < 2; i4++) {
                    dmcVar4.o2.add(Long.valueOf(jArr[i4]));
                }
                dmcVar4.a1(false, true);
                dmcVar4.p2 = new yq0((byte) 4);
                avcVar.N = dmcVar4;
                dmcVar4.show();
                return;
            case 17:
                boolean[] zArr2 = (boolean[]) this.b;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                ((dj2) this.c).c(z, true);
                return;
            case 18:
                rvc rvcVar = (rvc) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (!a.x) {
                        avc.n((Activity) context2, rvcVar.N);
                        return;
                    }
                    Intent intent = new Intent(context2, LaunchActivity.class);
                    intent.setAction("voip");
                    context2.startActivity(intent);
                    return;
                }
                return;
            case 19:
                k0d k0dVar = (k0d) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e S = LaunchActivity.S();
                if (S != null) {
                    k0dVar.dismiss();
                    f5d f5dVar = new f5d();
                    f5dVar.o0(nftitem);
                    S.presentFragment(f5dVar);
                    return;
                }
                return;
            case 20:
                ((ki2) this.b).run();
                ((as7[]) this.c)[0].dismiss();
                return;
            case 21:
                dj2 dj2Var = (dj2) this.b;
                TextView textView2 = (TextView) this.c;
                dj2Var.c(!dj2Var.b(), true);
                if (!dj2Var.b()) {
                    i = 8;
                }
                textView2.setVisibility(i);
                return;
            case 22:
                ((n5d) this.b).j0((Context) this.c);
                return;
            case 23:
                ((vy0) this.b).dismiss();
                ((tzc) this.c).run();
                return;
            case 24:
                ((vy0) this.b).dismiss();
                ((tzc) this.c).run();
                return;
            default:
                o61 o61Var2 = (o61) this.b;
                int[] iArr = (int[]) this.c;
                if (!o61Var2.R && (mo2Var = q7d.d) != null) {
                    o61Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] j3 = mo2Var.j();
                        rhd rhdVar = new qe4(applicationContext, e65.c).i;
                        lge lgeVar = new lge(rhdVar, (String) mo2Var.e, "/tg-wear-auth/answer", j3);
                        rhdVar.b.d(0, lgeVar);
                        yrd.a(lgeVar, cm5.f).addOnSuccessListener(new hd8(mo2Var, o61Var2, iArr, (byte) 25)).addOnFailureListener(new n7d(o61Var2, (byte) 0));
                        return;
                    } catch (Exception e) {
                        cg4.g(e, true);
                        o61Var2.setLoading(false);
                        return;
                    }
                }
                return;
        }
    }
}
