package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class i4c extends TLObject {
    public int flags;
    public int mute_until;
    public boolean show_previews;
    public boolean silent;
    public fjc sound;
    public boolean stories_hide_sender;
    public boolean stories_muted;
    public fjc stories_sound;

    @Override
    public final String getName() {
        return "inputPeerNotifySettings";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.show_previews = inputSerializedData.readBool(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.silent = inputSerializedData.readBool(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.mute_until = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.sound = fjc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.stories_muted = inputSerializedData.readBool(z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.stories_hide_sender = inputSerializedData.readBool(z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.stories_sound = fjc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-892638494);
        outputSerializedData.writeInt32(this.flags);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeBool(this.show_previews);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeBool(this.silent);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.mute_until);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.sound.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            outputSerializedData.writeBool(this.stories_muted);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            outputSerializedData.writeBool(this.stories_hide_sender);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.stories_sound.serializeToStream(outputSerializedData);
        }
    }
}
