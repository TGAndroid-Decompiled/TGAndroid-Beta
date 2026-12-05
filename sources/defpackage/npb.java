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
public final class npb implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public npb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onClick(View view) {
        long j;
        rn2 rn2Var;
        long j2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((wl3) this.b).a((TLRPC.TL_payments_checkedGiftCode) this.c);
                return;
            case 1:
                ((wl3) this.b).a((TLRPC.Chat) this.c);
                return;
            case 2:
                pl.g((CharSequence) this.b);
                ((pza) this.c).run();
                return;
            case 3:
                boolean[] zArr = (boolean[]) this.c;
                ((ly0) this.b).dismiss();
                if (!zArr[0]) {
                    kh7.e1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    return;
                }
                return;
            case 4:
                lyb lybVar = (lyb) this.b;
                Context context = (Context) this.c;
                if (lybVar.getParentActivity() != null) {
                    ghd ghdVar = new ghd(lybVar.getParentActivity(), null);
                    ((ly0) ghdVar.a).u0 = false;
                    LinearLayout i2 = io9.i(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(ag6.M0(2131752069, null));
                    tg4.x(textView, lvb.j5, null, 1, 20.0f);
                    i2.addView(textView, j0f.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new jyb((byte) 0));
                    ((ly0) ghdVar.a).N = i2;
                    ArrayList arrayList = new ArrayList();
                    int size = lvb.F.size();
                    while (i < size) {
                        kvb kvbVar = (kvb) lvb.F.get(i);
                        TLRPC.TL_theme tL_theme = kvbVar.G;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(kvbVar);
                        }
                        i++;
                    }
                    awb awbVar = new awb(context, lybVar, arrayList, new ArrayList(), ghdVar);
                    i2.addView(awbVar, j0f.k(0.0f, 7.0f, 0.0f, 1.0f, -1, 148));
                    awbVar.G1(lybVar.fragmentView.getMeasuredWidth());
                    lybVar.showDialog((ly0) ghdVar.a);
                    return;
                }
                return;
            case 5:
                ((z7c) this.b).d();
                bw1 bw1Var = ((ct1) this.c).a;
                k5c f0 = k5c.f0(-bw1Var.l6, 0L);
                f0.E = bw1Var;
                bw1Var.presentFragment(f0);
                return;
            case 6:
                nbc nbcVar = (nbc) this.b;
                nbcVar.b2 = false;
                nbcVar.N0();
                ((ahc) this.c).O(true);
                nbcVar.y0();
                return;
            case 7:
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = ((ibc) this.b).s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(j63.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 8:
                at1 at1Var = (at1) this.b;
                ((n8) this.c).d(true);
                rbc.a(at1Var.getContext(), at1Var.d);
                return;
            case 9:
                b61 b61Var = (b61) this.b;
                ly0 ly0Var = (ly0) this.c;
                if (b61Var.J > 0) {
                    pl.C3(3.0f, b61Var, null);
                    wx0.APP_ERROR.a();
                    return;
                }
                ly0Var.dismiss();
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
                eVar.getConnectionsManager().sendRequest(tL_payments_getPaymentReceipt, new lt9(undoView, (byte) 21), 2);
                return;
            case 11:
                yhc yhcVar = (yhc) this.b;
                File file = (File) this.c;
                Activity X = pl.X(yhcVar.getContext());
                if (X != null) {
                    pl.u2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    yhcVar.dismiss();
                    return;
                }
                return;
            case 12:
                ijc ijcVar = (ijc) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = ijcVar.X1;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    ijcVar.d2.remove(l);
                }
                ijcVar.T0();
                ijcVar.Q1.b(true, hashSet, new cjc(ijcVar, (byte) 5), null);
                ijcVar.b1(true, true);
                ijcVar.U0();
                return;
            case 13:
                final ijc ijcVar2 = (ijc) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                ny5 I = ny5.I(ijcVar2.c, ijcVar2.H0, (View) view.getParent());
                I.b(2131232606, ag6.M0(2131745273, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        TLRPC.User user2 = user;
                        ijc ijcVar3 = ijcVar2;
                        switch (b) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = ijcVar3.n1;
                                    if (eVar2 == null) {
                                        e S = LaunchActivity.S();
                                        ?? obj2 = new Object();
                                        obj2.a = true;
                                        if (S != 0) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("user_id", user2.id);
                                            S.showAsSheet(new bw1(bundle), obj2);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("user_id", user2.id);
                                    eVar2.presentFragment(new bw1(bundle2));
                                    return;
                                }
                                return;
                            default:
                                if (user2 != null) {
                                    e eVar3 = ijcVar3.n1;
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
                I.b(2131232274, ag6.M0(2131747460, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        TLRPC.User user2 = user;
                        ijc ijcVar3 = ijcVar2;
                        switch (b) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = ijcVar3.n1;
                                    if (eVar2 == null) {
                                        e S = LaunchActivity.S();
                                        ?? obj2 = new Object();
                                        obj2.a = true;
                                        if (S != 0) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("user_id", user2.id);
                                            S.showAsSheet(new bw1(bundle), obj2);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("user_id", user2.id);
                                    eVar2.presentFragment(new bw1(bundle2));
                                    return;
                                }
                                return;
                            default:
                                if (user2 != null) {
                                    e eVar3 = ijcVar3.n1;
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
                esc escVar = (esc) this.b;
                Activity activity = (Activity) this.c;
                ijc ijcVar3 = escVar.N;
                if (ijcVar3 != null) {
                    ijcVar3.dismiss();
                    escVar.N = null;
                }
                ijc ijcVar4 = new ijc(activity, escVar.a, new v73());
                TLRPC.User user2 = escVar.c;
                if (user2 != null) {
                    j = user2.id;
                } else {
                    j = 0;
                }
                TLRPC.User user3 = escVar.d;
                if (user3 != null) {
                    j2 = user3.id;
                }
                long[] jArr = {j, j2};
                for (int i4 = 0; i4 < 2; i4++) {
                    ijcVar4.o2.add(Long.valueOf(jArr[i4]));
                }
                ijcVar4.a1(false, true);
                ijcVar4.p2 = new nq0((byte) 4);
                escVar.N = ijcVar4;
                ijcVar4.show();
                return;
            case 17:
                boolean[] zArr2 = (boolean[]) this.b;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                ((ii2) this.c).c(z, true);
                return;
            case 18:
                vsc vscVar = (vsc) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (!a.x) {
                        esc.n((Activity) context2, vscVar.N);
                        return;
                    }
                    Intent intent = new Intent(context2, LaunchActivity.class);
                    intent.setAction("voip");
                    context2.startActivity(intent);
                    return;
                }
                return;
            case 19:
                nxc nxcVar = (nxc) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e S = LaunchActivity.S();
                if (S != null) {
                    nxcVar.dismiss();
                    f2d f2dVar = new f2d();
                    f2dVar.n0(nftitem);
                    S.presentFragment(f2dVar);
                    return;
                }
                return;
            case 20:
                ((xl1) this.b).run();
                ((xp7[]) this.c)[0].dismiss();
                return;
            case 21:
                ii2 ii2Var = (ii2) this.b;
                TextView textView2 = (TextView) this.c;
                ii2Var.c(!ii2Var.b(), true);
                if (!ii2Var.b()) {
                    i = 8;
                }
                textView2.setVisibility(i);
                return;
            case 22:
                ((n2d) this.b).i0((Context) this.c);
                return;
            case 23:
                ((ly0) this.b).dismiss();
                ((wwc) this.c).run();
                return;
            case 24:
                ((ly0) this.b).dismiss();
                ((wwc) this.c).run();
                return;
            case 25:
                wwc wwcVar = (wwc) this.c;
                ((ly0) this.b).dismiss();
                if (wwcVar != null) {
                    wwcVar.run();
                    return;
                }
                return;
            default:
                b61 b61Var2 = (b61) this.b;
                int[] iArr = (int[]) this.c;
                if (!b61Var2.R && (rn2Var = q4d.d) != null) {
                    b61Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] g = rn2Var.g();
                        ued uedVar = new sd4(applicationContext, z35.c).i;
                        ode odeVar = new ode(uedVar, (String) rn2Var.e, "/tg-wear-auth/answer", g);
                        uedVar.b.d(0, odeVar);
                        bpd.a(odeVar, tj5.f).addOnSuccessListener(new wa8(rn2Var, b61Var2, iArr, (byte) 25)).addOnFailureListener(new o4d(b61Var2, (byte) 0));
                        return;
                    } catch (Exception e) {
                        ef4.g(e, true);
                        b61Var2.setLoading(false);
                        return;
                    }
                }
                return;
        }
    }
}
