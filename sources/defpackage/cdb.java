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
public final class cdb implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public cdb(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        tcc tccVar = (tcc) this.c;
        long j = this.b;
        occ occVar = (occ) this.d;
        synchronized (tccVar) {
            ArrayList arrayList = (ArrayList) tccVar.J.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(occVar);
                if (arrayList.isEmpty()) {
                    tccVar.J.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateRichMessage tL_messages_translateRichMessage = new TLRPC.TL_messages_translateRichMessage();
        tL_messages_translateRichMessage.flags |= 1;
        tL_messages_translateRichMessage.peer = tccVar.getMessagesController().j1(j);
        tL_messages_translateRichMessage.id = occVar.b;
        tL_messages_translateRichMessage.to_lang = tcc.E(occVar.d);
        int sendRequest = tccVar.getConnectionsManager().sendRequest(tL_messages_translateRichMessage, new jd7(tccVar, occVar, j, (byte) 21));
        synchronized (tccVar) {
            occVar.f = sendRequest;
        }
    }

    private final void b() {
        int size;
        tcc tccVar = (tcc) this.c;
        long j = this.b;
        ncc nccVar = (ncc) this.d;
        synchronized (tccVar) {
            ArrayList arrayList = (ArrayList) tccVar.F.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(nccVar);
                if (arrayList.isEmpty()) {
                    tccVar.F.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
        tL_messages_translateText.flags |= 2;
        ArrayList arrayList2 = nccVar.c;
        int size2 = arrayList2.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            Pair pair = (Pair) obj;
            qcc qccVar = (qcc) pair.first;
            qcc qccVar2 = (qcc) pair.second;
            TLRPC.TL_textWithEntities tL_textWithEntities = qccVar.a;
            if (tL_textWithEntities != null && (qccVar2 == null || qccVar2.a == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities);
            }
            int size3 = qccVar.b.size();
            if (qccVar2 == null) {
                size = 0;
            } else {
                size = qccVar2.b.size();
            }
            if (size3 != size) {
                ArrayList arrayList3 = qccVar.b;
                int size4 = arrayList3.size();
                int i2 = 0;
                while (i2 < size4) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    tL_messages_translateText.text.add(((TLRPC.PollAnswer) obj2).text);
                }
            }
            TLRPC.TL_textWithEntities tL_textWithEntities2 = qccVar.c;
            if (tL_textWithEntities2 != null && (qccVar2 == null || qccVar2.c == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities2);
            }
        }
        tL_messages_translateText.to_lang = tcc.E(nccVar.e);
        int sendRequest = tccVar.getConnectionsManager().sendRequest(tL_messages_translateText, new jd7(tccVar, nccVar, j, (byte) 20));
        synchronized (tccVar) {
            nccVar.h = sendRequest;
        }
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                vdb vdbVar = (vdb) this.c;
                long j2 = this.b;
                TLObject tLObject = (TLObject) this.d;
                int i = vdbVar.a;
                vdbVar.C.remove(Long.valueOf(j2));
                if (tLObject != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject;
                    qh7.s1(i).k4(tL_stories_peerStories.users, false);
                    TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(j2));
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    vdbVar.i.k(ai3.n(peerStories.peer), peerStories);
                    if (X1 != null && (vdbVar.N(X1) || X1.self)) {
                        vdbVar.f(peerStories);
                        heb hebVar = vdbVar.k;
                        hebVar.b.a.b(new feb(hebVar, peerStories, (byte) 1));
                    }
                    StringBuilder o = er8.o(j2, "StoriesController processAllStoriesResponse dialogId=", " overwrite stories ");
                    o.append(tL_stories_peerStories.stories.stories.size());
                    if4.b(o.toString());
                    yt7.f(i).k(330, new Object[0]);
                    return;
                }
                return;
            case 1:
                udb udbVar = (udb) this.c;
                long j3 = this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                vdb vdbVar2 = udbVar.N;
                ht3 ht3Var = vdbVar2.w;
                udbVar.d = true;
                ufb ufbVar = udbVar.c;
                if (ufbVar.w) {
                    ht3Var.b(ufbVar);
                }
                ufbVar.w = false;
                ufbVar.x = null;
                if (!ufbVar.b0) {
                    ArrayList arrayList = ht3Var.b;
                    if (!ufbVar.u && storyItem.media != null) {
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            ufb ufbVar2 = (ufb) obj;
                            if (ufbVar2.g && ufbVar2.f == storyItem.id) {
                                arrayList2.add(ufbVar2);
                            }
                        }
                        ht3Var.c(arrayList2);
                        ht3Var.e(ufbVar);
                        ufbVar.b = Utilities.b.nextLong();
                        gt3 gt3Var = new gt3(ufbVar);
                        ufbVar.g = true;
                        gt3Var.G = true;
                        ufbVar.e = j3;
                        gt3Var.I = j3;
                        int i3 = storyItem.id;
                        ufbVar.f = i3;
                        gt3Var.H = i3;
                        long j4 = storyItem.expire_date * 1000;
                        ufbVar.J = j4;
                        gt3Var.L = j4;
                        TLRPC.MessageMedia messageMedia = storyItem.media;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            long j5 = document.id;
                            ufbVar.H = j5;
                            gt3Var.J = j5;
                        } else {
                            TLRPC.Photo photo = messageMedia.photo;
                            if (photo != null) {
                                long j6 = photo.id;
                                ufbVar.I = j6;
                                gt3Var.K = j6;
                            }
                        }
                        arrayList.remove(ufbVar);
                        arrayList.add(0, ufbVar);
                        ht3Var.a(gt3Var);
                    }
                }
                if (!udbVar.b) {
                    vdbVar2.R = false;
                    vdbVar2.S = null;
                    return;
                }
                return;
            case 2:
                ((heb) this.c).l(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 3:
                ArrayList arrayList3 = (ArrayList) this.d;
                long j7 = this.b;
                gk7 gk7Var = ((heb) this.c).b;
                SQLiteDatabase sQLiteDatabase = gk7Var.b;
                try {
                    String join = TextUtils.join(", ", arrayList3);
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j7 + " AND story_id IN (" + join + ")").stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    gk7Var.p(th, true);
                    return;
                }
            case 4:
                long j8 = this.b;
                ((View) this.d).invalidate();
                qh7.s1(((leb) this.c).a).O1().g0(j8, false);
                return;
            case 5:
                ((jhb) this.c).e(this.b, ((TLRPC.ChatFull) this.d).participants);
                return;
            case 6:
                l6c l6cVar = (l6c) this.c;
                long j9 = this.b;
                TLRPC.TL_messages_savedDialogsNotModified tL_messages_savedDialogsNotModified = (TLRPC.TL_messages_savedDialogsNotModified) this.d;
                l6cVar.c.put(j9, 0);
                ArrayList l = l6cVar.l(j9);
                if (l != null) {
                    j = l.size();
                } else {
                    j = 0;
                }
                if (j >= tL_messages_savedDialogsNotModified.count) {
                    l6cVar.d.put(j9, 1);
                    l6cVar.getUserConfig().j().edit().putBoolean("topics_end_reached_" + j9, true).apply();
                }
                l6cVar.getNotificationCenter().k(325, Long.valueOf(j9), Boolean.FALSE);
                return;
            case 7:
                l6c l6cVar2 = (l6c) this.c;
                long j10 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                l6cVar2.n.delete(j10);
                if (tLObject2 instanceof TLRPC.TL_messages_forumTopics) {
                    ArrayList<Long> arrayList4 = ((TLRPC.TL_messages_forumTopics) tLObject2).top_icons;
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList<>();
                    }
                    l6cVar2.f.k(j10, arrayList4);
                    l6cVar2.h.put(j10, System.currentTimeMillis());
                    l6cVar2.getNotificationCenter().k(325, Long.valueOf(j10), Boolean.FALSE);
                    return;
                }
                return;
            case 8:
                l6c l6cVar3 = (l6c) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                long j11 = this.b;
                qm6 qm6Var = l6cVar3.e;
                ArrayList arrayList6 = null;
                boolean z = false;
                for (int i4 = 0; i4 < arrayList5.size(); i4++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList5.get(i4);
                    qm6 qm6Var2 = (qm6) l6cVar3.b.f(j11);
                    if (qm6Var2 != null) {
                        TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) qm6Var2.f(tL_forumTopic.id);
                        if (tL_forumTopic2 != null && tL_forumTopic.top_message != -1 && tL_forumTopic.topMessage != null) {
                            qm6Var.l(l6c.p(tL_forumTopic2.top_message, j11));
                            TLRPC.Message message = tL_forumTopic.topMessage;
                            int i5 = message.id;
                            tL_forumTopic2.top_message = i5;
                            tL_forumTopic2.topMessage = message;
                            tL_forumTopic2.groupedMessages = tL_forumTopic.groupedMessages;
                            qm6Var.k(l6c.p(i5, j11), tL_forumTopic2);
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
                    l6cVar3.y(j11, true);
                }
                if (arrayList6 != null) {
                    l6cVar3.v(j11, arrayList6, null);
                    return;
                }
                return;
            case 9:
                a();
                return;
            case 10:
                b();
                return;
            case 11:
                ((VideoCapturerDevice) this.c).lambda$init$5(this.b, (String) this.d);
                return;
            case 12:
                ((VideoCapturerDevice) this.c).lambda$init$2(this.b, (Point) this.d);
                return;
            case 13:
                ((VideoFramesRewinder) this.c).lambda$new$1((ArrayList) this.d, this.b);
                return;
            case 14:
                Object obj2 = this.d;
                long j12 = this.b;
                String str = dkc.a;
                x84 x84Var = ((s84) ((tnc) ((bec) this.c).c)).a;
                ic3 ic3Var = x84Var.s;
                ik U = ic3Var.U();
                ic3Var.V(U, 26, new j92(U, obj2, j12));
                if (x84Var.T == obj2) {
                    x84Var.m.e(26, new du3((byte) 19));
                    return;
                }
                return;
            default:
                z6d z6dVar = (z6d) this.c;
                y6d y6dVar = (y6d) this.d;
                long j13 = this.b;
                if (((y6d) z6dVar.c) == y6dVar) {
                    w6d w6dVar = (w6d) z6dVar.e;
                    if (w6dVar != null) {
                        ul.r(w6dVar);
                        z6dVar.e = null;
                    }
                    synchronized (d7d.y) {
                        d7d d7dVar = d7d.A;
                        if (d7dVar != null) {
                            d7dVar.q();
                            d7d.A = null;
                        }
                    }
                    z6dVar.c = null;
                    y6dVar.c.run(j13);
                    z6dVar.L();
                    return;
                }
                return;
        }
    }

    public cdb(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
