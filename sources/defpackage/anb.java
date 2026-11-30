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
public final class anb implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public anb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onClick(View view) {
        long j;
        km2 km2Var;
        long j2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                hl.g((CharSequence) this.b);
                ((u0b) this.c).run();
                return;
            case 1:
                boolean[] zArr = (boolean[]) this.c;
                ((nx0) this.b).dismiss();
                if (!zArr[0]) {
                    ef7.e1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    return;
                }
                return;
            case 2:
                vub vubVar = (vub) this.b;
                Context context = (Context) this.c;
                if (vubVar.getParentActivity() != null) {
                    pdd pddVar = new pdd(vubVar.getParentActivity(), (trb) null);
                    ((nx0) pddVar.b).w0 = false;
                    LinearLayout i2 = jl9.i(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(xd6.M0(2131752069, null));
                    se4.x(textView, xrb.j5, null, 1, 20.0f);
                    i2.addView(textView, rwe.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new tub((byte) 0));
                    ((nx0) pddVar.b).O = i2;
                    ArrayList arrayList = new ArrayList();
                    int size = xrb.F.size();
                    while (i < size) {
                        wrb wrbVar = (wrb) xrb.F.get(i);
                        TLRPC.TL_theme tL_theme = wrbVar.G;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(wrbVar);
                        }
                        i++;
                    }
                    msb msbVar = new msb(context, vubVar, arrayList, new ArrayList(), pddVar);
                    i2.addView(msbVar, rwe.k(0.0f, 7.0f, 0.0f, 1.0f, -1, 148));
                    msbVar.D1(vubVar.fragmentView.getMeasuredWidth());
                    vubVar.showDialog((nx0) pddVar.b);
                    return;
                }
                return;
            case 3:
                ((l4c) this.b).d();
                cv1 cv1Var = ((es1) this.c).a;
                u1c e0 = u1c.e0(-cv1Var.l6, 0L);
                e0.E = cv1Var;
                cv1Var.presentFragment(e0);
                return;
            case 4:
                z7c z7cVar = (z7c) this.b;
                z7cVar.f2 = false;
                z7cVar.T0();
                ((jdc) this.c).O(true);
                z7cVar.E0();
                return;
            case 5:
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = ((u7c) this.b).s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(v43.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 6:
                cs1 cs1Var = (cs1) this.b;
                ((m8) this.c).d(true);
                d8c.a(cs1Var.getContext(), cs1Var.d);
                return;
            case 7:
                d51 d51Var = (d51) this.b;
                nx0 nx0Var = (nx0) this.c;
                if (d51Var.J > 0) {
                    hl.B3(3.0f, d51Var, null);
                    yw0.APP_ERROR.a();
                    return;
                }
                nx0Var.dismiss();
                return;
            case 8:
                UndoView undoView = (UndoView) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                int i3 = UndoView.j0;
                undoView.d(1, true);
                TLRPC.TL_payments_getPaymentReceipt tL_payments_getPaymentReceipt = new TLRPC.TL_payments_getPaymentReceipt();
                tL_payments_getPaymentReceipt.msg_id = message.id;
                e eVar = undoView.s;
                tL_payments_getPaymentReceipt.peer = eVar.getMessagesController().m1(message.peer_id);
                eVar.getConnectionsManager().sendRequest(tL_payments_getPaymentReceipt, new pt9(undoView, (byte) 19), 2);
                return;
            case 9:
                hec hecVar = (hec) this.b;
                File file = (File) this.c;
                Activity X = hl.X(hecVar.getContext());
                if (X != null) {
                    hl.t2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    hecVar.dismiss();
                    return;
                }
                return;
            case 10:
                qfc qfcVar = (qfc) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = qfcVar.b2;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    qfcVar.h2.remove(l);
                }
                qfcVar.Z0();
                qfcVar.U1.b(true, hashSet, new kfc(qfcVar, (byte) 5), null);
                qfcVar.h1(true, true);
                qfcVar.a1();
                return;
            case 11:
                final qfc qfcVar2 = (qfc) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                jw5 I = jw5.I(qfcVar2.c, qfcVar2.J0, (View) view.getParent());
                I.b(2131232601, xd6.M0(2131745321, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        TLRPC.User user2 = user;
                        qfc qfcVar3 = qfcVar2;
                        switch (b) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = qfcVar3.r1;
                                    if (eVar2 == null) {
                                        e S = LaunchActivity.S();
                                        ?? obj2 = new Object();
                                        obj2.a = true;
                                        if (S != 0) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("user_id", user2.id);
                                            S.showAsSheet(new cv1(bundle), obj2);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("user_id", user2.id);
                                    eVar2.presentFragment(new cv1(bundle2));
                                    return;
                                }
                                return;
                            default:
                                if (user2 != null) {
                                    e eVar3 = qfcVar3.r1;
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
                I.b(2131232274, xd6.M0(2131747505, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        TLRPC.User user2 = user;
                        qfc qfcVar3 = qfcVar2;
                        switch (b) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = qfcVar3.r1;
                                    if (eVar2 == null) {
                                        e S = LaunchActivity.S();
                                        ?? obj2 = new Object();
                                        obj2.a = true;
                                        if (S != 0) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("user_id", user2.id);
                                            S.showAsSheet(new cv1(bundle), obj2);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("user_id", user2.id);
                                    eVar2.presentFragment(new cv1(bundle2));
                                    return;
                                }
                                return;
                            default:
                                if (user2 != null) {
                                    e eVar3 = qfcVar3.r1;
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
            case 12:
                ((VideoAds) this.b).lambda$show$2((VideoAds.CloseDrawable) this.c, view);
                return;
            case 13:
                ((VideoAds) this.b).lambda$show$18((TLRPC.TL_sponsoredMessage) this.c, view);
                return;
            case 14:
                noc nocVar = (noc) this.b;
                Activity activity = (Activity) this.c;
                qfc qfcVar3 = nocVar.N;
                if (qfcVar3 != null) {
                    qfcVar3.dismiss();
                    nocVar.N = null;
                }
                qfc qfcVar4 = new qfc(activity, nocVar.a, new i63());
                TLRPC.User user2 = nocVar.c;
                if (user2 != null) {
                    j = user2.id;
                } else {
                    j = 0;
                }
                TLRPC.User user3 = nocVar.d;
                if (user3 != null) {
                    j2 = user3.id;
                }
                long[] jArr = {j, j2};
                for (int i4 = 0; i4 < 2; i4++) {
                    qfcVar4.s2.add(Long.valueOf(jArr[i4]));
                }
                qfcVar4.g1(false, true);
                qfcVar4.t2 = new pp0((byte) 4);
                nocVar.N = qfcVar4;
                qfcVar4.show();
                return;
            case 15:
                boolean[] zArr2 = (boolean[]) this.b;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                ((ch2) this.c).c(z, true);
                return;
            case 16:
                fpc fpcVar = (fpc) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (!a.x) {
                        noc.n((Activity) context2, fpcVar.N);
                        return;
                    }
                    Intent intent = new Intent(context2, LaunchActivity.class);
                    intent.setAction("voip");
                    context2.startActivity(intent);
                    return;
                }
                return;
            case 17:
                xtc xtcVar = (xtc) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e S = LaunchActivity.S();
                if (S != null) {
                    xtcVar.dismiss();
                    syc sycVar = new syc();
                    sycVar.m0(nftitem);
                    S.presentFragment(sycVar);
                    return;
                }
                return;
            case 18:
                ((yk1) this.b).run();
                ((wn7[]) this.c)[0].dismiss();
                return;
            case 19:
                ch2 ch2Var = (ch2) this.b;
                TextView textView2 = (TextView) this.c;
                ch2Var.c(!ch2Var.b(), true);
                if (!ch2Var.b()) {
                    i = 8;
                }
                textView2.setVisibility(i);
                return;
            case 20:
                ((azc) this.b).h0((Context) this.c);
                return;
            case 21:
                ((nx0) this.b).dismiss();
                ((gtc) this.c).run();
                return;
            case 22:
                ((nx0) this.b).dismiss();
                ((gtc) this.c).run();
                return;
            case 23:
                gtc gtcVar = (gtc) this.c;
                ((nx0) this.b).dismiss();
                if (gtcVar != null) {
                    gtcVar.run();
                    return;
                }
                return;
            default:
                d51 d51Var2 = (d51) this.b;
                int[] iArr = (int[]) this.c;
                if (!d51Var2.R && (km2Var = y0d.d) != null) {
                    d51Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] e = km2Var.e();
                        dbd dbdVar = new sb4(applicationContext, x15.c).i;
                        x9e x9eVar = new x9e(dbdVar, (String) km2Var.e, "/tg-wear-auth/answer", e);
                        dbdVar.b.d(0, x9eVar);
                        ild.a(x9eVar, sh5.f).addOnSuccessListener(new u78(km2Var, d51Var2, iArr, (byte) 25)).addOnFailureListener(new w0d(d51Var2, (byte) 0));
                        return;
                    } catch (Exception e2) {
                        ed4.g(e2, true);
                        d51Var2.setLoading(false);
                        return;
                    }
                }
                return;
        }
    }
}
