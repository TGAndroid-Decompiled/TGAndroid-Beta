package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class r98 implements md, u51 {
    public final byte a;
    public final nb8 b;

    public r98(nb8 nb8Var, byte b) {
        this.a = b;
        this.b = nb8Var;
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
        nb8 nb8Var = this.b;
        switch (b) {
            case 0:
                mb8 mb8Var = nb8Var.I1;
                TLRPC.ChatFull chatFull2 = null;
                if (mb8Var.f && (storyItem = mb8Var.a) != null) {
                    TLRPC.MessageMedia messageMedia = storyItem.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        wd6 wd6Var = wd6.N;
                        if (wd6Var != null && wd6Var.i(inputGroupCall)) {
                            wd6.N.h();
                            if (wd6.N != null) {
                                wd6.N = null;
                                ds7.f(nb8Var.w2).k(176, Long.valueOf(wd6.N.j()));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem2 = mb8Var.a;
                if (storyItem2 instanceof ibb) {
                    jbb jbbVar = ((ibb) storyItem2).a;
                    TLRPC.MessageMedia messageMedia2 = storyItem2.media;
                    jbbVar.getClass();
                    jbbVar.F(new ArrayList(Arrays.asList(messageMedia2)));
                } else if (storyItem2 != null) {
                    nb8 nb8Var2 = mb8Var.k;
                    wbb wbbVar = nb8Var2.M1;
                    long j = nb8Var2.v1;
                    zl6 zl6Var = wbbVar.i;
                    int i2 = wbbVar.a;
                    if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                TLRPC.ChatFull chatFull3 = chatFull2;
                                chatFull = chatFull3;
                                peerStories = (TL_stories.PeerStories) zl6Var.f(j);
                                userFull = chatFull3;
                            } else if (j >= 0) {
                                TLRPC.UserFull Y1 = yg7.s1(i2).Y1(j);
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
                                TLRPC.ChatFull N0 = yg7.s1(i2).N0(-j);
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
                                                if (!wbbVar.L(j)) {
                                                    zl6Var.l(j);
                                                    wbbVar.g.remove(peerStories);
                                                    wbbVar.h.remove(peerStories);
                                                }
                                                if (j > 0) {
                                                    TLRPC.User X1 = yg7.s1(i2).X1(Long.valueOf(j));
                                                    if (X1 != null) {
                                                        X1.stories_unavailable = true;
                                                    }
                                                } else {
                                                    TLRPC.Chat M0 = yg7.s1(i2).M0(Long.valueOf(-j));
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
                                oj7.a0(i2).P1(chatFull, false);
                            }
                            if (userFull != 0) {
                                oj7.a0(i2).l2(userFull, false);
                            }
                            i3++;
                            chatFull2 = null;
                        }
                        TL_stories.TL_stories_deleteStories tL_stories_deleteStories = new TL_stories.TL_stories_deleteStories();
                        tL_stories_deleteStories.peer = yg7.s1(i2).j1(j);
                        tL_stories_deleteStories.id.add(Integer.valueOf(storyItem2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(tL_stories_deleteStories, new abb(wbbVar, (byte) 3));
                        hcb hcbVar = wbbVar.k;
                        hcbVar.b.a.c(new fcb(hcbVar, j, storyItem2.id, (byte) 0));
                        ds7.f(i2).k(328, new Object[0]);
                        yg7.s1(i2).B();
                        wbbVar.n0(j, Arrays.asList(storyItem2));
                    }
                } else {
                    vbb vbbVar = mb8Var.b;
                    if (vbbVar != null) {
                        vbbVar.a();
                    }
                }
                nb8Var.j1();
                if (nb8Var.E1 && nb8Var.u1 == 0) {
                    ((xhb) nb8Var.K1).j();
                    return;
                }
                int i5 = nb8Var.D1;
                int i6 = nb8Var.u1;
                if (i5 >= i6) {
                    nb8Var.D1 = i6 - 1;
                } else if (i5 < 0) {
                    nb8Var.D1 = 0;
                }
                nb8Var.e1(false);
                gib gibVar = nb8Var.D0;
                if (gibVar != null) {
                    gibVar.m();
                    return;
                }
                return;
            default:
                fa8 fa8Var = nb8Var.V1;
                if (fa8Var != null) {
                    fa8Var.H();
                    return;
                }
                return;
        }
    }
}
