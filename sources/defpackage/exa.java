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
public final class exa implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public exa(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        boc bocVar = (boc) this.c;
        long j = this.b;
        wnc wncVar = (wnc) this.d;
        synchronized (bocVar) {
            ArrayList arrayList = (ArrayList) bocVar.M.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(wncVar);
                if (arrayList.isEmpty()) {
                    bocVar.M.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateRichMessage tL_messages_translateRichMessage = new TLRPC.TL_messages_translateRichMessage();
        tL_messages_translateRichMessage.flags |= 1;
        tL_messages_translateRichMessage.peer = bocVar.getMessagesController().j1(j);
        tL_messages_translateRichMessage.id = wncVar.b;
        tL_messages_translateRichMessage.to_lang = boc.E(wncVar.d);
        int sendRequest = bocVar.getConnectionsManager().sendRequest(tL_messages_translateRichMessage, new vk7(bocVar, wncVar, j, (byte) 21));
        synchronized (bocVar) {
            wncVar.f = sendRequest;
        }
    }

    private final void b() {
        int size;
        boc bocVar = (boc) this.c;
        long j = this.b;
        vnc vncVar = (vnc) this.d;
        synchronized (bocVar) {
            ArrayList arrayList = (ArrayList) bocVar.I.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(vncVar);
                if (arrayList.isEmpty()) {
                    bocVar.I.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
        tL_messages_translateText.flags |= 2;
        ArrayList arrayList2 = vncVar.c;
        int size2 = arrayList2.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            Pair pair = (Pair) obj;
            ync yncVar = (ync) pair.first;
            ync yncVar2 = (ync) pair.second;
            TLRPC.TL_textWithEntities tL_textWithEntities = yncVar.a;
            if (tL_textWithEntities != null && (yncVar2 == null || yncVar2.a == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities);
            }
            int size3 = yncVar.b.size();
            if (yncVar2 == null) {
                size = 0;
            } else {
                size = yncVar2.b.size();
            }
            if (size3 != size) {
                ArrayList arrayList3 = yncVar.b;
                int size4 = arrayList3.size();
                int i2 = 0;
                while (i2 < size4) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    tL_messages_translateText.text.add(((TLRPC.PollAnswer) obj2).text);
                }
            }
            TLRPC.TL_textWithEntities tL_textWithEntities2 = yncVar.c;
            if (tL_textWithEntities2 != null && (yncVar2 == null || yncVar2.c == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities2);
            }
        }
        tL_messages_translateText.to_lang = boc.E(vncVar.e);
        int sendRequest = bocVar.getConnectionsManager().sendRequest(tL_messages_translateText, new vk7(bocVar, vncVar, j, (byte) 20));
        synchronized (bocVar) {
            vncVar.h = sendRequest;
        }
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                ((m0b) this.c).i1.presentFragment(zw1.ja(((ug7) this.d).f1(), this.b));
                return;
            case 1:
                pcb pcbVar = (pcb) this.c;
                long j2 = this.b;
                ((k21) this.d).c(false);
                pcbVar.v2((int) j2, pcbVar.getContext(), true);
                return;
            case 2:
                pcb pcbVar2 = (pcb) this.c;
                long j3 = this.b;
                Runnable runnable = (Runnable) this.d;
                pcbVar2.v2((int) j3, pcbVar2.getContext(), true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                long j4 = this.b;
                TL_stories.Boost boost = (TL_stories.Boost) this.d;
                jz0 jz0Var = ((jz0[]) this.c)[0];
                if (jz0Var != null) {
                    jz0Var.dismiss();
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(zw1.ja(boost.giveaway_msg_id, j4));
                    return;
                }
                return;
            case 4:
                ((lkb) this.c).J1((TLRPC.TL_messages_emojiGroups) this.d, this.b);
                return;
            case 5:
                vnb vnbVar = (vnb) this.c;
                long j5 = this.b;
                TLObject tLObject = (TLObject) this.d;
                int i = vnbVar.a;
                vnbVar.C.remove(Long.valueOf(j5));
                if (tLObject != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject;
                    ep7.s1(i).k4(tL_stories_peerStories.users, false);
                    TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(j5));
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    vnbVar.i.k(gl3.n(peerStories.peer), peerStories);
                    if (X1 != null && (vnbVar.N(X1) || X1.self)) {
                        vnbVar.f(peerStories);
                        gob gobVar = vnbVar.k;
                        gobVar.b.a.b(new fob(gobVar, peerStories, (byte) 1));
                    }
                    StringBuilder o = wz8.o(j5, "StoriesController processAllStoriesResponse dialogId=", " overwrite stories ");
                    o.append(tL_stories_peerStories.stories.stories.size());
                    pj4.b(o.toString());
                    v18.f(i).k(330, new Object[0]);
                    return;
                }
                return;
            case 6:
                unb unbVar = (unb) this.c;
                long j6 = this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                vnb vnbVar2 = unbVar.Q;
                qw3 qw3Var = vnbVar2.w;
                unbVar.d = true;
                aqb aqbVar = unbVar.c;
                if (aqbVar.w) {
                    qw3Var.b(aqbVar);
                }
                aqbVar.w = false;
                aqbVar.x = null;
                if (!aqbVar.b0) {
                    ArrayList arrayList = qw3Var.b;
                    if (!aqbVar.u && storyItem.media != null) {
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            aqb aqbVar2 = (aqb) obj;
                            if (aqbVar2.g && aqbVar2.f == storyItem.id) {
                                arrayList2.add(aqbVar2);
                            }
                        }
                        qw3Var.c(arrayList2);
                        qw3Var.e(aqbVar);
                        aqbVar.b = Utilities.b.nextLong();
                        pw3 pw3Var = new pw3(aqbVar);
                        aqbVar.g = true;
                        pw3Var.G = true;
                        aqbVar.e = j6;
                        pw3Var.I = j6;
                        int i3 = storyItem.id;
                        aqbVar.f = i3;
                        pw3Var.H = i3;
                        long j7 = storyItem.expire_date * 1000;
                        aqbVar.J = j7;
                        pw3Var.L = j7;
                        TLRPC.MessageMedia messageMedia = storyItem.media;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            long j8 = document.id;
                            aqbVar.H = j8;
                            pw3Var.J = j8;
                        } else {
                            TLRPC.Photo photo = messageMedia.photo;
                            if (photo != null) {
                                long j9 = photo.id;
                                aqbVar.I = j9;
                                pw3Var.K = j9;
                            }
                        }
                        arrayList.remove(aqbVar);
                        arrayList.add(0, aqbVar);
                        qw3Var.a(pw3Var);
                    }
                }
                if (!unbVar.b) {
                    vnbVar2.R = false;
                    vnbVar2.S = null;
                    return;
                }
                return;
            case 7:
                ((gob) this.c).l(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 8:
                ArrayList arrayList3 = (ArrayList) this.d;
                long j10 = this.b;
                sr7 sr7Var = ((gob) this.c).b;
                SQLiteDatabase sQLiteDatabase = sr7Var.b;
                try {
                    String join = TextUtils.join(", ", arrayList3);
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j10 + " AND story_id IN (" + join + ")").stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    sr7Var.p(th, true);
                    return;
                }
            case 9:
                long j11 = this.b;
                ((View) this.d).invalidate();
                ep7.s1(((lob) this.c).a).O1().g0(j11, false);
                return;
            case 10:
                ((prb) this.c).e(this.b, ((TLRPC.ChatFull) this.d).participants);
                return;
            case 11:
                khc khcVar = (khc) this.c;
                long j12 = this.b;
                TLRPC.TL_messages_savedDialogsNotModified tL_messages_savedDialogsNotModified = (TLRPC.TL_messages_savedDialogsNotModified) this.d;
                khcVar.c.put(j12, 0);
                ArrayList l = khcVar.l(j12);
                if (l != null) {
                    j = l.size();
                } else {
                    j = 0;
                }
                if (j >= tL_messages_savedDialogsNotModified.count) {
                    khcVar.d.put(j12, 1);
                    khcVar.getUserConfig().j().edit().putBoolean("topics_end_reached_" + j12, true).apply();
                }
                khcVar.getNotificationCenter().k(325, Long.valueOf(j12), Boolean.FALSE);
                return;
            case 12:
                khc khcVar2 = (khc) this.c;
                long j13 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                khcVar2.n.delete(j13);
                if (tLObject2 instanceof TLRPC.TL_messages_forumTopics) {
                    ArrayList<Long> arrayList4 = ((TLRPC.TL_messages_forumTopics) tLObject2).top_icons;
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList<>();
                    }
                    khcVar2.f.k(j13, arrayList4);
                    khcVar2.h.put(j13, System.currentTimeMillis());
                    khcVar2.getNotificationCenter().k(325, Long.valueOf(j13), Boolean.FALSE);
                    return;
                }
                return;
            case 13:
                khc khcVar3 = (khc) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                long j14 = this.b;
                cu6 cu6Var = khcVar3.e;
                ArrayList arrayList6 = null;
                boolean z = false;
                for (int i4 = 0; i4 < arrayList5.size(); i4++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList5.get(i4);
                    cu6 cu6Var2 = (cu6) khcVar3.b.f(j14);
                    if (cu6Var2 != null) {
                        TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) cu6Var2.f(tL_forumTopic.id);
                        if (tL_forumTopic2 != null && tL_forumTopic.top_message != -1 && tL_forumTopic.topMessage != null) {
                            cu6Var.l(khc.p(tL_forumTopic2.top_message, j14));
                            TLRPC.Message message = tL_forumTopic.topMessage;
                            int i5 = message.id;
                            tL_forumTopic2.top_message = i5;
                            tL_forumTopic2.topMessage = message;
                            tL_forumTopic2.groupedMessages = tL_forumTopic.groupedMessages;
                            cu6Var.k(khc.p(i5, j14), tL_forumTopic2);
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
                    khcVar3.y(j14, true);
                }
                if (arrayList6 != null) {
                    khcVar3.v(j14, arrayList6, null);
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
                String str = ovc.a;
                vc4 vc4Var = ((pc4) ((n0d) ((iga) this.c).c)).a;
                je3 je3Var = vc4Var.s;
                pk U = je3Var.U();
                je3Var.V(U, 26, new oa2(U, obj2, j15));
                if (vc4Var.T == obj2) {
                    vc4Var.m.e(26, new au3((byte) 23));
                    return;
                }
                return;
            default:
                zjd zjdVar = (zjd) this.c;
                yjd yjdVar = (yjd) this.d;
                long j16 = this.b;
                if (((yjd) zjdVar.c) == yjdVar) {
                    wjd wjdVar = (wjd) zjdVar.e;
                    if (wjdVar != null) {
                        cm.r(wjdVar);
                        zjdVar.e = null;
                    }
                    synchronized (dkd.y) {
                        dkd dkdVar = dkd.A;
                        if (dkdVar != null) {
                            dkdVar.q();
                            dkd.A = null;
                        }
                    }
                    zjdVar.c = null;
                    yjdVar.c.run(j16);
                    zjdVar.n();
                    return;
                }
                return;
        }
    }

    public exa(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
