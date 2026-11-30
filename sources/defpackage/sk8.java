package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
public final class sk8 extends g99 {
    public final Context r;
    public final wk8 s;

    public sk8(wk8 wk8Var, Context context) {
        this.s = wk8Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(l99 l99Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        int i2 = 1;
        if (i == 0) {
            return 1;
        }
        vk8 vk8Var = (vk8) this.s.w1.get(i - 1);
        int b = vk8Var.b() + 1;
        if (TextUtils.isEmpty(vk8Var.c) && !vk8Var.e) {
            i2 = 0;
        }
        return b + i2;
    }

    @Override
    public final Object O(int i, int i2) {
        int i3;
        ArrayList arrayList = this.s.w1;
        if (i == 0) {
            return 293145;
        }
        int i4 = i - 1;
        if (i2 == 0) {
            return -928312;
        }
        if (i4 >= 0 && i4 < arrayList.size() && (i3 = i2 - 1) < ((vk8) arrayList.get(i4)).b()) {
            return Integer.valueOf(Objects.hash(Long.valueOf(fg3.n(((TLRPC.MessagePeerVote) ((vk8) arrayList.get(i4)).b.get(i3)).peer))));
        }
        return -182734;
    }

    @Override
    public final int P(int i, int i2) {
        if (i == 0) {
            return 1;
        }
        if (i2 == 0) {
            return 2;
        }
        if (i2 - 1 < ((vk8) this.s.w1.get(i - 1)).b()) {
            return 0;
        }
        return 3;
    }

    @Override
    public final int R() {
        return this.s.w1.size() + 1;
    }

    @Override
    public final View T(int i, View view) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        wk8 wk8Var = this.s;
        TLRPC.Poll poll = wk8Var.s1;
        y57 y57Var = wk8Var.r1;
        if (view == null) {
            view = new rk8(this, this.r);
        }
        uk8 uk8Var = (uk8) view;
        if (i == 0) {
            uk8Var.setAlpha(0.0f);
            return view;
        }
        view.setAlpha(1.0f);
        vk8 vk8Var = (vk8) wk8Var.w1.get(i - 1);
        int size = poll.answers.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
            if (Arrays.equals(pollAnswer.option, vk8Var.d) && ((tk8) wk8Var.v1.get(vk8Var)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (y57Var != null && y57Var.L2 && (message = y57Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i2 >= y57Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) y57Var.k.translatedPoll.b.get(i2);
                        if (Arrays.equals(pollAnswer2.option, pollAnswer.option)) {
                            tL_textWithEntities = pollAnswer2.text;
                            break;
                        }
                        i2++;
                    }
                }
                if (tL_textWithEntities == null) {
                    str = "";
                    arrayList = null;
                } else {
                    String str2 = tL_textWithEntities.text;
                    arrayList = tL_textWithEntities.entities;
                    str = str2;
                }
                uk8Var.a(str, arrayList, wk8Var.F0(vk8Var.d), vk8Var.a, vk8Var.a(), false);
                uk8Var.setTag(2131296587, vk8Var);
                return view;
            }
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, na9 na9Var) {
        if (i != 0 && i2 != 0) {
            ArrayList arrayList = this.s.z1;
            if (arrayList == null || arrayList.isEmpty()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, na9 na9Var) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        wk8 wk8Var = this.s;
        TLRPC.Poll poll = wk8Var.s1;
        ArrayList arrayList2 = wk8Var.w1;
        y57 y57Var = wk8Var.r1;
        int i3 = na9Var.f;
        View view = na9Var.a;
        int i4 = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                vk8 vk8Var = (vk8) arrayList2.get(i - 1);
                ((hnb) view).o(2131230874, sc6.G(vk8Var.a - vk8Var.b(), "ShowVotes", new Object[0]), false);
                return;
            }
            return;
        }
        uk8 uk8Var = (uk8) view;
        vk8 vk8Var2 = (vk8) arrayList2.get(i - 1);
        ArrayList arrayList3 = vk8Var2.b;
        byte[] bArr = vk8Var2.d;
        TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) arrayList3.get(0);
        int size = poll.answers.size();
        for (int i5 = 0; i5 < size; i5++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i5);
            if (Arrays.equals(pollAnswer.option, bArr) && ((tk8) wk8Var.v1.get(vk8Var2)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (y57Var != null && y57Var.L2 && (message = y57Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i4 >= y57Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) y57Var.k.translatedPoll.b.get(i4);
                        if (Arrays.equals(pollAnswer2.option, pollAnswer.option)) {
                            tL_textWithEntities = pollAnswer2.text;
                            break;
                        }
                        i4++;
                    }
                }
                if (tL_textWithEntities == null) {
                    str = "";
                    arrayList = null;
                } else {
                    String str2 = tL_textWithEntities.text;
                    arrayList = tL_textWithEntities.entities;
                    str = str2;
                }
                uk8Var.a(str, arrayList, wk8Var.F0(bArr), vk8Var2.a, vk8Var2.a(), false);
                uk8Var.setTag(2131296587, vk8Var2);
                return;
            }
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        hnb hnbVar;
        wk8 wk8Var = this.s;
        View view = wk8Var.x1;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    hnb hnbVar2 = new hnb(23, context, true);
                    hnbVar2.setOffsetFromImage(65);
                    nrb.h(pqb.h5, wk8Var.J0, hnbVar2);
                    hnbVar2.g(pqb.N6, pqb.q6);
                    hnbVar = hnbVar2;
                } else {
                    View rk8Var = new rk8(this, context);
                    rk8Var.setTag(-33024);
                    hnbVar = rk8Var;
                }
            } else {
                ViewParent parent = view.getParent();
                hnbVar = view;
                if (parent != null) {
                    ((ViewGroup) view.getParent()).removeView(view);
                    hnbVar = view;
                }
            }
        } else {
            hnbVar = new PollVotesAlert$UserCell(wk8Var, context);
        }
        return new na9(hnbVar);
    }

    @Override
    public final void y(na9 na9Var) {
        boolean z;
        if (na9Var.f == 0) {
            int b = na9Var.b();
            int S = S(b);
            int Q = Q(b) - 1;
            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) na9Var.a;
            wk8 wk8Var = this.s;
            vk8 vk8Var = (vk8) wk8Var.w1.get(S - 1);
            TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) vk8Var.b.get(Q);
            TLObject b2 = ce7.s1(wk8Var.a).b2(fg3.n(messagePeerVote.peer));
            int i = messagePeerVote.date;
            boolean z2 = true;
            if (Q == vk8Var.b() - 1 && TextUtils.isEmpty(vk8Var.c) && !vk8Var.e) {
                z = false;
            } else {
                z = true;
            }
            de0 de0Var = pollVotesAlert$UserCell.a;
            qoa qoaVar = pollVotesAlert$UserCell.b;
            if (b2 instanceof TLRPC.User) {
                pollVotesAlert$UserCell.h = (TLRPC.User) b2;
                pollVotesAlert$UserCell.n = null;
            } else if (b2 instanceof TLRPC.Chat) {
                pollVotesAlert$UserCell.n = (TLRPC.Chat) b2;
                pollVotesAlert$UserCell.h = null;
            } else {
                pollVotesAlert$UserCell.h = null;
                pollVotesAlert$UserCell.n = null;
            }
            long j = i;
            pollVotesAlert$UserCell.d.setText(sc6.D0().o0().format(1000 * j));
            pollVotesAlert$UserCell.c.setText(sc6.r(j, true));
            pollVotesAlert$UserCell.s = z;
            if (b2 != null) {
                z2 = false;
            }
            pollVotesAlert$UserCell.x = z2;
            pollVotesAlert$UserCell.w = Q;
            if (b2 == null) {
                qoaVar.l("", false);
                de0Var.setImageDrawable(null);
            } else {
                rb0 rb0Var = pollVotesAlert$UserCell.e;
                TLRPC.User user = pollVotesAlert$UserCell.h;
                if (user != null) {
                    rb0Var.q(user);
                    TLRPC.UserStatus userStatus = pollVotesAlert$UserCell.h.status;
                } else {
                    TLRPC.Chat chat = pollVotesAlert$UserCell.n;
                    if (chat != null) {
                        rb0Var.p(chat);
                    }
                }
                TLRPC.User user2 = pollVotesAlert$UserCell.h;
                if (user2 != null) {
                    String r = cec.r(user2);
                    pollVotesAlert$UserCell.r = r;
                    pollVotesAlert$UserCell.r = b00.f(qoaVar, r, false, null, 0);
                } else {
                    TLRPC.Chat chat2 = pollVotesAlert$UserCell.n;
                    if (chat2 != null) {
                        String str = chat2.title;
                        pollVotesAlert$UserCell.r = str;
                        pollVotesAlert$UserCell.r = b00.f(qoaVar, str, false, null, 0);
                    } else {
                        pollVotesAlert$UserCell.r = "";
                    }
                }
                qoaVar.l(pollVotesAlert$UserCell.r, false);
                q4b q4bVar = pollVotesAlert$UserCell.f;
                TLRPC.User user3 = pollVotesAlert$UserCell.h;
                TLRPC.Chat chat3 = pollVotesAlert$UserCell.n;
                int i2 = pqb.z9;
                wk8 wk8Var2 = pollVotesAlert$UserCell.F;
                pm pmVar = wk8.L1;
                qoaVar.i(q4bVar.b(user3, chat3, pqb.v0(i2, wk8Var2.J0), false));
                TLRPC.Chat chat4 = pollVotesAlert$UserCell.n;
                if (chat4 != null) {
                    de0Var.g(chat4, rb0Var);
                } else {
                    TLRPC.User user4 = pollVotesAlert$UserCell.h;
                    if (user4 != null) {
                        de0Var.g(user4, rb0Var);
                    } else {
                        de0Var.setImageDrawable(rb0Var);
                    }
                }
            }
            ArrayList arrayList = pollVotesAlert$UserCell.E;
            if (arrayList != null) {
                Property property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(de0Var, property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.E.add(ObjectAnimator.ofFloat(qoaVar, property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.E.add(ObjectAnimator.ofFloat(pollVotesAlert$UserCell, wk8.L1, 1.0f, 0.0f));
            } else if (!pollVotesAlert$UserCell.x) {
                pollVotesAlert$UserCell.y = 0.0f;
            }
        }
    }
}
