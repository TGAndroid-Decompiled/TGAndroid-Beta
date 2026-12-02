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
public final class ui3 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ui3(Object obj, Object obj2, byte b) {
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
                ((rl3) this.b).e4((TLRPC.TL_attachMenuBot) this.c);
                return;
            case 1:
                rl3 rl3Var = (rl3) this.b;
                ky0[] ky0VarArr = (ky0[]) this.c;
                ky0 ky0Var = ky0VarArr[0];
                if (ky0Var != null) {
                    ky0Var.dismiss();
                    ky0VarArr[0] = null;
                }
                ol.e3(new pi3(rl3Var, (byte) 27), 300L);
                return;
            case 2:
                rl3 rl3Var2 = (rl3) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                zg7 messagesController = rl3Var2.getMessagesController();
                if (rl3Var2.Y2 == 0 && rl3Var2.a3 == 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                messagesController.c(arrayList, i, -1, null, 0L);
                return;
            case 3:
                CharSequence charSequence = (CharSequence) this.c;
                rl3 rl3Var3 = ((ak3) this.b).a;
                rl3Var3.J2 = null;
                hka hkaVar = rl3Var3.I2;
                if (hkaVar != null && hkaVar.h) {
                    hkaVar.e(charSequence, false);
                    return;
                }
                return;
            case 4:
                e[] eVarArr = (e[]) this.c;
                ((ok3) this.b).b.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                    return;
                }
                eVarArr[0].finishFragment();
                return;
            case 5:
                ArrayList arrayList2 = (ArrayList) this.c;
                rl3 rl3Var4 = ((il3) this.b).b;
                if (rl3Var4.I4(rl3Var4.f0[0]) && !rl3Var4.U1) {
                    z = true;
                } else {
                    z = false;
                }
                rl3Var4.U4(true, true);
                rl3Var4.I2();
                if (z && rl3Var4.T1 != null) {
                    HashSet hashSet = new HashSet();
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        hashSet.add(Long.valueOf(((TLRPC.Dialog) arrayList2.get(i2)).id));
                    }
                    boolean z3 = false;
                    for (int size = rl3Var4.T1.size() - 1; size >= 0; size--) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) rl3Var4.T1.get(size);
                        if (!(dialog instanceof TLRPC.TL_dialogFolder) && hashSet.contains(Long.valueOf(dialog.id)) && rl3Var4.H4(rl3Var4.f0[0], dialog)) {
                            rl3Var4.T1.remove(size);
                            z3 = true;
                        }
                    }
                    if (z3) {
                        rl3Var4.f0[0].b(false);
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    long j2 = ((TLRPC.Dialog) arrayList2.get(i3)).id;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (!rl3Var4.getMessagesController().u2(j2) && !rl3Var4.getMessagesController().B2(j2)) {
                        j = j2;
                    } else {
                        zg7 messagesController2 = rl3Var4.getMessagesController();
                        pj7 messagesStorage = messagesController2.getMessagesStorage();
                        j = j2;
                        messagesStorage.a.c(new kg2(messagesStorage, j, new be7(messagesController2, j2), (byte) 5));
                    }
                    rl3Var4.getMessagesController().v3(j, 0L);
                    int i4 = dialog2.top_message;
                    rl3Var4.getMessagesController().q3(j, i4, i4, dialog2.last_message_date, false, 0L, 0, true, 0);
                }
                return;
            case 6:
                ((il3) this.b).c((fg7) this.c);
                return;
            case 7:
                im3 im3Var = (im3) this.b;
                TLObject tLObject = (TLObject) this.c;
                em3 em3Var = im3Var.b;
                ArrayList arrayList3 = im3Var.h;
                int i5 = im3Var.a;
                if (tLObject instanceof TL_bots.popularAppBots) {
                    TL_bots.popularAppBots popularappbots = (TL_bots.popularAppBots) tLObject;
                    zg7.s1(i5).i4(popularappbots.users, false);
                    pj7.a0(i5).n1(popularappbots.users, null, false, true);
                    arrayList3.addAll(popularappbots.users);
                    String str = popularappbots.next_offset;
                    im3Var.g = str;
                    if (str == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    im3Var.e = z2;
                    long currentTimeMillis = System.currentTimeMillis();
                    im3Var.f = currentTimeMillis;
                    if (!im3Var.i) {
                        im3Var.i = true;
                        String str2 = im3Var.g;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        ArrayList arrayList4 = new ArrayList();
                        for (int i6 = 0; i6 < arrayList3.size(); i6 = u5f.c(i6, 1, ((TLRPC.User) arrayList3.get(i6)).id, arrayList4)) {
                        }
                        pj7 a0 = pj7.a0(i5);
                        a0.a.c(new he7(im3Var, a0, arrayList4, currentTimeMillis, str3, (byte) 5));
                    }
                    im3Var.c = false;
                    em3Var.run();
                    return;
                }
                im3Var.g = null;
                im3Var.e = true;
                im3Var.c = false;
                em3Var.run();
                return;
            case 8:
                qn3 qn3Var = (qn3) this.b;
                View view = (View) this.c;
                qn3Var.n0 = false;
                qn3Var.p0 = null;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 9:
                s2a s2aVar = (s2a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i7 = s2aVar.t0;
                ArrayList arrayList5 = s2aVar.L;
                s2aVar.T = 0;
                if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeersEmpty) {
                    if (!arrayList5.isEmpty()) {
                        arrayList5.clear();
                        s2aVar.f();
                        return;
                    }
                    return;
                } else if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeers) {
                    TLRPC.TL_contacts_sponsoredPeers tL_contacts_sponsoredPeers = (TLRPC.TL_contacts_sponsoredPeers) tLObject2;
                    zg7.s1(i7).i4(tL_contacts_sponsoredPeers.users, true);
                    zg7.s1(i7).b4(tL_contacts_sponsoredPeers.chats, true);
                    arrayList5.addAll(tL_contacts_sponsoredPeers.peers);
                    s2aVar.f();
                    return;
                } else {
                    return;
                }
            case 10:
                s2a s2aVar2 = (s2a) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                s2aVar2.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    pj7.a0(s2aVar2.t0).b.executeFast(sb.toString()).stepThis().dispose();
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 11:
                ((wn3) this.b).b((ArrayList) this.c);
                return;
            case 12:
                ((yn3) this.b).c(null, ((TLRPC.TL_composedMessageWithAI) this.c).result_text.text);
                return;
            case 13:
                edb edbVar = (edb) this.c;
                lo3[] lo3VarArr = DictationAsr.a;
                if (!((boolean[]) this.b)[0]) {
                    edbVar.a(null, null, true);
                    return;
                }
                return;
            case 14:
                ko3 ko3Var = (ko3) this.c;
                lo3[] lo3VarArr2 = DictationAsr.a;
                if (!((boolean[]) this.b)[0]) {
                    ko3Var.a(null, null, true);
                    return;
                }
                return;
            case 15:
                so3 so3Var = (so3) this.b;
                yp3 yp3Var = (yp3) this.c;
                byte[] bArr = new byte[3200];
                while (!so3Var.d) {
                    int read = so3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            ve4.b("Dictation: audio read " + read);
                            return;
                        }
                        return;
                    }
                    so3Var.a(read, bArr);
                    int i8 = read / 2;
                    double d = 0.0d;
                    for (int i9 = 0; i9 < i8; i9++) {
                        int i10 = i9 << 1;
                        double d2 = (short) ((bArr[i10] & 255) | (bArr[i10 + 1] << 8));
                        d += d2 * d2;
                    }
                    yp3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i8)))) * 20.0d) - 42.0d) / 30.0d)));
                }
                return;
            case 16:
                ((cp3) this.b).c((zn3) this.c);
                return;
            case 17:
                cp3 cp3Var = (cp3) this.b;
                dq3 dq3Var = (dq3) this.c;
                if (cp3Var.G == dq3Var && cp3Var.r == 1) {
                    dq3Var.n();
                    return;
                }
                return;
            case 18:
                ((jg2) this.b).a((zn3) this.c);
                return;
            case 19:
                ol.d3(new en3((qic) this.c, Math.min(DictationLid.k((byte[]) this.b).length, 960000) / 32, (byte) 2));
                return;
            case 20:
                Runnable runnable = (Runnable) this.c;
                if (!((dq3) this.b).h) {
                    runnable.run();
                    return;
                }
                return;
            case 21:
                wq3 wq3Var = (wq3) this.b;
                vq3 vq3Var = (vq3) this.c;
                wq3Var.g--;
                SparseIntArray sparseIntArray = wq3Var.b;
                int i11 = sparseIntArray.get(vq3Var.index) - 1;
                int i12 = vq3Var.index;
                if (i11 == 0) {
                    sparseIntArray.delete(i12);
                    wq3Var.c.remove(vq3Var);
                    wq3Var.a.add(vq3Var);
                    return;
                }
                sparseIntArray.put(i12, i11);
                return;
            case 22:
                Bitmap decodeFile = BitmapFactory.decodeFile((String) this.c);
                Canvas canvas = new Canvas(Bitmap.createBitmap(ol.M(26.0f), ol.M(26.0f), Bitmap.Config.ARGB_8888));
                Paint paint = new Paint(3);
                canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                float max = Math.max(createBitmap.getWidth() / decodeFile.getWidth(), createBitmap.getHeight() / decodeFile.getHeight());
                canvas.scale(max, max);
                canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2.0f, (-decodeFile.getHeight()) / 2.0f, paint);
                ol.d3(new ui3((mv3) this.b, decodeFile, (byte) 23));
                return;
            case 23:
                ((mv3) this.b).setImage((Bitmap) this.c);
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
                wx3 wx3Var = (wx3) this.b;
                bw1 bw1Var = wx3Var.a;
                nab nabVar = new nab(bw1Var.getParentActivity(), wx3Var.a, t87.j1(((t87) this.c).k), null, bw1Var.a0, bw1Var.getResourceProvider());
                boolean X7 = bw1Var.X7();
                nabVar.g0 = X7;
                nabVar.h = X7;
                bw1Var.showDialog(nabVar);
                return;
            case 28:
                jy3 jy3Var = (jy3) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                ly3 ly3Var = jy3Var.s;
                if (tLObject3 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject3;
                    cz3 cz3Var = ly3Var.r;
                    int i13 = cz3.y1;
                    zg7.s1(cz3Var.a).i4(tL_contacts_resolvedPeer.users, false);
                    zg7.s1(cz3Var.a).b4(tL_contacts_resolvedPeer.chats, false);
                    pj7.a0(cz3Var.a).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                }
                jy3Var.n = true;
                jy3Var.F();
                return;
            default:
                zg7.s1(((zz3) this.b).a.a).u5((TLRPC.EmojiStatus) this.c, null);
                return;
        }
    }
}
