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
                ((vj3) ((sa7) this.b).c).i.b((rme) this.c);
                return;
            case 1:
                Callable callable = (Callable) this.b;
                jk3 jk3Var = (jk3) ((hk3) this.c).b;
                try {
                    jk3Var.k(callable.call());
                    return;
                } catch (Exception e) {
                    jk3Var.l(e);
                    return;
                }
            case 2:
                ((zp3) this.b).m4((TLRPC.TL_attachMenuBot) this.c);
                return;
            case 3:
                zp3 zp3Var = (zp3) this.b;
                d01[] d01VarArr = (d01[]) this.c;
                d01 d01Var = d01VarArr[0];
                if (d01Var != null) {
                    d01Var.dismiss();
                    d01VarArr[0] = null;
                }
                an.i3(new zm3(zp3Var, (byte) 27), 300L);
                return;
            case 4:
                zp3 zp3Var2 = (zp3) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                kq7 messagesController = zp3Var2.getMessagesController();
                if (zp3Var2.b3 == 0 && zp3Var2.d3 == 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                messagesController.c(arrayList, i, -1, null, 0L);
                return;
            case 5:
                CharSequence charSequence = (CharSequence) this.c;
                zp3 zp3Var3 = ((io3) this.b).a;
                zp3Var3.M2 = null;
                kxa kxaVar = zp3Var3.L2;
                if (kxaVar != null && kxaVar.h) {
                    kxaVar.e(charSequence, false);
                    return;
                }
                return;
            case 6:
                e[] eVarArr = (e[]) this.c;
                ((wo3) this.b).b.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                    return;
                }
                eVarArr[0].finishFragment();
                return;
            case 7:
                ArrayList arrayList2 = (ArrayList) this.c;
                zp3 zp3Var4 = ((qp3) this.b).b;
                if (zp3Var4.Q4(zp3Var4.i0[0]) && !zp3Var4.X1) {
                    z = true;
                } else {
                    z = false;
                }
                zp3Var4.c5(true, true);
                zp3Var4.P2();
                if (z && zp3Var4.W1 != null) {
                    HashSet hashSet = new HashSet();
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        hashSet.add(Long.valueOf(((TLRPC.Dialog) arrayList2.get(i2)).id));
                    }
                    boolean z3 = false;
                    for (int size = zp3Var4.W1.size() - 1; size >= 0; size--) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) zp3Var4.W1.get(size);
                        if (!(dialog instanceof TLRPC.TL_dialogFolder) && hashSet.contains(Long.valueOf(dialog.id)) && zp3Var4.P4(zp3Var4.i0[0], dialog)) {
                            zp3Var4.W1.remove(size);
                            z3 = true;
                        }
                    }
                    if (z3) {
                        zp3Var4.i0[0].b(false);
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    long j2 = ((TLRPC.Dialog) arrayList2.get(i3)).id;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (!zp3Var4.getMessagesController().z2(j2) && !zp3Var4.getMessagesController().G2(j2)) {
                        j = j2;
                    } else {
                        kq7 messagesController2 = zp3Var4.getMessagesController();
                        at7 messagesStorage = messagesController2.getMessagesStorage();
                        j = j2;
                        messagesStorage.a.b(new zi2(messagesStorage, j, new nn7(messagesController2, j2), (byte) 5));
                    }
                    zp3Var4.getMessagesController().B3(j, 0L);
                    int i4 = dialog2.top_message;
                    zp3Var4.getMessagesController().w3(j, i4, i4, dialog2.last_message_date, false, 0L, 0, true, 0);
                }
                return;
            case 8:
                ((qp3) this.b).c((qp7) this.c);
                return;
            case 9:
                qq3 qq3Var = (qq3) this.b;
                TLObject tLObject = (TLObject) this.c;
                nq3 nq3Var = qq3Var.b;
                ArrayList arrayList3 = qq3Var.h;
                int i5 = qq3Var.a;
                if (tLObject instanceof lic) {
                    lic licVar = (lic) tLObject;
                    kq7.w1(i5).q4(licVar.users, false);
                    at7.b0(i5).r1(licVar.users, null, false, true);
                    arrayList3.addAll(licVar.users);
                    String str = licVar.next_offset;
                    qq3Var.g = str;
                    if (str == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    qq3Var.e = z2;
                    long currentTimeMillis = System.currentTimeMillis();
                    qq3Var.f = currentTimeMillis;
                    if (!qq3Var.i) {
                        qq3Var.i = true;
                        String str2 = qq3Var.g;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        ArrayList arrayList4 = new ArrayList();
                        for (int i6 = 0; i6 < arrayList3.size(); i6 = kuf.f(i6, 1, ((TLRPC.User) arrayList3.get(i6)).id, arrayList4)) {
                        }
                        at7 b0 = at7.b0(i5);
                        b0.a.b(new un7(qq3Var, b0, arrayList4, currentTimeMillis, str3, (byte) 5));
                    }
                    qq3Var.c = false;
                    nq3Var.run();
                    return;
                }
                qq3Var.g = null;
                qq3Var.e = true;
                qq3Var.c = false;
                nq3Var.run();
                return;
            case 10:
                yr3 yr3Var = (yr3) this.b;
                View view = (View) this.c;
                yr3Var.q0 = false;
                yr3Var.s0 = null;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 11:
                yr3 yr3Var2 = (yr3) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i7 = yr3Var2.w0;
                ArrayList arrayList5 = yr3Var2.O;
                yr3Var2.W = 0;
                if (tLObject2 instanceof ljc) {
                    if (!arrayList5.isEmpty()) {
                        arrayList5.clear();
                        yr3Var2.f();
                        return;
                    }
                    return;
                } else if (tLObject2 instanceof kjc) {
                    kjc kjcVar = (kjc) tLObject2;
                    kq7.w1(i7).q4(kjcVar.users, true);
                    kq7.w1(i7).j4(kjcVar.chats, true);
                    arrayList5.addAll(kjcVar.peers);
                    yr3Var2.f();
                    return;
                } else {
                    return;
                }
            case 12:
                dfa dfaVar = (dfa) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                dfaVar.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    at7.b0(dfaVar.w0).b.executeFast(sb.toString()).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
            case 13:
                ((es3) this.b).b((ArrayList) this.c);
                return;
            case 14:
                ((gs3) this.b).d(null, ((klc) this.c).result_text.text);
                return;
            case 15:
                sqb sqbVar = (sqb) this.c;
                ys3[] ys3VarArr = DictationAsr.a;
                if (!((boolean[]) this.b)[0]) {
                    sqbVar.a(null, null, true);
                    return;
                }
                return;
            case 16:
                xs3 xs3Var = (xs3) this.c;
                ys3[] ys3VarArr2 = DictationAsr.a;
                if (!((boolean[]) this.b)[0]) {
                    xs3Var.a(null, null, true);
                    return;
                }
                return;
            case 17:
                et3 et3Var = (et3) this.b;
                mu3 mu3Var = (mu3) this.c;
                byte[] bArr = new byte[3200];
                while (!et3Var.d) {
                    int read = et3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            mk4.b("Dictation: audio read " + read);
                            return;
                        }
                        return;
                    }
                    et3Var.a(read, bArr);
                    int i8 = read / 2;
                    double d = 0.0d;
                    for (int i9 = 0; i9 < i8; i9++) {
                        int i10 = i9 << 1;
                        double d2 = (short) ((bArr[i10] & 255) | (bArr[i10 + 1] << 8));
                        d += d2 * d2;
                    }
                    mu3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i8)))) * 20.0d) - 42.0d) / 30.0d)));
                }
                return;
            case 18:
                ((nt3) this.b).b((hs3) this.c);
                return;
            case 19:
                nt3 nt3Var = (nt3) this.b;
                ru3 ru3Var = (ru3) this.c;
                if (nt3Var.J == ru3Var && nt3Var.r == 1) {
                    ru3Var.o();
                    return;
                }
                return;
            case 20:
                ((yi2) this.b).a((hs3) this.c);
                return;
            case 21:
                an.h3(new f53((qhe) this.c, Math.min(DictationLid.k(DictationLid.c, (byte[]) this.b, false).length, 960000) / 32, (byte) 4));
                return;
            case 22:
                Runnable runnable = (Runnable) this.c;
                if (!((ru3) this.b).i) {
                    runnable.run();
                    return;
                }
                return;
            case 23:
                lv3 lv3Var = (lv3) this.b;
                kv3 kv3Var = (kv3) this.c;
                lv3Var.g--;
                SparseIntArray sparseIntArray = lv3Var.b;
                int i11 = sparseIntArray.get(kv3Var.index) - 1;
                int i12 = kv3Var.index;
                if (i11 == 0) {
                    sparseIntArray.delete(i12);
                    lv3Var.c.remove(kv3Var);
                    lv3Var.a.add(kv3Var);
                    return;
                }
                sparseIntArray.put(i12, i11);
                return;
            case 24:
                Bitmap decodeFile = BitmapFactory.decodeFile((String) this.c);
                Canvas canvas = new Canvas(Bitmap.createBitmap(an.M(26.0f), an.M(26.0f), Bitmap.Config.ARGB_8888));
                Paint paint = new Paint(3);
                canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                float max = Math.max(createBitmap.getWidth() / decodeFile.getWidth(), createBitmap.getHeight() / decodeFile.getHeight());
                canvas.scale(max, max);
                canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2.0f, (-decodeFile.getHeight()) / 2.0f, paint);
                an.h3(new uj3((a04) this.b, decodeFile, (byte) 25));
                return;
            case 25:
                ((a04) this.b).setImage((Bitmap) this.c);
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
                t24 t24Var = (t24) this.b;
                rx1 rx1Var = t24Var.a;
                bob bobVar = new bob(rx1Var.getParentActivity(), t24Var.a, vh7.n1(((vh7) this.c).k), null, rx1Var.e0, rx1Var.getResourceProvider());
                boolean g8 = rx1Var.g8();
                bobVar.j0 = g8;
                bobVar.h = g8;
                rx1Var.showDialog(bobVar);
                return;
        }
    }
}
