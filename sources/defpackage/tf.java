package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class tf implements Runnable {
    public final byte a;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public tf(int i, long j, dz0 dz0Var, qxb qxbVar, wie wieVar, Context context) {
        this.a = (byte) 1;
        this.b = i;
        this.e = context;
        this.c = j;
        this.f = qxbVar;
        this.d = dz0Var;
        this.h = wieVar;
    }

    @Override
    public final void run() {
        Integer num;
        Integer num2;
        Vector vector;
        int i;
        String a0;
        int i2;
        a1c a1cVar = null;
        r6 = null;
        tub tubVar = null;
        switch (this.a) {
            case 0:
                TLObject tLObject = (TLObject) this.e;
                int i3 = this.b;
                v61 v61Var = (v61) this.f;
                dz0 dz0Var = (dz0) this.d;
                long j = this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.h;
                if (tLObject instanceof ezc) {
                    ezc ezcVar = (ezc) tLObject;
                    gj7.w1(i3).q4(ezcVar.users, false);
                    gj7.w1(i3).j4(ezcVar.chats, false);
                    ArrayList z0 = gj7.z0(ezcVar, hvc.class);
                    int size = z0.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = z0.get(i4);
                        i4++;
                        a1cVar = ((hvc) obj).call;
                    }
                    Utilities.d.b(new gg(i3, ezcVar, (byte) 0));
                    if (a1cVar != null && LaunchActivity.N1 != null) {
                        dz0Var.dismiss();
                        vfa.B(i3).q0(tfa.a(j, a1cVar.invite_link));
                        e T = LaunchActivity.T();
                        if (T != null) {
                            if (T instanceof yv1) {
                                yv1 yv1Var = (yv1) T;
                                if (yv1Var.a() == j && yv1Var.k4 == 0) {
                                    return;
                                }
                            }
                            T.presentFragment(yv1.ra(j));
                            return;
                        }
                        return;
                    }
                    v61Var.setLoading(false);
                    return;
                } else if (tLObject instanceof ogd) {
                    ogd ogdVar = (ogd) tLObject;
                    gj7.w1(i3).q4(ogdVar.users, false);
                    gj7.w1(i3).j4(ogdVar.chats, false);
                    if (LaunchActivity.N1 == null) {
                        v61Var.setLoading(false);
                        return;
                    }
                    ?? tLObject2 = new TLObject();
                    a1c a1cVar2 = ogdVar.call;
                    tLObject2.id = a1cVar2.id;
                    tLObject2.access_hash = a1cVar2.access_hash;
                    dz0Var.dismiss();
                    yhf.g(LaunchActivity.N1, i3, tLObject2, false, ogdVar.call, null);
                    vfa.B(i3).q0(tfa.a(j, ogdVar.call.invite_link));
                    return;
                } else if (tL_error != null) {
                    vs8.v(dz0Var.H, null, tL_error, false);
                    return;
                } else {
                    return;
                }
            case 1:
                int i5 = this.b;
                Context context = (Context) this.e;
                long j2 = this.c;
                qxb qxbVar = (qxb) this.f;
                bv0.g(i5).f(context, j2, qxbVar.bot_id, new nh1(i5, j2, (dz0) this.d, qxbVar, (wie) this.h, context));
                return;
            case 2:
                final ec7 ec7Var = (ec7) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                TLObject tLObject3 = (TLObject) this.e;
                long j3 = this.c;
                final int i6 = this.b;
                tub tubVar2 = (tub) this.d;
                Integer num3 = 0;
                if (tL_error2 == null && (tLObject3 instanceof Vector)) {
                    Vector vector2 = (Vector) tLObject3;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    final HashMap hashMap = new HashMap();
                    final ArrayList arrayList3 = new ArrayList();
                    int size2 = vector2.objects.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = vector2.objects.get(i7);
                        if (obj2 instanceof elc) {
                            elc elcVar = (elc) obj2;
                            int i8 = elcVar.date;
                            num = num3;
                            long j4 = elcVar.user_id;
                            Long valueOf = Long.valueOf(j4);
                            if (j3 != j4) {
                                gj7.w1(i6).b2(valueOf);
                                arrayList3.add(new Pair(valueOf, Integer.valueOf(i8)));
                                arrayList.add(valueOf);
                            }
                        } else {
                            num = num3;
                            if (obj2 instanceof Long) {
                                Long l = (Long) obj2;
                                if (j3 != l.longValue()) {
                                    if (l.longValue() > 0) {
                                        gj7.w1(i6).b2(l);
                                        num2 = num;
                                        arrayList3.add(new Pair(l, num2));
                                        arrayList.add(l);
                                        vector = vector2;
                                        i = i7;
                                        i7 = i + 1;
                                        vector2 = vector;
                                        num3 = num2;
                                    } else {
                                        num2 = num;
                                        vector = vector2;
                                        i = i7;
                                        gj7.w1(i6).O0(Long.valueOf(-l.longValue()));
                                        arrayList3.add(new Pair(l, num2));
                                        arrayList2.add(l);
                                        i7 = i + 1;
                                        vector2 = vector;
                                        num3 = num2;
                                    }
                                }
                            }
                        }
                        num2 = num;
                        vector = vector2;
                        i = i7;
                        i7 = i + 1;
                        vector2 = vector;
                        num3 = num2;
                    }
                    if (arrayList.isEmpty()) {
                        for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                            Pair pair = (Pair) arrayList3.get(i9);
                            ec7Var.a.add((Long) pair.first);
                            ec7Var.b.add((Integer) pair.second);
                            ec7Var.c.add((TLObject) hashMap.get(pair.first));
                        }
                        ec7Var.b();
                        return;
                    } else if (pe2.T(tubVar2)) {
                        ?? tLMethod = new TLMethod();
                        tLMethod.limit = gj7.w1(i6).r4.d1.f();
                        tLMethod.offset = 0;
                        tLMethod.filter = new oub((byte) 3);
                        tLMethod.channel = gj7.w1(i6).j1(tubVar2.id);
                        ConnectionsManager.getInstance(i6).sendRequest(tLMethod, new RequestDelegate() {
                            @Override
                            public final void run(final TLObject tLObject4, TLRPC.TL_error tL_error3) {
                                switch (r5) {
                                    case 0:
                                        final ec7 ec7Var2 = ec7Var;
                                        final int i10 = i6;
                                        final HashMap hashMap2 = hashMap;
                                        final ArrayList arrayList4 = arrayList3;
                                        nm.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r6;
                                                int i11 = 0;
                                                ArrayList arrayList5 = arrayList4;
                                                HashMap hashMap3 = hashMap2;
                                                int i12 = i10;
                                                TLObject tLObject5 = tLObject4;
                                                ec7 ec7Var3 = ec7Var2;
                                                switch (b) {
                                                    case 0:
                                                        if (tLObject5 != null) {
                                                            m6d m6dVar = (m6d) tLObject5;
                                                            for (int i13 = 0; i13 < m6dVar.users.size(); i13++) {
                                                                qzc qzcVar = m6dVar.users.get(i13);
                                                                gj7.w1(i12).p4(qzcVar, false, false);
                                                                hashMap3.put(Long.valueOf(qzcVar.id), qzcVar);
                                                            }
                                                            while (i11 < arrayList5.size()) {
                                                                Pair pair2 = (Pair) arrayList5.get(i11);
                                                                ec7Var3.a.add((Long) pair2.first);
                                                                ec7Var3.b.add((Integer) pair2.second);
                                                                ec7Var3.c.add((TLObject) hashMap3.get(pair2.first));
                                                                i11++;
                                                            }
                                                        }
                                                        ec7Var3.b();
                                                        return;
                                                    default:
                                                        if (tLObject5 != null) {
                                                            pad padVar = (pad) tLObject5;
                                                            for (int i14 = 0; i14 < padVar.users.size(); i14++) {
                                                                qzc qzcVar2 = padVar.users.get(i14);
                                                                gj7.w1(i12).p4(qzcVar2, false, false);
                                                                hashMap3.put(Long.valueOf(qzcVar2.id), qzcVar2);
                                                            }
                                                            while (i11 < arrayList5.size()) {
                                                                Pair pair3 = (Pair) arrayList5.get(i11);
                                                                ec7Var3.a.add((Long) pair3.first);
                                                                ec7Var3.b.add((Integer) pair3.second);
                                                                ec7Var3.c.add((TLObject) hashMap3.get(pair3.first));
                                                                i11++;
                                                            }
                                                        }
                                                        ec7Var3.b();
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        final ec7 ec7Var3 = ec7Var;
                                        final int i11 = i6;
                                        final HashMap hashMap3 = hashMap;
                                        final ArrayList arrayList5 = arrayList3;
                                        nm.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r6;
                                                int i112 = 0;
                                                ArrayList arrayList52 = arrayList5;
                                                HashMap hashMap32 = hashMap3;
                                                int i12 = i11;
                                                TLObject tLObject5 = tLObject4;
                                                ec7 ec7Var32 = ec7Var3;
                                                switch (b) {
                                                    case 0:
                                                        if (tLObject5 != null) {
                                                            m6d m6dVar = (m6d) tLObject5;
                                                            for (int i13 = 0; i13 < m6dVar.users.size(); i13++) {
                                                                qzc qzcVar = m6dVar.users.get(i13);
                                                                gj7.w1(i12).p4(qzcVar, false, false);
                                                                hashMap32.put(Long.valueOf(qzcVar.id), qzcVar);
                                                            }
                                                            while (i112 < arrayList52.size()) {
                                                                Pair pair2 = (Pair) arrayList52.get(i112);
                                                                ec7Var32.a.add((Long) pair2.first);
                                                                ec7Var32.b.add((Integer) pair2.second);
                                                                ec7Var32.c.add((TLObject) hashMap32.get(pair2.first));
                                                                i112++;
                                                            }
                                                        }
                                                        ec7Var32.b();
                                                        return;
                                                    default:
                                                        if (tLObject5 != null) {
                                                            pad padVar = (pad) tLObject5;
                                                            for (int i14 = 0; i14 < padVar.users.size(); i14++) {
                                                                qzc qzcVar2 = padVar.users.get(i14);
                                                                gj7.w1(i12).p4(qzcVar2, false, false);
                                                                hashMap32.put(Long.valueOf(qzcVar2.id), qzcVar2);
                                                            }
                                                            while (i112 < arrayList52.size()) {
                                                                Pair pair3 = (Pair) arrayList52.get(i112);
                                                                ec7Var32.a.add((Long) pair3.first);
                                                                ec7Var32.b.add((Integer) pair3.second);
                                                                ec7Var32.c.add((TLObject) hashMap32.get(pair3.first));
                                                                i112++;
                                                            }
                                                        }
                                                        ec7Var32.b();
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.chat_id = tubVar2.id;
                        ConnectionsManager.getInstance(i6).sendRequest(tLMethod2, new RequestDelegate() {
                            @Override
                            public final void run(final TLObject tLObject4, TLRPC.TL_error tL_error3) {
                                switch (r5) {
                                    case 0:
                                        final ec7 ec7Var2 = ec7Var;
                                        final int i10 = i6;
                                        final HashMap hashMap2 = hashMap;
                                        final ArrayList arrayList4 = arrayList3;
                                        nm.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r6;
                                                int i112 = 0;
                                                ArrayList arrayList52 = arrayList4;
                                                HashMap hashMap32 = hashMap2;
                                                int i12 = i10;
                                                TLObject tLObject5 = tLObject4;
                                                ec7 ec7Var32 = ec7Var2;
                                                switch (b) {
                                                    case 0:
                                                        if (tLObject5 != null) {
                                                            m6d m6dVar = (m6d) tLObject5;
                                                            for (int i13 = 0; i13 < m6dVar.users.size(); i13++) {
                                                                qzc qzcVar = m6dVar.users.get(i13);
                                                                gj7.w1(i12).p4(qzcVar, false, false);
                                                                hashMap32.put(Long.valueOf(qzcVar.id), qzcVar);
                                                            }
                                                            while (i112 < arrayList52.size()) {
                                                                Pair pair2 = (Pair) arrayList52.get(i112);
                                                                ec7Var32.a.add((Long) pair2.first);
                                                                ec7Var32.b.add((Integer) pair2.second);
                                                                ec7Var32.c.add((TLObject) hashMap32.get(pair2.first));
                                                                i112++;
                                                            }
                                                        }
                                                        ec7Var32.b();
                                                        return;
                                                    default:
                                                        if (tLObject5 != null) {
                                                            pad padVar = (pad) tLObject5;
                                                            for (int i14 = 0; i14 < padVar.users.size(); i14++) {
                                                                qzc qzcVar2 = padVar.users.get(i14);
                                                                gj7.w1(i12).p4(qzcVar2, false, false);
                                                                hashMap32.put(Long.valueOf(qzcVar2.id), qzcVar2);
                                                            }
                                                            while (i112 < arrayList52.size()) {
                                                                Pair pair3 = (Pair) arrayList52.get(i112);
                                                                ec7Var32.a.add((Long) pair3.first);
                                                                ec7Var32.b.add((Integer) pair3.second);
                                                                ec7Var32.c.add((TLObject) hashMap32.get(pair3.first));
                                                                i112++;
                                                            }
                                                        }
                                                        ec7Var32.b();
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        final ec7 ec7Var3 = ec7Var;
                                        final int i11 = i6;
                                        final HashMap hashMap3 = hashMap;
                                        final ArrayList arrayList5 = arrayList3;
                                        nm.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r6;
                                                int i112 = 0;
                                                ArrayList arrayList52 = arrayList5;
                                                HashMap hashMap32 = hashMap3;
                                                int i12 = i11;
                                                TLObject tLObject5 = tLObject4;
                                                ec7 ec7Var32 = ec7Var3;
                                                switch (b) {
                                                    case 0:
                                                        if (tLObject5 != null) {
                                                            m6d m6dVar = (m6d) tLObject5;
                                                            for (int i13 = 0; i13 < m6dVar.users.size(); i13++) {
                                                                qzc qzcVar = m6dVar.users.get(i13);
                                                                gj7.w1(i12).p4(qzcVar, false, false);
                                                                hashMap32.put(Long.valueOf(qzcVar.id), qzcVar);
                                                            }
                                                            while (i112 < arrayList52.size()) {
                                                                Pair pair2 = (Pair) arrayList52.get(i112);
                                                                ec7Var32.a.add((Long) pair2.first);
                                                                ec7Var32.b.add((Integer) pair2.second);
                                                                ec7Var32.c.add((TLObject) hashMap32.get(pair2.first));
                                                                i112++;
                                                            }
                                                        }
                                                        ec7Var32.b();
                                                        return;
                                                    default:
                                                        if (tLObject5 != null) {
                                                            pad padVar = (pad) tLObject5;
                                                            for (int i14 = 0; i14 < padVar.users.size(); i14++) {
                                                                qzc qzcVar2 = padVar.users.get(i14);
                                                                gj7.w1(i12).p4(qzcVar2, false, false);
                                                                hashMap32.put(Long.valueOf(qzcVar2.id), qzcVar2);
                                                            }
                                                            while (i112 < arrayList52.size()) {
                                                                Pair pair3 = (Pair) arrayList52.get(i112);
                                                                ec7Var32.a.add((Long) pair3.first);
                                                                ec7Var32.b.add((Integer) pair3.second);
                                                                ec7Var32.c.add((TLObject) hashMap32.get(pair3.first));
                                                                i112++;
                                                            }
                                                        }
                                                        ec7Var32.b();
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                }
                            }
                        });
                        return;
                    }
                }
                ec7Var.b();
                return;
            case 3:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.f;
                long j5 = this.c;
                String str = (String) this.d;
                int i10 = this.b;
                sza szaVar = (sza) this.h;
                ((Runnable) this.e).run();
                if (j5 != 0) {
                    a0 = ki6.a0(null, null, 2131749521, str, fj3.r(i10, j5));
                } else {
                    a0 = ki6.a0(null, null, 2131749522, str);
                }
                d28.x(tL_starGiftUnique, a0, szaVar);
                return;
            case 4:
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.f;
                String str2 = (String) this.h;
                int i11 = this.b;
                long j6 = this.c;
                ((lza) this.e).run();
                if (((Boolean) this.d).booleanValue()) {
                    i2 = 2131749379;
                } else {
                    i2 = 2131749380;
                }
                d28.x(tL_starGiftUnique2, ki6.a0(null, null, i2, str2), null);
                String str3 = tL_starGiftUnique2.slug;
                if (!TextUtils.isEmpty(str3)) {
                    nm.i3(new zw1(i11, 0, j6, str3, true), d28.b[0]);
                    return;
                }
                return;
            case 5:
                ((g19) this.f).c((TLObject) this.e, (xl7) this.d, this.c, this.b, (ArrayList) this.h);
                return;
            case 6:
                ((saa) this.e).j((ArrayList) this.f, Integer.valueOf(this.b), Long.valueOf(this.c), (ArrayList) this.d, (ArrayList) this.h);
                return;
            default:
                xa7 xa7Var = (xa7) this.e;
                TLRPC.Message message = (TLRPC.Message) this.f;
                String str4 = (String) this.d;
                int[] iArr = (int[]) this.h;
                int i12 = this.b;
                long j7 = this.c;
                HashMap hashMap2 = xxe.R;
                if (hashMap2 != null) {
                    hashMap2.remove(Integer.valueOf(xxe.v(xa7Var)));
                }
                message.voiceTranscription = str4;
                if (iArr.length <= 0) {
                    iArr = null;
                }
                message.voiceTranscriptionWords = iArr;
                message.voiceTranscriptionLocal = true;
                message.voiceTranscriptionFinal = true;
                message.voiceTranscriptionOpen = true;
                message.voiceTranscriptionId = 0L;
                xxe.u(xa7Var);
                xl7 b0 = xl7.b0(i12);
                b0.a.b(new v00(b0, xa7Var.j1(), j7, message, str4, (byte) 6));
                yv7 f = yv7.f(i12);
                Boolean bool = Boolean.TRUE;
                f.k(118, xa7Var, null, null, bool, bool);
                int[] iArr2 = message.voiceTranscriptionWords;
                TLRPC.Message message2 = xa7Var.k;
                if (!TextUtils.isEmpty(str4) && message2 != null && !message2.transcribed && TextUtils.isEmpty(message2.message) && !xa7Var.r1 && xa7.e5(xa7Var.k)) {
                    int i13 = xa7Var.K1;
                    gj7 w1 = gj7.w1(i13);
                    cic cicVar = message2.peer_id;
                    if (cicVar != null) {
                        long j8 = cicVar.channel_id;
                        if (j8 != 0) {
                            tubVar = w1.O0(Long.valueOf(j8));
                        }
                    }
                    if (xa7Var.u(tubVar)) {
                        cxd cxdVar = new cxd();
                        cxdVar.peer = w1.n1(xa7.E0(xa7Var.k));
                        cxdVar.id = xa7Var.j1();
                        cxdVar.message = str4;
                        cxdVar.transcribed = true;
                        if (iArr2 != null && iArr2.length >= 4) {
                            cxdVar.transcription_timestamps = new ArrayList<>();
                            for (int i14 = 0; i14 + 3 < iArr2.length; i14 += 4) {
                                ?? tLObject4 = new TLObject();
                                tLObject4.offset = iArr2[i14];
                                tLObject4.time_ms = iArr2[i14 + 2];
                                cxdVar.transcription_timestamps.add(tLObject4);
                            }
                        }
                        if (y21.a) {
                            tg4.b("saving local transcription of msg_id=" + cxdVar.id + " on the server");
                        }
                        ConnectionsManager.getInstance(i13).sendRequest(cxdVar, new ata(w1, cxdVar, (byte) 21));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public tf(ec7 ec7Var, TLRPC.TL_error tL_error, TLObject tLObject, long j, int i, tub tubVar) {
        this.a = (byte) 2;
        this.f = ec7Var;
        this.h = tL_error;
        this.e = tLObject;
        this.c = j;
        this.b = i;
        this.d = tubVar;
    }

    public tf(g19 g19Var, TLObject tLObject, xl7 xl7Var, long j, int i, ArrayList arrayList) {
        this.a = (byte) 5;
        this.f = g19Var;
        this.e = tLObject;
        this.d = xl7Var;
        this.c = j;
        this.b = i;
        this.h = arrayList;
    }

    public tf(saa saaVar, ArrayList arrayList, int i, long j, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.e = saaVar;
        this.f = arrayList;
        this.b = i;
        this.c = j;
        this.d = arrayList2;
        this.h = arrayList3;
    }

    public tf(Object obj, TLObject tLObject, Object obj2, Serializable serializable, int i, long j, byte b) {
        this.a = b;
        this.e = obj;
        this.f = tLObject;
        this.d = obj2;
        this.h = serializable;
        this.b = i;
        this.c = j;
    }

    public tf(Runnable runnable, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, String str, int i, sza szaVar) {
        this.a = (byte) 3;
        this.e = runnable;
        this.f = tL_starGiftUnique;
        this.c = j;
        this.d = str;
        this.b = i;
        this.h = szaVar;
    }

    public tf(TLObject tLObject, int i, v61 v61Var, dz0 dz0Var, long j, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.e = tLObject;
        this.b = i;
        this.f = v61Var;
        this.d = dz0Var;
        this.c = j;
        this.h = tL_error;
    }
}
