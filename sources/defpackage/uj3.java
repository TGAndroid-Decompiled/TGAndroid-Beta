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
public final class uj3 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public uj3(Object obj, Object obj2, byte b) {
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
                ry0[] ry0VarArr = (ry0[]) this.c;
                ry0 ry0Var = ry0VarArr[0];
                if (ry0Var != null) {
                    ry0Var.dismiss();
                    ry0VarArr[0] = null;
                }
                bm.h3(new mj3(om3Var, (byte) 27), 300L);
                return;
            case 1:
                om3 om3Var2 = (om3) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                pk7 messagesController = om3Var2.getMessagesController();
                if (om3Var2.Y2 == 0 && om3Var2.a3 == 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                messagesController.c(arrayList, i, -1, null, 0L);
                return;
            case 2:
                CharSequence charSequence = (CharSequence) this.c;
                om3 om3Var3 = ((wk3) this.b).a;
                om3Var3.J2 = null;
                cqa cqaVar = om3Var3.I2;
                if (cqaVar != null && cqaVar.h) {
                    cqaVar.e(charSequence, false);
                    return;
                }
                return;
            case 3:
                e[] eVarArr = (e[]) this.c;
                ((kl3) this.b).b.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                    return;
                }
                eVarArr[0].finishFragment();
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) this.c;
                om3 om3Var4 = ((em3) this.b).b;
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
                    if (!om3Var4.getMessagesController().w2(j2) && !om3Var4.getMessagesController().D2(j2)) {
                        j = j2;
                    } else {
                        pk7 messagesController2 = om3Var4.getMessagesController();
                        en7 messagesStorage = messagesController2.getMessagesStorage();
                        j = j2;
                        messagesStorage.a.b(new bh2(messagesStorage, j, new sh7(messagesController2, j2), (byte) 5));
                    }
                    om3Var4.getMessagesController().y3(j, 0L);
                    int i4 = dialog2.top_message;
                    om3Var4.getMessagesController().t3(j, i4, i4, dialog2.last_message_date, false, 0L, 0, true, 0);
                }
                return;
            case 5:
                ((em3) this.b).c((vj7) this.c);
                return;
            case 6:
                en3 en3Var = (en3) this.b;
                TLObject tLObject = (TLObject) this.c;
                bn3 bn3Var = en3Var.b;
                ArrayList arrayList3 = en3Var.h;
                int i5 = en3Var.a;
                if (tLObject instanceof TL_bots.popularAppBots) {
                    TL_bots.popularAppBots popularappbots = (TL_bots.popularAppBots) tLObject;
                    pk7.u1(i5).m4(popularappbots.users, false);
                    en7.a0(i5).q1(popularappbots.users, null, false, true);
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
                        for (int i6 = 0; i6 < arrayList3.size(); i6 = odf.c(i6, 1, ((TLRPC.User) arrayList3.get(i6)).id, arrayList4)) {
                        }
                        en7 a0 = en7.a0(i5);
                        a0.a.b(new rh7(en3Var, a0, arrayList4, currentTimeMillis, str3, (byte) 5));
                    }
                    en3Var.c = false;
                    bn3Var.run();
                    return;
                }
                en3Var.g = null;
                en3Var.e = true;
                en3Var.c = false;
                bn3Var.run();
                return;
            case 7:
                mo3 mo3Var = (mo3) this.b;
                View view = (View) this.c;
                mo3Var.n0 = false;
                mo3Var.p0 = null;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 8:
                mo3 mo3Var2 = (mo3) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i7 = mo3Var2.t0;
                ArrayList arrayList5 = mo3Var2.L;
                mo3Var2.T = 0;
                if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeersEmpty) {
                    if (!arrayList5.isEmpty()) {
                        arrayList5.clear();
                        mo3Var2.f();
                        return;
                    }
                    return;
                } else if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeers) {
                    TLRPC.TL_contacts_sponsoredPeers tL_contacts_sponsoredPeers = (TLRPC.TL_contacts_sponsoredPeers) tLObject2;
                    pk7.u1(i7).m4(tL_contacts_sponsoredPeers.users, true);
                    pk7.u1(i7).f4(tL_contacts_sponsoredPeers.chats, true);
                    arrayList5.addAll(tL_contacts_sponsoredPeers.peers);
                    mo3Var2.f();
                    return;
                } else {
                    return;
                }
            case 9:
                b8a b8aVar = (b8a) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                b8aVar.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    en7.a0(b8aVar.t0).b.executeFast(sb.toString()).stepThis().dispose();
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 10:
                ((so3) this.b).b((ArrayList) this.c);
                return;
            case 11:
                ((uo3) this.b).d(null, ((TLRPC.TL_composedMessageWithAI) this.c).result_text.text);
                return;
            case 12:
                ejb ejbVar = (ejb) this.c;
                np3[] np3VarArr = DictationAsr.a;
                if (!((boolean[]) this.b)[0]) {
                    ejbVar.a(null, null, true);
                    return;
                }
                return;
            case 13:
                mp3 mp3Var = (mp3) this.c;
                np3[] np3VarArr2 = DictationAsr.a;
                if (!((boolean[]) this.b)[0]) {
                    mp3Var.a(null, null, true);
                    return;
                }
                return;
            case 14:
                tp3 tp3Var = (tp3) this.b;
                ar3 ar3Var = (ar3) this.c;
                byte[] bArr = new byte[3200];
                while (!tp3Var.d) {
                    int read = tp3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            zf4.b("Dictation: audio read " + read);
                            return;
                        }
                        return;
                    }
                    tp3Var.a(read, bArr);
                    int i8 = read / 2;
                    double d = 0.0d;
                    for (int i9 = 0; i9 < i8; i9++) {
                        int i10 = i9 << 1;
                        double d2 = (short) ((bArr[i10] & 255) | (bArr[i10 + 1] << 8));
                        d += d2 * d2;
                    }
                    ar3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i8)))) * 20.0d) - 42.0d) / 30.0d)));
                }
                return;
            case 15:
                ((cq3) this.b).c((vo3) this.c);
                return;
            case 16:
                cq3 cq3Var = (cq3) this.b;
                fr3 fr3Var = (fr3) this.c;
                if (cq3Var.G == fr3Var && cq3Var.r == 1) {
                    fr3Var.o();
                    return;
                }
                return;
            case 17:
                ((ah2) this.b).a((vo3) this.c);
                return;
            case 18:
                bm.g3(new d33((cqc) this.c, Math.min(DictationLid.k(DictationLid.c, (byte[]) this.b, false).length, 960000) / 32, (byte) 4));
                return;
            case 19:
                Runnable runnable = (Runnable) this.c;
                if (!((fr3) this.b).i) {
                    runnable.run();
                    return;
                }
                return;
            case 20:
                yr3 yr3Var = (yr3) this.b;
                xr3 xr3Var = (xr3) this.c;
                yr3Var.g--;
                SparseIntArray sparseIntArray = yr3Var.b;
                int i11 = sparseIntArray.get(xr3Var.index) - 1;
                int i12 = xr3Var.index;
                if (i11 == 0) {
                    sparseIntArray.delete(i12);
                    yr3Var.c.remove(xr3Var);
                    yr3Var.a.add(xr3Var);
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
                bm.g3(new uj3((mw3) this.b, decodeFile, (byte) 22));
                return;
            case 22:
                ((mw3) this.b).setImage((Bitmap) this.c);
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
                wy3 wy3Var = (wy3) this.b;
                zv1 zv1Var = wy3Var.a;
                ngb ngbVar = new ngb(zv1Var.getParentActivity(), wy3Var.a, fc7.n1(((fc7) this.c).k), null, zv1Var.b0, zv1Var.getResourceProvider());
                boolean V7 = zv1Var.V7();
                ngbVar.g0 = V7;
                ngbVar.h = V7;
                zv1Var.showDialog(ngbVar);
                return;
            case 27:
                hz3 hz3Var = (hz3) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                jz3 jz3Var = hz3Var.s;
                if (tLObject3 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject3;
                    b04 b04Var = jz3Var.r;
                    int i13 = b04.y1;
                    pk7.u1(b04Var.a).m4(tL_contacts_resolvedPeer.users, false);
                    pk7.u1(b04Var.a).f4(tL_contacts_resolvedPeer.chats, false);
                    en7.a0(b04Var.a).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                }
                hz3Var.n = true;
                hz3Var.F();
                return;
            case 28:
                pk7.u1(((x04) this.b).a.a).y5((TLRPC.EmojiStatus) this.c, null);
                return;
            default:
                pk7.u1(((k34) this.b).a.d1).y5((TLRPC.EmojiStatus) this.c, null);
                return;
        }
    }
}
