package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class v9a {
    public ArrayList A;
    public ArrayList B;
    public ArrayList C;
    public ArrayList D;
    public HashMap E;
    public long F;
    public int G;
    public boolean H;
    public boolean I;
    public boolean J;
    public Object K;
    public final jaa L;
    public final long a;
    public ArrayList b;
    public TLObject c;
    public TLObject d;
    public byte e;
    public String f;
    public TLRPC.PhotoSize g;
    public TLObject h;
    public TLRPC.PhotoSize i;
    public TLRPC.InputFile j;
    public boolean k;
    public String l;
    public s67 m;
    public TLRPC.EncryptedChat n;
    public qhc o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean[] s;
    public TLRPC.InputMedia t;
    public ArrayList u;
    public ArrayList v;
    public ArrayList w;
    public ArrayList x;
    public ArrayList y;
    public ArrayList z;

    public v9a(jaa jaaVar, long j) {
        this.L = jaaVar;
        this.a = j;
    }

    public final void a(TLObject tLObject, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, v9a v9aVar, boolean z) {
        ?? obj = new Object();
        obj.a = tLObject;
        obj.c = arrayList;
        obj.e = arrayList2;
        obj.g = v9aVar;
        obj.f = arrayList3;
        obj.i = z;
        ArrayList arrayList4 = this.b;
        if (arrayList4 == null) {
            arrayList4 = new ArrayList();
            this.b = arrayList4;
        }
        arrayList4.add(obj);
    }

    public final void b(long j) {
        this.e = (byte) 4;
        this.F = j;
        this.x = new ArrayList();
        this.z = new ArrayList();
        this.A = new ArrayList();
        this.B = new ArrayList();
        this.y = new ArrayList();
        this.E = new HashMap();
        this.u = new ArrayList();
        this.v = new ArrayList();
        this.w = new ArrayList();
        this.C = new ArrayList();
        this.D = new ArrayList();
    }

    public final void c() {
        byte b = this.e;
        int i = op7.L;
        jaa jaaVar = this.L;
        if (b == 4) {
            for (int i2 = 0; i2 < this.x.size(); i2++) {
                s67 s67Var = (s67) this.x.get(i2);
                jaaVar.getMessagesStorage().N0(s67Var.r1 ? 1 : 0, s67Var.k);
                TLRPC.Message message = s67Var.k;
                message.send_state = 2;
                message.errorAllowedPriceStars = 0L;
                message.errorNewPriceStars = 0L;
                jaaVar.getNotificationCenter().k(i, Integer.valueOf(s67Var.e1()));
                jaaVar.c0(s67Var.e1());
                jaaVar.i0(s67Var.e1(), this.H);
            }
            jaaVar.a.remove("group_" + this.F);
        } else {
            nh7 messagesStorage = jaaVar.getMessagesStorage();
            s67 s67Var2 = this.m;
            messagesStorage.N0(s67Var2.r1 ? 1 : 0, s67Var2.k);
            TLRPC.Message message2 = this.m.k;
            message2.send_state = 2;
            message2.errorAllowedPriceStars = 0L;
            message2.errorNewPriceStars = 0L;
            jaaVar.getNotificationCenter().k(i, Integer.valueOf(this.m.e1()));
            jaaVar.c0(this.m.e1());
            jaaVar.i0(this.m.e1(), this.H);
        }
        d();
    }

    public final void d() {
        ArrayList arrayList = this.b;
        if (arrayList != null) {
            byte b = this.e;
            if (b == 4 || b == 0) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    w9a w9aVar = (w9a) this.b.get(i);
                    TLObject tLObject = w9aVar.a;
                    boolean z = tLObject instanceof TLRPC.TL_messages_sendEncryptedMultiMedia;
                    jaa jaaVar = this.L;
                    if (z) {
                        jaaVar.getSecretChatHelper().k((TLRPC.TL_messages_sendEncryptedMultiMedia) w9aVar.a, this);
                    } else if (tLObject instanceof TLRPC.TL_messages_sendMultiMedia) {
                        jaaVar.O((TLRPC.TL_messages_sendMultiMedia) tLObject, w9aVar.c, w9aVar.e, w9aVar.f, w9aVar.g, w9aVar.i);
                    } else {
                        if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
                            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLObject;
                            if (tL_messages_sendMedia.media instanceof TLRPC.TL_inputMediaPaidMedia) {
                                jaaVar.O(tL_messages_sendMedia, w9aVar.c, w9aVar.e, w9aVar.f, w9aVar.g, w9aVar.i);
                            } else {
                                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLObject;
                                if (tL_messages_sendMedia2.media instanceof TLRPC.TL_inputMediaPoll) {
                                    jaaVar.O(tL_messages_sendMedia2, w9aVar.c, w9aVar.e, w9aVar.f, w9aVar.g, w9aVar.i);
                                }
                            }
                        }
                        jaaVar.M(tLObject, w9aVar.b, w9aVar.d, w9aVar.g, w9aVar.h, null, w9aVar.i);
                    }
                }
                this.b = null;
            }
        }
    }
}
