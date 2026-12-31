package defpackage;

import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
public final class a7g implements Runnable {
    public final byte a;
    public final ba4 b;

    public a7g(ba4 ba4Var, byte b) {
        this.a = b;
        this.b = ba4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final ba4 ba4Var = this.b;
        switch (b) {
            case 0:
                if (!ba4Var.c) {
                    ba4Var.c = true;
                    long currentTimeMillis = System.currentTimeMillis();
                    final ArrayList arrayList = new ArrayList();
                    for (d7g d7gVar : ((HashMap) ba4Var.d).values()) {
                        if (!TextUtils.isEmpty(d7gVar.b) && currentTimeMillis - d7gVar.a <= 604800000) {
                            arrayList.add(0, d7gVar);
                            if (arrayList.size() >= 100) {
                                Utilities.e.b(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        ArrayList arrayList2 = arrayList;
                                        ba4 ba4Var2 = ba4Var;
                                        switch (b2) {
                                            case 0:
                                                for (int i = 0; i < arrayList2.size(); i++) {
                                                    d7g d7gVar2 = (d7g) arrayList2.get(i);
                                                    ((HashMap) ba4Var2.d).put(d7gVar2.b, d7gVar2);
                                                }
                                                ba4Var2.a = true;
                                                ba4Var2.b = false;
                                                return;
                                            default:
                                                File file = new File(le4.B(4), "webmetacache.dat");
                                                if (!file.exists()) {
                                                    try {
                                                        file.createNewFile();
                                                    } catch (Exception e) {
                                                        qe4.g(e, true);
                                                        ba4Var2.c = false;
                                                        return;
                                                    }
                                                }
                                                c7g c7gVar = new c7g();
                                                c7gVar.a.addAll(arrayList2);
                                                SerializedData serializedData = new SerializedData(c7gVar.getObjectSize());
                                                c7gVar.serializeToStream(serializedData);
                                                try {
                                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                                    fileOutputStream.write(serializedData.toByteArray());
                                                    fileOutputStream.close();
                                                } catch (Exception e2) {
                                                    qe4.g(e2, true);
                                                }
                                                pm.h3(new a7g(ba4Var2, (byte) 2));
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
                            ba4 ba4Var2 = ba4Var;
                            switch (b2) {
                                case 0:
                                    for (int i = 0; i < arrayList2.size(); i++) {
                                        d7g d7gVar2 = (d7g) arrayList2.get(i);
                                        ((HashMap) ba4Var2.d).put(d7gVar2.b, d7gVar2);
                                    }
                                    ba4Var2.a = true;
                                    ba4Var2.b = false;
                                    return;
                                default:
                                    File file = new File(le4.B(4), "webmetacache.dat");
                                    if (!file.exists()) {
                                        try {
                                            file.createNewFile();
                                        } catch (Exception e) {
                                            qe4.g(e, true);
                                            ba4Var2.c = false;
                                            return;
                                        }
                                    }
                                    c7g c7gVar = new c7g();
                                    c7gVar.a.addAll(arrayList2);
                                    SerializedData serializedData = new SerializedData(c7gVar.getObjectSize());
                                    c7gVar.serializeToStream(serializedData);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        fileOutputStream.write(serializedData.toByteArray());
                                        fileOutputStream.close();
                                    } catch (Exception e2) {
                                        qe4.g(e2, true);
                                    }
                                    pm.h3(new a7g(ba4Var2, (byte) 2));
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            case 1:
                File file = new File(le4.B(4), "webmetacache.dat");
                if (!file.exists()) {
                    ba4Var.a = true;
                    return;
                }
                final ArrayList arrayList2 = new ArrayList();
                try {
                    SerializedData serializedData = new SerializedData(file);
                    c7g c7gVar = new c7g();
                    c7gVar.readParams(serializedData, true);
                    arrayList2.addAll(c7gVar.a);
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ArrayList arrayList22 = arrayList2;
                        ba4 ba4Var2 = ba4Var;
                        switch (b2) {
                            case 0:
                                for (int i = 0; i < arrayList22.size(); i++) {
                                    d7g d7gVar2 = (d7g) arrayList22.get(i);
                                    ((HashMap) ba4Var2.d).put(d7gVar2.b, d7gVar2);
                                }
                                ba4Var2.a = true;
                                ba4Var2.b = false;
                                return;
                            default:
                                File file2 = new File(le4.B(4), "webmetacache.dat");
                                if (!file2.exists()) {
                                    try {
                                        file2.createNewFile();
                                    } catch (Exception e2) {
                                        qe4.g(e2, true);
                                        ba4Var2.c = false;
                                        return;
                                    }
                                }
                                c7g c7gVar2 = new c7g();
                                c7gVar2.a.addAll(arrayList22);
                                SerializedData serializedData2 = new SerializedData(c7gVar2.getObjectSize());
                                c7gVar2.serializeToStream(serializedData2);
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                    fileOutputStream.write(serializedData2.toByteArray());
                                    fileOutputStream.close();
                                } catch (Exception e22) {
                                    qe4.g(e22, true);
                                }
                                pm.h3(new a7g(ba4Var2, (byte) 2));
                                return;
                        }
                    }
                });
                return;
            default:
                ba4Var.c = false;
                return;
        }
    }
}
