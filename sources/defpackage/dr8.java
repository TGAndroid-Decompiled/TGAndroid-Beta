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
public final class dr8 extends ff9 {
    public final Context r;
    public final ir8 s;

    public dr8(ir8 ir8Var, Context context) {
        this.s = ir8Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(kf9 kf9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        int i2 = 1;
        if (i == 0) {
            return 1;
        }
        hr8 hr8Var = (hr8) this.s.v1.get(i - 1);
        int b = hr8Var.b() + 1;
        if (TextUtils.isEmpty(hr8Var.c) && !hr8Var.e) {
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
        if (i4 >= 0 && i4 < arrayList.size() && (i3 = i2 - 1) < ((hr8) arrayList.get(i4)).b()) {
            return Integer.valueOf(Objects.hash(Long.valueOf(fj3.n(((mfc) ((hr8) arrayList.get(i4)).b.get(i3)).peer))));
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
        if (i2 - 1 < ((hr8) this.s.v1.get(i - 1)).b()) {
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
        ir8 ir8Var = this.s;
        ojc ojcVar = ir8Var.r1;
        xa7 xa7Var = ir8Var.q1;
        if (view == null) {
            view = new cr8(this, this.r);
        }
        gr8 gr8Var = (gr8) view;
        if (i == 0) {
            gr8Var.setAlpha(0.0f);
            return view;
        }
        view.setAlpha(1.0f);
        hr8 hr8Var = (hr8) ir8Var.v1.get(i - 1);
        int size = ojcVar.answers.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.PollAnswer pollAnswer = ojcVar.answers.get(i3);
            if (Arrays.equals(pollAnswer.option, hr8Var.d) && ((er8) ir8Var.u1.get(hr8Var)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (xa7Var != null && xa7Var.M2 && (message = xa7Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i2 >= xa7Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) xa7Var.k.translatedPoll.b.get(i2);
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
                gr8Var.a(str, arrayList, ir8Var.A0(hr8Var.d), hr8Var.a, hr8Var.a(), false);
                gr8Var.setTag(2131296587, hr8Var);
                return view;
            }
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, kg9 kg9Var) {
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
    public final void W(int i, int i2, kg9 kg9Var) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        ir8 ir8Var = this.s;
        ojc ojcVar = ir8Var.r1;
        ArrayList arrayList2 = ir8Var.v1;
        xa7 xa7Var = ir8Var.q1;
        int i3 = kg9Var.f;
        View view = kg9Var.a;
        int i4 = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                hr8 hr8Var = (hr8) arrayList2.get(i - 1);
                ((tfe) view).o(2131230875, ki6.G(hr8Var.a - hr8Var.b(), "ShowVotes", new Object[0]), false);
                return;
            }
            return;
        }
        gr8 gr8Var = (gr8) view;
        hr8 hr8Var2 = (hr8) arrayList2.get(i - 1);
        ArrayList arrayList3 = hr8Var2.b;
        byte[] bArr = hr8Var2.d;
        mfc mfcVar = (mfc) arrayList3.get(0);
        int size = ojcVar.answers.size();
        for (int i5 = 0; i5 < size; i5++) {
            TLRPC.PollAnswer pollAnswer = ojcVar.answers.get(i5);
            if (Arrays.equals(pollAnswer.option, bArr) && ((er8) ir8Var.u1.get(hr8Var2)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (xa7Var != null && xa7Var.M2 && (message = xa7Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i4 >= xa7Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) xa7Var.k.translatedPoll.b.get(i4);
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
                gr8Var.a(str, arrayList, ir8Var.A0(bArr), hr8Var2.a, hr8Var2.a(), false);
                gr8Var.setTag(2131296587, hr8Var2);
                return;
            }
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        tfe tfeVar;
        ir8 ir8Var = this.s;
        View view = ir8Var.w1;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    tfe tfeVar2 = new tfe(23, context, true);
                    tfeVar2.setOffsetFromImage(65);
                    cke.h(aje.b5, ir8Var.K0, tfeVar2);
                    tfeVar2.g(aje.H6, aje.k6);
                    tfeVar = tfeVar2;
                } else {
                    View cr8Var = new cr8(this, context);
                    cr8Var.setTag(-33024);
                    tfeVar = cr8Var;
                }
            } else {
                ViewParent parent = view.getParent();
                tfeVar = view;
                if (parent != null) {
                    ((ViewGroup) view.getParent()).removeView(view);
                    tfeVar = view;
                }
            }
        } else {
            tfeVar = new PollVotesAlert$UserCell(ir8Var, context);
        }
        return new kg9(tfeVar);
    }

    @Override
    public final void y(kg9 kg9Var) {
        boolean z;
        if (kg9Var.f == 0) {
            int b = kg9Var.b();
            int S = S(b);
            int Q = Q(b) - 1;
            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) kg9Var.a;
            ir8 ir8Var = this.s;
            hr8 hr8Var = (hr8) ir8Var.v1.get(S - 1);
            mfc mfcVar = (mfc) hr8Var.b.get(Q);
            TLObject f2 = gj7.w1(ir8Var.a).f2(fj3.n(mfcVar.peer));
            int i = mfcVar.date;
            boolean z2 = true;
            if (Q == hr8Var.b() - 1 && TextUtils.isEmpty(hr8Var.c) && !hr8Var.e) {
                z = false;
            } else {
                z = true;
            }
            cg0 cg0Var = pollVotesAlert$UserCell.a;
            hua huaVar = pollVotesAlert$UserCell.b;
            if (f2 instanceof qzc) {
                pollVotesAlert$UserCell.h = (qzc) f2;
                pollVotesAlert$UserCell.n = null;
            } else if (f2 instanceof tub) {
                pollVotesAlert$UserCell.n = (tub) f2;
                pollVotesAlert$UserCell.h = null;
            } else {
                pollVotesAlert$UserCell.h = null;
                pollVotesAlert$UserCell.n = null;
            }
            long j = i;
            pollVotesAlert$UserCell.d.setText(ki6.D0().o0().format(1000 * j));
            pollVotesAlert$UserCell.c.setText(ki6.r(j, true));
            pollVotesAlert$UserCell.s = z;
            if (f2 != null) {
                z2 = false;
            }
            pollVotesAlert$UserCell.x = z2;
            pollVotesAlert$UserCell.w = Q;
            if (f2 == null) {
                huaVar.l("", false);
                cg0Var.setImageDrawable(null);
            } else {
                sd0 sd0Var = pollVotesAlert$UserCell.e;
                qzc qzcVar = pollVotesAlert$UserCell.h;
                if (qzcVar != null) {
                    sd0Var.p(qzcVar);
                    n0d n0dVar = pollVotesAlert$UserCell.h.status;
                } else {
                    tub tubVar = pollVotesAlert$UserCell.n;
                    if (tubVar != null) {
                        sd0Var.o(tubVar);
                    }
                }
                qzc qzcVar2 = pollVotesAlert$UserCell.h;
                if (qzcVar2 != null) {
                    String r = n6f.r(qzcVar2);
                    pollVotesAlert$UserCell.r = r;
                    pollVotesAlert$UserCell.r = h50.f(huaVar, r, false, null, 0);
                } else {
                    tub tubVar2 = pollVotesAlert$UserCell.n;
                    if (tubVar2 != null) {
                        String str = tubVar2.title;
                        pollVotesAlert$UserCell.r = str;
                        pollVotesAlert$UserCell.r = h50.f(huaVar, str, false, null, 0);
                    } else {
                        pollVotesAlert$UserCell.r = "";
                    }
                }
                huaVar.l(pollVotesAlert$UserCell.r, false);
                dab dabVar = pollVotesAlert$UserCell.f;
                qzc qzcVar3 = pollVotesAlert$UserCell.h;
                tub tubVar3 = pollVotesAlert$UserCell.n;
                int i2 = aje.t9;
                ir8 ir8Var2 = pollVotesAlert$UserCell.I;
                bo boVar = ir8.K1;
                huaVar.i(dabVar.a(qzcVar3, tubVar3, aje.u0(i2, ir8Var2.K0), false));
                tub tubVar4 = pollVotesAlert$UserCell.n;
                if (tubVar4 != null) {
                    cg0Var.g(tubVar4, sd0Var);
                } else {
                    qzc qzcVar4 = pollVotesAlert$UserCell.h;
                    if (qzcVar4 != null) {
                        cg0Var.g(qzcVar4, sd0Var);
                    } else {
                        cg0Var.setImageDrawable(sd0Var);
                    }
                }
            }
            ArrayList arrayList = pollVotesAlert$UserCell.H;
            if (arrayList != null) {
                Property property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(cg0Var, property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.H.add(ObjectAnimator.ofFloat(huaVar, property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.H.add(ObjectAnimator.ofFloat(pollVotesAlert$UserCell, ir8.K1, 1.0f, 0.0f));
            } else if (!pollVotesAlert$UserCell.x) {
                pollVotesAlert$UserCell.y = 0.0f;
            }
        }
    }
}
