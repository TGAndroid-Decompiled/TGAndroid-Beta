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
import org.telegram.tlgen.TLMethod_payments_getPaymentReceipt;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class i1c implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public i1c(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onClick(View view) {
        long j;
        pq2 pq2Var;
        long j2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((jq3) this.b).a((TLRPC.TL_payments_checkedGiftCode) this.c);
                return;
            case 1:
                ((jq3) this.b).a((TLRPC.Chat) this.c);
                return;
            case 2:
                cn.g((CharSequence) this.b);
                ((xab) this.c).run();
                return;
            case 3:
                boolean[] zArr = (boolean[]) this.c;
                ((h01) this.b).dismiss();
                if (!zArr[0]) {
                    cq7.g1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    return;
                }
                return;
            case 4:
                hac hacVar = (hac) this.b;
                Context context = (Context) this.c;
                if (hacVar.getParentActivity() != null) {
                    wvd wvdVar = new wvd(hacVar.getParentActivity(), (z6c) null);
                    ((h01) wvdVar.b).x0 = false;
                    LinearLayout j3 = hd9.j(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(uo6.M0(2131752035, null));
                    pl4.w(textView, d7c.d5, null, 1, 20.0f);
                    j3.addView(textView, eff.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new v72((byte) 26));
                    ((h01) wvdVar.b).Q = j3;
                    ArrayList arrayList = new ArrayList();
                    int size = d7c.F.size();
                    while (i < size) {
                        c7c c7cVar = (c7c) d7c.F.get(i);
                        TLRPC.TL_theme tL_theme = c7cVar.J;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(c7cVar);
                        }
                        i++;
                    }
                    s7c s7cVar = new s7c(context, hacVar, arrayList, new ArrayList(), wvdVar);
                    j3.addView(s7cVar, eff.k(0.0f, 7.0f, 0.0f, 1.0f, -1, 148));
                    s7cVar.J1(hacVar.fragmentView.getMeasuredWidth());
                    hacVar.showDialog((h01) wvdVar.b);
                    return;
                }
                return;
            case 5:
                ((zjc) this.b).d();
                wx1 wx1Var = ((yu1) this.c).a;
                mhc m0 = mhc.m0(-wx1Var.p6, 0L);
                m0.H = wx1Var;
                wx1Var.presentFragment(m0);
                return;
            case 6:
                ync yncVar = (ync) this.b;
                yncVar.e2 = false;
                yncVar.O0();
                ((jtc) this.c).O(true);
                yncVar.z0();
                return;
            case 7:
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = ((tnc) this.b).s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(k93.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 8:
                vu1 vu1Var = (vu1) this.b;
                ((o8) this.c).d(true);
                coc.a(vu1Var.getContext(), vu1Var.d);
                return;
            case 9:
                d81 d81Var = (d81) this.b;
                h01 h01Var = (h01) this.c;
                if (d81Var.M > 0) {
                    cn.E3(3.0f, d81Var, null);
                    sz0.APP_ERROR.a();
                    return;
                }
                h01Var.dismiss();
                return;
            case 10:
                UndoView undoView = (UndoView) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                int i2 = UndoView.m0;
                undoView.d(1, true);
                TLMethod_payments_getPaymentReceipt tLMethod_payments_getPaymentReceipt = new TLMethod_payments_getPaymentReceipt();
                tLMethod_payments_getPaymentReceipt.msg_id = message.id;
                e eVar = undoView.s;
                tLMethod_payments_getPaymentReceipt.peer = eVar.getMessagesController().q1(message.peer_id);
                eVar.getConnectionsManager().sendRequest(tLMethod_payments_getPaymentReceipt, new aja(undoView, (byte) 18), 2);
                return;
            case 11:
                kuc kucVar = (kuc) this.b;
                File file = (File) this.c;
                Activity X = cn.X(kucVar.getContext());
                if (X != null) {
                    cn.w2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    kucVar.dismiss();
                    return;
                }
                return;
            case 12:
                svc svcVar = (svc) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = svcVar.a2;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    svcVar.g2.remove(l);
                }
                svcVar.U0();
                svcVar.T1.b(true, hashSet, new mvc(svcVar, (byte) 5), null);
                svcVar.c1(true, true);
                svcVar.V0();
                return;
            case 13:
                final svc svcVar2 = (svc) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                d76 I = d76.I(svcVar2.c, svcVar2.K0, (View) view.getParent());
                I.b(2131232613, uo6.M0(2131745157, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        TLRPC.User user2 = user;
                        svc svcVar3 = svcVar2;
                        switch (b) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = svcVar3.q1;
                                    if (eVar2 == null) {
                                        e T = LaunchActivity.T();
                                        ?? obj2 = new Object();
                                        obj2.a = true;
                                        if (T != 0) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("user_id", user2.id);
                                            T.showAsSheet(new wx1(bundle), obj2);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("user_id", user2.id);
                                    eVar2.presentFragment(new wx1(bundle2));
                                    return;
                                }
                                return;
                            default:
                                if (user2 != null) {
                                    e eVar3 = svcVar3.q1;
                                    if (eVar3 == null) {
                                        e T2 = LaunchActivity.T();
                                        if (T2 != 0) {
                                            ?? obj3 = new Object();
                                            obj3.a = true;
                                            Bundle bundle3 = new Bundle();
                                            bundle3.putLong("user_id", user2.id);
                                            T2.showAsSheet(new ProfileActivity(bundle3, null), obj3);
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
                I.b(2131232281, uo6.M0(2131747351, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        TLRPC.User user2 = user;
                        svc svcVar3 = svcVar2;
                        switch (b) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = svcVar3.q1;
                                    if (eVar2 == null) {
                                        e T = LaunchActivity.T();
                                        ?? obj2 = new Object();
                                        obj2.a = true;
                                        if (T != 0) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("user_id", user2.id);
                                            T.showAsSheet(new wx1(bundle), obj2);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("user_id", user2.id);
                                    eVar2.presentFragment(new wx1(bundle2));
                                    return;
                                }
                                return;
                            default:
                                if (user2 != null) {
                                    e eVar3 = svcVar3.q1;
                                    if (eVar3 == null) {
                                        e T2 = LaunchActivity.T();
                                        if (T2 != 0) {
                                            ?? obj3 = new Object();
                                            obj3.a = true;
                                            Bundle bundle3 = new Bundle();
                                            bundle3.putLong("user_id", user2.id);
                                            T2.showAsSheet(new ProfileActivity(bundle3, null), obj3);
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
                h6d h6dVar = (h6d) this.b;
                Activity activity = (Activity) this.c;
                svc svcVar3 = h6dVar.Q;
                if (svcVar3 != null) {
                    svcVar3.dismiss();
                    h6dVar.Q = null;
                }
                svc svcVar4 = new svc(activity, h6dVar.a, new za3());
                TLRPC.User user2 = h6dVar.c;
                if (user2 != null) {
                    j = user2.id;
                } else {
                    j = 0;
                }
                TLRPC.User user3 = h6dVar.d;
                if (user3 != null) {
                    j2 = user3.id;
                }
                long[] jArr = {j, j2};
                for (int i3 = 0; i3 < 2; i3++) {
                    svcVar4.r2.add(Long.valueOf(jArr[i3]));
                }
                svcVar4.b1(false, true);
                svcVar4.s2 = new ns0((byte) 4);
                h6dVar.Q = svcVar4;
                svcVar4.show();
                return;
            case 17:
                boolean[] zArr2 = (boolean[]) this.b;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                ((hl2) this.c).c(z, true);
                return;
            case 18:
                z6d z6dVar = (z6d) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (!a.x) {
                        h6d.n((Activity) context2, z6dVar.Q);
                        return;
                    }
                    Intent intent = new Intent(context2, LaunchActivity.class);
                    intent.setAction("voip");
                    context2.startActivity(intent);
                    return;
                }
                return;
            case 19:
                vbd vbdVar = (vbd) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e T = LaunchActivity.T();
                if (T != null) {
                    vbdVar.dismiss();
                    tgd tgdVar = new tgd();
                    tgdVar.v0(nftitem);
                    T.presentFragment(tgdVar);
                    return;
                }
                return;
            case 20:
                ((pk2) this.b).run();
                ((az7[]) this.c)[0].dismiss();
                return;
            case 21:
                hl2 hl2Var = (hl2) this.b;
                TextView textView2 = (TextView) this.c;
                hl2Var.c(!hl2Var.b(), true);
                if (!hl2Var.b()) {
                    i = 8;
                }
                textView2.setVisibility(i);
                return;
            case 22:
                ((ahd) this.b).q0((Context) this.c);
                return;
            case 23:
                ((h01) this.b).dismiss();
                ((gbd) this.c).run();
                return;
            case 24:
                ((h01) this.b).dismiss();
                ((gbd) this.c).run();
                return;
            default:
                d81 d81Var2 = (d81) this.b;
                int[] iArr = (int[]) this.c;
                if (!d81Var2.U && (pq2Var = cjd.d) != null) {
                    d81Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] h = pq2Var.h();
                        itd itdVar = new fj4(applicationContext, xb5.c).i;
                        xre xreVar = new xre(itdVar, (String) pq2Var.e, "/tg-wear-auth/answer", h);
                        itdVar.b.d(0, xreVar);
                        q3e.a(xreVar, jxe.e).addOnSuccessListener(new jk8(pq2Var, d81Var2, iArr, (byte) 25)).addOnFailureListener(new ajd(d81Var2, (byte) 0));
                        return;
                    } catch (Exception e) {
                        rk4.g(e, true);
                        d81Var2.setLoading(false);
                        return;
                    }
                }
                return;
        }
    }
}
