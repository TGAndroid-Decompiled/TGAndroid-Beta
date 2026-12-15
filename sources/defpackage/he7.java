package defpackage;

import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class he7 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final int d;
    public final Object e;

    public he7(am7 am7Var, int i, long j, TLObject tLObject, byte b) {
        this.a = b;
        this.b = am7Var;
        this.d = i;
        this.c = j;
        this.e = tLObject;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.he7.a():void");
    }

    private final void b() {
        TLRPC.Chat Q;
        TLRPC.User j0;
        rga rgaVar = (rga) this.b;
        byte[] bArr = (byte[]) this.e;
        StringBuilder sb = new StringBuilder();
        long j = this.c;
        sb.append(j);
        sb.append("_");
        int i = this.d;
        sb.append(i);
        sb.append("_");
        sb.append(Utilities.f(bArr));
        sb.append("_0");
        String sb2 = sb.toString();
        rgaVar.r.put(sb2, Boolean.TRUE);
        HashMap hashMap = rgaVar.s;
        List list = (List) hashMap.get(j + "_" + i);
        if (list == null) {
            list = new ArrayList();
            hashMap.put(j + "_" + i, list);
        }
        list.add(sb2);
        if (si3.D(j)) {
            if (rgaVar.getMessagesController().X1(Long.valueOf(j)) == null && (j0 = rgaVar.getMessagesStorage().j0(j)) != null) {
                rgaVar.getMessagesController().j4(j0, true, false);
            }
        } else {
            long j2 = -j;
            if (rgaVar.getMessagesController().M0(Long.valueOf(j2)) == null && (Q = rgaVar.getMessagesStorage().Q(j2)) != null) {
                rgaVar.getMessagesController().b4(Q, true);
            }
        }
        TLRPC.TL_messages_getBotCallbackAnswer tL_messages_getBotCallbackAnswer = new TLRPC.TL_messages_getBotCallbackAnswer();
        tL_messages_getBotCallbackAnswer.peer = rgaVar.getMessagesController().j1(j);
        tL_messages_getBotCallbackAnswer.msg_id = i;
        tL_messages_getBotCallbackAnswer.game = false;
        if (bArr != null) {
            tL_messages_getBotCallbackAnswer.flags |= 1;
            tL_messages_getBotCallbackAnswer.data = bArr;
        }
        rgaVar.getConnectionsManager().sendRequest(tL_messages_getBotCallbackAnswer, new iw8(rgaVar, sb2, list, (byte) 12), 2);
        rgaVar.getMessagesController().r3(j, i, i, 0, false, 0L, 0, true, 0);
    }

    private final void c() {
        jub jubVar = (jub) this.b;
        am7 am7Var = (am7) this.e;
        long j = this.c;
        int i = this.d;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        try {
            SQLiteDatabase sQLiteDatabase = am7Var.b;
            Locale locale = Locale.US;
            SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j + " AND +mid > 0 AND type = 4 ORDER BY date DESC, mid DESC", new Object[0]);
            while (queryFinalized.next()) {
                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                if (byteBufferValue != null) {
                    TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                    TLdeserialize.readAttachPath(byteBufferValue, glc.h(i).n);
                    byteBufferValue.reuse();
                    if (bb7.M3(TLdeserialize)) {
                        TLdeserialize.id = queryFinalized.intValue(1);
                        TLdeserialize.dialog_id = j;
                        bb7 bb7Var = new bb7(i, TLdeserialize, false, true);
                        arrayList.add(bb7Var);
                        arrayList2.add(new MediaSessionCompat$QueueItem(null, new MediaDescriptionCompat(j + "_" + arrayList.size(), bb7Var.z1(true), bb7Var.x1(true), null, null, null, null, null), arrayList2.size()));
                    }
                }
            }
            queryFinalized.dispose();
            Collections.reverse(arrayList);
            Collections.reverse(arrayList2);
        } catch (Exception e) {
            cg4.g(e, true);
        }
        bm.f3(new g00(jubVar, i, j, arrayList, arrayList2, (byte) 13));
    }

    private final void d() {
        jfc jfcVar = (jfc) this.b;
        bb7 bb7Var = (bb7) this.e;
        bb7Var.k.originalLanguage = "und";
        jfcVar.getMessagesStorage().c2(this.c, bb7Var.k);
        jfcVar.x.remove(Integer.valueOf(this.d));
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.he7.run():void");
    }

    public he7(Object obj, long j, int i, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = i;
        this.e = obj2;
    }

    public he7(Object obj, long j, Object obj2, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.e = obj2;
        this.d = i;
    }

    public he7(Object obj, Object obj2, int i, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = i;
        this.c = j;
    }

    public he7(Object obj, Object obj2, long j, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.d = i;
    }
}
