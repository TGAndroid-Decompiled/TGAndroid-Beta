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
public final class nz8 extends jo9 {
    public final Context r;
    public final sz8 s;

    public nz8(sz8 sz8Var, Context context) {
        this.s = sz8Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(oo9 oo9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        int i2 = 1;
        if (i == 0) {
            return 1;
        }
        rz8 rz8Var = (rz8) this.s.v1.get(i - 1);
        int b = rz8Var.b() + 1;
        if (TextUtils.isEmpty(rz8Var.c) && !rz8Var.e) {
            i2 = 0;
        }
        return b + i2;
    }

    @Override
    public final Object O(int i, int i2) {
        int i3;
        ArrayList arrayList = this.s.v1;
        if (i == 0) {
            return 293145;
        }
        int i4 = i - 1;
        if (i2 == 0) {
            return -928312;
        }
        if (i4 >= 0 && i4 < arrayList.size() && (i3 = i2 - 1) < ((rz8) arrayList.get(i4)).b()) {
            return Integer.valueOf(Objects.hash(Long.valueOf(dm3.n(((TLRPC.MessagePeerVote) ((rz8) arrayList.get(i4)).b.get(i3)).peer))));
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
        if (i2 - 1 < ((rz8) this.s.v1.get(i - 1)).b()) {
            return 0;
        }
        return 3;
    }

    @Override
    public final int R() {
        return this.s.v1.size() + 1;
    }

    @Override
    public final View T(int i, View view) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        sz8 sz8Var = this.s;
        TLRPC.Poll poll = sz8Var.r1;
        vh7 vh7Var = sz8Var.q1;
        if (view == null) {
            view = new mz8(this, this.r);
        }
        qz8 qz8Var = (qz8) view;
        if (i == 0) {
            qz8Var.setAlpha(0.0f);
            return view;
        }
        view.setAlpha(1.0f);
        rz8 rz8Var = (rz8) sz8Var.v1.get(i - 1);
        int size = poll.answers.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
            if (Arrays.equals(pollAnswer.option, rz8Var.d) && ((oz8) sz8Var.u1.get(rz8Var)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (vh7Var != null && vh7Var.M2 && (message = vh7Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i2 >= vh7Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) vh7Var.k.translatedPoll.b.get(i2);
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
                qz8Var.a(str, arrayList, sz8Var.A0(rz8Var.d), rz8Var.a, rz8Var.a(), false);
                qz8Var.setTag(2131296587, rz8Var);
                return view;
            }
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, pp9 pp9Var) {
        if (i != 0 && i2 != 0) {
            ArrayList arrayList = this.s.y1;
            if (arrayList == null || arrayList.isEmpty()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, pp9 pp9Var) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        sz8 sz8Var = this.s;
        TLRPC.Poll poll = sz8Var.r1;
        ArrayList arrayList2 = sz8Var.v1;
        vh7 vh7Var = sz8Var.q1;
        int i3 = pp9Var.f;
        View view = pp9Var.a;
        int i4 = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                rz8 rz8Var = (rz8) arrayList2.get(i - 1);
                ((hod) view).o(2131230875, qo6.G(rz8Var.a - rz8Var.b(), "ShowVotes", new Object[0]), false);
                return;
            }
            return;
        }
        qz8 qz8Var = (qz8) view;
        rz8 rz8Var2 = (rz8) arrayList2.get(i - 1);
        ArrayList arrayList3 = rz8Var2.b;
        byte[] bArr = rz8Var2.d;
        TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) arrayList3.get(0);
        int size = poll.answers.size();
        for (int i5 = 0; i5 < size; i5++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i5);
            if (Arrays.equals(pollAnswer.option, bArr) && ((oz8) sz8Var.u1.get(rz8Var2)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (vh7Var != null && vh7Var.M2 && (message = vh7Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i4 >= vh7Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) vh7Var.k.translatedPoll.b.get(i4);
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
                qz8Var.a(str, arrayList, sz8Var.A0(bArr), rz8Var2.a, rz8Var2.a(), false);
                qz8Var.setTag(2131296587, rz8Var2);
                return;
            }
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        hod hodVar;
        sz8 sz8Var = this.s;
        View view = sz8Var.w1;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    hod hodVar2 = new hod(23, context, true);
                    hodVar2.setOffsetFromImage(65);
                    qsd.h(ord.b5, sz8Var.K0, hodVar2);
                    hodVar2.g(ord.H6, ord.k6);
                    hodVar = hodVar2;
                } else {
                    View mz8Var = new mz8(this, context);
                    mz8Var.setTag(-33024);
                    hodVar = mz8Var;
                }
            } else {
                ViewParent parent = view.getParent();
                hodVar = view;
                if (parent != null) {
                    ((ViewGroup) view.getParent()).removeView(view);
                    hodVar = view;
                }
            }
        } else {
            hodVar = new PollVotesAlert$UserCell(sz8Var, context);
        }
        return new pp9(hodVar);
    }

    @Override
    public final void y(pp9 pp9Var) {
        boolean z;
        if (pp9Var.f == 0) {
            int b = pp9Var.b();
            int S = S(b);
            int Q = Q(b) - 1;
            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) pp9Var.a;
            sz8 sz8Var = this.s;
            rz8 rz8Var = (rz8) sz8Var.v1.get(S - 1);
            TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) rz8Var.b.get(Q);
            TLObject f2 = kq7.w1(sz8Var.a).f2(dm3.n(messagePeerVote.peer));
            int i = messagePeerVote.date;
            boolean z2 = true;
            if (Q == rz8Var.b() - 1 && TextUtils.isEmpty(rz8Var.c) && !rz8Var.e) {
                z = false;
            } else {
                z = true;
            }
            vg0 vg0Var = pollVotesAlert$UserCell.a;
            i5b i5bVar = pollVotesAlert$UserCell.b;
            if (f2 instanceof TLRPC.User) {
                pollVotesAlert$UserCell.h = (TLRPC.User) f2;
                pollVotesAlert$UserCell.n = null;
            } else if (f2 instanceof TLRPC.Chat) {
                pollVotesAlert$UserCell.n = (TLRPC.Chat) f2;
                pollVotesAlert$UserCell.h = null;
            } else {
                pollVotesAlert$UserCell.h = null;
                pollVotesAlert$UserCell.n = null;
            }
            long j = i;
            pollVotesAlert$UserCell.d.setText(qo6.D0().o0().format(1000 * j));
            pollVotesAlert$UserCell.c.setText(qo6.r(j, true));
            pollVotesAlert$UserCell.s = z;
            if (f2 != null) {
                z2 = false;
            }
            pollVotesAlert$UserCell.x = z2;
            pollVotesAlert$UserCell.w = Q;
            if (f2 == null) {
                i5bVar.l("", false);
                vg0Var.setImageDrawable(null);
            } else {
                je0 je0Var = pollVotesAlert$UserCell.e;
                TLRPC.User user = pollVotesAlert$UserCell.h;
                if (user != null) {
                    je0Var.q(user);
                    TLRPC.UserStatus userStatus = pollVotesAlert$UserCell.h.status;
                } else {
                    TLRPC.Chat chat = pollVotesAlert$UserCell.n;
                    if (chat != null) {
                        je0Var.p(chat);
                    }
                }
                TLRPC.User user2 = pollVotesAlert$UserCell.h;
                if (user2 != null) {
                    String r = zfe.r(user2);
                    pollVotesAlert$UserCell.r = r;
                    pollVotesAlert$UserCell.r = w50.f(i5bVar, r, false, null, 0);
                } else {
                    TLRPC.Chat chat2 = pollVotesAlert$UserCell.n;
                    if (chat2 != null) {
                        String str = chat2.title;
                        pollVotesAlert$UserCell.r = str;
                        pollVotesAlert$UserCell.r = w50.f(i5bVar, str, false, null, 0);
                    } else {
                        pollVotesAlert$UserCell.r = "";
                    }
                }
                i5bVar.l(pollVotesAlert$UserCell.r, false);
                klb klbVar = pollVotesAlert$UserCell.f;
                TLRPC.User user3 = pollVotesAlert$UserCell.h;
                TLRPC.Chat chat3 = pollVotesAlert$UserCell.n;
                int i2 = ord.t9;
                sz8 sz8Var2 = pollVotesAlert$UserCell.I;
                po poVar = sz8.K1;
                i5bVar.i(klbVar.b(user3, chat3, ord.u0(i2, sz8Var2.K0), false));
                TLRPC.Chat chat4 = pollVotesAlert$UserCell.n;
                if (chat4 != null) {
                    vg0Var.g(chat4, je0Var);
                } else {
                    TLRPC.User user4 = pollVotesAlert$UserCell.h;
                    if (user4 != null) {
                        vg0Var.g(user4, je0Var);
                    } else {
                        vg0Var.setImageDrawable(je0Var);
                    }
                }
            }
            ArrayList arrayList = pollVotesAlert$UserCell.H;
            if (arrayList != null) {
                Property property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(vg0Var, property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.H.add(ObjectAnimator.ofFloat(i5bVar, property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.H.add(ObjectAnimator.ofFloat(pollVotesAlert$UserCell, sz8.K1, 1.0f, 0.0f));
            } else if (!pollVotesAlert$UserCell.x) {
                pollVotesAlert$UserCell.y = 0.0f;
            }
        }
    }
}
