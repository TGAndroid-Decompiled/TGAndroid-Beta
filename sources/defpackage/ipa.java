package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ipa {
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
    public final wpa L;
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
    public vh7 m;
    public TLRPC.EncryptedChat n;
    public sje o;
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

    public ipa(wpa wpaVar, long j) {
        this.L = wpaVar;
        this.a = j;
    }

    public final void a(TLMethod tLMethod, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ipa ipaVar, boolean z) {
        ?? obj = new Object();
        obj.a = tLMethod;
        obj.c = arrayList;
        obj.e = arrayList2;
        obj.g = ipaVar;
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
        int i = e38.L;
        wpa wpaVar = this.L;
        if (b == 4) {
            for (int i2 = 0; i2 < this.x.size(); i2++) {
                vh7 vh7Var = (vh7) this.x.get(i2);
                wpaVar.getMessagesStorage().R0(vh7Var.r1 ? 1 : 0, vh7Var.k);
                TLRPC.Message message = vh7Var.k;
                message.send_state = 2;
                message.errorAllowedPriceStars = 0L;
                message.errorNewPriceStars = 0L;
                wpaVar.getNotificationCenter().k(i, Integer.valueOf(vh7Var.i1()));
                wpaVar.c0(vh7Var.i1());
                wpaVar.i0(vh7Var.i1(), this.H);
            }
            wpaVar.a.remove("group_" + this.F);
        } else {
            at7 messagesStorage = wpaVar.getMessagesStorage();
            vh7 vh7Var2 = this.m;
            messagesStorage.R0(vh7Var2.r1 ? 1 : 0, vh7Var2.k);
            TLRPC.Message message2 = this.m.k;
            message2.send_state = 2;
            message2.errorAllowedPriceStars = 0L;
            message2.errorNewPriceStars = 0L;
            wpaVar.getNotificationCenter().k(i, Integer.valueOf(this.m.i1()));
            wpaVar.c0(this.m.i1());
            wpaVar.i0(this.m.i1(), this.H);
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
                    jpa jpaVar = (jpa) this.b.get(i);
                    TLMethod tLMethod = jpaVar.a;
                    boolean z = tLMethod instanceof TLRPC.TL_messages_sendEncryptedMultiMedia;
                    wpa wpaVar = this.L;
                    if (z) {
                        wpaVar.getSecretChatHelper().k((TLRPC.TL_messages_sendEncryptedMultiMedia) jpaVar.a, this);
                    } else if (tLMethod instanceof abd) {
                        wpaVar.O((abd) tLMethod, jpaVar.c, jpaVar.e, jpaVar.f, jpaVar.g, jpaVar.i);
                    } else {
                        if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod;
                            if (tL_messages_sendMedia.media instanceof TLRPC.TL_inputMediaPaidMedia) {
                                wpaVar.O(tL_messages_sendMedia, jpaVar.c, jpaVar.e, jpaVar.f, jpaVar.g, jpaVar.i);
                            } else {
                                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod;
                                if (tL_messages_sendMedia2.media instanceof TLRPC.TL_inputMediaPoll) {
                                    wpaVar.O(tL_messages_sendMedia2, jpaVar.c, jpaVar.e, jpaVar.f, jpaVar.g, jpaVar.i);
                                }
                            }
                        }
                        wpaVar.M(tLMethod, jpaVar.b, jpaVar.d, jpaVar.g, jpaVar.h, null, jpaVar.i);
                    }
                }
                this.b = null;
            }
        }
    }
}
