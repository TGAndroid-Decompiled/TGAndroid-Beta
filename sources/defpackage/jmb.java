package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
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
public final class jmb implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public jmb(byte b, KeyEvent.Callback callback, Object obj) {
        this.a = b;
        this.c = obj;
        this.b = callback;
    }

    @Override
    public final void onClick(View view) {
        long j;
        hn2 hn2Var;
        long j2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                boolean[] zArr = (boolean[]) this.c;
                ((my0) this.b).dismiss();
                if (!zArr[0]) {
                    ye7.f1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    return;
                }
                return;
            case 1:
                aub aubVar = (aub) this.b;
                Context context = (Context) this.c;
                if (aubVar.getParentActivity() != null) {
                    jcd jcdVar = new jcd(aubVar.getParentActivity(), (wqb) null);
                    ((my0) jcdVar.b).w0 = false;
                    LinearLayout j3 = mk9.j(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(nd6.M0(2131752045, null));
                    te4.w(textView, brb.j5, null, 1, 20.0f);
                    j3.addView(textView, dve.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new ytb((byte) 0));
                    ((my0) jcdVar.b).O = j3;
                    ArrayList arrayList = new ArrayList();
                    int size = brb.F.size();
                    while (i < size) {
                        arb arbVar = (arb) brb.F.get(i);
                        TLRPC.TL_theme tL_theme = arbVar.G;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(arbVar);
                        }
                        i++;
                    }
                    rrb rrbVar = new rrb(context, aubVar, arrayList, new ArrayList(), jcdVar);
                    j3.addView(rrbVar, dve.k(0.0f, 7.0f, 0.0f, 1.0f, -1, 148));
                    rrbVar.C1(aubVar.fragmentView.getMeasuredWidth());
                    aubVar.showDialog((my0) jcdVar.b);
                    return;
                }
                return;
            case 2:
                ((o3c) this.b).d();
                zv1 zv1Var = ((ct1) this.c).a;
                y0c f0 = y0c.f0(-zv1Var.l6, 0L);
                f0.E = zv1Var;
                zv1Var.presentFragment(f0);
                return;
            case 3:
                c7c c7cVar = (c7c) this.b;
                c7cVar.f2 = false;
                c7cVar.T0();
                ((ncc) this.c).O(true);
                c7cVar.E0();
                return;
            case 4:
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = ((x6c) this.b).s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(r53.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 5:
                at1 at1Var = (at1) this.b;
                ((m8) this.c).d(true);
                g7c.a(at1Var.getContext(), at1Var.d);
                return;
            case 6:
                c61 c61Var = (c61) this.c;
                my0 my0Var = (my0) this.b;
                if (c61Var.J > 0) {
                    hm.A3(3.0f, c61Var, null);
                    xx0.APP_ERROR.a();
                    return;
                }
                my0Var.dismiss();
                return;
            case 7:
                UndoView undoView = (UndoView) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                int i2 = UndoView.j0;
                undoView.d(1, true);
                TLRPC.TL_payments_getPaymentReceipt tL_payments_getPaymentReceipt = new TLRPC.TL_payments_getPaymentReceipt();
                tL_payments_getPaymentReceipt.msg_id = message.id;
                e eVar = undoView.s;
                tL_payments_getPaymentReceipt.peer = eVar.getMessagesController().n1(message.peer_id);
                eVar.getConnectionsManager().sendRequest(tL_payments_getPaymentReceipt, new qs9(undoView, (byte) 19), 2);
                return;
            case 8:
                ldc ldcVar = (ldc) this.b;
                File file = (File) this.c;
                Activity W = hm.W(ldcVar.getContext());
                if (W != null) {
                    hm.s2(file, "Telegram.apk", "application/vnd.android.package-archive", W, null, false);
                    ldcVar.dismiss();
                    return;
                }
                return;
            case 9:
                uec uecVar = (uec) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = uecVar.b2;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    uecVar.h2.remove(l);
                }
                uecVar.Z0();
                uecVar.U1.b(true, hashSet, new oec(uecVar, (byte) 5), null);
                uecVar.h1(true, true);
                uecVar.a1();
                return;
            case 10:
                final uec uecVar2 = (uec) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                bw5 G = bw5.G(uecVar2.c, uecVar2.J0, (View) view.getParent());
                G.b(2131232599, nd6.M0(2131745297, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        TLRPC.User user2 = user;
                        uec uecVar3 = uecVar2;
                        switch (b) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = uecVar3.r1;
                                    if (eVar2 == null) {
                                        e S = LaunchActivity.S();
                                        ?? obj2 = new Object();
                                        obj2.a = true;
                                        if (S != 0) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("user_id", user2.id);
                                            S.showAsSheet(new zv1(bundle), obj2);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("user_id", user2.id);
                                    eVar2.presentFragment(new zv1(bundle2));
                                    return;
                                }
                                return;
                            default:
                                if (user2 != null) {
                                    e eVar3 = uecVar3.r1;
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
                G.b(2131232272, nd6.M0(2131747481, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        TLRPC.User user2 = user;
                        uec uecVar3 = uecVar2;
                        switch (b) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = uecVar3.r1;
                                    if (eVar2 == null) {
                                        e S = LaunchActivity.S();
                                        ?? obj2 = new Object();
                                        obj2.a = true;
                                        if (S != 0) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("user_id", user2.id);
                                            S.showAsSheet(new zv1(bundle), obj2);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("user_id", user2.id);
                                    eVar2.presentFragment(new zv1(bundle2));
                                    return;
                                }
                                return;
                            default:
                                if (user2 != null) {
                                    e eVar3 = uecVar3.r1;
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
                G.a0();
                return;
            case 11:
                ((VideoAds) this.b).lambda$show$2((VideoAds.CloseDrawable) this.c, view);
                return;
            case 12:
                ((VideoAds) this.b).lambda$show$18((TLRPC.TL_sponsoredMessage) this.c, view);
                return;
            case 13:
                pnc pncVar = (pnc) this.b;
                Activity activity = (Activity) this.c;
                uec uecVar3 = pncVar.N;
                if (uecVar3 != null) {
                    uecVar3.dismiss();
                    pncVar.N = null;
                }
                uec uecVar4 = new uec(activity, pncVar.a, new e73());
                TLRPC.User user2 = pncVar.c;
                if (user2 != null) {
                    j = user2.id;
                } else {
                    j = 0;
                }
                TLRPC.User user3 = pncVar.d;
                if (user3 != null) {
                    j2 = user3.id;
                }
                long[] jArr = {j, j2};
                for (int i3 = 0; i3 < 2; i3++) {
                    uecVar4.s2.add(Long.valueOf(jArr[i3]));
                }
                uecVar4.g1(false, true);
                uecVar4.t2 = new pq0((byte) 4);
                pncVar.N = uecVar4;
                uecVar4.show();
                return;
            case 14:
                boolean[] zArr2 = (boolean[]) this.c;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                ((ai2) this.b).c(z, true);
                return;
            case 15:
                hoc hocVar = (hoc) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (!a.x) {
                        pnc.n((Activity) context2, hocVar.N);
                        return;
                    }
                    Intent intent = new Intent(context2, LaunchActivity.class);
                    intent.setAction("voip");
                    context2.startActivity(intent);
                    return;
                }
                return;
            case 16:
                xsc xscVar = (xsc) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e S = LaunchActivity.S();
                if (S != null) {
                    xscVar.dismiss();
                    rxc rxcVar = new rxc();
                    rxcVar.n0(nftitem);
                    S.presentFragment(rxcVar);
                    return;
                }
                return;
            case 17:
                ((wl1) this.b).run();
                ((pn7[]) this.c)[0].dismiss();
                return;
            case 18:
                ai2 ai2Var = (ai2) this.b;
                TextView textView2 = (TextView) this.c;
                ai2Var.c(!ai2Var.b(), true);
                if (!ai2Var.b()) {
                    i = 8;
                }
                textView2.setVisibility(i);
                return;
            default:
                c61 c61Var2 = (c61) this.b;
                int[] iArr = (int[]) this.c;
                if (!c61Var2.R && (hn2Var = szc.d) != null) {
                    c61Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] h = hn2Var.h();
                        x9d x9dVar = new tb4(applicationContext, y15.c).i;
                        r8e r8eVar = new r8e(x9dVar, (String) hn2Var.e, "/tg-wear-auth/answer", h);
                        x9dVar.b.d(0, r8eVar);
                        zjd.a(r8eVar, jh5.f).addOnSuccessListener(new w68(hn2Var, c61Var2, iArr, (byte) 25)).addOnFailureListener(new qzc(c61Var2, (byte) 0));
                        return;
                    } catch (Exception e) {
                        fd4.g(e, true);
                        c61Var2.setLoading(false);
                        return;
                    }
                }
                return;
        }
    }

    public jmb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
