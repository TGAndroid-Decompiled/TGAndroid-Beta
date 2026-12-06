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
public final class sn implements xn, fj0, td, xj7, ov2, hs5, j59, sd9 {
    public final byte a;
    public final Object b;
    public final int c;
    public final Object d;
    public final Object e;

    public sn(int i, iu1 iu1Var, fp5 fp5Var, is5 is5Var) {
        this.a = (byte) 7;
        this.c = i;
        this.d = iu1Var;
        this.b = fp5Var;
        this.e = is5Var;
    }

    @Override
    public final void V(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final TLRPC.VideoSize videoSize) {
        final iu1 iu1Var = (iu1) this.d;
        final fp5 fp5Var = (fp5) this.b;
        final is5 is5Var = (is5) this.e;
        final int i = this.c;
        ul.e3(new Runnable() {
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
                ConnectionsManager.getInstance(i3).sendRequest(tL_photos_uploadProfilePhoto, new iv0(i3, photoSize2, photoSize, iu1Var, fp5Var, (byte) 9));
                is5Var.i();
            }
        });
    }

    @Override
    public final void a(kj0 kj0Var, List list) {
        ul.e3(new hf(kj0Var, (e) this.d, list, this.c, (ij0) this.b, (qs8) this.e, (byte) 10));
    }

    @Override
    public final void accept(Object obj) {
        cq cqVar = (cq) this.d;
        ((n47) obj).O(cqVar.b, (j47) cqVar.c, (ze6) this.b, (xx6) this.e, this.c);
    }

    @Override
    public final void b(CharSequence charSequence) {
        zn znVar = (zn) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        ArrayList arrayList2 = (ArrayList) this.e;
        StaticLayout j = znVar.j(this.c - ((int) Math.ceil(Math.min(znVar.d, znVar.j))), charSequence);
        wn wnVar = new wn(znVar, j, znVar.d, arrayList.size());
        wn wnVar2 = new wn(znVar, j, znVar.j, arrayList2.size());
        arrayList2.add(wnVar);
        arrayList.add(wnVar2);
        float f = znVar.d;
        float f2 = wnVar.f;
        znVar.d = f + f2;
        znVar.j += f2;
        znVar.f(wnVar);
        znVar.g(wnVar2);
    }

    @Override
    public final boolean d(int i, View view) {
        int i2;
        r3a r3aVar = (r3a) this.d;
        e eVar = (e) this.b;
        nvb nvbVar = (nvb) this.e;
        ArrayList arrayList = r3aVar.r;
        if (i >= 0 && i < arrayList.size()) {
            int i3 = this.c;
            if (uic.h(i3).p()) {
                if (!uic.h(i3).p()) {
                    new tr8(eVar, 24, true).show();
                    return true;
                }
                p3a p3aVar = ((q3a) view).a;
                if (p3aVar != null) {
                    p3aVar.p();
                }
                o3a o3aVar = (o3a) arrayList.get(i);
                sy5 K = sy5.K(eVar, view);
                K.i = (byte) 3;
                if (TextUtils.isEmpty(o3aVar.c)) {
                    i2 = 2131745554;
                } else {
                    i2 = 2131745542;
                }
                K.b(2131231908, fg6.M0(i2, null), new l86(r3aVar, i3, o3aVar, nvbVar, (byte) 26), false);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public final void g(kj0 kj0Var, List list) {
        ArrayList arrayList = (ArrayList) this.b;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        mkc mkcVar = (mkc) this.e;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sv8 sv8Var = (sv8) it.next();
            pv8 a = sv8Var.a();
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) obj;
                    String str = tL_premiumGiftCodeOption.store_product;
                    if (str != null && str.equals(sv8Var.c)) {
                        tL_premiumGiftCodeOption.amount = (long) (Math.pow(10.0d, gj0.h().g(tL_premiumGiftCodeOption.currency)) * (a.b / 1000000.0d));
                        tL_premiumGiftCodeOption.currency = a.c;
                        break;
                    }
                }
            }
        }
        ul.e3(new jo0(chat, this.c, arrayList, mkcVar, (byte) 0));
    }

    @Override
    public final xj8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final void i(boolean z) {
        boolean z2;
        int i;
        xl3 xl3Var = (xl3) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        HashSet hashSet = (HashSet) this.e;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        UndoView v3 = xl3Var.v3();
        int i2 = this.c;
        if (v3 != null) {
            if (i2 == 102) {
                i = 27;
            } else {
                i = 26;
            }
            v3.n(arrayList2, i, null, null, new ej3(xl3Var, i2, arrayList2, z, hashSet), null);
        }
        if (i2 == 103) {
            z2 = true;
        } else {
            z2 = false;
        }
        xl3Var.z3(z2);
    }

    @Override
    public final void r(wd wdVar, int i) {
        TL_bots.toggleUsername toggleusername;
        byte b = this.a;
        int i2 = this.c;
        Object obj = this.e;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 2:
                final tf1 tf1Var = (tf1) obj3;
                final TLRPC.TL_username tL_username = (TLRPC.TL_username) obj2;
                View view = (View) obj;
                final boolean z = tL_username.active;
                final String str = tL_username.username;
                final boolean z2 = !z;
                cg1 cg1Var = tf1Var.a;
                long j = cg1Var.y;
                if (j == 0) {
                    TL_account.toggleUsername toggleusername2 = new TL_account.toggleUsername();
                    toggleusername2.username = str;
                    toggleusername2.active = z2;
                    toggleusername = toggleusername2;
                } else {
                    TL_bots.toggleUsername toggleusername3 = new TL_bots.toggleUsername();
                    toggleusername3.bot = qh7.s1(cg1.Z(cg1Var)).o1(j);
                    toggleusername3.username = str;
                    toggleusername3.active = z2;
                    toggleusername = toggleusername3;
                }
                ConnectionsManager connectionsManager = cg1Var.getConnectionsManager();
                final int i3 = this.c;
                connectionsManager.sendRequest(toggleusername, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        ul.e3(new sf1(tf1.this, str, tLObject, i3, z2, tL_error, tL_username, z));
                    }
                });
                cg1Var.x.add(tL_username.username);
                ((yf1) view).setLoading(true);
                return;
            case 3:
                a43 a43Var = (a43) obj3;
                g61 g61Var = (g61) obj2;
                TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = (TL_phone.getGroupCallStreamRtmpUrl) obj;
                if (!g61Var.R) {
                    g61Var.setLoading(true);
                    getgroupcallstreamrtmpurl.revoke = true;
                    ConnectionsManager.getInstance(i2).sendRequest(getgroupcallstreamrtmpurl, new y33(a43Var, g61Var, (byte) 1));
                    return;
                }
                return;
            case 4:
            case 5:
            default:
                oqa oqaVar = (oqa) obj3;
                k97 k97Var = (k97) obj;
                wd[] wdVarArr = {new wd(3, (nvb) obj2, oqaVar.getContext())};
                TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
                TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
                tL_inputMediaPoll.poll = tL_poll;
                TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) k97Var.k.media).poll;
                tL_poll.id = poll.id;
                tL_poll.question = poll.question;
                tL_poll.answers = poll.answers;
                tL_poll.closed = true;
                tL_messages_editMessage.media = tL_inputMediaPoll;
                int i4 = this.c;
                tL_messages_editMessage.peer = qh7.s1(i4).j1(oqaVar.m1);
                tL_messages_editMessage.id = k97Var.f1();
                tL_messages_editMessage.flags |= 16384;
                ul.f3(new ina(wdVarArr, i4, ConnectionsManager.getInstance(i4).sendRequest(tL_messages_editMessage, new zh(oqaVar, wdVarArr, i4, tL_messages_editMessage, (byte) 9)), (byte) 1), 500L);
                return;
            case 6:
                ((PasskeysActivity) obj3).c0((TL_account.Passkey) obj2, (String) obj, i2);
                return;
        }
    }

    @Override
    public final boolean y() {
        return false;
    }

    public sn(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = obj2;
        this.e = obj3;
    }

    public sn(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = i;
        this.e = obj3;
    }

    public sn(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = i;
    }

    public sn(ArrayList arrayList, TLRPC.Chat chat, int i, mkc mkcVar) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = chat;
        this.c = i;
        this.e = mkcVar;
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
