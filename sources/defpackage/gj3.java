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
public final class gj3 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public gj3(Object obj, Object obj2, byte b) {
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
                Callable callable = (Callable) this.b;
                nj3 nj3Var = (nj3) ((uu6) this.c).a;
                try {
                    nj3Var.k(callable.call());
                    return;
                } catch (Exception e) {
                    nj3Var.l(e);
                    return;
                }
            case 1:
                ((bp3) this.b).m4((TLRPC.TL_attachMenuBot) this.c);
                return;
            case 2:
                bp3 bp3Var = (bp3) this.b;
                jz0[] jz0VarArr = (jz0[]) this.c;
                jz0 jz0Var = jz0VarArr[0];
                if (jz0Var != null) {
                    jz0Var.dismiss();
                    jz0VarArr[0] = null;
                }
                cm.g3(new bm3(bp3Var, (byte) 27), 300L);
                return;
            case 3:
                bp3 bp3Var2 = (bp3) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ep7 messagesController = bp3Var2.getMessagesController();
                if (bp3Var2.b3 == 0 && bp3Var2.d3 == 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                messagesController.c(arrayList, i, -1, null, 0L);
                return;
            case 4:
                CharSequence charSequence = (CharSequence) this.c;
                bp3 bp3Var3 = ((kn3) this.b).a;
                bp3Var3.M2 = null;
                cwa cwaVar = bp3Var3.L2;
                if (cwaVar != null && cwaVar.h) {
                    cwaVar.e(charSequence, false);
                    return;
                }
                return;
            case 5:
                e[] eVarArr = (e[]) this.c;
                ((yn3) this.b).b.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                    return;
                }
                eVarArr[0].finishFragment();
                return;
            case 6:
                ArrayList arrayList2 = (ArrayList) this.c;
                bp3 bp3Var4 = ((so3) this.b).b;
                if (bp3Var4.Q4(bp3Var4.i0[0]) && !bp3Var4.X1) {
                    z = true;
                } else {
                    z = false;
                }
                bp3Var4.c5(true, true);
                bp3Var4.P2();
                if (z && bp3Var4.W1 != null) {
                    HashSet hashSet = new HashSet();
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        hashSet.add(Long.valueOf(((TLRPC.Dialog) arrayList2.get(i2)).id));
                    }
                    boolean z3 = false;
                    for (int size = bp3Var4.W1.size() - 1; size >= 0; size--) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) bp3Var4.W1.get(size);
                        if (!(dialog instanceof TLRPC.TL_dialogFolder) && hashSet.contains(Long.valueOf(dialog.id)) && bp3Var4.P4(bp3Var4.i0[0], dialog)) {
                            bp3Var4.W1.remove(size);
                            z3 = true;
                        }
                    }
                    if (z3) {
                        bp3Var4.i0[0].b(false);
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    long j2 = ((TLRPC.Dialog) arrayList2.get(i3)).id;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (!bp3Var4.getMessagesController().v2(j2) && !bp3Var4.getMessagesController().C2(j2)) {
                        j = j2;
                    } else {
                        ep7 messagesController2 = bp3Var4.getMessagesController();
                        sr7 messagesStorage = messagesController2.getMessagesStorage();
                        j = j2;
                        messagesStorage.a.b(new ei2(messagesStorage, j, new fm7(messagesController2, j2), (byte) 5));
                    }
                    bp3Var4.getMessagesController().w3(j, 0L);
                    int i4 = dialog2.top_message;
                    bp3Var4.getMessagesController().r3(j, i4, i4, dialog2.last_message_date, false, 0L, 0, true, 0);
                }
                return;
            case 7:
                ((so3) this.b).c((ko7) this.c);
                return;
            case 8:
                sp3 sp3Var = (sp3) this.b;
                TLObject tLObject = (TLObject) this.c;
                op3 op3Var = sp3Var.b;
                ArrayList arrayList3 = sp3Var.h;
                int i5 = sp3Var.a;
                if (tLObject instanceof TL_bots.popularAppBots) {
                    TL_bots.popularAppBots popularappbots = (TL_bots.popularAppBots) tLObject;
                    ep7.s1(i5).k4(popularappbots.users, false);
                    sr7.a0(i5).q1(popularappbots.users, null, false, true);
                    arrayList3.addAll(popularappbots.users);
                    String str = popularappbots.next_offset;
                    sp3Var.g = str;
                    if (str == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    sp3Var.e = z2;
                    long currentTimeMillis = System.currentTimeMillis();
                    sp3Var.f = currentTimeMillis;
                    if (!sp3Var.i) {
                        sp3Var.i = true;
                        String str2 = sp3Var.g;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        ArrayList arrayList4 = new ArrayList();
                        for (int i6 = 0; i6 < arrayList3.size(); i6 = mke.f(i6, 1, ((TLRPC.User) arrayList3.get(i6)).id, arrayList4)) {
                        }
                        sr7 a0 = sr7.a0(i5);
                        a0.a.b(new lm7(sp3Var, a0, arrayList4, currentTimeMillis, str3, (byte) 5));
                    }
                    sp3Var.c = false;
                    op3Var.run();
                    return;
                }
                sp3Var.g = null;
                sp3Var.e = true;
                sp3Var.c = false;
                op3Var.run();
                return;
            case 9:
                ar3 ar3Var = (ar3) this.b;
                View view = (View) this.c;
                ar3Var.q0 = false;
                ar3Var.s0 = null;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 10:
                ar3 ar3Var2 = (ar3) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i7 = ar3Var2.w0;
                ArrayList arrayList5 = ar3Var2.O;
                ar3Var2.W = 0;
                if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeersEmpty) {
                    if (!arrayList5.isEmpty()) {
                        arrayList5.clear();
                        ar3Var2.f();
                        return;
                    }
                    return;
                } else if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeers) {
                    TLRPC.TL_contacts_sponsoredPeers tL_contacts_sponsoredPeers = (TLRPC.TL_contacts_sponsoredPeers) tLObject2;
                    ep7.s1(i7).k4(tL_contacts_sponsoredPeers.users, true);
                    ep7.s1(i7).d4(tL_contacts_sponsoredPeers.chats, true);
                    arrayList5.addAll(tL_contacts_sponsoredPeers.peers);
                    ar3Var2.f();
                    return;
                } else {
                    return;
                }
            case 11:
                wda wdaVar = (wda) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                wdaVar.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    sr7.a0(wdaVar.w0).b.executeFast(sb.toString()).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
            case 12:
                ((gr3) this.b).b((ArrayList) this.c);
                return;
            case 13:
                ((ir3) this.b).d(null, ((TLRPC.TL_composedMessageWithAI) this.c).result_text.text);
                return;
            case 14:
                xr3 xr3Var = (xr3) this.c;
                yr3[] yr3VarArr = DictationAsr.a;
                if (!((boolean[]) this.b)[0]) {
                    xr3Var.a(null, null, true);
                    return;
                }
                return;
            case 15:
                bpb bpbVar = (bpb) this.c;
                yr3[] yr3VarArr2 = DictationAsr.a;
                if (!((boolean[]) this.b)[0]) {
                    bpbVar.a(null, null, true);
                    return;
                }
                return;
            case 16:
                es3 es3Var = (es3) this.b;
                lt3 lt3Var = (lt3) this.c;
                byte[] bArr = new byte[3200];
                while (!es3Var.d) {
                    int read = es3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            pj4.b("Dictation: audio read " + read);
                            return;
                        }
                        return;
                    }
                    es3Var.a(read, bArr);
                    int i8 = read / 2;
                    double d = 0.0d;
                    for (int i9 = 0; i9 < i8; i9++) {
                        int i10 = i9 << 1;
                        double d2 = (short) ((bArr[i10] & 255) | (bArr[i10 + 1] << 8));
                        d += d2 * d2;
                    }
                    lt3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i8)))) * 20.0d) - 42.0d) / 30.0d)));
                }
                return;
            case 17:
                ((ns3) this.b).b((jr3) this.c);
                return;
            case 18:
                ns3 ns3Var = (ns3) this.b;
                qt3 qt3Var = (qt3) this.c;
                if (ns3Var.J == qt3Var && ns3Var.r == 1) {
                    qt3Var.o();
                    return;
                }
                return;
            case 19:
                ((di2) this.b).a((jr3) this.c);
                return;
            case 20:
                cm.f3(new k43((yvc) this.c, Math.min(DictationLid.k(DictationLid.c, (byte[]) this.b, false).length, 960000) / 32, (byte) 4));
                return;
            case 21:
                Runnable runnable = (Runnable) this.c;
                if (!((qt3) this.b).i) {
                    runnable.run();
                    return;
                }
                return;
            case 22:
                ku3 ku3Var = (ku3) this.b;
                ju3 ju3Var = (ju3) this.c;
                ku3Var.g--;
                SparseIntArray sparseIntArray = ku3Var.b;
                int i11 = sparseIntArray.get(ju3Var.index) - 1;
                int i12 = ju3Var.index;
                if (i11 == 0) {
                    sparseIntArray.delete(i12);
                    ku3Var.c.remove(ju3Var);
                    ku3Var.a.add(ju3Var);
                    return;
                }
                sparseIntArray.put(i12, i11);
                return;
            case 23:
                Bitmap decodeFile = BitmapFactory.decodeFile((String) this.c);
                Canvas canvas = new Canvas(Bitmap.createBitmap(cm.M(26.0f), cm.M(26.0f), Bitmap.Config.ARGB_8888));
                Paint paint = new Paint(3);
                canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                float max = Math.max(createBitmap.getWidth() / decodeFile.getWidth(), createBitmap.getHeight() / decodeFile.getHeight());
                canvas.scale(max, max);
                canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2.0f, (-decodeFile.getHeight()) / 2.0f, paint);
                cm.f3(new gj3((yy3) this.b, decodeFile, (byte) 24));
                return;
            case 24:
                ((yy3) this.b).setImage((Bitmap) this.c);
                return;
            case 25:
                Field field = EditTextBoldCursor.I1;
                ((EditTextBoldCursor) this.b).s0.draw((Canvas) this.c);
                return;
            case 26:
                EglRenderer.a((EglRenderer) this.b, (Runnable) this.c);
                return;
            case 27:
                EglRenderer.d((EglRenderer) this.b, (CountDownLatch) this.c);
                return;
            case 28:
                q14 q14Var = (q14) this.b;
                zw1 zw1Var = q14Var.a;
                lmb lmbVar = new lmb(zw1Var.getParentActivity(), q14Var.a, ug7.k1(((ug7) this.c).k), null, zw1Var.d0, zw1Var.getResourceProvider());
                boolean b8 = zw1Var.b8();
                lmbVar.j0 = b8;
                lmbVar.h = b8;
                zw1Var.showDialog(lmbVar);
                return;
            default:
                c24 c24Var = (c24) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                e24 e24Var = c24Var.s;
                if (tLObject3 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject3;
                    v24 v24Var = e24Var.r;
                    int i13 = v24.B1;
                    ep7.s1(v24Var.a).k4(tL_contacts_resolvedPeer.users, false);
                    ep7.s1(v24Var.a).d4(tL_contacts_resolvedPeer.chats, false);
                    sr7.a0(v24Var.a).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                }
                c24Var.n = true;
                c24Var.F();
                return;
        }
    }
}
