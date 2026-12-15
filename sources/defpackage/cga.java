package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cga {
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
    public final qga L;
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
    public ab7 m;
    public TLRPC.EncryptedChat n;
    public xoc o;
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

    public cga(qga qgaVar, long j) {
        this.L = qgaVar;
        this.a = j;
    }

    public final void a(TLObject tLObject, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, cga cgaVar, boolean z) {
        ?? obj = new Object();
        obj.a = tLObject;
        obj.c = arrayList;
        obj.e = arrayList2;
        obj.g = cgaVar;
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
        int i = rv7.L;
        qga qgaVar = this.L;
        if (b == 4) {
            for (int i2 = 0; i2 < this.x.size(); i2++) {
                ab7 ab7Var = (ab7) this.x.get(i2);
                qgaVar.getMessagesStorage().Q0(ab7Var.r1 ? 1 : 0, ab7Var.k);
                TLRPC.Message message = ab7Var.k;
                message.send_state = 2;
                message.errorAllowedPriceStars = 0L;
                message.errorNewPriceStars = 0L;
                qgaVar.getNotificationCenter().k(i, Integer.valueOf(ab7Var.f1()));
                qgaVar.c0(ab7Var.f1());
                qgaVar.i0(ab7Var.f1(), this.H);
            }
            qgaVar.a.remove("group_" + this.F);
        } else {
            zl7 messagesStorage = qgaVar.getMessagesStorage();
            ab7 ab7Var2 = this.m;
            messagesStorage.Q0(ab7Var2.r1 ? 1 : 0, ab7Var2.k);
            TLRPC.Message message2 = this.m.k;
            message2.send_state = 2;
            message2.errorAllowedPriceStars = 0L;
            message2.errorNewPriceStars = 0L;
            qgaVar.getNotificationCenter().k(i, Integer.valueOf(this.m.f1()));
            qgaVar.c0(this.m.f1());
            qgaVar.i0(this.m.f1(), this.H);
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
                    dga dgaVar = (dga) this.b.get(i);
                    TLObject tLObject = dgaVar.a;
                    boolean z = tLObject instanceof TLRPC.TL_messages_sendEncryptedMultiMedia;
                    qga qgaVar = this.L;
                    if (z) {
                        qgaVar.getSecretChatHelper().k((TLRPC.TL_messages_sendEncryptedMultiMedia) dgaVar.a, this);
                    } else if (tLObject instanceof TLRPC.TL_messages_sendMultiMedia) {
                        qgaVar.O((TLRPC.TL_messages_sendMultiMedia) tLObject, dgaVar.c, dgaVar.e, dgaVar.f, dgaVar.g, dgaVar.i);
                    } else {
                        if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
                            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLObject;
                            if (tL_messages_sendMedia.media instanceof TLRPC.TL_inputMediaPaidMedia) {
                                qgaVar.O(tL_messages_sendMedia, dgaVar.c, dgaVar.e, dgaVar.f, dgaVar.g, dgaVar.i);
                            } else {
                                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLObject;
                                if (tL_messages_sendMedia2.media instanceof TLRPC.TL_inputMediaPoll) {
                                    qgaVar.O(tL_messages_sendMedia2, dgaVar.c, dgaVar.e, dgaVar.f, dgaVar.g, dgaVar.i);
                                }
                            }
                        }
                        qgaVar.M(tLObject, dgaVar.b, dgaVar.d, dgaVar.g, dgaVar.h, null, dgaVar.i);
                    }
                }
                this.b = null;
            }
        }
    }
}
