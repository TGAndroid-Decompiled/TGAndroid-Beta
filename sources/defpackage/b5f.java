package defpackage;

import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
public final class b5f implements Runnable {
    public final byte a;
    public final rf4 b;

    public b5f(rf4 rf4Var, byte b) {
        this.a = b;
        this.b = rf4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final rf4 rf4Var = this.b;
        switch (b) {
            case 0:
                if (!rf4Var.c) {
                    rf4Var.c = true;
                    long currentTimeMillis = System.currentTimeMillis();
                    final ArrayList arrayList = new ArrayList();
                    for (e5f e5fVar : ((HashMap) rf4Var.d).values()) {
                        if (!TextUtils.isEmpty(e5fVar.b) && currentTimeMillis - e5fVar.a <= 604800000) {
                            arrayList.add(0, e5fVar);
                            if (arrayList.size() >= 100) {
                                Utilities.e.b(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        ArrayList arrayList2 = arrayList;
                                        rf4 rf4Var2 = rf4Var;
                                        switch (b2) {
                                            case 0:
                                                for (int i = 0; i < arrayList2.size(); i++) {
                                                    e5f e5fVar2 = (e5f) arrayList2.get(i);
                                                    ((HashMap) rf4Var2.d).put(e5fVar2.b, e5fVar2);
                                                }
                                                rf4Var2.a = true;
                                                rf4Var2.b = false;
                                                return;
                                            default:
                                                File file = new File(hk4.B(4), "webmetacache.dat");
                                                if (!file.exists()) {
                                                    try {
                                                        file.createNewFile();
                                                    } catch (Exception e) {
                                                        mk4.g(e, true);
                                                        rf4Var2.c = false;
                                                        return;
                                                    }
                                                }
                                                d5f d5fVar = new d5f();
                                                d5fVar.a.addAll(arrayList2);
                                                SerializedData serializedData = new SerializedData(d5fVar.getObjectSize());
                                                d5fVar.serializeToStream(serializedData);
                                                try {
                                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                                    fileOutputStream.write(serializedData.toByteArray());
                                                    fileOutputStream.close();
                                                } catch (Exception e2) {
                                                    mk4.g(e2, true);
                                                }
                                                an.h3(new b5f(rf4Var2, (byte) 2));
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
                            rf4 rf4Var2 = rf4Var;
                            switch (b2) {
                                case 0:
                                    for (int i = 0; i < arrayList2.size(); i++) {
                                        e5f e5fVar2 = (e5f) arrayList2.get(i);
                                        ((HashMap) rf4Var2.d).put(e5fVar2.b, e5fVar2);
                                    }
                                    rf4Var2.a = true;
                                    rf4Var2.b = false;
                                    return;
                                default:
                                    File file = new File(hk4.B(4), "webmetacache.dat");
                                    if (!file.exists()) {
                                        try {
                                            file.createNewFile();
                                        } catch (Exception e) {
                                            mk4.g(e, true);
                                            rf4Var2.c = false;
                                            return;
                                        }
                                    }
                                    d5f d5fVar = new d5f();
                                    d5fVar.a.addAll(arrayList2);
                                    SerializedData serializedData = new SerializedData(d5fVar.getObjectSize());
                                    d5fVar.serializeToStream(serializedData);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        fileOutputStream.write(serializedData.toByteArray());
                                        fileOutputStream.close();
                                    } catch (Exception e2) {
                                        mk4.g(e2, true);
                                    }
                                    an.h3(new b5f(rf4Var2, (byte) 2));
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            case 1:
                File file = new File(hk4.B(4), "webmetacache.dat");
                if (!file.exists()) {
                    rf4Var.a = true;
                    return;
                }
                final ArrayList arrayList2 = new ArrayList();
                try {
                    SerializedData serializedData = new SerializedData(file);
                    d5f d5fVar = new d5f();
                    d5fVar.readParams(serializedData, true);
                    arrayList2.addAll(d5fVar.a);
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ArrayList arrayList22 = arrayList2;
                        rf4 rf4Var2 = rf4Var;
                        switch (b2) {
                            case 0:
                                for (int i = 0; i < arrayList22.size(); i++) {
                                    e5f e5fVar2 = (e5f) arrayList22.get(i);
                                    ((HashMap) rf4Var2.d).put(e5fVar2.b, e5fVar2);
                                }
                                rf4Var2.a = true;
                                rf4Var2.b = false;
                                return;
                            default:
                                File file2 = new File(hk4.B(4), "webmetacache.dat");
                                if (!file2.exists()) {
                                    try {
                                        file2.createNewFile();
                                    } catch (Exception e2) {
                                        mk4.g(e2, true);
                                        rf4Var2.c = false;
                                        return;
                                    }
                                }
                                d5f d5fVar2 = new d5f();
                                d5fVar2.a.addAll(arrayList22);
                                SerializedData serializedData2 = new SerializedData(d5fVar2.getObjectSize());
                                d5fVar2.serializeToStream(serializedData2);
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                    fileOutputStream.write(serializedData2.toByteArray());
                                    fileOutputStream.close();
                                } catch (Exception e22) {
                                    mk4.g(e22, true);
                                }
                                an.h3(new b5f(rf4Var2, (byte) 2));
                                return;
                        }
                    }
                });
                return;
            default:
                rf4Var.c = false;
                return;
        }
    }
}
