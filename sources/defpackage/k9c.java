package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class k9c extends TLObject {
    public static final int a = 0;
    public String base_lang_code;
    public boolean beta;
    private int flags;
    public String lang_code;
    public String name;
    public String native_name;
    public boolean official;
    public String plural_code;
    public boolean rtl;
    public int strings_count;
    public int translated_count;
    public String translations_url;

    @Override
    public final String getName() {
        return "langPackLanguage";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.official = TLObject.hasFlag(readInt32, 1);
        this.rtl = TLObject.hasFlag(this.flags, 4);
        this.beta = TLObject.hasFlag(this.flags, 8);
        this.name = inputSerializedData.readString(z);
        this.native_name = inputSerializedData.readString(z);
        this.lang_code = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.base_lang_code = inputSerializedData.readString(z);
        }
        this.plural_code = inputSerializedData.readString(z);
        this.strings_count = inputSerializedData.readInt32(z);
        this.translated_count = inputSerializedData.readInt32(z);
        this.translations_url = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-288727837);
        int flag = TLObject.setFlag(this.flags, 1, this.official);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.rtl);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 8, this.beta);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        outputSerializedData.writeString(this.name);
        outputSerializedData.writeString(this.native_name);
        outputSerializedData.writeString(this.lang_code);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.base_lang_code);
        }
        outputSerializedData.writeString(this.plural_code);
        outputSerializedData.writeInt32(this.strings_count);
        outputSerializedData.writeInt32(this.translated_count);
        outputSerializedData.writeString(this.translations_url);
    }
}
