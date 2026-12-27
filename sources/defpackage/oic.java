package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class oic extends TLObject {
    public int count;
    public ArrayList<TLRPC.ChannelParticipant> participants = new ArrayList<>();
    public ArrayList<TLRPC.User> users = new ArrayList<>();
    public ArrayList<TLRPC.Chat> chats = new ArrayList<>();
}
