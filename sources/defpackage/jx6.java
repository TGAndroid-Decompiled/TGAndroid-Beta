package defpackage;

import java.util.ArrayList;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;
public final class jx6 implements Runnable {
    public final byte a;
    public final zz6 b;
    public final ArrayList c;
    public final int d;
    public final int e;

    public jx6(zz6 zz6Var, ArrayList arrayList, int i, int i2, byte b) {
        this.a = b;
        this.b = zz6Var;
        this.c = arrayList;
        this.d = i;
        this.e = i2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.e;
        int i2 = this.d;
        ArrayList arrayList = this.c;
        zz6 zz6Var = this.b;
        switch (b) {
            case 0:
                zz6Var.A1(i2, i, arrayList, true);
                return;
            default:
                try {
                    if (arrayList != null) {
                        zz6Var.getMessagesStorage().b.executeFast("DELETE FROM reactions").stepThis().dispose();
                        SQLitePreparedStatement executeFast = zz6Var.getMessagesStorage().b.executeFast("REPLACE INTO reactions VALUES(?, ?, ?)");
                        executeFast.requery();
                        int i3 = 4;
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            i3 += ((lsb) arrayList.get(i4)).getObjectSize();
                        }
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(i3);
                        nativeByteBuffer.writeInt32(arrayList.size());
                        for (int i5 = 0; i5 < arrayList.size(); i5++) {
                            ((lsb) arrayList.get(i5)).serializeToStream(nativeByteBuffer);
                        }
                        executeFast.bindByteBuffer(1, nativeByteBuffer);
                        executeFast.bindInteger(2, i2);
                        executeFast.bindInteger(3, i);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                        return;
                    }
                    SQLitePreparedStatement executeFast2 = zz6Var.getMessagesStorage().b.executeFast("UPDATE reactions SET date = ?");
                    executeFast2.requery();
                    executeFast2.bindLong(1, i);
                    executeFast2.step();
                    executeFast2.dispose();
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
        }
    }
}
