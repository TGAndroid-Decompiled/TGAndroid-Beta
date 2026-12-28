package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;
public final class nvc extends zsc {
    public long chat_instance;
    public String chat_type;
    public byte[] data;
    private int flags;
    public a2c inline_message_id;
    public long query_id;
    public t2d query_type;
    public long user_id;
    public TL_wallet.card wallet_card;
    public long widget_id;

    @Override
    public final String getName() {
        return "updateInlineBotWidgetQuery";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        this.flags = inputSerializedData.readInt32(z);
        this.query_id = inputSerializedData.readInt64(z);
        this.query_type = t2d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.user_id = inputSerializedData.readInt64(z);
        int readInt32 = inputSerializedData.readInt32(z);
        if (readInt32 != -1995686519) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        this.inline_message_id = (a2c) TLObject.TLdeserialize("InputBotInlineMessageID", tLObject, inputSerializedData, readInt32, z);
        this.chat_instance = inputSerializedData.readInt64(z);
        this.chat_type = inputSerializedData.readString(z);
        this.data = inputSerializedData.readByteArray(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.widget_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.wallet_card = TL_wallet.card.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-1510965752);
        int i = this.flags;
        if (this.wallet_card != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 2, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.query_id);
        this.query_type.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.user_id);
        this.inline_message_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.chat_instance);
        outputSerializedData.writeString(this.chat_type);
        outputSerializedData.writeByteArray(this.data);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.widget_id);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.wallet_card.serializeToStream(outputSerializedData);
        }
    }
}
