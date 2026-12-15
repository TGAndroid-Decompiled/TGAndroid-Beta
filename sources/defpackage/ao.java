package defpackage;

import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PasskeysActivity;
public final class ao implements go, lj0, vd, rl7, ew2, iu5, m79, uf9 {
    public final byte a;
    public final Object b;
    public final int c;
    public final Object d;
    public final Object e;

    public ao(int i, iu1 iu1Var, gr5 gr5Var, ju5 ju5Var) {
        this.a = (byte) 7;
        this.c = i;
        this.d = iu1Var;
        this.b = gr5Var;
        this.e = ju5Var;
    }

    @Override
    public final void V(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final TLRPC.VideoSize videoSize) {
        final iu1 iu1Var = (iu1) this.d;
        final gr5 gr5Var = (gr5) this.b;
        final ju5 ju5Var = (ju5) this.e;
        final int i = this.c;
        bm.f3(new Runnable() {
            @Override
            public final void run() {
                TLRPC.TL_photos_uploadProfilePhoto tL_photos_uploadProfilePhoto = new TLRPC.TL_photos_uploadProfilePhoto();
                TLRPC.InputFile inputFile3 = TLRPC.InputFile.this;
                if (inputFile3 != null) {
                    tL_photos_uploadProfilePhoto.file = inputFile3;
                    tL_photos_uploadProfilePhoto.flags |= 1;
                }
                TLRPC.InputFile inputFile4 = inputFile2;
                if (inputFile4 != null) {
                    tL_photos_uploadProfilePhoto.video = inputFile4;
                    int i2 = tL_photos_uploadProfilePhoto.flags;
                    tL_photos_uploadProfilePhoto.video_start_ts = d;
                    tL_photos_uploadProfilePhoto.flags = i2 | 6;
                }
                TLRPC.VideoSize videoSize2 = videoSize;
                if (videoSize2 != null) {
                    tL_photos_uploadProfilePhoto.video_emoji_markup = videoSize2;
                    tL_photos_uploadProfilePhoto.flags |= 16;
                }
                int i3 = i;
                ConnectionsManager.getInstance(i3).sendRequest(tL_photos_uploadProfilePhoto, new nv0(i3, photoSize2, photoSize, iu1Var, gr5Var, (byte) 9));
                ju5Var.i();
            }
        });
    }

    @Override
    public final void a(qj0 qj0Var, List list) {
        bm.f3(new of(qj0Var, (e) this.d, list, this.c, (oj0) this.b, (pu8) this.e, (byte) 10));
    }

    @Override
    public final void accept(Object obj) {
        kq kqVar = (kq) this.d;
        ((e67) obj).O(kqVar.b, (a67) kqVar.c, (ch6) this.b, (pz6) this.e, this.c);
    }

    @Override
    public final void b(qj0 qj0Var, List list) {
        ArrayList arrayList = (ArrayList) this.b;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        zmc zmcVar = (zmc) this.e;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sx8 sx8Var = (sx8) it.next();
            px8 a = sx8Var.a();
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) obj;
                    String str = tL_premiumGiftCodeOption.store_product;
                    if (str != null && str.equals(sx8Var.c)) {
                        tL_premiumGiftCodeOption.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_premiumGiftCodeOption.currency)) * (a.b / 1000000.0d));
                        tL_premiumGiftCodeOption.currency = a.c;
                        break;
                    }
                }
            }
        }
        bm.f3(new po0(chat, this.c, arrayList, zmcVar, (byte) 0));
    }

    @Override
    public final boolean c(int i, View view) {
        int i2;
        m5a m5aVar = (m5a) this.d;
        e eVar = (e) this.b;
        ayb aybVar = (ayb) this.e;
        ArrayList arrayList = m5aVar.r;
        if (i >= 0 && i < arrayList.size()) {
            int i3 = this.c;
            if (glc.h(i3).p()) {
                if (!glc.h(i3).p()) {
                    new st8(eVar, 24, true).show();
                    return true;
                }
                k5a k5aVar = ((l5a) view).a;
                if (k5aVar != null) {
                    k5aVar.q();
                }
                j5a j5aVar = (j5a) arrayList.get(i);
                t06 K = t06.K(eVar, view);
                K.i = (byte) 3;
                if (TextUtils.isEmpty(j5aVar.c)) {
                    i2 = 2131745521;
                } else {
                    i2 = 2131745509;
                }
                K.b(2131231909, ii6.M0(i2, null), new oa6(m5aVar, i3, j5aVar, aybVar, (byte) 28), false);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override
    public final void d(CharSequence charSequence) {
        io ioVar = (io) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        ArrayList arrayList2 = (ArrayList) this.e;
        StaticLayout j = ioVar.j(this.c - ((int) Math.ceil(Math.min(ioVar.d, ioVar.j))), charSequence);
        fo foVar = new fo(ioVar, j, ioVar.d, arrayList.size());
        fo foVar2 = new fo(ioVar, j, ioVar.j, arrayList2.size());
        arrayList2.add(foVar);
        arrayList.add(foVar2);
        float f = ioVar.d;
        float f2 = foVar.f;
        ioVar.d = f + f2;
        ioVar.j += f2;
        ioVar.f(foVar);
        ioVar.g(foVar2);
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public final zl8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final void n(boolean z) {
        boolean z2;
        int i;
        om3 om3Var = (om3) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        HashSet hashSet = (HashSet) this.e;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        UndoView w3 = om3Var.w3();
        int i2 = this.c;
        if (w3 != null) {
            if (i2 == 102) {
                i = 27;
            } else {
                i = 26;
            }
            w3.n(arrayList2, i, null, null, new wj3(om3Var, i2, arrayList2, z, hashSet), null);
        }
        if (i2 == 103) {
            z2 = true;
        } else {
            z2 = false;
        }
        om3Var.A3(z2);
    }

    @Override
    public final void o(de deVar, int i) {
        TL_bots.toggleUsername toggleusername;
        byte b = this.a;
        int i2 = this.c;
        Object obj = this.e;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 2:
                final zf1 zf1Var = (zf1) obj3;
                final TLRPC.TL_username tL_username = (TLRPC.TL_username) obj2;
                View view = (View) obj;
                final boolean z = tL_username.active;
                final String str = tL_username.username;
                final boolean z2 = !z;
                ig1 ig1Var = zf1Var.a;
                long j = ig1Var.y;
                if (j == 0) {
                    TL_account.toggleUsername toggleusername2 = new TL_account.toggleUsername();
                    toggleusername2.username = str;
                    toggleusername2.active = z2;
                    toggleusername = toggleusername2;
                } else {
                    TL_bots.toggleUsername toggleusername3 = new TL_bots.toggleUsername();
                    toggleusername3.bot = mj7.s1(ig1.a0(ig1Var)).o1(j);
                    toggleusername3.username = str;
                    toggleusername3.active = z2;
                    toggleusername = toggleusername3;
                }
                ConnectionsManager connectionsManager = ig1Var.getConnectionsManager();
                final int i3 = this.c;
                connectionsManager.sendRequest(toggleusername, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        bm.f3(new yf1(zf1.this, str, tLObject, i3, z2, tL_error, tL_username, z));
                    }
                });
                ig1Var.x.add(tL_username.username);
                ((eg1) view).setLoading(true);
                return;
            case 3:
                r43 r43Var = (r43) obj3;
                o61 o61Var = (o61) obj2;
                TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = (TL_phone.getGroupCallStreamRtmpUrl) obj;
                if (!o61Var.R) {
                    o61Var.setLoading(true);
                    getgroupcallstreamrtmpurl.revoke = true;
                    ConnectionsManager.getInstance(i2).sendRequest(getgroupcallstreamrtmpurl, new p43(r43Var, o61Var, (byte) 1));
                    return;
                }
                return;
            case 4:
            case 5:
            default:
                rsa rsaVar = (rsa) obj3;
                bb7 bb7Var = (bb7) obj;
                de[] deVarArr = {new de(3, (ayb) obj2, rsaVar.getContext())};
                TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
                TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
                tL_inputMediaPoll.poll = tL_poll;
                TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) bb7Var.k.media).poll;
                tL_poll.id = poll.id;
                tL_poll.question = poll.question;
                tL_poll.answers = poll.answers;
                tL_poll.closed = true;
                tL_messages_editMessage.media = tL_inputMediaPoll;
                int i4 = this.c;
                tL_messages_editMessage.peer = mj7.s1(i4).j1(rsaVar.m1);
                tL_messages_editMessage.id = bb7Var.f1();
                tL_messages_editMessage.flags |= 16384;
                bm.g3(new jpa(deVarArr, i4, ConnectionsManager.getInstance(i4).sendRequest(tL_messages_editMessage, new fi(rsaVar, deVarArr, i4, tL_messages_editMessage, (byte) 9)), (byte) 1), 500L);
                return;
            case 6:
                ((PasskeysActivity) obj3).d0((TL_account.Passkey) obj2, (String) obj, i2);
                return;
        }
    }

    @Override
    public final boolean y() {
        return false;
    }

    public ao(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = obj2;
        this.e = obj3;
    }

    public ao(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = i;
        this.e = obj3;
    }

    public ao(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = i;
    }

    public ao(ArrayList arrayList, TLRPC.Chat chat, int i, zmc zmcVar) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = chat;
        this.c = i;
        this.e = zmcVar;
    }

    @Override
    public final void J(float f) {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void P(boolean z, boolean z2) {
    }
}
