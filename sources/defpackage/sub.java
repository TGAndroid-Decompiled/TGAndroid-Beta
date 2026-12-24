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
public final class sub implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public sub(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onClick(View view) {
        long j;
        ko2 ko2Var;
        long j2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((zh3) this.b).a((TLRPC.TL_payments_checkedGiftCode) this.c);
                return;
            case 1:
                ((zh3) this.b).a((TLRPC.Chat) this.c);
                return;
            case 2:
                bm.g((CharSequence) this.b);
                ((c7b) this.c).run();
                return;
            case 3:
                boolean[] zArr = (boolean[]) this.c;
                ((ry0) this.b).dismiss();
                if (!zArr[0]) {
                    pk7.e1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    return;
                }
                return;
            case 4:
                t3c t3cVar = (t3c) this.b;
                Context context = (Context) this.c;
                if (t3cVar.getParentActivity() != null) {
                    mnd mndVar = new mnd(t3cVar.getParentActivity(), (k0c) null);
                    ((ry0) mndVar.b).u0 = false;
                    LinearLayout i2 = nu9.i(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(wi6.M0(2131752068, null));
                    xu2.s(textView, p0c.d5, null, 1, 20.0f);
                    i2.addView(textView, n6f.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new s52((byte) 26));
                    ((ry0) mndVar.b).N = i2;
                    ArrayList arrayList = new ArrayList();
                    int size = p0c.F.size();
                    while (i < size) {
                        o0c o0cVar = (o0c) p0c.F.get(i);
                        TLRPC.TL_theme tL_theme = o0cVar.G;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(o0cVar);
                        }
                        i++;
                    }
                    e1c e1cVar = new e1c(context, t3cVar, arrayList, new ArrayList(), mndVar);
                    i2.addView(e1cVar, n6f.k(0.0f, 7.0f, 0.0f, 1.0f, -1, 148));
                    e1cVar.I1(t3cVar.fragmentView.getMeasuredWidth());
                    t3cVar.showDialog((ry0) mndVar.b);
                    return;
                }
                return;
            case 5:
                ((ldc) this.b).d();
                zv1 zv1Var = ((et1) this.c).a;
                yac f0 = yac.f0(-zv1Var.m6, 0L);
                f0.E = zv1Var;
                zv1Var.presentFragment(f0);
                return;
            case 6:
                ahc ahcVar = (ahc) this.b;
                ahcVar.b2 = false;
                ahcVar.O0();
                ((jmc) this.c).O(true);
                ahcVar.z0();
                return;
            case 7:
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = ((vgc) this.b).s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(a73.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 8:
                bt1 bt1Var = (bt1) this.b;
                ((o8) this.c).d(true);
                ehc.a(bt1Var.getContext(), bt1Var.d);
                return;
            case 9:
                l61 l61Var = (l61) this.b;
                ry0 ry0Var = (ry0) this.c;
                if (l61Var.J > 0) {
                    bm.E3(3.0f, l61Var, null);
                    cy0.APP_ERROR.a();
                    return;
                }
                ry0Var.dismiss();
                return;
            case 10:
                UndoView undoView = (UndoView) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                int i3 = UndoView.j0;
                undoView.d(1, true);
                TLMethod_payments_getPaymentReceipt tLMethod_payments_getPaymentReceipt = new TLMethod_payments_getPaymentReceipt();
                tLMethod_payments_getPaymentReceipt.msg_id = message.id;
                e eVar = undoView.s;
                tLMethod_payments_getPaymentReceipt.peer = eVar.getMessagesController().o1(message.peer_id);
                eVar.getConnectionsManager().sendRequest(tLMethod_payments_getPaymentReceipt, new mca(undoView, (byte) 18), 2);
                return;
            case 11:
                lnc lncVar = (lnc) this.b;
                File file = (File) this.c;
                Activity X = bm.X(lncVar.getContext());
                if (X != null) {
                    bm.w2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    lncVar.dismiss();
                    return;
                }
                return;
            case 12:
                toc tocVar = (toc) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = tocVar.X1;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    tocVar.d2.remove(l);
                }
                tocVar.U0();
                tocVar.Q1.b(true, hashSet, new noc(tocVar, (byte) 5), null);
                tocVar.c1(true, true);
                tocVar.V0();
                return;
            case 13:
                final toc tocVar2 = (toc) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                g16 I = g16.I(tocVar2.c, tocVar2.H0, (View) view.getParent());
                I.b(2131232612, wi6.M0(2131745185, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        TLRPC.User user2 = user;
                        toc tocVar3 = tocVar2;
                        switch (b) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = tocVar3.n1;
                                    if (eVar2 == null) {
                                        e T = LaunchActivity.T();
                                        ?? obj2 = new Object();
                                        obj2.a = true;
                                        if (T != 0) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("user_id", user2.id);
                                            T.showAsSheet(new zv1(bundle), obj2);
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
                                    e eVar3 = tocVar3.n1;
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
                I.b(2131232280, wi6.M0(2131747379, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        TLRPC.User user2 = user;
                        toc tocVar3 = tocVar2;
                        switch (b) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = tocVar3.n1;
                                    if (eVar2 == null) {
                                        e T = LaunchActivity.T();
                                        ?? obj2 = new Object();
                                        obj2.a = true;
                                        if (T != 0) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("user_id", user2.id);
                                            T.showAsSheet(new zv1(bundle), obj2);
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
                                    e eVar3 = tocVar3.n1;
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
                hyc hycVar = (hyc) this.b;
                Activity activity = (Activity) this.c;
                toc tocVar3 = hycVar.N;
                if (tocVar3 != null) {
                    tocVar3.dismiss();
                    hycVar.N = null;
                }
                toc tocVar4 = new toc(activity, hycVar.a, new m83());
                TLRPC.User user2 = hycVar.c;
                if (user2 != null) {
                    j = user2.id;
                } else {
                    j = 0;
                }
                TLRPC.User user3 = hycVar.d;
                if (user3 != null) {
                    j2 = user3.id;
                }
                long[] jArr = {j, j2};
                for (int i4 = 0; i4 < 2; i4++) {
                    tocVar4.o2.add(Long.valueOf(jArr[i4]));
                }
                tocVar4.b1(false, true);
                tocVar4.p2 = new wq0((byte) 4);
                hycVar.N = tocVar4;
                tocVar4.show();
                return;
            case 17:
                boolean[] zArr2 = (boolean[]) this.b;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                ((dj2) this.c).c(z, true);
                return;
            case 18:
                yyc yycVar = (yyc) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (!a.x) {
                        hyc.n((Activity) context2, yycVar.N);
                        return;
                    }
                    Intent intent = new Intent(context2, LaunchActivity.class);
                    intent.setAction("voip");
                    context2.startActivity(intent);
                    return;
                }
                return;
            case 19:
                q3d q3dVar = (q3d) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e T = LaunchActivity.T();
                if (T != null) {
                    q3dVar.dismiss();
                    m8d m8dVar = new m8d();
                    m8dVar.n0(nftitem);
                    T.presentFragment(m8dVar);
                    return;
                }
                return;
            case 20:
                ((ki2) this.b).run();
                ((ct7[]) this.c)[0].dismiss();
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
                ((u8d) this.b).j0((Context) this.c);
                return;
            case 23:
                ((ry0) this.b).dismiss();
                ((a3d) this.c).run();
                return;
            case 24:
                ((ry0) this.b).dismiss();
                ((a3d) this.c).run();
                return;
            default:
                l61 l61Var2 = (l61) this.b;
                int[] iArr = (int[]) this.c;
                if (!l61Var2.R && (ko2Var = xad.d) != null) {
                    l61Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] k = ko2Var.k();
                        bld bldVar = new ne4(applicationContext, m65.c).i;
                        uje ujeVar = new uje(bldVar, (String) ko2Var.e, "/tg-wear-auth/answer", k);
                        bldVar.b.d(0, ujeVar);
                        dvd.a(ujeVar, nm5.f).addOnSuccessListener(new ve8(ko2Var, l61Var2, iArr, (byte) 25)).addOnFailureListener(new uad(l61Var2, (byte) 0));
                        return;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        l61Var2.setLoading(false);
                        return;
                    }
                }
                return;
        }
    }
}
