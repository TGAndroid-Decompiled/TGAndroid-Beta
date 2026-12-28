package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class fid extends TLObject {
    public int date;
    public kid intermediate_state;
    public int pts;
    public int seq;
    public kid state;
    public ArrayList<TLRPC.ForumTopic> topics;
    public ArrayList<TLRPC.Message> new_messages = new ArrayList<>();
    public ArrayList<qzb> new_encrypted_messages = new ArrayList<>();
    public ArrayList<zsc> other_updates = new ArrayList<>();
    public ArrayList<tub> chats = new ArrayList<>();
    public ArrayList<qzc> users = new ArrayList<>();
}
