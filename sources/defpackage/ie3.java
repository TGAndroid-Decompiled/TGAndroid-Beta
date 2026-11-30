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
public final class ie3 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ie3(Object obj, Object obj2, byte b) {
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
                pe3 pe3Var = (pe3) ((pdd) this.c).b;
                try {
                    pe3Var.k(callable.call());
                    return;
                } catch (Exception e) {
                    pe3Var.l(e);
                    return;
                }
            case 1:
                ((gk3) this.b).d4((TLRPC.TL_attachMenuBot) this.c);
                return;
            case 2:
                gk3 gk3Var = (gk3) this.b;
                nx0[] nx0VarArr = (nx0[]) this.c;
                nx0 nx0Var = nx0VarArr[0];
                if (nx0Var != null) {
                    nx0Var.dismiss();
                    nx0VarArr[0] = null;
                }
                hl.e3(new dh3(gk3Var, (byte) 27), 300L);
                return;
            case 3:
                gk3 gk3Var2 = (gk3) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ef7 messagesController = gk3Var2.getMessagesController();
                if (gk3Var2.Y2 == 0 && gk3Var2.a3 == 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                messagesController.c(arrayList, i, -1, null, 0L);
                return;
            case 4:
                CharSequence charSequence = (CharSequence) this.c;
                gk3 gk3Var3 = ((oi3) this.b).a;
                gk3Var3.J2 = null;
                lia liaVar = gk3Var3.I2;
                if (liaVar != null && liaVar.h) {
                    liaVar.e(charSequence, false);
                    return;
                }
                return;
            case 5:
                e[] eVarArr = (e[]) this.c;
                ((cj3) this.b).b.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                    return;
                }
                eVarArr[0].finishFragment();
                return;
            case 6:
                ArrayList arrayList2 = (ArrayList) this.c;
                gk3 gk3Var4 = ((wj3) this.b).b;
                if (gk3Var4.H4(gk3Var4.f0[0]) && !gk3Var4.U1) {
                    z = true;
                } else {
                    z = false;
                }
                gk3Var4.T4(true, true);
                gk3Var4.H2();
                if (z && gk3Var4.T1 != null) {
                    HashSet hashSet = new HashSet();
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        hashSet.add(Long.valueOf(((TLRPC.Dialog) arrayList2.get(i2)).id));
                    }
                    boolean z3 = false;
                    for (int size = gk3Var4.T1.size() - 1; size >= 0; size--) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) gk3Var4.T1.get(size);
                        if (!(dialog instanceof TLRPC.TL_dialogFolder) && hashSet.contains(Long.valueOf(dialog.id)) && gk3Var4.G4(gk3Var4.f0[0], dialog)) {
                            gk3Var4.T1.remove(size);
                            z3 = true;
                        }
                    }
                    if (z3) {
                        gk3Var4.f0[0].b(false);
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    long j2 = ((TLRPC.Dialog) arrayList2.get(i3)).id;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (!gk3Var4.getMessagesController().v2(j2) && !gk3Var4.getMessagesController().C2(j2)) {
                        j = j2;
                    } else {
                        ef7 messagesController2 = gk3Var4.getMessagesController();
                        uh7 messagesStorage = messagesController2.getMessagesStorage();
                        j = j2;
                        messagesStorage.a.c(new ef2(messagesStorage, j, new hc7(messagesController2, j2), (byte) 5));
                    }
                    gk3Var4.getMessagesController().w3(j, 0L);
                    int i4 = dialog2.top_message;
                    gk3Var4.getMessagesController().r3(j, i4, i4, dialog2.last_message_date, false, 0L, 0, true, 0);
                }
                return;
            case 7:
                ((wj3) this.b).c((ke7) this.c);
                return;
            case 8:
                xk3 xk3Var = (xk3) this.b;
                TLObject tLObject = (TLObject) this.c;
                tk3 tk3Var = xk3Var.b;
                ArrayList arrayList3 = xk3Var.h;
                int i5 = xk3Var.a;
                if (tLObject instanceof TL_bots.popularAppBots) {
                    TL_bots.popularAppBots popularappbots = (TL_bots.popularAppBots) tLObject;
                    ef7.s1(i5).j4(popularappbots.users, false);
                    uh7.a0(i5).n1(popularappbots.users, null, false, true);
                    arrayList3.addAll(popularappbots.users);
                    String str = popularappbots.next_offset;
                    xk3Var.g = str;
                    if (str == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    xk3Var.e = z2;
                    long currentTimeMillis = System.currentTimeMillis();
                    xk3Var.f = currentTimeMillis;
                    if (!xk3Var.i) {
                        xk3Var.i = true;
                        String str2 = xk3Var.g;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        ArrayList arrayList4 = new ArrayList();
                        for (int i6 = 0; i6 < arrayList3.size(); i6 = rse.c(i6, 1, ((TLRPC.User) arrayList3.get(i6)).id, arrayList4)) {
                        }
                        uh7 a0 = uh7.a0(i5);
                        a0.a.c(new nc7(xk3Var, a0, arrayList4, currentTimeMillis, str3, (byte) 5));
                    }
                    xk3Var.c = false;
                    tk3Var.run();
                    return;
                }
                xk3Var.g = null;
                xk3Var.e = true;
                xk3Var.c = false;
                tk3Var.run();
                return;
            case 9:
                fm3 fm3Var = (fm3) this.b;
                View view = (View) this.c;
                fm3Var.n0 = false;
                fm3Var.p0 = null;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 10:
                z0a z0aVar = (z0a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i7 = z0aVar.t0;
                ArrayList arrayList5 = z0aVar.L;
                z0aVar.T = 0;
                if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeersEmpty) {
                    if (!arrayList5.isEmpty()) {
                        arrayList5.clear();
                        z0aVar.f();
                        return;
                    }
                    return;
                } else if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeers) {
                    TLRPC.TL_contacts_sponsoredPeers tL_contacts_sponsoredPeers = (TLRPC.TL_contacts_sponsoredPeers) tLObject2;
                    ef7.s1(i7).j4(tL_contacts_sponsoredPeers.users, true);
                    ef7.s1(i7).c4(tL_contacts_sponsoredPeers.chats, true);
                    arrayList5.addAll(tL_contacts_sponsoredPeers.peers);
                    z0aVar.f();
                    return;
                } else {
                    return;
                }
            case 11:
                z0a z0aVar2 = (z0a) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                z0aVar2.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    uh7.a0(z0aVar2.t0).b.executeFast(sb.toString()).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
            case 12:
                ((lm3) this.b).b((ArrayList) this.c);
                return;
            case 13:
                ((nm3) this.b).c(null, ((TLRPC.TL_composedMessageWithAI) this.c).result_text.text);
                return;
            case 14:
                fbb fbbVar = (fbb) this.c;
                an3[] an3VarArr = DictationAsr.a;
                if (!((boolean[]) this.b)[0]) {
                    fbbVar.a(null, null, true);
                    return;
                }
                return;
            case 15:
                zm3 zm3Var = (zm3) this.c;
                an3[] an3VarArr2 = DictationAsr.a;
                if (!((boolean[]) this.b)[0]) {
                    zm3Var.a(null, null, true);
                    return;
                }
                return;
            case 16:
                fn3 fn3Var = (fn3) this.b;
                ko3 ko3Var = (ko3) this.c;
                byte[] bArr = new byte[3200];
                while (!fn3Var.d) {
                    int read = fn3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            Log.d("Dictation", "audio read " + read);
                            return;
                        }
                        return;
                    }
                    fn3Var.a(read, bArr);
                    int i8 = read / 2;
                    double d = 0.0d;
                    for (int i9 = 0; i9 < i8; i9++) {
                        int i10 = i9 << 1;
                        double d2 = (short) ((bArr[i10] & 255) | (bArr[i10 + 1] << 8));
                        d += d2 * d2;
                    }
                    ko3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i8)))) * 20.0d) - 42.0d) / 30.0d)));
                }
                return;
            case 17:
                ((on3) this.b).c((om3) this.c);
                return;
            case 18:
                on3 on3Var = (on3) this.b;
                po3 po3Var = (po3) this.c;
                if (on3Var.G == po3Var && on3Var.r == 1) {
                    po3Var.l();
                    return;
                }
                return;
            case 19:
                ((df2) this.b).a((om3) this.c);
                return;
            case 20:
                hl.d3(new tl3((ux1) this.c, DictationLid.k((byte[]) this.b).length / 32, (byte) 2));
                return;
            case 21:
                Runnable runnable = (Runnable) this.c;
                if (!((po3) this.b).h) {
                    runnable.run();
                    return;
                }
                return;
            case 22:
                ip3 ip3Var = (ip3) this.b;
                hp3 hp3Var = (hp3) this.c;
                ip3Var.g--;
                SparseIntArray sparseIntArray = ip3Var.b;
                int i11 = sparseIntArray.get(hp3Var.index) - 1;
                int i12 = hp3Var.index;
                if (i11 == 0) {
                    sparseIntArray.delete(i12);
                    ip3Var.c.remove(hp3Var);
                    ip3Var.a.add(hp3Var);
                    return;
                }
                sparseIntArray.put(i12, i11);
                return;
            case 23:
                Bitmap decodeFile = BitmapFactory.decodeFile((String) this.c);
                Canvas canvas = new Canvas(Bitmap.createBitmap(hl.M(26.0f), hl.M(26.0f), Bitmap.Config.ARGB_8888));
                Paint paint = new Paint(3);
                canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                float max = Math.max(createBitmap.getWidth() / decodeFile.getWidth(), createBitmap.getHeight() / decodeFile.getHeight());
                canvas.scale(max, max);
                canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2.0f, (-decodeFile.getHeight()) / 2.0f, paint);
                hl.d3(new ie3((yt3) this.b, decodeFile, (byte) 24));
                return;
            case 24:
                ((yt3) this.b).setImage((Bitmap) this.c);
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
                fw3 fw3Var = (fw3) this.b;
                cv1 cv1Var = fw3Var.a;
                p8b p8bVar = new p8b(cv1Var.getParentActivity(), fw3Var.a, a77.j1(((a77) this.c).k), null, cv1Var.a0, cv1Var.getResourceProvider());
                boolean W7 = cv1Var.W7();
                p8bVar.i0 = W7;
                p8bVar.n = W7;
                cv1Var.showDialog(p8bVar);
                return;
            default:
                rw3 rw3Var = (rw3) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                tw3 tw3Var = rw3Var.s;
                if (tLObject3 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject3;
                    lx3 lx3Var = tw3Var.r;
                    int i13 = lx3.C1;
                    ef7.s1(lx3Var.a).j4(tL_contacts_resolvedPeer.users, false);
                    ef7.s1(lx3Var.a).c4(tL_contacts_resolvedPeer.chats, false);
                    uh7.a0(lx3Var.a).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                }
                rw3Var.n = true;
                rw3Var.F();
                return;
        }
    }
}
