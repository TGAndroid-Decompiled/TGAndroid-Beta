package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public abstract class ltd extends TLObject {
    public int count;
    public int flags;
    public int forwards_count;
    public int reactions_count;
    public int views_count;
    public ArrayList<s0d> views = new ArrayList<>();
    public ArrayList<iqb> chats = new ArrayList<>();
    public ArrayList<s8d> users = new ArrayList<>();
    public String next_offset = "";
}
