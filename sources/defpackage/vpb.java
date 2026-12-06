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
public final class vpb implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public vpb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onClick(View view) {
        long j;
        vn2 vn2Var;
        long j2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((cm3) this.b).a((TLRPC.TL_payments_checkedGiftCode) this.c);
                return;
            case 1:
                ((cm3) this.b).a((TLRPC.Chat) this.c);
                return;
            case 2:
                ul.g((CharSequence) this.b);
                ((yza) this.c).run();
                return;
            case 3:
                boolean[] zArr = (boolean[]) this.c;
                ((qy0) this.b).dismiss();
                if (!zArr[0]) {
                    qh7.e1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    return;
                }
                return;
            case 4:
                syb sybVar = (syb) this.b;
                Context context = (Context) this.c;
                if (sybVar.getParentActivity() != null) {
                    in6 in6Var = new in6(sybVar.getParentActivity(), null);
                    ((qy0) in6Var.a).u0 = false;
                    LinearLayout j3 = to9.j(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(fg6.M0(2131752070, null));
                    xg4.w(textView, svb.j5, null, 1, 20.0f);
                    j3.addView(textView, n0f.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new qyb((byte) 0));
                    ((qy0) in6Var.a).N = j3;
                    ArrayList arrayList = new ArrayList();
                    int size = svb.F.size();
                    while (i < size) {
                        rvb rvbVar = (rvb) svb.F.get(i);
                        TLRPC.TL_theme tL_theme = rvbVar.G;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(rvbVar);
                        }
                        i++;
                    }
                    hwb hwbVar = new hwb(context, sybVar, arrayList, new ArrayList(), in6Var);
                    j3.addView(hwbVar, n0f.k(0.0f, 7.0f, 0.0f, 1.0f, -1, 148));
                    hwbVar.H1(sybVar.fragmentView.getMeasuredWidth());
                    sybVar.showDialog((qy0) in6Var.a);
                    return;
                }
                return;
            case 5:
                ((f8c) this.b).d();
                gw1 gw1Var = ((it1) this.c).a;
                r5c f0 = r5c.f0(-gw1Var.l6, 0L);
                f0.E = gw1Var;
                gw1Var.presentFragment(f0);
                return;
            case 6:
                tbc tbcVar = (tbc) this.b;
                tbcVar.b2 = false;
                tbcVar.N0();
                ((hhc) this.c).O(true);
                tbcVar.y0();
                return;
            case 7:
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = ((obc) this.b).s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(n63.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 8:
                gt1 gt1Var = (gt1) this.b;
                ((o8) this.c).d(true);
                xbc.a(gt1Var.getContext(), gt1Var.d);
                return;
            case 9:
                g61 g61Var = (g61) this.b;
                qy0 qy0Var = (qy0) this.c;
                if (g61Var.J > 0) {
                    ul.C3(3.0f, g61Var, null);
                    by0.APP_ERROR.a();
                    return;
                }
                qy0Var.dismiss();
                return;
            case 10:
                UndoView undoView = (UndoView) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                int i2 = UndoView.j0;
                undoView.d(1, true);
                TLRPC.TL_payments_getPaymentReceipt tL_payments_getPaymentReceipt = new TLRPC.TL_payments_getPaymentReceipt();
                tL_payments_getPaymentReceipt.msg_id = message.id;
                e eVar = undoView.s;
                tL_payments_getPaymentReceipt.peer = eVar.getMessagesController().m1(message.peer_id);
                eVar.getConnectionsManager().sendRequest(tL_payments_getPaymentReceipt, new yt9(undoView, (byte) 20), 2);
                return;
            case 11:
                fic ficVar = (fic) this.b;
                File file = (File) this.c;
                Activity X = ul.X(ficVar.getContext());
                if (X != null) {
                    ul.u2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    ficVar.dismiss();
                    return;
                }
                return;
            case 12:
                pjc pjcVar = (pjc) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = pjcVar.X1;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    pjcVar.d2.remove(l);
                }
                pjcVar.T0();
                pjcVar.Q1.b(true, hashSet, new jjc(pjcVar, (byte) 5), null);
                pjcVar.b1(true, true);
                pjcVar.U0();
                return;
            case 13:
                final pjc pjcVar2 = (pjc) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                sy5 I = sy5.I(pjcVar2.c, pjcVar2.H0, (View) view.getParent());
                I.b(2131232606, fg6.M0(2131745274, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        TLRPC.User user2 = user;
                        pjc pjcVar3 = pjcVar2;
                        switch (b) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = pjcVar3.n1;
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
                                    e eVar3 = pjcVar3.n1;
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
                I.b(2131232274, fg6.M0(2131747461, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        TLRPC.User user2 = user;
                        pjc pjcVar3 = pjcVar2;
                        switch (b) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = pjcVar3.n1;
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
                                    e eVar3 = pjcVar3.n1;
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
                msc mscVar = (msc) this.b;
                Activity activity = (Activity) this.c;
                pjc pjcVar3 = mscVar.N;
                if (pjcVar3 != null) {
                    pjcVar3.dismiss();
                    mscVar.N = null;
                }
                pjc pjcVar4 = new pjc(activity, mscVar.a, new a83());
                TLRPC.User user2 = mscVar.c;
                if (user2 != null) {
                    j = user2.id;
                } else {
                    j = 0;
                }
                TLRPC.User user3 = mscVar.d;
                if (user3 != null) {
                    j2 = user3.id;
                }
                long[] jArr = {j, j2};
                for (int i3 = 0; i3 < 2; i3++) {
                    pjcVar4.o2.add(Long.valueOf(jArr[i3]));
                }
                pjcVar4.a1(false, true);
                pjcVar4.p2 = new sq0((byte) 4);
                mscVar.N = pjcVar4;
                pjcVar4.show();
                return;
            case 17:
                boolean[] zArr2 = (boolean[]) this.b;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                ((ni2) this.c).c(z, true);
                return;
            case 18:
                dtc dtcVar = (dtc) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (!a.x) {
                        msc.n((Activity) context2, dtcVar.N);
                        return;
                    }
                    Intent intent = new Intent(context2, LaunchActivity.class);
                    intent.setAction("voip");
                    context2.startActivity(intent);
                    return;
                }
                return;
            case 19:
                uxc uxcVar = (uxc) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e S = LaunchActivity.S();
                if (S != null) {
                    uxcVar.dismiss();
                    m2d m2dVar = new m2d();
                    m2dVar.n0(nftitem);
                    S.presentFragment(m2dVar);
                    return;
                }
                return;
            case 20:
                ((dm1) this.b).run();
                ((dq7[]) this.c)[0].dismiss();
                return;
            case 21:
                ni2 ni2Var = (ni2) this.b;
                TextView textView2 = (TextView) this.c;
                ni2Var.c(!ni2Var.b(), true);
                if (!ni2Var.b()) {
                    i = 8;
                }
                textView2.setVisibility(i);
                return;
            case 22:
                ((u2d) this.b).i0((Context) this.c);
                return;
            case 23:
                ((qy0) this.b).dismiss();
                ((dxc) this.c).run();
                return;
            case 24:
                ((qy0) this.b).dismiss();
                ((dxc) this.c).run();
                return;
            case 25:
                dxc dxcVar = (dxc) this.c;
                ((qy0) this.b).dismiss();
                if (dxcVar != null) {
                    dxcVar.run();
                    return;
                }
                return;
            default:
                g61 g61Var2 = (g61) this.b;
                int[] iArr = (int[]) this.c;
                if (!g61Var2.R && (vn2Var = x4d.d) != null) {
                    g61Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] k = vn2Var.k();
                        afd afdVar = new wd4(applicationContext, f45.c).i;
                        tde tdeVar = new tde(afdVar, (String) vn2Var.e, "/tg-wear-auth/answer", k);
                        afdVar.b.d(0, tdeVar);
                        gpd.a(tdeVar, zj5.f).addOnSuccessListener(new db8(vn2Var, g61Var2, iArr, (byte) 25)).addOnFailureListener(new v4d(g61Var2, (byte) 0));
                        return;
                    } catch (Exception e) {
                        if4.g(e, true);
                        g61Var2.setLoading(false);
                        return;
                    }
                }
                return;
        }
    }
}
