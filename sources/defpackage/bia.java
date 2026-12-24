package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_sendMultiMedia;
public final class bia {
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
    public final pia L;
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
    public fc7 m;
    public TLRPC.EncryptedChat n;
    public fsc o;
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

    public bia(pia piaVar, long j) {
        this.L = piaVar;
        this.a = j;
    }

    public final void a(TLMethod tLMethod, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, bia biaVar, boolean z) {
        ?? obj = new Object();
        obj.a = tLMethod;
        obj.c = arrayList;
        obj.e = arrayList2;
        obj.g = biaVar;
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
        int i = xw7.L;
        pia piaVar = this.L;
        if (b == 4) {
            for (int i2 = 0; i2 < this.x.size(); i2++) {
                fc7 fc7Var = (fc7) this.x.get(i2);
                piaVar.getMessagesStorage().Q0(fc7Var.r1 ? 1 : 0, fc7Var.k);
                TLRPC.Message message = fc7Var.k;
                message.send_state = 2;
                message.errorAllowedPriceStars = 0L;
                message.errorNewPriceStars = 0L;
                piaVar.getNotificationCenter().k(i, Integer.valueOf(fc7Var.i1()));
                piaVar.c0(fc7Var.i1());
                piaVar.i0(fc7Var.i1(), this.H);
            }
            piaVar.a.remove("group_" + this.F);
        } else {
            en7 messagesStorage = piaVar.getMessagesStorage();
            fc7 fc7Var2 = this.m;
            messagesStorage.Q0(fc7Var2.r1 ? 1 : 0, fc7Var2.k);
            TLRPC.Message message2 = this.m.k;
            message2.send_state = 2;
            message2.errorAllowedPriceStars = 0L;
            message2.errorNewPriceStars = 0L;
            piaVar.getNotificationCenter().k(i, Integer.valueOf(this.m.i1()));
            piaVar.c0(this.m.i1());
            piaVar.i0(this.m.i1(), this.H);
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
                    cia ciaVar = (cia) this.b.get(i);
                    TLMethod tLMethod = ciaVar.a;
                    boolean z = tLMethod instanceof TLRPC.TL_messages_sendEncryptedMultiMedia;
                    pia piaVar = this.L;
                    if (z) {
                        piaVar.getSecretChatHelper().k((TLRPC.TL_messages_sendEncryptedMultiMedia) ciaVar.a, this);
                    } else if (tLMethod instanceof TLMethod_messages_sendMultiMedia) {
                        piaVar.O((TLMethod_messages_sendMultiMedia) tLMethod, ciaVar.c, ciaVar.e, ciaVar.f, ciaVar.g, ciaVar.i);
                    } else {
                        if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod;
                            if (tL_messages_sendMedia.media instanceof TLRPC.TL_inputMediaPaidMedia) {
                                piaVar.O(tL_messages_sendMedia, ciaVar.c, ciaVar.e, ciaVar.f, ciaVar.g, ciaVar.i);
                            } else {
                                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod;
                                if (tL_messages_sendMedia2.media instanceof TLRPC.TL_inputMediaPoll) {
                                    piaVar.O(tL_messages_sendMedia2, ciaVar.c, ciaVar.e, ciaVar.f, ciaVar.g, ciaVar.i);
                                }
                            }
                        }
                        piaVar.M(tLMethod, ciaVar.b, ciaVar.d, ciaVar.g, ciaVar.h, null, ciaVar.i);
                    }
                }
                this.b = null;
            }
        }
    }
}
