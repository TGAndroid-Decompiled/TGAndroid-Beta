package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class p9a {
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
    public final eaa L;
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
    public y57 m;
    public TLRPC.EncryptedChat n;
    public fhc o;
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

    public p9a(eaa eaaVar, long j) {
        this.L = eaaVar;
        this.a = j;
    }

    public final void a(TLObject tLObject, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, p9a p9aVar, boolean z) {
        ?? obj = new Object();
        obj.a = tLObject;
        obj.c = arrayList;
        obj.e = arrayList2;
        obj.g = p9aVar;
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
        int i = ep7.L;
        eaa eaaVar = this.L;
        if (b == 4) {
            for (int i2 = 0; i2 < this.x.size(); i2++) {
                y57 y57Var = (y57) this.x.get(i2);
                eaaVar.getMessagesStorage().N0(y57Var.r1 ? 1 : 0, y57Var.k);
                TLRPC.Message message = y57Var.k;
                message.send_state = 2;
                message.errorAllowedPriceStars = 0L;
                message.errorNewPriceStars = 0L;
                eaaVar.getNotificationCenter().k(i, Integer.valueOf(y57Var.e1()));
                eaaVar.c0(y57Var.e1());
                eaaVar.i0(y57Var.e1(), this.H);
            }
            eaaVar.a.remove("group_" + this.F);
        } else {
            rg7 messagesStorage = eaaVar.getMessagesStorage();
            y57 y57Var2 = this.m;
            messagesStorage.N0(y57Var2.r1 ? 1 : 0, y57Var2.k);
            TLRPC.Message message2 = this.m.k;
            message2.send_state = 2;
            message2.errorAllowedPriceStars = 0L;
            message2.errorNewPriceStars = 0L;
            eaaVar.getNotificationCenter().k(i, Integer.valueOf(this.m.e1()));
            eaaVar.c0(this.m.e1());
            eaaVar.i0(this.m.e1(), this.H);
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
                    q9a q9aVar = (q9a) this.b.get(i);
                    TLObject tLObject = q9aVar.a;
                    boolean z = tLObject instanceof TLRPC.TL_messages_sendEncryptedMultiMedia;
                    eaa eaaVar = this.L;
                    if (z) {
                        eaaVar.getSecretChatHelper().k((TLRPC.TL_messages_sendEncryptedMultiMedia) q9aVar.a, this);
                    } else if (tLObject instanceof TLRPC.TL_messages_sendMultiMedia) {
                        eaaVar.O((TLRPC.TL_messages_sendMultiMedia) tLObject, q9aVar.c, q9aVar.e, q9aVar.f, q9aVar.g, q9aVar.i);
                    } else {
                        if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
                            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLObject;
                            if (tL_messages_sendMedia.media instanceof TLRPC.TL_inputMediaPaidMedia) {
                                eaaVar.O(tL_messages_sendMedia, q9aVar.c, q9aVar.e, q9aVar.f, q9aVar.g, q9aVar.i);
                            } else {
                                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLObject;
                                if (tL_messages_sendMedia2.media instanceof TLRPC.TL_inputMediaPoll) {
                                    eaaVar.O(tL_messages_sendMedia2, q9aVar.c, q9aVar.e, q9aVar.f, q9aVar.g, q9aVar.i);
                                }
                            }
                        }
                        eaaVar.M(tLObject, q9aVar.b, q9aVar.d, q9aVar.g, q9aVar.h, null, q9aVar.i);
                    }
                }
                this.b = null;
            }
        }
    }
}
