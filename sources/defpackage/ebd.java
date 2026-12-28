package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class ebd extends TLObject {
    public int count;
    public ArrayList<yxb> dialogs = new ArrayList<>();
    public ArrayList<TLRPC.Message> messages = new ArrayList<>();
    public ArrayList<tub> chats = new ArrayList<>();
    public ArrayList<qzc> users = new ArrayList<>();
}
