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
public final class vi3 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public vi3(Object obj, Object obj2, byte b) {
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
                ((sl3) this.b).e4((TLRPC.TL_attachMenuBot) this.c);
                return;
            case 1:
                sl3 sl3Var = (sl3) this.b;
                ly0[] ly0VarArr = (ly0[]) this.c;
                ly0 ly0Var = ly0VarArr[0];
                if (ly0Var != null) {
                    ly0Var.dismiss();
                    ly0VarArr[0] = null;
                }
                pl.f3(new qi3(sl3Var, (byte) 27), 300L);
                return;
            case 2:
                sl3 sl3Var2 = (sl3) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ah7 messagesController = sl3Var2.getMessagesController();
                if (sl3Var2.Y2 == 0 && sl3Var2.a3 == 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                messagesController.c(arrayList, i, -1, null, 0L);
                return;
            case 3:
                CharSequence charSequence = (CharSequence) this.c;
                sl3 sl3Var3 = ((bk3) this.b).a;
                sl3Var3.J2 = null;
                hka hkaVar = sl3Var3.I2;
                if (hkaVar != null && hkaVar.h) {
                    hkaVar.e(charSequence, false);
                    return;
                }
                return;
            case 4:
                e[] eVarArr = (e[]) this.c;
                ((pk3) this.b).b.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                    return;
                }
                eVarArr[0].finishFragment();
                return;
            case 5:
                ArrayList arrayList2 = (ArrayList) this.c;
                sl3 sl3Var4 = ((jl3) this.b).b;
                if (sl3Var4.I4(sl3Var4.f0[0]) && !sl3Var4.U1) {
                    z = true;
                } else {
                    z = false;
                }
                sl3Var4.U4(true, true);
                sl3Var4.I2();
                if (z && sl3Var4.T1 != null) {
                    HashSet hashSet = new HashSet();
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        hashSet.add(Long.valueOf(((TLRPC.Dialog) arrayList2.get(i2)).id));
                    }
                    boolean z3 = false;
                    for (int size = sl3Var4.T1.size() - 1; size >= 0; size--) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) sl3Var4.T1.get(size);
                        if (!(dialog instanceof TLRPC.TL_dialogFolder) && hashSet.contains(Long.valueOf(dialog.id)) && sl3Var4.H4(sl3Var4.f0[0], dialog)) {
                            sl3Var4.T1.remove(size);
                            z3 = true;
                        }
                    }
                    if (z3) {
                        sl3Var4.f0[0].b(false);
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    long j2 = ((TLRPC.Dialog) arrayList2.get(i3)).id;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (!sl3Var4.getMessagesController().v2(j2) && !sl3Var4.getMessagesController().C2(j2)) {
                        j = j2;
                    } else {
                        ah7 messagesController2 = sl3Var4.getMessagesController();
                        pj7 messagesStorage = messagesController2.getMessagesStorage();
                        j = j2;
                        messagesStorage.a.b(new lg2(messagesStorage, j, new ee7(messagesController2, j2), (byte) 5));
                    }
                    sl3Var4.getMessagesController().w3(j, 0L);
                    int i4 = dialog2.top_message;
                    sl3Var4.getMessagesController().r3(j, i4, i4, dialog2.last_message_date, false, 0L, 0, true, 0);
                }
                return;
            case 6:
                ((jl3) this.b).c((gg7) this.c);
                return;
            case 7:
                jm3 jm3Var = (jm3) this.b;
                TLObject tLObject = (TLObject) this.c;
                fm3 fm3Var = jm3Var.b;
                ArrayList arrayList3 = jm3Var.h;
                int i5 = jm3Var.a;
                if (tLObject instanceof TL_bots.popularAppBots) {
                    TL_bots.popularAppBots popularappbots = (TL_bots.popularAppBots) tLObject;
                    ah7.s1(i5).k4(popularappbots.users, false);
                    pj7.a0(i5).o1(popularappbots.users, null, false, true);
                    arrayList3.addAll(popularappbots.users);
                    String str = popularappbots.next_offset;
                    jm3Var.g = str;
                    if (str == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    jm3Var.e = z2;
                    long currentTimeMillis = System.currentTimeMillis();
                    jm3Var.f = currentTimeMillis;
                    if (!jm3Var.i) {
                        jm3Var.i = true;
                        String str2 = jm3Var.g;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        ArrayList arrayList4 = new ArrayList();
                        for (int i6 = 0; i6 < arrayList3.size(); i6 = t5f.c(i6, 1, ((TLRPC.User) arrayList3.get(i6)).id, arrayList4)) {
                        }
                        pj7 a0 = pj7.a0(i5);
                        a0.a.b(new ce7(jm3Var, a0, arrayList4, currentTimeMillis, str3, (byte) 5));
                    }
                    jm3Var.c = false;
                    fm3Var.run();
                    return;
                }
                jm3Var.g = null;
                jm3Var.e = true;
                jm3Var.c = false;
                fm3Var.run();
                return;
            case 8:
                rn3 rn3Var = (rn3) this.b;
                View view = (View) this.c;
                rn3Var.n0 = false;
                rn3Var.p0 = null;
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
                    ah7.s1(i7).k4(tL_contacts_sponsoredPeers.users, true);
                    ah7.s1(i7).d4(tL_contacts_sponsoredPeers.chats, true);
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
                ((xn3) this.b).b((ArrayList) this.c);
                return;
            case 12:
                ((zn3) this.b).c(null, ((TLRPC.TL_composedMessageWithAI) this.c).result_text.text);
                return;
            case 13:
                edb edbVar = (edb) this.c;
                mo3[] mo3VarArr = DictationAsr.a;
                if (!((boolean[]) this.b)[0]) {
                    edbVar.a(null, null, true);
                    return;
                }
                return;
            case 14:
                lo3 lo3Var = (lo3) this.c;
                mo3[] mo3VarArr2 = DictationAsr.a;
                if (!((boolean[]) this.b)[0]) {
                    lo3Var.a(null, null, true);
                    return;
                }
                return;
            case 15:
                to3 to3Var = (to3) this.b;
                zp3 zp3Var = (zp3) this.c;
                byte[] bArr = new byte[3200];
                while (!to3Var.d) {
                    int read = to3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            ve4.b("Dictation: audio read " + read);
                            return;
                        }
                        return;
                    }
                    to3Var.a(read, bArr);
                    int i8 = read / 2;
                    double d = 0.0d;
                    for (int i9 = 0; i9 < i8; i9++) {
                        int i10 = i9 << 1;
                        double d2 = (short) ((bArr[i10] & 255) | (bArr[i10 + 1] << 8));
                        d += d2 * d2;
                    }
                    zp3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i8)))) * 20.0d) - 42.0d) / 30.0d)));
                }
                return;
            case 16:
                ((dp3) this.b).c((ao3) this.c);
                return;
            case 17:
                dp3 dp3Var = (dp3) this.b;
                eq3 eq3Var = (eq3) this.c;
                if (dp3Var.G == eq3Var && dp3Var.r == 1) {
                    eq3Var.n();
                    return;
                }
                return;
            case 18:
                ((kg2) this.b).a((ao3) this.c);
                return;
            case 19:
                pl.e3(new fn3((qic) this.c, Math.min(DictationLid.k((byte[]) this.b).length, 960000) / 32, (byte) 2));
                return;
            case 20:
                Runnable runnable = (Runnable) this.c;
                if (!((eq3) this.b).i) {
                    runnable.run();
                    return;
                }
                return;
            case 21:
                xq3 xq3Var = (xq3) this.b;
                wq3 wq3Var = (wq3) this.c;
                xq3Var.g--;
                SparseIntArray sparseIntArray = xq3Var.b;
                int i11 = sparseIntArray.get(wq3Var.index) - 1;
                int i12 = wq3Var.index;
                if (i11 == 0) {
                    sparseIntArray.delete(i12);
                    xq3Var.c.remove(wq3Var);
                    xq3Var.a.add(wq3Var);
                    return;
                }
                sparseIntArray.put(i12, i11);
                return;
            case 22:
                Bitmap decodeFile = BitmapFactory.decodeFile((String) this.c);
                Canvas canvas = new Canvas(Bitmap.createBitmap(pl.M(26.0f), pl.M(26.0f), Bitmap.Config.ARGB_8888));
                Paint paint = new Paint(3);
                canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                float max = Math.max(createBitmap.getWidth() / decodeFile.getWidth(), createBitmap.getHeight() / decodeFile.getHeight());
                canvas.scale(max, max);
                canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2.0f, (-decodeFile.getHeight()) / 2.0f, paint);
                pl.e3(new vi3((nv3) this.b, decodeFile, (byte) 23));
                return;
            case 23:
                ((nv3) this.b).setImage((Bitmap) this.c);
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
                xx3 xx3Var = (xx3) this.b;
                cw1 cw1Var = xx3Var.a;
                nab nabVar = new nab(cw1Var.getParentActivity(), xx3Var.a, u87.k1(((u87) this.c).k), null, cw1Var.a0, cw1Var.getResourceProvider());
                boolean X7 = cw1Var.X7();
                nabVar.g0 = X7;
                nabVar.h = X7;
                cw1Var.showDialog(nabVar);
                return;
            case 28:
                ky3 ky3Var = (ky3) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                my3 my3Var = ky3Var.s;
                if (tLObject3 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject3;
                    dz3 dz3Var = my3Var.r;
                    int i13 = dz3.y1;
                    ah7.s1(dz3Var.a).k4(tL_contacts_resolvedPeer.users, false);
                    ah7.s1(dz3Var.a).d4(tL_contacts_resolvedPeer.chats, false);
                    pj7.a0(dz3Var.a).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                }
                ky3Var.n = true;
                ky3Var.F();
                return;
            default:
                ah7.s1(((a04) this.b).a.a).w5((TLRPC.EmojiStatus) this.c, null);
                return;
        }
    }
}
