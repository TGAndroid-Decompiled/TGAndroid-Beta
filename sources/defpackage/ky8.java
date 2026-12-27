package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ky8 extends d6 {
    public final sy8 a;

    public ky8(sy8 sy8Var) {
        this.a = sy8Var;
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
        sy8 sy8Var = this.a;
        boolean[] zArr = sy8Var.x;
        CharSequence[] charSequenceArr = sy8Var.w;
        rx1 rx1Var = sy8Var.f;
        if (i == -1) {
            if (sy8Var.r0(true)) {
                sy8Var.finishFragment();
            }
        } else if (i == 1) {
            int i9 = 0;
            if (sy8Var.h0) {
                CharSequence[] charSequenceArr2 = {oa2.n0(sy8Var.I)};
                i6 = ((e) sy8Var).currentAccount;
                ArrayList<TLRPC.MessageEntity> Z = q57.e0(i6).Z(charSequenceArr2, true, true);
                CharSequence charSequence = charSequenceArr2[0];
                int size = Z.size();
                for (int i10 = 0; i10 < size; i10++) {
                    TLRPC.MessageEntity messageEntity = Z.get(i10);
                    if (messageEntity.offset + messageEntity.length > charSequence.length()) {
                        messageEntity.length = charSequence.length() - messageEntity.offset;
                    }
                }
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = new TLRPC.TL_messageMediaToDo();
                r9c r9cVar = new r9c();
                tL_messageMediaToDo.todo = r9cVar;
                r9cVar.others_can_append = sy8Var.L;
                r9cVar.others_can_complete = sy8Var.N;
                r9cVar.title = new TLRPC.TL_textWithEntities();
                tL_messageMediaToDo.todo.title.text = charSequence.toString();
                tL_messageMediaToDo.todo.title.entities = Z;
                if (sy8Var.r != null) {
                    int i11 = 0;
                    i7 = 0;
                    while (true) {
                        int[] iArr = sy8Var.r;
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
                    if (!TextUtils.isEmpty(oa2.n0(charSequenceArr[i12]))) {
                        CharSequence[] charSequenceArr3 = {oa2.n0(charSequenceArr[i12])};
                        i8 = ((e) sy8Var).currentAccount;
                        ArrayList<TLRPC.MessageEntity> Z2 = q57.e0(i8).Z(charSequenceArr3, true, true);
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
                        int[] iArr2 = sy8Var.r;
                        if (iArr2 != null && i12 < iArr2.length) {
                            tLObject.id = iArr2[i12];
                        } else {
                            i7++;
                            tLObject.id = i7;
                        }
                        tL_messageMediaToDo.todo.list.add(tLObject);
                    }
                }
                if (rx1Var.f8()) {
                    dl.J(rx1Var.getParentActivity(), rx1Var.a(), new il8(this, tL_messageMediaToDo, (byte) 11));
                    return;
                }
                sy8Var.i0.a(tL_messageMediaToDo);
                sy8Var.finishFragment();
            } else if (!sy8Var.P || sy8Var.a.getAlpha() == 1.0f) {
                CharSequence[] charSequenceArr4 = {oa2.n0(sy8Var.I)};
                i2 = ((e) sy8Var).currentAccount;
                ArrayList<TLRPC.MessageEntity> Z3 = q57.e0(i2).Z(charSequenceArr4, true, true);
                CharSequence charSequence3 = charSequenceArr4[0];
                int size3 = Z3.size();
                for (int i14 = 0; i14 < size3; i14++) {
                    TLRPC.MessageEntity messageEntity3 = Z3.get(i14);
                    if (messageEntity3.offset + messageEntity3.length > charSequence3.length()) {
                        messageEntity3.length = charSequence3.length() - messageEntity3.offset;
                    }
                }
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = new TLRPC.TL_messageMediaPoll();
                TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
                tL_messageMediaPoll.poll = tL_poll;
                tL_poll.multiple_choice = sy8Var.O;
                tL_poll.quiz = sy8Var.P;
                tL_poll.public_voters = !sy8Var.K;
                tL_poll.question = new TLRPC.TL_textWithEntities();
                tL_messageMediaPoll.poll.question.text = charSequence3.toString();
                tL_messageMediaPoll.poll.question.entities = Z3;
                ArrayList arrayList = new ArrayList(sy8Var.n);
                int i15 = 0;
                while (i15 < charSequenceArr.length) {
                    if (TextUtils.isEmpty(oa2.n0(charSequenceArr[i15]))) {
                        i5 = i9;
                    } else {
                        CharSequence[] charSequenceArr5 = new CharSequence[1];
                        charSequenceArr5[i9] = oa2.n0(charSequenceArr[i15]);
                        i4 = ((e) sy8Var).currentAccount;
                        ArrayList<TLRPC.MessageEntity> Z4 = q57.e0(i4).Z(charSequenceArr5, true, true);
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
                        if ((sy8Var.O || sy8Var.P) && zArr[i15]) {
                            arrayList.add(Integer.valueOf(tL_messageMediaPoll.poll.answers.size()));
                        }
                        tL_messageMediaPoll.poll.answers.add(tL_pollAnswer);
                    }
                    i15++;
                    i9 = i5;
                }
                int i18 = i9;
                tL_messageMediaPoll.results = new TLRPC.TL_pollResults();
                CharSequence n0 = oa2.n0(sy8Var.J);
                if (n0 != null) {
                    tL_messageMediaPoll.results.solution = n0.toString();
                    CharSequence[] charSequenceArr6 = new CharSequence[1];
                    charSequenceArr6[i18] = n0;
                    i3 = ((e) sy8Var).currentAccount;
                    ArrayList<TLRPC.MessageEntity> Z5 = q57.e0(i3).Z(charSequenceArr6, true, true);
                    if (Z5 != null && !Z5.isEmpty()) {
                        tL_messageMediaPoll.results.solution_entities = Z5;
                    }
                    if (!TextUtils.isEmpty(tL_messageMediaPoll.results.solution)) {
                        tL_messageMediaPoll.results.flags |= 16;
                    }
                }
                if (rx1Var.f8()) {
                    dl.J(rx1Var.getParentActivity(), rx1Var.a(), new il8(this, tL_messageMediaPoll, arrayList));
                    return;
                }
                sy8Var.i0.a(tL_messageMediaPoll);
                sy8Var.finishFragment();
            } else {
                int i19 = 0;
                while (i9 < zArr.length) {
                    if (!TextUtils.isEmpty(oa2.n0(charSequenceArr[i9])) && zArr[i9]) {
                        i19++;
                    }
                    i9++;
                }
                if (i19 <= 0) {
                    for (int i20 = sy8Var.r0; i20 < sy8Var.r0 + sy8Var.H; i20++) {
                        pp9 N = sy8Var.c.N(i20);
                        if (N != null) {
                            View view = N.a;
                            if (view instanceof vy8) {
                                vy8 vy8Var = (vy8) view;
                                if (vy8Var.getTop() > an.M(40.0f)) {
                                    sy8Var.h.c(vy8Var.getCheckBox());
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
