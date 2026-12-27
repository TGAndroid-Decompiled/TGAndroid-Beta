package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;
public class a5d extends TLMethod {
    public static final int constructor = 1453575101;
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
    public int flags;
    public int id;
    public boolean invert_media;
    public TLRPC.InputMedia media;
    public String message;
    public boolean no_webpage;
    public TLRPC.InputPeer peer;
    public int quick_reply_shortcut_id;
    public TLRPC.ReplyMarkup reply_markup;
    public TL_iv.TL_inputRichMessage rich_message;
    public int schedule_date;
    public int schedule_repeat_period;
    public boolean transcribed;
    public ArrayList<TLRPC.TL_transcriptionTimestamp> transcription_timestamps;

    @Override
    public String getName() {
        return "messages.editMessage";
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        outputSerializedData.writeInt32(1453575101);
        int flag = TLObject.setFlag(this.flags, 2, this.no_webpage);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 65536, this.invert_media);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 16777216, this.transcribed);
        this.flags = flag3;
        boolean z5 = false;
        if (this.message != null) {
            z = true;
        } else {
            z = false;
        }
        int flag4 = TLObject.setFlag(flag3, 2048, z);
        this.flags = flag4;
        if (this.transcription_timestamps != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag5 = TLObject.setFlag(flag4, 33554432, z2);
        this.flags = flag5;
        if (this.media != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        int flag6 = TLObject.setFlag(flag5, 16384, z3);
        this.flags = flag6;
        if (this.reply_markup != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        int flag7 = TLObject.setFlag(flag6, 4, z4);
        this.flags = flag7;
        if (this.rich_message != null) {
            z5 = true;
        }
        int flag8 = TLObject.setFlag(flag7, 8388608, z5);
        this.flags = flag8;
        outputSerializedData.writeInt32(flag8);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.id);
        if (TLObject.hasFlag(this.flags, 2048)) {
            outputSerializedData.writeString(this.message);
        }
        if (TLObject.hasFlag(this.flags, 33554432)) {
            Vector.serialize(outputSerializedData, this.transcription_timestamps);
        }
        if (TLObject.hasFlag(this.flags, 16384)) {
            this.media.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.reply_markup.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serialize(outputSerializedData, this.entities);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            outputSerializedData.writeInt32(this.schedule_date);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            outputSerializedData.writeInt32(this.schedule_repeat_period);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            outputSerializedData.writeInt32(this.quick_reply_shortcut_id);
        }
        if (TLObject.hasFlag(this.flags, 8388608)) {
            this.rich_message.serializeToStream(outputSerializedData);
        }
    }

    @Override
    public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }
}
