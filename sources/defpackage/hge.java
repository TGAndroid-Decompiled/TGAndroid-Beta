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
public final class hge implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public hge(Object obj, Object obj2, byte b) {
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
                ((fn3) this.b).a((TLRPC.TL_payments_checkedGiftCode) this.c);
                return;
            case 1:
                ((fn3) this.b).a((bxb) this.c);
                return;
            case 2:
                nm.g((CharSequence) this.b);
                ((o1b) this.c).run();
                return;
            case 3:
                boolean[] zArr = (boolean[]) this.c;
                ((dz0) this.b).dismiss();
                if (!zArr[0]) {
                    mk7.g1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    return;
                }
                return;
            case 4:
                yoe yoeVar = (yoe) this.b;
                Context context = (Context) this.c;
                if (yoeVar.getParentActivity() != null) {
                    j75 j75Var = new j75(yoeVar.getParentActivity(), (ule) null);
                    ((dz0) j75Var.b).x0 = false;
                    LinearLayout j3 = y69.j(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(fj6.M0(2131752035, null));
                    sh4.w(textView, yle.d5, null, 1, 20.0f);
                    j3.addView(textView, euh.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new r52((byte) 26));
                    ((dz0) j75Var.b).Q = j3;
                    ArrayList arrayList = new ArrayList();
                    int size = yle.F.size();
                    while (i < size) {
                        xle xleVar = (xle) yle.F.get(i);
                        TLRPC.TL_theme tL_theme = xleVar.J;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(xleVar);
                        }
                        i++;
                    }
                    nme nmeVar = new nme(context, yoeVar, arrayList, new ArrayList(), j75Var);
                    j3.addView(nmeVar, euh.k(0.0f, 7.0f, 0.0f, 1.0f, -1, 148));
                    nmeVar.J1(yoeVar.fragmentView.getMeasuredWidth());
                    yoeVar.showDialog((dz0) j75Var.b);
                    return;
                }
                return;
            case 5:
                ((rye) this.b).d();
                yv1 yv1Var = ((ht1) this.c).a;
                cwe n0 = cwe.n0(-yv1Var.q6, 0L);
                n0.H = yv1Var;
                yv1Var.presentFragment(n0);
                return;
            case 6:
                r2f r2fVar = (r2f) this.b;
                r2fVar.e2 = false;
                r2fVar.O0();
                ((f8f) this.c).O(true);
                r2fVar.z0();
                return;
            case 7:
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = ((m2f) this.b).s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(i63.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 8:
                ((a4f) this.b).l0((String) this.c);
                return;
            case 9:
                w61 w61Var = (w61) this.b;
                dz0 dz0Var = (dz0) this.c;
                if (w61Var.M > 0) {
                    nm.F3(3.0f, w61Var, null);
                    oy0.APP_ERROR.a();
                    return;
                }
                dz0Var.dismiss();
                return;
            case 10:
                UndoView undoView = (UndoView) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                int i2 = UndoView.m0;
                undoView.d(1, true);
                ?? tLMethod = new TLMethod();
                tLMethod.msg_id = message.id;
                e eVar = undoView.s;
                tLMethod.peer = eVar.getMessagesController().p1(message.peer_id);
                eVar.getConnectionsManager().sendRequest(tLMethod, new dra(undoView, (byte) 17), 2);
                return;
            case 11:
                g9f g9fVar = (g9f) this.b;
                File file = (File) this.c;
                Activity X = nm.X(g9fVar.getContext());
                if (X != null) {
                    nm.w2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    g9fVar.dismiss();
                    return;
                }
                return;
            case 12:
                naf nafVar = (naf) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = nafVar.a2;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    nafVar.g2.remove(l);
                }
                nafVar.U0();
                nafVar.T1.b(true, hashSet, new gaf(nafVar, (byte) 5), null);
                nafVar.c1(true, true);
                nafVar.V0();
                return;
            case 13:
                final naf nafVar2 = (naf) this.b;
                final k2d k2dVar = (k2d) this.c;
                h16 I = h16.I(nafVar2.c, nafVar2.K0, (View) view.getParent());
                I.b(2131232613, fj6.M0(2131745124, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        k2d k2dVar2 = k2dVar;
                        naf nafVar3 = nafVar2;
                        switch (b) {
                            case 0:
                                if (k2dVar2 != null) {
                                    e eVar2 = nafVar3.q1;
                                    if (eVar2 == null) {
                                        e T = LaunchActivity.T();
                                        ?? obj2 = new Object();
                                        obj2.a = true;
                                        if (T != 0) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("user_id", k2dVar2.id);
                                            T.showAsSheet(new yv1(bundle), obj2);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("user_id", k2dVar2.id);
                                    eVar2.presentFragment(new yv1(bundle2));
                                    return;
                                }
                                return;
                            default:
                                if (k2dVar2 != null) {
                                    e eVar3 = nafVar3.q1;
                                    if (eVar3 == null) {
                                        e T2 = LaunchActivity.T();
                                        if (T2 != 0) {
                                            ?? obj3 = new Object();
                                            obj3.a = true;
                                            Bundle bundle3 = new Bundle();
                                            bundle3.putLong("user_id", k2dVar2.id);
                                            T2.showAsSheet(new ProfileActivity(bundle3, null), obj3);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("user_id", k2dVar2.id);
                                    eVar3.presentFragment(new ProfileActivity(bundle4, null));
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                I.b(2131232281, fj6.M0(2131747318, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        k2d k2dVar2 = k2dVar;
                        naf nafVar3 = nafVar2;
                        switch (b) {
                            case 0:
                                if (k2dVar2 != null) {
                                    e eVar2 = nafVar3.q1;
                                    if (eVar2 == null) {
                                        e T = LaunchActivity.T();
                                        ?? obj2 = new Object();
                                        obj2.a = true;
                                        if (T != 0) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("user_id", k2dVar2.id);
                                            T.showAsSheet(new yv1(bundle), obj2);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("user_id", k2dVar2.id);
                                    eVar2.presentFragment(new yv1(bundle2));
                                    return;
                                }
                                return;
                            default:
                                if (k2dVar2 != null) {
                                    e eVar3 = nafVar3.q1;
                                    if (eVar3 == null) {
                                        e T2 = LaunchActivity.T();
                                        if (T2 != 0) {
                                            ?? obj3 = new Object();
                                            obj3.a = true;
                                            Bundle bundle3 = new Bundle();
                                            bundle3.putLong("user_id", k2dVar2.id);
                                            T2.showAsSheet(new ProfileActivity(bundle3, null), obj3);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("user_id", k2dVar2.id);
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
                ((VideoAds) this.b).lambda$show$18((trc) this.c, view);
                return;
            case 16:
                ((fk8) ((odf) this.b).g).a((String) this.c);
                return;
            case 17:
                jlf jlfVar = (jlf) this.b;
                Activity activity = (Activity) this.c;
                naf nafVar3 = jlfVar.Q;
                if (nafVar3 != null) {
                    nafVar3.dismiss();
                    jlfVar.Q = null;
                }
                naf nafVar4 = new naf(activity, jlfVar.a, new x73());
                k2d k2dVar2 = jlfVar.c;
                if (k2dVar2 != null) {
                    j = k2dVar2.id;
                } else {
                    j = 0;
                }
                k2d k2dVar3 = jlfVar.d;
                if (k2dVar3 != null) {
                    j2 = k2dVar3.id;
                }
                long[] jArr = {j, j2};
                for (int i3 = 0; i3 < 2; i3++) {
                    nafVar4.r2.add(Long.valueOf(jArr[i3]));
                }
                nafVar4.b1(false, true);
                nafVar4.s2 = new lr0((byte) 4);
                jlfVar.Q = nafVar4;
                nafVar4.show();
                return;
            case 18:
                boolean[] zArr2 = (boolean[]) this.b;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                ((oi2) this.c).c(z, true);
                return;
            case 19:
                amf amfVar = (amf) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (!a.x) {
                        jlf.n((Activity) context2, amfVar.Q);
                        return;
                    }
                    Intent intent = new Intent(context2, LaunchActivity.class);
                    intent.setAction("voip");
                    context2.startActivity(intent);
                    return;
                }
                return;
            case 20:
                tqf tqfVar = (tqf) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e T = LaunchActivity.T();
                if (T != null) {
                    tqfVar.dismiss();
                    pvf pvfVar = new pvf();
                    pvfVar.v0(nftitem);
                    T.presentFragment(pvfVar);
                    return;
                }
                return;
            case 21:
                ((wh2) this.b).run();
                ((kt7[]) this.c)[0].dismiss();
                return;
            case 22:
                oi2 oi2Var = (oi2) this.b;
                TextView textView2 = (TextView) this.c;
                oi2Var.c(!oi2Var.b(), true);
                if (!oi2Var.b()) {
                    i = 8;
                }
                textView2.setVisibility(i);
                return;
            case 23:
                ((xvf) this.b).r0((Context) this.c);
                return;
            case 24:
                ((dz0) this.b).dismiss();
                ((eqf) this.c).run();
                return;
            case 25:
                ((dz0) this.b).dismiss();
                ((eqf) this.c).run();
                return;
            default:
                w61 w61Var2 = (w61) this.b;
                int[] iArr = (int[]) this.c;
                if (!w61Var2.U && (vn2Var = zxf.d) != null) {
                    w61Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] l2 = vn2Var.l();
                        b8g b8gVar = new if4(applicationContext, t75.c).i;
                        o6h o6hVar = new o6h(b8gVar, (String) vn2Var.e, "/tg-wear-auth/answer", l2);
                        b8gVar.b.d(0, o6hVar);
                        iig.a(o6hVar, ach.e).addOnSuccessListener(new ue8(vn2Var, w61Var2, iArr, (byte) 25)).addOnFailureListener(new xxf(w61Var2, (byte) 0));
                        return;
                    } catch (Exception e) {
                        ug4.g(e, true);
                        w61Var2.setLoading(false);
                        return;
                    }
                }
                return;
        }
    }
}
