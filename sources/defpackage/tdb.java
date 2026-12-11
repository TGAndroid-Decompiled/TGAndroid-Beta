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
public final class tdb implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public tdb(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        hdc hdcVar = (hdc) this.c;
        long j = this.b;
        cdc cdcVar = (cdc) this.d;
        synchronized (hdcVar) {
            ArrayList arrayList = (ArrayList) hdcVar.J.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(cdcVar);
                if (arrayList.isEmpty()) {
                    hdcVar.J.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateRichMessage tL_messages_translateRichMessage = new TLRPC.TL_messages_translateRichMessage();
        tL_messages_translateRichMessage.flags |= 1;
        tL_messages_translateRichMessage.peer = hdcVar.getMessagesController().j1(j);
        tL_messages_translateRichMessage.id = cdcVar.b;
        tL_messages_translateRichMessage.to_lang = hdc.E(cdcVar.d);
        int sendRequest = hdcVar.getConnectionsManager().sendRequest(tL_messages_translateRichMessage, new de7(hdcVar, cdcVar, j, (byte) 21));
        synchronized (hdcVar) {
            cdcVar.f = sendRequest;
        }
    }

    private final void b() {
        int size;
        hdc hdcVar = (hdc) this.c;
        long j = this.b;
        bdc bdcVar = (bdc) this.d;
        synchronized (hdcVar) {
            ArrayList arrayList = (ArrayList) hdcVar.F.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(bdcVar);
                if (arrayList.isEmpty()) {
                    hdcVar.F.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
        tL_messages_translateText.flags |= 2;
        ArrayList arrayList2 = bdcVar.c;
        int size2 = arrayList2.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            Pair pair = (Pair) obj;
            edc edcVar = (edc) pair.first;
            edc edcVar2 = (edc) pair.second;
            TLRPC.TL_textWithEntities tL_textWithEntities = edcVar.a;
            if (tL_textWithEntities != null && (edcVar2 == null || edcVar2.a == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities);
            }
            int size3 = edcVar.b.size();
            if (edcVar2 == null) {
                size = 0;
            } else {
                size = edcVar2.b.size();
            }
            if (size3 != size) {
                ArrayList arrayList3 = edcVar.b;
                int size4 = arrayList3.size();
                int i2 = 0;
                while (i2 < size4) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    tL_messages_translateText.text.add(((TLRPC.PollAnswer) obj2).text);
                }
            }
            TLRPC.TL_textWithEntities tL_textWithEntities2 = edcVar.c;
            if (tL_textWithEntities2 != null && (edcVar2 == null || edcVar2.c == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities2);
            }
        }
        tL_messages_translateText.to_lang = hdc.E(bdcVar.e);
        int sendRequest = hdcVar.getConnectionsManager().sendRequest(tL_messages_translateText, new de7(hdcVar, bdcVar, j, (byte) 20));
        synchronized (hdcVar) {
            bdcVar.h = sendRequest;
        }
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                meb mebVar = (meb) this.c;
                long j2 = this.b;
                TLObject tLObject = (TLObject) this.d;
                int i = mebVar.a;
                mebVar.C.remove(Long.valueOf(j2));
                if (tLObject != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject;
                    li7.s1(i).k4(tL_stories_peerStories.users, false);
                    TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(j2));
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    mebVar.i.k(fi3.n(peerStories.peer), peerStories);
                    if (X1 != null && (mebVar.N(X1) || X1.self)) {
                        mebVar.f(peerStories);
                        xeb xebVar = mebVar.k;
                        xebVar.b.a.b(new web(xebVar, peerStories, (byte) 1));
                    }
                    StringBuilder o = zr8.o(j2, "StoriesController processAllStoriesResponse dialogId=", " overwrite stories ");
                    o.append(tL_stories_peerStories.stories.stories.size());
                    lf4.b(o.toString());
                    ru7.f(i).k(330, new Object[0]);
                    return;
                }
                return;
            case 1:
                leb lebVar = (leb) this.c;
                long j3 = this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                meb mebVar2 = lebVar.N;
                jt3 jt3Var = mebVar2.w;
                lebVar.d = true;
                kgb kgbVar = lebVar.c;
                if (kgbVar.w) {
                    jt3Var.b(kgbVar);
                }
                kgbVar.w = false;
                kgbVar.x = null;
                if (!kgbVar.b0) {
                    ArrayList arrayList = jt3Var.b;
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
                        jt3Var.c(arrayList2);
                        jt3Var.e(kgbVar);
                        kgbVar.b = Utilities.b.nextLong();
                        it3 it3Var = new it3(kgbVar);
                        kgbVar.g = true;
                        it3Var.G = true;
                        kgbVar.e = j3;
                        it3Var.I = j3;
                        int i3 = storyItem.id;
                        kgbVar.f = i3;
                        it3Var.H = i3;
                        long j4 = storyItem.expire_date * 1000;
                        kgbVar.J = j4;
                        it3Var.L = j4;
                        TLRPC.MessageMedia messageMedia = storyItem.media;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            long j5 = document.id;
                            kgbVar.H = j5;
                            it3Var.J = j5;
                        } else {
                            TLRPC.Photo photo = messageMedia.photo;
                            if (photo != null) {
                                long j6 = photo.id;
                                kgbVar.I = j6;
                                it3Var.K = j6;
                            }
                        }
                        arrayList.remove(kgbVar);
                        arrayList.add(0, kgbVar);
                        jt3Var.a(it3Var);
                    }
                }
                if (!lebVar.b) {
                    mebVar2.R = false;
                    mebVar2.S = null;
                    return;
                }
                return;
            case 2:
                ((xeb) this.c).l(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 3:
                ArrayList arrayList3 = (ArrayList) this.d;
                long j7 = this.b;
                zk7 zk7Var = ((xeb) this.c).b;
                SQLiteDatabase sQLiteDatabase = zk7Var.b;
                try {
                    String join = TextUtils.join(", ", arrayList3);
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j7 + " AND story_id IN (" + join + ")").stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    zk7Var.p(th, true);
                    return;
                }
            case 4:
                long j8 = this.b;
                ((View) this.d).invalidate();
                li7.s1(((bfb) this.c).a).O1().g0(j8, false);
                return;
            case 5:
                ((zhb) this.c).e(this.b, ((TLRPC.ChatFull) this.d).participants);
                return;
            case 6:
                z6c z6cVar = (z6c) this.c;
                long j9 = this.b;
                TLRPC.TL_messages_savedDialogsNotModified tL_messages_savedDialogsNotModified = (TLRPC.TL_messages_savedDialogsNotModified) this.d;
                z6cVar.c.put(j9, 0);
                ArrayList l = z6cVar.l(j9);
                if (l != null) {
                    j = l.size();
                } else {
                    j = 0;
                }
                if (j >= tL_messages_savedDialogsNotModified.count) {
                    z6cVar.d.put(j9, 1);
                    z6cVar.getUserConfig().j().edit().putBoolean("topics_end_reached_" + j9, true).apply();
                }
                z6cVar.getNotificationCenter().k(325, Long.valueOf(j9), Boolean.FALSE);
                return;
            case 7:
                z6c z6cVar2 = (z6c) this.c;
                long j10 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                z6cVar2.n.delete(j10);
                if (tLObject2 instanceof TLRPC.TL_messages_forumTopics) {
                    ArrayList<Long> arrayList4 = ((TLRPC.TL_messages_forumTopics) tLObject2).top_icons;
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList<>();
                    }
                    z6cVar2.f.k(j10, arrayList4);
                    z6cVar2.h.put(j10, System.currentTimeMillis());
                    z6cVar2.getNotificationCenter().k(325, Long.valueOf(j10), Boolean.FALSE);
                    return;
                }
                return;
            case 8:
                z6c z6cVar3 = (z6c) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                long j11 = this.b;
                vn6 vn6Var = z6cVar3.e;
                ArrayList arrayList6 = null;
                boolean z = false;
                for (int i4 = 0; i4 < arrayList5.size(); i4++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList5.get(i4);
                    vn6 vn6Var2 = (vn6) z6cVar3.b.f(j11);
                    if (vn6Var2 != null) {
                        TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) vn6Var2.f(tL_forumTopic.id);
                        if (tL_forumTopic2 != null && tL_forumTopic.top_message != -1 && tL_forumTopic.topMessage != null) {
                            vn6Var.l(z6c.p(tL_forumTopic2.top_message, j11));
                            TLRPC.Message message = tL_forumTopic.topMessage;
                            int i5 = message.id;
                            tL_forumTopic2.top_message = i5;
                            tL_forumTopic2.topMessage = message;
                            tL_forumTopic2.groupedMessages = tL_forumTopic.groupedMessages;
                            vn6Var.k(z6c.p(i5, j11), tL_forumTopic2);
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
                    z6cVar3.y(j11, true);
                }
                if (arrayList6 != null) {
                    z6cVar3.v(j11, arrayList6, null);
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
                String str = nkc.a;
                a94 a94Var = ((v84) ((eoc) ((qec) this.c).c)).a;
                lc3 lc3Var = a94Var.s;
                nk U = lc3Var.U();
                lc3Var.V(U, 26, new l92(U, obj2, j12));
                if (a94Var.T == obj2) {
                    a94Var.m.e(26, new fu3((byte) 19));
                    return;
                }
                return;
            default:
                k7d k7dVar = (k7d) this.c;
                j7d j7dVar = (j7d) this.d;
                long j13 = this.b;
                if (((j7d) k7dVar.b) == j7dVar) {
                    h7d h7dVar = (h7d) k7dVar.d;
                    if (h7dVar != null) {
                        am.r(h7dVar);
                        k7dVar.d = null;
                    }
                    synchronized (o7d.y) {
                        o7d o7dVar = o7d.A;
                        if (o7dVar != null) {
                            o7dVar.q();
                            o7d.A = null;
                        }
                    }
                    k7dVar.b = null;
                    j7dVar.c.run(j13);
                    k7dVar.p();
                    return;
                }
                return;
        }
    }

    public tdb(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
