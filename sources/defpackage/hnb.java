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
public final class hnb implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public hnb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onClick(View view) {
        long j;
        dn2 dn2Var;
        long j2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((dl3) this.b).a((TLRPC.Chat) this.c);
                return;
            case 1:
                gl.g((CharSequence) this.b);
                ((w1b) this.c).run();
                return;
            case 2:
                boolean[] zArr = (boolean[]) this.c;
                ((yx0) this.b).dismiss();
                if (!zArr[0]) {
                    fg7.e1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    return;
                }
                return;
            case 3:
                cwb cwbVar = (cwb) this.b;
                Context context = (Context) this.c;
                if (cwbVar.getParentActivity() != null) {
                    sed sedVar = new sed(cwbVar.getParentActivity(), null);
                    ((yx0) sedVar.a).u0 = false;
                    LinearLayout i2 = nm9.i(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(ue6.M0(2131752069, null));
                    nf4.x(textView, etb.j5, null, 1, 20.0f);
                    i2.addView(textView, vxe.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new awb((byte) 0));
                    ((yx0) sedVar.a).N = i2;
                    ArrayList arrayList = new ArrayList();
                    int size = etb.F.size();
                    while (i < size) {
                        dtb dtbVar = (dtb) etb.F.get(i);
                        TLRPC.TL_theme tL_theme = dtbVar.G;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(dtbVar);
                        }
                        i++;
                    }
                    ttb ttbVar = new ttb(context, cwbVar, arrayList, new ArrayList(), sedVar);
                    i2.addView(ttbVar, vxe.k(0.0f, 7.0f, 0.0f, 1.0f, -1, 148));
                    ttbVar.G1(cwbVar.fragmentView.getMeasuredWidth());
                    cwbVar.showDialog((yx0) sedVar.a);
                    return;
                }
                return;
            case 4:
                ((s5c) this.b).d();
                ov1 ov1Var = ((ps1) this.c).a;
                d3c f0 = d3c.f0(-ov1Var.l6, 0L);
                f0.E = ov1Var;
                ov1Var.presentFragment(f0);
                return;
            case 5:
                g9c g9cVar = (g9c) this.b;
                g9cVar.b2 = false;
                g9cVar.N0();
                ((qec) this.c).O(true);
                g9cVar.y0();
                return;
            case 6:
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = ((b9c) this.b).s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(q53.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 7:
                ns1 ns1Var = (ns1) this.b;
                ((m8) this.c).d(true);
                l9c.a(ns1Var.getContext(), ns1Var.d);
                return;
            case 8:
                o51 o51Var = (o51) this.b;
                yx0 yx0Var = (yx0) this.c;
                if (o51Var.J > 0) {
                    gl.B3(3.0f, o51Var, null);
                    jx0.APP_ERROR.a();
                    return;
                }
                yx0Var.dismiss();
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
                eVar.getConnectionsManager().sendRequest(tL_payments_getPaymentReceipt, new su9(undoView, (byte) 19), 2);
                return;
            case 10:
                ofc ofcVar = (ofc) this.b;
                File file = (File) this.c;
                Activity X = gl.X(ofcVar.getContext());
                if (X != null) {
                    gl.t2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    ofcVar.dismiss();
                    return;
                }
                return;
            case 11:
                ygc ygcVar = (ygc) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = ygcVar.X1;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    ygcVar.d2.remove(l);
                }
                ygcVar.T0();
                ygcVar.Q1.b(true, hashSet, new sgc(ygcVar, (byte) 5), null);
                ygcVar.b1(true, true);
                ygcVar.U0();
                return;
            case 12:
                final ygc ygcVar2 = (ygc) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                hx5 I = hx5.I(ygcVar2.c, ygcVar2.H0, (View) view.getParent());
                I.b(2131232602, ue6.M0(2131745319, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        TLRPC.User user2 = user;
                        ygc ygcVar3 = ygcVar2;
                        switch (b) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = ygcVar3.n1;
                                    if (eVar2 == null) {
                                        e S = LaunchActivity.S();
                                        ?? obj2 = new Object();
                                        obj2.a = true;
                                        if (S != 0) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("user_id", user2.id);
                                            S.showAsSheet(new ov1(bundle), obj2);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("user_id", user2.id);
                                    eVar2.presentFragment(new ov1(bundle2));
                                    return;
                                }
                                return;
                            default:
                                if (user2 != null) {
                                    e eVar3 = ygcVar3.n1;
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
                I.b(2131232274, ue6.M0(2131747503, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        TLRPC.User user2 = user;
                        ygc ygcVar3 = ygcVar2;
                        switch (b) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = ygcVar3.n1;
                                    if (eVar2 == null) {
                                        e S = LaunchActivity.S();
                                        ?? obj2 = new Object();
                                        obj2.a = true;
                                        if (S != 0) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("user_id", user2.id);
                                            S.showAsSheet(new ov1(bundle), obj2);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("user_id", user2.id);
                                    eVar2.presentFragment(new ov1(bundle2));
                                    return;
                                }
                                return;
                            default:
                                if (user2 != null) {
                                    e eVar3 = ygcVar3.n1;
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
                vpc vpcVar = (vpc) this.b;
                Activity activity = (Activity) this.c;
                ygc ygcVar3 = vpcVar.N;
                if (ygcVar3 != null) {
                    ygcVar3.dismiss();
                    vpcVar.N = null;
                }
                ygc ygcVar4 = new ygc(activity, vpcVar.a, new c73());
                TLRPC.User user2 = vpcVar.c;
                if (user2 != null) {
                    j = user2.id;
                } else {
                    j = 0;
                }
                TLRPC.User user3 = vpcVar.d;
                if (user3 != null) {
                    j2 = user3.id;
                }
                long[] jArr = {j, j2};
                for (int i4 = 0; i4 < 2; i4++) {
                    ygcVar4.o2.add(Long.valueOf(jArr[i4]));
                }
                ygcVar4.a1(false, true);
                ygcVar4.p2 = new aq0((byte) 4);
                vpcVar.N = ygcVar4;
                ygcVar4.show();
                return;
            case 16:
                boolean[] zArr2 = (boolean[]) this.b;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                ((vh2) this.c).c(z, true);
                return;
            case 17:
                mqc mqcVar = (mqc) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (!a.x) {
                        vpc.n((Activity) context2, mqcVar.N);
                        return;
                    }
                    Intent intent = new Intent(context2, LaunchActivity.class);
                    intent.setAction("voip");
                    context2.startActivity(intent);
                    return;
                }
                return;
            case 18:
                bvc bvcVar = (bvc) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e S = LaunchActivity.S();
                if (S != null) {
                    bvcVar.dismiss();
                    xzc xzcVar = new xzc();
                    xzcVar.n0(nftitem);
                    S.presentFragment(xzcVar);
                    return;
                }
                return;
            case 19:
                ((kl1) this.b).run();
                ((wo7[]) this.c)[0].dismiss();
                return;
            case 20:
                vh2 vh2Var = (vh2) this.b;
                TextView textView2 = (TextView) this.c;
                vh2Var.c(!vh2Var.b(), true);
                if (!vh2Var.b()) {
                    i = 8;
                }
                textView2.setVisibility(i);
                return;
            case 21:
                ((e0d) this.b).i0((Context) this.c);
                return;
            case 22:
                ((yx0) this.b).dismiss();
                ((luc) this.c).run();
                return;
            case 23:
                ((yx0) this.b).dismiss();
                ((luc) this.c).run();
                return;
            case 24:
                luc lucVar = (luc) this.c;
                ((yx0) this.b).dismiss();
                if (lucVar != null) {
                    lucVar.run();
                    return;
                }
                return;
            default:
                o51 o51Var2 = (o51) this.b;
                int[] iArr = (int[]) this.c;
                if (!o51Var2.R && (dn2Var = c2d.d) != null) {
                    o51Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] g = dn2Var.g();
                        hcd hcdVar = new nc4(applicationContext, v25.c).i;
                        abe abeVar = new abe(hcdVar, (String) dn2Var.e, "/tg-wear-auth/answer", g);
                        hcdVar.b.d(0, abeVar);
                        mmd.a(abeVar, pi5.f).addOnSuccessListener(new y88(dn2Var, o51Var2, iArr, (byte) 25)).addOnFailureListener(new a2d(o51Var2, (byte) 0));
                        return;
                    } catch (Exception e) {
                        zd4.g(e, true);
                        o51Var2.setLoading(false);
                        return;
                    }
                }
                return;
        }
    }
}
