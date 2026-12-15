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
public final class lr8 extends yf9 {
    public final Context r;
    public final pr8 s;

    public lr8(pr8 pr8Var, Context context) {
        this.s = pr8Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(dg9 dg9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        int i2 = 1;
        if (i == 0) {
            return 1;
        }
        or8 or8Var = (or8) this.s.s1.get(i - 1);
        int b = or8Var.b() + 1;
        if (TextUtils.isEmpty(or8Var.c) && !or8Var.e) {
            i2 = 0;
        }
        return b + i2;
    }

    @Override
    public final Object O(int i, int i2) {
        int i3;
        ArrayList arrayList = this.s.s1;
        if (i == 0) {
            return 293145;
        }
        int i4 = i - 1;
        if (i2 == 0) {
            return -928312;
        }
        if (i4 >= 0 && i4 < arrayList.size() && (i3 = i2 - 1) < ((or8) arrayList.get(i4)).b()) {
            return Integer.valueOf(Objects.hash(Long.valueOf(si3.n(((TLRPC.MessagePeerVote) ((or8) arrayList.get(i4)).b.get(i3)).peer))));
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
        if (i2 - 1 < ((or8) this.s.s1.get(i - 1)).b()) {
            return 0;
        }
        return 3;
    }

    @Override
    public final int R() {
        return this.s.s1.size() + 1;
    }

    @Override
    public final View T(int i, View view) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        pr8 pr8Var = this.s;
        TLRPC.Poll poll = pr8Var.o1;
        ab7 ab7Var = pr8Var.n1;
        if (view == null) {
            view = new kr8(this, this.r);
        }
        nr8 nr8Var = (nr8) view;
        if (i == 0) {
            nr8Var.setAlpha(0.0f);
            return view;
        }
        view.setAlpha(1.0f);
        or8 or8Var = (or8) pr8Var.s1.get(i - 1);
        int size = poll.answers.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
            if (Arrays.equals(pollAnswer.option, or8Var.d) && ((mr8) pr8Var.r1.get(or8Var)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (ab7Var != null && ab7Var.L2 && (message = ab7Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i2 >= ab7Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) ab7Var.k.translatedPoll.b.get(i2);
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
                nr8Var.a(str, arrayList, pr8Var.z0(or8Var.d), or8Var.a, or8Var.a(), false);
                nr8Var.setTag(2131296587, or8Var);
                return view;
            }
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, eh9 eh9Var) {
        if (i != 0 && i2 != 0) {
            ArrayList arrayList = this.s.v1;
            if (arrayList == null || arrayList.isEmpty()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, eh9 eh9Var) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        pr8 pr8Var = this.s;
        TLRPC.Poll poll = pr8Var.o1;
        ArrayList arrayList2 = pr8Var.s1;
        ab7 ab7Var = pr8Var.n1;
        int i3 = eh9Var.f;
        View view = eh9Var.a;
        int i4 = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                or8 or8Var = (or8) arrayList2.get(i - 1);
                ((wub) view).o(2131230874, hi6.G(or8Var.a - or8Var.b(), "ShowVotes", new Object[0]), false);
                return;
            }
            return;
        }
        nr8 nr8Var = (nr8) view;
        or8 or8Var2 = (or8) arrayList2.get(i - 1);
        ArrayList arrayList3 = or8Var2.b;
        byte[] bArr = or8Var2.d;
        TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) arrayList3.get(0);
        int size = poll.answers.size();
        for (int i5 = 0; i5 < size; i5++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i5);
            if (Arrays.equals(pollAnswer.option, bArr) && ((mr8) pr8Var.r1.get(or8Var2)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (ab7Var != null && ab7Var.L2 && (message = ab7Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i4 >= ab7Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) ab7Var.k.translatedPoll.b.get(i4);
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
                nr8Var.a(str, arrayList, pr8Var.z0(bArr), or8Var2.a, or8Var2.a(), false);
                nr8Var.setTag(2131296587, or8Var2);
                return;
            }
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        wub wubVar;
        pr8 pr8Var = this.s;
        View view = pr8Var.t1;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    wub wubVar2 = new wub(23, context, true);
                    wubVar2.setOffsetFromImage(65);
                    ezb.h(cyb.b5, pr8Var.H0, wubVar2);
                    wubVar2.g(cyb.H6, cyb.k6);
                    wubVar = wubVar2;
                } else {
                    View kr8Var = new kr8(this, context);
                    kr8Var.setTag(-33024);
                    wubVar = kr8Var;
                }
            } else {
                ViewParent parent = view.getParent();
                wubVar = view;
                if (parent != null) {
                    ((ViewGroup) view.getParent()).removeView(view);
                    wubVar = view;
                }
            }
        } else {
            wubVar = new PollVotesAlert$UserCell(pr8Var, context);
        }
        return new eh9(wubVar);
    }

    @Override
    public final void y(eh9 eh9Var) {
        boolean z;
        if (eh9Var.f == 0) {
            int b = eh9Var.b();
            int S = S(b);
            int Q = Q(b) - 1;
            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) eh9Var.a;
            pr8 pr8Var = this.s;
            or8 or8Var = (or8) pr8Var.s1.get(S - 1);
            TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) or8Var.b.get(Q);
            TLObject b2 = lj7.s1(pr8Var.a).b2(si3.n(messagePeerVote.peer));
            int i = messagePeerVote.date;
            boolean z2 = true;
            if (Q == or8Var.b() - 1 && TextUtils.isEmpty(or8Var.c) && !or8Var.e) {
                z = false;
            } else {
                z = true;
            }
            mf0 mf0Var = pollVotesAlert$UserCell.a;
            vva vvaVar = pollVotesAlert$UserCell.b;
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
            pollVotesAlert$UserCell.d.setText(hi6.D0().o0().format(1000 * j));
            pollVotesAlert$UserCell.c.setText(hi6.r(j, true));
            pollVotesAlert$UserCell.s = z;
            if (b2 != null) {
                z2 = false;
            }
            pollVotesAlert$UserCell.x = z2;
            pollVotesAlert$UserCell.w = Q;
            if (b2 == null) {
                vvaVar.l("", false);
                mf0Var.setImageDrawable(null);
            } else {
                ad0 ad0Var = pollVotesAlert$UserCell.e;
                TLRPC.User user = pollVotesAlert$UserCell.h;
                if (user != null) {
                    ad0Var.q(user);
                    TLRPC.UserStatus userStatus = pollVotesAlert$UserCell.h.status;
                } else {
                    TLRPC.Chat chat = pollVotesAlert$UserCell.n;
                    if (chat != null) {
                        ad0Var.p(chat);
                    }
                }
                TLRPC.User user2 = pollVotesAlert$UserCell.h;
                if (user2 != null) {
                    String r = rlc.r(user2);
                    pollVotesAlert$UserCell.r = r;
                    pollVotesAlert$UserCell.r = o40.f(vvaVar, r, false, null, 0);
                } else {
                    TLRPC.Chat chat2 = pollVotesAlert$UserCell.n;
                    if (chat2 != null) {
                        String str = chat2.title;
                        pollVotesAlert$UserCell.r = str;
                        pollVotesAlert$UserCell.r = o40.f(vvaVar, str, false, null, 0);
                    } else {
                        pollVotesAlert$UserCell.r = "";
                    }
                }
                vvaVar.l(pollVotesAlert$UserCell.r, false);
                ybb ybbVar = pollVotesAlert$UserCell.f;
                TLRPC.User user3 = pollVotesAlert$UserCell.h;
                TLRPC.Chat chat3 = pollVotesAlert$UserCell.n;
                int i2 = cyb.t9;
                pr8 pr8Var2 = pollVotesAlert$UserCell.F;
                pn pnVar = pr8.H1;
                vvaVar.i(ybbVar.b(user3, chat3, cyb.u0(i2, pr8Var2.H0), false));
                TLRPC.Chat chat4 = pollVotesAlert$UserCell.n;
                if (chat4 != null) {
                    mf0Var.g(chat4, ad0Var);
                } else {
                    TLRPC.User user4 = pollVotesAlert$UserCell.h;
                    if (user4 != null) {
                        mf0Var.g(user4, ad0Var);
                    } else {
                        mf0Var.setImageDrawable(ad0Var);
                    }
                }
            }
            ArrayList arrayList = pollVotesAlert$UserCell.E;
            if (arrayList != null) {
                Property property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(mf0Var, property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.E.add(ObjectAnimator.ofFloat(vvaVar, property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.E.add(ObjectAnimator.ofFloat(pollVotesAlert$UserCell, pr8.H1, 1.0f, 0.0f));
            } else if (!pollVotesAlert$UserCell.x) {
                pollVotesAlert$UserCell.y = 0.0f;
            }
        }
    }
}
