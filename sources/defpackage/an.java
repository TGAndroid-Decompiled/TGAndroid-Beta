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
public final class an implements fn, ci0, fd, mh7, xt2, bq5, w19, ha9 {
    public final byte a;
    public final Object b;
    public final int c;
    public final Object d;
    public final Object e;

    public an(int i, et1 et1Var, zm5 zm5Var, cq5 cq5Var) {
        this.a = (byte) 7;
        this.c = i;
        this.d = et1Var;
        this.b = zm5Var;
        this.e = cq5Var;
    }

    @Override
    public final void A(boolean z) {
        boolean z2;
        int i;
        gk3 gk3Var = (gk3) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        HashSet hashSet = (HashSet) this.e;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        UndoView v3 = gk3Var.v3();
        int i2 = this.c;
        if (v3 != null) {
            if (i2 == 102) {
                i = 27;
            } else {
                i = 26;
            }
            v3.n(arrayList2, i, null, null, new mh3(gk3Var, i2, arrayList2, z, hashSet), null);
        }
        if (i2 == 103) {
            z2 = true;
        } else {
            z2 = false;
        }
        gk3Var.z3(z2);
    }

    @Override
    public final void T(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final TLRPC.VideoSize videoSize) {
        final et1 et1Var = (et1) this.d;
        final zm5 zm5Var = (zm5) this.b;
        final cq5 cq5Var = (cq5) this.e;
        final int i = this.c;
        hl.d3(new Runnable() {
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
                ConnectionsManager.getInstance(i3).sendRequest(tL_photos_uploadProfilePhoto, new eu0(i3, photoSize2, photoSize, et1Var, zm5Var, (byte) 9));
                cq5Var.i();
            }
        });
    }

    @Override
    public final void a(gi0 gi0Var, List list) {
        hl.d3(new te(gi0Var, (e) this.d, list, this.c, (tod) this.b, (gp8) this.e, (byte) 10));
    }

    @Override
    public final void accept(Object obj) {
        kp kpVar = (kp) this.d;
        ((e27) obj).O(kpVar.b, (a27) kpVar.c, (rc6) this.b, (pv6) this.e, this.c);
    }

    @Override
    public final void b(CharSequence charSequence) {
        hn hnVar = (hn) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        ArrayList arrayList2 = (ArrayList) this.e;
        StaticLayout j = hnVar.j(this.c - ((int) Math.ceil(Math.min(hnVar.d, hnVar.j))), charSequence);
        en enVar = new en(hnVar, j, hnVar.d, arrayList.size());
        en enVar2 = new en(hnVar, j, hnVar.j, arrayList2.size());
        arrayList2.add(enVar);
        arrayList.add(enVar2);
        float f = hnVar.d;
        float f2 = enVar.f;
        hnVar.d = f + f2;
        hnVar.j += f2;
        hnVar.f(enVar);
        hnVar.g(enVar2);
    }

    @Override
    public final void c(gi0 gi0Var, List list) {
        ArrayList arrayList = (ArrayList) this.b;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        ngc ngcVar = (ngc) this.e;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ls8 ls8Var = (ls8) it.next();
            is8 a = ls8Var.a();
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) obj;
                    String str = tL_premiumGiftCodeOption.store_product;
                    if (str != null && str.equals(ls8Var.c)) {
                        tL_premiumGiftCodeOption.amount = (long) (Math.pow(10.0d, di0.h().g(tL_premiumGiftCodeOption.currency)) * (a.b / 1000000.0d));
                        tL_premiumGiftCodeOption.currency = a.c;
                        break;
                    }
                }
            }
        }
        hl.d3(new gn0(chat, this.c, arrayList, ngcVar, (byte) 0));
    }

    @Override
    public final boolean d(int i, View view) {
        int i2;
        g0a g0aVar = (g0a) this.d;
        e eVar = (e) this.b;
        trb trbVar = (trb) this.e;
        ArrayList arrayList = g0aVar.r;
        if (i >= 0 && i < arrayList.size()) {
            int i3 = this.c;
            if (wec.h(i3).p()) {
                if (!wec.h(i3).p()) {
                    new io8(eVar, 24, true).show();
                    return true;
                }
                e0a e0aVar = ((f0a) view).a;
                if (e0aVar != null) {
                    e0aVar.p();
                }
                d0a d0aVar = (d0a) arrayList.get(i);
                jw5 K = jw5.K(eVar, view);
                K.i = (byte) 3;
                if (TextUtils.isEmpty(d0aVar.c)) {
                    i2 = 2131745601;
                } else {
                    i2 = 2131745589;
                }
                K.b(2131231908, xd6.M0(i2, null), new d66(g0aVar, i3, d0aVar, trbVar, (byte) 24), false);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final ng8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final void u(id idVar, int i) {
        TL_bots.toggleUsername toggleusername;
        byte b = this.a;
        int i2 = this.c;
        Object obj = this.e;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 2:
                final oe1 oe1Var = (oe1) obj3;
                final TLRPC.TL_username tL_username = (TLRPC.TL_username) obj2;
                View view = (View) obj;
                final boolean z = tL_username.active;
                final String str = tL_username.username;
                final boolean z2 = !z;
                xe1 xe1Var = oe1Var.a;
                long j = xe1Var.y;
                if (j == 0) {
                    TL_account.toggleUsername toggleusername2 = new TL_account.toggleUsername();
                    toggleusername2.username = str;
                    toggleusername2.active = z2;
                    toggleusername = toggleusername2;
                } else {
                    TL_bots.toggleUsername toggleusername3 = new TL_bots.toggleUsername();
                    toggleusername3.bot = ef7.s1(xe1.Y(xe1Var)).o1(j);
                    toggleusername3.username = str;
                    toggleusername3.active = z2;
                    toggleusername = toggleusername3;
                }
                ConnectionsManager connectionsManager = xe1Var.getConnectionsManager();
                final int i3 = this.c;
                connectionsManager.sendRequest(toggleusername, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        hl.d3(new ne1(oe1.this, str, tLObject, i3, z2, tL_error, tL_username, z));
                    }
                });
                xe1Var.x.add(tL_username.username);
                ((te1) view).setLoading(true);
                return;
            case 3:
                i23 i23Var = (i23) obj3;
                d51 d51Var = (d51) obj2;
                TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = (TL_phone.getGroupCallStreamRtmpUrl) obj;
                if (!d51Var.R) {
                    d51Var.setLoading(true);
                    getgroupcallstreamrtmpurl.revoke = true;
                    ConnectionsManager.getInstance(i2).sendRequest(getgroupcallstreamrtmpurl, new g23(i23Var, d51Var, (byte) 1));
                    return;
                }
                return;
            case 4:
            case 5:
            default:
                yma ymaVar = (yma) obj3;
                a77 a77Var = (a77) obj;
                id[] idVarArr = {new id(3, (trb) obj2, ymaVar.getContext())};
                TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
                TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
                tL_inputMediaPoll.poll = tL_poll;
                TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) a77Var.k.media).poll;
                tL_poll.id = poll.id;
                tL_poll.question = poll.question;
                tL_poll.answers = poll.answers;
                tL_poll.closed = true;
                tL_messages_editMessage.media = tL_inputMediaPoll;
                int i4 = this.c;
                tL_messages_editMessage.peer = ef7.s1(i4).j1(ymaVar.m1);
                tL_messages_editMessage.id = a77Var.e1();
                tL_messages_editMessage.flags |= 16384;
                hl.e3(new rja(idVarArr, i4, ConnectionsManager.getInstance(i4).sendRequest(tL_messages_editMessage, new lh(ymaVar, idVarArr, i4, tL_messages_editMessage, (byte) 9)), (byte) 1), 500L);
                return;
            case 6:
                ((PasskeysActivity) obj3).b0((TL_account.Passkey) obj2, (String) obj, i2);
                return;
        }
    }

    @Override
    public final boolean w() {
        return false;
    }

    public an(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = obj2;
        this.e = obj3;
    }

    public an(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = i;
        this.e = obj3;
    }

    public an(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = i;
    }

    public an(ArrayList arrayList, TLRPC.Chat chat, int i, ngc ngcVar) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = chat;
        this.c = i;
        this.e = ngcVar;
    }

    @Override
    public final void G(float f) {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void N(boolean z, boolean z2) {
    }
}
