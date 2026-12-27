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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class tld implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public tld(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onClick(View view) {
        long j;
        jq2 jq2Var;
        long j2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((eq3) this.b).a((TLRPC.TL_payments_checkedGiftCode) this.c);
                return;
            case 1:
                ((eq3) this.b).a((TLRPC.Chat) this.c);
                return;
            case 2:
                an.g((CharSequence) this.b);
                ((jbb) this.c).run();
                return;
            case 3:
                boolean[] zArr = (boolean[]) this.c;
                ((d01) this.b).dismiss();
                if (!zArr[0]) {
                    kq7.g1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    return;
                }
                return;
            case 4:
                tud tudVar = (tud) this.b;
                Context context = (Context) this.c;
                if (tudVar.getParentActivity() != null) {
                    mgf mgfVar = new mgf(tudVar.getParentActivity(), (krd) null);
                    ((d01) mgfVar.b).x0 = false;
                    LinearLayout j3 = de9.j(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(qo6.M0(2131752035, null));
                    kl4.w(textView, ord.d5, null, 1, 20.0f);
                    j3.addView(textView, tzg.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new q72((byte) 26));
                    ((d01) mgfVar.b).Q = j3;
                    ArrayList arrayList = new ArrayList();
                    int size = ord.F.size();
                    while (i < size) {
                        nrd nrdVar = (nrd) ord.F.get(i);
                        TLRPC.TL_theme tL_theme = nrdVar.J;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(nrdVar);
                        }
                        i++;
                    }
                    dsd dsdVar = new dsd(context, tudVar, arrayList, new ArrayList(), mgfVar);
                    j3.addView(dsdVar, tzg.k(0.0f, 7.0f, 0.0f, 1.0f, -1, 148));
                    dsdVar.J1(tudVar.fragmentView.getMeasuredWidth());
                    tudVar.showDialog((d01) mgfVar.b);
                    return;
                }
                return;
            case 5:
                ((n4e) this.b).d();
                rx1 rx1Var = ((tu1) this.c).a;
                a2e n0 = a2e.n0(-rx1Var.q6, 0L);
                n0.H = rx1Var;
                rx1Var.presentFragment(n0);
                return;
            case 6:
                l8e l8eVar = (l8e) this.b;
                l8eVar.e2 = false;
                l8eVar.O0();
                ((wde) this.c).O(true);
                l8eVar.z0();
                return;
            case 7:
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = ((f8e) this.b).s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(d93.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 8:
                qu1 qu1Var = (qu1) this.b;
                ((o8) this.c).d(true);
                p8e.a(qu1Var.getContext(), qu1Var.d);
                return;
            case 9:
                z71 z71Var = (z71) this.b;
                d01 d01Var = (d01) this.c;
                if (z71Var.M > 0) {
                    an.F3(3.0f, z71Var, null);
                    oz0.APP_ERROR.a();
                    return;
                }
                d01Var.dismiss();
                return;
            case 10:
                UndoView undoView = (UndoView) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                int i2 = UndoView.m0;
                undoView.d(1, true);
                ?? tLMethod = new TLMethod();
                tLMethod.msg_id = message.id;
                e eVar = undoView.s;
                tLMethod.peer = eVar.getMessagesController().q1(message.peer_id);
                eVar.getConnectionsManager().sendRequest(tLMethod, new sja(undoView, (byte) 18), 2);
                return;
            case 11:
                yee yeeVar = (yee) this.b;
                File file = (File) this.c;
                Activity X = an.X(yeeVar.getContext());
                if (X != null) {
                    an.w2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    yeeVar.dismiss();
                    return;
                }
                return;
            case 12:
                gge ggeVar = (gge) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = ggeVar.a2;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    ggeVar.g2.remove(l);
                }
                ggeVar.U0();
                ggeVar.T1.b(true, hashSet, new age(ggeVar, (byte) 5), null);
                ggeVar.c1(true, true);
                ggeVar.V0();
                return;
            case 13:
                final gge ggeVar2 = (gge) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                y66 I = y66.I(ggeVar2.c, ggeVar2.K0, (View) view.getParent());
                I.b(2131232613, qo6.M0(2131745157, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        TLRPC.User user2 = user;
                        gge ggeVar3 = ggeVar2;
                        switch (b) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = ggeVar3.q1;
                                    if (eVar2 == null) {
                                        e T = LaunchActivity.T();
                                        ?? obj2 = new Object();
                                        obj2.a = true;
                                        if (T != 0) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("user_id", user2.id);
                                            T.showAsSheet(new rx1(bundle), obj2);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("user_id", user2.id);
                                    eVar2.presentFragment(new rx1(bundle2));
                                    return;
                                }
                                return;
                            default:
                                if (user2 != null) {
                                    e eVar3 = ggeVar3.q1;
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
                I.b(2131232281, qo6.M0(2131747351, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        TLRPC.User user2 = user;
                        gge ggeVar3 = ggeVar2;
                        switch (b) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = ggeVar3.q1;
                                    if (eVar2 == null) {
                                        e T = LaunchActivity.T();
                                        ?? obj2 = new Object();
                                        obj2.a = true;
                                        if (T != 0) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("user_id", user2.id);
                                            T.showAsSheet(new rx1(bundle), obj2);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("user_id", user2.id);
                                    eVar2.presentFragment(new rx1(bundle2));
                                    return;
                                }
                                return;
                            default:
                                if (user2 != null) {
                                    e eVar3 = ggeVar3.q1;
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
                yqe yqeVar = (yqe) this.b;
                Activity activity = (Activity) this.c;
                gge ggeVar3 = yqeVar.Q;
                if (ggeVar3 != null) {
                    ggeVar3.dismiss();
                    yqeVar.Q = null;
                }
                gge ggeVar4 = new gge(activity, yqeVar.a, new ta3());
                TLRPC.User user2 = yqeVar.c;
                if (user2 != null) {
                    j = user2.id;
                } else {
                    j = 0;
                }
                TLRPC.User user3 = yqeVar.d;
                if (user3 != null) {
                    j2 = user3.id;
                }
                long[] jArr = {j, j2};
                for (int i3 = 0; i3 < 2; i3++) {
                    ggeVar4.r2.add(Long.valueOf(jArr[i3]));
                }
                ggeVar4.b1(false, true);
                ggeVar4.s2 = new js0((byte) 4);
                yqeVar.Q = ggeVar4;
                ggeVar4.show();
                return;
            case 17:
                boolean[] zArr2 = (boolean[]) this.b;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                ((al2) this.c).c(z, true);
                return;
            case 18:
                sre sreVar = (sre) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (!a.x) {
                        yqe.n((Activity) context2, sreVar.Q);
                        return;
                    }
                    Intent intent = new Intent(context2, LaunchActivity.class);
                    intent.setAction("voip");
                    context2.startActivity(intent);
                    return;
                }
                return;
            case 19:
                mwe mweVar = (mwe) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e T = LaunchActivity.T();
                if (T != null) {
                    mweVar.dismiss();
                    k1f k1fVar = new k1f();
                    k1fVar.v0(nftitem);
                    T.presentFragment(k1fVar);
                    return;
                }
                return;
            case 20:
                ((ik2) this.b).run();
                ((lz7[]) this.c)[0].dismiss();
                return;
            case 21:
                al2 al2Var = (al2) this.b;
                TextView textView2 = (TextView) this.c;
                al2Var.c(!al2Var.b(), true);
                if (!al2Var.b()) {
                    i = 8;
                }
                textView2.setVisibility(i);
                return;
            case 22:
                ((r1f) this.b).r0((Context) this.c);
                return;
            case 23:
                ((d01) this.b).dismiss();
                ((xve) this.c).run();
                return;
            case 24:
                ((d01) this.b).dismiss();
                ((xve) this.c).run();
                return;
            default:
                z71 z71Var2 = (z71) this.b;
                int[] iArr = (int[]) this.c;
                if (!z71Var2.U && (jq2Var = s3f.d) != null) {
                    z71Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] h = jq2Var.h();
                        xdf xdfVar = new aj4(applicationContext, ub5.c).i;
                        mcg mcgVar = new mcg(xdfVar, (String) jq2Var.e, "/tg-wear-auth/answer", h);
                        xdfVar.b.d(0, mcgVar);
                        gof.a(mcgVar, yhg.e).addOnSuccessListener(new fl8(jq2Var, z71Var2, iArr, (byte) 25)).addOnFailureListener(new q3f(z71Var2, (byte) 0));
                        return;
                    } catch (Exception e) {
                        mk4.g(e, true);
                        z71Var2.setLoading(false);
                        return;
                    }
                }
                return;
        }
    }
}
