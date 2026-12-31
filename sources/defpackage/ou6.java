package defpackage;

import java.util.ArrayList;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;
public final class ou6 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final long d;
    public final int e;
    public final int f;
    public final boolean h;
    public final jh0 n;
    public final Object r;

    public ou6(cw6 cw6Var, int i, ArrayList arrayList, boolean z, long j, int i2, int i3, long j2) {
        this.n = cw6Var;
        this.b = i;
        this.r = arrayList;
        this.h = z;
        this.c = j;
        this.e = i2;
        this.f = i3;
        this.d = j2;
    }

    @Override
    public final void run() {
        SQLitePreparedStatement executeFast;
        int i;
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.r;
        jh0 jh0Var = this.n;
        switch (b) {
            case 0:
                cw6 cw6Var = (cw6) jh0Var;
                ArrayList arrayList = (ArrayList) obj;
                int i4 = this.b;
                boolean z = this.h;
                long j = this.c;
                int i5 = this.e;
                int i6 = this.f;
                long j2 = this.d;
                if (i4 == 0) {
                    try {
                        if (arrayList.isEmpty() || z) {
                            cw6Var.getMessagesStorage().I(i5, i6, j, j2);
                            j2 = j2;
                            i6 = i6;
                            i5 = i5;
                            j = j;
                            if (arrayList.isEmpty()) {
                                return;
                            }
                        }
                    } catch (Exception e) {
                        qe4.g(e, true);
                        return;
                    }
                }
                cw6Var.getMessagesStorage().b.beginTransaction();
                int i7 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                if (i7 != 0) {
                    executeFast = cw6Var.getMessagesStorage().b.executeFast("REPLACE INTO media_topics VALUES(?, ?, ?, ?, ?, ?)");
                } else {
                    executeFast = cw6Var.getMessagesStorage().b.executeFast("REPLACE INTO media_v4 VALUES(?, ?, ?, ?, ?)");
                }
                int size = arrayList.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj2 = arrayList.get(i8);
                    i8++;
                    fac facVar = (fac) obj2;
                    if (cw6.u(facVar)) {
                        executeFast.requery();
                        z77.G5(facVar);
                        i2 = i7;
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(facVar.getObjectSize());
                        facVar.serializeToStream(nativeByteBuffer);
                        i3 = i4;
                        executeFast.bindInteger(1, facVar.id);
                        executeFast.bindLong(2, j);
                        int i9 = 3;
                        if (i2 != 0) {
                            executeFast.bindLong(3, j2);
                            i9 = 4;
                        }
                        executeFast.bindInteger(i9, facVar.date);
                        executeFast.bindInteger(i9 + 1, i6);
                        executeFast.bindByteBuffer(i9 + 2, nativeByteBuffer);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                    } else {
                        i2 = i7;
                        i3 = i4;
                    }
                    i7 = i2;
                    i4 = i3;
                }
                int i10 = i4;
                executeFast.dispose();
                if (!z || i5 != 0 || i10 != 0) {
                    if (z && i10 == 0) {
                        i = 1;
                    } else {
                        i = ((fac) arrayList.get(arrayList.size() - 1)).id;
                    }
                    if (i10 != 0) {
                        cw6Var.getMessagesStorage().v(j, i, ((fac) arrayList.get(0)).id, i6, j2);
                    } else if (i5 != 0) {
                        cw6Var.getMessagesStorage().v(j, i, i5, i6, j2);
                    } else {
                        cw6Var.getMessagesStorage().v(j, i, Integer.MAX_VALUE, i6, j2);
                    }
                }
                cw6Var.getMessagesStorage().b.commitTransaction();
                return;
            default:
                int i11 = this.f;
                boolean z2 = this.h;
                ((wi7) jh0Var).I0(this.b, this.e, i11, this.c, this.d, (pnd) obj, z2);
                return;
        }
    }

    public ou6(wi7 wi7Var, int i, pnd pndVar, long j, long j2, int i2, int i3, boolean z) {
        this.n = wi7Var;
        this.b = i;
        this.r = pndVar;
        this.c = j;
        this.d = j2;
        this.e = i2;
        this.f = i3;
        this.h = z;
    }
}
