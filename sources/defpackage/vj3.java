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
        long j;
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
                oj7 messagesController = om3Var2.getMessagesController();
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
                eoa eoaVar = om3Var3.I2;
                if (eoaVar != null && eoaVar.h) {
                    eoaVar.e(charSequence, false);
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
                    long j2 = ((TLRPC.Dialog) arrayList2.get(i3)).id;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (!om3Var4.getMessagesController().v2(j2) && !om3Var4.getMessagesController().C2(j2)) {
                        j = j2;
                    } else {
                        oj7 messagesController2 = om3Var4.getMessagesController();
                        cm7 messagesStorage = messagesController2.getMessagesStorage();
                        j = j2;
                        messagesStorage.a.b(new bh2(messagesStorage, j, new qg7(messagesController2, j2), (byte) 5));
                    }
                    om3Var4.getMessagesController().w3(j, 0L);
                    int i4 = dialog2.top_message;
                    om3Var4.getMessagesController().r3(j, i4, i4, dialog2.last_message_date, false, 0L, 0, true, 0);
                }
                return;
            case 5:
                ((fm3) this.b).c((ti7) this.c);
                return;
            case 6:
                en3 en3Var = (en3) this.b;
                TLObject tLObject = (TLObject) this.c;
                an3 an3Var = en3Var.b;
                ArrayList arrayList3 = en3Var.h;
                int i5 = en3Var.a;
                if (tLObject instanceof TL_bots.popularAppBots) {
                    TL_bots.popularAppBots popularappbots = (TL_bots.popularAppBots) tLObject;
                    oj7.s1(i5).k4(popularappbots.users, false);
                    cm7.a0(i5).q1(popularappbots.users, null, false, true);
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
                        for (int i6 = 0; i6 < arrayList3.size(); i6 = gaf.c(i6, 1, ((TLRPC.User) arrayList3.get(i6)).id, arrayList4)) {
                        }
                        cm7 a0 = cm7.a0(i5);
                        a0.a.b(new wg7(en3Var, a0, arrayList4, currentTimeMillis, str3, (byte) 5));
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
                f6a f6aVar = (f6a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i7 = f6aVar.t0;
                ArrayList arrayList5 = f6aVar.L;
                f6aVar.T = 0;
                if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeersEmpty) {
                    if (!arrayList5.isEmpty()) {
                        arrayList5.clear();
                        f6aVar.f();
                        return;
                    }
                    return;
                } else if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeers) {
                    TLRPC.TL_contacts_sponsoredPeers tL_contacts_sponsoredPeers = (TLRPC.TL_contacts_sponsoredPeers) tLObject2;
                    oj7.s1(i7).k4(tL_contacts_sponsoredPeers.users, true);
                    oj7.s1(i7).d4(tL_contacts_sponsoredPeers.chats, true);
                    arrayList5.addAll(tL_contacts_sponsoredPeers.peers);
                    f6aVar.f();
                    return;
                } else {
                    return;
                }
            case 9:
                f6a f6aVar2 = (f6a) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                f6aVar2.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    cm7.a0(f6aVar2.t0).b.executeFast(sb.toString()).stepThis().dispose();
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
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
                jhb jhbVar = (jhb) this.c;
                jp3[] jp3VarArr2 = DictationAsr.a;
                if (!((boolean[]) this.b)[0]) {
                    jhbVar.a(null, null, true);
                    return;
                }
                return;
            case 14:
                qp3 qp3Var = (qp3) this.b;
                xq3 xq3Var = (xq3) this.c;
                byte[] bArr = new byte[3200];
                while (!qp3Var.d) {
                    int read = qp3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            cg4.b("Dictation: audio read " + read);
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
                    xq3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i8)))) * 20.0d) - 42.0d) / 30.0d)));
                }
                return;
            case 15:
                ((zp3) this.b).c((uo3) this.c);
                return;
            case 16:
                zp3 zp3Var = (zp3) this.b;
                cr3 cr3Var = (cr3) this.c;
                if (zp3Var.G == cr3Var && zp3Var.r == 1) {
                    cr3Var.o();
                    return;
                }
                return;
            case 17:
                ((ah2) this.b).a((uo3) this.c);
                return;
            case 18:
                bm.f3(new f33((cnc) this.c, Math.min(DictationLid.k(DictationLid.c, (byte[]) this.b, false).length, 960000) / 32, (byte) 4));
                return;
            case 19:
                Runnable runnable = (Runnable) this.c;
                if (!((cr3) this.b).i) {
                    runnable.run();
                    return;
                }
                return;
            case 20:
                vr3 vr3Var = (vr3) this.b;
                ur3 ur3Var = (ur3) this.c;
                vr3Var.g--;
                SparseIntArray sparseIntArray = vr3Var.b;
                int i11 = sparseIntArray.get(ur3Var.index) - 1;
                int i12 = ur3Var.index;
                if (i11 == 0) {
                    sparseIntArray.delete(i12);
                    vr3Var.c.remove(ur3Var);
                    vr3Var.a.add(ur3Var);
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
                bm.f3(new vj3((lw3) this.b, decodeFile, (byte) 22));
                return;
            case 22:
                ((lw3) this.b).setImage((Bitmap) this.c);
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
                vy3 vy3Var = (vy3) this.b;
                gw1 gw1Var = vy3Var.a;
                seb sebVar = new seb(gw1Var.getParentActivity(), vy3Var.a, db7.k1(((db7) this.c).k), null, gw1Var.a0, gw1Var.getResourceProvider());
                boolean U7 = gw1Var.U7();
                sebVar.g0 = U7;
                sebVar.h = U7;
                gw1Var.showDialog(sebVar);
                return;
            case 27:
                iz3 iz3Var = (iz3) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                kz3 kz3Var = iz3Var.s;
                if (tLObject3 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject3;
                    b04 b04Var = kz3Var.r;
                    int i13 = b04.y1;
                    oj7.s1(b04Var.a).k4(tL_contacts_resolvedPeer.users, false);
                    oj7.s1(b04Var.a).d4(tL_contacts_resolvedPeer.chats, false);
                    cm7.a0(b04Var.a).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                }
                iz3Var.n = true;
                iz3Var.F();
                return;
            case 28:
                oj7.s1(((x04) this.b).a.a).w5((TLRPC.EmojiStatus) this.c, null);
                return;
            default:
                oj7.s1(((l34) this.b).a.d1).w5((TLRPC.EmojiStatus) this.c, null);
                return;
        }
    }
}
