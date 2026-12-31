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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class kpe implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public kpe(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onClick(View view) {
        long j;
        hm2 hm2Var;
        long j2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((ol3) this.b).a((iqb) this.c);
                return;
            case 1:
                pm.g((CharSequence) this.b);
                ((jua) this.c).run();
                return;
            case 2:
                boolean[] zArr = (boolean[]) this.c;
                ((sy0) this.b).dismiss();
                if (!zArr[0]) {
                    gg7.g1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    return;
                }
                return;
            case 3:
                uxe uxeVar = (uxe) this.b;
                Context context = (Context) this.c;
                if (uxeVar.getParentActivity() != null) {
                    jt2 jt2Var = new jt2(uxeVar.getParentActivity(), (wue) null);
                    ((sy0) jt2Var.b).x0 = false;
                    LinearLayout j3 = dd8.j(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(rf6.M0(2131752035, null));
                    of4.x(textView, ave.d5, null, 1, 20.0f);
                    j3.addView(textView, g2i.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new n42((byte) 26));
                    ((sy0) jt2Var.b).Q = j3;
                    ArrayList arrayList = new ArrayList();
                    int size = ave.F.size();
                    while (i < size) {
                        zue zueVar = (zue) ave.F.get(i);
                        c1d c1dVar = zueVar.J;
                        if (c1dVar == null || c1dVar.document != null) {
                            arrayList.add(zueVar);
                        }
                        i++;
                    }
                    ove oveVar = new ove(context, uxeVar, arrayList, new ArrayList(), jt2Var);
                    j3.addView(oveVar, g2i.k(0.0f, 7.0f, 0.0f, 1.0f, -1, 148));
                    oveVar.J1(uxeVar.fragmentView.getMeasuredWidth());
                    uxeVar.showDialog((sy0) jt2Var.b);
                    return;
                }
                return;
            case 4:
                ((b7f) this.b).d();
                wu1 wu1Var = ((gr1) this.c).a;
                y4f m0 = y4f.m0(-wu1Var.q6, 0L);
                m0.H = wu1Var;
                wu1Var.presentFragment(m0);
                return;
            case 5:
                zaf zafVar = (zaf) this.b;
                zafVar.e2 = false;
                zafVar.O0();
                ((kgf) this.c).O(true);
                zafVar.y0();
                return;
            case 6:
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = ((uaf) this.b).s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(t43.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 7:
                ((hcf) this.b).k0((String) this.c);
                return;
            case 8:
                k61 k61Var = (k61) this.b;
                sy0 sy0Var = (sy0) this.c;
                if (k61Var.M > 0) {
                    pm.F3(3.0f, k61Var, null);
                    dy0.APP_ERROR.a();
                    return;
                }
                sy0Var.dismiss();
                return;
            case 9:
                UndoView undoView = (UndoView) this.b;
                fac facVar = (fac) this.c;
                int i2 = UndoView.m0;
                undoView.d(true, 1);
                ?? tLMethod = new TLMethod();
                tLMethod.msg_id = facVar.id;
                e eVar = undoView.s;
                tLMethod.peer = eVar.getMessagesController().p1(facVar.peer_id);
                eVar.getConnectionsManager().sendRequest(tLMethod, new oka(undoView, (byte) 17), 2);
                return;
            case 10:
                khf khfVar = (khf) this.b;
                File file = (File) this.c;
                Activity X = pm.X(khfVar.getContext());
                if (X != null) {
                    pm.w2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    khfVar.dismiss();
                    return;
                }
                return;
            case 11:
                qif qifVar = (qif) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = qifVar.a2;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    qifVar.g2.remove(l);
                }
                qifVar.U0();
                qifVar.T1.b(true, hashSet, new jif(qifVar, (byte) 5), null);
                qifVar.c1(true, true);
                qifVar.V0();
                return;
            case 12:
                final qif qifVar2 = (qif) this.b;
                final s8d s8dVar = (s8d) this.c;
                wx5 I = wx5.I(qifVar2.c, qifVar2.K0, (View) view.getParent());
                I.b(2131232613, rf6.M0(2131745124, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        s8d s8dVar2 = s8dVar;
                        qif qifVar3 = qifVar2;
                        switch (b) {
                            case 0:
                                if (s8dVar2 != null) {
                                    e eVar2 = qifVar3.q1;
                                    if (eVar2 == null) {
                                        e T = LaunchActivity.T();
                                        ?? obj2 = new Object();
                                        obj2.a = true;
                                        if (T != 0) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("user_id", s8dVar2.id);
                                            T.showAsSheet(new wu1(bundle), obj2);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("user_id", s8dVar2.id);
                                    eVar2.presentFragment(new wu1(bundle2));
                                    return;
                                }
                                return;
                            default:
                                if (s8dVar2 != null) {
                                    e eVar3 = qifVar3.q1;
                                    if (eVar3 == null) {
                                        e T2 = LaunchActivity.T();
                                        if (T2 != 0) {
                                            ?? obj3 = new Object();
                                            obj3.a = true;
                                            Bundle bundle3 = new Bundle();
                                            bundle3.putLong("user_id", s8dVar2.id);
                                            T2.showAsSheet(new ProfileActivity(bundle3, null), obj3);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("user_id", s8dVar2.id);
                                    eVar3.presentFragment(new ProfileActivity(bundle4, null));
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                I.b(2131232281, rf6.M0(2131747318, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        s8d s8dVar2 = s8dVar;
                        qif qifVar3 = qifVar2;
                        switch (b) {
                            case 0:
                                if (s8dVar2 != null) {
                                    e eVar2 = qifVar3.q1;
                                    if (eVar2 == null) {
                                        e T = LaunchActivity.T();
                                        ?? obj2 = new Object();
                                        obj2.a = true;
                                        if (T != 0) {
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("user_id", s8dVar2.id);
                                            T.showAsSheet(new wu1(bundle), obj2);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("user_id", s8dVar2.id);
                                    eVar2.presentFragment(new wu1(bundle2));
                                    return;
                                }
                                return;
                            default:
                                if (s8dVar2 != null) {
                                    e eVar3 = qifVar3.q1;
                                    if (eVar3 == null) {
                                        e T2 = LaunchActivity.T();
                                        if (T2 != 0) {
                                            ?? obj3 = new Object();
                                            obj3.a = true;
                                            Bundle bundle3 = new Bundle();
                                            bundle3.putLong("user_id", s8dVar2.id);
                                            T2.showAsSheet(new ProfileActivity(bundle3, null), obj3);
                                            return;
                                        }
                                        return;
                                    }
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("user_id", s8dVar2.id);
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
                ((VideoAds) this.b).lambda$show$18((cwc) this.c, view);
                return;
            case 14:
                ((VideoAds) this.b).lambda$show$2((VideoAds.CloseDrawable) this.c, view);
                return;
            case 15:
                ((kf8) ((rlf) this.b).g).a((String) this.c);
                return;
            case 16:
                mtf mtfVar = (mtf) this.b;
                Activity activity = (Activity) this.c;
                qif qifVar3 = mtfVar.Q;
                if (qifVar3 != null) {
                    qifVar3.dismiss();
                    mtfVar.Q = null;
                }
                qif qifVar4 = new qif(activity, mtfVar.a, new i63());
                s8d s8dVar2 = mtfVar.c;
                if (s8dVar2 != null) {
                    j = s8dVar2.id;
                } else {
                    j = 0;
                }
                s8d s8dVar3 = mtfVar.d;
                if (s8dVar3 != null) {
                    j2 = s8dVar3.id;
                }
                long[] jArr = {j, j2};
                for (int i3 = 0; i3 < 2; i3++) {
                    qifVar4.r2.add(Long.valueOf(jArr[i3]));
                }
                qifVar4.b1(false, true);
                qifVar4.s2 = new dr0((byte) 4);
                mtfVar.Q = qifVar4;
                qifVar4.show();
                return;
            case 17:
                boolean[] zArr2 = (boolean[]) this.b;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                ((bh2) this.c).c(z, true);
                return;
            case 18:
                duf dufVar = (duf) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (!a.x) {
                        mtf.n((Activity) context2, dufVar.Q);
                        return;
                    }
                    Intent intent = new Intent(context2, LaunchActivity.class);
                    intent.setAction("voip");
                    context2.startActivity(intent);
                    return;
                }
                return;
            case 19:
                x71 x71Var = (x71) this.b;
                wud wudVar = (wud) this.c;
                e T = LaunchActivity.T();
                if (T != null) {
                    x71Var.dismiss();
                    m3g m3gVar = new m3g();
                    m3gVar.u0(wudVar);
                    T.presentFragment(m3gVar);
                    return;
                }
                return;
            case 20:
                ((jg2) this.b).run();
                ((ep7[]) this.c)[0].dismiss();
                return;
            case 21:
                bh2 bh2Var = (bh2) this.b;
                TextView textView2 = (TextView) this.c;
                bh2Var.c(!bh2Var.b(), true);
                if (!bh2Var.b()) {
                    i = 8;
                }
                textView2.setVisibility(i);
                return;
            case 22:
                ((t3g) this.b).q0((Context) this.c);
                return;
            case 23:
                ((sy0) this.b).dismiss();
                ((hyf) this.c).run();
                return;
            case 24:
                ((sy0) this.b).dismiss();
                ((hyf) this.c).run();
                return;
            default:
                k61 k61Var2 = (k61) this.b;
                int[] iArr = (int[]) this.c;
                if (!k61Var2.U && (hm2Var = s5g.d) != null) {
                    k61Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] m = hm2Var.m();
                        rfg rfgVar = new fd4(applicationContext, y45.c).i;
                        ceh cehVar = new ceh(rfgVar, (String) hm2Var.e, "/tg-wear-auth/answer", m);
                        rfgVar.b.d(0, cehVar);
                        zpg.a(cehVar, ojh.f).addOnSuccessListener(new da8(hm2Var, k61Var2, iArr, (byte) 25)).addOnFailureListener(new q5g(k61Var2, (byte) 0));
                        return;
                    } catch (Exception e) {
                        qe4.g(e, true);
                        k61Var2.setLoading(false);
                        return;
                    }
                }
                return;
        }
    }
}
