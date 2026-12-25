package defpackage;

import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_toggleUsername;
import org.telegram.tlgen.TLMethod_bots_toggleUsername;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.tlgen.TLMethod_phone_getGroupCallStreamRtmpUrl;
import org.telegram.tlgen.TLMethod_photos_uploadProfilePhoto;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PasskeysActivity;
public final class cp implements hp, xk0, we, hs7, ly2, h06, ze9, kn9 {
    public final byte a;
    public final Object b;
    public final int c;
    public final Object d;
    public final Object e;

    public cp(int i, wv1 wv1Var, dx5 dx5Var, i06 i06Var) {
        this.a = (byte) 7;
        this.c = i;
        this.d = wv1Var;
        this.b = dx5Var;
        this.e = i06Var;
    }

    @Override
    public final boolean C() {
        return false;
    }

    @Override
    public final void a(bl0 bl0Var, List list) {
        cn.g3(new pg(bl0Var, (e) this.d, list, this.c, (v6e) this.b, (x19) this.e, (byte) 11));
    }

    @Override
    public final void accept(Object obj) {
        lr lrVar = (lr) this.d;
        ((uc7) obj).O(lrVar.b, (qc7) lrVar.c, (on6) this.b, (h67) this.e, this.c);
    }

    @Override
    public final void b(bl0 bl0Var, List list) {
        ArrayList arrayList = (ArrayList) this.b;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        cxc cxcVar = (cxc) this.e;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c59 c59Var = (c59) it.next();
            z49 a = c59Var.a();
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) obj;
                    String str = tL_premiumGiftCodeOption.store_product;
                    if (str != null && str.equals(c59Var.c)) {
                        tL_premiumGiftCodeOption.amount = (long) (Math.pow(10.0d, yk0.h().g(tL_premiumGiftCodeOption.currency)) * (a.b / 1000000.0d));
                        tL_premiumGiftCodeOption.currency = a.c;
                        break;
                    }
                }
            }
        }
        cn.g3(new eq0(chat, this.c, arrayList, cxcVar, (byte) 0));
    }

    @Override
    public final void b0(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final TLRPC.VideoSize videoSize) {
        final wv1 wv1Var = (wv1) this.d;
        final dx5 dx5Var = (dx5) this.b;
        final i06 i06Var = (i06) this.e;
        final int i = this.c;
        cn.g3(new Runnable() {
            @Override
            public final void run() {
                TLMethod_photos_uploadProfilePhoto tLMethod_photos_uploadProfilePhoto = new TLMethod_photos_uploadProfilePhoto();
                TLRPC.InputFile inputFile3 = TLRPC.InputFile.this;
                if (inputFile3 != null) {
                    tLMethod_photos_uploadProfilePhoto.file = inputFile3;
                    tLMethod_photos_uploadProfilePhoto.flags |= 1;
                }
                TLRPC.InputFile inputFile4 = inputFile2;
                if (inputFile4 != null) {
                    tLMethod_photos_uploadProfilePhoto.video = inputFile4;
                    int i2 = tLMethod_photos_uploadProfilePhoto.flags;
                    tLMethod_photos_uploadProfilePhoto.video_start_ts = d;
                    tLMethod_photos_uploadProfilePhoto.flags = i2 | 6;
                }
                TLRPC.VideoSize videoSize2 = videoSize;
                if (videoSize2 != null) {
                    tLMethod_photos_uploadProfilePhoto.video_emoji_markup = videoSize2;
                    tLMethod_photos_uploadProfilePhoto.flags |= 16;
                }
                int i3 = i;
                ConnectionsManager.getInstance(i3).sendRequest(tLMethod_photos_uploadProfilePhoto, new zw0(i3, photoSize2, photoSize, wv1Var, dx5Var, (byte) 9));
                i06Var.i();
            }
        });
    }

    @Override
    public final void c(CharSequence charSequence) {
        jp jpVar = (jp) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        ArrayList arrayList2 = (ArrayList) this.e;
        StaticLayout j = jpVar.j(this.c - ((int) Math.ceil(Math.min(jpVar.d, jpVar.j))), charSequence);
        gp gpVar = new gp(jpVar, j, jpVar.d, arrayList.size());
        gp gpVar2 = new gp(jpVar, j, jpVar.j, arrayList2.size());
        arrayList2.add(gpVar);
        arrayList.add(gpVar2);
        float f = jpVar.d;
        float f2 = gpVar.f;
        jpVar.d = f + f2;
        jpVar.j += f2;
        jpVar.f(gpVar);
        jpVar.g(gpVar2);
    }

    @Override
    public final boolean d(int i, View view) {
        int i2;
        uda udaVar = (uda) this.d;
        e eVar = (e) this.b;
        z6c z6cVar = (z6c) this.e;
        ArrayList arrayList = udaVar.r;
        if (i >= 0 && i < arrayList.size()) {
            int i3 = this.c;
            if (yuc.h(i3).p()) {
                if (!yuc.h(i3).p()) {
                    new a19(eVar, 24, true).show();
                    return true;
                }
                sda sdaVar = ((tda) view).a;
                if (sdaVar != null) {
                    sdaVar.q();
                }
                rda rdaVar = (rda) arrayList.get(i);
                d76 K = d76.K(eVar, view);
                K.i = (byte) 3;
                if (TextUtils.isEmpty(rdaVar.c)) {
                    i2 = 2131745443;
                } else {
                    i2 = 2131745431;
                }
                K.b(2131231914, uo6.M0(i2, null), new bh6(udaVar, i3, rdaVar, z6cVar, (byte) 26), false);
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
    public final dt8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final void p(boolean z) {
        boolean z2;
        int i;
        eq3 eq3Var = (eq3) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        HashSet hashSet = (HashSet) this.e;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        UndoView D3 = eq3Var.D3();
        int i2 = this.c;
        if (D3 != null) {
            if (i2 == 102) {
                i = 27;
            } else {
                i = 26;
            }
            D3.n(arrayList2, i, null, null, new mn3(eq3Var, i2, arrayList2, z, hashSet), null);
        }
        if (i2 == 103) {
            z2 = true;
        } else {
            z2 = false;
        }
        eq3Var.H3(z2);
    }

    @Override
    public final void y(ef efVar, int i) {
        TLMethod_bots_toggleUsername tLMethod_bots_toggleUsername;
        byte b = this.a;
        int i2 = this.c;
        Object obj = this.e;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 2:
                ph1 ph1Var = (ph1) obj3;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) obj2;
                View view = (View) obj;
                boolean z = tL_username.active;
                String str = tL_username.username;
                boolean z2 = !z;
                yh1 yh1Var = ph1Var.a;
                long j = yh1Var.y;
                if (j == 0) {
                    TLMethod_account_toggleUsername tLMethod_account_toggleUsername = new TLMethod_account_toggleUsername();
                    tLMethod_account_toggleUsername.username = str;
                    tLMethod_account_toggleUsername.active = z2;
                    tLMethod_bots_toggleUsername = tLMethod_account_toggleUsername;
                } else {
                    TLMethod_bots_toggleUsername tLMethod_bots_toggleUsername2 = new TLMethod_bots_toggleUsername();
                    tLMethod_bots_toggleUsername2.bot = cq7.w1(yh1.g0(yh1Var)).s1(j);
                    tLMethod_bots_toggleUsername2.username = str;
                    tLMethod_bots_toggleUsername2.active = z2;
                    tLMethod_bots_toggleUsername = tLMethod_bots_toggleUsername2;
                }
                yh1Var.getConnectionsManager().sendRequest(tLMethod_bots_toggleUsername, new nh1(ph1Var, str, this.c, z2, tL_username, z));
                yh1Var.x.add(tL_username.username);
                ((uh1) view).setLoading(true);
                return;
            case 3:
                w63 w63Var = (w63) obj3;
                d81 d81Var = (d81) obj2;
                TLMethod_phone_getGroupCallStreamRtmpUrl tLMethod_phone_getGroupCallStreamRtmpUrl = (TLMethod_phone_getGroupCallStreamRtmpUrl) obj;
                if (!d81Var.U) {
                    d81Var.setLoading(true);
                    tLMethod_phone_getGroupCallStreamRtmpUrl.revoke = true;
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_phone_getGroupCallStreamRtmpUrl, new u63(w63Var, d81Var, (byte) 1));
                    return;
                }
                return;
            case 4:
            case 5:
            default:
                a1b a1bVar = (a1b) obj3;
                qh7 qh7Var = (qh7) obj;
                ef[] efVarArr = {new ef(3, (z6c) obj2, a1bVar.getContext())};
                TLMethod_messages_editMessage tLMethod_messages_editMessage = new TLMethod_messages_editMessage();
                TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
                TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
                tL_inputMediaPoll.poll = tL_poll;
                TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) qh7Var.k.media).poll;
                tL_poll.id = poll.id;
                tL_poll.question = poll.question;
                tL_poll.answers = poll.answers;
                tL_poll.closed = true;
                tLMethod_messages_editMessage.media = tL_inputMediaPoll;
                int i3 = this.c;
                tLMethod_messages_editMessage.peer = cq7.w1(i3).n1(a1bVar.c1);
                tLMethod_messages_editMessage.id = qh7Var.i1();
                cn.h3(new bya(efVarArr, i3, ConnectionsManager.getInstance(i3).sendRequest(tLMethod_messages_editMessage, new gj(a1bVar, efVarArr, i3, tLMethod_messages_editMessage, (byte) 9)), (byte) 1), 500L);
                return;
            case 6:
                ((PasskeysActivity) obj3).j0((TL_account.Passkey) obj2, (String) obj, i2);
                return;
        }
    }

    public cp(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = obj2;
        this.e = obj3;
    }

    public cp(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = i;
        this.e = obj3;
    }

    public cp(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = i;
    }

    public cp(ArrayList arrayList, TLRPC.Chat chat, int i, cxc cxcVar) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = chat;
        this.c = i;
        this.e = cxcVar;
    }

    @Override
    public final void a0() {
    }

    @Override
    public final void M(float f) {
    }

    @Override
    public final void U(boolean z, boolean z2) {
    }
}
