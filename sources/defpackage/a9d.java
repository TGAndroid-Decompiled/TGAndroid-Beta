package defpackage;

import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
public final class a9d implements Runnable {
    public final byte a;
    public final hb4 b;

    public a9d(hb4 hb4Var, byte b) {
        this.a = b;
        this.b = hb4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final hb4 hb4Var = this.b;
        switch (b) {
            case 0:
                if (!hb4Var.c) {
                    hb4Var.c = true;
                    long currentTimeMillis = System.currentTimeMillis();
                    final ArrayList arrayList = new ArrayList();
                    for (d9d d9dVar : ((HashMap) hb4Var.d).values()) {
                        if (!TextUtils.isEmpty(d9dVar.b) && currentTimeMillis - d9dVar.a <= 604800000) {
                            arrayList.add(0, d9dVar);
                            if (arrayList.size() >= 100) {
                                Utilities.e.b(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        ArrayList arrayList2 = arrayList;
                                        hb4 hb4Var2 = hb4Var;
                                        switch (b2) {
                                            case 0:
                                                for (int i = 0; i < arrayList2.size(); i++) {
                                                    d9d d9dVar2 = (d9d) arrayList2.get(i);
                                                    ((HashMap) hb4Var2.d).put(d9dVar2.b, d9dVar2);
                                                }
                                                hb4Var2.a = true;
                                                hb4Var2.b = false;
                                                return;
                                            default:
                                                File file = new File(xf4.A(4), "webmetacache.dat");
                                                if (!file.exists()) {
                                                    try {
                                                        file.createNewFile();
                                                    } catch (Exception e) {
                                                        cg4.g(e, true);
                                                        hb4Var2.c = false;
                                                        return;
                                                    }
                                                }
                                                c9d c9dVar = new c9d();
                                                c9dVar.a.addAll(arrayList2);
                                                SerializedData serializedData = new SerializedData(c9dVar.getObjectSize());
                                                c9dVar.serializeToStream(serializedData);
                                                try {
                                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                                    fileOutputStream.write(serializedData.toByteArray());
                                                    fileOutputStream.close();
                                                } catch (Exception e2) {
                                                    cg4.g(e2, true);
                                                }
                                                bm.f3(new a9d(hb4Var2, (byte) 2));
                                                return;
                                        }
                                    }
                                });
                                return;
                            }
                        }
                    }
                    Utilities.e.b(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            ArrayList arrayList2 = arrayList;
                            hb4 hb4Var2 = hb4Var;
                            switch (b2) {
                                case 0:
                                    for (int i = 0; i < arrayList2.size(); i++) {
                                        d9d d9dVar2 = (d9d) arrayList2.get(i);
                                        ((HashMap) hb4Var2.d).put(d9dVar2.b, d9dVar2);
                                    }
                                    hb4Var2.a = true;
                                    hb4Var2.b = false;
                                    return;
                                default:
                                    File file = new File(xf4.A(4), "webmetacache.dat");
                                    if (!file.exists()) {
                                        try {
                                            file.createNewFile();
                                        } catch (Exception e) {
                                            cg4.g(e, true);
                                            hb4Var2.c = false;
                                            return;
                                        }
                                    }
                                    c9d c9dVar = new c9d();
                                    c9dVar.a.addAll(arrayList2);
                                    SerializedData serializedData = new SerializedData(c9dVar.getObjectSize());
                                    c9dVar.serializeToStream(serializedData);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        fileOutputStream.write(serializedData.toByteArray());
                                        fileOutputStream.close();
                                    } catch (Exception e2) {
                                        cg4.g(e2, true);
                                    }
                                    bm.f3(new a9d(hb4Var2, (byte) 2));
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            case 1:
                File file = new File(xf4.A(4), "webmetacache.dat");
                if (!file.exists()) {
                    hb4Var.a = true;
                    return;
                }
                final ArrayList arrayList2 = new ArrayList();
                try {
                    SerializedData serializedData = new SerializedData(file);
                    c9d c9dVar = new c9d();
                    c9dVar.readParams(serializedData, true);
                    arrayList2.addAll(c9dVar.a);
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ArrayList arrayList22 = arrayList2;
                        hb4 hb4Var2 = hb4Var;
                        switch (b2) {
                            case 0:
                                for (int i = 0; i < arrayList22.size(); i++) {
                                    d9d d9dVar2 = (d9d) arrayList22.get(i);
                                    ((HashMap) hb4Var2.d).put(d9dVar2.b, d9dVar2);
                                }
                                hb4Var2.a = true;
                                hb4Var2.b = false;
                                return;
                            default:
                                File file2 = new File(xf4.A(4), "webmetacache.dat");
                                if (!file2.exists()) {
                                    try {
                                        file2.createNewFile();
                                    } catch (Exception e2) {
                                        cg4.g(e2, true);
                                        hb4Var2.c = false;
                                        return;
                                    }
                                }
                                c9d c9dVar2 = new c9d();
                                c9dVar2.a.addAll(arrayList22);
                                SerializedData serializedData2 = new SerializedData(c9dVar2.getObjectSize());
                                c9dVar2.serializeToStream(serializedData2);
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                    fileOutputStream.write(serializedData2.toByteArray());
                                    fileOutputStream.close();
                                } catch (Exception e22) {
                                    cg4.g(e22, true);
                                }
                                bm.f3(new a9d(hb4Var2, (byte) 2));
                                return;
                        }
                    }
                });
                return;
            default:
                hb4Var.c = false;
                return;
        }
    }
}
