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
public final class slb implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public slb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onClick(View view) {
        long j;
        jm2 jm2Var;
        long j2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                gl.g((CharSequence) this.b);
                ((h0b) this.c).run();
                return;
            case 1:
                boolean[] zArr = (boolean[]) this.c;
                ((nx0) this.b).dismiss();
                if (!zArr[0]) {
                    ce7.e1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    return;
                }
                return;
            case 2:
                ntb ntbVar = (ntb) this.b;
                Context context = (Context) this.c;
                if (ntbVar.getParentActivity() != null) {
                    wbd wbdVar = new wbd(ntbVar.getParentActivity(), (kqb) null);
                    ((nx0) wbdVar.b).w0 = false;
                    LinearLayout j3 = ck9.j(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(sc6.M0(2131752069, null));
                    me4.w(textView, pqb.j5, null, 1, 20.0f);
                    j3.addView(textView, que.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new ltb((byte) 0));
                    ((nx0) wbdVar.b).O = j3;
                    ArrayList arrayList = new ArrayList();
                    int size = pqb.F.size();
                    while (i < size) {
                        oqb oqbVar = (oqb) pqb.F.get(i);
                        TLRPC.TL_theme tL_theme = oqbVar.G;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(oqbVar);
                        }
                        i++;
                    }
                    erb erbVar = new erb(context, ntbVar, arrayList, new ArrayList(), wbdVar);
                    j3.addView(erbVar, que.k(0.0f, 7.0f, 0.0f, 1.0f, -1, 148));
                    erbVar.D1(ntbVar.fragmentView.getMeasuredWidth());
                    ntbVar.showDialog((nx0) wbdVar.b);
                    return;
                }
                return;
            case 3:
                ((e3c) this.b).d();
                cv1 cv1Var = ((es1) this.c).a;
                n0c d0 = n0c.d0(-cv1Var.l6, 0L);
                d0.E = cv1Var;
                cv1Var.presentFragment(d0);
                return;
            case 4:
                s6c s6cVar = (s6c) this.b;
                s6cVar.f2 = false;
                s6cVar.T0();
                ((ccc) this.c).O(true);
                s6cVar.E0();
                return;
            case 5:
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = ((n6c) this.b).s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(t43.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 6:
                cs1 cs1Var = (cs1) this.b;
                ((m8) this.c).d(true);
                w6c.a(cs1Var.getContext(), cs1Var.d);
                return;
            case 7:
                d51 d51Var = (d51) this.b;
                nx0 nx0Var = (nx0) this.c;
                if (d51Var.J > 0) {
                    gl.B3(3.0f, d51Var, null);
                    yw0.APP_ERROR.a();
                    return;
                }
                nx0Var.dismiss();
                return;
            case 8:
                UndoView undoView = (UndoView) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                int i2 = UndoView.j0;
                undoView.d(1, true);
                TLRPC.TL_payments_getPaymentReceipt tL_payments_getPaymentReceipt = new TLRPC.TL_payments_getPaymentReceipt();
                tL_payments_getPaymentReceipt.msg_id = message.id;
                e eVar = undoView.s;
                tL_payments_getPaymentReceipt.peer = eVar.getMessagesController().m1(message.peer_id);
                eVar.getConnectionsManager().sendRequest(tL_payments_getPaymentReceipt, new is9(undoView, (byte) 19), 2);
                return;
            case 9:
                adc adcVar = (adc) this.b;
                File file = (File) this.c;
                Activity X = gl.X(adcVar.getContext());
                if (X != null) {
                    gl.t2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    adcVar.dismiss();
                    return;
                }
                return;
            case 10:
                jec jecVar = (jec) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = jecVar.b2;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    jecVar.h2.remove(l);
                }
                jecVar.Z0();
                jecVar.U1.b(true, hashSet, new dec(jecVar, (byte) 5), null);
                jecVar.h1(true, true);
                jecVar.a1();
                return;
            case 11:
                final jec jecVar2 = (jec) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                gv5 I = gv5.I(jecVar2.c, jecVar2.J0, (View) view.getParent());
                I.b(2131232601, sc6.M0(2131745321, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        TLRPC.User user2 = user;
                        jec jecVar3 = jecVar2;
                        switch (b) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = jecVar3.r1;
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
                                    e eVar3 = jecVar3.r1;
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
                I.b(2131232274, sc6.M0(2131747505, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        TLRPC.User user2 = user;
                        jec jecVar3 = jecVar2;
                        switch (b) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = jecVar3.r1;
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
                                    e eVar3 = jecVar3.r1;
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
                enc encVar = (enc) this.b;
                Activity activity = (Activity) this.c;
                jec jecVar3 = encVar.N;
                if (jecVar3 != null) {
                    jecVar3.dismiss();
                    encVar.N = null;
                }
                jec jecVar4 = new jec(activity, encVar.a, new f63());
                TLRPC.User user2 = encVar.c;
                if (user2 != null) {
                    j = user2.id;
                } else {
                    j = 0;
                }
                TLRPC.User user3 = encVar.d;
                if (user3 != null) {
                    j2 = user3.id;
                }
                long[] jArr = {j, j2};
                for (int i3 = 0; i3 < 2; i3++) {
                    jecVar4.s2.add(Long.valueOf(jArr[i3]));
                }
                jecVar4.g1(false, true);
                jecVar4.t2 = new pp0((byte) 4);
                encVar.N = jecVar4;
                jecVar4.show();
                return;
            case 15:
                boolean[] zArr2 = (boolean[]) this.b;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                ((bh2) this.c).c(z, true);
                return;
            case 16:
                wnc wncVar = (wnc) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (!a.x) {
                        enc.n((Activity) context2, wncVar.N);
                        return;
                    }
                    Intent intent = new Intent(context2, LaunchActivity.class);
                    intent.setAction("voip");
                    context2.startActivity(intent);
                    return;
                }
                return;
            case 17:
                nsc nscVar = (nsc) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e S = LaunchActivity.S();
                if (S != null) {
                    nscVar.dismiss();
                    hxc hxcVar = new hxc();
                    hxcVar.l0(nftitem);
                    S.presentFragment(hxcVar);
                    return;
                }
                return;
            case 18:
                ((yk1) this.b).run();
                ((um7[]) this.c)[0].dismiss();
                return;
            case 19:
                bh2 bh2Var = (bh2) this.b;
                TextView textView2 = (TextView) this.c;
                bh2Var.c(!bh2Var.b(), true);
                if (!bh2Var.b()) {
                    i = 8;
                }
                textView2.setVisibility(i);
                return;
            default:
                d51 d51Var2 = (d51) this.b;
                int[] iArr = (int[]) this.c;
                if (!d51Var2.R && (jm2Var = izc.d) != null) {
                    d51Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] h = jm2Var.h();
                        l9d l9dVar = new mb4(applicationContext, d15.c).i;
                        d8e d8eVar = new d8e(l9dVar, (String) jm2Var.e, "/tg-wear-auth/answer", h);
                        l9dVar.b.d(0, d8eVar);
                        mjd.a(d8eVar, og5.f).addOnSuccessListener(new n68(jm2Var, d51Var2, iArr, (byte) 25)).addOnFailureListener(new gzc(d51Var2, (byte) 0));
                        return;
                    } catch (Exception e) {
                        yc4.g(e, true);
                        d51Var2.setLoading(false);
                        return;
                    }
                }
                return;
        }
    }
}
