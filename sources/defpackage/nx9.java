package defpackage;

import android.graphics.Point;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class nx9 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public nx9(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        ecf ecfVar = (ecf) this.c;
        long j = this.b;
        acf acfVar = (acf) this.d;
        synchronized (ecfVar) {
            ArrayList arrayList = (ArrayList) ecfVar.R.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(acfVar);
                if (arrayList.isEmpty()) {
                    ecfVar.R.remove(Long.valueOf(j));
                }
            }
        }
        zfe zfeVar = new zfe();
        zfeVar.flags |= 1;
        zfeVar.peer = ecfVar.getMessagesController().n1(j);
        zfeVar.id = acfVar.b;
        if (ecfVar.x.contains(Long.valueOf(j))) {
            zfeVar.ref = "news";
        }
        zfeVar.to_lang = ecf.J(acfVar.d);
        int sendRequest = ecfVar.getConnectionsManager().sendRequest(zfeVar, new ec7(ecfVar, acfVar, j, (byte) 20));
        synchronized (ecfVar) {
            acfVar.f = sendRequest;
        }
    }

    private final void b() {
        int size;
        ecf ecfVar = (ecf) this.c;
        long j = this.b;
        zbf zbfVar = (zbf) this.d;
        synchronized (ecfVar) {
            ArrayList arrayList = (ArrayList) ecfVar.J.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(zbfVar);
                if (arrayList.isEmpty()) {
                    ecfVar.J.remove(Long.valueOf(j));
                }
            }
        }
        age ageVar = new age();
        ageVar.flags |= 2;
        ArrayList arrayList2 = zbfVar.c;
        int size2 = arrayList2.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            Pair pair = (Pair) obj;
            ccf ccfVar = (ccf) pair.first;
            ccf ccfVar2 = (ccf) pair.second;
            TLRPC.TL_textWithEntities tL_textWithEntities = ccfVar.a;
            if (tL_textWithEntities != null && (ccfVar2 == null || ccfVar2.a == null)) {
                ageVar.text.add(tL_textWithEntities);
            }
            int size3 = ccfVar.b.size();
            if (ccfVar2 == null) {
                size = 0;
            } else {
                size = ccfVar2.b.size();
            }
            if (size3 != size) {
                ArrayList arrayList3 = ccfVar.b;
                int size4 = arrayList3.size();
                int i2 = 0;
                while (i2 < size4) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    ageVar.text.add(((toc) obj2).text);
                }
            }
            TLRPC.TL_textWithEntities tL_textWithEntities2 = ccfVar.c;
            if (tL_textWithEntities2 != null && (ccfVar2 == null || ccfVar2.c == null)) {
                ageVar.text.add(tL_textWithEntities2);
            }
        }
        if (ecfVar.x.contains(Long.valueOf(j))) {
            ageVar.ref = "news";
        }
        ageVar.to_lang = ecf.J(zbfVar.e);
        int sendRequest = ecfVar.getConnectionsManager().sendRequest(ageVar, new ec7(ecfVar, zbfVar, j, (byte) 21));
        synchronized (ecfVar) {
            zbfVar.h = sendRequest;
        }
    }

    @Override
    public final void run() {
        boolean z;
        long j;
        int i = 0;
        switch (this.a) {
            case 0:
                px9 px9Var = (px9) this.c;
                TLObject tLObject = (TLObject) this.d;
                long j2 = this.b;
                bm6 bm6Var = px9Var.p;
                int i2 = px9Var.a;
                if (tLObject instanceof pnd) {
                    pnd pndVar = (pnd) tLObject;
                    int size = pndVar.messages.size();
                    if (pndVar instanceof tnd) {
                        size = ((tnd) pndVar).count;
                    }
                    gg7.w1(i2).o4(pndVar.users, false);
                    gg7.w1(i2).h4(pndVar.chats, false);
                    wi7.c0(i2).s1(pndVar.users, pndVar.chats, true, true);
                    if (size > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (size > 0) {
                        if (!px9Var.q(size, j2, true)) {
                            if (!pndVar.messages.isEmpty()) {
                                ox9 a = ox9.a(i2, pndVar.messages.get(0));
                                a.e = size;
                                a.i = true;
                                px9Var.c.add(a);
                                px9Var.k();
                            }
                        } else {
                            px9Var.k();
                        }
                    }
                    ArrayList arrayList = (ArrayList) bm6Var.f(j2);
                    bm6Var.l(j2);
                    if (arrayList != null) {
                        while (i < arrayList.size()) {
                            ((yjf) arrayList.get(i)).a(Boolean.valueOf(z));
                            i++;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ((tla) this.c).k1.presentFragment(wu1.qa(((z77) this.d).j1(), this.b));
                return;
            case 2:
                zxa zxaVar = (zxa) this.c;
                long j3 = this.b;
                ((t11) this.d).c(false);
                zxaVar.A2((int) j3, zxaVar.getContext(), true);
                return;
            case 3:
                zxa zxaVar2 = (zxa) this.c;
                long j4 = this.b;
                Runnable runnable = (Runnable) this.d;
                zxaVar2.A2((int) j4, zxaVar2.getContext(), true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 4:
                long j5 = this.b;
                glb glbVar = (glb) this.d;
                sy0 sy0Var = ((sy0[]) this.c)[0];
                if (sy0Var != null) {
                    sy0Var.dismiss();
                }
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(wu1.qa(glbVar.giveaway_msg_id, j5));
                    return;
                }
                return;
            case 5:
                ((l5b) this.c).L1((pmd) this.d, this.b);
                return;
            case 6:
                t8b t8bVar = (t8b) this.c;
                long j6 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                int i3 = t8bVar.a;
                t8bVar.C.remove(Long.valueOf(j6));
                if (tLObject2 != null) {
                    htd htdVar = (htd) tLObject2;
                    gg7.w1(i3).o4(htdVar.users, false);
                    s8d b2 = gg7.w1(i3).b2(Long.valueOf(j6));
                    qnc qncVar = htdVar.stories;
                    t8bVar.i.k(nth.n(qncVar.peer), qncVar);
                    if (b2 != null && (t8bVar.N(b2) || b2.self)) {
                        t8bVar.f(qncVar);
                        e9b e9bVar = t8bVar.k;
                        e9bVar.b.a.b(new d9b(e9bVar, qncVar, (byte) 1));
                    }
                    StringBuilder o = qp8.o(j6, "StoriesController processAllStoriesResponse dialogId=", " overwrite stories ");
                    o.append(htdVar.stories.stories.size());
                    qe4.b(o.toString());
                    ws7.f(i3).k(334, new Object[0]);
                    return;
                }
                return;
            case 7:
                s8b s8bVar = (s8b) this.c;
                long j7 = this.b;
                e0d e0dVar = (e0d) this.d;
                t8b t8bVar2 = s8bVar.Q;
                at3 at3Var = t8bVar2.w;
                s8bVar.d = true;
                bbb bbbVar = s8bVar.c;
                if (bbbVar.w) {
                    at3Var.b(bbbVar);
                }
                bbbVar.w = false;
                bbbVar.x = null;
                if (!bbbVar.b0) {
                    ArrayList arrayList2 = at3Var.b;
                    if (!bbbVar.u && e0dVar.media != null) {
                        ArrayList arrayList3 = new ArrayList();
                        int size2 = arrayList2.size();
                        int i4 = 0;
                        while (i4 < size2) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            bbb bbbVar2 = (bbb) obj;
                            if (bbbVar2.g && bbbVar2.f == e0dVar.id) {
                                arrayList3.add(bbbVar2);
                            }
                        }
                        at3Var.c(arrayList3);
                        at3Var.e(bbbVar);
                        bbbVar.b = Utilities.b.nextLong();
                        zs3 zs3Var = new zs3(bbbVar);
                        bbbVar.g = true;
                        zs3Var.G = true;
                        bbbVar.e = j7;
                        zs3Var.I = j7;
                        int i5 = e0dVar.id;
                        bbbVar.f = i5;
                        zs3Var.H = i5;
                        long j8 = e0dVar.expire_date * 1000;
                        bbbVar.J = j8;
                        zs3Var.L = j8;
                        mfc mfcVar = e0dVar.media;
                        TLRPC.Document document = mfcVar.document;
                        if (document != null) {
                            long j9 = document.id;
                            bbbVar.H = j9;
                            zs3Var.J = j9;
                        } else {
                            TLRPC.Photo photo = mfcVar.photo;
                            if (photo != null) {
                                long j10 = photo.id;
                                bbbVar.I = j10;
                                zs3Var.K = j10;
                            }
                        }
                        arrayList2.remove(bbbVar);
                        arrayList2.add(0, bbbVar);
                        at3Var.a(zs3Var);
                    }
                }
                if (!s8bVar.b) {
                    t8bVar2.R = false;
                    t8bVar2.S = null;
                    return;
                }
                return;
            case 8:
                ((e9b) this.c).l(this.b, (e0d) this.d);
                return;
            case 9:
                ArrayList arrayList4 = (ArrayList) this.d;
                long j11 = this.b;
                wi7 wi7Var = ((e9b) this.c).b;
                SQLiteDatabase sQLiteDatabase = wi7Var.b;
                try {
                    String join = TextUtils.join(", ", arrayList4);
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j11 + " AND story_id IN (" + join + ")").stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    wi7Var.p(th, true);
                    return;
                }
            case 10:
                long j12 = this.b;
                ((View) this.d).invalidate();
                gg7.w1(((pe) this.c).b).S1().g0(j12, false);
                return;
            case 11:
                ((ncb) this.c).e(this.b, ((lqb) this.d).participants);
                return;
            case 12:
                r5f r5fVar = (r5f) this.c;
                long j13 = this.b;
                TLObject tLObject3 = (TLObject) this.d;
                r5fVar.n.delete(j13);
                if (tLObject3 instanceof bnd) {
                    ArrayList<Long> arrayList5 = ((bnd) tLObject3).top_icons;
                    if (arrayList5 == null) {
                        arrayList5 = new ArrayList<>();
                    }
                    r5fVar.f.k(j13, arrayList5);
                    r5fVar.h.put(j13, System.currentTimeMillis());
                    r5fVar.getNotificationCenter().k(329, Long.valueOf(j13), Boolean.FALSE);
                    return;
                }
                return;
            case 13:
                r5f r5fVar2 = (r5f) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                long j14 = this.b;
                bm6 bm6Var2 = r5fVar2.e;
                ArrayList arrayList7 = null;
                boolean z2 = false;
                while (i < arrayList6.size()) {
                    fyb fybVar = (fyb) arrayList6.get(i);
                    bm6 bm6Var3 = (bm6) r5fVar2.b.f(j14);
                    if (bm6Var3 != null) {
                        fyb fybVar2 = (fyb) bm6Var3.f(fybVar.id);
                        if (fybVar2 != null && fybVar.top_message != -1 && fybVar.topMessage != null) {
                            bm6Var2.l(r5f.q(fybVar2.top_message, j14));
                            fac facVar = fybVar.topMessage;
                            int i6 = facVar.id;
                            fybVar2.top_message = i6;
                            fybVar2.topMessage = facVar;
                            fybVar2.groupedMessages = fybVar.groupedMessages;
                            bm6Var2.k(r5f.q(i6, j14), fybVar2);
                            z2 = true;
                        } else if (fybVar.top_message == -1 || fybVar.topMessage == null) {
                            if (arrayList7 == null) {
                                arrayList7 = new ArrayList();
                            }
                            arrayList7.add(fybVar);
                        }
                    }
                    i++;
                }
                if (z2) {
                    r5fVar2.z(j14, true);
                }
                if (arrayList7 != null) {
                    r5fVar2.w(j14, arrayList7, null);
                    return;
                }
                return;
            case 14:
                r5f r5fVar3 = (r5f) this.c;
                long j15 = this.b;
                mod modVar = (mod) this.d;
                r5fVar3.c.put(j15, 0);
                ArrayList m = r5fVar3.m(j15);
                if (m != null) {
                    j = m.size();
                } else {
                    j = 0;
                }
                if (j >= modVar.count) {
                    r5fVar3.d.put(j15, 1);
                    r5fVar3.getUserConfig().j().edit().putBoolean("topics_end_reached_" + j15, true).apply();
                }
                r5fVar3.getNotificationCenter().k(329, Long.valueOf(j15), Boolean.FALSE);
                return;
            case 15:
                a();
                return;
            case 16:
                b();
                return;
            case 17:
                ((VideoCapturerDevice) this.c).lambda$init$5(this.b, (String) this.d);
                return;
            case 18:
                ((VideoCapturerDevice) this.c).lambda$init$2(this.b, (Point) this.d);
                return;
            case 19:
                ((VideoFramesRewinder) this.c).lambda$new$1((ArrayList) this.d, this.b);
                return;
            case 20:
                Object obj2 = this.d;
                long j16 = this.b;
                String str = pjf.a;
                e84 e84Var = ((y74) ((nof) ((xc9) this.c).c)).a;
                ua3 ua3Var = e84Var.s;
                cl U = ua3Var.U();
                ua3Var.V(U, 26, new y72(U, obj2, j16));
                if (e84Var.T == obj2) {
                    e84Var.m.e(26, new lq3((byte) 23));
                    return;
                }
                return;
            default:
                r7g r7gVar = (r7g) this.c;
                q7g q7gVar = (q7g) this.d;
                long j17 = this.b;
                if (((q7g) r7gVar.b) == q7gVar) {
                    o7g o7gVar = (o7g) r7gVar.d;
                    if (o7gVar != null) {
                        pm.r(o7gVar);
                        r7gVar.d = null;
                    }
                    synchronized (v7g.y) {
                        v7g v7gVar = v7g.A;
                        if (v7gVar != null) {
                            v7gVar.q();
                            v7g.A = null;
                        }
                    }
                    r7gVar.b = null;
                    q7gVar.c.run(j17);
                    r7gVar.P();
                    return;
                }
                return;
        }
    }

    public nx9(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
