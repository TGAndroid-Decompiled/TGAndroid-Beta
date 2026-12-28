package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class f0f extends TLObject {
    public TLRPC.TL_textWithEntities a;
    public ArrayList b = new ArrayList();
    public TLRPC.TL_textWithEntities c;

    public static f0f a(TLRPC.TL_messageMediaPoll tL_messageMediaPoll) {
        ojc ojcVar = tL_messageMediaPoll.poll;
        f0f f0fVar = new f0f();
        f0fVar.a = ojcVar.question;
        for (int i = 0; i < ojcVar.answers.size(); i++) {
            TLRPC.PollAnswer pollAnswer = ojcVar.answers.get(i);
            TLRPC.TL_pollAnswer tL_pollAnswer = new TLRPC.TL_pollAnswer();
            tL_pollAnswer.text = pollAnswer.text;
            tL_pollAnswer.option = pollAnswer.option;
            f0fVar.b.add(tL_pollAnswer);
        }
        rjc rjcVar = tL_messageMediaPoll.results;
        if (rjcVar != null && !TextUtils.isEmpty(rjcVar.solution)) {
            TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
            f0fVar.c = tL_textWithEntities;
            rjc rjcVar2 = tL_messageMediaPoll.results;
            tL_textWithEntities.text = rjcVar2.solution;
            tL_textWithEntities.entities = rjcVar2.solution_entities;
        }
        return f0fVar;
    }

    public static boolean b(xa7 xa7Var, f0f f0fVar) {
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll;
        ojc ojcVar;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        TLRPC.MessageMedia r1 = xa7.r1(xa7Var);
        if (!(r1 instanceof TLRPC.TL_messageMediaPoll) || (ojcVar = (tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) r1).poll) == null) {
            return true;
        }
        if (ojcVar.question != null) {
            z = true;
        } else {
            z = false;
        }
        if (f0fVar.a != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z != z2) {
            return false;
        }
        rjc rjcVar = tL_messageMediaPoll.results;
        if (rjcVar != null && rjcVar.solution != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (f0fVar.c != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z3 == z4 && ojcVar.answers.size() == f0fVar.b.size()) {
            return true;
        }
        return false;
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        if ((readInt32 & 1) != 0) {
            this.a = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if ((readInt32 & 2) != 0) {
            this.b = Vector.deserialize(inputSerializedData, new wte((byte) 6), z);
        }
        if ((readInt32 & 4) != 0) {
            this.c = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        int i;
        outputSerializedData.writeInt32(613759672);
        if (this.a != null) {
            i = 1;
        } else {
            i = 0;
        }
        ArrayList arrayList = this.b;
        if (arrayList != null && !arrayList.isEmpty()) {
            i |= 2;
        }
        if (this.c != null) {
            i |= 4;
        }
        outputSerializedData.writeInt32(i);
        if ((i & 1) != 0) {
            this.a.serializeToStream(outputSerializedData);
        }
        if ((i & 2) != 0) {
            Vector.serialize(outputSerializedData, this.b);
        }
        if ((i & 4) != 0) {
            this.c.serializeToStream(outputSerializedData);
        }
    }
}
