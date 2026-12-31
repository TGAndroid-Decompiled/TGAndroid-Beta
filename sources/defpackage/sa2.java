package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.SpannableString;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLObject;
public final class sa2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public sa2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        y56 y56Var = (y56) this.b;
        x19 x19Var = (x19) this.c;
        synchronized (y56Var) {
            if (y56Var.b == null) {
                y56Var.a.add(x19Var);
            } else {
                y56Var.b.add(x19Var.get());
            }
        }
    }

    @Override
    public final void run() {
        lf3 lf3Var;
        e4g e4gVar = null;
        switch (this.a) {
            case 0:
                wa2 wa2Var = (wa2) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject instanceof vld) {
                    vld vldVar = (vld) tLObject;
                    wa2Var.getMessagesController().h4(vldVar.chats, false);
                    ArrayList<iqb> arrayList = vldVar.chats;
                    wa2Var.w = arrayList;
                    Iterator<iqb> it = arrayList.iterator();
                    while (it.hasNext()) {
                        iqb next = it.next();
                        if (gd2.c0(next) || gd2.p0(next)) {
                            it.remove();
                        }
                    }
                }
                wa2Var.x = false;
                wa2Var.y = true;
                wa2Var.n0();
                return;
            case 1:
                ((wa2) ((st) ((ea2) this.b).H).e).S = false;
                ((zz5) this.c).run();
                return;
            case 2:
                ((wa2) ((st) ((ea2) this.b).H).e).T = false;
                ((yz5) this.c).run();
                return;
            case 3:
                wa2 wa2Var2 = (wa2) ((st) ((ea2) this.b).H).e;
                wa2Var2.S = false;
                wa2Var2.T = false;
                ((Runnable) this.c).run();
                return;
            case 4:
                ea2 ea2Var = (ea2) this.b;
                ((iqb) this.c).join_request = true;
                ea2Var.h = true;
                ea2Var.c.setChecked(true);
                return;
            case 5:
                hc2 hc2Var = (hc2) this.b;
                z77 z77Var = (z77) this.c;
                if (hc2Var.W5 == z77Var && hc2Var.J8 && hc2Var.Eb != null) {
                    if (((zj8) ek8.b.get(Long.valueOf(z77Var.I0().id))) != null) {
                        hc2Var.O8 = hc2Var.N8;
                        hc2Var.M8 = true;
                        hc2Var.Eb.m1(hc2Var, false);
                        return;
                    }
                    hc2Var.Eb.E0(hc2Var, false);
                    return;
                }
                return;
            case 6:
                ((hc2) this.b).T0.draw((Canvas) this.c);
                return;
            case 7:
                ((hc2) this.b).post(new pb2((hc2) this.c, (byte) 8));
                return;
            case 8:
                ((wu1) ((sq) this.b).a).getMessagesController().S1().k.j((ArrayList) this.c);
                return;
            case 9:
                ((we2) ((uh2) this.b).c).H0((ArrayList) this.c);
                return;
            case 10:
                ((we2) ((e17) this.b).c).H0((ArrayList) this.c);
                return;
            case 11:
                ((ResultCallback) this.b).onError((jxb) this.c);
                return;
            case 12:
                ((e17) this.b).onError((jxb) this.c);
                return;
            case 13:
                ff2 ff2Var = ((gf2) this.b).f;
                ff2Var.b = System.currentTimeMillis();
                ff2Var.c = true;
                ((e17) this.c).onComplete(null);
                return;
            case 14:
                wu0 wu0Var = (wu0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    e4gVar = new e4g(bitmap, 0, null);
                }
                wu0Var.a(e4gVar);
                return;
            case 15:
                ((ig2) this.b).getMessagesController().h3(0, ((g8d) this.c).chats.get(0).id, true);
                return;
            case 16:
                s8d s8dVar = (s8d) this.c;
                ig2 ig2Var = ((zf2) this.b).a;
                if (j41.a(ig2Var)) {
                    j41.C(s8dVar.first_name, ig2Var).j();
                    return;
                }
                return;
            case 17:
                mg2 mg2Var = (mg2) this.b;
                e51.a(mg2Var.a).b();
                ((uh7) this.c).run();
                mg2Var.dismiss();
                return;
            case 18:
                ((vg2) this.b).j0((TLObject) this.c);
                return;
            case 19:
                kj2 kj2Var = (kj2) this.b;
                View view = (View) this.c;
                jj2 jj2Var = (jj2) kj2Var.d;
                if ((kj2Var.a & 2) != 0) {
                    boolean N0 = jj2Var.N0(view, kj2Var.b, kj2Var.c);
                    int i = kj2Var.a;
                    if (N0) {
                        kj2Var.a = i & (-3);
                        kj2Var.e = null;
                        view.performHapticFeedback(0);
                        kj2Var.a = (kj2Var.a | 4) & (-11);
                        kj2Var.e = null;
                        return;
                    }
                    kj2Var.a = i | 8;
                    return;
                }
                return;
            case 20:
                ((hp2) this.b).a((SpannableString) this.c);
                return;
            case 21:
                ro2 ro2Var = (ro2) this.b;
                ro2Var.getClass();
                ro2Var.presentFragment(wu1.ra(((lo2) this.c).b.id));
                return;
            case 22:
                ((fp2) this.b).s1.presentFragment(wu1.ra(((lo2) this.c).b.id));
                return;
            case 23:
                c08 c08Var = (c08) this.b;
                x19 x19Var = (x19) this.c;
                if (c08Var.b == c08.d) {
                    synchronized (c08Var) {
                        lf3Var = c08Var.a;
                        c08Var.a = null;
                        c08Var.b = x19Var;
                    }
                    lf3Var.g(x19Var);
                    return;
                }
                une.b("provide() can be called only once.");
                return;
            case 24:
                a();
                return;
            case 25:
                ((ConferenceCall) this.b).lambda$processUpdates$4((g8d) this.c);
                return;
            case 26:
                ((oh2) this.b).p((et2) this.c);
                return;
            case 27:
                ((uv2) this.b).j(((Long) this.c).longValue());
                return;
            case 28:
                uv2 uv2Var = (uv2) this.b;
                for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
                    s8d s8dVar2 = (s8d) entry.getKey();
                    jub jubVar = (jub) entry.getValue();
                    s8dVar2.contact = true;
                    uv2Var.i0.add(jubVar);
                    uv2Var.j0.put(Long.valueOf(s8dVar2.id), jubVar);
                }
                uv2Var.d(true);
                ws7 notificationCenter = uv2Var.getNotificationCenter();
                int i2 = gg7.A5;
                notificationCenter.k(2, 1);
                uv2Var.getNotificationCenter().k(25, new Object[0]);
                return;
            default:
                uv2 uv2Var2 = (uv2) this.b;
                SparseArray sparseArray = (SparseArray) this.c;
                if (!uv2Var2.s) {
                    uv2Var2.s = true;
                    HashMap hashMap = new HashMap();
                    HashMap H = uv2Var2.H();
                    HashMap hashMap2 = new HashMap();
                    for (Map.Entry entry2 : H.entrySet()) {
                        rv2 rv2Var = (rv2) entry2.getValue();
                        for (int i3 = 0; i3 < rv2Var.g.size(); i3++) {
                            hashMap2.put((String) rv2Var.g.get(i3), rv2Var.b);
                        }
                    }
                    for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                        rv2 rv2Var2 = (rv2) sparseArray.valueAt(i4);
                        int i5 = 0;
                        while (true) {
                            if (i5 >= rv2Var2.g.size()) {
                                break;
                            }
                            String str = (String) hashMap2.get((String) rv2Var2.g.get(i5));
                            if (str != null) {
                                rv2Var2.b = str;
                                hashMap.put(str, rv2Var2);
                            } else {
                                i5++;
                            }
                        }
                    }
                    if (n21.a) {
                        qe4.b("migrated contacts " + hashMap.size() + " of " + sparseArray.size());
                    }
                    uv2Var2.getMessagesStorage().f1(hashMap, true, false);
                    return;
                }
                return;
        }
    }
}
