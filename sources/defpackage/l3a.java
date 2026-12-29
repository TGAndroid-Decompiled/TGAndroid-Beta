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
public final class l3a implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public l3a(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        x3f x3fVar = (x3f) this.c;
        long j = this.b;
        s3f s3fVar = (s3f) this.d;
        synchronized (x3fVar) {
            ArrayList arrayList = (ArrayList) x3fVar.R.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(s3fVar);
                if (arrayList.isEmpty()) {
                    x3fVar.R.remove(Long.valueOf(j));
                }
            }
        }
        y6e y6eVar = new y6e();
        y6eVar.flags |= 1;
        y6eVar.peer = x3fVar.getMessagesController().n1(j);
        y6eVar.id = s3fVar.b;
        if (x3fVar.x.contains(Long.valueOf(j))) {
            y6eVar.ref = "news";
        }
        y6eVar.to_lang = x3f.J(s3fVar.d);
        int sendRequest = x3fVar.getConnectionsManager().sendRequest(y6eVar, new eg7(x3fVar, s3fVar, j, (byte) 20));
        synchronized (x3fVar) {
            s3fVar.f = sendRequest;
        }
    }

    private final void b() {
        int size;
        x3f x3fVar = (x3f) this.c;
        long j = this.b;
        r3f r3fVar = (r3f) this.d;
        synchronized (x3fVar) {
            ArrayList arrayList = (ArrayList) x3fVar.J.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(r3fVar);
                if (arrayList.isEmpty()) {
                    x3fVar.J.remove(Long.valueOf(j));
                }
            }
        }
        z6e z6eVar = new z6e();
        z6eVar.flags |= 2;
        ArrayList arrayList2 = r3fVar.c;
        int size2 = arrayList2.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            Pair pair = (Pair) obj;
            u3f u3fVar = (u3f) pair.first;
            u3f u3fVar2 = (u3f) pair.second;
            TLRPC.TL_textWithEntities tL_textWithEntities = u3fVar.a;
            if (tL_textWithEntities != null && (u3fVar2 == null || u3fVar2.a == null)) {
                z6eVar.text.add(tL_textWithEntities);
            }
            int size3 = u3fVar.b.size();
            if (u3fVar2 == null) {
                size = 0;
            } else {
                size = u3fVar2.b.size();
            }
            if (size3 != size) {
                ArrayList arrayList3 = u3fVar.b;
                int size4 = arrayList3.size();
                int i2 = 0;
                while (i2 < size4) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    z6eVar.text.add(((TLRPC.PollAnswer) obj2).text);
                }
            }
            TLRPC.TL_textWithEntities tL_textWithEntities2 = u3fVar.c;
            if (tL_textWithEntities2 != null && (u3fVar2 == null || u3fVar2.c == null)) {
                z6eVar.text.add(tL_textWithEntities2);
            }
        }
        if (x3fVar.x.contains(Long.valueOf(j))) {
            z6eVar.ref = "news";
        }
        z6eVar.to_lang = x3f.J(r3fVar.e);
        int sendRequest = x3fVar.getConnectionsManager().sendRequest(z6eVar, new eg7(x3fVar, r3fVar, j, (byte) 21));
        synchronized (x3fVar) {
            r3fVar.h = sendRequest;
        }
    }

    @Override
    public final void run() {
        boolean z;
        long j;
        int i = 0;
        switch (this.a) {
            case 0:
                n3a n3aVar = (n3a) this.c;
                TLObject tLObject = (TLObject) this.d;
                long j2 = this.b;
                sp6 sp6Var = n3aVar.p;
                int i2 = n3aVar.a;
                if (tLObject instanceof ifd) {
                    ifd ifdVar = (ifd) tLObject;
                    int size = ifdVar.messages.size();
                    if (ifdVar instanceof mfd) {
                        size = ((mfd) ifdVar).count;
                    }
                    mk7.w1(i2).o4(ifdVar.users, false);
                    mk7.w1(i2).h4(ifdVar.chats, false);
                    cn7.c0(i2).s1(ifdVar.users, ifdVar.chats, true, true);
                    if (size > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (size > 0) {
                        if (!n3aVar.q(size, j2, true)) {
                            if (!ifdVar.messages.isEmpty()) {
                                m3a a = m3a.a(i2, ifdVar.messages.get(0));
                                a.e = size;
                                a.i = true;
                                n3aVar.c.add(a);
                                n3aVar.k();
                            }
                        } else {
                            n3aVar.k();
                        }
                    }
                    ArrayList arrayList = (ArrayList) sp6Var.f(j2);
                    sp6Var.l(j2);
                    if (arrayList != null) {
                        while (i < arrayList.size()) {
                            ((ubf) arrayList.get(i)).a(Boolean.valueOf(z));
                            i++;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ((nsa) this.c).k1.presentFragment(yv1.qa(((dc7) this.d).j1(), this.b));
                return;
            case 2:
                v4b v4bVar = (v4b) this.c;
                long j3 = this.b;
                ((e21) this.d).c(false);
                v4bVar.z2((int) j3, v4bVar.getContext(), true);
                return;
            case 3:
                v4b v4bVar2 = (v4b) this.c;
                long j4 = this.b;
                Runnable runnable = (Runnable) this.d;
                v4bVar2.z2((int) j4, v4bVar2.getContext(), true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 4:
                long j5 = this.b;
                TL_stories.Boost boost = (TL_stories.Boost) this.d;
                dz0 dz0Var = ((dz0[]) this.c)[0];
                if (dz0Var != null) {
                    dz0Var.dismiss();
                }
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(yv1.qa(boost.giveaway_msg_id, j5));
                    return;
                }
                return;
            case 5:
                ((mcb) this.c).L1((ied) this.d, this.b);
                return;
            case 6:
                xfb xfbVar = (xfb) this.c;
                long j6 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                int i3 = xfbVar.a;
                xfbVar.C.remove(Long.valueOf(j6));
                if (tLObject2 != null) {
                    nkd nkdVar = (nkd) tLObject2;
                    mk7.w1(i3).o4(nkdVar.users, false);
                    k2d b2 = mk7.w1(i3).b2(Long.valueOf(j6));
                    flc flcVar = nkdVar.stories;
                    xfbVar.i.k(gj3.n(flcVar.peer), flcVar);
                    if (b2 != null && (xfbVar.N(b2) || b2.self)) {
                        xfbVar.f(flcVar);
                        igb igbVar = xfbVar.k;
                        igbVar.b.a.b(new hgb(igbVar, flcVar, (byte) 1));
                    }
                    StringBuilder o = nu8.o(j6, "StoriesController processAllStoriesResponse dialogId=", " overwrite stories ");
                    o.append(nkdVar.stories.stories.size());
                    ug4.b(o.toString());
                    ex7.f(i3).k(334, new Object[0]);
                    return;
                }
                return;
            case 7:
                wfb wfbVar = (wfb) this.c;
                long j7 = this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                xfb xfbVar2 = wfbVar.Q;
                qu3 qu3Var = xfbVar2.w;
                wfbVar.d = true;
                fib fibVar = wfbVar.c;
                if (fibVar.w) {
                    qu3Var.b(fibVar);
                }
                fibVar.w = false;
                fibVar.x = null;
                if (!fibVar.b0) {
                    ArrayList arrayList2 = qu3Var.b;
                    if (!fibVar.u && storyItem.media != null) {
                        ArrayList arrayList3 = new ArrayList();
                        int size2 = arrayList2.size();
                        int i4 = 0;
                        while (i4 < size2) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            fib fibVar2 = (fib) obj;
                            if (fibVar2.g && fibVar2.f == storyItem.id) {
                                arrayList3.add(fibVar2);
                            }
                        }
                        qu3Var.c(arrayList3);
                        qu3Var.e(fibVar);
                        fibVar.b = Utilities.b.nextLong();
                        pu3 pu3Var = new pu3(fibVar);
                        fibVar.g = true;
                        pu3Var.G = true;
                        fibVar.e = j7;
                        pu3Var.I = j7;
                        int i5 = storyItem.id;
                        fibVar.f = i5;
                        pu3Var.H = i5;
                        long j8 = storyItem.expire_date * 1000;
                        fibVar.J = j8;
                        pu3Var.L = j8;
                        TLRPC.MessageMedia messageMedia = storyItem.media;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            long j9 = document.id;
                            fibVar.H = j9;
                            pu3Var.J = j9;
                        } else {
                            TLRPC.Photo photo = messageMedia.photo;
                            if (photo != null) {
                                long j10 = photo.id;
                                fibVar.I = j10;
                                pu3Var.K = j10;
                            }
                        }
                        arrayList2.remove(fibVar);
                        arrayList2.add(0, fibVar);
                        qu3Var.a(pu3Var);
                    }
                }
                if (!wfbVar.b) {
                    xfbVar2.R = false;
                    xfbVar2.S = null;
                    return;
                }
                return;
            case 8:
                ((igb) this.c).l(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 9:
                ArrayList arrayList4 = (ArrayList) this.d;
                long j11 = this.b;
                cn7 cn7Var = ((igb) this.c).b;
                SQLiteDatabase sQLiteDatabase = cn7Var.b;
                try {
                    String join = TextUtils.join(", ", arrayList4);
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j11 + " AND story_id IN (" + join + ")").stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    cn7Var.p(th, true);
                    return;
                }
            case 10:
                long j12 = this.b;
                ((View) this.d).invalidate();
                mk7.w1(((lgb) this.c).a).S1().g0(j12, false);
                return;
            case 11:
                ((sjb) this.c).e(this.b, ((dxb) this.d).participants);
                return;
            case 12:
                wwe wweVar = (wwe) this.c;
                long j13 = this.b;
                dgd dgdVar = (dgd) this.d;
                wweVar.c.put(j13, 0);
                ArrayList m = wweVar.m(j13);
                if (m != null) {
                    j = m.size();
                } else {
                    j = 0;
                }
                if (j >= dgdVar.count) {
                    wweVar.d.put(j13, 1);
                    wweVar.getUserConfig().j().edit().putBoolean("topics_end_reached_" + j13, true).apply();
                }
                wweVar.getNotificationCenter().k(329, Long.valueOf(j13), Boolean.FALSE);
                return;
            case 13:
                wwe wweVar2 = (wwe) this.c;
                long j14 = this.b;
                TLObject tLObject3 = (TLObject) this.d;
                wweVar2.n.delete(j14);
                if (tLObject3 instanceof ued) {
                    ArrayList<Long> arrayList5 = ((ued) tLObject3).top_icons;
                    if (arrayList5 == null) {
                        arrayList5 = new ArrayList<>();
                    }
                    wweVar2.f.k(j14, arrayList5);
                    wweVar2.h.put(j14, System.currentTimeMillis());
                    wweVar2.getNotificationCenter().k(329, Long.valueOf(j14), Boolean.FALSE);
                    return;
                }
                return;
            case 14:
                wwe wweVar3 = (wwe) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                long j15 = this.b;
                sp6 sp6Var2 = wweVar3.e;
                ArrayList arrayList7 = null;
                boolean z2 = false;
                while (i < arrayList6.size()) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList6.get(i);
                    sp6 sp6Var3 = (sp6) wweVar3.b.f(j15);
                    if (sp6Var3 != null) {
                        TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) sp6Var3.f(tL_forumTopic.id);
                        if (tL_forumTopic2 != null && tL_forumTopic.top_message != -1 && tL_forumTopic.topMessage != null) {
                            sp6Var2.l(wwe.q(tL_forumTopic2.top_message, j15));
                            TLRPC.Message message = tL_forumTopic.topMessage;
                            int i6 = message.id;
                            tL_forumTopic2.top_message = i6;
                            tL_forumTopic2.topMessage = message;
                            tL_forumTopic2.groupedMessages = tL_forumTopic.groupedMessages;
                            sp6Var2.k(wwe.q(i6, j15), tL_forumTopic2);
                            z2 = true;
                        } else if (tL_forumTopic.top_message == -1 || tL_forumTopic.topMessage == null) {
                            if (arrayList7 == null) {
                                arrayList7 = new ArrayList();
                            }
                            arrayList7.add(tL_forumTopic);
                        }
                    }
                    i++;
                }
                if (z2) {
                    wweVar3.z(j15, true);
                }
                if (arrayList7 != null) {
                    wweVar3.w(j15, arrayList7, null);
                    return;
                }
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
                String str = lbf.a;
                fa4 fa4Var = ((z94) ((lgf) ((uk9) this.c).c)).a;
                jc3 jc3Var = fa4Var.s;
                al U = jc3Var.U();
                jc3Var.V(U, 26, new f92(U, obj2, j16));
                if (fa4Var.T == obj2) {
                    fa4Var.m.e(26, new bs3((byte) 23));
                    return;
                }
                return;
            default:
                zzf zzfVar = (zzf) this.c;
                yzf yzfVar = (yzf) this.d;
                long j17 = this.b;
                if (((yzf) zzfVar.c) == yzfVar) {
                    wzf wzfVar = (wzf) zzfVar.e;
                    if (wzfVar != null) {
                        nm.r(wzfVar);
                        zzfVar.e = null;
                    }
                    synchronized (d0g.y) {
                        d0g d0gVar = d0g.A;
                        if (d0gVar != null) {
                            d0gVar.q();
                            d0g.A = null;
                        }
                    }
                    zzfVar.c = null;
                    yzfVar.c.run(j17);
                    zzfVar.z();
                    return;
                }
                return;
        }
    }

    public l3a(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
