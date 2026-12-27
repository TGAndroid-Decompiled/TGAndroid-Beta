package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class nqc extends TLObject {
    public int count;
    public ArrayList<TLRPC.User> users = new ArrayList<>();
}
