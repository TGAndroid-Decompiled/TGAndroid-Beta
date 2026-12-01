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
public final class hab implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public hab(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        aac aacVar = (aac) this.c;
        long j = this.b;
        v9c v9cVar = (v9c) this.d;
        synchronized (aacVar) {
            ArrayList arrayList = (ArrayList) aacVar.I.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(v9cVar);
                if (arrayList.isEmpty()) {
                    aacVar.I.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateRichMessage tL_messages_translateRichMessage = new TLRPC.TL_messages_translateRichMessage();
        tL_messages_translateRichMessage.flags |= 1;
        tL_messages_translateRichMessage.peer = aacVar.getMessagesController().j1(j);
        tL_messages_translateRichMessage.id = v9cVar.b;
        tL_messages_translateRichMessage.to_lang = aac.D(v9cVar.d);
        int sendRequest = aacVar.getConnectionsManager().sendRequest(tL_messages_translateRichMessage, new zb7(aacVar, v9cVar, j, (byte) 21));
        synchronized (aacVar) {
            v9cVar.f = sendRequest;
        }
    }

    private final void b() {
        int size;
        aac aacVar = (aac) this.c;
        long j = this.b;
        u9c u9cVar = (u9c) this.d;
        synchronized (aacVar) {
            ArrayList arrayList = (ArrayList) aacVar.E.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(u9cVar);
                if (arrayList.isEmpty()) {
                    aacVar.E.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
        tL_messages_translateText.flags |= 2;
        ArrayList arrayList2 = u9cVar.c;
        int size2 = arrayList2.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            Pair pair = (Pair) obj;
            x9c x9cVar = (x9c) pair.first;
            x9c x9cVar2 = (x9c) pair.second;
            TLRPC.TL_textWithEntities tL_textWithEntities = x9cVar.a;
            if (tL_textWithEntities != null && (x9cVar2 == null || x9cVar2.a == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities);
            }
            int size3 = x9cVar.b.size();
            if (x9cVar2 == null) {
                size = 0;
            } else {
                size = x9cVar2.b.size();
            }
            if (size3 != size) {
                ArrayList arrayList3 = x9cVar.b;
                int size4 = arrayList3.size();
                int i2 = 0;
                while (i2 < size4) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    tL_messages_translateText.text.add(((TLRPC.PollAnswer) obj2).text);
                }
            }
            TLRPC.TL_textWithEntities tL_textWithEntities2 = x9cVar.c;
            if (tL_textWithEntities2 != null && (x9cVar2 == null || x9cVar2.c == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities2);
            }
        }
        tL_messages_translateText.to_lang = aac.D(u9cVar.e);
        int sendRequest = aacVar.getConnectionsManager().sendRequest(tL_messages_translateText, new zb7(aacVar, u9cVar, j, (byte) 20));
        synchronized (aacVar) {
            u9cVar.h = sendRequest;
        }
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                abb abbVar = (abb) this.c;
                long j2 = this.b;
                TLObject tLObject = (TLObject) this.d;
                int i = abbVar.a;
                abbVar.C.remove(Long.valueOf(j2));
                if (tLObject != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject;
                    fg7.s1(i).j4(tL_stories_peerStories.users, false);
                    TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(j2));
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    abbVar.i.k(bh3.n(peerStories.peer), peerStories);
                    if (X1 != null && (abbVar.N(X1) || X1.self)) {
                        abbVar.f(peerStories);
                        mbb mbbVar = abbVar.k;
                        mbbVar.b.a.c(new kbb(mbbVar, peerStories, (byte) 1));
                    }
                    StringBuilder o = vo8.o(j2, "StoriesController processAllStoriesResponse dialogId=", " overwrite stories ");
                    o.append(tL_stories_peerStories.stories.stories.size());
                    zd4.b(o.toString());
                    kr7.f(i).k(328, new Object[0]);
                    return;
                }
                return;
            case 1:
                zab zabVar = (zab) this.c;
                long j3 = this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                abb abbVar2 = zabVar.N;
                hs3 hs3Var = abbVar2.w;
                zabVar.d = true;
                zcb zcbVar = zabVar.c;
                if (zcbVar.w) {
                    hs3Var.b(zcbVar);
                }
                zcbVar.w = false;
                zcbVar.x = null;
                if (!zcbVar.b0) {
                    ArrayList arrayList = hs3Var.b;
                    if (!zcbVar.u && storyItem.media != null) {
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            zcb zcbVar2 = (zcb) obj;
                            if (zcbVar2.g && zcbVar2.f == storyItem.id) {
                                arrayList2.add(zcbVar2);
                            }
                        }
                        hs3Var.c(arrayList2);
                        hs3Var.e(zcbVar);
                        zcbVar.b = Utilities.b.nextLong();
                        gs3 gs3Var = new gs3(zcbVar);
                        zcbVar.g = true;
                        gs3Var.G = true;
                        zcbVar.e = j3;
                        gs3Var.I = j3;
                        int i3 = storyItem.id;
                        zcbVar.f = i3;
                        gs3Var.H = i3;
                        long j4 = storyItem.expire_date * 1000;
                        zcbVar.J = j4;
                        gs3Var.L = j4;
                        TLRPC.MessageMedia messageMedia = storyItem.media;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            long j5 = document.id;
                            zcbVar.H = j5;
                            gs3Var.J = j5;
                        } else {
                            TLRPC.Photo photo = messageMedia.photo;
                            if (photo != null) {
                                long j6 = photo.id;
                                zcbVar.I = j6;
                                gs3Var.K = j6;
                            }
                        }
                        arrayList.remove(zcbVar);
                        arrayList.add(0, zcbVar);
                        hs3Var.a(gs3Var);
                    }
                }
                if (!zabVar.b) {
                    abbVar2.R = false;
                    abbVar2.S = null;
                    return;
                }
                return;
            case 2:
                ((mbb) this.c).l(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 3:
                ArrayList arrayList3 = (ArrayList) this.d;
                long j7 = this.b;
                ui7 ui7Var = ((mbb) this.c).b;
                SQLiteDatabase sQLiteDatabase = ui7Var.b;
                try {
                    String join = TextUtils.join(", ", arrayList3);
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j7 + " AND story_id IN (" + join + ")").stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    ui7Var.p(th, true);
                    return;
                }
            case 4:
                long j8 = this.b;
                ((View) this.d).invalidate();
                fg7.s1(((qbb) this.c).a).O1().g0(j8, false);
                return;
            case 5:
                ((qeb) this.c).e(this.b, ((TLRPC.ChatFull) this.d).participants);
                return;
            case 6:
                s3c s3cVar = (s3c) this.c;
                long j9 = this.b;
                TLRPC.TL_messages_savedDialogsNotModified tL_messages_savedDialogsNotModified = (TLRPC.TL_messages_savedDialogsNotModified) this.d;
                s3cVar.c.put(j9, 0);
                ArrayList l = s3cVar.l(j9);
                if (l != null) {
                    j = l.size();
                } else {
                    j = 0;
                }
                if (j >= tL_messages_savedDialogsNotModified.count) {
                    s3cVar.d.put(j9, 1);
                    s3cVar.getUserConfig().j().edit().putBoolean("topics_end_reached_" + j9, true).apply();
                }
                s3cVar.getNotificationCenter().k(323, Long.valueOf(j9), Boolean.FALSE);
                return;
            case 7:
                s3c s3cVar2 = (s3c) this.c;
                long j10 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                s3cVar2.n.delete(j10);
                if (tLObject2 instanceof TLRPC.TL_messages_forumTopics) {
                    ArrayList<Long> arrayList4 = ((TLRPC.TL_messages_forumTopics) tLObject2).top_icons;
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList<>();
                    }
                    s3cVar2.f.k(j10, arrayList4);
                    s3cVar2.h.put(j10, System.currentTimeMillis());
                    s3cVar2.getNotificationCenter().k(323, Long.valueOf(j10), Boolean.FALSE);
                    return;
                }
                return;
            case 8:
                s3c s3cVar3 = (s3c) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                long j11 = this.b;
                fl6 fl6Var = s3cVar3.e;
                ArrayList arrayList6 = null;
                boolean z = false;
                for (int i4 = 0; i4 < arrayList5.size(); i4++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList5.get(i4);
                    fl6 fl6Var2 = (fl6) s3cVar3.b.f(j11);
                    if (fl6Var2 != null) {
                        TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) fl6Var2.f(tL_forumTopic.id);
                        if (tL_forumTopic2 != null && tL_forumTopic.top_message != -1 && tL_forumTopic.topMessage != null) {
                            fl6Var.l(s3c.p(tL_forumTopic2.top_message, j11));
                            TLRPC.Message message = tL_forumTopic.topMessage;
                            int i5 = message.id;
                            tL_forumTopic2.top_message = i5;
                            tL_forumTopic2.topMessage = message;
                            tL_forumTopic2.groupedMessages = tL_forumTopic.groupedMessages;
                            fl6Var.k(s3c.p(i5, j11), tL_forumTopic2);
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
                    s3cVar3.y(j11, true);
                }
                if (arrayList6 != null) {
                    s3cVar3.v(j11, arrayList6, null);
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
                String str = ghc.a;
                y74 y74Var = ((t74) ((wkc) ((thb) this.c).c)).a;
                kb3 kb3Var = y74Var.s;
                tj U = kb3Var.U();
                kb3Var.V(U, 26, new r82(U, obj2, j12));
                if (y74Var.T == obj2) {
                    y74Var.m.e(26, new dt3((byte) 19));
                    return;
                }
                return;
            default:
                a4d a4dVar = (a4d) this.c;
                z3d z3dVar = (z3d) this.d;
                long j13 = this.b;
                if (((z3d) a4dVar.c) == z3dVar) {
                    x3d x3dVar = (x3d) a4dVar.e;
                    if (x3dVar != null) {
                        gl.r(x3dVar);
                        a4dVar.e = null;
                    }
                    synchronized (e4d.y) {
                        e4d e4dVar = e4d.A;
                        if (e4dVar != null) {
                            e4dVar.q();
                            e4d.A = null;
                        }
                    }
                    a4dVar.c = null;
                    z3dVar.c.run(j13);
                    a4dVar.L();
                    return;
                }
                return;
        }
    }

    public hab(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
