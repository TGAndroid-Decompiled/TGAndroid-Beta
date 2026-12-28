package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hfa {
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
    public final vfa L;
    public final long a;
    public ArrayList b;
    public TLMethod c;
    public TLObject d;
    public byte e;
    public String f;
    public TLRPC.PhotoSize g;
    public TLObject h;
    public TLRPC.PhotoSize i;
    public p3c j;
    public boolean k;
    public String l;
    public xa7 m;
    public TLRPC.EncryptedChat n;
    public daf o;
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

    public hfa(vfa vfaVar, long j) {
        this.L = vfaVar;
        this.a = j;
    }

    public final void a(TLMethod tLMethod, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, hfa hfaVar, boolean z) {
        ?? obj = new Object();
        obj.a = tLMethod;
        obj.c = arrayList;
        obj.e = arrayList2;
        obj.g = hfaVar;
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
        int i = yv7.L;
        vfa vfaVar = this.L;
        if (b == 4) {
            for (int i2 = 0; i2 < this.x.size(); i2++) {
                xa7 xa7Var = (xa7) this.x.get(i2);
                vfaVar.getMessagesStorage().R0(xa7Var.r1 ? 1 : 0, xa7Var.k);
                TLRPC.Message message = xa7Var.k;
                message.send_state = 2;
                message.errorAllowedPriceStars = 0L;
                message.errorNewPriceStars = 0L;
                vfaVar.getNotificationCenter().k(i, Integer.valueOf(xa7Var.j1()));
                vfaVar.c0(xa7Var.j1());
                vfaVar.i0(xa7Var.j1(), this.H);
            }
            vfaVar.a.remove("group_" + this.F);
        } else {
            xl7 messagesStorage = vfaVar.getMessagesStorage();
            xa7 xa7Var2 = this.m;
            messagesStorage.R0(xa7Var2.r1 ? 1 : 0, xa7Var2.k);
            TLRPC.Message message2 = this.m.k;
            message2.send_state = 2;
            message2.errorAllowedPriceStars = 0L;
            message2.errorNewPriceStars = 0L;
            vfaVar.getNotificationCenter().k(i, Integer.valueOf(this.m.j1()));
            vfaVar.c0(this.m.j1());
            vfaVar.i0(this.m.j1(), this.H);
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
                    ifa ifaVar = (ifa) this.b.get(i);
                    TLMethod tLMethod = ifaVar.a;
                    boolean z = tLMethod instanceof TLRPC.TL_messages_sendEncryptedMultiMedia;
                    vfa vfaVar = this.L;
                    if (z) {
                        vfaVar.getSecretChatHelper().k((TLRPC.TL_messages_sendEncryptedMultiMedia) ifaVar.a, this);
                    } else if (tLMethod instanceof y2e) {
                        vfaVar.O((y2e) tLMethod, ifaVar.c, ifaVar.e, ifaVar.f, ifaVar.g, ifaVar.i);
                    } else {
                        if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod;
                            if (tL_messages_sendMedia.media instanceof TLRPC.TL_inputMediaPaidMedia) {
                                vfaVar.O(tL_messages_sendMedia, ifaVar.c, ifaVar.e, ifaVar.f, ifaVar.g, ifaVar.i);
                            } else {
                                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod;
                                if (tL_messages_sendMedia2.media instanceof TLRPC.TL_inputMediaPoll) {
                                    vfaVar.O(tL_messages_sendMedia2, ifaVar.c, ifaVar.e, ifaVar.f, ifaVar.g, ifaVar.i);
                                }
                            }
                        }
                        vfaVar.M(tLMethod, ifaVar.b, ifaVar.d, ifaVar.g, ifaVar.h, null, ifaVar.i);
                    }
                }
                this.b = null;
            }
        }
    }
}
