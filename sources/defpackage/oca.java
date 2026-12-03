package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class oca {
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
    public final cda L;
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
    public s87 m;
    public TLRPC.EncryptedChat n;
    public okc o;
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

    public oca(cda cdaVar, long j) {
        this.L = cdaVar;
        this.a = j;
    }

    public final void a(TLObject tLObject, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, oca ocaVar, boolean z) {
        ?? obj = new Object();
        obj.a = tLObject;
        obj.c = arrayList;
        obj.e = arrayList2;
        obj.g = ocaVar;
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
        int i = ds7.L;
        cda cdaVar = this.L;
        if (b == 4) {
            for (int i2 = 0; i2 < this.x.size(); i2++) {
                s87 s87Var = (s87) this.x.get(i2);
                cdaVar.getMessagesStorage().N0(s87Var.r1 ? 1 : 0, s87Var.k);
                TLRPC.Message message = s87Var.k;
                message.send_state = 2;
                message.errorAllowedPriceStars = 0L;
                message.errorNewPriceStars = 0L;
                cdaVar.getNotificationCenter().k(i, Integer.valueOf(s87Var.e1()));
                cdaVar.c0(s87Var.e1());
                cdaVar.i0(s87Var.e1(), this.H);
            }
            cdaVar.a.remove("group_" + this.F);
        } else {
            oj7 messagesStorage = cdaVar.getMessagesStorage();
            s87 s87Var2 = this.m;
            messagesStorage.N0(s87Var2.r1 ? 1 : 0, s87Var2.k);
            TLRPC.Message message2 = this.m.k;
            message2.send_state = 2;
            message2.errorAllowedPriceStars = 0L;
            message2.errorNewPriceStars = 0L;
            cdaVar.getNotificationCenter().k(i, Integer.valueOf(this.m.e1()));
            cdaVar.c0(this.m.e1());
            cdaVar.i0(this.m.e1(), this.H);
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
                    pca pcaVar = (pca) this.b.get(i);
                    TLObject tLObject = pcaVar.a;
                    boolean z = tLObject instanceof TLRPC.TL_messages_sendEncryptedMultiMedia;
                    cda cdaVar = this.L;
                    if (z) {
                        cdaVar.getSecretChatHelper().k((TLRPC.TL_messages_sendEncryptedMultiMedia) pcaVar.a, this);
                    } else if (tLObject instanceof TLRPC.TL_messages_sendMultiMedia) {
                        cdaVar.O((TLRPC.TL_messages_sendMultiMedia) tLObject, pcaVar.c, pcaVar.e, pcaVar.f, pcaVar.g, pcaVar.i);
                    } else {
                        if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
                            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLObject;
                            if (tL_messages_sendMedia.media instanceof TLRPC.TL_inputMediaPaidMedia) {
                                cdaVar.O(tL_messages_sendMedia, pcaVar.c, pcaVar.e, pcaVar.f, pcaVar.g, pcaVar.i);
                            } else {
                                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLObject;
                                if (tL_messages_sendMedia2.media instanceof TLRPC.TL_inputMediaPoll) {
                                    cdaVar.O(tL_messages_sendMedia2, pcaVar.c, pcaVar.e, pcaVar.f, pcaVar.g, pcaVar.i);
                                }
                            }
                        }
                        cdaVar.M(tLObject, pcaVar.b, pcaVar.d, pcaVar.g, pcaVar.h, null, pcaVar.i);
                    }
                }
                this.b = null;
            }
        }
    }
}
