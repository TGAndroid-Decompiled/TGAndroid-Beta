package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class s98 implements md, u51 {
    public final byte a;
    public final ob8 b;

    public s98(ob8 ob8Var, byte b) {
        this.a = b;
        this.b = ob8Var;
    }

    @Override
    public final void h(int i) {
        if (i == 0) {
            this.b.L0();
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        TLRPC.ChatFull chatFull;
        TL_stories.PeerStories peerStories;
        TLRPC.UserFull userFull;
        TL_stories.StoryItem storyItem;
        byte b = this.a;
        ob8 ob8Var = this.b;
        switch (b) {
            case 0:
                nb8 nb8Var = ob8Var.I1;
                TLRPC.ChatFull chatFull2 = null;
                if (nb8Var.f && (storyItem = nb8Var.a) != null) {
                    TLRPC.MessageMedia messageMedia = storyItem.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        xd6 xd6Var = xd6.N;
                        if (xd6Var != null && xd6Var.i(inputGroupCall)) {
                            xd6.N.h();
                            if (xd6.N != null) {
                                xd6.N = null;
                                es7.f(ob8Var.w2).k(176, Long.valueOf(xd6.N.j()));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem2 = nb8Var.a;
                if (storyItem2 instanceof jbb) {
                    kbb kbbVar = ((jbb) storyItem2).a;
                    TLRPC.MessageMedia messageMedia2 = storyItem2.media;
                    kbbVar.getClass();
                    kbbVar.F(new ArrayList(Arrays.asList(messageMedia2)));
                } else if (storyItem2 != null) {
                    ob8 ob8Var2 = nb8Var.k;
                    xbb xbbVar = ob8Var2.M1;
                    long j = ob8Var2.v1;
                    am6 am6Var = xbbVar.i;
                    int i2 = xbbVar.a;
                    if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                TLRPC.ChatFull chatFull3 = chatFull2;
                                chatFull = chatFull3;
                                peerStories = (TL_stories.PeerStories) am6Var.f(j);
                                userFull = chatFull3;
                            } else if (j >= 0) {
                                TLRPC.UserFull Y1 = zg7.s1(i2).Y1(j);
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
                                TLRPC.ChatFull N0 = zg7.s1(i2).N0(-j);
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
                                                if (!xbbVar.L(j)) {
                                                    am6Var.l(j);
                                                    xbbVar.g.remove(peerStories);
                                                    xbbVar.h.remove(peerStories);
                                                }
                                                if (j > 0) {
                                                    TLRPC.User X1 = zg7.s1(i2).X1(Long.valueOf(j));
                                                    if (X1 != null) {
                                                        X1.stories_unavailable = true;
                                                    }
                                                } else {
                                                    TLRPC.Chat M0 = zg7.s1(i2).M0(Long.valueOf(-j));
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
                                pj7.a0(i2).P1(chatFull, false);
                            }
                            if (userFull != 0) {
                                pj7.a0(i2).l2(userFull, false);
                            }
                            i3++;
                            chatFull2 = null;
                        }
                        TL_stories.TL_stories_deleteStories tL_stories_deleteStories = new TL_stories.TL_stories_deleteStories();
                        tL_stories_deleteStories.peer = zg7.s1(i2).j1(j);
                        tL_stories_deleteStories.id.add(Integer.valueOf(storyItem2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(tL_stories_deleteStories, new bbb(xbbVar, (byte) 3));
                        icb icbVar = xbbVar.k;
                        icbVar.b.a.c(new gcb(icbVar, j, storyItem2.id, (byte) 0));
                        es7.f(i2).k(328, new Object[0]);
                        zg7.s1(i2).B();
                        xbbVar.n0(j, Arrays.asList(storyItem2));
                    }
                } else {
                    wbb wbbVar = nb8Var.b;
                    if (wbbVar != null) {
                        wbbVar.a();
                    }
                }
                ob8Var.j1();
                if (ob8Var.E1 && ob8Var.u1 == 0) {
                    ((yhb) ob8Var.K1).j();
                    return;
                }
                int i5 = ob8Var.D1;
                int i6 = ob8Var.u1;
                if (i5 >= i6) {
                    ob8Var.D1 = i6 - 1;
                } else if (i5 < 0) {
                    ob8Var.D1 = 0;
                }
                ob8Var.e1(false);
                hib hibVar = ob8Var.D0;
                if (hibVar != null) {
                    hibVar.m();
                    return;
                }
                return;
            default:
                ga8 ga8Var = ob8Var.V1;
                if (ga8Var != null) {
                    ga8Var.H();
                    return;
                }
                return;
        }
    }
}
