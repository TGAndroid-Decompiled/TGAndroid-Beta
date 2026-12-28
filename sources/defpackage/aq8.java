package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class aq8 extends c6 {
    public final iq8 a;

    public aq8(iq8 iq8Var) {
        this.a = iq8Var;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        iq8 iq8Var = this.a;
        boolean[] zArr = iq8Var.x;
        CharSequence[] charSequenceArr = iq8Var.w;
        yv1 yv1Var = iq8Var.f;
        if (i == -1) {
            if (iq8Var.r0(true)) {
                iq8Var.finishFragment();
            }
        } else if (i == 1) {
            int i9 = 0;
            if (iq8Var.h0) {
                CharSequence[] charSequenceArr2 = {o82.n0(iq8Var.I)};
                i6 = ((e) iq8Var).currentAccount;
                ArrayList<TLRPC.MessageEntity> Z = sy6.e0(i6).Z(charSequenceArr2, true, true);
                CharSequence charSequence = charSequenceArr2[0];
                int size = Z.size();
                for (int i10 = 0; i10 < size; i10++) {
                    TLRPC.MessageEntity messageEntity = Z.get(i10);
                    if (messageEntity.offset + messageEntity.length > charSequence.length()) {
                        messageEntity.length = charSequence.length() - messageEntity.offset;
                    }
                }
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = new TLRPC.TL_messageMediaToDo();
                osc oscVar = new osc();
                tL_messageMediaToDo.todo = oscVar;
                oscVar.others_can_append = iq8Var.L;
                oscVar.others_can_complete = iq8Var.N;
                oscVar.title = new TLRPC.TL_textWithEntities();
                tL_messageMediaToDo.todo.title.text = charSequence.toString();
                tL_messageMediaToDo.todo.title.entities = Z;
                if (iq8Var.r != null) {
                    int i11 = 0;
                    i7 = 0;
                    while (true) {
                        int[] iArr = iq8Var.r;
                        if (i11 >= iArr.length) {
                            break;
                        }
                        i7 = Math.max(i7, iArr[i11]);
                        i11++;
                    }
                } else {
                    i7 = 0;
                }
                for (int i12 = 0; i12 < charSequenceArr.length; i12++) {
                    if (!TextUtils.isEmpty(o82.n0(charSequenceArr[i12]))) {
                        CharSequence[] charSequenceArr3 = {o82.n0(charSequenceArr[i12])};
                        i8 = ((e) iq8Var).currentAccount;
                        ArrayList<TLRPC.MessageEntity> Z2 = sy6.e0(i8).Z(charSequenceArr3, true, true);
                        CharSequence charSequence2 = charSequenceArr3[0];
                        int size2 = Z2.size();
                        for (int i13 = 0; i13 < size2; i13++) {
                            TLRPC.MessageEntity messageEntity2 = Z2.get(i13);
                            if (messageEntity2.offset + messageEntity2.length > charSequence2.length()) {
                                messageEntity2.length = charSequence2.length() - messageEntity2.offset;
                            }
                        }
                        ?? tLObject = new TLObject();
                        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                        tLObject.title = tL_textWithEntities;
                        tL_textWithEntities.text = charSequence2.toString();
                        tLObject.title.entities = Z2;
                        int[] iArr2 = iq8Var.r;
                        if (iArr2 != null && i12 < iArr2.length) {
                            tLObject.id = iArr2[i12];
                        } else {
                            i7++;
                            tLObject.id = i7;
                        }
                        tL_messageMediaToDo.todo.list.add(tLObject);
                    }
                }
                if (yv1Var.f8()) {
                    qk.J(yv1Var.getParentActivity(), yv1Var.a(), new ed8(this, tL_messageMediaToDo, (byte) 11));
                    return;
                }
                iq8Var.i0.a(tL_messageMediaToDo);
                iq8Var.finishFragment();
            } else if (!iq8Var.P || iq8Var.a.getAlpha() == 1.0f) {
                CharSequence[] charSequenceArr4 = {o82.n0(iq8Var.I)};
                i2 = ((e) iq8Var).currentAccount;
                ArrayList<TLRPC.MessageEntity> Z3 = sy6.e0(i2).Z(charSequenceArr4, true, true);
                CharSequence charSequence3 = charSequenceArr4[0];
                int size3 = Z3.size();
                for (int i14 = 0; i14 < size3; i14++) {
                    TLRPC.MessageEntity messageEntity3 = Z3.get(i14);
                    if (messageEntity3.offset + messageEntity3.length > charSequence3.length()) {
                        messageEntity3.length = charSequence3.length() - messageEntity3.offset;
                    }
                }
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = new TLRPC.TL_messageMediaPoll();
                ojc ojcVar = new ojc();
                tL_messageMediaPoll.poll = ojcVar;
                ojcVar.multiple_choice = iq8Var.O;
                ojcVar.quiz = iq8Var.P;
                ojcVar.public_voters = !iq8Var.K;
                ojcVar.question = new TLRPC.TL_textWithEntities();
                tL_messageMediaPoll.poll.question.text = charSequence3.toString();
                tL_messageMediaPoll.poll.question.entities = Z3;
                ArrayList arrayList = new ArrayList(iq8Var.n);
                int i15 = 0;
                while (i15 < charSequenceArr.length) {
                    if (TextUtils.isEmpty(o82.n0(charSequenceArr[i15]))) {
                        i5 = i9;
                    } else {
                        CharSequence[] charSequenceArr5 = new CharSequence[1];
                        charSequenceArr5[i9] = o82.n0(charSequenceArr[i15]);
                        i4 = ((e) iq8Var).currentAccount;
                        ArrayList<TLRPC.MessageEntity> Z4 = sy6.e0(i4).Z(charSequenceArr5, true, true);
                        CharSequence charSequence4 = charSequenceArr5[i9];
                        int size4 = Z4.size();
                        int i16 = i9;
                        while (i16 < size4) {
                            TLRPC.MessageEntity messageEntity4 = Z4.get(i16);
                            int i17 = i9;
                            if (messageEntity4.offset + messageEntity4.length > charSequence4.length()) {
                                messageEntity4.length = charSequence4.length() - messageEntity4.offset;
                            }
                            i16++;
                            i9 = i17;
                        }
                        i5 = i9;
                        TLRPC.TL_pollAnswer tL_pollAnswer = new TLRPC.TL_pollAnswer();
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                        tL_pollAnswer.text = tL_textWithEntities2;
                        tL_textWithEntities2.text = charSequence4.toString();
                        tL_pollAnswer.text.entities = Z4;
                        byte[] bArr = new byte[1];
                        tL_pollAnswer.option = bArr;
                        bArr[i5] = (byte) (tL_messageMediaPoll.poll.answers.size() + 48);
                        if ((iq8Var.O || iq8Var.P) && zArr[i15]) {
                            arrayList.add(Integer.valueOf(tL_messageMediaPoll.poll.answers.size()));
                        }
                        tL_messageMediaPoll.poll.answers.add(tL_pollAnswer);
                    }
                    i15++;
                    i9 = i5;
                }
                int i18 = i9;
                tL_messageMediaPoll.results = new rjc();
                CharSequence n0 = o82.n0(iq8Var.J);
                if (n0 != null) {
                    tL_messageMediaPoll.results.solution = n0.toString();
                    CharSequence[] charSequenceArr6 = new CharSequence[1];
                    charSequenceArr6[i18] = n0;
                    i3 = ((e) iq8Var).currentAccount;
                    ArrayList<TLRPC.MessageEntity> Z5 = sy6.e0(i3).Z(charSequenceArr6, true, true);
                    if (Z5 != null && !Z5.isEmpty()) {
                        tL_messageMediaPoll.results.solution_entities = Z5;
                    }
                    if (!TextUtils.isEmpty(tL_messageMediaPoll.results.solution)) {
                        tL_messageMediaPoll.results.flags |= 16;
                    }
                }
                if (yv1Var.f8()) {
                    qk.J(yv1Var.getParentActivity(), yv1Var.a(), new ed8(this, tL_messageMediaPoll, arrayList));
                    return;
                }
                iq8Var.i0.a(tL_messageMediaPoll);
                iq8Var.finishFragment();
            } else {
                int i19 = 0;
                while (i9 < zArr.length) {
                    if (!TextUtils.isEmpty(o82.n0(charSequenceArr[i9])) && zArr[i9]) {
                        i19++;
                    }
                    i9++;
                }
                if (i19 <= 0) {
                    for (int i20 = iq8Var.r0; i20 < iq8Var.r0 + iq8Var.H; i20++) {
                        kg9 N = iq8Var.c.N(i20);
                        if (N != null) {
                            View view = N.a;
                            if (view instanceof lq8) {
                                lq8 lq8Var = (lq8) view;
                                if (lq8Var.getTop() > nm.M(40.0f)) {
                                    iq8Var.h.c(lq8Var.getCheckBox());
                                    return;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
            }
        }
    }
}
