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
public final class jfb implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public jfb(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        jfc jfcVar = (jfc) this.c;
        long j = this.b;
        efc efcVar = (efc) this.d;
        synchronized (jfcVar) {
            ArrayList arrayList = (ArrayList) jfcVar.J.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(efcVar);
                if (arrayList.isEmpty()) {
                    jfcVar.J.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateRichMessage tL_messages_translateRichMessage = new TLRPC.TL_messages_translateRichMessage();
        tL_messages_translateRichMessage.flags |= 1;
        tL_messages_translateRichMessage.peer = jfcVar.getMessagesController().j1(j);
        tL_messages_translateRichMessage.id = efcVar.b;
        tL_messages_translateRichMessage.to_lang = jfc.E(efcVar.d);
        int sendRequest = jfcVar.getConnectionsManager().sendRequest(tL_messages_translateRichMessage, new ef7(jfcVar, efcVar, j, (byte) 21));
        synchronized (jfcVar) {
            efcVar.f = sendRequest;
        }
    }

    private final void b() {
        int size;
        jfc jfcVar = (jfc) this.c;
        long j = this.b;
        dfc dfcVar = (dfc) this.d;
        synchronized (jfcVar) {
            ArrayList arrayList = (ArrayList) jfcVar.F.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(dfcVar);
                if (arrayList.isEmpty()) {
                    jfcVar.F.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
        tL_messages_translateText.flags |= 2;
        ArrayList arrayList2 = dfcVar.c;
        int size2 = arrayList2.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            Pair pair = (Pair) obj;
            gfc gfcVar = (gfc) pair.first;
            gfc gfcVar2 = (gfc) pair.second;
            TLRPC.TL_textWithEntities tL_textWithEntities = gfcVar.a;
            if (tL_textWithEntities != null && (gfcVar2 == null || gfcVar2.a == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities);
            }
            int size3 = gfcVar.b.size();
            if (gfcVar2 == null) {
                size = 0;
            } else {
                size = gfcVar2.b.size();
            }
            if (size3 != size) {
                ArrayList arrayList3 = gfcVar.b;
                int size4 = arrayList3.size();
                int i2 = 0;
                while (i2 < size4) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    tL_messages_translateText.text.add(((TLRPC.PollAnswer) obj2).text);
                }
            }
            TLRPC.TL_textWithEntities tL_textWithEntities2 = gfcVar.c;
            if (tL_textWithEntities2 != null && (gfcVar2 == null || gfcVar2.c == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities2);
            }
        }
        tL_messages_translateText.to_lang = jfc.E(dfcVar.e);
        int sendRequest = jfcVar.getConnectionsManager().sendRequest(tL_messages_translateText, new ef7(jfcVar, dfcVar, j, (byte) 20));
        synchronized (jfcVar) {
            dfcVar.h = sendRequest;
        }
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                cgb cgbVar = (cgb) this.c;
                long j2 = this.b;
                TLObject tLObject = (TLObject) this.d;
                int i = cgbVar.a;
                cgbVar.C.remove(Long.valueOf(j2));
                if (tLObject != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject;
                    mj7.s1(i).k4(tL_stories_peerStories.users, false);
                    TLRPC.User X1 = mj7.s1(i).X1(Long.valueOf(j2));
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    cgbVar.i.k(si3.n(peerStories.peer), peerStories);
                    if (X1 != null && (cgbVar.N(X1) || X1.self)) {
                        cgbVar.f(peerStories);
                        ngb ngbVar = cgbVar.k;
                        ngbVar.b.a.b(new mgb(ngbVar, peerStories, (byte) 1));
                    }
                    StringBuilder o = dt8.o(j2, "StoriesController processAllStoriesResponse dialogId=", " overwrite stories ");
                    o.append(tL_stories_peerStories.stories.stories.size());
                    cg4.b(o.toString());
                    sv7.f(i).k(330, new Object[0]);
                    return;
                }
                return;
            case 1:
                bgb bgbVar = (bgb) this.c;
                long j3 = this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                cgb cgbVar2 = bgbVar.N;
                au3 au3Var = cgbVar2.w;
                bgbVar.d = true;
                gib gibVar = bgbVar.c;
                if (gibVar.w) {
                    au3Var.b(gibVar);
                }
                gibVar.w = false;
                gibVar.x = null;
                if (!gibVar.b0) {
                    ArrayList arrayList = au3Var.b;
                    if (!gibVar.u && storyItem.media != null) {
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            gib gibVar2 = (gib) obj;
                            if (gibVar2.g && gibVar2.f == storyItem.id) {
                                arrayList2.add(gibVar2);
                            }
                        }
                        au3Var.c(arrayList2);
                        au3Var.e(gibVar);
                        gibVar.b = Utilities.b.nextLong();
                        zt3 zt3Var = new zt3(gibVar);
                        gibVar.g = true;
                        zt3Var.G = true;
                        gibVar.e = j3;
                        zt3Var.I = j3;
                        int i3 = storyItem.id;
                        gibVar.f = i3;
                        zt3Var.H = i3;
                        long j4 = storyItem.expire_date * 1000;
                        gibVar.J = j4;
                        zt3Var.L = j4;
                        TLRPC.MessageMedia messageMedia = storyItem.media;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            long j5 = document.id;
                            gibVar.H = j5;
                            zt3Var.J = j5;
                        } else {
                            TLRPC.Photo photo = messageMedia.photo;
                            if (photo != null) {
                                long j6 = photo.id;
                                gibVar.I = j6;
                                zt3Var.K = j6;
                            }
                        }
                        arrayList.remove(gibVar);
                        arrayList.add(0, gibVar);
                        au3Var.a(zt3Var);
                    }
                }
                if (!bgbVar.b) {
                    cgbVar2.R = false;
                    cgbVar2.S = null;
                    return;
                }
                return;
            case 2:
                ((ngb) this.c).l(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 3:
                ArrayList arrayList3 = (ArrayList) this.d;
                long j7 = this.b;
                am7 am7Var = ((ngb) this.c).b;
                SQLiteDatabase sQLiteDatabase = am7Var.b;
                try {
                    String join = TextUtils.join(", ", arrayList3);
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j7 + " AND story_id IN (" + join + ")").stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    am7Var.p(th, true);
                    return;
                }
            case 4:
                long j8 = this.b;
                ((View) this.d).invalidate();
                mj7.s1(((rgb) this.c).a).O1().g0(j8, false);
                return;
            case 5:
                ((vjb) this.c).e(this.b, ((TLRPC.ChatFull) this.d).participants);
                return;
            case 6:
                b9c b9cVar = (b9c) this.c;
                long j9 = this.b;
                TLRPC.TL_messages_savedDialogsNotModified tL_messages_savedDialogsNotModified = (TLRPC.TL_messages_savedDialogsNotModified) this.d;
                b9cVar.c.put(j9, 0);
                ArrayList l = b9cVar.l(j9);
                if (l != null) {
                    j = l.size();
                } else {
                    j = 0;
                }
                if (j >= tL_messages_savedDialogsNotModified.count) {
                    b9cVar.d.put(j9, 1);
                    b9cVar.getUserConfig().j().edit().putBoolean("topics_end_reached_" + j9, true).apply();
                }
                b9cVar.getNotificationCenter().k(325, Long.valueOf(j9), Boolean.FALSE);
                return;
            case 7:
                b9c b9cVar2 = (b9c) this.c;
                long j10 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                b9cVar2.n.delete(j10);
                if (tLObject2 instanceof TLRPC.TL_messages_forumTopics) {
                    ArrayList<Long> arrayList4 = ((TLRPC.TL_messages_forumTopics) tLObject2).top_icons;
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList<>();
                    }
                    b9cVar2.f.k(j10, arrayList4);
                    b9cVar2.h.put(j10, System.currentTimeMillis());
                    b9cVar2.getNotificationCenter().k(325, Long.valueOf(j10), Boolean.FALSE);
                    return;
                }
                return;
            case 8:
                b9c b9cVar3 = (b9c) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                long j11 = this.b;
                uo6 uo6Var = b9cVar3.e;
                ArrayList arrayList6 = null;
                boolean z = false;
                for (int i4 = 0; i4 < arrayList5.size(); i4++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList5.get(i4);
                    uo6 uo6Var2 = (uo6) b9cVar3.b.f(j11);
                    if (uo6Var2 != null) {
                        TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) uo6Var2.f(tL_forumTopic.id);
                        if (tL_forumTopic2 != null && tL_forumTopic.top_message != -1 && tL_forumTopic.topMessage != null) {
                            uo6Var.l(b9c.p(tL_forumTopic2.top_message, j11));
                            TLRPC.Message message = tL_forumTopic.topMessage;
                            int i5 = message.id;
                            tL_forumTopic2.top_message = i5;
                            tL_forumTopic2.topMessage = message;
                            tL_forumTopic2.groupedMessages = tL_forumTopic.groupedMessages;
                            uo6Var.k(b9c.p(i5, j11), tL_forumTopic2);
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
                    b9cVar3.y(j11, true);
                }
                if (arrayList6 != null) {
                    b9cVar3.v(j11, arrayList6, null);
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
                String str = pmc.a;
                r94 r94Var = ((m94) ((hqc) ((sgc) this.c).c)).a;
                zc3 zc3Var = r94Var.s;
                ok U = zc3Var.U();
                zc3Var.V(U, 26, new l92(U, obj2, j12));
                if (r94Var.T == obj2) {
                    r94Var.m.e(26, new wu3((byte) 19));
                    return;
                }
                return;
            default:
                q9d q9dVar = (q9d) this.c;
                p9d p9dVar = (p9d) this.d;
                long j13 = this.b;
                if (((p9d) q9dVar.b) == p9dVar) {
                    n9d n9dVar = (n9d) q9dVar.d;
                    if (n9dVar != null) {
                        bm.r(n9dVar);
                        q9dVar.d = null;
                    }
                    synchronized (u9d.y) {
                        u9d u9dVar = u9d.A;
                        if (u9dVar != null) {
                            u9dVar.q();
                            u9d.A = null;
                        }
                    }
                    q9dVar.b = null;
                    p9dVar.c.run(j13);
                    q9dVar.r();
                    return;
                }
                return;
        }
    }

    public jfb(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
