package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_ephemeral;
public abstract class qjc extends TLObject {
    public long hash;
    public ArrayList<TL_ephemeral.EphemeralMessage> messages = new ArrayList<>();
}
