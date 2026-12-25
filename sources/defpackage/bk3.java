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
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.webrtc.EglRenderer;
public final class bk3 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public bk3(Object obj, Object obj2, byte b) {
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
                ((ck3) ((la7) this.b).c).i.b((a2d) this.c);
                return;
            case 1:
                Callable callable = (Callable) this.b;
                pk3 pk3Var = (pk3) ((bw6) this.c).a;
                try {
                    pk3Var.k(callable.call());
                    return;
                } catch (Exception e) {
                    pk3Var.l(e);
                    return;
                }
            case 2:
                ((eq3) this.b).m4((TLRPC.TL_attachMenuBot) this.c);
                return;
            case 3:
                eq3 eq3Var = (eq3) this.b;
                h01[] h01VarArr = (h01[]) this.c;
                h01 h01Var = h01VarArr[0];
                if (h01Var != null) {
                    h01Var.dismiss();
                    h01VarArr[0] = null;
                }
                cn.h3(new en3(eq3Var, (byte) 27), 300L);
                return;
            case 4:
                eq3 eq3Var2 = (eq3) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                cq7 messagesController = eq3Var2.getMessagesController();
                if (eq3Var2.b3 == 0 && eq3Var2.d3 == 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                messagesController.c(arrayList, i, -1, null, 0L);
                return;
            case 5:
                CharSequence charSequence = (CharSequence) this.c;
                eq3 eq3Var3 = ((no3) this.b).a;
                eq3Var3.M2 = null;
                swa swaVar = eq3Var3.L2;
                if (swaVar != null && swaVar.h) {
                    swaVar.e(charSequence, false);
                    return;
                }
                return;
            case 6:
                e[] eVarArr = (e[]) this.c;
                ((bp3) this.b).b.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                    return;
                }
                eVarArr[0].finishFragment();
                return;
            case 7:
                ArrayList arrayList2 = (ArrayList) this.c;
                eq3 eq3Var4 = ((vp3) this.b).b;
                if (eq3Var4.Q4(eq3Var4.i0[0]) && !eq3Var4.X1) {
                    z = true;
                } else {
                    z = false;
                }
                eq3Var4.c5(true, true);
                eq3Var4.P2();
                if (z && eq3Var4.W1 != null) {
                    HashSet hashSet = new HashSet();
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        hashSet.add(Long.valueOf(((TLRPC.Dialog) arrayList2.get(i2)).id));
                    }
                    boolean z3 = false;
                    for (int size = eq3Var4.W1.size() - 1; size >= 0; size--) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) eq3Var4.W1.get(size);
                        if (!(dialog instanceof TLRPC.TL_dialogFolder) && hashSet.contains(Long.valueOf(dialog.id)) && eq3Var4.P4(eq3Var4.i0[0], dialog)) {
                            eq3Var4.W1.remove(size);
                            z3 = true;
                        }
                    }
                    if (z3) {
                        eq3Var4.i0[0].b(false);
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    long j2 = ((TLRPC.Dialog) arrayList2.get(i3)).id;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (!eq3Var4.getMessagesController().z2(j2) && !eq3Var4.getMessagesController().G2(j2)) {
                        j = j2;
                    } else {
                        cq7 messagesController2 = eq3Var4.getMessagesController();
                        qs7 messagesStorage = messagesController2.getMessagesStorage();
                        j = j2;
                        messagesStorage.a.b(new gj2(messagesStorage, j, new en7(messagesController2, j2), (byte) 5));
                    }
                    eq3Var4.getMessagesController().B3(j, 0L);
                    int i4 = dialog2.top_message;
                    eq3Var4.getMessagesController().w3(j, i4, i4, dialog2.last_message_date, false, 0L, 0, true, 0);
                }
                return;
            case 8:
                ((vp3) this.b).c((ip7) this.c);
                return;
            case 9:
                vq3 vq3Var = (vq3) this.b;
                TLObject tLObject = (TLObject) this.c;
                sq3 sq3Var = vq3Var.b;
                ArrayList arrayList3 = vq3Var.h;
                int i5 = vq3Var.a;
                if (tLObject instanceof TL_bots.popularAppBots) {
                    TL_bots.popularAppBots popularappbots = (TL_bots.popularAppBots) tLObject;
                    cq7.w1(i5).p4(popularappbots.users, false);
                    qs7.a0(i5).q1(popularappbots.users, null, false, true);
                    arrayList3.addAll(popularappbots.users);
                    String str = popularappbots.next_offset;
                    vq3Var.g = str;
                    if (str == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    vq3Var.e = z2;
                    long currentTimeMillis = System.currentTimeMillis();
                    vq3Var.f = currentTimeMillis;
                    if (!vq3Var.i) {
                        vq3Var.i = true;
                        String str2 = vq3Var.g;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        ArrayList arrayList4 = new ArrayList();
                        for (int i6 = 0; i6 < arrayList3.size(); i6 = u9e.f(i6, 1, ((TLRPC.User) arrayList3.get(i6)).id, arrayList4)) {
                        }
                        qs7 a0 = qs7.a0(i5);
                        a0.a.b(new dn7(vq3Var, a0, arrayList4, currentTimeMillis, str3, (byte) 5));
                    }
                    vq3Var.c = false;
                    sq3Var.run();
                    return;
                }
                vq3Var.g = null;
                vq3Var.e = true;
                vq3Var.c = false;
                sq3Var.run();
                return;
            case 10:
                cs3 cs3Var = (cs3) this.b;
                View view = (View) this.c;
                cs3Var.q0 = false;
                cs3Var.s0 = null;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 11:
                lea leaVar = (lea) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i7 = leaVar.w0;
                ArrayList arrayList5 = leaVar.O;
                leaVar.W = 0;
                if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeersEmpty) {
                    if (!arrayList5.isEmpty()) {
                        arrayList5.clear();
                        leaVar.f();
                        return;
                    }
                    return;
                } else if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeers) {
                    TLRPC.TL_contacts_sponsoredPeers tL_contacts_sponsoredPeers = (TLRPC.TL_contacts_sponsoredPeers) tLObject2;
                    cq7.w1(i7).p4(tL_contacts_sponsoredPeers.users, true);
                    cq7.w1(i7).i4(tL_contacts_sponsoredPeers.chats, true);
                    arrayList5.addAll(tL_contacts_sponsoredPeers.peers);
                    leaVar.f();
                    return;
                } else {
                    return;
                }
            case 12:
                lea leaVar2 = (lea) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                leaVar2.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    qs7.a0(leaVar2.w0).b.executeFast(sb.toString()).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
            case 13:
                ((is3) this.b).b((ArrayList) this.c);
                return;
            case 14:
                ((ks3) this.b).d(null, ((TLRPC.TL_composedMessageWithAI) this.c).result_text.text);
                return;
            case 15:
                aqb aqbVar = (aqb) this.c;
                dt3[] dt3VarArr = DictationAsr.a;
                if (!((boolean[]) this.b)[0]) {
                    aqbVar.a(null, null, true);
                    return;
                }
                return;
            case 16:
                ct3 ct3Var = (ct3) this.c;
                dt3[] dt3VarArr2 = DictationAsr.a;
                if (!((boolean[]) this.b)[0]) {
                    ct3Var.a(null, null, true);
                    return;
                }
                return;
            case 17:
                jt3 jt3Var = (jt3) this.b;
                qu3 qu3Var = (qu3) this.c;
                byte[] bArr = new byte[3200];
                while (!jt3Var.d) {
                    int read = jt3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            rk4.b("Dictation: audio read " + read);
                            return;
                        }
                        return;
                    }
                    jt3Var.a(read, bArr);
                    int i8 = read / 2;
                    double d = 0.0d;
                    for (int i9 = 0; i9 < i8; i9++) {
                        int i10 = i9 << 1;
                        double d2 = (short) ((bArr[i10] & 255) | (bArr[i10 + 1] << 8));
                        d += d2 * d2;
                    }
                    qu3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i8)))) * 20.0d) - 42.0d) / 30.0d)));
                }
                return;
            case 18:
                ((st3) this.b).b((ls3) this.c);
                return;
            case 19:
                st3 st3Var = (st3) this.b;
                vu3 vu3Var = (vu3) this.c;
                if (st3Var.J == vu3Var && st3Var.r == 1) {
                    vu3Var.o();
                    return;
                }
                return;
            case 20:
                ((fj2) this.b).a((ls3) this.c);
                return;
            case 21:
                cn.g3(new l53((cxc) this.c, Math.min(DictationLid.k(DictationLid.c, (byte[]) this.b, false).length, 960000) / 32, (byte) 4));
                return;
            case 22:
                Runnable runnable = (Runnable) this.c;
                if (!((vu3) this.b).i) {
                    runnable.run();
                    return;
                }
                return;
            case 23:
                pv3 pv3Var = (pv3) this.b;
                ov3 ov3Var = (ov3) this.c;
                pv3Var.g--;
                SparseIntArray sparseIntArray = pv3Var.b;
                int i11 = sparseIntArray.get(ov3Var.index) - 1;
                int i12 = ov3Var.index;
                if (i11 == 0) {
                    sparseIntArray.delete(i12);
                    pv3Var.c.remove(ov3Var);
                    pv3Var.a.add(ov3Var);
                    return;
                }
                sparseIntArray.put(i12, i11);
                return;
            case 24:
                Bitmap decodeFile = BitmapFactory.decodeFile((String) this.c);
                Canvas canvas = new Canvas(Bitmap.createBitmap(cn.M(26.0f), cn.M(26.0f), Bitmap.Config.ARGB_8888));
                Paint paint = new Paint(3);
                canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                float max = Math.max(createBitmap.getWidth() / decodeFile.getWidth(), createBitmap.getHeight() / decodeFile.getHeight());
                canvas.scale(max, max);
                canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2.0f, (-decodeFile.getHeight()) / 2.0f, paint);
                cn.g3(new bk3((e04) this.b, decodeFile, (byte) 25));
                return;
            case 25:
                ((e04) this.b).setImage((Bitmap) this.c);
                return;
            case 26:
                Field field = EditTextBoldCursor.I1;
                ((EditTextBoldCursor) this.b).s0.draw((Canvas) this.c);
                return;
            case 27:
                EglRenderer.a((EglRenderer) this.b, (Runnable) this.c);
                return;
            case 28:
                EglRenderer.d((EglRenderer) this.b, (CountDownLatch) this.c);
                return;
            default:
                w24 w24Var = (w24) this.b;
                wx1 wx1Var = w24Var.a;
                jnb jnbVar = new jnb(wx1Var.getParentActivity(), w24Var.a, qh7.n1(((qh7) this.c).k), null, wx1Var.e0, wx1Var.getResourceProvider());
                boolean d8 = wx1Var.d8();
                jnbVar.j0 = d8;
                jnbVar.h = d8;
                wx1Var.showDialog(jnbVar);
                return;
        }
    }
}
