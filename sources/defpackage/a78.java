package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class a78 implements fe, w51 {
    public final byte a;
    public final x88 b;

    public a78(x88 x88Var, byte b) {
        this.a = b;
        this.b = x88Var;
    }

    @Override
    public final void h(int i) {
        if (i == 0) {
            this.b.J0();
        }
    }

    @Override
    public final void v(ie ieVar, int i) {
        TLRPC.ChatFull chatFull;
        TL_stories.PeerStories peerStories;
        TLRPC.UserFull userFull;
        TL_stories.StoryItem storyItem;
        byte b = this.a;
        x88 x88Var = this.b;
        switch (b) {
            case 0:
                w88 w88Var = x88Var.E1;
                TLRPC.ChatFull chatFull2 = null;
                if (w88Var.f && (storyItem = w88Var.a) != null) {
                    TLRPC.MessageMedia messageMedia = storyItem.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        wb6 wb6Var = wb6.N;
                        if (wb6Var != null && wb6Var.i(inputGroupCall)) {
                            wb6.N.h();
                            if (wb6.N != null) {
                                wb6.N = null;
                                op7.f(x88Var.s2).k(176, Long.valueOf(wb6.N.j()));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem2 = w88Var.a;
                if (storyItem2 instanceof l8b) {
                    m8b m8bVar = ((l8b) storyItem2).a;
                    TLRPC.MessageMedia messageMedia2 = storyItem2.media;
                    m8bVar.getClass();
                    m8bVar.F(new ArrayList(Arrays.asList(messageMedia2)));
                } else if (storyItem2 != null) {
                    x88 x88Var2 = w88Var.k;
                    z8b z8bVar = x88Var2.I1;
                    long j = x88Var2.r1;
                    zj6 zj6Var = z8bVar.i;
                    int i2 = z8bVar.a;
                    if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                TLRPC.ChatFull chatFull3 = chatFull2;
                                chatFull = chatFull3;
                                peerStories = (TL_stories.PeerStories) zj6Var.f(j);
                                userFull = chatFull3;
                            } else if (j >= 0) {
                                TLRPC.UserFull Z1 = ye7.t1(i2).Z1(j);
                                if (Z1 != null) {
                                    userFull = Z1;
                                    peerStories = Z1.stories;
                                    chatFull = chatFull2;
                                } else {
                                    chatFull = chatFull2;
                                    userFull = Z1;
                                    peerStories = chatFull;
                                }
                            } else {
                                TLRPC.ChatFull O0 = ye7.t1(i2).O0(-j);
                                if (O0 != null) {
                                    chatFull = O0;
                                    peerStories = O0.stories;
                                    userFull = chatFull2;
                                } else {
                                    TLRPC.ChatFull chatFull4 = chatFull2;
                                    chatFull = O0;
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
                                                if (!z8bVar.L(j)) {
                                                    zj6Var.l(j);
                                                    z8bVar.g.remove(peerStories);
                                                    z8bVar.h.remove(peerStories);
                                                }
                                                if (j > 0) {
                                                    TLRPC.User Y1 = ye7.t1(i2).Y1(Long.valueOf(j));
                                                    if (Y1 != null) {
                                                        Y1.stories_unavailable = true;
                                                    }
                                                } else {
                                                    TLRPC.Chat N0 = ye7.t1(i2).N0(Long.valueOf(-j));
                                                    if (N0 != null) {
                                                        N0.stories_unavailable = true;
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
                                nh7.a0(i2).P1(chatFull, false);
                            }
                            if (userFull != 0) {
                                nh7.a0(i2).l2(userFull, false);
                            }
                            i3++;
                            chatFull2 = null;
                        }
                        TL_stories.TL_stories_deleteStories tL_stories_deleteStories = new TL_stories.TL_stories_deleteStories();
                        tL_stories_deleteStories.peer = ye7.t1(i2).k1(j);
                        tL_stories_deleteStories.id.add(Integer.valueOf(storyItem2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(tL_stories_deleteStories, new d8b(z8bVar, (byte) 3));
                        l9b l9bVar = z8bVar.k;
                        l9bVar.b.a.c(new j9b(l9bVar, j, storyItem2.id, (byte) 0));
                        op7.f(i2).k(328, new Object[0]);
                        ye7.t1(i2).B();
                        z8bVar.n0(j, Arrays.asList(storyItem2));
                    }
                } else {
                    y8b y8bVar = w88Var.b;
                    if (y8bVar != null) {
                        y8bVar.a();
                    }
                }
                x88Var.h1();
                if (x88Var.A1 && x88Var.q1 == 0) {
                    ((cfb) x88Var.G1).j();
                    return;
                }
                int i5 = x88Var.z1;
                int i6 = x88Var.q1;
                if (i5 >= i6) {
                    x88Var.z1 = i6 - 1;
                } else if (i5 < 0) {
                    x88Var.z1 = 0;
                }
                x88Var.c1(false);
                lfb lfbVar = x88Var.z0;
                if (lfbVar != null) {
                    lfbVar.m();
                    return;
                }
                return;
            default:
                p78 p78Var = x88Var.R1;
                if (p78Var != null) {
                    p78Var.G();
                    return;
                }
                return;
        }
    }
}
