package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class gd8 implements vd, i61 {
    public final byte a;
    public final bf8 b;

    public gd8(bf8 bf8Var, byte b) {
        this.a = b;
        this.b = bf8Var;
    }

    @Override
    public final void g(int i) {
        if (i == 0) {
            this.b.D0();
        }
    }

    @Override
    public final void o(de deVar, int i) {
        TLRPC.ChatFull chatFull;
        TL_stories.PeerStories peerStories;
        TLRPC.UserFull userFull;
        TL_stories.StoryItem storyItem;
        byte b = this.a;
        bf8 bf8Var = this.b;
        switch (b) {
            case 0:
                af8 af8Var = bf8Var.p1;
                TLRPC.ChatFull chatFull2 = null;
                if (af8Var.f && (storyItem = af8Var.a) != null) {
                    TLRPC.MessageMedia messageMedia = storyItem.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        ng6 ng6Var = ng6.N;
                        if (ng6Var != null && ng6Var.i(inputGroupCall)) {
                            ng6.N.h();
                            if (ng6.N != null) {
                                ng6.N = null;
                                ov7.f(bf8Var.d2).k(178, Long.valueOf(ng6.N.j()));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem2 = af8Var.a;
                if (storyItem2 instanceof kfb) {
                    lfb lfbVar = ((kfb) storyItem2).a;
                    TLRPC.MessageMedia messageMedia2 = storyItem2.media;
                    lfbVar.getClass();
                    lfbVar.F(new ArrayList(Arrays.asList(messageMedia2)));
                } else if (storyItem2 != null) {
                    bf8 bf8Var2 = af8Var.k;
                    yfb yfbVar = bf8Var2.t1;
                    long j = bf8Var2.c1;
                    ro6 ro6Var = yfbVar.i;
                    int i2 = yfbVar.a;
                    if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                TLRPC.ChatFull chatFull3 = chatFull2;
                                chatFull = chatFull3;
                                peerStories = (TL_stories.PeerStories) ro6Var.f(j);
                                userFull = chatFull3;
                            } else if (j >= 0) {
                                TLRPC.UserFull Y1 = ij7.s1(i2).Y1(j);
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
                                TLRPC.ChatFull N0 = ij7.s1(i2).N0(-j);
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
                                                if (!yfbVar.L(j)) {
                                                    ro6Var.l(j);
                                                    yfbVar.g.remove(peerStories);
                                                    yfbVar.h.remove(peerStories);
                                                }
                                                if (j > 0) {
                                                    TLRPC.User X1 = ij7.s1(i2).X1(Long.valueOf(j));
                                                    if (X1 != null) {
                                                        X1.stories_unavailable = true;
                                                    }
                                                } else {
                                                    TLRPC.Chat M0 = ij7.s1(i2).M0(Long.valueOf(-j));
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
                                wl7.a0(i2).R1(chatFull, false);
                            }
                            if (userFull != 0) {
                                wl7.a0(i2).o2(userFull, false);
                            }
                            i3++;
                            chatFull2 = null;
                        }
                        TL_stories.TL_stories_deleteStories tL_stories_deleteStories = new TL_stories.TL_stories_deleteStories();
                        tL_stories_deleteStories.peer = ij7.s1(i2).j1(j);
                        tL_stories_deleteStories.id.add(Integer.valueOf(storyItem2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(tL_stories_deleteStories, new bfb(yfbVar, (byte) 3));
                        jgb jgbVar = yfbVar.k;
                        jgbVar.b.a.b(new hgb(jgbVar, j, storyItem2.id, (byte) 0));
                        ov7.f(i2).k(330, new Object[0]);
                        ij7.s1(i2).B();
                        yfbVar.n0(j, Arrays.asList(storyItem2));
                    }
                } else {
                    xfb xfbVar = af8Var.b;
                    if (xfbVar != null) {
                        xfbVar.a();
                    }
                }
                bf8Var.b1();
                if (bf8Var.l1 && bf8Var.b1 == 0) {
                    ((xlb) bf8Var.r1).j();
                    return;
                }
                int i5 = bf8Var.k1;
                int i6 = bf8Var.b1;
                if (i5 >= i6) {
                    bf8Var.k1 = i6 - 1;
                } else if (i5 < 0) {
                    bf8Var.k1 = 0;
                }
                bf8Var.W0(false);
                gmb gmbVar = bf8Var.k0;
                if (gmbVar != null) {
                    gmbVar.m();
                    return;
                }
                return;
            default:
                ud8 ud8Var = bf8Var.C1;
                if (ud8Var != null) {
                    ud8Var.H();
                    return;
                }
                return;
        }
    }
}
