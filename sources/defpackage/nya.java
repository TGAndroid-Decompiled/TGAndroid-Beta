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
public final class nya implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public nya(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        l9e l9eVar = (l9e) this.c;
        long j = this.b;
        g9e g9eVar = (g9e) this.d;
        synchronized (l9eVar) {
            ArrayList arrayList = (ArrayList) l9eVar.N.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(g9eVar);
                if (arrayList.isEmpty()) {
                    l9eVar.N.remove(Long.valueOf(j));
                }
            }
        }
        dcd dcdVar = new dcd();
        dcdVar.flags |= 1;
        dcdVar.peer = l9eVar.getMessagesController().n1(j);
        dcdVar.id = g9eVar.b;
        if (l9eVar.x.contains(Long.valueOf(j))) {
            dcdVar.ref = "news";
        }
        dcdVar.to_lang = l9e.F(g9eVar.d);
        int sendRequest = l9eVar.getConnectionsManager().sendRequest(dcdVar, new zl7(l9eVar, g9eVar, j, (byte) 21));
        synchronized (l9eVar) {
            g9eVar.f = sendRequest;
        }
    }

    private final void b() {
        int size;
        l9e l9eVar = (l9e) this.c;
        long j = this.b;
        f9e f9eVar = (f9e) this.d;
        synchronized (l9eVar) {
            ArrayList arrayList = (ArrayList) l9eVar.J.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(f9eVar);
                if (arrayList.isEmpty()) {
                    l9eVar.J.remove(Long.valueOf(j));
                }
            }
        }
        ecd ecdVar = new ecd();
        ecdVar.flags |= 2;
        ArrayList arrayList2 = f9eVar.c;
        int size2 = arrayList2.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            Pair pair = (Pair) obj;
            i9e i9eVar = (i9e) pair.first;
            i9e i9eVar2 = (i9e) pair.second;
            TLRPC.TL_textWithEntities tL_textWithEntities = i9eVar.a;
            if (tL_textWithEntities != null && (i9eVar2 == null || i9eVar2.a == null)) {
                ecdVar.text.add(tL_textWithEntities);
            }
            int size3 = i9eVar.b.size();
            if (i9eVar2 == null) {
                size = 0;
            } else {
                size = i9eVar2.b.size();
            }
            if (size3 != size) {
                ArrayList arrayList3 = i9eVar.b;
                int size4 = arrayList3.size();
                int i2 = 0;
                while (i2 < size4) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    ecdVar.text.add(((TLRPC.PollAnswer) obj2).text);
                }
            }
            TLRPC.TL_textWithEntities tL_textWithEntities2 = i9eVar.c;
            if (tL_textWithEntities2 != null && (i9eVar2 == null || i9eVar2.c == null)) {
                ecdVar.text.add(tL_textWithEntities2);
            }
        }
        if (l9eVar.x.contains(Long.valueOf(j))) {
            ecdVar.ref = "news";
        }
        ecdVar.to_lang = l9e.F(f9eVar.e);
        int sendRequest = l9eVar.getConnectionsManager().sendRequest(ecdVar, new zl7(l9eVar, f9eVar, j, (byte) 20));
        synchronized (l9eVar) {
            f9eVar.h = sendRequest;
        }
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                ((s1b) this.c).k1.presentFragment(rx1.qa(((vh7) this.d).i1(), this.b));
                return;
            case 1:
                geb gebVar = (geb) this.c;
                long j2 = this.b;
                ((f31) this.d).c(false);
                gebVar.z2((int) j2, gebVar.getContext(), true);
                return;
            case 2:
                geb gebVar2 = (geb) this.c;
                long j3 = this.b;
                Runnable runnable = (Runnable) this.d;
                gebVar2.z2((int) j3, gebVar2.getContext(), true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                long j4 = this.b;
                TL_stories.Boost boost = (TL_stories.Boost) this.d;
                d01 d01Var = ((d01[]) this.c)[0];
                if (d01Var != null) {
                    d01Var.dismiss();
                }
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(rx1.qa(boost.giveaway_msg_id, j4));
                    return;
                }
                return;
            case 4:
                ((bmb) this.c).L1((TLRPC.TL_messages_emojiGroups) this.d, this.b);
                return;
            case 5:
                npb npbVar = (npb) this.c;
                long j5 = this.b;
                TLObject tLObject = (TLObject) this.d;
                int i = npbVar.a;
                npbVar.C.remove(Long.valueOf(j5));
                if (tLObject != null) {
                    aqc aqcVar = (aqc) tLObject;
                    kq7.w1(i).q4(aqcVar.users, false);
                    TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(j5));
                    TL_stories.PeerStories peerStories = aqcVar.stories;
                    npbVar.i.k(dm3.n(peerStories.peer), peerStories);
                    if (b2 != null && (npbVar.N(b2) || b2.self)) {
                        npbVar.f(peerStories);
                        ypb ypbVar = npbVar.k;
                        ypbVar.b.a.b(new xpb(ypbVar, peerStories, (byte) 1));
                    }
                    StringBuilder o = g19.o(j5, "StoriesController processAllStoriesResponse dialogId=", " overwrite stories ");
                    o.append(aqcVar.stories.stories.size());
                    mk4.b(o.toString());
                    e38.f(i).k(334, new Object[0]);
                    return;
                }
                return;
            case 6:
                mpb mpbVar = (mpb) this.c;
                long j6 = this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                npb npbVar2 = mpbVar.Q;
                rx3 rx3Var = npbVar2.w;
                mpbVar.d = true;
                urb urbVar = mpbVar.c;
                if (urbVar.w) {
                    rx3Var.b(urbVar);
                }
                urbVar.w = false;
                urbVar.x = null;
                if (!urbVar.b0) {
                    ArrayList arrayList = rx3Var.b;
                    if (!urbVar.u && storyItem.media != null) {
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            urb urbVar2 = (urb) obj;
                            if (urbVar2.g && urbVar2.f == storyItem.id) {
                                arrayList2.add(urbVar2);
                            }
                        }
                        rx3Var.c(arrayList2);
                        rx3Var.e(urbVar);
                        urbVar.b = Utilities.b.nextLong();
                        qx3 qx3Var = new qx3(urbVar);
                        urbVar.g = true;
                        qx3Var.G = true;
                        urbVar.e = j6;
                        qx3Var.I = j6;
                        int i3 = storyItem.id;
                        urbVar.f = i3;
                        qx3Var.H = i3;
                        long j7 = storyItem.expire_date * 1000;
                        urbVar.J = j7;
                        qx3Var.L = j7;
                        TLRPC.MessageMedia messageMedia = storyItem.media;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            long j8 = document.id;
                            urbVar.H = j8;
                            qx3Var.J = j8;
                        } else {
                            TLRPC.Photo photo = messageMedia.photo;
                            if (photo != null) {
                                long j9 = photo.id;
                                urbVar.I = j9;
                                qx3Var.K = j9;
                            }
                        }
                        arrayList.remove(urbVar);
                        arrayList.add(0, urbVar);
                        rx3Var.a(qx3Var);
                    }
                }
                if (!mpbVar.b) {
                    npbVar2.R = false;
                    npbVar2.S = null;
                    return;
                }
                return;
            case 7:
                ((ypb) this.c).l(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 8:
                ArrayList arrayList3 = (ArrayList) this.d;
                long j10 = this.b;
                at7 at7Var = ((ypb) this.c).b;
                SQLiteDatabase sQLiteDatabase = at7Var.b;
                try {
                    String join = TextUtils.join(", ", arrayList3);
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j10 + " AND story_id IN (" + join + ")").stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    at7Var.p(th, true);
                    return;
                }
            case 9:
                long j11 = this.b;
                ((View) this.d).invalidate();
                kq7.w1(((cqb) this.c).a).S1().g0(j11, false);
                return;
            case 10:
                ((ktb) this.c).e(this.b, ((TLRPC.ChatFull) this.d).participants);
                return;
            case 11:
                u2e u2eVar = (u2e) this.c;
                long j12 = this.b;
                bnc bncVar = (bnc) this.d;
                u2eVar.c.put(j12, 0);
                ArrayList m = u2eVar.m(j12);
                if (m != null) {
                    j = m.size();
                } else {
                    j = 0;
                }
                if (j >= bncVar.count) {
                    u2eVar.d.put(j12, 1);
                    u2eVar.getUserConfig().j().edit().putBoolean("topics_end_reached_" + j12, true).apply();
                }
                u2eVar.getNotificationCenter().k(329, Long.valueOf(j12), Boolean.FALSE);
                return;
            case 12:
                u2e u2eVar2 = (u2e) this.c;
                long j13 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                u2eVar2.n.delete(j13);
                if (tLObject2 instanceof TLRPC.TL_messages_forumTopics) {
                    ArrayList<Long> arrayList4 = ((TLRPC.TL_messages_forumTopics) tLObject2).top_icons;
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList<>();
                    }
                    u2eVar2.f.k(j13, arrayList4);
                    u2eVar2.h.put(j13, System.currentTimeMillis());
                    u2eVar2.getNotificationCenter().k(329, Long.valueOf(j13), Boolean.FALSE);
                    return;
                }
                return;
            case 13:
                u2e u2eVar3 = (u2e) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                long j14 = this.b;
                fv6 fv6Var = u2eVar3.e;
                ArrayList arrayList6 = null;
                boolean z = false;
                for (int i4 = 0; i4 < arrayList5.size(); i4++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList5.get(i4);
                    fv6 fv6Var2 = (fv6) u2eVar3.b.f(j14);
                    if (fv6Var2 != null) {
                        TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) fv6Var2.f(tL_forumTopic.id);
                        if (tL_forumTopic2 != null && tL_forumTopic.top_message != -1 && tL_forumTopic.topMessage != null) {
                            fv6Var.l(u2e.q(tL_forumTopic2.top_message, j14));
                            TLRPC.Message message = tL_forumTopic.topMessage;
                            int i5 = message.id;
                            tL_forumTopic2.top_message = i5;
                            tL_forumTopic2.topMessage = message;
                            tL_forumTopic2.groupedMessages = tL_forumTopic.groupedMessages;
                            fv6Var.k(u2e.q(i5, j14), tL_forumTopic2);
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
                    u2eVar3.z(j14, true);
                }
                if (arrayList6 != null) {
                    u2eVar3.w(j14, arrayList6, null);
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
                String str = ghe.a;
                td4 td4Var = ((nd4) ((dme) ((l8b) this.c).c)).a;
                ff3 ff3Var = td4Var.s;
                nl U = ff3Var.U();
                ff3Var.V(U, 26, new eb2(U, obj2, j15));
                if (td4Var.T == obj2) {
                    td4Var.m.e(26, new bv3((byte) 23));
                    return;
                }
                return;
            default:
                t5f t5fVar = (t5f) this.c;
                s5f s5fVar = (s5f) this.d;
                long j16 = this.b;
                if (((s5f) t5fVar.c) == s5fVar) {
                    q5f q5fVar = (q5f) t5fVar.e;
                    if (q5fVar != null) {
                        an.r(q5fVar);
                        t5fVar.e = null;
                    }
                    synchronized (x5f.y) {
                        x5f x5fVar = x5f.A;
                        if (x5fVar != null) {
                            x5fVar.q();
                            x5f.A = null;
                        }
                    }
                    t5fVar.c = null;
                    s5fVar.c.run(j16);
                    t5fVar.L();
                    return;
                }
                return;
        }
    }

    public nya(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
