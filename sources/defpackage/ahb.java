package defpackage;

import android.app.Activity;
import android.content.ClipboardManager;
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
public final class ahb implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public ahb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onClick(View view) {
        long j;
        ao2 ao2Var;
        long j2 = 0;
        CharSequence charSequence = null;
        int i = 0;
        switch (this.a) {
            case 0:
                ehb ehbVar = (ehb) this.b;
                xdb xdbVar = (xdb) this.c;
                lw3 lw3Var = ehbVar.P1;
                try {
                    charSequence = ((ClipboardManager) ehbVar.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ehbVar.getContext());
                } catch (Exception e) {
                    mf4.g(e, true);
                }
                if (charSequence != null) {
                    lw3Var.d.setText(charSequence.toString());
                    kw3 kw3Var = lw3Var.d;
                    kw3Var.setSelection(0, kw3Var.getText().length());
                }
                xdbVar.run();
                return;
            case 1:
                gkb gkbVar = (gkb) this.b;
                new qhb((Activity) this.c, gkbVar.c, true, gkbVar.y0, new rib(gkbVar, (byte) 21), gkbVar.a).show();
                return;
            case 2:
                ((gm3) this.b).a((TLRPC.TL_payments_checkedGiftCode) this.c);
                return;
            case 3:
                ((gm3) this.b).a((TLRPC.Chat) this.c);
                return;
            case 4:
                bm.g((CharSequence) this.b);
                ((fqa) this.c).run();
                return;
            case 5:
                boolean[] zArr = (boolean[]) this.c;
                ((vy0) this.b).dismiss();
                if (!zArr[0]) {
                    xi7.e1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    return;
                }
                return;
            case 6:
                mzb mzbVar = (mzb) this.b;
                Context context = (Context) this.c;
                if (mzbVar.getParentActivity() != null) {
                    oo6 oo6Var = new oo6(mzbVar.getParentActivity(), null);
                    ((vy0) oo6Var.a).u0 = false;
                    LinearLayout j3 = op9.j(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(kh6.M0(2131752070, null));
                    bh4.w(textView, nwb.j5, null, 1, 20.0f);
                    j3.addView(textView, k1f.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new kzb((byte) 0));
                    ((vy0) oo6Var.a).N = j3;
                    ArrayList arrayList = new ArrayList();
                    int size = nwb.F.size();
                    while (i < size) {
                        mwb mwbVar = (mwb) nwb.F.get(i);
                        TLRPC.TL_theme tL_theme = mwbVar.G;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(mwbVar);
                        }
                        i++;
                    }
                    cxb cxbVar = new cxb(context, mzbVar, arrayList, new ArrayList(), oo6Var);
                    j3.addView(cxbVar, k1f.k(0.0f, 7.0f, 0.0f, 1.0f, -1, 148));
                    cxbVar.H1(mzbVar.fragmentView.getMeasuredWidth());
                    mzbVar.showDialog((vy0) oo6Var.a);
                    return;
                }
                return;
            case 7:
                ((z8c) this.b).d();
                kw1 kw1Var = ((nt1) this.c).a;
                l6c f0 = l6c.f0(-kw1Var.l6, 0L);
                f0.E = kw1Var;
                kw1Var.presentFragment(f0);
                return;
            case 8:
                ncc nccVar = (ncc) this.b;
                nccVar.b2 = false;
                nccVar.N0();
                ((bic) this.c).O(true);
                nccVar.y0();
                return;
            case 9:
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = ((icc) this.b).s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(t63.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 10:
                lt1 lt1Var = (lt1) this.b;
                ((o8) this.c).d(true);
                rcc.a(lt1Var.getContext(), lt1Var.d);
                return;
            case 11:
                l61 l61Var = (l61) this.b;
                vy0 vy0Var = (vy0) this.c;
                if (l61Var.J > 0) {
                    bm.D3(3.0f, l61Var, null);
                    gy0.APP_ERROR.a();
                    return;
                }
                vy0Var.dismiss();
                return;
            case 12:
                UndoView undoView = (UndoView) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                int i2 = UndoView.j0;
                undoView.d(1, true);
                TLRPC.TL_payments_getPaymentReceipt tL_payments_getPaymentReceipt = new TLRPC.TL_payments_getPaymentReceipt();
                tL_payments_getPaymentReceipt.msg_id = message.id;
                e eVar = undoView.s;
                tL_payments_getPaymentReceipt.peer = eVar.getMessagesController().m1(message.peer_id);
                eVar.getConnectionsManager().sendRequest(tL_payments_getPaymentReceipt, new uu9(undoView, (byte) 20), 2);
                return;
            case 13:
                zic zicVar = (zic) this.b;
                File file = (File) this.c;
                Activity X = bm.X(zicVar.getContext());
                if (X != null) {
                    bm.v2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    zicVar.dismiss();
                    return;
                }
                return;
            case 14:
                ikc ikcVar = (ikc) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = ikcVar.X1;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    ikcVar.d2.remove(l);
                }
                ikcVar.T0();
                ikcVar.Q1.b(true, hashSet, new ckc(ikcVar, (byte) 5), null);
                ikcVar.b1(true, true);
                ikcVar.U0();
                return;
            case 15:
                final ikc ikcVar2 = (ikc) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                wz5 I = wz5.I(ikcVar2.c, ikcVar2.H0, (View) view.getParent());
                I.b(2131232608, kh6.M0(2131745265, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        TLRPC.User user2 = user;
                        ikc ikcVar3 = ikcVar2;
                        switch (b) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = ikcVar3.n1;
                                    if (eVar2 == null) {
                                        e S = LaunchActivity.S();
                                        ?? obj2 = new Object();
                                        obj2.a = true;
                                        if (S != 0) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("user_id", user2.id);
                                            S.showAsSheet(new kw1(bundle), obj2);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("user_id", user2.id);
                                    eVar2.presentFragment(new kw1(bundle2));
                                    return;
                                }
                                return;
                            default:
                                if (user2 != null) {
                                    e eVar3 = ikcVar3.n1;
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
                I.b(2131232276, kh6.M0(2131747452, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        TLRPC.User user2 = user;
                        ikc ikcVar3 = ikcVar2;
                        switch (b) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = ikcVar3.n1;
                                    if (eVar2 == null) {
                                        e S = LaunchActivity.S();
                                        ?? obj2 = new Object();
                                        obj2.a = true;
                                        if (S != 0) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("user_id", user2.id);
                                            S.showAsSheet(new kw1(bundle), obj2);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("user_id", user2.id);
                                    eVar2.presentFragment(new kw1(bundle2));
                                    return;
                                }
                                return;
                            default:
                                if (user2 != null) {
                                    e eVar3 = ikcVar3.n1;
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
            case 16:
                ((VideoAds) this.b).lambda$show$2((VideoAds.CloseDrawable) this.c, view);
                return;
            case 17:
                ((VideoAds) this.b).lambda$show$18((TLRPC.TL_sponsoredMessage) this.c, view);
                return;
            case 18:
                etc etcVar = (etc) this.b;
                Activity activity = (Activity) this.c;
                ikc ikcVar3 = etcVar.N;
                if (ikcVar3 != null) {
                    ikcVar3.dismiss();
                    etcVar.N = null;
                }
                ikc ikcVar4 = new ikc(activity, etcVar.a, new f83());
                TLRPC.User user2 = etcVar.c;
                if (user2 != null) {
                    j = user2.id;
                } else {
                    j = 0;
                }
                TLRPC.User user3 = etcVar.d;
                if (user3 != null) {
                    j2 = user3.id;
                }
                long[] jArr = {j, j2};
                for (int i3 = 0; i3 < 2; i3++) {
                    ikcVar4.o2.add(Long.valueOf(jArr[i3]));
                }
                ikcVar4.a1(false, true);
                ikcVar4.p2 = new xq0((byte) 4);
                etcVar.N = ikcVar4;
                ikcVar4.show();
                return;
            case 19:
                boolean[] zArr2 = (boolean[]) this.b;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                ((ri2) this.c).c(z, true);
                return;
            case 20:
                vtc vtcVar = (vtc) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (!a.x) {
                        etc.n((Activity) context2, vtcVar.N);
                        return;
                    }
                    Intent intent = new Intent(context2, LaunchActivity.class);
                    intent.setAction("voip");
                    context2.startActivity(intent);
                    return;
                }
                return;
            case 21:
                myc mycVar = (myc) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e S = LaunchActivity.S();
                if (S != null) {
                    mycVar.dismiss();
                    i3d i3dVar = new i3d();
                    i3dVar.n0(nftitem);
                    S.presentFragment(i3dVar);
                    return;
                }
                return;
            case 22:
                ((im1) this.b).run();
                ((lr7[]) this.c)[0].dismiss();
                return;
            case 23:
                ri2 ri2Var = (ri2) this.b;
                TextView textView2 = (TextView) this.c;
                ri2Var.c(!ri2Var.b(), true);
                if (!ri2Var.b()) {
                    i = 8;
                }
                textView2.setVisibility(i);
                return;
            case 24:
                ((q3d) this.b).i0((Context) this.c);
                return;
            case 25:
                ((vy0) this.b).dismiss();
                ((wxc) this.c).run();
                return;
            case 26:
                ((vy0) this.b).dismiss();
                ((wxc) this.c).run();
                return;
            case 27:
                wxc wxcVar = (wxc) this.c;
                ((vy0) this.b).dismiss();
                if (wxcVar != null) {
                    wxcVar.run();
                    return;
                }
                return;
            default:
                l61 l61Var2 = (l61) this.b;
                int[] iArr = (int[]) this.c;
                if (!l61Var2.R && (ao2Var = s5d.d) != null) {
                    l61Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] h = ao2Var.h();
                        tfd tfdVar = new ae4(applicationContext, j55.c).i;
                        mee meeVar = new mee(tfdVar, (String) ao2Var.e, "/tg-wear-auth/answer", h);
                        tfdVar.b.d(0, meeVar);
                        zpd.a(meeVar, dl5.f).addOnSuccessListener(new ic8(ao2Var, l61Var2, iArr, (byte) 25)).addOnFailureListener(new q5d(l61Var2, (byte) 0));
                        return;
                    } catch (Exception e2) {
                        mf4.g(e2, true);
                        l61Var2.setLoading(false);
                        return;
                    }
                }
                return;
        }
    }
}
