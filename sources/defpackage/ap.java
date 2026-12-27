package defpackage;

import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PasskeysActivity;
public final class ap implements fp, uk0, ve, rs7, fy2, d06, vf9, eo9 {
    public final byte a;
    public final Object b;
    public final int c;
    public final Object d;
    public final Object e;

    public ap(int i, rv1 rv1Var, yw5 yw5Var, e06 e06Var) {
        this.a = (byte) 7;
        this.c = i;
        this.d = rv1Var;
        this.b = yw5Var;
        this.e = e06Var;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void a(yk0 yk0Var, List list) {
        an.h3(new og(yk0Var, (e) this.d, list, this.c, (lrf) this.b, (t29) this.e, (byte) 11));
    }

    @Override
    public final void accept(Object obj) {
        jr jrVar = (jr) this.d;
        ((bd7) obj).O(jrVar.b, (xc7) jrVar.c, (kn6) this.b, (p67) this.e, this.c);
    }

    @Override
    public final void b(yk0 yk0Var, List list) {
        ArrayList arrayList = (ArrayList) this.b;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        qhe qheVar = (qhe) this.e;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            w59 w59Var = (w59) it.next();
            t59 a = w59Var.a();
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) obj;
                    String str = tL_premiumGiftCodeOption.store_product;
                    if (str != null && str.equals(w59Var.c)) {
                        tL_premiumGiftCodeOption.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_premiumGiftCodeOption.currency)) * (a.b / 1000000.0d));
                        tL_premiumGiftCodeOption.currency = a.c;
                        break;
                    }
                }
            }
        }
        an.h3(new bq0(chat, this.c, arrayList, qheVar, (byte) 0));
    }

    @Override
    public final void b0(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final TLRPC.VideoSize videoSize) {
        final rv1 rv1Var = (rv1) this.d;
        final yw5 yw5Var = (yw5) this.b;
        final e06 e06Var = (e06) this.e;
        final int i = this.c;
        an.h3(new Runnable() {
            @Override
            public final void run() {
                ?? tLMethod = new TLMethod();
                TLRPC.InputFile inputFile3 = TLRPC.InputFile.this;
                if (inputFile3 != null) {
                    tLMethod.file = inputFile3;
                    tLMethod.flags |= 1;
                }
                TLRPC.InputFile inputFile4 = inputFile2;
                if (inputFile4 != null) {
                    tLMethod.video = inputFile4;
                    int i2 = tLMethod.flags;
                    tLMethod.video_start_ts = d;
                    tLMethod.flags = i2 | 6;
                }
                TLRPC.VideoSize videoSize2 = videoSize;
                if (videoSize2 != null) {
                    tLMethod.video_emoji_markup = videoSize2;
                    tLMethod.flags |= 16;
                }
                int i3 = i;
                ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new vw0(i3, photoSize2, photoSize, rv1Var, yw5Var, (byte) 9));
                e06Var.i();
            }
        });
    }

    @Override
    public final void c(CharSequence charSequence) {
        hp hpVar = (hp) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        ArrayList arrayList2 = (ArrayList) this.e;
        StaticLayout j = hpVar.j(this.c - ((int) Math.ceil(Math.min(hpVar.d, hpVar.j))), charSequence);
        ep epVar = new ep(hpVar, j, hpVar.d, arrayList.size());
        ep epVar2 = new ep(hpVar, j, hpVar.j, arrayList2.size());
        arrayList2.add(epVar);
        arrayList.add(epVar2);
        float f = hpVar.d;
        float f2 = epVar.f;
        hpVar.d = f + f2;
        hpVar.j += f2;
        hpVar.f(epVar);
        hpVar.g(epVar2);
    }

    @Override
    public final boolean e(int i, View view) {
        int i2;
        mea meaVar = (mea) this.d;
        e eVar = (e) this.b;
        krd krdVar = (krd) this.e;
        ArrayList arrayList = meaVar.r;
        if (i >= 0 && i < arrayList.size()) {
            int i3 = this.c;
            if (mfe.h(i3).p()) {
                if (!mfe.h(i3).p()) {
                    new w19(eVar, 24, true).show();
                    return true;
                }
                kea keaVar = ((lea) view).a;
                if (keaVar != null) {
                    keaVar.q();
                }
                jea jeaVar = (jea) arrayList.get(i);
                y66 K = y66.K(eVar, view);
                K.i = (byte) 3;
                if (TextUtils.isEmpty(jeaVar.c)) {
                    i2 = 2131745443;
                } else {
                    i2 = 2131745431;
                }
                K.b(2131231914, qo6.M0(i2, null), new wg6(meaVar, i3, jeaVar, krdVar, (byte) 26), false);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final zt8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final void o(df dfVar, int i) {
        TLMethod<?> tLMethod;
        byte b = this.a;
        int i2 = this.c;
        Object obj = this.e;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 2:
                mh1 mh1Var = (mh1) obj3;
                cgc cgcVar = (cgc) obj2;
                View view = (View) obj;
                boolean z = cgcVar.active;
                String str = cgcVar.username;
                boolean z2 = !z;
                uh1 uh1Var = mh1Var.a;
                long j = uh1Var.y;
                if (j == 0) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.username = str;
                    tLMethod2.active = z2;
                    tLMethod = tLMethod2;
                } else {
                    ?? tLMethod3 = new TLMethod();
                    tLMethod3.bot = kq7.w1(uh1.h0(uh1Var)).s1(j);
                    tLMethod3.username = str;
                    tLMethod3.active = z2;
                    tLMethod = tLMethod3;
                }
                uh1Var.getConnectionsManager().sendRequest(tLMethod, new kh1(mh1Var, str, this.c, z2, cgcVar, z));
                uh1Var.x.add(cgcVar.username);
                ((qh1) view).setLoading(true);
                return;
            case 3:
                q63 q63Var = (q63) obj3;
                z71 z71Var = (z71) obj2;
                fgd fgdVar = (fgd) obj;
                if (!z71Var.U) {
                    z71Var.setLoading(true);
                    fgdVar.revoke = true;
                    ConnectionsManager.getInstance(i2).sendRequest(fgdVar, new o63(q63Var, z71Var, (byte) 1));
                    return;
                }
                return;
            case 4:
            case 5:
            default:
                s1b s1bVar = (s1b) obj3;
                vh7 vh7Var = (vh7) obj;
                df[] dfVarArr = {new df(3, (krd) obj2, s1bVar.getContext())};
                a5d a5dVar = new a5d();
                TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
                TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
                tL_inputMediaPoll.poll = tL_poll;
                TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) vh7Var.k.media).poll;
                tL_poll.id = poll.id;
                tL_poll.question = poll.question;
                tL_poll.answers = poll.answers;
                tL_poll.closed = true;
                a5dVar.media = tL_inputMediaPoll;
                int i3 = this.c;
                a5dVar.peer = kq7.w1(i3).n1(s1bVar.c1);
                a5dVar.id = vh7Var.i1();
                an.i3(new sya(dfVarArr, i3, ConnectionsManager.getInstance(i3).sendRequest(a5dVar, new fj(s1bVar, dfVarArr, i3, a5dVar, (byte) 9)), (byte) 1), 500L);
                return;
            case 6:
                ((PasskeysActivity) obj3).k0((m6c) obj2, (String) obj, i2);
                return;
        }
    }

    @Override
    public final void p(boolean z) {
        boolean z2;
        int i;
        zp3 zp3Var = (zp3) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        HashSet hashSet = (HashSet) this.e;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        UndoView D3 = zp3Var.D3();
        int i2 = this.c;
        if (D3 != null) {
            if (i2 == 102) {
                i = 27;
            } else {
                i = 26;
            }
            D3.n(arrayList2, i, null, null, new hn3(zp3Var, i2, arrayList2, z, hashSet), null);
        }
        if (i2 == 103) {
            z2 = true;
        } else {
            z2 = false;
        }
        zp3Var.H3(z2);
    }

    public ap(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = obj2;
        this.e = obj3;
    }

    public ap(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = i;
        this.e = obj3;
    }

    public ap(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = i;
    }

    public ap(ArrayList arrayList, TLRPC.Chat chat, int i, qhe qheVar) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = chat;
        this.c = i;
        this.e = qheVar;
    }

    @Override
    public final void a0() {
    }

    @Override
    public final void L(float f) {
    }

    @Override
    public final void U(boolean z, boolean z2) {
    }
}
