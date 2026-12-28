package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class bid extends TLObject {
    public int flags;
    public boolean isFinal;
    public int pts;
    public int timeout;
    public ArrayList<TLRPC.Message> new_messages = new ArrayList<>();
    public ArrayList<zsc> other_updates = new ArrayList<>();
    public ArrayList<tub> chats = new ArrayList<>();
    public ArrayList<qzc> users = new ArrayList<>();
    public ArrayList<TLRPC.Message> messages = new ArrayList<>();
}
