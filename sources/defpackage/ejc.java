package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class ejc extends TLObject {
    public int saved_count;
    public ArrayList<TLRPC.TL_contact> contacts = new ArrayList<>();
    public ArrayList<TLRPC.User> users = new ArrayList<>();
}
