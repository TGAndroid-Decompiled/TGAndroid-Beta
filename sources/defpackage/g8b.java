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
public final class g8b implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public g8b(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        b8c b8cVar = (b8c) this.c;
        long j = this.b;
        w7c w7cVar = (w7c) this.d;
        synchronized (b8cVar) {
            ArrayList arrayList = (ArrayList) b8cVar.I.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(w7cVar);
                if (arrayList.isEmpty()) {
                    b8cVar.I.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateRichMessage tL_messages_translateRichMessage = new TLRPC.TL_messages_translateRichMessage();
        tL_messages_translateRichMessage.flags |= 1;
        tL_messages_translateRichMessage.peer = b8cVar.getMessagesController().k1(j);
        tL_messages_translateRichMessage.id = w7cVar.b;
        tL_messages_translateRichMessage.to_lang = b8c.D(w7cVar.d);
        int sendRequest = b8cVar.getConnectionsManager().sendRequest(tL_messages_translateRichMessage, new ta7(b8cVar, w7cVar, j, (byte) 21));
        synchronized (b8cVar) {
            w7cVar.f = sendRequest;
        }
    }

    private final void b() {
        int size;
        b8c b8cVar = (b8c) this.c;
        long j = this.b;
        v7c v7cVar = (v7c) this.d;
        synchronized (b8cVar) {
            ArrayList arrayList = (ArrayList) b8cVar.E.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(v7cVar);
                if (arrayList.isEmpty()) {
                    b8cVar.E.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
        tL_messages_translateText.flags |= 2;
        ArrayList arrayList2 = v7cVar.c;
        int size2 = arrayList2.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            Pair pair = (Pair) obj;
            y7c y7cVar = (y7c) pair.first;
            y7c y7cVar2 = (y7c) pair.second;
            TLRPC.TL_textWithEntities tL_textWithEntities = y7cVar.a;
            if (tL_textWithEntities != null && (y7cVar2 == null || y7cVar2.a == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities);
            }
            int size3 = y7cVar.b.size();
            if (y7cVar2 == null) {
                size = 0;
            } else {
                size = y7cVar2.b.size();
            }
            if (size3 != size) {
                ArrayList arrayList3 = y7cVar.b;
                int size4 = arrayList3.size();
                int i2 = 0;
                while (i2 < size4) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    tL_messages_translateText.text.add(((TLRPC.PollAnswer) obj2).text);
                }
            }
            TLRPC.TL_textWithEntities tL_textWithEntities2 = y7cVar.c;
            if (tL_textWithEntities2 != null && (y7cVar2 == null || y7cVar2.c == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities2);
            }
        }
        tL_messages_translateText.to_lang = b8c.D(v7cVar.e);
        int sendRequest = b8cVar.getConnectionsManager().sendRequest(tL_messages_translateText, new ta7(b8cVar, v7cVar, j, (byte) 20));
        synchronized (b8cVar) {
            v7cVar.h = sendRequest;
        }
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                z8b z8bVar = (z8b) this.c;
                long j2 = this.b;
                TLObject tLObject = (TLObject) this.d;
                int i = z8bVar.a;
                z8bVar.C.remove(Long.valueOf(j2));
                if (tLObject != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject;
                    ye7.t1(i).k4(tL_stories_peerStories.users, false);
                    TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(j2));
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    z8bVar.i.k(fh3.n(peerStories.peer), peerStories);
                    if (Y1 != null && (z8bVar.N(Y1) || Y1.self)) {
                        z8bVar.f(peerStories);
                        l9b l9bVar = z8bVar.k;
                        l9bVar.b.a.c(new k9b(l9bVar, peerStories, (byte) 1));
                    }
                    StringBuilder o = um8.o(j2, "StoriesController processAllStoriesResponse dialogId=", " overwrite stories ");
                    o.append(tL_stories_peerStories.stories.stories.size());
                    fd4.b(o.toString());
                    op7.f(i).k(328, new Object[0]);
                    return;
                }
                return;
            case 1:
                y8b y8bVar = (y8b) this.c;
                long j3 = this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                z8b z8bVar2 = y8bVar.N;
                hs3 hs3Var = z8bVar2.w;
                y8bVar.d = true;
                zab zabVar = y8bVar.c;
                if (zabVar.w) {
                    hs3Var.b(zabVar);
                }
                zabVar.w = false;
                zabVar.x = null;
                if (!zabVar.b0) {
                    ArrayList arrayList = hs3Var.b;
                    if (!zabVar.u && storyItem.media != null) {
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            zab zabVar2 = (zab) obj;
                            if (zabVar2.g && zabVar2.f == storyItem.id) {
                                arrayList2.add(zabVar2);
                            }
                        }
                        hs3Var.c(arrayList2);
                        hs3Var.e(zabVar);
                        zabVar.b = Utilities.b.nextLong();
                        gs3 gs3Var = new gs3(zabVar);
                        zabVar.g = true;
                        gs3Var.G = true;
                        zabVar.e = j3;
                        gs3Var.I = j3;
                        int i3 = storyItem.id;
                        zabVar.f = i3;
                        gs3Var.H = i3;
                        long j4 = storyItem.expire_date * 1000;
                        zabVar.J = j4;
                        gs3Var.L = j4;
                        TLRPC.MessageMedia messageMedia = storyItem.media;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            long j5 = document.id;
                            zabVar.H = j5;
                            gs3Var.J = j5;
                        } else {
                            TLRPC.Photo photo = messageMedia.photo;
                            if (photo != null) {
                                long j6 = photo.id;
                                zabVar.I = j6;
                                gs3Var.K = j6;
                            }
                        }
                        arrayList.remove(zabVar);
                        arrayList.add(0, zabVar);
                        hs3Var.a(gs3Var);
                    }
                }
                if (!y8bVar.b) {
                    z8bVar2.R = false;
                    z8bVar2.S = null;
                    return;
                }
                return;
            case 2:
                ((l9b) this.c).l(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 3:
                ArrayList arrayList3 = (ArrayList) this.d;
                long j7 = this.b;
                nh7 nh7Var = ((l9b) this.c).b;
                SQLiteDatabase sQLiteDatabase = nh7Var.b;
                try {
                    String join = TextUtils.join(", ", arrayList3);
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j7 + " AND story_id IN (" + join + ")").stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    nh7Var.p(th, true);
                    return;
                }
            case 4:
                long j8 = this.b;
                ((View) this.d).invalidate();
                ye7.t1(((p9b) this.c).a).P1().g0(j8, false);
                return;
            case 5:
                ((rcb) this.c).e(this.b, ((TLRPC.ChatFull) this.d).participants);
                return;
            case 6:
                s1c s1cVar = (s1c) this.c;
                long j9 = this.b;
                TLRPC.TL_messages_savedDialogsNotModified tL_messages_savedDialogsNotModified = (TLRPC.TL_messages_savedDialogsNotModified) this.d;
                s1cVar.c.put(j9, 0);
                ArrayList l = s1cVar.l(j9);
                if (l != null) {
                    j = l.size();
                } else {
                    j = 0;
                }
                if (j >= tL_messages_savedDialogsNotModified.count) {
                    s1cVar.d.put(j9, 1);
                    s1cVar.getUserConfig().j().edit().putBoolean("topics_end_reached_" + j9, true).apply();
                }
                s1cVar.getNotificationCenter().k(323, Long.valueOf(j9), Boolean.FALSE);
                return;
            case 7:
                s1c s1cVar2 = (s1c) this.c;
                long j10 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                s1cVar2.n.delete(j10);
                if (tLObject2 instanceof TLRPC.TL_messages_forumTopics) {
                    ArrayList<Long> arrayList4 = ((TLRPC.TL_messages_forumTopics) tLObject2).top_icons;
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList<>();
                    }
                    s1cVar2.f.k(j10, arrayList4);
                    s1cVar2.h.put(j10, System.currentTimeMillis());
                    s1cVar2.getNotificationCenter().k(323, Long.valueOf(j10), Boolean.FALSE);
                    return;
                }
                return;
            case 8:
                s1c s1cVar3 = (s1c) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                long j11 = this.b;
                zj6 zj6Var = s1cVar3.e;
                ArrayList arrayList6 = null;
                boolean z = false;
                for (int i4 = 0; i4 < arrayList5.size(); i4++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList5.get(i4);
                    zj6 zj6Var2 = (zj6) s1cVar3.b.f(j11);
                    if (zj6Var2 != null) {
                        TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) zj6Var2.f(tL_forumTopic.id);
                        if (tL_forumTopic2 != null && tL_forumTopic.top_message != -1 && tL_forumTopic.topMessage != null) {
                            zj6Var.l(s1c.p(tL_forumTopic2.top_message, j11));
                            TLRPC.Message message = tL_forumTopic.topMessage;
                            int i5 = message.id;
                            tL_forumTopic2.top_message = i5;
                            tL_forumTopic2.topMessage = message;
                            tL_forumTopic2.groupedMessages = tL_forumTopic.groupedMessages;
                            zj6Var.k(s1c.p(i5, j11), tL_forumTopic2);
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
                    s1cVar3.y(j11, true);
                }
                if (arrayList6 != null) {
                    s1cVar3.v(j11, arrayList6, null);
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
                String str = ifc.a;
                v74 v74Var = ((q74) ((xic) ((ufb) this.c).c)).a;
                mb3 mb3Var = v74Var.s;
                uk U = mb3Var.U();
                mb3Var.V(U, 26, new t82(U, obj2, j12));
                if (v74Var.T == obj2) {
                    v74Var.m.e(26, new et3((byte) 19));
                    return;
                }
                return;
            default:
                t1d t1dVar = (t1d) this.c;
                s1d s1dVar = (s1d) this.d;
                long j13 = this.b;
                if (((s1d) t1dVar.c) == s1dVar) {
                    q1d q1dVar = (q1d) t1dVar.e;
                    if (q1dVar != null) {
                        hm.r(q1dVar);
                        t1dVar.e = null;
                    }
                    synchronized (x1d.y) {
                        x1d x1dVar = x1d.A;
                        if (x1dVar != null) {
                            x1dVar.q();
                            x1d.A = null;
                        }
                    }
                    t1dVar.c = null;
                    s1dVar.c.run(j13);
                    t1dVar.L();
                    return;
                }
                return;
        }
    }

    public g8b(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
