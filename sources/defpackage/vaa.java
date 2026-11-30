package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class vaa {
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
    public final kba L;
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
    public a77 m;
    public TLRPC.EncryptedChat n;
    public nic o;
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

    public vaa(kba kbaVar, long j) {
        this.L = kbaVar;
        this.a = j;
    }

    public final void a(TLObject tLObject, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, vaa vaaVar, boolean z) {
        ?? obj = new Object();
        obj.a = tLObject;
        obj.c = arrayList;
        obj.e = arrayList2;
        obj.g = vaaVar;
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
        int i = lq7.L;
        kba kbaVar = this.L;
        if (b == 4) {
            for (int i2 = 0; i2 < this.x.size(); i2++) {
                a77 a77Var = (a77) this.x.get(i2);
                kbaVar.getMessagesStorage().N0(a77Var.r1 ? 1 : 0, a77Var.k);
                TLRPC.Message message = a77Var.k;
                message.send_state = 2;
                message.errorAllowedPriceStars = 0L;
                message.errorNewPriceStars = 0L;
                kbaVar.getNotificationCenter().k(i, Integer.valueOf(a77Var.e1()));
                kbaVar.c0(a77Var.e1());
                kbaVar.i0(a77Var.e1(), this.H);
            }
            kbaVar.a.remove("group_" + this.F);
        } else {
            uh7 messagesStorage = kbaVar.getMessagesStorage();
            a77 a77Var2 = this.m;
            messagesStorage.N0(a77Var2.r1 ? 1 : 0, a77Var2.k);
            TLRPC.Message message2 = this.m.k;
            message2.send_state = 2;
            message2.errorAllowedPriceStars = 0L;
            message2.errorNewPriceStars = 0L;
            kbaVar.getNotificationCenter().k(i, Integer.valueOf(this.m.e1()));
            kbaVar.c0(this.m.e1());
            kbaVar.i0(this.m.e1(), this.H);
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
                    waa waaVar = (waa) this.b.get(i);
                    TLObject tLObject = waaVar.a;
                    boolean z = tLObject instanceof TLRPC.TL_messages_sendEncryptedMultiMedia;
                    kba kbaVar = this.L;
                    if (z) {
                        kbaVar.getSecretChatHelper().k((TLRPC.TL_messages_sendEncryptedMultiMedia) waaVar.a, this);
                    } else if (tLObject instanceof TLRPC.TL_messages_sendMultiMedia) {
                        kbaVar.O((TLRPC.TL_messages_sendMultiMedia) tLObject, waaVar.c, waaVar.e, waaVar.f, waaVar.g, waaVar.i);
                    } else {
                        if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
                            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLObject;
                            if (tL_messages_sendMedia.media instanceof TLRPC.TL_inputMediaPaidMedia) {
                                kbaVar.O(tL_messages_sendMedia, waaVar.c, waaVar.e, waaVar.f, waaVar.g, waaVar.i);
                            } else {
                                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLObject;
                                if (tL_messages_sendMedia2.media instanceof TLRPC.TL_inputMediaPoll) {
                                    kbaVar.O(tL_messages_sendMedia2, waaVar.c, waaVar.e, waaVar.f, waaVar.g, waaVar.i);
                                }
                            }
                        }
                        kbaVar.M(tLObject, waaVar.b, waaVar.d, waaVar.g, waaVar.h, null, waaVar.i);
                    }
                }
                this.b = null;
            }
        }
    }
}
