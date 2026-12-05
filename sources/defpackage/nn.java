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
public final class nn implements sn, aj0, nd, rj7, kv2, as5, a59, jd9 {
    public final byte a;
    public final Object b;
    public final int c;
    public final Object d;
    public final Object e;

    public nn(int i, du1 du1Var, zo5 zo5Var, bs5 bs5Var) {
        this.a = (byte) 7;
        this.c = i;
        this.d = du1Var;
        this.b = zo5Var;
        this.e = bs5Var;
    }

    @Override
    public final void V(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final TLRPC.VideoSize videoSize) {
        final du1 du1Var = (du1) this.d;
        final zo5 zo5Var = (zo5) this.b;
        final bs5 bs5Var = (bs5) this.e;
        final int i = this.c;
        pl.e3(new Runnable() {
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
                ConnectionsManager.getInstance(i3).sendRequest(tL_photos_uploadProfilePhoto, new dv0(i3, photoSize2, photoSize, du1Var, zo5Var, (byte) 9));
                bs5Var.i();
            }
        });
    }

    @Override
    public final void a(fj0 fj0Var, List list) {
        pl.e3(new bf(fj0Var, (e) this.d, list, this.c, (dj0) this.b, (js8) this.e, (byte) 10));
    }

    @Override
    public final void accept(Object obj) {
        xp xpVar = (xp) this.d;
        ((h47) obj).O(xpVar.b, (d47) xpVar.c, (ue6) this.b, (rx6) this.e, this.c);
    }

    @Override
    public final void b(fj0 fj0Var, List list) {
        ArrayList arrayList = (ArrayList) this.b;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        fkc fkcVar = (fkc) this.e;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            nv8 nv8Var = (nv8) it.next();
            kv8 a = nv8Var.a();
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) obj;
                    String str = tL_premiumGiftCodeOption.store_product;
                    if (str != null && str.equals(nv8Var.c)) {
                        tL_premiumGiftCodeOption.amount = (long) (Math.pow(10.0d, bj0.h().g(tL_premiumGiftCodeOption.currency)) * (a.b / 1000000.0d));
                        tL_premiumGiftCodeOption.currency = a.c;
                        break;
                    }
                }
            }
        }
        pl.e3(new eo0(chat, this.c, arrayList, fkcVar, (byte) 0));
    }

    @Override
    public final boolean c(int i, View view) {
        int i2;
        g3a g3aVar = (g3a) this.d;
        e eVar = (e) this.b;
        hvb hvbVar = (hvb) this.e;
        ArrayList arrayList = g3aVar.r;
        if (i >= 0 && i < arrayList.size()) {
            int i3 = this.c;
            if (nic.h(i3).p()) {
                if (!nic.h(i3).p()) {
                    new mr8(eVar, 24, true).show();
                    return true;
                }
                e3a e3aVar = ((f3a) view).a;
                if (e3aVar != null) {
                    e3aVar.p();
                }
                d3a d3aVar = (d3a) arrayList.get(i);
                ny5 K = ny5.K(eVar, view);
                K.i = (byte) 3;
                if (TextUtils.isEmpty(d3aVar.c)) {
                    i2 = 2131745553;
                } else {
                    i2 = 2131745541;
                }
                K.b(2131231908, ag6.M0(i2, null), new g86(g3aVar, i3, d3aVar, hvbVar, (byte) 25), false);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final void e(CharSequence charSequence) {
        un unVar = (un) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        ArrayList arrayList2 = (ArrayList) this.e;
        StaticLayout j = unVar.j(this.c - ((int) Math.ceil(Math.min(unVar.d, unVar.j))), charSequence);
        rn rnVar = new rn(unVar, j, unVar.d, arrayList.size());
        rn rnVar2 = new rn(unVar, j, unVar.j, arrayList2.size());
        arrayList2.add(rnVar);
        arrayList.add(rnVar2);
        float f = unVar.d;
        float f2 = rnVar.f;
        unVar.d = f + f2;
        unVar.j += f2;
        unVar.f(rnVar);
        unVar.g(rnVar2);
    }

    @Override
    public final void g(boolean z) {
        boolean z2;
        int i;
        rl3 rl3Var = (rl3) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        HashSet hashSet = (HashSet) this.e;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        UndoView w3 = rl3Var.w3();
        int i2 = this.c;
        if (w3 != null) {
            if (i2 == 102) {
                i = 27;
            } else {
                i = 26;
            }
            w3.n(arrayList2, i, null, null, new yi3(rl3Var, i2, arrayList2, z, hashSet), null);
        }
        if (i2 == 103) {
            z2 = true;
        } else {
            z2 = false;
        }
        rl3Var.A3(z2);
    }

    @Override
    public final pj8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final void n(qd qdVar, int i) {
        TL_bots.toggleUsername toggleusername;
        byte b = this.a;
        int i2 = this.c;
        Object obj = this.e;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 2:
                final nf1 nf1Var = (nf1) obj3;
                final TLRPC.TL_username tL_username = (TLRPC.TL_username) obj2;
                View view = (View) obj;
                final boolean z = tL_username.active;
                final String str = tL_username.username;
                final boolean z2 = !z;
                wf1 wf1Var = nf1Var.a;
                long j = wf1Var.y;
                if (j == 0) {
                    TL_account.toggleUsername toggleusername2 = new TL_account.toggleUsername();
                    toggleusername2.username = str;
                    toggleusername2.active = z2;
                    toggleusername = toggleusername2;
                } else {
                    TL_bots.toggleUsername toggleusername3 = new TL_bots.toggleUsername();
                    toggleusername3.bot = kh7.s1(wf1.Z(wf1Var)).o1(j);
                    toggleusername3.username = str;
                    toggleusername3.active = z2;
                    toggleusername = toggleusername3;
                }
                ConnectionsManager connectionsManager = wf1Var.getConnectionsManager();
                final int i3 = this.c;
                connectionsManager.sendRequest(toggleusername, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        pl.e3(new mf1(nf1.this, str, tLObject, i3, z2, tL_error, tL_username, z));
                    }
                });
                wf1Var.x.add(tL_username.username);
                ((sf1) view).setLoading(true);
                return;
            case 3:
                v33 v33Var = (v33) obj3;
                b61 b61Var = (b61) obj2;
                TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = (TL_phone.getGroupCallStreamRtmpUrl) obj;
                if (!b61Var.R) {
                    b61Var.setLoading(true);
                    getgroupcallstreamrtmpurl.revoke = true;
                    ConnectionsManager.getInstance(i2).sendRequest(getgroupcallstreamrtmpurl, new t33(v33Var, b61Var, (byte) 1));
                    return;
                }
                return;
            case 4:
            case 5:
            default:
                bqa bqaVar = (bqa) obj3;
                e97 e97Var = (e97) obj;
                qd[] qdVarArr = {new qd(3, (hvb) obj2, bqaVar.getContext())};
                TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
                TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
                tL_inputMediaPoll.poll = tL_poll;
                TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) e97Var.k.media).poll;
                tL_poll.id = poll.id;
                tL_poll.question = poll.question;
                tL_poll.answers = poll.answers;
                tL_poll.closed = true;
                tL_messages_editMessage.media = tL_inputMediaPoll;
                int i4 = this.c;
                tL_messages_editMessage.peer = kh7.s1(i4).j1(bqaVar.m1);
                tL_messages_editMessage.id = e97Var.f1();
                tL_messages_editMessage.flags |= 16384;
                pl.f3(new vma(qdVarArr, i4, ConnectionsManager.getInstance(i4).sendRequest(tL_messages_editMessage, new th(bqaVar, qdVarArr, i4, tL_messages_editMessage, (byte) 9)), (byte) 1), 500L);
                return;
            case 6:
                ((PasskeysActivity) obj3).c0((TL_account.Passkey) obj2, (String) obj, i2);
                return;
        }
    }

    @Override
    public final boolean x() {
        return false;
    }

    public nn(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = obj2;
        this.e = obj3;
    }

    public nn(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = i;
        this.e = obj3;
    }

    public nn(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = i;
    }

    public nn(ArrayList arrayList, TLRPC.Chat chat, int i, fkc fkcVar) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = chat;
        this.c = i;
        this.e = fkcVar;
    }

    @Override
    public final void I(float f) {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void P(boolean z, boolean z2) {
    }
}
