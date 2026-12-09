package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class nc8 implements vd, f61 {
    public final byte a;
    public final ie8 b;

    public nc8(ie8 ie8Var, byte b) {
        this.a = b;
        this.b = ie8Var;
    }

    @Override
    public final void c(int i) {
        if (i == 0) {
            this.b.D0();
        }
    }

    @Override
    public final void m(de deVar, int i) {
        TLRPC.ChatFull chatFull;
        TL_stories.PeerStories peerStories;
        TLRPC.UserFull userFull;
        TL_stories.StoryItem storyItem;
        byte b = this.a;
        ie8 ie8Var = this.b;
        switch (b) {
            case 0:
                he8 he8Var = ie8Var.o1;
                TLRPC.ChatFull chatFull2 = null;
                if (he8Var.f && (storyItem = he8Var.a) != null) {
                    TLRPC.MessageMedia messageMedia = storyItem.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        sf6 sf6Var = sf6.N;
                        if (sf6Var != null && sf6Var.i(inputGroupCall)) {
                            sf6.N.h();
                            if (sf6.N != null) {
                                sf6.N = null;
                                dv7.f(ie8Var.c2).k(178, Long.valueOf(sf6.N.j()));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem2 = he8Var.a;
                if (storyItem2 instanceof deb) {
                    eeb eebVar = ((deb) storyItem2).a;
                    TLRPC.MessageMedia messageMedia2 = storyItem2.media;
                    eebVar.getClass();
                    eebVar.F(new ArrayList(Arrays.asList(messageMedia2)));
                } else if (storyItem2 != null) {
                    ie8 ie8Var2 = he8Var.k;
                    reb rebVar = ie8Var2.s1;
                    long j = ie8Var2.b1;
                    wn6 wn6Var = rebVar.i;
                    int i2 = rebVar.a;
                    if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                TLRPC.ChatFull chatFull3 = chatFull2;
                                chatFull = chatFull3;
                                peerStories = (TL_stories.PeerStories) wn6Var.f(j);
                                userFull = chatFull3;
                            } else if (j >= 0) {
                                TLRPC.UserFull Y1 = xi7.s1(i2).Y1(j);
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
                                TLRPC.ChatFull N0 = xi7.s1(i2).N0(-j);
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
                                                if (!rebVar.L(j)) {
                                                    wn6Var.l(j);
                                                    rebVar.g.remove(peerStories);
                                                    rebVar.h.remove(peerStories);
                                                }
                                                if (j > 0) {
                                                    TLRPC.User X1 = xi7.s1(i2).X1(Long.valueOf(j));
                                                    if (X1 != null) {
                                                        X1.stories_unavailable = true;
                                                    }
                                                } else {
                                                    TLRPC.Chat M0 = xi7.s1(i2).M0(Long.valueOf(-j));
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
                                ml7.a0(i2).Q1(chatFull, false);
                            }
                            if (userFull != 0) {
                                ml7.a0(i2).m2(userFull, false);
                            }
                            i3++;
                            chatFull2 = null;
                        }
                        TL_stories.TL_stories_deleteStories tL_stories_deleteStories = new TL_stories.TL_stories_deleteStories();
                        tL_stories_deleteStories.peer = xi7.s1(i2).j1(j);
                        tL_stories_deleteStories.id.add(Integer.valueOf(storyItem2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(tL_stories_deleteStories, new udb(rebVar, (byte) 3));
                        cfb cfbVar = rebVar.k;
                        cfbVar.b.a.b(new afb(cfbVar, j, storyItem2.id, (byte) 0));
                        dv7.f(i2).k(330, new Object[0]);
                        xi7.s1(i2).B();
                        rebVar.n0(j, Arrays.asList(storyItem2));
                    }
                } else {
                    qeb qebVar = he8Var.b;
                    if (qebVar != null) {
                        qebVar.a();
                    }
                }
                ie8Var.b1();
                if (ie8Var.k1 && ie8Var.a1 == 0) {
                    ((qkb) ie8Var.q1).j();
                    return;
                }
                int i5 = ie8Var.j1;
                int i6 = ie8Var.a1;
                if (i5 >= i6) {
                    ie8Var.j1 = i6 - 1;
                } else if (i5 < 0) {
                    ie8Var.j1 = 0;
                }
                ie8Var.W0(false);
                zkb zkbVar = ie8Var.j0;
                if (zkbVar != null) {
                    zkbVar.m();
                    return;
                }
                return;
            default:
                bd8 bd8Var = ie8Var.B1;
                if (bd8Var != null) {
                    bd8Var.H();
                    return;
                }
                return;
        }
    }
}
