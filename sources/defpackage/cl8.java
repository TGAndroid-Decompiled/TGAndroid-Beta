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
public final class cl8 extends p99 {
    public final Context r;
    public final gl8 s;

    public cl8(gl8 gl8Var, Context context) {
        this.s = gl8Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(u99 u99Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        int i2 = 1;
        if (i == 0) {
            return 1;
        }
        fl8 fl8Var = (fl8) this.s.w1.get(i - 1);
        int b = fl8Var.b() + 1;
        if (TextUtils.isEmpty(fl8Var.c) && !fl8Var.e) {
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
        if (i4 >= 0 && i4 < arrayList.size() && (i3 = i2 - 1) < ((fl8) arrayList.get(i4)).b()) {
            return Integer.valueOf(Objects.hash(Long.valueOf(fh3.n(((TLRPC.MessagePeerVote) ((fl8) arrayList.get(i4)).b.get(i3)).peer))));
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
        if (i2 - 1 < ((fl8) this.s.w1.get(i - 1)).b()) {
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
        gl8 gl8Var = this.s;
        TLRPC.Poll poll = gl8Var.s1;
        s67 s67Var = gl8Var.r1;
        if (view == null) {
            view = new bl8(this, this.r);
        }
        el8 el8Var = (el8) view;
        if (i == 0) {
            el8Var.setAlpha(0.0f);
            return view;
        }
        view.setAlpha(1.0f);
        fl8 fl8Var = (fl8) gl8Var.w1.get(i - 1);
        int size = poll.answers.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
            if (Arrays.equals(pollAnswer.option, fl8Var.d) && ((dl8) gl8Var.v1.get(fl8Var)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (s67Var != null && s67Var.L2 && (message = s67Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i2 >= s67Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) s67Var.k.translatedPoll.b.get(i2);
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
                el8Var.a(str, arrayList, gl8Var.F0(fl8Var.d), fl8Var.a, fl8Var.a(), false);
                el8Var.setTag(2131296587, fl8Var);
                return view;
            }
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, xa9 xa9Var) {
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
    public final void W(int i, int i2, xa9 xa9Var) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        gl8 gl8Var = this.s;
        TLRPC.Poll poll = gl8Var.s1;
        ArrayList arrayList2 = gl8Var.w1;
        s67 s67Var = gl8Var.r1;
        int i3 = xa9Var.f;
        View view = xa9Var.a;
        int i4 = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                fl8 fl8Var = (fl8) arrayList2.get(i - 1);
                ((tnb) view).o(2131230872, nd6.G(fl8Var.a - fl8Var.b(), "ShowVotes", new Object[0]), false);
                return;
            }
            return;
        }
        el8 el8Var = (el8) view;
        fl8 fl8Var2 = (fl8) arrayList2.get(i - 1);
        ArrayList arrayList3 = fl8Var2.b;
        byte[] bArr = fl8Var2.d;
        TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) arrayList3.get(0);
        int size = poll.answers.size();
        for (int i5 = 0; i5 < size; i5++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i5);
            if (Arrays.equals(pollAnswer.option, bArr) && ((dl8) gl8Var.v1.get(fl8Var2)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (s67Var != null && s67Var.L2 && (message = s67Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i4 >= s67Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) s67Var.k.translatedPoll.b.get(i4);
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
                el8Var.a(str, arrayList, gl8Var.F0(bArr), fl8Var2.a, fl8Var2.a(), false);
                el8Var.setTag(2131296587, fl8Var2);
                return;
            }
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        tnb tnbVar;
        gl8 gl8Var = this.s;
        View view = gl8Var.x1;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    tnb tnbVar2 = new tnb(23, context, true);
                    tnbVar2.setOffsetFromImage(65);
                    asb.h(brb.h5, gl8Var.J0, tnbVar2);
                    tnbVar2.g(brb.N6, brb.q6);
                    tnbVar = tnbVar2;
                } else {
                    View bl8Var = new bl8(this, context);
                    bl8Var.setTag(-33024);
                    tnbVar = bl8Var;
                }
            } else {
                ViewParent parent = view.getParent();
                tnbVar = view;
                if (parent != null) {
                    ((ViewGroup) view.getParent()).removeView(view);
                    tnbVar = view;
                }
            }
        } else {
            tnbVar = new PollVotesAlert$UserCell(gl8Var, context);
        }
        return new xa9(tnbVar);
    }

    @Override
    public final void y(xa9 xa9Var) {
        boolean z;
        if (xa9Var.f == 0) {
            int b = xa9Var.b();
            int S = S(b);
            int Q = Q(b) - 1;
            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) xa9Var.a;
            gl8 gl8Var = this.s;
            fl8 fl8Var = (fl8) gl8Var.w1.get(S - 1);
            TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) fl8Var.b.get(Q);
            TLObject c2 = ye7.t1(gl8Var.a).c2(fh3.n(messagePeerVote.peer));
            int i = messagePeerVote.date;
            boolean z2 = true;
            if (Q == fl8Var.b() - 1 && TextUtils.isEmpty(fl8Var.c) && !fl8Var.e) {
                z = false;
            } else {
                z = true;
            }
            df0 df0Var = pollVotesAlert$UserCell.a;
            yoa yoaVar = pollVotesAlert$UserCell.b;
            if (c2 instanceof TLRPC.User) {
                pollVotesAlert$UserCell.h = (TLRPC.User) c2;
                pollVotesAlert$UserCell.n = null;
            } else if (c2 instanceof TLRPC.Chat) {
                pollVotesAlert$UserCell.n = (TLRPC.Chat) c2;
                pollVotesAlert$UserCell.h = null;
            } else {
                pollVotesAlert$UserCell.h = null;
                pollVotesAlert$UserCell.n = null;
            }
            long j = i;
            pollVotesAlert$UserCell.d.setText(nd6.D0().o0().format(1000 * j));
            pollVotesAlert$UserCell.c.setText(nd6.r(j, true));
            pollVotesAlert$UserCell.s = z;
            if (c2 != null) {
                z2 = false;
            }
            pollVotesAlert$UserCell.x = z2;
            pollVotesAlert$UserCell.w = Q;
            if (c2 == null) {
                yoaVar.l("", false);
                df0Var.setImageDrawable(null);
            } else {
                rc0 rc0Var = pollVotesAlert$UserCell.e;
                TLRPC.User user = pollVotesAlert$UserCell.h;
                if (user != null) {
                    rc0Var.q(user);
                    TLRPC.UserStatus userStatus = pollVotesAlert$UserCell.h.status;
                } else {
                    TLRPC.Chat chat = pollVotesAlert$UserCell.n;
                    if (chat != null) {
                        rc0Var.p(chat);
                    }
                }
                TLRPC.User user2 = pollVotesAlert$UserCell.h;
                if (user2 != null) {
                    String r = nec.r(user2);
                    pollVotesAlert$UserCell.r = r;
                    pollVotesAlert$UserCell.r = b10.f(yoaVar, r, false, null, 0);
                } else {
                    TLRPC.Chat chat2 = pollVotesAlert$UserCell.n;
                    if (chat2 != null) {
                        String str = chat2.title;
                        pollVotesAlert$UserCell.r = str;
                        pollVotesAlert$UserCell.r = b10.f(yoaVar, str, false, null, 0);
                    } else {
                        pollVotesAlert$UserCell.r = "";
                    }
                }
                yoaVar.l(pollVotesAlert$UserCell.r, false);
                w4b w4bVar = pollVotesAlert$UserCell.f;
                TLRPC.User user3 = pollVotesAlert$UserCell.h;
                TLRPC.Chat chat3 = pollVotesAlert$UserCell.n;
                int i2 = brb.z9;
                gl8 gl8Var2 = pollVotesAlert$UserCell.F;
                qn qnVar = gl8.L1;
                yoaVar.i(w4bVar.b(user3, chat3, brb.v0(i2, gl8Var2.J0), false));
                TLRPC.Chat chat4 = pollVotesAlert$UserCell.n;
                if (chat4 != null) {
                    df0Var.g(chat4, rc0Var);
                } else {
                    TLRPC.User user4 = pollVotesAlert$UserCell.h;
                    if (user4 != null) {
                        df0Var.g(user4, rc0Var);
                    } else {
                        df0Var.setImageDrawable(rc0Var);
                    }
                }
            }
            ArrayList arrayList = pollVotesAlert$UserCell.E;
            if (arrayList != null) {
                Property property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(df0Var, property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.E.add(ObjectAnimator.ofFloat(yoaVar, property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.E.add(ObjectAnimator.ofFloat(pollVotesAlert$UserCell, gl8.L1, 1.0f, 0.0f));
            } else if (!pollVotesAlert$UserCell.x) {
                pollVotesAlert$UserCell.y = 0.0f;
            }
        }
    }
}
