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
public final class cp implements hp, xk0, we, vs7, ny2, l06, yf9, ko9 {
    public final byte a;
    public final Object b;
    public final int c;
    public final Object d;
    public final Object e;

    public cp(int i, yv1 yv1Var, hx5 hx5Var, m06 m06Var) {
        this.a = (byte) 7;
        this.c = i;
        this.d = yv1Var;
        this.b = hx5Var;
        this.e = m06Var;
    }

    @Override
    public final boolean C() {
        return false;
    }

    @Override
    public final void a(bl0 bl0Var, List list) {
        cn.g3(new pg(bl0Var, (e) this.d, list, this.c, (e8e) this.b, (x29) this.e, (byte) 11));
    }

    @Override
    public final void accept(Object obj) {
        lr lrVar = (lr) this.d;
        ((jd7) obj).O(lrVar.b, (fd7) lrVar.c, (rn6) this.b, (w67) this.e, this.c);
    }

    @Override
    public final void b(bl0 bl0Var, List list) {
        ArrayList arrayList = (ArrayList) this.b;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        kyc kycVar = (kyc) this.e;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b69 b69Var = (b69) it.next();
            y59 a = b69Var.a();
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) obj;
                    String str = tL_premiumGiftCodeOption.store_product;
                    if (str != null && str.equals(b69Var.c)) {
                        tL_premiumGiftCodeOption.amount = (long) (Math.pow(10.0d, yk0.h().g(tL_premiumGiftCodeOption.currency)) * (a.b / 1000000.0d));
                        tL_premiumGiftCodeOption.currency = a.c;
                        break;
                    }
                }
            }
        }
        cn.g3(new fq0(chat, this.c, arrayList, kycVar, (byte) 0));
    }

    @Override
    public final void b0(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final TLRPC.VideoSize videoSize) {
        final yv1 yv1Var = (yv1) this.d;
        final hx5 hx5Var = (hx5) this.b;
        final m06 m06Var = (m06) this.e;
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
                ConnectionsManager.getInstance(i3).sendRequest(tLMethod_photos_uploadProfilePhoto, new ax0(i3, photoSize2, photoSize, yv1Var, hx5Var, (byte) 9));
                m06Var.i();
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
        uea ueaVar = (uea) this.d;
        e eVar = (e) this.b;
        h8c h8cVar = (h8c) this.e;
        ArrayList arrayList = ueaVar.r;
        if (i >= 0 && i < arrayList.size()) {
            int i3 = this.c;
            if (hwc.h(i3).p()) {
                if (!hwc.h(i3).p()) {
                    new z19(eVar, 24, true).show();
                    return true;
                }
                sea seaVar = ((tea) view).a;
                if (seaVar != null) {
                    seaVar.q();
                }
                rea reaVar = (rea) arrayList.get(i);
                g76 K = g76.K(eVar, view);
                K.i = (byte) 3;
                if (TextUtils.isEmpty(reaVar.c)) {
                    i2 = 2131745440;
                } else {
                    i2 = 2131745428;
                }
                K.b(2131231914, xo6.M0(i2, null), new dh6(ueaVar, i3, reaVar, h8cVar, (byte) 26), false);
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
    public final du8 getCloseIntoObject() {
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
        gq3 gq3Var = (gq3) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        HashSet hashSet = (HashSet) this.e;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        UndoView D3 = gq3Var.D3();
        int i2 = this.c;
        if (D3 != null) {
            if (i2 == 102) {
                i = 27;
            } else {
                i = 26;
            }
            D3.n(arrayList2, i, null, null, new on3(gq3Var, i2, arrayList2, z, hashSet), null);
        }
        if (i2 == 103) {
            z2 = true;
        } else {
            z2 = false;
        }
        gq3Var.H3(z2);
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
                rh1 rh1Var = (rh1) obj3;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) obj2;
                View view = (View) obj;
                boolean z = tL_username.active;
                String str = tL_username.username;
                boolean z2 = !z;
                ai1 ai1Var = rh1Var.a;
                long j = ai1Var.y;
                if (j == 0) {
                    TLMethod_account_toggleUsername tLMethod_account_toggleUsername = new TLMethod_account_toggleUsername();
                    tLMethod_account_toggleUsername.username = str;
                    tLMethod_account_toggleUsername.active = z2;
                    tLMethod_bots_toggleUsername = tLMethod_account_toggleUsername;
                } else {
                    TLMethod_bots_toggleUsername tLMethod_bots_toggleUsername2 = new TLMethod_bots_toggleUsername();
                    tLMethod_bots_toggleUsername2.bot = pq7.v1(ai1.g0(ai1Var)).r1(j);
                    tLMethod_bots_toggleUsername2.username = str;
                    tLMethod_bots_toggleUsername2.active = z2;
                    tLMethod_bots_toggleUsername = tLMethod_bots_toggleUsername2;
                }
                ai1Var.getConnectionsManager().sendRequest(tLMethod_bots_toggleUsername, new ph1(rh1Var, str, this.c, z2, tL_username, z));
                ai1Var.x.add(tL_username.username);
                ((wh1) view).setLoading(true);
                return;
            case 3:
                y63 y63Var = (y63) obj3;
                f81 f81Var = (f81) obj2;
                TLMethod_phone_getGroupCallStreamRtmpUrl tLMethod_phone_getGroupCallStreamRtmpUrl = (TLMethod_phone_getGroupCallStreamRtmpUrl) obj;
                if (!f81Var.U) {
                    f81Var.setLoading(true);
                    tLMethod_phone_getGroupCallStreamRtmpUrl.revoke = true;
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_phone_getGroupCallStreamRtmpUrl, new w63(y63Var, f81Var, (byte) 1));
                    return;
                }
                return;
            case 4:
            case 5:
            default:
                a2b a2bVar = (a2b) obj3;
                fi7 fi7Var = (fi7) obj;
                ef[] efVarArr = {new ef(3, (h8c) obj2, a2bVar.getContext())};
                TLMethod_messages_editMessage tLMethod_messages_editMessage = new TLMethod_messages_editMessage();
                TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
                TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
                tL_inputMediaPoll.poll = tL_poll;
                TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) fi7Var.k.media).poll;
                tL_poll.id = poll.id;
                tL_poll.question = poll.question;
                tL_poll.answers = poll.answers;
                tL_poll.closed = true;
                tLMethod_messages_editMessage.media = tL_inputMediaPoll;
                int i3 = this.c;
                tLMethod_messages_editMessage.peer = pq7.v1(i3).m1(a2bVar.c1);
                tLMethod_messages_editMessage.id = fi7Var.i1();
                cn.h3(new bza(efVarArr, i3, ConnectionsManager.getInstance(i3).sendRequest(tLMethod_messages_editMessage, new gj(a2bVar, efVarArr, i3, tLMethod_messages_editMessage, (byte) 9)), (byte) 1), 500L);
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

    public cp(ArrayList arrayList, TLRPC.Chat chat, int i, kyc kycVar) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = chat;
        this.c = i;
        this.e = kycVar;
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
