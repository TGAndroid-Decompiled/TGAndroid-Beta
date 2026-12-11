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
public final class tib implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public tib(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onClick(View view) {
        long j;
        ao2 ao2Var;
        long j2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                bkb bkbVar = (bkb) this.b;
                new lhb((Activity) this.c, bkbVar.c, true, bkbVar.y0, new kib(bkbVar, (byte) 21), bkbVar.a).show();
                return;
            case 1:
                ((fm3) this.b).a((TLRPC.TL_payments_checkedGiftCode) this.c);
                return;
            case 2:
                ((fm3) this.b).a((TLRPC.Chat) this.c);
                return;
            case 3:
                am.g((CharSequence) this.b);
                ((zpa) this.c).run();
                return;
            case 4:
                boolean[] zArr = (boolean[]) this.c;
                ((vy0) this.b).dismiss();
                if (!zArr[0]) {
                    li7.e1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    return;
                }
                return;
            case 5:
                hzb hzbVar = (hzb) this.b;
                Context context = (Context) this.c;
                if (hzbVar.getParentActivity() != null) {
                    xhd xhdVar = new xhd(hzbVar.getParentActivity(), null);
                    ((vy0) xhdVar.a).u0 = false;
                    LinearLayout j3 = gp9.j(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(jh6.M0(2131752071, null));
                    ah4.w(textView, jwb.j5, null, 1, 20.0f);
                    j3.addView(textView, b1f.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new y52((byte) 26));
                    ((vy0) xhdVar.a).N = j3;
                    ArrayList arrayList = new ArrayList();
                    int size = jwb.F.size();
                    while (i < size) {
                        iwb iwbVar = (iwb) jwb.F.get(i);
                        TLRPC.TL_theme tL_theme = iwbVar.G;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(iwbVar);
                        }
                        i++;
                    }
                    ywb ywbVar = new ywb(context, hzbVar, arrayList, new ArrayList(), xhdVar);
                    j3.addView(ywbVar, b1f.k(0.0f, 7.0f, 0.0f, 1.0f, -1, 148));
                    ywbVar.H1(hzbVar.fragmentView.getMeasuredWidth());
                    hzbVar.showDialog((vy0) xhdVar.a);
                    return;
                }
                return;
            case 6:
                ((s8c) this.b).d();
                hw1 hw1Var = ((kt1) this.c).a;
                f6c g0 = f6c.g0(-hw1Var.l6, 0L);
                g0.E = hw1Var;
                hw1Var.presentFragment(g0);
                return;
            case 7:
                hcc hccVar = (hcc) this.b;
                hccVar.b2 = false;
                hccVar.N0();
                ((rhc) this.c).O(true);
                hccVar.y0();
                return;
            case 8:
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = ((ccc) this.b).s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(r63.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 9:
                it1 it1Var = (it1) this.b;
                ((o8) this.c).d(true);
                lcc.a(it1Var.getContext(), it1Var.d);
                return;
            case 10:
                l61 l61Var = (l61) this.b;
                vy0 vy0Var = (vy0) this.c;
                if (l61Var.J > 0) {
                    am.D3(3.0f, l61Var, null);
                    gy0.APP_ERROR.a();
                    return;
                }
                vy0Var.dismiss();
                return;
            case 11:
                UndoView undoView = (UndoView) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                int i2 = UndoView.j0;
                undoView.d(1, true);
                TLRPC.TL_payments_getPaymentReceipt tL_payments_getPaymentReceipt = new TLRPC.TL_payments_getPaymentReceipt();
                tL_payments_getPaymentReceipt.msg_id = message.id;
                e eVar = undoView.s;
                tL_payments_getPaymentReceipt.peer = eVar.getMessagesController().m1(message.peer_id);
                eVar.getConnectionsManager().sendRequest(tL_payments_getPaymentReceipt, new lu9(undoView, (byte) 20), 2);
                return;
            case 12:
                pic picVar = (pic) this.b;
                File file = (File) this.c;
                Activity X = am.X(picVar.getContext());
                if (X != null) {
                    am.v2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    picVar.dismiss();
                    return;
                }
                return;
            case 13:
                yjc yjcVar = (yjc) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = yjcVar.X1;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    yjcVar.d2.remove(l);
                }
                yjcVar.T0();
                yjcVar.Q1.b(true, hashSet, new sjc(yjcVar, (byte) 5), null);
                yjcVar.b1(true, true);
                yjcVar.U0();
                return;
            case 14:
                final yjc yjcVar2 = (yjc) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                uz5 I = uz5.I(yjcVar2.c, yjcVar2.H0, (View) view.getParent());
                I.b(2131232608, jh6.M0(2131745251, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        TLRPC.User user2 = user;
                        yjc yjcVar3 = yjcVar2;
                        switch (b) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = yjcVar3.n1;
                                    if (eVar2 == null) {
                                        e S = LaunchActivity.S();
                                        ?? obj2 = new Object();
                                        obj2.a = true;
                                        if (S != 0) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("user_id", user2.id);
                                            S.showAsSheet(new hw1(bundle), obj2);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("user_id", user2.id);
                                    eVar2.presentFragment(new hw1(bundle2));
                                    return;
                                }
                                return;
                            default:
                                if (user2 != null) {
                                    e eVar3 = yjcVar3.n1;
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
                I.b(2131232276, jh6.M0(2131747444, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        TLRPC.User user2 = user;
                        yjc yjcVar3 = yjcVar2;
                        switch (b) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = yjcVar3.n1;
                                    if (eVar2 == null) {
                                        e S = LaunchActivity.S();
                                        ?? obj2 = new Object();
                                        obj2.a = true;
                                        if (S != 0) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("user_id", user2.id);
                                            S.showAsSheet(new hw1(bundle), obj2);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("user_id", user2.id);
                                    eVar2.presentFragment(new hw1(bundle2));
                                    return;
                                }
                                return;
                            default:
                                if (user2 != null) {
                                    e eVar3 = yjcVar3.n1;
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
            case 15:
                ((VideoAds) this.b).lambda$show$2((VideoAds.CloseDrawable) this.c, view);
                return;
            case 16:
                ((VideoAds) this.b).lambda$show$18((TLRPC.TL_sponsoredMessage) this.c, view);
                return;
            case 17:
                vsc vscVar = (vsc) this.b;
                Activity activity = (Activity) this.c;
                yjc yjcVar3 = vscVar.N;
                if (yjcVar3 != null) {
                    yjcVar3.dismiss();
                    vscVar.N = null;
                }
                yjc yjcVar4 = new yjc(activity, vscVar.a, new d83());
                TLRPC.User user2 = vscVar.c;
                if (user2 != null) {
                    j = user2.id;
                } else {
                    j = 0;
                }
                TLRPC.User user3 = vscVar.d;
                if (user3 != null) {
                    j2 = user3.id;
                }
                long[] jArr = {j, j2};
                for (int i3 = 0; i3 < 2; i3++) {
                    yjcVar4.o2.add(Long.valueOf(jArr[i3]));
                }
                yjcVar4.a1(false, true);
                yjcVar4.p2 = new yq0((byte) 4);
                vscVar.N = yjcVar4;
                yjcVar4.show();
                return;
            case 18:
                boolean[] zArr2 = (boolean[]) this.b;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                ((ri2) this.c).c(z, true);
                return;
            case 19:
                mtc mtcVar = (mtc) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (!a.x) {
                        vsc.n((Activity) context2, mtcVar.N);
                        return;
                    }
                    Intent intent = new Intent(context2, LaunchActivity.class);
                    intent.setAction("voip");
                    context2.startActivity(intent);
                    return;
                }
                return;
            case 20:
                eyc eycVar = (eyc) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e S = LaunchActivity.S();
                if (S != null) {
                    eycVar.dismiss();
                    x2d x2dVar = new x2d();
                    x2dVar.o0(nftitem);
                    S.presentFragment(x2dVar);
                    return;
                }
                return;
            case 21:
                ((fm1) this.b).run();
                ((yq7[]) this.c)[0].dismiss();
                return;
            case 22:
                ri2 ri2Var = (ri2) this.b;
                TextView textView2 = (TextView) this.c;
                ri2Var.c(!ri2Var.b(), true);
                if (!ri2Var.b()) {
                    i = 8;
                }
                textView2.setVisibility(i);
                return;
            case 23:
                ((g3d) this.b).j0((Context) this.c);
                return;
            case 24:
                ((vy0) this.b).dismiss();
                ((nxc) this.c).run();
                return;
            case 25:
                ((vy0) this.b).dismiss();
                ((nxc) this.c).run();
                return;
            default:
                l61 l61Var2 = (l61) this.b;
                int[] iArr = (int[]) this.c;
                if (!l61Var2.R && (ao2Var = i5d.d) != null) {
                    l61Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] h = ao2Var.h();
                        mfd mfdVar = new zd4(applicationContext, j55.c).i;
                        fee feeVar = new fee(mfdVar, (String) ao2Var.e, "/tg-wear-auth/answer", h);
                        mfdVar.b.d(0, feeVar);
                        spd.a(feeVar, cl5.f).addOnSuccessListener(new zb8(ao2Var, l61Var2, iArr, (byte) 25)).addOnFailureListener(new g5d(l61Var2, (byte) 0));
                        return;
                    } catch (Exception e) {
                        lf4.g(e, true);
                        l61Var2.setLoading(false);
                        return;
                    }
                }
                return;
        }
    }
}
