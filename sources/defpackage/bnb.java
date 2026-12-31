package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class bnb extends TLObject {
    public boolean can_modify_custom_description;
    public String company;
    public TLRPC.TL_textWithEntities custom_description;
    public long icon;
}
