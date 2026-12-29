package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class u3f extends TLObject {
    public TLRPC.TL_textWithEntities a;
    public ArrayList b = new ArrayList();
    public TLRPC.TL_textWithEntities c;

    public static u3f a(TLRPC.TL_messageMediaPoll tL_messageMediaPoll) {
        gmc gmcVar = tL_messageMediaPoll.poll;
        u3f u3fVar = new u3f();
        u3fVar.a = gmcVar.question;
        for (int i = 0; i < gmcVar.answers.size(); i++) {
            TLRPC.PollAnswer pollAnswer = gmcVar.answers.get(i);
            TLRPC.TL_pollAnswer tL_pollAnswer = new TLRPC.TL_pollAnswer();
            tL_pollAnswer.text = pollAnswer.text;
            tL_pollAnswer.option = pollAnswer.option;
            u3fVar.b.add(tL_pollAnswer);
        }
        jmc jmcVar = tL_messageMediaPoll.results;
        if (jmcVar != null && !TextUtils.isEmpty(jmcVar.solution)) {
            TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
            u3fVar.c = tL_textWithEntities;
            jmc jmcVar2 = tL_messageMediaPoll.results;
            tL_textWithEntities.text = jmcVar2.solution;
            tL_textWithEntities.entities = jmcVar2.solution_entities;
        }
        return u3fVar;
    }

    public static boolean b(dc7 dc7Var, u3f u3fVar) {
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll;
        gmc gmcVar;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        TLRPC.MessageMedia r1 = dc7.r1(dc7Var);
        if (!(r1 instanceof TLRPC.TL_messageMediaPoll) || (gmcVar = (tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) r1).poll) == null) {
            return true;
        }
        if (gmcVar.question != null) {
            z = true;
        } else {
            z = false;
        }
        if (u3fVar.a != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z != z2) {
            return false;
        }
        jmc jmcVar = tL_messageMediaPoll.results;
        if (jmcVar != null && jmcVar.solution != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (u3fVar.c != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z3 == z4 && gmcVar.answers.size() == u3fVar.b.size()) {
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
            this.b = Vector.deserialize(inputSerializedData, new cze((byte) 9), z);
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
