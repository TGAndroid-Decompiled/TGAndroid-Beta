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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class eoa implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public eoa(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        i0f i0fVar = (i0f) this.c;
        long j = this.b;
        d0f d0fVar = (d0f) this.d;
        synchronized (i0fVar) {
            ArrayList arrayList = (ArrayList) i0fVar.N.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(d0fVar);
                if (arrayList.isEmpty()) {
                    i0fVar.N.remove(Long.valueOf(j));
                }
            }
        }
        b4e b4eVar = new b4e();
        b4eVar.flags |= 1;
        b4eVar.peer = i0fVar.getMessagesController().n1(j);
        b4eVar.id = d0fVar.b;
        if (i0fVar.x.contains(Long.valueOf(j))) {
            b4eVar.ref = "news";
        }
        b4eVar.to_lang = i0f.F(d0fVar.d);
        int sendRequest = i0fVar.getConnectionsManager().sendRequest(b4eVar, new xe7(i0fVar, d0fVar, j, (byte) 21));
        synchronized (i0fVar) {
            d0fVar.f = sendRequest;
        }
    }

    private final void b() {
        int size;
        i0f i0fVar = (i0f) this.c;
        long j = this.b;
        c0f c0fVar = (c0f) this.d;
        synchronized (i0fVar) {
            ArrayList arrayList = (ArrayList) i0fVar.J.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(c0fVar);
                if (arrayList.isEmpty()) {
                    i0fVar.J.remove(Long.valueOf(j));
                }
            }
        }
        c4e c4eVar = new c4e();
        c4eVar.flags |= 2;
        ArrayList arrayList2 = c0fVar.c;
        int size2 = arrayList2.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            Pair pair = (Pair) obj;
            f0f f0fVar = (f0f) pair.first;
            f0f f0fVar2 = (f0f) pair.second;
            TLRPC.TL_textWithEntities tL_textWithEntities = f0fVar.a;
            if (tL_textWithEntities != null && (f0fVar2 == null || f0fVar2.a == null)) {
                c4eVar.text.add(tL_textWithEntities);
            }
            int size3 = f0fVar.b.size();
            if (f0fVar2 == null) {
                size = 0;
            } else {
                size = f0fVar2.b.size();
            }
            if (size3 != size) {
                ArrayList arrayList3 = f0fVar.b;
                int size4 = arrayList3.size();
                int i2 = 0;
                while (i2 < size4) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    c4eVar.text.add(((TLRPC.PollAnswer) obj2).text);
                }
            }
            TLRPC.TL_textWithEntities tL_textWithEntities2 = f0fVar.c;
            if (tL_textWithEntities2 != null && (f0fVar2 == null || f0fVar2.c == null)) {
                c4eVar.text.add(tL_textWithEntities2);
            }
        }
        if (i0fVar.x.contains(Long.valueOf(j))) {
            c4eVar.ref = "news";
        }
        c4eVar.to_lang = i0f.F(c0fVar.e);
        int sendRequest = i0fVar.getConnectionsManager().sendRequest(c4eVar, new xe7(i0fVar, c0fVar, j, (byte) 20));
        synchronized (i0fVar) {
            c0fVar.h = sendRequest;
        }
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                ((uqa) this.c).k1.presentFragment(yv1.qa(((xa7) this.d).j1(), this.b));
                return;
            case 1:
                c3b c3bVar = (c3b) this.c;
                long j2 = this.b;
                ((d21) this.d).c(false);
                c3bVar.z2((int) j2, c3bVar.getContext(), true);
                return;
            case 2:
                c3b c3bVar2 = (c3b) this.c;
                long j3 = this.b;
                Runnable runnable = (Runnable) this.d;
                c3bVar2.z2((int) j3, c3bVar2.getContext(), true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                long j4 = this.b;
                TL_stories.Boost boost = (TL_stories.Boost) this.d;
                dz0 dz0Var = ((dz0[]) this.c)[0];
                if (dz0Var != null) {
                    dz0Var.dismiss();
                }
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(yv1.qa(boost.giveaway_msg_id, j4));
                    return;
                }
                return;
            case 4:
                ((tab) this.c).L1((obd) this.d, this.b);
                return;
            case 5:
                deb debVar = (deb) this.c;
                long j5 = this.b;
                TLObject tLObject = (TLObject) this.d;
                int i = debVar.a;
                debVar.C.remove(Long.valueOf(j5));
                if (tLObject != null) {
                    thd thdVar = (thd) tLObject;
                    gj7.w1(i).q4(thdVar.users, false);
                    qzc b2 = gj7.w1(i).b2(Long.valueOf(j5));
                    nic nicVar = thdVar.stories;
                    debVar.i.k(fj3.n(nicVar.peer), nicVar);
                    if (b2 != null && (debVar.N(b2) || b2.self)) {
                        debVar.f(nicVar);
                        peb pebVar = debVar.k;
                        pebVar.b.a.b(new neb(pebVar, nicVar, (byte) 1));
                    }
                    StringBuilder o = vs8.o(j5, "StoriesController processAllStoriesResponse dialogId=", " overwrite stories ");
                    o.append(thdVar.stories.stories.size());
                    tg4.b(o.toString());
                    yv7.f(i).k(334, new Object[0]);
                    return;
                }
                return;
            case 6:
                ceb cebVar = (ceb) this.c;
                long j6 = this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                deb debVar2 = cebVar.Q;
                pu3 pu3Var = debVar2.w;
                cebVar.d = true;
                kgb kgbVar = cebVar.c;
                if (kgbVar.w) {
                    pu3Var.b(kgbVar);
                }
                kgbVar.w = false;
                kgbVar.x = null;
                if (!kgbVar.b0) {
                    ArrayList arrayList = pu3Var.b;
                    if (!kgbVar.u && storyItem.media != null) {
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            kgb kgbVar2 = (kgb) obj;
                            if (kgbVar2.g && kgbVar2.f == storyItem.id) {
                                arrayList2.add(kgbVar2);
                            }
                        }
                        pu3Var.c(arrayList2);
                        pu3Var.e(kgbVar);
                        kgbVar.b = Utilities.b.nextLong();
                        ou3 ou3Var = new ou3(kgbVar);
                        kgbVar.g = true;
                        ou3Var.G = true;
                        kgbVar.e = j6;
                        ou3Var.I = j6;
                        int i3 = storyItem.id;
                        kgbVar.f = i3;
                        ou3Var.H = i3;
                        long j7 = storyItem.expire_date * 1000;
                        kgbVar.J = j7;
                        ou3Var.L = j7;
                        TLRPC.MessageMedia messageMedia = storyItem.media;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            long j8 = document.id;
                            kgbVar.H = j8;
                            ou3Var.J = j8;
                        } else {
                            TLRPC.Photo photo = messageMedia.photo;
                            if (photo != null) {
                                long j9 = photo.id;
                                kgbVar.I = j9;
                                ou3Var.K = j9;
                            }
                        }
                        arrayList.remove(kgbVar);
                        arrayList.add(0, kgbVar);
                        pu3Var.a(ou3Var);
                    }
                }
                if (!cebVar.b) {
                    debVar2.R = false;
                    debVar2.S = null;
                    return;
                }
                return;
            case 7:
                ((peb) this.c).l(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 8:
                ArrayList arrayList3 = (ArrayList) this.d;
                long j10 = this.b;
                xl7 xl7Var = ((peb) this.c).b;
                SQLiteDatabase sQLiteDatabase = xl7Var.b;
                try {
                    String join = TextUtils.join(", ", arrayList3);
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j10 + " AND story_id IN (" + join + ")").stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    xl7Var.p(th, true);
                    return;
                }
            case 9:
                long j11 = this.b;
                ((View) this.d).invalidate();
                gj7.w1(((seb) this.c).a).S1().g0(j11, false);
                return;
            case 10:
                ((xhb) this.c).e(this.b, ((vub) this.d).participants);
                return;
            case 11:
                tte tteVar = (tte) this.c;
                long j12 = this.b;
                jdd jddVar = (jdd) this.d;
                tteVar.c.put(j12, 0);
                ArrayList m = tteVar.m(j12);
                if (m != null) {
                    j = m.size();
                } else {
                    j = 0;
                }
                if (j >= jddVar.count) {
                    tteVar.d.put(j12, 1);
                    tteVar.getUserConfig().j().edit().putBoolean("topics_end_reached_" + j12, true).apply();
                }
                tteVar.getNotificationCenter().k(329, Long.valueOf(j12), Boolean.FALSE);
                return;
            case 12:
                tte tteVar2 = (tte) this.c;
                long j13 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                tteVar2.n.delete(j13);
                if (tLObject2 instanceof acd) {
                    ArrayList<Long> arrayList4 = ((acd) tLObject2).top_icons;
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList<>();
                    }
                    tteVar2.f.k(j13, arrayList4);
                    tteVar2.h.put(j13, System.currentTimeMillis());
                    tteVar2.getNotificationCenter().k(329, Long.valueOf(j13), Boolean.FALSE);
                    return;
                }
                return;
            case 13:
                tte tteVar3 = (tte) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                long j14 = this.b;
                xo6 xo6Var = tteVar3.e;
                ArrayList arrayList6 = null;
                boolean z = false;
                for (int i4 = 0; i4 < arrayList5.size(); i4++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList5.get(i4);
                    xo6 xo6Var2 = (xo6) tteVar3.b.f(j14);
                    if (xo6Var2 != null) {
                        TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) xo6Var2.f(tL_forumTopic.id);
                        if (tL_forumTopic2 != null && tL_forumTopic.top_message != -1 && tL_forumTopic.topMessage != null) {
                            xo6Var.l(tte.q(tL_forumTopic2.top_message, j14));
                            TLRPC.Message message = tL_forumTopic.topMessage;
                            int i5 = message.id;
                            tL_forumTopic2.top_message = i5;
                            tL_forumTopic2.topMessage = message;
                            tL_forumTopic2.groupedMessages = tL_forumTopic.groupedMessages;
                            xo6Var.k(tte.q(i5, j14), tL_forumTopic2);
                            z = true;
                        } else if (tL_forumTopic.top_message == -1 || tL_forumTopic.topMessage == null) {
                            if (arrayList6 == null) {
                                arrayList6 = new ArrayList();
                            }
                            arrayList6.add(tL_forumTopic);
                        }
                    }
                }
                if (z) {
                    tteVar3.z(j14, true);
                }
                if (arrayList6 != null) {
                    tteVar3.w(j14, arrayList6, null);
                    return;
                }
                return;
            case 14:
                a();
                return;
            case 15:
                b();
                return;
            case 16:
                ((VideoCapturerDevice) this.c).lambda$init$5(this.b, (String) this.d);
                return;
            case 17:
                ((VideoCapturerDevice) this.c).lambda$init$2(this.b, (Point) this.d);
                return;
            case 18:
                ((VideoFramesRewinder) this.c).lambda$new$1((ArrayList) this.d, this.b);
                return;
            case 19:
                Object obj2 = this.d;
                long j15 = this.b;
                String str = t7f.a;
                ea4 ea4Var = ((y94) ((pcf) ((cj9) this.c).c)).a;
                ic3 ic3Var = ea4Var.s;
                al U = ic3Var.U();
                ic3Var.V(U, 26, new e92(U, obj2, j15));
                if (ea4Var.T == obj2) {
                    ea4Var.m.e(26, new as3((byte) 24));
                    return;
                }
                return;
            default:
                ewf ewfVar = (ewf) this.c;
                dwf dwfVar = (dwf) this.d;
                long j16 = this.b;
                if (((dwf) ewfVar.c) == dwfVar) {
                    bwf bwfVar = (bwf) ewfVar.e;
                    if (bwfVar != null) {
                        nm.r(bwfVar);
                        ewfVar.e = null;
                    }
                    synchronized (iwf.y) {
                        iwf iwfVar = iwf.A;
                        if (iwfVar != null) {
                            iwfVar.q();
                            iwf.A = null;
                        }
                    }
                    ewfVar.c = null;
                    dwfVar.c.run(j16);
                    ewfVar.z();
                    return;
                }
                return;
        }
    }

    public eoa(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
