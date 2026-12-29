package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class vkd extends TLObject {
    public int flags;
    public boolean isFinal;
    public int pts;
    public int timeout;
    public ArrayList<TLRPC.Message> new_messages = new ArrayList<>();
    public ArrayList<rvc> other_updates = new ArrayList<>();
    public ArrayList<bxb> chats = new ArrayList<>();
    public ArrayList<k2d> users = new ArrayList<>();
    public ArrayList<TLRPC.Message> messages = new ArrayList<>();
}
