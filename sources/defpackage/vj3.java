package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.SparseIntArray;
import android.view.View;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.webrtc.EglRenderer;
public final class vj3 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public vj3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        int i;
        boolean z;
        boolean z2;
        Bitmap createBitmap;
        switch (this.a) {
            case 0:
                om3 om3Var = (om3) this.b;
                vy0[] vy0VarArr = (vy0[]) this.c;
                vy0 vy0Var = vy0VarArr[0];
                if (vy0Var != null) {
                    vy0Var.dismiss();
                    vy0VarArr[0] = null;
                }
                bm.g3(new nj3(om3Var, (byte) 27), 300L);
                return;
            case 1:
                om3 om3Var2 = (om3) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                lj7 messagesController = om3Var2.getMessagesController();
                if (om3Var2.Y2 == 0 && om3Var2.a3 == 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                messagesController.c(arrayList, i, -1, null, 0L);
                return;
            case 2:
                CharSequence charSequence = (CharSequence) this.c;
                om3 om3Var3 = ((xk3) this.b).a;
                om3Var3.J2 = null;
                boa boaVar = om3Var3.I2;
                if (boaVar != null && boaVar.h) {
                    boaVar.e(charSequence, false);
                    return;
                }
                return;
            case 3:
                e[] eVarArr = (e[]) this.c;
                ((ll3) this.b).b.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                    return;
                }
                eVarArr[0].finishFragment();
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) this.c;
                om3 om3Var4 = ((fm3) this.b).b;
                if (om3Var4.J4(om3Var4.f0[0]) && !om3Var4.U1) {
                    z = true;
                } else {
                    z = false;
                }
                om3Var4.V4(true, true);
                om3Var4.I2();
                if (z && om3Var4.T1 != null) {
                    HashSet hashSet = new HashSet();
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        hashSet.add(Long.valueOf(((TLRPC.Dialog) arrayList2.get(i2)).id));
                    }
                    boolean z3 = false;
                    for (int size = om3Var4.T1.size() - 1; size >= 0; size--) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) om3Var4.T1.get(size);
                        if (!(dialog instanceof TLRPC.TL_dialogFolder) && hashSet.contains(Long.valueOf(dialog.id)) && om3Var4.I4(om3Var4.f0[0], dialog)) {
                            om3Var4.T1.remove(size);
                            z3 = true;
                        }
                    }
                    if (z3) {
                        om3Var4.f0[0].b(false);
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    long j = ((TLRPC.Dialog) arrayList2.get(i3)).id;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (om3Var4.getMessagesController().v2(j) || om3Var4.getMessagesController().C2(j)) {
                        lj7 messagesController2 = om3Var4.getMessagesController();
                        zl7 messagesStorage = messagesController2.getMessagesStorage();
                        ng7 ng7Var = new ng7(messagesController2, j);
                        sr3 sr3Var = messagesStorage.a;
                        bh2 bh2Var = new bh2(messagesStorage, j, ng7Var, (byte) 5);
                        j = j;
                        sr3Var.b(bh2Var);
                    }
                    om3Var4.getMessagesController().w3(j, 0L);
                    lj7 messagesController3 = om3Var4.getMessagesController();
                    int i4 = dialog2.top_message;
                    messagesController3.r3(j, i4, i4, dialog2.last_message_date, false, 0L, 0, true, 0);
                }
                return;
            case 5:
                ((fm3) this.b).c((qi7) this.c);
                return;
            case 6:
                en3 en3Var = (en3) this.b;
                TLObject tLObject = (TLObject) this.c;
                an3 an3Var = en3Var.b;
                ArrayList arrayList3 = en3Var.h;
                int i5 = en3Var.a;
                if (tLObject instanceof TL_bots.popularAppBots) {
                    TL_bots.popularAppBots popularappbots = (TL_bots.popularAppBots) tLObject;
                    lj7.s1(i5).k4(popularappbots.users, false);
                    zl7.a0(i5).q1(popularappbots.users, null, false, true);
                    arrayList3.addAll(popularappbots.users);
                    String str = popularappbots.next_offset;
                    en3Var.g = str;
                    if (str == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    en3Var.e = z2;
                    long currentTimeMillis = System.currentTimeMillis();
                    en3Var.f = currentTimeMillis;
                    if (!en3Var.i) {
                        en3Var.i = true;
                        String str2 = en3Var.g;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        ArrayList arrayList4 = new ArrayList();
                        for (int i6 = 0; i6 < arrayList3.size(); i6 = caf.c(i6, 1, ((TLRPC.User) arrayList3.get(i6)).id, arrayList4)) {
                        }
                        zl7 a0 = zl7.a0(i5);
                        a0.a.b(new tg7(en3Var, a0, arrayList4, currentTimeMillis, str3, (byte) 5));
                    }
                    en3Var.c = false;
                    an3Var.run();
                    return;
                }
                en3Var.g = null;
                en3Var.e = true;
                en3Var.c = false;
                an3Var.run();
                return;
            case 7:
                lo3 lo3Var = (lo3) this.b;
                View view = (View) this.c;
                lo3Var.n0 = false;
                lo3Var.p0 = null;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 8:
                c6a c6aVar = (c6a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i7 = c6aVar.t0;
                ArrayList arrayList5 = c6aVar.L;
                c6aVar.T = 0;
                if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeersEmpty) {
                    if (!arrayList5.isEmpty()) {
                        arrayList5.clear();
                        c6aVar.f();
                        return;
                    }
                    return;
                } else if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeers) {
                    TLRPC.TL_contacts_sponsoredPeers tL_contacts_sponsoredPeers = (TLRPC.TL_contacts_sponsoredPeers) tLObject2;
                    lj7.s1(i7).k4(tL_contacts_sponsoredPeers.users, true);
                    lj7.s1(i7).d4(tL_contacts_sponsoredPeers.chats, true);
                    arrayList5.addAll(tL_contacts_sponsoredPeers.peers);
                    c6aVar.f();
                    return;
                } else {
                    return;
                }
            case 9:
                c6a c6aVar2 = (c6a) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                c6aVar2.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    zl7.a0(c6aVar2.t0).b.executeFast(sb.toString()).stepThis().dispose();
                    return;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            case 10:
                ((ro3) this.b).b((ArrayList) this.c);
                return;
            case 11:
                ((to3) this.b).c(null, ((TLRPC.TL_composedMessageWithAI) this.c).result_text.text);
                return;
            case 12:
                ip3 ip3Var = (ip3) this.c;
                jp3[] jp3VarArr = DictationAsr.a;
                if (!((boolean[]) this.b)[0]) {
                    ip3Var.a(null, null, true);
                    return;
                }
                return;
            case 13:
                ghb ghbVar = (ghb) this.c;
                jp3[] jp3VarArr2 = DictationAsr.a;
                if (!((boolean[]) this.b)[0]) {
                    ghbVar.a(null, null, true);
                    return;
                }
                return;
            case 14:
                qp3 qp3Var = (qp3) this.b;
                wq3 wq3Var = (wq3) this.c;
                byte[] bArr = new byte[3200];
                while (!qp3Var.d) {
                    int read = qp3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            bg4.b("Dictation: audio read " + read);
                            return;
                        }
                        return;
                    }
                    qp3Var.a(read, bArr);
                    int i8 = read / 2;
                    double d = 0.0d;
                    for (int i9 = 0; i9 < i8; i9++) {
                        int i10 = i9 << 1;
                        double d2 = (short) ((bArr[i10] & 255) | (bArr[i10 + 1] << 8));
                        d += d2 * d2;
                    }
                    wq3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i8)))) * 20.0d) - 42.0d) / 30.0d)));
                }
                return;
            case 15:
                ((zp3) this.b).c((uo3) this.c);
                return;
            case 16:
                zp3 zp3Var = (zp3) this.b;
                br3 br3Var = (br3) this.c;
                if (zp3Var.G == br3Var && zp3Var.r == 1) {
                    br3Var.o();
                    return;
                }
                return;
            case 17:
                ((ah2) this.b).a((uo3) this.c);
                return;
            case 18:
                bm.f3(new f33((xmc) this.c, Math.min(DictationLid.j((byte[]) this.b).length, 960000) / 32, (byte) 3));
                return;
            case 19:
                Runnable runnable = (Runnable) this.c;
                if (!((br3) this.b).i) {
                    runnable.run();
                    return;
                }
                return;
            case 20:
                ur3 ur3Var = (ur3) this.b;
                tr3 tr3Var = (tr3) this.c;
                ur3Var.g--;
                SparseIntArray sparseIntArray = ur3Var.b;
                int i11 = sparseIntArray.get(tr3Var.index) - 1;
                int i12 = tr3Var.index;
                if (i11 == 0) {
                    sparseIntArray.delete(i12);
                    ur3Var.c.remove(tr3Var);
                    ur3Var.a.add(tr3Var);
                    return;
                }
                sparseIntArray.put(i12, i11);
                return;
            case 21:
                Bitmap decodeFile = BitmapFactory.decodeFile((String) this.c);
                Canvas canvas = new Canvas(Bitmap.createBitmap(bm.M(26.0f), bm.M(26.0f), Bitmap.Config.ARGB_8888));
                Paint paint = new Paint(3);
                canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                float max = Math.max(createBitmap.getWidth() / decodeFile.getWidth(), createBitmap.getHeight() / decodeFile.getHeight());
                canvas.scale(max, max);
                canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2.0f, (-decodeFile.getHeight()) / 2.0f, paint);
                bm.f3(new vj3((kw3) this.b, decodeFile, (byte) 22));
                return;
            case 22:
                ((kw3) this.b).setImage((Bitmap) this.c);
                return;
            case 23:
                Field field = EditTextBoldCursor.F1;
                ((EditTextBoldCursor) this.b).p0.draw((Canvas) this.c);
                return;
            case 24:
                EglRenderer.a((EglRenderer) this.b, (Runnable) this.c);
                return;
            case 25:
                EglRenderer.d((EglRenderer) this.b, (CountDownLatch) this.c);
                return;
            case 26:
                uy3 uy3Var = (uy3) this.b;
                gw1 gw1Var = uy3Var.a;
                peb pebVar = new peb(gw1Var.getParentActivity(), uy3Var.a, ab7.k1(((ab7) this.c).k), null, gw1Var.a0, gw1Var.getResourceProvider());
                boolean U7 = gw1Var.U7();
                pebVar.g0 = U7;
                pebVar.h = U7;
                gw1Var.showDialog(pebVar);
                return;
            case 27:
                hz3 hz3Var = (hz3) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                jz3 jz3Var = hz3Var.s;
                if (tLObject3 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject3;
                    a04 a04Var = jz3Var.r;
                    int i13 = a04.y1;
                    lj7.s1(a04Var.a).k4(tL_contacts_resolvedPeer.users, false);
                    lj7.s1(a04Var.a).d4(tL_contacts_resolvedPeer.chats, false);
                    zl7.a0(a04Var.a).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                }
                hz3Var.n = true;
                hz3Var.F();
                return;
            case 28:
                lj7.s1(((w04) this.b).a.a).w5((TLRPC.EmojiStatus) this.c, null);
                return;
            default:
                lj7.s1(((k34) this.b).a.d1).w5((TLRPC.EmojiStatus) this.c, null);
                return;
        }
    }
}
