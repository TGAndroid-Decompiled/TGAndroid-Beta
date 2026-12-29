package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class aha {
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
    public final oha L;
    public final long a;
    public ArrayList b;
    public TLMethod c;
    public TLObject d;
    public byte e;
    public String f;
    public TLRPC.PhotoSize g;
    public TLObject h;
    public TLRPC.PhotoSize i;
    public g6c j;
    public boolean k;
    public String l;
    public dc7 m;
    public TLRPC.EncryptedChat n;
    public ydf o;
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

    public aha(oha ohaVar, long j) {
        this.L = ohaVar;
        this.a = j;
    }

    public final void a(TLMethod tLMethod, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, aha ahaVar, boolean z) {
        ?? obj = new Object();
        obj.a = tLMethod;
        obj.c = arrayList;
        obj.e = arrayList2;
        obj.g = ahaVar;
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
        int i = ex7.L;
        oha ohaVar = this.L;
        if (b == 4) {
            for (int i2 = 0; i2 < this.x.size(); i2++) {
                dc7 dc7Var = (dc7) this.x.get(i2);
                ohaVar.getMessagesStorage().S0(dc7Var.r1 ? 1 : 0, dc7Var.k);
                TLRPC.Message message = dc7Var.k;
                message.send_state = 2;
                message.errorAllowedPriceStars = 0L;
                message.errorNewPriceStars = 0L;
                ohaVar.getNotificationCenter().k(i, Integer.valueOf(dc7Var.j1()));
                ohaVar.c0(dc7Var.j1());
                ohaVar.i0(dc7Var.j1(), this.H);
            }
            ohaVar.a.remove("group_" + this.F);
        } else {
            cn7 messagesStorage = ohaVar.getMessagesStorage();
            dc7 dc7Var2 = this.m;
            messagesStorage.S0(dc7Var2.r1 ? 1 : 0, dc7Var2.k);
            TLRPC.Message message2 = this.m.k;
            message2.send_state = 2;
            message2.errorAllowedPriceStars = 0L;
            message2.errorNewPriceStars = 0L;
            ohaVar.getNotificationCenter().k(i, Integer.valueOf(this.m.j1()));
            ohaVar.c0(this.m.j1());
            ohaVar.i0(this.m.j1(), this.H);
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
                    bha bhaVar = (bha) this.b.get(i);
                    TLMethod tLMethod = bhaVar.a;
                    boolean z = tLMethod instanceof TLRPC.TL_messages_sendEncryptedMultiMedia;
                    oha ohaVar = this.L;
                    if (z) {
                        ohaVar.getSecretChatHelper().k((TLRPC.TL_messages_sendEncryptedMultiMedia) bhaVar.a, this);
                    } else if (tLMethod instanceof v5e) {
                        ohaVar.O((v5e) tLMethod, bhaVar.c, bhaVar.e, bhaVar.f, bhaVar.g, bhaVar.i);
                    } else {
                        if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod;
                            if (tL_messages_sendMedia.media instanceof TLRPC.TL_inputMediaPaidMedia) {
                                ohaVar.O(tL_messages_sendMedia, bhaVar.c, bhaVar.e, bhaVar.f, bhaVar.g, bhaVar.i);
                            } else {
                                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod;
                                if (tL_messages_sendMedia2.media instanceof TLRPC.TL_inputMediaPoll) {
                                    ohaVar.O(tL_messages_sendMedia2, bhaVar.c, bhaVar.e, bhaVar.f, bhaVar.g, bhaVar.i);
                                }
                            }
                        }
                        ohaVar.M(tLMethod, bhaVar.b, bhaVar.d, bhaVar.g, bhaVar.h, null, bhaVar.i);
                    }
                }
                this.b = null;
            }
        }
    }
}
