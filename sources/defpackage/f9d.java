package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class f9d extends TLObject {
    public int count;
    public ArrayList<TLRPC.ChannelParticipant> participants = new ArrayList<>();
    public ArrayList<k2d> users = new ArrayList<>();
    public ArrayList<bxb> chats = new ArrayList<>();
}
