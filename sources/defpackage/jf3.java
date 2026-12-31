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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.webrtc.EglRenderer;
public final class jf3 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public jf3(Object obj, Object obj2, byte b) {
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
                ((kf3) ((e17) this.b).c).i.e((dpf) this.c);
                return;
            case 1:
                Callable callable = (Callable) this.b;
                xf3 xf3Var = (xf3) ((b93) this.c).a;
                try {
                    xf3Var.k(callable.call());
                    return;
                } catch (Exception e) {
                    xf3Var.l(e);
                    return;
                }
            case 2:
                ((jl3) this.b).m4((mkb) this.c);
                return;
            case 3:
                jl3 jl3Var = (jl3) this.b;
                sy0[] sy0VarArr = (sy0[]) this.c;
                sy0 sy0Var = sy0VarArr[0];
                if (sy0Var != null) {
                    sy0Var.dismiss();
                    sy0VarArr[0] = null;
                }
                pm.i3(new li3(jl3Var, (byte) 27), 300L);
                return;
            case 4:
                jl3 jl3Var2 = (jl3) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                gg7 messagesController = jl3Var2.getMessagesController();
                if (jl3Var2.b3 == 0 && jl3Var2.d3 == 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                messagesController.c(arrayList, i, -1, null, 0L);
                return;
            case 5:
                CharSequence charSequence = (CharSequence) this.c;
                jl3 jl3Var3 = ((vj3) this.b).a;
                jl3Var3.M2 = null;
                jia jiaVar = jl3Var3.L2;
                if (jiaVar != null && jiaVar.h) {
                    jiaVar.e(charSequence, false);
                    return;
                }
                return;
            case 6:
                e[] eVarArr = (e[]) this.c;
                ((jk3) this.b).b.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                    return;
                }
                eVarArr[0].finishFragment();
                return;
            case 7:
                ArrayList arrayList2 = (ArrayList) this.c;
                jl3 jl3Var4 = (jl3) ((uh2) this.b).c;
                if (jl3Var4.Q4(jl3Var4.i0[0]) && !jl3Var4.X1) {
                    z = true;
                } else {
                    z = false;
                }
                jl3Var4.c5(true, true);
                jl3Var4.P2();
                if (z && jl3Var4.W1 != null) {
                    HashSet hashSet = new HashSet();
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        hashSet.add(Long.valueOf(((qub) arrayList2.get(i2)).id));
                    }
                    boolean z3 = false;
                    for (int size = jl3Var4.W1.size() - 1; size >= 0; size--) {
                        qub qubVar = (qub) jl3Var4.W1.get(size);
                        if (!(qubVar instanceof gvb) && hashSet.contains(Long.valueOf(qubVar.id)) && jl3Var4.P4(jl3Var4.i0[0], qubVar)) {
                            jl3Var4.W1.remove(size);
                            z3 = true;
                        }
                    }
                    if (z3) {
                        jl3Var4.i0[0].b(false);
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    long j2 = ((qub) arrayList2.get(i3)).id;
                    qub qubVar2 = (qub) arrayList2.get(i3);
                    if (!jl3Var4.getMessagesController().z2(j2) && !jl3Var4.getMessagesController().G2(j2)) {
                        j = j2;
                    } else {
                        gg7 messagesController2 = jl3Var4.getMessagesController();
                        wi7 messagesStorage = messagesController2.getMessagesStorage();
                        j = j2;
                        messagesStorage.a.b(new bf2(messagesStorage, j, new id7(messagesController2, j2), (byte) 5));
                    }
                    jl3Var4.getMessagesController().z3(j, 0L);
                    int i4 = qubVar2.top_message;
                    jl3Var4.getMessagesController().u3(j, i4, i4, qubVar2.last_message_date, false, 0L, 0, true, 0);
                }
                return;
            case 8:
                ((uh2) this.b).r0((mf7) this.c);
                return;
            case 9:
                am3 am3Var = (am3) this.b;
                TLObject tLObject = (TLObject) this.c;
                xl3 xl3Var = am3Var.b;
                ArrayList arrayList3 = am3Var.h;
                int i5 = am3Var.a;
                if (tLObject instanceof dhd) {
                    dhd dhdVar = (dhd) tLObject;
                    gg7.w1(i5).o4(dhdVar.users, false);
                    wi7.c0(i5).s1(dhdVar.users, null, false, true);
                    arrayList3.addAll(dhdVar.users);
                    String str = dhdVar.next_offset;
                    am3Var.g = str;
                    if (str == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    am3Var.e = z2;
                    long currentTimeMillis = System.currentTimeMillis();
                    am3Var.f = currentTimeMillis;
                    if (!am3Var.i) {
                        am3Var.i = true;
                        String str2 = am3Var.g;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        ArrayList arrayList4 = new ArrayList();
                        for (int i6 = 0; i6 < arrayList3.size(); i6 = emg.f(i6, 1, ((s8d) arrayList3.get(i6)).id, arrayList4)) {
                        }
                        wi7 c0 = wi7.c0(i5);
                        c0.a.b(new fd7(am3Var, c0, arrayList4, currentTimeMillis, str3, (byte) 5));
                    }
                    am3Var.c = false;
                    xl3Var.run();
                    return;
                }
                am3Var.g = null;
                am3Var.e = true;
                am3Var.c = false;
                xl3Var.run();
                return;
            case 10:
                in3 in3Var = (in3) this.b;
                View view = (View) this.c;
                in3Var.q0 = false;
                in3Var.s0 = null;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 11:
                in3 in3Var2 = (in3) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i7 = in3Var2.w0;
                ArrayList arrayList5 = in3Var2.O;
                in3Var2.W = 0;
                if (tLObject2 instanceof kid) {
                    if (!arrayList5.isEmpty()) {
                        arrayList5.clear();
                        in3Var2.f();
                        return;
                    }
                    return;
                } else if (tLObject2 instanceof jid) {
                    jid jidVar = (jid) tLObject2;
                    gg7.w1(i7).o4(jidVar.users, true);
                    gg7.w1(i7).h4(jidVar.chats, true);
                    arrayList5.addAll(jidVar.peers);
                    in3Var2.f();
                    return;
                } else {
                    return;
                }
            case 12:
                e1a e1aVar = (e1a) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                e1aVar.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    wi7.c0(e1aVar.w0).b.executeFast(sb.toString()).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
            case 13:
                ((on3) this.b).b((ArrayList) this.c);
                return;
            case 14:
                ((qn3) this.b).f(null, ((zld) this.c).result_text.text);
                return;
            case 15:
                x9b x9bVar = (x9b) this.c;
                io3[] io3VarArr = DictationAsr.a;
                if (!((boolean[]) this.b)[0]) {
                    x9bVar.a(null, null, true);
                    return;
                }
                return;
            case 16:
                ho3 ho3Var = (ho3) this.c;
                io3[] io3VarArr2 = DictationAsr.a;
                if (!((boolean[]) this.b)[0]) {
                    ho3Var.a(null, null, true);
                    return;
                }
                return;
            case 17:
                oo3 oo3Var = (oo3) this.b;
                wp3 wp3Var = (wp3) this.c;
                byte[] bArr = new byte[3200];
                while (!oo3Var.d) {
                    int read = oo3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            qe4.b("Dictation: audio read " + read);
                            return;
                        }
                        return;
                    }
                    oo3Var.a(read, bArr);
                    int i8 = read / 2;
                    double d = 0.0d;
                    for (int i9 = 0; i9 < i8; i9++) {
                        int i10 = i9 << 1;
                        double d2 = (short) ((bArr[i10] & 255) | (bArr[i10 + 1] << 8));
                        d += d2 * d2;
                    }
                    wp3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i8)))) * 20.0d) - 42.0d) / 30.0d)));
                }
                return;
            case 18:
                ((xo3) this.b).c((rn3) this.c);
                return;
            case 19:
                xo3 xo3Var = (xo3) this.b;
                bq3 bq3Var = (bq3) this.c;
                if (xo3Var.J == bq3Var && xo3Var.r == 1) {
                    bq3Var.o();
                    return;
                }
                return;
            case 20:
                ((af2) this.b).a((rn3) this.c);
                return;
            case 21:
                pm.h3(new w03((yjf) this.c, Math.min(DictationLid.k(DictationLid.c, (byte[]) this.b, false).length, 960000) / 32, (byte) 4));
                return;
            case 22:
                Runnable runnable = (Runnable) this.c;
                if (!((bq3) this.b).i) {
                    runnable.run();
                    return;
                }
                return;
            case 23:
                vq3 vq3Var = (vq3) this.b;
                uq3 uq3Var = (uq3) this.c;
                vq3Var.g--;
                SparseIntArray sparseIntArray = vq3Var.b;
                int i11 = sparseIntArray.get(uq3Var.index) - 1;
                int i12 = uq3Var.index;
                if (i11 == 0) {
                    sparseIntArray.delete(i12);
                    vq3Var.c.remove(uq3Var);
                    vq3Var.a.add(uq3Var);
                    return;
                }
                sparseIntArray.put(i12, i11);
                return;
            case 24:
                Bitmap decodeFile = BitmapFactory.decodeFile((String) this.c);
                Canvas canvas = new Canvas(Bitmap.createBitmap(pm.M(26.0f), pm.M(26.0f), Bitmap.Config.ARGB_8888));
                Paint paint = new Paint(3);
                canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                float max = Math.max(createBitmap.getWidth() / decodeFile.getWidth(), createBitmap.getHeight() / decodeFile.getHeight());
                canvas.scale(max, max);
                canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2.0f, (-decodeFile.getHeight()) / 2.0f, paint);
                pm.h3(new jf3((kv3) this.b, decodeFile, (byte) 25));
                return;
            case 25:
                ((kv3) this.b).setImage((Bitmap) this.c);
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
                by3 by3Var = (by3) this.b;
                wu1 wu1Var = by3Var.a;
                l7b l7bVar = new l7b(wu1Var.getParentActivity(), by3Var.a, z77.n1(((z77) this.c).k), null, wu1Var.e0, wu1Var.getResourceProvider());
                boolean g8 = wu1Var.g8();
                l7bVar.j0 = g8;
                l7bVar.h = g8;
                wu1Var.showDialog(l7bVar);
                return;
        }
    }
}
