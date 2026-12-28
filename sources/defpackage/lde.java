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
public final class lde implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public lde(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onClick(View view) {
        long j;
        un2 un2Var;
        long j2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((en3) this.b).a((TLRPC.TL_payments_checkedGiftCode) this.c);
                return;
            case 1:
                ((en3) this.b).a((tub) this.c);
                return;
            case 2:
                nm.g((CharSequence) this.b);
                ((r0b) this.c).run();
                return;
            case 3:
                boolean[] zArr = (boolean[]) this.c;
                ((dz0) this.b).dismiss();
                if (!zArr[0]) {
                    gj7.g1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    return;
                }
                return;
            case 4:
                zle zleVar = (zle) this.b;
                Context context = (Context) this.c;
                if (zleVar.getParentActivity() != null) {
                    i75 i75Var = new i75(zleVar.getParentActivity(), (wie) null);
                    ((dz0) i75Var.b).x0 = false;
                    LinearLayout j3 = g59.j(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(ki6.M0(2131752035, null));
                    rh4.w(textView, aje.d5, null, 1, 20.0f);
                    j3.addView(textView, nqh.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new q52((byte) 26));
                    ((dz0) i75Var.b).Q = j3;
                    ArrayList arrayList = new ArrayList();
                    int size = aje.F.size();
                    while (i < size) {
                        zie zieVar = (zie) aje.F.get(i);
                        TLRPC.TL_theme tL_theme = zieVar.J;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(zieVar);
                        }
                        i++;
                    }
                    pje pjeVar = new pje(context, zleVar, arrayList, new ArrayList(), i75Var);
                    j3.addView(pjeVar, nqh.k(0.0f, 7.0f, 0.0f, 1.0f, -1, 148));
                    pjeVar.J1(zleVar.fragmentView.getMeasuredWidth());
                    zleVar.showDialog((dz0) i75Var.b);
                    return;
                }
                return;
            case 5:
                ((nve) this.b).d();
                yv1 yv1Var = ((ft1) this.c).a;
                zse n0 = zse.n0(-yv1Var.q6, 0L);
                n0.H = yv1Var;
                yv1Var.presentFragment(n0);
                return;
            case 6:
                ize izeVar = (ize) this.b;
                izeVar.e2 = false;
                izeVar.O0();
                ((o4f) this.c).O(true);
                izeVar.z0();
                return;
            case 7:
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = ((dze) this.b).s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(h63.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 8:
                ct1 ct1Var = (ct1) this.b;
                ((m8) this.c).d(true);
                mze.a(ct1Var.getContext(), ct1Var.d);
                return;
            case 9:
                v61 v61Var = (v61) this.b;
                dz0 dz0Var = (dz0) this.c;
                if (v61Var.M > 0) {
                    nm.F3(3.0f, v61Var, null);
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
                eVar.getConnectionsManager().sendRequest(tLMethod, new kpa(undoView, (byte) 17), 2);
                return;
            case 11:
                o5f o5fVar = (o5f) this.b;
                File file = (File) this.c;
                Activity X = nm.X(o5fVar.getContext());
                if (X != null) {
                    nm.w2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    o5fVar.dismiss();
                    return;
                }
                return;
            case 12:
                u6f u6fVar = (u6f) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = u6fVar.a2;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    u6fVar.g2.remove(l);
                }
                u6fVar.U0();
                u6fVar.T1.b(true, hashSet, new o6f(u6fVar, (byte) 5), null);
                u6fVar.c1(true, true);
                u6fVar.V0();
                return;
            case 13:
                final u6f u6fVar2 = (u6f) this.b;
                final qzc qzcVar = (qzc) this.c;
                g16 I = g16.I(u6fVar2.c, u6fVar2.K0, (View) view.getParent());
                I.b(2131232613, ki6.M0(2131745157, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        qzc qzcVar2 = qzcVar;
                        u6f u6fVar3 = u6fVar2;
                        switch (b) {
                            case 0:
                                if (qzcVar2 != null) {
                                    e eVar2 = u6fVar3.q1;
                                    if (eVar2 == null) {
                                        e T = LaunchActivity.T();
                                        ?? obj2 = new Object();
                                        obj2.a = true;
                                        if (T != 0) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("user_id", qzcVar2.id);
                                            T.showAsSheet(new yv1(bundle), obj2);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("user_id", qzcVar2.id);
                                    eVar2.presentFragment(new yv1(bundle2));
                                    return;
                                }
                                return;
                            default:
                                if (qzcVar2 != null) {
                                    e eVar3 = u6fVar3.q1;
                                    if (eVar3 == null) {
                                        e T2 = LaunchActivity.T();
                                        if (T2 != 0) {
                                            ?? obj3 = new Object();
                                            obj3.a = true;
                                            Bundle bundle3 = new Bundle();
                                            bundle3.putLong("user_id", qzcVar2.id);
                                            T2.showAsSheet(new ProfileActivity(bundle3, null), obj3);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("user_id", qzcVar2.id);
                                    eVar3.presentFragment(new ProfileActivity(bundle4, null));
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                I.b(2131232281, ki6.M0(2131747351, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        qzc qzcVar2 = qzcVar;
                        u6f u6fVar3 = u6fVar2;
                        switch (b) {
                            case 0:
                                if (qzcVar2 != null) {
                                    e eVar2 = u6fVar3.q1;
                                    if (eVar2 == null) {
                                        e T = LaunchActivity.T();
                                        ?? obj2 = new Object();
                                        obj2.a = true;
                                        if (T != 0) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("user_id", qzcVar2.id);
                                            T.showAsSheet(new yv1(bundle), obj2);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("user_id", qzcVar2.id);
                                    eVar2.presentFragment(new yv1(bundle2));
                                    return;
                                }
                                return;
                            default:
                                if (qzcVar2 != null) {
                                    e eVar3 = u6fVar3.q1;
                                    if (eVar3 == null) {
                                        e T2 = LaunchActivity.T();
                                        if (T2 != 0) {
                                            ?? obj3 = new Object();
                                            obj3.a = true;
                                            Bundle bundle3 = new Bundle();
                                            bundle3.putLong("user_id", qzcVar2.id);
                                            T2.showAsSheet(new ProfileActivity(bundle3, null), obj3);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("user_id", qzcVar2.id);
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
                ((VideoAds) this.b).lambda$show$18((bpc) this.c, view);
                return;
            case 16:
                lhf lhfVar = (lhf) this.b;
                Activity activity = (Activity) this.c;
                u6f u6fVar3 = lhfVar.Q;
                if (u6fVar3 != null) {
                    u6fVar3.dismiss();
                    lhfVar.Q = null;
                }
                u6f u6fVar4 = new u6f(activity, lhfVar.a, new w73());
                qzc qzcVar2 = lhfVar.c;
                if (qzcVar2 != null) {
                    j = qzcVar2.id;
                } else {
                    j = 0;
                }
                qzc qzcVar3 = lhfVar.d;
                if (qzcVar3 != null) {
                    j2 = qzcVar3.id;
                }
                long[] jArr = {j, j2};
                for (int i3 = 0; i3 < 2; i3++) {
                    u6fVar4.r2.add(Long.valueOf(jArr[i3]));
                }
                u6fVar4.b1(false, true);
                u6fVar4.s2 = new lr0((byte) 4);
                lhfVar.Q = u6fVar4;
                u6fVar4.show();
                return;
            case 17:
                boolean[] zArr2 = (boolean[]) this.b;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                ((ni2) this.c).c(z, true);
                return;
            case 18:
                eif eifVar = (eif) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (!a.x) {
                        lhf.n((Activity) context2, eifVar.Q);
                        return;
                    }
                    Intent intent = new Intent(context2, LaunchActivity.class);
                    intent.setAction("voip");
                    context2.startActivity(intent);
                    return;
                }
                return;
            case 19:
                zmf zmfVar = (zmf) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e T = LaunchActivity.T();
                if (T != null) {
                    zmfVar.dismiss();
                    wrf wrfVar = new wrf();
                    wrfVar.v0(nftitem);
                    T.presentFragment(wrfVar);
                    return;
                }
                return;
            case 20:
                ((vh2) this.b).run();
                ((fs7[]) this.c)[0].dismiss();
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
                ((dsf) this.b).r0((Context) this.c);
                return;
            case 23:
                ((dz0) this.b).dismiss();
                ((kmf) this.c).run();
                return;
            case 24:
                ((dz0) this.b).dismiss();
                ((kmf) this.c).run();
                return;
            default:
                v61 v61Var2 = (v61) this.b;
                int[] iArr = (int[]) this.c;
                if (!v61Var2.U && (un2Var = cuf.d) != null) {
                    v61Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] l2 = un2Var.l();
                        h4g h4gVar = new hf4(applicationContext, s75.c).i;
                        u2h u2hVar = new u2h(h4gVar, (String) un2Var.e, "/tg-wear-auth/answer", l2);
                        h4gVar.b.d(0, u2hVar);
                        peg.a(u2hVar, g8h.e).addOnSuccessListener(new bd8(un2Var, v61Var2, iArr, (byte) 25)).addOnFailureListener(new auf(v61Var2, (byte) 0));
                        return;
                    } catch (Exception e) {
                        tg4.g(e, true);
                        v61Var2.setLoading(false);
                        return;
                    }
                }
                return;
        }
    }
}
