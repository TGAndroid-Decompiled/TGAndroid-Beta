package defpackage;

import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
public final class l4d implements Runnable {
    public final byte a;
    public final ka4 b;

    public l4d(ka4 ka4Var, byte b) {
        this.a = b;
        this.b = ka4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final ka4 ka4Var = this.b;
        switch (b) {
            case 0:
                if (!ka4Var.c) {
                    ka4Var.c = true;
                    long currentTimeMillis = System.currentTimeMillis();
                    final ArrayList arrayList = new ArrayList();
                    for (o4d o4dVar : ((HashMap) ka4Var.d).values()) {
                        if (!TextUtils.isEmpty(o4dVar.b) && currentTimeMillis - o4dVar.a <= 604800000) {
                            arrayList.add(0, o4dVar);
                            if (arrayList.size() >= 100) {
                                Utilities.e.c(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        ArrayList arrayList2 = arrayList;
                                        ka4 ka4Var2 = ka4Var;
                                        switch (b2) {
                                            case 0:
                                                for (int i = 0; i < arrayList2.size(); i++) {
                                                    o4d o4dVar2 = (o4d) arrayList2.get(i);
                                                    ((HashMap) ka4Var2.d).put(o4dVar2.b, o4dVar2);
                                                }
                                                ka4Var2.a = true;
                                                ka4Var2.b = false;
                                                return;
                                            default:
                                                File file = new File(qe4.A(4), "webmetacache.dat");
                                                if (!file.exists()) {
                                                    try {
                                                        file.createNewFile();
                                                    } catch (Exception e) {
                                                        ve4.g(e, true);
                                                        ka4Var2.c = false;
                                                        return;
                                                    }
                                                }
                                                n4d n4dVar = new n4d();
                                                n4dVar.a.addAll(arrayList2);
                                                SerializedData serializedData = new SerializedData(n4dVar.getObjectSize());
                                                n4dVar.serializeToStream(serializedData);
                                                try {
                                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                                    fileOutputStream.write(serializedData.toByteArray());
                                                    fileOutputStream.close();
                                                } catch (Exception e2) {
                                                    ve4.g(e2, true);
                                                }
                                                ol.d3(new l4d(ka4Var2, (byte) 2));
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
                            ka4 ka4Var2 = ka4Var;
                            switch (b2) {
                                case 0:
                                    for (int i = 0; i < arrayList2.size(); i++) {
                                        o4d o4dVar2 = (o4d) arrayList2.get(i);
                                        ((HashMap) ka4Var2.d).put(o4dVar2.b, o4dVar2);
                                    }
                                    ka4Var2.a = true;
                                    ka4Var2.b = false;
                                    return;
                                default:
                                    File file = new File(qe4.A(4), "webmetacache.dat");
                                    if (!file.exists()) {
                                        try {
                                            file.createNewFile();
                                        } catch (Exception e) {
                                            ve4.g(e, true);
                                            ka4Var2.c = false;
                                            return;
                                        }
                                    }
                                    n4d n4dVar = new n4d();
                                    n4dVar.a.addAll(arrayList2);
                                    SerializedData serializedData = new SerializedData(n4dVar.getObjectSize());
                                    n4dVar.serializeToStream(serializedData);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        fileOutputStream.write(serializedData.toByteArray());
                                        fileOutputStream.close();
                                    } catch (Exception e2) {
                                        ve4.g(e2, true);
                                    }
                                    ol.d3(new l4d(ka4Var2, (byte) 2));
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            case 1:
                File file = new File(qe4.A(4), "webmetacache.dat");
                if (!file.exists()) {
                    ka4Var.a = true;
                    return;
                }
                final ArrayList arrayList2 = new ArrayList();
                try {
                    SerializedData serializedData = new SerializedData(file);
                    n4d n4dVar = new n4d();
                    n4dVar.readParams(serializedData, true);
                    arrayList2.addAll(n4dVar.a);
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ArrayList arrayList22 = arrayList2;
                        ka4 ka4Var2 = ka4Var;
                        switch (b2) {
                            case 0:
                                for (int i = 0; i < arrayList22.size(); i++) {
                                    o4d o4dVar2 = (o4d) arrayList22.get(i);
                                    ((HashMap) ka4Var2.d).put(o4dVar2.b, o4dVar2);
                                }
                                ka4Var2.a = true;
                                ka4Var2.b = false;
                                return;
                            default:
                                File file2 = new File(qe4.A(4), "webmetacache.dat");
                                if (!file2.exists()) {
                                    try {
                                        file2.createNewFile();
                                    } catch (Exception e2) {
                                        ve4.g(e2, true);
                                        ka4Var2.c = false;
                                        return;
                                    }
                                }
                                n4d n4dVar2 = new n4d();
                                n4dVar2.a.addAll(arrayList22);
                                SerializedData serializedData2 = new SerializedData(n4dVar2.getObjectSize());
                                n4dVar2.serializeToStream(serializedData2);
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                    fileOutputStream.write(serializedData2.toByteArray());
                                    fileOutputStream.close();
                                } catch (Exception e22) {
                                    ve4.g(e22, true);
                                }
                                ol.d3(new l4d(ka4Var2, (byte) 2));
                                return;
                        }
                    }
                });
                return;
            default:
                ka4Var.c = false;
                return;
        }
    }
}
