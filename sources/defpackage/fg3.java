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
public final class fg3 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public fg3(Object obj, Object obj2, byte b) {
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
                Callable callable = (Callable) this.b;
                mg3 mg3Var = (mg3) ((a55) this.c).a;
                try {
                    mg3Var.k(callable.call());
                    return;
                } catch (Exception e) {
                    mg3Var.l(e);
                    return;
                }
            case 1:
                ((am3) this.b).f4((TLRPC.TL_attachMenuBot) this.c);
                return;
            case 2:
                am3 am3Var = (am3) this.b;
                vy0[] vy0VarArr = (vy0[]) this.c;
                vy0 vy0Var = vy0VarArr[0];
                if (vy0Var != null) {
                    vy0Var.dismiss();
                    vy0VarArr[0] = null;
                }
                am.g3(new aj3(am3Var, (byte) 27), 300L);
                return;
            case 3:
                am3 am3Var2 = (am3) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                li7 messagesController = am3Var2.getMessagesController();
                if (am3Var2.Y2 == 0 && am3Var2.a3 == 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                messagesController.c(arrayList, i, -1, null, 0L);
                return;
            case 4:
                CharSequence charSequence = (CharSequence) this.c;
                am3 am3Var3 = ((jk3) this.b).a;
                am3Var3.J2 = null;
                oma omaVar = am3Var3.I2;
                if (omaVar != null && omaVar.h) {
                    omaVar.e(charSequence, false);
                    return;
                }
                return;
            case 5:
                e[] eVarArr = (e[]) this.c;
                ((xk3) this.b).b.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                    return;
                }
                eVarArr[0].finishFragment();
                return;
            case 6:
                ArrayList arrayList2 = (ArrayList) this.c;
                am3 am3Var4 = ((rl3) this.b).b;
                if (am3Var4.J4(am3Var4.f0[0]) && !am3Var4.U1) {
                    z = true;
                } else {
                    z = false;
                }
                am3Var4.V4(true, true);
                am3Var4.I2();
                if (z && am3Var4.T1 != null) {
                    HashSet hashSet = new HashSet();
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        hashSet.add(Long.valueOf(((TLRPC.Dialog) arrayList2.get(i2)).id));
                    }
                    boolean z3 = false;
                    for (int size = am3Var4.T1.size() - 1; size >= 0; size--) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) am3Var4.T1.get(size);
                        if (!(dialog instanceof TLRPC.TL_dialogFolder) && hashSet.contains(Long.valueOf(dialog.id)) && am3Var4.I4(am3Var4.f0[0], dialog)) {
                            am3Var4.T1.remove(size);
                            z3 = true;
                        }
                    }
                    if (z3) {
                        am3Var4.f0[0].b(false);
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    long j = ((TLRPC.Dialog) arrayList2.get(i3)).id;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (am3Var4.getMessagesController().v2(j) || am3Var4.getMessagesController().C2(j)) {
                        li7 messagesController2 = am3Var4.getMessagesController();
                        zk7 messagesStorage = messagesController2.getMessagesStorage();
                        nf7 nf7Var = new nf7(messagesController2, j);
                        cr3 cr3Var = messagesStorage.a;
                        sg2 sg2Var = new sg2(messagesStorage, j, nf7Var, (byte) 5);
                        j = j;
                        cr3Var.b(sg2Var);
                    }
                    am3Var4.getMessagesController().w3(j, 0L);
                    li7 messagesController3 = am3Var4.getMessagesController();
                    int i4 = dialog2.top_message;
                    messagesController3.r3(j, i4, i4, dialog2.last_message_date, false, 0L, 0, true, 0);
                }
                return;
            case 7:
                ((rl3) this.b).c((qh7) this.c);
                return;
            case 8:
                rm3 rm3Var = (rm3) this.b;
                TLObject tLObject = (TLObject) this.c;
                nm3 nm3Var = rm3Var.b;
                ArrayList arrayList3 = rm3Var.h;
                int i5 = rm3Var.a;
                if (tLObject instanceof TL_bots.popularAppBots) {
                    TL_bots.popularAppBots popularappbots = (TL_bots.popularAppBots) tLObject;
                    li7.s1(i5).k4(popularappbots.users, false);
                    zk7.a0(i5).o1(popularappbots.users, null, false, true);
                    arrayList3.addAll(popularappbots.users);
                    String str = popularappbots.next_offset;
                    rm3Var.g = str;
                    if (str == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    rm3Var.e = z2;
                    long currentTimeMillis = System.currentTimeMillis();
                    rm3Var.f = currentTimeMillis;
                    if (!rm3Var.i) {
                        rm3Var.i = true;
                        String str2 = rm3Var.g;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        ArrayList arrayList4 = new ArrayList();
                        for (int i6 = 0; i6 < arrayList3.size(); i6 = z7f.c(i6, 1, ((TLRPC.User) arrayList3.get(i6)).id, arrayList4)) {
                        }
                        zk7 a0 = zk7.a0(i5);
                        a0.a.b(new tf7(rm3Var, a0, arrayList4, currentTimeMillis, str3, (byte) 5));
                    }
                    rm3Var.c = false;
                    nm3Var.run();
                    return;
                }
                rm3Var.g = null;
                rm3Var.e = true;
                rm3Var.c = false;
                nm3Var.run();
                return;
            case 9:
                yn3 yn3Var = (yn3) this.b;
                View view = (View) this.c;
                yn3Var.n0 = false;
                yn3Var.p0 = null;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 10:
                v4a v4aVar = (v4a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i7 = v4aVar.t0;
                ArrayList arrayList5 = v4aVar.L;
                v4aVar.T = 0;
                if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeersEmpty) {
                    if (!arrayList5.isEmpty()) {
                        arrayList5.clear();
                        v4aVar.f();
                        return;
                    }
                    return;
                } else if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeers) {
                    TLRPC.TL_contacts_sponsoredPeers tL_contacts_sponsoredPeers = (TLRPC.TL_contacts_sponsoredPeers) tLObject2;
                    li7.s1(i7).k4(tL_contacts_sponsoredPeers.users, true);
                    li7.s1(i7).d4(tL_contacts_sponsoredPeers.chats, true);
                    arrayList5.addAll(tL_contacts_sponsoredPeers.peers);
                    v4aVar.f();
                    return;
                } else {
                    return;
                }
            case 11:
                v4a v4aVar2 = (v4a) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                v4aVar2.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    zk7.a0(v4aVar2.t0).b.executeFast(sb.toString()).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
            case 12:
                ((eo3) this.b).b((ArrayList) this.c);
                return;
            case 13:
                ((go3) this.b).d(null, ((TLRPC.TL_composedMessageWithAI) this.c).result_text.text);
                return;
            case 14:
                sfb sfbVar = (sfb) this.c;
                uo3[] uo3VarArr = DictationAsr.a;
                if (!((boolean[]) this.b)[0]) {
                    sfbVar.a(null, null, true);
                    return;
                }
                return;
            case 15:
                to3 to3Var = (to3) this.c;
                uo3[] uo3VarArr2 = DictationAsr.a;
                if (!((boolean[]) this.b)[0]) {
                    to3Var.a(null, null, true);
                    return;
                }
                return;
            case 16:
                bp3 bp3Var = (bp3) this.b;
                gq3 gq3Var = (gq3) this.c;
                byte[] bArr = new byte[3200];
                while (!bp3Var.d) {
                    int read = bp3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            lf4.b("Dictation: audio read " + read);
                            return;
                        }
                        return;
                    }
                    bp3Var.a(read, bArr);
                    int i8 = read / 2;
                    double d = 0.0d;
                    for (int i9 = 0; i9 < i8; i9++) {
                        int i10 = i9 << 1;
                        double d2 = (short) ((bArr[i10] & 255) | (bArr[i10 + 1] << 8));
                        d += d2 * d2;
                    }
                    gq3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i8)))) * 20.0d) - 42.0d) / 30.0d)));
                }
                return;
            case 17:
                ((kp3) this.b).c((ho3) this.c);
                return;
            case 18:
                kp3 kp3Var = (kp3) this.b;
                lq3 lq3Var = (lq3) this.c;
                if (kp3Var.G == lq3Var && kp3Var.r == 1) {
                    lq3Var.n();
                    return;
                }
                return;
            case 19:
                ((rg2) this.b).a((ho3) this.c);
                return;
            case 20:
                am.f3(new t23((xkc) this.c, Math.min(DictationLid.k((byte[]) this.b).length, 960000) / 32, (byte) 3));
                return;
            case 21:
                Runnable runnable = (Runnable) this.c;
                if (!((lq3) this.b).i) {
                    runnable.run();
                    return;
                }
                return;
            case 22:
                er3 er3Var = (er3) this.b;
                dr3 dr3Var = (dr3) this.c;
                er3Var.g--;
                SparseIntArray sparseIntArray = er3Var.b;
                int i11 = sparseIntArray.get(dr3Var.index) - 1;
                int i12 = dr3Var.index;
                if (i11 == 0) {
                    sparseIntArray.delete(i12);
                    er3Var.c.remove(dr3Var);
                    er3Var.a.add(dr3Var);
                    return;
                }
                sparseIntArray.put(i12, i11);
                return;
            case 23:
                Bitmap decodeFile = BitmapFactory.decodeFile((String) this.c);
                Canvas canvas = new Canvas(Bitmap.createBitmap(am.M(26.0f), am.M(26.0f), Bitmap.Config.ARGB_8888));
                Paint paint = new Paint(3);
                canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                float max = Math.max(createBitmap.getWidth() / decodeFile.getWidth(), createBitmap.getHeight() / decodeFile.getHeight());
                canvas.scale(max, max);
                canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2.0f, (-decodeFile.getHeight()) / 2.0f, paint);
                am.f3(new fg3((uv3) this.b, decodeFile, (byte) 24));
                return;
            case 24:
                ((uv3) this.b).setImage((Bitmap) this.c);
                return;
            case 25:
                Field field = EditTextBoldCursor.F1;
                ((EditTextBoldCursor) this.b).p0.draw((Canvas) this.c);
                return;
            case 26:
                EglRenderer.a((EglRenderer) this.b, (Runnable) this.c);
                return;
            case 27:
                EglRenderer.d((EglRenderer) this.b, (CountDownLatch) this.c);
                return;
            case 28:
                ey3 ey3Var = (ey3) this.b;
                hw1 hw1Var = ey3Var.a;
                adb adbVar = new adb(hw1Var.getParentActivity(), ey3Var.a, ca7.k1(((ca7) this.c).k), null, hw1Var.a0, hw1Var.getResourceProvider());
                boolean Y7 = hw1Var.Y7();
                adbVar.g0 = Y7;
                adbVar.h = Y7;
                hw1Var.showDialog(adbVar);
                return;
            default:
                ry3 ry3Var = (ry3) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                ty3 ty3Var = ry3Var.s;
                if (tLObject3 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject3;
                    kz3 kz3Var = ty3Var.r;
                    int i13 = kz3.y1;
                    li7.s1(kz3Var.a).k4(tL_contacts_resolvedPeer.users, false);
                    li7.s1(kz3Var.a).d4(tL_contacts_resolvedPeer.chats, false);
                    zk7.a0(kz3Var.a).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                }
                ry3Var.n = true;
                ry3Var.F();
                return;
        }
    }
}
