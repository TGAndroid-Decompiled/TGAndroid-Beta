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
public final class lab implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public lab(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        gac gacVar = (gac) this.c;
        long j = this.b;
        bac bacVar = (bac) this.d;
        synchronized (gacVar) {
            ArrayList arrayList = (ArrayList) gacVar.I.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(bacVar);
                if (arrayList.isEmpty()) {
                    gacVar.I.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateRichMessage tL_messages_translateRichMessage = new TLRPC.TL_messages_translateRichMessage();
        tL_messages_translateRichMessage.flags |= 1;
        tL_messages_translateRichMessage.peer = gacVar.getMessagesController().j1(j);
        tL_messages_translateRichMessage.id = bacVar.b;
        tL_messages_translateRichMessage.to_lang = gac.D(bacVar.d);
        int sendRequest = gacVar.getConnectionsManager().sendRequest(tL_messages_translateRichMessage, new zb7(gacVar, bacVar, j, (byte) 21));
        synchronized (gacVar) {
            bacVar.f = sendRequest;
        }
    }

    private final void b() {
        int size;
        gac gacVar = (gac) this.c;
        long j = this.b;
        aac aacVar = (aac) this.d;
        synchronized (gacVar) {
            ArrayList arrayList = (ArrayList) gacVar.E.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(aacVar);
                if (arrayList.isEmpty()) {
                    gacVar.E.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
        tL_messages_translateText.flags |= 2;
        ArrayList arrayList2 = aacVar.c;
        int size2 = arrayList2.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            Pair pair = (Pair) obj;
            dac dacVar = (dac) pair.first;
            dac dacVar2 = (dac) pair.second;
            TLRPC.TL_textWithEntities tL_textWithEntities = dacVar.a;
            if (tL_textWithEntities != null && (dacVar2 == null || dacVar2.a == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities);
            }
            int size3 = dacVar.b.size();
            if (dacVar2 == null) {
                size = 0;
            } else {
                size = dacVar2.b.size();
            }
            if (size3 != size) {
                ArrayList arrayList3 = dacVar.b;
                int size4 = arrayList3.size();
                int i2 = 0;
                while (i2 < size4) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    tL_messages_translateText.text.add(((TLRPC.PollAnswer) obj2).text);
                }
            }
            TLRPC.TL_textWithEntities tL_textWithEntities2 = dacVar.c;
            if (tL_textWithEntities2 != null && (dacVar2 == null || dacVar2.c == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities2);
            }
        }
        tL_messages_translateText.to_lang = gac.D(aacVar.e);
        int sendRequest = gacVar.getConnectionsManager().sendRequest(tL_messages_translateText, new zb7(gacVar, aacVar, j, (byte) 20));
        synchronized (gacVar) {
            aacVar.h = sendRequest;
        }
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                ebb ebbVar = (ebb) this.c;
                long j2 = this.b;
                TLObject tLObject = (TLObject) this.d;
                int i = ebbVar.a;
                ebbVar.C.remove(Long.valueOf(j2));
                if (tLObject != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject;
                    fg7.s1(i).j4(tL_stories_peerStories.users, false);
                    TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(j2));
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    ebbVar.i.k(bh3.n(peerStories.peer), peerStories);
                    if (X1 != null && (ebbVar.N(X1) || X1.self)) {
                        ebbVar.f(peerStories);
                        qbb qbbVar = ebbVar.k;
                        qbbVar.b.a.c(new obb(qbbVar, peerStories, (byte) 1));
                    }
                    StringBuilder o = zo8.o(j2, "StoriesController processAllStoriesResponse dialogId=", " overwrite stories ");
                    o.append(tL_stories_peerStories.stories.stories.size());
                    zd4.b(o.toString());
                    or7.f(i).k(328, new Object[0]);
                    return;
                }
                return;
            case 1:
                dbb dbbVar = (dbb) this.c;
                long j3 = this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                ebb ebbVar2 = dbbVar.N;
                hs3 hs3Var = ebbVar2.w;
                dbbVar.d = true;
                ddb ddbVar = dbbVar.c;
                if (ddbVar.w) {
                    hs3Var.b(ddbVar);
                }
                ddbVar.w = false;
                ddbVar.x = null;
                if (!ddbVar.b0) {
                    ArrayList arrayList = hs3Var.b;
                    if (!ddbVar.u && storyItem.media != null) {
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            ddb ddbVar2 = (ddb) obj;
                            if (ddbVar2.g && ddbVar2.f == storyItem.id) {
                                arrayList2.add(ddbVar2);
                            }
                        }
                        hs3Var.c(arrayList2);
                        hs3Var.e(ddbVar);
                        ddbVar.b = Utilities.b.nextLong();
                        gs3 gs3Var = new gs3(ddbVar);
                        ddbVar.g = true;
                        gs3Var.G = true;
                        ddbVar.e = j3;
                        gs3Var.I = j3;
                        int i3 = storyItem.id;
                        ddbVar.f = i3;
                        gs3Var.H = i3;
                        long j4 = storyItem.expire_date * 1000;
                        ddbVar.J = j4;
                        gs3Var.L = j4;
                        TLRPC.MessageMedia messageMedia = storyItem.media;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            long j5 = document.id;
                            ddbVar.H = j5;
                            gs3Var.J = j5;
                        } else {
                            TLRPC.Photo photo = messageMedia.photo;
                            if (photo != null) {
                                long j6 = photo.id;
                                ddbVar.I = j6;
                                gs3Var.K = j6;
                            }
                        }
                        arrayList.remove(ddbVar);
                        arrayList.add(0, ddbVar);
                        hs3Var.a(gs3Var);
                    }
                }
                if (!dbbVar.b) {
                    ebbVar2.R = false;
                    ebbVar2.S = null;
                    return;
                }
                return;
            case 2:
                ((qbb) this.c).l(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 3:
                ArrayList arrayList3 = (ArrayList) this.d;
                long j7 = this.b;
                vi7 vi7Var = ((qbb) this.c).b;
                SQLiteDatabase sQLiteDatabase = vi7Var.b;
                try {
                    String join = TextUtils.join(", ", arrayList3);
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j7 + " AND story_id IN (" + join + ")").stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    vi7Var.p(th, true);
                    return;
                }
            case 4:
                long j8 = this.b;
                ((View) this.d).invalidate();
                fg7.s1(((ubb) this.c).a).O1().g0(j8, false);
                return;
            case 5:
                ((ueb) this.c).e(this.b, ((TLRPC.ChatFull) this.d).participants);
                return;
            case 6:
                x3c x3cVar = (x3c) this.c;
                long j9 = this.b;
                TLRPC.TL_messages_savedDialogsNotModified tL_messages_savedDialogsNotModified = (TLRPC.TL_messages_savedDialogsNotModified) this.d;
                x3cVar.c.put(j9, 0);
                ArrayList l = x3cVar.l(j9);
                if (l != null) {
                    j = l.size();
                } else {
                    j = 0;
                }
                if (j >= tL_messages_savedDialogsNotModified.count) {
                    x3cVar.d.put(j9, 1);
                    x3cVar.getUserConfig().j().edit().putBoolean("topics_end_reached_" + j9, true).apply();
                }
                x3cVar.getNotificationCenter().k(323, Long.valueOf(j9), Boolean.FALSE);
                return;
            case 7:
                x3c x3cVar2 = (x3c) this.c;
                long j10 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                x3cVar2.n.delete(j10);
                if (tLObject2 instanceof TLRPC.TL_messages_forumTopics) {
                    ArrayList<Long> arrayList4 = ((TLRPC.TL_messages_forumTopics) tLObject2).top_icons;
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList<>();
                    }
                    x3cVar2.f.k(j10, arrayList4);
                    x3cVar2.h.put(j10, System.currentTimeMillis());
                    x3cVar2.getNotificationCenter().k(323, Long.valueOf(j10), Boolean.FALSE);
                    return;
                }
                return;
            case 8:
                x3c x3cVar3 = (x3c) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                long j11 = this.b;
                fl6 fl6Var = x3cVar3.e;
                ArrayList arrayList6 = null;
                boolean z = false;
                for (int i4 = 0; i4 < arrayList5.size(); i4++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList5.get(i4);
                    fl6 fl6Var2 = (fl6) x3cVar3.b.f(j11);
                    if (fl6Var2 != null) {
                        TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) fl6Var2.f(tL_forumTopic.id);
                        if (tL_forumTopic2 != null && tL_forumTopic.top_message != -1 && tL_forumTopic.topMessage != null) {
                            fl6Var.l(x3c.p(tL_forumTopic2.top_message, j11));
                            TLRPC.Message message = tL_forumTopic.topMessage;
                            int i5 = message.id;
                            tL_forumTopic2.top_message = i5;
                            tL_forumTopic2.topMessage = message;
                            tL_forumTopic2.groupedMessages = tL_forumTopic.groupedMessages;
                            fl6Var.k(x3c.p(i5, j11), tL_forumTopic2);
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
                    x3cVar3.y(j11, true);
                }
                if (arrayList6 != null) {
                    x3cVar3.v(j11, arrayList6, null);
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
                String str = mhc.a;
                y74 y74Var = ((t74) ((clc) ((xhb) this.c).c)).a;
                kb3 kb3Var = y74Var.s;
                tj U = kb3Var.U();
                kb3Var.V(U, 26, new r82(U, obj2, j12));
                if (y74Var.T == obj2) {
                    y74Var.m.e(26, new dt3((byte) 19));
                    return;
                }
                return;
            default:
                e4d e4dVar = (e4d) this.c;
                d4d d4dVar = (d4d) this.d;
                long j13 = this.b;
                if (((d4d) e4dVar.c) == d4dVar) {
                    b4d b4dVar = (b4d) e4dVar.e;
                    if (b4dVar != null) {
                        gl.r(b4dVar);
                        e4dVar.e = null;
                    }
                    synchronized (j4d.y) {
                        j4d j4dVar = j4d.A;
                        if (j4dVar != null) {
                            j4dVar.q();
                            j4d.A = null;
                        }
                    }
                    e4dVar.c = null;
                    d4dVar.c.run(j13);
                    e4dVar.L();
                    return;
                }
                return;
        }
    }

    public lab(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
