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
        boolean z2;
        Bitmap createBitmap;
        switch (this.a) {
            case 0:
                nm3 nm3Var = (nm3) this.b;
                vy0[] vy0VarArr = (vy0[]) this.c;
                vy0 vy0Var = vy0VarArr[0];
                if (vy0Var != null) {
                    vy0Var.dismiss();
                    vy0VarArr[0] = null;
                }
                bm.g3(new mj3(nm3Var, (byte) 27), 300L);
                return;
            case 1:
                nm3 nm3Var2 = (nm3) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ij7 messagesController = nm3Var2.getMessagesController();
                if (nm3Var2.Y2 == 0 && nm3Var2.a3 == 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                messagesController.c(arrayList, i, -1, null, 0L);
                return;
            case 2:
                CharSequence charSequence = (CharSequence) this.c;
                nm3 nm3Var3 = ((wk3) this.b).a;
                nm3Var3.J2 = null;
                yna ynaVar = nm3Var3.I2;
                if (ynaVar != null && ynaVar.h) {
                    ynaVar.e(charSequence, false);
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
                nm3 nm3Var4 = ((em3) this.b).b;
                if (nm3Var4.J4(nm3Var4.f0[0]) && !nm3Var4.U1) {
                    z = true;
                } else {
                    z = false;
                }
                nm3Var4.V4(true, true);
                nm3Var4.I2();
                if (z && nm3Var4.T1 != null) {
                    HashSet hashSet = new HashSet();
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        hashSet.add(Long.valueOf(((TLRPC.Dialog) arrayList2.get(i2)).id));
                    }
                    boolean z3 = false;
                    for (int size = nm3Var4.T1.size() - 1; size >= 0; size--) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) nm3Var4.T1.get(size);
                        if (!(dialog instanceof TLRPC.TL_dialogFolder) && hashSet.contains(Long.valueOf(dialog.id)) && nm3Var4.I4(nm3Var4.f0[0], dialog)) {
                            nm3Var4.T1.remove(size);
                            z3 = true;
                        }
                    }
                    if (z3) {
                        nm3Var4.f0[0].b(false);
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    long j = ((TLRPC.Dialog) arrayList2.get(i3)).id;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (nm3Var4.getMessagesController().v2(j) || nm3Var4.getMessagesController().C2(j)) {
                        ij7 messagesController2 = nm3Var4.getMessagesController();
                        wl7 messagesStorage = messagesController2.getMessagesStorage();
                        kg7 kg7Var = new kg7(messagesController2, j);
                        qr3 qr3Var = messagesStorage.a;
                        bh2 bh2Var = new bh2(messagesStorage, j, kg7Var, (byte) 5);
                        j = j;
                        qr3Var.b(bh2Var);
                    }
                    nm3Var4.getMessagesController().w3(j, 0L);
                    ij7 messagesController3 = nm3Var4.getMessagesController();
                    int i4 = dialog2.top_message;
                    messagesController3.r3(j, i4, i4, dialog2.last_message_date, false, 0L, 0, true, 0);
                }
                return;
            case 5:
                ((em3) this.b).c((ni7) this.c);
                return;
            case 6:
                en3 en3Var = (en3) this.b;
                TLObject tLObject = (TLObject) this.c;
                an3 an3Var = en3Var.b;
                ArrayList arrayList3 = en3Var.h;
                int i5 = en3Var.a;
                if (tLObject instanceof TL_bots.popularAppBots) {
                    TL_bots.popularAppBots popularappbots = (TL_bots.popularAppBots) tLObject;
                    ij7.s1(i5).k4(popularappbots.users, false);
                    wl7.a0(i5).p1(popularappbots.users, null, false, true);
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
                        for (int i6 = 0; i6 < arrayList3.size(); i6 = s9f.c(i6, 1, ((TLRPC.User) arrayList3.get(i6)).id, arrayList4)) {
                        }
                        wl7 a0 = wl7.a0(i5);
                        a0.a.b(new qg7(en3Var, a0, arrayList4, currentTimeMillis, str3, (byte) 5));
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
                z5a z5aVar = (z5a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i7 = z5aVar.t0;
                ArrayList arrayList5 = z5aVar.L;
                z5aVar.T = 0;
                if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeersEmpty) {
                    if (!arrayList5.isEmpty()) {
                        arrayList5.clear();
                        z5aVar.f();
                        return;
                    }
                    return;
                } else if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeers) {
                    TLRPC.TL_contacts_sponsoredPeers tL_contacts_sponsoredPeers = (TLRPC.TL_contacts_sponsoredPeers) tLObject2;
                    ij7.s1(i7).k4(tL_contacts_sponsoredPeers.users, true);
                    ij7.s1(i7).d4(tL_contacts_sponsoredPeers.chats, true);
                    arrayList5.addAll(tL_contacts_sponsoredPeers.peers);
                    z5aVar.f();
                    return;
                } else {
                    return;
                }
            case 9:
                z5a z5aVar2 = (z5a) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                z5aVar2.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    wl7.a0(z5aVar2.t0).b.executeFast(sb.toString()).stepThis().dispose();
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 10:
                ((ro3) this.b).b((ArrayList) this.c);
                return;
            case 11:
                ((to3) this.b).c(null, ((TLRPC.TL_composedMessageWithAI) this.c).result_text.text);
                return;
            case 12:
                ehb ehbVar = (ehb) this.c;
                hp3[] hp3VarArr = DictationAsr.a;
                if (!((boolean[]) this.b)[0]) {
                    ehbVar.a(null, null, true);
                    return;
                }
                return;
            case 13:
                gp3 gp3Var = (gp3) this.c;
                hp3[] hp3VarArr2 = DictationAsr.a;
                if (!((boolean[]) this.b)[0]) {
                    gp3Var.a(null, null, true);
                    return;
                }
                return;
            case 14:
                op3 op3Var = (op3) this.b;
                uq3 uq3Var = (uq3) this.c;
                byte[] bArr = new byte[3200];
                while (!op3Var.d) {
                    int read = op3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            zf4.b("Dictation: audio read " + read);
                            return;
                        }
                        return;
                    }
                    op3Var.a(read, bArr);
                    int i8 = read / 2;
                    double d = 0.0d;
                    for (int i9 = 0; i9 < i8; i9++) {
                        int i10 = i9 << 1;
                        double d2 = (short) ((bArr[i10] & 255) | (bArr[i10 + 1] << 8));
                        d += d2 * d2;
                    }
                    uq3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i8)))) * 20.0d) - 42.0d) / 30.0d)));
                }
                return;
            case 15:
                ((xp3) this.b).c((uo3) this.c);
                return;
            case 16:
                xp3 xp3Var = (xp3) this.b;
                zq3 zq3Var = (zq3) this.c;
                if (xp3Var.G == zq3Var && xp3Var.r == 1) {
                    zq3Var.o();
                    return;
                }
                return;
            case 17:
                ((ah2) this.b).a((uo3) this.c);
                return;
            case 18:
                bm.f3(new f33((qmc) this.c, Math.min(DictationLid.j((byte[]) this.b).length, 960000) / 32, (byte) 3));
                return;
            case 19:
                Runnable runnable = (Runnable) this.c;
                if (!((zq3) this.b).i) {
                    runnable.run();
                    return;
                }
                return;
            case 20:
                sr3 sr3Var = (sr3) this.b;
                rr3 rr3Var = (rr3) this.c;
                sr3Var.g--;
                SparseIntArray sparseIntArray = sr3Var.b;
                int i11 = sparseIntArray.get(rr3Var.index) - 1;
                int i12 = rr3Var.index;
                if (i11 == 0) {
                    sparseIntArray.delete(i12);
                    sr3Var.c.remove(rr3Var);
                    sr3Var.a.add(rr3Var);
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
                bm.f3(new uj3((iw3) this.b, decodeFile, (byte) 22));
                return;
            case 22:
                ((iw3) this.b).setImage((Bitmap) this.c);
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
                sy3 sy3Var = (sy3) this.b;
                gw1 gw1Var = sy3Var.a;
                meb mebVar = new meb(gw1Var.getParentActivity(), sy3Var.a, xa7.k1(((xa7) this.c).k), null, gw1Var.a0, gw1Var.getResourceProvider());
                boolean U7 = gw1Var.U7();
                mebVar.g0 = U7;
                mebVar.h = U7;
                gw1Var.showDialog(mebVar);
                return;
            case 27:
                fz3 fz3Var = (fz3) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                hz3 hz3Var = fz3Var.s;
                if (tLObject3 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject3;
                    yz3 yz3Var = hz3Var.r;
                    int i13 = yz3.y1;
                    ij7.s1(yz3Var.a).k4(tL_contacts_resolvedPeer.users, false);
                    ij7.s1(yz3Var.a).d4(tL_contacts_resolvedPeer.chats, false);
                    wl7.a0(yz3Var.a).p1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                }
                fz3Var.n = true;
                fz3Var.F();
                return;
            case 28:
                ij7.s1(((u04) this.b).a.a).w5((TLRPC.EmojiStatus) this.c, null);
                return;
            default:
                ij7.s1(((i34) this.b).a.d1).w5((TLRPC.EmojiStatus) this.c, null);
                return;
        }
    }
}
