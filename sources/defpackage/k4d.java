package defpackage;

import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
public final class k4d implements Runnable {
    public final byte a;
    public final ja4 b;

    public k4d(ja4 ja4Var, byte b) {
        this.a = b;
        this.b = ja4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final ja4 ja4Var = this.b;
        switch (b) {
            case 0:
                if (!ja4Var.c) {
                    ja4Var.c = true;
                    long currentTimeMillis = System.currentTimeMillis();
                    final ArrayList arrayList = new ArrayList();
                    for (n4d n4dVar : ((HashMap) ja4Var.d).values()) {
                        if (!TextUtils.isEmpty(n4dVar.b) && currentTimeMillis - n4dVar.a <= 604800000) {
                            arrayList.add(0, n4dVar);
                            if (arrayList.size() >= 100) {
                                Utilities.e.c(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        ArrayList arrayList2 = arrayList;
                                        ja4 ja4Var2 = ja4Var;
                                        switch (b2) {
                                            case 0:
                                                for (int i = 0; i < arrayList2.size(); i++) {
                                                    n4d n4dVar2 = (n4d) arrayList2.get(i);
                                                    ((HashMap) ja4Var2.d).put(n4dVar2.b, n4dVar2);
                                                }
                                                ja4Var2.a = true;
                                                ja4Var2.b = false;
                                                return;
                                            default:
                                                File file = new File(pe4.A(4), "webmetacache.dat");
                                                if (!file.exists()) {
                                                    try {
                                                        file.createNewFile();
                                                    } catch (Exception e) {
                                                        ue4.g(e, true);
                                                        ja4Var2.c = false;
                                                        return;
                                                    }
                                                }
                                                m4d m4dVar = new m4d();
                                                m4dVar.a.addAll(arrayList2);
                                                SerializedData serializedData = new SerializedData(m4dVar.getObjectSize());
                                                m4dVar.serializeToStream(serializedData);
                                                try {
                                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                                    fileOutputStream.write(serializedData.toByteArray());
                                                    fileOutputStream.close();
                                                } catch (Exception e2) {
                                                    ue4.g(e2, true);
                                                }
                                                ol.d3(new k4d(ja4Var2, (byte) 2));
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
                            ja4 ja4Var2 = ja4Var;
                            switch (b2) {
                                case 0:
                                    for (int i = 0; i < arrayList2.size(); i++) {
                                        n4d n4dVar2 = (n4d) arrayList2.get(i);
                                        ((HashMap) ja4Var2.d).put(n4dVar2.b, n4dVar2);
                                    }
                                    ja4Var2.a = true;
                                    ja4Var2.b = false;
                                    return;
                                default:
                                    File file = new File(pe4.A(4), "webmetacache.dat");
                                    if (!file.exists()) {
                                        try {
                                            file.createNewFile();
                                        } catch (Exception e) {
                                            ue4.g(e, true);
                                            ja4Var2.c = false;
                                            return;
                                        }
                                    }
                                    m4d m4dVar = new m4d();
                                    m4dVar.a.addAll(arrayList2);
                                    SerializedData serializedData = new SerializedData(m4dVar.getObjectSize());
                                    m4dVar.serializeToStream(serializedData);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        fileOutputStream.write(serializedData.toByteArray());
                                        fileOutputStream.close();
                                    } catch (Exception e2) {
                                        ue4.g(e2, true);
                                    }
                                    ol.d3(new k4d(ja4Var2, (byte) 2));
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            case 1:
                File file = new File(pe4.A(4), "webmetacache.dat");
                if (!file.exists()) {
                    ja4Var.a = true;
                    return;
                }
                final ArrayList arrayList2 = new ArrayList();
                try {
                    SerializedData serializedData = new SerializedData(file);
                    m4d m4dVar = new m4d();
                    m4dVar.readParams(serializedData, true);
                    arrayList2.addAll(m4dVar.a);
                } catch (Exception e) {
                    ue4.g(e, true);
                }
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ArrayList arrayList22 = arrayList2;
                        ja4 ja4Var2 = ja4Var;
                        switch (b2) {
                            case 0:
                                for (int i = 0; i < arrayList22.size(); i++) {
                                    n4d n4dVar2 = (n4d) arrayList22.get(i);
                                    ((HashMap) ja4Var2.d).put(n4dVar2.b, n4dVar2);
                                }
                                ja4Var2.a = true;
                                ja4Var2.b = false;
                                return;
                            default:
                                File file2 = new File(pe4.A(4), "webmetacache.dat");
                                if (!file2.exists()) {
                                    try {
                                        file2.createNewFile();
                                    } catch (Exception e2) {
                                        ue4.g(e2, true);
                                        ja4Var2.c = false;
                                        return;
                                    }
                                }
                                m4d m4dVar2 = new m4d();
                                m4dVar2.a.addAll(arrayList22);
                                SerializedData serializedData2 = new SerializedData(m4dVar2.getObjectSize());
                                m4dVar2.serializeToStream(serializedData2);
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                    fileOutputStream.write(serializedData2.toByteArray());
                                    fileOutputStream.close();
                                } catch (Exception e22) {
                                    ue4.g(e22, true);
                                }
                                ol.d3(new k4d(ja4Var2, (byte) 2));
                                return;
                        }
                    }
                });
                return;
            default:
                ja4Var.c = false;
                return;
        }
    }
}
