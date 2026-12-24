package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_sendMultiMedia;
public final class qpa {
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
    public final eqa L;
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
    public fi7 m;
    public TLRPC.EncryptedChat n;
    public n0d o;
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

    public qpa(eqa eqaVar, long j) {
        this.L = eqaVar;
        this.a = j;
    }

    public final void a(TLMethod tLMethod, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, qpa qpaVar, boolean z) {
        ?? obj = new Object();
        obj.a = tLMethod;
        obj.c = arrayList;
        obj.e = arrayList2;
        obj.g = qpaVar;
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
        int i = j38.L;
        eqa eqaVar = this.L;
        if (b == 4) {
            for (int i2 = 0; i2 < this.x.size(); i2++) {
                fi7 fi7Var = (fi7) this.x.get(i2);
                eqaVar.getMessagesStorage().Q0(fi7Var.r1 ? 1 : 0, fi7Var.k);
                TLRPC.Message message = fi7Var.k;
                message.send_state = 2;
                message.errorAllowedPriceStars = 0L;
                message.errorNewPriceStars = 0L;
                eqaVar.getNotificationCenter().k(i, Integer.valueOf(fi7Var.i1()));
                eqaVar.c0(fi7Var.i1());
                eqaVar.i0(fi7Var.i1(), this.H);
            }
            eqaVar.a.remove("group_" + this.F);
        } else {
            et7 messagesStorage = eqaVar.getMessagesStorage();
            fi7 fi7Var2 = this.m;
            messagesStorage.Q0(fi7Var2.r1 ? 1 : 0, fi7Var2.k);
            TLRPC.Message message2 = this.m.k;
            message2.send_state = 2;
            message2.errorAllowedPriceStars = 0L;
            message2.errorNewPriceStars = 0L;
            eqaVar.getNotificationCenter().k(i, Integer.valueOf(this.m.i1()));
            eqaVar.c0(this.m.i1());
            eqaVar.i0(this.m.i1(), this.H);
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
                    rpa rpaVar = (rpa) this.b.get(i);
                    TLMethod tLMethod = rpaVar.a;
                    boolean z = tLMethod instanceof TLRPC.TL_messages_sendEncryptedMultiMedia;
                    eqa eqaVar = this.L;
                    if (z) {
                        eqaVar.getSecretChatHelper().k((TLRPC.TL_messages_sendEncryptedMultiMedia) rpaVar.a, this);
                    } else if (tLMethod instanceof TLMethod_messages_sendMultiMedia) {
                        eqaVar.O((TLMethod_messages_sendMultiMedia) tLMethod, rpaVar.c, rpaVar.e, rpaVar.f, rpaVar.g, rpaVar.i);
                    } else {
                        if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod;
                            if (tL_messages_sendMedia.media instanceof TLRPC.TL_inputMediaPaidMedia) {
                                eqaVar.O(tL_messages_sendMedia, rpaVar.c, rpaVar.e, rpaVar.f, rpaVar.g, rpaVar.i);
                            } else {
                                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod;
                                if (tL_messages_sendMedia2.media instanceof TLRPC.TL_inputMediaPoll) {
                                    eqaVar.O(tL_messages_sendMedia2, rpaVar.c, rpaVar.e, rpaVar.f, rpaVar.g, rpaVar.i);
                                }
                            }
                        }
                        eqaVar.M(tLMethod, rpaVar.b, rpaVar.d, rpaVar.g, rpaVar.h, null, rpaVar.i);
                    }
                }
                this.b = null;
            }
        }
    }
}
