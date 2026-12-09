package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cfa {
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
    public final qfa L;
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
    public pa7 m;
    public TLRPC.EncryptedChat n;
    public gnc o;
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

    public cfa(qfa qfaVar, long j) {
        this.L = qfaVar;
        this.a = j;
    }

    public final void a(TLObject tLObject, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, cfa cfaVar, boolean z) {
        ?? obj = new Object();
        obj.a = tLObject;
        obj.c = arrayList;
        obj.e = arrayList2;
        obj.g = cfaVar;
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
        int i = dv7.L;
        qfa qfaVar = this.L;
        if (b == 4) {
            for (int i2 = 0; i2 < this.x.size(); i2++) {
                pa7 pa7Var = (pa7) this.x.get(i2);
                qfaVar.getMessagesStorage().O0(pa7Var.r1 ? 1 : 0, pa7Var.k);
                TLRPC.Message message = pa7Var.k;
                message.send_state = 2;
                message.errorAllowedPriceStars = 0L;
                message.errorNewPriceStars = 0L;
                qfaVar.getNotificationCenter().k(i, Integer.valueOf(pa7Var.f1()));
                qfaVar.c0(pa7Var.f1());
                qfaVar.i0(pa7Var.f1(), this.H);
            }
            qfaVar.a.remove("group_" + this.F);
        } else {
            ml7 messagesStorage = qfaVar.getMessagesStorage();
            pa7 pa7Var2 = this.m;
            messagesStorage.O0(pa7Var2.r1 ? 1 : 0, pa7Var2.k);
            TLRPC.Message message2 = this.m.k;
            message2.send_state = 2;
            message2.errorAllowedPriceStars = 0L;
            message2.errorNewPriceStars = 0L;
            qfaVar.getNotificationCenter().k(i, Integer.valueOf(this.m.f1()));
            qfaVar.c0(this.m.f1());
            qfaVar.i0(this.m.f1(), this.H);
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
                    dfa dfaVar = (dfa) this.b.get(i);
                    TLObject tLObject = dfaVar.a;
                    boolean z = tLObject instanceof TLRPC.TL_messages_sendEncryptedMultiMedia;
                    qfa qfaVar = this.L;
                    if (z) {
                        qfaVar.getSecretChatHelper().k((TLRPC.TL_messages_sendEncryptedMultiMedia) dfaVar.a, this);
                    } else if (tLObject instanceof TLRPC.TL_messages_sendMultiMedia) {
                        qfaVar.O((TLRPC.TL_messages_sendMultiMedia) tLObject, dfaVar.c, dfaVar.e, dfaVar.f, dfaVar.g, dfaVar.i);
                    } else {
                        if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
                            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLObject;
                            if (tL_messages_sendMedia.media instanceof TLRPC.TL_inputMediaPaidMedia) {
                                qfaVar.O(tL_messages_sendMedia, dfaVar.c, dfaVar.e, dfaVar.f, dfaVar.g, dfaVar.i);
                            } else {
                                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLObject;
                                if (tL_messages_sendMedia2.media instanceof TLRPC.TL_inputMediaPoll) {
                                    qfaVar.O(tL_messages_sendMedia2, dfaVar.c, dfaVar.e, dfaVar.f, dfaVar.g, dfaVar.i);
                                }
                            }
                        }
                        qfaVar.M(tLObject, dfaVar.b, dfaVar.d, dfaVar.g, dfaVar.h, null, dfaVar.i);
                    }
                }
                this.b = null;
            }
        }
    }
}
