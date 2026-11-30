package defpackage;

import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
public final class q0d implements Runnable {
    public final byte a;
    public final s84 b;

    public q0d(s84 s84Var, byte b) {
        this.a = b;
        this.b = s84Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final s84 s84Var = this.b;
        switch (b) {
            case 0:
                if (!s84Var.c) {
                    s84Var.c = true;
                    long currentTimeMillis = System.currentTimeMillis();
                    final ArrayList arrayList = new ArrayList();
                    for (t0d t0dVar : ((HashMap) s84Var.d).values()) {
                        if (!TextUtils.isEmpty(t0dVar.b) && currentTimeMillis - t0dVar.a <= 604800000) {
                            arrayList.add(0, t0dVar);
                            if (arrayList.size() >= 100) {
                                Utilities.e.c(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        ArrayList arrayList2 = arrayList;
                                        s84 s84Var2 = s84Var;
                                        switch (b2) {
                                            case 0:
                                                for (int i = 0; i < arrayList2.size(); i++) {
                                                    t0d t0dVar2 = (t0d) arrayList2.get(i);
                                                    ((HashMap) s84Var2.d).put(t0dVar2.b, t0dVar2);
                                                }
                                                s84Var2.a = true;
                                                s84Var2.b = false;
                                                return;
                                            default:
                                                File file = new File(tc4.A(4), "webmetacache.dat");
                                                if (!file.exists()) {
                                                    try {
                                                        file.createNewFile();
                                                    } catch (Exception e) {
                                                        yc4.g(e, true);
                                                        s84Var2.c = false;
                                                        return;
                                                    }
                                                }
                                                s0d s0dVar = new s0d();
                                                s0dVar.a.addAll(arrayList2);
                                                SerializedData serializedData = new SerializedData(s0dVar.getObjectSize());
                                                s0dVar.serializeToStream(serializedData);
                                                try {
                                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                                    fileOutputStream.write(serializedData.toByteArray());
                                                    fileOutputStream.close();
                                                } catch (Exception e2) {
                                                    yc4.g(e2, true);
                                                }
                                                gl.d3(new q0d(s84Var2, (byte) 2));
                                                return;
                                        }
                                    }
                                });
                                return;
                            }
                        }
                    }
                    Utilities.e.c(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            ArrayList arrayList2 = arrayList;
                            s84 s84Var2 = s84Var;
                            switch (b2) {
                                case 0:
                                    for (int i = 0; i < arrayList2.size(); i++) {
                                        t0d t0dVar2 = (t0d) arrayList2.get(i);
                                        ((HashMap) s84Var2.d).put(t0dVar2.b, t0dVar2);
                                    }
                                    s84Var2.a = true;
                                    s84Var2.b = false;
                                    return;
                                default:
                                    File file = new File(tc4.A(4), "webmetacache.dat");
                                    if (!file.exists()) {
                                        try {
                                            file.createNewFile();
                                        } catch (Exception e) {
                                            yc4.g(e, true);
                                            s84Var2.c = false;
                                            return;
                                        }
                                    }
                                    s0d s0dVar = new s0d();
                                    s0dVar.a.addAll(arrayList2);
                                    SerializedData serializedData = new SerializedData(s0dVar.getObjectSize());
                                    s0dVar.serializeToStream(serializedData);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        fileOutputStream.write(serializedData.toByteArray());
                                        fileOutputStream.close();
                                    } catch (Exception e2) {
                                        yc4.g(e2, true);
                                    }
                                    gl.d3(new q0d(s84Var2, (byte) 2));
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            case 1:
                File file = new File(tc4.A(4), "webmetacache.dat");
                if (!file.exists()) {
                    s84Var.a = true;
                    return;
                }
                final ArrayList arrayList2 = new ArrayList();
                try {
                    SerializedData serializedData = new SerializedData(file);
                    s0d s0dVar = new s0d();
                    s0dVar.readParams(serializedData, true);
                    arrayList2.addAll(s0dVar.a);
                } catch (Exception e) {
                    yc4.g(e, true);
                }
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ArrayList arrayList22 = arrayList2;
                        s84 s84Var2 = s84Var;
                        switch (b2) {
                            case 0:
                                for (int i = 0; i < arrayList22.size(); i++) {
                                    t0d t0dVar2 = (t0d) arrayList22.get(i);
                                    ((HashMap) s84Var2.d).put(t0dVar2.b, t0dVar2);
                                }
                                s84Var2.a = true;
                                s84Var2.b = false;
                                return;
                            default:
                                File file2 = new File(tc4.A(4), "webmetacache.dat");
                                if (!file2.exists()) {
                                    try {
                                        file2.createNewFile();
                                    } catch (Exception e2) {
                                        yc4.g(e2, true);
                                        s84Var2.c = false;
                                        return;
                                    }
                                }
                                s0d s0dVar2 = new s0d();
                                s0dVar2.a.addAll(arrayList22);
                                SerializedData serializedData2 = new SerializedData(s0dVar2.getObjectSize());
                                s0dVar2.serializeToStream(serializedData2);
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                    fileOutputStream.write(serializedData2.toByteArray());
                                    fileOutputStream.close();
                                } catch (Exception e22) {
                                    yc4.g(e22, true);
                                }
                                gl.d3(new q0d(s84Var2, (byte) 2));
                                return;
                        }
                    }
                });
                return;
            default:
                s84Var.c = false;
                return;
        }
    }
}
