package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.Log;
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
public final class bi3 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public bi3(Object obj, Object obj2, byte b) {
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
                ((yk3) this.b).d4((TLRPC.TL_attachMenuBot) this.c);
                return;
            case 1:
                yk3 yk3Var = (yk3) this.b;
                yx0[] yx0VarArr = (yx0[]) this.c;
                yx0 yx0Var = yx0VarArr[0];
                if (yx0Var != null) {
                    yx0Var.dismiss();
                    yx0VarArr[0] = null;
                }
                gl.e3(new wh3(yk3Var, (byte) 27), 300L);
                return;
            case 2:
                yk3 yk3Var2 = (yk3) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                fg7 messagesController = yk3Var2.getMessagesController();
                if (yk3Var2.Y2 == 0 && yk3Var2.a3 == 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                messagesController.c(arrayList, i, -1, null, 0L);
                return;
            case 3:
                CharSequence charSequence = (CharSequence) this.c;
                yk3 yk3Var3 = ((hj3) this.b).a;
                yk3Var3.J2 = null;
                qja qjaVar = yk3Var3.I2;
                if (qjaVar != null && qjaVar.h) {
                    qjaVar.e(charSequence, false);
                    return;
                }
                return;
            case 4:
                e[] eVarArr = (e[]) this.c;
                ((vj3) this.b).b.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                    return;
                }
                eVarArr[0].finishFragment();
                return;
            case 5:
                ArrayList arrayList2 = (ArrayList) this.c;
                yk3 yk3Var4 = ((pk3) this.b).b;
                if (yk3Var4.H4(yk3Var4.f0[0]) && !yk3Var4.U1) {
                    z = true;
                } else {
                    z = false;
                }
                yk3Var4.T4(true, true);
                yk3Var4.H2();
                if (z && yk3Var4.T1 != null) {
                    HashSet hashSet = new HashSet();
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        hashSet.add(Long.valueOf(((TLRPC.Dialog) arrayList2.get(i2)).id));
                    }
                    boolean z3 = false;
                    for (int size = yk3Var4.T1.size() - 1; size >= 0; size--) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) yk3Var4.T1.get(size);
                        if (!(dialog instanceof TLRPC.TL_dialogFolder) && hashSet.contains(Long.valueOf(dialog.id)) && yk3Var4.G4(yk3Var4.f0[0], dialog)) {
                            yk3Var4.T1.remove(size);
                            z3 = true;
                        }
                    }
                    if (z3) {
                        yk3Var4.f0[0].b(false);
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    long j2 = ((TLRPC.Dialog) arrayList2.get(i3)).id;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (!yk3Var4.getMessagesController().v2(j2) && !yk3Var4.getMessagesController().C2(j2)) {
                        j = j2;
                    } else {
                        fg7 messagesController2 = yk3Var4.getMessagesController();
                        vi7 messagesStorage = messagesController2.getMessagesStorage();
                        j = j2;
                        messagesStorage.a.c(new xf2(messagesStorage, j, new id7(messagesController2, j2), (byte) 5));
                    }
                    yk3Var4.getMessagesController().w3(j, 0L);
                    int i4 = dialog2.top_message;
                    yk3Var4.getMessagesController().r3(j, i4, i4, dialog2.last_message_date, false, 0L, 0, true, 0);
                }
                return;
            case 6:
                ((pk3) this.b).c((lf7) this.c);
                return;
            case 7:
                pl3 pl3Var = (pl3) this.b;
                TLObject tLObject = (TLObject) this.c;
                ll3 ll3Var = pl3Var.b;
                ArrayList arrayList3 = pl3Var.h;
                int i5 = pl3Var.a;
                if (tLObject instanceof TL_bots.popularAppBots) {
                    TL_bots.popularAppBots popularappbots = (TL_bots.popularAppBots) tLObject;
                    fg7.s1(i5).j4(popularappbots.users, false);
                    vi7.a0(i5).n1(popularappbots.users, null, false, true);
                    arrayList3.addAll(popularappbots.users);
                    String str = popularappbots.next_offset;
                    pl3Var.g = str;
                    if (str == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    pl3Var.e = z2;
                    long currentTimeMillis = System.currentTimeMillis();
                    pl3Var.f = currentTimeMillis;
                    if (!pl3Var.i) {
                        pl3Var.i = true;
                        String str2 = pl3Var.g;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        ArrayList arrayList4 = new ArrayList();
                        for (int i6 = 0; i6 < arrayList3.size(); i6 = tte.c(i6, 1, ((TLRPC.User) arrayList3.get(i6)).id, arrayList4)) {
                        }
                        vi7 a0 = vi7.a0(i5);
                        a0.a.c(new od7(pl3Var, a0, arrayList4, currentTimeMillis, str3, (byte) 5));
                    }
                    pl3Var.c = false;
                    ll3Var.run();
                    return;
                }
                pl3Var.g = null;
                pl3Var.e = true;
                pl3Var.c = false;
                ll3Var.run();
                return;
            case 8:
                ym3 ym3Var = (ym3) this.b;
                View view = (View) this.c;
                ym3Var.n0 = false;
                ym3Var.p0 = null;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 9:
                ym3 ym3Var2 = (ym3) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i7 = ym3Var2.t0;
                ArrayList arrayList5 = ym3Var2.L;
                ym3Var2.T = 0;
                if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeersEmpty) {
                    if (!arrayList5.isEmpty()) {
                        arrayList5.clear();
                        ym3Var2.f();
                        return;
                    }
                    return;
                } else if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeers) {
                    TLRPC.TL_contacts_sponsoredPeers tL_contacts_sponsoredPeers = (TLRPC.TL_contacts_sponsoredPeers) tLObject2;
                    fg7.s1(i7).j4(tL_contacts_sponsoredPeers.users, true);
                    fg7.s1(i7).c4(tL_contacts_sponsoredPeers.chats, true);
                    arrayList5.addAll(tL_contacts_sponsoredPeers.peers);
                    ym3Var2.f();
                    return;
                } else {
                    return;
                }
            case 10:
                b2a b2aVar = (b2a) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                b2aVar.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    vi7.a0(b2aVar.t0).b.executeFast(sb.toString()).stepThis().dispose();
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            case 11:
                ((en3) this.b).b((ArrayList) this.c);
                return;
            case 12:
                ((gn3) this.b).c(null, ((TLRPC.TL_composedMessageWithAI) this.c).result_text.text);
                return;
            case 13:
                kcb kcbVar = (kcb) this.c;
                tn3[] tn3VarArr = DictationAsr.a;
                if (!((boolean[]) this.b)[0]) {
                    kcbVar.a(null, null, true);
                    return;
                }
                return;
            case 14:
                sn3 sn3Var = (sn3) this.c;
                tn3[] tn3VarArr2 = DictationAsr.a;
                if (!((boolean[]) this.b)[0]) {
                    sn3Var.a(null, null, true);
                    return;
                }
                return;
            case 15:
                yn3 yn3Var = (yn3) this.b;
                ep3 ep3Var = (ep3) this.c;
                byte[] bArr = new byte[3200];
                while (!yn3Var.d) {
                    int read = yn3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            Log.d("Dictation", "audio read " + read);
                            return;
                        }
                        return;
                    }
                    yn3Var.a(read, bArr);
                    int i8 = read / 2;
                    double d = 0.0d;
                    for (int i9 = 0; i9 < i8; i9++) {
                        int i10 = i9 << 1;
                        double d2 = (short) ((bArr[i10] & 255) | (bArr[i10 + 1] << 8));
                        d += d2 * d2;
                    }
                    ep3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i8)))) * 20.0d) - 42.0d) / 30.0d)));
                }
                return;
            case 16:
                ((io3) this.b).c((hn3) this.c);
                return;
            case 17:
                io3 io3Var = (io3) this.b;
                jp3 jp3Var = (jp3) this.c;
                if (io3Var.G == jp3Var && io3Var.r == 1) {
                    jp3Var.l();
                    return;
                }
                return;
            case 18:
                ((wf2) this.b).a((hn3) this.c);
                return;
            case 19:
                gl.d3(new lm3((gy1) this.c, DictationLid.k((byte[]) this.b).length / 32, (byte) 2));
                return;
            case 20:
                Runnable runnable = (Runnable) this.c;
                if (!((jp3) this.b).h) {
                    runnable.run();
                    return;
                }
                return;
            case 21:
                cq3 cq3Var = (cq3) this.b;
                bq3 bq3Var = (bq3) this.c;
                cq3Var.g--;
                SparseIntArray sparseIntArray = cq3Var.b;
                int i11 = sparseIntArray.get(bq3Var.index) - 1;
                int i12 = bq3Var.index;
                if (i11 == 0) {
                    sparseIntArray.delete(i12);
                    cq3Var.c.remove(bq3Var);
                    cq3Var.a.add(bq3Var);
                    return;
                }
                sparseIntArray.put(i12, i11);
                return;
            case 22:
                Bitmap decodeFile = BitmapFactory.decodeFile((String) this.c);
                Canvas canvas = new Canvas(Bitmap.createBitmap(gl.M(26.0f), gl.M(26.0f), Bitmap.Config.ARGB_8888));
                Paint paint = new Paint(3);
                canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                float max = Math.max(createBitmap.getWidth() / decodeFile.getWidth(), createBitmap.getHeight() / decodeFile.getHeight());
                canvas.scale(max, max);
                canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2.0f, (-decodeFile.getHeight()) / 2.0f, paint);
                gl.d3(new bi3((tu3) this.b, decodeFile, (byte) 23));
                return;
            case 23:
                ((tu3) this.b).setImage((Bitmap) this.c);
                return;
            case 24:
                Field field = EditTextBoldCursor.F1;
                ((EditTextBoldCursor) this.b).p0.draw((Canvas) this.c);
                return;
            case 25:
                EglRenderer.a((EglRenderer) this.b, (Runnable) this.c);
                return;
            case 26:
                EglRenderer.d((EglRenderer) this.b, (CountDownLatch) this.c);
                return;
            case 27:
                dx3 dx3Var = (dx3) this.b;
                ov1 ov1Var = dx3Var.a;
                t9b t9bVar = new t9b(ov1Var.getParentActivity(), dx3Var.a, a87.j1(((a87) this.c).k), null, ov1Var.a0, ov1Var.getResourceProvider());
                boolean W7 = ov1Var.W7();
                t9bVar.g0 = W7;
                t9bVar.h = W7;
                ov1Var.showDialog(t9bVar);
                return;
            case 28:
                qx3 qx3Var = (qx3) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                sx3 sx3Var = qx3Var.s;
                if (tLObject3 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject3;
                    jy3 jy3Var = sx3Var.r;
                    int i13 = jy3.y1;
                    fg7.s1(jy3Var.a).j4(tL_contacts_resolvedPeer.users, false);
                    fg7.s1(jy3Var.a).c4(tL_contacts_resolvedPeer.chats, false);
                    vi7.a0(jy3Var.a).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                }
                qx3Var.n = true;
                qx3Var.F();
                return;
            default:
                fg7.s1(((fz3) this.b).a.a).v5((TLRPC.EmojiStatus) this.c, null);
                return;
        }
    }
}
