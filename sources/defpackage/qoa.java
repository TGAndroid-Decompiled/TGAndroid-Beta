package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_sendMultiMedia;
public final class qoa {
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
    public final epa L;
    public final long a;
    public ArrayList b;
    public TLMethod c;
    public TLObject d;
    public byte e;
    public String f;
    public TLRPC.PhotoSize g;
    public TLObject h;
    public TLRPC.PhotoSize i;
    public TLRPC.InputFile j;
    public boolean k;
    public String l;
    public qh7 m;
    public TLRPC.EncryptedChat n;
    public bzc o;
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

    public qoa(epa epaVar, long j) {
        this.L = epaVar;
        this.a = j;
    }

    public final void a(TLMethod tLMethod, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, qoa qoaVar, boolean z) {
        ?? obj = new Object();
        obj.a = tLMethod;
        obj.c = arrayList;
        obj.e = arrayList2;
        obj.g = qoaVar;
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
        int i = v28.L;
        epa epaVar = this.L;
        if (b == 4) {
            for (int i2 = 0; i2 < this.x.size(); i2++) {
                qh7 qh7Var = (qh7) this.x.get(i2);
                epaVar.getMessagesStorage().Q0(qh7Var.r1 ? 1 : 0, qh7Var.k);
                TLRPC.Message message = qh7Var.k;
                message.send_state = 2;
                message.errorAllowedPriceStars = 0L;
                message.errorNewPriceStars = 0L;
                epaVar.getNotificationCenter().k(i, Integer.valueOf(qh7Var.i1()));
                epaVar.c0(qh7Var.i1());
                epaVar.i0(qh7Var.i1(), this.H);
            }
            epaVar.a.remove("group_" + this.F);
        } else {
            qs7 messagesStorage = epaVar.getMessagesStorage();
            qh7 qh7Var2 = this.m;
            messagesStorage.Q0(qh7Var2.r1 ? 1 : 0, qh7Var2.k);
            TLRPC.Message message2 = this.m.k;
            message2.send_state = 2;
            message2.errorAllowedPriceStars = 0L;
            message2.errorNewPriceStars = 0L;
            epaVar.getNotificationCenter().k(i, Integer.valueOf(this.m.i1()));
            epaVar.c0(this.m.i1());
            epaVar.i0(this.m.i1(), this.H);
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
                    roa roaVar = (roa) this.b.get(i);
                    TLMethod tLMethod = roaVar.a;
                    boolean z = tLMethod instanceof TLRPC.TL_messages_sendEncryptedMultiMedia;
                    epa epaVar = this.L;
                    if (z) {
                        epaVar.getSecretChatHelper().k((TLRPC.TL_messages_sendEncryptedMultiMedia) roaVar.a, this);
                    } else if (tLMethod instanceof TLMethod_messages_sendMultiMedia) {
                        epaVar.O((TLMethod_messages_sendMultiMedia) tLMethod, roaVar.c, roaVar.e, roaVar.f, roaVar.g, roaVar.i);
                    } else {
                        if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod;
                            if (tL_messages_sendMedia.media instanceof TLRPC.TL_inputMediaPaidMedia) {
                                epaVar.O(tL_messages_sendMedia, roaVar.c, roaVar.e, roaVar.f, roaVar.g, roaVar.i);
                            } else {
                                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod;
                                if (tL_messages_sendMedia2.media instanceof TLRPC.TL_inputMediaPoll) {
                                    epaVar.O(tL_messages_sendMedia2, roaVar.c, roaVar.e, roaVar.f, roaVar.g, roaVar.i);
                                }
                            }
                        }
                        epaVar.M(tLMethod, roaVar.b, roaVar.d, roaVar.g, roaVar.h, null, roaVar.i);
                    }
                }
                this.b = null;
            }
        }
    }
}
