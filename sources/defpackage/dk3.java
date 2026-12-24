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
public final class dk3 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public dk3(Object obj, Object obj2, byte b) {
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
                ((ek3) ((ab7) this.b).c).i.b((l3d) this.c);
                return;
            case 1:
                Callable callable = (Callable) this.b;
                rk3 rk3Var = (rk3) ((ew6) this.c).a;
                try {
                    rk3Var.k(callable.call());
                    return;
                } catch (Exception e) {
                    rk3Var.l(e);
                    return;
                }
            case 2:
                ((gq3) this.b).m4((TLRPC.TL_attachMenuBot) this.c);
                return;
            case 3:
                gq3 gq3Var = (gq3) this.b;
                i01[] i01VarArr = (i01[]) this.c;
                i01 i01Var = i01VarArr[0];
                if (i01Var != null) {
                    i01Var.dismiss();
                    i01VarArr[0] = null;
                }
                cn.h3(new gn3(gq3Var, (byte) 27), 300L);
                return;
            case 4:
                gq3 gq3Var2 = (gq3) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                pq7 messagesController = gq3Var2.getMessagesController();
                if (gq3Var2.b3 == 0 && gq3Var2.d3 == 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                messagesController.c(arrayList, i, -1, null, 0L);
                return;
            case 5:
                CharSequence charSequence = (CharSequence) this.c;
                gq3 gq3Var3 = ((po3) this.b).a;
                gq3Var3.M2 = null;
                txa txaVar = gq3Var3.L2;
                if (txaVar != null && txaVar.h) {
                    txaVar.e(charSequence, false);
                    return;
                }
                return;
            case 6:
                e[] eVarArr = (e[]) this.c;
                ((dp3) this.b).b.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                    return;
                }
                eVarArr[0].finishFragment();
                return;
            case 7:
                ArrayList arrayList2 = (ArrayList) this.c;
                gq3 gq3Var4 = ((xp3) this.b).b;
                if (gq3Var4.Q4(gq3Var4.i0[0]) && !gq3Var4.X1) {
                    z = true;
                } else {
                    z = false;
                }
                gq3Var4.c5(true, true);
                gq3Var4.P2();
                if (z && gq3Var4.W1 != null) {
                    HashSet hashSet = new HashSet();
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        hashSet.add(Long.valueOf(((TLRPC.Dialog) arrayList2.get(i2)).id));
                    }
                    boolean z3 = false;
                    for (int size = gq3Var4.W1.size() - 1; size >= 0; size--) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) gq3Var4.W1.get(size);
                        if (!(dialog instanceof TLRPC.TL_dialogFolder) && hashSet.contains(Long.valueOf(dialog.id)) && gq3Var4.P4(gq3Var4.i0[0], dialog)) {
                            gq3Var4.W1.remove(size);
                            z3 = true;
                        }
                    }
                    if (z3) {
                        gq3Var4.i0[0].b(false);
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    long j2 = ((TLRPC.Dialog) arrayList2.get(i3)).id;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (!gq3Var4.getMessagesController().y2(j2) && !gq3Var4.getMessagesController().F2(j2)) {
                        j = j2;
                    } else {
                        pq7 messagesController2 = gq3Var4.getMessagesController();
                        et7 messagesStorage = messagesController2.getMessagesStorage();
                        j = j2;
                        messagesStorage.a.b(new ij2(messagesStorage, j, new tn7(messagesController2, j2), (byte) 5));
                    }
                    gq3Var4.getMessagesController().A3(j, 0L);
                    int i4 = dialog2.top_message;
                    gq3Var4.getMessagesController().v3(j, i4, i4, dialog2.last_message_date, false, 0L, 0, true, 0);
                }
                return;
            case 8:
                ((xp3) this.b).c((vp7) this.c);
                return;
            case 9:
                xq3 xq3Var = (xq3) this.b;
                TLObject tLObject = (TLObject) this.c;
                uq3 uq3Var = xq3Var.b;
                ArrayList arrayList3 = xq3Var.h;
                int i5 = xq3Var.a;
                if (tLObject instanceof TL_bots.popularAppBots) {
                    TL_bots.popularAppBots popularappbots = (TL_bots.popularAppBots) tLObject;
                    pq7.v1(i5).o4(popularappbots.users, false);
                    et7.a0(i5).q1(popularappbots.users, null, false, true);
                    arrayList3.addAll(popularappbots.users);
                    String str = popularappbots.next_offset;
                    xq3Var.g = str;
                    if (str == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    xq3Var.e = z2;
                    long currentTimeMillis = System.currentTimeMillis();
                    xq3Var.f = currentTimeMillis;
                    if (!xq3Var.i) {
                        xq3Var.i = true;
                        String str2 = xq3Var.g;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        ArrayList arrayList4 = new ArrayList();
                        for (int i6 = 0; i6 < arrayList3.size(); i6 = ide.f(i6, 1, ((TLRPC.User) arrayList3.get(i6)).id, arrayList4)) {
                        }
                        et7 a0 = et7.a0(i5);
                        a0.a.b(new sn7(xq3Var, a0, arrayList4, currentTimeMillis, str3, (byte) 5));
                    }
                    xq3Var.c = false;
                    uq3Var.run();
                    return;
                }
                xq3Var.g = null;
                xq3Var.e = true;
                xq3Var.c = false;
                uq3Var.run();
                return;
            case 10:
                es3 es3Var = (es3) this.b;
                View view = (View) this.c;
                es3Var.q0 = false;
                es3Var.s0 = null;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 11:
                lfa lfaVar = (lfa) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i7 = lfaVar.w0;
                ArrayList arrayList5 = lfaVar.O;
                lfaVar.W = 0;
                if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeersEmpty) {
                    if (!arrayList5.isEmpty()) {
                        arrayList5.clear();
                        lfaVar.f();
                        return;
                    }
                    return;
                } else if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeers) {
                    TLRPC.TL_contacts_sponsoredPeers tL_contacts_sponsoredPeers = (TLRPC.TL_contacts_sponsoredPeers) tLObject2;
                    pq7.v1(i7).o4(tL_contacts_sponsoredPeers.users, true);
                    pq7.v1(i7).h4(tL_contacts_sponsoredPeers.chats, true);
                    arrayList5.addAll(tL_contacts_sponsoredPeers.peers);
                    lfaVar.f();
                    return;
                } else {
                    return;
                }
            case 12:
                lfa lfaVar2 = (lfa) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                lfaVar2.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    et7.a0(lfaVar2.w0).b.executeFast(sb.toString()).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
            case 13:
                ((ks3) this.b).b((ArrayList) this.c);
                return;
            case 14:
                ((ms3) this.b).d(null, ((TLRPC.TL_composedMessageWithAI) this.c).result_text.text);
                return;
            case 15:
                zqb zqbVar = (zqb) this.c;
                ft3[] ft3VarArr = DictationAsr.a;
                if (!((boolean[]) this.b)[0]) {
                    zqbVar.a(null, null, true);
                    return;
                }
                return;
            case 16:
                et3 et3Var = (et3) this.c;
                ft3[] ft3VarArr2 = DictationAsr.a;
                if (!((boolean[]) this.b)[0]) {
                    et3Var.a(null, null, true);
                    return;
                }
                return;
            case 17:
                lt3 lt3Var = (lt3) this.b;
                su3 su3Var = (su3) this.c;
                byte[] bArr = new byte[3200];
                while (!lt3Var.d) {
                    int read = lt3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            tk4.b("Dictation: audio read " + read);
                            return;
                        }
                        return;
                    }
                    lt3Var.a(read, bArr);
                    int i8 = read / 2;
                    double d = 0.0d;
                    for (int i9 = 0; i9 < i8; i9++) {
                        int i10 = i9 << 1;
                        double d2 = (short) ((bArr[i10] & 255) | (bArr[i10 + 1] << 8));
                        d += d2 * d2;
                    }
                    su3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i8)))) * 20.0d) - 42.0d) / 30.0d)));
                }
                return;
            case 18:
                ((ut3) this.b).b((ns3) this.c);
                return;
            case 19:
                ut3 ut3Var = (ut3) this.b;
                xu3 xu3Var = (xu3) this.c;
                if (ut3Var.J == xu3Var && ut3Var.r == 1) {
                    xu3Var.o();
                    return;
                }
                return;
            case 20:
                ((hj2) this.b).a((ns3) this.c);
                return;
            case 21:
                cn.g3(new n53((kyc) this.c, Math.min(DictationLid.k(DictationLid.c, (byte[]) this.b, false).length, 960000) / 32, (byte) 4));
                return;
            case 22:
                Runnable runnable = (Runnable) this.c;
                if (!((xu3) this.b).i) {
                    runnable.run();
                    return;
                }
                return;
            case 23:
                rv3 rv3Var = (rv3) this.b;
                qv3 qv3Var = (qv3) this.c;
                rv3Var.g--;
                SparseIntArray sparseIntArray = rv3Var.b;
                int i11 = sparseIntArray.get(qv3Var.index) - 1;
                int i12 = qv3Var.index;
                if (i11 == 0) {
                    sparseIntArray.delete(i12);
                    rv3Var.c.remove(qv3Var);
                    rv3Var.a.add(qv3Var);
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
                cn.g3(new dk3((g04) this.b, decodeFile, (byte) 25));
                return;
            case 25:
                ((g04) this.b).setImage((Bitmap) this.c);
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
                y24 y24Var = (y24) this.b;
                yx1 yx1Var = y24Var.a;
                iob iobVar = new iob(yx1Var.getParentActivity(), y24Var.a, fi7.n1(((fi7) this.c).k), null, yx1Var.e0, yx1Var.getResourceProvider());
                boolean c8 = yx1Var.c8();
                iobVar.j0 = c8;
                iobVar.h = c8;
                yx1Var.showDialog(iobVar);
                return;
        }
    }
}
