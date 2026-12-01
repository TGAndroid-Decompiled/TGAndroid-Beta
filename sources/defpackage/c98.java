package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class c98 implements ed, i51 {
    public final byte a;
    public final ya8 b;

    public c98(ya8 ya8Var, byte b) {
        this.a = b;
        this.b = ya8Var;
    }

    @Override
    public final void h(int i) {
        if (i == 0) {
            this.b.J0();
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        TLRPC.ChatFull chatFull;
        TL_stories.PeerStories peerStories;
        TLRPC.UserFull userFull;
        TL_stories.StoryItem storyItem;
        byte b = this.a;
        ya8 ya8Var = this.b;
        switch (b) {
            case 0:
                xa8 xa8Var = ya8Var.E1;
                TLRPC.ChatFull chatFull2 = null;
                if (xa8Var.f && (storyItem = xa8Var.a) != null) {
                    TLRPC.MessageMedia messageMedia = storyItem.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        cd6 cd6Var = cd6.N;
                        if (cd6Var != null && cd6Var.i(inputGroupCall)) {
                            cd6.N.h();
                            if (cd6.N != null) {
                                cd6.N = null;
                                or7.f(ya8Var.s2).k(176, Long.valueOf(cd6.N.j()));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem2 = xa8Var.a;
                if (storyItem2 instanceof qab) {
                    rab rabVar = ((qab) storyItem2).a;
                    TLRPC.MessageMedia messageMedia2 = storyItem2.media;
                    rabVar.getClass();
                    rabVar.F(new ArrayList(Arrays.asList(messageMedia2)));
                } else if (storyItem2 != null) {
                    ya8 ya8Var2 = xa8Var.k;
                    ebb ebbVar = ya8Var2.I1;
                    long j = ya8Var2.r1;
                    fl6 fl6Var = ebbVar.i;
                    int i2 = ebbVar.a;
                    if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                TLRPC.ChatFull chatFull3 = chatFull2;
                                chatFull = chatFull3;
                                peerStories = (TL_stories.PeerStories) fl6Var.f(j);
                                userFull = chatFull3;
                            } else if (j >= 0) {
                                TLRPC.UserFull Y1 = fg7.s1(i2).Y1(j);
                                if (Y1 != null) {
                                    userFull = Y1;
                                    peerStories = Y1.stories;
                                    chatFull = chatFull2;
                                } else {
                                    chatFull = chatFull2;
                                    userFull = Y1;
                                    peerStories = chatFull;
                                }
                            } else {
                                TLRPC.ChatFull N0 = fg7.s1(i2).N0(-j);
                                if (N0 != null) {
                                    chatFull = N0;
                                    peerStories = N0.stories;
                                    userFull = chatFull2;
                                } else {
                                    TLRPC.ChatFull chatFull4 = chatFull2;
                                    chatFull = N0;
                                    peerStories = chatFull4;
                                    userFull = chatFull4;
                                }
                            }
                            if (peerStories != null) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < peerStories.stories.size()) {
                                        if (peerStories.stories.get(i4).id == storyItem2.id) {
                                            peerStories.stories.remove(i4);
                                            if (peerStories.stories.size() == 0) {
                                                if (!ebbVar.L(j)) {
                                                    fl6Var.l(j);
                                                    ebbVar.g.remove(peerStories);
                                                    ebbVar.h.remove(peerStories);
                                                }
                                                if (j > 0) {
                                                    TLRPC.User X1 = fg7.s1(i2).X1(Long.valueOf(j));
                                                    if (X1 != null) {
                                                        X1.stories_unavailable = true;
                                                    }
                                                } else {
                                                    TLRPC.Chat M0 = fg7.s1(i2).M0(Long.valueOf(-j));
                                                    if (M0 != null) {
                                                        M0.stories_unavailable = true;
                                                    }
                                                }
                                            }
                                        } else {
                                            i4++;
                                        }
                                    }
                                }
                            }
                            if (chatFull != null) {
                                vi7.a0(i2).P1(chatFull, false);
                            }
                            if (userFull != 0) {
                                vi7.a0(i2).l2(userFull, false);
                            }
                            i3++;
                            chatFull2 = null;
                        }
                        TL_stories.TL_stories_deleteStories tL_stories_deleteStories = new TL_stories.TL_stories_deleteStories();
                        tL_stories_deleteStories.peer = fg7.s1(i2).j1(j);
                        tL_stories_deleteStories.id.add(Integer.valueOf(storyItem2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(tL_stories_deleteStories, new iab(ebbVar, (byte) 3));
                        qbb qbbVar = ebbVar.k;
                        qbbVar.b.a.c(new nbb(qbbVar, j, storyItem2.id, (byte) 0));
                        or7.f(i2).k(328, new Object[0]);
                        fg7.s1(i2).B();
                        ebbVar.n0(j, Arrays.asList(storyItem2));
                    }
                } else {
                    dbb dbbVar = xa8Var.b;
                    if (dbbVar != null) {
                        dbbVar.a();
                    }
                }
                ya8Var.h1();
                if (ya8Var.A1 && ya8Var.q1 == 0) {
                    ((fhb) ya8Var.G1).j();
                    return;
                }
                int i5 = ya8Var.z1;
                int i6 = ya8Var.q1;
                if (i5 >= i6) {
                    ya8Var.z1 = i6 - 1;
                } else if (i5 < 0) {
                    ya8Var.z1 = 0;
                }
                ya8Var.c1(false);
                ohb ohbVar = ya8Var.z0;
                if (ohbVar != null) {
                    ohbVar.m();
                    return;
                }
                return;
            default:
                q98 q98Var = ya8Var.R1;
                if (q98Var != null) {
                    q98Var.H();
                    return;
                }
                return;
        }
    }
}
