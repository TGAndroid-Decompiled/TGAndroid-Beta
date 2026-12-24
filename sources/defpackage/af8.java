package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_stories_deleteStories;
public final class af8 implements vd, f61 {
    public final byte a;
    public final vg8 b;

    public af8(vg8 vg8Var, byte b) {
        this.a = b;
        this.b = vg8Var;
    }

    @Override
    public final void f(int i) {
        if (i == 0) {
            this.b.D0();
        }
    }

    @Override
    public final void u(de deVar, int i) {
        TLRPC.ChatFull chatFull;
        TL_stories.PeerStories peerStories;
        TLRPC.UserFull userFull;
        TL_stories.StoryItem storyItem;
        byte b = this.a;
        vg8 vg8Var = this.b;
        switch (b) {
            case 0:
                ug8 ug8Var = vg8Var.p1;
                TLRPC.ChatFull chatFull2 = null;
                if (ug8Var.f && (storyItem = ug8Var.a) != null) {
                    TLRPC.MessageMedia messageMedia = storyItem.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        eh6 eh6Var = eh6.N;
                        if (eh6Var != null && eh6Var.i(inputGroupCall)) {
                            eh6.N.h();
                            if (eh6.N != null) {
                                eh6.N = null;
                                xw7.f(vg8Var.d2).k(178, Long.valueOf(eh6.N.j()));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem2 = ug8Var.a;
                if (storyItem2 instanceof khb) {
                    lhb lhbVar = ((khb) storyItem2).a;
                    TLRPC.MessageMedia messageMedia2 = storyItem2.media;
                    lhbVar.getClass();
                    lhbVar.F(new ArrayList(Arrays.asList(messageMedia2)));
                } else if (storyItem2 != null) {
                    vg8 vg8Var2 = ug8Var.k;
                    yhb yhbVar = vg8Var2.t1;
                    long j = vg8Var2.c1;
                    kp6 kp6Var = yhbVar.i;
                    int i2 = yhbVar.a;
                    if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                TLRPC.ChatFull chatFull3 = chatFull2;
                                chatFull = chatFull3;
                                peerStories = (TL_stories.PeerStories) kp6Var.f(j);
                                userFull = chatFull3;
                            } else if (j >= 0) {
                                TLRPC.UserFull a2 = pk7.u1(i2).a2(j);
                                if (a2 != null) {
                                    userFull = a2;
                                    peerStories = a2.stories;
                                    chatFull = chatFull2;
                                } else {
                                    chatFull = chatFull2;
                                    userFull = a2;
                                    peerStories = chatFull;
                                }
                            } else {
                                TLRPC.ChatFull N0 = pk7.u1(i2).N0(-j);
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
                                                if (!yhbVar.L(j)) {
                                                    kp6Var.l(j);
                                                    yhbVar.g.remove(peerStories);
                                                    yhbVar.h.remove(peerStories);
                                                }
                                                if (j > 0) {
                                                    TLRPC.User Z1 = pk7.u1(i2).Z1(Long.valueOf(j));
                                                    if (Z1 != null) {
                                                        Z1.stories_unavailable = true;
                                                    }
                                                } else {
                                                    TLRPC.Chat M0 = pk7.u1(i2).M0(Long.valueOf(-j));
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
                                en7.a0(i2).S1(chatFull, false);
                            }
                            if (userFull != 0) {
                                en7.a0(i2).p2(userFull, false);
                            }
                            i3++;
                            chatFull2 = null;
                        }
                        TLMethod_stories_deleteStories tLMethod_stories_deleteStories = new TLMethod_stories_deleteStories();
                        tLMethod_stories_deleteStories.peer = pk7.u1(i2).l1(j);
                        tLMethod_stories_deleteStories.id.add(Integer.valueOf(storyItem2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(tLMethod_stories_deleteStories, new chb(yhbVar, (byte) 3));
                        jib jibVar = yhbVar.k;
                        jibVar.b.a.b(new hib(jibVar, j, storyItem2.id, (byte) 0));
                        xw7.f(i2).k(333, new Object[0]);
                        pk7.u1(i2).B();
                        yhbVar.n0(j, Arrays.asList(storyItem2));
                    }
                } else {
                    xhb xhbVar = ug8Var.b;
                    if (xhbVar != null) {
                        xhbVar.a();
                    }
                }
                vg8Var.b1();
                if (vg8Var.l1 && vg8Var.b1 == 0) {
                    ((hob) vg8Var.r1).j();
                    return;
                }
                int i5 = vg8Var.k1;
                int i6 = vg8Var.b1;
                if (i5 >= i6) {
                    vg8Var.k1 = i6 - 1;
                } else if (i5 < 0) {
                    vg8Var.k1 = 0;
                }
                vg8Var.W0(false);
                qob qobVar = vg8Var.k0;
                if (qobVar != null) {
                    qobVar.m();
                    return;
                }
                return;
            default:
                pf8 pf8Var = vg8Var.C1;
                if (pf8Var != null) {
                    pf8Var.H();
                    return;
                }
                return;
        }
    }
}
