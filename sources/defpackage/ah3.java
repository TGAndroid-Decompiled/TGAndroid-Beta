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
public final class ah3 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ah3(Object obj, Object obj2, byte b) {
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
                ((bh3) ((gj2) this.b).c).i.e((ahf) this.c);
                return;
            case 1:
                Callable callable = (Callable) this.b;
                oh3 oh3Var = (oh3) ((be3) this.c).b;
                try {
                    oh3Var.k(callable.call());
                    return;
                } catch (Exception e) {
                    oh3Var.l(e);
                    return;
                }
            case 2:
                ((an3) this.b).m4((wrb) this.c);
                return;
            case 3:
                an3 an3Var = (an3) this.b;
                dz0[] dz0VarArr = (dz0[]) this.c;
                dz0 dz0Var = dz0VarArr[0];
                if (dz0Var != null) {
                    dz0Var.dismiss();
                    dz0VarArr[0] = null;
                }
                nm.i3(new ck3(an3Var, (byte) 27), 300L);
                return;
            case 4:
                an3 an3Var2 = (an3) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                mk7 messagesController = an3Var2.getMessagesController();
                if (an3Var2.b3 == 0 && an3Var2.d3 == 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                messagesController.c(arrayList, i, -1, null, 0L);
                return;
            case 5:
                CharSequence charSequence = (CharSequence) this.c;
                an3 an3Var3 = ((ll3) this.b).a;
                an3Var3.M2 = null;
                voa voaVar = an3Var3.L2;
                if (voaVar != null && voaVar.h) {
                    voaVar.e(charSequence, false);
                    return;
                }
                return;
            case 6:
                e[] eVarArr = (e[]) this.c;
                ((zl3) this.b).b.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                    return;
                }
                eVarArr[0].finishFragment();
                return;
            case 7:
                ArrayList arrayList2 = (ArrayList) this.c;
                an3 an3Var4 = ((rm3) this.b).b;
                if (an3Var4.Q4(an3Var4.i0[0]) && !an3Var4.X1) {
                    z = true;
                } else {
                    z = false;
                }
                an3Var4.c5(true, true);
                an3Var4.P2();
                if (z && an3Var4.W1 != null) {
                    HashSet hashSet = new HashSet();
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        hashSet.add(Long.valueOf(((g0c) arrayList2.get(i2)).id));
                    }
                    boolean z3 = false;
                    for (int size = an3Var4.W1.size() - 1; size >= 0; size--) {
                        g0c g0cVar = (g0c) an3Var4.W1.get(size);
                        if (!(g0cVar instanceof s0c) && hashSet.contains(Long.valueOf(g0cVar.id)) && an3Var4.P4(an3Var4.i0[0], g0cVar)) {
                            an3Var4.W1.remove(size);
                            z3 = true;
                        }
                    }
                    if (z3) {
                        an3Var4.i0[0].b(false);
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    long j2 = ((g0c) arrayList2.get(i3)).id;
                    g0c g0cVar2 = (g0c) arrayList2.get(i3);
                    if (!an3Var4.getMessagesController().z2(j2) && !an3Var4.getMessagesController().G2(j2)) {
                        j = j2;
                    } else {
                        mk7 messagesController2 = an3Var4.getMessagesController();
                        cn7 messagesStorage = messagesController2.getMessagesStorage();
                        j = j2;
                        messagesStorage.a.b(new og2(messagesStorage, j, new ih7(messagesController2, j2), (byte) 5));
                    }
                    an3Var4.getMessagesController().z3(j, 0L);
                    int i4 = g0cVar2.top_message;
                    an3Var4.getMessagesController().u3(j, i4, i4, g0cVar2.last_message_date, false, 0L, 0, true, 0);
                }
                return;
            case 8:
                ((rm3) this.b).b((sj7) this.c);
                return;
            case 9:
                rn3 rn3Var = (rn3) this.b;
                TLObject tLObject = (TLObject) this.c;
                on3 on3Var = rn3Var.b;
                ArrayList arrayList3 = rn3Var.h;
                int i5 = rn3Var.a;
                if (tLObject instanceof b9d) {
                    b9d b9dVar = (b9d) tLObject;
                    mk7.w1(i5).o4(b9dVar.users, false);
                    cn7.c0(i5).s1(b9dVar.users, null, false, true);
                    arrayList3.addAll(b9dVar.users);
                    String str = b9dVar.next_offset;
                    rn3Var.g = str;
                    if (str == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    rn3Var.e = z2;
                    long currentTimeMillis = System.currentTimeMillis();
                    rn3Var.f = currentTimeMillis;
                    if (!rn3Var.i) {
                        rn3Var.i = true;
                        String str2 = rn3Var.g;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        ArrayList arrayList4 = new ArrayList();
                        for (int i6 = 0; i6 < arrayList3.size(); i6 = zkg.f(i6, 1, ((k2d) arrayList3.get(i6)).id, arrayList4)) {
                        }
                        cn7 c0 = cn7.c0(i5);
                        c0.a.b(new sh7(rn3Var, c0, arrayList4, currentTimeMillis, str3, (byte) 5));
                    }
                    rn3Var.c = false;
                    on3Var.run();
                    return;
                }
                rn3Var.g = null;
                rn3Var.e = true;
                rn3Var.c = false;
                on3Var.run();
                return;
            case 10:
                yo3 yo3Var = (yo3) this.b;
                View view = (View) this.c;
                yo3Var.q0 = false;
                yo3Var.s0 = null;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 11:
                e7a e7aVar = (e7a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i7 = e7aVar.w0;
                ArrayList arrayList5 = e7aVar.O;
                e7aVar.W = 0;
                if (tLObject2 instanceof iad) {
                    if (!arrayList5.isEmpty()) {
                        arrayList5.clear();
                        e7aVar.f();
                        return;
                    }
                    return;
                } else if (tLObject2 instanceof had) {
                    had hadVar = (had) tLObject2;
                    mk7.w1(i7).o4(hadVar.users, true);
                    mk7.w1(i7).h4(hadVar.chats, true);
                    arrayList5.addAll(hadVar.peers);
                    e7aVar.f();
                    return;
                } else {
                    return;
                }
            case 12:
                e7a e7aVar2 = (e7a) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                e7aVar2.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    cn7.c0(e7aVar2.w0).b.executeFast(sb.toString()).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
            case 13:
                ((ep3) this.b).b((ArrayList) this.c);
                return;
            case 14:
                ((gp3) this.b).d(null, ((sdd) this.c).result_text.text);
                return;
            case 15:
                bhb bhbVar = (bhb) this.c;
                yp3[] yp3VarArr = DictationAsr.a;
                if (!((boolean[]) this.b)[0]) {
                    bhbVar.a(null, null, true);
                    return;
                }
                return;
            case 16:
                xp3 xp3Var = (xp3) this.c;
                yp3[] yp3VarArr2 = DictationAsr.a;
                if (!((boolean[]) this.b)[0]) {
                    xp3Var.a(null, null, true);
                    return;
                }
                return;
            case 17:
                eq3 eq3Var = (eq3) this.b;
                mr3 mr3Var = (mr3) this.c;
                byte[] bArr = new byte[3200];
                while (!eq3Var.d) {
                    int read = eq3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            ug4.b("Dictation: audio read " + read);
                            return;
                        }
                        return;
                    }
                    eq3Var.a(read, bArr);
                    int i8 = read / 2;
                    double d = 0.0d;
                    for (int i9 = 0; i9 < i8; i9++) {
                        int i10 = i9 << 1;
                        double d2 = (short) ((bArr[i10] & 255) | (bArr[i10 + 1] << 8));
                        d += d2 * d2;
                    }
                    mr3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i8)))) * 20.0d) - 42.0d) / 30.0d)));
                }
                return;
            case 18:
                ((nq3) this.b).b((hp3) this.c);
                return;
            case 19:
                nq3 nq3Var = (nq3) this.b;
                rr3 rr3Var = (rr3) this.c;
                if (nq3Var.J == rr3Var && nq3Var.r == 1) {
                    rr3Var.o();
                    return;
                }
                return;
            case 20:
                ((ng2) this.b).a((hp3) this.c);
                return;
            case 21:
                nm.h3(new l23((ubf) this.c, Math.min(DictationLid.k(DictationLid.c, (byte[]) this.b, false).length, 960000) / 32, (byte) 4));
                return;
            case 22:
                Runnable runnable = (Runnable) this.c;
                if (!((rr3) this.b).i) {
                    runnable.run();
                    return;
                }
                return;
            case 23:
                ls3 ls3Var = (ls3) this.b;
                ks3 ks3Var = (ks3) this.c;
                ls3Var.g--;
                SparseIntArray sparseIntArray = ls3Var.b;
                int i11 = sparseIntArray.get(ks3Var.index) - 1;
                int i12 = ks3Var.index;
                if (i11 == 0) {
                    sparseIntArray.delete(i12);
                    ls3Var.c.remove(ks3Var);
                    ls3Var.a.add(ks3Var);
                    return;
                }
                sparseIntArray.put(i12, i11);
                return;
            case 24:
                Bitmap decodeFile = BitmapFactory.decodeFile((String) this.c);
                Canvas canvas = new Canvas(Bitmap.createBitmap(nm.M(26.0f), nm.M(26.0f), Bitmap.Config.ARGB_8888));
                Paint paint = new Paint(3);
                canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                float max = Math.max(createBitmap.getWidth() / decodeFile.getWidth(), createBitmap.getHeight() / decodeFile.getHeight());
                canvas.scale(max, max);
                canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2.0f, (-decodeFile.getHeight()) / 2.0f, paint);
                nm.h3(new ah3((ax3) this.b, decodeFile, (byte) 25));
                return;
            case 25:
                ((ax3) this.b).setImage((Bitmap) this.c);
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
                sz3 sz3Var = (sz3) this.b;
                yv1 yv1Var = sz3Var.a;
                meb mebVar = new meb(yv1Var.getParentActivity(), sz3Var.a, dc7.o1(((dc7) this.c).k), null, yv1Var.e0, yv1Var.getResourceProvider());
                boolean g8 = yv1Var.g8();
                mebVar.j0 = g8;
                mebVar.h = g8;
                yv1Var.showDialog(mebVar);
                return;
        }
    }
}
